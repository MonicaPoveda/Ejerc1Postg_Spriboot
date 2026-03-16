package com.example.demo.Service;

import com.example.demo.Model.Estudiante;
import com.example.demo.Model.Estudiante;

import java.util.List;

public interface EstudianteService {

    //construir metodos

    //----------CREATE-------------
    //guardar Estudiante
    Estudiante guardarEstu(Estudiante estudiante);

    //metodo para inscribir a un estudiante a los cursos
    Estudiante agregarCurso(Long idEstudiante, Long idCurso);

    //----------READ-------------
    //metodo listar Estudiantes
    List<Estudiante> listarEstu();

    //----------UPDATE-------------
    //actualizar datos
    Estudiante actualizarEstu (Long id, Estudiante estudiante);

    //----------DELETE-------------

    //eliminar Estudiante
    void EliminarEstu(Long id);

    //eliminar al estudiante de un curso
    void eliminEstCurso(Long idEstudiante, Long idCurso);
}
