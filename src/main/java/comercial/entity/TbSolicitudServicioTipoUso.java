/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author EPS GRAU - OFIN
 */
@Entity
@Table(name = "tb_solicitud_servicio_tipo_uso")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSolicitudServicioTipoUso.findAll", query = "SELECT t FROM TbSolicitudServicioTipoUso t"),
    @NamedQuery(name = "TbSolicitudServicioTipoUso.findByIdCorrTipoUso", query = "SELECT t FROM TbSolicitudServicioTipoUso t WHERE t.idCorrTipoUso = :idCorrTipoUso"),
    @NamedQuery(name = "TbSolicitudServicioTipoUso.findByIdTipoUso", query = "SELECT t FROM TbSolicitudServicioTipoUso t WHERE t.idTipoUso = :idTipoUso"),
    @NamedQuery(name = "TbSolicitudServicioTipoUso.findByCantidad", query = "SELECT t FROM TbSolicitudServicioTipoUso t WHERE t.cantidad = :cantidad")})
public class TbSolicitudServicioTipoUso implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_tipo_uso")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbSolicitudServicioTipoUso")
    @SequenceGenerator(name = "myGeneradorTbSolicitudServicioTipoUso", sequenceName = "tb_solicitud_servicio_tipo_uso_id_corr_tipo_uso_seq", allocationSize = 1)
    private Long idCorrTipoUso;
    @Basic(optional = false)
    @Column(name = "id_tipo_uso")
    private int idTipoUso;
    @Basic(optional = false)
    @Column(name = "cantidad")
    private int cantidad;
    @JoinColumn(name = "num_solicitud", referencedColumnName = "num_solicitud")
    @ManyToOne(optional = false)
    private TbSolicitudServicio tbSolicitudServicio;

    public TbSolicitudServicioTipoUso() {
    }

    public TbSolicitudServicioTipoUso(Long idCorrTipoUso) {
        this.idCorrTipoUso = idCorrTipoUso;
    }

    public TbSolicitudServicioTipoUso(int idTipoUso, int cantidad) {
        this.idTipoUso = idTipoUso;
        this.cantidad = cantidad;
    }

    public Long getIdCorrTipoUso() {
        return idCorrTipoUso;
    }

    public void setIdCorrTipoUso(Long idCorrTipoUso) {
        this.idCorrTipoUso = idCorrTipoUso;
    }

    public int getIdTipoUso() {
        return idTipoUso;
    }

    public void setIdTipoUso(int idTipoUso) {
        this.idTipoUso = idTipoUso;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public TbSolicitudServicio getTbSolicitudServicio() {
        return tbSolicitudServicio;
    }

    public void setTbSolicitudServicio(TbSolicitudServicio tbSolicitudServicio) {
        this.tbSolicitudServicio = tbSolicitudServicio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTipoUso != null ? idCorrTipoUso.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSolicitudServicioTipoUso)) {
            return false;
        }
        TbSolicitudServicioTipoUso other = (TbSolicitudServicioTipoUso) object;
        if ((this.idCorrTipoUso == null && other.idCorrTipoUso != null) || (this.idCorrTipoUso != null && !this.idCorrTipoUso.equals(other.idCorrTipoUso))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSolicitudServicioTipoUso[ idCorrTipoUso=" + idCorrTipoUso + " ]";
    }
    
}
