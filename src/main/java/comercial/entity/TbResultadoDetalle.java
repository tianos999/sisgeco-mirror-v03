/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Luis Gabriel
 */
@Entity
@Table(name = "tb_resultado_detalle")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbResultadoDetalle.findAll", query = "SELECT t FROM TbResultadoDetalle t"),
    @NamedQuery(name = "TbResultadoDetalle.findByIdAccion", query = "SELECT t FROM TbResultadoDetalle t WHERE t.idAccion = :idAccion"),
    @NamedQuery(name = "TbResultadoDetalle.findByFechaRegistro", query = "SELECT t FROM TbResultadoDetalle t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbResultadoDetalle.findByDniUsuarioRegistro", query = "SELECT t FROM TbResultadoDetalle t WHERE t.dniUsuarioRegistro = :dniUsuarioRegistro"),
    @NamedQuery(name = "TbResultadoDetalle.findByFlagAdicionales", query = "SELECT t FROM TbResultadoDetalle t WHERE t.flagAdicionales = :flagAdicionales"),
    @NamedQuery(name = "TbResultadoDetalle.findByTipoPavimentoAsfaltico", query = "SELECT t FROM TbResultadoDetalle t WHERE t.tipoPavimentoAsfaltico = :tipoPavimentoAsfaltico"),
    @NamedQuery(name = "TbResultadoDetalle.findByTipoPavimentoConcreto", query = "SELECT t FROM TbResultadoDetalle t WHERE t.tipoPavimentoConcreto = :tipoPavimentoConcreto"),
    @NamedQuery(name = "TbResultadoDetalle.findByTipoPavimentoMixto", query = "SELECT t FROM TbResultadoDetalle t WHERE t.tipoPavimentoMixto = :tipoPavimentoMixto"),
    @NamedQuery(name = "TbResultadoDetalle.findByTipoPavimentoVeredaConcreto", query = "SELECT t FROM TbResultadoDetalle t WHERE t.tipoPavimentoVeredaConcreto = :tipoPavimentoVeredaConcreto"),
    @NamedQuery(name = "TbResultadoDetalle.findByTipoPavimentoSardinel", query = "SELECT t FROM TbResultadoDetalle t WHERE t.tipoPavimentoSardinel = :tipoPavimentoSardinel"),
    @NamedQuery(name = "TbResultadoDetalle.findByTipoTerrenoNormalLongitud", query = "SELECT t FROM TbResultadoDetalle t WHERE t.tipoTerrenoNormalLongitud = :tipoTerrenoNormalLongitud"),
    @NamedQuery(name = "TbResultadoDetalle.findByTipoTerrenoNormalAncho", query = "SELECT t FROM TbResultadoDetalle t WHERE t.tipoTerrenoNormalAncho = :tipoTerrenoNormalAncho"),
    @NamedQuery(name = "TbResultadoDetalle.findByTipoTerrenoNormalAltura", query = "SELECT t FROM TbResultadoDetalle t WHERE t.tipoTerrenoNormalAltura = :tipoTerrenoNormalAltura"),
    @NamedQuery(name = "TbResultadoDetalle.findByTipoTerrenoRocosoLongitud", query = "SELECT t FROM TbResultadoDetalle t WHERE t.tipoTerrenoRocosoLongitud = :tipoTerrenoRocosoLongitud"),
    @NamedQuery(name = "TbResultadoDetalle.findByTipoTerrenoRocosoAncho", query = "SELECT t FROM TbResultadoDetalle t WHERE t.tipoTerrenoRocosoAncho = :tipoTerrenoRocosoAncho"),
    @NamedQuery(name = "TbResultadoDetalle.findByTipoTerrenoRocosoAltura", query = "SELECT t FROM TbResultadoDetalle t WHERE t.tipoTerrenoRocosoAltura = :tipoTerrenoRocosoAltura"),
    @NamedQuery(name = "TbResultadoDetalle.findByTipoTerrenoSemirocosoLongitud", query = "SELECT t FROM TbResultadoDetalle t WHERE t.tipoTerrenoSemirocosoLongitud = :tipoTerrenoSemirocosoLongitud"),
    @NamedQuery(name = "TbResultadoDetalle.findByTipoTerrenoSemirocosoAncho", query = "SELECT t FROM TbResultadoDetalle t WHERE t.tipoTerrenoSemirocosoAncho = :tipoTerrenoSemirocosoAncho"),
    @NamedQuery(name = "TbResultadoDetalle.findByTipoTerrenoSemirocosoAltura", query = "SELECT t FROM TbResultadoDetalle t WHERE t.tipoTerrenoSemirocosoAltura = :tipoTerrenoSemirocosoAltura"),
    @NamedQuery(name = "TbResultadoDetalle.findByEliminacionExcedenteLimpieza", query = "SELECT t FROM TbResultadoDetalle t WHERE t.eliminacionExcedenteLimpieza = :eliminacionExcedenteLimpieza")})
