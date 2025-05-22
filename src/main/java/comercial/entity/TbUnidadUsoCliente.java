/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_unidad_uso_cliente")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbUnidadUsoCliente.findAll", query = "SELECT t FROM TbUnidadUsoCliente t"),
    @NamedQuery(name = "TbUnidadUsoCliente.findByIdCorrUnidadUsoUsuario", query = "SELECT t FROM TbUnidadUsoCliente t WHERE t.idCorrUnidadUsoUsuario = :idCorrUnidadUsoUsuario"),
    @NamedQuery(name = "TbUnidadUsoCliente.findByFechaAlta", query = "SELECT t FROM TbUnidadUsoCliente t WHERE t.fechaAlta = :fechaAlta"),
    @NamedQuery(name = "TbUnidadUsoCliente.findByFechaBaja", query = "SELECT t FROM TbUnidadUsoCliente t WHERE t.fechaBaja = :fechaBaja"),
    @NamedQuery(name = "TbUnidadUsoCliente.findByHabilitado", query = "SELECT t FROM TbUnidadUsoCliente t WHERE t.habilitado = :habilitado")})
public class TbUnidadUsoCliente implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_unidad_uso_usuario")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbUnidadUsoCliente")
    @SequenceGenerator(name="myGeneradorTbUnidadUsoCliente", sequenceName="se_unidad_uso_cliente",allocationSize=1)
    private Long idCorrUnidadUsoUsuario;
    @Basic(optional = false)
    @Column(name = "fecha_alta")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAlta;
    @Column(name = "fecha_baja")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaBaja;
    @Basic(optional = false)
    @Column(name = "habilitado")
    private boolean habilitado;
    @JoinColumn(name = "num_unidad_uso", referencedColumnName = "num_unidad_uso")
    @ManyToOne(optional = false)
    private TbUnidadUso tbUnidadUso;
    @JoinColumns({
        @JoinColumn(name = "id_tipo_documento_t", referencedColumnName = "id_tipo_documento_t"),
        @JoinColumn(name = "id_cliente", referencedColumnName = "id_cliente")})
    @ManyToOne(optional = false)
    private TbCliente tbCliente;
    @Column(name = "id_usuario_registro_alta")
    private String idUsuarioRegistroAlta;
    @Column(name = "id_usuario_registro_baja")
    private String idUsuarioRegistroBaja;

    public TbUnidadUsoCliente() {
    }

    public TbUnidadUsoCliente(Long idCorrUnidadUsoUsuario) {
        this.idCorrUnidadUsoUsuario = idCorrUnidadUsoUsuario;
    }

    public TbUnidadUsoCliente(Long idCorrUnidadUsoUsuario, Date fechaAlta, boolean habilitado) {
        this.idCorrUnidadUsoUsuario = idCorrUnidadUsoUsuario;
        this.fechaAlta = fechaAlta;
        this.habilitado = habilitado;
    }

    public Long getIdCorrUnidadUsoUsuario() {
        return idCorrUnidadUsoUsuario;
    }

    public void setIdCorrUnidadUsoUsuario(Long idCorrUnidadUsoUsuario) {
        this.idCorrUnidadUsoUsuario = idCorrUnidadUsoUsuario;
    }

    public Date getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(Date fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public Date getFechaBaja() {
        return fechaBaja;
    }

    public void setFechaBaja(Date fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public boolean getHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    public TbUnidadUso getTbUnidadUso() {
        return tbUnidadUso;
    }

    public void setTbUnidadUso(TbUnidadUso tbUnidadUso) {
        this.tbUnidadUso = tbUnidadUso;
    }

    public TbCliente getTbCliente() {
        return tbCliente;
    }

    public void setTbCliente(TbCliente tbCliente) {
        this.tbCliente = tbCliente;
    }

    public String getIdUsuarioRegistroAlta() {
        return idUsuarioRegistroAlta;
    }

    public void setIdUsuarioRegistroAlta(String idUsuarioRegistroAlta) {
        this.idUsuarioRegistroAlta = idUsuarioRegistroAlta;
    }

    public String getIdUsuarioRegistroBaja() {
        return idUsuarioRegistroBaja;
    }

    public void setIdUsuarioRegistroBaja(String idUsuarioRegistroBaja) {
        this.idUsuarioRegistroBaja = idUsuarioRegistroBaja;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrUnidadUsoUsuario != null ? idCorrUnidadUsoUsuario.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbUnidadUsoCliente)) {
            return false;
        }
        TbUnidadUsoCliente other = (TbUnidadUsoCliente) object;
        if ((this.idCorrUnidadUsoUsuario == null && other.idCorrUnidadUsoUsuario != null) || (this.idCorrUnidadUsoUsuario != null && !this.idCorrUnidadUsoUsuario.equals(other.idCorrUnidadUsoUsuario))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbUnidadUsoCliente[ idCorrUnidadUsoUsuario=" + idCorrUnidadUsoUsuario + " ]";
    }
    
}
