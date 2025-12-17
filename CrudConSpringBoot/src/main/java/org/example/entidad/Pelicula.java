package org.example.entidad;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "peliculas")
public class Pelicula {

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id_pelicula")
    private Long idpelicula;

    @Column (name = "titulo")
    private String titulo;

    @Column (name = "duracion_minutos")
    private int duracion_minutos;

    @Column (name = "genero")
    private String genero;

    @Column (name = "clasificacion")
    private String clasificacion;

    @Column (name = "director")
    private String director;

    @Column (name = "sinopsis")
    private String sinopsis;

    @Column (name = "fecha_estreno")
    private LocalDate fecha_estreno;

    @Column (name = "popularidad")
    private int popularidad;

    @Column (name = "activa")
    private Boolean activa;

    @Column (name = "fecha_baja")
    private LocalDate fecha_baja;

    public Long getIdpelicula() {
        return idpelicula;
    }

   /* public void setIdpelicula(Long idempleado) {
        this.idpelicula = idpelicula;
    }*/

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracion_minutos() {
        return duracion_minutos;
    }

    public void setDuracion_minutos(int duracion_minutos) {
        this.duracion_minutos = duracion_minutos;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getSinopsis() {
        return sinopsis;
    }

    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }

    public LocalDate getFecha_estreno() {
        return fecha_estreno;
    }

    public void setFecha_estreno(LocalDate fecha_estreno) {
        this.fecha_estreno = fecha_estreno;
    }

    public int getPopularidad() {
        return popularidad;
    }

    public void setPopularidad(int popularidad) {
        this.popularidad = popularidad;
    }

    public Boolean getActiva() {
        return activa;
    }

    public void setActiva(Boolean activa) {
        this.activa = activa;
    }

    public LocalDate getFecha_baja() {
        return fecha_baja;
    }

    public void setFecha_baja(LocalDate fecha_baja) {
        this.fecha_baja = fecha_baja;
    }
}
