package com.example.cincuentazo.exception;

/**
 * Se lanza cuando se intenta jugar una partida terminada.
 *
 * @author Leidy Vanessa Ruano
 */
public class JuegoFinalizadoException extends RuntimeException {

    public JuegoFinalizadoException(String mensaje) {

        super(mensaje);

    }

}
