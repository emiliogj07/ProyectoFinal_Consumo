/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Emilio
 */

// Representa a un usuario del sistema (hogar o administrador)
public class Usuario {

    private int id;
    private String nombre;
    private String correo;
    private String password;
    private String rol; // "ADMIN" o "USUARIO"
    private double presupuestoMensual;

    public Usuario() {
        this.rol = "USUARIO";
    }

    public Usuario(String nombre, String correo, String password, String rol, double presupuestoMensual) {
        this.nombre = nombre;
        this.correo = correo;
        this.password = password;
        setRol(rol);
        setPresupuestoMensual(presupuestoMensual);
    }

    public Usuario(int id, String nombre, String correo, String password, String rol, double presupuestoMensual) {
        this(nombre, correo, password, rol, presupuestoMensual);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        if (rol == null || rol.trim().isEmpty()) {
            this.rol = "USUARIO";
        } else {
            this.rol = rol.toUpperCase();
        }
    }

    public double getPresupuestoMensual() {
        return presupuestoMensual;
    }

    public void setPresupuestoMensual(double presupuestoMensual) {
        if (presupuestoMensual < 0) {
            throw new IllegalArgumentException("El presupuesto mensual no puede ser negativo.");
        }
        this.presupuestoMensual = presupuestoMensual;
    }

    public boolean esAdmin() {
        return "ADMIN".equalsIgnoreCase(this.rol);
    }

    @Override
    public String toString() {
        return nombre + " (" + rol + ")";
    }
}