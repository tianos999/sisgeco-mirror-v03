/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import helper.Fecha;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author christian
 */
public class TO_ReciboColateral implements Serializable{
    private String num_reccol;        
    private String cliente;
    private String direccion;    
    private String fec_vencimiento;    
    private String desc_estado_reccol;    
    private BigDecimal monto_total_reccol;
    private BigInteger num_solicitud;

    public TO_ReciboColateral() {
    }

    public TO_ReciboColateral(
            String num_reccol,
            String cliente,
            String direccion,
            Date fec_vencimiento,
            String desc_estado_reccol,
            BigDecimal monto_total_reccol,
            Long num_solicitud
    ) {
        this.num_reccol = num_reccol;
        this.cliente = cliente;
        this.direccion = direccion;
        this.fec_vencimiento = new Fecha(fec_vencimiento).getFecha();
        this.desc_estado_reccol = desc_estado_reccol;
        this.monto_total_reccol = monto_total_reccol;
        this.num_solicitud = BigInteger.valueOf(num_solicitud);
    }


    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getDesc_estado_reccol() {
        return desc_estado_reccol;
    }

    public void setDesc_estado_reccol(String desc_estado_reccol) {
        this.desc_estado_reccol = desc_estado_reccol;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getFec_vencimiento() {
        return fec_vencimiento;
    }

    public void setFec_vencimiento(Date fec_vencimiento) {
        this.fec_vencimiento = new Fecha(fec_vencimiento).getFecha();
    }

    public BigDecimal getMonto_total_reccol() {
        return monto_total_reccol;
    }

    public void setMonto_total_reccol(BigDecimal monto_total_reccol) {
        this.monto_total_reccol = monto_total_reccol;
    }

    public String getNum_reccol() {
        return num_reccol;
    }

    public void setNum_reccol(String num_reccol) {
        this.num_reccol = num_reccol;
    }

    public BigInteger getNum_solicitud() {
        return num_solicitud;
    }

    public void setNum_solicitud(BigInteger num_solicitud) {
        this.num_solicitud = num_solicitud;
    }
    
}
