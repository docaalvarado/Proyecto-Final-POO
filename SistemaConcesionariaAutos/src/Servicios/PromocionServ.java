/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;

import Clases.Promocion;
import Data.DataStore;

/**
 *
 * @author user
 */
public class PromocionServ {
    
    public void registrarPromocion(Promocion p) {
        DataStore.promociones[DataStore.contadorPromociones] = p;
        DataStore.contadorPromociones++;
    }

    public Clases.Promocion buscarPorNombre(String nombreBuscado) {
            String nombreBuscadoLimpio = nombreBuscado.trim(); 

        for (int i = 0; i < Data.DataStore.contadorPromociones; i++) {

            Clases.Promocion actual = Data.DataStore.promociones[i];

            if (actual != null && actual.getNombre().trim().equalsIgnoreCase(nombreBuscadoLimpio)) {
                return actual;
            }
        }
        return null;
    }
    
    public void eliminarPromocion(Clases.Promocion promocionEliminar) {
        for (int i = 0; i < Data.DataStore.contadorPromociones; i++) {
            if (Data.DataStore.promociones[i] == promocionEliminar) {
                // Desplazar los elementos restantes
                for (int j = i; j < Data.DataStore.contadorPromociones - 1; j++) {
                    Data.DataStore.promociones[j] = Data.DataStore.promociones[j + 1];
                }
                Data.DataStore.contadorPromociones--;
                Data.DataStore.promociones[Data.DataStore.contadorPromociones] = null; // Limpiar la última posición
                return;
            }
        }
    }
}
