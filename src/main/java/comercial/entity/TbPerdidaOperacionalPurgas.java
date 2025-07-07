/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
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
 * @author EPS GRAU
 */
@Entity
@Table(name = "gis.tb_perdida_operacional_purgas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbPerdidaOperacionalPurgas.findAll", query = "SELECT t FROM TbPerdidaOperacionalPurgas t")
    , @NamedQuery(name = "TbPerdidaOperacionalPurgas.findByIdCorrPerOpePurga", query = "SELECT t FROM TbPerdidaOperacionalPurgas t WHERE t.idCorrPerOpePurga = :idCorrPerOpePurga")
    , @NamedQuery(name = "TbPerdidaOperacionalPurgas.findByIdProvincia", query = "SELECT t FROM TbPerdidaOperacionalPurgas t WHERE t.idProvincia = :idProvincia")
    , @NamedQuery(name = "TbPerdidaOperacionalPurgas.findByIdDistrito", query = "SELECT t FROM TbPerdidaOperacionalPurgas t WHERE t.idDistrito = :idDistrito")
    , @NamedQuery(name = "TbPerdidaOperacionalPurgas.findByPeriodo", query = "SELECT t FROM TbPerdidaOperacionalPurgas t WHERE t.periodo = :periodo")
    , @NamedQuery(name = "TbPerdidaOperacionalPurgas.findByFecha", query = "SELECT t FROM TbPerdidaOperacionalPurgas t WHERE t.fecha = :fecha")
    , @NamedQuery(name = "TbPerdidaOperacionalPurgas.findByDireccion", query = "SELECT t FROM TbPerdidaOperacionalPurgas t WHERE t.direccion = :direccion")
    , @NamedQuery(name = "TbPerdidaOperacionalPurgas.findByTipoTrabajoT", query = "SELECT t FROM TbPerdidaOperacionalPurgas t WHERE t.tipoTrabajoT = :tipoTrabajoT")
    , @NamedQuery(name = "TbPerdidaOperacionalPurgas.findByLatitud", query = "SELECT t FROM TbPerdidaOperacionalPurgas t WHERE t.latitud = :latitud")
    , @NamedQuery(name = "TbPerdidaOperacionalPurgas.findByLongitud", query = "SELECT t FROM TbPerdidaOperacionalPurgas t WHERE t.longitud = :longitud")
    , @NamedQuery(name = "TbPerdidaOperacionalPurgas.findByDiametroOrificio", query = "SELECT t FROM TbPerdidaOperacionalPurgas t WHERE t.diametroOrificio = :diametroOrificio")
    , @NamedQuery(name = "TbPerdidaOperacionalPurgas.findByPresion", query = "SELECT t FROM TbPerdidaOperacionalPurgas t WHERE t.presion = :presion")
    , @NamedQuery(name = "TbPerdidaOperacionalPurgas.findByHoraInicio", query = "SELECT t FROM TbPerdidaOperacionalPurgas t WHERE t.horaInicio = :horaInicio")
    , @NamedQuery(name = "TbPerdidaOperacionalPurgas.findByHoraFin", query = "SELECT t FROM TbPerdidaOperacionalPurgas t WHERE t.horaFin = :horaFin")
    , @NamedQuery(name = "TbPerdidaOperacionalPurgas.findByTiempoPurga", query = "SELECT t FROM TbPerdidaOperacionalPurgas t WHERE t.tiempoPurga = :tiempoPurga")
    , @NamedQuery(name = "TbPerdidaOperacionalPurgas.findByCaudal", query = "SELECT t FROM TbPerdidaOperacionalPurgas t WHERE t.caudal = :caudal")
    , @NamedQuery(name = "TbPerdidaOperacionalPurgas.findByVolumen", query = "SELECT t FROM TbPerdidaOperacionalPurgas t WHERE t.volumen = :volumen")})
