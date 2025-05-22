/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;

import java.util.List;
import to.TO_ReciboFacturacion;

/**
 *
 * @author Nilson Pk
 */
public class DatosReclamoRegistrarSuministro {
    
    private Long numReclamo;
    private Long numNegociacion;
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
    private Boolean flagClientePresente;//Si la negociacion fue fundada
    private Boolean flagPredioFactibleDeuda;//Si la negociacion fue fundada
    DatosSuministroRegistrarSuministro datosSuministroRegistrarSuministro;
    //ATRIBUTOS USADOS EN RecibosRefacturadosPorReclamo.java    
    //private Boolean flagClienteNoPresentePlazoVencidoImpugnar;//Para saber hay plazo disponible para que usuario pueda impugnar,
    //private String mensajeClientePresente;
    //private List<TO_ReciboFacturacion> listaReciboDeReclamo;
    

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

    public String getHoraIniNegociacion() {
        return horaIniNegociacion;
    }

    public void setHoraIniNegociacion(String horaIniNegociacion) {
        this.horaIniNegociacion = horaIniNegociacion;
    }

    public String getHoraReclamo() {
        return horaReclamo;
    }

    public void setHoraReclamo(String horaReclamo) {
        this.horaReclamo = horaReclamo;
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

    public Long getNumNegociacion() {
        return numNegociacion;
    }

    public void setNumNegociacion(Long numNegociacion) {
        this.numNegociacion = numNegociacion;
    }

    public Boolean getFlagClientePresente() {
        return flagClientePresente;
    }

    public void setFlagClientePresente(Boolean flagClientePresente) {
        this.flagClientePresente = flagClientePresente;
    }

    public Boolean getFlagPredioFactibleDeuda() {
        return flagPredioFactibleDeuda;
    }

    public void setFlagPredioFactibleDeuda(Boolean flagPredioFactibleDeuda) {
        this.flagPredioFactibleDeuda = flagPredioFactibleDeuda;
    }
    
    public DatosSuministroRegistrarSuministro getDatosSuministroRegistrarSuministro() {
        return datosSuministroRegistrarSuministro;
    }

    public void setDatosSuministroRegistrarSuministro(DatosSuministroRegistrarSuministro datosSuministroRegistrarSuministro) {
        this.datosSuministroRegistrarSuministro = datosSuministroRegistrarSuministro;
    }    
}
