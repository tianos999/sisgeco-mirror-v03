/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.math.BigDecimal;

/**
 *
 * @author pablojesus
 */
public class TO_ReciboFacturacion implements Comparable<TO_ReciboFacturacion> {

    private long idCorrRecFac;
    private long idCorrNota;
    private String codigoRecibo;
    private Integer tipoDocumentoPago;
    private String numSerie;
    private String numCodigo;
    private String numVerificacion;
    private String codigoNota;
    private String numSerieNota;
    private String numCodigoNota;
    private String numVerificacionNota;
    private String idEstadoReciboT;
    private String descEstadoReciboT;
    private String fechaEmision;
    private String fechaVencimiento;
    private String fechaCancelacion;
    private int mesFacturacion;
    private int anioFacturacion;
    private BigDecimal montoPendienteNota;
    private BigDecimal montoTotalNota;
    private BigDecimal montoPendiente;
    private BigDecimal montoTotal;
    private BigDecimal montoNoImponible;
    private BigDecimal igvCalculado;
    private Long corrConvenio;
    private Integer reciboPreferencia;
    private Integer volumenRefacturado;
    private Integer volumenFacturado;
    private boolean esColateral;
    private String periodoFacturacion;
    private String idEstadoOriginalReciboT;
    private String descEstadoOriginalReciboT;
    private String descTipoDocumentoSustentoT;
    private Boolean flagJudicial;
    private Long numInscripcion;
    private Integer idProvincia;
    private Integer idDistrito;
    private Boolean flagTieneCuotaFraccionamiento;
    
    public TO_ReciboFacturacion() {
    }

    public String getCodigoNota() {
        return codigoNota;
    }

    public void setCodigoNota(String codigoNota) {
        this.codigoNota = codigoNota;
    }

    public long getIdCorrNota() {
        return idCorrNota;
    }

    public void setIdCorrNota(long idCorrNota) {
        this.idCorrNota = idCorrNota;
    }

    public BigDecimal getMontoPendienteNota() {
        return montoPendienteNota;
    }

    public void setMontoPendienteNota(BigDecimal montoPendienteNota) {
        this.montoPendienteNota = montoPendienteNota;
    }

    public BigDecimal getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(BigDecimal montoTotal) {
        this.montoTotal = montoTotal;
    }

    public BigDecimal getMontoTotalNota() {
        return montoTotalNota;
    }

    public void setMontoTotalNota(BigDecimal montoTotalNota) {
        this.montoTotalNota = montoTotalNota;
    }

    public String getDescEstadoReciboT() {
        return descEstadoReciboT;
    }

