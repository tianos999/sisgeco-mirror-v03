/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.List;

/**
 *
 * @author LuisGabriel
 */
public class DataMesConsumoAtipico implements Serializable {

   /* private BigInteger idCorrInformeConsumoAtipicoMeses;
    private BigInteger idCorrInformeConsumoAtipico;
    private Integer idPeriodoMes;
    private String descPeriodoMes;
    private Integer idPeriodoAnio;
    private String nombreUsuario;
    private String idTipoDocumentoT;
    private String tipoDocumento;
    private String numeroDocumento;
    private String direccion;
    private String idModalidadFacturacion;//origen de consumos
    private String descModalidadFacturacion;
    private Integer volumenFacturado;

    private String fechaLecturaAnterior;
    private Integer lecturaAnterior;
    private String fechaLecturaActual;
    private Integer lecturaActual;
    private Integer diferenciaLecturas;
    private Integer promedioValido;
    private String mesesParaPromedio;
    private Integer sumaConsumoAsignado;
    private String observaciones;
    private String fechaDeterminacionConsumoAtipico;
    private Integer lecturaInicialCriticada;
    private String fechaVerificacionConsumoAtipico;
    private Integer lecturaFinalLevantada;
    private String idConclusionConsumoAtipicoT;
    private Boolean flagAtipica;
    private BigInteger idCorrNotificacionInspeccion;
    private String fechaNotificacionInspeccion;
    private String horaInicioNotificacionPrimeraInspeccion;
    private String horaFinalNotificacionPrimeraInspeccion;
    private Integer numeroActaPrimeraInspeccionInterna;
    private Integer numeroActaPrimeraInspeccionExterna;
    private Boolean flagFugasVisiblesPrimeraInspeccionInterna;
    private Boolean flagFugasNoVisiblesPrimeraInspeccionInterna;
    private Boolean flagFugasVisiblesPrimeraInspeccionExterna;
    private Boolean flagFugasNoVisiblesPrimeraInspeccionExterna;
    private String fechaNotificacionSegundaInspeccion;//Reparación de Fugas    
    private String horaInicioNotificacionSegundaInspeccion;
    private String horaFinalNotificacionSegundaInspeccion;
    private Integer numeroActaSegundaInspeccionInterna;
    private Integer numeroActaSegundaInspeccionExterna;
    private Boolean flagFugasVisiblesSegundaInspeccionInterna;
    private Boolean flagFugasNoVisiblesSegundaInspeccionInterna;
    private Boolean flagFugasVisiblesSegundaInspeccionExterna;
    private Boolean flagFugasNoVisiblesSegundaInspeccionExterna;
    
    private List<DataHistoricoConsumoAtipico> listaDataHistoricoConsumoAtipico;

    public DataMesConsumoAtipico() {
    }

    public BigInteger getIdCorrInformeConsumoAtipicoMeses() {
        return idCorrInformeConsumoAtipicoMeses;
    }

    public void setIdCorrInformeConsumoAtipicoMeses(BigInteger idCorrInformeConsumoAtipicoMeses) {
        this.idCorrInformeConsumoAtipicoMeses = idCorrInformeConsumoAtipicoMeses;
    }

    public BigInteger getIdCorrInformeConsumoAtipico() {
        return idCorrInformeConsumoAtipico;
    }

    public void setIdCorrInformeConsumoAtipico(BigInteger idCorrInformeConsumoAtipico) {
        this.idCorrInformeConsumoAtipico = idCorrInformeConsumoAtipico;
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

    public String getFechaVerificacionConsumoAtipico() {
        return fechaVerificacionConsumoAtipico;
    }

    public void setFechaVerificacionConsumoAtipico(String fechaVerificacionConsumoAtipico) {
        this.fechaVerificacionConsumoAtipico = fechaVerificacionConsumoAtipico;
    }

    public Integer getLecturaInicialCriticada() {
        return lecturaInicialCriticada;
    }

    public void setLecturaInicialCriticada(Integer lecturaInicialCriticada) {
        this.lecturaInicialCriticada = lecturaInicialCriticada;
    }

    public Integer getLecturaFinalLevantada() {
        return lecturaFinalLevantada;
    }

    public void setLecturaFinalLevantada(Integer lecturaFinalLevantada) {
        this.lecturaFinalLevantada = lecturaFinalLevantada;
    }

    public String getIdConclusionConsumoAtipicoT() {
        return idConclusionConsumoAtipicoT;
    }

    public void setIdConclusionConsumoAtipicoT(String idConclusionConsumoAtipicoT) {
        this.idConclusionConsumoAtipicoT = idConclusionConsumoAtipicoT;
    }

    public List<DataHistoricoConsumoAtipico> getListaDataHistoricoConsumoAtipico() {
        return listaDataHistoricoConsumoAtipico;
    }

    public void setListaDataHistoricoConsumoAtipico(List<DataHistoricoConsumoAtipico> listaDataHistoricoConsumoAtipico) {
        this.listaDataHistoricoConsumoAtipico = listaDataHistoricoConsumoAtipico;
    }

    public Boolean getFlagAtipica() {
        return flagAtipica;
    }

    public void setFlagAtipica(Boolean flagAtipica) {
        this.flagAtipica = flagAtipica;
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

    public String getHoraInicioNotificacionPrimeraInspeccion() {
        return horaInicioNotificacionPrimeraInspeccion;
    }

    public void setHoraInicioNotificacionPrimeraInspeccion(String horaInicioNotificacionPrimeraInspeccion) {
        this.horaInicioNotificacionPrimeraInspeccion = horaInicioNotificacionPrimeraInspeccion;
    }

    public String getHoraFinalNotificacionPrimeraInspeccion() {
        return horaFinalNotificacionPrimeraInspeccion;
    }

    public void setHoraFinalNotificacionPrimeraInspeccion(String horaFinalNotificacionPrimeraInspeccion) {
        this.horaFinalNotificacionPrimeraInspeccion = horaFinalNotificacionPrimeraInspeccion;
    }

    public Integer getNumeroActaPrimeraInspeccionInterna() {
        return numeroActaPrimeraInspeccionInterna;
    }

    public void setNumeroActaPrimeraInspeccionInterna(Integer numeroActaPrimeraInspeccionInterna) {
        this.numeroActaPrimeraInspeccionInterna = numeroActaPrimeraInspeccionInterna;
    }

    public Integer getNumeroActaPrimeraInspeccionExterna() {
        return numeroActaPrimeraInspeccionExterna;
    }

    public void setNumeroActaPrimeraInspeccionExterna(Integer numeroActaPrimeraInspeccionExterna) {
        this.numeroActaPrimeraInspeccionExterna = numeroActaPrimeraInspeccionExterna;
    }

    public Boolean getFlagFugasVisiblesPrimeraInspeccionInterna() {
        return flagFugasVisiblesPrimeraInspeccionInterna;
    }

    public void setFlagFugasVisiblesPrimeraInspeccionInterna(Boolean flagFugasVisiblesPrimeraInspeccionInterna) {
        this.flagFugasVisiblesPrimeraInspeccionInterna = flagFugasVisiblesPrimeraInspeccionInterna;
    }

    public Boolean getFlagFugasNoVisiblesPrimeraInspeccionInterna() {
        return flagFugasNoVisiblesPrimeraInspeccionInterna;
    }

    public void setFlagFugasNoVisiblesPrimeraInspeccionInterna(Boolean flagFugasNoVisiblesPrimeraInspeccionInterna) {
        this.flagFugasNoVisiblesPrimeraInspeccionInterna = flagFugasNoVisiblesPrimeraInspeccionInterna;
    }

    public Boolean getFlagFugasVisiblesPrimeraInspeccionExterna() {
        return flagFugasVisiblesPrimeraInspeccionExterna;
    }

    public void setFlagFugasVisiblesPrimeraInspeccionExterna(Boolean flagFugasVisiblesPrimeraInspeccionExterna) {
        this.flagFugasVisiblesPrimeraInspeccionExterna = flagFugasVisiblesPrimeraInspeccionExterna;
    }

    public Boolean getFlagFugasNoVisiblesPrimeraInspeccionExterna() {
        return flagFugasNoVisiblesPrimeraInspeccionExterna;
    }

    public void setFlagFugasNoVisiblesPrimeraInspeccionExterna(Boolean flagFugasNoVisiblesPrimeraInspeccionExterna) {
        this.flagFugasNoVisiblesPrimeraInspeccionExterna = flagFugasNoVisiblesPrimeraInspeccionExterna;
    }

    public String getFechaNotificacionSegundaInspeccion() {
        return fechaNotificacionSegundaInspeccion;
    }

    public void setFechaNotificacionSegundaInspeccion(String fechaNotificacionSegundaInspeccion) {
        this.fechaNotificacionSegundaInspeccion = fechaNotificacionSegundaInspeccion;
    }

    public String getHoraInicioNotificacionSegundaInspeccion() {
        return horaInicioNotificacionSegundaInspeccion;
    }

    public void setHoraInicioNotificacionSegundaInspeccion(String horaInicioNotificacionSegundaInspeccion) {
        this.horaInicioNotificacionSegundaInspeccion = horaInicioNotificacionSegundaInspeccion;
    }

    public String getHoraFinalNotificacionSegundaInspeccion() {
        return horaFinalNotificacionSegundaInspeccion;
    }

    public void setHoraFinalNotificacionSegundaInspeccion(String horaFinalNotificacionSegundaInspeccion) {
        this.horaFinalNotificacionSegundaInspeccion = horaFinalNotificacionSegundaInspeccion;
    }

    public Integer getNumeroActaSegundaInspeccionInterna() {
        return numeroActaSegundaInspeccionInterna;
    }

    public void setNumeroActaSegundaInspeccionInterna(Integer numeroActaSegundaInspeccionInterna) {
        this.numeroActaSegundaInspeccionInterna = numeroActaSegundaInspeccionInterna;
    }

    public Integer getNumeroActaSegundaInspeccionExterna() {
        return numeroActaSegundaInspeccionExterna;
    }

    public void setNumeroActaSegundaInspeccionExterna(Integer numeroActaSegundaInspeccionExterna) {
        this.numeroActaSegundaInspeccionExterna = numeroActaSegundaInspeccionExterna;
    }

    public Boolean getFlagFugasVisiblesSegundaInspeccionInterna() {
        return flagFugasVisiblesSegundaInspeccionInterna;
    }

    public void setFlagFugasVisiblesSegundaInspeccionInterna(Boolean flagFugasVisiblesSegundaInspeccionInterna) {
        this.flagFugasVisiblesSegundaInspeccionInterna = flagFugasVisiblesSegundaInspeccionInterna;
    }

    public Boolean getFlagFugasNoVisiblesSegundaInspeccionInterna() {
        return flagFugasNoVisiblesSegundaInspeccionInterna;
    }

    public void setFlagFugasNoVisiblesSegundaInspeccionInterna(Boolean flagFugasNoVisiblesSegundaInspeccionInterna) {
        this.flagFugasNoVisiblesSegundaInspeccionInterna = flagFugasNoVisiblesSegundaInspeccionInterna;
    }

    public Boolean getFlagFugasVisiblesSegundaInspeccionExterna() {
        return flagFugasVisiblesSegundaInspeccionExterna;
    }

    public void setFlagFugasVisiblesSegundaInspeccionExterna(Boolean flagFugasVisiblesSegundaInspeccionExterna) {
        this.flagFugasVisiblesSegundaInspeccionExterna = flagFugasVisiblesSegundaInspeccionExterna;
    }

    public Boolean getFlagFugasNoVisiblesSegundaInspeccionExterna() {
        return flagFugasNoVisiblesSegundaInspeccionExterna;
    }

    public void setFlagFugasNoVisiblesSegundaInspeccionExterna(Boolean flagFugasNoVisiblesSegundaInspeccionExterna) {
        this.flagFugasNoVisiblesSegundaInspeccionExterna = flagFugasNoVisiblesSegundaInspeccionExterna;
    }*/

}