public class TbResultadoDetalle implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_accion")
    private Long idAccion;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Size(max = 8)
    @Column(name = "dni_usuario_registro")
    private String dniUsuarioRegistro;
    @Column(name = "flag_adicionales")
    private Boolean flagAdicionales;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "tipo_pavimento_asfaltico")
    private BigDecimal tipoPavimentoAsfaltico;
    @Column(name = "tipo_pavimento_concreto")
    private BigDecimal tipoPavimentoConcreto;
    @Column(name = "tipo_pavimento_mixto")
    private BigDecimal tipoPavimentoMixto;
    @Column(name = "tipo_pavimento_vereda_concreto")
    private BigDecimal tipoPavimentoVeredaConcreto;
    @Column(name = "tipo_pavimento_sardinel")
    private BigDecimal tipoPavimentoSardinel;
    @Column(name = "tipo_terreno_normal_longitud")
    private BigDecimal tipoTerrenoNormalLongitud;
    @Column(name = "tipo_terreno_normal_ancho")
    private BigDecimal tipoTerrenoNormalAncho;
    @Column(name = "tipo_terreno_normal_altura")
    private BigDecimal tipoTerrenoNormalAltura;
    @Column(name = "tipo_terreno_rocoso_longitud")
    private BigDecimal tipoTerrenoRocosoLongitud;
    @Column(name = "tipo_terreno_rocoso_ancho")
    private BigDecimal tipoTerrenoRocosoAncho;
    @Column(name = "tipo_terreno_rocoso_altura")
    private BigDecimal tipoTerrenoRocosoAltura;
    @Column(name = "tipo_terreno_semirocoso_longitud")
    private BigDecimal tipoTerrenoSemirocosoLongitud;
    @Column(name = "tipo_terreno_semirocoso_ancho")
    private BigDecimal tipoTerrenoSemirocosoAncho;
    @Column(name = "tipo_terreno_semirocoso_altura")
    private BigDecimal tipoTerrenoSemirocosoAltura;
    @Column(name = "eliminacion_excedente_limpieza")
    private BigDecimal eliminacionExcedenteLimpieza;
    @Column(name = "flag_retiro_caja")
    private Boolean flagRetiroCaja;

    public TbResultadoDetalle() {
    }

    public TbResultadoDetalle(Long idAccion) {
        this.idAccion = idAccion;
    }

    public Long getIdAccion() {
        return idAccion;
    }

    public void setIdAccion(Long idAccion) {
        this.idAccion = idAccion;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getDniUsuarioRegistro() {
        return dniUsuarioRegistro;
    }

    public void setDniUsuarioRegistro(String dniUsuarioRegistro) {
        this.dniUsuarioRegistro = dniUsuarioRegistro;
    }

    public Boolean getFlagAdicionales() {
        return flagAdicionales;
    }

    public void setFlagAdicionales(Boolean flagAdicionales) {
        this.flagAdicionales = flagAdicionales;
    }

    public BigDecimal getTipoPavimentoAsfaltico() {
        return tipoPavimentoAsfaltico;
    }

    public void setTipoPavimentoAsfaltico(BigDecimal tipoPavimentoAsfaltico) {
        this.tipoPavimentoAsfaltico = tipoPavimentoAsfaltico;
    }

    public BigDecimal getTipoPavimentoConcreto() {
        return tipoPavimentoConcreto;
    }

    public void setTipoPavimentoConcreto(BigDecimal tipoPavimentoConcreto) {
        this.tipoPavimentoConcreto = tipoPavimentoConcreto;
    }

    public BigDecimal getTipoPavimentoMixto() {
        return tipoPavimentoMixto;
    }

    public void setTipoPavimentoMixto(BigDecimal tipoPavimentoMixto) {
        this.tipoPavimentoMixto = tipoPavimentoMixto;
    }

    public BigDecimal getTipoPavimentoVeredaConcreto() {
        return tipoPavimentoVeredaConcreto;
    }

    public void setTipoPavimentoVeredaConcreto(BigDecimal tipoPavimentoVeredaConcreto) {
        this.tipoPavimentoVeredaConcreto = tipoPavimentoVeredaConcreto;
    }

    public BigDecimal getTipoPavimentoSardinel() {
        return tipoPavimentoSardinel;
    }

    public void setTipoPavimentoSardinel(BigDecimal tipoPavimentoSardinel) {
        this.tipoPavimentoSardinel = tipoPavimentoSardinel;
    }

    public BigDecimal getTipoTerrenoNormalLongitud() {
        return tipoTerrenoNormalLongitud;
    }

    public void setTipoTerrenoNormalLongitud(BigDecimal tipoTerrenoNormalLongitud) {
        this.tipoTerrenoNormalLongitud = tipoTerrenoNormalLongitud;
    }

    public BigDecimal getTipoTerrenoNormalAncho() {
        return tipoTerrenoNormalAncho;
    }

    public void setTipoTerrenoNormalAncho(BigDecimal tipoTerrenoNormalAncho) {
        this.tipoTerrenoNormalAncho = tipoTerrenoNormalAncho;
    }

    public BigDecimal getTipoTerrenoNormalAltura() {
        return tipoTerrenoNormalAltura;
    }

    public void setTipoTerrenoNormalAltura(BigDecimal tipoTerrenoNormalAltura) {
        this.tipoTerrenoNormalAltura = tipoTerrenoNormalAltura;
    }

    public BigDecimal getTipoTerrenoRocosoLongitud() {
        return tipoTerrenoRocosoLongitud;
    }

    public void setTipoTerrenoRocosoLongitud(BigDecimal tipoTerrenoRocosoLongitud) {
        this.tipoTerrenoRocosoLongitud = tipoTerrenoRocosoLongitud;
    }

    public BigDecimal getTipoTerrenoRocosoAncho() {
        return tipoTerrenoRocosoAncho;
    }

    public void setTipoTerrenoRocosoAncho(BigDecimal tipoTerrenoRocosoAncho) {
        this.tipoTerrenoRocosoAncho = tipoTerrenoRocosoAncho;
    }

    public BigDecimal getTipoTerrenoRocosoAltura() {
        return tipoTerrenoRocosoAltura;
    }

    public void setTipoTerrenoRocosoAltura(BigDecimal tipoTerrenoRocosoAltura) {
        this.tipoTerrenoRocosoAltura = tipoTerrenoRocosoAltura;
    }

    public BigDecimal getTipoTerrenoSemirocosoLongitud() {
        return tipoTerrenoSemirocosoLongitud;
    }

    public void setTipoTerrenoSemirocosoLongitud(BigDecimal tipoTerrenoSemirocosoLongitud) {
        this.tipoTerrenoSemirocosoLongitud = tipoTerrenoSemirocosoLongitud;
    }

    public BigDecimal getTipoTerrenoSemirocosoAncho() {
        return tipoTerrenoSemirocosoAncho;
    }

    public void setTipoTerrenoSemirocosoAncho(BigDecimal tipoTerrenoSemirocosoAncho) {
        this.tipoTerrenoSemirocosoAncho = tipoTerrenoSemirocosoAncho;
    }

    public BigDecimal getTipoTerrenoSemirocosoAltura() {
        return tipoTerrenoSemirocosoAltura;
    }

    public void setTipoTerrenoSemirocosoAltura(BigDecimal tipoTerrenoSemirocosoAltura) {
        this.tipoTerrenoSemirocosoAltura = tipoTerrenoSemirocosoAltura;
    }

    public BigDecimal getEliminacionExcedenteLimpieza() {
        return eliminacionExcedenteLimpieza;
    }

    public void setEliminacionExcedenteLimpieza(BigDecimal eliminacionExcedenteLimpieza) {
        this.eliminacionExcedenteLimpieza = eliminacionExcedenteLimpieza;
    }

    public Boolean getFlagRetiroCaja() {
        return flagRetiroCaja;
    }

    public void setFlagRetiroCaja(Boolean flagRetiroCaja) {
        this.flagRetiroCaja = flagRetiroCaja;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAccion != null ? idAccion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbResultadoDetalle)) {
            return false;
        }
        TbResultadoDetalle other = (TbResultadoDetalle) object;
        if ((this.idAccion == null && other.idAccion != null) || (this.idAccion != null && !this.idAccion.equals(other.idAccion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbResultadoDetalle[ idAccion=" + idAccion + " ]";
    }
 
}
