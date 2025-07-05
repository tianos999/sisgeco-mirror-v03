/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name = "tb_unidad_uso_historico")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbUnidadUsoHistorico.findAll", query = "SELECT t FROM TbUnidadUsoHistorico t"),
    @NamedQuery(name = "TbUnidadUsoHistorico.findByIdCorrHistoricoUu", query = "SELECT t FROM TbUnidadUsoHistorico t WHERE t.idCorrHistoricoUu = :idCorrHistoricoUu"),
    @NamedQuery(name = "TbUnidadUsoHistorico.findByNumInscripcion", query = "SELECT t FROM TbUnidadUsoHistorico t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbUnidadUsoHistorico.findByFechaMovimiento", query = "SELECT t FROM TbUnidadUsoHistorico t WHERE t.fechaMovimiento = :fechaMovimiento"),
    @NamedQuery(name = "TbUnidadUsoHistorico.findByUnidadesDomestica1", query = "SELECT t FROM TbUnidadUsoHistorico t WHERE t.unidadesDomestica1 = :unidadesDomestica1"),
    @NamedQuery(name = "TbUnidadUsoHistorico.findByUnidadesDomestica2", query = "SELECT t FROM TbUnidadUsoHistorico t WHERE t.unidadesDomestica2 = :unidadesDomestica2"),
    @NamedQuery(name = "TbUnidadUsoHistorico.findByUnidadesComercial", query = "SELECT t FROM TbUnidadUsoHistorico t WHERE t.unidadesComercial = :unidadesComercial"),
    @NamedQuery(name = "TbUnidadUsoHistorico.findByUnidadesIndustrial", query = "SELECT t FROM TbUnidadUsoHistorico t WHERE t.unidadesIndustrial = :unidadesIndustrial"),
    @NamedQuery(name = "TbUnidadUsoHistorico.findByUnidadesEstatal", query = "SELECT t FROM TbUnidadUsoHistorico t WHERE t.unidadesEstatal = :unidadesEstatal"),
    @NamedQuery(name = "TbUnidadUsoHistorico.findByUnidadesSocial", query = "SELECT t FROM TbUnidadUsoHistorico t WHERE t.unidadesSocial = :unidadesSocial"),
    @NamedQuery(name = "TbUnidadUsoHistorico.findByFechaRegistro", query = "SELECT t FROM TbUnidadUsoHistorico t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbUnidadUsoHistorico.findByIdUsuarioRegistro", query = "SELECT t FROM TbUnidadUsoHistorico t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbUnidadUsoHistorico.findByObservacion", query = "SELECT t FROM TbUnidadUsoHistorico t WHERE t.observacion = :observacion")})
public class TbUnidadUsoHistorico implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_historico_uu")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbUnidadUsoHistorico")
    @SequenceGenerator(name = "myGeneradorTbUnidadUsoHistorico", sequenceName = "tb_unidad_uso_historico_id_corr_historico_uu_seq", allocationSize = 1)
    private Long idCorrHistoricoUu;
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Column(name = "fecha_movimiento")
    @Temporal(TemporalType.DATE)
    private Date fechaMovimiento;
    @Column(name = "unidades_domestica_1")
    private Integer unidadesDomestica1;
    @Column(name = "unidades_domestica_2")
    private Integer unidadesDomestica2;
    @Column(name = "unidades_comercial")
    private Integer unidadesComercial;
    @Column(name = "unidades_industrial")
    private Integer unidadesIndustrial;
    @Column(name = "unidades_estatal")
    private Integer unidadesEstatal;
    @Column(name = "unidades_social")
    private Integer unidadesSocial;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Size(max = 8)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Size(max = 200)
    @Column(name = "observacion")
    private String observacion;

    public TbUnidadUsoHistorico() {
    }

    public TbUnidadUsoHistorico(Long idCorrHistoricoUu) {
        this.idCorrHistoricoUu = idCorrHistoricoUu;
    }

    public Long getIdCorrHistoricoUu() {
        return idCorrHistoricoUu;
    }

    public void setIdCorrHistoricoUu(Long idCorrHistoricoUu) {
        this.idCorrHistoricoUu = idCorrHistoricoUu;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Date getFechaMovimiento() {
        return fechaMovimiento;
    }

    public void setFechaMovimiento(Date fechaMovimiento) {
        this.fechaMovimiento = fechaMovimiento;
    }

    public Integer getUnidadesDomestica1() {
        return unidadesDomestica1;
    }

    public void setUnidadesDomestica1(Integer unidadesDomestica1) {
        this.unidadesDomestica1 = unidadesDomestica1;
    }

    public Integer getUnidadesDomestica2() {
        return unidadesDomestica2;
    }

    public void setUnidadesDomestica2(Integer unidadesDomestica2) {
        this.unidadesDomestica2 = unidadesDomestica2;
    }

    public Integer getUnidadesComercial() {
        return unidadesComercial;
    }

    public void setUnidadesComercial(Integer unidadesComercial) {
        this.unidadesComercial = unidadesComercial;
    }

    public Integer getUnidadesIndustrial() {
        return unidadesIndustrial;
    }

    public void setUnidadesIndustrial(Integer unidadesIndustrial) {
        this.unidadesIndustrial = unidadesIndustrial;
    }

    public Integer getUnidadesEstatal() {
        return unidadesEstatal;
    }

    public void setUnidadesEstatal(Integer unidadesEstatal) {
        this.unidadesEstatal = unidadesEstatal;
    }

    public Integer getUnidadesSocial() {
        return unidadesSocial;
    }

    public void setUnidadesSocial(Integer unidadesSocial) {
        this.unidadesSocial = unidadesSocial;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrHistoricoUu != null ? idCorrHistoricoUu.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbUnidadUsoHistorico)) {
            return false;
        }
        TbUnidadUsoHistorico other = (TbUnidadUsoHistorico) object;
        if ((this.idCorrHistoricoUu == null && other.idCorrHistoricoUu != null) || (this.idCorrHistoricoUu != null && !this.idCorrHistoricoUu.equals(other.idCorrHistoricoUu))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbUnidadUsoHistorico[ idCorrHistoricoUu=" + idCorrHistoricoUu + " ]";
    }
    
}
