package cl.duoc.controller;

import cl.duoc.repository.Navegador;
import javafx.fxml.FXML;

public class SolicitudController {

    @FXML
    public void onBack() {
        Navegador.navegar("hello-view.fxml","Solicitudes");
    }
}
