/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import comercial.entity.TbCheque;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author pjatoche
 */
public class PagoRecibo implements Serializable {

    private Long idCorr;
    private String codigoRecibo;
    private String serie;
    private String codigo;
    private String verficacion;
    private int idTipoPagoT;
    private BigDecimal montoEntregado;
    private BigDecimal montoVuelto;
    private Integer idTipoDocumentoSustento;
    private Integer periodoMes;
    private Integer periodoAnio;
    private Long num_inscripcion;
    private BigDecimal totalAPagar;
    private BigDecimal montoRedondeo;
    private Long numOperacionPos;
    private String codCheque;
    private TbCheque tbCheque;
    private List<RecaudacionDiariaSustento> listaDetallesRecaudacion;
    private Long idCorrTicket;
    private Long idCorrRecFac;
    private Integer cantidadDocumentosPago;
    private Integer idMedioPagoT;
    private Boolean flagRegularizarPago;
    private String dniRecaudador;
    private String motivoRegularizacion;
    
    public PagoRecibo() {
    }

    public PagoRecibo(String codigoRecibo, String serie, String codigo, String verficacion, int idTipoPagoT, BigDecimal montoEntregado, BigDecimal montoVuelto, Integer idTipoDocumentoSustento) {
        this.codigoRecibo = codigoRecibo;
        this.serie = serie;
        this.codigo = codigo;
        this.verficacion = verficacion;
        this.idTipoPagoT = idTipoPagoT;
        this.montoEntregado = montoEntregado;
        this.montoVuelto = montoVuelto;
        this.idTipoDocumentoSustento = idTipoDocumentoSustento;
    }

    public PagoRecibo(String serie, String codigo, String verficacion, int idTipoPagoT) {
        this.serie = serie;
        this.codigo = codigo;
        this.verficacion = verficacion;
        this.idTipoPagoT = idTipoPagoT;
    }

    public PagoRecibo(int idTipoPagoT) {
        this.idTipoPagoT = idTipoPagoT;
    }
    
