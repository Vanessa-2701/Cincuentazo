package com.example.cincuentazo;

import com.example.cincuentazo.model.Carta;
import com.example.cincuentazo.model.Juego;
import com.example.cincuentazo.model.Jugador;

public class Main {

    public static void main(String[] args) {

        Juego juego = new Juego();

        juego.agregarJugador(new Jugador("Leidy"));
        juego.agregarJugador(new Jugador("CPU 1"));
        juego.agregarJugador(new Jugador("CPU 2"));
        juego.agregarJugador(new Jugador("CPU 3"));

        juego.repartirInicial();
        juego.iniciarMesa();

        System.out.println("==================================");
        System.out.println("SUMA INICIAL: " + juego.getSumaMesa());
        System.out.println("CARTA EN MESA: " + juego.getMesa().getUltimaCarta());
        System.out.println("==================================");

        for (Jugador jugador : juego.getJugadores()) {

            System.out.println(jugador.getNombre());

            for (Carta carta : jugador.getMano()) {

                System.out.println(carta);

            }

            System.out.println("--------------------------");

        }

    }

}