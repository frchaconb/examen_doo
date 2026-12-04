package cl.duoc.controller;

import cl.duoc.repository.Navegador;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MainController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    protected void onSolicitud() {
        SolicitudController controller = Navegador.navegar("about-view.fxml","Registrar Solicitud");
    }
}
