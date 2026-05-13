package com.example.mi_primera_app;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepositorioMemoria implements ProductoRepositorio{
    private List<Producto> lista = new ArrayList<>();

    @Override
    public void guardar(Producto producto) {
        lista.add(producto);
    }

    @Override
    public Producto buscarPorNombre(String nombre) {
        for(Producto p: lista){
            if(p.getNombre().equals(nombre)){
                return p;
            }
        }
        return null;
    }

    @Override
    public List<Producto> obtenerTodos() {
        return lista;
    }

    @Override
    public void eliminar(String nombre) {
        lista.removeIf(p -> p.getNombre().equals(nombre));
    }
}
