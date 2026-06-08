package mx.edu.itsur.javafxmodoimperativo;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;

//@author Bismarck Rivera Zavala
public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        //Declarando Widgets
        Button boton = new Button();
        ImageView img = new ImageView(getClass().getResource("/imgs/NBA.png").toExternalForm());
        img.setPreserveRatio(true);
        img.setFitWidth(360);

        //Configurando Widgets
        boton.setGraphic(img);
        boton.setOnAction(infoEvento -> {
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Feliz");
            alerta.setHeaderText("Feliz día");
            alerta.setContentText("Feliz día de San Valentín");
            alerta.show();
            Timeline animation = new Timeline(
                new KeyFrame(Duration.seconds(0), new KeyValue(boton.translateXProperty(), 0)),
                new KeyFrame(Duration.seconds(1.5), new KeyValue(boton.translateXProperty(), 170)),
                new KeyFrame(Duration.seconds(2), new KeyValue(boton.translateXProperty(), 200))
            );
            animation.setAutoReverse(true);
            animation.setCycleCount(Animation.INDEFINITE);
            animation.play();
        }
        );

        //Armando GUI
        StackPane panel = new StackPane();
        panel.getChildren().add(boton);
        Scene escena = new Scene(panel, 400, 350);
        stage.setScene(escena);

        //Mostrando GUI
        stage.show();

    }

    public static void main(String[] args) {
        launch();
    }
}