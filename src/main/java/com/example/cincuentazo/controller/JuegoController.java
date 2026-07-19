package com.example.cincuentazo.controller;

import com.example.cincuentazo.model.Juego;
import com.example.cincuentazo.model.Jugador;
import com.example.cincuentazo.thread.AnimacionCPUThread;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import com.example.cincuentazo.exception.NoHayJugadasException;
import com.example.cincuentazo.thread.CPUThread;
import javafx.scene.control.Alert;
import com.example.cincuentazo.exception.MazoVacioException;



/**
 * Controlador de la ventana principal del juego.
 *
 * @author Leidy Vanessa Ruano
 */
public class JuegoController {

    /**
     * Lógica del juego.
     */
    private Juego juego;

    private boolean juegoTerminado = false;

    /*=========================
      Información del juego
     =========================*/

    @FXML
    private Label lblSuma;

    @FXML
    private Label lblTurno;

    /*=========================
      Contenedores CPU
     =========================*/

    @FXML
    private VBox cartaCPU1;

    @FXML
    private VBox cartaCPU2;

    @FXML
    private VBox cartaCPU3;

    /*=========================
      Carta de la mesa
     =========================*/

    @FXML
    private StackPane cartaMesa;

    @FXML
    private Label lblValorMesa;

    @FXML
    private Label lblPaloMesa;

    /*=========================
      Carta 1
     =========================*/

    @FXML
    private StackPane carta1;

    @FXML
    private Label lblValor1;

    @FXML
    private Label lblPalo1;

    /*=========================
      Carta 2
     =========================*/

    @FXML
    private StackPane carta2;

    @FXML
    private Label lblValor2;

    @FXML
    private Label lblPalo2;

    /*=========================
      Carta 3
     =========================*/

    @FXML
    private StackPane carta3;

    @FXML
    private Label lblValor3;

    @FXML
    private Label lblPalo3;

    /*=========================
      Carta 4
     =========================*/

    @FXML
    private StackPane carta4;

    @FXML
    private Label lblValor4;

    @FXML
    private Label lblPalo4;

    /**
     * Inicializa la ventana.
     */
    @FXML
    public void initialize() {

        lblSuma.setText("SUMA ACTUAL: 0");
        lblTurno.setText("Turno del jugador");

    }

    /**
     * Recibe la información enviada desde InicioController.
     *
     * @param nombre nombre del jugador.
     * @param numeroCPU cantidad de CPU.
     */
    public void iniciarPartida(String nombre, int numeroCPU) {

        juego = new Juego();

        juego.agregarJugador(new Jugador("Jugador"));

        for (int i = 1; i <= numeroCPU; i++) {

            juego.agregarJugador(new Jugador("CPU " + i));

        }

        juego.repartirInicial();

        juego.iniciarMesa();

        actualizarMesa();
        actualizarCartasJugador();


        // Mostrar únicamente las CPU seleccionadas

        cartaCPU1.setVisible(numeroCPU >= 1);
        cartaCPU1.setManaged(numeroCPU >= 1);

        cartaCPU2.setVisible(numeroCPU >= 2);
        cartaCPU2.setManaged(numeroCPU >= 2);

        cartaCPU3.setVisible(numeroCPU >= 3);
        cartaCPU3.setManaged(numeroCPU >= 3);

        lblTurno.setText("Turno: Jugador");

        System.out.println("Jugador: " + nombre);
        System.out.println("CPU: " + numeroCPU);
        System.out.println("Juego creado correctamente.");

    }

    private void iniciarTurno() {

        if (!juego.verificarTurno()) {

            verificarGanador();

            juego.siguienteTurno();

            iniciarTurno();

            return;

        }

        lblTurno.setText(
                "Turno: " +
                        juego.getJugadorActual().getNombre());

    }

