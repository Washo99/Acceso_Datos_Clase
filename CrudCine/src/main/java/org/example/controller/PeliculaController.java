package org.example.controller;

import org.example.entidad.Pelicula;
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
    public ResponseEntity<Pelicula> obtenerPorId(@PathVariable Long id, @RequestBody Pelicula datos){
        return servicio.buscarPorId(id).map(p ->{
            datos.setIdempleado(id);
            return ResponseEntity.ok(servicio.actualizarPelicula(id, datos));
        })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/¨{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
       servicio.eliminarPelicula(id);
       return ResponseEntity.noContent().build();
    }
}
