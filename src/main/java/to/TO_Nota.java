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
public class TO_Nota implements Serializable{
    
    private BigInteger id_corr_tb_nota;
    private String num_nota;
    private String cliente;
    private String direccion;    
    private String fec_vencimiento;    
    private String desc_estado_nota;    
    private String tipo_nota;    
    private BigDecimal total_nota;
    private BigDecimal total_pago_usuario;
    private BigInteger num_solicitud;

    public TO_Nota(
            Long id_corr_tb_nota,
            String num_nota,
            String cliente,
            String direccion,
            Date fec_vencimiento,
            String desc_estado_nota,
            String tipo_nota,
            BigDecimal total_nota,
            BigDecimal total_pago_usuario,
            Long num_solicitud
    ) {
        this.id_corr_tb_nota = BigInteger.valueOf(id_corr_tb_nota);
        this.num_nota = num_nota;
        this.cliente = cliente;
        this.direccion = direccion;
        this.setFec_vencimiento(fec_vencimiento);
        this.desc_estado_nota = desc_estado_nota;
        this.tipo_nota = tipo_nota;
        this.total_nota = total_nota;
        this.total_pago_usuario = total_pago_usuario;
        this.num_solicitud = BigInteger.valueOf(num_solicitud);
    }

    public BigInteger getId_corr_tb_nota() {
        return id_corr_tb_nota;
    }

    public void setId_corr_tb_nota(BigInteger id_corr_tb_nota) {
        this.id_corr_tb_nota = id_corr_tb_nota;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getDesc_estado_nota() {
        return desc_estado_nota;
    }

    public void setDesc_estado_nota(String desc_estado_nota) {
        this.desc_estado_nota = desc_estado_nota;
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

    public String getNum_nota() {
        return num_nota;
    }

    public void setNum_nota(String num_nota) {
        this.num_nota = num_nota;
    }

    public BigInteger getNum_solicitud() {
        return num_solicitud;
    }

    public void setNum_solicitud(BigInteger num_solicitud) {
        this.num_solicitud = num_solicitud;
    }

    public String getTipo_nota() {
        return tipo_nota;
    }

    public void setTipo_nota(String tipo_nota) {
        this.tipo_nota = tipo_nota;
    }

    public BigDecimal getTotal_nota() {
        return total_nota;
    }

    public void setTotal_nota(BigDecimal total_nota) {
        this.total_nota = total_nota;
    }

    public BigDecimal getTotal_pago_usuario() {
        return total_pago_usuario;
    }

    public void setTotal_pago_usuario(BigDecimal total_pago_usuario) {
        this.total_pago_usuario = total_pago_usuario;
    }
    
    
}
