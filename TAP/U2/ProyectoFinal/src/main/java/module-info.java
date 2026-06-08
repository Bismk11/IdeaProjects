module itsur.edu.mx.pruebas {
    requires javafx.controls;
    requires javafx.fxml;


    opens itsur.edu.mx.pruebas to javafx.fxml;
    exports itsur.edu.mx.pruebas;
}