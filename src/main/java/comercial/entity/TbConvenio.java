/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_convenio")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbConvenio.findAll", query = "SELECT t FROM TbConvenio t"),
    @NamedQuery(name = "TbConvenio.findByIdCorrConvenios", query = "SELECT t FROM TbConvenio t WHERE t.idCorrConvenios = :idCorrConvenios"),
    @NamedQuery(name = "TbConvenio.findByFechaCelebracion", query = "SELECT t FROM TbConvenio t WHERE t.fechaCelebracion = :fechaCelebracion"),
    @NamedQuery(name = "TbConvenio.findByIdTipoConvenioT", query = "SELECT t FROM TbConvenio t WHERE t.idTipoConvenioT = :idTipoConvenioT"),
    @NamedQuery(name = "TbConvenio.findByIdEstadoConvenioT", query = "SELECT t FROM TbConvenio t WHERE t.idEstadoConvenioT = :idEstadoConvenioT"),
    @NamedQuery(name = "TbConvenio.findByFechaTermino", query = "SELECT t FROM TbConvenio t WHERE t.fechaTermino = :fechaTermino"),
    @NamedQuery(name = "TbConvenio.findByIdTipoPlataformaT", query = "SELECT t FROM TbConvenio t WHERE t.idTipoPlataformaT = :idTipoPlataformaT"),
    @NamedQuery(name = "TbConvenio.findByNumInscripcionIdTipoConvenioTIdEstadoConvenioT", query = "SELECT t FROM TbConvenio t WHERE t.numInscripcion = :numInscripcion and t.idTipoConvenioT = :idTipoConvenioT and t.idEstadoConvenioT = :idEstadoConvenioT ORDER BY t.idCorrConvenios DESC")
})
public class TbConvenio implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_convenios")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbConvenio")
    @SequenceGenerator(name = "myGeneradorTbConvenio", sequenceName = "se_corr_convenios", allocationSize = 1)
    private Long idCorrConvenios;
    @Column(name = "fecha_celebracion")
    @Temporal(TemporalType.DATE)
    private Date fechaCelebracion;
    @Basic(optional = false)
    @Column(name = "id_tipo_convenio_t")
    private String idTipoConvenioT;
    @Basic(optional = false)
    @Column(name = "id_estado_convenio_t")
    private String idEstadoConvenioT;
    @Column(name = "fecha_termino")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaTermino;
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "id_motivo_anulacion_convenio_t")
    private String idMotivoAnulacionConvenioT;
    @Column(name = "observaciones_anulacion_convenio")
    private String observacionesAnulacionConvenio;
    @Basic(optional = false)
    @Column(name = "fraccionamiento_masivo")
    private boolean fraccionamientoMasivo;
    @OneToOne(mappedBy = "tbConvenio")
    private TbConveniosSuministro tbConveniosSuministro;
    @OneToMany(mappedBy = "tbConvenio")
    private Collection<TbConvenioCuotas> tbConvenioCuotasCollection;
    @OneToMany(mappedBy = "tbConvenio")
    private Collection<TbHistoricoFacturacion> tbHistoricoFacturacionCollection;
    @OneToMany(mappedBy = "tbConvenio")
    private Collection<TbCuentaCorrienteDetalle> tbCuentaCorrienteDetalleCollection;
    @OneToMany(mappedBy = "tbConvenio")
    private Collection<TbConvenioRecibos> tbConvenioRecibosCollection;
    @OneToMany(mappedBy = "tbConvenio")
    private Collection<TbNotaDetalleCargos> tbNotaDetalleCargosCollection;
    @Column(name = "id_corr_convenio_encargatura")
    private Long idCorrConvenioEncargatura;
    @Column(name = "hora_celebracion")
    @Temporal(TemporalType.TIME)
    private Date horaCelebracion;
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "nombre_usuario_registro")
    private String nombreUsuarioRegistro;
    @Column(name = "id_usuario_anulado")
    private String idUsuarioAnulado;
    @Column(name = "nombre_usuario_anulado")
    private String nombreUsuarioAnulado;
    @Column(name = "id_tipo_solicitante_convenio_t")
    private String idTipoSolicitanteConvenioT;
    @Column(name = "num_cuotas")
    private Integer numCuotas;
    @Column(name = "id_corr_convenios_anula")
    private Long idCorrConveniosAnula;
    @Column(name = "id_tipo_plataforma_t")
    private Integer idTipoPlataformaT;
    @Column(name = "id_usuario_agregacion_recibos")
    private String idUsuarioAgregacionRecibos;
    @Column(name = "nombre_usuario_agregacion_recibos")
    private String nombreUsuarioAgregacionRecibos;
    public TbConvenio() {
    }

    public TbConvenio(Long idCorrConvenios) {
        this.idCorrConvenios = idCorrConvenios;
    }

    public TbConvenio(Long idCorrConvenios, String idTipoConvenioT, String idEstadoConvenioT) {
        this.idCorrConvenios = idCorrConvenios;
        this.idTipoConvenioT = idTipoConvenioT;
        this.idEstadoConvenioT = idEstadoConvenioT;
    }

    public Long getIdCorrConvenioEncargatura() {
        return idCorrConvenioEncargatura;
    }

    public void setIdCorrConvenioEncargatura(Long idCorrConvenioEncargatura) {
        this.idCorrConvenioEncargatura = idCorrConvenioEncargatura;
    }

    public Long getIdCorrConvenios() {
        return idCorrConvenios;
    }

    public void setIdCorrConvenios(Long idCorrConvenios) {
        this.idCorrConvenios = idCorrConvenios;
    }

    public Date getFechaCelebracion() {
        return fechaCelebracion;
    }

    public void setFechaCelebracion(Date fechaCelebracion) {
        this.fechaCelebracion = fechaCelebracion;
    }

    public String getIdTipoConvenioT() {
        return idTipoConvenioT;
    }

    public void setIdTipoConvenioT(String idTipoConvenioT) {
        this.idTipoConvenioT = idTipoConvenioT;
    }

    public String getIdEstadoConvenioT() {
        return idEstadoConvenioT;
    }

    public void setIdEstadoConvenioT(String idEstadoConvenioT) {
        this.idEstadoConvenioT = idEstadoConvenioT;
    }

    public TbConveniosSuministro getTbConveniosSuministro() {
        return tbConveniosSuministro;
    }

    public void setTbConveniosSuministro(TbConveniosSuministro tbConveniosSuministro) {
        this.tbConveniosSuministro = tbConveniosSuministro;
    }

    public Date getFechaTermino() {
        return fechaTermino;
    }

    public void setFechaTermino(Date fechaTermino) {
        this.fechaTermino = fechaTermino;
    }

    public String getIdMotivoAnulacionConvenioT() {
        return idMotivoAnulacionConvenioT;
    }

    public void setIdMotivoAnulacionConvenioT(String idMotivoAnulacionConvenioT) {
        this.idMotivoAnulacionConvenioT = idMotivoAnulacionConvenioT;
    }

    public String getObservacionesAnulacionConvenio() {
        return observacionesAnulacionConvenio;
    }

    public void setObservacionesAnulacionConvenio(String observacionesAnulacionConvenio) {
        this.observacionesAnulacionConvenio = observacionesAnulacionConvenio;
    }

    @XmlTransient
    public Collection<TbConvenioCuotas> getTbConvenioCuotasCollection() {
        return tbConvenioCuotasCollection;
    }

    public void setTbConvenioCuotasCollection(Collection<TbConvenioCuotas> tbConvenioCuotasCollection) {
        this.tbConvenioCuotasCollection = tbConvenioCuotasCollection;
    }

    @XmlTransient
    public Collection<TbHistoricoFacturacion> getTbHistoricoFacturacionCollection() {
        return tbHistoricoFacturacionCollection;
    }

    public void setTbHistoricoFacturacionCollection(Collection<TbHistoricoFacturacion> tbHistoricoFacturacionCollection) {
        this.tbHistoricoFacturacionCollection = tbHistoricoFacturacionCollection;
    }

    @XmlTransient
    public Collection<TbCuentaCorrienteDetalle> getTbCuentaCorrienteDetalleCollection() {
        return tbCuentaCorrienteDetalleCollection;
    }

    public void setTbCuentaCorrienteDetalleCollection(Collection<TbCuentaCorrienteDetalle> tbCuentaCorrienteDetalleCollection) {
        this.tbCuentaCorrienteDetalleCollection = tbCuentaCorrienteDetalleCollection;
    }

    @XmlTransient
    public Collection<TbConvenioRecibos> getTbConvenioRecibosCollection() {
        return tbConvenioRecibosCollection;
    }

    public void setTbConvenioRecibosCollection(Collection<TbConvenioRecibos> tbConvenioRecibosCollection) {
        this.tbConvenioRecibosCollection = tbConvenioRecibosCollection;
    }

    @XmlTransient
    public Collection<TbNotaDetalleCargos> getTbNotaDetalleCargosCollection() {
        return tbNotaDetalleCargosCollection;
    }

    public void setTbNotaDetalleCargosCollection(Collection<TbNotaDetalleCargos> tbNotaDetalleCargosCollection) {
        this.tbNotaDetalleCargosCollection = tbNotaDetalleCargosCollection;
    }

    public Date getHoraCelebracion() {
        return horaCelebracion;
    }

    public void setHoraCelebracion(Date horaCelebracion) {
        this.horaCelebracion = horaCelebracion;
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

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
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

    public String getIdUsuarioAnulado() {
        return idUsuarioAnulado;
    }

    public void setIdUsuarioAnulado(String idUsuarioAnulado) {
        this.idUsuarioAnulado = idUsuarioAnulado;
    }

    public String getNombreUsuarioAnulado() {
        return nombreUsuarioAnulado;
    }

    public void setNombreUsuarioAnulado(String nombreUsuarioAnulado) {
        this.nombreUsuarioAnulado = nombreUsuarioAnulado;
    }

    public String getIdTipoSolicitanteConvenioT() {
        return idTipoSolicitanteConvenioT;
    }

    public void setIdTipoSolicitanteConvenioT(String idTipoSolicitanteConvenioT) {
        this.idTipoSolicitanteConvenioT = idTipoSolicitanteConvenioT;
    }

    public Long getIdCorrConveniosAnula() {
        return idCorrConveniosAnula;
    }

    public void setIdCorrConveniosAnula(Long idCorrConveniosAnula) {
        this.idCorrConveniosAnula = idCorrConveniosAnula;
    }

    public Integer getIdTipoPlataformaT() {
        return idTipoPlataformaT;
    }

    public void setIdTipoPlataformaT(Integer idTipoPlataformaT) {
        this.idTipoPlataformaT = idTipoPlataformaT;
    }
    
    public Integer getNumCuotas() {
        return numCuotas;
    }

    public void setNumCuotas(Integer numCuotas) {
        this.numCuotas = numCuotas;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean getFraccionamientoMasivo() {
        return fraccionamientoMasivo;
    }

    public void setFraccionamientoMasivo(boolean fraccionamientoMasivo) {
        this.fraccionamientoMasivo = fraccionamientoMasivo;
    }

    public String getIdUsuarioAgregacionRecibos() {
        return idUsuarioAgregacionRecibos;
    }

    public void setIdUsuarioAgregacionRecibos(String idUsuarioAgregacionRecibos) {
        this.idUsuarioAgregacionRecibos = idUsuarioAgregacionRecibos;
    }

    public String getNombreUsuarioAgregacionRecibos() {
        return nombreUsuarioAgregacionRecibos;
    }

    public void setNombreUsuarioAgregacionRecibos(String nombreUsuarioAgregacionRecibos) {
        this.nombreUsuarioAgregacionRecibos = nombreUsuarioAgregacionRecibos;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrConvenios != null ? idCorrConvenios.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbConvenio)) {
            return false;
        }
        TbConvenio other = (TbConvenio) object;
        if ((this.idCorrConvenios == null && other.idCorrConvenios != null) || (this.idCorrConvenios != null && !this.idCorrConvenios.equals(other.idCorrConvenios))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbConvenio{" + "idCorrConvenios=" + idCorrConvenios + ", fechaCelebracion=" + fechaCelebracion + ", idTipoConvenioT=" + idTipoConvenioT + ", idEstadoConvenioT=" + idEstadoConvenioT + ", fechaTermino=" + fechaTermino + ", idMotivoAnulacionConvenioT=" + idMotivoAnulacionConvenioT + ", observacionesAnulacionConvenio=" + observacionesAnulacionConvenio + ", idCorrConvenioEncargatura=" + idCorrConvenioEncargatura + '}';
    }
}
