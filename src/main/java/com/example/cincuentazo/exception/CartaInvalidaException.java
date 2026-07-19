package com.example.cincuentazo.exception;

/**
 * Se lanza cuando se intenta jugar una carta inexistente.
 *
 * @author Leidy Vanessa Ruano
 */
public class CartaInvalidaException extends Exception {

    public CartaInvalidaException(String mensaje) {

        super(mensaje);

    }

}