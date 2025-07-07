/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author cesar
 */
@Entity
@Table(name = "tb_distrito_ambito_tarifario")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbDistritoAmbitoTarifario.findAll", query = "SELECT t FROM TbDistritoAmbitoTarifario t"),
    @NamedQuery(name = "TbDistritoAmbitoTarifario.findByIdProvincia", query = "SELECT t FROM TbDistritoAmbitoTarifario t WHERE t.tbDistritoAmbitoTarifarioPK.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbDistritoAmbitoTarifario.findByIdDistrito", query = "SELECT t FROM TbDistritoAmbitoTarifario t WHERE t.tbDistritoAmbitoTarifarioPK.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbDistritoAmbitoTarifario.findByIdProvinciaIdDistrito", query = "SELECT t FROM TbDistritoAmbitoTarifario t WHERE t.tbDistritoAmbitoTarifarioPK.idProvincia = :idProvincia and t.tbDistritoAmbitoTarifarioPK.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbDistritoAmbitoTarifario.findByFechaAsociacion", query = "SELECT t FROM TbDistritoAmbitoTarifario t WHERE t.fechaAsociacion = :fechaAsociacion")})
public class TbDistritoAmbitoTarifario implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbDistritoPK tbDistritoAmbitoTarifarioPK;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_asociacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAsociacion;
    @JoinColumns({
        @JoinColumn(name = "id_provincia", referencedColumnName = "id_provincia", insertable = false, updatable = false),
        @JoinColumn(name = "id_distrito", referencedColumnName = "id_distrito", insertable = false, updatable = false)})
    @OneToOne(optional = false)
    private TbDistrito tbDistrito;
    @JoinColumn(name = "id_ambito_tarifario", referencedColumnName = "id_ambito_tarifario")
    @ManyToOne(optional = false)
    private TbAmbitoTarifario idAmbitoTarifario;

    public TbDistritoAmbitoTarifario() {
    }

    public TbDistritoAmbitoTarifario(TbDistritoPK tbDistritoAmbitoTarifarioPK) {
        this.tbDistritoAmbitoTarifarioPK = tbDistritoAmbitoTarifarioPK;
    }

    public TbDistritoAmbitoTarifario(TbDistritoPK tbDistritoAmbitoTarifarioPK, Date fechaAsociacion) {
        this.tbDistritoAmbitoTarifarioPK = tbDistritoAmbitoTarifarioPK;
        this.fechaAsociacion = fechaAsociacion;
    }

    public TbDistritoAmbitoTarifario(int idProvincia, int idDistrito) {
        this.tbDistritoAmbitoTarifarioPK = new TbDistritoPK(idProvincia, idDistrito);
    }

    public TbDistritoPK getTbDistritoAmbitoTarifarioPK() {
        return tbDistritoAmbitoTarifarioPK;
    }

    public void setTbDistritoAmbitoTarifarioPK(TbDistritoPK tbDistritoAmbitoTarifarioPK) {
        this.tbDistritoAmbitoTarifarioPK = tbDistritoAmbitoTarifarioPK;
    }

    public Date getFechaAsociacion() {
        return fechaAsociacion;
    }

    public void setFechaAsociacion(Date fechaAsociacion) {
        this.fechaAsociacion = fechaAsociacion;
    }

    public TbDistrito getTbDistrito() {
        return tbDistrito;
    }

    public void setTbDistrito(TbDistrito tbDistrito) {
        this.tbDistrito = tbDistrito;
    }

    public TbAmbitoTarifario getIdAmbitoTarifario() {
        return idAmbitoTarifario;
    }

    public void setIdAmbitoTarifario(TbAmbitoTarifario idAmbitoTarifario) {
        this.idAmbitoTarifario = idAmbitoTarifario;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbDistritoAmbitoTarifarioPK != null ? tbDistritoAmbitoTarifarioPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDistritoAmbitoTarifario)) {
            return false;
        }
        TbDistritoAmbitoTarifario other = (TbDistritoAmbitoTarifario) object;
        if ((this.tbDistritoAmbitoTarifarioPK == null && other.tbDistritoAmbitoTarifarioPK != null) || (this.tbDistritoAmbitoTarifarioPK != null && !this.tbDistritoAmbitoTarifarioPK.equals(other.tbDistritoAmbitoTarifarioPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "mapitas.TbDistritoAmbitoTarifario[ tbDistritoAmbitoTarifarioPK=" + tbDistritoAmbitoTarifarioPK + " ]";
    }
    
}
