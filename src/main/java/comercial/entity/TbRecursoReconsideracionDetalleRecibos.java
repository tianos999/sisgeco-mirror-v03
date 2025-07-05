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
 * @author pjatoche
 */
@Entity
@Table(name = "tb_recurso_reconsideracion_detalle_recibos")
@NamedQueries({
    @NamedQuery(name = "TbRecursoReconsideracionDetalleRecibos.findAll", query = "SELECT t FROM TbRecursoReconsideracionDetalleRecibos t"),
    @NamedQuery(name = "TbRecursoReconsideracionDetalleRecibos.findByIdCorrRecursoReconsideracionDetalleRecibos", query = "SELECT t FROM TbRecursoReconsideracionDetalleRecibos t WHERE t.idCorrRecursoReconsideracionDetalleRecibos = :idCorrRecursoReconsideracionDetalleRecibos")})
public class TbRecursoReconsideracionDetalleRecibos implements Serializable {
    private static final long serialVersionUID = 1L;    
    @Id
    @GeneratedValue(strategy=GenerationType.SEQUENCE, generator= "myGeneratorTbRecursoReconsideracionDetalleRecibos")
    @SequenceGenerator(name="myGeneratorTbRecursoReconsideracionDetalleRecibos", sequenceName="tb_recurso_reconsideracion_de_id_corr_recurso_reconsideraci_seq", allocationSize=1)
    @Basic(optional = false)
    @Column(name = "id_corr_recurso_reconsideracion_detalle_recibos")    
    private Long idCorrRecursoReconsideracionDetalleRecibos;
    @Column(name= "id_estado_documento_pago_t")
    private Integer idEstadoDocumentoPagoT;
    @JoinColumn(name = "id_corr_recurso_reconsideracion", referencedColumnName = "id_corr_recurso_reconsideracion")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbRecursoReconsideracion tbRecursoReconsideracion;
    @JoinColumn(name = "id_corr_recfac", referencedColumnName = "id_corr_recfac")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbReciboFacturacion tbReciboFacturacion;

    public TbRecursoReconsideracionDetalleRecibos() {
    }

    public TbRecursoReconsideracionDetalleRecibos(Long idCorrRecursoReconsideracionDetalleRecibos) {
        this.idCorrRecursoReconsideracionDetalleRecibos = idCorrRecursoReconsideracionDetalleRecibos;
    }

    public Long getIdCorrRecursoReconsideracionDetalleRecibos() {
        return idCorrRecursoReconsideracionDetalleRecibos;
    }

    public void setIdCorrRecursoReconsideracionDetalleRecibos(Long idCorrRecursoReconsideracionDetalleRecibos) {
        this.idCorrRecursoReconsideracionDetalleRecibos = idCorrRecursoReconsideracionDetalleRecibos;
    }

    public TbRecursoReconsideracion getTbRecursoReconsideracion() {
        return tbRecursoReconsideracion;
    }

    public void setTbRecursoReconsideracion(TbRecursoReconsideracion tbRecursoReconsideracion) {
        this.tbRecursoReconsideracion = tbRecursoReconsideracion;
    }

    public TbReciboFacturacion getTbReciboFacturacion() {
        return tbReciboFacturacion;
    }

    public void setTbReciboFacturacion(TbReciboFacturacion tbReciboFacturacion) {
        this.tbReciboFacturacion = tbReciboFacturacion;
    }

    public Integer getIdEstadoDocumentoPagoT() {
        return idEstadoDocumentoPagoT;
    }

    public void setIdEstadoDocumentoPagoT(Integer idEstadoDocumentoPagoT) {
        this.idEstadoDocumentoPagoT = idEstadoDocumentoPagoT;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrRecursoReconsideracionDetalleRecibos != null ? idCorrRecursoReconsideracionDetalleRecibos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRecursoReconsideracionDetalleRecibos)) {
            return false;
        }
        TbRecursoReconsideracionDetalleRecibos other = (TbRecursoReconsideracionDetalleRecibos) object;
        if ((this.idCorrRecursoReconsideracionDetalleRecibos == null && other.idCorrRecursoReconsideracionDetalleRecibos != null) || (this.idCorrRecursoReconsideracionDetalleRecibos != null && !this.idCorrRecursoReconsideracionDetalleRecibos.equals(other.idCorrRecursoReconsideracionDetalleRecibos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbRecursoReconsideracionDetalleRecibos[ idCorrRecursoReconsideracionDetalleRecibos=" + idCorrRecursoReconsideracionDetalleRecibos + " ]";
    }
    
}
