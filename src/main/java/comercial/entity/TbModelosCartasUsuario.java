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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_modelos_cartas_usuario")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbModelosCartasUsuario.findAll", query = "SELECT t FROM TbModelosCartasUsuario t order by t.idModeloCartaUsuario"),
    @NamedQuery(name = "TbModelosCartasUsuario.findByIdModeloCartaUsuario", query = "SELECT t FROM TbModelosCartasUsuario t WHERE t.idModeloCartaUsuario = :idModeloCartaUsuario"),
    @NamedQuery(name = "TbModelosCartasUsuario.findByDescripcionAsunto", query = "SELECT t FROM TbModelosCartasUsuario t WHERE t.descripcionAsunto = :descripcionAsunto"),
    @NamedQuery(name = "TbModelosCartasUsuario.findByCuerpoCarta", query = "SELECT t FROM TbModelosCartasUsuario t WHERE t.cuerpoCarta = :cuerpoCarta")})
public class TbModelosCartasUsuario implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_modelo_carta_usuario")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbModelosCartasUsuario")
    @SequenceGenerator(name="myGeneradorTbModelosCartasUsuario", sequenceName="tb_modelos_cartas_usuario_id_modelo_carta_usuario_seq",allocationSize=1)
    private Long idModeloCartaUsuario;
    @Basic(optional = false)
    @Column(name = "descripcion_asunto")
    private String descripcionAsunto;
    @Basic(optional = false)
    @Column(name = "cuerpo_carta")
    private String cuerpoCarta;

    public TbModelosCartasUsuario() {
    }

    public TbModelosCartasUsuario(Long idModeloCartaUsuario) {
        this.idModeloCartaUsuario = idModeloCartaUsuario;
    }

    public TbModelosCartasUsuario(Long idModeloCartaUsuario, String descripcionAsunto, String cuerpoCarta) {
        this.idModeloCartaUsuario = idModeloCartaUsuario;
        this.descripcionAsunto = descripcionAsunto;
        this.cuerpoCarta = cuerpoCarta;
    }

    public Long getIdModeloCartaUsuario() {
        return idModeloCartaUsuario;
    }

    public void setIdModeloCartaUsuario(Long idModeloCartaUsuario) {
        this.idModeloCartaUsuario = idModeloCartaUsuario;
    }

    public String getDescripcionAsunto() {
        return descripcionAsunto;
    }

    public void setDescripcionAsunto(String descripcionAsunto) {
        this.descripcionAsunto = descripcionAsunto;
    }

    public String getCuerpoCarta() {
        return cuerpoCarta;
    }

    public void setCuerpoCarta(String cuerpoCarta) {
        this.cuerpoCarta = cuerpoCarta;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idModeloCartaUsuario != null ? idModeloCartaUsuario.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbModelosCartasUsuario)) {
            return false;
        }
        TbModelosCartasUsuario other = (TbModelosCartasUsuario) object;
        if ((this.idModeloCartaUsuario == null && other.idModeloCartaUsuario != null) || (this.idModeloCartaUsuario != null && !this.idModeloCartaUsuario.equals(other.idModeloCartaUsuario))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbModelosCartasUsuario[ idModeloCartaUsuario=" + idModeloCartaUsuario + " ]";
    }
    
}
