package mx.edu.itsur.javafxloginfxml;

//Bismarck Rivera Zavala
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

public class LoginController {

    @FXML
    TextField txtUsername;
    @FXML
    PasswordField pwfPassword;
    @FXML
    Text lblRespuesta;

    public void onButtonEntrarClicked(ActionEvent actionEvent) {
        //TODO: Código para validar el Usuario y Contraseña
    String usuario = txtUsername.getText();
    String pass = pwfPassword.getText();

        if (usuario.equals("123") && pass.equals("123")){
            lblRespuesta.setText("Accediendo...");
        }
        else{
            lblRespuesta.setText("Usuario y/o contraseña incorrectos");
        }
    }
}