    /**
     * Actualiza las cuatro cartas del jugador.
     */
    private void actualizarCartasJugador() {

        Jugador jugador = juego.getJugadores().get(0);

        if (jugador.getMano().size() > 0) {
            lblValor1.setText(obtenerValor(jugador.getMano().get(0)));
            lblPalo1.setText(obtenerPalo(jugador.getMano().get(0)));
        } else {
            lblValor1.setText("");
            lblPalo1.setText("");
        }

        if (jugador.getMano().size() > 1) {
            lblValor2.setText(obtenerValor(jugador.getMano().get(1)));
            lblPalo2.setText(obtenerPalo(jugador.getMano().get(1)));
        } else {
            lblValor2.setText("");
            lblPalo2.setText("");
        }

        if (jugador.getMano().size() > 2) {
            lblValor3.setText(obtenerValor(jugador.getMano().get(2)));
            lblPalo3.setText(obtenerPalo(jugador.getMano().get(2)));
        } else {
            lblValor3.setText("");
            lblPalo3.setText("");
        }

        if (jugador.getMano().size() > 3) {
            lblValor4.setText(obtenerValor(jugador.getMano().get(3)));
            lblPalo4.setText(obtenerPalo(jugador.getMano().get(3)));
        } else {
            lblValor4.setText("");
            lblPalo4.setText("");
        }
    }



    /**
     * Convierte el valor de la carta a texto.
     */
    private String obtenerValor(com.example.cincuentazo.model.Carta carta){

        switch (carta.getValor()){

            case A:
                return "A";

            case DOS:
                return "2";

            case TRES:
                return "3";

            case CUATRO:
                return "4";

            case CINCO:
                return "5";

            case SEIS:
                return "6";

            case SIETE:
                return "7";

            case OCHO:
                return "8";

            case NUEVE:
                return "9";

            case DIEZ:
                return "10";

            case J:
                return "J";

            case Q:
                return "Q";

            case K:
                return "K";

            default:
                return "";

        }

    }

    /**
     * Convierte el palo a su símbolo.
     */
    private String obtenerPalo(com.example.cincuentazo.model.Carta carta){

        switch (carta.getPalo()){

            case CORAZONES:
                return "♥";

            case DIAMANTES:
                return "♦";

            case TREBOLES:
                return "♣";

            case PICAS:
                return "♠";

            default:
                return "";

        }

    }

    /**
     * Actualiza la carta y la suma de la mesa.
     */
    private void actualizarMesa(){

        lblSuma.setText("SUMA ACTUAL: " + juego.getSumaMesa());

        lblValorMesa.setText(
                obtenerValor(juego.getMesa().getUltimaCarta()));

        lblPaloMesa.setText(
                obtenerPalo(juego.getMesa().getUltimaCarta()));

    }

    private void actualizarCPU() {

        if (juego.getJugadores().size() > 1) {

            cartaCPU1.setVisible(
                    !juego.getJugadores().get(1).isEliminado());

            cartaCPU1.setManaged(
                    !juego.getJugadores().get(1).isEliminado());

        }

        if (juego.getJugadores().size() > 2) {

            cartaCPU2.setVisible(
                    !juego.getJugadores().get(2).isEliminado());

            cartaCPU2.setManaged(
                    !juego.getJugadores().get(2).isEliminado());

        }

        if (juego.getJugadores().size() > 3) {

            cartaCPU3.setVisible(
                    !juego.getJugadores().get(3).isEliminado());

            cartaCPU3.setManaged(
                    !juego.getJugadores().get(3).isEliminado());

        }

    }

