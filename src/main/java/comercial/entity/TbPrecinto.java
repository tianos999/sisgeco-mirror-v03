/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_precinto")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbPrecinto.findAll", query = "SELECT t FROM TbPrecinto t"),
    @NamedQuery(name = "TbPrecinto.findByIdPrecinto", query = "SELECT t FROM TbPrecinto t WHERE t.idPrecinto = :idPrecinto"),
    @NamedQuery(name = "TbPrecinto.findByFecInstalacion", query = "SELECT t FROM TbPrecinto t WHERE t.fecInstalacion = :fecInstalacion"),
    @NamedQuery(name = "TbPrecinto.findByMotivoCambio", query = "SELECT t FROM TbPrecinto t WHERE t.motivoCambio = :motivoCambio")})
public class TbPrecinto implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_precinto")
    private String idPrecinto;
    @Column(name = "fec_instalacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecInstalacion;
    @Column(name = "motivo_cambio")
    private String motivoCambio;
    @JoinColumn(name = "id_medidor", referencedColumnName = "id_medidor")
    @ManyToOne(fetch= FetchType.LAZY,optional = false)
    private TbMedidor tbMedidor;

    public TbPrecinto() {
    }

    public TbPrecinto(String idPrecinto) {
        this.idPrecinto = idPrecinto;
    }

    public String getIdPrecinto() {
        return idPrecinto;
    }

    public void setIdPrecinto(String idPrecinto) {
        this.idPrecinto = idPrecinto;
    }

    public Date getFecInstalacion() {
        return fecInstalacion;
    }

    public void setFecInstalacion(Date fecInstalacion) {
        this.fecInstalacion = fecInstalacion;
    }

    public String getMotivoCambio() {
        return motivoCambio;
    }

    public void setMotivoCambio(String motivoCambio) {
        this.motivoCambio = motivoCambio;
    }

    public TbMedidor getTbMedidor() {
        return tbMedidor;
    }

    public void setTbMedidor(TbMedidor tbMedidor) {
        this.tbMedidor = tbMedidor;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPrecinto != null ? idPrecinto.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbPrecinto)) {
            return false;
        }
        TbPrecinto other = (TbPrecinto) object;
        if ((this.idPrecinto == null && other.idPrecinto != null) || (this.idPrecinto != null && !this.idPrecinto.equals(other.idPrecinto))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbPrecinto[ idPrecinto=" + idPrecinto + " ]";
    }
    
}
