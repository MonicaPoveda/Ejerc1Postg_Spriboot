package com.example.demo.Controller;

import com.example.demo.Model.Estudiante;
import com.example.demo.Service.EstudianteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/api") //donde se va a mapear la ruta donde se va a
public class EstudianteController {
    private final EstudianteService estudianteService ; //es donde esta la logica


    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @PostMapping("/guardarEstu")
    public ResponseEntity <Estudiante >guardarestudiante(@RequestBody Estudiante estudiante) {
        Estudiante guardarEstu =estudianteService.guardarEstu(estudiante);
        return ResponseEntity.status(201).body(guardarEstu); //codigo de respuesta
    }

    @PostMapping("/inscribirEstud_Curso/{idEstudiante}/cursos/{idCurso}")
    public ResponseEntity<Estudiante> agregarCurso(@PathVariable Long idEstudiante, @PathVariable Long idCurso) {
        Estudiante estudiante = estudianteService.agregarCurso(idEstudiante, idCurso);

        return ResponseEntity.ok(estudiante);
    }
    @GetMapping("/listarEstu")
    public ResponseEntity<List<Estudiante>> listarEstu() {
        List <Estudiante> estudiantes =estudianteService.listarEstu();// va a serVicio busca y guarda en estudiantes
        return ResponseEntity.ok(estudiantes) ;    //responde ok 201

    }

    @PatchMapping ("/actualizarEstu/{id}")
    public ResponseEntity<Estudiante> actualizarestudiante (@PathVariable Long id,@RequestBody Estudiante estudiante){
        Estudiante actualizadoestudiante =estudianteService.actualizarEstu(id, estudiante);
        return ResponseEntity.ok(actualizadoestudiante);
    }

    @DeleteMapping("/eliminarEstu/{id}")
    public ResponseEntity<Void> eliminarEstu (@PathVariable Long id){
        estudianteService.EliminarEstu(id);
        return ResponseEntity.noContent().build();
    }
    @DeleteMapping ("/eliminarEstCurso/{idEstudiante}/cursos/{idCurso}")
    public ResponseEntity<Void> eliminarEstCurso(@PathVariable Long idEstudiante, @PathVariable Long idCurso) {
        estudianteService.eliminEstCurso(idEstudiante, idCurso);
        return ResponseEntity.noContent().build();


    }

}





