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
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author christian
 */
@Entity
@Table(name = "tb_medidores_robados")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbMedidoresRobados.findAll", query = "SELECT t FROM TbMedidoresRobados t"),
    @NamedQuery(name = "TbMedidoresRobados.findByNumSolicitud", query = "SELECT t FROM TbMedidoresRobados t WHERE t.numSolicitud = :numSolicitud"),
    @NamedQuery(name = "TbMedidoresRobados.findByIdMedidor", query = "SELECT t FROM TbMedidoresRobados t WHERE t.idMedidor = :idMedidor"),
    @NamedQuery(name = "TbMedidoresRobados.findByFechaReporteRobado", query = "SELECT t FROM TbMedidoresRobados t WHERE t.fechaReporteRobado = :fechaReporteRobado")})
public class TbMedidoresRobados implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_solicitud")
    private Long numSolicitud;
    @Basic(optional = false)
    @Column(name = "id_medidor")
    private String idMedidor;
    @Basic(optional = false)
    @Column(name = "fecha_reporte_robado")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaReporteRobado;

    public TbMedidoresRobados() {
    }

    public TbMedidoresRobados(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public TbMedidoresRobados(Long numSolicitud, String idMedidor, Date fechaReporteRobado) {
        this.numSolicitud = numSolicitud;
        this.idMedidor = idMedidor;
        this.fechaReporteRobado = fechaReporteRobado;
    }

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public Date getFechaReporteRobado() {
        return fechaReporteRobado;
    }

    public void setFechaReporteRobado(Date fechaReporteRobado) {
        this.fechaReporteRobado = fechaReporteRobado;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numSolicitud != null ? numSolicitud.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbMedidoresRobados)) {
            return false;
        }
        TbMedidoresRobados other = (TbMedidoresRobados) object;
        if ((this.numSolicitud == null && other.numSolicitud != null) || (this.numSolicitud != null && !this.numSolicitud.equals(other.numSolicitud))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "pruebas.TbMedidoresRobados[ numSolicitud=" + numSolicitud + " ]";
    }
    
}
