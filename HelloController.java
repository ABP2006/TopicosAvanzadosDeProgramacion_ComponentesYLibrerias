package com.example.librerias;

import com.dlsc.formsfx.model.structure.*;
import com.dlsc.formsfx.model.validators.RegexValidator;
import com.dlsc.formsfx.view.renderer.FormRenderer;
import javafx.beans.property.*;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.controlsfx.control.Notifications;
import org.kordamp.ikonli.javafx.FontIcon;

public class HelloController {

    @FXML private VBox formContainer;
    @FXML private Label statusLabel;
    @FXML private HBox iconBar;

    private final StringProperty nombreProp = new SimpleStringProperty(""); // Propiedades del formulario
    private final StringProperty emailProp  = new SimpleStringProperty("");
    private final IntegerProperty edadProp  = new SimpleIntegerProperty(18);

    private Form form; // Referencia al Form para poder resetearlo

    @FXML
    public void initialize() {
        setupIkonli();
        setupFormsFX();
    }

    private void setupIkonli() {
        FontIcon homeIcon  = new FontIcon("fas-home");
        homeIcon.setIconSize(22);

        FontIcon userIcon  = new FontIcon("fas-user");
        userIcon.setIconSize(22);

        FontIcon emailIcon = new FontIcon("fas-envelope");
        emailIcon.setIconSize(22);

        iconBar.getChildren().addAll(homeIcon, userIcon, emailIcon);
    }

    private void setupFormsFX() {
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"; // Regex que acepta mayúsculas y minúsculas

        form = Form.of(
                Group.of(
                        Field.ofStringType(nombreProp)
                                .label("Nombre Completo")
                                .placeholder("Ej. Juan Pérez")
                                .required("El nombre es obligatorio"),
                        Field.ofStringType(emailProp)
                                .label("Correo Electrónico")
                                .placeholder("usuario@correo.com")
                                .validate(RegexValidator.forPattern(emailRegex, "Correo no válido")),
                        Field.ofIntegerType(edadProp)
                                .label("Edad")
                )
        ).title("Registro de Usuario");

        FormRenderer renderer = new FormRenderer(form);
        formContainer.getChildren().add(renderer);
    }

    @FXML
    private void handleGuardar() {
        Notifications.create()
                .title("Registro Exitoso")
                .text("Usuario guardado: " + nombreProp.get())
                .showInformation();

        statusLabel.setText("✔ Guardado: " + nombreProp.get());
    }

    @FXML
    private void handleLimpiar() {
        nombreProp.set(""); // Resetear propiedades
        emailProp.set("");
        edadProp.set(18);

        form.reset(); // Resetear el estado visual del formulario

        statusLabel.setText("Formulario limpiado.");
    }
}