    public PagoRecibo(Integer idMedioPagoT) {
        this.idMedioPagoT = idMedioPagoT;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getIdTipoPagoT() {
        return idTipoPagoT;
    }

    public void setIdTipoPagoT(int idTipoPagoT) {
        this.idTipoPagoT = idTipoPagoT;
    }

    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public String getVerficacion() {
        return verficacion;
    }

    public void setVerficacion(String verficacion) {
        this.verficacion = verficacion;
    }

    public String getCodigoRecibo() {
        return codigoRecibo;
    }

    public void setCodigoRecibo(String codigoRecibo) {
        this.codigoRecibo = codigoRecibo;
    }

    public BigDecimal getMontoEntregado() {
        return montoEntregado;
    }

    public void setMontoEntregado(BigDecimal montoEntregado) {
        this.montoEntregado = montoEntregado;
    }

    public BigDecimal getMontoVuelto() {
        return montoVuelto;
    }

    public void setMontoVuelto(BigDecimal montoVuelto) {
        this.montoVuelto = montoVuelto;
    }

    public void setIdTipoDocumentoSustento(Integer idTipoDocumentoSustento) {
        this.idTipoDocumentoSustento = idTipoDocumentoSustento;
    }

    public Integer getIdTipoDocumentoSustento() {
        return idTipoDocumentoSustento;
    }

    public Integer getPeriodoAnio() {
        return periodoAnio;
    }

    public void setPeriodoAnio(Integer periodoAnio) {
        this.periodoAnio = periodoAnio;
    }

    public Integer getPeriodoMes() {
        return periodoMes;
    }

    public void setPeriodoMes(Integer periodoMes) {
        this.periodoMes = periodoMes;
    }

    public void setNum_inscripcion(Long num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }

    public Long getNum_inscripcion() {
        return num_inscripcion;
    }

    public BigDecimal getTotalAPagar() {
        return totalAPagar;
    }

    public void setTotalAPagar(BigDecimal totalAPagar) {
        this.totalAPagar = totalAPagar;
    }

    public BigDecimal getMontoRedondeo() {
        return montoRedondeo;
    }

    public void setMontoRedondeo(BigDecimal montoRedondeo) {
        this.montoRedondeo = montoRedondeo;
    }
    
    public void setIdCorr(Long idCorr) {
        this.idCorr = idCorr;
    }

    public Long getIdCorr() {
        return idCorr;
    }

    public Long getNumOperacionPos() {
        return numOperacionPos;
    }

    public void setNumOperacionPos(Long numOperacionPos) {
        this.numOperacionPos = numOperacionPos;
    }

    public String getCodCheque() {
        return codCheque;
    }

    public void setCodCheque(String codCheque) {
        this.codCheque = codCheque;
    }

    public TbCheque getTbCheque() {
        return tbCheque;
    }

    public void setTbCheque(TbCheque tbCheque) {
        this.tbCheque = tbCheque;
    }

    public List<RecaudacionDiariaSustento> getListaDetallesRecaudacion() {
        return listaDetallesRecaudacion;
    }

    public void setListaDetallesRecaudacion(List<RecaudacionDiariaSustento> listaDetallesRecaudacion) {
        this.listaDetallesRecaudacion = listaDetallesRecaudacion;
    }

    public Long getIdCorrTicket() {
        return idCorrTicket;
    }

    public void setIdCorrTicket(Long idCorrTicket) {
        this.idCorrTicket = idCorrTicket;
    }

    public Long getIdCorrRecFac() {
        return idCorrRecFac;
    }

    public void setIdCorrRecFac(Long idCorrRecFac) {
        this.idCorrRecFac = idCorrRecFac;
    }

    public Integer getCantidadDocumentosPago() {
        return cantidadDocumentosPago;
    }

    public void setCantidadDocumentosPago(Integer cantidadDocumentosPago) {
        this.cantidadDocumentosPago = cantidadDocumentosPago;
    }

    public Integer getIdMedioPagoT() {
        return idMedioPagoT;
    }

    public void setIdMedioPagoT(Integer idMedioPagoT) {
        this.idMedioPagoT = idMedioPagoT;
    }

    public Boolean getFlagRegularizarPago() {
        return flagRegularizarPago;
    }

    public void setFlagRegularizarPago(Boolean flagRegularizarPago) {
        this.flagRegularizarPago = flagRegularizarPago;
    }

    public String getDniRecaudador() {
        return dniRecaudador;
    }

    public void setDniRecaudador(String dniRecaudador) {
        this.dniRecaudador = dniRecaudador;
    }

    public String getMotivoRegularizacion() {
        return motivoRegularizacion;
    }

    public void setMotivoRegularizacion(String motivoRegularizacion) {
        this.motivoRegularizacion = motivoRegularizacion;
    }

    @Override
    public String toString() {
        return "PagoRecibo{" + "idCorr=" + idCorr + ", codigoRecibo=" + codigoRecibo + ", serie=" + serie + ", codigo=" + codigo + ", verficacion=" + verficacion + ", idTipoPagoT=" + idTipoPagoT + ", montoEntregado=" + montoEntregado + ", montoVuelto=" + montoVuelto + ", idTipoDocumentoSustento=" + idTipoDocumentoSustento + ", periodoMes=" + periodoMes + ", periodoAnio=" + periodoAnio + ", num_inscripcion=" + num_inscripcion + ", totalAPagar=" + totalAPagar + ", montoRedondeo=" + montoRedondeo + ", numOperacionPos=" + numOperacionPos + ", codCheque=" + codCheque + ", tbCheque=" + tbCheque + ", listaDetallesRecaudacion=" + listaDetallesRecaudacion + ", idCorrTicket=" + idCorrTicket + ", idCorrRecFac=" + idCorrRecFac + ", cantidadDocumentosPago=" + cantidadDocumentosPago + ", idMedioPagoT=" + idMedioPagoT + '}';
    }    
    
}
