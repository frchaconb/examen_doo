package cl.duoc.controller;

import cl.duoc.dao.OrdenDAO;
import cl.duoc.dao.OrdenMySQLDAO;
import cl.duoc.model.OrdenRecuperacion;
import cl.duoc.model.Resumible;
import cl.duoc.model.Solicitante;
import cl.duoc.repository.Navegador;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class MainController {

    @FXML
    private TableView<OrdenRecuperacion> tabla;
    @FXML
    private TableColumn<OrdenRecuperacion, Integer> colCodigo;
    @FXML
    private TableColumn<OrdenRecuperacion, String> colTipo;
    @FXML
    private TableColumn<OrdenRecuperacion, Solicitante> colSolicitante;
    @FXML
    private TableColumn<OrdenRecuperacion, String> colEstado;
    @FXML
    private TableColumn<Resumible, Double> colValor;

    @FXML
    protected void onSolicitud() {
        Navegador.navegar("test.fxml", "Registrar Solicitud");
    }                       //cambie el fxml ya que hice otro para testear es probable que lo mantengamos
    // completar metodos(botones)
    @FXML
    private void onEditar(){

    }

    @FXML
    private void onEliminar(){

    }
    public void initialize() {
        colCodigo.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getCodigo()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getDescripcion()));
        colSolicitante.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getSolicitante()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));
        colValor.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().calcularValor()));          //Revisar
        tabla.setPlaceholder(new Label("No hay Ordenes para mostrar."));
    }
}
