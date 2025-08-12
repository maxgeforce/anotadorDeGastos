/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;
import backend.gastosDAO;
import backend.gastosDTO;
import javax.swing.*;
import java.awt.*;
import java.sql.Date;
import java.util.ArrayList;

public class ExcelLikePanel extends JPanel {

    private JTable table;
    private GastosTableModel tableModel;
    gastosDAO gastosDAO = new gastosDAO();

    public ExcelLikePanel(ArrayList<gastosDTO> dataList) {
        setLayout(new BorderLayout());

        // Obtener datos de la base de datos
  
        // Crear el modelo de la tabla con los datos obtenidos
        tableModel = new GastosTableModel(dataList);

        // Crear la tabla con el modelo
        table = new JTable(tableModel);

        // Añadir la tabla a un JScrollPane para soporte de scrolling
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Crear botón "Nuevo Gasto"
        JButton newExpenseButton = new JButton("Nuevo Gasto");

        // Añadir un listener al botón
        
        newExpenseButton.addActionListener(e -> {
            gastosDTO newGasto = new gastosDTO();
            gastosDAO data= new gastosDAO();
            newGasto = showNewExpenseDialog();        
            data.insertGastoDTO(newGasto);
            dataList.add(newGasto);
            tableModel.fireTableDataChanged(); // Notificar al modelo de datos que ha habido cambios
        }); 

        // Añadir el botón a un panel separado
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(newExpenseButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private gastosDTO showNewExpenseDialog() {
        
        JTextField fechaField = new JTextField(15);
        JTextField descripcionField = new JTextField(20);
        JTextField metodoPagoField = new JTextField(10);
        JTextField lugarFIeld = new JTextField(20);
        JTextField montoField = new JTextField(20);
        
        JPanel panel = new JPanel(new GridLayout(5, 2)); 
        panel.add(new JLabel("Fecha (YYYY-MM-DD):")); 
        panel.add(fechaField); panel.add(new JLabel("Descripción:")); 
        panel.add(descripcionField); 
        panel.add(new JLabel("Método de Pago:")); 
        panel.add(metodoPagoField);
        panel.add(new JLabel("Lugar De Pago:")); 
        panel.add(lugarFIeld);
        panel.add(new JLabel("Monto:")); panel.add(montoField);
        
        int result = JOptionPane.showConfirmDialog(null, panel, "Nuevo Gasto", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
             if (result == JOptionPane.OK_OPTION) { 
                 try { 
                     Date fecha = Date.valueOf(fechaField.getText()); 
                     String descripcion = descripcionField.getText(); 
                     String metodoPago = metodoPagoField.getText(); 
                     String lugarPago = lugarFIeld.getText();
                     int idCliente=UserSession.getInstance().getIdCliente();
                     
                     float monto = Float.parseFloat(montoField.getText()); 
                     return new gastosDTO(idCliente,fecha, descripcion,lugarPago, metodoPago, monto); 
                 } 
                 catch (NumberFormatException e) {
                     JOptionPane.showMessageDialog(this, "El monto debe ser un número válido.", "Error de Entrada", 
                     JOptionPane.ERROR_MESSAGE); } } 
                       return null;
    }
}


