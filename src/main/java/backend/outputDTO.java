/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package backend;

import java.util.Date;

/**
 *
 * @author ferna
 */
public class outputDTO {
  
    public int idCliente ;
    public String nombreCompleto;
    public Float salario;
    public int idGastos;
    public Date fecha;
    public String descripcionGasto;
    public String metodoDePago;
    public String lugarDePago;
    public float monto;

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombrecompleto(String nombrecompleto) {
        this.nombreCompleto = nombrecompleto;
    }

    public Float getSalario() {
        return salario;
    }

    public void setSalario(Float salario) {
        this.salario = salario;
    }

    public int getIdGastos() {
        return idGastos;
    }

    public void setIdGastos(int idGastos) {
        this.idGastos = idGastos;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getDescripcionGasto() {
        return descripcionGasto;
    }

    public void setDescripcionGasto(String descripcionGasto) {
        this.descripcionGasto = descripcionGasto;
    }

    public String getMetodoDePago() {
        return metodoDePago;
    }

    public void setMetodoDePago(String metodoDePago) {
        this.metodoDePago = metodoDePago;
    }

    public String getLugarDePago() {
        return lugarDePago;
    }

    public void setLugarDePago(String lugarDePago) {
        this.lugarDePago = lugarDePago;
    }

    public float getMonto() {
        return monto;
    }

    public void setMonto(float monto) {
        this.monto = monto;
    }

    @Override
    public String toString() {
        return "outputDTO{" + "idCliente=" + idCliente + ", nombreCompleto=" + nombreCompleto + ", salario=" 
                + salario + ", idGastos=" + idGastos + ", fecha=" + fecha + ", descripcionGasto=" + descripcionGasto 
                + ", metodoDePago=" + metodoDePago + ", lugarDePago=" + lugarDePago + ", monto=" + monto + '}';
    }
    
    
}
