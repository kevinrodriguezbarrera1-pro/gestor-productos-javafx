package com.example.mi_primera_app;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class ProductoServicio{
    ProductoRepositorio repositorio;

    public ProductoServicio(ProductoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public void registrar(Producto producto){
        if(producto.getCategoria() == null || producto.getCategoria().isEmpty()){
            throw new CategoriaInvalidaException(producto.getCategoria());
        }
        if(repositorio.existeProducto(producto.getNombre())){
            throw new ProductoDuplicadoException(producto.getNombre());
        }
        repositorio.guardar(producto);
    }

    public void eliminar(String nombre){
        if(repositorio.existeProducto(nombre)){
            repositorio.eliminar(nombre);
        }else{
            throw new ProductoNoEncontradoException(nombre);
        }
    }

    public List<Producto> obtenerTodos(){
        List<Producto> lista = repositorio.obtenerTodos();
        if(lista.isEmpty()){
            throw new ListaVaciaException();
        }
        return lista;
    }

    public Producto buscar(String nombre){
        if(repositorio.existeProducto(nombre)){
            return repositorio.buscarPorNombre(nombre);
        }else{
            throw new ProductoNoEncontradoException(nombre);
        }
    }

    public Set<String> obtenerCategorias(){
        Set<String> categorias = new HashSet<>();
        for(Producto p: repositorio.obtenerTodos()){
            categorias.add(p.getCategoria());
        }
        return categorias;
    }

    //Practicando con Strems
    public List<Producto> obtenerPorCategoria(String categoria){
        List<Producto> lista = repositorio.obtenerTodos().stream()
                .filter(p -> p.getCategoria().equals(categoria)).collect(Collectors.toList());
        return lista;
    }

    public List<Producto> obtenerPorPrecio(){
        List<Producto> ordenadosMenorAMayor = repositorio.obtenerTodos().stream().sorted((a,b) -> Double.compare(a.getPrecio(), b.getPrecio()))
                .collect(Collectors.toList());
        return ordenadosMenorAMayor;
    }

    public List<String> obtenerNombres(){
        List<String> nombres = repositorio.obtenerTodos().stream().map(p -> p.getNombre()).collect(Collectors.toList());
        return nombres;
    }

    public Producto obtenerMasBarato(){
        Producto masBarato = repositorio.obtenerTodos().stream().sorted((a,b) -> Double.compare(a.getPrecio(), b.getPrecio())).findFirst().orElse(null);
        return masBarato;
    }

    public boolean hayProductosEnCategoria(String categoria){
        boolean existen = repositorio.obtenerTodos().stream().anyMatch(p -> p.getCategoria().equals(categoria));
        return existen;
    }
}
