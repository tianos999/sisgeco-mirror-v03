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
public class DatosSolicitudImpugnacion implements Serializable{
    //pojo atributos que no tienes datoscomplementarios  se necesitan  para guardar "public"."tb_solicitud_servicio_impugnacion" 
    private long numInscripcion;
    //NUEVOS CAMPOS PARA TITULAR
    private String idTipoDocumentoTitularT;
    private String idTitular;    
    private String nombreTitular;
    private String apellidoPaternoTitular;
    private String apellidoMaternoTitular;        
    //
    private String nombreCompletoTitular;        
    private String digitoVerificador;        
    private int idCorrCategoria;
    
    private String idTipoFiliacionT;
    private String filiciacionOtro;          
    // DATOS PARA RECLAMO
    //tb_reclamo    
    private Long idCorrReclamo;
    private Long idCorrRecursoReconsideracion;
    
    private String idTipoDocumentoNegociacionUltima;
    private Long idCorrNegociacionUltima;
    private Long idCorrReclamoResolucionUltima;
//    private Date fechaResolucionUltima;
    private String fechaResolucionUltima;
    private String mensajeResolucionUltima;
    
    private Long idCorrTipoReclamoProblema;
    private String DesTipoReclamoProblema;    
    private String fundamentoImpugnacion;
    private Boolean flagSolicitaInspeccion;
    private Boolean flagUsuarioSolicitaContrastacion;    
    // tb_reclamo_solicitante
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
    // tb_reclamo_medidor_pc
    private String idMedidor;
    // ===    
    private int numRecibos;
    private BigDecimal montoTotalRecibos;    
    private int numDocumentosAdjuntos;
    private String Observacion;   
    private List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos;    
    private List<Long> listaRecibos;
    private String periodos;
    private boolean flagAceptaNotificadoEmail;

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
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

    public int getIdCorrCategoria() {
        return idCorrCategoria;
    }

    public void setIdCorrCategoria(int idCorrCategoria) {
        this.idCorrCategoria = idCorrCategoria;
    }

    public String getIdTipoFiliacionT() {
        return idTipoFiliacionT;
    }

    public void setIdTipoFiliacionT(String idTipoFiliacionT) {
        this.idTipoFiliacionT = idTipoFiliacionT;
    }

    public String getFiliciacionOtro() {
        return filiciacionOtro;
    }

    public void setFiliciacionOtro(String filiciacionOtro) {
        this.filiciacionOtro = filiciacionOtro;
    }

    public Long getIdCorrReclamo() {
        return idCorrReclamo;
    }

    public void setIdCorrReclamo(Long idCorrReclamo) {
        this.idCorrReclamo = idCorrReclamo;
    }

    public Long getIdCorrRecursoReconsideracion() {
        return idCorrRecursoReconsideracion;
    }

    public void setIdCorrRecursoReconsideracion(Long idCorrRecursoReconsideracion) {
        this.idCorrRecursoReconsideracion = idCorrRecursoReconsideracion;
    }

    public String getIdTipoDocumentoNegociacionUltima() {
        return idTipoDocumentoNegociacionUltima;
    }

    public void setIdTipoDocumentoNegociacionUltima(String idTipoDocumentoNegociacionUltima) {
        this.idTipoDocumentoNegociacionUltima = idTipoDocumentoNegociacionUltima;
    }

    public Long getIdCorrNegociacionUltima() {
        return idCorrNegociacionUltima;
    }

    public void setIdCorrNegociacionUltima(Long idCorrNegociacionUltima) {
        this.idCorrNegociacionUltima = idCorrNegociacionUltima;
    }

    public Long getIdCorrReclamoResolucionUltima() {
        return idCorrReclamoResolucionUltima;
    }

    public void setIdCorrReclamoResolucionUltima(Long idCorrReclamoResolucionUltima) {
        this.idCorrReclamoResolucionUltima = idCorrReclamoResolucionUltima;
    }

//    public Date getFechaResolucionUltima() {
//        return fechaResolucionUltima;
//    }
//
//    public void setFechaResolucionUltima(Date fechaResolucionUltima) {
//        this.fechaResolucionUltima = fechaResolucionUltima;
//    }

    public String getFechaResolucionUltima() {
        return fechaResolucionUltima;
    }

    public void setFechaResolucionUltima(String fechaResolucionUltima) {
        this.fechaResolucionUltima = fechaResolucionUltima;
    }           

    public String getMensajeResolucionUltima() {
        return mensajeResolucionUltima;
    }

    public void setMensajeResolucionUltima(String mensajeResolucionUltima) {
        this.mensajeResolucionUltima = mensajeResolucionUltima;
    }
    
    public Long getIdCorrTipoReclamoProblema() {
        return idCorrTipoReclamoProblema;
    }

