package com.consultorio.model;

/**
 * Clase abstracta base para Doctor y Paciente.
 */
public abstract class Persona {

    protected String id;
    protected String nombreCompleto;

    public Persona(String id, String nombre) {
        this.id = id;
        this.nombreCompleto = nombre;
    }

    public String getId() {
        return id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public abstract void mostrarDatos();
}
