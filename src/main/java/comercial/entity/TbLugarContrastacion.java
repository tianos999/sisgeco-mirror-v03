/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_lugar_contrastacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbLugarContrastacion.findAll", query = "SELECT t FROM TbLugarContrastacion t"),
    @NamedQuery(name = "TbLugarContrastacion.findByIdLugarContras", query = "SELECT t FROM TbLugarContrastacion t WHERE t.idLugarContras = :idLugarContras"),
    @NamedQuery(name = "TbLugarContrastacion.findByDireccion", query = "SELECT t FROM TbLugarContrastacion t WHERE t.direccion = :direccion"),
    @NamedQuery(name = "TbLugarContrastacion.findByDescripcion", query = "SELECT t FROM TbLugarContrastacion t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbLugarContrastacion.findByCertificador", query = "SELECT t FROM TbLugarContrastacion t WHERE t.certificador = :certificador"),
    @NamedQuery(name = "TbLugarContrastacion.findByFecCertifi", query = "SELECT t FROM TbLugarContrastacion t WHERE t.fecCertifi = :fecCertifi")})
public class TbLugarContrastacion implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_lugar_contras")
    private String idLugarContras;
    @Column(name = "direccion")
    private String direccion;
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "certificador")
    private String certificador;
    @Column(name = "fec_certifi")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecCertifi;
    @OneToMany(mappedBy = "tbLugarContrastacion")
    private Collection<TbPruebaContrastacion> tbPruebaContrastacionCollection;

    public TbLugarContrastacion() {
    }

    public TbLugarContrastacion(String idLugarContras) {
        this.idLugarContras = idLugarContras;
    }

    public String getIdLugarContras() {
        return idLugarContras;
    }

    public void setIdLugarContras(String idLugarContras) {
        this.idLugarContras = idLugarContras;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getCertificador() {
        return certificador;
    }

    public void setCertificador(String certificador) {
        this.certificador = certificador;
    }

    public Date getFecCertifi() {
        return fecCertifi;
    }

    public void setFecCertifi(Date fecCertifi) {
        this.fecCertifi = fecCertifi;
    }

    @XmlTransient
    public Collection<TbPruebaContrastacion> getTbPruebaContrastacionCollection() {
        return tbPruebaContrastacionCollection;
    }

    public void setTbPruebaContrastacionCollection(Collection<TbPruebaContrastacion> tbPruebaContrastacionCollection) {
        this.tbPruebaContrastacionCollection = tbPruebaContrastacionCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idLugarContras != null ? idLugarContras.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbLugarContrastacion)) {
            return false;
        }
        TbLugarContrastacion other = (TbLugarContrastacion) object;
        if ((this.idLugarContras == null && other.idLugarContras != null) || (this.idLugarContras != null && !this.idLugarContras.equals(other.idLugarContras))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbLugarContrastacion[ idLugarContras=" + idLugarContras + " ]";
    }
    
}
