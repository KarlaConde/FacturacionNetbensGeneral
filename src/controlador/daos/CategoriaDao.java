/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador.daos;

import controlador.Conexion;
import modelo.CategoriaProducto;
import java.util.List;
import javax.persistence.Query;

/**
 *
 * @author Toshiba
 */
public class CategoriaDao extends DaoAdaptador<CategoriaProducto> {
    
    private CategoriaProducto categoria;

    public CategoriaProducto getCategoria() {
        return categoria;
    }



    public CategoriaDao() {
        super(CategoriaProducto.class, Conexion.getEm());
    }

    public void fijarInstancia(CategoriaProducto ca) {
        this.categoria = ca;
    }

    public void nuevaInstancia() {
        this.categoria = null;
    }

    public boolean guardar() {
        boolean band = false;
        try {
            this.getManager().getTransaction().begin();
            if (this.categoria.getId_categoria()== null) {
                this.guardar(categoria);
            }else{
                this.modificar(categoria);
            }
            this.getManager().getTransaction().commit();
            //this.getManager().close();
            band=true;
        } catch (Exception e) {
            System.out.println(e);
        }
        return band;
    }
    public CategoriaProducto obtenerCategoriaNombre(String nombre_categoria){
        CategoriaProducto c=null;
        try {
            String query = "select c from Categoria c where c.nombre_categoria = ?";
            Query q = this.getManager().createQuery(query);
            q.setParameter(1, nombre_categoria);
            c = (CategoriaProducto)q.getSingleResult();
        } catch (Exception e) {
        }
        return c;
    }
    
    public boolean eliminarCategoria(CategoriaProducto objeto_categoria){
        boolean bandera = false;
        try {
            this.getManager().getTransaction().begin();
            if (objeto_categoria.getId_categoria()==null) {
                System.out.println("ERROR AL ELIMINAR CATEGORIA");
                bandera=false;
            } else {
                this.eliminar(categoria);
                bandera = true;
            }
            this.getManager().getTransaction().commit();
        } catch (Exception e) {
            System.out.println(e);
        }
        return bandera;
    }

}
