package com.example.demo.Service;

import com.example.demo.Model.PerfilUsuario;
import com.example.demo.Model.Usuario;
import com.example.demo.Repository.PerfilUsuarioRepository;
import com.example.demo.Repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;



    @Service
    public class PerfilUsuarioServiceImpl implements PerfilUsuarioService{

        private final PerfilUsuarioRepository perfilUsuarioRepository;
        private final UsuarioRepository usuarioRepository;


        public PerfilUsuarioServiceImpl(PerfilUsuarioRepository perfilUsuarioRepository, UsuarioRepository usuarioRepository) {
            this.perfilUsuarioRepository = perfilUsuarioRepository;
            this.usuarioRepository = usuarioRepository;
        }

        //se genera el constructor

        //------------------CREATE--------------------------------
        @Override
        public PerfilUsuario guardarPerfUsu( Long id,  PerfilUsuario perfilUsuario) {
            //valida primero si el usuario existe para guardar su perfil

            Usuario usuario = usuarioRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Usuario no existe"));
            // JPA: findById(id)
            // Internamente en SQL:
            // SELECT * FROM usuario WHERE id = ?;

            perfilUsuario.setUsuario(usuario);

            return perfilUsuarioRepository.save(perfilUsuario);
            // JPA: save(perfilUsuario)
            // Internamente en SQL :
            // INSERT INTO perfil_usuario (documento, telefono, usuario_id) VALUES (?, ?, ?);
        }
        //--------------------READ------------------------------
        @Override
        public List<PerfilUsuario> listarPerfUsu() {
            return perfilUsuarioRepository.findAll();
            // JPA: findAll()
            // Internamente en SQL:
            // SELECT * FROM perfil_usuario;
        }

        //-----------------------UPDATE---------------------------
        @Override
        public PerfilUsuario actualizarPerfUsu(Long id, PerfilUsuario perfilUsuario) {// id del perfil
            //se valida antes si existe usuario
           // existe el perfil que quiero actualizar?
            PerfilUsuario existente = perfilUsuarioRepository.findById(id).orElseThrow(()->
                    new ResponseStatusException(HttpStatus.NOT_FOUND,"PerfilUsuario no encontrada"));
            // JPA: findById(id)
            // Internamente en SQL :
            // SELECT * FROM perfil_usuario WHERE id = ?;
//-----------------------------------------------------------------------------------------------------------
            // PATCH: solo actualiza si vienen datos
            //el perfil no puede cambiar de usuario

            if (perfilUsuario.getDocumento()!=null){
                existente.setDocumento(perfilUsuario.getDocumento());
            }
            if (perfilUsuario.getTelefono() !=null){
                existente.setTelefono(perfilUsuario.getTelefono());}
//-----------------------------------------------------------------------------------------------------------
            return perfilUsuarioRepository.save(existente);
            // JPA: save(existente)
            // Como el perfil ya existe, en SQL :
            // UPDATE perfil_usuario SET documento = ?, telefono = ? WHERE id = ?;

        }
        //-------------------DELETE-------------------------------
        public void EliminarPerfUsu(Long id){ // ID del PERFIL // Busca perfil con ese id
            PerfilUsuario perfil = perfilUsuarioRepository.findById(id) // Si lo encuentra lo guarda en la variable perfil
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Perfil no encontrado"));
            // JPA: findById(id)
            // Internamente en SQL:
            // SELECT * FROM perfil_usuario WHERE id = ?;
//-----------------------------------------------------------------------------------------------------------
            Usuario usuario = perfil.getUsuario();// Obtiene el usuario que esta asociado a ese perfil

            if(usuario != null){ // Verifica que el perfil este asociado con un usuario y exista
                usuario.setPerfil(null);//  el usuario ya no tendra perfil
                usuarioRepository.save(usuario); // Guarda el usuario nuevamente en BD (perfil = null) no tiene perfil
                // JPA: save(usuario)
                // internamente SQL ejecuta:
                // UPDATE usuario SET perfil_id = NULL WHERE id = ?;
            }
//-----------------------------------------------------------------------------------------------------------
            perfilUsuarioRepository.delete(perfil); // elimina el perfil de la base de datos
                                                    // usando el objeto perfil del perfilusuario
            // JPA: delete(perfil)
            // Internamente SQL ejecuta:
            // DELETE FROM perfil_usuario WHERE id = ?;
        }
    
}
