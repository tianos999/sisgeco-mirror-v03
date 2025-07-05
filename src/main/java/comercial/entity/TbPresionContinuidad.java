/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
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
@Table(name = "tb_presion_continuidad")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbPresionContinuidad.findAll", query = "SELECT t FROM TbPresionContinuidad t"),
    @NamedQuery(name = "TbPresionContinuidad.findByIdCorrPresionContinuidad", query = "SELECT t FROM TbPresionContinuidad t WHERE t.idCorrPresionContinuidad = :idCorrPresionContinuidad"),
    @NamedQuery(name = "TbPresionContinuidad.findByNumInscripcion", query = "SELECT t FROM TbPresionContinuidad t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbPresionContinuidad.findByNumTipoZona", query = "SELECT t FROM TbPresionContinuidad t WHERE t.numTipoZona = :numTipoZona"),
    @NamedQuery(name = "TbPresionContinuidad.findByPresion", query = "SELECT t FROM TbPresionContinuidad t WHERE t.presion = :presion"),
    @NamedQuery(name = "TbPresionContinuidad.findByContinuidad", query = "SELECT t FROM TbPresionContinuidad t WHERE t.continuidad = :continuidad"),
    @NamedQuery(name = "TbPresionContinuidad.findByFechaLectura", query = "SELECT t FROM TbPresionContinuidad t WHERE t.fechaLectura = :fechaLectura"),
    @NamedQuery(name = "TbPresionContinuidad.findByHoraLectura", query = "SELECT t FROM TbPresionContinuidad t WHERE t.horaLectura = :horaLectura"),
    @NamedQuery(name = "TbPresionContinuidad.findByIdUsuarioRegistro", query = "SELECT t FROM TbPresionContinuidad t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbPresionContinuidad.findByNombreUsuarioRegistro", query = "SELECT t FROM TbPresionContinuidad t WHERE t.nombreUsuarioRegistro = :nombreUsuarioRegistro"),
    @NamedQuery(name = "TbPresionContinuidad.findByFechaRegistro", query = "SELECT t FROM TbPresionContinuidad t WHERE t.fechaRegistro = :fechaRegistro")})
public class TbPresionContinuidad implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_presion_continuidad")
    private Long idCorrPresionContinuidad;
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private long numInscripcion;
    @Basic(optional = false)
    @Column(name = "num_tipo_zona")
    private String numTipoZona;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "presion")
    private BigDecimal presion;
    @Basic(optional = false)
    @Column(name = "continuidad")
    private BigDecimal continuidad;
    @Basic(optional = false)
    @Column(name = "fecha_lectura")
    @Temporal(TemporalType.DATE)
    private Date fechaLectura;
    @Basic(optional = false)
    @Column(name = "hora_lectura")
    @Temporal(TemporalType.TIME)
    private Date horaLectura;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "nombre_usuario_registro")
    private String nombreUsuarioRegistro;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "mes")
    private Integer mes;
    @Column(name = "anio")
    private Integer anio;

    public TbPresionContinuidad() {
    }

    public TbPresionContinuidad(Long idCorrPresionContinuidad) {
        this.idCorrPresionContinuidad = idCorrPresionContinuidad;
    }

    public TbPresionContinuidad(Long idCorrPresionContinuidad, long numInscripcion, String numTipoZona, BigDecimal presion, BigDecimal continuidad, Date fechaLectura, Date horaLectura) {
        this.idCorrPresionContinuidad = idCorrPresionContinuidad;
        this.numInscripcion = numInscripcion;
        this.numTipoZona = numTipoZona;
        this.presion = presion;
        this.continuidad = continuidad;
        this.fechaLectura = fechaLectura;
        this.horaLectura = horaLectura;
    }

    public Long getIdCorrPresionContinuidad() {
        return idCorrPresionContinuidad;
    }

    public void setIdCorrPresionContinuidad(Long idCorrPresionContinuidad) {
        this.idCorrPresionContinuidad = idCorrPresionContinuidad;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getNumTipoZona() {
        return numTipoZona;
    }

    public void setNumTipoZona(String numTipoZona) {
        this.numTipoZona = numTipoZona;
    }

    public BigDecimal getPresion() {
        return presion;
    }

    public void setPresion(BigDecimal presion) {
        this.presion = presion;
    }

    public BigDecimal getContinuidad() {
        return continuidad;
    }

    public void setContinuidad(BigDecimal continuidad) {
        this.continuidad = continuidad;
    }

    public Date getFechaLectura() {
        return fechaLectura;
    }

    public void setFechaLectura(Date fechaLectura) {
        this.fechaLectura = fechaLectura;
    }

    public Date getHoraLectura() {
        return horaLectura;
    }

    public void setHoraLectura(Date horaLectura) {
        this.horaLectura = horaLectura;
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

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Integer getMes() {
        return mes;
    }

    public void setMes(Integer mes) {
        this.mes = mes;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrPresionContinuidad != null ? idCorrPresionContinuidad.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbPresionContinuidad)) {
            return false;
        }
        TbPresionContinuidad other = (TbPresionContinuidad) object;
        if ((this.idCorrPresionContinuidad == null && other.idCorrPresionContinuidad != null) || (this.idCorrPresionContinuidad != null && !this.idCorrPresionContinuidad.equals(other.idCorrPresionContinuidad))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbPresionContinuidad[ idCorrPresionContinuidad=" + idCorrPresionContinuidad + " ]";
    }
    
}
