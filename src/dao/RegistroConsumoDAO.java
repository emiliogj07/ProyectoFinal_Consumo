/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.RegistroConsumo;
import util.ConexionDB;

public class RegistroConsumoDAO {

    public boolean guardar(RegistroConsumo registro) {
        String sql = "INSERT INTO registros_consumo "
                   + "(usuario_id, fecha, mes, anio, kwh_consumidos, costo_calculado, estado) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        Connection conn = ConexionDB.getInstancia().getConexion();

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, registro.getUsuarioId());
            ps.setDate(2, Date.valueOf(registro.getFecha()));
            ps.setInt(3, registro.getMes());
            ps.setInt(4, registro.getAnio());
            ps.setDouble(5, registro.getKwhConsumidos());
            ps.setDouble(6, registro.getCostoCalculado());
            ps.setString(7, registro.getEstado());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al guardar registro de consumo: " + e.getMessage());
        }
        return false;
    }

    public List<RegistroConsumo> listarPorUsuario(int usuarioId) {
        List<RegistroConsumo> historial = new ArrayList<>();
        String sql = "SELECT id, usuario_id, fecha, mes, anio, kwh_consumidos, costo_calculado, estado "
                   + "FROM registros_consumo WHERE usuario_id = ? ORDER BY fecha DESC, id DESC";
        Connection conn = ConexionDB.getInstancia().getConexion();

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    historial.add(new RegistroConsumo(
                        rs.getInt("id"),
                        rs.getInt("usuario_id"),
                        rs.getDate("fecha").toLocalDate(),
                        rs.getInt("mes"),
                        rs.getInt("anio"),
                        rs.getDouble("kwh_consumidos"),
                        rs.getDouble("costo_calculado"),
                        rs.getString("estado")
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al listar historial de consumo: " + e.getMessage());
        }
        return historial;
    }

    public List<RegistroConsumo> listarPorMesYAnio(int usuarioId, int mes, int anio) {
        List<RegistroConsumo> historial = new ArrayList<>();
        String sql = "SELECT id, usuario_id, fecha, mes, anio, kwh_consumidos, costo_calculado, estado "
                   + "FROM registros_consumo WHERE usuario_id = ? AND mes = ? AND anio = ? "
                   + "ORDER BY fecha DESC";
        Connection conn = ConexionDB.getInstancia().getConexion();

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            ps.setInt(2, mes);
            ps.setInt(3, anio);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    historial.add(new RegistroConsumo(
                        rs.getInt("id"),
                        rs.getInt("usuario_id"),
                        rs.getDate("fecha").toLocalDate(),
                        rs.getInt("mes"),
                        rs.getInt("anio"),
                        rs.getDouble("kwh_consumidos"),
                        rs.getDouble("costo_calculado"),
                        rs.getString("estado")
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al filtrar historial: " + e.getMessage());
        }
        return historial;
    }
}