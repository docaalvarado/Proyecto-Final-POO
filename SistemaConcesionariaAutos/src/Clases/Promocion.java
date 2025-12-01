/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import Interfaces.Descuento;

/**
 *
 * @author user
 */
public class Promocion implements Descuento {
    private String nombre;
    private String tipo; 
    private double valor;
    private String fechaInicio;
    private String fechaFin;

    public Promocion(String nombre, String tipo, double valor,
                     String fechaInicio, String fechaFin) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.valor = valor;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    @Override
    public double aplicarDescuento(double precioBase) {
        if (tipo.equalsIgnoreCase("porcentaje")) {
            // Cálculo para descuento porcentual
            return precioBase - (precioBase * valor / 100);
        } else {
            // Cálculo para descuento fijo (asume que cualquier otro tipo es fijo)
            return precioBase - valor;
        }
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public double getValor() {
        return valor;
    }
    public void setValor(double valor) {
        this.valor = valor;
    }
    public String getFechaInicio() {
        return fechaInicio;
    }
    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }
    public String getFechaFin() {
        return fechaFin;
    }
    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }
    
    
}
