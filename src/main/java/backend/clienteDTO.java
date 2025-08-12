/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package backend;

/**
 *
 * @author ferna
 */
public class clienteDTO {
    
    public  int idCliente;
    public String usuario;
    public String contraseña;
    public String nombreCompleto;
    public float salario;

    public clienteDTO(int idCliente, String usuario, String contraseña, String nombreCompleto, float salario) {
        this.idCliente = idCliente;
        this.usuario = usuario;
        this.contraseña = contraseña;
        this.nombreCompleto = nombreCompleto;
        this.salario = salario;
    }

    public clienteDTO() {
    }

    
    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public float getSalario() {
        return salario;
    }

    public void setSalario(float salario) {
        this.salario = salario;
    }

    @Override
    public String toString() {
        return "clienteDTO{" + "idCliente=" + idCliente + ", usuario=" + usuario + ", contrase\u00f1a=" + contraseña + ", nombreCompleto=" + nombreCompleto + ", salario=" + salario + '}';
    }

    
}
