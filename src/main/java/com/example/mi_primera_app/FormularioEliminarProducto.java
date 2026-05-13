package com.example.mi_primera_app;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class FormularioEliminarProducto extends Stage {
    private ProductoServicio servicio;
    public FormularioEliminarProducto(ProductoServicio servicio){
        this.servicio = servicio;

        setTitle("Eliminar Producto");

        //Campos y labels
        TextField campoNombre = new TextField();
        campoNombre.setPromptText("Ingresa el nombre");
        campoNombre.setPrefWidth(200);

        Button botonEliminar = new Button("Eliminar");

        //Diseño CSS del botón y del campo
        botonEliminar.getStyleClass().add("boton-eliminar");
        campoNombre.getStyleClass().add("tetx-field");

        botonEliminar.setOnAction(e->{
            try {
                servicio.eliminar(campoNombre.getText());
                close();
            } catch (ProductoNoEncontradoException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText(ex.getMessage());
                alert.show();
            }
            campoNombre.clear();
        });

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));

        grid.add(campoNombre,0,0);
        grid.add(botonEliminar,1,0);

        Scene scene = new Scene(grid,350,200);
        scene.getStylesheets().add(getClass().getResource("/com/example/mi_primera_app/estilos.css").toExternalForm());
        setScene(scene);
    }
}