
package com.todocodeacademy.inventario.PERSISTENCIA;

import com.todocodeacademy.inventario.LOGICA.stock;
import java.util.logging.Level;
import java.util.logging.Logger;


public class ControladoraPersistencia {
    
    stockJpaController stocki = new stockJpaController();
    

    public void crearStock(stock stockeando) {
        try {
            stocki.create(stockeando);
        } catch (Exception ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
  
    
    
    
}