    public void setIdCorrTipoReclamoProblema(Long idCorrTipoReclamoProblema) {
        this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;
    }

    public String getDesTipoReclamoProblema() {
        return DesTipoReclamoProblema;
    }

    public void setDesTipoReclamoProblema(String DesTipoReclamoProblema) {
        this.DesTipoReclamoProblema = DesTipoReclamoProblema;
    }

    public String getFundamentoImpugnacion() {
        return fundamentoImpugnacion;
    }

    public void setFundamentoImpugnacion(String fundamentoImpugnacion) {
        this.fundamentoImpugnacion = fundamentoImpugnacion;
    }
    
    public Boolean getFlagSolicitaInspeccion() {
        return flagSolicitaInspeccion;
    }

    public void setFlagSolicitaInspeccion(Boolean flagSolicitaInspeccion) {
        this.flagSolicitaInspeccion = flagSolicitaInspeccion;
    }

    public Boolean getFlagUsuarioSolicitaContrastacion() {
        return flagUsuarioSolicitaContrastacion;
    }

    public void setFlagUsuarioSolicitaContrastacion(Boolean flagUsuarioSolicitaContrastacion) {
        this.flagUsuarioSolicitaContrastacion = flagUsuarioSolicitaContrastacion;
    }
   
    public Integer getProvincia() {
        return provincia;
    }

    public void setProvincia(Integer provincia) {
        this.provincia = provincia;
    }

    public Integer getDistrito() {
        return distrito;
    }

    public void setDistrito(Integer distrito) {
        this.distrito = distrito;
    }

    public String getVia() {
        return via;
    }

    public void setVia(String via) {
        this.via = via;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public String getManzana() {
        return manzana;
    }

    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Integer getProvinciaProcesal() {
        return provinciaProcesal;
    }

    public void setProvinciaProcesal(Integer provinciaProcesal) {
        this.provinciaProcesal = provinciaProcesal;
    }

    public Integer getDistritoProcesal() {
        return distritoProcesal;
    }

    public void setDistritoProcesal(Integer distritoProcesal) {
        this.distritoProcesal = distritoProcesal;
    }

    public String getVia_procesal() {
        return via_procesal;
    }

    public void setVia_procesal(String via_procesal) {
        this.via_procesal = via_procesal;
    }

    public String getZona_procesal() {
        return zona_procesal;
    }

    public void setZona_procesal(String zona_procesal) {
        this.zona_procesal = zona_procesal;
    }

    public String getManzana_procesal() {
        return manzana_procesal;
    }

    public void setManzana_procesal(String manzana_procesal) {
        this.manzana_procesal = manzana_procesal;
    }

    public String getLote_procesal() {
        return lote_procesal;
    }

    public void setLote_procesal(String lote_procesal) {
        this.lote_procesal = lote_procesal;
    }

    public String getNumero_procesal() {
        return numero_procesal;
    }

    public void setNumero_procesal(String numero_procesal) {
        this.numero_procesal = numero_procesal;
    }

    public String getDireccion_procesal() {
        return direccion_procesal;
    }

    public void setDireccion_procesal(String direccion_procesal) {
        this.direccion_procesal = direccion_procesal;
    }

    public String getTelefonoCelularProcesal() {
        return telefonoCelularProcesal;
    }

    public void setTelefonoCelularProcesal(String telefonoCelularProcesal) {
        this.telefonoCelularProcesal = telefonoCelularProcesal;
    }

    public String getCorreoElectronicoProcesal() {
        return correoElectronicoProcesal;
    }

    public void setCorreoElectronicoProcesal(String correoElectronicoProcesal) {
        this.correoElectronicoProcesal = correoElectronicoProcesal;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public int getNumRecibos() {
        return numRecibos;
    }

    public void setNumRecibos(int numRecibos) {
        this.numRecibos = numRecibos;
    }

    public BigDecimal getMontoTotalRecibos() {
        return montoTotalRecibos;
    }

    public void setMontoTotalRecibos(BigDecimal montoTotalRecibos) {
        this.montoTotalRecibos = montoTotalRecibos;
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

    public List<Long> getListaRecibos() {
        return listaRecibos;
    }

    public void setListaRecibos(List<Long> listaRecibos) {
        this.listaRecibos = listaRecibos;
    }

    public String getPeriodos() {
        return periodos;
    }

    public void setPeriodos(String periodos) {
        this.periodos = periodos;
    }

    public boolean getFlagAceptaNotificadoEmail() {
        return flagAceptaNotificadoEmail;
    }

    public void setFlagAceptaNotificadoEmail(boolean flagAceptaNotificadoEmail) {
        this.flagAceptaNotificadoEmail = flagAceptaNotificadoEmail;
    }    
}
