package org.example.controller;

import org.example.entidad.Empleado;
import org.example.servicio.ServicioEmpleado;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/empleados")

public class EmpleadoController {

    private final ServicioEmpleado servicio;

    public EmpleadoController(ServicioEmpleado servicio){
        this.servicio = servicio;
    }

    //Crear el empleado
    @PostMapping
    public Empleado crear(@RequestBody Empleado empleado){
        return servicio.crearEmpleado(empleado);
    }

    //Listar todos
    @GetMapping
    public List<Empleado> listar(){
        return servicio.listarEmpleado();
    }

    //Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Empleado> obtenerPorId(@PathVariable Long id){
        return servicio.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    //Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<Empleado> actualizar(@PathVariable Long id, @RequestBody Empleado datos){
        return servicio.buscarPorId(id).map(e -> {
            datos.setIdempleado(id);
            return ResponseEntity.ok(servicio.actualizarEmpleado(id, datos));
        })
                .orElse(ResponseEntity.notFound().build());
    }

    //Eliminar
    @DeleteMapping("/¨{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        servicio.eliminarEmpleado(id);
        return  ResponseEntity.noContent().build();
    }
}
