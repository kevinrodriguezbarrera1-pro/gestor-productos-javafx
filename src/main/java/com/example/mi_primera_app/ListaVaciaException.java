package com.example.mi_primera_app;

public class ListaVaciaException extends RuntimeException{
    public ListaVaciaException(){
        super("Lista vacía: No hay productos registrados");
    }
}
