package com.smartmeal.model;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * JavaBean / Modelo de entidad que representa un Usuario en Smart Meal.
 * Compatible con Expression Language (EL) en paginas JSP.
 *
 * @author Pedro Pablo Rivas Arboleda
 * @version 1.0
 */
public class Usuario implements Serializable {

    private static final long serialVersionUID = 1L;

    private int idUsuario;
    private String nombre;
    private String email;
    private String contrasena;
    private LocalDate fechaNacimiento;
    private double pesoKg;
    private int alturaCm;
    private String objetivo;

    public Usuario() {
    }

    public Usuario(String nombre, String email, String contrasena, LocalDate fechaNacimiento,
                   double pesoKg, int alturaCm, String objetivo) {
        this.nombre = nombre;
        this.email = email;
        this.contrasena = contrasena;
        this.fechaNacimiento = fechaNacimiento;
        this.pesoKg = pesoKg;
        this.alturaCm = alturaCm;
        this.objetivo = objetivo;
    }

    public Usuario(int idUsuario, String nombre, String email, String contrasena, LocalDate fechaNacimiento,
                   double pesoKg, int alturaCm, String objetivo) {
        this(nombre, email, contrasena, fechaNacimiento, pesoKg, alturaCm, objetivo);
        this.idUsuario = idUsuario;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public int getAlturaCm() {
        return alturaCm;
    }

    public void setAlturaCm(int alturaCm) {
        this.alturaCm = alturaCm;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    /**
     * Calcula el Indice de Masa Corporal (IMC) del usuario para mostrarlo en JSP.
     *
     * @return IMC redondeado a 2 decimales.
     */
    public double getImc() {
        if (alturaCm <= 0) {
            return 0.0;
        }
        double alturaMetros = alturaCm / 100.0;
        return Math.round((pesoKg / (alturaMetros * alturaMetros)) * 100.0) / 100.0;
    }
}
