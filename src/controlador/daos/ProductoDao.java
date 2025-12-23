/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador.daos;

import controlador.Conexion;
import modelo.Producto;
import java.util.List;
import javax.persistence.Query;

/**
 *
 * @author Toshiba
 */
public class ProductoDao extends DaoAdaptador<Producto> {
    
    private Producto producto;

    public Producto getProducto() {
        return producto;
    }



    public ProductoDao() {
        super(Producto.class, Conexion.getEm());
    }

    public void fijarInstancia(Producto pd) {
        this.producto = pd;
    }

    public void nuevaInstancia() {
        this.producto = null;
    }

    public boolean guardar() {
        boolean band = false;
        try {
            this.getManager().getTransaction().begin();
            if (this.producto.getId_producto()== null) {
                this.guardar(producto);
            }else{
                this.modificar(producto);
            }
            this.getManager().getTransaction().commit();
            //this.getManager().close();
            band=true;
        } catch (Exception e) {
            System.out.println(e);
        }
        return band;
    }
    public Producto obtenerProductoNombre(String nombre_categoria){
        Producto d =null;
        try {
            String query = "select d from Producto d where d.nombre_producto = ?";
            Query q = this.getManager().createQuery(query);
            q.setParameter(1, nombre_categoria);
            d = (Producto)q.getSingleResult();
        } catch (Exception e) {
        }
        return d;
    }
    
    public boolean eliminarProducto(Producto objeto_producto){
        boolean bandera = false;
        try {
            this.getManager().getTransaction().begin();
            if (objeto_producto.getId_producto()==null) {
                System.out.println("ERROR AL ELIMINAR PRODUCTO");
                bandera=false;
            } else {
                this.eliminar(producto);
                bandera = true;
            }
            this.getManager().getTransaction().commit();
        } catch (Exception e) {
            System.out.println(e);
        }
        return bandera;
    }

}
