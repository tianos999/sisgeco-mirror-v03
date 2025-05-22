/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.math.BigInteger;
import java.util.List;
import to.TO_Negociacion;
import to.TO_ObjetoTipo;
import to.TO_ReciboFacturacion;

/**
 *
 * @author jacosta
 */
public class ReclamoParaNegociacion {

    private Long numReclamo;
    private Long numInscripcion;
    private String idEstadoReclamo;
    private String descEstadoReclamo;
    private String idTipoDocumentoT;
    private String idCliente;
    private String apPaterno;
    private String apMaterno;
    private String nombres;
    private String razonSocial;
    private Long idTipoReclamoProblema;
    private String descTipoReclamoProblema;
    private String fechaNegociacion;
    private String fechaReclamo;
    private String horaReclamo;
    private String fundamentoReclamo;
    private String horaIniNegociacion;
    private List<TO_ObjetoTipo> listaCategorias;
    private List<TO_ReciboFacturacion> listaReciboDeReclamo;
    private String direccionSuministro;
    private String direccionProcesal;
    private String entidadPrestadora;
    private String solicitante;//solicitante: paterno+materno+nombres    
    private BigInteger numeroNotificacionAudiencia;    
    private ResolucionParaNegociacion resolucionParaNegociacion;
    private ResolucionParaNegociacion resolucionParaNegociacionAnterior;
    private TO_Negociacion toNegociacion;
    private Long idCorrNegociacion;
    private Boolean flagEdicionResolucion;    
    private Boolean flagEdicionActa;    
    private Boolean flagEdicionRecibo;
    private Boolean flagTieneResolucionAnterior;
    
    public ReclamoParaNegociacion() {
    }

    public String getApMaterno() {
        return apMaterno;
    }

    public void setApMaterno(String apMaterno) {
        this.apMaterno = apMaterno;
    }

    public String getApPaterno() {
        return apPaterno;
    }

    public void setApPaterno(String apPaterno) {
        this.apPaterno = apPaterno;
    }

    public String getDescEstadoReclamo() {
        return descEstadoReclamo;
    }

    public void setDescEstadoReclamo(String descEstadoReclamo) {
        this.descEstadoReclamo = descEstadoReclamo;
    }

    public String getDescTipoReclamoProblema() {
        return descTipoReclamoProblema;
    }

