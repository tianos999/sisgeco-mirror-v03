/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author test
 */
@Entity
@Table(name = "tb_predio_deudas_pendientes_recibos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbPredioDeudasPendientesRecibos.findAll", query = "SELECT t FROM TbPredioDeudasPendientesRecibos t"),    
    @NamedQuery(name = "TbPredioDeudasPendientesRecibos.findByIdCorrSaneamientoRecibos", query = "SELECT t FROM TbPredioDeudasPendientesRecibos t WHERE t.idCorrSaneamientoRecibos = :idCorrSaneamientoRecibos"),
    @NamedQuery(name = "TbPredioDeudasPendientesRecibos.findByMontoSaneamiento", query = "SELECT t FROM TbPredioDeudasPendientesRecibos t WHERE t.montoSaneamiento = :montoSaneamiento")})
public class TbPredioDeudasPendientesRecibos implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbReclamo")
    @SequenceGenerator(name = "myGeneradorTbReclamo", sequenceName = "tb_predio_deudas_pendientes_rec_id_corr_saneamiento_recibos_seq", allocationSize = 1)
    @Column(name = "id_corr_saneamiento_recibos", nullable = false)
    private Long idCorrSaneamientoRecibos;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto_saneamiento")
    private BigDecimal montoSaneamiento;
    @JoinColumn(name = "id_corr_recfac", referencedColumnName = "id_corr_recfac")
    @ManyToOne
    private TbReciboFacturacion tbReciboFacturacion;
    @JoinColumn(name = "id_corr_predio_deuda_saneamiento", referencedColumnName = "id_corr_predio_deuda_saneamiento")
    @ManyToOne(optional = false)
    private TbPredioDeudasPendientes tbPredioDeudasPendientes;
    @JoinColumn(name = "id_corr_tb_nota", referencedColumnName = "id_corr_tb_nota")
    @ManyToOne
    private TbNota tbNota;

    public TbPredioDeudasPendientesRecibos() {
    }

    public TbPredioDeudasPendientesRecibos(Long idCorrSaneamientoRecibos) {
        this.idCorrSaneamientoRecibos = idCorrSaneamientoRecibos;
    }

    public TbPredioDeudasPendientesRecibos(Long idCorrSaneamientoRecibos, BigDecimal montoSaneamiento) {
        this.idCorrSaneamientoRecibos = idCorrSaneamientoRecibos;
        this.montoSaneamiento = montoSaneamiento;
    }

    public Long getIdCorrSaneamientoRecibos() {
        return idCorrSaneamientoRecibos;
    }

    public void setIdCorrSaneamientoRecibos(Long idCorrSaneamientoRecibos) {
        this.idCorrSaneamientoRecibos = idCorrSaneamientoRecibos;
    }

    public BigDecimal getMontoSaneamiento() {
        return montoSaneamiento;
    }

    public void setMontoSaneamiento(BigDecimal montoSaneamiento) {
        this.montoSaneamiento = montoSaneamiento;
    }

    public TbReciboFacturacion getTbReciboFacturacion() {
        return tbReciboFacturacion;
    }

    public void setTbReciboFacturacion(TbReciboFacturacion tbReciboFacturacion) {
        this.tbReciboFacturacion = tbReciboFacturacion;
    }

    public TbNota getTbNota() {
        return tbNota;
    }

    public void setTbNota(TbNota tbNota) {
        this.tbNota = tbNota;
    }

    public TbPredioDeudasPendientes getTbPredioDeudasPendientes() {
        return tbPredioDeudasPendientes;
    }

    public void setTbPredioDeudasPendientes(TbPredioDeudasPendientes tbPredioDeudasPendientes) {
        this.tbPredioDeudasPendientes = tbPredioDeudasPendientes;
    }

    

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrSaneamientoRecibos != null ? idCorrSaneamientoRecibos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbPredioDeudasPendientesRecibos)) {
            return false;
        }
        TbPredioDeudasPendientesRecibos other = (TbPredioDeudasPendientesRecibos) object;
        if ((this.idCorrSaneamientoRecibos == null && other.idCorrSaneamientoRecibos != null) || (this.idCorrSaneamientoRecibos != null && !this.idCorrSaneamientoRecibos.equals(other.idCorrSaneamientoRecibos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbPredioDeudasPendientesRecibos{" + "idCorrSaneamientoRecibos=" + idCorrSaneamientoRecibos + ", montoSaneamiento=" + montoSaneamiento + ", tbReciboFacturacion=" + tbReciboFacturacion + ", tbPredioDeudasPendientes=" + tbPredioDeudasPendientes + ", tbNota=" + tbNota + '}';
    }
}
