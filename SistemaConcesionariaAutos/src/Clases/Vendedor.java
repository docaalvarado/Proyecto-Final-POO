/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author user
 */
public class Vendedor extends Empleado {
    public Vendedor(String dni, String nombres, String apellidos,
                    String usuario, String password) {
        super(dni, nombres, apellidos, usuario, password, "Vendedor");
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Vendedor: " + nombres + " " + apellidos);
    }

    
    
}
