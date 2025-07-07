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
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author cesar
 */
@Entity
@Table(name = "tb_solicitud_aplicacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSolicitudAplicacion.findAll", query = "SELECT t FROM TbSolicitudAplicacion t"),
    @NamedQuery(name = "TbSolicitudAplicacion.findByIdCorrTbSolicitudAplicacion", query = "SELECT t FROM TbSolicitudAplicacion t WHERE t.idCorrTbSolicitudAplicacion = :idCorrTbSolicitudAplicacion"),
    @NamedQuery(name = "TbSolicitudAplicacion.findByFechaSolicitud", query = "SELECT t FROM TbSolicitudAplicacion t WHERE t.fechaSolicitud = :fechaSolicitud"),
    @NamedQuery(name = "TbSolicitudAplicacion.findByHoraSolicitud", query = "SELECT t FROM TbSolicitudAplicacion t WHERE t.horaSolicitud = :horaSolicitud"),
    @NamedQuery(name = "TbSolicitudAplicacion.findByContenido", query = "SELECT t FROM TbSolicitudAplicacion t WHERE t.contenido = :contenido"),
    @NamedQuery(name = "TbSolicitudAplicacion.findByPromedioFlagEstablecer", query = "SELECT t FROM TbSolicitudAplicacion t WHERE t.promedioFlagEstablecer = :promedioFlagEstablecer"),
    @NamedQuery(name = "TbSolicitudAplicacion.findByPromedioCantidad", query = "SELECT t FROM TbSolicitudAplicacion t WHERE t.promedioCantidad = :promedioCantidad"),
    @NamedQuery(name = "TbSolicitudAplicacion.findByPromedioDuracion", query = "SELECT t FROM TbSolicitudAplicacion t WHERE t.promedioDuracion = :promedioDuracion")})
