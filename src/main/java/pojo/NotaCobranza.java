/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;


import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author Pojo con mismos atributos de TbNotaCobranza, servira de base para generar registros
 */
public class NotaCobranza implements Serializable{
    
    private Long idCorrNcob;    
    private String ncobSerie;   
    private String ncobCodigo;   
    private String ncobVerificacion;
    private short idEstadoReciboT;
    private Date fechaEmision;
    private String fechaEmisionNC;
    private Date fechaCancelado;
    private BigDecimal totalPendiente;
    private BigDecimal redondeo;
    private String idTipoDocumentoT;
    private String idCliente;
    private String nombreCompletoCliente;
    private Integer idProvinciaCancelado;
    private Integer idDistritoCancelado;
    private boolean flagEnConvenio;
    private String idUsuarioFacturacion;
    private String idUsuarioPago;
    private int idProvincia;
    private int idDistrito;
    private Integer idCorrTipoPagoRecibo;    
    private Date fechaRegistroPago;
    private Long numInscripcion;
    private boolean flagJudicial;
    private boolean flagSaneado;
    private long idConcepto;
    private String descripcionConcepto;
    private String idTipoOrigenNotaCobranzaT; 
    private String direccionCompleta;
    private String observacion;
    private Long IdCorrRecFac;
    private String mensaje;
    //private Collection<TbConvenioRecibos> tbConvenioRecibosCollection;
    
    public NotaCobranza() {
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

    public String getFechaEmisionNC() {
        return fechaEmisionNC;
    }

    public void setFechaEmisionNC(String fechaEmisionNC) {
        this.fechaEmisionNC = fechaEmisionNC;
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

    public boolean isFlagEnConvenio() {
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

    public boolean isFlagJudicial() {
        return flagJudicial;
    }

    public void setFlagJudicial(boolean flagJudicial) {
        this.flagJudicial = flagJudicial;
    }

    public boolean isFlagSaneado() {
        return flagSaneado;
    }

    public void setFlagSaneado(boolean flagSaneado) {
        this.flagSaneado = flagSaneado;
    }

    public long getIdConcepto() {
        return idConcepto;
    }

    public void setIdConcepto(long idConcepto) {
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

    public Long getIdCorrRecFac() {
        return IdCorrRecFac;
    }

    public void setIdCorrRecFac(Long IdCorrRecFac) {
        this.IdCorrRecFac = IdCorrRecFac;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
    
    @Override
    public String toString() {
        return "NotaCobranza{" + "idCorrNcob=" + idCorrNcob + ", ncobSerie=" + ncobSerie + ", ncobCodigo=" + ncobCodigo + ", ncobVerificacion=" + ncobVerificacion + ", idEstadoReciboT=" + idEstadoReciboT + ", fechaEmision=" + fechaEmision + ", fechaCancelado=" + fechaCancelado + ", totalPendiente=" + totalPendiente + ", redondeo=" + redondeo + ", idTipoDocumentoT=" + idTipoDocumentoT + ", idCliente=" + idCliente + ", nombreCompletoCliente=" + nombreCompletoCliente + ", idProvinciaCancelado=" + idProvinciaCancelado + ", idDistritoCancelado=" + idDistritoCancelado + ", flagEnConvenio=" + flagEnConvenio + ", idUsuarioFacturacion=" + idUsuarioFacturacion + ", idUsuarioPago=" + idUsuarioPago + ", idProvincia=" + idProvincia + ", idDistrito=" + idDistrito + ", idCorrTipoPagoRecibo=" + idCorrTipoPagoRecibo + ", fechaRegistroPago=" + fechaRegistroPago + ", numInscripcion=" + numInscripcion + ", flagJudicial=" + flagJudicial + ", flagSaneado=" + flagSaneado + ", idConcepto=" + idConcepto + ", descripcionConcepto=" + descripcionConcepto + ", idTipoOrigenNotaCobranzaT=" + idTipoOrigenNotaCobranzaT + '}';
    }        
    
}
