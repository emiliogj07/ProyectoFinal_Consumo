/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import modelo.Tarifa;
import util.ConexionDB;

public class TarifaDAO {

    public List<Tarifa> listarTodas() {
        List<Tarifa> tarifas = new ArrayList<>();
        String sql = "SELECT id, nombre_tramo, rango_min, rango_max, precio_kwh, cargo_fijo "
                   + "FROM tarifas ORDER BY rango_min ASC";
        Connection conn = ConexionDB.getInstancia().getConexion();
        if (conn == null) {
            return tarifas;
        }

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                // rango_max puede venir NULL en el ultimo tramo
                Double rangoMax = rs.getObject("rango_max") != null ? rs.getDouble("rango_max") : null;

                tarifas.add(new Tarifa(
                    rs.getInt("id"),
                    rs.getString("nombre_tramo"),
                    rs.getDouble("rango_min"),
                    rangoMax,
                    rs.getDouble("precio_kwh"),
                    rs.getDouble("cargo_fijo")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar tarifas: " + e.getMessage());
        }
        return tarifas;
    }

    public boolean actualizar(Tarifa tarifa) {
        String sql = "UPDATE tarifas SET nombre_tramo = ?, rango_min = ?, rango_max = ?, "
                   + "precio_kwh = ?, cargo_fijo = ? WHERE id = ?";
        Connection conn = ConexionDB.getInstancia().getConexion();
        if (conn == null) {
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tarifa.getNombreTramo().trim());
            ps.setDouble(2, tarifa.getRangoMin());
            if (tarifa.getRangoMax() != null) {
                ps.setDouble(3, tarifa.getRangoMax());
            } else {
                ps.setNull(3, Types.DOUBLE);
            }
            ps.setDouble(4, tarifa.getPrecioKwh());
            ps.setDouble(5, tarifa.getCargoFijo());
            ps.setInt(6, tarifa.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar tarifa: " + e.getMessage());
        }
        return false;
    }

    public boolean insertar(Tarifa tarifa) {
        String sql = "INSERT INTO tarifas (nombre_tramo, rango_min, rango_max, precio_kwh, cargo_fijo) "
                   + "VALUES (?, ?, ?, ?, ?)";
        Connection conn = ConexionDB.getInstancia().getConexion();
        if (conn == null) {
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tarifa.getNombreTramo().trim());
            ps.setDouble(2, tarifa.getRangoMin());
            if (tarifa.getRangoMax() != null) {
                ps.setDouble(3, tarifa.getRangoMax());
            } else {
                ps.setNull(3, Types.DOUBLE);
            }
            ps.setDouble(4, tarifa.getPrecioKwh());
            ps.setDouble(5, tarifa.getCargoFijo());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar tarifa: " + e.getMessage());
        }
        return false;
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM tarifas WHERE id = ?";
        Connection conn = ConexionDB.getInstancia().getConexion();
        if (conn == null) {
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar tarifa: " + e.getMessage());
        }
        return false;
    }

    public List<Tarifa> buscarPorCriterio(String criterio) {
        List<Tarifa> tarifas = new ArrayList<>();
        String sql = "SELECT id, nombre_tramo, rango_min, rango_max, precio_kwh, cargo_fijo "
                   + "FROM tarifas "
                   + "WHERE CAST(id AS CHAR) LIKE ? OR nombre_tramo LIKE ? "
                   + "ORDER BY rango_min ASC";
        Connection conn = ConexionDB.getInstancia().getConexion();
        if (conn == null) {
            return tarifas;
        }

        String patron = "%" + criterio.trim() + "%";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, patron);
            ps.setString(2, patron);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Double rangoMax = rs.getObject("rango_max") != null ? rs.getDouble("rango_max") : null;
                    tarifas.add(new Tarifa(
                        rs.getInt("id"),
                        rs.getString("nombre_tramo"),
                        rs.getDouble("rango_min"),
                        rangoMax,
                        rs.getDouble("precio_kwh"),
                        rs.getDouble("cargo_fijo")
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar tarifas: " + e.getMessage());
        }
        return tarifas;
    }
}