/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/**
 *
 * @author Luis Gabriel
 */
public class TO_RecibosConvenio implements Serializable{

    private String recibo;
    private String tipo_recibo;
    private String fecha_emision;
    private Boolean pendiente;
    private BigDecimal monto_original;
    private BigDecimal monto_nuevo;
    private BigInteger id_corr_convenio_documento;

    public TO_RecibosConvenio() {
    }

    public String getRecibo() {
        return recibo;
    }

    public void setRecibo(String recibo) {
        this.recibo = recibo;
    }

    public String getTipo_recibo() {
        return tipo_recibo;
    }

    public void setTipo_recibo(String tipo_recibo) {
        this.tipo_recibo = tipo_recibo;
    }

    public String getFecha_emision() {
        return fecha_emision;
    }

    public void setFecha_emision(String fecha_emision) {
        this.fecha_emision = fecha_emision;
    }

    public Boolean getPendiente() {
        return pendiente;
    }

    public void setPendiente(Boolean pendiente) {
        this.pendiente = pendiente;
    }

    public BigDecimal getMonto_original() {
        return monto_original;
    }

    public void setMonto_original(BigDecimal monto_original) {
        this.monto_original = monto_original;
    }

    public BigDecimal getMonto_nuevo() {
        return monto_nuevo;
    }

    public void setMonto_nuevo(BigDecimal monto_nuevo) {
        this.monto_nuevo = monto_nuevo;
    }

    public BigInteger getId_corr_convenio_documento() {
        return id_corr_convenio_documento;
    }

    public void setId_corr_convenio_documento(BigInteger id_corr_convenio_documento) {
        this.id_corr_convenio_documento = id_corr_convenio_documento;
    }
   
}
