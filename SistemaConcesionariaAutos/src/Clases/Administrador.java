/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author user
 */
public class Administrador extends Empleado {
    public Administrador(String dni, String nombres, String apellidos,
                         String usuario, String password) {
        super(dni, nombres, apellidos, usuario, password, "Administrador");
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Administrador: " + nombres + " " + apellidos);
    }
    
    
    
}
