package com.example.demo.Controller;

import com.example.demo.Model.Usuario;
import com.example.demo.Service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/api") //donde se va a mapear la ruta donde se va a
public class UsuarioController {
    private final UsuarioService usuarioService ; //es donde esta la logica


    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }


    @GetMapping("/listarUsu")
    public ResponseEntity<List<Usuario>> listarUsu() {
        List <Usuario> Usuario =usuarioService.listarUsu();// va a serVicio busca y guarda en Usuarios
        return ResponseEntity.ok(Usuario) ;    //responde ok 201

    }

    @PostMapping("/guardarUsu")
    public ResponseEntity <Usuario> guardarUsu(@RequestBody Usuario usuario) {
        Usuario guardarUsu =usuarioService.guardarUsu(usuario);
        return ResponseEntity.status(201).body(guardarUsu); //codigo de respuesta
    }

    @DeleteMapping("/eliminarUsu/{id}")
    public ResponseEntity<Void> eliminarUsu (@PathVariable Long id){
        usuarioService.EliminarUsu(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping ("/actualizarUsu/{id}")
    public ResponseEntity<Usuario> actualizarUsu (@PathVariable Long id,@RequestBody Usuario Usuario){
        Usuario actualizadoUsuario =usuarioService.actualizarUsu(id, Usuario);
        return ResponseEntity.ok(actualizadoUsuario);
    }


}






