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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author LuisGabriel
 */
@Entity
@Table(name = "tb_notificador")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbNotificador.findAll", query = "SELECT t FROM TbNotificador t"),
    @NamedQuery(name = "TbNotificador.findByIdTipoDocumentoT", query = "SELECT t FROM TbNotificador t WHERE t.tbNotificadorPK.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbNotificador.findByIdNotificador", query = "SELECT t FROM TbNotificador t WHERE t.tbNotificadorPK.idNotificador = :idNotificador"),
    @NamedQuery(name = "TbNotificador.findByNombreNotificador", query = "SELECT t FROM TbNotificador t WHERE t.nombreNotificador = :nombreNotificador"),
    @NamedQuery(name = "TbNotificador.findByIdProvincia", query = "SELECT t FROM TbNotificador t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbNotificador.findByIdDistrito", query = "SELECT t FROM TbNotificador t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbNotificador.findByFlagHabilitado", query = "SELECT t FROM TbNotificador t WHERE t.flagHabilitado = :flagHabilitado"),
    @NamedQuery(name = "TbNotificador.findByIdUsuarioAlta", query = "SELECT t FROM TbNotificador t WHERE t.idUsuarioAlta = :idUsuarioAlta"),
    @NamedQuery(name = "TbNotificador.findByNombreUsuarioAlta", query = "SELECT t FROM TbNotificador t WHERE t.nombreUsuarioAlta = :nombreUsuarioAlta"),
    @NamedQuery(name = "TbNotificador.findByFechaAlta", query = "SELECT t FROM TbNotificador t WHERE t.fechaAlta = :fechaAlta")})
public class TbNotificador implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbNotificadorPK tbNotificadorPK;
    @Basic(optional = false)
    @NotNull
    @Column(name = "nombre_notificador")
    private String nombreNotificador;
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
    @Column(name = "id_usuario_alta")
    private String idUsuarioAlta;
    @Basic(optional = false)
    @NotNull
    @Column(name = "nombre_usuario_alta")
    private String nombreUsuarioAlta;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_alta")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAlta;

    public TbNotificador() {
    }

    public TbNotificador(TbNotificadorPK tbNotificadorPK) {
        this.tbNotificadorPK = tbNotificadorPK;
    }

    public TbNotificador(TbNotificadorPK tbNotificadorPK, String nombreNotificador, int idProvincia, int idDistrito, boolean flagHabilitado, String idUsuarioAlta, String nombreUsuarioAlta, Date fechaAlta) {
        this.tbNotificadorPK = tbNotificadorPK;
        this.nombreNotificador = nombreNotificador;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.flagHabilitado = flagHabilitado;
        this.idUsuarioAlta = idUsuarioAlta;
        this.nombreUsuarioAlta = nombreUsuarioAlta;
        this.fechaAlta = fechaAlta;
    }

    public TbNotificador(String idTipoDocumentoT, String idNotificador) {
        this.tbNotificadorPK = new TbNotificadorPK(idTipoDocumentoT, idNotificador);
    }

    public TbNotificadorPK getTbNotificadorPK() {
        return tbNotificadorPK;
    }

    public void setTbNotificadorPK(TbNotificadorPK tbNotificadorPK) {
        this.tbNotificadorPK = tbNotificadorPK;
    }

    public String getNombreNotificador() {
        return nombreNotificador;
    }

    public void setNombreNotificador(String nombreNotificador) {
        this.nombreNotificador = nombreNotificador;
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
        hash += (tbNotificadorPK != null ? tbNotificadorPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbNotificador)) {
            return false;
        }
        TbNotificador other = (TbNotificador) object;
        if ((this.tbNotificadorPK == null && other.tbNotificadorPK != null) || (this.tbNotificadorPK != null && !this.tbNotificadorPK.equals(other.tbNotificadorPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbNotificador[ tbNotificadorPK=" + tbNotificadorPK + " ]";
    }
    
}
