package com.evelinsystem.menuexcepciones.controller;

import com.evelinsystem.menuexcepciones.MainApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MenuController {

    @FXML
    void OnTexto(ActionEvent event) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                MainApplication.class.getResource("texto-view.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load());

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow();

        stage.setTitle("Texto");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    void OnArchivo(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                MainApplication.class.getResource("archivo-view.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load());

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow();

        stage.setTitle("Texto");
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    void OnEdad(ActionEvent event) throws IOException{
        FXMLLoader fxmlLoader = new FXMLLoader(
                MainApplication.class.getResource("edad-view.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load());

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow();

        stage.setTitle("Texto");
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    void OnDivision(ActionEvent event)throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                MainApplication.class.getResource("division-view.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load());

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow();

        stage.setTitle("Texto");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    void OnCalificacion(ActionEvent event)throws IOException  {
        FXMLLoader fxmlLoader = new FXMLLoader(
                MainApplication.class.getResource("calificacion-view.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load());

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow();

        stage.setTitle("Texto");
        stage.setScene(scene);
        stage.show();
    }
}