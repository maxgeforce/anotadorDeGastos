/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

/**
 *
 * @author ferna
 */
public class UserSession {
    private static UserSession instance;
    private int idCliente;
    private float salarioCLiente;
    
    private UserSession() { 
   
    }
  
     
    public static synchronized UserSession getInstance() {
        if (instance == null) {
            instance = new UserSession();
        }
        return instance;

    }
 
    public int getIdCliente() {
        return idCliente;
    }
    
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public float getSalarioCLiente() {
        return salarioCLiente;
    }

    public void setSalarioCLiente(float salarioCLiente) {
        this.salarioCLiente = salarioCLiente;
    }
    
}
