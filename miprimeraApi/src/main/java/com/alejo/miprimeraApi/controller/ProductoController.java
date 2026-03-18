package com.alejo.miprimeraApi.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alejo.miprimeraApi.model.Producto;

@RestController
@RequestMapping("/productos")
public class ProductoController{

    private List<Producto> productos = new ArrayList<>();

    @GetMapping
    public List<Producto> ListarProductos(){
        return productos;
    }
    @GetMapping("/{id}")
    public Producto obtenerPorId(@PathVariable int id){
        return productos.stream()
        .filter(p -> p.getId() == id)
        .findFirst()
        .orElse(null);
    }
    @PostMapping
    public Producto cearProducto(@RequestBody Producto producto){
        productos.add(producto);
        return producto;
    }
    @PutMapping("/{id}")
    public Producto actualizarProducto(@PathVariable int id, @RequestBody Producto productoActualizado){

        for (Producto p : productos){
            if (p.getId() == id) {
                p.setNombre(productoActualizado.getNombre());
                p.setPrecio(productoActualizado.getPrecio());
                return p; 
            }
        }
        return null;
    }
    @DeleteMapping("/{id}")
    public String eliminarProducto(@PathVariable int id){

        productos.removeIf(p -> p.getId() == id);
        return "PRODUCTO ELIMINADO";
    }
}
