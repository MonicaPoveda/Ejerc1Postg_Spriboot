package com.example.demo.Controller;

import com.example.demo.Model.Curso;
import com.example.demo.Service.CursoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

    @RestController

    @RequestMapping("/api") //donde se va a mapear la ruta donde se va a
    public class CursoController {
        private final CursoService cursoService ; //es donde esta la logica


        public CursoController(CursoService cursoService) {
            this.cursoService = cursoService;
        }


        @GetMapping("/listarCurso")
        public ResponseEntity<List<Curso>> listarCurso() {
            List <Curso> cursos =cursoService.listarCurso();// va a serVicio busca y guarda en cursos
            return ResponseEntity.ok(cursos) ;    //responde ok 201

        }

        @PostMapping("/guardarCurso")
        public ResponseEntity <Curso >guardarCurso(@RequestBody Curso curso) {
            Curso guardarCurso =cursoService.guardarCurso(curso);
            return ResponseEntity.status(201).body(guardarCurso); //codigo de respuesta
        }

        @DeleteMapping("/eliminarCurso/{id}")
        public ResponseEntity<Void> eliminarCurso (@PathVariable Long id){
            cursoService.EliminarCurso(id);
            return ResponseEntity.noContent().build();
        }

        @PatchMapping ("/actualizarCurso/{id}")
        public ResponseEntity<Curso> actualizarCurso (@PathVariable Long id,@RequestBody Curso curso){
            Curso actualizadoCurso =cursoService.actualizarCurso(id, curso);
            return ResponseEntity.ok(actualizadoCurso);
        }


    }





