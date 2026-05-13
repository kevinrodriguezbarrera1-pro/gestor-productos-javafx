package com.example.mi_primera_app;
import java.util.*;

public interface ProductoRepositorio {
    void guardar(Producto producto);
    Producto buscarPorNombre(String nombre);
    List<Producto> obtenerTodos();
    void eliminar(String nombre);

    default boolean existeProducto(String nombre){
        return buscarPorNombre(nombre) != null;
    }
}
