package com.example.cincuentazo.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MazoTest {

    @Test
    public void repartirCartaDisminuyeCantidadDelMazo() {

        Mazo mazo = new Mazo();

        int cantidadInicial = mazo.cantidadCartas();

        Carta carta = mazo.repartirCarta();

        assertNotNull(carta);

        assertEquals(
                cantidadInicial - 1,
                mazo.cantidadCartas());

    }

}
