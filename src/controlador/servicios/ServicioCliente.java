/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package controlador.servicios;

import modelo.Cliente;
import controlador.daos.ClienteDao;
import java.util.List;


/**
 *
 * @author jose
 */
public class ServicioCliente {
    private ClienteDao dao;

    public ServicioCliente() {
        dao = new ClienteDao();
    }
    public Cliente getCliente() {
        return dao.getCliente();
    }
    public void fijarInstancia(Cliente sc) {
        dao.fijarInstancia(sc);
    }
    public void nuevaInstancia() {
        dao.nuevaInstancia();
    }
    public boolean guardar() {
        return dao.guardar();
    }
    public List<Cliente>listar(){
        return dao.enlistar("");
    }
    public List<Cliente>listarCondicion(String condicion){
        return dao.enlistar(condicion);
    }
    public Cliente obtenerId(Long id){
        return dao.obtenerPorId(id);
    }
    public Cliente obtenerClienteCedula(String cedula_cliente){
        return dao.obtenerClienteCedula(cedula_cliente);
    }
    public List<Cliente>buscar(String criterio, String texto){
        return dao.enlistar(" where "+criterio+" like CONCAT('%','"+texto+"','%')");
    }
    
    public boolean eliminar(Cliente objeto_Cliente){
        return dao.eliminarCliente(objeto_Cliente);
    }
}