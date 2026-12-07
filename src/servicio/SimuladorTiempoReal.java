/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import java.util.function.DoubleConsumer;
import java.util.function.DoubleSupplier;
import javax.swing.Timer;

// Controla el acumulador de kWh en tiempo real usando un Timer de Swing
public class SimuladorTiempoReal {

    private final Timer timer;
    private double kwhAcumulados;

    // Cada segundo simula 10 minutos de consumo real de los equipos encendidos
    public SimuladorTiempoReal(DoubleSupplier proveedorKwhPorHora, DoubleConsumer onTick) {
        this.kwhAcumulados = 0.0;
        this.timer = new Timer(1000, e -> {
            double kwhHora = proveedorKwhPorHora.getAsDouble();
            kwhAcumulados += kwhHora * (10.0 / 60.0);
            onTick.accept(kwhAcumulados);
        });
    }

    public void iniciar() {
        if (!timer.isRunning()) {
            timer.start();
        }
    }

    public void detener() {
        if (timer.isRunning()) {
            timer.stop();
        }
    }

    public void reiniciar() {
        detener();
        kwhAcumulados = 0.0;
    }

    public boolean estaCorriendo() {
        return timer.isRunning();
    }

    public double getKwhAcumulados() {
        return kwhAcumulados;
    }
}