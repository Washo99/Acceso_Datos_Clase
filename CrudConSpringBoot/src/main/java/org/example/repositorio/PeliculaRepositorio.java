package org.example.repositorio;

import org.example.entidad.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PeliculaRepositorio extends JpaRepository<Pelicula , Long>{
}
