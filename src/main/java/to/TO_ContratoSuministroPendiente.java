/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author jacosta
 */
public class TO_ContratoSuministroPendiente implements Serializable{
     private Integer idCorrNumContratoPendiente;
     private Date fechaInicio;    
     private Date fechaFin;    
    private Long numSolicitud;    
    private String idTipoServicioT;    
    private String idDiametroConexionT;   
    private String idTipoDuracionContratoT;    
    private Integer numMeses;    
    private Boolean flagPtoAgua;    
    private Integer cantUnidadUso;    
    private String unidadesUso;    
    private String idFormaPagoT;    
    private BigDecimal monto;    
    private BigDecimal plazo;    
    private BigDecimal cuotaMensual;    
    private Integer numCuotas;    
    private BigDecimal interes;    
    private BigDecimal fondoGarantia;    
    private BigDecimal penalidad;    
    private Integer idCategoria;    
    private String idDiametroDesagueT;   
    private Long numInscripcion;
    private BigDecimal cuotaInicial;
    private String nombreSolicitante;
    private String numDocumentoSolicitante;
    ;

    public Integer getCantUnidadUso() {
        return cantUnidadUso;
    }

    public void setCantUnidadUso(Integer cantUnidadUso) {
        this.cantUnidadUso = cantUnidadUso;
    }

    public BigDecimal getCuotaInicial() {
        return cuotaInicial;
    }

    public void setCuotaInicial(BigDecimal cuotaInicial) {
        this.cuotaInicial = cuotaInicial;
    }

    public BigDecimal getCuotaMensual() {
        return cuotaMensual;
    }

    public void setCuotaMensual(BigDecimal cuotaMensual) {
        this.cuotaMensual = cuotaMensual;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Boolean getFlagPtoAgua() {
        return flagPtoAgua;
    }

    public void setFlagPtoAgua(Boolean flagPtoAgua) {
        this.flagPtoAgua = flagPtoAgua;
    }

    public BigDecimal getFondoGarantia() {
        return fondoGarantia;
    }

    public void setFondoGarantia(BigDecimal fondoGarantia) {
        this.fondoGarantia = fondoGarantia;
    }

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    public Integer getIdCorrNumContratoPendiente() {
        return idCorrNumContratoPendiente;
    }

    public void setIdCorrNumContratoPendiente(Integer idCorrNumContratoPendiente) {
        this.idCorrNumContratoPendiente = idCorrNumContratoPendiente;
    }

    public String getIdDiametroConexionT() {
        return idDiametroConexionT;
    }

    public void setIdDiametroConexionT(String idDiametroConexionT) {
        this.idDiametroConexionT = idDiametroConexionT;
    }

    public String getIdDiametroDesagueT() {
        return idDiametroDesagueT;
    }

    public void setIdDiametroDesagueT(String idDiametroDesagueT) {
        this.idDiametroDesagueT = idDiametroDesagueT;
    }

    public String getIdFormaPagoT() {
        return idFormaPagoT;
    }

    public void setIdFormaPagoT(String idFormaPagoT) {
        this.idFormaPagoT = idFormaPagoT;
    }

    public String getIdTipoDuracionContratoT() {
        return idTipoDuracionContratoT;
    }

    public void setIdTipoDuracionContratoT(String idTipoDuracionContratoT) {
        this.idTipoDuracionContratoT = idTipoDuracionContratoT;
    }

    public String getIdTipoServicioT() {
        return idTipoServicioT;
    }

    public void setIdTipoServicioT(String idTipoServicioT) {
        this.idTipoServicioT = idTipoServicioT;
    }

    public BigDecimal getInteres() {
        return interes;
    }

    public void setInteres(BigDecimal interes) {
        this.interes = interes;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public Integer getNumCuotas() {
        return numCuotas;
    }

    public void setNumCuotas(Integer numCuotas) {
        this.numCuotas = numCuotas;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Integer getNumMeses() {
        return numMeses;
    }

    public void setNumMeses(Integer numMeses) {
        this.numMeses = numMeses;
    }

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public BigDecimal getPenalidad() {
        return penalidad;
    }

    public void setPenalidad(BigDecimal penalidad) {
        this.penalidad = penalidad;
    }

    public BigDecimal getPlazo() {
        return plazo;
    }

    public void setPlazo(BigDecimal plazo) {
        this.plazo = plazo;
    }

    public String getUnidadesUso() {
        return unidadesUso;
    }

    public void setUnidadesUso(String unidadesUso) {
        this.unidadesUso = unidadesUso;
    }

    public String getNombreSolicitante() {
        return nombreSolicitante;
    }

    public void setNombreSolicitante(String nombreSolicitante) {
        this.nombreSolicitante = nombreSolicitante;
    }

    public String getNumDocumentoSolicitante() {
        return numDocumentoSolicitante;
    }

    public void setNumDocumentoSolicitante(String numDocumentoSolicitante) {
        this.numDocumentoSolicitante = numDocumentoSolicitante;
    }
 
}
