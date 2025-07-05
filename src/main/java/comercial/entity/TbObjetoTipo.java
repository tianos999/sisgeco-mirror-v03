/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_objeto_tipo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbObjetoTipo.findAll", query = "SELECT t FROM TbObjetoTipo t"),
    @NamedQuery(name = "TbObjetoTipo.findByIdTablaTipo", query = "SELECT t FROM TbObjetoTipo t WHERE t.tbObjetoTipoPK.idTablaTipo = :idTablaTipo"),
    @NamedQuery(name = "TbObjetoTipo.findByIdObjetoTipo", query = "SELECT t FROM TbObjetoTipo t WHERE t.tbObjetoTipoPK.idObjetoTipo = :idObjetoTipo"),
    @NamedQuery(name = "TbObjetoTipo.findByDescripcion", query = "SELECT t FROM TbObjetoTipo t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbObjetoTipo.findByAbreviatura", query = "SELECT t FROM TbObjetoTipo t WHERE t.abreviatura = :abreviatura")})
public class TbObjetoTipo implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbObjetoTipoPK tbObjetoTipoPK;
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "abreviatura")
    private String abreviatura;

    public TbObjetoTipo() {
    }

    public TbObjetoTipo(TbObjetoTipoPK tbObjetoTipoPK) {
        this.tbObjetoTipoPK = tbObjetoTipoPK;
    }

    public TbObjetoTipo(String idTablaTipo, String idObjetoTipo) {
        this.tbObjetoTipoPK = new TbObjetoTipoPK(idTablaTipo, idObjetoTipo);
    }

    public TbObjetoTipoPK getTbObjetoTipoPK() {
        return tbObjetoTipoPK;
    }

    public void setTbObjetoTipoPK(TbObjetoTipoPK tbObjetoTipoPK) {
        this.tbObjetoTipoPK = tbObjetoTipoPK;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbObjetoTipoPK != null ? tbObjetoTipoPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbObjetoTipo)) {
            return false;
        }
        TbObjetoTipo other = (TbObjetoTipo) object;
        if ((this.tbObjetoTipoPK == null && other.tbObjetoTipoPK != null) || (this.tbObjetoTipoPK != null && !this.tbObjetoTipoPK.equals(other.tbObjetoTipoPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbObjetoTipo{" + "tbObjetoTipoPK(IdTablaTipo-IdObjetoTipo)=" + tbObjetoTipoPK.getIdTablaTipo() + "-" + tbObjetoTipoPK.getIdObjetoTipo() + ", descripcion=" + descripcion + ", abreviatura=" + abreviatura + '}';
    }   
    
}
