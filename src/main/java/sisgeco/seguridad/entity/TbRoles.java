/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.entity;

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
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author cristina
 */
@Entity
@Table(name = "tb_roles")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbRoles.findAll", query = "SELECT t FROM TbRoles t"),
    @NamedQuery(name = "TbRoles.findByNumRol", query = "SELECT t FROM TbRoles t WHERE t.numRol = :numRol"),
    @NamedQuery(name = "TbRoles.findByDescripcion", query = "SELECT t FROM TbRoles t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbRoles.findByRolPadre", query = "SELECT t FROM TbRoles t WHERE t.rolPadre = :rolPadre"),
    @NamedQuery(name = "TbRoles.findByIdSpringSecurity", query = "SELECT t FROM TbRoles t WHERE t.idSpringSecurity = :idSpringSecurity")})
public class TbRoles implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_rol")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbRoles")
    @SequenceGenerator(name="myGeneradorTbRoles", sequenceName="tb_roles_num_rol_seq",allocationSize=1)
    private Long numRol;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "rol_padre")
    private Long rolPadre;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1024)
    @Column(name = "id_spring_security")
    private String idSpringSecurity;
    @JoinColumn(name = "num_sistema", referencedColumnName = "num_sistema")
    @ManyToOne(optional = false)
    private TbSistema numSistema;

    public TbRoles() {
    }

    public TbRoles(Long numRol) {
        this.numRol = numRol;
    }

    public TbRoles(Long numRol, String descripcion, long rolPadre, String idSpringSecurity) {
        this.numRol = numRol;
        this.descripcion = descripcion;
        this.rolPadre = rolPadre;
        this.idSpringSecurity = idSpringSecurity;
    }

    public Long getNumRol() {
        return numRol;
    }

    public void setNumRol(Long numRol) {
        this.numRol = numRol;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public long getRolPadre() {
        return rolPadre;
    }

    public void setRolPadre(long rolPadre) {
        this.rolPadre = rolPadre;
    }

    public String getIdSpringSecurity() {
        return idSpringSecurity;
    }

    public void setIdSpringSecurity(String idSpringSecurity) {
        this.idSpringSecurity = idSpringSecurity;
    }

    public TbSistema getNumSistema() {
        return numSistema;
    }

    public void setNumSistema(TbSistema numSistema) {
        this.numSistema = numSistema;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numRol != null ? numRol.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRoles)) {
            return false;
        }
        TbRoles other = (TbRoles) object;
        if ((this.numRol == null && other.numRol != null) || (this.numRol != null && !this.numRol.equals(other.numRol))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "seguridad.entity.TbRoles[ numRol=" + numRol + " ]";
    }
    
}
