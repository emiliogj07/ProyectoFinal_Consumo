/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import modelo.Usuario;
import util.ConexionDB;

public class UsuarioDAO {

    // Valida correo y contraseña; devuelve el Usuario si coincide o null si falla
    public Usuario autenticar(String correo, String password) {
        String sql = "SELECT id, nombre, correo, password, rol, presupuesto_mensual "
                   + "FROM usuarios WHERE correo = ? AND password = ?";

        Connection conn = ConexionDB.getInstancia().getConexion();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, correo.trim());
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Usuario(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("password"),
                        rs.getString("rol"),
                        rs.getDouble("presupuesto_mensual")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al autenticar usuario: " + e.getMessage());
        }
        return null;
    }

    public boolean existeCorreo(String correo) {
        String sql = "SELECT 1 FROM usuarios WHERE correo = ?";
        Connection conn = ConexionDB.getInstancia().getConexion();

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, correo.trim());
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.err.println("Error al verificar correo: " + e.getMessage());
        }
        return false;
    }

    public boolean registrar(Usuario usuario) {
        if (existeCorreo(usuario.getCorreo())) {
            return false;
        }

        String sql = "INSERT INTO usuarios (nombre, correo, password, rol, presupuesto_mensual) "
                   + "VALUES (?, ?, ?, ?, ?)";
        Connection conn = ConexionDB.getInstancia().getConexion();

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, usuario.getNombre().trim());
            ps.setString(2, usuario.getCorreo().trim());
            ps.setString(3, usuario.getPassword());
            ps.setString(4, usuario.getRol());
            ps.setDouble(5, usuario.getPresupuestoMensual());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al registrar usuario: " + e.getMessage());
        }
        return false;
    }

    public boolean actualizarPresupuesto(int usuarioId, double nuevoPresupuesto) {
        String sql = "UPDATE usuarios SET presupuesto_mensual = ? WHERE id = ?";
        Connection conn = ConexionDB.getInstancia().getConexion();

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, nuevoPresupuesto);
            ps.setInt(2, usuarioId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar presupuesto: " + e.getMessage());
        }
        return false;
    }
}
