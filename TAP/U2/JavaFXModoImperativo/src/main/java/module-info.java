module mx.edu.itsur.javafxmodoimperativo {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens mx.edu.itsur.javafxmodoimperativo to javafx.fxml;
    exports mx.edu.itsur.javafxmodoimperativo;
}