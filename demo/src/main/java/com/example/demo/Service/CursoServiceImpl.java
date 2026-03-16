package com.example.demo.Service;

import com.example.demo.Model.Curso;
import com.example.demo.Model.Curso;
import com.example.demo.Repository.CursoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CursoServiceImpl implements CursoService{
    private final CursoRepository cursoRepository;

    public CursoServiceImpl(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }//se genera el constructor

    //------------------CREATE--------------------------------
    @Override
    public Curso guardarCurso(Curso curso) {
        return cursoRepository.save(curso);

        // JPA: save(curso)
        // Internamente SQL :
        // INSERT INTO curso (nombre, creditos) VALUES (?, ?);
    }
    //--------------------READ------------------------------
    @Override
    public List<Curso> listarCurso() {
        return cursoRepository.findAll();
        // JPA: findAll()
        // Internamente SQL:
        // SELECT * FROM curso;
    }

    //-----------------------UPDATE---------------------------
    @Override
    public Curso actualizarCurso(Long id, Curso curso) {
        Curso existente = cursoRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso no encontrado"));
        // JPA: findById(id)
        // Internamente SQL:
        // SELECT * FROM curso WHERE id = ?;
 //---------------------------------------------------
        // PATCH: solo actualiza si vienen datos
        if (curso.getNombre() != null) {
            existente.setNombre(curso.getNombre());
        }
        if (curso.getCreditos() != null) {
            existente.setCreditos(curso.getCreditos());
        }
       return cursoRepository.save(existente);
        // JPA: save(existente)
        // Internamente SQL:
        // UPDATE curso SET nombre = ?, creditos = ? WHERE id = ?;

    }
    //-------------------DELETE-------------------------------
    @Override
    public void EliminarCurso(Long id) {
        Curso existente = cursoRepository.findById(id).orElseThrow(()->
                new ResponseStatusException(HttpStatus.NOT_FOUND,"El Curso con ID:" +id+" NO EXISTE"));
        // JPA: findById(id)
        // Internamente SQL:
        // SELECT * FROM curso WHERE id = ?;

        cursoRepository.deleteById(id);
        // JPA: deleteById(id)
        // Internamente SQL:
        // DELETE FROM curso WHERE id = ?;

    }
}
