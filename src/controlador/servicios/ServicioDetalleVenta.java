/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package controlador.servicios;

import modelo.DetalleVenta;
import controlador.daos.DetalleVentaDao;
import java.util.List;


/**
 *
 * @author macbookpro
 */
public class ServicioDetalleVenta {
    private DetalleVentaDao dao;

    public ServicioDetalleVenta() {
        dao = new DetalleVentaDao();
    }
    public DetalleVenta getDetalleVenta() {
        return dao.getDetalleVenta();
    }
    public void fijarInstancia(DetalleVenta d) {
        dao.fijarInstancia(d);
    }
    public void nuevaInstancia() {
        dao.nuevaInstancia();
    }
    public boolean guardar() {
        return dao.guardar();
    }
    public List<DetalleVenta>listar(){
        return dao.enlistar("");
    }
    public List<DetalleVenta>listarCondicion(String condicion){
        return dao.enlistar(condicion);
    }
    public DetalleVenta obtenerId(Long id){
        return dao.obtenerPorId(id);
    }
    public DetalleVenta obtenerDetalleVentaValorUnitario(double valor_unitario){
        return dao.obtenerValorUnitario(valor_unitario);
    }
    public List<DetalleVenta>buscar(String criterio, String texto){
        return dao.enlistar(" where "+criterio+" like CONCAT('%','"+texto+"','%')");
    }
    public List<DetalleVenta>buscarPorIdVenta(String criterio, String id_venta){
        return dao.enlistar(" where "+criterio+" = "+ id_venta);
    }
    
    public boolean eliminar(DetalleVenta objeto_detalle_venta){
        return dao.eliminarDetalleVenta(objeto_detalle_venta);
    }
}