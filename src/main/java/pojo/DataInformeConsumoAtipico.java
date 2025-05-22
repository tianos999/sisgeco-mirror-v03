/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;

/**
 *
 * @author LuisGabriel
 */
public class DataInformeConsumoAtipico implements Serializable {

    private BigInteger idCorrIdentificacionConsumoAtipico;
    private String idTipoInformeAtipicoT;
    private String idAreaResponsableT;
    private BigInteger numInscripcion;/*SPBDCA001*/
    private Integer idPeriodoMes;/*SPBDCA001*/
    private String descPeriodoMes;/*SPBDCA001*/
    private Integer idPeriodoAnio;/*SPBDCA001*/
    private BigInteger idCorrIdentificacion;
    private Integer unidadesDomestica1;/*SPBDCA001*/
    private Integer unidadesDomestica2;/*SPBDCA001*/
    private Integer unidadesComerciales;/*SPBDCA001*/
    private Integer unidadesIndustrial;/*SPBDCA001*/
    private Integer unidadesEstatal;/*SPBDCA001*/
    private Integer unidadesSocial;/*SPBDCA001*/
    private String idUsuarioRegistro;
    private Date fechaRegistro;
    private String nombreUsuario;/*SPBDCA001*/
    private String idTipoDocumentoT;/*SPBDCA001*/
    private String tipoDocumento;/*SPBDCA001*/
    private String numeroDocumento;/*SPBDCA001*/
    private String direccion;/*SPBDCA001*/
    private String idModalidadFacturacion;//origen de consumos/*SPBDCA001*/
    private String descModalidadFacturacion;/*SPBDCA001*/
    private Integer volumenFacturado;/*SPBDCA001*/
    private String fechaLecturaAnterior;/*SPBDCA001*/
    private Integer lecturaAnterior;/*SPBDCA001*/
    private String fechaLecturaActual;/*SPBDCA001*/
    private Integer lecturaActual;/*SPBDCA001*/
    private Integer diferenciaLecturas;/*SPBDCA001*/
    private Integer promedioValido;/*SPBDCA001*/
    private String mesesParaPromedio;/*SPBDCA001*/
    private Integer sumaConsumoAsignado;/*SPBDCA001*/
    private String observaciones;
    private String fechaDeterminacionConsumoAtipico;/*SPBDCA001*/
    private Integer lecturaInicialCriticada;/*SPBDCA001*/
    private String fechaVerificacionConsumoAtipico;/*SPBDCA001*/
    private Integer lecturaFinalLevantada;/*SPBDCA001*/
    private String fechaVerificacionConsumoAtipicoMostrada;/*SPBDCA001*/
    private Integer lecturaFinalLevantadaModificada;/*SPBDCA001*/
    private String idConclusionConsumoAtipicoT;/*SPBDCA001*/
    private Boolean flagAtipica;/*SPBDCA001*/
    private Boolean flagAtipicaInicial;/*SPBDCA001*/

    private BigInteger idCorrNotificacionInspeccion;//Primera Notificacion
    private String fechaNotificacionInspeccion;
    private String numeroCedulaNotificacionInspeccion;
    private BigInteger idCorrInspeccionInterna;//Primera Inspeccion Interna
    private String fechaInspeccionInterna;
    private Integer numeroActaInspeccionInterna;
    private Boolean flagFugasVisiblesInterna;
    private Boolean flagFugasNoVisiblesInterna;
    private Boolean flagInspeccionInternaRealizada;
    private Boolean flagCausaTitularInterna;
    private Boolean flagCausaEpsInterna;
    private BigInteger idCorrInspeccionExterna;//Primera Inspeccion Externa
    private String fechaInspeccionExterna;
    private Integer numeroActaInspeccionExterna;
    private Boolean flagFugasVisiblesExterna;
    private Boolean flagFugasNoVisiblesExterna;
    private Boolean flagInspeccionExternaRealizada;
    private Boolean flagCausaTitularExterna;
    private Boolean flagCausaEpsExterna;
    private Boolean flagFugaCaja;
    private Boolean flagFugaCajaAntesMedidor;
    private Boolean flagFugaCajaDespuesMedidor;

