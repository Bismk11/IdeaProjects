package mx.edu.itsur.javafxloginfxml;

//Bismarck Rivera Zavala
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        //IntelliJ
        //FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("login-view.fxml"));

        //Oracle
        Parent root = FXMLLoader.load(this.getClass().getResource("login-view.fxml"));

        //IntelliJ
        //Scene scene = new Scene(fxmlLoader.load(), 320, 240);

        //Oracle
        Scene scene = new Scene(root, 320, 240);

        stage.setTitle("Inicio de Sesión");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}