package com.icodeap.udemy_apirest_prod.controller;

import com.icodeap.udemy_apirest_prod.UdemyApirestProdApplication;
import com.icodeap.udemy_apirest_prod.entity.Autor;
import com.icodeap.udemy_apirest_prod.entity.dtos.AutorDTO;
import com.icodeap.udemy_apirest_prod.exception.ErrorResponse;
import com.icodeap.udemy_apirest_prod.exception.NotFoundException;
import com.icodeap.udemy_apirest_prod.service.AutorService;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.coyote.Response;
import org.apache.tomcat.util.http.parser.HttpParser;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/autores")
public class AutorController {

    private final AutorService autorService;

    public AutorController(AutorService autorService) {
        this.autorService = autorService;
    }

    //POST
    //http://localhost:8080/autores
    @PostMapping
    public ResponseEntity<AutorDTO> save(@RequestBody AutorDTO autorDTO){


        return new ResponseEntity<>(autorService.save(autorDTO), HttpStatus.CREATED);
    }


    //GET
    //http://localhost:8080/autores
    @GetMapping
    public ResponseEntity<List<AutorDTO>>findAll(){

        List<AutorDTO> autorDTOS = autorService.findAll();

        if(autorDTOS.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(autorDTOS) ;
    }

    //GET
    //http://localhost:8080/autores/1
    @GetMapping("/{id}")
    public ResponseEntity<AutorDTO> findById(@PathVariable Long id){
        AutorDTO autorDTO = autorService.findById(id).orElseThrow(
                ()-> new NotFoundException("Id " + id +" no encontrado")
        );

        return new ResponseEntity<>(autorDTO, HttpStatus.OK);
    }

    //PUT
    //http://localhost:8080/autores
    @PutMapping
    public ResponseEntity<AutorDTO> update(@RequestBody AutorDTO autorDTO){


        return autorService.update(autorDTO).map(
                ResponseEntity::ok
        ).orElseGet(
                ()->ResponseEntity.notFound().build());

    }

    //DELETE
    //http://localhost:8080/autores/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
       if( autorService.deleteById(id)){
           return ResponseEntity.noContent().build();
       }
       return ResponseEntity.notFound().build();
    }



}
