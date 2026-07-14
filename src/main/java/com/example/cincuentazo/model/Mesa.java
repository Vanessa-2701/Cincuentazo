package com.example.cincuentazo.model;

import java.util.ArrayList;

/**
 * Representa la mesa del juego.
 *
 * @author Leidy Vanessa Ruano
 */
public class Mesa {

    /**
     * Cartas que se encuentran sobre la mesa.
     */
    private ArrayList<Carta> cartasMesa;

    /**
     * Última carta jugada en la mesa.
     */
    private Carta ultimaCarta;

    /**
     * Constructor.
     */
    public Mesa() {
        cartasMesa = new ArrayList<>();
        ultimaCarta = null;
    }

    /**
     * Agrega una carta a la mesa.
     *
     * @param carta carta a agregar.
     */
    public void agregarCarta(Carta carta) {
        cartasMesa.add(carta);
        ultimaCarta = carta;
    }

    /**
     * Elimina todas las cartas de la mesa.
     */
    public void limpiarMesa() {
        cartasMesa.clear();
        ultimaCarta = null;
    }

    /**
     * Obtiene las cartas de la mesa.
     *
     * @return lista de cartas.
     */
    public ArrayList<Carta> getCartasMesa() {
        return cartasMesa;
    }

    /**
     * Modifica las cartas de la mesa.
     *
     * @param cartasMesa nuevas cartas.
     */
    public void setCartasMesa(ArrayList<Carta> cartasMesa) {
        this.cartasMesa = cartasMesa;
    }

    /**
     * Cantidad de cartas sobre la mesa.
     *
     * @return número de cartas.
     */
    public int cantidadCartas() {
        return cartasMesa.size();
    }

    /**
     * Obtiene la última carta jugada.
     *
     * @return última carta.
     */
    public Carta getUltimaCarta() {
        return ultimaCarta;
    }

    /**
     * Modifica la última carta jugada.
     *
     * @param ultimaCarta nueva última carta.
     */
    public void setUltimaCarta(Carta ultimaCarta) {
        this.ultimaCarta = ultimaCarta;
    }

}
