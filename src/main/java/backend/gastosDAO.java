/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package backend;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

/**
 *
 * @author ferna
 */
public class gastosDAO {
        
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=prueba;encrypt=true;trustServerCertificate=true;integratedSecurity=true";
    
    
    public ArrayList<gastosDTO> getGastoByIdCLiente(int idCLiente) {
    
       ArrayList<gastosDTO> list= new ArrayList<>();
       
        String query = "SELECT idCliente,idGastos, fecha, descripcionGasto, metodoDePago, lugarDePago, monto FROM dbo.Gastos WHERE idCliente = ?";

        try (Connection connection = DriverManager.getConnection(URL); PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, idCLiente);
            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {
                int idCliente =rs.getInt("idCliente");
                int idGastos = rs.getInt("idGastos");    
                Date fecha = rs.getDate("fecha");
                String descripcionGastos = rs.getString("descripcionGasto");
                String metodoDePago = rs.getString("metodoDePago"); 
                String lugarDePago = rs.getString("lugarDePago");
                float monto = rs.getFloat("monto");
                gastosDTO gasto = new gastosDTO(idCliente,idGastos,fecha,descripcionGastos,metodoDePago,lugarDePago, monto);
                list.add(gasto);                
                
            }
        } catch (Exception e) {
            e.printStackTrace();

        }

        return list;
     }
    
    public static void insertGasto(int idCliente, Date fecha, String descripcionGastos, String metodoDePago, String lugarDePago, float monto) {

        String sql = "INSERT INTO dbo.gastos (idCliente, fecha, descripcionGasto, metodoDePago, lugarDePago, monto) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idCliente);
            pstmt.setDate(2, fecha);
            pstmt.setString(3, descripcionGastos);
            pstmt.setString(4, metodoDePago);
            pstmt.setString(5, lugarDePago);
            pstmt.setDouble(6, monto);
            pstmt.executeUpdate();
            System.out.println("Datos insertados exitosamente en la tabla gastos!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    
     public static void updateGastosData(int idCliente,int idGastos, Date fecha, String descripcionGastos, String metodoDePago, String lugarDePago, float monto) {

        String sql = "UPDATE dbo.Gastos SET fecha = ?, descripcionGastos = ?, metodoDePago = ?, lugarDePago = ?, monto = ? WHERE idCliente = ? AND idGastos= ?";
        try (Connection conn = DriverManager.getConnection(URL); PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDate(1, fecha);
            pstmt.setString(2, descripcionGastos);
            pstmt.setString(3, metodoDePago);
            pstmt.setString(4, lugarDePago);
            pstmt.setDouble(5, monto);
            pstmt.setInt(6, idCliente);
            pstmt.setInt(7, idCliente);
            
            pstmt.executeUpdate();
            
            System.out.println("Datos actualizados exitosamente en la tabla clientes!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
     
      public static void insertGastoDTO(gastosDTO newGasto) {

        String sql = "INSERT INTO dbo.gastos (idCliente, fecha, descripcionGasto, metodoDePago, lugarDePago, monto) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, newGasto.idCliente);
            pstmt.setDate(2, newGasto.getFecha());
            pstmt.setString(3, newGasto.descripcionGasto);
            pstmt.setString(4, newGasto.metodoDePago);
            pstmt.setString(5, newGasto.lugarDePago);
            pstmt.setDouble(6, newGasto.getPago());
            pstmt.executeUpdate();
            System.out.println("Datos insertados exitosamente en la tabla gastos!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
