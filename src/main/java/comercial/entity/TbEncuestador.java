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
@Table(name = "tb_encuestador")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbEncuestador.findAll", query = "SELECT t FROM TbEncuestador t"),
    @NamedQuery(name = "TbEncuestador.findByIdTipoDocumentoT", query = "SELECT t FROM TbEncuestador t WHERE t.tbEncuestadorPK.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbEncuestador.findByIdEncuestador", query = "SELECT t FROM TbEncuestador t WHERE t.tbEncuestadorPK.idEncuestador = :idEncuestador"),
    @NamedQuery(name = "TbEncuestador.findByNombreEncuestador", query = "SELECT t FROM TbEncuestador t WHERE t.nombreEncuestador = :nombreEncuestador"),
    @NamedQuery(name = "TbEncuestador.findByIdProvincia", query = "SELECT t FROM TbEncuestador t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbEncuestador.findByIdDistrito", query = "SELECT t FROM TbEncuestador t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbEncuestador.findByFlagHabilitado", query = "SELECT t FROM TbEncuestador t WHERE t.flagHabilitado = :flagHabilitado"),
    @NamedQuery(name = "TbEncuestador.findByIdUsuarioAlta", query = "SELECT t FROM TbEncuestador t WHERE t.idUsuarioAlta = :idUsuarioAlta"),
    @NamedQuery(name = "TbEncuestador.findByNombreUsuarioAlta", query = "SELECT t FROM TbEncuestador t WHERE t.nombreUsuarioAlta = :nombreUsuarioAlta"),
    @NamedQuery(name = "TbEncuestador.findByFechaAlta", query = "SELECT t FROM TbEncuestador t WHERE t.fechaAlta = :fechaAlta")})
public class TbEncuestador implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbEncuestadorPK tbEncuestadorPK;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "nombre_encuestador")
    private String nombreEncuestador;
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

    public TbEncuestador() {
    }

    public TbEncuestador(TbEncuestadorPK tbEncuestadorPK) {
        this.tbEncuestadorPK = tbEncuestadorPK;
    }

    public TbEncuestador(TbEncuestadorPK tbEncuestadorPK, String nombreEncuestador, int idProvincia, int idDistrito, boolean flagHabilitado, String idUsuarioAlta, String nombreUsuarioAlta, Date fechaAlta) {
        this.tbEncuestadorPK = tbEncuestadorPK;
        this.nombreEncuestador = nombreEncuestador;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.flagHabilitado = flagHabilitado;
        this.idUsuarioAlta = idUsuarioAlta;
        this.nombreUsuarioAlta = nombreUsuarioAlta;
        this.fechaAlta = fechaAlta;
    }

    public TbEncuestador(String idTipoDocumentoT, String idEncuestador) {
        this.tbEncuestadorPK = new TbEncuestadorPK(idTipoDocumentoT, idEncuestador);
    }

    public TbEncuestadorPK getTbEncuestadorPK() {
        return tbEncuestadorPK;
    }

    public void setTbEncuestadorPK(TbEncuestadorPK tbEncuestadorPK) {
        this.tbEncuestadorPK = tbEncuestadorPK;
    }

    public String getNombreEncuestador() {
        return nombreEncuestador;
    }

    public void setNombreEncuestador(String nombreEncuestador) {
        this.nombreEncuestador = nombreEncuestador;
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
        hash += (tbEncuestadorPK != null ? tbEncuestadorPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbEncuestador)) {
            return false;
        }
        TbEncuestador other = (TbEncuestador) object;
        if ((this.tbEncuestadorPK == null && other.tbEncuestadorPK != null) || (this.tbEncuestadorPK != null && !this.tbEncuestadorPK.equals(other.tbEncuestadorPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbEncuestador[ tbEncuestadorPK=" + tbEncuestadorPK + " ]";
    }
    
}
