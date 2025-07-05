/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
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
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_nota_cobranza")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbNotaCobranza.findAll", query = "SELECT t FROM TbNotaCobranza t"),
    @NamedQuery(name = "TbNotaCobranza.findByIdCorrNcob", query = "SELECT t FROM TbNotaCobranza t WHERE t.idCorrNcob = :idCorrNcob"),
    @NamedQuery(name = "TbNotaCobranza.findByNcobSerie", query = "SELECT t FROM TbNotaCobranza t WHERE t.ncobSerie = :ncobSerie"),
    @NamedQuery(name = "TbNotaCobranza.findByNcobCodigo", query = "SELECT t FROM TbNotaCobranza t WHERE t.ncobCodigo = :ncobCodigo"),
    @NamedQuery(name = "TbNotaCobranza.findByNcobVerificacion", query = "SELECT t FROM TbNotaCobranza t WHERE t.ncobVerificacion = :ncobVerificacion"),
    @NamedQuery(name = "TbNotaCobranza.findByIdEstadoReciboT", query = "SELECT t FROM TbNotaCobranza t WHERE t.idEstadoReciboT = :idEstadoReciboT"),
    @NamedQuery(name = "TbNotaCobranza.findByFechaEmision", query = "SELECT t FROM TbNotaCobranza t WHERE t.fechaEmision = :fechaEmision"),
    @NamedQuery(name = "TbNotaCobranza.findByFechaCancelado", query = "SELECT t FROM TbNotaCobranza t WHERE t.fechaCancelado = :fechaCancelado"),
    @NamedQuery(name = "TbNotaCobranza.findByTotalPendiente", query = "SELECT t FROM TbNotaCobranza t WHERE t.totalPendiente = :totalPendiente"),
    @NamedQuery(name = "TbNotaCobranza.findByRedondeo", query = "SELECT t FROM TbNotaCobranza t WHERE t.redondeo = :redondeo"),
    @NamedQuery(name = "TbNotaCobranza.findByIdTipoDocumentoT", query = "SELECT t FROM TbNotaCobranza t WHERE t.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbNotaCobranza.findByIdCliente", query = "SELECT t FROM TbNotaCobranza t WHERE t.idCliente = :idCliente"),
    @NamedQuery(name = "TbNotaCobranza.findByNombreCompletoCliente", query = "SELECT t FROM TbNotaCobranza t WHERE t.nombreCompletoCliente = :nombreCompletoCliente"),
    @NamedQuery(name = "TbNotaCobranza.findByIdProvinciaCancelado", query = "SELECT t FROM TbNotaCobranza t WHERE t.idProvinciaCancelado = :idProvinciaCancelado"),
    @NamedQuery(name = "TbNotaCobranza.findByIdDistritoCancelado", query = "SELECT t FROM TbNotaCobranza t WHERE t.idDistritoCancelado = :idDistritoCancelado"),
    @NamedQuery(name = "TbNotaCobranza.findByFlagEnConvenio", query = "SELECT t FROM TbNotaCobranza t WHERE t.flagEnConvenio = :flagEnConvenio"),
    @NamedQuery(name = "TbNotaCobranza.findByIdUsuarioFacturacion", query = "SELECT t FROM TbNotaCobranza t WHERE t.idUsuarioFacturacion = :idUsuarioFacturacion"),
    @NamedQuery(name = "TbNotaCobranza.findByIdUsuarioPago", query = "SELECT t FROM TbNotaCobranza t WHERE t.idUsuarioPago = :idUsuarioPago"),
    @NamedQuery(name = "TbNotaCobranza.findByIdProvincia", query = "SELECT t FROM TbNotaCobranza t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbNotaCobranza.findByIdDistrito", query = "SELECT t FROM TbNotaCobranza t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbNotaCobranza.findByIdCorrTipoPagoRecibo", query = "SELECT t FROM TbNotaCobranza t WHERE t.idCorrTipoPagoRecibo = :idCorrTipoPagoRecibo"),
    @NamedQuery(name = "TbNotaCobranza.findByFechaRegistroPago", query = "SELECT t FROM TbNotaCobranza t WHERE t.fechaRegistroPago = :fechaRegistroPago"),
    @NamedQuery(name = "TbNotaCobranza.findByNumInscripcion", query = "SELECT t FROM TbNotaCobranza t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbNotaCobranza.findByFlagJudicial", query = "SELECT t FROM TbNotaCobranza t WHERE t.flagJudicial = :flagJudicial"),
    @NamedQuery(name = "TbNotaCobranza.findByFlagSaneado", query = "SELECT t FROM TbNotaCobranza t WHERE t.flagSaneado = :flagSaneado"),
    @NamedQuery(name = "TbNotaCobranza.findByIdConcepto", query = "SELECT t FROM TbNotaCobranza t WHERE t.idConcepto = :idConcepto"),
    @NamedQuery(name = "TbNotaCobranza.findByDescripcionConcepto", query = "SELECT t FROM TbNotaCobranza t WHERE t.descripcionConcepto = :descripcionConcepto"),
    @NamedQuery(name = "TbNotaCobranza.findByIdTipoOrigenNotaCobranzaT", query = "SELECT t FROM TbNotaCobranza t WHERE t.idTipoOrigenNotaCobranzaT = :idTipoOrigenNotaCobranzaT")})
