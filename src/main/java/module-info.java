module com.example.sp_dinhtron {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;
    requires javafx.swing; // <- přidej toto

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;
    requires java.desktop;
    requires java.logging;

    opens com.example.sp_dinhtron to javafx.fxml;


    exports com.example.sp_dinhtron.backend;
    opens com.example.sp_dinhtron.backend to javafx.fxml;
    exports com.example.sp_dinhtron.frontend;
    opens com.example.sp_dinhtron.frontend to javafx.fxml;
    exports com.example.sp_dinhtron;
}
