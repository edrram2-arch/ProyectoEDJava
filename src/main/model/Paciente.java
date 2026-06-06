package com.consultorio.model;

/**
 * Clase Paciente que extiende Persona.
 */
public class Paciente extends Persona {

    public Paciente(String id, String nombre) {
        super(id, nombre);
    }

    @Override
    public void mostrarDatos() {
        System.out.println("=== Paciente ===");
        System.out.println("ID    : " + id);
        System.out.println("Nombre: " + nombreCompleto);
    }

    /** Convierte el Paciente a línea CSV: id,nombre */
    public String toCsv() {
        return id + "," + nombreCompleto;
    }

    /** Construye un Paciente a partir de un arreglo CSV [id, nombre] */
    public static Paciente fromCsv(String[] campos) {
        return new Paciente(campos[0].trim(), campos[1].trim());
    }
}
