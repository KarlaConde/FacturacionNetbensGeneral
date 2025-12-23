/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador.daos;

import controlador.Conexion;
import modelo.DetalleVenta;
import java.util.List;
import javax.persistence.Query;

/**
 *
 * @author Toshiba
 */
public class DetalleVentaDao extends DaoAdaptador<DetalleVenta> {
    
    private DetalleVenta detalleVenta;

    public DetalleVenta getDetalleVenta() {
        return detalleVenta;
    }

    public DetalleVentaDao() {
        super(DetalleVenta.class, Conexion.getEm());
    }

    public void fijarInstancia(DetalleVenta d) {
        this.detalleVenta= d;
    }

    public void nuevaInstancia() {
        this.detalleVenta = null;
    }

    public boolean guardar() {
        boolean band = false;
        try {
            this.getManager().getTransaction().begin();
            if (this.detalleVenta.getId_detalle_venta()== null) {
                this.guardar(detalleVenta);
            }else{
                this.modificar(detalleVenta);
            }
            this.getManager().getTransaction().commit();
            //this.getManager().close();
            band=true;
        } catch (Exception e) {
            System.out.println(e);
        }
        return band;
    }
    public DetalleVenta obtenerValorUnitario(double Valor_unitario){
        DetalleVenta d=null;
        try {
            String query = "select d from DetalleVenta d where d.Valor_unitario = ?";
            Query q = this.getManager().createQuery(query);
            q.setParameter(1, Valor_unitario);
            d = (DetalleVenta)q.getSingleResult();
        } catch (Exception e) {
        }
        return d;
    }
    
    public boolean eliminarDetalleVenta(DetalleVenta objeto_detalle_venta){
        boolean bandera = false;
        try {
            this.getManager().getTransaction().begin();
            if (objeto_detalle_venta.getId_detalle_venta()==null) {
                System.out.println("ERROR AL ELIMINAR DETALLE VENTA");
                bandera=false;
            } else {
                this.eliminar(detalleVenta);
                bandera = true;
            }
            this.getManager().getTransaction().commit();
        } catch (Exception e) {
            System.out.println(e);
        }
        return bandera;
    }

}
