package com.example.demo.Service;

import com.example.demo.Model.Curso;

import java.util.List;

public interface CursoService {

    //construir metodos

    //metodo listar cursos
    List<Curso> listarCurso();

    //guardar curso
    Curso guardarCurso(Curso curso);

    //eliminar curso
    void EliminarCurso (Long id);

    //actualizar datos
    Curso actualizarCurso (Long id, Curso curso);
}

