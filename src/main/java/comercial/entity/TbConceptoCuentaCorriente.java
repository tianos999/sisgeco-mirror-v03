/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_concepto_cuenta_corriente")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbConceptoCuentaCorriente.findAll", query = "SELECT t FROM TbConceptoCuentaCorriente t"),
    @NamedQuery(name = "TbConceptoCuentaCorriente.findByIdCorrConceptoCuentaCorriente", query = "SELECT t FROM TbConceptoCuentaCorriente t WHERE t.idCorrConceptoCuentaCorriente = :idCorrConceptoCuentaCorriente"),
    @NamedQuery(name = "TbConceptoCuentaCorriente.findByDescripcion", query = "SELECT t FROM TbConceptoCuentaCorriente t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbConceptoCuentaCorriente.findByTipoAdicion", query = "SELECT t FROM TbConceptoCuentaCorriente t WHERE t.tipoAdicion = :tipoAdicion")})
public class TbConceptoCuentaCorriente implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbConceptoCuentaCorriente")
    @SequenceGenerator(name = "myGeneradorTbConceptoCuentaCorriente", sequenceName = "se_corr_concepto_cuenta_corriente", allocationSize = 1)
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_concepto_cuenta_corriente")
    private Long idCorrConceptoCuentaCorriente;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "tipo_adicion")
    private int tipoAdicion;

    public TbConceptoCuentaCorriente() {
    }

    public TbConceptoCuentaCorriente(Long idCorrConceptoCuentaCorriente) {
        this.idCorrConceptoCuentaCorriente = idCorrConceptoCuentaCorriente;
    }

    public TbConceptoCuentaCorriente(Long idCorrConceptoCuentaCorriente, String descripcion, int tipoAdicion) {
        this.idCorrConceptoCuentaCorriente = idCorrConceptoCuentaCorriente;
        this.descripcion = descripcion;
        this.tipoAdicion = tipoAdicion;
    }

    public Long getIdCorrConceptoCuentaCorriente() {
        return idCorrConceptoCuentaCorriente;
    }

    public void setIdCorrConceptoCuentaCorriente(Long idCorrConceptoCuentaCorriente) {
        this.idCorrConceptoCuentaCorriente = idCorrConceptoCuentaCorriente;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getTipoAdicion() {
        return tipoAdicion;
    }

    public void setTipoAdicion(int tipoAdicion) {
        this.tipoAdicion = tipoAdicion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrConceptoCuentaCorriente != null ? idCorrConceptoCuentaCorriente.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbConceptoCuentaCorriente)) {
            return false;
        }
        TbConceptoCuentaCorriente other = (TbConceptoCuentaCorriente) object;
        if ((this.idCorrConceptoCuentaCorriente == null && other.idCorrConceptoCuentaCorriente != null) || (this.idCorrConceptoCuentaCorriente != null && !this.idCorrConceptoCuentaCorriente.equals(other.idCorrConceptoCuentaCorriente))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "a.TbConceptoCuentaCorriente[ idCorrConceptoCuentaCorriente=" + idCorrConceptoCuentaCorriente + " ]";
    }
    
}
