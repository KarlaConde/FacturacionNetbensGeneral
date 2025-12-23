/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vista.modeloTablas;

import modelo.Proveedor;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Toshiba
 */
public class ModeloTablaProveedor extends AbstractTableModel {

    private List<Proveedor> lista = new ArrayList<Proveedor>();

    public List<Proveedor> getLista() {
        return lista;
    }

    public void setLista(List<Proveedor> lista) {
        this.lista = lista;
    }

    @Override
    public int getRowCount() {
        return this.lista.size();
    }

    @Override
    public int getColumnCount() {
        return 8;
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Proveedor pr = this.lista.get(fila);
        switch (columna) {
            case 0:
                return pr.getId_proveedor();
            case 1:
                return pr.getNombre_comercial();
            case 2:
                return pr.getRuc();
            case 3:
                return pr.getEntidad_bancaria();
            case 4:
                return pr.getNumero_cuenta();
            case 5:
                return pr.getCorreo();
            case 6:
                return pr.getDireccion();
            case 7:
                return pr.getTelefono();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int columna) {
        switch (columna) {
            case 0:
                return "Id Proveedor";
            case 1:
                return "Nombre Comercial";
            case 2:
                return "Ruc o Cédula";
            case 3:
                return "Entidad Bancaria";
            case 4:
                return "Número de Cuenta";
            case 5:
                return "Correo";
            case 6:
                return "Dirección";
            case 7:
                return "Teléfono";
            default:
                return null;
        }
    }
}
