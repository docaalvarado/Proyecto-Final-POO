/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author user
 */
public class Cotizacion {
    private Cliente cliente;
    private Vendedor vendedor;
    private Vehiculo vehiculo;
    private double precioFinal;

    public Cotizacion(Cliente cliente, Vendedor vendedor,
                      Vehiculo vehiculo, double precioFinal) {
        this.cliente = cliente;
        this.vendedor = vendedor;
        this.vehiculo = vehiculo;
        this.precioFinal = precioFinal;
    }
    
    public double getPrecioFinal() { 
        return precioFinal; 
    }
    public Vehiculo getVehiculo() { 
        return vehiculo; 
    }
    public Cliente getCliente() {
    return cliente;
}

    public Vendedor getVendedor() {
        return vendedor;
}

    
}