    public void setDescTipoReclamoProblema(String descTipoReclamoProblema) {
        this.descTipoReclamoProblema = descTipoReclamoProblema;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getIdEstadoReclamo() {
        return idEstadoReclamo;
    }

    public void setIdEstadoReclamo(String idEstadoReclamo) {
        this.idEstadoReclamo = idEstadoReclamo;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public Long getIdTipoReclamoProblema() {
        return idTipoReclamoProblema;
    }

    public void setIdTipoReclamoProblema(Long idTipoReclamoProblema) {
        this.idTipoReclamoProblema = idTipoReclamoProblema;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Long getNumReclamo() {
        return numReclamo;
    }

    public void setNumReclamo(Long numReclamo) {
        this.numReclamo = numReclamo;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getFechaNegociacion() {
        return fechaNegociacion;
    }

    public void setFechaNegociacion(String fechaNegociacion) {
        this.fechaNegociacion = fechaNegociacion;
    }

    public String getFechaReclamo() {
        return fechaReclamo;
    }

    public void setFechaReclamo(String fechaReclamo) {
        this.fechaReclamo = fechaReclamo;
    }

    public String getFundamentoReclamo() {
        return fundamentoReclamo;
    }

    public void setFundamentoReclamo(String fundamentoReclamo) {
        this.fundamentoReclamo = fundamentoReclamo;
    }

    public String getHoraReclamo() {
        return horaReclamo;
    }

    public void setHoraReclamo(String horaReclamo) {
        this.horaReclamo = horaReclamo;
    }

    public String getHoraIniNegociacion() {
        return horaIniNegociacion;
    }

    public void setHoraIniNegociacion(String horaIniNegociacion) {
        this.horaIniNegociacion = horaIniNegociacion;
    }

    public BigInteger getNumeroNotificacionAudiencia() {
        return numeroNotificacionAudiencia;
    }

    public void setNumeroNotificacionAudiencia(BigInteger numeroNotificacionAudiencia) {
        this.numeroNotificacionAudiencia = numeroNotificacionAudiencia;
    }
    
    public List<TO_ObjetoTipo> getListaCategorias() {
        return listaCategorias;
    }

    public void setListaCategorias(List<TO_ObjetoTipo> listaCategorias) {
        this.listaCategorias = listaCategorias;
    }

    public List<TO_ReciboFacturacion> getListaReciboDeReclamo() {
        return listaReciboDeReclamo;
    }

    public void setListaReciboDeReclamo(List<TO_ReciboFacturacion> listaReciboDeReclamo) {
        this.listaReciboDeReclamo = listaReciboDeReclamo;
    }

    public String getDireccionProcesal() {
        return direccionProcesal;
    }

    public void setDireccionProcesal(String direccionProcesal) {
        this.direccionProcesal = direccionProcesal;
    }

    public String getDireccionSuministro() {
        return direccionSuministro;
    }

    public void setDireccionSuministro(String direccionSuministro) {
        this.direccionSuministro = direccionSuministro;
    }

    public String getEntidadPrestadora() {
        return entidadPrestadora;
    }

    public void setEntidadPrestadora(String entidadPrestadora) {
        this.entidadPrestadora = entidadPrestadora;
    }

    public ResolucionParaNegociacion getResolucionParaNegociacion() {
        return resolucionParaNegociacion;
    }

    public void setResolucionParaNegociacion(ResolucionParaNegociacion resolucionParaNegociacion) {
        this.resolucionParaNegociacion = resolucionParaNegociacion;
    }

    public ResolucionParaNegociacion getResolucionParaNegociacionAnterior() {
        return resolucionParaNegociacionAnterior;
    }

    public void setResolucionParaNegociacionAnterior(ResolucionParaNegociacion resolucionParaNegociacionAnterior) {
        this.resolucionParaNegociacionAnterior = resolucionParaNegociacionAnterior;
    }
    
    public String getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(String solicitante) {
        this.solicitante = solicitante;
    }

    public TO_Negociacion getToNegociacion() {
        return toNegociacion;
    }

    public void setToNegociacion(TO_Negociacion toNegociacion) {
        this.toNegociacion = toNegociacion;
    }
    
    public Long getIdCorrNegociacion() {
        return idCorrNegociacion;
    }

    public void setIdCorrNegociacion(Long idCorrNegociacion) {
        this.idCorrNegociacion = idCorrNegociacion;
    }
    
    public Boolean getFlagEdicionResolucion() {
        return flagEdicionResolucion;
    }

    public void setFlagEdicionResolucion(Boolean flagEdicionResolucion) {
        this.flagEdicionResolucion = flagEdicionResolucion;
    }

    public Boolean getFlagEdicionActa() {
        return flagEdicionActa;
    }

    public void setFlagEdicionActa(Boolean flagEdicionActa) {
        this.flagEdicionActa = flagEdicionActa;
    }

    public Boolean getFlagEdicionRecibo() {
        return flagEdicionRecibo;
    }

    public void setFlagEdicionRecibo(Boolean flagEdicionRecibo) {
        this.flagEdicionRecibo = flagEdicionRecibo;
    }

    public Boolean getFlagTieneResolucionAnterior() {
        return flagTieneResolucionAnterior;
    }

    public void setFlagTieneResolucionAnterior(Boolean flagTieneResolucionAnterior) {
        this.flagTieneResolucionAnterior = flagTieneResolucionAnterior;
    }
    
}
