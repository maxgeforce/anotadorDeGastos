/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import backend.gastosDTO;
import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;

public class GastosTableModel extends AbstractTableModel {
    private final String[] columnNames = {"idCliente","idGasto","Fecha", "Descripción", "Método de Pago","Lugar", "Monto","Salario Disponible"};
    private ArrayList<gastosDTO> data;

    public GastosTableModel(ArrayList<gastosDTO> data) {
        this.data = data;
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        gastosDTO gasto = data.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return gasto.getIdCliente();
            case 1:
                return gasto.getIdGasto();
            case 2:
                return gasto.getFecha();
            case 3:
                return gasto.getDescripcionGasto();
            case 4:
                return gasto.getMetodoDePago();
            case 5:
                return gasto.getLugarDePago();
            case 6:
                return gasto.getPago();
            case 7:
                 return UserSession.getInstance().getSalarioCLiente();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }
}
