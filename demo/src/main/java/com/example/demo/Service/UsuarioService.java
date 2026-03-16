package com.example.demo.Service;

import com.example.demo.Model.Usuario;
import java.util.List;

public interface UsuarioService {

    //construir metodos

    //metodo listar Usuarios
    List<Usuario> listarUsu();

    //guardar Usuarios
    Usuario guardarUsu(Usuario usuario);

    //eliminar Usuario
    void EliminarUsu(Long id);

    //actualizar datos
    Usuario actualizarUsu (Long id, Usuario usuario);
}

