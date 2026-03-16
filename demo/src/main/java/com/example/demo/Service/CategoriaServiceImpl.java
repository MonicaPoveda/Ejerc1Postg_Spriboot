package com.example.demo.Service;

import com.example.demo.Model.Categoria;
import com.example.demo.Repository.CategoriaRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;

import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CategoriaServiceImpl implements CategoriaService{

    private final CategoriaRepository categoriaRepository;

    public CategoriaServiceImpl(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }//se genera el constructor

    //------------------CREATE--------------------------------
    @Override
    public Categoria guardarCat(Categoria categoria) {
        return categoriaRepository.save(categoria);
        // JPA: save(categoria)
        // Internamente SQL ejecuta:
        // INSERT INTO categoria (nombre, descripcion) VALUES (?, ?);
    }
    //--------------------READ------------------------------
    @Override
    public List<Categoria> listarCat() {
        return categoriaRepository.findAll();
        // JPA: findAll()
        // Internamente SQL ejecuta:
        // SELECT * FROM categoria;

    }

//------------------------------------UPDATE----------------------------------------------------------------
    @Override
    public Categoria actualizarCat(Long id, Categoria categoria) {
        Categoria existente = categoriaRepository.findById(id).orElseThrow(()->
                new ResponseStatusException(HttpStatus.NOT_FOUND,"Categoria no encontrada"));
        // JPA: findById(id)
        // Internamente SQL ejecuta:
        // SELECT * FROM categoria WHERE id = ?;

//-----------------------------------------------------------------------------------------------------------
        // PATCH: solo actualiza si vienen datos
        if (categoria.getNombre() !=null){
            existente.setNombre(categoria.getNombre());
        }
        if (categoria.getDescripcion() !=null){
            existente.setDescripcion(categoria.getDescripcion());
        }
        return categoriaRepository.save(existente);
        // JPA: save(existente)
        // Como el objeto ya existe en la base de datos,
        // Hibernate SQL ejecuta:
        // UPDATE categoria SET nombre = ?, descripcion = ? WHERE id = ?;
    }

    //-------------------DELETE-------------------------------
    @Override
    public void EliminarCat(Long id) {
        Categoria existente = categoriaRepository.findById(id).orElseThrow(()->
                new ResponseStatusException(HttpStatus.NOT_FOUND,"La categoria con ID:" +id+" NO EXISTE"));
        // JPA: findById(id)
        // Internamente SQL ejecuta:
        // SELECT * FROM categoria WHERE id = ?;

        categoriaRepository.deleteById(id);
        // JPA: deleteById(id)
        // Internamente SQL ejecuta:
        // DELETE FROM categoria WHERE id = ?;

    }
}
