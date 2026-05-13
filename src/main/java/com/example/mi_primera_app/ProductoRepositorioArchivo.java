package com.example.mi_primera_app;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepositorioArchivo implements ProductoRepositorio{

        @Override
        public void guardar(Producto producto) {
            try(BufferedWriter writer = new BufferedWriter(new FileWriter("productos.txt", true))) {
                writer.write(producto.getNombre());
                writer.write("," + Double.toString(producto.getPrecio()));
                writer.write("," + producto.getCategoria());
                writer.newLine();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override
        public Producto buscarPorNombre(String nombre) {
            try(BufferedReader reader = new BufferedReader(new FileReader("productos.txt"))){
                String linea;
                while((linea = reader.readLine()) != null ){
                    String[] partes = linea.split(",");
                    if(partes[0].equals(nombre)){
                        Double precio = Double.parseDouble(partes[1]);
                        return new Producto(partes[0], precio, partes[2]);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }

        @Override
        public List<Producto> obtenerTodos() {
            List<Producto> lista = new ArrayList<>();
            try(BufferedReader reader = new BufferedReader(new FileReader("productos.txt"))){
                String linea;
                while((linea = reader.readLine()) != null){
                    String[] partes = linea.split(",");
                    Double precio = Double.parseDouble(partes[1]);
                    Producto producto = new Producto(partes[0], precio, partes[2]);
                    lista.add(producto);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return lista;
        }

        @Override
        public void eliminar(String nombre) {
            List<String> lineas = new ArrayList<>();
            try(BufferedReader reader = new BufferedReader(new FileReader("productos.txt"))){
                String linea;
                while((linea = reader.readLine()) != null){
                    String[] partes = linea.split(",");

                    if(!partes[0].equals(nombre)){
                        lineas.add(linea);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            try(BufferedWriter writer = new BufferedWriter(new FileWriter("productos.txt"))){
                for(String l: lineas){
                    writer.write(l);
                    writer.newLine();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }