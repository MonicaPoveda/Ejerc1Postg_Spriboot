package com.example.demo.Repository;
import com.example.demo.Model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibroRepository extends JpaRepository<Libro, Long> {
        //consultas a las bases de datos
    }

