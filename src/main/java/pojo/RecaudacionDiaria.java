/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;

import comercial.entity.TbCierreCajero;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author USUARIO
 */
public class RecaudacionDiaria {
    
    private Long idCorrRecaudacionDiaria;
    private long idCorrOficinaRecaudacion;
    private Date fecha;
    private Date hora;
    private String dniRecaudador;
    private int idTipoDocumentoPagado;
    private int idTipoComprobante;
    private BigDecimal montoRecaudado;    
    private BigDecimal montoEntregado;    
    private BigDecimal montoVuelto;
    private String documentoSerie;
    private String documentoCodigo;
    private String documentoVerificacion;
    private Long numInscripcion;
    private boolean flagSaneamiento;
    private Long idCorrTicket;
    private Short idEntidadFinanciera;
    private String planillaEntidadFinanciera;
    private TbCierreCajero tbCierreCajero;
    private Integer idTipoPagoReciboT;
    private Long numeroOperacionPos;
    private Long idCorrCheque;
    private Integer idGrupoRecaudadorT;

    public RecaudacionDiaria() {
    }

    public Long getIdCorrRecaudacionDiaria() {
        return idCorrRecaudacionDiaria;
    }

    public void setIdCorrRecaudacionDiaria(Long idCorrRecaudacionDiaria) {
        this.idCorrRecaudacionDiaria = idCorrRecaudacionDiaria;
    }

    public long getIdCorrOficinaRecaudacion() {
        return idCorrOficinaRecaudacion;
    }

    public void setIdCorrOficinaRecaudacion(long idCorrOficinaRecaudacion) {
        this.idCorrOficinaRecaudacion = idCorrOficinaRecaudacion;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Date getHora() {
        return hora;
    }

    public void setHora(Date hora) {
        this.hora = hora;
    }

    public String getDniRecaudador() {
        return dniRecaudador;
    }

    public void setDniRecaudador(String dniRecaudador) {
        this.dniRecaudador = dniRecaudador;
    }

    public int getIdTipoDocumentoPagado() {
        return idTipoDocumentoPagado;
    }

    public void setIdTipoDocumentoPagado(int idTipoDocumentoPagado) {
        this.idTipoDocumentoPagado = idTipoDocumentoPagado;
    }

    public int getIdTipoComprobante() {
        return idTipoComprobante;
    }

    public void setIdTipoComprobante(int idTipoComprobante) {
        this.idTipoComprobante = idTipoComprobante;
    }

    public BigDecimal getMontoRecaudado() {
        return montoRecaudado;
    }

    public void setMontoRecaudado(BigDecimal montoRecaudado) {
        this.montoRecaudado = montoRecaudado;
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

    public String getDocumentoSerie() {
        return documentoSerie;
    }

    public void setDocumentoSerie(String documentoSerie) {
        this.documentoSerie = documentoSerie;
    }

    public String getDocumentoCodigo() {
        return documentoCodigo;
    }

    public void setDocumentoCodigo(String documentoCodigo) {
        this.documentoCodigo = documentoCodigo;
    }

    public String getDocumentoVerificacion() {
        return documentoVerificacion;
    }

    public void setDocumentoVerificacion(String documentoVerificacion) {
        this.documentoVerificacion = documentoVerificacion;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public boolean isFlagSaneamiento() {
        return flagSaneamiento;
    }

    public void setFlagSaneamiento(boolean flagSaneamiento) {
        this.flagSaneamiento = flagSaneamiento;
    }

    public Long getIdCorrTicket() {
        return idCorrTicket;
    }

    public void setIdCorrTicket(Long idCorrTicket) {
        this.idCorrTicket = idCorrTicket;
    }

    public Short getIdEntidadFinanciera() {
        return idEntidadFinanciera;
    }

    public void setIdEntidadFinanciera(Short idEntidadFinanciera) {
        this.idEntidadFinanciera = idEntidadFinanciera;
    }

    public String getPlanillaEntidadFinanciera() {
        return planillaEntidadFinanciera;
    }

    public void setPlanillaEntidadFinanciera(String planillaEntidadFinanciera) {
        this.planillaEntidadFinanciera = planillaEntidadFinanciera;
    }

    public TbCierreCajero getTbCierreCajero() {
        return tbCierreCajero;
    }

    public void setTbCierreCajero(TbCierreCajero tbCierreCajero) {
        this.tbCierreCajero = tbCierreCajero;
    }        

    public Integer getIdTipoPagoReciboT() {
        return idTipoPagoReciboT;
    }

    public void setIdTipoPagoReciboT(Integer idTipoPagoReciboT) {
        this.idTipoPagoReciboT = idTipoPagoReciboT;
    }    

    public Long getNumeroOperacionPos() {
        return numeroOperacionPos;
    }

    public void setNumeroOperacionPos(Long numeroOperacionPos) {
        this.numeroOperacionPos = numeroOperacionPos;
    }

    public Long getIdCorrCheque() {
        return idCorrCheque;
    }

    public void setIdCorrCheque(Long idCorrCheque) {
        this.idCorrCheque = idCorrCheque;
    }

    public Integer getIdGrupoRecaudadorT() {
        return idGrupoRecaudadorT;
    }

    public void setIdGrupoRecaudadorT(Integer idGrupoRecaudadorT) {
        this.idGrupoRecaudadorT = idGrupoRecaudadorT;
    }
       
}
