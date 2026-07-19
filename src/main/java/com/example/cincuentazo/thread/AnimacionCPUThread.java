package com.example.cincuentazo.thread;

import javafx.application.Platform;
import javafx.scene.control.Label;

/**
 * Hilo encargado de mostrar la animación del turno de la CPU.
 *
 * @author Leidy Vanessa Ruano
 */
public class AnimacionCPUThread extends Thread {

    /**
     * Etiqueta donde se muestra el turno.
     */
    private final Label lblTurno;

    /**
     * Nombre de la CPU.
     */
    private final String nombreCPU;

    /**
     * Constructor.
     *
     * @param lblTurno etiqueta del turno.
     * @param nombreCPU nombre de la CPU.
     */
    public AnimacionCPUThread(Label lblTurno,
                              String nombreCPU) {

        this.lblTurno = lblTurno;
        this.nombreCPU = nombreCPU;

    }

    @Override
    public void run() {

        try {

            Platform.runLater(() ->
                    lblTurno.setText(
                            nombreCPU + " pensando."));

            Thread.sleep(700);

            Platform.runLater(() ->
                    lblTurno.setText(
                            nombreCPU + " pensando.."));

            Thread.sleep(700);

            Platform.runLater(() ->
                    lblTurno.setText(
                            nombreCPU + " pensando..."));

            Thread.sleep(700);

        }

        catch (InterruptedException e) {

            interrupt();

        }

    }

}