module cl.duoc.repository {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens cl.duoc.repository to javafx.fxml;
    exports cl.duoc.repository;
    exports cl.duoc.controller;
    opens cl.duoc.controller to javafx.fxml;
    exports cl.duoc;
    opens cl.duoc to javafx.fxml;
}