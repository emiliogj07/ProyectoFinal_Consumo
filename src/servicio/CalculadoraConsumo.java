/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import java.util.List;
import java.util.Locale;
import modelo.Electrodomestico;
import modelo.Tarifa;

// Maneja los calculos de energia, facturacion escalonada y alertas de presupuesto
public class CalculadoraConsumo {

    // Suma el consumo mensual solo de los equipos encendidos
    public double calcularConsumoMensualTotal(List<Electrodomestico> equipos) {
        double totalKwh = 0.0;
        if (equipos == null) {
            return totalKwh;
        }
        for (Electrodomestico eq : equipos) {
            if (eq.isEncendido()) {
                totalKwh += eq.calcularConsumoMensualKwh();
            }
        }
        return totalKwh;
    }

    // Suma los kWh por hora de los equipos encendidos para el simulador
    public double calcularConsumoActivoPorHora(List<Electrodomestico> equipos) {
        double kwhHora = 0.0;
        if (equipos == null) {
            return kwhHora;
        }
        for (Electrodomestico eq : equipos) {
            if (eq.isEncendido()) {
                kwhHora += eq.calcularConsumoPorHoraKwh();
            }
        }
        return kwhHora;
    }

    // Calcula el costo total repartiendo los kWh en los tramos de MySQL
    public double calcularCostoEscalonado(double totalKwh, List<Tarifa> tarifas) {
        if (tarifas == null || tarifas.isEmpty()) {
            return 0.0;
        }

        double kwhRestantes = Math.max(0.0, totalKwh);
        double limiteAnterior = 0.0;
        double costoTotal = 0.0;

        for (Tarifa tramo : tarifas) {
            // El cargo fijo del primer tramo siempre se aplica
            if (tramo.getRangoMin() == 0) {
                costoTotal += tramo.getCargoFijo();
            }

            if (kwhRestantes <= 0) {
                continue;
            }

            double kwhEnTramo;
            if (tramo.getRangoMax() == null) {
                // El ultimo tramo no tiene limite superior
                kwhEnTramo = kwhRestantes;
            } else {
                double capacidadTramo = tramo.getRangoMax() - limiteAnterior;
                kwhEnTramo = Math.min(kwhRestantes, Math.max(0.0, capacidadTramo));
                limiteAnterior = tramo.getRangoMax();
            }

            if (tramo.getRangoMin() > 0 && kwhEnTramo > 0) {
                costoTotal += tramo.getCargoFijo();
            }

            costoTotal += kwhEnTramo * tramo.getPrecioKwh();
            kwhRestantes -= kwhEnTramo;
        }

        return costoTotal;
    }

    // Genera el desglose por tramo para la calculadora y los recibos TXT
    public String generarDesgloseTarifa(double totalKwh, List<Tarifa> tarifas) {
        if (tarifas == null || tarifas.isEmpty()) {
            return "No hay tarifas configuradas.\n";
        }

        StringBuilder sb = new StringBuilder();
        double kwhRestantes = Math.max(0.0, totalKwh);
        double limiteAnterior = 0.0;
        double costoTotal = 0.0;

        for (Tarifa tramo : tarifas) {
            double kwhEnTramo = 0.0;
            if (kwhRestantes > 0) {
                if (tramo.getRangoMax() == null) {
                    kwhEnTramo = kwhRestantes;
                } else {
                    double capacidadTramo = tramo.getRangoMax() - limiteAnterior;
                    kwhEnTramo = Math.min(kwhRestantes, Math.max(0.0, capacidadTramo));
                    limiteAnterior = tramo.getRangoMax();
                }
                kwhRestantes -= kwhEnTramo;
            }

            double subtotal = kwhEnTramo * tramo.getPrecioKwh();
            if (tramo.getRangoMin() == 0 || kwhEnTramo > 0) {
                subtotal += tramo.getCargoFijo();
            }
            costoTotal += subtotal;

            sb.append(String.format(Locale.US,
                "%-22s | %7.2f kWh x RD$ %5.2f | Cargo fijo: RD$ %6.2f | Subtotal: RD$ %8.2f%n",
                tramo.getNombreTramo(), kwhEnTramo, tramo.getPrecioKwh(),
                (tramo.getRangoMin() == 0 || kwhEnTramo > 0) ? tramo.getCargoFijo() : 0.0,
                subtotal));
        }

        sb.append(String.format(Locale.US, "TOTAL ESTIMADO: RD$ %.2f%n", costoTotal));
        return sb.toString();
    }

    // Calcula el porcentaje consumido frente al presupuesto mensual
    public double calcularPorcentajePresupuesto(double costoActual, double presupuestoMensual) {
        if (presupuestoMensual <= 0) {
            return 0.0;
        }
        return (costoActual / presupuestoMensual) * 100.0;
    }

    // Evalua el estado del presupuesto segun los umbrales de 85% y 100%
    public String evaluarEstadoPresupuesto(double costoActual, double presupuestoMensual) {
        if (presupuestoMensual <= 0) {
            return "SIN PRESUPUESTO";
        }
        double porcentaje = calcularPorcentajePresupuesto(costoActual, presupuestoMensual);
        if (porcentaje >= 100.0) {
            return "EXCEDIDO";
        } else if (porcentaje >= 85.0) {
            return "ALERTA (>85%)";
        }
        return "DENTRO DE PRESUPUESTO";
    }
}