public class TbNotaCobranza implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id   
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbNotaCobranza")
    @SequenceGenerator(name = "myGeneradorTbNotaCobranza", sequenceName = "se_corr_ncob", allocationSize = 1)
    @Column(name = "id_corr_ncob")
    private Long idCorrNcob;
    @Basic(optional = false)
    @Column(name = "ncob_serie")
    private String ncobSerie;
    @Basic(optional = false)
    @Column(name = "ncob_codigo")
    private String ncobCodigo;
    @Basic(optional = false)
    @Column(name = "ncob_verificacion")
    private String ncobVerificacion;
    @Basic(optional = false)
    @Column(name = "id_estado_recibo_t")
    private short idEstadoReciboT;
    @Basic(optional = false)
    @Column(name = "fecha_emision")
    @Temporal(TemporalType.DATE)
    private Date fechaEmision;
    @Column(name = "fecha_cancelado")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCancelado;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "total_pendiente")
    private BigDecimal totalPendiente;
    @Basic(optional = false)
    @Column(name = "redondeo")
    private BigDecimal redondeo;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Basic(optional = false)
    @Column(name = "id_cliente")
    private String idCliente;
    @Basic(optional = false)
    @Column(name = "nombre_completo_cliente")
    private String nombreCompletoCliente;
    @Column(name = "id_provincia_cancelado")
    private Integer idProvinciaCancelado;
    @Column(name = "id_distrito_cancelado")
    private Integer idDistritoCancelado;
    @Basic(optional = false)
    @Column(name = "flag_en_convenio")
    private boolean flagEnConvenio;
    @Basic(optional = false)
    @Column(name = "id_usuario_facturacion")
    private String idUsuarioFacturacion;
    @Column(name = "id_usuario_pago")
    private String idUsuarioPago;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Column(name = "id_corr_tipo_pago_recibo")
    private Integer idCorrTipoPagoRecibo;
    @Column(name = "fecha_registro_pago")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistroPago;
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Basic(optional = false)
    @Column(name = "flag_judicial")
    private boolean flagJudicial;
    @Basic(optional = false)
    @Column(name = "flag_saneado")
    private boolean flagSaneado;
    @Basic(optional = false)
    @Column(name = "id_concepto")
    private int idConcepto;
    @Basic(optional = false)
    @Column(name = "descripcion_concepto")
    private String descripcionConcepto;
    @Basic(optional = false)
    @Column(name = "id_tipo_origen_nota_cobranza_t")
    private String idTipoOrigenNotaCobranzaT;
    @Basic(optional = false)
    @Column(name = "direccion_completa")
    private String direccionCompleta;
    @Column(name = "observacion")
    private String observacion;
    @OneToMany(mappedBy = "tbNotaCobranza")
    private Collection<TbConvenioRecibos> tbConvenioRecibosCollection;
    @OneToMany(mappedBy = "tbNotaCobranza")
    private Collection<TbCuentaCorrienteDetalle> tbCuentaCorrienteDetalleCollection;
    @Column(name = "id_corr_recfac")
    private Long idCorrRecfac;
    @Basic(optional = false)
    @Column(name = "flag_responsabilidad_pago")
    private boolean flagResponsabilidadPago;
    
    public TbNotaCobranza() {
    }

    public TbNotaCobranza(Long idCorrNcob) {
        this.idCorrNcob = idCorrNcob;
    }

    public TbNotaCobranza(Long idCorrNcob, String ncobSerie, String ncobCodigo, String ncobVerificacion, short idEstadoReciboT, Date fechaEmision, BigDecimal totalPendiente, BigDecimal redondeo, String idTipoDocumentoT, String idCliente, String nombreCompletoCliente, boolean flagEnConvenio, String idUsuarioFacturacion, int idProvincia, int idDistrito, boolean flagJudicial, boolean flagSaneado,int idConcepto, String descripcionConcepto, String idTipoOrigenNotaCobranzaT) {
        this.idCorrNcob = idCorrNcob;
        this.ncobSerie = ncobSerie;
        this.ncobCodigo = ncobCodigo;
        this.ncobVerificacion = ncobVerificacion;
        this.idEstadoReciboT = idEstadoReciboT;
        this.fechaEmision = fechaEmision;
        this.totalPendiente = totalPendiente;
        this.redondeo = redondeo;
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.idCliente = idCliente;
        this.nombreCompletoCliente = nombreCompletoCliente;
        this.flagEnConvenio = flagEnConvenio;
        this.idUsuarioFacturacion = idUsuarioFacturacion;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.flagJudicial = flagJudicial;
        this.flagSaneado = flagSaneado;
        this.idConcepto = idConcepto;
        this.descripcionConcepto = descripcionConcepto;
        this.idTipoOrigenNotaCobranzaT = idTipoOrigenNotaCobranzaT;
    }

    public Long getIdCorrNcob() {
        return idCorrNcob;
    }

    public void setIdCorrNcob(Long idCorrNcob) {
        this.idCorrNcob = idCorrNcob;
    }

    public String getNcobSerie() {
        return ncobSerie;
    }

    public void setNcobSerie(String ncobSerie) {
        this.ncobSerie = ncobSerie;
    }

    public String getNcobCodigo() {
        return ncobCodigo;
    }

    public void setNcobCodigo(String ncobCodigo) {
        this.ncobCodigo = ncobCodigo;
    }

    public String getNcobVerificacion() {
        return ncobVerificacion;
    }

    public void setNcobVerificacion(String ncobVerificacion) {
        this.ncobVerificacion = ncobVerificacion;
    }

    public short getIdEstadoReciboT() {
        return idEstadoReciboT;
    }

    public void setIdEstadoReciboT(short idEstadoReciboT) {
        this.idEstadoReciboT = idEstadoReciboT;
    }

    public Date getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public Date getFechaCancelado() {
        return fechaCancelado;
    }

    public void setFechaCancelado(Date fechaCancelado) {
        this.fechaCancelado = fechaCancelado;
    }

    public BigDecimal getTotalPendiente() {
        return totalPendiente;
    }

    public void setTotalPendiente(BigDecimal totalPendiente) {
        this.totalPendiente = totalPendiente;
    }

    public BigDecimal getRedondeo() {
        return redondeo;
    }

    public void setRedondeo(BigDecimal redondeo) {
        this.redondeo = redondeo;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombreCompletoCliente() {
        return nombreCompletoCliente;
    }

    public void setNombreCompletoCliente(String nombreCompletoCliente) {
        this.nombreCompletoCliente = nombreCompletoCliente;
    }

    public Integer getIdProvinciaCancelado() {
        return idProvinciaCancelado;
    }

    public void setIdProvinciaCancelado(Integer idProvinciaCancelado) {
        this.idProvinciaCancelado = idProvinciaCancelado;
    }

    public Integer getIdDistritoCancelado() {
        return idDistritoCancelado;
    }

    public void setIdDistritoCancelado(Integer idDistritoCancelado) {
        this.idDistritoCancelado = idDistritoCancelado;
    }
    
    public boolean getFlagEnConvenio() {
        return flagEnConvenio;
    }

    public void setFlagEnConvenio(boolean flagEnConvenio) {
        this.flagEnConvenio = flagEnConvenio;
    }
    
    public String getIdUsuarioFacturacion() {
        return idUsuarioFacturacion;
    }

    public void setIdUsuarioFacturacion(String idUsuarioFacturacion) {
        this.idUsuarioFacturacion = idUsuarioFacturacion;
    }

    public String getIdUsuarioPago() {
        return idUsuarioPago;
    }

    public void setIdUsuarioPago(String idUsuarioPago) {
        this.idUsuarioPago = idUsuarioPago;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Integer getIdCorrTipoPagoRecibo() {
        return idCorrTipoPagoRecibo;
    }

    public void setIdCorrTipoPagoRecibo(Integer idCorrTipoPagoRecibo) {
        this.idCorrTipoPagoRecibo = idCorrTipoPagoRecibo;
    }

    public Date getFechaRegistroPago() {
        return fechaRegistroPago;
    }

    public void setFechaRegistroPago(Date fechaRegistroPago) {
        this.fechaRegistroPago = fechaRegistroPago;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public boolean getFlagJudicial() {
        return flagJudicial;
    }

    public void setFlagJudicial(boolean flagJudicial) {
        this.flagJudicial = flagJudicial;
    }

    public boolean getFlagSaneado() {
        return flagSaneado;
    }

    public void setFlagSaneado(boolean flagSaneado) {
        this.flagSaneado = flagSaneado;
    }
    
    public int getIdConcepto() {
        return idConcepto;
    }

    public void setIdConcepto(int idConcepto) {
        this.idConcepto = idConcepto;
    }

    public String getDescripcionConcepto() {
        return descripcionConcepto;
    }

    public void setDescripcionConcepto(String descripcionConcepto) {
        this.descripcionConcepto = descripcionConcepto;
    }

    public String getIdTipoOrigenNotaCobranzaT() {
        return idTipoOrigenNotaCobranzaT;
    }

    public void setIdTipoOrigenNotaCobranzaT(String idTipoOrigenNotaCobranzaT) {
        this.idTipoOrigenNotaCobranzaT = idTipoOrigenNotaCobranzaT;
    }
    @XmlTransient
    public Collection<TbConvenioRecibos> getTbConvenioRecibosCollection() {
        return tbConvenioRecibosCollection;
    }

    public void setTbConvenioRecibosCollection(Collection<TbConvenioRecibos> tbConvenioRecibosCollection) {
        this.tbConvenioRecibosCollection = tbConvenioRecibosCollection;
    }
    
    public Collection<TbCuentaCorrienteDetalle> getTbCuentaCorrienteDetalleCollection() {
        return tbCuentaCorrienteDetalleCollection;
    }

    public void setTbCuentaCorrienteDetalleCollection(Collection<TbCuentaCorrienteDetalle> tbCuentaCorrienteDetalleCollection) {
        this.tbCuentaCorrienteDetalleCollection = tbCuentaCorrienteDetalleCollection;
    }

    public String getDireccionCompleta() {
        return direccionCompleta;
    }

    public void setDireccionCompleta(String direccionCompleta) {
        this.direccionCompleta = direccionCompleta;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Long getIdCorrRecfac() {
        return idCorrRecfac;
    }

    public void setIdCorrRecfac(Long idCorrRecfac) {
        this.idCorrRecfac = idCorrRecfac;
    }
    
    public boolean getFlagResponsabilidadPago() {
        return flagResponsabilidadPago;
    }

    public void setFlagResponsabilidadPago(boolean flagResponsabilidadPago) {
        this.flagResponsabilidadPago = flagResponsabilidadPago;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrNcob != null ? idCorrNcob.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbNotaCobranza)) {
            return false;
        }
        TbNotaCobranza other = (TbNotaCobranza) object;
        if ((this.idCorrNcob == null && other.idCorrNcob != null) || (this.idCorrNcob != null && !this.idCorrNcob.equals(other.idCorrNcob))) {
            return false;
        }
        return true;
    }   

    @Override
    public String toString() {
        return "TbNotaCobranza{" + "idCorrNcob=" + idCorrNcob + ", ncobSerie=" + ncobSerie + ", ncobCodigo=" + ncobCodigo + ", ncobVerificacion=" + ncobVerificacion + ", idEstadoReciboT=" + idEstadoReciboT + ", fechaEmision=" + fechaEmision + ", fechaCancelado=" + fechaCancelado + ", totalPendiente=" + totalPendiente + ", redondeo=" + redondeo + ", idTipoDocumentoT=" + idTipoDocumentoT + ", idCliente=" + idCliente + ", nombreCompletoCliente=" + nombreCompletoCliente + ", idProvinciaCancelado=" + idProvinciaCancelado + ", idDistritoCancelado=" + idDistritoCancelado + ", flagEnConvenio=" + flagEnConvenio + ", idUsuarioFacturacion=" + idUsuarioFacturacion + ", idUsuarioPago=" + idUsuarioPago + ", idProvincia=" + idProvincia + ", idDistrito=" + idDistrito + ", idCorrTipoPagoRecibo=" + idCorrTipoPagoRecibo + ", fechaRegistroPago=" + fechaRegistroPago + ", numInscripcion=" + numInscripcion + ", flagJudicial=" + flagJudicial + ", flagSaneado=" + flagSaneado + ", idConcepto=" + idConcepto + ", descripcionConcepto=" + descripcionConcepto + ", idTipoOrigenNotaCobranzaT=" + idTipoOrigenNotaCobranzaT + '}';
    }    
}
