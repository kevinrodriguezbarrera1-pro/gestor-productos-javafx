package com.example.mi_primera_app;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class
GestorProductosUI extends Application {
    private ProductoRepositorio repositorio = new ProductoRepositorioArchivo();
    private ProductoServicio servicio = new ProductoServicio(repositorio);

    @Override
    public void start(Stage stage) throws Exception {
        //Botones
        Button botonAgregar = new Button("Agregar");
        Button botonEliminar = new Button("Eliminar");

        //Diseño CSS
        botonAgregar.getStyleClass().add("boton-agregar");
        botonEliminar.getStyleClass().add("boton-eliminar");

        //Campos de texto y Labels
        //TextField campoNombre = new TextField();
        Label titulo = new Label("Gestor de Productos");
        Label etiquietaNombre = new Label("Escribe el nombre");
        //TextField campoPrecio = new TextField();
        Label etiquetaPrecio = new Label("Escribe el precio");
        //TextField campoCategoria = new TextField();
        Label etiquetaCateoria = new Label("Escribe la categoría");

        //Diseño CSS labels
        titulo.getStyleClass().add("label-titulo");


        //Tamaño del ancho los campos de texto
        //campoNombre.setPrefWidth(200);
        //campoPrecio.setPrefWidth(200);
        //campoCategoria.setPrefWidth(200);

        //Lista visual
        ListView<String> listaVisual = new ListView<>();
        listaVisual.setPrefWidth(400); //Ancho
        listaVisual.setPrefHeight(150); //Alto
        listaVisual.getStyleClass().add("lista-view"); //Diseño CSS

        //Mostrar los productos que ya están registrados después de ejecutar otra vez
        try {
            for (Producto p : servicio.obtenerTodos()) {
                listaVisual.getItems().add(p.getNombre() + " $" + p.getPrecio() + " (" + p.getCategoria() + ") ");
            }
        } catch (ListaVaciaException e) {
            // No hay productos aún, no pasa nada
        }

        //Funcionalidades de los botones
        botonAgregar.setOnAction(e -> {
            FormularioAgregarProducto formulario = new FormularioAgregarProducto(servicio);
            formulario.showAndWait(); // espera a que se cierre antes de continuar
            // actualizar lista visual aquí

            listaVisual.getItems().clear();
            for(Producto p: servicio.obtenerTodos()){
                listaVisual.getItems().add(p.getNombre() + " $" + p.getPrecio() + " (" + p.getCategoria() + ") ");
            }
        });

        botonEliminar.setOnAction(e -> {
            FormularioEliminarProducto formularioEliminar = new FormularioEliminarProducto(servicio);
            formularioEliminar.showAndWait();
            listaVisual.getItems().clear();
            for(Producto p: servicio.obtenerTodos()){
                listaVisual.getItems().add(p.getNombre() + " $" + p.getPrecio() + " (" + p.getCategoria() + ") ");
            }
        });

        //VBox contenedor = new VBox(10, etiquietaNombre, campoNombre, etiquetaPrecio, campoPrecio, etiquetaCateoria, campoCategoria, boton, botonEliminar, listaVisual);
        GridPane grid = new GridPane();
        grid.setHgap(10); //Espacio horizontal entre columnas
        grid.setVgap(10); //Espacio vértical entre columnas
        grid.setPadding(new Insets(20)); //Margen del alrededor

        //Agregar los componentes en una columna y fila predeterminada
        //grid.add(etiquietaNombre,0,0);
        //grid.add(campoNombre,1,0);
        //grid.add(etiquetaPrecio,0,1);
        //grid.add(campoPrecio,1,1);
        //grid.add(etiquetaCateoria,0,2);
        //grid.add(campoCategoria,1,2);
        grid.add(titulo,0,0);
        grid.add(botonAgregar,0,3);
        grid.add(botonEliminar,1,3);
        grid.add(listaVisual,0,4,2,1); // Ocupa dos columnas. "rowspan" ocupa una fila

        Scene scene = new Scene(grid, 420, 400);
        stage.setTitle("Gestor de Productos");
        scene.getStylesheets().add(getClass().getResource("/com/example/mi_primera_app/estilos.css").toExternalForm());
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args){
        launch();
    }
}