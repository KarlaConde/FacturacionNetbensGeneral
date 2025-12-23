/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vista.modeloTablas;

import modelo.Cliente;
import modelo.Venta;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author macbookpro
 */
public class ModeloTablaVenta extends AbstractTableModel {

    private List<Venta> lista = new ArrayList<Venta>();

    public List<Venta> getLista() {
        return lista;
    }

    public void setLista(List<Venta> lista) {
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
        Venta v = this.lista.get(fila);
        switch (columna) {
            case 0:
                return v.getId_venta();
            case 1:
                return v.getFecha_venta();
            case 2:
                return v.getObjetoUsuario().getNombre_usuario();
            case 3:
                return v.getObjetoCliente().getNombre_cliente();
            case 4:
                return v.getObjetoCliente().getApellidos_cliente();
//            case 5:
//                return v.getLista_DetalleVentas();
            case 5:
                return v.getDescuento_venta();
            case 6:
                return v.getSubtotal_venta();
            case 7:
                return v.getTotal_venta();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int columna) {
        switch (columna) {
            case 0:
                return "No.Venta";
            case 1:
                return "Fecha ";
            case 2:
                return "Nombres de usuario";
            case 3:
                return "Nombres Cliente";
            case 4:
                return "Apellidos Cliente";
//            case 5:
//                return "Detalle";
            case 5:
                return "Descuento";
            case 6:
                return "Subtotal";
            case 7:
                return "Total";
            default:
                return null;
        }
    }
}
