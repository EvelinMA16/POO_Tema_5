package com.evelinsystem.menuexcepciones.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class ArchivoController {

    @FXML
    private Label lblMensaje;

    @FXML
    private PasswordField pfarchivo;


    @FXML
    void Onagregar(ActionEvent event) throws Exception{
        //Excepcion
        try{
            String nombre = pfarchivo.getText();
            if(nombre.equals( "datos")){
                lblMensaje.setText(" Archivo encontrado");

            }else{
                throw  new Exception(" Archivo no encontrado")  ;
            }
        }  catch( Exception e){
            lblMensaje.setText("Error: No se encontro ningun archivo");
        }
    }
        @FXML
        void Onregresar(ActionEvent event)throws Exception {
            Parent root = FXMLLoader.load(getClass().getResource("/com/evelinsystem/menuExcepciones/menu-view.fxml"));
            Stage stage  = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));

        }
    }

