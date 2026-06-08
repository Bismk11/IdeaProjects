package itsur.edu.mx.pruebas;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;

import static itsur.edu.mx.pruebas.HelloApplication.llenarcombo;
/*
Luis Manuel Cárdenas Ibarra s22120144
Bismarck Rivera Zavala s22120167
*/
public class HelloController {
    @FXML
    Button btnRegistrar, btnIngresar;
    @FXML
    Label lblWelcome,lblClave,lblInfo,lblDocente,
    lblAula,lblCarrera,lblMateria,lblAlumnos,lblSoftware;
    @FXML
    TextField txtClave,txtAlumnos;
    @FXML
    ComboBox cbxAula,cbxCarrera,cbxMateria;
    @FXML
    ImageView imgCodeBlocks, imgIntellij, imgMySQL,imgArduino,
    imgGeogebra, imgPacketTracer, imgNetbeans,imgVirtualBox,imgPseInt,imgVisualStudio;
    @FXML
    CheckBox chbCodeBlocks,chbIntellij, chbMySQL, chbArduino,chbGeogebra,chbPacketTracer,
            chbNetBeans,chbVirtualBox,chbPseInt,chbVisualStudio;
    public void Ingresar(ActionEvent actionEvent) {
        String nombre="Luis Manuel Cárdenas Ibarra";
        if (txtClave.getText().equals("s22120144")){
            lblInfo.setVisible(true);
            lblDocente.setVisible(true);
            lblDocente.setText("Bienvenido "+nombre);
            lblAula.setVisible(true);
            lblCarrera.setVisible(true);
            lblMateria.setVisible(true);
            lblAlumnos.setVisible(true);
            lblSoftware.setVisible(true);
            txtAlumnos.setVisible(true);
            cbxAula.setVisible(true);
            cbxCarrera.setVisible(true);
            cbxMateria.setVisible(true);
            btnRegistrar.setVisible(true);
            imgCodeBlocks.setVisible(true);
            imgIntellij.setVisible(true);
            imgMySQL.setVisible(true);
            imgArduino.setVisible(true);
            imgGeogebra.setVisible(true);
            imgPacketTracer.setVisible(true);
            imgNetbeans.setVisible(true);
            imgVirtualBox.setVisible(true);
            imgPseInt.setVisible(true);
            imgVisualStudio.setVisible(true);
            chbCodeBlocks.setVisible(true);
            chbIntellij.setVisible(true);
            chbMySQL.setVisible(true);
            chbArduino.setVisible(true);
            chbGeogebra.setVisible(true);
            chbPacketTracer.setVisible(true);
            chbNetBeans.setVisible(true);
            chbVirtualBox.setVisible(true);
            chbPseInt.setVisible(true);
            chbVisualStudio.setVisible(true);
            //panel registro
            btnIngresar.setVisible(false);
            lblWelcome.setVisible(false);
            lblClave.setVisible(false);
            txtClave.setVisible(false);
        }
    }

    public void volver(ActionEvent actionEvent) throws IOException {
        lblInfo.setVisible(false);
        lblDocente.setVisible(false);
        lblAula.setVisible(false);
        lblCarrera.setVisible(false);
        lblMateria.setVisible(false);
        lblAlumnos.setVisible(false);
        lblSoftware.setVisible(false);
        txtAlumnos.setVisible(false);
        cbxAula.setVisible(false);
        cbxCarrera.setVisible(false);
        cbxMateria.setVisible(false);
        btnRegistrar.setVisible(false);
        imgCodeBlocks.setVisible(false);
        imgIntellij.setVisible(false);
        imgMySQL.setVisible(false);
        imgArduino.setVisible(false);
        imgGeogebra.setVisible(false);
        imgPacketTracer.setVisible(false);
        imgNetbeans.setVisible(false);
        imgVirtualBox.setVisible(false);
        imgPseInt.setVisible(false);
        imgVisualStudio.setVisible(false);
        chbCodeBlocks.setVisible(false);
        chbIntellij.setVisible(false);
        chbMySQL.setVisible(false);
        chbArduino.setVisible(false);
        chbGeogebra.setVisible(false);
        chbPacketTracer.setVisible(false);
        chbNetBeans.setVisible(false);
        chbVirtualBox.setVisible(false);
        chbPseInt.setVisible(false);
        chbVisualStudio.setVisible(false);
        //panel registro
        btnIngresar.setVisible(true);
        lblWelcome.setVisible(true);
        lblClave.setVisible(true);
        txtClave.setVisible(true);
        txtClave.setText(null);
        Parent root = FXMLLoader.load(getClass().getResource("aviso.fxml"));
        Scene scene = new Scene(root, 300, 100);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.show();
    }
    ObservableList<String> Aulas= FXCollections.observableArrayList("AT1","AT2","AT3","AT4","AT5");
    public void aulas(Event event) {
        llenarcombo(cbxAula,Aulas);
    }
    ObservableList<String> Carreras= FXCollections.observableArrayList("Sistemas Computacionales","Sistemas Automotrices",
            "Electrónica","Gestión Empresarial","Industrial","Ambiental","Gatronomia");
    public void carrera(Event event) {llenarcombo(cbxCarrera,Carreras);}
    ObservableList<String> Materia= FXCollections.observableArrayList("Administración de Bases de Datos",
            "Administración de Redes", "Álgebra Lineal",
            "Arquitectura de Computadoras", "Cálculo Diferencial", "Cálculo Integral",
            "Cálculo Vectorial", "Comprensión Lectora", "Conmutación y Enrutamiento de Redes de Datos",
            "Contabilidad Financiera", "Cultura Empresarial", "Desarrollo Sustentable",
            "Ecuaciones Diferenciales", "Estructura de Datos", "Física General",
            "Form. y eval. de proy. de inv.", "Fundamentos de Bases de Datos", "Fundamentos de Ingeniería de Software",
            "Fundamentos de Investigación", "Fundamentos de Programación", "Fundamentos de Telecomunicaciones",
            "Gestión de Proyectos de Software", "Graficación", "Ingeniería de Software",
            "Inteligencia Artificial", "Internet de las Cosas", "Investigación de Operaciones",
            "Lenguaje de Interfaz", "Lenguaje y Autómatas I", "Lenguajes y Autómatas II",
            "Lógica Matemática", "Matemáticas Discretas", "Métodos Numéricos",
            "Precálculo", "Principios Eléctricos y Aplicaciones Digitales", "Probabilidad y Estadística",
            "Programación Lógica y Funcional", "Programación Móvil I", "Programación Móvil II",
            "Programación Orientada a Objetos", "Programación Web", "Programación Web II",
            "Programación Web III", "Química", "Redes de Computadoras", "Simulación",
            "Sistemas Operativos", "Sistemas Programables ","Taller de Administración",
            "Taller de Bases de Datos", "Taller de Ética", "Taller de Investigación I",
            "Taller de Investigación II", "Taller de Sistemas Operativos", "Tópicos Avanzados de Programación");
    public void materia(Event event) {llenarcombo(cbxMateria,Materia);}
}