/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.todocodeacademy.inventario.LOGICA;

import com.todocodeacademy.inventario.PERSISTENCIA.ControladoraPersistencia;
import com.todocodeacademy.inventario.PERSISTENCIA.stockJpaController;
import java.util.Date;

/**
 *
 * @author Federico
 */
public class Controladora {
    ControladoraPersistencia controlPersi = new ControladoraPersistencia();
    
    public void agregarStock(int codigo,int cantidad,String usuario,String responsable,int id,Date fecha){
        
        stock stockeando = new stock();
        stockeando.setCodigo(codigo);
        stockeando.setCantidad(cantidad);
        stockeando.setUsuario(usuario);
        stockeando.setResponsable(responsable);
        stockeando.setId(id);
        stockeando.setFecha(fecha);
        
        controlPersi.crearStock(stockeando);
        
    }
}
