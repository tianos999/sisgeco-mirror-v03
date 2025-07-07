/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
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
import jakarta.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author cesar
 */
@Entity
@Table(name = "tb_predio_deudas_pendientes")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbPredioDeudasPendientes.findAll", query = "SELECT t FROM TbPredioDeudasPendientes t"),
    @NamedQuery(name = "TbPredioDeudasPendientes.findByIdCorrPredioDeudaSaneamiento", query = "SELECT t FROM TbPredioDeudasPendientes t WHERE t.idCorrPredioDeudaSaneamiento = :idCorrPredioDeudaSaneamiento"),
    @NamedQuery(name = "TbPredioDeudasPendientes.findByNumInscripcion", query = "SELECT t FROM TbPredioDeudasPendientes t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbPredioDeudasPendientes.findByIdTipoDocumentoT", query = "SELECT t FROM TbPredioDeudasPendientes t WHERE t.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbPredioDeudasPendientes.findByIdUsuario", query = "SELECT t FROM TbPredioDeudasPendientes t WHERE t.idUsuario = :idUsuario"),
    @NamedQuery(name = "TbPredioDeudasPendientes.findByFlagActiva", query = "SELECT t FROM TbPredioDeudasPendientes t WHERE t.flagActiva = :flagActiva"),
    @NamedQuery(name = "TbPredioDeudasPendientes.findByFechaRegistroDeuda", query = "SELECT t FROM TbPredioDeudasPendientes t WHERE t.fechaRegistroDeuda = :fechaRegistroDeuda"),
    @NamedQuery(name = "TbPredioDeudasPendientes.findByFechaResolucion", query = "SELECT t FROM TbPredioDeudasPendientes t WHERE t.fechaResolucion = :fechaResolucion"),
    @NamedQuery(name = "TbPredioDeudasPendientes.findByNombreCliente", query = "SELECT t FROM TbPredioDeudasPendientes t WHERE t.nombreCliente = :nombreCliente"),
    @NamedQuery(name = "TbPredioDeudasPendientes.findByIdProvincia", query = "SELECT t FROM TbPredioDeudasPendientes t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbPredioDeudasPendientes.findByIdDistrito", query = "SELECT t FROM TbPredioDeudasPendientes t WHERE t.idDistrito = :idDistrito")})
