package com.carmanu.JDBC.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.carmanu.JDBC.Model.Cursos;
import com.carmanu.JDBC.Repository.CursosRepository;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/cursos")
public class CursosController {

    @PostMapping
    public String insertar(@RequestBody Cursos curso){

        CursosRepository repository = new CursosRepository();
        String resultado = repository.insertarCurso(curso);

        return resultado;
    }

    @GetMapping()
    public List<Cursos> traerTodo() {

        CursosRepository repository = new CursosRepository();
        List<Cursos> misCursos = repository.mostrarCursos();

        return misCursos;

    }
    
    
}
