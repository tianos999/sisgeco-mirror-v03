/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author jacosta
 */
public class PojoQueja implements Serializable {

    private Integer idProvinciaQueja;
    private Integer idDistritoQueja;
    private Long numInscripcion;
    private Long idCorrProblemaReclamo;
    private String idEstadoProblemaReclamo;
    private String idCorrTipoReclamoProblema;
    private String fundamentoProblemaReclamo; 
    private String fundamento;
    private Date fecha;
    private String idTipoDocumentoQuejaT;
    private Integer numSeguimientoUlt;
    private Date fechaSeguimientoUlt;
    private String idEstadoQuejaT;
    private Integer idTipoPlataformaT;    
    private int numDocumentosAdjuntos;   
    private Boolean flagAceptaNotificadoEmail;
     
    public PojoQueja() {
    }

    public Integer getIdProvinciaQueja() {
        return idProvinciaQueja;
    }

    public void setIdProvinciaQueja(Integer idProvinciaQueja) {
        this.idProvinciaQueja = idProvinciaQueja;
    }

    public Integer getIdDistritoQueja() {
        return idDistritoQueja;
    }

    public void setIdDistritoQueja(Integer idDistritoQueja) {
        this.idDistritoQueja = idDistritoQueja;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Long getIdCorrProblemaReclamo() {
        return idCorrProblemaReclamo;
    }

    public void setIdCorrProblemaReclamo(Long idCorrProblemaReclamo) {
        this.idCorrProblemaReclamo = idCorrProblemaReclamo;
    }

    public String getIdCorrTipoReclamoProblema() {
        return idCorrTipoReclamoProblema;
    }

    public void setIdCorrTipoReclamoProblema(String idCorrTipoReclamoProblema) {
        this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;
    }
    
    public String getFundamentoProblemaReclamo() {
        return fundamentoProblemaReclamo;
    }

    public void setFundamentoProblemaReclamo(String fundamentoProblemaReclamo) {
        this.fundamentoProblemaReclamo = fundamentoProblemaReclamo;
    }
        
    public String getFundamento() {
        return fundamento;
    }

    public void setFundamento(String fundamento) {
        this.fundamento = fundamento;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getIdTipoDocumentoQuejaT() {
        return idTipoDocumentoQuejaT;
    }

    public void setIdTipoDocumentoQuejaT(String idTipoDocumentoQuejaT) {
        this.idTipoDocumentoQuejaT = idTipoDocumentoQuejaT;
    }
    
    public Integer getNumSeguimientoUlt() {
        return numSeguimientoUlt;
    }

    public void setNumSeguimientoUlt(Integer numSeguimientoUlt) {
        this.numSeguimientoUlt = numSeguimientoUlt;
    }

    public Date getFechaSeguimientoUlt() {
        return fechaSeguimientoUlt;
    }

    public void setFechaSeguimientoUlt(Date fechaSeguimientoUlt) {
        this.fechaSeguimientoUlt = fechaSeguimientoUlt;
    }

    public String getIdEstadoQuejaT() {
        return idEstadoQuejaT;
    }

    public void setIdEstadoQuejaT(String idEstadoQuejaT) {
        this.idEstadoQuejaT = idEstadoQuejaT;
    }

    public String getIdEstadoProblemaReclamo() {
        return idEstadoProblemaReclamo;
    }

    public void setIdEstadoProblemaReclamo(String idEstadoProblemaReclamo) {
        this.idEstadoProblemaReclamo = idEstadoProblemaReclamo;
    }

    public Integer getIdTipoPlataformaT() {
        return idTipoPlataformaT;
    }

    public void setIdTipoPlataformaT(Integer idTipoPlataformaT) {
        this.idTipoPlataformaT = idTipoPlataformaT;
    }    

    public int getNumDocumentosAdjuntos() {
        return numDocumentosAdjuntos;
    }

    public void setNumDocumentosAdjuntos(int numDocumentosAdjuntos) {
        this.numDocumentosAdjuntos = numDocumentosAdjuntos;
    }

    public Boolean getFlagAceptaNotificadoEmail() {
        return flagAceptaNotificadoEmail;
    }

    public void setFlagAceptaNotificadoEmail(Boolean flagAceptaNotificadoEmail) {
        this.flagAceptaNotificadoEmail = flagAceptaNotificadoEmail;
    }
    
}
