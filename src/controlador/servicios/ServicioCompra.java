/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package controlador.servicios;


import controlador.daos.CompraDao;
import java.util.List;
import modelo.CCompra;


/**
 *
 * @author macbookpro
 */
public class ServicioCompra {
    private CompraDao dao;

    public ServicioCompra() {
        dao = new CompraDao();
    }
    public CCompra getCompra() {
        return dao.getCompra();
    }
    public void fijarInstancia(CCompra a) {
        dao.fijarInstancia(a);
    }
    public void nuevaInstancia() {
        dao.nuevaInstancia();
    }
    public boolean guardar() {
        return dao.guardar();
    }
    public List<CCompra>listar(){
        return dao.enlistar("");
    }
    public List<CCompra>listarCondicion(String condicion){
        return dao.enlistar(condicion);
    }
    public CCompra obtenerId(Long id){
        return dao.obtenerPorId(id);
    }
    public CCompra obtenerCompraNumFact(String numFAct){
        return dao.obtenerCompraNumFact(numFAct);
    }
    public List<CCompra>buscar(String criterio, String texto){
        return dao.enlistar(" where "+criterio+" like CONCAT('%','"+texto+"','%')");
    }
    
    public boolean eliminar(CCompra objeto_compra){
        return dao.eliminarCompra(objeto_compra);
    }
}