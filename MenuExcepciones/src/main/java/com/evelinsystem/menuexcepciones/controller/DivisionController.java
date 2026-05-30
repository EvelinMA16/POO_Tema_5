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

public class DivisionController {

    @FXML
    private Label lblresultado;

    @FXML
    private TextField tfnumero1;

    @FXML
    private TextField tfnumero2;

    @FXML
    void Onagregar(ActionEvent event) {
        //Excepcion
        try{
            int numero1= Integer.parseInt(tfnumero1.getText());
            int numero2= Integer.parseInt(tfnumero2.getText());
            int resultado = numero1/numero2;
            lblresultado.setText( " El resultado es : " + resultado);

        }
        catch (NumberFormatException e){
            lblresultado.setText( "Ingresa solo numeros");
        }catch ( Exception e){
            lblresultado.setText( "No se puede dividir por cero");
        }
    }
    @FXML
    void Onregresar(ActionEvent event)throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/evelinsystem/menuExcepciones/menu-view.fxml"));
        Stage stage  = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));

    }
}
