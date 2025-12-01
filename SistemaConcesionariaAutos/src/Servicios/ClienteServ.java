/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;

import Clases.Cliente;
import Data.DataStore;

/**
 *
 * @author user
 */
public class ClienteServ {

    public boolean registrarCliente(Cliente nuevoCliente) { 
    
    if (Data.DataStore.contadorClientes < Data.DataStore.clientes.length) { 
        
        if (buscarPorDni(nuevoCliente.getDni()) == null) {
            Data.DataStore.clientes[Data.DataStore.contadorClientes] = nuevoCliente;
            Data.DataStore.contadorClientes++;
            return true;
        }
    }
    return false;
    }

    public Cliente buscarPorDni(String dniBuscado) {

        for (int i = 0; i < DataStore.contadorClientes; i++) {

            Cliente actual = DataStore.clientes[i];

            if (actual.getDni().equals(dniBuscado)) {
                return actual;
            }
        }

        return null;
    }
    
    public boolean modificarCliente(Cliente clienteModificado) { // <-- DEBE SER PUBLIC BOOLEAN
        String dniBuscado = clienteModificado.getDni();
        for (int i = 0; i < DataStore.contadorClientes; i++) {

            if (DataStore.clientes[i].getDni().equals(dniBuscado)) {

                DataStore.clientes[i] = clienteModificado;
                return true;
            }
        }
        return false;
    }
    
    public boolean eliminarCliente(String dniAEliminar) {
        int indiceAEliminar = -1;
        for (int i = 0; i < DataStore.contadorClientes; i++) {
            if (DataStore.clientes[i].getDni().equals(dniAEliminar)) {
                indiceAEliminar = i;
                break; 
            }
        }
        if (indiceAEliminar != -1) {
            for (int i = indiceAEliminar; i < DataStore.contadorClientes - 1; i++) {
                DataStore.clientes[i] = DataStore.clientes[i + 1];
            }
            DataStore.clientes[DataStore.contadorClientes - 1] = null;
            DataStore.contadorClientes--;
            return true; 
        }
        return false;
    }
}
