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
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

/**
 *
 * @author pjatoche
 */
@Entity
@Table(name = "tb_reclamos_resoluciones")
@NamedQueries({
    @NamedQuery(name = "TbReclamosResoluciones.findAll", query = "SELECT t FROM TbReclamosResoluciones t"),
    @NamedQuery(name = "TbReclamosResoluciones.findByIdCorrReclamoResolucion", query = "SELECT t FROM TbReclamosResoluciones t WHERE t.idCorrReclamoResolucion = :idCorrReclamoResolucion"),
    @NamedQuery(name = "TbReclamosResoluciones.findByAnio", query = "SELECT t FROM TbReclamosResoluciones t WHERE t.anio = :anio"),
    @NamedQuery(name = "TbReclamosResoluciones.findByFechaProceso", query = "SELECT t FROM TbReclamosResoluciones t WHERE t.fechaProceso = :fechaProceso"),
    @NamedQuery(name = "TbReclamosResoluciones.findByVisto", query = "SELECT t FROM TbReclamosResoluciones t WHERE t.visto = :visto"),
    @NamedQuery(name = "TbReclamosResoluciones.findByConsideracion", query = "SELECT t FROM TbReclamosResoluciones t WHERE t.consideracion = :consiredacion"),
    @NamedQuery(name = "TbReclamosResoluciones.findByAnalisis", query = "SELECT t FROM TbReclamosResoluciones t WHERE t.analisis = :analisis"),
    @NamedQuery(name = "TbReclamosResoluciones.findByFlagNotificado", query = "SELECT t FROM TbReclamosResoluciones t WHERE t.flagNotificado = :flagNotificado"),
    @NamedQuery(name = "TbReclamosResoluciones.findByResolucion", query = "SELECT t FROM TbReclamosResoluciones t WHERE t.resolucion = :resolucion")})
