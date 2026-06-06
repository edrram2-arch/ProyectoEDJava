package com.consultorio.service;
import com.consultorio.model.Cita;
import com.consultorio.model.Doctor;
import com.consultorio.model.Paciente;
import com.consultorio.model.Cita;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Servicio de gestión de citas médicas.
 */
public class CitaService implements IClasificable<Cita> {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final com.consultorio.service.ArchivoService archivoService;
    private final DoctorService   doctorService;
    private final PacienteService pacienteService;
    private final List<Cita> cache = new ArrayList<>();

    public CitaService(com.consultorio.service.ArchivoService archivoService,
                       DoctorService   doctorService,
                       PacienteService pacienteService) {
        this.archivoService  = archivoService;
        this.doctorService   = doctorService;
        this.pacienteService = pacienteService;
        cargarDesdeArchivo();
    }

    // ── IClasificable ────────────────────────────────────────────────────────

    @Override
    public void guardar(Cita cita) {
        cache.add(cita);
        archivoService.agregarLineaCSV(com.consultorio.service.ArchivoService.ARCHIVO_CITAS, cita.toCsv());
    }

    @Override
    public List<Cita> listarTodo() {
        return new ArrayList<>(cache);
    }

    @Override
    public Cita buscarPorId(String id) {
        return cache.stream()
                .filter(c -> c.getIdCita().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

    // ── Carga inicial ────────────────────────────────────────────────────────

    /**
     * Lee el CSV de citas y reconstituye objetos Cita resolviendo las
     * referencias a Doctor y Paciente a partir de sus respectivos servicios.
     * Formato CSV: idCita,fechaHora,motivo,idDoctor,idPaciente
     */
    private void cargarDesdeArchivo() {
        List<String[]> filas = archivoService.leerCSV(com.consultorio.service.ArchivoService.ARCHIVO_CITAS);
        for (String[] campos : filas) {
            if (campos.length < 5) continue;
            try {
                String idCita   = campos[0].trim();
                LocalDateTime fecha = LocalDateTime.parse(campos[1].trim(), FORMATTER);
                String motivo   = campos[2].trim().replace(";", ",");
                Doctor doctor   = doctorService.buscarPorId(campos[3].trim());
                Paciente pac    = pacienteService.buscarPorId(campos[4].trim());

                if (doctor != null && pac != null) {
                    cache.add(new Cita(idCita, fecha, motivo, doctor, pac));
                } else {
                    System.err.println("[CitaService] Cita " + idCita
                            + " ignorada: doctor o paciente no encontrado.");
                }
            } catch (Exception e) {
                System.err.println("[CitaService] Error al leer fila de cita: " + e.getMessage());
            }
        }
    }
}