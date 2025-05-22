/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package to;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author Administrador
 */
public class TO_ProyectoConexiones implements Serializable{
    
    private Long idCorrProyectoConexiones;
    private String nombreProyecto;
    private String idTipoServicioT;
    private String descServicio;
    private String fechaInicio;
    private String fechaFin;
    private String descProvincia;
    private String descDistrito;
    private Integer idProvincia;
    private Integer idDistrito;
    private String idOrigenConexionFisicaT;
    private String descOrigenConexionFisicaT;
    private BigDecimal costoConexionAgua;
    private BigDecimal costoConexionDesague;
    
    private Long numPredio;

    public Long getIdCorrProyectoConexiones() {
        return idCorrProyectoConexiones;
    }

    public void setIdCorrProyectoConexiones(Long idCorrProyectoConexiones) {
        this.idCorrProyectoConexiones = idCorrProyectoConexiones;
    }

    public String getNombreProyecto() {
        return nombreProyecto;
    }

    public void setNombreProyecto(String nombreProyecto) {
        this.nombreProyecto = nombreProyecto;
    }

    public String getDescServicio() {
        return descServicio;
    }

    public void setDescServicio(String descServicio) {
        this.descServicio = descServicio;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getDescProvincia() {
        return descProvincia;
    }

    public void setDescProvincia(String descProvincia) {
        this.descProvincia = descProvincia;
    }

    public String getDescDistrito() {
        return descDistrito;
    }

    public void setDescDistrito(String descDistrito) {
        this.descDistrito = descDistrito;
    }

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

    public String getIdOrigenConexionFisicaT() {
        return idOrigenConexionFisicaT;
    }

    public void setIdOrigenConexionFisicaT(String idOrigenConexionFisicaT) {
        this.idOrigenConexionFisicaT = idOrigenConexionFisicaT;
    }

    public BigDecimal getCostoConexionAgua() {
        return costoConexionAgua;
    }

    public void setCostoConexionAgua(BigDecimal costoConexionAgua) {
        this.costoConexionAgua = costoConexionAgua;
    }

    public BigDecimal getCostoConexionDesague() {
        return costoConexionDesague;
    }

    public void setCostoConexionDesague(BigDecimal costoConexionDesague) {
        this.costoConexionDesague = costoConexionDesague;
    }

    public String getIdTipoServicioT() {
        return idTipoServicioT;
    }

    public void setIdTipoServicioT(String idTipoServicioT) {
        this.idTipoServicioT = idTipoServicioT;
    }

    public Long getNumPredio() {
        return numPredio;
    }

    public void setNumPredio(Long numPredio) {
        this.numPredio = numPredio;
    }

    public String getDescOrigenConexionFisicaT() {
        return descOrigenConexionFisicaT;
    }

    public void setDescOrigenConexionFisicaT(String descOrigenConexionFisicaT) {
        this.descOrigenConexionFisicaT = descOrigenConexionFisicaT;
    }
        
}

