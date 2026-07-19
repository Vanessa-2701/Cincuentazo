package com.example.cincuentazo.exception;

/**
 * Se lanza cuando el juego queda en un estado inválido.
 *
 * @author Leidy Vanessa Ruano
 */


public class EstadoJuegoException extends RuntimeException {

    public EstadoJuegoException(String mensaje) {

        super(mensaje);

    }

}
