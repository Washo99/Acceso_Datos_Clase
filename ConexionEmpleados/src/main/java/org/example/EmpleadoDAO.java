package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO {

    public boolean insertar(Empleado emp){
           String sql = "INSERT INTO empleados (nombre, puesto, tipo_jornada, email, telefono, fecha_contratacion, salario_hora, activo) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, emp.getNombre());
            ps.setString(2, emp.getPuesto());
            ps.setString(3, emp.getTipoJornada());
            ps.setString(4, emp.getEmail());
            ps.setString(5, emp.getTelefono());
            ps.setDate(6, emp.getFechaContratacion());
            ps.setDouble(7, emp.getSalarioHora());
            ps.setBoolean(8, emp.isActivo());

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println(" Error insertando empleado: " + e.getMessage());
            return false;
        }
    }


    public List<Empleado> listarTodos() {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT * FROM empleados";

        try (Connection conn = Conexion.conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Empleado emp = new Empleado(
                        rs.getInt("id_empleado"),
                        rs.getString("nombre"),
                        rs.getString("puesto"),
                        rs.getString("tipo_jornada"),
                        rs.getString("email"),
                        rs.getString("telefono"),
                        rs.getDate("fecha_contratacion"),
                        rs.getDouble("salario_hora"),
                        rs.getBoolean("activo")
                );
                lista.add(emp);
            }

        } catch (SQLException e) {
            System.out.println(" Error leyendo empleados: " + e.getMessage());
        }

        return lista;
    }


    public Empleado buscarPorId(int id) {
        String sql = "SELECT * FROM empleados WHERE id_empleado=?";
        Empleado emp = null;

        try (Connection conn = Conexion.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                emp = new Empleado(
                        rs.getInt("id_empleado"),
                        rs.getString("nombre"),
                        rs.getString("puesto"),
                        rs.getString("tipo_jornada"),
                        rs.getString("email"),
                        rs.getString("telefono"),
                        rs.getDate("fecha_contratacion"),
                        rs.getDouble("salario_hora"),
                        rs.getBoolean("activo")
                );
            }

        } catch (SQLException e) {
            System.out.println(" Error buscando empleado: " + e.getMessage());
        }

        return emp;
    }


    public boolean actualizar(Empleado emp) {
        String sql = "UPDATE empleados SET nombre=?, puesto=?, tipo_jornada=?, email=?, telefono=?, fecha_contratacion=?, salario_hora=?, activo=? " +
                "WHERE id_empleado=?";

        try (Connection conn = Conexion.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, emp.getNombre());
            ps.setString(2, emp.getPuesto());
            ps.setString(3, emp.getTipoJornada());
            ps.setString(4, emp.getEmail());
            ps.setString(5, emp.getTelefono());
            ps.setDate(6, emp.getFechaContratacion());
            ps.setDouble(7, emp.getSalarioHora());
            ps.setBoolean(8, emp.isActivo());
            ps.setInt(9, emp.getIdEmpleado());

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println(" Error actualizando empleado: " + e.getMessage());
            return false;
        }
    }


    public boolean eliminar(int id) {
        String sql = "DELETE FROM empleados WHERE id_empleado=?";

        try (Connection conn = Conexion.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println(" Error eliminando empleado: " + e.getMessage());
            return false;
        }
    }
}


