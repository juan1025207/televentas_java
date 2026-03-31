package com.televentas.utils;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Clase de utilidad para registrar eventos del sistema (logging).
 * Registra mensajes en consola y en un archivo de log.
 */
public class Logger {
    private static final String ARCHIVO_LOG = "TeleVentas.log";
    private static final DateTimeFormatter FORMATO_FECHA = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Registra un mensaje de información.
     *
     * @param mensaje El mensaje a registrar
     */
    public static void info(String mensaje) {
        registrar("INFO", mensaje);
    }

    /**
     * Registra un mensaje de error.
     *
     * @param mensaje El mensaje a registrar
     */
    public static void error(String mensaje) {
        registrar("ERROR", mensaje);
    }

    /**
     * Registra un mensaje de advertencia.
     *
     * @param mensaje El mensaje a registrar
     */
    public static void warning(String mensaje) {
        registrar("WARNING", mensaje);
    }

    /**
     * Método privado que realiza el registro real del mensaje.
     *
     * @param nivel Nivel de severidad del mensaje
     * @param mensaje El mensaje a registrar
     */
    private static void registrar(String nivel, String mensaje) {
        String timestamp = LocalDateTime.now().format(FORMATO_FECHA);
        String mensajeFormato = String.format("[%s] %s - %s", timestamp, nivel, mensaje);
        
        // Mostrar en consola
        System.out.println(mensajeFormato);
        
        // Escribir en archivo de log
        escribirEnArchivo(mensajeFormato);
    }

    /**
     * Escribe el mensaje en el archivo de log.
     *
     * @param mensaje El mensaje a escribir
     */
    private static void escribirEnArchivo(String mensaje) {
        try (FileWriter writer = new FileWriter(ARCHIVO_LOG, true)) {
            writer.append(mensaje).append("\n");
        } catch (IOException e) {
            System.err.println("Error al escribir en el log: " + e.getMessage());
        }
    }
}
