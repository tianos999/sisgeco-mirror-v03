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
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_oficio_rpta")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbOficioRpta.findAll", query = "SELECT t FROM TbOficioRpta t"),
    @NamedQuery(name = "TbOficioRpta.findByOficioNumero", query = "SELECT t FROM TbOficioRpta t WHERE t.tbOficioRptaPK.oficioNumero = :oficioNumero"),
    @NamedQuery(name = "TbOficioRpta.findByOficioAnio", query = "SELECT t FROM TbOficioRpta t WHERE t.tbOficioRptaPK.oficioAnio = :oficioAnio"),
    @NamedQuery(name = "TbOficioRpta.findByOficioFechaCreacion", query = "SELECT t FROM TbOficioRpta t WHERE t.oficioFechaCreacion = :oficioFechaCreacion"),
    @NamedQuery(name = "TbOficioRpta.findByOficioFechaEntrega", query = "SELECT t FROM TbOficioRpta t WHERE t.oficioFechaEntrega = :oficioFechaEntrega"),
    @NamedQuery(name = "TbOficioRpta.findByOficioAsunto", query = "SELECT t FROM TbOficioRpta t WHERE t.oficioAsunto = :oficioAsunto"),
    @NamedQuery(name = "TbOficioRpta.findByOficioArea", query = "SELECT t FROM TbOficioRpta t WHERE t.oficioArea = :oficioArea"),
    @NamedQuery(name = "TbOficioRpta.findByObservacion", query = "SELECT t FROM TbOficioRpta t WHERE t.observacion = :observacion"),
    @NamedQuery(name = "TbOficioRpta.findByFlagTieneServicioRoturaPavimento", query = "SELECT t FROM TbOficioRpta t WHERE t.flagTieneServicioRoturaPavimento = :flagTieneServicioRoturaPavimento"),
    @NamedQuery(name = "TbOficioRpta.findByCorrCartaMunicipalidadRoturaPavimento", query = "SELECT t FROM TbOficioRpta t WHERE t.corrCartaMunicipalidadRoturaPavimento = :corrCartaMunicipalRoturaPavimento")})
