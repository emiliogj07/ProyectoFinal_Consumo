/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Emilio
 */

// Equipos de consumo continuo mientras están activos (TV, PC, consolas, iluminación)
public class Electronica extends Electrodomestico {

    public Electronica(int usuarioId, String nombre, double potenciaWatts,
                       double horasUsoDiario, int cantidad, boolean encendido) {
        super(usuarioId, nombre, "ELECTRONICA", potenciaWatts, horasUsoDiario, cantidad, encendido);
    }

    public Electronica(int id, int usuarioId, String nombre, double potenciaWatts,
                       double horasUsoDiario, int cantidad, boolean encendido) {
        super(id, usuarioId, nombre, "ELECTRONICA", potenciaWatts, horasUsoDiario, cantidad, encendido);
    }

    @Override
    public double calcularConsumoMensualKwh() {
        return calcularConsumoDiarioKwh() * 30;
    }
}