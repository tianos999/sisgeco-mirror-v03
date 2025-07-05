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
import jakarta.persistence.FetchType;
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
 * @author pablojesus
 */
@Entity
@Table(name = "tb_categoria")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCategoria.findAll", query = "SELECT t FROM TbCategoria t"),
    @NamedQuery(name = "TbCategoria.findByIdCorrCategoria", query = "SELECT t FROM TbCategoria t WHERE t.idCorrCategoria = :idCorrCategoria"),
    @NamedQuery(name = "TbCategoria.findByDescripcionCategoria", query = "SELECT t FROM TbCategoria t WHERE t.descripcionCategoria = :descripcionCategoria"),
    @NamedQuery(name = "TbCategoria.findByAbreviatura", query = "SELECT t FROM TbCategoria t WHERE t.abreviatura = :abreviatura"),
    @NamedQuery(name = "TbCategoria.findByIdClaseUnidadUsoT", query = "SELECT t FROM TbCategoria t WHERE t.idClaseUnidadUsoT = :idClaseUnidadUsoT")})
public class TbCategoria implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_categoria")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbCategoria")
    @SequenceGenerator(name = "myGeneradorTbCategoria", sequenceName = "se_corr_categoria", allocationSize = 1)
    private Long idCorrCategoria;
    @Basic(optional = false)
    @Column(name = "descripcion_categoria")
    private String descripcionCategoria;
    @Basic(optional = false)
    @Column(name = "abreviatura")
    private String abreviatura;
    @Basic(optional = false)
    @Column(name = "id_clase_unidad_uso_t")
    private String idClaseUnidadUsoT;
//    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbCategoria", fetch = FetchType.LAZY)
//    private Collection<TbCategoriaVolumenesAsignados> tbCategoriaVolumenesAsignadosCollection;
//    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbCategoria", fetch = FetchType.LAZY)
//    private TbCategoriaVolumenMinimo tbCategoriaVolumenMinimo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbCategoria", fetch = FetchType.LAZY)
    private Collection<TbCompraVales> tbCompraValesCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbCategoria", fetch = FetchType.LAZY)
    private Collection<TbAmbitoTarifarioCategoria> tbAmbitoTarifarioCategoriaCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbCategoria", fetch = FetchType.LAZY)
    private Collection<TbUnidadUso> tbUnidadUsoCollection;
    @OneToMany(cascade = CascadeType.ALL,mappedBy = "tbCategoria", fetch = FetchType.LAZY)
    private Collection<TbProgramaCorteDetalle> tbProgramaCorteDetalleCollection;

    public TbCategoria() {
    }

    public TbCategoria(Long idCorrCategoria) {
        this.idCorrCategoria = idCorrCategoria;
    }

    public TbCategoria(Long idCorrCategoria, String descripcionCategoria, String abreviatura, String idClaseUnidadUsoT) {
        this.idCorrCategoria = idCorrCategoria;
        this.descripcionCategoria = descripcionCategoria;
        this.abreviatura = abreviatura;
        this.idClaseUnidadUsoT = idClaseUnidadUsoT;
    }

    public Collection<TbUnidadUso> getTbUnidadUsoCollection() {
        return tbUnidadUsoCollection;
    }

    public void setTbUnidadUsoCollection(Collection<TbUnidadUso> tbUnidadUsoCollection) {
        this.tbUnidadUsoCollection = tbUnidadUsoCollection;
    }

    public Collection<TbProgramaCorteDetalle> getTbProgramaCorteDetalleCollection() {
        return tbProgramaCorteDetalleCollection;
    }

    public void setTbProgramaCorteDetalleCollection(Collection<TbProgramaCorteDetalle> tbProgramaCorteDetalleCollection) {
        this.tbProgramaCorteDetalleCollection = tbProgramaCorteDetalleCollection;
    }        

    public Long getIdCorrCategoria() {
        return idCorrCategoria;
    }

    public void setIdCorrCategoria(Long idCorrCategoria) {
        this.idCorrCategoria = idCorrCategoria;
    }

    public String getDescripcionCategoria() {
        return descripcionCategoria;
    }

    public void setDescripcionCategoria(String descripcionCategoria) {
        this.descripcionCategoria = descripcionCategoria;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public String getIdClaseUnidadUsoT() {
        return idClaseUnidadUsoT;
    }

    public void setIdClaseUnidadUsoT(String idClaseUnidadUsoT) {
        this.idClaseUnidadUsoT = idClaseUnidadUsoT;
    }

//    @XmlTransient
//    public Collection<TbCategoriaVolumenesAsignados> getTbCategoriaVolumenesAsignadosCollection() {
//        return tbCategoriaVolumenesAsignadosCollection;
//    }
//
//    public void setTbCategoriaVolumenesAsignadosCollection(Collection<TbCategoriaVolumenesAsignados> tbCategoriaVolumenesAsignadosCollection) {
//        this.tbCategoriaVolumenesAsignadosCollection = tbCategoriaVolumenesAsignadosCollection;
//    }
//
//    public TbCategoriaVolumenMinimo getTbCategoriaVolumenMinimo() {
//        return tbCategoriaVolumenMinimo;
//    }
//
//    public void setTbCategoriaVolumenMinimo(TbCategoriaVolumenMinimo tbCategoriaVolumenMinimo) {
//        this.tbCategoriaVolumenMinimo = tbCategoriaVolumenMinimo;
//    }

    @XmlTransient
    public Collection<TbAmbitoTarifarioCategoria> getTbAmbitoTarifarioCategoriaCollection() {
        return tbAmbitoTarifarioCategoriaCollection;
    }

    public void setTbAmbitoTarifarioCategoriaCollection(Collection<TbAmbitoTarifarioCategoria> tbAmbitoTarifarioCategoriaCollection) {
        this.tbAmbitoTarifarioCategoriaCollection = tbAmbitoTarifarioCategoriaCollection;
    }

    @XmlTransient
    public Collection<TbCompraVales> getTbCompraValesCollection() {
        return tbCompraValesCollection;
    }

    public void setTbCompraValesCollection(Collection<TbCompraVales> tbCompraValesCollection) {
        this.tbCompraValesCollection = tbCompraValesCollection;
    }
    
    

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrCategoria != null ? idCorrCategoria.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCategoria)) {
            return false;
        }
        TbCategoria other = (TbCategoria) object;
        if ((this.idCorrCategoria == null && other.idCorrCategoria != null) || (this.idCorrCategoria != null && !this.idCorrCategoria.equals(other.idCorrCategoria))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbCategoria[ idCorrCategoria=" + idCorrCategoria + " ]";
    }

    

    
}
