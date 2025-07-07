/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

/**
 *
 * @author aandres
 */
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
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_tipo_incidencia")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbTipoIncidencia.findAll", query = "SELECT t FROM TbTipoIncidencia t")
    , @NamedQuery(name = "TbTipoIncidencia.findByIdCorrTipoIncidencia", query = "SELECT t FROM TbTipoIncidencia t WHERE t.idCorrTipoIncidencia = :idCorrTipoIncidencia")
    , @NamedQuery(name = "TbTipoIncidencia.findByDescripcion", query = "SELECT t FROM TbTipoIncidencia t WHERE t.descripcion = :descripcion")
    , @NamedQuery(name = "TbTipoIncidencia.findByIdTipoIncidenciaT", query = "SELECT t FROM TbTipoIncidencia t WHERE t.idTipoIncidenciaT = :idTipoIncidenciaT")
    , @NamedQuery(name = "TbTipoIncidencia.findByDiasEstimadoSolucion", query = "SELECT t FROM TbTipoIncidencia t WHERE t.diasEstimadoSolucion = :diasEstimadoSolucion")})
public class TbTipoIncidencia implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id    
    @Basic(optional = false)
    @Column(name = "id_corr_tipo_incidencia", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbTipoIncidencia")
    @SequenceGenerator(name = "myGeneradorTbTipoIncidencia", sequenceName = "tb_tipo_incidencia_id_corr_tipo_incidencia_seq", allocationSize = 1)
    private Integer idCorrTipoIncidencia;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "id_tipo_incidencia_t")
    private String idTipoIncidenciaT;
    @Column(name = "dias_estimado_solucion")
    private Integer diasEstimadoSolucion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbTipoIncidencia")
    private Collection<TbIncidencia> tbIncidenciaCollection;

    public TbTipoIncidencia() {
    }

    public TbTipoIncidencia(Integer idCorrTipoIncidencia) {
        this.idCorrTipoIncidencia = idCorrTipoIncidencia;
    }

    public TbTipoIncidencia(Integer idCorrTipoIncidencia, String descripcion) {
        this.idCorrTipoIncidencia = idCorrTipoIncidencia;
        this.descripcion = descripcion;
    }

    public Integer getIdCorrTipoIncidencia() {
        return idCorrTipoIncidencia;
    }

    public void setIdCorrTipoIncidencia(Integer idCorrTipoIncidencia) {
        this.idCorrTipoIncidencia = idCorrTipoIncidencia;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getIdTipoIncidenciaT() {
        return idTipoIncidenciaT;
    }

    public void setIdTipoIncidenciaT(String idTipoIncidenciaT) {
        this.idTipoIncidenciaT = idTipoIncidenciaT;
    }

    public Integer getDiasEstimadoSolucion() {
        return diasEstimadoSolucion;
    }

    public void setDiasEstimadoSolucion(Integer diasEstimadoSolucion) {
        this.diasEstimadoSolucion = diasEstimadoSolucion;
    }

    @XmlTransient
    public Collection<TbIncidencia> getTbIncidenciaCollection() {
        return tbIncidenciaCollection;
    }

    public void setTbIncidenciaCollection(Collection<TbIncidencia> tbIncidenciaCollection) {
        this.tbIncidenciaCollection = tbIncidenciaCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTipoIncidencia != null ? idCorrTipoIncidencia.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbTipoIncidencia)) {
            return false;
        }
        TbTipoIncidencia other = (TbTipoIncidencia) object;
        if ((this.idCorrTipoIncidencia == null && other.idCorrTipoIncidencia != null) || (this.idCorrTipoIncidencia != null && !this.idCorrTipoIncidencia.equals(other.idCorrTipoIncidencia))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades2.TbTipoIncidencia[ idCorrTipoIncidencia=" + idCorrTipoIncidencia + " ]";
    }
    
}