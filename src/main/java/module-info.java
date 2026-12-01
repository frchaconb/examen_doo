module cl.duoc.app {
    requires javafx.controls;
    requires javafx.fxml;


    opens cl.duoc.app to javafx.fxml;
    exports cl.duoc.app;
}