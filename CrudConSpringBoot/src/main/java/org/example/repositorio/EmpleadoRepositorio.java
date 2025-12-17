package org.example.repositorio;

import org.example.entidad.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpleadoRepositorio extends JpaRepository<Empleado, Long> {
    //Al heredar de la clase JpaRepository se heredan los metodos crud
}
