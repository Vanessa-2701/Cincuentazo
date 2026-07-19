package com.example.cincuentazo.exception;

/**
 * Excepción propia que indica que un jugador
 * no puede realizar una jugada válida.
 *
 * @author Leidy Vanessa Ruano
 */


public class NoHayJugadasException extends Exception {

    public NoHayJugadasException(String mensaje) {

        super(mensaje);

    }

}