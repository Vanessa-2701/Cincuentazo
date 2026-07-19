package com.example.cincuentazo.thread;

import javafx.application.Platform;

/**
 * Hilo encargado de ejecutar el turno de la CPU.
 *
 * @author Leidy Vanessa Ruano
 */
public class CPUThread extends Thread {

    private Runnable accionCPU;

    public CPUThread(Runnable accionCPU) {

        this.accionCPU = accionCPU;

    }

    @Override
    public void run() {

        try {

            Thread.sleep(2000);

        } catch (InterruptedException e) {

            e.printStackTrace();

        }

        Platform.runLater(accionCPU);

    }

}