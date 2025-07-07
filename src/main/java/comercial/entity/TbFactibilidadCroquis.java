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
 * @author pk
 */
@Entity
@Table(name = "tb_factibilidad_croquis")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFactibilidadCroquis.findAll", query = "SELECT t FROM TbFactibilidadCroquis t"),
    @NamedQuery(name = "TbFactibilidadCroquis.findByNumFactibilidad", query = "SELECT t FROM TbFactibilidadCroquis t WHERE t.numFactibilidad = :numFactibilidad"),
    @NamedQuery(name = "TbFactibilidadCroquis.findByImagenCroquis", query = "SELECT t FROM TbFactibilidadCroquis t WHERE t.imagenCroquis = :imagenCroquis")})
public class TbFactibilidadCroquis implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_factibilidad")
    private Long numFactibilidad;
    @Basic(optional = false)
    @Column(name = "imagen_croquis")
    private String imagenCroquis;
    @JoinColumn(name = "num_factibilidad", referencedColumnName = "num_factibilidad", nullable = false, insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbFactibilidad tbFactibilidad;

    public TbFactibilidadCroquis() {
    }

    public TbFactibilidadCroquis(Long numFactibilidad) {
        this.numFactibilidad = numFactibilidad;
    }

    public TbFactibilidadCroquis(Long numFactibilidad, String imagenCroquis) {
        this.numFactibilidad = numFactibilidad;
        this.imagenCroquis = imagenCroquis;
    }

    public Long getNumFactibilidad() {
        return numFactibilidad;
    }

    public void setNumFactibilidad(Long numFactibilidad) {
        this.numFactibilidad = numFactibilidad;
    }

    public String getImagenCroquis() {
        return imagenCroquis;
    }

    public void setImagenCroquis(String imagenCroquis) {
        this.imagenCroquis = imagenCroquis;
    }

    public TbFactibilidad getTbFactibilidad() {
        return tbFactibilidad;
    }

    public void setTbFactibilidad(TbFactibilidad tbFactibilidad) {
        this.tbFactibilidad = tbFactibilidad;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numFactibilidad != null ? numFactibilidad.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbFactibilidadCroquis)) {
            return false;
        }
        TbFactibilidadCroquis other = (TbFactibilidadCroquis) object;
        if ((this.numFactibilidad == null && other.numFactibilidad != null) || (this.numFactibilidad != null && !this.numFactibilidad.equals(other.numFactibilidad))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbFactibilidadCroquis[ numFactibilidad=" + numFactibilidad + " ]";
    }
    
}
