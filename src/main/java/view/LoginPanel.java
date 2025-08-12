/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import javax.swing.*;
import java.awt.*;
/**
 *
 * @author ferna
 */
public class LoginPanel {
    
    private JPanel mainPanel;
    private JTextField userTextField; 
    private JPasswordField passwordField; 
    private JButton loginButton;
   
    
    public LoginPanel() {
       
        mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(3, 2)); 
        JLabel userLabel = new JLabel("Usuario:"); 
        userTextField = new JTextField(20); 
        JLabel passwordLabel = new JLabel("Contraseña:"); 
        passwordField = new JPasswordField(20); 
        loginButton = new JButton("Iniciar Sesión");
        
        mainPanel.add(userLabel); 
        mainPanel.add(userTextField);
        mainPanel.add(passwordLabel); 
        mainPanel.add(passwordField);
        mainPanel.add(new JLabel()); // Espacio vacío 
        mainPanel.add(loginButton);
    }
         // Método para obtener el panel principal 
    public JPanel getMainPanel() {
        return mainPanel;
    }

    public JTextField getUserTextField() {
        return userTextField;
    }

    public JPasswordField getPasswordField() {
        return passwordField;
    }

    public JButton getLoginButton() {
        return loginButton;
    }

}
