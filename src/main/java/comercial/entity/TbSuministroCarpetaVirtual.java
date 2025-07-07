/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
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
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_suministro_carpeta_virtual")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSuministroCarpetaVirtual.findAll", query = "SELECT t FROM TbSuministroCarpetaVirtual t"),
    @NamedQuery(name = "TbSuministroCarpetaVirtual.findByIdSuministroCarpetaVirtual", query = "SELECT t FROM TbSuministroCarpetaVirtual t WHERE t.idSuministroCarpetaVirtual = :idSuministroCarpetaVirtual"),
    @NamedQuery(name = "TbSuministroCarpetaVirtual.findByFechaCreacion", query = "SELECT t FROM TbSuministroCarpetaVirtual t WHERE t.fechaCreacion = :fechaCreacion"),
    @NamedQuery(name = "TbSuministroCarpetaVirtual.findByIdUsuarioCreacion", query = "SELECT t FROM TbSuministroCarpetaVirtual t WHERE t.idUsuarioCreacion = :idUsuarioCreacion"),
    @NamedQuery(name = "TbSuministroCarpetaVirtual.findByUrl", query = "SELECT t FROM TbSuministroCarpetaVirtual t WHERE t.url = :url")})
public class TbSuministroCarpetaVirtual implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    // @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_suministro_carpeta_virtual")
    private Long idSuministroCarpetaVirtual;
    @Column(name = "fecha_creacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCreacion;
    @Column(name = "id_usuario_creacion")
    private String idUsuarioCreacion;
    @Column(name = "url")
    private String url;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne
    private TbSuministro tbSuministro;
    @OneToMany(mappedBy = "tbSuministroCarpetaVirtual")
    private Collection<TbSuministroCarpetaVirtualObjeto> tbSuministroCarpetaVirtualObjetoCollection;

    public TbSuministroCarpetaVirtual() {
    }

    public TbSuministroCarpetaVirtual(Long idSuministroCarpetaVirtual) {
        this.idSuministroCarpetaVirtual = idSuministroCarpetaVirtual;
    }

    public Long getIdSuministroCarpetaVirtual() {
        return idSuministroCarpetaVirtual;
    }

    public void setIdSuministroCarpetaVirtual(Long idSuministroCarpetaVirtual) {
        this.idSuministroCarpetaVirtual = idSuministroCarpetaVirtual;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getIdUsuarioCreacion() {
        return idUsuarioCreacion;
    }

    public void setIdUsuarioCreacion(String idUsuarioCreacion) {
        this.idUsuarioCreacion = idUsuarioCreacion;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    @XmlTransient
    public Collection<TbSuministroCarpetaVirtualObjeto> getTbSuministroCarpetaVirtualObjetoCollection() {
        return tbSuministroCarpetaVirtualObjetoCollection;
    }

    public void setTbSuministroCarpetaVirtualObjetoCollection(Collection<TbSuministroCarpetaVirtualObjeto> tbSuministroCarpetaVirtualObjetoCollection) {
        this.tbSuministroCarpetaVirtualObjetoCollection = tbSuministroCarpetaVirtualObjetoCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idSuministroCarpetaVirtual != null ? idSuministroCarpetaVirtual.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSuministroCarpetaVirtual)) {
            return false;
        }
        TbSuministroCarpetaVirtual other = (TbSuministroCarpetaVirtual) object;
        if ((this.idSuministroCarpetaVirtual == null && other.idSuministroCarpetaVirtual != null) || (this.idSuministroCarpetaVirtual != null && !this.idSuministroCarpetaVirtual.equals(other.idSuministroCarpetaVirtual))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbSuministroCarpetaVirtual[ idSuministroCarpetaVirtual=" + idSuministroCarpetaVirtual + " ]";
    }
    
}
