/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.anotadorgastos;

import backend.Controller.logInController;
import backend.clientDAO;
import backend.clienteDTO;
import backend.gastosDAO;
import backend.gastosDTO;
import backend.outputDTO;
import java.awt.Panel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import view.ExcelLikePanel;
import view.LoginPanel;
import view.UserSession;


/**
 *
 * @author ferna
 */
public class AnotadorGastos {

    public static void main(String[] args) {
        
        // Variables y Instancias Del LogIn
        logInController isAuthenticated = new logInController();
        JFrame frame = new JFrame("Aplicación Principal");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);

        LoginPanel loginPanel = new LoginPanel();

        frame.add(loginPanel.getMainPanel());

        frame.add(loginPanel.getMainPanel());
        
        loginPanel.getLoginButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String username = loginPanel.getUserTextField().getText();
                char[] password = loginPanel.getPasswordField().getPassword();
                String passwordString = new String(password);
                    if (isAuthenticated.logIn(username, passwordString)) {
                        JOptionPane.showMessageDialog(frame, "Inicio de sesión exitoso");
                        // Instancio un cliente que me trae el id por usuario
                       
                        clientDAO client = new clientDAO();
                        gastosDAO gasto = new gastosDAO();
                        int id = client.getUserByUserName(username);
                        float salario = (client.getUserById(id)).getSalario();
                        UserSession.getInstance().setIdCliente(id);
                        UserSession.getInstance().setSalarioCLiente(salario);
                        JFrame framePanel = new JFrame("Gastos De " + username);
                        framePanel.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                        framePanel.setSize(600, 400);
                        // Añadir el panel al frame
                        ExcelLikePanel excelPanel = new ExcelLikePanel(gasto.getGastoByIdCLiente(id));
                        framePanel.add(excelPanel);
                        // Hacer visible el frame 
                        frame.setVisible(false);
                        framePanel.setVisible(true);

                    } else {
                        System.out.println(username + password);
                        JOptionPane.showMessageDialog(frame, "Usuario o contraseña incorrectos");

                    }
            }

        });
        
        frame.setVisible(true);
        }
        
        

}
    

