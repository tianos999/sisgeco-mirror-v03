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
import jakarta.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Administrador
 */
@Entity
@Table(name = "tb_planilla_bancos_detalle")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbPlanillaBancosDetalle.findAll", query = "SELECT t FROM TbPlanillaBancosDetalle t"),
    @NamedQuery(name = "TbPlanillaBancosDetalle.findByIdCorrPlanillaBancosDetalle", query = "SELECT t FROM TbPlanillaBancosDetalle t WHERE t.idCorrPlanillaBancosDetalle = :idCorrPlanillaBancosDetalle"),
    @NamedQuery(name = "TbPlanillaBancosDetalle.findByNumInscripcion", query = "SELECT t FROM TbPlanillaBancosDetalle t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbPlanillaBancosDetalle.findByMontoOriginal", query = "SELECT t FROM TbPlanillaBancosDetalle t WHERE t.montoOriginal = :montoOriginal"),
    @NamedQuery(name = "TbPlanillaBancosDetalle.findByMontoActual", query = "SELECT t FROM TbPlanillaBancosDetalle t WHERE t.montoActual = :montoActual"),
    @NamedQuery(name = "TbPlanillaBancosDetalle.findByFlagProcesadoCompleto", query = "SELECT t FROM TbPlanillaBancosDetalle t WHERE t.flagProcesadoCompleto = :flagProcesadoCompleto"),
    @NamedQuery(name = "TbPlanillaBancosDetalle.findByMomentoUltimoProceso", query = "SELECT t FROM TbPlanillaBancosDetalle t WHERE t.momentoUltimoProceso = :momentoUltimoProceso")})
public class TbPlanillaBancosDetalle implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_planilla_bancos_detalle")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbPlanillaBancosDetalle")
    @SequenceGenerator(name="myGeneradorTbPlanillaBancosDetalle", sequenceName="tb_planilla_bancos_detalle_id_corr_planilla_bancos_detalle_seq",allocationSize=1)    
    private Long idCorrPlanillaBancosDetalle;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_inscripcion")
    private long numInscripcion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "monto_original")
    private BigDecimal montoOriginal;
    @Basic(optional = false)
    @NotNull
    @Column(name = "monto_actual")
    private BigDecimal montoActual;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_procesado_completo")
    private boolean flagProcesadoCompleto;
    @Basic(optional = false)
    @NotNull
    @Column(name = "momento_ultimo_proceso")
    @Temporal(TemporalType.DATE)
    private Date momentoUltimoProceso;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_real_pago")
    @Temporal(TemporalType.DATE)
    private Date fechaRealPago;
    @JoinColumn(name = "id_corr_tb_planilla_bancos", referencedColumnName = "id_corr_tb_planilla_bancos")
    @ManyToOne(optional = false)
    private TbPlanillaBancos tbPlanillaBancos;

    public TbPlanillaBancosDetalle() {
    }

    public TbPlanillaBancosDetalle(Long idCorrPlanillaBancosDetalle) {
        this.idCorrPlanillaBancosDetalle = idCorrPlanillaBancosDetalle;
    }

    public TbPlanillaBancosDetalle(Long idCorrPlanillaBancosDetalle, long numInscripcion, BigDecimal montoOriginal, BigDecimal montoActual, boolean flagProcesadoCompleto, Date momentoUltimoProceso) {
        this.idCorrPlanillaBancosDetalle = idCorrPlanillaBancosDetalle;
        this.numInscripcion = numInscripcion;
        this.montoOriginal = montoOriginal;
        this.montoActual = montoActual;
        this.flagProcesadoCompleto = flagProcesadoCompleto;
        this.momentoUltimoProceso = momentoUltimoProceso;
    }

    public Long getIdCorrPlanillaBancosDetalle() {
        return idCorrPlanillaBancosDetalle;
    }

    public void setIdCorrPlanillaBancosDetalle(Long idCorrPlanillaBancosDetalle) {
        this.idCorrPlanillaBancosDetalle = idCorrPlanillaBancosDetalle;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public BigDecimal getMontoOriginal() {
        return montoOriginal;
    }

    public void setMontoOriginal(BigDecimal montoOriginal) {
        this.montoOriginal = montoOriginal;
    }

    public BigDecimal getMontoActual() {
        return montoActual;
    }

    public void setMontoActual(BigDecimal montoActual) {
        this.montoActual = montoActual;
    }

    public boolean getFlagProcesadoCompleto() {
        return flagProcesadoCompleto;
    }

    public void setFlagProcesadoCompleto(boolean flagProcesadoCompleto) {
        this.flagProcesadoCompleto = flagProcesadoCompleto;
    }

    public Date getMomentoUltimoProceso() {
        return momentoUltimoProceso;
    }

    public void setMomentoUltimoProceso(Date momentoUltimoProceso) {
        this.momentoUltimoProceso = momentoUltimoProceso;
    }

    public TbPlanillaBancos getTbPlanillaBancos() {
        return tbPlanillaBancos;
    }

    public void setTbPlanillaBancos(TbPlanillaBancos tbPlanillaBancos) {
        this.tbPlanillaBancos = tbPlanillaBancos;
    }

    public Date getFechaRealPago() {
        return fechaRealPago;
    }

    public void setFechaRealPago(Date fechaRealPago) {
        this.fechaRealPago = fechaRealPago;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrPlanillaBancosDetalle != null ? idCorrPlanillaBancosDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbPlanillaBancosDetalle)) {
            return false;
        }
        TbPlanillaBancosDetalle other = (TbPlanillaBancosDetalle) object;
        if ((this.idCorrPlanillaBancosDetalle == null && other.idCorrPlanillaBancosDetalle != null) || (this.idCorrPlanillaBancosDetalle != null && !this.idCorrPlanillaBancosDetalle.equals(other.idCorrPlanillaBancosDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sisgeco.entity.TbPlanillaBancosDetalle[ idCorrPlanillaBancosDetalle=" + idCorrPlanillaBancosDetalle + " ]";
    }
    
}
