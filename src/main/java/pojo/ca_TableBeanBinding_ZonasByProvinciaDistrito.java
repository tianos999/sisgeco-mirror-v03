/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
/**
 *
 * @author jacosta
 */
public class ca_TableBeanBinding_ZonasByProvinciaDistrito implements Serializable, Comparable<ca_TableBeanBinding_ZonasByProvinciaDistrito>{

    public ca_TableBeanBinding_ZonasByProvinciaDistrito() {
    }

    public String getDescDistrito() {
        return descDistrito;
    }

    public void setDescDistrito(String descDistrito) {
        this.descDistrito = descDistrito;
    }

    public String getDescProvincia() {
        return descProvincia;
    }

    public void setDescProvincia(String descProvincia) {
        this.descProvincia = descProvincia;
    }

    public String getDescZona() {
        return descZona;
    }

    public void setDescZona(String descZona) {
        this.descZona = descZona;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public String getIdTipoZona() {
        return idTipoZona;
    }

    public void setIdTipoZona(String idTipoZona) {
        this.idTipoZona = idTipoZona;
    }

    public Integer getIdZona() {
        return idZona;
    }

    public void setIdZona(Integer idZona) {
        this.idZona = idZona;
    }

    public Integer getNumZona() {
        return numZona;
    }

    public void setNumZona(Integer numZona) {
        this.numZona = numZona;
    }

    public String getHorarioAtencion() {
        return horarioAtencion;
    }

    public void setHorarioAtencion(String horarioAtencion) {
        this.horarioAtencion = horarioAtencion;
    }

    public String getHorarioAtencion2() {
        return horarioAtencion2;
    }

    public void setHorarioAtencion2(String horarioAtencion2) {
        this.horarioAtencion2 = horarioAtencion2;
    }
    
    public String getDescTipoZona() {
        return descTipoZona;
    }

    public void setDescTipoZona(String descTipoZona) {
        this.descTipoZona = descTipoZona;
    }

    public Integer getNumSectorAgua() {
        return numSectorAgua;
    }

    public void setNumSectorAgua(Integer numSectorAgua) {
        this.numSectorAgua = numSectorAgua;
    }

    public Integer getIdSectorComercial() {
        return idSectorComercial;
    }

    public void setIdSectorComercial(Integer idSectorComercial) {
        this.idSectorComercial = idSectorComercial;
    }

    public Integer getNumSectorCalidadAgua() {
        return numSectorCalidadAgua;
    }

    public void setNumSectorCalidadAgua(Integer numSectorCalidadAgua) {
        this.numSectorCalidadAgua = numSectorCalidadAgua;
    }
    public BigDecimal getHorasAbastecimiento() {
        return horasAbastecimiento;
    }

    public void setHorasAbastecimiento(BigDecimal horasAbastecimiento) {
        this.horasAbastecimiento = horasAbastecimiento;
    }

    public BigDecimal getDiasAbastecimiento() {
        return diasAbastecimiento;
    }

    public void setDiasAbastecimiento(BigDecimal diasAbastecimiento) {
        this.diasAbastecimiento = diasAbastecimiento;
    }

    public BigDecimal getPresionPromedioMca() {
        return presionPromedioMca;
    }

    public void setPresionPromedioMca(BigDecimal presionPromedioMca) {
        this.presionPromedioMca = presionPromedioMca;
    }
        
    private Integer numZona;
    private Integer idProvincia;
    private Integer idDistrito;
    private Integer idZona;
    private String idTipoZona;
    private String descTipoZona;
    private String descZona;
    private String descProvincia;
    private String descDistrito;
    private String horarioAtencion;
    private String horarioAtencion2;
    private Integer numSectorAgua;
    private Integer idSectorComercial;
    private Integer numSectorCalidadAgua;
    private BigDecimal horasAbastecimiento;
    private BigDecimal diasAbastecimiento;
    private BigDecimal presionPromedioMca;
    
    @Override
    public int compareTo(ca_TableBeanBinding_ZonasByProvinciaDistrito o) {
        return (this.idProvincia*100000+this.idDistrito*10000+this.idZona)-(o.idProvincia*100000+o.idDistrito*10000+o.idZona);
    }
}
