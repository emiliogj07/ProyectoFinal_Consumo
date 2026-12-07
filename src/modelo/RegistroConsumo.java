/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Emilio
 */

import java.time.LocalDate;

// Guarda el cierre mensual o factura generada por un usuario
public class RegistroConsumo {

    private int id;
    private int usuarioId;
    private LocalDate fecha;
    private int mes;
    private int anio;
    private double kwhConsumidos;
    private double costoCalculado;
    private String estado; // Ej: "DENTRO DE PRESUPUESTO" o "EXCEDIDO"

    public RegistroConsumo() {
    }

    public RegistroConsumo(int usuarioId, LocalDate fecha, int mes, int anio,
                           double kwhConsumidos, double costoCalculado, String estado) {
        this.usuarioId = usuarioId;
        this.fecha = fecha;
        this.mes = mes;
        this.anio = anio;
        this.kwhConsumidos = kwhConsumidos;
        this.costoCalculado = costoCalculado;
        this.estado = estado;
    }

    public RegistroConsumo(int id, int usuarioId, LocalDate fecha, int mes, int anio,
                           double kwhConsumidos, double costoCalculado, String estado) {
        this(usuarioId, fecha, mes, anio, kwhConsumidos, costoCalculado, estado);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public double getKwhConsumidos() {
        return kwhConsumidos;
    }

    public void setKwhConsumidos(double kwhConsumidos) {
        this.kwhConsumidos = kwhConsumidos;
    }

    public double getCostoCalculado() {
        return costoCalculado;
    }

    public void setCostoCalculado(double costoCalculado) {
        this.costoCalculado = costoCalculado;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}