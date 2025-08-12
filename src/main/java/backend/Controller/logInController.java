/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package backend.Controller;

import backend.clientDAO;
import java.security.interfaces.RSAKey;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author ferna
 */
public class logInController {
    
      private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=prueba;encrypt=true;trustServerCertificate=true;integratedSecurity=true";

      boolean isAuthenticated;
      
  
      
      
      
    public static Boolean logIn(String usuario, String contraseña) {

        String sql = "SELECT contraseña FROM dbo.clientes WHERE usuario = ?";
        try (Connection conn = DriverManager.getConnection(URL); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            // Asigna valor al parámetro de la consulta 
            pstmt.setString(1, usuario);
            // Ejecuta la consulta try 
            try (ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                    if (contraseña.equals(rs.getString("contraseña"))){
                        
                        System.out.println("logIn Success");
                        return true;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return false;

    }

}
