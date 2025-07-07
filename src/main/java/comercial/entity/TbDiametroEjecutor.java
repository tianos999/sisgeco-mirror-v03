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
@Table(name = "tb_diametro_ejecutor")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbDiametroEjecutor.findAll", query = "SELECT t FROM TbDiametroEjecutor t"),
    @NamedQuery(name = "TbDiametroEjecutor.findByIdDiametroEjecutor", query = "SELECT t FROM TbDiametroEjecutor t WHERE t.idDiametroEjecutor = :idDiametroEjecutor"),
    @NamedQuery(name = "TbDiametroEjecutor.findByTipoConexion", query = "SELECT t FROM TbDiametroEjecutor t WHERE t.tipoConexion = :tipoConexion"),
    @NamedQuery(name = "TbDiametroEjecutor.findByIdDiametroConexionT", query = "SELECT t FROM TbDiametroEjecutor t WHERE t.idDiametroConexionT = :idDiametroConexionT"),
    @NamedQuery(name = "TbDiametroEjecutor.findByFechaDesignacion", query = "SELECT t FROM TbDiametroEjecutor t WHERE t.fechaDesignacion = :fechaDesignacion"),
    @NamedQuery(name = "TbDiametroEjecutor.findByIdResponsableEjecucionConexionT", query = "SELECT t FROM TbDiametroEjecutor t WHERE t.idResponsableEjecucionConexionT = :idResponsableEjecucionConexionT"),
    @NamedQuery(name = "TbDiametroEjecutor.findByEstado", query = "SELECT t FROM TbDiametroEjecutor t WHERE t.estado = :estado"),
    @NamedQuery(name = "TbDiametroEjecutor.findByFechaCese", query = "SELECT t FROM TbDiametroEjecutor t WHERE t.fechaCese = :fechaCese")})
public class TbDiametroEjecutor implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_diametro_ejecutor")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbDiametroEjecutor")
    @SequenceGenerator(name="myGeneradorTbDiametroEjecutor", sequenceName="se_corr_diametro_ejecutor",allocationSize=1)
    private Long idDiametroEjecutor;
    @Column(name = "tipo_conexion")
    private Character tipoConexion;
    @Column(name = "id_diametro_conexion_t")
    private String idDiametroConexionT;
    @Column(name = "fecha_designacion")
    @Temporal(TemporalType.DATE)
    private Date fechaDesignacion;
    @Basic(optional = false)
    @Column(name = "id_responsable_ejecucion_conexion_t")
    private String idResponsableEjecucionConexionT;
    @Column(name = "estado")
    private Boolean estado;
    @Column(name = "fecha_cese")
    @Temporal(TemporalType.DATE)
    private Date fechaCese;
    @JoinColumns({
        @JoinColumn(name = "id_provincia", referencedColumnName = "id_provincia"),
        @JoinColumn(name = "id_distrito", referencedColumnName = "id_distrito")})
    @ManyToOne(optional = false)
    private TbDistrito tbDistrito;

    public TbDiametroEjecutor() {
    }

    public TbDiametroEjecutor(Long idDiametroEjecutor) {
        this.idDiametroEjecutor = idDiametroEjecutor;
    }

    public TbDiametroEjecutor(Long idDiametroEjecutor, String idResponsableEjecucionConexionT) {
        this.idDiametroEjecutor = idDiametroEjecutor;
        this.idResponsableEjecucionConexionT = idResponsableEjecucionConexionT;
    }

    public Long getIdDiametroEjecutor() {
        return idDiametroEjecutor;
    }

    public void setIdDiametroEjecutor(Long idDiametroEjecutor) {
        this.idDiametroEjecutor = idDiametroEjecutor;
    }

    public Character getTipoConexion() {
        return tipoConexion;
    }

    public void setTipoConexion(Character tipoConexion) {
        this.tipoConexion = tipoConexion;
    }

    public String getIdDiametroConexionT() {
        return idDiametroConexionT;
    }

    public void setIdDiametroConexionT(String idDiametroConexionT) {
        this.idDiametroConexionT = idDiametroConexionT;
    }

    public Date getFechaDesignacion() {
        return fechaDesignacion;
    }

    public void setFechaDesignacion(Date fechaDesignacion) {
        this.fechaDesignacion = fechaDesignacion;
    }

    public String getIdResponsableEjecucionConexionT() {
        return idResponsableEjecucionConexionT;
    }

    public void setIdResponsableEjecucionConexionT(String idResponsableEjecucionConexionT) {
        this.idResponsableEjecucionConexionT = idResponsableEjecucionConexionT;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public Date getFechaCese() {
        return fechaCese;
    }

    public void setFechaCese(Date fechaCese) {
        this.fechaCese = fechaCese;
    }

    public TbDistrito getTbDistrito() {
        return tbDistrito;
    }

    public void setTbDistrito(TbDistrito tbDistrito) {
        this.tbDistrito = tbDistrito;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDiametroEjecutor != null ? idDiametroEjecutor.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDiametroEjecutor)) {
            return false;
        }
        TbDiametroEjecutor other = (TbDiametroEjecutor) object;
        if ((this.idDiametroEjecutor == null && other.idDiametroEjecutor != null) || (this.idDiametroEjecutor != null && !this.idDiametroEjecutor.equals(other.idDiametroEjecutor))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbDiametroEjecutor[ idDiametroEjecutor=" + idDiametroEjecutor + " ]";
    }
    
}
