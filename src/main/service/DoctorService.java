package com.consultorio.service;
import com.consultorio.model.Doctor;
import java.util.ArrayList;
import java.util.List;

/**
 * Servicio de gestión de doctores.
 * Implementa IClasificable y delega la persistencia en ArchivoService.
 */

public class DoctorService implements IClasificable<Doctor> {

    private final com.consultorio.service.ArchivoService archivoService;
    private final List<Doctor> cache = new ArrayList<>();

    public DoctorService(com.consultorio.service.ArchivoService archivoService) {
        this.archivoService = archivoService;
        cargarDesdeArchivo();
    }

    // ── IClasificable ────────────────────────────────────────────────────────

    @Override
    public void guardar(Doctor doctor) {
        cache.add(doctor);
        archivoService.agregarLineaCSV(com.consultorio.service.ArchivoService.ARCHIVO_DOCTORES, doctor.toCsv());
    }

    @Override
    public List<Doctor> listarTodo() {
        return new ArrayList<>(cache);
    }

    @Override
    public Doctor buscarPorId(String id) {
        return cache.stream()
                .filter(d -> d.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

    // ── Carga inicial ────────────────────────────────────────────────────────

    private void cargarDesdeArchivo() {
        List<String[]> filas = archivoService.leerCSV(com.consultorio.service.ArchivoService.ARCHIVO_DOCTORES);
        for (String[] campos : filas) {
            if (campos.length >= 3) {
                cache.add(Doctor.fromCsv(campos));
            }
        }
    }
}