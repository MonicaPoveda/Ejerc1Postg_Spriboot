package com.example.demo.Repository;

import com.example.demo.Model.PerfilUsuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PerfilUsuarioRepository extends JpaRepository<PerfilUsuario, Long> {
    //consultas a las bases de datos
}
