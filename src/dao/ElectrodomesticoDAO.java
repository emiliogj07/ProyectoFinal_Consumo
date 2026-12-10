/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Climatizacion;
import modelo.Electrodomestico;
import modelo.Electronica;
import modelo.LineaBlanca;
import util.ConexionDB;

public class ElectrodomesticoDAO {

    public boolean insertar(Electrodomestico eq) {
        String sql = "INSERT INTO electrodomesticos "
                   + "(usuario_id, nombre, categoria, potencia_watts, horas_uso_diario, cantidad, encendido) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        Connection conn = ConexionDB.getInstancia().getConexion();

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, eq.getUsuarioId());
            ps.setString(2, eq.getNombre().trim());
            ps.setString(3, eq.getCategoria());
            ps.setDouble(4, eq.getPotenciaWatts());
            ps.setDouble(5, eq.getHorasUsoDiario());
            ps.setInt(6, eq.getCantidad());
            ps.setBoolean(7, eq.isEncendido());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar electrodomestico: " + e.getMessage());
        }
        return false;
    }

    // Guarda varios equipos en una sola operacion (usado al importar CSV/TXT)
    public int insertarLote(List<Electrodomestico> lista) {
        String sql = "INSERT INTO electrodomesticos "
                   + "(usuario_id, nombre, categoria, potencia_watts, horas_uso_diario, cantidad, encendido) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        Connection conn = ConexionDB.getInstancia().getConexion();
        int insertados = 0;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (Electrodomestico eq : lista) {
                ps.setInt(1, eq.getUsuarioId());
                ps.setString(2, eq.getNombre().trim());
                ps.setString(3, eq.getCategoria());
                ps.setDouble(4, eq.getPotenciaWatts());
                ps.setDouble(5, eq.getHorasUsoDiario());
                ps.setInt(6, eq.getCantidad());
                ps.setBoolean(7, eq.isEncendido());
                ps.addBatch();
            }
            int[] resultados = ps.executeBatch();
            for (int r : resultados) {
                if (r > 0 || r == PreparedStatement.SUCCESS_NO_INFO) {
                    insertados++;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al importar lote de equipos: " + e.getMessage());
        }
        return insertados;
    }

    public List<Electrodomestico> listarPorUsuario(int usuarioId) {
        List<Electrodomestico> lista = new ArrayList<>();
        String sql = "SELECT id, usuario_id, nombre, categoria, potencia_watts, horas_uso_diario, cantidad, encendido "
                   + "FROM electrodomesticos WHERE usuario_id = ? ORDER BY id DESC";
        Connection conn = ConexionDB.getInstancia().getConexion();

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(construirDesdeResultSet(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al listar electrodomesticos: " + e.getMessage());
        }
        return lista;
    }

    public boolean actualizar(Electrodomestico eq) {
        String sql = "UPDATE electrodomesticos SET nombre = ?, categoria = ?, potencia_watts = ?, "
                   + "horas_uso_diario = ?, cantidad = ?, encendido = ? WHERE id = ?";
        Connection conn = ConexionDB.getInstancia().getConexion();

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, eq.getNombre().trim());
            ps.setString(2, eq.getCategoria());
            ps.setDouble(3, eq.getPotenciaWatts());
            ps.setDouble(4, eq.getHorasUsoDiario());
            ps.setInt(5, eq.getCantidad());
            ps.setBoolean(6, eq.isEncendido());
            ps.setInt(7, eq.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar electrodomestico: " + e.getMessage());
        }
        return false;
    }

    public boolean cambiarEstadoEncendido(int id, boolean encendido) {
        String sql = "UPDATE electrodomesticos SET encendido = ? WHERE id = ?";
        Connection conn = ConexionDB.getInstancia().getConexion();

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBoolean(1, encendido);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al cambiar estado del equipo: " + e.getMessage());
        }
        return false;
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM electrodomesticos WHERE id = ?";
        Connection conn = ConexionDB.getInstancia().getConexion();

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar electrodomestico: " + e.getMessage());
        }
        return false;
    }
    
    public List<Electrodomestico> buscarPorCriterio(int usuarioId, String criterio) {
    List<Electrodomestico> lista = new ArrayList<>();
    String sql = "SELECT id, usuario_id, nombre, categoria, potencia_watts, horas_uso_diario, cantidad, encendido "
               + "FROM electrodomesticos "
               + "WHERE usuario_id = ? AND (CAST(id AS CHAR) LIKE ? OR nombre LIKE ? OR categoria LIKE ?) "
               + "ORDER BY id DESC";
    Connection conn = ConexionDB.getInstancia().getConexion();
    if (conn == null) {
        return lista;
    }
    String patron = "%" + criterio.trim() + "%";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, usuarioId);
        ps.setString(2, patron);
        ps.setString(3, patron);
        ps.setString(4, patron);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(construirDesdeResultSet(rs));
            }
        }
    } catch (SQLException e) {
        System.err.println("Error al buscar electrodomesticos: " + e.getMessage());
    }
    return lista;
}

    // Crea la subclase correspondiente segun la categoria guardada en MySQL
    private Electrodomestico construirDesdeResultSet(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        int usuarioId = rs.getInt("usuario_id");
        String nombre = rs.getString("nombre");
        String categoria = rs.getString("categoria");
        double watts = rs.getDouble("potencia_watts");
        double horas = rs.getDouble("horas_uso_diario");
        int cantidad = rs.getInt("cantidad");
        boolean encendido = rs.getBoolean("encendido");

        switch (categoria) {
            case "CLIMATIZACION":
                return new Climatizacion(id, usuarioId, nombre, watts, horas, cantidad, encendido);
            case "LINEA_BLANCA":
                return new LineaBlanca(id, usuarioId, nombre, watts, horas, cantidad, encendido);
            default:
                return new Electronica(id, usuarioId, nombre, watts, horas, cantidad, encendido);
        }
    }
}