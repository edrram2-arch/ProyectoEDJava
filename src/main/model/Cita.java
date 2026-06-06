
package com.consultorio.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Clase Cita que representa una consulta médica.
 */
public class Cita {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private String idCita;
    private LocalDateTime fechaHora;
    private String motivo;
    private Doctor doctor;
    private Paciente paciente;

    public Cita(String id, LocalDateTime fecha, String motivo, Doctor doc, Paciente pac) {
        this.idCita    = id;
        this.fechaHora = fecha;
        this.motivo    = motivo;
        this.doctor    = doc;
        this.paciente  = pac;
    }

    // ── Getters ─────────────────────────────────────────────────────────────

    public String getIdCita()            { return idCita; }
    public LocalDateTime getFechaHora()  { return fechaHora; }
    public String getMotivo()            { return motivo; }
    public Doctor getDoctor()            { return doctor; }
    public Paciente getPaciente()        { return paciente; }

    public void mostrarDatos() {
        System.out.println("=== Cita ===");
        System.out.println("ID Cita  : " + idCita);
        System.out.println("Fecha    : " + fechaHora.format(FORMATTER));
        System.out.println("Motivo   : " + motivo);
        System.out.println("Doctor   : " + doctor.getNombreCompleto() + " (" + doctor.getEspecialidad() + ")");
        System.out.println("Paciente : " + paciente.getNombreCompleto());
    }

    /**
     * Convierte la cita a CSV.
     * Formato: idCita,fechaHora,motivo,idDoctor,idPaciente
     */
    public String toCsv() {
        return idCita + ","
                + fechaHora.format(FORMATTER) + ","
                + motivo.replace(",", ";") + ","
                + doctor.getId() + ","
                + paciente.getId();
    }
}