/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador.daos;

import controlador.Conexion;
import modelo.Cliente;
import java.util.List;
import javax.persistence.Query;

/**
 *
 * @author Toshiba
 */
public class ClienteDao extends DaoAdaptador<Cliente> {
    
    private Cliente cliente;

    public Cliente getCliente() {
        return cliente;
    }

    public ClienteDao() {
        super(Cliente.class, Conexion.getEm());
    }

    public void fijarInstancia(Cliente c) {
        this.cliente = c;
    }

    public void nuevaInstancia() {
        this.cliente = null;
    }

    public boolean guardar() {
        boolean band = false;
        try {
            this.getManager().getTransaction().begin();
            if (this.cliente.getId_cliente()== null) {
                this.guardar(cliente);
            }else{
                this.modificar(cliente);
            }
            this.getManager().getTransaction().commit();
            //this.getManager().close();
            band=true;
        } catch (Exception e) {
            System.out.println(e);
        }
        return band;
    }
    public Cliente obtenerClienteCedula(String cedula_cliente){
        Cliente c=null;
        try {
            String query = "select c from Cliente c where c.cedula_cliente = ?";
            Query q = this.getManager().createQuery(query);
            q.setParameter(1, cedula_cliente);
            c = (Cliente)q.getSingleResult();
        } catch (Exception e) {
        }
        return c;
    }
    
    public boolean eliminarCliente(Cliente objeto_cliente){
        boolean bandera = false;
        try {
            this.getManager().getTransaction().begin();
            if (objeto_cliente.getId_cliente()==null) {
                System.out.println("ERROR AL ELIMINAR NO HAY CLIENTE");
                bandera=false;
            } else {
                this.eliminar(cliente);
                bandera = true;
            }
            this.getManager().getTransaction().commit();
        } catch (Exception e) {
            System.out.println(e);
        }
        return bandera;
    }

}
