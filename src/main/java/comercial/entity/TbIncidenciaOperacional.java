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
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author EYLER CRUZ
 */
@Entity
@Table(name = "tb_incidencia_operacional")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbIncidenciaOperacional.findAll", query = "SELECT t FROM TbIncidenciaOperacional t"),
    @NamedQuery(name = "TbIncidenciaOperacional.findByIdCorrIncidenciaOperacional", query = "SELECT t FROM TbIncidenciaOperacional t WHERE t.idCorrIncidenciaOperacional = :idCorrIncidenciaOperacional"),
    @NamedQuery(name = "TbIncidenciaOperacional.findByIdProvincia", query = "SELECT t FROM TbIncidenciaOperacional t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbIncidenciaOperacional.findByIdDistrito", query = "SELECT t FROM TbIncidenciaOperacional t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbIncidenciaOperacional.findByIdSectorGis", query = "SELECT t FROM TbIncidenciaOperacional t WHERE t.idSectorGis = :idSectorGis"),
    @NamedQuery(name = "TbIncidenciaOperacional.findByDescSectorGis", query = "SELECT t FROM TbIncidenciaOperacional t WHERE t.descSectorGis = :descSectorGis"),
    @NamedQuery(name = "TbIncidenciaOperacional.findByManzana", query = "SELECT t FROM TbIncidenciaOperacional t WHERE t.manzana = :manzana"),
    @NamedQuery(name = "TbIncidenciaOperacional.findByIdInfraestructuraGis", query = "SELECT t FROM TbIncidenciaOperacional t WHERE t.idInfraestructuraGis = :idInfraestructuraGis"),
    @NamedQuery(name = "TbIncidenciaOperacional.findByDescInfraestructura", query = "SELECT t FROM TbIncidenciaOperacional t WHERE t.descInfraestructura = :descInfraestructura"),
    @NamedQuery(name = "TbIncidenciaOperacional.findByFechaIncidencia", query = "SELECT t FROM TbIncidenciaOperacional t WHERE t.fechaIncidencia = :fechaIncidencia"),
    @NamedQuery(name = "TbIncidenciaOperacional.findByHoraInicio", query = "SELECT t FROM TbIncidenciaOperacional t WHERE t.horaInicio = :horaInicio"),
    @NamedQuery(name = "TbIncidenciaOperacional.findByHoraFin", query = "SELECT t FROM TbIncidenciaOperacional t WHERE t.horaFin = :horaFin"),
    @NamedQuery(name = "TbIncidenciaOperacional.findByObservacion", query = "SELECT t FROM TbIncidenciaOperacional t WHERE t.observacion = :observacion"),
    @NamedQuery(name = "TbIncidenciaOperacional.findByIdUsuario", query = "SELECT t FROM TbIncidenciaOperacional t WHERE t.idUsuario = :idUsuario"),
    @NamedQuery(name = "TbIncidenciaOperacional.findByNombreUsuario", query = "SELECT t FROM TbIncidenciaOperacional t WHERE t.nombreUsuario = :nombreUsuario"),
    @NamedQuery(name = "TbIncidenciaOperacional.findByFechaRegistro", query = "SELECT t FROM TbIncidenciaOperacional t WHERE t.fechaRegistro = :fechaRegistro")})
