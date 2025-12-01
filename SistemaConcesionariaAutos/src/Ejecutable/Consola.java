/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Ejecutable;

import java.util.Scanner;

import Clases.Cliente;
import Clases.Cotizacion;
import Clases.Empleado;
import Clases.Pago;
import Clases.Promocion;
import Clases.Vehiculo;
import Clases.Vendedor;
import Clases.Venta;

import Servicios.EmpleadoServ;
import Servicios.ClienteServ;
import Servicios.VehiculoServ;
import Servicios.PromocionServ;
import Servicios.CotizacionServ;
import Servicios.VentaServ;

import Data.DataStore;

public class Consola {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmpleadoServ empleadoServ = new EmpleadoServ();
        ClienteServ clienteServ = new ClienteServ();
        VehiculoServ vehiculoServ = new VehiculoServ();
        PromocionServ promoServ = new PromocionServ();
        CotizacionServ cotizacionServ = new CotizacionServ();
        VentaServ ventaServ = new VentaServ();

        int opcion;

        do {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1. Registrar empleado");
            System.out.println("2. Registrar cliente");
            System.out.println("3. Registrar vehiculo");
            System.out.println("4. Crear cotizacion");
            System.out.println("5. Registrar venta");
            System.out.println("6. Registrar pago");
            System.out.println("7. Ver saldo pendiente");
            System.out.println("8. Salir");
            System.out.println("9. Mostrar comprobante");
            System.out.print("Opcion: ");

            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {

                case 1:
                    System.out.println("DNI:");
                    String dni = sc.nextLine();
                    System.out.println("Nombres:");
                    String nom = sc.nextLine();
                    System.out.println("Apellidos:");
                    String ape = sc.nextLine();
                    System.out.println("Usuario:");
                    String usu = sc.nextLine();
                    System.out.println("Password:");
                    String pass = sc.nextLine();

                    Vendedor vend = new Vendedor(dni, nom, ape, usu, pass);
                    empleadoServ.registrarEmpleado(vend);
                    System.out.println("Empleado registrado!");
                    break;

                case 2:
                    System.out.println("DNI:");
                    String dnic = sc.nextLine();
                    System.out.println("Nombres:");
                    String nomc = sc.nextLine();
                    System.out.println("Apellido paterno:");
                    String ap1 = sc.nextLine();
                    System.out.println("Apellido materno:");
                    String ap2 = sc.nextLine();
                    System.out.println("Direccion:");
                    String dir = sc.nextLine();
                    System.out.println("Telefono:");
                    String tel = sc.nextLine();
                    System.out.println("Correo:");
                    String cor = sc.nextLine();

                    Cliente cli = new Cliente(dnic, nomc, ap1, ap2, dir, tel, cor);
                    clienteServ.registrarCliente(cli);
                    System.out.println("Cliente registrado!");
                    break;

                case 3:
                    System.out.println("Codigo:");
                    String cod = sc.nextLine();
                    System.out.println("Marca:");
                    String mar = sc.nextLine();
                    System.out.println("Modelo:");
                    String mod = sc.nextLine();
                    System.out.println("Color:");
                    String col = sc.nextLine();
                    System.out.println("Anio:");
                    int an = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Tipo:");
                    String tip = sc.nextLine();
                    System.out.println("Precio base:");
                    double pb = sc.nextDouble();
                    System.out.println("Estado: ");
                    String es = sc.nextLine();

                    Vehiculo v = new Vehiculo(cod, mar, mod, col, an, tip, pb, es);
                    vehiculoServ.registrarVehiculo(v);
                    System.out.println("Vehiculo registrado!");
                    break;

                case 4:
                    System.out.println("DNI cliente:");
                    String dnicot = sc.nextLine();
                    Cliente c = clienteServ.buscarPorDni(dnicot);

                    System.out.println("Usuario vendedor:");
                    String usucot = sc.nextLine();
                    Empleado e = empleadoServ.buscarPorUsuario(usucot);
                    Vendedor venCot = (Vendedor) e;

                    System.out.println("Codigo vehiculo:");
                    String codv = sc.nextLine();
                    Vehiculo vv = vehiculoServ.buscarPorCodigo(codv);

                    Cotizacion cot = cotizacionServ.crearCotizacion(c, venCot, vv, null);
                    System.out.println("Cotizacion creada!");
                    System.out.println("Precio final: " + cot.getPrecioFinal());
                    break;

                case 5:
                    System.out.println("Registrar venta...");
                    System.out.println("Usando la ultima cotizacion creada...");

                    Cotizacion ultimaCotizacion = null;

                    if (DataStore.contadorCotizaciones > 0) {
                        ultimaCotizacion = DataStore.cotizaciones[
                                DataStore.contadorCotizaciones - 1
                        ];
                    }

                    if (ultimaCotizacion != null) {
                        Venta nuevaVenta = ventaServ.registrarVenta(ultimaCotizacion, "2025-01-01");
                        System.out.println("Venta registrada!");
                    } else {
                        System.out.println("No hay cotizaciones.");
                    }

                    break;

                case 6:
                    System.out.println("Registrar pago...");
                    System.out.println("Monto:");
                    double monto = sc.nextDouble();
                    sc.nextLine();
                    System.out.println("Metodo:");
                    String metodo = sc.nextLine();

                    Pago pago = new Pago(metodo, monto);

                    Venta ultimaVentaParaPago = null;

                    if (DataStore.contadorVentas > 0) {
                        ultimaVentaParaPago = DataStore.ventas[
                                DataStore.contadorVentas - 1
                        ];
                    }

                    if (ultimaVentaParaPago != null) {
                        ventaServ.registrarPago(ultimaVentaParaPago, pago);
                        System.out.println("Pago registrado!");
                    } else {
                        System.out.println("No hay ventas.");
                    }

                    break;

                case 7:
                    System.out.println("Ver saldo pendiente...");

                    if (DataStore.contadorVentas > 0) {

                        Venta ultimaVenta = DataStore.ventas[
                                DataStore.contadorVentas - 1
                        ];

                        System.out.println("Saldo pendiente: " + ultimaVenta.getSaldoPendiente());

                    } else {
                        System.out.println("No hay ventas registradas.");
                    }
                    break;

                case 8:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
                case 9:
                    System.out.println("Mostrando comprobante de la última venta...");

                    if (DataStore.contadorVentas > 0) {

                        Venta ultimaVenta = DataStore.ventas[DataStore.contadorVentas - 1];

                        ultimaVenta.mostrarComprobante();

                    } else {
                        System.out.println("No hay ventas registradas.");
                    }

                    break;    
            }

        } while (opcion != 8);

        sc.close();
    }
}

