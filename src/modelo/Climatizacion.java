/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Emilio
 */

// Equipos como aires acondicionados o abanicos industriales
public class Climatizacion extends Electrodomestico {

    // Los equipos con compresor/termostato no trabajan al 100% todo el tiempo
    private static final double FACTOR_CICLO = 0.85;

    public Climatizacion(int usuarioId, String nombre, double potenciaWatts,
                         double horasUsoDiario, int cantidad, boolean encendido) {
        super(usuarioId, nombre, "CLIMATIZACION", potenciaWatts, horasUsoDiario, cantidad, encendido);
    }

    public Climatizacion(int id, int usuarioId, String nombre, double potenciaWatts,
                         double horasUsoDiario, int cantidad, boolean encendido) {
        super(id, usuarioId, nombre, "CLIMATIZACION", potenciaWatts, horasUsoDiario, cantidad, encendido);
    }

    @Override
    public double calcularConsumoMensualKwh() {
        return calcularConsumoDiarioKwh() * 30 * FACTOR_CICLO;
    }
}