package com.alejo.miprimeraApi.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alejo.miprimeraApi.model.Producto;

import org.springframework.web.bind.annotation.RequestParam;


 @RestController
    @RequestMapping("/saludo")
    public class SaludoController {
    
        @GetMapping 
        public String saludar(){
            return "Hola Sena";
        }

        @GetMapping("/producto")
        public Producto obtenerProducto(){ 
            return new Producto(1,"Laptop",2500);
        }
        @GetMapping("/saludos")
        public List<Producto> obtenerProductos(){
            return List.of(
                new Producto(1, "Laptop", 2500),
                new Producto(2, "Mouse", 150),
                new Producto(3, "Teclado", 300)
            );
        }
        
    }
