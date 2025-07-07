/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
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
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author pjatoche
 */
@Entity
@Table(name = "tb_servicio")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbServicio.findAll", query = "SELECT t FROM TbServicio t"),
    @NamedQuery(name = "TbServicio.findByNumServicio", query = "SELECT t FROM TbServicio t WHERE t.numServicio = :numServicio"),
    @NamedQuery(name = "TbServicio.findByNumServicios", query = "SELECT t FROM TbServicio t WHERE t.numServicio in (:numServicios) ORDER BY t.numServicio ASC"),
    @NamedQuery(name = "TbServicio.findByDescripcion", query = "SELECT t FROM TbServicio t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbServicio.findByFlagPago", query = "SELECT t FROM TbServicio t WHERE t.flagPago = :flagPago"),
    @NamedQuery(name = "TbServicio.findByPrecio", query = "SELECT t FROM TbServicio t WHERE t.precio = :precio"),
    @NamedQuery(name = "TbServicio.findByIdAreaReponsableT", query = "SELECT t FROM TbServicio t WHERE t.idAreaReponsableT = :idAreaReponsableT"),
    @NamedQuery(name = "TbServicio.findByTiempoAtencion", query = "SELECT t FROM TbServicio t WHERE t.tiempoAtencion = :tiempoAtencion"),
    @NamedQuery(name = "TbServicio.findByIdTipoClienteT", query = "SELECT t FROM TbServicio t WHERE t.idTipoClienteT = :idTipoClienteT"),
    @NamedQuery(name = "TbServicio.findByFlagInscripcion", query = "SELECT t FROM TbServicio t WHERE t.flagInscripcion = :flagInscripcion"),
    @NamedQuery(name = "TbServicio.findByFlagSolicitud", query = "SELECT t FROM TbServicio t WHERE t.flagSolicitud = :flagSolicitud"),
    @NamedQuery(name = "TbServicio.findByIdTipoServicioT", query = "SELECT t FROM TbServicio t WHERE t.idTipoServicioT = :idTipoServicioT"),
    @NamedQuery(name = "TbServicio.findByIdUnidadMedidaT", query = "SELECT t FROM TbServicio t WHERE t.idUnidadMedidaT = :idUnidadMedidaT"),
    @NamedQuery(name = "TbServicio.findByGeneraFactibilidad", query = "SELECT t FROM TbServicio t WHERE t.generaFactibilidad = :generaFactibilidad"),
    @NamedQuery(name = "TbServicio.findByGeneraPpto", query = "SELECT t FROM TbServicio t WHERE t.generaPpto = :generaPpto"),
    @NamedQuery(name = "TbServicio.findByGrupoCompatible", query = "SELECT t FROM TbServicio t WHERE t.grupoCompatible = :grupoCompatible"),
    @NamedQuery(name = "TbServicio.findByIdActividadT", query = "SELECT t FROM TbServicio t WHERE t.idActividadT = :idActividadT"),
    @NamedQuery(name = "TbServicio.findByIdClaseActividadT", query = "SELECT t FROM TbServicio t WHERE t.idClaseActividadT = :idClaseActividadT AND t.flagSolicitudSimple = TRUE ORDER BY descripcion ASC"),
    @NamedQuery(name = "TbServicio.findByFlagEspecificarCantidad", query = "SELECT t FROM TbServicio t WHERE t.flagEspecificarCantidad = :flagEspecificarCantidad"),
    @NamedQuery(name = "TbServicio.findByFlagSolicitudSimple", query = "SELECT t FROM TbServicio t WHERE t.flagSolicitudSimple = :flagSolicitudSimple"),
    @NamedQuery(name = "TbServicio.findByIdServicioPadre", query = "SELECT t FROM TbServicio t WHERE t.idServicioPadre = :idServicioPadre ORDER BY t.numServicio ASC"),
    @NamedQuery(name = "TbServicio.findByIdServicioPadreAndTipoServicio", query = "SELECT t FROM TbServicio t WHERE t.idServicioPadre = :idServicioPadre AND t.idTipoServicioT = :idTipoServicioT ORDER BY t.descripcion ASC"),
    @NamedQuery(name = "TbServicio.findByDiametroConexion", query = "SELECT t FROM TbServicio t WHERE t.diametroConexion = :diametroConexion"),
    @NamedQuery(name = "TbServicio.findByDiametroConexionRed", query = "SELECT t FROM TbServicio t WHERE t.diametroConexionRed = :diametroConexionRed"),
    @NamedQuery(name = "TbServicio.findByDiametroConexionyConexionRed", query = "SELECT t FROM TbServicio t WHERE t.diametroConexion = :diametroConexion  and t.diametroConexionRed = :diametroConexionRed")})
