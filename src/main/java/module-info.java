module com.example.sp_dinhtron {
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
    requires java.desktop;

    opens com.example.sp_dinhtron to javafx.fxml;


    exports com.example.sp_dinhtron.BackEnd;
    opens com.example.sp_dinhtron.BackEnd to javafx.fxml;
    exports com.example.sp_dinhtron.FrontEnd;
    opens com.example.sp_dinhtron.FrontEnd to javafx.fxml;
    exports com.example.sp_dinhtron;
    /*
    exports com.example.sp_dinhtron.FrontEnd;
    opens com.example.sp_dinhtron.FrontEnd to javafx.fxml;

     */
}