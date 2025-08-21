/*
 * To change this license header, choose License Headers in Project Properties. To change this
 * template file, choose Tools | Templates and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/**
 *
 * @author LuisGabriel
 */
public class mac_TableBeanBinding_TasasMunicipales implements Serializable {

  private BigInteger idCorrTasaMunicipal;
  private Integer idProvincia;
  private String descProvincia;
  private Integer idDistrito;
  private String descDistrito;
  private String descripcion;
  private BigDecimal precio;
  private String habilitado;
  private String idUsuarioRegistro;
  private String fechaRegistro;
  private String idUsuarioBaja;
  private String fechaBaja;
  private String motivoBaja;

  public mac_TableBeanBinding_TasasMunicipales() {}

    public mac_TableBeanBinding_TasasMunicipales(
            Long idCorrTasaMunicipal,
            Integer idProvincia,
            String descProvincia,
            Integer idDistrito,
            String descDistrito,
            String descripcion,
            BigDecimal precio,
            String habilitado,
            String idUsuarioRegistro,
            String fechaRegistro,
            String idUsuarioBaja,
            String fechaBaja,
            String motivoBaja
    ) {
        this.idCorrTasaMunicipal = idCorrTasaMunicipal != null ? BigInteger.valueOf(idCorrTasaMunicipal) : null;
        this.idProvincia = idProvincia;
        this.descProvincia = descProvincia;
        this.idDistrito = idDistrito;
        this.descDistrito = descDistrito;
        this.descripcion = descripcion;
        this.precio = precio;
        this.habilitado = habilitado;
        this.idUsuarioRegistro = idUsuarioRegistro;
        this.fechaRegistro = fechaRegistro;
        this.idUsuarioBaja = idUsuarioBaja;
        this.fechaBaja = fechaBaja;
        this.motivoBaja = motivoBaja;
    }


    public BigInteger getIdCorrTasaMunicipal() {
    return idCorrTasaMunicipal;
  }

  public void setIdCorrTasaMunicipal(BigInteger idCorrTasaMunicipal) {
    this.idCorrTasaMunicipal = idCorrTasaMunicipal;
  }

  public Integer getIdProvincia() {
    return idProvincia;
  }

  public void setIdProvincia(Integer idProvincia) {
    this.idProvincia = idProvincia;
  }

  public String getDescProvincia() {
    return descProvincia;
  }

  public void setDescProvincia(String descProvincia) {
    this.descProvincia = descProvincia;
  }

  public Integer getIdDistrito() {
    return idDistrito;
  }

  public void setIdDistrito(Integer idDistrito) {
    this.idDistrito = idDistrito;
  }

  public String getDescDistrito() {
    return descDistrito;
  }

  public void setDescDistrito(String descDistrito) {
    this.descDistrito = descDistrito;
  }

  public String getDescripcion() {
    return descripcion;
  }

  public void setDescripcion(String descripcion) {
    this.descripcion = descripcion;
  }

  public BigDecimal getPrecio() {
    return precio;
  }

  public void setPrecio(BigDecimal precio) {
    this.precio = precio;
  }

  public String getHabilitado() {
    return habilitado;
  }

  public void setHabilitado(String habilitado) {
    this.habilitado = habilitado;
  }

  public String getIdUsuarioRegistro() {
    return idUsuarioRegistro;
  }

  public void setIdUsuarioRegistro(String idUsuarioRegistro) {
    this.idUsuarioRegistro = idUsuarioRegistro;
  }

  public String getFechaRegistro() {
    return fechaRegistro;
  }

  public void setFechaRegistro(String fechaRegistro) {
    this.fechaRegistro = fechaRegistro;
  }

  public String getIdUsuarioBaja() {
    return idUsuarioBaja;
  }

  public void setIdUsuarioBaja(String idUsuarioBaja) {
    this.idUsuarioBaja = idUsuarioBaja;
  }

  public String getFechaBaja() {
    return fechaBaja;
  }

  public void setFechaBaja(String fechaBaja) {
    this.fechaBaja = fechaBaja;
  }

  public String getMotivoBaja() {
    return motivoBaja;
  }

  public void setMotivoBaja(String motivoBaja) {
    this.motivoBaja = motivoBaja;
  }

  @Override
  public String toString() {
    return "mac_TableBeanBinding_TasasMunicipales{" + "idCorrTasaMunicipal=" + idCorrTasaMunicipal
        + ", idProvincia=" + idProvincia + ", descProvincia=" + descProvincia + ", idDistrito="
        + idDistrito + ", descDistrito=" + descDistrito + ", descripcion=" + descripcion
        + ", precio=" + precio + ", habilitado=" + habilitado + ", idUsuarioRegistro="
        + idUsuarioRegistro + ", fechaRegistro=" + fechaRegistro + ", idUsuarioBaja="
        + idUsuarioBaja + ", fechaBaja=" + fechaBaja + ", motivoBaja=" + motivoBaja + '}';
  }

}
