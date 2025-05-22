/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Id;

/**
 *
 * @author Nilson Pk
 */
   
public class DatosSuministroRegistrarSuministro implements Serializable {

    private String codCatastral;
    private Integer numContrato;
    private String direccion;
    private String servicioActivo;
    private String nombre;
    private String idCliente;
    private Long numInscripcion;
    private String idTipoDocumento;
    private String tipoDocumento;    
    private String tipoServicio;
    private String tipoSuministro;
    private String habilitado;
    private Double volumenPromedio;
    private String situacionConAgua;
    private String situacionConDesague;
    private String estadoFacturacion;
    private String estadoTomaLectura;    
    private Double saldoFavor;
    private String estadoPredio;
    private String numMedidor;
    private String categorias;    
    private String ciclo;
    private String mensajeOpcional;
    
    /*AUN DATOS NO NECESARIOS
    private String idEstadoPredioT;
    private String idSituacionConeAguaT;
    private String idSituacionConeDesagueT;    
    private Date fechaConexionAgua;    
    private Date fechaConexionDesague;
    */
    
    public DatosSuministroRegistrarSuministro() {
        
    }

    public Double getSaldoFavor() {
        return saldoFavor;
    }

    public void setSaldoFavor(Double saldoFavor) {
        this.saldoFavor = saldoFavor;
    }

    public Double getVolumenPromedio() {
        return volumenPromedio;
    }

    public void setVolumenPromedio(Double volumenPromedio) {
        this.volumenPromedio = volumenPromedio;
    }

    public String getHabilitado() {
        return habilitado;
    }

    public void setHabilitado(String habilitado) {
        this.habilitado = habilitado;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getSituacionConAgua() {
        return situacionConAgua;
    }

    public void setSituacionConAgua(String situacionConAgua) {
        this.situacionConAgua = situacionConAgua;
    }

    public String getSituacionConDesague() {
        return situacionConDesague;
    }

    public void setSituacionConDesague(String situacionConDesague) {
        this.situacionConDesague = situacionConDesague;
    }
    
    public String getEstadoFacturacion() {
        return estadoFacturacion;
    }

    public void setEstadoFacturacion(String estadoFacturacion) {
        this.estadoFacturacion = estadoFacturacion;
    }

    public String getEstadoPredio() {
        return estadoPredio;
    }

    public void setEstadoPredio(String estadoPredio) {
        this.estadoPredio = estadoPredio;
    }

    public String getIdTipoDocumento() {
        return idTipoDocumento;
    }

    public void setIdTipoDocumento(String idTipoDocumento) {
        this.idTipoDocumento = idTipoDocumento;
    }

    public String getNumMedidor() {
        return numMedidor;
    }

    public void setNumMedidor(String numMedidor) {
        this.numMedidor = numMedidor;
    }
    
    public String getCategorias() {
        return categorias;
    }

    public void setCategorias(String categorias) {
        this.categorias = categorias;
    }

    public String getEstadoTomaLectura() {
        return estadoTomaLectura;
    }

    public void setEstadoTomaLectura(String estadoTomaLectura) {
        this.estadoTomaLectura = estadoTomaLectura;
    }

    public String getCiclo() {
        return ciclo;
    }

    public void setCiclo(String ciclo) {
        this.ciclo = ciclo;
    }

    public String getCodCatastral() {
        return codCatastral;
    }

    public void setCodCatastral(String codCatastral) {
        this.codCatastral = codCatastral;
    }

    public Integer getNumContrato() {
        return numContrato;
    }

    public void setNumContrato(Integer numContrato) {
        this.numContrato = numContrato;
    }

    public String getServicioActivo() {
        return servicioActivo;
    }

    public void setServicioActivo(String servicioActivo) {
        this.servicioActivo = servicioActivo;
    }
    
    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public String getTipoSuministro() {
        return tipoSuministro;
    }

    public void setTipoSuministro(String tipoSuministro) {
        this.tipoSuministro = tipoSuministro;
    }

    public String getMensajeOpcional() {
        return mensajeOpcional;
    }

    public void setMensajeOpcional(String mensajeOpcional) {
        this.mensajeOpcional = mensajeOpcional;
    }
    
}