public class TbReclamosResoluciones implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_reclamo_resolucion")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbReclamosResoluciones")
    @SequenceGenerator(name = "myGeneradorTbReclamosResoluciones", sequenceName = "tb_reclamos_resoluciones_tb_reclamo_resolucion_seq", allocationSize = 1)
    private Long idCorrReclamoResolucion;
    @Basic(optional = false)
    @Column(name = "anio")
    private int anio;
    @Basic(optional = false)
    @Column(name = "fecha_proceso")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaProceso;
    @Column(name = "visto")
    private String visto; 
    @Column(name = "consideracion")         
    private String consideracion;
    @Column(name = "analisis")
    private String analisis;
    @Column(name = "resolucion")    
    private String resolucion;
    @Column(name = "flag_notificado")    
    private Boolean flagNotificado;    
    @Column(name = "fecha_notificacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaNotificacion;
    @Column(name = "id_tipo_entrega_notificacion_t")    
    private String idTipoEntregaNotificacionT;
    @Column(name = "des_tipo_entrega_notificacion_t")    
    private String desTipoEntregaNotificacionT;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbReclamosResoluciones", fetch = FetchType.LAZY)
    private Collection<TbRecursoApelacion> tbRecursoApelacionCollection;
    @JoinColumn(name = "id_corr_negociacion", referencedColumnName = "id_corr_negociacion")
    @OneToOne(optional = false, fetch = FetchType.LAZY)
    private TbNegociacion tbNegociacion;    
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbReclamosResoluciones", fetch = FetchType.LAZY)
    private Collection<TbRecursoReconsideracion> tbRecursoReconsideracionCollection;
    @JoinColumn(name = "id_corr_reclamos_resoluciones_notificacion", referencedColumnName = "id_corr_reclamos_resoluciones_notificacion")
    @ManyToOne
    private TbReclamosResolucionesNotificacion tbReclamosResolucionesNotificacion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbReclamosResoluciones")
    private Collection<TbReclamosResolucionesNotificacion> tbReclamosResolucionesNotificacionCollection;    
    @JoinColumn(name = "id_corr_notificacion", referencedColumnName = "id_corr_notificacion")
    @ManyToOne(optional = true)
    private TbNotificacion tbNotificacion;
    /*
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbReclamosResoluciones", fetch = FetchType.LAZY)
    private Collection<TbNotificacion> tbNotificacionCollection;
    */

        public TbReclamosResoluciones() {
    }

    public TbReclamosResoluciones(Long idCorrReclamoResolucion) {
        this.idCorrReclamoResolucion = idCorrReclamoResolucion;
    }

    public TbReclamosResoluciones(Long idCorrReclamoResolucion, int anio, Date fechaProceso) {
        this.idCorrReclamoResolucion = idCorrReclamoResolucion;
        this.anio = anio;
        this.fechaProceso = fechaProceso;
    }

    public Long getIdCorrReclamoResolucion() {
        return idCorrReclamoResolucion;
    }

    public void setIdCorrReclamoResolucion(Long idCorrReclamoResolucion) {
        this.idCorrReclamoResolucion = idCorrReclamoResolucion;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public Date getFechaProceso() {
        return fechaProceso;
    }

    public void setFechaProceso(Date fechaProceso) {
        this.fechaProceso = fechaProceso;
    }

    public String getConsideracion() {
        return consideracion;
    }

    public void setConsideracion(String consideracion) {
        this.consideracion = consideracion;
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }

    public String getVisto() {
        return visto;
    }

    public void setVisto(String visto) {
        this.visto = visto;
    }

    public String getAnalisis() {
        return analisis;
    }

    public void setAnalisis(String analisis) {
        this.analisis = analisis;
    }

    public Boolean getFlagNotificado() {
        return flagNotificado;
    }

    public void setFlagNotificado(Boolean flagNotificado) {
        this.flagNotificado = flagNotificado;
    }

    public Date getFechaNotificacion() {
        return fechaNotificacion;
    }

    public void setFechaNotificacion(Date fechaNotificacion) {
        this.fechaNotificacion = fechaNotificacion;
    }

    public String getIdTipoEntregaNotificacionT() {
        return idTipoEntregaNotificacionT;
    }

    public void setIdTipoEntregaNotificacionT(String idTipoEntregaNotificacionT) {
        this.idTipoEntregaNotificacionT = idTipoEntregaNotificacionT;
    }

    public String getDesTipoEntregaNotificacionT() {
        return desTipoEntregaNotificacionT;
    }

    public void setDesTipoEntregaNotificacionT(String desTipoEntregaNotificacionT) {
        this.desTipoEntregaNotificacionT = desTipoEntregaNotificacionT;
    }
    
    public Collection<TbRecursoApelacion> getTbRecursoApelacionCollection() {
        return tbRecursoApelacionCollection;
    }

    public void setTbRecursoApelacionCollection(Collection<TbRecursoApelacion> tbRecursoApelacionCollection) {
        this.tbRecursoApelacionCollection = tbRecursoApelacionCollection;
    }

    public TbNegociacion getTbNegociacion() {
        return tbNegociacion;
    }

    public void setTbNegociacion(TbNegociacion tbNegociacion) {
        this.tbNegociacion = tbNegociacion;
    }

    public Collection<TbRecursoReconsideracion> getTbRecursoReconsideracionCollection() {
        return tbRecursoReconsideracionCollection;
    }

    public void setTbRecursoReconsideracionCollection(Collection<TbRecursoReconsideracion> tbRecursoReconsideracionCollection) {
        this.tbRecursoReconsideracionCollection = tbRecursoReconsideracionCollection;
    }

    public TbReclamosResolucionesNotificacion getTbReclamosResolucionesNotificacion() {
        return tbReclamosResolucionesNotificacion;
    }

    public void setTbReclamosResolucionesNotificacion(TbReclamosResolucionesNotificacion tbReclamosResolucionesNotificacion) {
        this.tbReclamosResolucionesNotificacion = tbReclamosResolucionesNotificacion;
    }

    public Collection<TbReclamosResolucionesNotificacion> getTbReclamosResolucionesNotificacionCollection() {
        return tbReclamosResolucionesNotificacionCollection;
    }

    public void setTbReclamosResolucionesNotificacionCollection(Collection<TbReclamosResolucionesNotificacion> tbReclamosResolucionesNotificacionCollection) {
        this.tbReclamosResolucionesNotificacionCollection = tbReclamosResolucionesNotificacionCollection;
    }
    
    public TbNotificacion getTbNotificacion() {
        return tbNotificacion;
    }

    public void setTbNotificacion(TbNotificacion tbNotificacion) {
        this.tbNotificacion = tbNotificacion;
    }
    /*
    public Collection<TbNotificacion> getTbNotificacionCollection() {
        return tbNotificacionCollection;
    }

    public void setTbNotificacionCollection(Collection<TbNotificacion> tbNotificacionCollection) {
        this.tbNotificacionCollection = tbNotificacionCollection;
    }
    */
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrReclamoResolucion != null ? idCorrReclamoResolucion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReclamosResoluciones)) {
            return false;
        }
        TbReclamosResoluciones other = (TbReclamosResoluciones) object;
        if ((this.idCorrReclamoResolucion == null && other.idCorrReclamoResolucion != null) || (this.idCorrReclamoResolucion != null && !this.idCorrReclamoResolucion.equals(other.idCorrReclamoResolucion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbReclamosResoluciones{" + "idCorrReclamoResolucion=" + idCorrReclamoResolucion + "}";
    }
}
