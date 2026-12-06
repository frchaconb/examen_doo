package cl.duoc.controller;

import cl.duoc.dao.OrdenDAO;
import cl.duoc.dao.OrdenMySQLDAO;
import cl.duoc.model.*;
import cl.duoc.model.OrdenRecuperacion;
import cl.duoc.model.RecuperacionDisco;
import cl.duoc.model.RecuperacionMemoria;
import cl.duoc.model.Solicitante;
import cl.duoc.repository.Navegador;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.w3c.dom.Text;

public class SolicitudController {

    @FXML
    private ComboBox<String> cmbTipo;
    @FXML
    private TextField txtCodigo;
    @FXML
    private TextField txtSolicitante;
    @FXML
    private TextField txtEquipos;
    @FXML
    private TextField txtDescripcion;
    @FXML
    private TextField txtGigabytes;
    @FXML
    private TextField txtCodigoSolicitante;
    @FXML
    private TextField txtCorreo;

    @FXML
    private ComboBox<String> cmbPrioridad;
    @FXML
    private ComboBox<String> cmbMedio;
    @FXML
    private ComboBox<String> cmbEntrega;

    @FXML
    private Button btnGuardar;
    @FXML
    private Button btnActualizar;
    @FXML
    private Label lblMensaje;

    private final OrdenDAO dao = new OrdenMySQLDAO();
    private OrdenRecuperacion enEdicion;  //Para editar un registro ya hecho

    @FXML
    public void onBack() {
        Navegador.navegar("main-view.fxml", "Solicitudes");
    }

    @FXML
    private void initialize() {
        cmbTipo.setItems(FXCollections.observableArrayList("Recuperacion de Disco", "Recuperacion de Memoria")); // cmb corregido
        cmbPrioridad.setItems(FXCollections.observableArrayList("Normal", "Urgente"));
        cmbMedio.setItems(FXCollections.observableArrayList("USB", "SD"));
        cmbEntrega.setItems(FXCollections.observableArrayList(RecuperacionMemoria.getEntregaOpciones()));
        cmbTipo.valueProperty().addListener((obs, anterior, actual) -> actualizarCamposPorTipo());
        btnActualizar.setDisable(true);
        actualizarCamposPorTipo();
    }

    //crear metodos
    public void cargarParaEditar(OrdenRecuperacion orden) {
        enEdicion = orden;
        txtCodigo.setText(String.valueOf(orden.getCodigo()));
        txtCodigo.setDisable(true);
        txtDescripcion.setText(orden.getDescripcion());
        txtEquipos.setText(String.valueOf(orden.getCantidadEquipos()));
        txtSolicitante.setText(orden.getSolicitante().getNombre());
        txtCodigoSolicitante.setText(String.valueOf(orden.getSolicitante().getCodigoSoli()));
        txtCorreo.setText(orden.getSolicitante().getCorreo());
        if (orden instanceof RecuperacionDisco d) {
            cmbTipo.setValue("Recuperación de Disco");
            txtGigabytes.setText(String.valueOf(d.getGigabytes()));
            cmbPrioridad.setValue(d.getPrioridad());
        } else if (orden instanceof RecuperacionMemoria m) {
            cmbTipo.setValue("Recuperación de Memoria");
            cmbMedio.setValue(m.getMedio());
            cmbEntrega.setValue(m.getEntrega());
        }
        btnGuardar.setDisable(true);
        btnActualizar.setDisable(false);
        mostrarExito("Editando orden " + orden.getCodigo() + ". Modifica los datos y pulsa Actualizar.");
    }