    private BigInteger idCorrNotificacionInspeccionReparacion;//Segunda Notificacion(Reparacion de Fugas)
    private String fechaNotificacionInspeccionReparacion;
    private String numeroCedulaNotificacionInspeccionReparacion;
    private BigInteger idCorrInspeccionInternaReparacion;//Segunda Inspeccion Interna
    private String fechaInspeccionInternaReparacion;
    private Integer numeroActaInspeccionInternaReparacion;
    private Boolean flagFugasNoVisiblesInternaReparadas;
    private Boolean flagInspeccionInternaReparacionRealizada;
    private Boolean flagCausaTitularInternaReparacion;
    private Boolean flagCausaEpsInternaReparacion;

    private BigInteger idCorrInspeccionExternaReparacion;//Segunda Inspeccion Externa
    private String fechaInspeccionExternaReparacion;
    private Integer numeroActaInspeccionExternaReparacion;
    private Boolean flagFugasNoVisiblesExternaReparadas;//reparacion de fugas
    private Boolean flagInspeccionExternaReparacionRealizada;
    private Boolean flagCausaTitularExternaReparacion;
    private Boolean flagCausaEpsExternaReparacion;

    private BigInteger idCorrDecision;
    private String idModalidadFacturacionDecision;
    private Integer volumenFacturadoDecision;
    private String observacionesDecision;
    private String mensaje;
    private Boolean flagTieneDecisionPromedio;
    private String idTipoDecisionCalculada;
    private Boolean flagTuvoMesProcedimientoValido;//Se usa para determinar si tiene dos o mas procedimientos de consumo atipicos validos
    private String mesProcedimientoValido;
    
    private List<DataHistoricoConsumoAtipico> listaDataHistoricoConsumoAtipico;

    public DataInformeConsumoAtipico() {
    }

    public BigInteger getIdCorrIdentificacionConsumoAtipico() {
        return idCorrIdentificacionConsumoAtipico;
    }

    public void setIdCorrIdentificacionConsumoAtipico(BigInteger idCorrIdentificacionConsumoAtipico) {
        this.idCorrIdentificacionConsumoAtipico = idCorrIdentificacionConsumoAtipico;
    }

    public String getIdTipoInformeAtipicoT() {
        return idTipoInformeAtipicoT;
    }

    public void setIdTipoInformeAtipicoT(String idTipoInformeAtipicoT) {
        this.idTipoInformeAtipicoT = idTipoInformeAtipicoT;
    }

    public String getIdAreaResponsableT() {
        return idAreaResponsableT;
    }

    public void setIdAreaResponsableT(String idAreaResponsableT) {
        this.idAreaResponsableT = idAreaResponsableT;
    }

