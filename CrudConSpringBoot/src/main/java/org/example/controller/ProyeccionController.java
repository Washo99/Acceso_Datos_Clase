package org.example.controller;

import org.example.entidad.Proyeccion;
import org.example.servicio.ServicioProyeccion;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/proyecciones")

public class ProyeccionController {

    private final ServicioProyeccion servicio;

    public ProyeccionController(ServicioProyeccion servicio){
        this.servicio = servicio;
    }

    @PostMapping
    public Proyeccion crear(@RequestBody Proyeccion proyeccion){
        return servicio.crearProyeccion(proyeccion);
    }
    @GetMapping
    public List<Proyeccion> listar(){
        return servicio.listarProyeccion();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Proyeccion> obtenerPorId(@PathVariable Long id){
        return servicio.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping
    public ResponseEntity<Proyeccion> actualizar(
            @PathVariable Long id,
            @RequestBody Proyeccion datos){
        return ResponseEntity.ok(servicio.actualizarProyeccion(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        servicio.eliminarProyeccion(id);
        return ResponseEntity.noContent().build();
    }


}
