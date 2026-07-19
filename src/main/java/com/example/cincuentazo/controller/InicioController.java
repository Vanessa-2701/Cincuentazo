package com.example.cincuentazo.controller;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;

/**
 * Controlador ´para la vista inicial
 * Esta clase maneja la interaccion del usuario en la ppantalla
 */

public class InicioController {

    @FXML
    private TextField txtNombre;

    @FXML
    private ToggleGroup grupoCPU;

    @FXML
    private RadioButton rb1;

    @FXML
    private RadioButton rb2;

    @FXML
    private RadioButton rb3;


    /**
     * Este método se ejecuta cuando el jugador hace clic en el botón de inicio.
     *
     */
    @FXML
    public void iniciarJuego(ActionEvent event) throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/view/juego.fxml"));

        Parent root = loader.load();

        JuegoController controller = loader.getController();

        String nombre = txtNombre.getText();

        int numeroCPU = 1;

        if(rb2.isSelected()){

            numeroCPU = 2;

        }

        if(rb3.isSelected()){

            numeroCPU = 3;

        }

        controller.iniciarPartida(nombre, numeroCPU);


        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        Scene scene = new Scene(root, 500, 600);

        stage.setScene(scene);

        stage.show();
    }
}