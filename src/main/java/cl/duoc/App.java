package cl.duoc;

import cl.duoc.controller.MainController;
import cl.duoc.repository.Navegador;
import javafx.application.Application;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Navegador.setStage(stage);
        stage.setMinHeight(600);
        stage.setMinWidth(800);

        MainController controlador = Navegador.navegar("hello-view.fxml","Ordenes");
        stage.show();
    }
}
