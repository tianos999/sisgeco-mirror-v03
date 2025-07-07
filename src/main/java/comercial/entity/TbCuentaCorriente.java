/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_cuenta_corriente")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCuentaCorriente.findAll", query = "SELECT t FROM TbCuentaCorriente t"),
    @NamedQuery(name = "TbCuentaCorriente.findByNumInscripcion", query = "SELECT t FROM TbCuentaCorriente t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbCuentaCorriente.findByMontoNegociable", query = "SELECT t FROM TbCuentaCorriente t WHERE t.montoNegociable = :montoNegociable")})
public class TbCuentaCorriente implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "monto_negociable")
    private BigDecimal montoNegociable;
    @OneToMany(mappedBy = "tbCuentaCorriente")
    private Collection<TbCuentaCorrienteDetalle> tbCuentaCorrienteDetalleCollection;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbSuministro tbSuministro;

    public TbCuentaCorriente() {
    }

    public TbCuentaCorriente(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public BigDecimal getMontoNegociable() {
        return montoNegociable;
    }

    public void setMontoNegociable(BigDecimal montoNegociable) {
        this.montoNegociable = montoNegociable;
    }

    @XmlTransient
    public Collection<TbCuentaCorrienteDetalle> getTbCuentaCorrienteDetalleCollection() {
        return tbCuentaCorrienteDetalleCollection;
    }

    public void setTbCuentaCorrienteDetalleCollection(Collection<TbCuentaCorrienteDetalle> tbCuentaCorrienteDetalleCollection) {
        this.tbCuentaCorrienteDetalleCollection = tbCuentaCorrienteDetalleCollection;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numInscripcion != null ? numInscripcion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCuentaCorriente)) {
            return false;
        }
        TbCuentaCorriente other = (TbCuentaCorriente) object;
        if ((this.numInscripcion == null && other.numInscripcion != null) || (this.numInscripcion != null && !this.numInscripcion.equals(other.numInscripcion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbCuentaCorriente[ numInscripcion=" + numInscripcion + " ]";
    }
    
}
