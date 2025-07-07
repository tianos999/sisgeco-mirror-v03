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
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author pjatoche
 */
@Entity
@Table(name = "tb_vale_destino")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbValeDestino.findAll", query = "SELECT t FROM TbValeDestino t"),
    @NamedQuery(name = "TbValeDestino.findByIdCorrVale", query = "SELECT t FROM TbValeDestino t WHERE t.idCorrVale = :idCorrVale"),
    @NamedQuery(name = "TbValeDestino.findByIdTipoDestinoValeT", query = "SELECT t FROM TbValeDestino t WHERE t.idTipoDestinoValeT = :idTipoDestinoValeT")})
public class TbValeDestino implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
//    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbValeDestino")
//    @SequenceGenerator(name = "myGeneradorTbValeDestino", sequenceName = "tb_vale_id_corr_vale_seq", allocationSize = 1)
    @Basic(optional = false)
    @Column(name = "id_corr_vale")
    private Long idCorrVale;
    @Basic(optional = false)
    @Column(name = "id_tipo_destino_vale_t")
    private String idTipoDestinoValeT;
    @Column(name = "referencia")
    private String referencia;
    @JoinColumn(name = "num_zona", referencedColumnName = "num_zona")
    @ManyToOne
    private TbZona tbZona;
    @JoinColumn(name = "num_via", referencedColumnName = "num_via")
    @ManyToOne
    private TbVia tbVia;
    @JoinColumn(name = "id_corr_vale", referencedColumnName = "id_corr_vale", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbVale tbVale;

    public TbValeDestino() {
    }

    public TbValeDestino(Long idCorrVale) {
        this.idCorrVale = idCorrVale;
    }

    public TbValeDestino(Long idCorrVale, String idTipoDestinoValeT) {
        this.idCorrVale = idCorrVale;
        this.idTipoDestinoValeT = idTipoDestinoValeT;
    }

    public Long getIdCorrVale() {
        return idCorrVale;
    }

    public void setIdCorrVale(Long idCorrVale) {
        this.idCorrVale = idCorrVale;
    }

    public String getIdTipoDestinoValeT() {
        return idTipoDestinoValeT;
    }

    public void setIdTipoDestinoValeT(String idTipoDestinoValeT) {
        this.idTipoDestinoValeT = idTipoDestinoValeT;
    }

    public TbZona getTbZona() {
        return tbZona;
    }

    public void setTbZona(TbZona tbZona) {
        this.tbZona = tbZona;
    }

    public TbVia getTbVia() {
        return tbVia;
    }

    public void setTbVia(TbVia tbVia) {
        this.tbVia = tbVia;
    }

    public TbVale getTbVale() {
        return tbVale;
    }

    public void setTbVale(TbVale tbVale) {
        this.tbVale = tbVale;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrVale != null ? idCorrVale.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbValeDestino)) {
            return false;
        }
        TbValeDestino other = (TbValeDestino) object;
        if ((this.idCorrVale == null && other.idCorrVale != null) || (this.idCorrVale != null && !this.idCorrVale.equals(other.idCorrVale))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbValeDestino[ idCorrVale=" + idCorrVale + " ]";
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }
    
}
