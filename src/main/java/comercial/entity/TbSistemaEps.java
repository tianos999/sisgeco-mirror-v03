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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_sistema_eps")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSistemaEps.findAll", query = "SELECT t FROM TbSistemaEps t"),
    @NamedQuery(name = "TbSistemaEps.findByIdSistema", query = "SELECT t FROM TbSistemaEps t WHERE t.idSistema = :idSistema"),
    @NamedQuery(name = "TbSistemaEps.findByNombreSistema", query = "SELECT t FROM TbSistemaEps t WHERE t.nombreSistema = :nombreSistema"),
    @NamedQuery(name = "TbSistemaEps.findByIdEstadoSistemaT", query = "SELECT t FROM TbSistemaEps t WHERE t.idEstadoSistemaT = :idEstadoSistemaT"),
    @NamedQuery(name = "TbSistemaEps.findByFechaCambioEstado", query = "SELECT t FROM TbSistemaEps t WHERE t.fechaCambioEstado = :fechaCambioEstado")})
public class TbSistemaEps implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_sistema")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbSistemaEps")
    @SequenceGenerator(name="myGeneradorTbSistemaEps", sequenceName="tb_sistema_id_sistema_seq",allocationSize=1)
    private Integer idSistema;
    @Basic(optional = false)
    @Column(name = "nombre_sistema")
    private String nombreSistema;
    @Basic(optional = false)
    @Column(name = "id_estado_sistema_t")
    private String idEstadoSistemaT;
    @Column(name = "fecha_cambio_estado")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCambioEstado;

    public TbSistemaEps() {
    }

    public TbSistemaEps(Integer idSistema) {
        this.idSistema = idSistema;
    }

    public TbSistemaEps(Integer idSistema, String nombreSistema, String idEstadoSistemaT) {
        this.idSistema = idSistema;
        this.nombreSistema = nombreSistema;
        this.idEstadoSistemaT = idEstadoSistemaT;
    }

    public Integer getIdSistema() {
        return idSistema;
    }

    public void setIdSistema(Integer idSistema) {
        this.idSistema = idSistema;
    }

    public String getNombreSistema() {
        return nombreSistema;
    }

    public void setNombreSistema(String nombreSistema) {
        this.nombreSistema = nombreSistema;
    }

    public String getIdEstadoSistemaT() {
        return idEstadoSistemaT;
    }

    public void setIdEstadoSistemaT(String idEstadoSistemaT) {
        this.idEstadoSistemaT = idEstadoSistemaT;
    }

    public Date getFechaCambioEstado() {
        return fechaCambioEstado;
    }

    public void setFechaCambioEstado(Date fechaCambioEstado) {
        this.fechaCambioEstado = fechaCambioEstado;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idSistema != null ? idSistema.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSistemaEps)) {
            return false;
        }
        TbSistemaEps other = (TbSistemaEps) object;
        if ((this.idSistema == null && other.idSistema != null) || (this.idSistema != null && !this.idSistema.equals(other.idSistema))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbSistemaEps[ idSistema=" + idSistema + " ]";
    }
    
}
