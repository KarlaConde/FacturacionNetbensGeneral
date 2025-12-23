/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vista.modeloTablas;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import modelo.Producto;



/**
 *
 * @author macbookpro
 */

public class ModeloTablaProducto extends AbstractTableModel{
    
    private List<Producto> lista = new ArrayList<Producto>();

    public List<Producto> getLista() {
        return lista;
    }

    public void setLista(List<Producto> lista) {
        this.lista = lista;
    }

    @Override
    public int getRowCount() {
        return this.lista.size();
    }

    @Override
    public int getColumnCount() {
        return 6;
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Producto pd = this.lista.get(fila);
        switch (columna) {
            case 0:
                return pd.getId_producto();
            case 1:
                return pd.getNombre_producto();
            case 2:
                return pd.getDetalle_producto();
            case 3:
                return pd.getStock_producto();
            case 4:
                return pd.getPrecio_unitario();
            case 5:
                return pd.getCategoria_producto_obj().getNombre_categoria();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int columna) {
        switch (columna) {
            case 0:
                return "Código Producto";
            case 1:
                return "Nombre Producto";
            case 2:
                return "Detalle Producto";
            case 3:
                return "Stock";
            case 4:
                return "Precio Unitario";
            case 5:
                return "Categoria";
            default:
                return null;
        }
    }

    
}
