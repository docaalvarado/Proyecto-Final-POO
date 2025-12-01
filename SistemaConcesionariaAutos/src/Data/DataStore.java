/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Data;

import Clases.Cliente;
import Clases.Cotizacion;
import Clases.Empleado;
import Clases.Promocion;
import Clases.Vehiculo;
import Clases.Vendedor;
import Clases.Venta;

/**
 *
 * @author user
 */
public class DataStore {

    public static Empleado[] empleados = new Empleado[50];
    public static int contadorEmpleados = 0;
    
    public static Cliente[] clientes = new Cliente[100];
    public static int contadorClientes = 0;
    static {
        inicializarDatos();
    }

    public static Vehiculo[] vehiculos = new Vehiculo[100];
    public static int contadorVehiculos = 0;
    static {
        datosVehiculo(); // Llamada a la función principal de carga
    }

    public static Promocion[] promociones = new Promocion[50]; 
    public static int contadorPromociones = 0;  
    static {
        promosCotizacion();
    }
    
    public static Vendedor vendedorLogueado;
    public static Cotizacion[] cotizaciones = new Cotizacion[100];
    public static int contadorCotizaciones = 0;
    static {
        vendedorCotizado();
    }

    public static Venta[] ventas = new Venta[100];
    public static int contadorVentas = 0;
    
    private static boolean datosInicialesCargados = false;

public static void cargarDatosIniciales() {
    if (datosInicialesCargados) {
        return; // Evita que se cargue dos veces si se llama por error
    }

    Clases.Administrador admin = new Clases.Administrador(
            "12345678", "Prueba", "Numero 1", 
            "Admin", "123456");
    
    empleados[contadorEmpleados] = admin;
    contadorEmpleados++;

    Clases.Vendedor vendedor = new Clases.Vendedor(
            "87654321", "Prueba", "Numero 2", 
            "Vende", "654321");
    
    empleados[contadorEmpleados] = vendedor;
    contadorEmpleados++;
    
    datosInicialesCargados = true;
    System.out.println("Usuarios iniciales cargados (Admin, Vende).");
    }

private static void inicializarDatos() {
        Cliente cliente1 = new Cliente(
            "11111111", 
            "Mariana", 
            "Gómez", 
            "Rojas", 
            "Av. Los Álamos 456", 
            "987654321", 
            "mariana.gomez@mail.com"
        );
        clientes[contadorClientes] = cliente1;
        contadorClientes++;
        
        Cliente cliente2 = new Cliente(
            "22222222", 
            "Felipe", 
            "Soto", 
            "Quispe", 
            "Calle Real 123", 
            "999888777", 
            "felipe.soto@mail.com"
        );
        clientes[contadorClientes] = cliente2;
        contadorClientes++;
    }
private static void datosVehiculo(){
    Vehiculo vehiculo1 = new Vehiculo(
        "V001", 
        "Toyota", 
        "Corolla", 
        "Rojo", 
        2024, 
        "Sedán", 
        25000.00,
        "Disponible"
    );
    vehiculos[contadorVehiculos] = vehiculo1;
    contadorVehiculos++;

    Vehiculo vehiculo2 = new Vehiculo(
        "V002", 
        "Nissan", 
        "Qashqai", 
        "Blanco", 
        2023, 
        "SUV", 
        30000.00,
        "Vendido"
    );
    vehiculos[contadorVehiculos] = vehiculo2;
    contadorVehiculos++;
    }

private static void promosCotizacion(){
    Promocion promo1 = new Promocion(
        "15% Descuento Verano", 
        "porcentaje", 
        15.0, 
        "01/01/2025", 
        "31/12/2025"
    );
    promociones[contadorPromociones] = promo1;
    contadorPromociones++;

    // Promoción 2: Descuento Fijo S/ 500 (tipo: fijo)
    Promocion promo2 = new Promocion(
        "Bono Fijo S/ 800", 
        "fijo", 
        800.00, 
        "01/01/2025", 
        "31/12/2025"
    );
    promociones[contadorPromociones] = promo2;
    contadorPromociones++;
    }

private static void vendedorCotizado() {
    if (vendedorLogueado == null) {
    vendedorLogueado = new Clases.Vendedor(
        "88888888", // DNI del vendedor
        "Ana", 
        "Perez Lopez", 
        "ana.v", 
        "pass123"
    );
    }
}

}
