module com.example.librerias {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.kordamp.bootstrapfx.core;
    requires org.kordamp.ikonli.core;
    requires org.kordamp.ikonli.javafx;
    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;

    opens com.example.librerias to javafx.fxml;
    exports com.example.librerias;
}