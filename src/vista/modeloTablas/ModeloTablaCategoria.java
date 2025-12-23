/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vista.modeloTablas;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import modelo.CategoriaProducto;

/**
 *
 * @author Toshiba
 */
public class ModeloTablaCategoria extends AbstractTableModel {
     private List<CategoriaProducto> lista = new ArrayList<CategoriaProducto>();

    public List<CategoriaProducto> getLista() {
        return lista;
    }

    public void setLista(List<CategoriaProducto> lista) {
        this.lista = lista;
    }
    
    
    @Override
    public int getRowCount() {
        return this.lista.size();
    }

    @Override
    public int getColumnCount() {
        return 1;
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        CategoriaProducto ca = this.lista.get(fila);
        switch (columna) {
            case 0:
                return ca.getNombre_categoria();
            default:
                return null;
        }
    }
    
    @Override
    public String getColumnName(int columna){
        switch (columna) {
            case 0:
                return "Nombre Categoría";
            default:
                return null;
        }
    }
}
