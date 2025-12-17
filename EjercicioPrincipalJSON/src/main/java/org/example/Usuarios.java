package org.example;

import java.util.List;

public class Usuarios {

    private String nombre;
    private String apellido;
    private String dni;
    private List<String> telefonos;
    private List<String> correos;

    public Usuarios() {
    }

    public Usuarios(String nombre, String apellido, String dni, List<String> telefonos, List<String> correos) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.telefonos = telefonos;
        this.correos = correos;
    }

    @Override
    public String toString() {
        return "Usuarios{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", dni='" + dni + '\'' +
                ", telefonos=" + telefonos +
                ", correos=" + correos +
                '}';
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public List<String> getCorreos() { return correos; }
    public void setCorreos(List<String> correos) { this.correos = correos; }
    public List<String> getTelefonos() { return telefonos; }
    public void setTelefonos(List<String> telefonos) { this.telefonos = telefonos; }
}