    public BigInteger getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(BigInteger numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Integer getIdPeriodoMes() {
        return idPeriodoMes;
    }

    public void setIdPeriodoMes(Integer idPeriodoMes) {
        this.idPeriodoMes = idPeriodoMes;
    }

    public String getDescPeriodoMes() {
        return descPeriodoMes;
    }

    public void setDescPeriodoMes(String descPeriodoMes) {
        this.descPeriodoMes = descPeriodoMes;
    }

    public Integer getIdPeriodoAnio() {
        return idPeriodoAnio;
    }

    public void setIdPeriodoAnio(Integer idPeriodoAnio) {
        this.idPeriodoAnio = idPeriodoAnio;
    }

    public Integer getUnidadesDomestica1() {
        return unidadesDomestica1;
    }

    public void setUnidadesDomestica1(Integer unidadesDomestica1) {
        this.unidadesDomestica1 = unidadesDomestica1;
    }

    public Integer getUnidadesDomestica2() {
        return unidadesDomestica2;
    }

    public void setUnidadesDomestica2(Integer unidadesDomestica2) {
        this.unidadesDomestica2 = unidadesDomestica2;
    }

    public Integer getUnidadesComerciales() {
        return unidadesComerciales;
    }

    public void setUnidadesComerciales(Integer unidadesComerciales) {
        this.unidadesComerciales = unidadesComerciales;
    }

    public Integer getUnidadesIndustrial() {
        return unidadesIndustrial;
    }

    public void setUnidadesIndustrial(Integer unidadesIndustrial) {
        this.unidadesIndustrial = unidadesIndustrial;
    }

    public Integer getUnidadesEstatal() {
        return unidadesEstatal;
    }

    public void setUnidadesEstatal(Integer unidadesEstatal) {
        this.unidadesEstatal = unidadesEstatal;
    }

    public Integer getUnidadesSocial() {
        return unidadesSocial;
    }

    public void setUnidadesSocial(Integer unidadesSocial) {
        this.unidadesSocial = unidadesSocial;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getIdModalidadFacturacion() {
        return idModalidadFacturacion;
    }

    public void setIdModalidadFacturacion(String idModalidadFacturacion) {
        this.idModalidadFacturacion = idModalidadFacturacion;
    }

    public String getDescModalidadFacturacion() {
        return descModalidadFacturacion;
    }

    public void setDescModalidadFacturacion(String descModalidadFacturacion) {
        this.descModalidadFacturacion = descModalidadFacturacion;
    }

    public Integer getVolumenFacturado() {
        return volumenFacturado;
    }

    public void setVolumenFacturado(Integer volumenFacturado) {
        this.volumenFacturado = volumenFacturado;
    }

    public String getFechaLecturaAnterior() {
        return fechaLecturaAnterior;
    }

    public void setFechaLecturaAnterior(String fechaLecturaAnterior) {
        this.fechaLecturaAnterior = fechaLecturaAnterior;
    }

    public Integer getLecturaAnterior() {
        return lecturaAnterior;
    }

    public void setLecturaAnterior(Integer lecturaAnterior) {
        this.lecturaAnterior = lecturaAnterior;
    }

    public String getFechaLecturaActual() {
        return fechaLecturaActual;
    }

    public void setFechaLecturaActual(String fechaLecturaActual) {
        this.fechaLecturaActual = fechaLecturaActual;
    }

    public Integer getLecturaActual() {
        return lecturaActual;
    }

    public void setLecturaActual(Integer lecturaActual) {
        this.lecturaActual = lecturaActual;
    }

    public Integer getDiferenciaLecturas() {
        return diferenciaLecturas;
    }

    public void setDiferenciaLecturas(Integer diferenciaLecturas) {
        this.diferenciaLecturas = diferenciaLecturas;
    }

    public Integer getPromedioValido() {
        return promedioValido;
    }

    public void setPromedioValido(Integer promedioValido) {
        this.promedioValido = promedioValido;
    }

    public String getMesesParaPromedio() {
        return mesesParaPromedio;
    }

    public void setMesesParaPromedio(String mesesParaPromedio) {
        this.mesesParaPromedio = mesesParaPromedio;
    }

    public Integer getSumaConsumoAsignado() {
        return sumaConsumoAsignado;
    }

    public void setSumaConsumoAsignado(Integer sumaConsumoAsignado) {
        this.sumaConsumoAsignado = sumaConsumoAsignado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getFechaDeterminacionConsumoAtipico() {
        return fechaDeterminacionConsumoAtipico;
    }

    public void setFechaDeterminacionConsumoAtipico(String fechaDeterminacionConsumoAtipico) {
        this.fechaDeterminacionConsumoAtipico = fechaDeterminacionConsumoAtipico;
    }

    public Integer getLecturaInicialCriticada() {
        return lecturaInicialCriticada;
    }

    public void setLecturaInicialCriticada(Integer lecturaInicialCriticada) {
        this.lecturaInicialCriticada = lecturaInicialCriticada;
    }

    public String getFechaVerificacionConsumoAtipico() {
        return fechaVerificacionConsumoAtipico;
    }

    public void setFechaVerificacionConsumoAtipico(String fechaVerificacionConsumoAtipico) {
        this.fechaVerificacionConsumoAtipico = fechaVerificacionConsumoAtipico;
    }

    public Integer getLecturaFinalLevantada() {
        return lecturaFinalLevantada;
    }

    public void setLecturaFinalLevantada(Integer lecturaFinalLevantada) {
        this.lecturaFinalLevantada = lecturaFinalLevantada;
    }

    public String getFechaVerificacionConsumoAtipicoMostrada() {
        return fechaVerificacionConsumoAtipicoMostrada;
    }

    public void setFechaVerificacionConsumoAtipicoMostrada(String fechaVerificacionConsumoAtipicoMostrada) {
        this.fechaVerificacionConsumoAtipicoMostrada = fechaVerificacionConsumoAtipicoMostrada;
    }

    public Integer getLecturaFinalLevantadaModificada() {
        return lecturaFinalLevantadaModificada;
    }

    public void setLecturaFinalLevantadaModificada(Integer lecturaFinalLevantadaModificada) {
        this.lecturaFinalLevantadaModificada = lecturaFinalLevantadaModificada;
    }

    public String getIdConclusionConsumoAtipicoT() {
        return idConclusionConsumoAtipicoT;
    }

    public void setIdConclusionConsumoAtipicoT(String idConclusionConsumoAtipicoT) {
        this.idConclusionConsumoAtipicoT = idConclusionConsumoAtipicoT;
    }

    public Boolean getFlagAtipica() {
        return flagAtipica;
    }

    public void setFlagAtipica(Boolean flagAtipica) {
        this.flagAtipica = flagAtipica;
    }

    public Boolean getFlagAtipicaInicial() {
        return flagAtipicaInicial;
    }

    public void setFlagAtipicaInicial(Boolean flagAtipicaInicial) {
        this.flagAtipicaInicial = flagAtipicaInicial;
    }

    public BigInteger getIdCorrNotificacionInspeccion() {
        return idCorrNotificacionInspeccion;
    }

    public void setIdCorrNotificacionInspeccion(BigInteger idCorrNotificacionInspeccion) {
        this.idCorrNotificacionInspeccion = idCorrNotificacionInspeccion;
    }

    public String getFechaNotificacionInspeccion() {
        return fechaNotificacionInspeccion;
    }

    public void setFechaNotificacionInspeccion(String fechaNotificacionInspeccion) {
        this.fechaNotificacionInspeccion = fechaNotificacionInspeccion;
    }

    public BigInteger getIdCorrIdentificacion() {
        return idCorrIdentificacion;
    }

    public void setIdCorrIdentificacion(BigInteger idCorrIdentificacion) {
        this.idCorrIdentificacion = idCorrIdentificacion;
    }

    public String getNumeroCedulaNotificacionInspeccion() {
        return numeroCedulaNotificacionInspeccion;
    }

    public void setNumeroCedulaNotificacionInspeccion(String numeroCedulaNotificacionInspeccion) {
        this.numeroCedulaNotificacionInspeccion = numeroCedulaNotificacionInspeccion;
    }

    public BigInteger getIdCorrInspeccionInterna() {
        return idCorrInspeccionInterna;
    }

    public void setIdCorrInspeccionInterna(BigInteger idCorrInspeccionInterna) {
        this.idCorrInspeccionInterna = idCorrInspeccionInterna;
    }

    public String getFechaInspeccionInterna() {
        return fechaInspeccionInterna;
    }

    public void setFechaInspeccionInterna(String fechaInspeccionInterna) {
        this.fechaInspeccionInterna = fechaInspeccionInterna;
    }

    public Integer getNumeroActaInspeccionInterna() {
        return numeroActaInspeccionInterna;
    }

    public void setNumeroActaInspeccionInterna(Integer numeroActaInspeccionInterna) {
        this.numeroActaInspeccionInterna = numeroActaInspeccionInterna;
    }

    public Boolean getFlagFugasVisiblesInterna() {
        return flagFugasVisiblesInterna;
    }

    public void setFlagFugasVisiblesInterna(Boolean flagFugasVisiblesInterna) {
        this.flagFugasVisiblesInterna = flagFugasVisiblesInterna;
    }

    public Boolean getFlagFugasNoVisiblesInterna() {
        return flagFugasNoVisiblesInterna;
    }

    public void setFlagFugasNoVisiblesInterna(Boolean flagFugasNoVisiblesInterna) {
        this.flagFugasNoVisiblesInterna = flagFugasNoVisiblesInterna;
    }

    public Boolean getFlagInspeccionInternaRealizada() {
        return flagInspeccionInternaRealizada;
    }

    public void setFlagInspeccionInternaRealizada(Boolean flagInspeccionInternaRealizada) {
        this.flagInspeccionInternaRealizada = flagInspeccionInternaRealizada;
    }

    public Boolean getFlagCausaTitularInterna() {
        return flagCausaTitularInterna;
    }

    public void setFlagCausaTitularInterna(Boolean flagCausaTitularInterna) {
        this.flagCausaTitularInterna = flagCausaTitularInterna;
    }

    public Boolean getFlagCausaEpsInterna() {
        return flagCausaEpsInterna;
    }

    public void setFlagCausaEpsInterna(Boolean flagCausaEpsInterna) {
        this.flagCausaEpsInterna = flagCausaEpsInterna;
    }

    public BigInteger getIdCorrInspeccionExterna() {
        return idCorrInspeccionExterna;
    }

    public void setIdCorrInspeccionExterna(BigInteger idCorrInspeccionExterna) {
        this.idCorrInspeccionExterna = idCorrInspeccionExterna;
    }

    public String getFechaInspeccionExterna() {
        return fechaInspeccionExterna;
    }

    public void setFechaInspeccionExterna(String fechaInspeccionExterna) {
        this.fechaInspeccionExterna = fechaInspeccionExterna;
    }

    public Integer getNumeroActaInspeccionExterna() {
        return numeroActaInspeccionExterna;
    }

    public void setNumeroActaInspeccionExterna(Integer numeroActaInspeccionExterna) {
        this.numeroActaInspeccionExterna = numeroActaInspeccionExterna;
    }

    public Boolean getFlagFugasVisiblesExterna() {
        return flagFugasVisiblesExterna;
    }

    public void setFlagFugasVisiblesExterna(Boolean flagFugasVisiblesExterna) {
        this.flagFugasVisiblesExterna = flagFugasVisiblesExterna;
    }

    public Boolean getFlagFugasNoVisiblesExterna() {
        return flagFugasNoVisiblesExterna;
    }

    public void setFlagFugasNoVisiblesExterna(Boolean flagFugasNoVisiblesExterna) {
        this.flagFugasNoVisiblesExterna = flagFugasNoVisiblesExterna;
    }

    public Boolean getFlagInspeccionExternaRealizada() {
        return flagInspeccionExternaRealizada;
    }

    public void setFlagInspeccionExternaRealizada(Boolean flagInspeccionExternaRealizada) {
        this.flagInspeccionExternaRealizada = flagInspeccionExternaRealizada;
    }

    public Boolean getFlagCausaTitularExterna() {
        return flagCausaTitularExterna;
    }

    public void setFlagCausaTitularExterna(Boolean flagCausaTitularExterna) {
        this.flagCausaTitularExterna = flagCausaTitularExterna;
    }

    public Boolean getFlagCausaEpsExterna() {
        return flagCausaEpsExterna;
    }

    public void setFlagCausaEpsExterna(Boolean flagCausaEpsExterna) {
        this.flagCausaEpsExterna = flagCausaEpsExterna;
    }

    public Boolean getFlagFugaCaja() {
        return flagFugaCaja;
    }

    public void setFlagFugaCaja(Boolean flagFugaCaja) {
        this.flagFugaCaja = flagFugaCaja;
    }

    public Boolean getFlagFugaCajaAntesMedidor() {
        return flagFugaCajaAntesMedidor;
    }

    public void setFlagFugaCajaAntesMedidor(Boolean flagFugaCajaAntesMedidor) {
        this.flagFugaCajaAntesMedidor = flagFugaCajaAntesMedidor;
    }

    public Boolean getFlagFugaCajaDespuesMedidor() {
        return flagFugaCajaDespuesMedidor;
    }

    public void setFlagFugaCajaDespuesMedidor(Boolean flagFugaCajaDespuesMedidor) {
        this.flagFugaCajaDespuesMedidor = flagFugaCajaDespuesMedidor;
    }

    public BigInteger getIdCorrNotificacionInspeccionReparacion() {
        return idCorrNotificacionInspeccionReparacion;
    }

    public void setIdCorrNotificacionInspeccionReparacion(BigInteger idCorrNotificacionInspeccionReparacion) {
        this.idCorrNotificacionInspeccionReparacion = idCorrNotificacionInspeccionReparacion;
    }

    public String getFechaNotificacionInspeccionReparacion() {
        return fechaNotificacionInspeccionReparacion;
    }

    public void setFechaNotificacionInspeccionReparacion(String fechaNotificacionInspeccionReparacion) {
        this.fechaNotificacionInspeccionReparacion = fechaNotificacionInspeccionReparacion;
    }

    public String getNumeroCedulaNotificacionInspeccionReparacion() {
        return numeroCedulaNotificacionInspeccionReparacion;
    }

    public void setNumeroCedulaNotificacionInspeccionReparacion(String numeroCedulaNotificacionInspeccionReparacion) {
        this.numeroCedulaNotificacionInspeccionReparacion = numeroCedulaNotificacionInspeccionReparacion;
    }

    public BigInteger getIdCorrInspeccionInternaReparacion() {
        return idCorrInspeccionInternaReparacion;
    }

    public void setIdCorrInspeccionInternaReparacion(BigInteger idCorrInspeccionInternaReparacion) {
        this.idCorrInspeccionInternaReparacion = idCorrInspeccionInternaReparacion;
    }

    public String getFechaInspeccionInternaReparacion() {
        return fechaInspeccionInternaReparacion;
    }

    public void setFechaInspeccionInternaReparacion(String fechaInspeccionInternaReparacion) {
        this.fechaInspeccionInternaReparacion = fechaInspeccionInternaReparacion;
    }

    public Integer getNumeroActaInspeccionInternaReparacion() {
        return numeroActaInspeccionInternaReparacion;
    }

    public void setNumeroActaInspeccionInternaReparacion(Integer numeroActaInspeccionInternaReparacion) {
        this.numeroActaInspeccionInternaReparacion = numeroActaInspeccionInternaReparacion;
    }

    public Boolean getFlagFugasNoVisiblesInternaReparadas() {
        return flagFugasNoVisiblesInternaReparadas;
    }

    public void setFlagFugasNoVisiblesInternaReparadas(Boolean flagFugasNoVisiblesInternaReparadas) {
        this.flagFugasNoVisiblesInternaReparadas = flagFugasNoVisiblesInternaReparadas;
    }

    public Boolean getFlagInspeccionInternaReparacionRealizada() {
        return flagInspeccionInternaReparacionRealizada;
    }

    public void setFlagInspeccionInternaReparacionRealizada(Boolean flagInspeccionInternaReparacionRealizada) {
        this.flagInspeccionInternaReparacionRealizada = flagInspeccionInternaReparacionRealizada;
    }

    public Boolean getFlagCausaTitularInternaReparacion() {
        return flagCausaTitularInternaReparacion;
    }

    public void setFlagCausaTitularInternaReparacion(Boolean flagCausaTitularInternaReparacion) {
        this.flagCausaTitularInternaReparacion = flagCausaTitularInternaReparacion;
    }

    public Boolean getFlagCausaEpsInternaReparacion() {
        return flagCausaEpsInternaReparacion;
    }

    public void setFlagCausaEpsInternaReparacion(Boolean flagCausaEpsInternaReparacion) {
        this.flagCausaEpsInternaReparacion = flagCausaEpsInternaReparacion;
    }

    public BigInteger getIdCorrInspeccionExternaReparacion() {
        return idCorrInspeccionExternaReparacion;
    }

    public void setIdCorrInspeccionExternaReparacion(BigInteger idCorrInspeccionExternaReparacion) {
        this.idCorrInspeccionExternaReparacion = idCorrInspeccionExternaReparacion;
    }

    public String getFechaInspeccionExternaReparacion() {
        return fechaInspeccionExternaReparacion;
    }

    public void setFechaInspeccionExternaReparacion(String fechaInspeccionExternaReparacion) {
        this.fechaInspeccionExternaReparacion = fechaInspeccionExternaReparacion;
    }

    public Integer getNumeroActaInspeccionExternaReparacion() {
        return numeroActaInspeccionExternaReparacion;
    }

    public void setNumeroActaInspeccionExternaReparacion(Integer numeroActaInspeccionExternaReparacion) {
        this.numeroActaInspeccionExternaReparacion = numeroActaInspeccionExternaReparacion;
    }

    public Boolean getFlagFugasNoVisiblesExternaReparadas() {
        return flagFugasNoVisiblesExternaReparadas;
    }

    public void setFlagFugasNoVisiblesExternaReparadas(Boolean flagFugasNoVisiblesExternaReparadas) {
        this.flagFugasNoVisiblesExternaReparadas = flagFugasNoVisiblesExternaReparadas;
    }

    public Boolean getFlagInspeccionExternaReparacionRealizada() {
        return flagInspeccionExternaReparacionRealizada;
    }

    public void setFlagInspeccionExternaReparacionRealizada(Boolean flagInspeccionExternaReparacionRealizada) {
        this.flagInspeccionExternaReparacionRealizada = flagInspeccionExternaReparacionRealizada;
    }

    public Boolean getFlagCausaTitularExternaReparacion() {
        return flagCausaTitularExternaReparacion;
    }

    public void setFlagCausaTitularExternaReparacion(Boolean flagCausaTitularExternaReparacion) {
        this.flagCausaTitularExternaReparacion = flagCausaTitularExternaReparacion;
    }

    public Boolean getFlagCausaEpsExternaReparacion() {
        return flagCausaEpsExternaReparacion;
    }

    public void setFlagCausaEpsExternaReparacion(Boolean flagCausaEpsExternaReparacion) {
        this.flagCausaEpsExternaReparacion = flagCausaEpsExternaReparacion;
    }

    public BigInteger getIdCorrDecision() {
        return idCorrDecision;
    }

    public void setIdCorrDecision(BigInteger idCorrDecision) {
        this.idCorrDecision = idCorrDecision;
    }

    public String getIdModalidadFacturacionDecision() {
        return idModalidadFacturacionDecision;
    }

    public void setIdModalidadFacturacionDecision(String idModalidadFacturacionDecision) {
        this.idModalidadFacturacionDecision = idModalidadFacturacionDecision;
    }

    public Integer getVolumenFacturadoDecision() {
        return volumenFacturadoDecision;
    }

    public void setVolumenFacturadoDecision(Integer volumenFacturadoDecision) {
        this.volumenFacturadoDecision = volumenFacturadoDecision;
    }

    public String getObservacionesDecision() {
        return observacionesDecision;
    }

    public void setObservacionesDecision(String observacionesDecision) {
        this.observacionesDecision = observacionesDecision;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public Boolean getFlagTieneDecisionPromedio() {
        return flagTieneDecisionPromedio;
    }

    public void setFlagTieneDecisionPromedio(Boolean flagTieneDecisionPromedio) {
        this.flagTieneDecisionPromedio = flagTieneDecisionPromedio;
    }

    public String getIdTipoDecisionCalculada() {
        return idTipoDecisionCalculada;
    }

    public void setIdTipoDecisionCalculada(String idTipoDecisionCalculada) {
        this.idTipoDecisionCalculada = idTipoDecisionCalculada;
    }

    public Boolean getFlagTuvoMesProcedimientoValido() {
        return flagTuvoMesProcedimientoValido;
    }

    public void setFlagTuvoMesProcedimientoValido(Boolean flagTuvoMesProcedimientoValido) {
        this.flagTuvoMesProcedimientoValido = flagTuvoMesProcedimientoValido;
    }

    public String getMesProcedimientoValido() {
        return mesProcedimientoValido;
    }

    public void setMesProcedimientoValido(String mesProcedimientoValido) {
        this.mesProcedimientoValido = mesProcedimientoValido;
    }

    public List<DataHistoricoConsumoAtipico> getListaDataHistoricoConsumoAtipico() {
        return listaDataHistoricoConsumoAtipico;
    }

    public void setListaDataHistoricoConsumoAtipico(List<DataHistoricoConsumoAtipico> listaDataHistoricoConsumoAtipico) {
        this.listaDataHistoricoConsumoAtipico = listaDataHistoricoConsumoAtipico;
    }

    @Override
    public String toString() {
        return "DataInformeConsumoAtipico{" + "idCorrIdentificacionConsumoAtipico=" + idCorrIdentificacionConsumoAtipico + ", idTipoInformeAtipicoT=" + idTipoInformeAtipicoT + ", idAreaResponsableT=" + idAreaResponsableT + ", numInscripcion=" + numInscripcion + ", idPeriodoMes=" + idPeriodoMes + ", descPeriodoMes=" + descPeriodoMes + ", idPeriodoAnio=" + idPeriodoAnio + ", idCorrIdentificacion=" + idCorrIdentificacion + ", unidadesDomestica1=" + unidadesDomestica1 + ", unidadesDomestica2=" + unidadesDomestica2 + ", unidadesComerciales=" + unidadesComerciales + ", unidadesIndustrial=" + unidadesIndustrial + ", unidadesEstatal=" + unidadesEstatal + ", unidadesSocial=" + unidadesSocial + ", idUsuarioRegistro=" + idUsuarioRegistro + ", fechaRegistro=" + fechaRegistro + ", nombreUsuario=" + nombreUsuario + ", idTipoDocumentoT=" + idTipoDocumentoT + ", tipoDocumento=" + tipoDocumento + ", numeroDocumento=" + numeroDocumento + ", direccion=" + direccion + ", idModalidadFacturacion=" + idModalidadFacturacion + ", descModalidadFacturacion=" + descModalidadFacturacion + ", volumenFacturado=" + volumenFacturado + ", fechaLecturaAnterior=" + fechaLecturaAnterior + ", lecturaAnterior=" + lecturaAnterior + ", fechaLecturaActual=" + fechaLecturaActual + ", lecturaActual=" + lecturaActual + ", diferenciaLecturas=" + diferenciaLecturas + ", promedioValido=" + promedioValido + ", mesesParaPromedio=" + mesesParaPromedio + ", sumaConsumoAsignado=" + sumaConsumoAsignado + ", observaciones=" + observaciones + ", fechaDeterminacionConsumoAtipico=" + fechaDeterminacionConsumoAtipico + ", lecturaInicialCriticada=" + lecturaInicialCriticada + ", fechaVerificacionConsumoAtipico=" + fechaVerificacionConsumoAtipico + ", lecturaFinalLevantada=" + lecturaFinalLevantada + ", idConclusionConsumoAtipicoT=" + idConclusionConsumoAtipicoT + ", flagAtipica=" + flagAtipica + ", idCorrNotificacionInspeccion=" + idCorrNotificacionInspeccion + ", fechaNotificacionInspeccion=" + fechaNotificacionInspeccion + ", numeroCedulaNotificacionInspeccion=" + numeroCedulaNotificacionInspeccion + ", idCorrInspeccionInterna=" + idCorrInspeccionInterna + ", fechaInspeccionInterna=" + fechaInspeccionInterna + ", numeroActaInspeccionInterna=" + numeroActaInspeccionInterna + ", flagFugasVisiblesInterna=" + flagFugasVisiblesInterna + ", flagFugasNoVisiblesInterna=" + flagFugasNoVisiblesInterna + ", flagInspeccionInternaRealizada=" + flagInspeccionInternaRealizada + ", flagCausaTitularInterna=" + flagCausaTitularInterna + ", flagCausaEpsInterna=" + flagCausaEpsInterna + ", idCorrInspeccionExterna=" + idCorrInspeccionExterna + ", fechaInspeccionExterna=" + fechaInspeccionExterna + ", numeroActaInspeccionExterna=" + numeroActaInspeccionExterna + ", flagFugasVisiblesExterna=" + flagFugasVisiblesExterna + ", flagFugasNoVisiblesExterna=" + flagFugasNoVisiblesExterna + ", flagInspeccionExternaRealizada=" + flagInspeccionExternaRealizada + ", flagCausaTitularExterna=" + flagCausaTitularExterna + ", flagCausaEpsExterna=" + flagCausaEpsExterna + ", idCorrNotificacionInspeccionReparacion=" + idCorrNotificacionInspeccionReparacion + ", fechaNotificacionInspeccionReparacion=" + fechaNotificacionInspeccionReparacion + ", numeroCedulaNotificacionInspeccionReparacion=" + numeroCedulaNotificacionInspeccionReparacion + ", idCorrInspeccionInternaReparacion=" + idCorrInspeccionInternaReparacion + ", fechaInspeccionInternaReparacion=" + fechaInspeccionInternaReparacion + ", numeroActaInspeccionInternaReparacion=" + numeroActaInspeccionInternaReparacion + ", flagFugasNoVisiblesInternaReparadas=" + flagFugasNoVisiblesInternaReparadas + ", flagInspeccionInternaReparacionRealizada=" + flagInspeccionInternaReparacionRealizada + ", flagCausaTitularInternaReparacion=" + flagCausaTitularInternaReparacion + ", flagCausaEpsInternaReparacion=" + flagCausaEpsInternaReparacion + ", idCorrInspeccionExternaReparacion=" + idCorrInspeccionExternaReparacion + ", fechaInspeccionExternaReparacion=" + fechaInspeccionExternaReparacion + ", numeroActaInspeccionExternaReparacion=" + numeroActaInspeccionExternaReparacion + ", flagFugasNoVisiblesExternaReparadas=" + flagFugasNoVisiblesExternaReparadas + ", flagInspeccionExternaReparacionRealizada=" + flagInspeccionExternaReparacionRealizada + ", flagCausaTitularExternaReparacion=" + flagCausaTitularExternaReparacion + ", flagCausaEpsExternaReparacion=" + flagCausaEpsExternaReparacion + ", listaDataHistoricoConsumoAtipico=" + listaDataHistoricoConsumoAtipico + '}';
    }

}
