package com.icodeap.proyectospring01;


import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/autores")
public class AutorController {

    //http://localhost:8080/autores

    @GetMapping
    public List<Autor> obtenerAutores(){
        return crearAutores();
    }

    //http://localhost:8080/autores

    @PostMapping
    public List<Autor> crearAutor(@RequestBody Autor autor){
        List<Autor> autoresList = crearAutores();
        autoresList.add(autor);
        return autoresList;
    }

    @PutMapping
    public Autor actualizarAutor(@RequestBody Autor autor){
        System.out.println("Datos del autor");
        System.out.println(autor.getNombre());
        System.out.println(autor.getApellido());
        return autor;
    }

    //Obtener varialbe de URI
    //GET
    //http://localhost:8080/autores/2
    @GetMapping("/{id}")
    public int obtenerAutor(@PathVariable int id){
        return id;
    }


    //http://localhost:8080/autores/query
    @GetMapping("/query")
    public String obtenerAutorPorNombre(@RequestParam("nombre") String nombre, @RequestParam("apellido") String apellido){
        return "Los query params son "+nombre + " " + apellido;
    }

    @DeleteMapping
    public void deleteAutor(){
        System.out.println("Ingresando al método delteAutor");
    }
    private List<Autor> crearAutores(){
        List<Autor> autores = new ArrayList<>();

        Autor autor1 = new Autor();
        autor1.setId(1L);
        autor1.setNombre("Carlos");
        autor1.setApellido("Andrade");
        autor1.setTelefono("123564");

        Autor autor2 = new Autor();
        autor2.setId(2L);
        autor2.setNombre("Pedro");
        autor2.setApellido("Quiroz");
        autor2.setTelefono("789");


        Autor autor3 = new Autor();
        autor3.setId(3L);
        autor3.setNombre("Jose");
        autor3.setApellido("Zapata");
        autor3.setTelefono("963");

        autores.add(autor1);
        autores.add(autor2);
        autores.add(autor3);


        return autores;
    }
}