public class TbPredioDeudasPendientes implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_predio_deuda_saneamiento")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbPredioDeudasPendientes")
    @SequenceGenerator(name = "myGeneradorTbPredioDeudasPendientes", sequenceName = "se_corr_predio_deuda_saneamiento", allocationSize = 1)
    private Long idCorrPredioDeudaSaneamiento;
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private long numInscripcion;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Basic(optional = false)
    @Column(name = "id_usuario")
    private String idUsuario;
    @Basic(optional = false)
    @Column(name = "fecha_registro_deuda")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistroDeuda;
    @Basic(optional = false)
    @Column(name = "num_resolucion")
    private String numResolucion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto_deuda_original")
    private BigDecimal montoDeudaOriginal;
    @Basic(optional = false)
    @NotNull
    @Column(name = "monto_deuda")
    private BigDecimal montoDeuda;
    @Basic(optional = false)
    @Column(name = "flag_activa")
    private boolean flagActiva;
    @Basic(optional = false)
    @Column(name = "id_estado_deuda_t")
    private String idEstadoDeudaT;
    @Column(name = "fecha_resolucion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaResolucion;
    @Basic(optional = false)
    @Column(name = "nombre_cliente")
    private String nombreCliente;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @JoinColumn(name = "num_predio", referencedColumnName = "num_predio")
    @ManyToOne(optional = false)
    private TbPredio tbPredio;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbPredioDeudasPendientes")
    private Collection<TbPredioDeudasPendientesRecibos> tbPredioDeudasPendientesRecibosCollection;

    public TbPredioDeudasPendientes() {
    }

    public TbPredioDeudasPendientes(Long idCorrPredioDeudaSaneamiento) {
        this.idCorrPredioDeudaSaneamiento = idCorrPredioDeudaSaneamiento;
    }

    public TbPredioDeudasPendientes(Long idCorrPredioDeudaSaneamiento, long numInscripcion, String idTipoDocumentoT, String idUsuario, Date fechaRegistroDeuda, String numResolucion, BigDecimal montoDeudaOriginal, BigDecimal montoDeuda, boolean flagActiva, String idEstadoDeudaT, String nombreCliente, int idProvincia, int idDistrito) {
        this.idCorrPredioDeudaSaneamiento = idCorrPredioDeudaSaneamiento;
        this.numInscripcion = numInscripcion;
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.idUsuario = idUsuario;
        this.fechaRegistroDeuda = fechaRegistroDeuda;
        this.numResolucion = numResolucion;
        this.montoDeudaOriginal = montoDeudaOriginal;
        this.montoDeuda = montoDeuda;
        this.flagActiva = flagActiva;
        this.idEstadoDeudaT = idEstadoDeudaT;
        this.nombreCliente = nombreCliente;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
    }

    public BigDecimal getMontoDeuda() {
        return montoDeuda;
    }

    public void setMontoDeuda(BigDecimal montoDeuda) {
        this.montoDeuda = montoDeuda;
    }

    public Long getIdCorrPredioDeudaSaneamiento() {
        return idCorrPredioDeudaSaneamiento;
    }

    public void setIdCorrPredioDeudaSaneamiento(Long idCorrPredioDeudaSaneamiento) {
        this.idCorrPredioDeudaSaneamiento = idCorrPredioDeudaSaneamiento;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public boolean getFlagActiva() {
        return flagActiva;
    }

    public void setFlagActiva(boolean flagActiva) {
        this.flagActiva = flagActiva;
    }

    public Date getFechaRegistroDeuda() {
        return fechaRegistroDeuda;
    }

    public void setFechaRegistroDeuda(Date fechaRegistroDeuda) {
        this.fechaRegistroDeuda = fechaRegistroDeuda;
    }

    public Date getFechaResolucion() {
        return fechaResolucion;
    }

    public void setFechaResolucion(Date fechaResolucion) {
        this.fechaResolucion = fechaResolucion;
    }

    public TbPredio getTbPredio() {
        return tbPredio;
    }

    public void setTbPredio(TbPredio tbPredio) {
        this.tbPredio = tbPredio;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getIdEstadoDeudaT() {
        return idEstadoDeudaT;
    }

    public void setIdEstadoDeudaT(String idEstadoDeudaT) {
        this.idEstadoDeudaT = idEstadoDeudaT;
    }

    public BigDecimal getMontoDeudaOriginal() {
        return montoDeudaOriginal;
    }

    public void setMontoDeudaOriginal(BigDecimal montoDeudaOriginal) {
        this.montoDeudaOriginal = montoDeudaOriginal;
    }

    public String getNumResolucion() {
        return numResolucion;
    }

    public void setNumResolucion(String numResolucion) {
        this.numResolucion = numResolucion;
    }

    public void setTbPredioDeudasPendientesRecibosCollection(Collection<TbPredioDeudasPendientesRecibos> tbPredioDeudasPendientesRecibosCollection) {
        this.tbPredioDeudasPendientesRecibosCollection = tbPredioDeudasPendientesRecibosCollection;
    }

    public Collection<TbPredioDeudasPendientesRecibos> getTbPredioDeudasPendientesRecibosCollection() {
        return tbPredioDeudasPendientesRecibosCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrPredioDeudaSaneamiento != null ? idCorrPredioDeudaSaneamiento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbPredioDeudasPendientes)) {
            return false;
        }
        TbPredioDeudasPendientes other = (TbPredioDeudasPendientes) object;
        if ((this.idCorrPredioDeudaSaneamiento == null && other.idCorrPredioDeudaSaneamiento != null) || (this.idCorrPredioDeudaSaneamiento != null && !this.idCorrPredioDeudaSaneamiento.equals(other.idCorrPredioDeudaSaneamiento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "newpackage.TbPredioDeudasPendientes[ idCorrPredioDeudaSaneamiento=" + idCorrPredioDeudaSaneamiento + " ]";
    }
}
