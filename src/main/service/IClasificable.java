package com.consultorio.service;

import java.util.List;

/**
 * Interfaz genérica de persistencia.
 * Define las operaciones básicas de almacenamiento y búsqueda.
 *
 * @param <T> tipo de entidad a gestionar
 */
public interface IClasificable<T> {

    /**
     * Persiste un objeto en el almacenamiento.
     *
     * @param objeto entidad a guardar
     */
    void guardar(T objeto);

    /**
     * Devuelve todos los objetos almacenados.
     *
     * @return lista con todas las entidades
     */
    List<T> listarTodo();

    /**
     * Busca un objeto por su identificador único.
     *
     * @param id identificador
     * @return la entidad encontrada, o {@code null} si no existe
     */
    T buscarPorId(String id);
}
