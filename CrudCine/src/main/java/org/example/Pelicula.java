package org.example;

import java.time.LocalDate;

public class Pelicula {
    private int idPelicula;
    private String titulo;
    private int duracionMinutos;
    private String genero;
    private String clasificacion;
    private String director;
    private String sinopsis;
    private LocalDate fechaEstreno;
    private int popularidad;
    private boolean activa;
    private LocalDate fechaBaja;

    public Pelicula(int idPelicula, String titulo, int duracionMinutos, String genero, String clasificacion,
                    String director, String sinopsis, LocalDate fechaEstreno, int popularidad,
                    boolean activa, LocalDate fechaBaja) {

        this.idPelicula = idPelicula;
        this.titulo = titulo;
        this.duracionMinutos = duracionMinutos;
        this.genero = genero;
        this.clasificacion = clasificacion;
        this.director = director;
        this.sinopsis = sinopsis;
        this.fechaEstreno = fechaEstreno;
        this.popularidad = popularidad;
        this.activa = activa;
        this.fechaBaja = fechaBaja;
    }

    public int getIdPelicula() {
        return idPelicula;
    }

    public void setIdPelicula(int idPelicula) {
        this.idPelicula = idPelicula;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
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

    public LocalDate getFechaEstreno() {
        return fechaEstreno;
    }

    public void setFechaEstreno(LocalDate fechaEstreno) {
        this.fechaEstreno = fechaEstreno;
    }

    public int getPopularidad() {
        return popularidad;
    }

    public void setPopularidad(int popularidad) {
        this.popularidad = popularidad;
    }

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activo) {
        this.activa = activo;
    }

    public LocalDate getFechaBaja() {
        return fechaBaja;
    }

    public void setFechaBaja(LocalDate fechaBaja) {
        this.fechaBaja = fechaBaja;
    }
}



