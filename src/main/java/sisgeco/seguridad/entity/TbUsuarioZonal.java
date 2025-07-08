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
import jakarta.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author cristina
 */
@Entity
@Table(name = "tb_usuario_zonal")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbUsuarioZonal.findAll", query = "SELECT t FROM TbUsuarioZonal t"),
    @NamedQuery(name = "TbUsuarioZonal.findByTbUsuarioZonal", query = "SELECT t FROM TbUsuarioZonal t WHERE t.tbUsuarioZonal = :tbUsuarioZonal"),
    @NamedQuery(name = "TbUsuarioZonal.findByIdUsuario", query = "SELECT t FROM TbUsuarioZonal t WHERE t.idUsuario.idUsuario = :idUsuario"),
    @NamedQuery(name = "TbUsuarioZonal.findByIdProvincia", query = "SELECT t FROM TbUsuarioZonal t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbUsuarioZonal.findByIdDistrito", query = "SELECT t FROM TbUsuarioZonal t WHERE t.idDistrito = :idDistrito")})
public class TbUsuarioZonal implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "tb_usuario_zonal")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbUsuarioZonal")
    @SequenceGenerator(name="myGeneradorTbUsuarioZonal", sequenceName="tb_usuario_zonal_tb_usuario_zonal_seq",allocationSize=1)
    private Long tbUsuarioZonal;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_distrito")
    private int idDistrito;
    @JoinColumn(name = "id_usuario", referencedColumnName = "id_usuario")
    @ManyToOne(optional = false)
    private TbUsuario idUsuario;

    public TbUsuarioZonal() {
    }

    public TbUsuarioZonal(Long tbUsuarioZonal) {
        this.tbUsuarioZonal = tbUsuarioZonal;
    }

    public TbUsuarioZonal(Long tbUsuarioZonal, int idProvincia, int idDistrito) {
        this.tbUsuarioZonal = tbUsuarioZonal;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
    }

    public Long getTbUsuarioZonal() {
        return tbUsuarioZonal;
    }

    public void setTbUsuarioZonal(Long tbUsuarioZonal) {
        this.tbUsuarioZonal = tbUsuarioZonal;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public TbUsuario getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(TbUsuario idUsuario) {
        this.idUsuario = idUsuario;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbUsuarioZonal != null ? tbUsuarioZonal.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbUsuarioZonal)) {
            return false;
        }
        TbUsuarioZonal other = (TbUsuarioZonal) object;
        if ((this.tbUsuarioZonal == null && other.tbUsuarioZonal != null) || (this.tbUsuarioZonal != null && !this.tbUsuarioZonal.equals(other.tbUsuarioZonal))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "seguridad.entity.TbUsuarioZonal[ tbUsuarioZonal=" + tbUsuarioZonal + " ]";
    }
}
