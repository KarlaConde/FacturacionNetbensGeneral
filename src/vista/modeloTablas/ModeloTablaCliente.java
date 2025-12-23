/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vista.modeloTablas;

import modelo.Cliente;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Toshiba
 */
public class ModeloTablaCliente extends AbstractTableModel {

    private List<Cliente> lista = new ArrayList<Cliente>();

    public List<Cliente> getLista() {
        return lista;
    }

    public void setLista(List<Cliente> lista) {
        this.lista = lista;
    }

    @Override
    public int getRowCount() {
        return this.lista.size();
    }

    @Override
    public int getColumnCount() {
        return 7;
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Cliente cl = this.lista.get(fila);
        switch (columna) {
            case 0:
                return cl.getId_cliente();
            case 1:
                return cl.getNombre_cliente();
            case 2:
                return cl.getApellidos_cliente();
            case 3:
                return cl.getCedula_cliente();
            case 4:
                return cl.getEmail_cliente();
            case 5:
                return cl.getDireccion_cliente();
            case 6:
                return cl.getTelefono_cliente();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int columna) {
        switch (columna) {
            case 0:
                return "Id Cliente";
            case 1:
                return "Nombres Cliente";
            case 2:
                return "Apellidos Cliente";
            case 3:
                return "Cedula Cliente";
            case 4:
                return "Email Cliente";
            case 5:
                return "Direccion Cliente";
            case 6:
                return "Telefono Cliente";
            default:
                return null;
        }
    }
}
