/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;

import Clases.Cotizacion;
import Clases.Pago;
import Clases.Venta;
import Data.DataStore;

/**
 *
 * @author user
 */
public class VentaServ {
    
    public Venta registrarVenta(Cotizacion cotizacion, String fecha) {

        Venta venta = new Venta(cotizacion, fecha);

        DataStore.ventas[DataStore.contadorVentas] = venta;
        DataStore.contadorVentas++;

        cotizacion.getVehiculo().setEstado("Vendido");

        return venta;
    }

    public void registrarPago(Venta venta, Pago pago) {
        venta.registrarPago(pago);
    }
}
