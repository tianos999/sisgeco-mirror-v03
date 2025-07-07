/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author cesar
 */
@Entity
@Table(name = "tb_concepto_prioridad_pago_x_cuota_convenio")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbConceptoPrioridadPagoXCuotaConvenio.findAll", query = "SELECT t FROM TbConceptoPrioridadPagoXCuotaConvenio t"),
    @NamedQuery(name = "TbConceptoPrioridadPagoXCuotaConvenio.findByIdConcepto", query = "SELECT t FROM TbConceptoPrioridadPagoXCuotaConvenio t WHERE t.idConcepto = :idConcepto"),
    @NamedQuery(name = "TbConceptoPrioridadPagoXCuotaConvenio.findByPrioridad", query = "SELECT t FROM TbConceptoPrioridadPagoXCuotaConvenio t WHERE t.prioridad = :prioridad")})

public class TbConceptoPrioridadPagoXCuotaConvenio implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_concepto")
    private Long idConcepto;
    @Basic(optional = false)
    @Column(name = "prioridad")
    private int prioridad;
    @JoinColumn(name = "id_concepto", referencedColumnName = "id_concepto", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbConceptos tbConceptos;

    public TbConceptoPrioridadPagoXCuotaConvenio() {
    }

    public TbConceptoPrioridadPagoXCuotaConvenio(Long idConcepto) {
        this.idConcepto = idConcepto;
    }

    public TbConceptoPrioridadPagoXCuotaConvenio(Long idConcepto, int prioridad) {
        this.idConcepto = idConcepto;
        this.prioridad = prioridad;
    }

    public Long getIdConcepto() {
        return idConcepto;
    }

    public void setIdConcepto(Long idConcepto) {
        this.idConcepto = idConcepto;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }

    public TbConceptos getTbConceptos() {
        return tbConceptos;
    }

    public void setTbConceptos(TbConceptos tbConceptos) {
        this.tbConceptos = tbConceptos;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idConcepto != null ? idConcepto.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbConceptoPrioridadPagoXCuotaConvenio)) {
            return false;
        }
        TbConceptoPrioridadPagoXCuotaConvenio other = (TbConceptoPrioridadPagoXCuotaConvenio) object;
        if ((this.idConcepto == null && other.idConcepto != null) || (this.idConcepto != null && !this.idConcepto.equals(other.idConcepto))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "newpackage.TbConceptoPrioridadPagoXCuotaConvenio[ idConcepto=" + idConcepto + " ]";
    }
}
