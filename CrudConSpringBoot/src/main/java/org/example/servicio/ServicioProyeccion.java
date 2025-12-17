package org.example.servicio;

import org.example.entidad.Proyeccion;
import org.example.repositorio.ProyeccionRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class ServicioProyeccion {

    private final ProyeccionRepositorio proyeccionRepositorio;

    public ServicioProyeccion(ProyeccionRepositorio proyeccionRepositorio){
        this.proyeccionRepositorio = proyeccionRepositorio;
    }

    public Proyeccion crearProyeccion ( Proyeccion proyeccion){
        return proyeccionRepositorio.save(proyeccion);
    }

    public List<Proyeccion> listarProyeccion(){
        return proyeccionRepositorio.findAll();
    }

    public Optional<Proyeccion> buscarPorId(Long id){
        return proyeccionRepositorio.findById(id);
    }

    public Proyeccion actualizarProyeccion(Long id, Proyeccion datosActualizados){
        return proyeccionRepositorio.findById(id).map(proyeccion -> {
            proyeccion.setIdpelicula(datosActualizados.getIdpelicula());
            proyeccion.setIdsala(datosActualizados.getIdsala());
            proyeccion.setFecha_hora_inicio(datosActualizados.getFecha_hora_inicio());
            proyeccion.setFecha_hora_fin(datosActualizados.getFecha_hora_fin());
            proyeccion.setPrecio_entrada(datosActualizados.getPrecio_entrada());
            proyeccion.setAsientos_disponibles(datosActualizados.getAsientos_disponibles());
            return proyeccionRepositorio.save(proyeccion);
        })
                .orElseThrow(() -> new RuntimeException("Proyección no encontrada con id" + id));
    }
    public void eliminarProyeccion(Long id){
        proyeccionRepositorio.deleteById(id);
    }
}
