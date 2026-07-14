package com.example.cincuentazo.model;

import com.example.cincuentazo.model.enums.Palo;
import com.example.cincuentazo.model.enums.ValorCarta;

/**
 * Representa una carta de la baraja del juego.
 *
 * @author Leidy Vanessa Ruano
 */
public class Carta {

    /**
     * Palo de la carta.
     */
    private Palo palo;

    /**
     * Valor de la carta.
     */
    private ValorCarta valor;

    /**
     * Constructor de la clase Carta.
     *
     * @param palo Palo de la carta.
     * @param valor Valor de la carta.
     */
    public Carta(Palo palo, ValorCarta valor) {
        this.palo = palo;
        this.valor = valor;
    }

    /**
     * Obtiene el palo de la carta.
     *
     * @return palo de la carta.
     */
    public Palo getPalo() {
        return palo;
    }

    /**
     * Modifica el palo de la carta.
     *
     * @param palo nuevo palo.
     */
    public void setPalo(Palo palo) {
        this.palo = palo;
    }

    /**
     * Obtiene el valor de la carta.
     *
     * @return valor de la carta.
     */
    public ValorCarta getValor() {
        return valor;
    }

    /**
     * Modifica el valor de la carta.
     *
     * @param valor nuevo valor.
     */
    public void setValor(ValorCarta valor) {
        this.valor = valor;
    }

    /**
     * Devuelve la información de la carta.
     *
     * @return cadena con el valor y el palo.
     */
    @Override
    public String toString() {
        return valor + " de " + palo;
    }

}