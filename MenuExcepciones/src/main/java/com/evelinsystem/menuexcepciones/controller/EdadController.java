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

public class EdadController {

    @FXML
    private TextField tfEdad;

    @FXML
    private Label lblResultado;

    // Arreglo de edades
    int[] edades = {12, 15, 18, 20, 25};

    @FXML
    void onBuscar(ActionEvent event) {

        try {

            // Convertir texto a número
            int posicion = Integer.parseInt(tfEdad.getText());

            // Validar rango
            if (posicion < 0 || posicion >= edades.length) {

                lblResultado.setText("Error: posicion fuera del arreglo");
                return;
            }

            // Mostrar edad
            lblResultado.setText(
                    "Edad encontrada: " + edades[posicion]
            );

        } catch (ArrayIndexOutOfBoundsException ex) {

            lblResultado.setText(
                    "Intentaste acceder a una posicion invalida"
            );

        } catch (NumberFormatException ex) {

            lblResultado.setText(
                    "Ingresa solamente numeros"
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