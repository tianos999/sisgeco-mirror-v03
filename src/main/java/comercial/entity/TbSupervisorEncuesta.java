/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author LuisGabriel
 */
@Entity
@Table(name = "tb_supervisor_encuesta")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSupervisorEncuesta.findAll", query = "SELECT t FROM TbSupervisorEncuesta t"),
    @NamedQuery(name = "TbSupervisorEncuesta.findByIdTipoDocumentoT", query = "SELECT t FROM TbSupervisorEncuesta t WHERE t.tbSupervisorEncuestaPK.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbSupervisorEncuesta.findByIdSupervisorEncuesta", query = "SELECT t FROM TbSupervisorEncuesta t WHERE t.tbSupervisorEncuestaPK.idSupervisorEncuesta = :idSupervisorEncuesta"),
    @NamedQuery(name = "TbSupervisorEncuesta.findByNombreSupervisorEncuesta", query = "SELECT t FROM TbSupervisorEncuesta t WHERE t.nombreSupervisorEncuesta = :nombreSupervisorEncuesta"),
    @NamedQuery(name = "TbSupervisorEncuesta.findByIdProvincia", query = "SELECT t FROM TbSupervisorEncuesta t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbSupervisorEncuesta.findByIdDistrito", query = "SELECT t FROM TbSupervisorEncuesta t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbSupervisorEncuesta.findByFlagHabilitado", query = "SELECT t FROM TbSupervisorEncuesta t WHERE t.flagHabilitado = :flagHabilitado"),
    @NamedQuery(name = "TbSupervisorEncuesta.findByIdUsuarioAlta", query = "SELECT t FROM TbSupervisorEncuesta t WHERE t.idUsuarioAlta = :idUsuarioAlta"),
    @NamedQuery(name = "TbSupervisorEncuesta.findByNombreUsuarioAlta", query = "SELECT t FROM TbSupervisorEncuesta t WHERE t.nombreUsuarioAlta = :nombreUsuarioAlta"),
    @NamedQuery(name = "TbSupervisorEncuesta.findByFechaAlta", query = "SELECT t FROM TbSupervisorEncuesta t WHERE t.fechaAlta = :fechaAlta")})
public class TbSupervisorEncuesta implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbSupervisorEncuestaPK tbSupervisorEncuestaPK;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "nombre_supervisor_encuesta")
    private String nombreSupervisorEncuesta;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_habilitado")
    private boolean flagHabilitado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "id_usuario_alta")
    private String idUsuarioAlta;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "nombre_usuario_alta")
    private String nombreUsuarioAlta;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_alta")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAlta;

    public TbSupervisorEncuesta() {
    }

    public TbSupervisorEncuesta(TbSupervisorEncuestaPK tbSupervisorEncuestaPK) {
        this.tbSupervisorEncuestaPK = tbSupervisorEncuestaPK;
    }

    public TbSupervisorEncuesta(TbSupervisorEncuestaPK tbSupervisorEncuestaPK, String nombreSupervisorEncuesta, int idProvincia, int idDistrito, boolean flagHabilitado, String idUsuarioAlta, String nombreUsuarioAlta, Date fechaAlta) {
        this.tbSupervisorEncuestaPK = tbSupervisorEncuestaPK;
        this.nombreSupervisorEncuesta = nombreSupervisorEncuesta;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.flagHabilitado = flagHabilitado;
        this.idUsuarioAlta = idUsuarioAlta;
        this.nombreUsuarioAlta = nombreUsuarioAlta;
        this.fechaAlta = fechaAlta;
    }

    public TbSupervisorEncuesta(String idTipoDocumentoT, String idSupervisorEncuesta) {
        this.tbSupervisorEncuestaPK = new TbSupervisorEncuestaPK(idTipoDocumentoT, idSupervisorEncuesta);
    }

    public TbSupervisorEncuestaPK getTbSupervisorEncuestaPK() {
        return tbSupervisorEncuestaPK;
    }

    public void setTbSupervisorEncuestaPK(TbSupervisorEncuestaPK tbSupervisorEncuestaPK) {
        this.tbSupervisorEncuestaPK = tbSupervisorEncuestaPK;
    }

    public String getNombreSupervisorEncuesta() {
        return nombreSupervisorEncuesta;
    }

    public void setNombreSupervisorEncuesta(String nombreSupervisorEncuesta) {
        this.nombreSupervisorEncuesta = nombreSupervisorEncuesta;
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

    public boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public String getIdUsuarioAlta() {
        return idUsuarioAlta;
    }

    public void setIdUsuarioAlta(String idUsuarioAlta) {
        this.idUsuarioAlta = idUsuarioAlta;
    }

    public String getNombreUsuarioAlta() {
        return nombreUsuarioAlta;
    }

    public void setNombreUsuarioAlta(String nombreUsuarioAlta) {
        this.nombreUsuarioAlta = nombreUsuarioAlta;
    }

    public Date getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(Date fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbSupervisorEncuestaPK != null ? tbSupervisorEncuestaPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSupervisorEncuesta)) {
            return false;
        }
        TbSupervisorEncuesta other = (TbSupervisorEncuesta) object;
        if ((this.tbSupervisorEncuestaPK == null && other.tbSupervisorEncuestaPK != null) || (this.tbSupervisorEncuestaPK != null && !this.tbSupervisorEncuestaPK.equals(other.tbSupervisorEncuestaPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSupervisorEncuesta[ tbSupervisorEncuestaPK=" + tbSupervisorEncuestaPK + " ]";
    }
    
}