public class TbIncidenciaOperacional implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_incidencia_operacional")
    private Integer idCorrIncidenciaOperacional;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private long idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private long idDistrito;
    @Basic(optional = false)
    @Column(name = "id_sector_gis")
    private int idSectorGis;
    @Basic(optional = false)
    @Column(name = "desc_sector_gis")
    private String descSectorGis;
    @Basic(optional = false)
    @Column(name = "manzana")
    private String manzana;
    @Basic(optional = false)
    @Column(name = "id_infraestructura_gis")
    private int idInfraestructuraGis;
    @Basic(optional = false)
    @Column(name = "desc_infraestructura")
    private String descInfraestructura;
    @Basic(optional = false)
    @Column(name = "fecha_incidencia")
    @Temporal(TemporalType.DATE)
    private Date fechaIncidencia;
    @Basic(optional = false)
    @Column(name = "hora_inicio")
    private String horaInicio;
    @Basic(optional = false)
    @Column(name = "hora_fin")
    private String horaFin;
    @Basic(optional = false)
    @Column(name = "observacion")
    private String observacion;
    @Basic(optional = false)
    @Column(name = "id_usuario")
    private String idUsuario;
    @Basic(optional = false)
    @Column(name = "nombre_usuario")
    private String nombreUsuario;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;

    public TbIncidenciaOperacional() {
    }

    public TbIncidenciaOperacional(Integer idCorrIncidenciaOperacional) {
        this.idCorrIncidenciaOperacional = idCorrIncidenciaOperacional;
    }

    public TbIncidenciaOperacional(Integer idCorrIncidenciaOperacional, long idProvincia, long idDistrito, int idSectorGis, String descSectorGis, String manzana, int idInfraestructuraGis, String descInfraestructura, Date fechaIncidencia, String horaInicio, String horaFin, String observacion, String idUsuario, String nombreUsuario, Date fechaRegistro) {
        this.idCorrIncidenciaOperacional = idCorrIncidenciaOperacional;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.idSectorGis = idSectorGis;
        this.descSectorGis = descSectorGis;
        this.manzana = manzana;
        this.idInfraestructuraGis = idInfraestructuraGis;
        this.descInfraestructura = descInfraestructura;
        this.fechaIncidencia = fechaIncidencia;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.observacion = observacion;
        this.idUsuario = idUsuario;
        this.nombreUsuario = nombreUsuario;
        this.fechaRegistro = fechaRegistro;
    }

    public Integer getIdCorrIncidenciaOperacional() {
        return idCorrIncidenciaOperacional;
    }

    public void setIdCorrIncidenciaOperacional(Integer idCorrIncidenciaOperacional) {
        this.idCorrIncidenciaOperacional = idCorrIncidenciaOperacional;
    }

    public long getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(long idProvincia) {
        this.idProvincia = idProvincia;
    }

    public long getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(long idDistrito) {
        this.idDistrito = idDistrito;
    }

    public int getIdSectorGis() {
        return idSectorGis;
    }

    public void setIdSectorGis(int idSectorGis) {
        this.idSectorGis = idSectorGis;
    }

    public String getDescSectorGis() {
        return descSectorGis;
    }

    public void setDescSectorGis(String descSectorGis) {
        this.descSectorGis = descSectorGis;
    }

    public String getManzana() {
        return manzana;
    }

    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    public int getIdInfraestructuraGis() {
        return idInfraestructuraGis;
    }

    public void setIdInfraestructuraGis(int idInfraestructuraGis) {
        this.idInfraestructuraGis = idInfraestructuraGis;
    }

    public String getDescInfraestructura() {
        return descInfraestructura;
    }

    public void setDescInfraestructura(String descInfraestructura) {
        this.descInfraestructura = descInfraestructura;
    }

    public Date getFechaIncidencia() {
        return fechaIncidencia;
    }

    public void setFechaIncidencia(Date fechaIncidencia) {
        this.fechaIncidencia = fechaIncidencia;
    }

    public String getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
    }

    public String getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(String horaFin) {
        this.horaFin = horaFin;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrIncidenciaOperacional != null ? idCorrIncidenciaOperacional.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbIncidenciaOperacional)) {
            return false;
        }
        TbIncidenciaOperacional other = (TbIncidenciaOperacional) object;
        if ((this.idCorrIncidenciaOperacional == null && other.idCorrIncidenciaOperacional != null) || (this.idCorrIncidenciaOperacional != null && !this.idCorrIncidenciaOperacional.equals(other.idCorrIncidenciaOperacional))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbIncidenciaOperacional[ idCorrIncidenciaOperacional=" + idCorrIncidenciaOperacional + " ]";
    }
    
}
