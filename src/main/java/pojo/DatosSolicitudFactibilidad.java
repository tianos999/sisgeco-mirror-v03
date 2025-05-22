/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author Pk
 */
public class DatosSolicitudFactibilidad implements Serializable{
    //pojo atributos que no tienes datoscomplementarios  se necesitan  para guardar "public"."tb_solicitud_servicio_factibilidad" 
    private Long numInscripcion;
    //NUEVOS CAMPOS PARA TITULAR
    private String idTipoDocumentoTitularT;
    private String idTitular;    
    private String nombreTitular;
    private String apellidoPaternoTitular;
    private String apellidoMaternoTitular;        
    
    private String nombreCompletoTitular;    
    private String digitoVerificador;        
    private Integer idCorrCategoria;        
    //DATOS SOLICITUD FACTIBILIDAD
    private String idTipoServicioT;
    private String idCoaguaDiametroT;
    private String idCodesaDiametroT;    
    private BigDecimal costo;    
    private String idTipoSolicitudFactibilidadT; // 1:NUEVA CONEXION 2: CON SUMINISTRO
    private String numRuc;
    private String razSoc;
    
    private String idTipUnidadUso;
    private Integer numUnidadUso;
    private Boolean flagTemporal;
    private Integer temporalNumMeses;
    private String direccionSolicitante;
    
    private int numDocumentosAdjuntos;
    private String Observacion;   
    private List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos;        
    private boolean flagAceptaNotificadoEmail;

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }   

    public String getIdTipoDocumentoTitularT() {
        return idTipoDocumentoTitularT;
    }

    public void setIdTipoDocumentoTitularT(String idTipoDocumentoTitularT) {
        this.idTipoDocumentoTitularT = idTipoDocumentoTitularT;
    }

    public String getIdTitular() {
        return idTitular;
    }

    public void setIdTitular(String idTitular) {
        this.idTitular = idTitular;
    }

    public String getNombreTitular() {
        return nombreTitular;
    }

    public void setNombreTitular(String nombreTitular) {
        this.nombreTitular = nombreTitular;
    }

    public String getApellidoPaternoTitular() {
        return apellidoPaternoTitular;
    }

    public void setApellidoPaternoTitular(String apellidoPaternoTitular) {
        this.apellidoPaternoTitular = apellidoPaternoTitular;
    }

    public String getApellidoMaternoTitular() {
        return apellidoMaternoTitular;
    }

    public void setApellidoMaternoTitular(String apellidoMaternoTitular) {
        this.apellidoMaternoTitular = apellidoMaternoTitular;
    }
    
    public String getNombreCompletoTitular() {
        return nombreCompletoTitular;
    }

    public void setNombreCompletoTitular(String nombreCompletoTitular) {
        this.nombreCompletoTitular = nombreCompletoTitular;
    }

    public String getDigitoVerificador() {
        return digitoVerificador;
    }

    public void setDigitoVerificador(String digitoVerificador) {
        this.digitoVerificador = digitoVerificador;
    }

    public Integer getIdCorrCategoria() {
        return idCorrCategoria;
    }

    public void setIdCorrCategoria(Integer idCorrCategoria) {
        this.idCorrCategoria = idCorrCategoria;
    }
  
    public String getIdTipoServicioT() {
        return idTipoServicioT;
    }

    public void setIdTipoServicioT(String idTipoServicioT) {
        this.idTipoServicioT = idTipoServicioT;
    }

    public String getIdCoaguaDiametroT() {
        return idCoaguaDiametroT;
    }

    public void setIdCoaguaDiametroT(String idCoaguaDiametroT) {
        this.idCoaguaDiametroT = idCoaguaDiametroT;
    }

    public String getIdCodesaDiametroT() {
        return idCodesaDiametroT;
    }

    public void setIdCodesaDiametroT(String idCodesaDiametroT) {
        this.idCodesaDiametroT = idCodesaDiametroT;
    }

    public BigDecimal getCosto() {
        return costo;
    }

    public void setCosto(BigDecimal costo) {
        this.costo = costo;
    }

    public String getIdTipoSolicitudFactibilidadT() {
        return idTipoSolicitudFactibilidadT;
    }

    public void setIdTipoSolicitudFactibilidadT(String idTipoSolicitudFactibilidadT) {
        this.idTipoSolicitudFactibilidadT = idTipoSolicitudFactibilidadT;
    }

    public String getNumRuc() {
        return numRuc;
    }

    public void setNumRuc(String numRuc) {
        this.numRuc = numRuc;
    }

    public String getRazSoc() {
        return razSoc;
    }

    public void setRazSoc(String razSoc) {
        this.razSoc = razSoc;
    }
    
    public int getNumDocumentosAdjuntos() {
        return numDocumentosAdjuntos;
    }

    public void setNumDocumentosAdjuntos(int numDocumentosAdjuntos) {
        this.numDocumentosAdjuntos = numDocumentosAdjuntos;
    }
    
    public String getObservacion() {
        return Observacion;
    }

    public void setObservacion(String Observacion) {
        this.Observacion = Observacion;
    }
    
    public List<DatosDocumentosAdjuntos> getListaDocumentosAdjuntos() {
        return listaDocumentosAdjuntos;
    }

    public void setListaDocumentosAdjuntos(List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos) {
        this.listaDocumentosAdjuntos = listaDocumentosAdjuntos;
    }
    
    public boolean getFlagAceptaNotificadoEmail() {
        return flagAceptaNotificadoEmail;
    }

    public void setFlagAceptaNotificadoEmail(boolean flagAceptaNotificadoEmail) {
        this.flagAceptaNotificadoEmail = flagAceptaNotificadoEmail;
    }    

    public String getIdTipUnidadUso() {
        return idTipUnidadUso;
    }

    public void setIdTipUnidadUso(String idTipUnidadUso) {
        this.idTipUnidadUso = idTipUnidadUso;
    }

    public Integer getNumUnidadUso() {
        return numUnidadUso;
    }

    public void setNumUnidadUso(Integer numUnidadUso) {
        this.numUnidadUso = numUnidadUso;
    }

    public Boolean getFlagTemporal() {
        return flagTemporal;
    }

    public void setFlagTemporal(Boolean flagTemporal) {
        this.flagTemporal = flagTemporal;
    }

    public Integer getTemporalNumMeses() {
        return temporalNumMeses;
    }

    public void setTemporalNumMeses(Integer temporalNumMeses) {
        this.temporalNumMeses = temporalNumMeses;
    }

    public String getDireccionSolicitante() {
        return direccionSolicitante;
    }

    public void setDireccionSolicitante(String direccionSolicitante) {
        this.direccionSolicitante = direccionSolicitante;
    }
    
    
}