public class TbServicio implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbServicio")
    @SequenceGenerator(name = "myGeneradorTbServicio", sequenceName = "se_servicios", allocationSize = 1)
    @Basic(optional = false)
    @Column(name = "num_servicio")
    private Integer numServicio;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @Column(name = "flag_pago")
    private boolean flagPago;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "precio")
    private BigDecimal precio;
    @Basic(optional = false)
    @Column(name = "id_area_reponsable_t")
    private String idAreaReponsableT;
    @Basic(optional = false)
    @Column(name = "tiempo_atencion")
    private int tiempoAtencion;
    @Basic(optional = false)
    @Column(name = "id_tipo_cliente_t")
    private String idTipoClienteT;
    @Basic(optional = false)
    @Column(name = "flag_inscripcion")
    private boolean flagInscripcion;
    @Basic(optional = false)
    @Column(name = "flag_solicitud")
    private boolean flagSolicitud;
    @Basic(optional = false)
    @Column(name = "id_tipo_servicio_t")
    private String idTipoServicioT;
    @Column(name = "id_unidad_medida_t")
    private String idUnidadMedidaT;
    @Basic(optional = false)
    @Column(name = "genera_factibilidad")
    private boolean generaFactibilidad;
    @Basic(optional = false)
    @Column(name = "genera_ppto")
    private boolean generaPpto;
    @Column(name = "grupo_compatible")
    private Integer grupoCompatible;
    @Column(name = "id_actividad_t")
    private Integer idActividadT;
    @Column(name = "id_clase_actividad_t")
    private Integer idClaseActividadT;
    @Basic(optional = false)
    @Column(name = "flag_especificar_cantidad")
    private boolean flagEspecificarCantidad;
    @Column(name = "flag_solicitud_simple")
    private Boolean flagSolicitudSimple;
    @Basic(optional = false)
    @Column(name = "id_servicio_padre")
    private int idServicioPadre;
    @Basic(optional = false)
    @Column(name = "diametro_conexion")
    private BigDecimal diametroConexion;
    @Basic(optional = false)
    @Column(name = "diametro_conexion_red")
    private BigDecimal diametroConexionRed;
    @Column(name = "id_tipo_servicio_sunass")
    private String idTipoServicioSunass;
    @Basic(optional = false)
    @Column(name = "flag_habilitado")
    private boolean flagHabilitado;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbServicio")
    private Collection<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadosCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbServicio")
    private Collection<TbOficioRptaDetalleServicios> tbOficioRptaDetalleServiciosCollection;
    @OneToMany(mappedBy = "tbServicio")
    private Collection<TbFactibilidadPpto> tbFactibilidadPptoCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbServicio")
    private Collection<TbServicioPrecioComplementario> tbServicioPrecioComplementarioCollection;
    @JoinColumn(name = "id_concepto", referencedColumnName = "id_concepto")
    @ManyToOne(optional = false)
    private TbConceptos tbConceptos;
    @Column(name = "observacion")
    private String observacion;

    public TbServicio() {
    }

    public TbServicio(Integer numServicio) {
        this.numServicio = numServicio;
    }

    public TbServicio(Integer numServicio, String descripcion, boolean flagPago, BigDecimal precio, String idAreaReponsableT, int tiempoAtencion, String idTipoClienteT, boolean flagInscripcion, boolean flagSolicitud, String idTipoServicioT, boolean generaFactibilidad, boolean generaPpto, boolean flagEspecificarCantidad) {
        this.numServicio = numServicio;
        this.descripcion = descripcion;
        this.flagPago = flagPago;
        this.precio = precio;
        this.idAreaReponsableT = idAreaReponsableT;
        this.tiempoAtencion = tiempoAtencion;
        this.idTipoClienteT = idTipoClienteT;
        this.flagInscripcion = flagInscripcion;
        this.flagSolicitud = flagSolicitud;
        this.idTipoServicioT = idTipoServicioT;
        this.generaFactibilidad = generaFactibilidad;
        this.generaPpto = generaPpto;
        this.flagEspecificarCantidad = flagEspecificarCantidad;
    }

    public Integer getNumServicio() {
        return numServicio;
    }

    public void setNumServicio(Integer numServicio) {
        this.numServicio = numServicio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean getFlagPago() {
        return flagPago;
    }

    public void setFlagPago(boolean flagPago) {
        this.flagPago = flagPago;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public String getIdAreaReponsableT() {
        return idAreaReponsableT;
    }

    public void setIdAreaReponsableT(String idAreaReponsableT) {
        this.idAreaReponsableT = idAreaReponsableT;
    }

    public int getTiempoAtencion() {
        return tiempoAtencion;
    }

    public void setTiempoAtencion(int tiempoAtencion) {
        this.tiempoAtencion = tiempoAtencion;
    }

    public String getIdTipoClienteT() {
        return idTipoClienteT;
    }

    public void setIdTipoClienteT(String idTipoClienteT) {
        this.idTipoClienteT = idTipoClienteT;
    }

    public boolean getFlagInscripcion() {
        return flagInscripcion;
    }

    public void setFlagInscripcion(boolean flagInscripcion) {
        this.flagInscripcion = flagInscripcion;
    }

    public boolean getFlagSolicitud() {
        return flagSolicitud;
    }

    public void setFlagSolicitud(boolean flagSolicitud) {
        this.flagSolicitud = flagSolicitud;
    }

    public String getIdTipoServicioT() {
        return idTipoServicioT;
    }

    public void setIdTipoServicioT(String idTipoServicioT) {
        this.idTipoServicioT = idTipoServicioT;
    }

    public String getIdUnidadMedidaT() {
        return idUnidadMedidaT;
    }

    public void setIdUnidadMedidaT(String idUnidadMedidaT) {
        this.idUnidadMedidaT = idUnidadMedidaT;
    }

    public boolean getGeneraFactibilidad() {
        return generaFactibilidad;
    }

    public void setGeneraFactibilidad(boolean generaFactibilidad) {
        this.generaFactibilidad = generaFactibilidad;
    }

    public boolean getGeneraPpto() {
        return generaPpto;
    }

    public void setGeneraPpto(boolean generaPpto) {
        this.generaPpto = generaPpto;
    }

    public Integer getGrupoCompatible() {
        return grupoCompatible;
    }

    public void setGrupoCompatible(Integer grupoCompatible) {
        this.grupoCompatible = grupoCompatible;
    }

    public Integer getIdActividadT() {
        return idActividadT;
    }

    public void setIdActividadT(Integer idActividadT) {
        this.idActividadT = idActividadT;
    }

    public Integer getIdClaseActividadT() {
        return idClaseActividadT;
    }

    public void setIdClaseActividadT(Integer idClaseActividadT) {
        this.idClaseActividadT = idClaseActividadT;
    }

    public boolean getFlagEspecificarCantidad() {
        return flagEspecificarCantidad;
    }

    public void setFlagEspecificarCantidad(boolean flagEspecificarCantidad) {
        this.flagEspecificarCantidad = flagEspecificarCantidad;
    }

    public Boolean getFlagSolicitudSimple() {
        return flagSolicitudSimple;
    }

    public void setFlagSolicitudSimple(Boolean flagSolicitudSimple) {
        this.flagSolicitudSimple = flagSolicitudSimple;
    }

    public int getIdServicioPadre() {
        return idServicioPadre;
    }

    public void setIdServicioPadre(int idServicioPadre) {
        this.idServicioPadre = idServicioPadre;
    }

    public BigDecimal getDiametroConexion() {
        return diametroConexion;
    }

    public void setDiametroConexion(BigDecimal diametroConexion) {
        this.diametroConexion = diametroConexion;
    }

    public BigDecimal getDiametroConexionRed() {
        return diametroConexionRed;
    }

    public void setDiametroConexionRed(BigDecimal diametroConexionRed) {
        this.diametroConexionRed = diametroConexionRed;
    }
    
    public String getIdTipoServicioSunass() {
        return idTipoServicioSunass;
    }

    public void setIdTipoServicioSunass(String idTipoServicioSunass) {
        this.idTipoServicioSunass = idTipoServicioSunass;
    }
    
    @XmlTransient
    public Collection<TbSolicitudServiciosSolicitados> getTbSolicitudServiciosSolicitadosCollection() {
        return tbSolicitudServiciosSolicitadosCollection;
    }

    public void setTbSolicitudServiciosSolicitadosCollection(Collection<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadosCollection) {
        this.tbSolicitudServiciosSolicitadosCollection = tbSolicitudServiciosSolicitadosCollection;
    }

    @XmlTransient
    public Collection<TbOficioRptaDetalleServicios> getTbOficioRptaDetalleServiciosCollection() {
        return tbOficioRptaDetalleServiciosCollection;
    }

    public void setTbOficioRptaDetalleServiciosCollection(Collection<TbOficioRptaDetalleServicios> tbOficioRptaDetalleServiciosCollection) {
        this.tbOficioRptaDetalleServiciosCollection = tbOficioRptaDetalleServiciosCollection;
    }

    @XmlTransient
    public Collection<TbFactibilidadPpto> getTbFactibilidadPptoCollection() {
        return tbFactibilidadPptoCollection;
    }

    public void setTbFactibilidadPptoCollection(Collection<TbFactibilidadPpto> tbFactibilidadPptoCollection) {
        this.tbFactibilidadPptoCollection = tbFactibilidadPptoCollection;
    }

    @XmlTransient
    public Collection<TbServicioPrecioComplementario> getTbServicioPrecioComplementarioCollection() {
        return tbServicioPrecioComplementarioCollection;
    }

    public void setTbServicioPrecioComplementarioCollection(Collection<TbServicioPrecioComplementario> tbServicioPrecioComplementarioCollection) {
        this.tbServicioPrecioComplementarioCollection = tbServicioPrecioComplementarioCollection;
    }

    public TbConceptos getTbConceptos() {
        return tbConceptos;
    }

    public void setTbConceptos(TbConceptos tbConceptos) {
        this.tbConceptos = tbConceptos;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numServicio != null ? numServicio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbServicio)) {
            return false;
        }
        TbServicio other = (TbServicio) object;
        if ((this.numServicio == null && other.numServicio != null) || (this.numServicio != null && !this.numServicio.equals(other.numServicio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbServicio[ numServicio=" + numServicio + " ]";
    }
}
