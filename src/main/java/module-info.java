module cl.duoc.repository {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cl.duoc.repository to javafx.fxml;
    opens cl.duoc.controller to javafx.fxml;
    opens cl.duoc.model to javafx.base, javafx.fxml;
    opens cl.duoc to javafx.fxml;

    exports cl.duoc.repository;
    exports cl.duoc.controller;
    exports cl.duoc.model;
    exports cl.duoc;
}