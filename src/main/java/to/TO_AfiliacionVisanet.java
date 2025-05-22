/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.math.BigDecimal;

/**
 *
 * @author Luis Gabriel
 */
public class TO_AfiliacionVisanet {

    private Long idAfiliacion;
    private String numTarjeta;
    private Integer mesExpTarjeta;
    private Integer anoExpTarjeta;
    private String tipDocTarHabiente;
    private String idDocTarHabiente;
    private String nomTarHabiente;
    private String apePatTarHabiente;
    private String telTarHabiente;
    private String correoTarHabiente;
    private Long idBeneficiario;
    private String nomBeneficiario;
    private String apePatBeneficiario;
    private String codProducto;
    private String nomProducto;
    private String canalAfiliacion;
    private BigDecimal monMaximo;
    private String fecSolicitudAfiliacion;
    private String fecAfiliacion;
    private String estadoAfiliacion;
    private String fechaExpiracion;

    public TO_AfiliacionVisanet() {
    }

    public Long getIdAfiliacion() {
        return idAfiliacion;
    }

    public void setIdAfiliacion(Long idAfiliacion) {
        this.idAfiliacion = idAfiliacion;
    }

    public String getNumTarjeta() {
        return numTarjeta;
    }

    public void setNumTarjeta(String numTarjeta) {
        this.numTarjeta = numTarjeta;
    }

    public Integer getMesExpTarjeta() {
        return mesExpTarjeta;
    }

    public void setMesExpTarjeta(Integer mesExpTarjeta) {
        this.mesExpTarjeta = mesExpTarjeta;
    }

    public Integer getAnoExpTarjeta() {
        return anoExpTarjeta;
    }

    public void setAnoExpTarjeta(Integer anoExpTarjeta) {
        this.anoExpTarjeta = anoExpTarjeta;
    }

    public String getTipDocTarHabiente() {
        return tipDocTarHabiente;
    }

    public void setTipDocTarHabiente(String tipDocTarHabiente) {
        this.tipDocTarHabiente = tipDocTarHabiente;
    }

    public String getIdDocTarHabiente() {
        return idDocTarHabiente;
    }

    public void setIdDocTarHabiente(String idDocTarHabiente) {
        this.idDocTarHabiente = idDocTarHabiente;
    }

    public String getNomTarHabiente() {
        return nomTarHabiente;
    }

    public void setNomTarHabiente(String nomTarHabiente) {
        this.nomTarHabiente = nomTarHabiente;
    }

    public String getApePatTarHabiente() {
        return apePatTarHabiente;
    }

    public void setApePatTarHabiente(String apePatTarHabiente) {
        this.apePatTarHabiente = apePatTarHabiente;
    }

    public String getTelTarHabiente() {
        return telTarHabiente;
    }

    public void setTelTarHabiente(String telTarHabiente) {
        this.telTarHabiente = telTarHabiente;
    }

    public String getCorreoTarHabiente() {
        return correoTarHabiente;
    }

    public void setCorreoTarHabiente(String correoTarHabiente) {
        this.correoTarHabiente = correoTarHabiente;
    }

    public Long getIdBeneficiario() {
        return idBeneficiario;
    }

    public void setIdBeneficiario(Long idBeneficiario) {
        this.idBeneficiario = idBeneficiario;
    }

    public String getNomBeneficiario() {
        return nomBeneficiario;
    }

    public void setNomBeneficiario(String nomBeneficiario) {
        this.nomBeneficiario = nomBeneficiario;
    }

    public String getApePatBeneficiario() {
        return apePatBeneficiario;
    }

    public void setApePatBeneficiario(String apePatBeneficiario) {
        this.apePatBeneficiario = apePatBeneficiario;
    }

    public String getCodProducto() {
        return codProducto;
    }

    public void setCodProducto(String codProducto) {
        this.codProducto = codProducto;
    }

    public String getNomProducto() {
        return nomProducto;
    }

    public void setNomProducto(String nomProducto) {
        this.nomProducto = nomProducto;
    }

    public String getCanalAfiliacion() {
        return canalAfiliacion;
    }

    public void setCanalAfiliacion(String canalAfiliacion) {
        this.canalAfiliacion = canalAfiliacion;
    }

    public BigDecimal getMonMaximo() {
        return monMaximo;
    }

    public void setMonMaximo(BigDecimal monMaximo) {
        this.monMaximo = monMaximo;
    }

    public String getFecSolicitudAfiliacion() {
        return fecSolicitudAfiliacion;
    }

    public void setFecSolicitudAfiliacion(String fecSolicitudAfiliacion) {
        this.fecSolicitudAfiliacion = fecSolicitudAfiliacion;
    }

    public String getFecAfiliacion() {
        return fecAfiliacion;
    }

    public void setFecAfiliacion(String fecAfiliacion) {
        this.fecAfiliacion = fecAfiliacion;
    }

    public String getEstadoAfiliacion() {
        return estadoAfiliacion;
    }

    public void setEstadoAfiliacion(String estadoAfiliacion) {
        this.estadoAfiliacion = estadoAfiliacion;
    }

    public String getFechaExpiracion() {
        return fechaExpiracion;
    }

    public void setFechaExpiracion(String fechaExpiracion) {
        this.fechaExpiracion = fechaExpiracion;
    }

    @Override
    public String toString() {
        return "TO_AfiliacionVisanet{" + "idAfiliacion=" + idAfiliacion + ", numTarjeta=" + numTarjeta + ", mesExpTarjeta=" + mesExpTarjeta + ", anoExpTarjeta=" + anoExpTarjeta + ", tipDocTarHabiente=" + tipDocTarHabiente + ", idDocTarHabiente=" + idDocTarHabiente + ", nomTarHabiente=" + nomTarHabiente + ", apePatTarHabiente=" + apePatTarHabiente + ", telTarHabiente=" + telTarHabiente + ", correoTarHabiente=" + correoTarHabiente + ", idBeneficiario=" + idBeneficiario + ", nomBeneficiario=" + nomBeneficiario + ", apePatBeneficiario=" + apePatBeneficiario + ", codProducto=" + codProducto + ", nomProducto=" + nomProducto + ", canalAfiliacion=" + canalAfiliacion + ", monMaximo=" + monMaximo + ", fecSolicitudAfiliacion=" + fecSolicitudAfiliacion + ", fecAfiliacion=" + fecAfiliacion + ", estadoAfiliacion=" + estadoAfiliacion + ", fechaExpiracion=" + fechaExpiracion + '}';
    }

}
