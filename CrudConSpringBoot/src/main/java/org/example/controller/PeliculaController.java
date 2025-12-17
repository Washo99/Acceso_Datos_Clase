package org.example.controller;

import org.example.entidad.Pelicula;
import org.example.entidad.Proyeccion;
import org.example.servicio.ServicioPelicula;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/peliculas")

public class PeliculaController {

    private final ServicioPelicula servicio;

    public PeliculaController(ServicioPelicula servicio){
        this.servicio = servicio;
    }

    @PostMapping
    public Pelicula crear(@RequestBody Pelicula pelicula){
        return servicio.crearPelicula(pelicula);
    }

    @GetMapping
    public List<Pelicula> listar(){
        return servicio.listarPelicula();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pelicula> obtenerPorId(@PathVariable Long id){
        return servicio.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping
    public ResponseEntity<Pelicula> actualizar(
            @PathVariable Long id,
            @RequestBody Pelicula datos){
        return ResponseEntity.ok(servicio.actualizarPelicula(id, datos));
    }

    @DeleteMapping("/¨{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        servicio.eliminarPelicula(id);
        return ResponseEntity.noContent().build();
    }
}

