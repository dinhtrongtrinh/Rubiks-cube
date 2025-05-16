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

    opens cz.fel.cvut.sp_dinhtron to javafx.fxml;


    exports cz.fel.cvut.sp_dinhtron.backend;
    opens cz.fel.cvut.sp_dinhtron.backend to javafx.fxml;
    exports cz.fel.cvut.sp_dinhtron.frontend;
    opens cz.fel.cvut.sp_dinhtron.frontend to javafx.fxml;
    exports cz.fel.cvut.sp_dinhtron;
}
