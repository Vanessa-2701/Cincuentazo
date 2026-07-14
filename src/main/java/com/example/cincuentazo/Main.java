package com.example.cincuentazo;

import com.example.cincuentazo.model.Carta;
import com.example.cincuentazo.model.Mazo;
import com.example.cincuentazo.model.Juego;
import com.example.cincuentazo.model.Jugador;
import com.example.cincuentazo.model.Carta;

public class Main {


    public static void main(String[] args) {

        Juego juego = new Juego();

        juego.agregarJugador(new Jugador("Leidy"));
        juego.agregarJugador(new Jugador("CPU 1"));
        juego.agregarJugador(new Jugador("CPU 2"));
        juego.agregarJugador(new Jugador("CPU 3"));

        juego.repartirInicial();

        for (Jugador jugador : juego.getJugadores()) {

            System.out.println(jugador.getNombre());

            for (Carta carta : jugador.getMano()) {

                System.out.println(carta);

            }

            System.out.println("----------------------");

        }

    }

}