package org.example.entidad;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "empleados")
public class Empleado {

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id_empleado")
    private Long idempleado;

    @Column (name = "nombre")
    private String nombre;

    @Column (name = "puesto")
    private String puesto;

    @Column (name = "tipo_jornada")
    private String tipo_jornada;

    @Column (name = "email")
    private String email;

    @Column (name = "telefono")
    private String telefono;

    @Column (name = "fecha_contratacion")
    private LocalDate fechaContratacion;

    @Column (name = "salario_hora")
    private BigDecimal salarioHora;

    @Column (name = "activo")
    private Boolean activo;

    public Empleado() {}

    public Long getIdempleado() {
        return idempleado;
    }

    //public void setIdempleado(Long idempleado) {
      //  this.idempleado = idempleado;
    //}

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public String getTipo_jornada() {
        return tipo_jornada;
    }

    public void setTipo_jornada(String tipo_jornada) {
        this.tipo_jornada = tipo_jornada;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public LocalDate getFechaContratacion() {
        return fechaContratacion;
    }

    public void setFechaContratacion(LocalDate fechaContratacion) {
        this.fechaContratacion = fechaContratacion;
    }

    public BigDecimal getSalarioHora() {
        return salarioHora;
    }

    public void setSalarioHora(BigDecimal salarioHora) {
        this.salarioHora = salarioHora;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
}
