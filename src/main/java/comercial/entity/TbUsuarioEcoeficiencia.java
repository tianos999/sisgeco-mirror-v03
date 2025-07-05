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
 * @author jacos
 */
@Entity
@Table(name = "tb_usuario_ecoeficiencia")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbUsuarioEcoeficiencia.findAll", query = "SELECT t FROM TbUsuarioEcoeficiencia t"),
    @NamedQuery(name = "TbUsuarioEcoeficiencia.findByIdUsuarioEcoeficiencia", query = "SELECT t FROM TbUsuarioEcoeficiencia t WHERE t.idUsuarioEcoeficiencia = :idUsuarioEcoeficiencia"),
    @NamedQuery(name = "TbUsuarioEcoeficiencia.findByDescripcion", query = "SELECT t FROM TbUsuarioEcoeficiencia t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbUsuarioEcoeficiencia.findByDniResponsable", query = "SELECT t FROM TbUsuarioEcoeficiencia t WHERE t.dniResponsable = :dniResponsable"),
    @NamedQuery(name = "TbUsuarioEcoeficiencia.findByNombreResponsable", query = "SELECT t FROM TbUsuarioEcoeficiencia t WHERE t.nombreResponsable = :nombreResponsable")})
public class TbUsuarioEcoeficiencia implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_usuario_ecoeficiencia")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbUsuarioEcoeficiencia")
    @SequenceGenerator(name="myGeneradorTbUsuarioEcoeficiencia", sequenceName="tb_usuario_ecoeficiencia_id_usuario_ecoeficiencia_seq",allocationSize=1)
    private Short idUsuarioEcoeficiencia;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @Column(name = "dni_responsable")
    private String dniResponsable;
    @Basic(optional = false)
    @Column(name = "nombre_responsable")
    private String nombreResponsable;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbUsuarioEcoeficiencia")
    private Collection<TbFichaEcoeficiencia> tbFichaEcoeficienciaCollection;

    public TbUsuarioEcoeficiencia() {
    }

    public TbUsuarioEcoeficiencia(Short idUsuarioEcoeficiencia) {
        this.idUsuarioEcoeficiencia = idUsuarioEcoeficiencia;
    }

    public TbUsuarioEcoeficiencia(Short idUsuarioEcoeficiencia, String descripcion, String dniResponsable, String nombreResponsable) {
        this.idUsuarioEcoeficiencia = idUsuarioEcoeficiencia;
        this.descripcion = descripcion;
        this.dniResponsable = dniResponsable;
        this.nombreResponsable = nombreResponsable;
    }

    public Short getIdUsuarioEcoeficiencia() {
        return idUsuarioEcoeficiencia;
    }

    public void setIdUsuarioEcoeficiencia(Short idUsuarioEcoeficiencia) {
        this.idUsuarioEcoeficiencia = idUsuarioEcoeficiencia;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDniResponsable() {
        return dniResponsable;
    }

    public void setDniResponsable(String dniResponsable) {
        this.dniResponsable = dniResponsable;
    }

    public String getNombreResponsable() {
        return nombreResponsable;
    }

    public void setNombreResponsable(String nombreResponsable) {
        this.nombreResponsable = nombreResponsable;
    }

    @XmlTransient
    public Collection<TbFichaEcoeficiencia> getTbFichaEcoeficienciaCollection() {
        return tbFichaEcoeficienciaCollection;
    }

    public void setTbFichaEcoeficienciaCollection(Collection<TbFichaEcoeficiencia> tbFichaEcoeficienciaCollection) {
        this.tbFichaEcoeficienciaCollection = tbFichaEcoeficienciaCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idUsuarioEcoeficiencia != null ? idUsuarioEcoeficiencia.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbUsuarioEcoeficiencia)) {
            return false;
        }
        TbUsuarioEcoeficiencia other = (TbUsuarioEcoeficiencia) object;
        if ((this.idUsuarioEcoeficiencia == null && other.idUsuarioEcoeficiencia != null) || (this.idUsuarioEcoeficiencia != null && !this.idUsuarioEcoeficiencia.equals(other.idUsuarioEcoeficiencia))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbUsuarioEcoeficiencia[ idUsuarioEcoeficiencia=" + idUsuarioEcoeficiencia + " ]";
    }
    
}
