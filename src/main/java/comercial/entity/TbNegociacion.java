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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_negociacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbNegociacion.findAll", query = "SELECT t FROM TbNegociacion t"),
    @NamedQuery(name = "TbNegociacion.findByIdCorrNegociacion", query = "SELECT t FROM TbNegociacion t WHERE t.idCorrNegociacion = :idCorrNegociacion"),
    @NamedQuery(name = "TbNegociacion.findByFechaNegociacion", query = "SELECT t FROM TbNegociacion t WHERE t.fechaNegociacion = :fechaNegociacion"),
    @NamedQuery(name = "TbNegociacion.findByHoraInicioNegociacion", query = "SELECT t FROM TbNegociacion t WHERE t.horaInicioNegociacion = :horaInicioNegociacion"),
    @NamedQuery(name = "TbNegociacion.findByHoraFinNegociacion", query = "SELECT t FROM TbNegociacion t WHERE t.horaFinNegociacion = :horaFinNegociacion"),
    @NamedQuery(name = "TbNegociacion.findByNumInscripcion", query = "SELECT t FROM TbNegociacion t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbNegociacion.findByNombresNegociador", query = "SELECT t FROM TbNegociacion t WHERE t.nombresNegociador = :nombresNegociador"),
    @NamedQuery(name = "TbNegociacion.findByFlagClientePresente", query = "SELECT t FROM TbNegociacion t WHERE t.flagClientePresente = :flagClientePresente"),
    @NamedQuery(name = "TbNegociacion.findByFlagClienteDesacuerdo", query = "SELECT t FROM TbNegociacion t WHERE t.flagClienteDesacuerdo = :flagClienteDesacuerdo"),
    @NamedQuery(name = "TbNegociacion.findByFlagNegociacionAFavorEps", query = "SELECT t FROM TbNegociacion t WHERE t.flagNegociacionAFavorEps = :flagNegociacionAFavorEps"),
    @NamedQuery(name = "TbNegociacion.findByPropuestaEps", query = "SELECT t FROM TbNegociacion t WHERE t.propuestaEps = :propuestaEps"),
    @NamedQuery(name = "TbNegociacion.findByPropuestaReclamante", query = "SELECT t FROM TbNegociacion t WHERE t.propuestaReclamante = :propuestaReclamante"),
    @NamedQuery(name = "TbNegociacion.findByPuntosAcuerdo", query = "SELECT t FROM TbNegociacion t WHERE t.puntosAcuerdo = :puntosAcuerdo"),
    @NamedQuery(name = "TbNegociacion.findByPuntosDesacuerdo", query = "SELECT t FROM TbNegociacion t WHERE t.puntosDesacuerdo = :puntosDesacuerdo"),
    @NamedQuery(name = "TbNegociacion.findByFlagSubsisteReclamo", query = "SELECT t FROM TbNegociacion t WHERE t.flagSubsisteReclamo = :flagSubsisteReclamo"),
    @NamedQuery(name = "TbNegociacion.findByObservaciones", query = "SELECT t FROM TbNegociacion t WHERE t.observaciones = :observaciones"),
    @NamedQuery(name = "TbNegociacion.findByFlagFundado", query = "SELECT t FROM TbNegociacion t WHERE t.flagFundado = :flagFundado"),
    @NamedQuery(name = "TbNegociacion.findByIdRecursoReconsideracion", query = "SELECT t FROM TbNegociacion t WHERE t.tbRecursoReconsideracion.idCorrRecursoReconsideracion = :idCorrRecursoReconsideracion"),
    @NamedQuery(name = "TbNegociacion.findByFlagImprocedente", query="SELECT t FROM TbNegociacion t WHERE t.flagImprocedente =:flagImprocedente"),
    @NamedQuery(name = "TbNegociacion.findByFlagTieneResolucion", query="SELECT t FROM TbNegociacion t WHERE t.flagTieneResolucion =:flagTieneResolucion"),
    @NamedQuery(name = "TbNegociacion.findByFlagLiberarRecibos", query="SELECT t FROM TbNegociacion t WHERE t.flagLiberarRecibos =:flagLiberarRecibos"),
    @NamedQuery(name = "TbNegociacion.findByFlagClienteImpugna", query="SELECT t FROM TbNegociacion t WHERE t.flagClienteImpugna =:flagClienteImpugna")
})
public class TbNegociacion implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_negociacion")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbNegociacion")
    @SequenceGenerator(name="myGeneradorTbNegociacion", sequenceName="tb_negociacion_id_corr_negociacion_seq",allocationSize=1)
    private Long idCorrNegociacion;
    @Basic(optional = false)
    @Column(name = "fecha_negociacion")
    @Temporal(TemporalType.DATE)
    private Date fechaNegociacion;
    @Basic(optional = false)
    @Column(name = "hora_inicio_negociacion")
    @Temporal(TemporalType.TIME)
    private Date horaInicioNegociacion;
    @Basic(optional = false)
    @Column(name = "hora_fin_negociacion")
    @Temporal(TemporalType.TIME)
    private Date horaFinNegociacion;
    @Basic(optional = true)
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Basic(optional = false)
    @Column(name = "nombres_negociador")
    private String nombresNegociador;
    @Basic(optional = false)
    @Column(name = "flag_cliente_presente")
    private boolean flagClientePresente;
    @Basic(optional = false)
    @Column(name = "flag_cliente_desacuerdo")
    private boolean flagClienteDesacuerdo;//Desacuerdo total del cliente
    @Basic(optional = false)
    @Column(name = "flag_negociacion_a_favor_eps")
    private boolean flagNegociacionAFavorEps;
    @Basic(optional = false)
    @Column(name = "propuesta_eps")
    private String propuestaEps;
    @Basic(optional = false)
    @Column(name = "propuesta_reclamante")
    private String propuestaReclamante;
    //@Basic(optional = false)
    @Column(name = "puntos_acuerdo")
    private String puntosAcuerdo;
    //@Basic(optional = false)
    @Column(name = "puntos_desacuerdo")
    private String puntosDesacuerdo;
    @Basic(optional = false)
    @Column(name = "flag_subsiste_reclamo")
    private boolean flagSubsisteReclamo;
    @Basic(optional = false)
    @Column(name = "observaciones")
    private String observaciones;
    @Basic(optional = false)
    @Column(name = "flag_fundado")
    private boolean flagFundado;
    @Basic(optional=false)
    @Column(name="flag_improcedente")
    private boolean flagImprocedente;
    @Basic(optional = false)
    @Column(name = "flag_cliente_desacuerdo_parcial")
    private boolean flagClienteDesacuerdoParcial;
    @Column (name = "flag_tiene_resolucion")
    private Boolean flagTieneResolucion;
    @Column (name = "flag_liberar_recibos")
    private Boolean flagLiberarRecibos;
    @Column (name = "flag_cliente_impugna")
    private Boolean flagClienteImpugna;
    @OneToMany(mappedBy = "tbNegociacion", fetch = FetchType.LAZY)
    private Collection<TbRecursoReconsideracionMesesRefacturar> tbRecursoReconsideracionMesesRefacturarCollection;
    @OneToOne(optional=true, fetch = FetchType.LAZY, mappedBy = "tbNegociacion")
    private TbReclamosResoluciones tbReclamosResoluciones;
    @OneToMany(mappedBy = "tbNegociacion", fetch = FetchType.LAZY)
    private Collection<TbReclamoMesesRefacturar> tbReclamoMesesRefacturarCollection;
    @JoinColumn(name = "id_corr_recurso_reconsideracion", referencedColumnName = "id_corr_recurso_reconsideracion")
    @ManyToOne(fetch = FetchType.LAZY)
    private TbRecursoReconsideracion tbRecursoReconsideracion;
    @JoinColumn(name = "id_corr_reclamo", referencedColumnName = "id_corr_reclamo")
    @OneToOne
    private TbReclamo tbReclamo;
    @JoinColumn(name = "dni_negociador", referencedColumnName = "dni_negociador")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbNegociador tbNegociador;
    @OneToMany(mappedBy = "tbNegociacion", fetch = FetchType.LAZY)
    private Collection<TbNota> tbNotaCollection;
    @JoinColumn(name = "id_corr_negociacion_edicion_autorizada", referencedColumnName = "id_corr_negociacion_edicion_autorizada")
    @ManyToOne
    private TbNegociacionEdicionAutorizada tbNegociacionEdicionAutorizada;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbNegociacion")
    private Collection<TbNegociacionEdicionAutorizada> tbNegociacionEdicionAutorizadaCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbNegociacion")
    private Collection<TbReclamosResolucionesNotificacion> tbReclamosResolucionesNotificacionCollection;
    
    public TbNegociacion() {
    }

    public TbNegociacion(Long idCorrNegociacion) {
        this.idCorrNegociacion = idCorrNegociacion;
    }

    public TbNegociacion(Long idCorrNegociacion, Date fechaNegociacion, Date horaInicioNegociacion, Date horaFinNegociacion, Long numInscripcion, String nombresNegociador, boolean flagClientePresente, boolean flagClienteDesacuerdo, boolean flagNegociacionAFavorEps, String propuestaEps, String propuestaReclamante, String puntosAcuerdo, String puntosDesacuerdo, boolean flagSubsisteReclamo, String observaciones, boolean flagFundado, boolean flagImprocedente, boolean flagClienteDesacuerdoParcial) {
        this.idCorrNegociacion = idCorrNegociacion;
        this.fechaNegociacion = fechaNegociacion;
        this.horaInicioNegociacion = horaInicioNegociacion;
        this.horaFinNegociacion = horaFinNegociacion;
        this.numInscripcion = numInscripcion;
        this.nombresNegociador = nombresNegociador;
        this.flagClientePresente = flagClientePresente;
        this.flagClienteDesacuerdo = flagClienteDesacuerdo;
        this.flagNegociacionAFavorEps = flagNegociacionAFavorEps;
        this.propuestaEps = propuestaEps;
        this.propuestaReclamante = propuestaReclamante;
        this.puntosAcuerdo = puntosAcuerdo;
        this.puntosDesacuerdo = puntosDesacuerdo;
        this.flagSubsisteReclamo = flagSubsisteReclamo;
        this.observaciones = observaciones;
        this.flagFundado = flagFundado;
        this.flagImprocedente = flagImprocedente;
        this.flagClienteDesacuerdoParcial=flagClienteDesacuerdoParcial;
    }

    public Long getIdCorrNegociacion() {
        return idCorrNegociacion;
    }

    public void setIdCorrNegociacion(Long idCorrNegociacion) {
        this.idCorrNegociacion = idCorrNegociacion;
    }

    public Date getFechaNegociacion() {
        return fechaNegociacion;
    }

    public void setFechaNegociacion(Date fechaNegociacion) {
        this.fechaNegociacion = fechaNegociacion;
    }

    public Date getHoraInicioNegociacion() {
        return horaInicioNegociacion;
    }

    public void setHoraInicioNegociacion(Date horaInicioNegociacion) {
        this.horaInicioNegociacion = horaInicioNegociacion;
    }

    public Date getHoraFinNegociacion() {
        return horaFinNegociacion;
    }

    public void setHoraFinNegociacion(Date horaFinNegociacion) {
        this.horaFinNegociacion = horaFinNegociacion;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getNombresNegociador() {
        return nombresNegociador;
    }

    public void setNombresNegociador(String nombresNegociador) {
        this.nombresNegociador = nombresNegociador;
    }

    public boolean getFlagClientePresente() {
        return flagClientePresente;
    }

    public void setFlagClientePresente(boolean flagClientePresente) {
        this.flagClientePresente = flagClientePresente;
    }

    public boolean getFlagClienteDesacuerdo() {
        return flagClienteDesacuerdo;
    }

    public void setFlagClienteDesacuerdo(boolean flagClienteDesacuerdo) {
        this.flagClienteDesacuerdo = flagClienteDesacuerdo;
    }

    public boolean getFlagNegociacionAFavorEps() {
        return flagNegociacionAFavorEps;
    }

    public void setFlagNegociacionAFavorEps(boolean flagNegociacionAFavorEps) {
        this.flagNegociacionAFavorEps = flagNegociacionAFavorEps;
    }

    public String getPropuestaEps() {
        return propuestaEps;
    }

    public void setPropuestaEps(String propuestaEps) {
        this.propuestaEps = propuestaEps;
    }

    public String getPropuestaReclamante() {
        return propuestaReclamante;
    }

    public void setPropuestaReclamante(String propuestaReclamante) {
        this.propuestaReclamante = propuestaReclamante;
    }

    public String getPuntosAcuerdo() {
        return puntosAcuerdo;
    }

    public void setPuntosAcuerdo(String puntosAcuerdo) {
        this.puntosAcuerdo = puntosAcuerdo;
    }

    public String getPuntosDesacuerdo() {
        return puntosDesacuerdo;
    }

    public void setPuntosDesacuerdo(String puntosDesacuerdo) {
        this.puntosDesacuerdo = puntosDesacuerdo;
    }

    public boolean getFlagSubsisteReclamo() {
        return flagSubsisteReclamo;
    }

    public void setFlagSubsisteReclamo(boolean flagSubsisteReclamo) {
        this.flagSubsisteReclamo = flagSubsisteReclamo;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public boolean getFlagFundado() {
        return flagFundado;
    }

    public void setFlagFundado(boolean flagFundado) {
        this.flagFundado = flagFundado;
    }

    public boolean getFlagImprocedente() {
        return flagImprocedente;
    }

    public void setFlagImprocedente(boolean flagImprocedente) {
        this.flagImprocedente = flagImprocedente;
    }

    public boolean getFlagClienteDesacuerdoParcial() {
        return flagClienteDesacuerdoParcial;
    }

    public void setFlagClienteDesacuerdoParcial(boolean flagClienteDesacuerdoParcial) {
        this.flagClienteDesacuerdoParcial = flagClienteDesacuerdoParcial;
    }
    
    public Boolean getFlagTieneResolucion() {
        return flagTieneResolucion;
    }

    public void setFlagTieneResolucion(Boolean flagTieneResolucion) {
        this.flagTieneResolucion = flagTieneResolucion;
    }
    
    public Boolean getFlagLiberarRecibos() {
        return flagLiberarRecibos;
    }

    public void setFlagLiberarRecibos(Boolean flagLiberarRecibos) {
        this.flagLiberarRecibos = flagLiberarRecibos;
    }

    public Boolean getFlagClienteImpugna() {
        return flagClienteImpugna;
    }

    public void setFlagClienteImpugna(Boolean flagClienteImpugna) {
        this.flagClienteImpugna = flagClienteImpugna;
    }
    
    public Collection<TbRecursoReconsideracionMesesRefacturar> getTbRecursoReconsideracionMesesRefacturarCollection() {
        return tbRecursoReconsideracionMesesRefacturarCollection;
    }

    public void setTbRecursoReconsideracionMesesRefacturarCollection(Collection<TbRecursoReconsideracionMesesRefacturar> tbRecursoReconsideracionMesesRefacturarCollection) {
        this.tbRecursoReconsideracionMesesRefacturarCollection = tbRecursoReconsideracionMesesRefacturarCollection;
    }

    public TbReclamosResoluciones getTbReclamosResoluciones() {
        return tbReclamosResoluciones;
    }

    public void setTbReclamosResoluciones(TbReclamosResoluciones tbReclamosResoluciones) {
        this.tbReclamosResoluciones = tbReclamosResoluciones;
    }

    public Collection<TbReclamoMesesRefacturar> getTbReclamoMesesRefacturarCollection() {
        return tbReclamoMesesRefacturarCollection;
    }

    public void setTbReclamoMesesRefacturarCollection(Collection<TbReclamoMesesRefacturar> tbReclamoMesesRefacturarCollection) {
        this.tbReclamoMesesRefacturarCollection = tbReclamoMesesRefacturarCollection;
    }

    public TbRecursoReconsideracion getTbRecursoReconsideracion() {
        return tbRecursoReconsideracion;
    }

    public void setTbRecursoReconsideracion(TbRecursoReconsideracion tbRecursoReconsideracion) {
        this.tbRecursoReconsideracion = tbRecursoReconsideracion;
    }

    public TbReclamo getTbReclamo() {
        return tbReclamo;
    }

    public void setTbReclamo(TbReclamo tbReclamo) {
        this.tbReclamo = tbReclamo;
    }

    public TbNegociador getTbNegociador() {
        return tbNegociador;
    }

    public void setTbNegociador(TbNegociador tbNegociador) {
        this.tbNegociador = tbNegociador;
    }

    public Collection<TbNota> getTbNotaCollection() {
        return tbNotaCollection;
    }

    public void setTbNotaCollection(Collection<TbNota> tbNotaCollection) {
        this.tbNotaCollection = tbNotaCollection;
    }

    public TbNegociacionEdicionAutorizada getTbNegociacionEdicionAutorizada() {
        return tbNegociacionEdicionAutorizada;
    }

    public void setTbNegociacionEdicionAutorizada(TbNegociacionEdicionAutorizada tbNegociacionEdicionAutorizada) {
        this.tbNegociacionEdicionAutorizada = tbNegociacionEdicionAutorizada;
    }
    
    public Collection<TbNegociacionEdicionAutorizada> getTbNegociacionEdicionAutorizadaCollection() {
        return tbNegociacionEdicionAutorizadaCollection;
    }

    public void setTbNegociacionEdicionAutorizadaCollection(Collection<TbNegociacionEdicionAutorizada> tbNegociacionEdicionAutorizadaCollection) {
        this.tbNegociacionEdicionAutorizadaCollection = tbNegociacionEdicionAutorizadaCollection;
    }

    public Collection<TbReclamosResolucionesNotificacion> getTbReclamosResolucionesNotificacionCollection() {
        return tbReclamosResolucionesNotificacionCollection;
    }

    public void setTbReclamosResolucionesNotificacionCollection(Collection<TbReclamosResolucionesNotificacion> tbReclamosResolucionesNotificacionCollection) {
        this.tbReclamosResolucionesNotificacionCollection = tbReclamosResolucionesNotificacionCollection;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrNegociacion != null ? idCorrNegociacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbNegociacion)) {
            return false;
        }
        TbNegociacion other = (TbNegociacion) object;
        if ((this.idCorrNegociacion == null && other.idCorrNegociacion != null) || (this.idCorrNegociacion != null && !this.idCorrNegociacion.equals(other.idCorrNegociacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbNegociacion[ idCorrNegociacion=" + idCorrNegociacion + " ]";
    }
    
}
