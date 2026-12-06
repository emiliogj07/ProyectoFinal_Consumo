/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package contadorelectrico;

/**
 *
 * @author Emilio
 */
import java.sql.Connection;
import util.ConexionDB;

public class ContadorElectrico {
    public static void main(String[] args) {
        Connection conn = ConexionDB.getInstancia().getConexion();
        if (conn != null) {
            System.out.println("CONEXION EXITOSA A MYSQL");
        } else {
            System.out.println("FALLO LA CONEXION");
        }
    }
}
