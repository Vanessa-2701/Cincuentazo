package com.example.cincuentazo.model;

import com.example.cincuentazo.model.enums.Palo;
import com.example.cincuentazo.model.enums.ValorCarta;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Representa el mazo de cartas del juego.
 *
 * @author Leidy Vanessa Ruano
 */
public class Mazo {

    /**
     * Lista de cartas del mazo.
     */
    private ArrayList<Carta> cartas;

    /**
     * Constructor de la clase Mazo.
     */
    public Mazo() {
        cartas = new ArrayList<>();
        crearMazo();
        barajar();
    }

    /**
     * Crea las 52 cartas del mazo.
     */
    private void crearMazo() {

        for (Palo palo : Palo.values()) {

            for (ValorCarta valor : ValorCarta.values()) {

                cartas.add(new Carta(palo, valor));

            }

        }

    }

    /**
     * Baraja las cartas del mazo.
     */
    public void barajar() {
        Collections.shuffle(cartas);
    }

    /**
     * Reparte la primera carta del mazo.
     *
     * @return carta repartida.
     */
    public Carta repartirCarta() {

        if (cartas.isEmpty()) {
            return null;
        }

        return cartas.remove(0);

    }

    /**
     * Indica si el mazo está vacío.
     *
     * @return true si el mazo está vacío.
     */
    public boolean estaVacio() {
        return cartas.isEmpty();
    }

    /**
     * Devuelve la cantidad de cartas disponibles.
     *
     * @return número de cartas.
     */
    public int cantidadCartas() {
        return cartas.size();
    }

    /**
     * Obtiene todas las cartas del mazo.
     *
     * @return lista de cartas.
     */
    public ArrayList<Carta> getCartas() {
        return cartas;
    }

    /**
     * Modifica la lista de cartas.
     *
     * @param cartas nueva lista de cartas.
     */
    public void setCartas(ArrayList<Carta> cartas) {
        this.cartas = cartas;
    }

    public void agregarCarta(Carta carta){

        cartas.add(carta);

    }

    public void agregarCartas(ArrayList<Carta> cartasNuevas){

        cartas.addAll(cartasNuevas);

    }

}