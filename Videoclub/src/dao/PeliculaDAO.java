/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import conexion.Conexion;
import modelo.Pelicula;

/**
 *
 * @author Ludmila Villegas
 */
public class PeliculaDAO {
    
    private Connection conn;

    public PeliculaDAO() {
        conn = Conexion.getConexion();
    }

    public void agregarPelicula(Pelicula p) {
        String sql = "INSERT INTO peliculas (titulo, genero, anio, disponible) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getTitulo());
            ps.setString(2, p.getGenero());
            ps.setInt(3, p.getAnio());
            ps.setBoolean(4, p.isDisponible());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al agregar película: " + e.getMessage());
        }
    }

    public List<Pelicula> listarPeliculas() {
        List<Pelicula> lista = new ArrayList<>();
        String sql = "SELECT * FROM peliculas";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Pelicula p = new Pelicula(
                        rs.getInt("id_pelicula"),
                        rs.getString("titulo"),
                        rs.getString("genero"),
                        rs.getInt("anio"),
                        rs.getBoolean("disponible")
                );
                lista.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar películas: " + e.getMessage());
        }
        return lista;
    }

    public void actualizarPelicula(Pelicula p) {
        String sql = "UPDATE peliculas SET titulo=?, genero=?, anio=?, disponible=? WHERE id_pelicula=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getTitulo());
            ps.setString(2, p.getGenero());
            ps.setInt(3, p.getAnio());
            ps.setBoolean(4, p.isDisponible());
            ps.setInt(5, p.getId_pelicula());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al actualizar película: " + e.getMessage());
        }
    }

    public void eliminarPelicula(int id) {
        String sql = "DELETE FROM peliculas WHERE id_pelicula=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al eliminar película: " + e.getMessage());
        }
    }
}

    
