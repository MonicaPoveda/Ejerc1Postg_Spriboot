package com.example.demo.Controller;
import com.example.demo.Model.Categoria;
import com.example.demo.Service.CategoriaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;



@RestController

    @RequestMapping("/api") //donde se va a mapear la ruta donde se va a
    public class CategoriaController {
    private final CategoriaService categoriaService ; //es donde esta la logica

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }


    @GetMapping("/listarCat")
    public ResponseEntity<List<Categoria>> listarCat() {
        List <Categoria> categorias =categoriaService.listarCat();// va a serVicio busca y guarda en estudiantes
        return ResponseEntity.ok(categorias) ;    //responde ok 201

    }

    @PostMapping("/guardarCat")
    public ResponseEntity <Categoria >guardarCat(@RequestBody Categoria categoria) {
        Categoria guardarCat =categoriaService.guardarCat(categoria);
        return ResponseEntity.status(201).body(guardarCat); //codigo de respuesta
    }

    @DeleteMapping("/eliminarCat/{id}")
    public ResponseEntity<Void> eliminarCat (@PathVariable Long id){
        categoriaService.EliminarCat(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping ("/actualizarCat/{id}")
    public ResponseEntity<Categoria> actualizarCat (@PathVariable Long id,@RequestBody Categoria categoria){
        Categoria actualizadoCat =categoriaService.actualizarCat(id, categoria);
        return ResponseEntity.ok(actualizadoCat);
    }


}

