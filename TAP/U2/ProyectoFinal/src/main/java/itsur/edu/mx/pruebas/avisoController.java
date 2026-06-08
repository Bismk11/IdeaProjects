package itsur.edu.mx.pruebas;

import javafx.event.ActionEvent;
import javafx.stage.Stage;
/*
Luis Manuel Cárdenas Ibarra s22120144
Bismarck Rivera Zavala s22120167
*/
public class avisoController {
    public void cerrarVentana(ActionEvent event) {
        Stage stage = (Stage) ((javafx.scene.control.Button) event.getSource()).getScene().getWindow();

        stage.close();
    }
}
