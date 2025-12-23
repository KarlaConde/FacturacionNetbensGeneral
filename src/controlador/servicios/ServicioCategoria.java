/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador.servicios;

import controlador.daos.CategoriaDao;
import java.util.List;
import modelo.CategoriaProducto;

/**
 *
 * @author macbookpro
 */
public class ServicioCategoria {
  private CategoriaDao dao;

    public ServicioCategoria() {
        dao = new CategoriaDao();
    }
    public CategoriaProducto getCategoria() {
        return dao.getCategoria();
    }
    public void fijarInstancia(CategoriaProducto sca) {
        dao.fijarInstancia(sca);
    }
    public void nuevaInstancia() {
        dao.nuevaInstancia();
    }
    public boolean guardar() {
        return dao.guardar();
    }
    public List<CategoriaProducto>listar(){
        return dao.enlistar("");
    }
    public List<CategoriaProducto>listarCondicion(String condicion){
        return dao.enlistar(condicion);
    }
    public CategoriaProducto obtenerId(Long id){
        return dao.obtenerPorId(id);
    }
    public CategoriaProducto obtenerCategoriaNombre(String nombre_categoria){
        return dao.obtenerCategoriaNombre(nombre_categoria);
    }
    public List<CategoriaProducto>buscar(String criterio, String texto){
        return dao.enlistar(" where "+criterio+" like CONCAT('%','"+texto+"','%')");
    }
    
    public boolean eliminar(CategoriaProducto objeto_categoria){
        return dao.eliminarCategoria(objeto_categoria);
    }  
}
