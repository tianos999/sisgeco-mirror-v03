/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Embeddable;

/**
 *
 * @author jacostap
 */
@Embeddable
public class SuministroParaEnvioReciboPorSMSPK implements Serializable{
    private Long idReciboFacturacion;
    private String celularCliente;

    public SuministroParaEnvioReciboPorSMSPK() {
    }

    public Long getIdReciboFacturacion() {
        return idReciboFacturacion;
    }

    public void setIdReciboFacturacion(Long idReciboFacturacion) {
        this.idReciboFacturacion = idReciboFacturacion;
    }

    public String getCelularCliente() {
        return celularCliente;
    }

    public void setCelularCliente(String celularCliente) {
        this.celularCliente = celularCliente;
    }
}
