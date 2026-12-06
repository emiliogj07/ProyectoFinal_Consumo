/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import modelo.Climatizacion;
import modelo.Electrodomestico;
import modelo.Electronica;
import modelo.LineaBlanca;
import modelo.RegistroConsumo;
import modelo.Tarifa;
import modelo.Usuario;

// Importa electrodomesticos desde CSV/TXT y exporta facturas o historial
public class GestorArchivos {

    // Formato esperado por linea: nombre,categoria,watts,horas_diarias,cantidad,encendido
    public List<Electrodomestico> importarElectrodomesticos(File archivo, int usuarioId) throws IOException {
        List<Electrodomestico> importados = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(archivo), StandardCharsets.UTF_8))) {

            String linea;
            int numLinea = 0;

            while ((linea = br.readLine()) != null) {
                numLinea++;
                linea = linea.trim();

                // Ignora lineas vacias, comentarios o encabezados
                if (linea.isEmpty() || linea.startsWith("#") || linea.toLowerCase().startsWith("nombre")) {
                    continue;
                }

                // Acepta coma o punto y coma (comun en CSV exportados por Excel en espanol)
                String[] partes = linea.split("[,;]");
                if (partes.length < 5) {
                    System.err.println("Linea " + numLinea + " omitida: faltan columnas.");
                    continue;
                }

                try {
                    String nombre = partes[0].trim();
                    String categoria = partes[1].trim().toUpperCase();
                    double watts = Double.parseDouble(partes[2].trim());
                    double horas = Double.parseDouble(partes[3].trim());
                    int cantidad = Integer.parseInt(partes[4].trim());
                    boolean encendido = partes.length >= 6 && Boolean.parseBoolean(partes[5].trim());

                    Electrodomestico eq;
                    switch (categoria) {
                        case "CLIMATIZACION":
                            eq = new Climatizacion(usuarioId, nombre, watts, horas, cantidad, encendido);
                            break;
                        case "LINEA_BLANCA":
                            eq = new LineaBlanca(usuarioId, nombre, watts, horas, cantidad, encendido);
                            break;
                        default:
                            eq = new Electronica(usuarioId, nombre, watts, horas, cantidad, encendido);
                            break;
                    }
                    importados.add(eq);
                } catch (IllegalArgumentException e) {
                    System.err.println("Linea " + numLinea + " omitida por datos invalidos: " + e.getMessage());
                }
            }
        }
        return importados;
    }

    // Exporta una factura detallada en texto plano (.txt)
    public void exportarFacturaTXT(File archivo, Usuario usuario, List<Electrodomestico> equipos,
                                   List<Tarifa> tarifas, RegistroConsumo registro) throws IOException {
        CalculadoraConsumo calc = new CalculadoraConsumo();

        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(archivo), StandardCharsets.UTF_8))) {

            bw.write("==========================================================================");
            bw.newLine();
            bw.write("                 FACTURA / REPORTE DE CONSUMO ELECTRICO                   ");
            bw.newLine();
            bw.write("==========================================================================");
            bw.newLine();
            bw.write("Cliente:     " + usuario.getNombre() + " (" + usuario.getCorreo() + ")");
            bw.newLine();
            bw.write("Fecha:       " + registro.getFecha() + "  |  Periodo: " + registro.getMes() + "/" + registro.getAnio());
            bw.newLine();
            bw.write(String.format(Locale.US, "Presupuesto: RD$ %.2f  |  Estado: %s%n",
                    usuario.getPresupuestoMensual(), registro.getEstado()));
            bw.write("--------------------------------------------------------------------------");
            bw.newLine();
            bw.write("EQUIPOS REGISTRADOS:");
            bw.newLine();

            if (equipos != null && !equipos.isEmpty()) {
                for (Electrodomestico eq : equipos) {
                    bw.write(String.format(Locale.US,
                        " - %-28s | %-13s | %6.0fW | %4.1fh/dia | x%d | %6.2f kWh/mes%n",
                        eq.getNombre(), eq.getCategoria(), eq.getPotenciaWatts(),
                        eq.getHorasUsoDiario(), eq.getCantidad(), eq.calcularConsumoMensualKwh()));
                }
            } else {
                bw.write(" (Sin equipos registrados)");
                bw.newLine();
            }

            bw.write("--------------------------------------------------------------------------");
            bw.newLine();
            bw.write("DESGLOSE TARIFARIO:");
            bw.newLine();
            bw.write(calc.generarDesgloseTarifa(registro.getKwhConsumidos(), tarifas));
            bw.write("--------------------------------------------------------------------------");
            bw.newLine();
            bw.write(String.format(Locale.US, "CONSUMO FACTURADO: %.2f kWh%n", registro.getKwhConsumidos()));
            bw.write(String.format(Locale.US, "MONTO TOTAL:       RD$ %.2f%n", registro.getCostoCalculado()));
            bw.write("==========================================================================");
            bw.newLine();
        }
    }

    // Exporta el historial de cierres mensuales en formato CSV para abrir en Excel
    public void exportarHistorialCSV(File archivo, List<RegistroConsumo> historial) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(archivo), StandardCharsets.UTF_8))) {

            bw.write("ID,Fecha,Mes,Anio,kWh_Consumidos,Costo_RD,Estado");
            bw.newLine();

            for (RegistroConsumo r : historial) {
                bw.write(String.format(Locale.US, "%d,%s,%d,%d,%.2f,%.2f,%s%n",
                        r.getId(), r.getFecha(), r.getMes(), r.getAnio(),
                        r.getKwhConsumidos(), r.getCostoCalculado(), r.getEstado()));
            }
        }
    }
}