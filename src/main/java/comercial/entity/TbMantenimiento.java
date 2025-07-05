/*
 * To change this template, choose Tools | Templates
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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_mantenimiento")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbMantenimiento.findAll", query = "SELECT t FROM TbMantenimiento t"),
    @NamedQuery(name = "TbMantenimiento.findByIdMantenimiento", query = "SELECT t FROM TbMantenimiento t WHERE t.idMantenimiento = :idMantenimiento"),
    @NamedQuery(name = "TbMantenimiento.findByIdMedidor", query = "SELECT t FROM TbMantenimiento t WHERE t.idMedidor = :idMedidor"),
    @NamedQuery(name = "TbMantenimiento.findByIdMotivo", query = "SELECT t FROM TbMantenimiento t WHERE t.idMotivo = :idMotivo"),
    @NamedQuery(name = "TbMantenimiento.findByFecMantenimiento", query = "SELECT t FROM TbMantenimiento t WHERE t.fecMantenimiento = :fecMantenimiento"),
    @NamedQuery(name = "TbMantenimiento.findByObservacion", query = "SELECT t FROM TbMantenimiento t WHERE t.observacion = :observacion"),
    @NamedQuery(name = "TbMantenimiento.findByIdOperacionT", query = "SELECT t FROM TbMantenimiento t WHERE t.idOperacionT = :idOperacionT")})
public class TbMantenimiento implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_mantenimiento")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbMantenimiento")
    @SequenceGenerator(name="myGeneradorTbMantenimiento", sequenceName="se_mantenimiento",allocationSize=1)
    private Integer idMantenimiento;
    @Column(name = "id_medidor")
    private String idMedidor;
    @Column(name = "id_motivo")
    private String idMotivo;
    @Column(name = "fec_mantenimiento")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecMantenimiento;
    @Column(name = "observacion")
    private String observacion;
    @Basic(optional = false)
    @Column(name = "id_operacion_t")
    private String idOperacionT;
    @JoinColumn(name = "num_movimiento", referencedColumnName = "num_movimiento")
    @ManyToOne
    private TbMovimientoMedidor tbMovimientoMedidor;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbMantenimiento")
    private Collection<TbDetalleMantenimiento> tbDetalleMantenimientoCollection;

    public TbMantenimiento() {
    }

    public TbMantenimiento(Integer idMantenimiento) {
        this.idMantenimiento = idMantenimiento;
    }

    public TbMantenimiento(Integer idMantenimiento, String idOperacionT) {
        this.idMantenimiento = idMantenimiento;
        this.idOperacionT = idOperacionT;
    }

    public Integer getIdMantenimiento() {
        return idMantenimiento;
    }

    public void setIdMantenimiento(Integer idMantenimiento) {
        this.idMantenimiento = idMantenimiento;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getIdMotivo() {
        return idMotivo;
    }

    public void setIdMotivo(String idMotivo) {
        this.idMotivo = idMotivo;
    }

    public Date getFecMantenimiento() {
        return fecMantenimiento;
    }

    public void setFecMantenimiento(Date fecMantenimiento) {
        this.fecMantenimiento = fecMantenimiento;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getIdOperacionT() {
        return idOperacionT;
    }

    public void setIdOperacionT(String idOperacionT) {
        this.idOperacionT = idOperacionT;
    }

    public TbMovimientoMedidor getTbMovimientoMedidor() {
        return tbMovimientoMedidor;
    }

    public void setTbMovimientoMedidor(TbMovimientoMedidor tbMovimientoMedidor) {
        this.tbMovimientoMedidor = tbMovimientoMedidor;
    }

    @XmlTransient
    public Collection<TbDetalleMantenimiento> getTbDetalleMantenimientoCollection() {
        return tbDetalleMantenimientoCollection;
    }

    public void setTbDetalleMantenimientoCollection(Collection<TbDetalleMantenimiento> tbDetalleMantenimientoCollection) {
        this.tbDetalleMantenimientoCollection = tbDetalleMantenimientoCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idMantenimiento != null ? idMantenimiento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbMantenimiento)) {
            return false;
        }
        TbMantenimiento other = (TbMantenimiento) object;
        if ((this.idMantenimiento == null && other.idMantenimiento != null) || (this.idMantenimiento != null && !this.idMantenimiento.equals(other.idMantenimiento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbMantenimiento[ idMantenimiento=" + idMantenimiento + " ]";
    }
    
}
