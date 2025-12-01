/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;

import Clases.Vehiculo;
import Data.DataStore;

/**
 *
 * @author user
 */
public class VehiculoServ {
    
    public void registrarVehiculo(Vehiculo v) {
        DataStore.vehiculos[DataStore.contadorVehiculos] = v;
        DataStore.contadorVehiculos++;
    }

    public Vehiculo buscarPorCodigo(String codigoBuscado) {

        for (int i = 0; i < DataStore.contadorVehiculos; i++) {

            Vehiculo actual = DataStore.vehiculos[i];

            if (actual.getCodigo().equals(codigoBuscado)) {
                return actual;
            }
        }

        return null;
    }
    
    public boolean modificarVehiculo(Vehiculo vehiculoModificado) {
        String codigoBuscado = vehiculoModificado.getCodigo();

        // Recorrer el arreglo para encontrar la posición del vehículo
        for (int i = 0; i < DataStore.contadorVehiculos; i++) {

            if (DataStore.vehiculos[i].getCodigo().equals(codigoBuscado)) {

                // Encontrado: Reemplazar el objeto antiguo con el nuevo
                DataStore.vehiculos[i] = vehiculoModificado;
                return true; // Modificación exitosa
            }
        }
        return false; // Vehículo no encontrado
    }
    
    public boolean eliminarVehiculo(String codigoAEliminar) {
        int indiceAEliminar = -1;

        for (int i = 0; i < DataStore.contadorVehiculos; i++) {
            if (DataStore.vehiculos[i].getCodigo().equals(codigoAEliminar)) {
                indiceAEliminar = i;
                break; 
            }
        }

        if (indiceAEliminar != -1) {
            for (int i = indiceAEliminar; i < DataStore.contadorVehiculos - 1; i++) {
                DataStore.vehiculos[i] = DataStore.vehiculos[i + 1];
            }

            DataStore.vehiculos[DataStore.contadorVehiculos - 1] = null;
            DataStore.contadorVehiculos--;
            return true; 
        }

        return false;
    }
}
