package com.example.demo.Service;

import com.example.demo.Model.Categoria;
import com.example.demo.Model.Libro;
import com.example.demo.Repository.CategoriaRepository;
import com.example.demo.Repository.LibroRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;


@Service
public class LibroServiceImpl implements LibroService{

    private final LibroRepository libroRepository;
    private final CategoriaRepository categoriaRepository;


    public LibroServiceImpl(LibroRepository libroRepository, CategoriaRepository categoriaRepository) {
        this.libroRepository = libroRepository;
        this.categoriaRepository = categoriaRepository;
    }//se genera el constructor

    //------------------CREATE--------------------------------
    @Override
    public Libro guardarLib(Libro libro, Long IdCategoria) {
        //valida que exista la categoria para asiganr el libro a alguna categoria existente

        Categoria categoriaExis = categoriaRepository.findById(IdCategoria).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "La categoria NO EXISTE"));
        // JPA: findById(IdCategoria)
        // Internamente SQL ejecuta:
        // SELECT * FROM categoria WHERE id = ?;

        libro.setCategoria(categoriaExis);
        return libroRepository.save(libro);
        // JPA: .save(libro)
        // internamente SQL ejecuta:
        // INSERT INTO libros (titulo, autor, anio_publicacion, categoria_id) VALUES (?, ?, ?, ?);

    }

    //--------------------READ------------------------------
    @Override
    public List<Libro> listarLib() {
        return libroRepository.findAll();
        // JPA: findAll()
        // Internamente en SQL:
        // SELECT * FROM libros;
    }
    //--------------------UPDATE------------------------------
    @Override
    public Libro actualizarLib(Long id, Libro libro) {
        Libro existente = libroRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Libro no encontrado"));
        // JPA: findById(id)
        // Internamente en SQL :
        // SELECT * FROM libros WHERE id = ?;
//------------------------------------------------------------------------------------------
        // PATCH: solo actualiza si vienen datos
        if (libro.getTitulo() != null) {
            existente.setTitulo(libro.getTitulo());}
        if (libro.getAutor() != null) {
            existente.setAutor(libro.getAutor());}
        if (libro.getAnio_publicacion() !=null) {
            existente.setAnio_publicacion(libro.getAnio_publicacion());}
        // VALIDAR CATEGORIA
        if (libro.getCategoria() != null) {
            Categoria categoriaExis = categoriaRepository.findById(libro.getCategoria().getId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "La categoria con el ID "+id+" NO EXISTE"));
            // JPA: findById(categoriaId)
            // Hibernate ejecuta algo equivalente en SQL a:
            // SELECT * FROM categoria WHERE id = ?;
            existente.setCategoria(categoriaExis);}
        return  libroRepository.save(existente);
        // JPA: save(existente)
        // Como el libro ya existe, SQL ejecuta:
        // UPDATE libros SET titulo = ?, autor = ?, anio_publicacion = ?, categoria_id = ?  WHERE id = ?;
    }
    //-------------------DELETE-------------------------------
    @Override
    public void EliminarLib(Long id) {
        Libro existente = libroRepository.findById(id).orElseThrow(()->
                new ResponseStatusException(HttpStatus.NOT_FOUND,"El libro con ID:" +id+" NO EXISTE"));
        // JPA: findById(id)
        // internamnete SQL ejecuta:
        // SELECT * FROM libros WHERE id = ?;

        libroRepository.deleteById(id);
        // JPA: deleteById(id)
        // internamnete SQL ejecuta:
        // DELETE FROM libros WHERE id = ?;

    }




}
