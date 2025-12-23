/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador.daos;

import controlador.Conexion;
import modelo.Venta;
import modelo.Cliente;
import java.util.List;
import javax.persistence.Query;

/**
 *
 * @author Toshiba
 */
public class VentaDao extends DaoAdaptador<Venta> {
    
    private Venta venta;

    public Venta getVenta() {
        return venta;
    }



    public VentaDao() {
        super(Venta.class, Conexion.getEm());
    }

    public void fijarInstancia(Venta v) {
        this.venta = v;
    }

    public void nuevaInstancia() {
        this.venta = null;
    }

    public boolean guardar() {
        boolean band = false;
        try {
            this.getManager().getTransaction().begin();
            if (this.venta.getId_venta()== null) {
                this.guardar(venta);
            }else{
                this.modificar(venta);
            }
            this.getManager().getTransaction().commit();
            //this.getManager().close();
            band=true;
        } catch (Exception e) {
            System.out.println(e);
        }
        return band;
    }
    public Venta obtenerVentaNumero(String numero_venta ){
        Venta v=null;
        try {
            String query = "select v from Venta v where v.numero_venta = ?";
            Query q = this.getManager().createQuery(query);
            q.setParameter(1, numero_venta);
            v = (Venta)q.getSingleResult();
        } catch (Exception e) {
        }
        return v;
    }
    
    public boolean eliminarVenta(Venta objeto_venta){
        boolean bandera = false;
        try {
            this.getManager().getTransaction().begin();
            if (objeto_venta.getId_venta()==null) {
                System.out.println("ERROR AL ELIMINAR NO EXISTE VENTA");
                bandera=false;
            } else {
                this.eliminar(venta);
                bandera = true;
            }
            this.getManager().getTransaction().commit();
        } catch (Exception e) {
            System.out.println(e);
        }
        return bandera;
    }

}
