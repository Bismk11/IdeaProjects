module mx.edu.itsur.javafxloginimperativo {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens mx.edu.itsur.javafxloginimperativo to javafx.fxml;
    exports mx.edu.itsur.javafxloginimperativo;
}