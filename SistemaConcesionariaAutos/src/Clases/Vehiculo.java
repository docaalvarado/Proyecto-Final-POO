/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author user
 */
public class Vehiculo {
    private String codigo;
    private String marca;
    private String modelos;
    private String color;
    private int anioFabricacion;
    private String tipo;
    private double precioBase;
    private String estado;
    
    public Vehiculo(String codigo, String marca, String modelos, String color, int anioFabricacion, String tipo, double precioBase, String estado) {

        this.codigo = codigo;
        this.marca = marca;
        this.modelos = modelos;
        this.color = color;
        this.anioFabricacion = anioFabricacion;
        this.tipo = tipo;
        this.precioBase = precioBase;
        this.estado = estado;
    }

    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getModelos() {
        return modelos;
    }
    public void setModelos(String modelo) {
        this.modelos = modelos;
    }
    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public int getAnioFabricacion() {
        return anioFabricacion;
    }
    public void setAnioFabricacion(int anioFabricacion) {
        this.anioFabricacion = anioFabricacion;
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public double getPrecioBase() {
        return precioBase;
    }
    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    
}
