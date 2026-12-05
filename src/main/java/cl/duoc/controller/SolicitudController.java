package cl.duoc.controller;

import cl.duoc.model.OrdenRecuperacion;
import cl.duoc.model.RecuperacionDisco;
import cl.duoc.repository.Navegador;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;

public class SolicitudController {

    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtSolicitante;
    @FXML private TextField txtEquipos;
    @FXML private TextField ;               //Faltan textfield por agregar
    @FXML private Button btnGuardar;
    @FXML private Button btnActualizar;
    @FXML private Button btnEditar;
    @FXML private Button btnEliminar;

    private OrdenRecuperacion enEdicion;  //Para editar un registro ya hecho

    @FXML
    public void onBack() {
        Navegador.navegar("main-view.fxml","Solicitudes");
    }

    @FXML
    private void initialize() {
        cmbTipo.setItems(FXCollections.observableArrayList(OrdenRecuperacion.)); //cambiar descripcion a tipo y hacer lo mismo que con estado?
        cmbTipo.valueProperty().addListener((obs,anterior,actual) -> actualizarCamposPorTipo());   //crear metodo
    }

    @FXML
    private void onGuardar() {
    }

    @FXML
    private void onActualizar() {
    }

    @FXML
    private void onEditar() {
    }

    @FXML
    private void onEliminar() {
    }

    // ------------------------- metodos de apoyo

    private void actualizarCamposPorTipo() {
        boolean esTipo1 = RecuperacionDisco.           // arreglar atributos
    }
}
