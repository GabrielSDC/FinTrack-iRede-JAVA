module org.example.app {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;
    requires java.sql;

    opens org.example.app to javafx.fxml, javafx.base;
    opens org.example.controller to javafx.fxml, javafx.base;
    opens org.example.model to javafx.fxml, javafx.base;
    opens org.example.utils to javafx.base, javafx.fxml;
    exports org.example.app;
    exports org.example.utils;
}