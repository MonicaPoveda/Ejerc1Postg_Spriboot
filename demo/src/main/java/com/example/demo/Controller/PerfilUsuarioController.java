package com.example.demo.Controller;

import com.example.demo.Model.PerfilUsuario;
import com.example.demo.Service.PerfilUsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/api") //donde se va a mapear la ruta donde se va a
public class PerfilUsuarioController {
    private final PerfilUsuarioService perfilUsuarioService ; //es donde esta la logica


    public PerfilUsuarioController(PerfilUsuarioService perfilUsuarioService) {
        this.perfilUsuarioService = perfilUsuarioService;
    }


    @GetMapping("/listarPerfUsu")
    public ResponseEntity<List<PerfilUsuario>> listarPerfUsu() {
        List <PerfilUsuario> PerfUsu =perfilUsuarioService.listarPerfUsu();// va a serVicio busca y guarda en PerfilUsuarios
        return ResponseEntity.ok(PerfUsu) ;    //responde ok 201

    }

//    @PostMapping("/guardarPerfUsu/{id}")
//    public ResponseEntity <PerfilUsuario> guardarPerfUsu(@RequestBody PerfilUsuario perfilUsuario) {
//        PerfilUsuario guardarPerfUsu =perfilUsuarioService.guardarPerfUsu(perfilUsuario);
//        return ResponseEntity.status(201).body(guardarPerfUsu); //codigo de respuesta
//    }
    @PostMapping("/guardarPerfUsu/{id}")
    public ResponseEntity<PerfilUsuario> guardarPerfUsu(@PathVariable Long id, @RequestBody PerfilUsuario perfilUsuario) {
        PerfilUsuario guardarPerfUsu = perfilUsuarioService.guardarPerfUsu(id, perfilUsuario);
        return ResponseEntity.status(201).body(guardarPerfUsu);
    }

    @DeleteMapping("/eliminarPerfUsu/{id}")
    public ResponseEntity<Void> eliminarPerfUsu (@PathVariable Long id){
        perfilUsuarioService.EliminarPerfUsu(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping ("/actualizarPerfUsu/{id}")
    public ResponseEntity<PerfilUsuario> actualizarPerfUsu (@PathVariable Long id,@RequestBody PerfilUsuario perfilUsuario){
        PerfilUsuario actualizadoPerfilUsuario =perfilUsuarioService.actualizarPerfUsu(id, perfilUsuario);
        return ResponseEntity.ok(actualizadoPerfilUsuario);
    }


}






