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
 * @author pablojesus
 */
@Entity
@Table(name = "tb_ambito_tarifario_categoria_volumen_minimo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbAmbitoTarifarioCategoriaVolumenMinimo.findAll", query = "SELECT t FROM TbAmbitoTarifarioCategoriaVolumenMinimo t"),
    @NamedQuery(name = "TbAmbitoTarifarioCategoriaVolumenMinimo.findByIdAmbitoTarifarioCategoria", query = "SELECT t FROM TbAmbitoTarifarioCategoriaVolumenMinimo t WHERE t.idAmbitoTarifarioCategoria = :idAmbitoTarifarioCategoria"),
    @NamedQuery(name = "TbAmbitoTarifarioCategoriaVolumenMinimo.findByVolumenMinimo", query = "SELECT t FROM TbAmbitoTarifarioCategoriaVolumenMinimo t WHERE t.volumenMinimo = :volumenMinimo")})
public class TbAmbitoTarifarioCategoriaVolumenMinimo implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_ambito_tarifario_categoria")
    private Long idAmbitoTarifarioCategoria;
    @Column(name = "volumen_minimo")
    private Integer volumenMinimo;
    @JoinColumn(name = "id_ambito_tarifario_categoria", referencedColumnName = "id_ambito_tarifario_categoria", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria;

    public TbAmbitoTarifarioCategoriaVolumenMinimo() {
    }

    public TbAmbitoTarifarioCategoriaVolumenMinimo(Long idAmbitoTarifarioCategoria) {
        this.idAmbitoTarifarioCategoria = idAmbitoTarifarioCategoria;
    }

    public Long getIdAmbitoTarifarioCategoria() {
        return idAmbitoTarifarioCategoria;
    }

    public void setIdAmbitoTarifarioCategoria(Long idAmbitoTarifarioCategoria) {
        this.idAmbitoTarifarioCategoria = idAmbitoTarifarioCategoria;
    }

    public Integer getVolumenMinimo() {
        return volumenMinimo;
    }

    public void setVolumenMinimo(Integer volumenMinimo) {
        this.volumenMinimo = volumenMinimo;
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
        hash += (idAmbitoTarifarioCategoria != null ? idAmbitoTarifarioCategoria.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbAmbitoTarifarioCategoriaVolumenMinimo)) {
            return false;
        }
        TbAmbitoTarifarioCategoriaVolumenMinimo other = (TbAmbitoTarifarioCategoriaVolumenMinimo) object;
        if ((this.idAmbitoTarifarioCategoria == null && other.idAmbitoTarifarioCategoria != null) || (this.idAmbitoTarifarioCategoria != null && !this.idAmbitoTarifarioCategoria.equals(other.idAmbitoTarifarioCategoria))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbAmbitoTarifarioCategoriaVolumenMinimo[ idAmbitoTarifarioCategoria=" + idAmbitoTarifarioCategoria + " ]";
    }
    
}
