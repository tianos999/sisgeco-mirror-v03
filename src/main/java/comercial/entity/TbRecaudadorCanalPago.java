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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacos
 */
@Entity
@Table(name = "tb_recaudador_canal_pago")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbRecaudadorCanalPago.findAll", query = "SELECT t FROM TbRecaudadorCanalPago t"),
    @NamedQuery(name = "TbRecaudadorCanalPago.findByDniRecaudador", query = "SELECT t FROM TbRecaudadorCanalPago t WHERE t.tbRecaudadorCanalPagoPK.dniRecaudador = :dniRecaudador"),
    @NamedQuery(name = "TbRecaudadorCanalPago.findByIdCanal", query = "SELECT t FROM TbRecaudadorCanalPago t WHERE t.tbRecaudadorCanalPagoPK.idCanal = :idCanal"),
    @NamedQuery(name = "TbRecaudadorCanalPago.findByDniRecaudadorIdCanal", query = "SELECT t FROM TbRecaudadorCanalPago t WHERE t.tbRecaudadorCanalPagoPK.dniRecaudador = :dniRecaudador AND t.tbRecaudadorCanalPagoPK.idCanal = :idCanal"),
    @NamedQuery(name = "TbRecaudadorCanalPago.findByDescripcion", query = "SELECT t FROM TbRecaudadorCanalPago t WHERE t.descripcion = :descripcion")})
public class TbRecaudadorCanalPago implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbRecaudadorCanalPagoPK tbRecaudadorCanalPagoPK;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;

    public TbRecaudadorCanalPago() {
    }

    public TbRecaudadorCanalPago(TbRecaudadorCanalPagoPK tbRecaudadorCanalPagoPK) {
        this.tbRecaudadorCanalPagoPK = tbRecaudadorCanalPagoPK;
    }

    public TbRecaudadorCanalPago(TbRecaudadorCanalPagoPK tbRecaudadorCanalPagoPK, String descripcion) {
        this.tbRecaudadorCanalPagoPK = tbRecaudadorCanalPagoPK;
        this.descripcion = descripcion;
    }

    public TbRecaudadorCanalPago(String dniRecaudador, String idCanal) {
        this.tbRecaudadorCanalPagoPK = new TbRecaudadorCanalPagoPK(dniRecaudador, idCanal);
    }

    public TbRecaudadorCanalPagoPK getTbRecaudadorCanalPagoPK() {
        return tbRecaudadorCanalPagoPK;
    }

    public void setTbRecaudadorCanalPagoPK(TbRecaudadorCanalPagoPK tbRecaudadorCanalPagoPK) {
        this.tbRecaudadorCanalPagoPK = tbRecaudadorCanalPagoPK;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbRecaudadorCanalPagoPK != null ? tbRecaudadorCanalPagoPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRecaudadorCanalPago)) {
            return false;
        }
        TbRecaudadorCanalPago other = (TbRecaudadorCanalPago) object;
        if ((this.tbRecaudadorCanalPagoPK == null && other.tbRecaudadorCanalPagoPK != null) || (this.tbRecaudadorCanalPagoPK != null && !this.tbRecaudadorCanalPagoPK.equals(other.tbRecaudadorCanalPagoPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbRecaudadorCanalPago[ tbRecaudadorCanalPagoPK=" + tbRecaudadorCanalPagoPK + " ]";
    }
    
}
