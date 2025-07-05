/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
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
 * @author test
 */
@Entity
@Table(name = "tb_problema_conformidad")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProblemaConformidad.findAll", query = "SELECT t FROM TbProblemaConformidad t"),
    @NamedQuery(name = "TbProblemaConformidad.findByIdCorrTbProblemas", query = "SELECT t FROM TbProblemaConformidad t WHERE t.idCorrTbProblemas = :idCorrTbProblemas"),
    @NamedQuery(name = "TbProblemaConformidad.findByNombres", query = "SELECT t FROM TbProblemaConformidad t WHERE t.nombres = :nombres"),
    @NamedQuery(name = "TbProblemaConformidad.findByDni", query = "SELECT t FROM TbProblemaConformidad t WHERE t.dni = :dni"),
    @NamedQuery(name = "TbProblemaConformidad.findByFechaRegistro", query = "SELECT t FROM TbProblemaConformidad t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbProblemaConformidad.findByIdUsuarioRegistro", query = "SELECT t FROM TbProblemaConformidad t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbProblemaConformidad.findByNombresUsuarioRegistro", query = "SELECT t FROM TbProblemaConformidad t WHERE t.nombresUsuarioRegistro = :nombresUsuarioRegistro"),
    @NamedQuery(name = "TbProblemaConformidad.findByObservacion", query = "SELECT t FROM TbProblemaConformidad t WHERE t.observacion = :observacion"),    
})
public class TbProblemaConformidad implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id    
    @Basic(optional = false)
    @Column(name = "id_corr_tb_problemas", nullable = false)
    private Long idCorrTbProblemas;
    @Basic(optional = false)
    @Column(name = "nombres", nullable = false, length = 110)
    private String nombres;
    @Basic(optional = false)
    @Column(name = "dni", nullable = false, length = 8)
    private String dni;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "fecha_solucionado")
    @Temporal(TemporalType.DATE)
    private Date fechaSolucionado;
    @Column(name = "hora_solucionado")
    @Temporal(TemporalType.TIME)    
    private Date horaSolucinado;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "nombres_usuario_registro")
    private String nombresUsuarioRegistro;
    @Column(name = "observacion")
    private String observacion;
    @Column(name = "num_problema_conformidad_realizada")
    private Long numProblemaConformidadRealizada;
    @Column(name = "fecha_registro_conformidad")    
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistroConformidad;
    @Column(name = "observacion_conformidad")
    private String observacionConformidad;
    @Column(name = "fecha_registro_inconformidad")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistroInconformidad;
    @Column(name = "observacion_inconformidad")
    private String observacionInconformidad;
    @Column(name = "num_orden_servicio")
    private String numOrdenServicio;
    @Column(name = "causa_incumplimento_plazo")
    private String causaIncumplimentoPlazo;
    @Column(name = "justificacion_incumplimento_plazo")
    private String justificacionIncumplimentoPlazo;
    
    @Column(name = "placa_hidrojet")
    private String placaHidrojet;
    @Column(name = "metraje")
    private Double metraje;
    @Column(name = "tipo_conducto_alcantarillado_t")
    private Integer tipoConductoAlcantarilladoT;
    @Column(name = "id_codesa_diametro_t")
    private Integer idCoDesaDiametro;
    @Column(name = "num_buzon")
    private Integer numBuzon;
    @Column(name = "material_red")
    private String materialRed;
    
    @JoinColumn(name = "id_corr_tb_problemas", referencedColumnName = "id_corr_tb_problemas")
    @OneToOne(optional = false)
    private TbProblema tbProblema;
