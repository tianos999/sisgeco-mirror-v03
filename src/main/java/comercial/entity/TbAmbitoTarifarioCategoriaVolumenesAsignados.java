/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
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
@Table(name = "tb_ambito_tarifario_categoria_volumenes_asignados")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbAmbitoTarifarioCategoriaVolumenesAsignados.findAll", query = "SELECT t FROM TbAmbitoTarifarioCategoriaVolumenesAsignados t"),
    @NamedQuery(name = "TbAmbitoTarifarioCategoriaVolumenesAsignados.findByIdCorrCategoriaVolumenAsignado", query = "SELECT t FROM TbAmbitoTarifarioCategoriaVolumenesAsignados t WHERE t.idCorrCategoriaVolumenAsignado = :idCorrCategoriaVolumenAsignado"),
    @NamedQuery(name = "TbAmbitoTarifarioCategoriaVolumenesAsignados.findByVolumenAsignado", query = "SELECT t FROM TbAmbitoTarifarioCategoriaVolumenesAsignados t WHERE t.volumenAsignado = :volumenAsignado")})
public class TbAmbitoTarifarioCategoriaVolumenesAsignados implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_categoria_volumen_asignado")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbAmbitoTarifarioCategoriaVolumenesAsignados")
    @SequenceGenerator(name = "myGeneradorTbAmbitoTarifarioCategoriaVolumenesAsignados", sequenceName = "se_corr_categoria_volumen_asignado", allocationSize = 1)
    private Long idCorrCategoriaVolumenAsignado;
    @Basic(optional = false)
    @Column(name = "volumen_asignado")
    private int volumenAsignado;
    @Column(name = "flag_pmo")
    private boolean pmo;
    @Basic(optional = false)
    @Column(name = "flag_habilitado")
    private boolean habilitado;
//    @OneToMany(mappedBy = "tbAmbitoTarifarioCategoriaVolumenesAsignados")
//    private Collection<TbSuministro> tbSuministroCollection;
    @JoinColumn(name = "id_ambito_tarifario_categoria", referencedColumnName = "id_ambito_tarifario_categoria")
    @ManyToOne(optional = false)
    private TbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria;
    @OneToMany(mappedBy = "tbAmbitoTarifarioCategoriaVolumenesAsignados")
    private Collection<TbUnidadUso> tbUnidadUsoCollection;

    public TbAmbitoTarifarioCategoriaVolumenesAsignados() {
    }

    public TbAmbitoTarifarioCategoriaVolumenesAsignados(Long idCorrCategoriaVolumenAsignado) {
        this.idCorrCategoriaVolumenAsignado = idCorrCategoriaVolumenAsignado;
    }

    public TbAmbitoTarifarioCategoriaVolumenesAsignados(Long idCorrCategoriaVolumenAsignado, int volumenAsignado) {
        this.idCorrCategoriaVolumenAsignado = idCorrCategoriaVolumenAsignado;
        this.volumenAsignado = volumenAsignado;
    }

    public Long getIdCorrCategoriaVolumenAsignado() {
        return idCorrCategoriaVolumenAsignado;
    }

    public void setIdCorrCategoriaVolumenAsignado(Long idCorrCategoriaVolumenAsignado) {
        this.idCorrCategoriaVolumenAsignado = idCorrCategoriaVolumenAsignado;
    }

    public int getVolumenAsignado() {
        return volumenAsignado;
    }

    public void setVolumenAsignado(int volumenAsignado) {
        this.volumenAsignado = volumenAsignado;
    }

    public boolean isPmo() {
        return pmo;
    }

    public void setPmo(boolean pmo) {
        this.pmo = pmo;
    }

    public boolean isHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

//    @XmlTransient
//    public Collection<TbSuministro> getTbSuministroCollection() {
//        return tbSuministroCollection;
//    }
//
//    public void setTbSuministroCollection(Collection<TbSuministro> tbSuministroCollection) {
//        this.tbSuministroCollection = tbSuministroCollection;
//    }
    @XmlTransient
    public Collection<TbUnidadUso> getTbUnidadUsoCollection() {
        return tbUnidadUsoCollection;
    }

    public void setTbUnidadUsoCollection(Collection<TbUnidadUso> tbUnidadUsoCollection) {
        this.tbUnidadUsoCollection = tbUnidadUsoCollection;
    }

    public TbAmbitoTarifarioCategoria getTbAmbitoTarifarioCategoria() {
        return tbAmbitoTarifarioCategoria;
    }

    public void setTbAmbitoTarifarioCategoria(TbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria) {
        this.tbAmbitoTarifarioCategoria = tbAmbitoTarifarioCategoria;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrCategoriaVolumenAsignado != null ? idCorrCategoriaVolumenAsignado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbAmbitoTarifarioCategoriaVolumenesAsignados)) {
            return false;
        }
        TbAmbitoTarifarioCategoriaVolumenesAsignados other = (TbAmbitoTarifarioCategoriaVolumenesAsignados) object;
        if ((this.idCorrCategoriaVolumenAsignado == null && other.idCorrCategoriaVolumenAsignado != null) || (this.idCorrCategoriaVolumenAsignado != null && !this.idCorrCategoriaVolumenAsignado.equals(other.idCorrCategoriaVolumenAsignado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbAmbitoTarifarioCategoriaVolumenesAsignados[ idCorrCategoriaVolumenAsignado=" + idCorrCategoriaVolumenAsignado + " ]";
    }
}
