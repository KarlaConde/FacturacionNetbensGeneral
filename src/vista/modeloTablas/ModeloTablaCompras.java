/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vista.modeloTablas;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import modelo.CCompra;
import modelo.CuentasListar;


/**
 *
 * @author Compra iTC
 */
public class ModeloTablaCompras extends AbstractTableModel{
    private List<CCompra> lista = new ArrayList<CCompra>();

    public List<CCompra> getLista() {
        return lista;
    }

    public void setLista(List<CCompra> lista) {
        this.lista = lista;
    }
    
    
    @Override
    public int getRowCount() {
        return this.lista.size();
    }

    @Override
    public int getColumnCount() {
        return 5;
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        CCompra c = this.lista.get(fila);
        switch (columna) {
            case 0:
                return c.getId_compra();
            case 1:
                return c.getNumero_factura();
            case 2:
                return c.getFecha_factura();
            case 3:
                return c.getProveedor().getNombre_comercial();
            case 4:
                return c.getTotal();
            default:
                return null;
        }
        
    }
    
    @Override
    public String getColumnName(int columna){
        switch (columna) {
            case 0:
                return "Nro.";
            case 1:
                return "Nro Factura Compra";
            case 2:
                return "Fecha";
            case 3:
                return "Proveedor";
            case 4:
                return "Total";
            default:
                return null;
        }
    }

}