//    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbProblemaConformidad")
//    private Collection<TbProblemaConformidadRealizada> tbProblemaConformidadRealizadaCollection;

    public TbProblemaConformidad() {
    }

    public TbProblemaConformidad(Long idCorrTbProblemas) {
        this.idCorrTbProblemas = idCorrTbProblemas;
    }

    public TbProblemaConformidad(Long idCorrTbProblemas, String nombres, String dni) {
        this.idCorrTbProblemas = idCorrTbProblemas;
        this.nombres = nombres;
        this.dni = dni;
    }

    public Long getIdCorrTbProblemas() {
        return idCorrTbProblemas;
    }

    public void setIdCorrTbProblemas(Long idCorrTbProblemas) {
        this.idCorrTbProblemas = idCorrTbProblemas;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Date getFechaSolucionado() {
        return fechaSolucionado;
    }

    public void setFechaSolucionado(Date fechaSolucionado) {
        this.fechaSolucionado = fechaSolucionado;
    }

    public Date getHoraSolucinado() {
        return horaSolucinado;
    }

    public void setHoraSolucinado(Date horaSolucinado) {
        this.horaSolucinado = horaSolucinado;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public String getNombresUsuarioRegistro() {
        return nombresUsuarioRegistro;
    }

    public void setNombresUsuarioRegistro(String nombresUsuarioRegistro) {
        this.nombresUsuarioRegistro = nombresUsuarioRegistro;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
//    
//    public String getTokenConformidad() {
//        return tokenConformidad;
//    }
//
//    public void setTokenConformidad(String tokenConformidad) {
//        this.tokenConformidad = tokenConformidad;
//    }
    public Long getNumProblemaConformidadRealizada() {
        return numProblemaConformidadRealizada;
    }

    public void setNumProblemaConformidadRealizada(Long numProblemaConformidadRealizada) {
        this.numProblemaConformidadRealizada = numProblemaConformidadRealizada;
    }
    
    public Date getFechaRegistroConformidad() {
        return fechaRegistroConformidad;
    }

    public void setFechaRegistroConformidad(Date fechaRegistroConformidad) {
        this.fechaRegistroConformidad = fechaRegistroConformidad;
    }

    public String getObservacionConformidad() {
        return observacionConformidad;
    }

    public void setObservacionConformidad(String observacionConformidad) {
        this.observacionConformidad = observacionConformidad;
    }
    
    public Date getFechaRegistroInconformidad() {
        return fechaRegistroInconformidad;
    }

    public void setFechaRegistroInconformidad(Date fechaRegistroInconformidad) {
        this.fechaRegistroInconformidad = fechaRegistroInconformidad;
    }   

    public String getObservacionInconformidad() {
        return observacionInconformidad;
    }

    public void setObservacionInconformidad(String observacionInconformidad) {
        this.observacionInconformidad = observacionInconformidad;
    }

    public String getNumOrdenServicio() {
        return numOrdenServicio;
    }

    public void setNumOrdenServicio(String numOrdenServicio) {
        this.numOrdenServicio = numOrdenServicio;
    }

    public String getCausaIncumplimentoPlazo() {
        return causaIncumplimentoPlazo;
    }

    public void setCausaIncumplimentoPlazo(String causaIncumplimentoPlazo) {
        this.causaIncumplimentoPlazo = causaIncumplimentoPlazo;
    }

    public String getJustificacionIncumplimentoPlazo() {
        return justificacionIncumplimentoPlazo;
    }

    public void setJustificacionIncumplimentoPlazo(String justificacionIncumplimentoPlazo) {
        this.justificacionIncumplimentoPlazo = justificacionIncumplimentoPlazo;
    }

    public String getPlacaHidrojet() {
        return placaHidrojet;
    }

    public void setPlacaHidrojet(String placaHidrojet) {
        this.placaHidrojet = placaHidrojet;
    }

    public Double getMetraje() {
        return metraje;
    }

    public void setMetraje(Double metraje) {
        this.metraje = metraje;
    }

    public Integer getTipoConductoAlcantarilladoT() {
        return tipoConductoAlcantarilladoT;
    }

    public void setTipoConductoAlcantarilladoT(Integer tipoConductoAlcantarilladoT) {
        this.tipoConductoAlcantarilladoT = tipoConductoAlcantarilladoT;
    }

    public Integer getIdCoDesaDiametro() {
        return idCoDesaDiametro;
    }

    public void setIdCoDesaDiametro(Integer idCoDesaDiametro) {
        this.idCoDesaDiametro = idCoDesaDiametro;
    }

    public Integer getNumBuzon() {
        return numBuzon;
    }

    public void setNumBuzon(Integer numBuzon) {
        this.numBuzon = numBuzon;
    }

    public String getMaterialRed() {
        return materialRed;
    }

    public void setMaterialRed(String materialRed) {
        this.materialRed = materialRed;
    }
        
    public TbProblema getTbProblema() {
        return tbProblema;
    }

    public void setTbProblema(TbProblema tbProblema) {
        this.tbProblema = tbProblema;
    }
    /*
    public Collection<TbProblemaConformidadRealizada> getTbProblemaConformidadRealizadaCollection() {
        return tbProblemaConformidadRealizadaCollection;
    }

    public void setTbProblemaConformidadRealizadaCollection(Collection<TbProblemaConformidadRealizada> tbProblemaConformidadRealizadaCollection) {
        this.tbProblemaConformidadRealizadaCollection = tbProblemaConformidadRealizadaCollection;
    }
    */
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTbProblemas != null ? idCorrTbProblemas.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProblemaConformidad)) {
            return false;
        }
        TbProblemaConformidad other = (TbProblemaConformidad) object;
        if ((this.idCorrTbProblemas == null && other.idCorrTbProblemas != null) || (this.idCorrTbProblemas != null && !this.idCorrTbProblemas.equals(other.idCorrTbProblemas))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades2.TbProblemaConformidad[ idCorrTbProblemas=" + idCorrTbProblemas + " ]";
    }
    
}
