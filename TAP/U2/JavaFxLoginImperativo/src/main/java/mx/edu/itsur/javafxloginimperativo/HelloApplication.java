package mx.edu.itsur.javafxloginimperativo;

//Bismarck Rivera Zavala
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.*;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        //Declaración de Variables
        GridPane grid = new GridPane();
        TextField userTextField = new TextField();
        Label userName = new Label("User Name:");
        Text scenetitle = new Text("Welcome!");
        Label pw = new Label("Password:");
        PasswordField pwBox = new PasswordField();
        HBox hbBtn = new HBox(10);
        Button btn = new Button("Sign in");
        Text actionTarget = new Text();

        //Configuración de Widgets
        scenetitle.setFont(Font.font("Tahoma", FontWeight.NORMAL, 20));
        scenetitle.setId("sceneTitle");
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));
        hbBtn.setAlignment(Pos.BOTTOM_RIGHT);
        actionTarget.setText("Accede para continuar");
        btn.setOnAction(
                e -> {
                    String user = userTextField.getText();
                    String pw1 = pwBox.getText();
                    if(user.equals("123") && pw1.equals("123")){
                        actionTarget.setText("Bienvenido: " + user + "!");
                    }else {
                        actionTarget.setText("Usuario Incorrecto!");
                    }

                }


        );

        //Construcción de la GUI
        grid.add(scenetitle, 0, 0, 2, 1);
        grid.add(userName, 0, 1);
        grid.add(userTextField, 1, 1);
        grid.add(pw, 0, 2);
        grid.add(pwBox, 1, 2);
        grid.add(hbBtn,1,4);
        hbBtn.getChildren().add(btn);
        Scene scene = new Scene(grid,300,275);
        stage.setScene(scene);
        grid.add(actionTarget,1,6);

        //Vincular el 'StyleSheets' con las escenas
        scene.getStylesheets().add(
                HelloApplication.class.getResource("hello-style.css").toExternalForm()
        );

        //Hacer el 'stage' visible
        stage.show();

    }

    public static void main(String[] args) {
        launch();
    }
}