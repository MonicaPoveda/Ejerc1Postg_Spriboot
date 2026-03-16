package com.example.demo.Service;

import com.example.demo.Model.PerfilUsuario;

import java.util.List;

public interface PerfilUsuarioService {
    //construir metodos

    //metodo listar perfilUsuarios
    List<PerfilUsuario> listarPerfUsu();

    //guardar perfilUsuario
    PerfilUsuario guardarPerfUsu(Long id,PerfilUsuario perfilUsuario);

    //eliminar perfilUsuario
    void EliminarPerfUsu(Long id);

    //actualizar datos
    PerfilUsuario actualizarPerfUsu (Long id, PerfilUsuario perfilUsuario);
}
