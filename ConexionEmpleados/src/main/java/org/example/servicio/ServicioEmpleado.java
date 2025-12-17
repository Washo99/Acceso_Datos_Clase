package org.example.servicio;

import org.example.entidad.Empleado;
import org.example.repositorio.EmpleadoRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class ServicioEmpleado {

    private final EmpleadoRepositorio empleadoRepositorio;

    public ServicioEmpleado(EmpleadoRepositorio empleadoRepositorio) {
        this.empleadoRepositorio = empleadoRepositorio;
    }

    //Métodos del CRUD (crear, leer, actualizar y eliminar)

    //Crear empleado
    public Empleado crearEmpleado(Empleado empleado){
        return empleadoRepositorio.save(empleado);
    }

    //Leer todos los empleados
    public List<Empleado> listarEmpleado(){
        return empleadoRepositorio.findAll();
    }

    //Leer empleado por id
    public Optional<Empleado> buscarPorId(Long id){

        return empleadoRepositorio.findById(id);
    }

    public Empleado actualizarEmpleado(Long id, Empleado datosActualizados){
        return empleadoRepositorio.findById(id).map(empleado -> {
                    empleado.setNombre(datosActualizados.getNombre());
                    empleado.setPuesto(datosActualizados.getPuesto());
                    empleado.setTipo_jornada(datosActualizados.getTipo_jornada());
                    empleado.setEmail(datosActualizados.getEmail());
                    empleado.setTelefono(datosActualizados.getTelefono());
                    empleado.setFechaContratacion(datosActualizados.getFechaContratacion());
                    empleado.setSalarioHora(datosActualizados.getSalarioHora());
                    empleado.setActivo(datosActualizados.getActivo());
                    return empleadoRepositorio.save(empleado);
                })
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado con id " + id));
    }

    // Eliminar
    public void eliminarEmpleado(Long id) {

        empleadoRepositorio.deleteById(id);
    }

}

