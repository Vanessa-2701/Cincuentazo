package com.example.cincuentazo.model;

import com.example.cincuentazo.model.enums.Palo;
import com.example.cincuentazo.model.enums.ValorCarta;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CartaTest {

    @Test
    public void crearCartaCorrectamente() {

        Carta carta = new Carta(
                Palo.CORAZONES,
                ValorCarta.A);

        assertEquals(
                Palo.CORAZONES,
                carta.getPalo());

        assertEquals(
                ValorCarta.A,
                carta.getValor());

    }

}