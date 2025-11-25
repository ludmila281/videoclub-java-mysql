package dao;

import conexion.Conexion;
import modelo.Alquiler;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlquilerDAO {

    private final Connection conn;

    public AlquilerDAO() {
        conn = Conexion.getConexion(); // Asegurate de que Conexion tiene getConexion()
    }

    // Agregar un nuevo alquiler
    public boolean agregarAlquiler(Alquiler alquiler) {
        String sql = "INSERT INTO alquileres (id_cliente, id_pelicula, fecha_alquiler, fecha_devolucion) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, alquiler.getIdCliente());
            ps.setInt(2, alquiler.getIdPelicula());
            ps.setDate(3, new java.sql.Date(alquiler.getFechaAlquiler().getTime()));
            if (alquiler.getFechaDevolucion() != null) {
                ps.setDate(4, new java.sql.Date(alquiler.getFechaDevolucion().getTime()));
            } else {
                ps.setNull(4, java.sql.Types.DATE);
            }
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    // Eliminar un alquiler por id
    public boolean eliminarAlquiler(int id) {
        String sql = "DELETE FROM alquileres WHERE id_alquiler = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    // Listar todos los alquileres
    public List<Alquiler> listarAlquileres() {
        List<Alquiler> lista = new ArrayList<>();
        String sql = "SELECT * FROM alquileres";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Alquiler a = new Alquiler();
                a.setIdAlquiler(rs.getInt("id_alquiler"));
                a.setIdCliente(rs.getInt("id_cliente"));
                a.setIdPelicula(rs.getInt("id_pelicula"));
                a.setFechaAlquiler(rs.getDate("fecha_alquiler"));
                a.setFechaDevolucion(rs.getDate("fecha_devolucion"));
                lista.add(a);
            }
        } catch (SQLException e) {
        }
        return lista;
    }
}
