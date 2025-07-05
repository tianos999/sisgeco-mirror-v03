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
import jakarta.persistence.FetchType;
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
@Table(name = "tb_movimiento_medidor")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbMovimientoMedidor.findAll", query = "SELECT t FROM TbMovimientoMedidor t"),
    @NamedQuery(name = "TbMovimientoMedidor.findByNumMovimiento", query = "SELECT t FROM TbMovimientoMedidor t WHERE t.numMovimiento = :numMovimiento"),
    @NamedQuery(name = "TbMovimientoMedidor.findByFecha", query = "SELECT t FROM TbMovimientoMedidor t WHERE t.fecha = :fecha"),
    @NamedQuery(name = "TbMovimientoMedidor.findByIdTipoMovimientoT", query = "SELECT t FROM TbMovimientoMedidor t WHERE t.idTipoMovimientoT = :idTipoMovimientoT"),
    @NamedQuery(name = "TbMovimientoMedidor.findByObservacion", query = "SELECT t FROM TbMovimientoMedidor t WHERE t.observacion = :observacion"),
    @NamedQuery(name = "TbMovimientoMedidor.findByIdMotivoT", query = "SELECT t FROM TbMovimientoMedidor t WHERE t.idMotivoT = :idMotivoT"),
    @NamedQuery(name = "TbMovimientoMedidor.findByProyecto", query = "SELECT t FROM TbMovimientoMedidor t WHERE t.proyecto = :proyecto"),
    @NamedQuery(name = "TbMovimientoMedidor.findByDocReferencia", query = "SELECT t FROM TbMovimientoMedidor t WHERE t.docReferencia = :docReferencia")})
public class TbMovimientoMedidor implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_movimiento")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbMovimientoMedidor")
    @SequenceGenerator(name="myGeneradorTbMovimientoMedidor", sequenceName="se_movimiento_medidor",allocationSize=1)
    private Integer numMovimiento;
    @Column(name = "fecha")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;
    @Column(name = "id_tipo_movimiento_t")
    private String idTipoMovimientoT;
    @Column(name = "observacion")
    private String observacion;
    @Column(name = "id_motivo_t")
    private String idMotivoT;
    @Column(name = "proyecto")
    private String proyecto;
    @Column(name = "doc_referencia")
    private String docReferencia;
    @JoinColumn(name = "id_medidor", referencedColumnName = "id_medidor")
    @ManyToOne(fetch= FetchType.LAZY,optional = false)
    private TbMedidor tbMedidor;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbMovimientoMedidor")
    private Collection<TbMantenimiento> tbMantenimientoCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbMovimientoMedidor")
    private Collection<TbPruebaContrastacion> tbPruebaContrastacionCollection;

    public TbMovimientoMedidor() {
    }

    public TbMovimientoMedidor(Integer numMovimiento) {
        this.numMovimiento = numMovimiento;
    }

    public Integer getNumMovimiento() {
        return numMovimiento;
    }

    public void setNumMovimiento(Integer numMovimiento) {
        this.numMovimiento = numMovimiento;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getIdTipoMovimientoT() {
        return idTipoMovimientoT;
    }

    public void setIdTipoMovimientoT(String idTipoMovimientoT) {
        this.idTipoMovimientoT = idTipoMovimientoT;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getIdMotivoT() {
        return idMotivoT;
    }

    public void setIdMotivoT(String idMotivoT) {
        this.idMotivoT = idMotivoT;
    }

    public String getProyecto() {
        return proyecto;
    }

    public void setProyecto(String proyecto) {
        this.proyecto = proyecto;
    }

    public String getDocReferencia() {
        return docReferencia;
    }

    public void setDocReferencia(String docReferencia) {
        this.docReferencia = docReferencia;
    }

    public TbMedidor getTbMedidor() {
        return tbMedidor;
    }

    public void setTbMedidor(TbMedidor tbMedidor) {
        this.tbMedidor = tbMedidor;
    }

    @XmlTransient
    public Collection<TbMantenimiento> getTbMantenimientoCollection() {
        return tbMantenimientoCollection;
    }

    public void setTbMantenimientoCollection(Collection<TbMantenimiento> tbMantenimientoCollection) {
        this.tbMantenimientoCollection = tbMantenimientoCollection;
    }

    @XmlTransient
    public Collection<TbPruebaContrastacion> getTbPruebaContrastacionCollection() {
        return tbPruebaContrastacionCollection;
    }

    public void setTbPruebaContrastacionCollection(Collection<TbPruebaContrastacion> tbPruebaContrastacionCollection) {
        this.tbPruebaContrastacionCollection = tbPruebaContrastacionCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numMovimiento != null ? numMovimiento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbMovimientoMedidor)) {
            return false;
        }
        TbMovimientoMedidor other = (TbMovimientoMedidor) object;
        if ((this.numMovimiento == null && other.numMovimiento != null) || (this.numMovimiento != null && !this.numMovimiento.equals(other.numMovimiento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbMovimientoMedidor[ numMovimiento=" + numMovimiento + " ]";
    }
    
}
