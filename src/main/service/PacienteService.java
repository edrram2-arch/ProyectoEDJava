package com.consultorio.service;
import com.consultorio.model.Paciente;
import java.util.ArrayList;
import java.util.List;

/**
 * Servicio de gestión de pacientes.
 */
public class PacienteService implements com.consultorio.service.IClasificable<Paciente> {

    private final com.consultorio.service.ArchivoService archivoService;
    private final List<Paciente> cache = new ArrayList<>();

    public PacienteService(com.consultorio.service.ArchivoService archivoService) {
        this.archivoService = archivoService;
        cargarDesdeArchivo();
    }

    // ── IClasificable ────────────────────────────────────────────────────────

    @Override
    public void guardar(Paciente paciente) {
        cache.add(paciente);
        archivoService.agregarLineaCSV(com.consultorio.service.ArchivoService.ARCHIVO_PACIENTES, paciente.toCsv());
    }

    @Override
    public List<Paciente> listarTodo() {
        return new ArrayList<>(cache);
    }

    @Override
    public Paciente buscarPorId(String id) {
        return cache.stream()
                .filter(p -> p.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

    // ── Carga inicial ────────────────────────────────────────────────────────

    private void cargarDesdeArchivo() {
        List<String[]> filas = archivoService.leerCSV(com.consultorio.service.ArchivoService.ARCHIVO_PACIENTES);
        for (String[] campos : filas) {
            if (campos.length >= 2) {
                cache.add(Paciente.fromCsv(campos));
            }
        }
    }
}