/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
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

/**
 *
 * @author pablojesus
 */
@Entity
@Table(name = "tb_reclamo_detalle_recibos")
@NamedQueries({
    @NamedQuery(name = "TbReclamoDetalleRecibos.findAll", query = "SELECT t FROM TbReclamoDetalleRecibos t"),
    @NamedQuery(name = "TbReclamoDetalleRecibos.findByIdCorrDetalleReclamoRecibos", query = "SELECT t FROM TbReclamoDetalleRecibos t WHERE t.idCorrDetalleReclamoRecibos = :idCorrDetalleReclamoRecibos"),
    @NamedQuery(name = "TbReclamoDetalleRecibos.findByIdEstadoDocumentoPagoT", query = "SELECT t FROM TbReclamoDetalleRecibos t WHERE t.idEstadoDocumentoPagoT = :idEstadoDocumentoPagoT")})
public class TbReclamoDetalleRecibos implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)    
    @Column(name = "id_corr_detalle_reclamo_recibos")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbReclamoDetalleRecibos")
    @SequenceGenerator(name="myGeneradorTbReclamoDetalleRecibos", sequenceName="se_corr_detalle_reclamo_recibos",allocationSize=1)
    private Long idCorrDetalleReclamoRecibos;
    @Column(name= "id_estado_documento_pago_t")
    private Integer idEstadoDocumentoPagoT;
    @JoinColumn(name = "id_corr_reclamo", referencedColumnName = "id_corr_reclamo")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbReclamo tbReclamo;
    @JoinColumn(name = "id_corr_recfac", referencedColumnName = "id_corr_recfac")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)    
    private TbReciboFacturacion tbReciboFacturacion;

    public TbReclamoDetalleRecibos() {
    }

    public TbReclamoDetalleRecibos(Long idCorrDetalleReclamoRecibos) {
        this.idCorrDetalleReclamoRecibos = idCorrDetalleReclamoRecibos;
    }

    public Long getIdCorrDetalleReclamoRecibos() {
        return idCorrDetalleReclamoRecibos;
    }

    public void setIdCorrDetalleReclamoRecibos(Long idCorrDetalleReclamoRecibos) {
        this.idCorrDetalleReclamoRecibos = idCorrDetalleReclamoRecibos;
    }

    public TbReclamo getTbReclamo() {
        return tbReclamo;
    }

    public void setTbReclamo(TbReclamo tbReclamo) {
        this.tbReclamo = tbReclamo;
    }

    public TbReciboFacturacion getTbReciboFacturacion() {
        return tbReciboFacturacion;
    }

    public Integer getIdEstadoDocumentoPagoT() {
        return idEstadoDocumentoPagoT;
    }

    public void setIdEstadoDocumentoPagoT(Integer idEstadoDocumentoPagoT) {
        this.idEstadoDocumentoPagoT = idEstadoDocumentoPagoT;
    }
    
    public void setTbReciboFacturacion(TbReciboFacturacion tbReciboFacturacion) {
        this.tbReciboFacturacion = tbReciboFacturacion;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrDetalleReclamoRecibos != null ? idCorrDetalleReclamoRecibos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReclamoDetalleRecibos)) {
            return false;
        }
        TbReclamoDetalleRecibos other = (TbReclamoDetalleRecibos) object;
        if ((this.idCorrDetalleReclamoRecibos == null && other.idCorrDetalleReclamoRecibos != null) || (this.idCorrDetalleReclamoRecibos != null && !this.idCorrDetalleReclamoRecibos.equals(other.idCorrDetalleReclamoRecibos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbReclamoDetalleRecibos{" + "idCorrDetalleReclamoRecibos=" + idCorrDetalleReclamoRecibos + ", idEstadoDocumentoPagoT=" + idEstadoDocumentoPagoT + ", tbReclamo=" + tbReclamo + ", tbReciboFacturacion=" + tbReciboFacturacion + '}';
    }
}