    public void setDescEstadoReciboT(String descEstadoReciboT) {
        this.descEstadoReciboT = descEstadoReciboT;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public long getIdCorrRecFac() {
        return idCorrRecFac;
    }

    public void setIdCorrRecFac(long idCorrRecFac) {
        this.idCorrRecFac = idCorrRecFac;
    }

    public String getIdEstadoReciboT() {
        return idEstadoReciboT;
    }

    public void setIdEstadoReciboT(String idEstadoReciboT) {
        this.idEstadoReciboT = idEstadoReciboT;
    }

    public int getMesFacturacion() {
        return mesFacturacion;
    }

    public void setMesFacturacion(int mesFacturacion) {
        this.mesFacturacion = mesFacturacion;
    }

    public int getAnioFacturacion() {
        return anioFacturacion;
    }

    public void setAnioFacturacion(int anioFacturacion) {
        this.anioFacturacion = anioFacturacion;
    }

    public BigDecimal getMontoPendiente() {
        return montoPendiente;
    }

    public void setMontoPendiente(BigDecimal montoPendiente) {
        this.montoPendiente = montoPendiente;
    }

    public String getCodigoRecibo() {
        return codigoRecibo;
    }

    public void setCodigoRecibo(String codigoRecibo) {
        this.codigoRecibo = codigoRecibo;
    }

    public String getFechaCancelacion() {
        return fechaCancelacion;
    }

    public void setFechaCancelacion(String fechaCancelacion) {
        this.fechaCancelacion = fechaCancelacion;
    }

    public BigDecimal getIgvCalculado() {
        return igvCalculado;
    }

    public void setIgvCalculado(BigDecimal igvCalculado) {
        this.igvCalculado = igvCalculado;
    }

    public BigDecimal getMontoNoImponible() {
        return montoNoImponible;
    }

    public void setMontoNoImponible(BigDecimal montoNoImponible) {
        this.montoNoImponible = montoNoImponible;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(String fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public String getNumCodigo() {
        return numCodigo;
    }

    public void setNumCodigo(String numCodigo) {
        this.numCodigo = numCodigo;
    }

    public String getNumSerie() {
        return numSerie;
    }

    public void setNumSerie(String numSerie) {
        this.numSerie = numSerie;
    }

    public String getNumVerificacion() {
        return numVerificacion;
    }

    public void setNumVerificacion(String numVerificacion) {
        this.numVerificacion = numVerificacion;
    }

    public String getNumCodigoNota() {
        return numCodigoNota;
    }

    public void setNumCodigoNota(String numCodigoNota) {
        this.numCodigoNota = numCodigoNota;
    }

    public String getNumSerieNota() {
        return numSerieNota;
    }

    public void setNumSerieNota(String numSerieNota) {
        this.numSerieNota = numSerieNota;
    }

    public String getNumVerificacionNota() {
        return numVerificacionNota;
    }

    public void setNumVerificacionNota(String numVerificacionNota) {
        this.numVerificacionNota = numVerificacionNota;
    }

    public Long getCorrConvenio() {
        return corrConvenio;
    }

    public void setCorrConvenio(Long corrConvenio) {
        this.corrConvenio = corrConvenio;
    }

    public Integer getReciboPreferencia() {
        return reciboPreferencia;
    }

    public void setReciboPreferencia(Integer reciboPreferencia) {
        this.reciboPreferencia = reciboPreferencia;
    }

    public Integer getVolumenRefacturado() {
        return volumenRefacturado;
    }

    public void setVolumenRefacturado(Integer volumenRefacturado) {
        this.volumenRefacturado = volumenRefacturado;
    }

    public void setTipoDocumentoPago(Integer tipoDocumentoPago) {
        this.tipoDocumentoPago = tipoDocumentoPago;
    }

    public Integer getTipoDocumentoPago() {
        return tipoDocumentoPago;
    }

    public boolean isEsColateral() {
        return esColateral;
    }

    public void setEsColateral(boolean esColateral) {
        this.esColateral = esColateral;
    }

    public Integer getVolumenFacturado() {
        return volumenFacturado;
    }

    public void setVolumenFacturado(Integer volumenFacturado) {
        this.volumenFacturado = volumenFacturado;
    }

    public String getPeriodoFacturacion() {
        return periodoFacturacion;
    }

    public void setPeriodoFacturacion(String periodoFacturacion) {
        this.periodoFacturacion = periodoFacturacion;
    }

    public String getDescEstadoOriginalReciboT() {
        return descEstadoOriginalReciboT;
    }

    public void setDescEstadoOriginalReciboT(String descEstadoOriginalReciboT) {
        this.descEstadoOriginalReciboT = descEstadoOriginalReciboT;
    }

    public String getIdEstadoOriginalReciboT() {
        return idEstadoOriginalReciboT;
    }

    public void setIdEstadoOriginalReciboT(String idEstadoOriginalReciboT) {
        this.idEstadoOriginalReciboT = idEstadoOriginalReciboT;
    }

    public String getDescTipoDocumentoSustentoT() {
        return descTipoDocumentoSustentoT;
    }

    public void setDescTipoDocumentoSustentoT(String descTipoDocumentoSustentoT) {
        this.descTipoDocumentoSustentoT = descTipoDocumentoSustentoT;
    }

    public Boolean getFlagJudicial() {
        return flagJudicial;
    }

    public void setFlagJudicial(Boolean flagJudicial) {
        this.flagJudicial = flagJudicial;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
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

    public Boolean getFlagTieneCuotaFraccionamiento() {
        return flagTieneCuotaFraccionamiento;
    }

    public void setFlagTieneCuotaFraccionamiento(Boolean flagTieneCuotaFraccionamiento) {
        this.flagTieneCuotaFraccionamiento = flagTieneCuotaFraccionamiento;
    }
    
    @Override
    public int compareTo(TO_ReciboFacturacion o) {
        return (int) (this.idCorrRecFac - o.getIdCorrRecFac());
    }
}
