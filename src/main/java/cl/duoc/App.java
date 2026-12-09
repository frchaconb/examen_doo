package cl.duoc;

import cl.duoc.controller.MainController;
import cl.duoc.repository.Navegador;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Navegador.setStage(stage);
        FXMLLoader loader = new FXMLLoader(App.class.getResource("view/main-view.fxml"));
        Scene scene = new Scene(loader.load());
        MainController controlador = Navegador.navegar("main-view.fxml","Ordenes");
        scene.getStylesheets().add(App.class.getResource("view/estilo.css").toExternalForm());
        stage.show();
    }
}
