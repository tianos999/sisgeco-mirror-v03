/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author Administrador
 */
@Entity
@Table(name = "tb_planilla_bancos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbPlanillaBancos.findAll", query = "SELECT t FROM TbPlanillaBancos t"),
    @NamedQuery(name = "TbPlanillaBancos.findByIdCorrTbPlanillaBancos", query = "SELECT t FROM TbPlanillaBancos t WHERE t.idCorrTbPlanillaBancos = :idCorrTbPlanillaBancos"),
    @NamedQuery(name = "TbPlanillaBancos.findByIdEntidadFinancieraT", query = "SELECT t FROM TbPlanillaBancos t WHERE t.idEntidadFinancieraT = :idEntidadFinancieraT"),
    @NamedQuery(name = "TbPlanillaBancos.findByNombrePlanilla", query = "SELECT t FROM TbPlanillaBancos t WHERE t.nombrePlanilla = :nombrePlanilla"),
    @NamedQuery(name = "TbPlanillaBancos.findByFechaPlanilla", query = "SELECT t FROM TbPlanillaBancos t WHERE t.fechaPlanilla = :fechaPlanilla"),
    @NamedQuery(name = "TbPlanillaBancos.findByFechaRegistro", query = "SELECT t FROM TbPlanillaBancos t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbPlanillaBancos.findByIdUsuarioProceso", query = "SELECT t FROM TbPlanillaBancos t WHERE t.idUsuarioProceso = :idUsuarioProceso"),
    @NamedQuery(name = "TbPlanillaBancos.findByFlagProcesadoCompleto", query = "SELECT t FROM TbPlanillaBancos t WHERE t.flagProcesadoCompleto = :flagProcesadoCompleto")})
public class TbPlanillaBancos implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_tb_planilla_bancos")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbPlanillaBancos")
    @SequenceGenerator(name="myGeneradorTbPlanillaBancos", sequenceName="tb_planilla_bancos_id_corr_tb_planilla_bancos_seq",allocationSize=1)
    private Long idCorrTbPlanillaBancos;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_entidad_financiera_t")
    private String idEntidadFinancieraT;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "nombre_planilla")
    private String nombrePlanilla;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_planilla")
    @Temporal(TemporalType.DATE)
    private Date fechaPlanilla;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "id_usuario_proceso")
    private String idUsuarioProceso;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_procesado_completo")
    private boolean flagProcesadoCompleto;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbPlanillaBancos")
    private Collection<TbPlanillaBancosDetalle> tbPlanillaBancosDetalleCollection;

    public TbPlanillaBancos() {
    }

    public TbPlanillaBancos(Long idCorrTbPlanillaBancos) {
        this.idCorrTbPlanillaBancos = idCorrTbPlanillaBancos;
    }

    public TbPlanillaBancos(Long idCorrTbPlanillaBancos, String idEntidadFinancieraT, String nombrePlanilla, Date fechaPlanilla, Date fechaRegistro, String idUsuarioProceso, boolean flagProcesadoCompleto) {
        this.idCorrTbPlanillaBancos = idCorrTbPlanillaBancos;
        this.idEntidadFinancieraT = idEntidadFinancieraT;
        this.nombrePlanilla = nombrePlanilla;
        this.fechaPlanilla = fechaPlanilla;
        this.fechaRegistro = fechaRegistro;
        this.idUsuarioProceso = idUsuarioProceso;
        this.flagProcesadoCompleto = flagProcesadoCompleto;
    }

    public Long getIdCorrTbPlanillaBancos() {
        return idCorrTbPlanillaBancos;
    }

    public void setIdCorrTbPlanillaBancos(Long idCorrTbPlanillaBancos) {
        this.idCorrTbPlanillaBancos = idCorrTbPlanillaBancos;
    }

    public String getIdEntidadFinancieraT() {
        return idEntidadFinancieraT;
    }

    public void setIdEntidadFinancieraT(String idEntidadFinancieraT) {
        this.idEntidadFinancieraT = idEntidadFinancieraT;
    }

    public String getNombrePlanilla() {
        return nombrePlanilla;
    }

    public void setNombrePlanilla(String nombrePlanilla) {
        this.nombrePlanilla = nombrePlanilla;
    }

    public Date getFechaPlanilla() {
        return fechaPlanilla;
    }

    public void setFechaPlanilla(Date fechaPlanilla) {
        this.fechaPlanilla = fechaPlanilla;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdUsuarioProceso() {
        return idUsuarioProceso;
    }

    public void setIdUsuarioProceso(String idUsuarioProceso) {
        this.idUsuarioProceso = idUsuarioProceso;
    }

    public boolean getFlagProcesadoCompleto() {
        return flagProcesadoCompleto;
    }

    public void setFlagProcesadoCompleto(boolean flagProcesadoCompleto) {
        this.flagProcesadoCompleto = flagProcesadoCompleto;
    }

    @XmlTransient
    public Collection<TbPlanillaBancosDetalle> getTbPlanillaBancosDetalleCollection() {
        return tbPlanillaBancosDetalleCollection;
    }

    public void setTbPlanillaBancosDetalleCollection(Collection<TbPlanillaBancosDetalle> tbPlanillaBancosDetalleCollection) {
        this.tbPlanillaBancosDetalleCollection = tbPlanillaBancosDetalleCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTbPlanillaBancos != null ? idCorrTbPlanillaBancos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbPlanillaBancos)) {
            return false;
        }
        TbPlanillaBancos other = (TbPlanillaBancos) object;
        if ((this.idCorrTbPlanillaBancos == null && other.idCorrTbPlanillaBancos != null) || (this.idCorrTbPlanillaBancos != null && !this.idCorrTbPlanillaBancos.equals(other.idCorrTbPlanillaBancos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sisgeco.entity.TbPlanillaBancos[ idCorrTbPlanillaBancos=" + idCorrTbPlanillaBancos + " ]";
    }
    
}
