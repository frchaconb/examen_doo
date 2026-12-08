package cl.duoc.controller;

import cl.duoc.dao.OrdenDAO;
import cl.duoc.dao.OrdenMySQLDAO;
import cl.duoc.model.OrdenRecuperacion;
import cl.duoc.model.RecuperacionDisco;
import cl.duoc.model.Resumible;
import cl.duoc.model.Solicitante;
import cl.duoc.repository.Navegador;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class MainController {

    @FXML
    private TableView<OrdenRecuperacion> tabla;
    @FXML
    private TableColumn<OrdenRecuperacion, String> colCodigo;
    @FXML
    private TableColumn<OrdenRecuperacion, String> colTipo;
    @FXML
    private TableColumn<OrdenRecuperacion, String> colSolicitante;
    @FXML
    private TableColumn<OrdenRecuperacion, String> colEstado;
    @FXML
    private TableColumn<OrdenRecuperacion, Double> colValor;
    @FXML
    private Label lblMensaje;

    private final OrdenDAO dao = new OrdenMySQLDAO();

    @FXML
    protected void onSolicitud() {
        Navegador.navegar("test.fxml", "Registrar Solicitud");
    }                       //cambie el fxml ya que hice otro para testear es probable que lo mantengamos

    // completar metodos(botones)
    @FXML
    private void onEditar(){
        try {
            OrdenRecuperacion seleccionada = tabla.getSelectionModel().getSelectedItem();
            if (seleccionada == null) {
                informar("Selecciona una orden de la tabla para editar.");
                return;
            }
            SolicitudController controller = Navegador.navegar("test.fxml", "Editar Solicitud");
            controller.cargarParaEditar(seleccionada);
        }catch(Exception e){
            error(e);
        }
    }

    @FXML
    private void onEliminar(){

        try {
            OrdenRecuperacion seleccionada = tabla.getSelectionModel().getSelectedItem();
            if (seleccionada == null){
                throw new IllegalArgumentException("Seleccione una orden para eliminar");
            }
            dao.eliminar(seleccionada.getCodigo());

            cargar();
            lblMensaje.setText("Registro eliminado");
        } catch (Exception e) {
            error(e);
        }
    }
    public void initialize() {
        colCodigo.setCellValueFactory(c -> new SimpleStringProperty("REC-" + String.format("%04d", c.getValue().getCodigo())));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue() instanceof RecuperacionDisco ? "Recuperación de Disco" : "Recuperación de Memoria"));
        colSolicitante.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getSolicitante().getNombre()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));
        colValor.setCellValueFactory(c -> new SimpleDoubleProperty(((Resumible) c.getValue()).calcularValor()).asObject());
        tabla.setPlaceholder(new Label("No hay órdenes para mostrar."));
        cargar();
    }
    //metodo para mensaje
    private void informar(String mensaje){
        if(lblMensaje != null){
            lblMensaje.setText(mensaje);
        }
    }
    //metodo para cargar ordenes desde el dao
    private void cargar() {
        try{
            tabla.setItems(FXCollections.observableArrayList(dao.listar()));
            informar("Ordenes cargadas correctamente");
        }catch(Exception e){
            error(e);
        }
    }
    //metodo para mostar errores
    private void error(Exception e){
        String mensaje = e.getMessage() != null ? e.getMessage(): "Ha ocurrido un error inesperado";
        informar("Error: "+ mensaje);
        new Alert(Alert.AlertType.ERROR,mensaje).showAndWait();
    }
}
