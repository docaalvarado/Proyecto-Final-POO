/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author user
 */
public class Venta {
    private Cotizacion cotizacion;
    private String fecha;
    private Pago[] pagos;   
    private int contadorPagos;

    public Venta(Cotizacion cotizacion, String fecha) {
        this.cotizacion = cotizacion;
        this.fecha = fecha;
        this.pagos = new Pago[10];
        this.contadorPagos = 0;
    }

    public void registrarPago(Pago pago) {
        if (contadorPagos < pagos.length) {
            pagos[contadorPagos] = pago;
            contadorPagos++;
        } else {
            System.out.println("No se pueden registrar más pagos.");
        }
    }

    public double getSaldoPendiente() {
        double totalPagado = 0;

        for (int i = 0; i < contadorPagos; i++) {
            totalPagado += pagos[i].getMonto();
        }

        return cotizacion.getPrecioFinal() - totalPagado;
    }
    public void mostrarComprobante() {

    System.out.println("\n----------------------------------------");
    System.out.println("           COMPROBANTE DE VENTA         ");
    System.out.println("----------------------------------------");

    System.out.println("Cliente: " 
        + cotizacion.getCliente().getNombres() + " " 
        + cotizacion.getCliente().getApellidoPaterno() + " " 
        + cotizacion.getCliente().getApellidoMaterno());

    System.out.println("Vendedor: " 
        + cotizacion.getVendedor().getNombres() + " " 
        + cotizacion.getVendedor().getApellidos());

    System.out.println("Vehículo: " 
        + cotizacion.getVehiculo().getMarca() + " " 
        + cotizacion.getVehiculo().getModelos());

    System.out.println("Código: " + cotizacion.getVehiculo().getCodigo());
    System.out.println("Precio Final: S/ " + cotizacion.getPrecioFinal());
    System.out.println("----------------------------------------");

    System.out.println("Pagos realizados:");
    for (int i = 0; i < contadorPagos; i++) {
        Pago p = pagos[i];
        System.out.println(" - " + p.getMetodo() + ": S/ " + p.getMonto());
    }

    System.out.println("----------------------------------------");
    System.out.println("Saldo pendiente: S/ " + getSaldoPendiente());
    System.out.println("Fecha de venta: " + fecha);
    System.out.println("----------------------------------------\n");
}
    public Pago[] getPagos() {
        return pagos;
    }
    
    public int getContadorPagos() {
        return contadorPagos;
    }
}
