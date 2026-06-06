package com.consultorio.util;

import java.util.UUID;

/**
 * Utilidad para generar identificadores únicos.
 */
public class IdGenerator {

    private IdGenerator() { /* utilidad estática */ }

    /** Genera un UUID corto de 8 caracteres en mayúsculas. */
    public static String generar() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase();
    }
}
