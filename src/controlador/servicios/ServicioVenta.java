/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package controlador.servicios;

import modelo.Venta;
import controlador.daos.VentaDao;
import java.util.List;


/**
 *
 * @author jose
 */
public class ServicioVenta {
    private VentaDao dao;

    public ServicioVenta() {
        dao = new VentaDao();
    }
    public Venta getVenta() {
        return dao.getVenta();
    }
    public void fijarInstancia(Venta v) {
        dao.fijarInstancia(v);
    }
    public void nuevaInstancia() {
        dao.nuevaInstancia();
    }
    public boolean guardar() {
        return dao.guardar();
    }
    public List<Venta>listar(){
        return dao.enlistar("");
    }
    public List<Venta>listarCondicion(String condicion){
        return dao.enlistar(condicion);
    }
    public Venta obtenerId(Long id){
        return dao.obtenerPorId(id);
    }
    public Venta obtenerVentaNumero(String numero_venta){
        return dao.obtenerVentaNumero(numero_venta);
    }
    public List<Venta>buscar(String criterio, String texto){
        return dao.enlistar(" where "+criterio+" like CONCAT('%','"+texto+"','%')");
    }
    
    public boolean eliminar(Venta objeto_venta){
        return dao.eliminarVenta(objeto_venta);
    }
}