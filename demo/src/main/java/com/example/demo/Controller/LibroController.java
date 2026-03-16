package com.example.demo.Controller;

import com.example.demo.Model.Libro;
import com.example.demo.Service.LibroService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;



    @RestController

    @RequestMapping("/api") //donde se va a mapear la ruta donde se va a
    public class LibroController {
        private final LibroService libroService ; //es donde esta la logica


        public LibroController(LibroService libroService) {
            this.libroService = libroService;
        }

        @PostMapping("/guardarLib/{IdCategoria}")

        public ResponseEntity<Libro> guardarLibro(@PathVariable Long IdCategoria, @RequestBody Libro libro) {

            Libro nuevoLibro = libroService.guardarLib(libro, IdCategoria);

            return ResponseEntity.status(201).body(nuevoLibro);
        }


        @GetMapping("/listarLib")
        public ResponseEntity<List<Libro>> listarLib() {
            List <Libro> libros =libroService.listarLib();// va a serVicio busca y guarda en estudiantes
            return ResponseEntity.ok(libros) ;    //responde ok 201

        }


        @DeleteMapping("/eliminarLib/{id}")
        public ResponseEntity<Void> eliminarLib (@PathVariable Long id){
            libroService.EliminarLib(id);
            return ResponseEntity.noContent().build();
        }

        @PatchMapping ("/actualizarLib/{id}")
        public ResponseEntity<Libro> actualizarLib (@PathVariable Long id,@RequestBody Libro libro){
            Libro actualizadoLib =libroService.actualizarLib(id, libro);
            return ResponseEntity.ok(actualizadoLib);
        }


    }



