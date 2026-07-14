package com.example.cincuentazo.model;

import java.util.ArrayList;

/**
 * Representa un jugador del juego Cincuentazo.
 *
 * @author Leidy Vanessa Ruano
 */
public class Jugador {

    /**
     * Nombre del jugador.
     */
    private String nombre;

    /**
     * Cartas que posee el jugador.
     */
    private ArrayList<Carta> mano;

    /**
     * Puntaje actual del jugador.
     */
    private int puntaje;

    /**
     * Indica si el jugador ha sido eliminado.
     */
    private boolean eliminado;

    /**
     * Constructor de la clase Jugador.
     *
     * @param nombre nombre del jugador.
     */
    public Jugador(String nombre) {
        this.nombre = nombre;
        this.mano = new ArrayList<>();
        this.puntaje = 0;
        this.eliminado = false;
    }

    /**
     * Agrega una carta a la mano del jugador.
     *
     * @param carta carta a agregar.
     */
    public void agregarCarta(Carta carta) {
        mano.add(carta);
    }

    /**
     * Elimina una carta de la mano del jugador.
     *
     * @param carta carta a eliminar.
     */
    public void eliminarCarta(Carta carta) {
        mano.remove(carta);
    }

    /**
     * Obtiene el nombre del jugador.
     *
     * @return nombre del jugador.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Modifica el nombre del jugador.
     *
     * @param nombre nuevo nombre.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene la mano del jugador.
     *
     * @return lista de cartas.
     */
    public ArrayList<Carta> getMano() {
        return mano;
    }

    /**
     * Modifica la mano del jugador.
     *
     * @param mano nueva mano.
     */
    public void setMano(ArrayList<Carta> mano) {
        this.mano = mano;
    }

    /**
     * Obtiene el puntaje del jugador.
     *
     * @return puntaje.
     */
    public int getPuntaje() {
        return puntaje;
    }

    /**
     * Modifica el puntaje.
     *
     * @param puntaje nuevo puntaje.
     */
    public void setPuntaje(int puntaje) {
        this.puntaje = puntaje;
    }

    /**
     * Indica si el jugador está eliminado.
     *
     * @return true si está eliminado.
     */
    public boolean isEliminado() {
        return eliminado;
    }

    /**
     * Modifica el estado del jugador.
     *
     * @param eliminado nuevo estado.
     */
    public void setEliminado(boolean eliminado) {
        this.eliminado = eliminado;
    }

    @Override
    public String toString() {
        return nombre;
    }

}