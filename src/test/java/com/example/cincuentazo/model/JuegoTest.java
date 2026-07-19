package com.example.cincuentazo.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class JuegoTest {

    @Test
    public void repartirInicialEntregaCuatroCartas() {

        Juego juego = new Juego();

        Jugador jugador1 = new Jugador("Jugador");
        Jugador jugador2 = new Jugador("CPU 1");

        juego.agregarJugador(jugador1);
        juego.agregarJugador(jugador2);

        juego.repartirInicial();

        assertEquals(4, jugador1.getMano().size());
        assertEquals(4, jugador2.getMano().size());

    }

}