    private OrdenRecuperacion construirOrden() {
        int codigo = entero(txtCodigo.getText(), "Código de orden");
        int cantidad = entero(txtEquipos.getText(), "Cantidad de equipos");
        int codigoSoli = entero(txtCodigoSolicitante.getText(), "Código de solicitante");
        if (codigo < 1 || codigo > 9999)
            throw new IllegalArgumentException("El código debe estar entre 1 y 9999 (REC-0001 a REC-9999).");
        if (codigoSoli < 1 || codigoSoli > 9999)
            throw new IllegalArgumentException("El código del solicitante debe estar entre 1 y 9999 (ENT-0001 a ENT-9999).");
        if (cantidad < 1 || cantidad > 100)
            throw new IllegalArgumentException("La cantidad de equipos debe estar entre 1 y 100.");
        String descripcion = requerido(txtDescripcion.getText(), "Descripción");
        Solicitante solicitante = new Solicitante(codigoSoli, requerido(txtSolicitante.getText(), "Nombre del solicitante"), requerido(txtCorreo.getText(), "Correo"));
        solicitante.setNombre(solicitante.getNombre());
        solicitante.setCorreo(solicitante.getCorreo());
        String tipo = cmbTipo.getValue();
        if (tipo == null) throw new IllegalArgumentException("Selecciona un tipo de recuperación.");
        String estado = enEdicion == null ? "Pendiente" : enEdicion.getEstado();
        if ("Recuperación de Disco".equals(tipo)) {
            int gb = entero(txtGigabytes.getText(), "Gigabytes");
            if (gb < 1 || gb > 500) throw new IllegalArgumentException("Los gigabytes deben estar entre 1 y 500.");
            RecuperacionDisco d = new RecuperacionDisco(codigo, descripcion, cantidad, estado, solicitante, gb, requerido(cmbPrioridad.getValue(), "Prioridad"));
            d.setPrioridad(d.getPrioridad());
            return d;
        }
        RecuperacionMemoria m = new RecuperacionMemoria(codigo, descripcion, cantidad, estado, solicitante,
                requerido(cmbMedio.getValue(), "Medio"), requerido(cmbEntrega.getValue(), "Entrega"));
        m.setMedio(m.getMedio());
        m.setEntrega(m.getEntrega());
        return m;
    }

    private void limpiarFormulario() {
        txtCodigo.clear();
        txtCodigo.setDisable(false);
        txtSolicitante.clear();
        txtCodigoSolicitante.clear();
        txtCorreo.clear();
        txtEquipos.clear();
        txtDescripcion.clear();
        txtGigabytes.clear();
        cmbTipo.getSelectionModel().clearSelection();
        cmbPrioridad.getSelectionModel().clearSelection();
        cmbMedio.getSelectionModel().clearSelection();
        cmbEntrega.getSelectionModel().clearSelection();
        enEdicion = null;
        btnGuardar.setDisable(false);
        btnActualizar.setDisable(true);
        actualizarCamposPorTipo();
    }
    @FXML
    private void onGuardar(){
        limpiarMensaje();
        try {
            OrdenRecuperacion orden = construirOrden();
            dao.guardar(orden);
            limpiarFormulario();
            mostrarExito("Orden registrada correctamente. Código: REC-" + String.format("%04d", orden.getCodigo()));
        } catch (RuntimeException e) {
            mostrarError(mensaje(e)); // no tengo idea porque da error aqui xd
        }
    }


    @FXML
    private void onActualizar() {
        limpiarMensaje();
        try {
            OrdenRecuperacion actualizada = construirOrden();
            dao.actualizar(actualizada);
            limpiarFormulario();
            mostrarExito("Orden actualizada correctamente.");
        } catch (RuntimeException e) {
            mostrarError(mensaje(e)); // aqui igual
        }
    }
    // metodos de apoyo agregados

    private void mostrarError(String mensaje) {
        lblMensaje.setText(mensaje);
    }
    private void mostrarExito(String mensaje) {
        lblMensaje.setText(mensaje);
    }
    private void limpiarMensaje() {
        lblMensaje.setText("");
    }
    private int entero(String valor, String campo) {
        if (valor == null || valor.isBlank())              // Metodo ayuda verificacion
            throw new IllegalArgumentException("El campo " + campo + " no puede estar vacío.");
        try {
            return Integer.parseInt(valor.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El campo " + campo + " debe ser un número entero.");
        }
    }
    private String requerido(String valor, String campo) {
        if (valor == null || valor.isBlank())
            throw new IllegalArgumentException("El campo " + campo + " no puede estar vacío.");
        return valor.trim();
    }


    private void actualizarCamposPorTipo() {
        boolean disco = "Recuperacion de Disco".equals(cmbTipo.getValue());
        boolean memoria = "Recuperacion de Memorioa".equals(cmbTipo.getValue());
        txtGigabytes.setDisable((!disco));
        cmbPrioridad.setDisable((!disco));
        cmbMedio.setDisable(!memoria);
        cmbEntrega.setDisable(!memoria);
        if (!disco) {
            txtGigabytes.clear();
            cmbPrioridad.getSelectionModel().clearSelection();
        }
        if (!memoria) {
            cmbMedio.getSelectionModel().clearSelection();
            cmbEntrega.getSelectionModel().clearSelection();
        }
    }
}
