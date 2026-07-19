package com.example.cincuentazo.model;

import java.util.ArrayList;
import com.example.cincuentazo.exception.NoHayJugadasException;
import com.example.cincuentazo.exception.MazoVacioException;
import com.example.cincuentazo.exception.EstadoJuegoException;




/**
 * Representa la lógica principal del juego Cincuentazo.
 *
 * @author Leidy Vanessa Ruano
 */

public class Juego {

    /**
     * Mazo de cartas.
     */
    private Mazo mazo;

    /**
     * Mesa del juego. Representa el área donde se colocan las cartas
     * jugadas por los participantes.
     */
    private Mesa mesa;

    /**
     * Lista de jugadores.
     */
    private ArrayList<Jugador> jugadores;

    /**
     * Índice del jugador cuyo turno está activo.
     * Apunta a la posición dentro del ArrayList de jugadores.
     */
    private int turnoActual;

    /**
     * Suma actual de la mesa.
     */
    private int sumaMesa;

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
        sumaMesa = 0;
        juegoFinalizado = false;

    }

    /**
     * Agrega un jugador al juego.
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
     * Coloca una carta inicial en la mesa.
     */
    public void iniciarMesa() {

        Carta cartaInicial = mazo.repartirCarta();

        mesa.agregarCarta(cartaInicial);

        sumaMesa = calcularValorInicial(cartaInicial);

    }

    /**
     * Calcula el valor de la primera carta de la mesa.
     * <p>
     * Regla del enunciado:
     * <p>
     * 2-8 y 10 -> su valor
     * 9 -> 0
     * J,Q,K -> -10
     * A -> 1
     *
     * @param carta carta inicial.
     * @return valor de la carta.
     */
    private int calcularValorInicial(Carta carta) {

        switch (carta.getValor()) {

            case DOS:
                return 2;

            case TRES:
                return 3;

            case CUATRO:
                return 4;

            case CINCO:
                return 5;

            case SEIS:
                return 6;

            case SIETE:
                return 7;

            case OCHO:
                return 8;

            case NUEVE:
                return 0;

            case DIEZ:
                return 10;

            case J:
            case Q:
            case K:
                return -10;

            case A:
                return 1;

            default:
                return 0;

        }

    }

    /**
     * Obtiene el jugador del turno actual.
     *
     * @return jugador actual.
     */
    public Jugador getJugadorActual() {

        if (jugadores.isEmpty()) {

            throw new EstadoJuegoException(
                    "No existen jugadores en la partida.");

        }

        return jugadores.get(turnoActual);

    }

    /**
     * Cambia el turno al siguiente jugador.
     */
    public void siguienteTurno() {

        if (verificarFinJuego()) {
            return;
        }

        do {

            turnoActual++;

            if (turnoActual >= jugadores.size()) {
                turnoActual = 0;
            }

        } while (jugadores.get(turnoActual).isEliminado());

    }

    /**
     * Permite al jugador jugar una carta.
     *
     * @param posicion posición de la carta en la mano.
     * @return true si la jugada fue válida.
     */
    public boolean jugarCarta(int posicion)
            throws NoHayJugadasException, MazoVacioException {

        Jugador jugador = getJugadorActual();

        Carta carta = jugador.getMano().get(posicion);

        int valor = calcularValorCarta(carta);

        if (sumaMesa + valor > 50) {

            throw new NoHayJugadasException(
                    "La carta seleccionada supera el límite de 50.");

        }

        sumaMesa += valor;

        jugador.jugarCarta(posicion);

        mesa.agregarCarta(carta);

        // Reparte una nueva carta
        repartirCarta(jugador);

        return true;

    }

    /**
     * Calcula el valor de una carta durante el juego.
     *
     * @param carta carta jugada.
     * @return valor de la carta.
     */
    private int calcularValorCarta(Carta carta) {

        switch (carta.getValor()) {

            case DOS:
                return 2;

            case TRES:
                return 3;

            case CUATRO:
                return 4;

            case CINCO:
                return 5;

            case SEIS:
                return 6;

            case SIETE:
                return 7;

            case OCHO:
                return 8;

            case NUEVE:
                return 0;

            case DIEZ:
                return 10;

            case J:
            case Q:
            case K:
                return -10;

            case A:

                if (sumaMesa + 10 <= 50) {

                    return 10;

                }

                return 1;

            default:
                return 0;

        }

    }

    /**
     * Verifica si el jugador tiene alguna carta válida.
     *
     * @param jugador jugador.
     * @return true si puede jugar.
     */
    public boolean hayCartaValida(Jugador jugador) {

        for (Carta carta : jugador.getMano()) {

            int valor = calcularValorCarta(carta);

            if (sumaMesa + valor <= 50) {

                return true;

            }

        }

        return false;

    }

    /**
     * Reparte una carta al jugador.
     *
     * @param jugador jugador.
     */
    public void repartirCarta(Jugador jugador)
            throws MazoVacioException {

        // Si el mazo está vacío, intenta reciclar
        if (mazo.cantidadCartas() == 0) {

            reciclarMazo();
        }

// Si sigue vacío, lanza excepción
        if (mazo.cantidadCartas() == 0) {

            throw new MazoVacioException(
                    "No hay cartas disponibles en el mazo.");

        }

        jugador.agregarCarta(mazo.repartirCarta());

    }

    /**
     * Elimina un jugador de la partida.
     *
     * @param jugador jugador eliminado.
     */
    public void eliminarJugador(Jugador jugador) {

        if (jugador.isEliminado()) {
            return;
        }

        jugador.setEliminado(true);

        for (Carta carta : jugador.getMano()) {

            mazo.agregarCarta(carta);

        }

        jugador.getMano().clear();

    }

    /**
     * Recicla las cartas de la mesa cuando el mazo se termina.
     */
    public void reciclarMazo() {

        if (mazo.cantidadCartas() > 0) {

            return;

        }

        System.out.println("================================");
        System.out.println("RECICLANDO MAZO...");
        System.out.println("================================");


        ArrayList<Carta> cartasMesa = mesa.getCartasMesa();

        Carta ultima = mesa.getUltimaCarta();

        for (Carta carta : cartasMesa) {

            if (carta != ultima) {

                mazo.agregarCarta(carta);

            }

        }

        cartasMesa.clear();

        cartasMesa.add(ultima);

    }

    /**
     * Verifica si el juego terminó.
     *
     * @return true si solo queda un jugador.
     */
    public boolean verificarFinJuego() {

        int jugadoresActivos = 0;

        for (Jugador jugador : jugadores) {

            if (!jugador.isEliminado()) {

                jugadoresActivos++;

            }

        }

        return jugadoresActivos == 1;

    }

    /**
     * Obtiene el ganador de la partida.
     *
     * @return jugador ganador.
     */
    public Jugador obtenerGanador() {

        for (Jugador jugador : jugadores) {

            if (!jugador.isEliminado()) {

                return jugador;

            }

        }

        return null;

    }


    public boolean verificarTurno() {

        Jugador jugador = getJugadorActual();

        return hayCartaValida(jugador);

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
     * Obtiene la lista de jugadores.
     *
     * @return jugadores.
     */
    public ArrayList<Jugador> getJugadores() {
        return jugadores;
    }

    /**
     * Obtiene la suma actual de la mesa.
     *
     * @return suma de la mesa.
     */
    public int getSumaMesa() {
        return sumaMesa;
    }

    /**
     * Modifica la suma de la mesa.
     *
     * @param sumaMesa nueva suma.
     */
    public void setSumaMesa(int sumaMesa) {
        this.sumaMesa = sumaMesa;
    }

    /**
     * Obtiene el turno actual.
     *
     * @return turno.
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
     * @param juegoFinalizado nuevo estado.
     */
    public void setJuegoFinalizado(boolean juegoFinalizado) {
        this.juegoFinalizado = juegoFinalizado;
    }



}