/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/**
 *
 * @author Luis Gabriel
 */
public class TO_UsuarioPotencialUnd implements Serializable{

    private Integer id;
    private String zonal;
    private String localidad;
    private Integer idProvincia;
    private Integer idDistrito;
    private String provincia;
    private String distrito;
    private BigInteger numInscripcion;
    private BigInteger unidadUso;
    private BigDecimal prorrateo;
    private BigInteger idCategoria;
    private String descripcionCategoria;
    private String codCiiu;
    private String descripcionCiiu;
    private String situacionAgua;
    private String situacionDesague;
    private String nombreComercial;
    private String tipoNegocio;
    private Integer volumenPromedio;
    private Integer idEstadoUsuaPotencial;
    private String titular;
    private String direccionPredio;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
    
    public String getZonal() {
        return zonal;
    }

    public void setZonal(String zonal) {
        this.zonal = zonal;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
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

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public BigInteger getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(BigInteger numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public BigInteger getUnidadUso() {
        return unidadUso;
    }

    public void setUnidadUso(BigInteger unidadUso) {
        this.unidadUso = unidadUso;
    }

    public BigDecimal getProrrateo() {
        return prorrateo;
    }

    public void setProrrateo(BigDecimal prorrateo) {
        this.prorrateo = prorrateo;
    }

    public BigInteger getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(BigInteger idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getDescripcionCategoria() {
        return descripcionCategoria;
    }

    public void setDescripcionCategoria(String descripcionCategoria) {
        this.descripcionCategoria = descripcionCategoria;
    }

    public String getCodCiiu() {
        return codCiiu;
    }

    public void setCodCiiu(String codCiiu) {
        this.codCiiu = codCiiu;
    }

    public String getdescripcionCiiu() {
        return descripcionCiiu;
    }

    public void setDescripcionCiiu(String descripcionCiiu) {
        this.descripcionCiiu = descripcionCiiu;
    }

    public String getSituacionAgua() {
        return situacionAgua;
    }

    public void setSituacionAgua(String situacionAgua) {
        this.situacionAgua = situacionAgua;
    }

    public String getSituacionDesague() {
        return situacionDesague;
    }

    public void setSituacionDesague(String situacionDesague) {
        this.situacionDesague = situacionDesague;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    public String getTipoNegocio() {
        return tipoNegocio;
    }

    public void setTipoNegocio(String tipoNegocio) {
        this.tipoNegocio = tipoNegocio;
    }

    public Integer getVolumenPromedio() {
        return volumenPromedio;
    }

    public void setVolumenPromedio(Integer volumenPromedio) {
        this.volumenPromedio = volumenPromedio;
    }

    public Integer getIdEstadoUsuaPotencial() {
        return idEstadoUsuaPotencial;
    }

    public void setIdEstadoUsuaPotencial(Integer idEstadoUsuaPotencial) {
        this.idEstadoUsuaPotencial = idEstadoUsuaPotencial;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }
    
    

}
