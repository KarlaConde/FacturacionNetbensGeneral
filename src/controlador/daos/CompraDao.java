/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador.daos;


import controlador.Conexion;
import java.util.List;
import javax.persistence.Query;
import javax.swing.JOptionPane;
import modelo.CCompra;

/**
 *
 * @author alex
 */
public class CompraDao extends DaoAdaptador<CCompra> {

    private CCompra compra;

    public CompraDao() {
        super(CCompra.class, Conexion.getEm());
    }

    public CCompra getCompra() {
        if (compra == null) {
            compra = new CCompra();
        }
        return compra;
    }

    public void fijarInstancia(CCompra a) {
        this.compra = a;
    }

    public void nuevaInstancia() {
        this.compra = null;
    }

    public boolean guardar() {
        boolean band = false;
        try {
            this.getManager().getTransaction().begin();
            if (this.compra.getId_compra()== null) {
                this.guardar(compra);
            }else{
                this.modificar(compra);
            }
            this.getManager().getTransaction().commit();
            //this.getManager().close();
            band=true;
        } catch (Exception e) {
            System.out.println(e);
        }
        return band;
    }
    public CCompra obtenerCompraNumFact(String numFactura){
        CCompra a =null;
        try {
            String query = "select a from ccompra a where a.numero_factura = ?";
            Query q = this.getManager().createQuery(query);
            q.setParameter(1, numFactura);
            a = (CCompra)q.getSingleResult();
        } catch (Exception e) {
        }
        return a;
    }
    
    public boolean eliminarCompra(CCompra objeto_compra){
        boolean bandera = false;
        try {
            this.getManager().getTransaction().begin();
            if (objeto_compra.getId_compra()==null) {
                System.out.println("ERROR AL ELIMINAR NO HAY COMPRA");
                bandera=false;
            } else {
                this.eliminar(compra);
                bandera = true;
            }
            this.getManager().getTransaction().commit();
        } catch (Exception e) {
            System.out.println(e);
        }
        return bandera;
    }
}
