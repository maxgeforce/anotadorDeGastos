/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package backend;

import java.sql.Date;
import java.text.DecimalFormat;

/**
 *
 * @author ferna
 */
public class gastosDTO  {
    
    public int idCliente;
    public int idGasto;
    public Date fecha;
    public String descripcionGasto;
    public String metodoDePago;
    public String lugarDePago;
    public Float pago;

    public gastosDTO(int idCliente, int idGasto, Date fecha, String descripcionGasto, String metodoDePago, String lugarDePago, Float pago) {
        this.idCliente = idCliente;
        this.idGasto = idGasto;
        this.fecha = fecha;
        this.descripcionGasto = descripcionGasto;
        this.metodoDePago = metodoDePago;
        this.lugarDePago = lugarDePago;
        this.pago = pago;
    }

    public gastosDTO(int idCliente, Date fecha, String descripcionGasto, String metodoDePago, String lugarDePago, Float pago) {
        this.idCliente = idCliente;
        this.fecha = fecha;
        this.descripcionGasto = descripcionGasto;
        this.metodoDePago = metodoDePago;
        this.lugarDePago = lugarDePago;
        this.pago = pago;
    }
    
    

    public gastosDTO() {
    }

  

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdGasto() {
        return idGasto;
    }

    public void setIdGasto(int idGasto) {
        this.idGasto = idGasto;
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

    public Float getPago() {
        return pago;
    }

    public void setPago(Float pago) {
        this.pago = pago;
    }

    @Override
    public String toString() {
        return "gastosDTO{" + "idCliente=" + idCliente + ", idGasto=" + idGasto + ", fecha=" + fecha + ", descripcionGasto=" + descripcionGasto + ", metodoDePago=" + metodoDePago + ", lugarDePago=" + lugarDePago + ", pago=" + pago + '}';
    }
    
    

}
    

