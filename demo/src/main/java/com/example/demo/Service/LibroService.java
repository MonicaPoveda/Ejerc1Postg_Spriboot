package com.example.demo.Service;
import com.example.demo.Model.Libro;


import java.util.List;

public interface LibroService {

    //construir metodos

    //metodo listar Libros
    List<Libro> listarLib();

    //guardar Libro
    Libro guardarLib(Libro libro, Long IdCategoria);

    //eliminar Libro
    void EliminarLib(Long id);

    //actualizar datos
    Libro actualizarLib (Long id, Libro libro);
}

