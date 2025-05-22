/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author root
 */
public class TO_Medidor implements Serializable{
    
    private String idMedidor;
    private String idDiametroMedidorT;
    private String idEstadoMedidorT;
    private String idMarcaMedidor;
    private String idLlavesPasoT;
    private String idSeguridadMedidorT;
    private String idPosicionMedidorT;
    private Integer lectura;
    private Boolean flagNumeroMedidorIlegible;
    private Boolean flagLecturaIlegible;
    private Boolean flagTieneMedidor;

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getIdDiametroMedidorT() {
        return idDiametroMedidorT;
    }

    public void setIdDiametroMedidorT(String idDiametroMedidorT) {
        this.idDiametroMedidorT = idDiametroMedidorT;
    }

    public String getIdEstadoMedidorT() {
        return idEstadoMedidorT;
    }

    public void setIdEstadoMedidorT(String idEstadoMedidorT) {
        this.idEstadoMedidorT = idEstadoMedidorT;
    }

    public String getIdMarcaMedidor() {
        return idMarcaMedidor;
    }

    public void setIdMarcaMedidor(String idMarcaMedidor) {
        this.idMarcaMedidor = idMarcaMedidor;
    }    

    public String getIdLlavesPasoT() {
        return idLlavesPasoT;
    }

    public void setIdLlavesPasoT(String idLlavesPasoT) {
        this.idLlavesPasoT = idLlavesPasoT;
    }

    public String getIdSeguridadMedidorT() {
        return idSeguridadMedidorT;
    }

    public void setIdSeguridadMedidorT(String idSeguridadMedidorT) {
        this.idSeguridadMedidorT = idSeguridadMedidorT;
    }

    public String getIdPosicionMedidorT() {
        return idPosicionMedidorT;
    }

    public void setIdPosicionMedidorT(String idPosicionMedidorT) {
        this.idPosicionMedidorT = idPosicionMedidorT;
    }

    public Integer getLectura() {
        return lectura;
    }

    public void setLectura(Integer lectura) {
        this.lectura = lectura;
    }

    public Boolean getFlagNumeroMedidorIlegible() {
        return flagNumeroMedidorIlegible;
    }

    public void setFlagNumeroMedidorIlegible(Boolean flagNumeroMedidorIlegible) {
        this.flagNumeroMedidorIlegible = flagNumeroMedidorIlegible;
    }

    public Boolean getFlagLecturaIlegible() {
        return flagLecturaIlegible;
    }

    public void setFlagLecturaIlegible(Boolean flagLecturaIlegible) {
        this.flagLecturaIlegible = flagLecturaIlegible;
    }

    public Boolean getFlagTieneMedidor() {
        return flagTieneMedidor;
    }

    public void setFlagTieneMedidor(Boolean flagTieneMedidor) {
        this.flagTieneMedidor = flagTieneMedidor;
    }
    
}
