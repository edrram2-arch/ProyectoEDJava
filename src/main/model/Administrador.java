package com.consultorio.model;

/**
 * Clase Administrador: gestiona las credenciales de acceso al sistema.
 */
public class Administrador {

    private String usuario;
    private String contrasena;

    public Administrador(String usuario, String contrasena) {
        this.usuario   = usuario;
        this.contrasena = contrasena;
    }

    /**
     * Valida las credenciales contra las almacenadas en este administrador.
     *
     * @param user usuario ingresado
     * @param pass contraseña ingresada
     * @return true si coinciden
     */
    public boolean validarCredenciales(String user, String pass) {
        return this.usuario.equals(user) && this.contrasena.equals(pass);
    }

    public String getUsuario()    { return usuario; }
    public String getContrasena() { return contrasena; }
}