public class TbSolicitudAplicacion implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbSolicitudAplicacion")
    @SequenceGenerator(name = "myGeneradorTbSolicitudAplicacion", sequenceName = "se_corr_solicitud_aplicacion", allocationSize = 1)
    @Basic(optional = false)
    @Column(name = "id_corr_tb_solicitud_aplicacion")
    private Long idCorrTbSolicitudAplicacion;
    @Basic(optional = false)
    @Column(name = "fecha_solicitud")
    @Temporal(TemporalType.DATE)
    private Date fechaSolicitud;
    @Basic(optional = false)
    @Column(name = "hora_solicitud")
    @Temporal(TemporalType.TIME)
    private Date horaSolicitud;
    @Basic(optional = false)
    @Column(name = "contenido")
    private String contenido;
    @Basic(optional = false)
    @Column(name = "promedio_flag_establecer")
    private boolean promedioFlagEstablecer;
    @Basic(optional = false)
    @Column(name = "promedio_cantidad")
    private int promedioCantidad;
    @Basic(optional = false)
    @Column(name = "promedio_duracion")
    private int promedioDuracion;
    @Column(name = "id_usuario")
    private String idUsuario;    
    @Column(name = "nombre_usuario")
    private String nombreUsuario;
    @Column(name = "fecha_hora_inicio_atencion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraInicioAtencion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSolicitudAplicacion")
    private Collection<TbSolicitudAplicacionMesesRefacturar> tbSolicitudAplicacionMesesRefacturarCollection;
    @JoinColumn(name = "id_corr_recurso_apelacion", referencedColumnName = "id_corr_recurso_apelacion")
    @ManyToOne(optional = false)
    private TbRecursoApelacion tbRecursoApelacion;

    public TbSolicitudAplicacion() {
    }

    public TbSolicitudAplicacion(Long idCorrTbSolicitudAplicacion) {
        this.idCorrTbSolicitudAplicacion = idCorrTbSolicitudAplicacion;
    }

    public TbSolicitudAplicacion(Long idCorrTbSolicitudAplicacion, Date fechaSolicitud, Date horaSolicitud, String contenido, boolean promedioFlagEstablecer, int promedioCantidad, int promedioDuracion) {
        this.idCorrTbSolicitudAplicacion = idCorrTbSolicitudAplicacion;
        this.fechaSolicitud = fechaSolicitud;
        this.horaSolicitud = horaSolicitud;
        this.contenido = contenido;
        this.promedioFlagEstablecer = promedioFlagEstablecer;
        this.promedioCantidad = promedioCantidad;
        this.promedioDuracion = promedioDuracion;
    }

    public Long getIdCorrTbSolicitudAplicacion() {
        return idCorrTbSolicitudAplicacion;
    }

    public void setIdCorrTbSolicitudAplicacion(Long idCorrTbSolicitudAplicacion) {
        this.idCorrTbSolicitudAplicacion = idCorrTbSolicitudAplicacion;
    }

    public Date getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(Date fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public Date getHoraSolicitud() {
        return horaSolicitud;
    }

    public void setHoraSolicitud(Date horaSolicitud) {
        this.horaSolicitud = horaSolicitud;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public boolean getPromedioFlagEstablecer() {
        return promedioFlagEstablecer;
    }

    public void setPromedioFlagEstablecer(boolean promedioFlagEstablecer) {
        this.promedioFlagEstablecer = promedioFlagEstablecer;
    }

    public int getPromedioCantidad() {
        return promedioCantidad;
    }

    public void setPromedioCantidad(int promedioCantidad) {
        this.promedioCantidad = promedioCantidad;
    }

    public int getPromedioDuracion() {
        return promedioDuracion;
    }

    public void setPromedioDuracion(int promedioDuracion) {
        this.promedioDuracion = promedioDuracion;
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

    public Date getFechaHoraInicioAtencion() {
        return fechaHoraInicioAtencion;
    }

    public void setFechaHoraInicioAtencion(Date fechaHoraInicioAtencion) {
        this.fechaHoraInicioAtencion = fechaHoraInicioAtencion;
    }
    
    @XmlTransient
    public Collection<TbSolicitudAplicacionMesesRefacturar> getTbSolicitudAplicacionMesesRefacturarCollection() {
        return tbSolicitudAplicacionMesesRefacturarCollection;
    }

    public void setTbSolicitudAplicacionMesesRefacturarCollection(Collection<TbSolicitudAplicacionMesesRefacturar> tbSolicitudAplicacionMesesRefacturarCollection) {
        this.tbSolicitudAplicacionMesesRefacturarCollection = tbSolicitudAplicacionMesesRefacturarCollection;
    }

    public TbRecursoApelacion getTbRecursoApelacion() {
        return tbRecursoApelacion;
    }

    public void setTbRecursoApelacion(TbRecursoApelacion tbRecursoApelacion) {
        this.tbRecursoApelacion = tbRecursoApelacion;
    }

    

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTbSolicitudAplicacion != null ? idCorrTbSolicitudAplicacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSolicitudAplicacion)) {
            return false;
        }
        TbSolicitudAplicacion other = (TbSolicitudAplicacion) object;
        if ((this.idCorrTbSolicitudAplicacion == null && other.idCorrTbSolicitudAplicacion != null) || (this.idCorrTbSolicitudAplicacion != null && !this.idCorrTbSolicitudAplicacion.equals(other.idCorrTbSolicitudAplicacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbSolicitudAplicacion{" + "idCorrTbSolicitudAplicacion=" + idCorrTbSolicitudAplicacion + ", fechaSolicitud=" + fechaSolicitud + ", horaSolicitud=" + horaSolicitud + ", contenido=" + contenido + ", promedioFlagEstablecer=" + promedioFlagEstablecer + ", promedioCantidad=" + promedioCantidad + ", promedioDuracion=" + promedioDuracion + ", idUsuario=" + idUsuario + ", nombreUsuario=" + nombreUsuario + '}';
    }
    
}
