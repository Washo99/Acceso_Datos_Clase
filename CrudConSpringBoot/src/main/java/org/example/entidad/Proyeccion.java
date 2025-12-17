package org.example.entidad;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "proyecciones")

public class Proyeccion {

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id_proyeccion")
    private Long idproyeccion;

    @Column (name = "id_pelicula")
    private int idpelicula;

    @Column (name = "id_sala")
    private int idsala;

    @Column (name = "fecha_hora_inicio")
    private LocalDate fecha_hora_inicio;

    @Column (name = "fecha_hora_fin")
    private LocalDate fecha_hora_fin;

    @Column (name = "precio_entrada")
    private BigDecimal precio_entrada;

    @Column (name = "asientos_disponibles")
    private int asientos_disponibles;

    public Long getIdproyeccion() {
        return idproyeccion;
    }

    /*public void setIdproyeccion(Long idproyeccion) {
        this.idproyeccion = idproyeccion;
    }*/

    public int getIdpelicula() {
        return idpelicula;
    }

    public void setIdpelicula(int idpelicula) {
        this.idpelicula = idpelicula;
    }

    public int getIdsala() {
        return idsala;
    }

    public void setIdsala(int idsala) {
        this.idsala = idsala;
    }

    public LocalDate getFecha_hora_inicio() {
        return fecha_hora_inicio;
    }

    public void setFecha_hora_inicio(LocalDate fecha_hora_inicio) {
        this.fecha_hora_inicio = fecha_hora_inicio;
    }

    public LocalDate getFecha_hora_fin() {
        return fecha_hora_fin;
    }

    public void setFecha_hora_fin(LocalDate fecha_hora_fin) {
        this.fecha_hora_fin = fecha_hora_fin;
    }

    public BigDecimal getPrecio_entrada() {
        return precio_entrada;
    }

    public void setPrecio_entrada(BigDecimal precio_entrada) {
        this.precio_entrada = precio_entrada;
    }

    public int getAsientos_disponibles() {
        return asientos_disponibles;
    }

    public void setAsientos_disponibles(int asientos_disponibles) {
        this.asientos_disponibles = asientos_disponibles;
    }
}
