/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigInteger;
import java.sql.Timestamp;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author EYLER CRUZ
 */
@Entity
@Table(name = "tb_problema_responsable")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProblemaResponsable.findAll", query = "SELECT t FROM TbProblemaResponsable t"),
    @NamedQuery(name = "TbProblemaResponsable.findByIdCorrProblemaResponsable", query = "SELECT t FROM TbProblemaResponsable t WHERE t.idCorrProblemaResponsable = :idCorrProblemaResponsable"),
    @NamedQuery(name = "TbProblemaResponsable.findByIdProvincia", query = "SELECT t FROM TbProblemaResponsable t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbProblemaResponsable.findByIdDistrito", query = "SELECT t FROM TbProblemaResponsable t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbProblemaResponsable.findByIdTipoReclamoT", query = "SELECT t FROM TbProblemaResponsable t WHERE t.idTipoReclamoT = :idTipoReclamoT"),
    @NamedQuery(name = "TbProblemaResponsable.findByIdAreaInicial", query = "SELECT t FROM TbProblemaResponsable t WHERE t.idAreaInicial = :idAreaInicial"),
    @NamedQuery(name = "TbProblemaResponsable.findByDniResponsable", query = "SELECT t FROM TbProblemaResponsable t WHERE t.dniResponsable = :dniResponsable"),
    @NamedQuery(name = "TbProblemaResponsable.findByNombreResponsable", query = "SELECT t FROM TbProblemaResponsable t WHERE t.nombreResponsable = :nombreResponsable"),
    @NamedQuery(name = "TbProblemaResponsable.findByTelefonoResponsable", query = "SELECT t FROM TbProblemaResponsable t WHERE t.telefonoResponsable = :telefonoResponsable"),
    @NamedQuery(name = "TbProblemaResponsable.findByResponsable", query = "SELECT t FROM TbProblemaResponsable t WHERE t.idProvincia = :idProvincia and t.idDistrito = :idDistrito")})
public class TbProblemaResponsable implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_problema_responsable")
    private Long idCorrProblemaResponsable;
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "id_tipo_reclamo_t")
    private Integer idTipoReclamoT;
    @Column(name = "id_corr_tipo_reclamo_problema")
    private Long idCorrTipoReclamoProblema;
    @Column(name = "id_area_inicial")
    private Integer idAreaInicial;
    @Column(name = "dni_responsable")
    private String dniResponsable;
    @Column(name = "nombre_responsable")
    private String nombreResponsable;
    @Column(name = "telefono_responsable")
    private String telefonoResponsable;
    @Column(name="fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name="id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name="nombre_usuario_registro")
    private String nombreUsuarioRegistro;
    

    public TbProblemaResponsable() {
    }

    public TbProblemaResponsable(Integer idProvincia, Integer idDistrito, Long idCorrTipoReclamoProblema) {
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;
    }
    
    public TbProblemaResponsable(Long idCorrProblemaResponsable, Integer idProvincia, Integer idDistrito, Integer idTipoReclamoT, Long idCorrTipoReclamoProblema, Integer idAreaInicial, String dniResponsable, String nombreResponsable, String telefonoResponsable) {
        this.idCorrProblemaResponsable = idCorrProblemaResponsable;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.idTipoReclamoT = idTipoReclamoT;
        this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;
        this.idAreaInicial = idAreaInicial;
        this.dniResponsable = dniResponsable;
        this.nombreResponsable = nombreResponsable;
        this.telefonoResponsable = telefonoResponsable;
    }
    
    public TbProblemaResponsable(Long idCorrProblemaResponsable) {
        this.idCorrProblemaResponsable = idCorrProblemaResponsable;
    }

    public Long getIdCorrProblemaResponsable() {
        return idCorrProblemaResponsable;
    }

    public void setIdCorrProblemaResponsable(Long idCorrProblemaResponsable) {
        this.idCorrProblemaResponsable = idCorrProblemaResponsable;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Integer getIdTipoReclamoT() {
        return idTipoReclamoT;
    }

    public void setIdTipoReclamoT(Integer idTipoReclamoT) {
        this.idTipoReclamoT = idTipoReclamoT;
    }

    public Long getIdCorrTipoReclamoProblema() {
        return idCorrTipoReclamoProblema;
    }

    public void setIdCorrTipoReclamoProblema(Long idCorrTipoReclamoProblema) {
        this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;
    }

    public Integer getIdAreaInicial() {
        return idAreaInicial;
    }

    public void setIdAreaInicial(Integer idAreaInicial) {
        this.idAreaInicial = idAreaInicial;
    }

    public String getDniResponsable() {
        return dniResponsable;
    }

    public void setDniResponsable(String dniResponsable) {
        this.dniResponsable = dniResponsable;
    }

    public String getNombreResponsable() {
        return nombreResponsable;
    }

    public void setNombreResponsable(String nombreResponsable) {
        this.nombreResponsable = nombreResponsable;
    }

    public String getTelefonoResponsable() {
        return telefonoResponsable;
    }

    public void setTelefonoResponsable(String telefonoResponsable) {
        this.telefonoResponsable = telefonoResponsable;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public String getNombreUsuarioRegistro() {
        return nombreUsuarioRegistro;
    }

    public void setNombreUsuarioRegistro(String nombreUsuarioRegistro) {
        this.nombreUsuarioRegistro = nombreUsuarioRegistro;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrProblemaResponsable != null ? idCorrProblemaResponsable.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProblemaResponsable)) {
            return false;
        }
        TbProblemaResponsable other = (TbProblemaResponsable) object;
        if ((this.idCorrProblemaResponsable == null && other.idCorrProblemaResponsable != null) || (this.idCorrProblemaResponsable != null && !this.idCorrProblemaResponsable.equals(other.idCorrProblemaResponsable))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbProblemaResponsable[ idCorrProblemaResponsable=" + idCorrProblemaResponsable + " ]";
    }
    
}
