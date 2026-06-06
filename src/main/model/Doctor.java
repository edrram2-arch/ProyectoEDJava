package com.consultorio.model;

/**
 * Clase Doctor que extiende Persona.
 */
public class Doctor extends Persona {

    private String especialidad;

    public Doctor(String id, String nombre, String especialidad) {
        super(id, nombre);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("=== Doctor ===");
        System.out.println("ID          : " + id);
        System.out.println("Nombre      : " + nombreCompleto);
        System.out.println("Especialidad: " + especialidad);
    }

    /** Convierte el Doctor a línea CSV: id,nombre,especialidad */
    public String toCsv() {
        return id + "," + nombreCompleto + "," + especialidad;
    }

    /** Construye un Doctor a partir de un arreglo CSV [id, nombre, especialidad] */
    public static Doctor fromCsv(String[] campos) {
        return new Doctor(campos[0].trim(), campos[1].trim(), campos[2].trim());
    }
}