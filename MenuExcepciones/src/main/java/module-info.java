module com.evelinsystem.menuexcepciones {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.evelinsystem.menuexcepciones to javafx.fxml;
    exports com.evelinsystem.menuexcepciones;

    opens com.evelinsystem.menuexcepciones.controller to javafx.fxml;
}