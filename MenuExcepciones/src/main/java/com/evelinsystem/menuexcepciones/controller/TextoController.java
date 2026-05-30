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

public class TextoController {

    @FXML
    private Label lblresultado;

    @FXML
    private TextField tftexto;

    @FXML
    void OnValidar(ActionEvent event) {

        //excepcion
        try{
            String texto = tftexto.getText();
            if (texto.matches(".*\\d.*")){
                throw new Exception( "ingresa solo texto");
            }
            lblresultado.setText("Texto valido");
        }
        catch (Exception e){
            lblresultado.setText(e.getMessage());
        }

    }
    //on regresar
    @FXML
    void Onregresar(ActionEvent event)throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/evelinsystem/menuExcepciones/menu-view.fxml"));
        Stage stage  = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));

    }

}
