/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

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
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "facturacion_electronica.tb_ubigeo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbUbigeo.findAll", query = "SELECT t FROM TbUbigeo t"),
    @NamedQuery(name = "TbUbigeo.findByIdUbigeo", query = "SELECT t FROM TbUbigeo t WHERE t.idUbigeo = :idUbigeo"),
    @NamedQuery(name = "TbUbigeo.findByCodUbigeo", query = "SELECT t FROM TbUbigeo t WHERE t.codUbigeo = :codUbigeo"),
    @NamedQuery(name = "TbUbigeo.findByIdTipoUbigeoT", query = "SELECT t FROM TbUbigeo t WHERE t.idTipoUbigeoT = :idTipoUbigeoT"),
    @NamedQuery(name = "TbUbigeo.findByNombre", query = "SELECT t FROM TbUbigeo t WHERE t.nombre = :nombre"),
    @NamedQuery(name = "TbUbigeo.findByFlagVigente", query = "SELECT t FROM TbUbigeo t WHERE t.flagVigente = :flagVigente")})
public class TbUbigeo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name = "myGeneradorTbUbigeo", sequenceName = "facturacion_electronica.tb_ubigeo_id_ubigeo_seq", allocationSize = 1)
    @GeneratedValue(generator = "myGeneradorTbUbigeo", strategy = GenerationType.SEQUENCE)
    @Basic(optional = false)
    @Column(name = "id_ubigeo")
    private Integer idUbigeo;
    @Basic(optional = false)
    @Column(name = "cod_ubigeo")
    private String codUbigeo;
    @Basic(optional = false)
    @Column(name = "id_tipo_ubigeo_t")
    private String idTipoUbigeoT;
    @Basic(optional = false)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @Column(name = "flag_vigente")
    private boolean flagVigente;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbUbigeo")
    private Collection<TbComprobantePago> tbComprobantePagoCollection;

    public TbUbigeo() {
    }

    public TbUbigeo(Integer idUbigeo) {
        this.idUbigeo = idUbigeo;
    }

    public TbUbigeo(Integer idUbigeo, String codUbigeo, String idTipoUbigeoT, String nombre, boolean flagVigente) {
        this.idUbigeo = idUbigeo;
        this.codUbigeo = codUbigeo;
        this.idTipoUbigeoT = idTipoUbigeoT;
        this.nombre = nombre;
        this.flagVigente = flagVigente;
    }

    public Integer getIdUbigeo() {
        return idUbigeo;
    }

    public void setIdUbigeo(Integer idUbigeo) {
        this.idUbigeo = idUbigeo;
    }

    public String getCodUbigeo() {
        return codUbigeo;
    }

    public void setCodUbigeo(String codUbigeo) {
        this.codUbigeo = codUbigeo;
    }

    public String getIdTipoUbigeoT() {
        return idTipoUbigeoT;
    }

    public void setIdTipoUbigeoT(String idTipoUbigeoT) {
        this.idTipoUbigeoT = idTipoUbigeoT;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean getFlagVigente() {
        return flagVigente;
    }

    public void setFlagVigente(boolean flagVigente) {
        this.flagVigente = flagVigente;
    }

    @XmlTransient
    public Collection<TbComprobantePago> getTbComprobantePagoCollection() {
        return tbComprobantePagoCollection;
    }

    public void setTbComprobantePagoCollection(Collection<TbComprobantePago> tbComprobantePagoCollection) {
        this.tbComprobantePagoCollection = tbComprobantePagoCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idUbigeo != null ? idUbigeo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbUbigeo)) {
            return false;
        }
        TbUbigeo other = (TbUbigeo) object;
        if ((this.idUbigeo == null && other.idUbigeo != null) || (this.idUbigeo != null && !this.idUbigeo.equals(other.idUbigeo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbUbigeo[ idUbigeo=" + idUbigeo + " ]";
    }
    
}
