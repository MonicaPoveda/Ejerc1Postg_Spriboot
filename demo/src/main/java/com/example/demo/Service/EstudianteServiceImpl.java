package com.example.demo.Service;

import com.example.demo.Model.Curso;
import com.example.demo.Model.Estudiante;
import com.example.demo.Repository.CursoRepository;
import com.example.demo.Repository.EstudianteRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;



    @Service
    public class EstudianteServiceImpl implements EstudianteService{

        private final EstudianteRepository estudianteRepository;
        private final CursoRepository cursoRepository;

        public EstudianteServiceImpl(EstudianteRepository estudianteRepository, CursoRepository cursoRepository) {
            this.estudianteRepository = estudianteRepository;
            this.cursoRepository = cursoRepository;
        } //se genera el constructor

        //------------------CREATE--------------------------------
        @Override
        public Estudiante guardarEstu(Estudiante Estudiante) {
            return estudianteRepository.save(Estudiante);
            // JPA: save(Estudiante)
            // Internamente SQL:
            // INSERT INTO estudiante (nombre, correo) VALUES (?, ?);
        }//------------------------------------------------------------
        @Override
        public Estudiante agregarCurso(Long idEstudiante, Long idCurso) {
            Estudiante estudiante = estudianteRepository.findById(idEstudiante).orElseThrow(()->
                            new ResponseStatusException(HttpStatus.NOT_FOUND,"El Estudiante con ID:" +idEstudiante+" NO EXISTE"));
            // JPA: findById(idEstudiante)
            // Internamente SQL:
            // SELECT * FROM estudiante WHERE id = ?;

            Curso curso = cursoRepository.findById(idCurso).orElseThrow(()->
                            new ResponseStatusException(HttpStatus.NOT_FOUND,"El curso con ID:" +idCurso+" NO EXISTE"));
            // JPA: findById(idCurso)
            // Internamente SQL:
            // SELECT * FROM curso WHERE id = ?;

            estudiante.getCursos().add(curso);
            return estudianteRepository.save(estudiante);
            // JPA: save(estudiante)
            // Internamente SQL (tabla intermedia ManyToMany):
            // INSERT INTO estudiante_curso (estudiante_id, curso_id) VALUES (?, ?);
        }
        //--------------------READ------------------------------
        @Override
        public List<Estudiante> listarEstu() {
            return estudianteRepository.findAll();
        }
        // JPA: findAll()
        // Internamente SQL:
        // SELECT * FROM estudiante;

        //-----------------------UPDATE---------------------------
        @Override
        public Estudiante actualizarEstu(Long id, Estudiante estudiante) {
            Estudiante existente = estudianteRepository.findById(id).orElseThrow(()->
                    new ResponseStatusException(HttpStatus.NOT_FOUND,"Estudiante no encontrada"));

            // JPA: findById(id)
            // Internamente SQL:
            // SELECT * FROM estudiante WHERE id = ?;
       // -------------------------------------------
            // PATCH: solo actualiza si vienen datos
            if (estudiante.getNombre()!=null){
                existente.setNombre(estudiante.getNombre());
            }
            if (estudiante.getCorreo() !=null){
                existente.setCorreo(estudiante.getCorreo());
            }
            return estudianteRepository.save(existente);
            // JPA: save(existente)
            // Internamente SQL:
            // UPDATE estudiante  SET nombre = ?, correo = ?  WHERE id = ?;
        }

        //-------------------DELETE----------------------------------------------------
        @Override
        public void EliminarEstu(Long id) {
            Estudiante existente = estudianteRepository.findById(id).orElseThrow(()->
                    new ResponseStatusException(HttpStatus.NOT_FOUND,"La Estudiante con ID:" +id+" NO EXISTE"));
            // JPA: findById(id)
            // Internamente SQL:
            // SELECT * FROM estudiante WHERE id = ?;

            estudianteRepository.deleteById(id);
            // JPA: deleteById(id)
            // Internamente SQL:
            // DELETE FROM estudiante WHERE id = ?;

        }

        @Override
        public void eliminEstCurso(Long idEstudiante, Long idCurso) {
            Estudiante estudiante = estudianteRepository.findById(idEstudiante).orElseThrow(()->
                    new ResponseStatusException(HttpStatus.NOT_FOUND, "Estudiante no encontrado"));
            // JPA: findById(idEstudiante)
            // Internamente SQL:
            // SELECT * FROM estudiante WHERE id = ?;

            Curso curso = cursoRepository.findById(idCurso).orElseThrow(() ->
                    new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso no encontrado"));
            // JPA: findById(idCurso)
            // Internamente SQL:
            // SELECT * FROM curso WHERE id = ?;

            estudiante.getCursos().remove(curso);
             estudianteRepository.save(estudiante);
            // JPA: save(estudiante)
            // Internamente SQL (tabla intermedia ManyToMany):
            // DELETE FROM estudiante_curso WHERE estudiante_id = ? AND curso_id = ?;
        }

    
    
}
