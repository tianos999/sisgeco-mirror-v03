/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.util.List;
import to.TO_ReciboFacturacion;

/**
 *
 * @author EYLER CRUZ
 */
public class DatosQuejaSunass implements Serializable{
   
    private Long idCorrQueja;
    private String fechaQueja;
    private Long suministro;
    private Long idCorrProblemaReclamo;
    private String fechaProblemaReclamo;
    private String tipoDocumentoQueja;
    private String solicitante;
    private String dniSolicitante;
    private String email;
    private String telefono;
    private List<TO_ReciboFacturacion> listaReciboDeReclamo;

    public DatosQuejaSunass() {
    }

    public Long getIdCorrQueja() {
        return idCorrQueja;
    }

    public void setIdCorrQueja(Long idCorrQueja) {
        this.idCorrQueja = idCorrQueja;
    }

    public String getFechaQueja() {
        return fechaQueja;
    }

    public void setFechaQueja(String fechaQueja) {
        this.fechaQueja = fechaQueja;
    }

    public Long getSuministro() {
        return suministro;
    }

    public void setSuministro(Long suministro) {
        this.suministro = suministro;
    }

    public Long getIdCorrProblemaReclamo() {
        return idCorrProblemaReclamo;
    }

    public void setIdCorrProblemaReclamo(Long idCorrProblemaReclamo) {
        this.idCorrProblemaReclamo = idCorrProblemaReclamo;
    }

    public String getFechaProblemaReclamo() {
        return fechaProblemaReclamo;
    }

    public void setFechaProblemaReclamo(String fechaProblemaReclamo) {
        this.fechaProblemaReclamo = fechaProblemaReclamo;
    }

    public String getTipoDocumentoQueja() {
        return tipoDocumentoQueja;
    }

    public void setTipoDocumentoQueja(String tipoDocumentoQueja) {
        this.tipoDocumentoQueja = tipoDocumentoQueja;
    }

    public String getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(String solicitante) {
        this.solicitante = solicitante;
    }

    public String getDniSolicitante() {
        return dniSolicitante;
    }

    public void setDniSolicitante(String dniSolicitante) {
        this.dniSolicitante = dniSolicitante;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public List<TO_ReciboFacturacion> getListaReciboDeReclamo() {
        return listaReciboDeReclamo;
    }

    public void setListaReciboDeReclamo(List<TO_ReciboFacturacion> listaReciboDeReclamo) {
        this.listaReciboDeReclamo = listaReciboDeReclamo;
    }
    
    

}
