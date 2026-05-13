package com.example.mi_primera_app;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

public class MiVentana extends Application{
    @Override
    public void start(Stage stage) {
        // Un botón
        Button boton = new Button("Haz clic aquí");
        Button boton2 = new Button("Cancelar");

        //Campo de texto
        TextField campo = new TextField();
        Label etiqueta = new Label("Escribe algo");

        //Acciones de los botones
        boton.setOnAction(e -> etiqueta.setText(campo.getText()));
        boton2.setOnAction(e -> stage.close());

        // VBox es un contenedor que apila elementos verticalmente
        VBox contenedor = new VBox(10, campo, etiqueta, boton, boton2);
        contenedor.setAlignment(Pos.CENTER);

        // Scene es el contenido de la ventana (ancho: 300, alto: 200)
        Scene scene = new Scene(contenedor, 300, 200);

        stage.setTitle("Mi primera ventana");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }
}