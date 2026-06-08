module mx.edu.itsur.javafxloginfxml {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens mx.edu.itsur.javafxloginfxml to javafx.fxml;
    exports mx.edu.itsur.javafxloginfxml;
}