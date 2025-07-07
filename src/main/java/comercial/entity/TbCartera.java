/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author cesar
 */
@Entity
@Table(name = "tb_cartera")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCartera.findAll", query = "SELECT t FROM TbCartera t"),
    @NamedQuery(name = "TbCartera.findByIdCorrCartera", query = "SELECT t FROM TbCartera t WHERE t.idCorrCartera = :idCorrCartera"),
    @NamedQuery(name = "TbCartera.findByIdClaseUnidadUsoT", query = "SELECT t FROM TbCartera t WHERE t.idClaseUnidadUsoT = :idClaseUnidadUsoT"),
    @NamedQuery(name = "TbCartera.findByIdTipoCarteraT", query = "SELECT t FROM TbCartera t WHERE t.idTipoCarteraT = :idTipoCarteraT")})
public class TbCartera implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbCartera")
    @SequenceGenerator(name = "myGeneradorTbCartera", sequenceName = "se_corr_tipo_cartera", allocationSize = 1)
    @Basic(optional = false)
    @Column(name = "id_corr_cartera")
    private Long idCorrCartera;
    @Basic(optional = false)
    @Column(name = "id_clase_unidad_uso_t")
    private String idClaseUnidadUsoT;
    @Basic(optional = false)
    @Column(name = "id_tipo_cartera_t")
    private String idTipoCarteraT;
    @Basic(optional = false)
    @Column(name = "numero_meses_minimo")
    private int numeroMesesMinimo;
    @Basic(optional = false)
    @Column(name = "numero_meses_maximo")
    private int numeroMesesMaximo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbCartera")
    private Collection<TbCarteraDetalle> tbCarteraDetalleCollection;

    public TbCartera() {
    }

    public TbCartera(Long idCorrCartera) {
        this.idCorrCartera = idCorrCartera;
    }

    public TbCartera(Long idCorrCartera, String idClaseUnidadUsoT, String idTipoCarteraT, int numeroMesesMinimo, int numeroMesesMaximo) {
        this.idCorrCartera = idCorrCartera;
        this.idClaseUnidadUsoT = idClaseUnidadUsoT;
        this.idTipoCarteraT = idTipoCarteraT;
        this.numeroMesesMinimo = numeroMesesMinimo;
        this.numeroMesesMaximo = numeroMesesMaximo;
    }

    public Long getIdCorrCartera() {
        return idCorrCartera;
    }

    public void setIdCorrCartera(Long idCorrCartera) {
        this.idCorrCartera = idCorrCartera;
    }

    public String getIdClaseUnidadUsoT() {
        return idClaseUnidadUsoT;
    }

    public void setIdClaseUnidadUsoT(String idClaseUnidadUsoT) {
        this.idClaseUnidadUsoT = idClaseUnidadUsoT;
    }

    public String getIdTipoCarteraT() {
        return idTipoCarteraT;
    }

    public void setIdTipoCarteraT(String idTipoCarteraT) {
        this.idTipoCarteraT = idTipoCarteraT;
    }

    public int getNumeroMesesMinimo() {
        return numeroMesesMinimo;
    }

    public void setNumeroMesesMinimo(int numeroMesesMinimo) {
        this.numeroMesesMinimo = numeroMesesMinimo;
    }

    public int getNumeroMesesMaximo() {
        return numeroMesesMaximo;
    }

    public void setNumeroMesesMaximo(int numeroMesesMaximo) {
        this.numeroMesesMaximo = numeroMesesMaximo;
    }

    @XmlTransient
    public Collection<TbCarteraDetalle> getTbCarteraDetalleCollection() {
        return tbCarteraDetalleCollection;
    }

    public void setTbCarteraDetalleCollection(Collection<TbCarteraDetalle> tbCarteraDetalleCollection) {
        this.tbCarteraDetalleCollection = tbCarteraDetalleCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrCartera != null ? idCorrCartera.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCartera)) {
            return false;
        }
        TbCartera other = (TbCartera) object;
        if ((this.idCorrCartera == null && other.idCorrCartera != null) || (this.idCorrCartera != null && !this.idCorrCartera.equals(other.idCorrCartera))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "newpackage.TbCartera[ idCorrCartera=" + idCorrCartera + " ]";
    }
}
