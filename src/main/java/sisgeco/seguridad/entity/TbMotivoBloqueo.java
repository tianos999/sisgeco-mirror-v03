/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.entity;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 *
 * @author cristina
 */
@Entity
@Table(name = "tb_motivo_bloqueo")
@NamedQueries({
    @NamedQuery(name = "TbMotivoBloqueo.findAll", query = "SELECT t FROM TbMotivoBloqueo t"),
    @NamedQuery(name = "TbMotivoBloqueo.findByNumMotivoBloqueo", query = "SELECT t FROM TbMotivoBloqueo t WHERE t.numMotivoBloqueo = :numMotivoBloqueo"),
    @NamedQuery(name = "TbMotivoBloqueo.findByDescripcion", query = "SELECT t FROM TbMotivoBloqueo t WHERE t.descripcion = :descripcion")})
public class TbMotivoBloqueo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_motivo_bloqueo")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbMotivoBloqueo")
    @SequenceGenerator(name="myGeneradorTbMotivoBloqueo", sequenceName="tb_roles_predeterminados_num_rol_predeterminado_seq",allocationSize=1)
    private Long numMotivoBloqueo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "descripcion")
    private String descripcion;

    public TbMotivoBloqueo() {
    }

    public TbMotivoBloqueo(Long numMotivoBloqueo) {
        this.numMotivoBloqueo = numMotivoBloqueo;
    }

    public TbMotivoBloqueo(Long numMotivoBloqueo, String descripcion) {
        this.numMotivoBloqueo = numMotivoBloqueo;
        this.descripcion = descripcion;
    }

    public Long getNumMotivoBloqueo() {
        return numMotivoBloqueo;
    }

    public void setNumMotivoBloqueo(Long numMotivoBloqueo) {
        this.numMotivoBloqueo = numMotivoBloqueo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numMotivoBloqueo != null ? numMotivoBloqueo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbMotivoBloqueo)) {
            return false;
        }
        TbMotivoBloqueo other = (TbMotivoBloqueo) object;
        if ((this.numMotivoBloqueo == null && other.numMotivoBloqueo != null) || (this.numMotivoBloqueo != null && !this.numMotivoBloqueo.equals(other.numMotivoBloqueo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "seguridad.entity.TbMotivoBloqueo[ numMotivoBloqueo=" + numMotivoBloqueo + " ]";
    }
}
