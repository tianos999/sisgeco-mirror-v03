/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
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
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_cliente_medidor_historico")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbClienteMedidorHistorico.findAll", query = "SELECT t FROM TbClienteMedidorHistorico t"),
    @NamedQuery(name = "TbClienteMedidorHistorico.findByNumDetalle", query = "SELECT t FROM TbClienteMedidorHistorico t WHERE t.numDetalle = :numDetalle"),
    @NamedQuery(name = "TbClienteMedidorHistorico.findByVigente", query = "SELECT t FROM TbClienteMedidorHistorico t WHERE t.vigente = :vigente")})
public class TbClienteMedidorHistorico implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_detalle")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbClienteMedidorHistorico")
    @SequenceGenerator(name="myGeneradorTbClienteMedidorHistorico", sequenceName="se_detalle_cliente_medidor",allocationSize=1)
    private Integer numDetalle;
    @Basic(optional = false)
    @Column(name = "vigente")
    private boolean vigente;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false,fetch= FetchType.LAZY)
    private TbSuministro tbSuministro;
    @JoinColumn(name = "id_medidor", referencedColumnName = "id_medidor")
    @ManyToOne(optional = false,fetch= FetchType.LAZY)
    private TbMedidor tbMedidor;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbClienteMedidorHistorico")
    private TbDetalleClienteMedidorHistorico tbDetalleClienteMedidorHistorico;

    public TbClienteMedidorHistorico() {
    }

    public TbClienteMedidorHistorico(Integer numDetalle) {
        this.numDetalle = numDetalle;
    }

    public TbClienteMedidorHistorico(Integer numDetalle, boolean vigente) {
        this.numDetalle = numDetalle;
        this.vigente = vigente;
    }

    public Integer getNumDetalle() {
        return numDetalle;
    }

    public void setNumDetalle(Integer numDetalle) {
        this.numDetalle = numDetalle;
    }

    public boolean getVigente() {
        return vigente;
    }

    public void setVigente(boolean vigente) {
        this.vigente = vigente;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public TbMedidor getTbMedidor() {
        return tbMedidor;
    }

    public void setTbMedidor(TbMedidor tbMedidor) {
        this.tbMedidor = tbMedidor;
    }

    public TbDetalleClienteMedidorHistorico getTbDetalleClienteMedidorHistorico() {
        return tbDetalleClienteMedidorHistorico;
    }

    public void setTbDetalleClienteMedidorHistorico(TbDetalleClienteMedidorHistorico tbDetalleClienteMedidorHistorico) {
        this.tbDetalleClienteMedidorHistorico = tbDetalleClienteMedidorHistorico;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numDetalle != null ? numDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbClienteMedidorHistorico)) {
            return false;
        }
        TbClienteMedidorHistorico other = (TbClienteMedidorHistorico) object;
        if ((this.numDetalle == null && other.numDetalle != null) || (this.numDetalle != null && !this.numDetalle.equals(other.numDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbClienteMedidorHistorico[ numDetalle=" + numDetalle + " ]";
    }
    
}
