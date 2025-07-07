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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_impresion_duplicados_recibos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbImpresionDuplicadosRecibos.findAll", query = "SELECT t FROM TbImpresionDuplicadosRecibos t"),
    @NamedQuery(name = "TbImpresionDuplicadosRecibos.findByIdCorrDuplicado", query = "SELECT t FROM TbImpresionDuplicadosRecibos t WHERE t.idCorrDuplicado = :idCorrDuplicado"),
    @NamedQuery(name = "TbImpresionDuplicadosRecibos.findByFechaImpresion", query = "SELECT t FROM TbImpresionDuplicadosRecibos t WHERE t.fechaImpresion = :fechaImpresion"),
    @NamedQuery(name = "TbImpresionDuplicadosRecibos.findByIdUsuarioImpresion", query = "SELECT t FROM TbImpresionDuplicadosRecibos t WHERE t.idUsuarioImpresion = :idUsuarioImpresion"),
    @NamedQuery(name = "TbImpresionDuplicadosRecibos.findByIdTipoMotivoImpresionT", query = "SELECT t FROM TbImpresionDuplicadosRecibos t WHERE t.idTipoMotivoImpresionT = :idTipoMotivoImpresionT")})
public class TbImpresionDuplicadosRecibos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_duplicado")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbImpresionDuplicadosRecibos")
    @SequenceGenerator(name="myGeneradorTbImpresionDuplicadosRecibos", sequenceName="tb_impresion_duplicados_recibos_id_corr_duplicado_seq",allocationSize=1)
    private Long idCorrDuplicado;
    @Column(name = "fecha_impresion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaImpresion;
    @Basic(optional = false)
    @Column(name = "id_usuario_impresion")
    private String idUsuarioImpresion;
    @Basic(optional = false)
    @Column(name = "id_tipo_motivo_impresion_t")
    private String idTipoMotivoImpresionT;
    @Basic(optional = false)
    @Column(name = "nombre_usuario_impresion")
    private String nombreUsuarioImpresion;
    @JoinColumn(name = "id_corr_recfac", referencedColumnName = "id_corr_recfac")
    @ManyToOne(optional = false)
    private TbReciboFacturacion tbReciboFacturacion;

    public TbImpresionDuplicadosRecibos() {
    }

    public TbImpresionDuplicadosRecibos(Long idCorrDuplicado) {
        this.idCorrDuplicado = idCorrDuplicado;
    }

    public TbImpresionDuplicadosRecibos(Long idCorrDuplicado, String idUsuarioImpresion, String idTipoMotivoImpresionT, String nombreUsuarioImpresion) {
        this.idCorrDuplicado = idCorrDuplicado;
        this.idUsuarioImpresion = idUsuarioImpresion;
        this.idTipoMotivoImpresionT = idTipoMotivoImpresionT;
        this.nombreUsuarioImpresion = nombreUsuarioImpresion;
    }

    public Long getIdCorrDuplicado() {
        return idCorrDuplicado;
    }

    public void setIdCorrDuplicado(Long idCorrDuplicado) {
        this.idCorrDuplicado = idCorrDuplicado;
    }

    public Date getFechaImpresion() {
        return fechaImpresion;
    }

    public void setFechaImpresion(Date fechaImpresion) {
        this.fechaImpresion = fechaImpresion;
    }

    public String getIdUsuarioImpresion() {
        return idUsuarioImpresion;
    }

    public void setIdUsuarioImpresion(String idUsuarioImpresion) {
        this.idUsuarioImpresion = idUsuarioImpresion;
    }

    public String getIdTipoMotivoImpresionT() {
        return idTipoMotivoImpresionT;
    }

    public void setIdTipoMotivoImpresionT(String idTipoMotivoImpresionT) {
        this.idTipoMotivoImpresionT = idTipoMotivoImpresionT;
    }
    
    public String getNombreUsuarioImpresion() {
        return nombreUsuarioImpresion;
    }

    public void setNombreUsuarioImpresion(String nombreUsuarioImpresion) {
        this.nombreUsuarioImpresion = nombreUsuarioImpresion;
    }
    
    public TbReciboFacturacion getTbReciboFacturacion() {
        return tbReciboFacturacion;
    }

    public void setTbReciboFacturacion(TbReciboFacturacion tbReciboFacturacion) {
        this.tbReciboFacturacion = tbReciboFacturacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrDuplicado != null ? idCorrDuplicado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbImpresionDuplicadosRecibos)) {
            return false;
        }
        TbImpresionDuplicadosRecibos other = (TbImpresionDuplicadosRecibos) object;
        if ((this.idCorrDuplicado == null && other.idCorrDuplicado != null) || (this.idCorrDuplicado != null && !this.idCorrDuplicado.equals(other.idCorrDuplicado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbImpresionDuplicadosRecibos[ idCorrDuplicado=" + idCorrDuplicado + " ]";
    }
    
}
