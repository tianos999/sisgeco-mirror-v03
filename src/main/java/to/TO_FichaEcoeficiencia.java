/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author jacos
 */
public class TO_FichaEcoeficiencia implements Serializable{
    private Long idCorrFichaEcoeficiencia;
    private Integer anio;
    private Integer mes;
    private Integer idUsuarioEcoeficiencia;
    private String dniResponsable;
    private String nombreResponsable;
    private Boolean fichaModificada;
    private String fechaRegistro;

    private List<TO_FichaEcoeficienciaDetalle> listaFichaEcoeficienciaDetalle;

    public TO_FichaEcoeficiencia() {
    }

    public Long getIdCorrFichaEcoeficiencia() {
        return idCorrFichaEcoeficiencia;
    }

    public void setIdCorrFichaEcoeficiencia(Long idCorrFichaEcoeficiencia) {
        this.idCorrFichaEcoeficiencia = idCorrFichaEcoeficiencia;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public Integer getMes() {
        return mes;
    }

    public void setMes(Integer mes) {
        this.mes = mes;
    }

    public Integer getIdUsuarioEcoeficiencia() {
        return idUsuarioEcoeficiencia;
    }

    public void setIdUsuarioEcoeficiencia(Integer idUsuarioEcoeficiencia) {
        this.idUsuarioEcoeficiencia = idUsuarioEcoeficiencia;
    }

    public String getDniResponsable() {
        return dniResponsable;
    }

    public void setDniResponsable(String dniResponsable) {
        this.dniResponsable = dniResponsable;
    }

    public String getNombreResponsable() {
        return nombreResponsable;
    }

    public void setNombreResponsable(String nombreResponsable) {
        this.nombreResponsable = nombreResponsable;
    }

    public Boolean getFichaModificada() {
        return fichaModificada;
    }

    public void setFichaModificada(Boolean fichaModificada) {
        this.fichaModificada = fichaModificada;
    }

    public List<TO_FichaEcoeficienciaDetalle> getListaFichaEcoeficienciaDetalle() {
        return listaFichaEcoeficienciaDetalle;
    }

    public void setListaFichaEcoeficienciaDetalle(List<TO_FichaEcoeficienciaDetalle> listaFichaEcoeficienciaDetalle) {
        this.listaFichaEcoeficienciaDetalle = listaFichaEcoeficienciaDetalle;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
    
    
}
