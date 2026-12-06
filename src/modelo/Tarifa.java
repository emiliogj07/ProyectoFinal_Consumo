/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Emilio
 */

// Representa un bloque o tramo de la tarifa escalonada en MySQL
public class Tarifa {

    private int id;
    private String nombreTramo;
    private double rangoMin;
    private Double rangoMax; // Puede ser null en el último tramo ("en adelante")
    private double precioKwh;
    private double cargoFijo;

    public Tarifa() {
    }

    public Tarifa(int id, String nombreTramo, double rangoMin, Double rangoMax,
                  double precioKwh, double cargoFijo) {
        this.id = id;
        this.nombreTramo = nombreTramo;
        this.rangoMin = rangoMin;
        this.rangoMax = rangoMax;
        setPrecioKwh(precioKwh);
        setCargoFijo(cargoFijo);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreTramo() {
        return nombreTramo;
    }

    public void setNombreTramo(String nombreTramo) {
        this.nombreTramo = nombreTramo;
    }

    public double getRangoMin() {
        return rangoMin;
    }

    public void setRangoMin(double rangoMin) {
        this.rangoMin = rangoMin;
    }

    public Double getRangoMax() {
        return rangoMax;
    }

    public void setRangoMax(Double rangoMax) {
        this.rangoMax = rangoMax;
    }

    public double getPrecioKwh() {
        return precioKwh;
    }

    public void setPrecioKwh(double precioKwh) {
        if (precioKwh < 0) {
            throw new IllegalArgumentException("El precio por kWh no puede ser negativo.");
        }
        this.precioKwh = precioKwh;
    }

    public double getCargoFijo() {
        return cargoFijo;
    }

    public void setCargoFijo(double cargoFijo) {
        if (cargoFijo < 0) {
            throw new IllegalArgumentException("El cargo fijo no puede ser negativo.");
        }
        this.cargoFijo = cargoFijo;
    }
}