package com.example.cincuentazo.exception;

/**
 * Se lanza cuando no hay cartas disponibles para repartir.
 *
 * @author Leidy Vanessa Ruano
 */


public class MazoVacioException extends Exception {

    public MazoVacioException(String mensaje) {

        super(mensaje);

    }

}
