/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vista.modeloTablas;

import modelo.DetalleVenta;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Toshiba
 */
public class ModeloTablaDetalleVenta extends AbstractTableModel {
     private List<DetalleVenta> lista = new ArrayList<DetalleVenta>();

    public List<DetalleVenta> getLista() {
        return lista;
    }

    public void setLista(List<DetalleVenta> lista) {
        this.lista = lista;
    }
    
    
    @Override
    public int getRowCount() {
        return this.lista.size();
    }

    @Override
    public int getColumnCount() {
        return 4;
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        DetalleVenta dv = this.lista.get(fila);
        switch (columna) {
            case 0:
                return dv.getCantidad_producto();
            case 1:
                return dv.getDetalle_producto();
            case 2:
                return dv.getSubtotal_parcial();
            case 3:
                return dv.getValor_unitario();
            default:
                return null;
        }
    }
    
    @Override
    public String getColumnName(int columna){
        switch (columna) {
            case 0:
                return "Cantidad";
            case 1:
                return "DetalleProducto";
            case 2:
                return "Subtotal Parcial";
            case 3:
                return "Valor Unitario";
            default:
                return null;
        }
    }
}
