/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;

import Clases.Cliente;
import Clases.Cotizacion;
import Clases.Promocion;
import Clases.Vehiculo;
import Clases.Vendedor;
import Data.DataStore;

/**
 *
 * @author user
 */
public class CotizacionServ {
    
    public Cotizacion crearCotizacion(Cliente cliente, Vendedor vendedor,
                                      Vehiculo vehiculo, Promocion promo) {

        double precioBase = vehiculo.getPrecioBase();
        double precioFinal = precioBase;

        if (promo != null) {
            precioFinal = promo.aplicarDescuento(precioBase);
        }

        Cotizacion c = new Cotizacion(cliente, vendedor, vehiculo, precioFinal);

        DataStore.cotizaciones[DataStore.contadorCotizaciones] = c;
        DataStore.contadorCotizaciones++;

        return c;
    }
    
    
}
