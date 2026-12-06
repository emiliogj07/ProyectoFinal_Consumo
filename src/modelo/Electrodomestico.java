/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Emilio
 */
// Clase base abstracta para los distintos tipos de equipos del hogar
public abstract class Electrodomestico {

    private int id;
    private int usuarioId;
    private String nombre;
    private String categoria; // CLIMATIZACION, LINEA_BLANCA, ELECTRONICA
    private double potenciaWatts;
    private double horasUsoDiario;
    private int cantidad;
    private boolean encendido;

    public Electrodomestico() {
        this.cantidad = 1;
        this.encendido = false;
    }

    public Electrodomestico(int usuarioId, String nombre, String categoria,
                            double potenciaWatts, double horasUsoDiario, int cantidad, boolean encendido) {
        this.usuarioId = usuarioId;
        this.nombre = nombre;
        this.categoria = categoria;
        setPotenciaWatts(potenciaWatts);
        setHorasUsoDiario(horasUsoDiario);
        setCantidad(cantidad);
        this.encendido = encendido;
    }

    public Electrodomestico(int id, int usuarioId, String nombre, String categoria,
                            double potenciaWatts, double horasUsoDiario, int cantidad, boolean encendido) {
        this(usuarioId, nombre, categoria, potenciaWatts, horasUsoDiario, cantidad, encendido);
        this.id = id;
    }

    // Consumo en kWh por cada hora que el equipo permanece encendido (usado por el simulador en vivo)
    public double calcularConsumoPorHoraKwh() {
        return (potenciaWatts * cantidad) / 1000.0;
    }

    // Consumo base diario sin factores de eficiencia
    public double calcularConsumoDiarioKwh() {
        return (potenciaWatts * horasUsoDiario * cantidad) / 1000.0;
    }

    // Cada subclase calcula su consumo mensual aplicando su propio factor de operación
    public abstract double calcularConsumoMensualKwh();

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

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getPotenciaWatts() {
        return potenciaWatts;
    }

    public void setPotenciaWatts(double potenciaWatts) {
        if (potenciaWatts <= 0) {
            throw new IllegalArgumentException("La potencia en Watts debe ser mayor que 0.");
        }
        this.potenciaWatts = potenciaWatts;
    }

    public double getHorasUsoDiario() {
        return horasUsoDiario;
    }

    public void setHorasUsoDiario(double horasUsoDiario) {
        if (horasUsoDiario < 0 || horasUsoDiario > 24) {
            throw new IllegalArgumentException("Las horas de uso diario deben estar entre 0 y 24.");
        }
        this.horasUsoDiario = horasUsoDiario;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser al menos 1.");
        }
        this.cantidad = cantidad;
    }

    public boolean isEncendido() {
        return encendido;
    }

    public void setEncendido(boolean encendido) {
        this.encendido = encendido;
    }

    @Override
    public String toString() {
        return nombre + " (" + potenciaWatts + "W)";
    }
}
