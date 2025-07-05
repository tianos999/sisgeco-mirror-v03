/*
 * To change this template, choose Tools | Templates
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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_medidores_inoperativos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbMedidoresInoperativos.findAll", query = "SELECT t FROM TbMedidoresInoperativos t"),
    @NamedQuery(name = "TbMedidoresInoperativos.findByIdCorrMedidorInoperativo", query = "SELECT t FROM TbMedidoresInoperativos t WHERE t.idCorrMedidorInoperativo = :idCorrMedidorInoperativo"),
    @NamedQuery(name = "TbMedidoresInoperativos.findByFecha", query = "SELECT t FROM TbMedidoresInoperativos t WHERE t.fecha = :fecha"),
    @NamedQuery(name = "TbMedidoresInoperativos.findByIdMotivoT", query = "SELECT t FROM TbMedidoresInoperativos t WHERE t.idMotivoT = :idMotivoT"),
    @NamedQuery(name = "TbMedidoresInoperativos.findByNumMovimiento", query = "SELECT t FROM TbMedidoresInoperativos t WHERE t.numMovimiento = :numMovimiento"),
    @NamedQuery(name = "TbMedidoresInoperativos.findByObservacion", query = "SELECT t FROM TbMedidoresInoperativos t WHERE t.observacion = :observacion"),
    @NamedQuery(name = "TbMedidoresInoperativos.findByVigente", query = "SELECT t FROM TbMedidoresInoperativos t WHERE t.vigente = :vigente")})
public class TbMedidoresInoperativos implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_medidor_inoperativo")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbMedidoresInoperativos")
    @SequenceGenerator(name="myGeneradorTbMedidoresInoperativos", sequenceName="se_corr_medidor_inoperativo",allocationSize=1)
    private Long idCorrMedidorInoperativo;
    @Column(name = "fecha")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;
    @Column(name = "id_motivo_t")
    private String idMotivoT;
    @Column(name = "num_movimiento")
    private Integer numMovimiento;
    @Column(name = "observacion")
    private String observacion;
    @Column(name = "vigente")
    private Boolean vigente;
    @JoinColumn(name = "id_medidor", referencedColumnName = "id_medidor")
    @ManyToOne(optional = false)
    private TbMedidor tbMedidor;

    public TbMedidoresInoperativos() {
    }

    public TbMedidoresInoperativos(Long idCorrMedidorInoperativo) {
        this.idCorrMedidorInoperativo = idCorrMedidorInoperativo;
    }

    public Long getIdCorrMedidorInoperativo() {
        return idCorrMedidorInoperativo;
    }

    public void setIdCorrMedidorInoperativo(Long idCorrMedidorInoperativo) {
        this.idCorrMedidorInoperativo = idCorrMedidorInoperativo;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getIdMotivoT() {
        return idMotivoT;
    }

    public void setIdMotivoT(String idMotivoT) {
        this.idMotivoT = idMotivoT;
    }

    public Integer getNumMovimiento() {
        return numMovimiento;
    }

    public void setNumMovimiento(Integer numMovimiento) {
        this.numMovimiento = numMovimiento;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Boolean getVigente() {
        return vigente;
    }

    public void setVigente(Boolean vigente) {
        this.vigente = vigente;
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
        hash += (idCorrMedidorInoperativo != null ? idCorrMedidorInoperativo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbMedidoresInoperativos)) {
            return false;
        }
        TbMedidoresInoperativos other = (TbMedidoresInoperativos) object;
        if ((this.idCorrMedidorInoperativo == null && other.idCorrMedidorInoperativo != null) || (this.idCorrMedidorInoperativo != null && !this.idCorrMedidorInoperativo.equals(other.idCorrMedidorInoperativo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbMedidoresInoperativos[ idCorrMedidorInoperativo=" + idCorrMedidorInoperativo + " ]";
    }
    
}
