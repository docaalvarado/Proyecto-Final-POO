/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;

import Clases.Empleado;
import Data.DataStore;

/**
 *
 * @author user
 */
public class EmpleadoServ {
    
    public void registrarEmpleado(Empleado empleado) {
        DataStore.empleados[DataStore.contadorEmpleados] = empleado;
        DataStore.contadorEmpleados++;
    }

    public Empleado buscarPorUsuario(String usuarioBuscado) {
        for (int i = 0; i < DataStore.contadorEmpleados; i++) {
            Empleado actual = DataStore.empleados[i];
            if (actual.getUsuario().equals(usuarioBuscado)) {
                return actual;
            }
        }
        return null;
    }

    public boolean validarLogin(String usuario, String password) {
        Empleado encontrado = buscarPorUsuario(usuario);
        if (encontrado == null) {
            return false;
        }
        if (encontrado.getPassword().equals(password)) {
            return true;
        }
        return false;
    }
    
    public Empleado buscarPorDni(String dniBuscado) {
    for (int i = 0; i < DataStore.contadorEmpleados; i++) {
        Empleado actual = DataStore.empleados[i];
        if (actual.getDni().equals(dniBuscado)) {
            return actual;
        }
    }
    return null; // Retorna null si no lo encuentra
    }
    
    public boolean eliminarEmpleado(String dniBuscado){
        for(int i = 0; i<DataStore.contadorEmpleados; i++){
            if (DataStore.empleados[i].getDni().equals(dniBuscado)){
                for(int j=i; j<DataStore.contadorEmpleados-1; j++){
                    DataStore.empleados[j] = DataStore.empleados[j+1];
                }
                DataStore.contadorEmpleados--;
                return true;
            }
        }
        return false;
    }
    
    public boolean modificarEmpleado(Clases.Empleado empleadoModificado){
        String dniBuscado = empleadoModificado.getDni();
        
        for(int i=0; i<Data.DataStore.contadorEmpleados; i++){
            if(Data.DataStore.empleados[i].getDni().equals(dniBuscado)){
                Data.DataStore.empleados[i] = empleadoModificado;
                return true;
            }
        }
        return false;
    }
}
