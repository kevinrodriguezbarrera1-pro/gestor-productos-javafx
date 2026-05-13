package com.example.mi_primera_app;

public class ProductoDuplicadoException extends RuntimeException{
    public ProductoDuplicadoException(String nombre) {
        super("Producto duplicado: " + nombre);
    }
}