    /**
     * Ejecuta el turno de una CPU.
     */
    private void jugarCPU() {

        Jugador cpu = juego.getJugadorActual();
        if (cpu.isEliminado()) {

            juego.siguienteTurno();

            return;

        }

        System.out.println("--------------------------------");
        System.out.println("Turno de: " + cpu.getNombre());

        // Verificar si la CPU todavía puede jugar
        if (!juego.verificarTurno()) {

            System.out.println(cpu.getNombre() + " eliminado.");

            juego.eliminarJugador(cpu);

            actualizarCPU();

            verificarGanador();

            if (juegoTerminado) {
                return;
            }

            juego.siguienteTurno();

            return;
        }

        // Buscar una carta válida
        for (int i = 0; i < cpu.getMano().size(); i++) {

            try {
                juego.jugarCarta(i);
                actualizarMesa();

                System.out.println(cpu.getNombre()
                        + " intenta jugar la carta " + i);


                System.out.println(cpu.getNombre()
                        + " jugó correctamente.");

                System.out.println("Nueva suma: "
                        + juego.getSumaMesa());

                verificarGanador();

                if (juegoTerminado) {
                    return;
                }

                juego.siguienteTurno();

                return;

            }

            catch (NoHayJugadasException e) {

                System.out.println("La carta " + i
                        + " no sirve.");

            }
            catch (MazoVacioException e) {

                System.out.println(e.getMessage());

            }

        }

        // Si llegó aquí significa que no encontró ninguna carta válida
        System.out.println(cpu.getNombre()
                + " no tiene jugadas.");

        juego.eliminarJugador(cpu);
        actualizarCPU();

        verificarGanador();

        if (juegoTerminado) {
            return;
        }

        juego.siguienteTurno();

    }

    private void verificarGanador() {

        if (juegoTerminado) {
            return;
        }

        if (juego.verificarFinJuego()) {

            juegoTerminado = true;

            Alert alerta = new Alert(Alert.AlertType.INFORMATION);

            alerta.setTitle("Fin del juego");

            alerta.setHeaderText("Tenemos un ganador");

            alerta.setContentText(
                    "Ganador: "
                            + juego.obtenerGanador().getNombre());

            alerta.showAndWait();

            carta1.setDisable(true);
            carta2.setDisable(true);
            carta3.setDisable(true);
            carta4.setDisable(true);

        }

    }

    private void jugar(int posicion) {

        if (!juego.verificarTurno()) {

            System.out.println("Jugador eliminado.");

            juego.eliminarJugador(juego.getJugadorActual());

            verificarGanador();

            return;

        }

        try {

            System.out.println("--------------------------------");
            System.out.println("Turno de: Jugador");
            System.out.println("Jugador intenta jugar la carta " + posicion);

            juego.jugarCarta(posicion);

            System.out.println("Jugador jugó correctamente.");
            System.out.println("Nueva suma: " + juego.getSumaMesa());

            actualizarMesa();

            actualizarCartasJugador();

            verificarGanador();

            if (juegoTerminado) {
                return;
            }

            juego.siguienteTurno();

            lblTurno.setText(
                    "Turno: "
                            + juego.getJugadorActual().getNombre());

            CPUThread hiloCPU =
                    new CPUThread(this::ejecutarTurnoCPU);

            hiloCPU.start();

        }
        catch ( MazoVacioException e) {

            System.out.println(e.getMessage());

        }
        catch (NoHayJugadasException e) {

            System.out.println(e.getMessage());

        }

    }

    private void ejecutarTurnoCPU() {

        if (juegoTerminado) {

            return;

        }

        if (juego.getJugadorActual().getNombre().equals("Jugador")) {

            lblTurno.setText("Turno: Jugador");
            actualizarCartasJugador();

            return;

        }

        lblTurno.setText(
                "Turno: "
                        + juego.getJugadorActual().getNombre());
        AnimacionCPUThread animacion =
                new AnimacionCPUThread(
                        lblTurno,
                        juego.getJugadorActual().getNombre());

        animacion.start();

        CPUThread hilo = new CPUThread(() -> {

            jugarCPU();

            ejecutarTurnoCPU();

        });

        hilo.start();



    }



    /**
     * Carta 1.
     */
    @FXML
    public void jugarCarta1(MouseEvent event) {
        jugar(0);
    }

    /**
     * Carta 2.
     */
    @FXML
    public void jugarCarta2(MouseEvent event) {
        jugar(1);

    }

    /**
     * Carta 3.
     */
    @FXML
    public void jugarCarta3(MouseEvent event) {
        jugar(2);

    }

    /**
     * Carta 4.
     */
    @FXML
    public void jugarCarta4(MouseEvent event) {
        jugar(3);

    }

}