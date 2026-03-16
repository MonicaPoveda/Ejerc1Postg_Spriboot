package com.example.demo.Model;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

@Entity
@Table(name= "Libros")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, length = 120)
    private String titulo;

    @Column (nullable = false, length = 100)
    private String autor;

    @Column (name= "anio_publicacion", nullable = false)
    private Long anio_publicacion;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "categoria_id", nullable = false)
    //@JsonBackReference
    @JsonIgnoreProperties("libros")

    //@JsonBackReference //administra que no haga ciclos infinitos
    // @JsonBackReference le dice a Jackson (el que convierte a JSON):
    //No serialices este campo cuando respondas al cliente.
    private Categoria categoria;

    public Libro() {
    }

    public Libro(Long id, String titulo, String autor, Long anio_publicacion, Categoria categoria) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.anio_publicacion = anio_publicacion;
        this.categoria = categoria;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Long getAnio_publicacion() {
        return anio_publicacion;
    }

    public void setAnio_publicacion(Long anio_publicacion) {
        this.anio_publicacion = anio_publicacion;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", anio_publicacion=" + anio_publicacion +
                ", categoria=" + categoria +
                '}';
    }
}