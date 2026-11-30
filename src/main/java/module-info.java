module org.lawrence.bankapp {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires java.sql;

    opens org.lawrence.bankapp to javafx.fxml;
    exports org.lawrence.bankapp;
}