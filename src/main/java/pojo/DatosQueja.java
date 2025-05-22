/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Pk
 */
public class DatosQueja implements Serializable{
    //pojo atributos que no tienes datoscomplementarios  se necesitan  para guardar "public"."tb_solicitud_servicio_impugnacion" . IDEM CLASE SISGECO / WS
    private Integer idProvincia;
    private Integer idDistrito;
    private Long numInscripcion;
    private Long idCorrProblemaReclamo;
    private String fundamentoProblemaReclamo;
    private String fundamento;
    private String idTipoDocumentoQuejaT;
    private Integer idCorrTipoReclamoProblema;
    private String idEstadoProblemaReclamo;
//    //DATOS SOLICITANTE
//    private String idTipoDocumentoSolicitanteT;
//    private String idSolicitante;
//    private String digitoVerificadorSolicitante;
//    private String nombreSolicitante;
//    private String apellidoPaternoSolicitante;
//    private String apellidoMaternoSolicitante;           
//    private String nombreCompletoSolicitante;            
//    private String telefonoCelularSolicitante;    
//    private String emailSolicitante;    
//    private int numDocumentosAdjuntos;    
//    private Integer idTipoPlataformaT;    
//    private boolean flagAceptaNotificadoEmail;
    /*
    private Integer provincia;
    private Integer distrito;
    private String via;
    private String zona;
    private String manzana;
    private String lote;
    private String numero;
    private Integer provinciaProcesal;
    private Integer distritoProcesal;
    private String via_procesal;
    private String zona_procesal;
    private String manzana_procesal;
    private String lote_procesal;
    private String numero_procesal;
    private String direccion_procesal;
    private String telefonoCelularProcesal;
    private String correoElectronicoProcesal;    
    */
    // ===
    DatosQuejaSolicitante datosQuejaSolicitante;
    private int numDocumentosAdjuntos;    
    private Integer idTipoPlataformaT;    
    private boolean flagAceptaNotificadoEmail;
    private List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos;    

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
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

    public String getIdTipoDocumentoQuejaT() {
        return idTipoDocumentoQuejaT;
    }

    public void setIdTipoDocumentoQuejaT(String idTipoDocumentoQuejaT) {
        this.idTipoDocumentoQuejaT = idTipoDocumentoQuejaT;
    }

    public Long getIdCorrProblemaReclamo() {
        return idCorrProblemaReclamo;
    }

    public void setIdCorrProblemaReclamo(Long idCorrProblemaReclamo) {
        this.idCorrProblemaReclamo = idCorrProblemaReclamo;
    }

    public Integer getIdCorrTipoReclamoProblema() {
        return idCorrTipoReclamoProblema;
    }

    public void setIdCorrTipoReclamoProblema(Integer idCorrTipoReclamoProblema) {
        this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;
    }
    
    public String getIdEstadoProblemaReclamo() {
        return idEstadoProblemaReclamo;
    }

    public void setIdEstadoProblemaReclamo(String idEstadoProblemaReclamo) {
        this.idEstadoProblemaReclamo = idEstadoProblemaReclamo;
    }

//    public String getIdTipoDocumentoSolicitanteT() {
//        return idTipoDocumentoSolicitanteT;
//    }
//
//    public void setIdTipoDocumentoSolicitanteT(String idTipoDocumentoSolicitanteT) {
//        this.idTipoDocumentoSolicitanteT = idTipoDocumentoSolicitanteT;
//    }
//
//    public String getIdSolicitante() {
//        return idSolicitante;
//    }
//
//    public void setIdSolicitante(String idSolicitante) {
//        this.idSolicitante = idSolicitante;
//    }
//
//    public String getDigitoVerificadorSolicitante() {
//        return digitoVerificadorSolicitante;
//    }
//
//    public void setDigitoVerificadorSolicitante(String digitoVerificadorSolicitante) {
//        this.digitoVerificadorSolicitante = digitoVerificadorSolicitante;
//    }
//    
//    public String getNombreSolicitante() {
//        return nombreSolicitante;
//    }
//
//    public void setNombreSolicitante(String nombreSolicitante) {
//        this.nombreSolicitante = nombreSolicitante;
//    }
//
//    public String getApellidoPaternoSolicitante() {
//        return apellidoPaternoSolicitante;
//    }
//
//    public void setApellidoPaternoSolicitante(String apellidoPaternoSolicitante) {
//        this.apellidoPaternoSolicitante = apellidoPaternoSolicitante;
//    }
//
//    public String getApellidoMaternoSolicitante() {
//        return apellidoMaternoSolicitante;
//    }
//
//    public void setApellidoMaternoSolicitante(String apellidoMaternoSolicitante) {
//        this.apellidoMaternoSolicitante = apellidoMaternoSolicitante;
//    }
//
//    public String getNombreCompletoSolicitante() {
//        return nombreCompletoSolicitante;
//    }
//
//    public void setNombreCompletoSolicitante(String nombreCompletoSolicitante) {
//        this.nombreCompletoSolicitante = nombreCompletoSolicitante;
//    }
//    
//    public String getEmailSolicitante() {
//        return emailSolicitante;
//    }
//
//    public void setEmailSolicitante(String emailSolicitante) {
//        this.emailSolicitante = emailSolicitante;
//    }
//
//    public String getTelefonoCelularSolicitante() {
//        return telefonoCelularSolicitante;
//    }
//
//    public void setTelefonoCelularSolicitante(String telefonoCelularSolicitante) {
//        this.telefonoCelularSolicitante = telefonoCelularSolicitante;
//    }

    public DatosQuejaSolicitante getDatosQuejaSolicitante() {
        return datosQuejaSolicitante;
    }

    public void setDatosQuejaSolicitante(DatosQuejaSolicitante datosQuejaSolicitante) {
        this.datosQuejaSolicitante = datosQuejaSolicitante;
    }
    
    public int getNumDocumentosAdjuntos() {
        return numDocumentosAdjuntos;
    }

    public void setNumDocumentosAdjuntos(int numDocumentosAdjuntos) {
        this.numDocumentosAdjuntos = numDocumentosAdjuntos;
    }

    public Integer getIdTipoPlataformaT() {
        return idTipoPlataformaT;
    }

    public void setIdTipoPlataformaT(Integer idTipoPlataformaT) {
        this.idTipoPlataformaT = idTipoPlataformaT;
    }
    
    public List<DatosDocumentosAdjuntos> getListaDocumentosAdjuntos() {
        return listaDocumentosAdjuntos;
    }

    public void setListaDocumentosAdjuntos(List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos) {
        this.listaDocumentosAdjuntos = listaDocumentosAdjuntos;
    }

    public boolean isFlagAceptaNotificadoEmail() {
        return flagAceptaNotificadoEmail;
    }

    public void setFlagAceptaNotificadoEmail(boolean flagAceptaNotificadoEmail) {
        this.flagAceptaNotificadoEmail = flagAceptaNotificadoEmail;
    }
}