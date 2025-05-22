/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbSuministro;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author EYLER CRUZ
 */
public class TO_SuministroSubsidiado implements Serializable{
        
    private Long idCorrSuministroSubsidiado;
    private String fechaRegistro;
    private Boolean subsidioVigente;
    private String fechaVigencia;
    private String idUsuarioRegistro;
    private Date fechaBajaSubsidio;
    private String idUsuarioRegistroBaja;
    private String motivoBajaSubsidio;
    private TbSuministro tbSuministro;
    private String titular;
    private String direccionPredio;

    public TO_SuministroSubsidiado() {
    }

    public Long getIdCorrSuministroSubsidiado() {
        return idCorrSuministroSubsidiado;
    }

    public void setIdCorrSuministroSubsidiado(Long idCorrSuministroSubsidiado) {
        this.idCorrSuministroSubsidiado = idCorrSuministroSubsidiado;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Boolean getSubsidioVigente() {
        return subsidioVigente;
    }

    public void setSubsidioVigente(Boolean subsidioVigente) {
        this.subsidioVigente = subsidioVigente;
    }

    public String getFechaVigencia() {
        return fechaVigencia;
    }

    public void setFechaVigencia(String fechaVigencia) {
        this.fechaVigencia = fechaVigencia;
    }
    
    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Date getFechaBajaSubsidio() {
        return fechaBajaSubsidio;
    }

    public void setFechaBajaSubsidio(Date fechaBajaSubsidio) {
        this.fechaBajaSubsidio = fechaBajaSubsidio;
    }

    public String getIdUsuarioRegistroBaja() {
        return idUsuarioRegistroBaja;
    }

    public void setIdUsuarioRegistroBaja(String idUsuarioRegistroBaja) {
        this.idUsuarioRegistroBaja = idUsuarioRegistroBaja;
    }

    public String getMotivoBajaSubsidio() {
        return motivoBajaSubsidio;
    }

    public void setMotivoBajaSubsidio(String motivoBajaSubsidio) {
        this.motivoBajaSubsidio = motivoBajaSubsidio;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }
    
}
