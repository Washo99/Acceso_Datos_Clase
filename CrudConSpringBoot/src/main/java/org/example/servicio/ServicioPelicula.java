package org.example.servicio;

import org.example.entidad.Pelicula;
import org.example.repositorio.PeliculaRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class ServicioPelicula {

    private final PeliculaRepositorio peliculaRepositorio;

    public ServicioPelicula(PeliculaRepositorio peliculaRepositorio){
        this.peliculaRepositorio = peliculaRepositorio;
    }

    public Pelicula crearPelicula ( Pelicula pelicula){
        return peliculaRepositorio.save(pelicula);
    }

    public List<Pelicula> listarPelicula(){
        return peliculaRepositorio.findAll();
    }

    public Optional<Pelicula> buscarPorId(Long id){
        return peliculaRepositorio.findById(id);
    }

    public Pelicula actualizarPelicula(Long id, Pelicula datosActualizados){
        return peliculaRepositorio.findById(id).map(pelicula ->{
                    pelicula.setTitulo(datosActualizados.getTitulo());
                    pelicula.setDuracion_minutos(datosActualizados.getDuracion_minutos());
                    pelicula.setGenero(datosActualizados.getGenero());
                    pelicula.setDuracion_minutos(datosActualizados.getDuracion_minutos());
                    pelicula.setDirector(datosActualizados.getDirector());
                    pelicula.setSinopsis(datosActualizados.getSinopsis());
                    pelicula.setFecha_estreno(datosActualizados.getFecha_estreno());
                    pelicula.setPopularidad(datosActualizados.getPopularidad());
                    pelicula.setActiva(datosActualizados.getActiva());
                    pelicula.setFecha_baja(datosActualizados.getFecha_baja());
                    pelicula.setClasificacion(datosActualizados.getClasificacion());
                    return peliculaRepositorio.save(pelicula);
                })
                .orElseThrow(() -> new RuntimeException("Pelicula no encontrada con id " + id));

    }
    public void eliminarPelicula(Long id){
        peliculaRepositorio.deleteById(id);
    }
}
