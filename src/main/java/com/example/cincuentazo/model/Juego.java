package com.example.cincuentazo.model;

import java.util.ArrayList;

/**
 * Representa la lógica principal del juego.
 *
 * @author Leidy Vanessa Ruano
 */
public class Juego {

    /**
     * Mazo del juego.
     */
    private Mazo mazo;

    /**
     * Mesa del juego.
     */
    private Mesa mesa;

    /**
     * Lista de jugadores.
     */
    private ArrayList<Jugador> jugadores;

    /**
     * Índice del jugador cuyo turno está activo.
     */
    private int turnoActual;

    /**
     * Indica si el juego terminó.
     */
    private boolean juegoFinalizado;

    /**
     * Constructor.
     */
    public Juego() {

        mazo = new Mazo();
        mesa = new Mesa();
        jugadores = new ArrayList<>();

        turnoActual = 0;
        juegoFinalizado = false;

    }

    /**
     * Agrega un jugador.
     *
     * @param jugador jugador a agregar.
     */
    public void agregarJugador(Jugador jugador) {

        jugadores.add(jugador);

    }

    /**
     * Reparte cuatro cartas a cada jugador.
     */
    public void repartirInicial() {

        for (Jugador jugador : jugadores) {

            for (int i = 0; i < 4; i++) {

                jugador.agregarCarta(mazo.repartirCarta());

            }

        }

    }

    /**
     * Obtiene el jugador del turno actual.
     *
     * @return jugador actual.
     */
    public Jugador getJugadorActual() {

        return jugadores.get(turnoActual);

    }

    /**
     * Cambia al siguiente turno.
     */
    public void siguienteTurno() {

        turnoActual++;

        if (turnoActual >= jugadores.size()) {

            turnoActual = 0;

        }

    }

    /**
     * Reparte una carta al jugador.
     *
     * @param jugador jugador.
     */
    public void repartirCarta(Jugador jugador) {

        jugador.agregarCarta(mazo.repartirCarta());

    }

    /**
     * Obtiene el mazo.
     *
     * @return mazo.
     */
    public Mazo getMazo() {
        return mazo;
    }

    /**
     * Obtiene la mesa.
     *
     * @return mesa.
     */
    public Mesa getMesa() {
        return mesa;
    }

    /**
     * Obtiene los jugadores.
     *
     * @return jugadores.
     */
    public ArrayList<Jugador> getJugadores() {
        return jugadores;
    }

    /**
     * Obtiene el turno actual.
     *
     * @return turno actual.
     */
    public int getTurnoActual() {
        return turnoActual;
    }

    /**
     * Indica si el juego terminó.
     *
     * @return true si terminó.
     */
    public boolean isJuegoFinalizado() {
        return juegoFinalizado;
    }

    /**
     * Modifica el estado del juego.
     *
     * @param juegoFinalizado estado.
     */
    public void setJuegoFinalizado(boolean juegoFinalizado) {
        this.juegoFinalizado = juegoFinalizado;
    }

}