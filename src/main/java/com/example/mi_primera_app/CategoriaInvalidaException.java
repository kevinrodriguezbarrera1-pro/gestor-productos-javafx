package com.example.mi_primera_app;

public class CategoriaInvalidaException extends RuntimeException{
    public CategoriaInvalidaException(String categoria) {
        super("Categoría inválida: " + categoria);
    }
}
