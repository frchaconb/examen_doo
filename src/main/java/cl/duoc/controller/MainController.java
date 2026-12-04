package cl.duoc.controller;

import cl.duoc.dao.OrdenDAO;
import cl.duoc.dao.OrdenMySQLDAO;
import cl.duoc.repository.Navegador;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MainController {

    @FXML
    protected void onSolicitud() {
        Navegador.navegar("about-view.fxml","Registrar Solicitud");
    }

    public void initialize() {

    }
}
