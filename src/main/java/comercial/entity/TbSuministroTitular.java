/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_suministro_titular")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSuministroTitular.findAll", query = "SELECT t FROM TbSuministroTitular t"),
    @NamedQuery(name = "TbSuministroTitular.findByIdCorrDetalleSuministroUsuario", query = "SELECT t FROM TbSuministroTitular t WHERE t.idCorrDetalleSuministroUsuario = :idCorrDetalleSuministroUsuario"),
    @NamedQuery(name = "TbSuministroTitular.findByIdProvincia", query = "SELECT t FROM TbSuministroTitular t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbSuministroTitular.findByIdDistrito", query = "SELECT t FROM TbSuministroTitular t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbSuministroTitular.findByIdTipoResponsableT", query = "SELECT t FROM TbSuministroTitular t WHERE t.idTipoResponsableT = :idTipoResponsableT"),
    @NamedQuery(name = "TbSuministroTitular.findByHabilitado", query = "SELECT t FROM TbSuministroTitular t WHERE t.habilitado = :habilitado"),
    @NamedQuery(name = "TbSuministroTitular.findByFechaAlta", query = "SELECT t FROM TbSuministroTitular t WHERE t.fechaAlta = :fechaAlta"),
    @NamedQuery(name = "TbSuministroTitular.findByFechaBaja", query = "SELECT t FROM TbSuministroTitular t WHERE t.fechaBaja = :fechaBaja"),
    @NamedQuery(name = "TbSuministroTitular.findTitularSuministroHabilitadoBySuministro", query = "SELECT t FROM TbSuministroTitular t WHERE t.tbSuministro.numInscripcion = :numInscripcion AND t.habilitado = :habilitado")
})
public class TbSuministroTitular implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_detalle_suministro_usuario")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbSuministroTitular")
    @SequenceGenerator(name="myGeneradorTbSuministroTitular", sequenceName="se_suministro_usuario",allocationSize=1)
    private Integer idCorrDetalleSuministroUsuario;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Column(name = "id_tipo_responsable_t")
    private String idTipoResponsableT;
    @Basic(optional = false)
    @Column(name = "habilitado")
    private boolean habilitado;
    @Basic(optional = false)
    @Column(name = "fecha_alta")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAlta;
    @Column(name = "fecha_baja")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaBaja;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro;
    @JoinColumns({
        @JoinColumn(name = "id_tipo_documento_t", referencedColumnName = "id_tipo_documento_t"),
        @JoinColumn(name = "id_cliente", referencedColumnName = "id_cliente")})
    @ManyToOne(optional = false)
    private TbCliente tbCliente;
    @Column(name = "id_usuario_registro_alta")
    private String idUsuarioRegistroAlta;
    @Column(name = "id_usuario_registro_baja")
    private String idUsuarioRegistroBaja;

    public TbSuministroTitular() {
    }

    public TbSuministroTitular(Integer idCorrDetalleSuministroUsuario) {
        this.idCorrDetalleSuministroUsuario = idCorrDetalleSuministroUsuario;
    }

    public TbSuministroTitular(Integer idCorrDetalleSuministroUsuario, int idProvincia, int idDistrito, boolean habilitado, Date fechaAlta) {
        this.idCorrDetalleSuministroUsuario = idCorrDetalleSuministroUsuario;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.habilitado = habilitado;
        this.fechaAlta = fechaAlta;
    }

    public Integer getIdCorrDetalleSuministroUsuario() {
        return idCorrDetalleSuministroUsuario;
    }

    public void setIdCorrDetalleSuministroUsuario(Integer idCorrDetalleSuministroUsuario) {
        this.idCorrDetalleSuministroUsuario = idCorrDetalleSuministroUsuario;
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

    public String getIdTipoResponsableT() {
        return idTipoResponsableT;
    }

    public void setIdTipoResponsableT(String idTipoResponsableT) {
        this.idTipoResponsableT = idTipoResponsableT;
    }

    public boolean getHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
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

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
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
        hash += (idCorrDetalleSuministroUsuario != null ? idCorrDetalleSuministroUsuario.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSuministroTitular)) {
            return false;
        }
        TbSuministroTitular other = (TbSuministroTitular) object;
        if ((this.idCorrDetalleSuministroUsuario == null && other.idCorrDetalleSuministroUsuario != null) || (this.idCorrDetalleSuministroUsuario != null && !this.idCorrDetalleSuministroUsuario.equals(other.idCorrDetalleSuministroUsuario))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSuministroTitular[ idCorrDetalleSuministroUsuario=" + idCorrDetalleSuministroUsuario + " ]";
    }
    
}
