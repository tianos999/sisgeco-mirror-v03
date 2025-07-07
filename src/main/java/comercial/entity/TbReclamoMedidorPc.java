/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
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

/**
 *
 * @author pjatoche
 */
@Entity
@Table(name = "tb_reclamo_medidor_pc")
@NamedQueries({
    @NamedQuery(name = "TbReclamoMedidorPc.findAll", query = "SELECT t FROM TbReclamoMedidorPc t"),
    @NamedQuery(name = "TbReclamoMedidorPc.findByIdCorrReclamoMedidorPc", query = "SELECT t FROM TbReclamoMedidorPc t WHERE t.idCorrReclamoMedidorPc = :idCorrReclamoMedidorPc"),
    @NamedQuery(name = "TbReclamoMedidorPc.findByIdMedidor", query = "SELECT t FROM TbReclamoMedidorPc t WHERE t.idMedidor = :idMedidor"),
    @NamedQuery(name = "TbReclamoMedidorPc.findByIdResultadoT", query = "SELECT t FROM TbReclamoMedidorPc t WHERE t.idResultadoT = :idResultadoT"),
    @NamedQuery(name = "TbReclamoMedidorPc.findByNumPrueba", query = "SELECT t FROM TbReclamoMedidorPc t WHERE t.numPrueba = :numPrueba"),
    @NamedQuery(name = "TbReclamoMedidorPc.findByFechaPc", query = "SELECT t FROM TbReclamoMedidorPc t WHERE t.fechaPc = :fechaPc")})
public class TbReclamoMedidorPc implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_reclamo_medidor_pc")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbReclamoMedidorPc")
    @SequenceGenerator(name="myGeneradorTbReclamoMedidorPc", sequenceName="se_corr_reclamo_medidor_pc",allocationSize=1)
    private Long idCorrReclamoMedidorPc;
    @Basic(optional = false)
    @Column(name = "id_medidor")
    private String idMedidor;
    @Column(name = "id_resultado_t")
    private String idResultadoT;
    @Column(name = "num_prueba")
    private Integer numPrueba;
    @Column(name = "fecha_pc")
    @Temporal(TemporalType.DATE)
    private Date fechaPc;
    @JoinColumn(name = "id_corr_recurso_reconsideracion", referencedColumnName = "id_corr_recurso_reconsideracion")
    @ManyToOne(fetch = FetchType.LAZY)
    private TbRecursoReconsideracion tbRecursoReconsideracion;
    @JoinColumn(name = "id_corr_reclamo", referencedColumnName = "id_corr_reclamo")
    @ManyToOne(fetch = FetchType.LAZY)
    private TbReclamo tbReclamo;

    public TbReclamoMedidorPc() {
    }

    public TbReclamoMedidorPc(Long idCorrReclamoMedidorPc) {
        this.idCorrReclamoMedidorPc = idCorrReclamoMedidorPc;
    }

    public TbReclamoMedidorPc(Long idCorrReclamoMedidorPc, String idMedidor) {
        this.idCorrReclamoMedidorPc = idCorrReclamoMedidorPc;
        this.idMedidor = idMedidor;
    }

    public Long getIdCorrReclamoMedidorPc() {
        return idCorrReclamoMedidorPc;
    }

    public void setIdCorrReclamoMedidorPc(Long idCorrReclamoMedidorPc) {
        this.idCorrReclamoMedidorPc = idCorrReclamoMedidorPc;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getIdResultadoT() {
        return idResultadoT;
    }

    public void setIdResultadoT(String idResultadoT) {
        this.idResultadoT = idResultadoT;
    }

    public Integer getNumPrueba() {
        return numPrueba;
    }

    public void setNumPrueba(Integer numPrueba) {
        this.numPrueba = numPrueba;
    }

    public Date getFechaPc() {
        return fechaPc;
    }

    public void setFechaPc(Date fechaPc) {
        this.fechaPc = fechaPc;
    }

    public TbRecursoReconsideracion getTbRecursoReconsideracion() {
        return tbRecursoReconsideracion;
    }

    public void setTbRecursoReconsideracion(TbRecursoReconsideracion tbRecursoReconsideracion) {
        this.tbRecursoReconsideracion = tbRecursoReconsideracion;
    }

    public TbReclamo getTbReclamo() {
        return tbReclamo;
    }

    public void setTbReclamo(TbReclamo tbReclamo) {
        this.tbReclamo = tbReclamo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrReclamoMedidorPc != null ? idCorrReclamoMedidorPc.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReclamoMedidorPc)) {
            return false;
        }
        TbReclamoMedidorPc other = (TbReclamoMedidorPc) object;
        if ((this.idCorrReclamoMedidorPc == null && other.idCorrReclamoMedidorPc != null) || (this.idCorrReclamoMedidorPc != null && !this.idCorrReclamoMedidorPc.equals(other.idCorrReclamoMedidorPc))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbReclamoMedidorPc[ idCorrReclamoMedidorPc=" + idCorrReclamoMedidorPc + " ]";
    }
    
}
