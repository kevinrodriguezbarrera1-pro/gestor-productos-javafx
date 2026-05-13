module com.example.mi_primera_app {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.mi_primera_app to javafx.fxml;
    exports com.example.mi_primera_app;
}