package com.example.demo.Service;


import com.example.demo.Model.Usuario;
import com.example.demo.Repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
    public class UsuarioServiceImpl implements UsuarioService{

        private final UsuarioRepository usuarioRepository;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }//se genera el constructor

        //------------------CREATE--------------------------------
        @Override
        public Usuario guardarUsu(Usuario usuario) {
            return usuarioRepository.save(usuario);
            // JPA: .save(usuario)
            // Internamente SQL :
            // INSERT INTO usuario (nombre, correo, ...) VALUES (?, ? , ...);
        }
        //--------------------READ------------------------------
        @Override
        public List<Usuario> listarUsu() {
            return usuarioRepository.findAll();
            // JPA: findAll()
            // Internamente SQL :
            // SELECT * FROM usuario;
        }

        //-----------------------UPDATE---------------------------
        @Override
        public Usuario actualizarUsu(Long id, Usuario usuario) {

            Usuario existente = usuarioRepository.findById(id).orElseThrow(()->
                    new ResponseStatusException(HttpStatus.NOT_FOUND,"Usuario no encontrado"));

            // JPA: findById(id)
            // Internamente SQL :
            // SELECT * FROM usuario WHERE id = ?;
            //--------------------------------------------------------------------------
            // PATCH: solo actualiza si vienen datos
            if (usuario.getNombre() !=null){
                existente.setNombre(usuario.getNombre());
            }
            if (usuario.getCorreo() !=null){
                existente.setCorreo(usuario.getCorreo());
            }// El perfil NO se actualiza aqui porque la relación se maneja desde PerfilUsuario
            //-----------------------------------------------------------------------------------
            return usuarioRepository.save(existente);
            // JPA: .save(existente)
            // Cuando el objeto ya existe, SQL ejecuta algo equivalente a:
            // UPDATE usuario SET nombre = ?, correo = ? WHERE id = ?;

        }
        //-------------------DELETE-------------------------------
        @Override
        public void EliminarUsu(Long id) {
            Usuario existente = usuarioRepository.findById(id).orElseThrow(()->
                    new ResponseStatusException(HttpStatus.NOT_FOUND,"La Usuario con ID:" +id+" NO EXISTE"));
            // JPA: findById(id)
            // Internamente SQL :
            // SELECT * FROM usuario WHERE id = ?;

            usuarioRepository.deleteById(id);
            // JPA: deleteById(id)
            // Internamente SQL :
            // DELETE FROM usuario WHERE id = ?;


        }
}
