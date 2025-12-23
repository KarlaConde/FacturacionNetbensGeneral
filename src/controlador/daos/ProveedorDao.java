/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador.daos;

import controlador.Conexion;
import modelo.Proveedor;
import java.util.List;
import javax.persistence.Query;

/**
 *
 * @author Toshiba
 */
public class ProveedorDao extends DaoAdaptador<Proveedor> {
    
    private Proveedor proveedor;

    public Proveedor getProveedor() {
        return proveedor;
    }

    public ProveedorDao() {
        super(Proveedor.class, Conexion.getEm());
    }

    public void fijarInstancia(Proveedor pr) {
        this.proveedor = pr;
    }

    public void nuevaInstancia() {
        this.proveedor = null;
    }

    public boolean guardar() {
        boolean band = false;
        try {
            this.getManager().getTransaction().begin();
            if (this.proveedor.getId_proveedor()== null) {
                this.guardar(proveedor);
            }else{
                this.modificar(proveedor);
            }
            this.getManager().getTransaction().commit();
            //this.getManager().close();
            band=true;
        } catch (Exception e) {
            System.out.println(e);
        }
        return band;
    }
    public Proveedor obtenerProveedorCedula(String cedula_proveedor){
        Proveedor pr =null;
        try {
            String query = "select pr from Proveedor pr where pr.cedula_proveedor = ?";
            Query q = this.getManager().createQuery(query);
            q.setParameter(1, cedula_proveedor);
            pr = (Proveedor)q.getSingleResult();
        } catch (Exception e) {
        }
        return pr;
    }
    
    public boolean eliminarProveedor(Proveedor objeto_proveedor){
        boolean bandera = false;
        try {
            this.getManager().getTransaction().begin();
            if (objeto_proveedor.getId_proveedor()==null) {
                System.out.println("ERROR AL ELIMINAR NO HAY PROVEEDOR");
                bandera=false;
            } else {
                this.eliminar(proveedor);
                bandera = true;
            }
            this.getManager().getTransaction().commit();
        } catch (Exception e) {
            System.out.println(e);
        }
        return bandera;
    }

}
