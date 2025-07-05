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
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author LuisGabriel
 */
@Entity
@Table(name = "tb_tasa_municipal_historico")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbTasaMunicipalHistorico.findAll", query = "SELECT t FROM TbTasaMunicipalHistorico t"),
    @NamedQuery(name = "TbTasaMunicipalHistorico.findByIdCorrTasaMunicipalHistorico", query = "SELECT t FROM TbTasaMunicipalHistorico t WHERE t.idCorrTasaMunicipalHistorico = :idCorrTasaMunicipalHistorico"),
    @NamedQuery(name = "TbTasaMunicipalHistorico.findByNombreAnterior", query = "SELECT t FROM TbTasaMunicipalHistorico t WHERE t.nombreAnterior = :nombreAnterior"),
    @NamedQuery(name = "TbTasaMunicipalHistorico.findByNombreNuevo", query = "SELECT t FROM TbTasaMunicipalHistorico t WHERE t.nombreNuevo = :nombreNuevo"),
    @NamedQuery(name = "TbTasaMunicipalHistorico.findByPrecioAnterior", query = "SELECT t FROM TbTasaMunicipalHistorico t WHERE t.precioAnterior = :precioAnterior"),
    @NamedQuery(name = "TbTasaMunicipalHistorico.findByPrecioNuevo", query = "SELECT t FROM TbTasaMunicipalHistorico t WHERE t.precioNuevo = :precioNuevo"),
    @NamedQuery(name = "TbTasaMunicipalHistorico.findByFlagHabilitadoAnterior", query = "SELECT t FROM TbTasaMunicipalHistorico t WHERE t.flagHabilitadoAnterior = :flagHabilitadoAnterior"),
    @NamedQuery(name = "TbTasaMunicipalHistorico.findByFlagHabilitadoNuevo", query = "SELECT t FROM TbTasaMunicipalHistorico t WHERE t.flagHabilitadoNuevo = :flagHabilitadoNuevo"),
    @NamedQuery(name = "TbTasaMunicipalHistorico.findByIdUsuarioRegistro", query = "SELECT t FROM TbTasaMunicipalHistorico t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbTasaMunicipalHistorico.findByFechaRegistro", query = "SELECT t FROM TbTasaMunicipalHistorico t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbTasaMunicipalHistorico.findByMotivoBaja", query = "SELECT t FROM TbTasaMunicipalHistorico t WHERE t.motivoBaja = :motivoBaja"),
    @NamedQuery(name = "TbTasaMunicipalHistorico.findByCambios", query = "SELECT t FROM TbTasaMunicipalHistorico t WHERE t.cambios = :cambios")})
public class TbTasaMunicipalHistorico implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_tasa_municipal_historico")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbTasaMunicipalHistorico")
    @SequenceGenerator(name = "myGeneradorTbTasaMunicipalHistorico", sequenceName = "tb_tasa_municipal_historico_id_corr_tasa_municipal_historic_seq", allocationSize = 1)
    private Long idCorrTasaMunicipalHistorico;
    @Size(max = 1024)
    @Column(name = "nombre_anterior")
    private String nombreAnterior;
    @Size(max = 1024)
    @Column(name = "nombre_nuevo")
    private String nombreNuevo;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "precio_anterior")
    private BigDecimal precioAnterior;
    @Column(name = "precio_nuevo")
    private BigDecimal precioNuevo;
    @Column(name = "flag_habilitado_anterior")
    private Boolean flagHabilitadoAnterior;
    @Column(name = "flag_habilitado_nuevo")
    private Boolean flagHabilitadoNuevo;
    @Size(max = 8)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Size(max = 1024)
    @Column(name = "motivo_baja")
    private String motivoBaja;
    @Size(max = 1024)
    @Column(name = "cambios")
    private String cambios;
    @JoinColumn(name = "id_corr_tasa_municipal", referencedColumnName = "id_corr_tasa_municipal")
    @ManyToOne
    private TbTasaMunicipal idCorrTasaMunicipal;

    public TbTasaMunicipalHistorico() {
    }

    public TbTasaMunicipalHistorico(Long idCorrTasaMunicipalHistorico) {
        this.idCorrTasaMunicipalHistorico = idCorrTasaMunicipalHistorico;
    }

    public Long getIdCorrTasaMunicipalHistorico() {
        return idCorrTasaMunicipalHistorico;
    }

    public void setIdCorrTasaMunicipalHistorico(Long idCorrTasaMunicipalHistorico) {
        this.idCorrTasaMunicipalHistorico = idCorrTasaMunicipalHistorico;
    }

    public String getNombreAnterior() {
        return nombreAnterior;
    }

    public void setNombreAnterior(String nombreAnterior) {
        this.nombreAnterior = nombreAnterior;
    }

    public String getNombreNuevo() {
        return nombreNuevo;
    }

    public void setNombreNuevo(String nombreNuevo) {
        this.nombreNuevo = nombreNuevo;
    }

    public BigDecimal getPrecioAnterior() {
        return precioAnterior;
    }

    public void setPrecioAnterior(BigDecimal precioAnterior) {
        this.precioAnterior = precioAnterior;
    }

    public BigDecimal getPrecioNuevo() {
        return precioNuevo;
    }

    public void setPrecioNuevo(BigDecimal precioNuevo) {
        this.precioNuevo = precioNuevo;
    }

    public Boolean getFlagHabilitadoAnterior() {
        return flagHabilitadoAnterior;
    }

    public void setFlagHabilitadoAnterior(Boolean flagHabilitadoAnterior) {
        this.flagHabilitadoAnterior = flagHabilitadoAnterior;
    }

    public Boolean getFlagHabilitadoNuevo() {
        return flagHabilitadoNuevo;
    }

    public void setFlagHabilitadoNuevo(Boolean flagHabilitadoNuevo) {
        this.flagHabilitadoNuevo = flagHabilitadoNuevo;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getMotivoBaja() {
        return motivoBaja;
    }

    public void setMotivoBaja(String motivoBaja) {
        this.motivoBaja = motivoBaja;
    }

    public String getCambios() {
        return cambios;
    }

    public void setCambios(String cambios) {
        this.cambios = cambios;
    }

    public TbTasaMunicipal getIdCorrTasaMunicipal() {
        return idCorrTasaMunicipal;
    }

    public void setIdCorrTasaMunicipal(TbTasaMunicipal idCorrTasaMunicipal) {
        this.idCorrTasaMunicipal = idCorrTasaMunicipal;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTasaMunicipalHistorico != null ? idCorrTasaMunicipalHistorico.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbTasaMunicipalHistorico)) {
            return false;
        }
        TbTasaMunicipalHistorico other = (TbTasaMunicipalHistorico) object;
        if ((this.idCorrTasaMunicipalHistorico == null && other.idCorrTasaMunicipalHistorico != null) || (this.idCorrTasaMunicipalHistorico != null && !this.idCorrTasaMunicipalHistorico.equals(other.idCorrTasaMunicipalHistorico))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "contabilidad.entity.TbTasaMunicipalHistorico[ idCorrTasaMunicipalHistorico=" + idCorrTasaMunicipalHistorico + " ]";
    }

}
