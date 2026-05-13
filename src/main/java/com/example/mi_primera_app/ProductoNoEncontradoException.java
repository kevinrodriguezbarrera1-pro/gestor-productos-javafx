package com.example.mi_primera_app;

public class ProductoNoEncontradoException extends RuntimeException{
    public ProductoNoEncontradoException(String nombre){
        super("Producto no encontrado: " + nombre);
    }
}
