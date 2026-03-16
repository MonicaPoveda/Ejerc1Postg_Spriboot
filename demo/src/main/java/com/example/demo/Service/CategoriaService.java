package com.example.demo.Service;

import com.example.demo.Model.Categoria;
import com.example.demo.Model.Curso;


import java.util.List;

public interface CategoriaService {

    //construir metodos


    //metodo listar categorias
    List<Categoria> listarCat();

    //guardar categoria
    Categoria guardarCat(Categoria categoria);

    //eliminar categoria
    void EliminarCat(Long id);

    //actualizar datos
    Categoria actualizarCat (Long id, Categoria nombre);
}

