/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Luis Berru
 */
@Entity
@Table(name = "tb_ficha_catastral_croquis")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFichaCatastralCroquis.findAll", query = "SELECT t FROM TbFichaCatastralCroquis t"),
    @NamedQuery(name = "TbFichaCatastralCroquis.findByIdCorrFichaCatastralCroquis", query = "SELECT t FROM TbFichaCatastralCroquis t WHERE t.idCorrFichaCatastralCroquis = :idCorrFichaCatastralCroquis"),
    @NamedQuery(name = "TbFichaCatastralCroquis.findByImagenCroquis", query = "SELECT t FROM TbFichaCatastralCroquis t WHERE t.imagenCroquis = :imagenCroquis")})
public class TbFichaCatastralCroquis implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbFichaCatastralCroquis")
    @SequenceGenerator(name = "myGeneradorTbFichaCatastralCroquis", sequenceName = "tb_ficha_catastral_croquis_id_corr_ficha_catastral_croquis_seq", allocationSize = 1)
    @Basic(optional = false)
    @Column(name = "id_corr_ficha_catastral_croquis")
    private Long idCorrFichaCatastralCroquis;
    @JoinColumn(name = "id_corr_ficha", referencedColumnName = "id_corr_ficha")
    @ManyToOne(optional = false)
    private TbFichaCatastral tbFichaCatastral;
    @Column(name = "imagen_croquis")
    private String imagenCroquis;

    public TbFichaCatastralCroquis() {
    }

    public TbFichaCatastralCroquis(Long idCorrFichaCatastralCroquis) {
        this.idCorrFichaCatastralCroquis = idCorrFichaCatastralCroquis;
    }

    public TbFichaCatastralCroquis(Long idCorrFichaCatastralCroquis, String imagenCroquis) {
        this.idCorrFichaCatastralCroquis = idCorrFichaCatastralCroquis;
        this.imagenCroquis = imagenCroquis;
    }

    public Long getIdCorrFichaCatastralCroquis() {
        return idCorrFichaCatastralCroquis;
    }

    public void setIdCorrFichaCatastralCroquis(Long idCorrFichaCatastralCroquis) {
        this.idCorrFichaCatastralCroquis = idCorrFichaCatastralCroquis;
    }

    public TbFichaCatastral getTbFichaCatastral() {
        return tbFichaCatastral;
    }

    public void setTbFichaCatastral(TbFichaCatastral tbFichaCatastral) {
        this.tbFichaCatastral = tbFichaCatastral;
    }

    public String getImagenCroquis() {
        return imagenCroquis;
    }

    public void setImagenCroquis(String imagenCroquis) {
        this.imagenCroquis = imagenCroquis;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrFichaCatastralCroquis != null ? idCorrFichaCatastralCroquis.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbFichaCatastralCroquis)) {
            return false;
        }
        TbFichaCatastralCroquis other = (TbFichaCatastralCroquis) object;
        if ((this.idCorrFichaCatastralCroquis == null && other.idCorrFichaCatastralCroquis != null) || (this.idCorrFichaCatastralCroquis != null && !this.idCorrFichaCatastralCroquis.equals(other.idCorrFichaCatastralCroquis))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbFichaCatastralCroquis[ idCorrFichaCatastralCroquis=" + idCorrFichaCatastralCroquis + " ]";
    }
    
}
