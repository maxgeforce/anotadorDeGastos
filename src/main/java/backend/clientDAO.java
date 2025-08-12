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


public class clientDAO {

    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=prueba;encrypt=true;trustServerCertificate=true;integratedSecurity=true";


    public clienteDTO getUserById(int idCLiente) {
        clienteDTO user = null;
        String query = "SELECT idCliente, usuario, contraseña, nombreCompleto, salario FROM dbo.Clientes WHERE idCliente =?";

        try (Connection connection = DriverManager.getConnection(URL); PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, idCLiente);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                user = new clienteDTO();
                user.setIdCliente(resultSet.getInt("idCLiente"));
                user.setUsuario(resultSet.getString("usuario"));
                user.setContraseña(resultSet.getString("contraseña"));
                user.setNombreCompleto(resultSet.getString("nombreCompleto"));
                user.setSalario(resultSet.getFloat("salario"));

            }
        } catch (Exception e) {
            e.printStackTrace();

        }

        return user;
    }
    
     
    public static void altaCliente(String usuario, String contraseña, String nombreCompleto, float salario) {
        String sql = "INSERT INTO dbo.Clientes (usuario, contraseña, nombreCompleto, salario) VALUES (?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL); PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, usuario);
            pstmt.setString(2, contraseña);
            pstmt.setString(3, nombreCompleto);
            pstmt.setFloat(4, salario);
            pstmt.executeUpdate();
            System.out.println("Datos del cliente insertados exitosamente!");
            
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    
    
    
        
    public static void updateClientData(int idCliente, String usuario, String contraseña, String nombreCompleto, float salario) {

        String sql = "UPDATE dbo.clientes SET usuario = ?, contraseña = ?, nombreCompleto = ?, salario = ? WHERE idCliente = ?";
        try (Connection conn = DriverManager.getConnection(URL); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, usuario);
            pstmt.setString(2, contraseña);
            pstmt.setString(3, nombreCompleto);
            pstmt.setFloat(4, salario);
            pstmt.setInt(5, idCliente);
            pstmt.executeUpdate();
            System.out.println("Datos actualizados exitosamente en la tabla clientes!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    
   public ArrayList<clienteDTO> getAllClients() {
    
       ArrayList<clienteDTO> list= new ArrayList<clienteDTO> ();
       
        String query = "SELECT * FROM dbo.Clientes";

        try (Connection connection = DriverManager.getConnection(URL); PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {
                int idCliente =rs.getInt("idCliente");  
                String usuario = rs.getString("usuario");
                String contraseña = rs.getString("contraseña"); 
                String nombreCompleto = rs.getString("nombreCompleto");
                float salario = rs.getFloat("salario");
               clienteDTO client = new clienteDTO(idCliente, usuario, contraseña, nombreCompleto, salario);
                
               list.add(client);
            }
        } catch (Exception e) {
            e.printStackTrace();

        }

        return list;
     }
   
    public void deleteClient(int idCliente) {

        String query = "DELETE FROM dbo.clientes WHERE idCliente = ?";
        try (Connection connection = DriverManager.getConnection(URL); PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setInt(1, idCliente);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Cliente eliminado exitosamente!");

            } else {
                System.out.println("No se encontró ningún cliente con el id especificado.");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    
      public int getUserByUserName(String userName) {
        int id=-1;
        String query = "SELECT idCliente FROM dbo.Clientes WHERE usuario =?";

        try (Connection connection = DriverManager.getConnection(URL); PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, userName);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                 id = resultSet.getInt("idCLiente");
            }
        } catch (Exception e) {
            e.printStackTrace();

        }

        return id;
    }
}



     
  


