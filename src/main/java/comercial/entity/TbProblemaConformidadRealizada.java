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
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author test
 */
@Entity
@Table(name = "tb_problema_conformidad_realizada")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProblemaConformidadRealizada.findAll", query = "SELECT t FROM TbProblemaConformidadRealizada t"),
    @NamedQuery(name = "TbProblemaConformidadRealizada.findByIdCorrTbProblemas", query = "SELECT t FROM TbProblemaConformidadRealizada t WHERE t.numProblemaConformidadRealizada = :numProblemaConformidadRealizada"),
    @NamedQuery(name = "TbProblemaConformidadRealizada.findByNombres", query = "SELECT t FROM TbProblemaConformidadRealizada t WHERE t.nombres = :nombres"),
    @NamedQuery(name = "TbProblemaConformidadRealizada.findByDni", query = "SELECT t FROM TbProblemaConformidadRealizada t WHERE t.dni = :dni"),
    @NamedQuery(name = "TbProblemaConformidadRealizada.findByFechaRegistro", query = "SELECT t FROM TbProblemaConformidadRealizada t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbProblemaConformidadRealizada.findByIdUsuarioRegistro", query = "SELECT t FROM TbProblemaConformidadRealizada t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbProblemaConformidadRealizada.findByNombresUsuarioRegistro", query = "SELECT t FROM TbProblemaConformidadRealizada t WHERE t.nombresUsuarioRegistro = :nombresUsuarioRegistro"),
    @NamedQuery(name = "TbProblemaConformidadRealizada.findByObservacion", query = "SELECT t FROM TbProblemaConformidadRealizada t WHERE t.observacion = :observacion"),
    @NamedQuery(name = "TbProblemaConformidadRealizada.findByTokenConformidad", query = "SELECT t FROM TbProblemaConformidadRealizada t WHERE t.tokenConformidad = :tokenConformidad"),
    @NamedQuery(name = "TbProblemaConformidadRealizada.findByTokenInconformidad", query = "SELECT t FROM TbProblemaConformidadRealizada t WHERE t.tokenInconformidad = :tokenInconformidad")
})
public class TbProblemaConformidadRealizada implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id    
    @Basic(optional = false)
    @Column(name = "num_problema_conformidad_realizada", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbProblemaConformidadRealizada")
    @SequenceGenerator(name = "myGeneradorTbProblemaConformidadRealizada", sequenceName = "se_problema_conformidad_realizada", allocationSize = 1)        
    private Long numProblemaConformidadRealizada;    
    @Basic(optional = false)
    @Column(name = "nombres")
    private String nombres;
    @Basic(optional = false)
    @Column(name = "dni")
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
    
    @Column(name = "token_conformidad")
    private String tokenConformidad;    
    
    @Column(name = "fecha_registro_conformidad")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistroConformidad;
    @Column(name = "observacion_conformidad")
    private String observacionConformidad;    
    
    @Column(name = "token_inconformidad")
    private String tokenInconformidad;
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
    
    @JoinColumn(name = "id_corr_tb_problemas", referencedColumnName = "id_corr_tb_problemas")
    @ManyToOne(optional = false)
    private TbProblema tbProblema;
//    @JoinColumn(name = "id_corr_tb_problemas", referencedColumnName = "id_corr_tb_problemas", insertable = false, updatable = false)
//    @OneToOne(optional = false)
//    private TbProblemaConformidad tbProblemaConformidad;
    

    public TbProblemaConformidadRealizada() {
    }

    public TbProblemaConformidadRealizada(Long numProblemaConformidadRealizada) {
        this.numProblemaConformidadRealizada = numProblemaConformidadRealizada;
    }

    public TbProblemaConformidadRealizada(Long numProblemaConformidadRealizada, String nombres, String dni) {
        this.numProblemaConformidadRealizada = numProblemaConformidadRealizada;
        this.nombres = nombres;
        this.dni = dni;
    }

    public Long getNumProblemaConformidadRealizada() {
        return numProblemaConformidadRealizada;
    }

    public void setNumProblemaConformidadRealizada(Long numProblemaConformidadRealizada) {
        this.numProblemaConformidadRealizada = numProblemaConformidadRealizada;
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
    
    public String getTokenConformidad() {
        return tokenConformidad;
    }

    public void setTokenConformidad(String tokenConformidad) {
        this.tokenConformidad = tokenConformidad;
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

    public String getTokenInconformidad() {
        return tokenInconformidad;
    }

    public void setTokenInconformidad(String tokenInconformidad) {
        this.tokenInconformidad = tokenInconformidad;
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
               
    public TbProblema getTbProblema() {
        return tbProblema;
    }

    public void setTbProblema(TbProblema tbProblema) {
        this.tbProblema = tbProblema;
    }    
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numProblemaConformidadRealizada != null ? numProblemaConformidadRealizada.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProblemaConformidadRealizada)) {
            return false;
        }
        TbProblemaConformidadRealizada other = (TbProblemaConformidadRealizada) object;
        if ((this.numProblemaConformidadRealizada == null && other.numProblemaConformidadRealizada != null) || (this.numProblemaConformidadRealizada != null && !this.numProblemaConformidadRealizada.equals(other.numProblemaConformidadRealizada))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades2.TbProblemaConformidad[ numProblemaConformidadRealizada=" + numProblemaConformidadRealizada + " ]";
    }
    
}
