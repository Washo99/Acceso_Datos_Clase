package org.example;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PeliculaDAO {

    public boolean insertar(Pelicula p) {
        String sql = "INSERT INTO peliculas (titulo, duracion_minutos, genero, clasificacion, director, sinopsis, fecha_estreno, popularidad, activa, fecha_baja) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionCine.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getTitulo());
            ps.setInt(2, p.getDuracionMinutos());
            ps.setString(3, p.getGenero());
            ps.setString(4, p.getClasificacion());
            ps.setString(5, p.getDirector());
            ps.setString(6, p.getSinopsis());
            ps.setDate(7, p.getFechaEstreno() != null ? Date.valueOf(p.getFechaEstreno()) : null);
            ps.setInt(8, p.getPopularidad());
            ps.setBoolean(9, p.isActiva());
            ps.setDate(10, p.getFechaBaja() != null ? Date.valueOf(p.getFechaBaja()) : null);

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error insertando película: " + e.getMessage());
            return false;
        }
    }


    public List<Pelicula> listarTodos() {
        List<Pelicula> lista = new ArrayList<>();
        String sql = "SELECT * FROM peliculas";

        try (Connection conn = ConexionCine.conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Pelicula p = new Pelicula(
                        rs.getInt("id_pelicula"),
                        rs.getString("titulo"),
                        rs.getInt("duracion_minutos"),
                        rs.getString("genero"),
                        rs.getString("clasificacion"),
                        rs.getString("director"),
                        rs.getString("sinopsis"),
                        rs.getDate("fecha_estreno") != null ? rs.getDate("fecha_estreno").toLocalDate() : null,
                        rs.getInt("popularidad"),
                        rs.getBoolean("activa"),
                        rs.getDate("fecha_baja") != null ? rs.getDate("fecha_baja").toLocalDate() : null
                );

                lista.add(p);
            }

        } catch (SQLException e) {
            System.out.println("Error leyendo películas: " + e.getMessage());
        }

        return lista;
    }


    public Pelicula buscarPorId(int id) {
        String sql = "SELECT * FROM peliculas WHERE id_pelicula=?";
        Pelicula p = null;

        try (Connection conn = ConexionCine.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                p = new Pelicula(
                        rs.getInt("id_pelicula"),
                        rs.getString("titulo"),
                        rs.getInt("duracion_minutos"),
                        rs.getString("genero"),
                        rs.getString("clasificacion"),
                        rs.getString("director"),
                        rs.getString("sinopsis"),
                        rs.getDate("fecha_estreno") != null ? rs.getDate("fecha_estreno").toLocalDate() : null,
                        rs.getInt("popularidad"),
                        rs.getBoolean("activa"),
                        rs.getDate("fecha_baja") != null ? rs.getDate("fecha_baja").toLocalDate() : null
                );
            }

        } catch (SQLException e) {
            System.out.println("Error buscando película: " + e.getMessage());
        }

        return p;
    }


    public boolean actualizar(Pelicula p) {
        String sql = "UPDATE peliculas SET titulo=?, duracion_minutos=?, genero=?, clasificacion=?, director=?, sinopsis=?, fecha_estreno=?, popularidad=?, activa=?, fecha_baja=? "
                + "WHERE id_pelicula=?";

        try (Connection conn = ConexionCine.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getTitulo());
            ps.setInt(2, p.getDuracionMinutos());
            ps.setString(3, p.getGenero());
            ps.setString(4, p.getClasificacion());
            ps.setString(5, p.getDirector());
            ps.setString(6, p.getSinopsis());
            ps.setDate(7, p.getFechaEstreno() != null ? Date.valueOf(p.getFechaEstreno()) : null);
            ps.setInt(8, p.getPopularidad());
            ps.setBoolean(9, p.isActiva());
            ps.setDate(10, p.getFechaBaja() != null ? Date.valueOf(p.getFechaBaja()) : null);
            ps.setInt(11, p.getIdPelicula());

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error actualizando película: " + e.getMessage());
            return false;
        }
    }


    public boolean eliminar(int id) {
        String sql = "DELETE FROM peliculas WHERE id_pelicula=?";

        try (Connection conn = ConexionCine.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error eliminando película: " + e.getMessage());
            return false;
        }
    }
}

