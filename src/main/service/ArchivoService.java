package com.consultorio.service;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Servicio de acceso a archivos CSV en la carpeta db/.
 * Si los archivos no existen los crea con cabecera vacía.
 */
public class ArchivoService {

    /** Ruta base de la carpeta de datos */
    private static final String DB_DIR = "db";

    // ── Nombres de archivo ───────────────────────────────────────────────────

    public static final String ARCHIVO_DOCTORES  = DB_DIR + File.separator + "doctores.csv";
    public static final String ARCHIVO_PACIENTES = DB_DIR + File.separator + "pacientes.csv";
    public static final String ARCHIVO_CITAS      = DB_DIR + File.separator + "citas.csv";

    // ── Cabeceras CSV ────────────────────────────────────────────────────────

    private static final String CABECERA_DOCTORES  = "id,nombre,especialidad";
    private static final String CABECERA_PACIENTES = "id,nombre";
    private static final String CABECERA_CITAS      = "idCita,fechaHora,motivo,idDoctor,idPaciente";

    // ── Ciclo de vida ────────────────────────────────────────────────────────

    /**
     * Verifica que la carpeta db/ y los archivos CSV existan.
     * Si no existen, los crea con su cabecera correspondiente.
     */
    public void verificarYCrearBaseDatos() {
        crearDirectorioSiNoExiste(DB_DIR);
        crearArchivoSiNoExiste(ARCHIVO_DOCTORES,  CABECERA_DOCTORES);
        crearArchivoSiNoExiste(ARCHIVO_PACIENTES, CABECERA_PACIENTES);
        crearArchivoSiNoExiste(ARCHIVO_CITAS,      CABECERA_CITAS);
        System.out.println("[ArchivoService] Base de datos verificada en: " + DB_DIR + "/");
    }

    // ── Operaciones de lectura ───────────────────────────────────────────────

    /**
     * Lee un archivo CSV y devuelve sus líneas (sin cabecera).
     *
     * @param ruta ruta al archivo
     * @return lista de arreglos de campos por fila
     */
    public List<String[]> leerCSV(String ruta) {
        List<String[]> resultado = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            boolean primeraLinea = true;
            while ((linea = br.readLine()) != null) {
                if (primeraLinea) {          // omite cabecera
                    primeraLinea = false;
                    continue;
                }
                if (!linea.trim().isEmpty()) {
                    resultado.add(linea.split(",", -1));
                }
            }
        } catch (IOException e) {
            System.err.println("[ArchivoService] Error al leer " + ruta + ": " + e.getMessage());
        }
        return resultado;
    }

    // ── Operaciones de escritura ─────────────────────────────────────────────

    /**
     * Sobreescribe un archivo CSV con la cabecera y los datos proporcionados.
     *
     * @param ruta   ruta al archivo
     * @param datos  filas a escribir (cada elemento es una línea CSV)
     */
    public void escribirCSV(String ruta, List<String[]> datos) {
        String cabecera = obtenerCabecera(ruta);
        try (PrintWriter pw = new PrintWriter(new FileWriter(ruta, false))) {
            pw.println(cabecera);
            for (String[] fila : datos) {
                pw.println(String.join(",", fila));
            }
        } catch (IOException e) {
            System.err.println("[ArchivoService] Error al escribir " + ruta + ": " + e.getMessage());
        }
    }

    /**
     * Agrega una línea al final de un archivo CSV (sin reescribir todo).
     *
     * @param ruta  ruta al archivo
     * @param linea línea CSV a agregar
     */
    public void agregarLineaCSV(String ruta, String linea) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ruta, true))) {
            pw.println(linea);
        } catch (IOException e) {
            System.err.println("[ArchivoService] Error al agregar línea en " + ruta + ": " + e.getMessage());
        }
    }

    // ── Helpers privados ─────────────────────────────────────────────────────

    private void crearDirectorioSiNoExiste(String ruta) {
        File dir = new File(ruta);
        if (!dir.exists()) {
            if (dir.mkdirs()) {
                System.out.println("[ArchivoService] Directorio creado: " + ruta);
            }
        }
    }

    private void crearArchivoSiNoExiste(String ruta, String cabecera) {
        File archivo = new File(ruta);
        if (!archivo.exists()) {
            try (PrintWriter pw = new PrintWriter(new FileWriter(archivo))) {
                pw.println(cabecera);
                System.out.println("[ArchivoService] Archivo creado: " + ruta);
            } catch (IOException e) {
                System.err.println("[ArchivoService] No se pudo crear " + ruta + ": " + e.getMessage());
            }
        }
    }

    private String obtenerCabecera(String ruta) {
        if (ruta.contains("doctores"))  return CABECERA_DOCTORES;
        if (ruta.contains("pacientes")) return CABECERA_PACIENTES;
        if (ruta.contains("citas"))     return CABECERA_CITAS;
        return "";
    }
}