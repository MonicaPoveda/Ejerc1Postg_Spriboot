package com.example.demo.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity //BASE DE DATOS
@Table(name= "categorias") //NUEVO NOMBRE DE TABLA
public class Categoria {
    @Id
    @GeneratedValue(strategy =GenerationType.AUTO)
    private Long id;
    //       CAMPO NO NULO  |   CAMPO UNICO  |  TAMAÑO
    @Column (nullable = false, unique = true, length = 80)
    private String nombre;

    @Column (nullable = false, length = 150)
    private String descripcion;

    //onetomany: cuna categoria tiene muchoslibros
    //Mappedby: - FK de la relacion
    //Cascade: eliminacion
    //orphanRemoval: si se borra la categoria NO borra libros en auto
    @OneToMany(mappedBy = "categoria", cascade=CascadeType.ALL, orphanRemoval = false)

    @JsonManagedReference
    private List<Libro> libros = new ArrayList<>();

    public Categoria() {
    }

    public Categoria(Long id, String nombre, String descripcion, List<Libro> libros) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.libros = libros;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<Libro> getLibros() {
        return libros;
    }

    public void setLibros(List<Libro> libros) {
        this.libros = libros;
    }

    @Override
    public String toString() {
        return "Categoria{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", libros=" + libros +
                '}';
    }
}