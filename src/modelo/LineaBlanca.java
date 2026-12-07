/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Emilio
 */

// Equipos de cocina y hogar como neveras, lavadoras o microondas
public class LineaBlanca extends Electrodomestico {

    // Promedio de operación intermitente (ej. compresor de nevera)
    private static final double FACTOR_OPERACION = 0.75;

    public LineaBlanca(int usuarioId, String nombre, double potenciaWatts,
                       double horasUsoDiario, int cantidad, boolean encendido) {
        super(usuarioId, nombre, "LINEA_BLANCA", potenciaWatts, horasUsoDiario, cantidad, encendido);
    }

    public LineaBlanca(int id, int usuarioId, String nombre, double potenciaWatts,
                       double horasUsoDiario, int cantidad, boolean encendido) {
        super(id, usuarioId, nombre, "LINEA_BLANCA", potenciaWatts, horasUsoDiario, cantidad, encendido);
    }

    @Override
    public double calcularConsumoMensualKwh() {
        return calcularConsumoDiarioKwh() * 30 * FACTOR_OPERACION;
    }
}