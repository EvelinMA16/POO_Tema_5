package com.evelinsystem.menuexcepciones.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class CalificacionController {

    @FXML
    private TextField tfPosicion;

    @FXML
    private Label lblResultado;

    // Arreglo de calificaciones
    double[] calificaciones = {9.5, 8.0, 7.5, 10.0, 6.8};

    @FXML
    void onConsultar(ActionEvent event) {

        try {

            int posicion = Integer.parseInt(tfPosicion.getText());

            // Validar posición
            if (posicion < 0 || posicion >= calificaciones.length) {

                throw new ArrayIndexOutOfBoundsException();
            }

            lblResultado.setText(
                    "Calificacion: " + calificaciones[posicion]
            );

        } catch (NumberFormatException ex) {

            lblResultado.setText(
                    "Debes escribir un numero"
            );

        } catch (ArrayIndexOutOfBoundsException ex) {

            lblResultado.setText(
                    "La posicion no existe"
            );
        }
    }
    @FXML
    void Onregresar(ActionEvent event)throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/evelinsystem/menuExcepciones/menu-view.fxml"));
        Stage stage  = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));

    }
}