public class TbOficioRpta implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbOficioRptaPK tbOficioRptaPK;
    @Column(name = "oficio_fecha_creacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date oficioFechaCreacion;
    @Column(name = "oficio_fecha_entrega")
    @Temporal(TemporalType.DATE)
    private Date oficioFechaEntrega;
    @Size(max = 2147483647)
    @Column(name = "oficio_asunto")
    private String oficioAsunto;
    @Size(max = 50)
    @Column(name = "oficio_area")
    private String oficioArea;
    @Size(max = 2147483647)
    @Column(name = "observacion")
    private String observacion;
    @Column(name = "id_corr_num_contrato_pendiente")
    private Integer idCorrNumContratoPendiente;
    @Column(name = "flag_genera_contrato")
    private boolean flagGeneraContrato;
    @Column(name = "flag_tiene_servicio_rotura_pavimento")
    private Boolean flagTieneServicioRoturaPavimento;
    //@GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbOficioRespuesta_corrCartaMunicipalidad")
    //@SequenceGenerator(name="myGeneradorTbOficioRespuesta_corrCartaMunicipalidad", sequenceName="se_corr_oficina_recaudacion")
    @Column(name = "corr_carta_municipalidad_rotura_pavimento")
    private Long corrCartaMunicipalidadRoturaPavimento;
    @Basic(optional = false)
    @NotNull
    @Column(name = "oficio_num_local")
    private Long oficioNumLocal;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_zonal")
    private Long idCorrZonal;
    @Column(name="flag_servidumbre")
    private Boolean flagServidumbre;
    @Column(name="flag_ampliacion_infraestructura")
    private Boolean flagAmpliacionInfraestructura;
    @Column(name = "flag_revision_proyecto")
    private Boolean flagRevisionProyecto;
    @Column(name = "flag_supervision_obra")
    private Boolean flagSupervisionObra;
    @Column(name = "flag_autoriza_rotura_pavimento")
    private Boolean flagAutorizaRoturaPavimento;
    @Column(name = "documento_municipalidad_rotura_pavimento")
    private String documentoMunicipalidadRoturaPavimento;
    @Column(name = "fecha_documento_municipalidad")
    @Temporal(TemporalType.DATE)
    private Date fechaDocumentoMunicipalidad;
    @Column(name = "fecha_registro_respuesta_rotura_pavimento")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistroRespuestaRoturaPavimento;
    @OneToMany(mappedBy = "tbOficioRpta")
    private Collection<TbSolicitudServicio> tbSolicitudServicioCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbOficioRpta", fetch = FetchType.LAZY)
    private Collection<TbOficioRptaDetalleServicios> tbOficioRptaDetalleServiciosCollection;
    @JoinColumn(name = "num_solicitud", referencedColumnName = "num_solicitud")
    @ManyToOne(fetch = FetchType.LAZY)
    private TbSolicitudServicio tbSolicitudServicio;
    @JoinColumn(name = "num_factibilidad", referencedColumnName = "num_factibilidad")
    @ManyToOne(fetch = FetchType.LAZY)
    private TbFactibilidad tbFactibilidad;
    @JoinColumn(name = "id_corr_num_contrato", referencedColumnName = "id_corr_num_contrato")
    @ManyToOne(fetch = FetchType.LAZY)
    private TbContratoSuministro tbContratoSuministro;
    @Column(name = "flag_anulado")
    private boolean flagAnulado;
    @JoinColumn(name = "id_corr_oficio_rpta_anulacion_autorizada", referencedColumnName = "id_corr_oficio_rpta_anulacion_autorizada")
    @ManyToOne(fetch = FetchType.EAGER)
    private TbOficioRptaAnulacionAutorizada tbOficioRptaAnulacionAutorizada;
    @Column(name = "id_tipo_oficio_respuesta_t")
    private String idTipoOficioRespuestaT;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "nombre_usuario_registro")
    private String nombreUsuarioRegistro;
     
    
    public TbOficioRpta() {
    }

    public TbOficioRpta(TbOficioRptaPK tbOficioRptaPK) {
        this.tbOficioRptaPK = tbOficioRptaPK;
    }

    public TbOficioRpta(long oficioNumero, int oficioAnio) {
        this.tbOficioRptaPK = new TbOficioRptaPK(oficioNumero, oficioAnio);
    }

    public Integer getIdCorrNumContratoPendiente() {
        return idCorrNumContratoPendiente;
    }

    public void setIdCorrNumContratoPendiente(Integer idCorrNumContratoPendiente) {
        this.idCorrNumContratoPendiente = idCorrNumContratoPendiente;
    }
    
    public TbOficioRptaPK getTbOficioRptaPK() {
        return tbOficioRptaPK;
    }

    public void setTbOficioRptaPK(TbOficioRptaPK tbOficioRptaPK) {
        this.tbOficioRptaPK = tbOficioRptaPK;
    }

    public Date getOficioFechaCreacion() {
        return oficioFechaCreacion;
    }

    public void setOficioFechaCreacion(Date oficioFechaCreacion) {
        this.oficioFechaCreacion = oficioFechaCreacion;
    }

    public Date getOficioFechaEntrega() {
        return oficioFechaEntrega;
    }

    public void setOficioFechaEntrega(Date oficioFechaEntrega) {
        this.oficioFechaEntrega = oficioFechaEntrega;
    }

    public String getOficioAsunto() {
        return oficioAsunto;
    }

    public void setOficioAsunto(String oficioAsunto) {
        this.oficioAsunto = oficioAsunto;
    }

    public String getOficioArea() {
        return oficioArea;
    }

    public void setOficioArea(String oficioArea) {
        this.oficioArea = oficioArea;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public boolean isFlagGeneraContrato() {
        return flagGeneraContrato;
    }

    public Long getCorrCartaMunicipalidadRoturaPavimento() {
        return corrCartaMunicipalidadRoturaPavimento;
    }

    public void setCorrCartaMunicipalidadRoturaPavimento(Long corrCartaMunicipalidadRoturaPavimento) {
        this.corrCartaMunicipalidadRoturaPavimento = corrCartaMunicipalidadRoturaPavimento;
    }

    public Boolean getFlagTieneServicioRoturaPavimento() {
        return flagTieneServicioRoturaPavimento;
    }

    public void setFlagTieneServicioRoturaPavimento(Boolean flagTieneServicioRoturaPavimento) {
        this.flagTieneServicioRoturaPavimento = flagTieneServicioRoturaPavimento;
    }
    
    public void setFlagGeneraContrato(boolean flagGeneraContrato) {
        this.flagGeneraContrato = flagGeneraContrato;
    }

    public Long getOficioNumLocal() {
        return oficioNumLocal;
    }

    public void setOficioNumLocal(Long oficioNumLocal) {
        this.oficioNumLocal = oficioNumLocal;
    }

    public Long getIdCorrZonal() {
        return idCorrZonal;
    }

    public void setIdCorrZonal(Long idCorrZonal) {
        this.idCorrZonal = idCorrZonal;
    }

    public Boolean getFlagAutorizaRoturaPavimento() {
        return flagAutorizaRoturaPavimento;
    }

    public void setFlagAutorizaRoturaPavimento(Boolean flagAutorizaRoturaPavimento) {
        this.flagAutorizaRoturaPavimento = flagAutorizaRoturaPavimento;
    }

    public String getDocumentoMunicipalidadRoturaPavimento() {
        return documentoMunicipalidadRoturaPavimento;
    }

    public void setDocumentoMunicipalidadRoturaPavimento(String documentoMunicipalidadRoturaPavimento) {
        this.documentoMunicipalidadRoturaPavimento = documentoMunicipalidadRoturaPavimento;
    }

    public Date getFechaDocumentoMunicipalidad() {
        return fechaDocumentoMunicipalidad;
    }

    public void setFechaDocumentoMunicipalidad(Date fechaDocumentoMunicipalidad) {
        this.fechaDocumentoMunicipalidad = fechaDocumentoMunicipalidad;
    }

    public Date getFechaRegistroRespuestaRoturaPavimento() {
        return fechaRegistroRespuestaRoturaPavimento;
    }

    public void setFechaRegistroRespuestaRoturaPavimento(Date fechaRegistroRespuestaRoturaPavimento) {
        this.fechaRegistroRespuestaRoturaPavimento = fechaRegistroRespuestaRoturaPavimento;
    }
    
    @XmlTransient
    public Collection<TbSolicitudServicio> getTbSolicitudServicioCollection() {
        return tbSolicitudServicioCollection;
    }

    public void setTbSolicitudServicioCollection(Collection<TbSolicitudServicio> tbSolicitudServicioCollection) {
        this.tbSolicitudServicioCollection = tbSolicitudServicioCollection;
    }

    @XmlTransient
    public Collection<TbOficioRptaDetalleServicios> getTbOficioRptaDetalleServiciosCollection() {
        return tbOficioRptaDetalleServiciosCollection;
    }

    public void setTbOficioRptaDetalleServiciosCollection(Collection<TbOficioRptaDetalleServicios> tbOficioRptaDetalleServiciosCollection) {
        this.tbOficioRptaDetalleServiciosCollection = tbOficioRptaDetalleServiciosCollection;
    }

    public TbSolicitudServicio getTbSolicitudServicio() {
        return tbSolicitudServicio;
    }

    public void setTbSolicitudServicio(TbSolicitudServicio tbSolicitudServicio) {
        this.tbSolicitudServicio = tbSolicitudServicio;
    }

    public TbFactibilidad getTbFactibilidad() {
        return tbFactibilidad;
    }

    public void setTbFactibilidad(TbFactibilidad tbFactibilidad) {
        this.tbFactibilidad = tbFactibilidad;
    }

    public TbContratoSuministro getTbContratoSuministro() {
        return tbContratoSuministro;
    }

    public void setTbContratoSuministro(TbContratoSuministro tbContratoSuministro) {
        this.tbContratoSuministro = tbContratoSuministro;
    }

    public boolean getFlagAnulado() {
        return flagAnulado;
    }

    public void setFlagAnulado(boolean flagAnulado) {
        this.flagAnulado = flagAnulado;
    }

    public TbOficioRptaAnulacionAutorizada getTbOficioRptaAnulacionAutorizada() {
        return tbOficioRptaAnulacionAutorizada;
    }

    public void setTbOficioRptaAnulacionAutorizada(TbOficioRptaAnulacionAutorizada tbOficioRptaAnulacionAutorizada) {
        this.tbOficioRptaAnulacionAutorizada = tbOficioRptaAnulacionAutorizada;
    }

    public String getIdTipoOficioRespuestaT() {
        return idTipoOficioRespuestaT;
    }

    public Boolean getFlagServidumbre() {
        return flagServidumbre;
    }

    public void setFlagServidumbre(Boolean flagServidumbre) {
        this.flagServidumbre = flagServidumbre;
    }

    public Boolean getFlagAmpliacionInfraestructura() {
        return flagAmpliacionInfraestructura;
    }

    public void setFlagAmpliacionInfraestructura(Boolean flagAmpliacionInfraestructura) {
        this.flagAmpliacionInfraestructura = flagAmpliacionInfraestructura;
    }

    public Boolean getFlagRevisionProyecto() {
        return flagRevisionProyecto;
    }

    public void setFlagRevisionProyecto(Boolean flagRevisionProyecto) {
        this.flagRevisionProyecto = flagRevisionProyecto;
    }

    public Boolean getFlagSupervisionObra() {
        return flagSupervisionObra;
    }

    public void setFlagSupervisionObra(Boolean flagSupervisionObra) {
        this.flagSupervisionObra = flagSupervisionObra;
    }
    
    public void setIdTipoOficioRespuestaT(String idTipoOficioRespuestaT) {
        this.idTipoOficioRespuestaT = idTipoOficioRespuestaT;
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
        hash += (tbOficioRptaPK != null ? tbOficioRptaPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbOficioRpta)) {
            return false;
        }
        TbOficioRpta other = (TbOficioRpta) object;
        if ((this.tbOficioRptaPK == null && other.tbOficioRptaPK != null) || (this.tbOficioRptaPK != null && !this.tbOficioRptaPK.equals(other.tbOficioRptaPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbOficioRpta{" + "tbOficioRptaPK=" + tbOficioRptaPK + ", oficioFechaCreacion=" + oficioFechaCreacion + ", oficioFechaEntrega=" + oficioFechaEntrega + ", oficioAsunto=" + oficioAsunto + ", oficioArea=" + oficioArea + ", observacion=" + observacion + ", idCorrNumContratoPendiente=" + idCorrNumContratoPendiente + ", flagGeneraContrato=" + flagGeneraContrato + ", flagTieneServicioRoturaPavimento=" + flagTieneServicioRoturaPavimento + ", corrCartaMunicipalidadRoturaPavimento=" + corrCartaMunicipalidadRoturaPavimento + ", oficioNumLocal=" + oficioNumLocal + ", idCorrZonal=" + idCorrZonal + ", flagAutorizaRoturaPavimento=" + flagAutorizaRoturaPavimento + ", documentoMunicipalidadRoturaPavimento=" + documentoMunicipalidadRoturaPavimento + ", fechaDocumentoMunicipalidad=" + fechaDocumentoMunicipalidad + ", fechaRegistroRespuestaRoturaPavimento=" + fechaRegistroRespuestaRoturaPavimento + ", tbContratoSuministro=" + tbContratoSuministro + ", flagAnulado=" + flagAnulado + ", tbOficioRptaAnulacionAutorizada=" + tbOficioRptaAnulacionAutorizada + '}';
    }
}
