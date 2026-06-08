package itsur.edu.mx.pruebas;

import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;

import java.io.IOException;
/*
Luis Manuel Cárdenas Ibarra s22120144
Bismarck Rivera Zavala s22120167
*/
public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Parent root=FXMLLoader.load(
                this.getClass().getResource("Hello-view.fxml")
        );
        Scene scene = new Scene(fxmlLoader.load(), 1300, 700);
        stage.setTitle("Registro Docente");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
    public static void llenarcombo(ComboBox<String> llenarcombo, ObservableList<String> infocombo){
        llenarcombo.setItems(infocombo);
    }
}