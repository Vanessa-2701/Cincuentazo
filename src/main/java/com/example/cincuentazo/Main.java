package com.example.cincuentazo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Clase principal del juego.
 *
 * @author Leidy Vanessa Ruano
 */
public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader fxmlLoader = new FXMLLoader(
                Main.class.getResource("/view/inicio.fxml"));

        Parent root = fxmlLoader.load();

        Scene scene = new Scene(root, 500, 660);

        stage.setTitle("Cincuentazo");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();

    }

    public static void main(String[] args) {

        launch();

    }

}