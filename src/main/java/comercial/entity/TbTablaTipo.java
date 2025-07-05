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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_tabla_tipo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbTablaTipo.findAll", query = "SELECT t FROM TbTablaTipo t"),
    @NamedQuery(name = "TbTablaTipo.findByIdTablaTipo", query = "SELECT t FROM TbTablaTipo t WHERE t.idTablaTipo = :idTablaTipo"),
    @NamedQuery(name = "TbTablaTipo.findByDescripcion", query = "SELECT t FROM TbTablaTipo t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbTablaTipo.findByDescCampo", query = "SELECT t FROM TbTablaTipo t WHERE t.descCampo = :descCampo"),
    @NamedQuery(name = "TbTablaTipo.findBySistema", query = "SELECT t FROM TbTablaTipo t WHERE t.sistema = :sistema"),
    @NamedQuery(name = "TbTablaTipo.findByIdSistema", query = "SELECT t FROM TbTablaTipo t WHERE t.idSistema = :idSistema")})
public class TbTablaTipo implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_tabla_tipo")
    private String idTablaTipo;
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "desc_campo")
    private String descCampo;
    @Column(name = "sistema")
    private String sistema;
    @Column(name = "id_sistema")
    private Integer idSistema;

    public TbTablaTipo() {
    }

    public TbTablaTipo(String idTablaTipo) {
        this.idTablaTipo = idTablaTipo;
    }

    public String getIdTablaTipo() {
        return idTablaTipo;
    }

    public void setIdTablaTipo(String idTablaTipo) {
        this.idTablaTipo = idTablaTipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescCampo() {
        return descCampo;
    }

    public void setDescCampo(String descCampo) {
        this.descCampo = descCampo;
    }

    public String getSistema() {
        return sistema;
    }

    public void setSistema(String sistema) {
        this.sistema = sistema;
    }

    public Integer getIdSistema() {
        return idSistema;
    }

    public void setIdSistema(Integer idSistema) {
        this.idSistema = idSistema;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTablaTipo != null ? idTablaTipo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbTablaTipo)) {
            return false;
        }
        TbTablaTipo other = (TbTablaTipo) object;
        if ((this.idTablaTipo == null && other.idTablaTipo != null) || (this.idTablaTipo != null && !this.idTablaTipo.equals(other.idTablaTipo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbTablaTipo[ idTablaTipo=" + idTablaTipo + " ]";
    }
    
}
