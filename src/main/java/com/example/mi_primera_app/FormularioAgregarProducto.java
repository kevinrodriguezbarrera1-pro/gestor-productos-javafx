package com.example.mi_primera_app;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class FormularioAgregarProducto extends Stage {
    private ProductoServicio servicio;
    public FormularioAgregarProducto(ProductoServicio servicio){
        this.servicio = servicio;
        //Titulo de la ventana
        setTitle("Agregar Producto");
        //Botón
        Button botonAgregar = new Button("Agregar");

        //Campos de texto y Labels
        Label etiquetaNombre = new Label("Ingrese el nombre: ");
        TextField campoNombre = new TextField();
        campoNombre.setPromptText("Ingrese el nombre.");
        campoNombre.setPrefWidth(200);
        Label etiquetaPrecio = new Label("Ingrese el precio: ");
        TextField campoPrecio = new TextField();
        campoPrecio.setPromptText("Ingrese el precio");
        campoPrecio.setPrefWidth(200);
        Label etiquetaCategoria = new Label("Ingrese la categoria: ");
        TextField campoCategoria = new TextField();
        campoCategoria.setPromptText("Ingrese la categoría");
        campoCategoria.setPrefWidth(200);

        //Diseño CSS del botón, de campos de texto y labels
        botonAgregar.getStyleClass().add("boton-agregar");
        etiquetaNombre.getStyleClass().add("label");
        campoNombre.getStyleClass().add("text-field");
        etiquetaPrecio.getStyleClass().add("label");
        campoPrecio.getStyleClass().add("text-field");
        etiquetaCategoria.getStyleClass().add("label");
        campoCategoria.getStyleClass().add("text-field");


        botonAgregar.setOnAction(e -> {
            try {
                String nombre = campoNombre.getText();
                Double precio = Double.parseDouble(campoPrecio.getText());
                String categoria = campoCategoria.getText();
                servicio.registrar(new Producto(nombre,precio,categoria));
                close();//Cerrar el formulario después de registrar
            } catch (NumberFormatException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Error: El precio debe ser un número");
                alert.show();
            } catch (ProductoDuplicadoException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText(ex.getMessage());
                alert.show();
            }
            campoNombre.clear();
            campoPrecio.clear();
            campoCategoria.clear();
        });

        GridPane grid = new GridPane();
        grid.setHgap(10);//Espacio horizontal entre columnas
        grid.setVgap(10);//Espacio horizontal entre filas
        grid.setPadding(new Insets(20));//Margen del alrededor

        //Agregar componentes
        grid.add(etiquetaNombre,0,0);
        grid.add(campoNombre,1,0);
        grid.add(etiquetaPrecio,0,1);
        grid.add(campoPrecio,1,1);
        grid.add(etiquetaCategoria,0,2);
        grid.add(campoCategoria,1,2);
        grid.add(botonAgregar,1,3);

        Scene scene = new Scene(grid,350,200);
        scene.getStylesheets().add(getClass().getResource("/com/example/mi_primera_app/estilos.css").toExternalForm());
        setScene(scene);
    }
}