public class TbPerdidaOperacionalPurgas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_per_ope_purga")
    private Long idCorrPerOpePurga;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Basic(optional = false)
    @Column(name = "periodo")
    private long periodo;
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Column(name = "direccion")
    private String direccion;
    @Column(name = "tipo_trabajo_t")
    private Integer tipoTrabajoT;
    @Column(name = "latitud")
    private BigDecimal latitud;
    @Column(name = "longitud")
    private BigDecimal longitud;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "diametro_orificio")
    private Double diametroOrificio;
    @Column(name = "presion")
    private Double presion;
    @Column(name = "hora_inicio")
    @Temporal(TemporalType.TIME)
    private Date horaInicio;
    @Column(name = "hora_fin")
    @Temporal(TemporalType.TIME)
    private Date horaFin;
    @Column(name = "tiempo_purga")
    private Double tiempoPurga;
    @Column(name = "caudal")
    private Double caudal;
    @Column(name = "volumen")
    private Double volumen;
    @Column (name="observacion")
    private String observacion;
    @Column (name="id_usuario_registro")
    private String usuarioRegistro;
    @Temporal(TemporalType.TIMESTAMP)
    @Column (name="fecha_registro")
    private Date fechaRegistro;
    
    public TbPerdidaOperacionalPurgas() {
    }

    public TbPerdidaOperacionalPurgas(Long idCorrPerOpePurga) {
        this.idCorrPerOpePurga = idCorrPerOpePurga;
    }

    public Long getIdCorrPerOpePurga() {
        return idCorrPerOpePurga;
    }

    public void setIdCorrPerOpePurga(Long idCorrPerOpePurga) {
        this.idCorrPerOpePurga = idCorrPerOpePurga;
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

   

    public long getPeriodo() {
        return periodo;
    }

    public void setPeriodo(long periodo) {
        this.periodo = periodo;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Integer getTipoTrabajoT() {
        return tipoTrabajoT;
    }

    public void setTipoTrabajoT(Integer tipoTrabajoT) {
        this.tipoTrabajoT = tipoTrabajoT;
    }

    public BigDecimal getLatitud() {
        return latitud;
    }

    public void setLatitud(BigDecimal latitud) {
        this.latitud = latitud;
    }

    public BigDecimal getLongitud() {
        return longitud;
    }

    public void setLongitud(BigDecimal longitud) {
        this.longitud = longitud;
    }
    
    public Double getDiametroOrificio() {
        return diametroOrificio;
    }

    public void setDiametroOrificio(Double diametroOrificio) {
        this.diametroOrificio = diametroOrificio;
    }

    public Double getPresion() {
        return presion;
    }

    public void setPresion(Double presion) {
        this.presion = presion;
    }

    public Date getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(Date horaInicio) {
        this.horaInicio = horaInicio;
    }

    public Date getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(Date horaFin) {
        this.horaFin = horaFin;
    }

    public Double getTiempoPurga() {
        return tiempoPurga;
    }

    public void setTiempoPurga(Double tiempoPurga) {
        this.tiempoPurga = tiempoPurga;
    }

    public Double getCaudal() {
        return caudal;
    }

    public void setCaudal(Double caudal) {
        this.caudal = caudal;
    }

    public Double getVolumen() {
        return volumen;
    }

    public void setVolumen(Double volumen) {
        this.volumen = volumen;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getUsuarioRegistro() {
        return usuarioRegistro;
    }

    public void setUsuarioRegistro(String usuarioRegistro) {
        this.usuarioRegistro = usuarioRegistro;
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
        hash += (idCorrPerOpePurga != null ? idCorrPerOpePurga.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbPerdidaOperacionalPurgas)) {
            return false;
        }
        TbPerdidaOperacionalPurgas other = (TbPerdidaOperacionalPurgas) object;
        if ((this.idCorrPerOpePurga == null && other.idCorrPerOpePurga != null) || (this.idCorrPerOpePurga != null && !this.idCorrPerOpePurga.equals(other.idCorrPerOpePurga))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "pruebas.TbPerdidaOperacionalPurgas[ idCorrPerOpePurga=" + idCorrPerOpePurga + " ]";
    }
    
}
