/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author Administrador
 */
public class TO_CartaRoturaPavimento implements Serializable{
    
    private Long corrCartaMunicipalidadRoturaPavimento;
    private String numCarta;//Concatena cartaNumero y cartaAnio
    private Long oficioNumero;//correlativo de tbOficio
    private Integer oficioAnio;//correlativo de tbOficio
    private String numOficio;//Concatena oficioNumLocal, anio y Abreviatura Zonal
    private String solicitante;
    private String direccionPredio;
    private String idTipoServicioT;
    private String descTipoServicio;
    private Long numSolicitud;
    private Boolean flagAutorizaRoturaPavimento;
    private Boolean flagTieneServicioRoturaPavimento;
    private String documentoMunicipalidadRoturaPavimento;
    private String fechaDocumentoMunicipalidad;
    private String observacion;

    public Long getCorrCartaMunicipalidadRoturaPavimento() {
        return corrCartaMunicipalidadRoturaPavimento;
    }

    public void setCorrCartaMunicipalidadRoturaPavimento(Long corrCartaMunicipalidadRoturaPavimento) {
        this.corrCartaMunicipalidadRoturaPavimento = corrCartaMunicipalidadRoturaPavimento;
    }

    public String getDescTipoServicio() {
        return descTipoServicio;
    }

    public void setDescTipoServicio(String descTipoServicio) {
        this.descTipoServicio = descTipoServicio;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public Boolean getFlagAutorizaRoturaPavimento() {
        return flagAutorizaRoturaPavimento;
    }

    public void setFlagAutorizaRoturaPavimento(Boolean flagAutorizaRoturaPavimento) {
        this.flagAutorizaRoturaPavimento = flagAutorizaRoturaPavimento;
    }

    public String getIdTipoServicioT() {
        return idTipoServicioT;
    }

    public void setIdTipoServicioT(String idTipoServicioT) {
        this.idTipoServicioT = idTipoServicioT;
    }

    public String getNumOficio() {
        return numOficio;
    }

    public void setNumOficio(String numOficio) {
        this.numOficio = numOficio;
    }

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public Integer getOficioAnio() {
        return oficioAnio;
    }

    public void setOficioAnio(Integer oficioAnio) {
        this.oficioAnio = oficioAnio;
    }

    public Long getOficioNumero() {
        return oficioNumero;
    }

    public void setOficioNumero(Long oficioNumero) {
        this.oficioNumero = oficioNumero;
    }

    public String getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(String solicitante) {
        this.solicitante = solicitante;
    }

    public Boolean getFlagTieneServicioRoturaPavimento() {
        return flagTieneServicioRoturaPavimento;
    }

    public void setFlagTieneServicioRoturaPavimento(Boolean flagTieneServicioRoturaPavimento) {
        this.flagTieneServicioRoturaPavimento = flagTieneServicioRoturaPavimento;
    }

    public String getDocumentoMunicipalidadRoturaPavimento() {
        return documentoMunicipalidadRoturaPavimento;
    }

    public void setDocumentoMunicipalidadRoturaPavimento(String documentoMunicipalidadRoturaPavimento) {
        this.documentoMunicipalidadRoturaPavimento = documentoMunicipalidadRoturaPavimento;
    }

    public String getFechaDocumentoMunicipalidad() {
        return fechaDocumentoMunicipalidad;
    }

    public void setFechaDocumentoMunicipalidad(String fechaDocumentoMunicipalidad) {
        this.fechaDocumentoMunicipalidad = fechaDocumentoMunicipalidad;
    }

    public String getNumCarta() {
        return numCarta;
    }

    public void setNumCarta(String numCarta) {
        this.numCarta = numCarta;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
    
}
