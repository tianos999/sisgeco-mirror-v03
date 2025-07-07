/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

@Entity
@Table(name = "tb_sector_operacional")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSectorOperacional.findAll", query = "SELECT t FROM TbSectorOperacional t"),
    @NamedQuery(name = "TbSectorOperacional.findByIdCorrSectorOperacional", query = "SELECT t FROM TbSectorOperacional t WHERE t.tbSectorOperacionalPK.idCorrSectorOperacional = :idCorrSectorOperacional"),
    @NamedQuery(name = "TbSectorOperacional.findByIdProvincia", query = "SELECT t FROM TbSectorOperacional t WHERE t.tbSectorOperacionalPK.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbSectorOperacional.findByIdDistrito", query = "SELECT t FROM TbSectorOperacional t WHERE t.tbSectorOperacionalPK.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbSectorOperacional.findByGidSectorOperacional", query = "SELECT t FROM TbSectorOperacional t WHERE t.gidSectorOperacional = :gidSectorOperacional"),
    @NamedQuery(name = "TbSectorOperacional.findByDescripcion", query = "SELECT t FROM TbSectorOperacional t WHERE t.descripcion = :descripcion")})
public class TbSectorOperacional implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbSectorOperacionalPK tbSectorOperacionalPK;
    @Basic(optional = false)
    @Column(name = "gid_sector_operacional")
    private long gidSectorOperacional;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    @JoinColumns({
        @JoinColumn(name = "id_provincia", referencedColumnName = "id_provincia", insertable = false, updatable = false),
        @JoinColumn(name = "id_distrito", referencedColumnName = "id_distrito", insertable = false, updatable = false)})
    @ManyToOne(optional = false)
    private TbDistrito tbDistrito;

    public TbSectorOperacional() {
    }

    public TbSectorOperacional(TbSectorOperacionalPK tbSectorOperacionalPK) {
        this.tbSectorOperacionalPK = tbSectorOperacionalPK;
    }

    public TbSectorOperacional(TbSectorOperacionalPK tbSectorOperacionalPK, long gidSectorOperacional, String descripcion) {
        this.tbSectorOperacionalPK = tbSectorOperacionalPK;
        this.gidSectorOperacional = gidSectorOperacional;
        this.descripcion = descripcion;
    }

    public TbSectorOperacional(int idCorrSectorOperacional, int idProvincia, int idDistrito) {
        this.tbSectorOperacionalPK = new TbSectorOperacionalPK(idCorrSectorOperacional, idProvincia, idDistrito);
    }

    public TbSectorOperacionalPK getTbSectorOperacionalPK() {
        return tbSectorOperacionalPK;
    }

    public void setTbSectorOperacionalPK(TbSectorOperacionalPK tbSectorOperacionalPK) {
        this.tbSectorOperacionalPK = tbSectorOperacionalPK;
    }

    public long getGidSectorOperacional() {
        return gidSectorOperacional;
    }

    public void setGidSectorOperacional(long gidSectorOperacional) {
        this.gidSectorOperacional = gidSectorOperacional;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public TbDistrito getTbDistrito() {
        return tbDistrito;
    }

    public void setTbDistrito(TbDistrito tbDistrito) {
        this.tbDistrito = tbDistrito;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbSectorOperacionalPK != null ? tbSectorOperacionalPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSectorOperacional)) {
            return false;
        }
        TbSectorOperacional other = (TbSectorOperacional) object;
        if ((this.tbSectorOperacionalPK == null && other.tbSectorOperacionalPK != null) || (this.tbSectorOperacionalPK != null && !this.tbSectorOperacionalPK.equals(other.tbSectorOperacionalPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sisgecopruebas.TbSectorOperacional[ tbSectorOperacionalPK=" + tbSectorOperacionalPK + " ]";
    }
    
}
