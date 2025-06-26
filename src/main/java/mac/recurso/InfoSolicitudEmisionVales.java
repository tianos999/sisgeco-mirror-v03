/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.recurso;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import to.TO_ObjetoTipo;
import to.TO_ValeGuiaRemision;

/**
 *
 * @author pjatoche
 */
public class InfoSolicitudEmisionVales implements Serializable {

    private long numSolicitud;
    private long numCompraVale;
    private String nombreCompleto;
    private String numDocumentoSolicitante;
    private String descTipDocSolicitante;
    private String fechaSolicitud;
    private String descCategoria;
    private String idCategoria;
    private Long numInscripcion;
    private String idConceptoVenta;
    private String descConceptoVenta;
    private String idMotivoVenta;
    private String descMotivoVenta;
    private String idTipoPago;
    private String descTipoPago;
    private BigDecimal total;
    private BigDecimal cantidadCompra;
    private BigDecimal cantidadPendiente;
    private List<TO_ObjetoTipo> listaPozos;
    private String listaZonas;
    private String listaVias;
    private boolean necesitaDestino;
    private boolean existeSaldo;
    private String fecVencimientoVale;
    private int numDiasVencimientoVale;
    private String direccion;
    private String idTipoMedioDespachoT;
    private String placaCisterna;
    private Integer numZona;
    private Integer numVia;
    private String referencia;
    private TO_ValeGuiaRemision toGuiaRemision;
    

    public boolean isExisteSaldo() {
        return existeSaldo;
    }

    public void setExisteSaldo(boolean existeSaldo) {
        this.existeSaldo = existeSaldo;
    }

    public BigDecimal getCantidadCompra() {
        return cantidadCompra;
    }
    
    public void setDireccion(String direccion){
        this.direccion = direccion;
    }
    
    public String getDireccion(){
        return direccion;
    }

    public void setCantidadCompra(BigDecimal cantidadCompra) {
        this.cantidadCompra = cantidadCompra;
    }

    public BigDecimal getCantidadPendiente() {
        return cantidadPendiente;
    }

    public void setCantidadPendiente(BigDecimal cantidadPendiente) {
        this.cantidadPendiente = cantidadPendiente;
    }

    public String getDescCategoria() {
        return descCategoria;
    }

    public void setDescCategoria(String descCategoria) {
        this.descCategoria = descCategoria;
    }

    public String getDescConceptoVenta() {
        return descConceptoVenta;
    }

    public void setDescConceptoVenta(String descConceptoVenta) {
        this.descConceptoVenta = descConceptoVenta;
    }

    public String getDescMotivoVenta() {
        return descMotivoVenta;
    }

    public void setDescMotivoVenta(String descMotivoVenta) {
        this.descMotivoVenta = descMotivoVenta;
    }

    public String getDescTipoPago() {
        return descTipoPago;
    }

    public void setDescTipoPago(String descTipoPago) {
        this.descTipoPago = descTipoPago;
    }

    public String getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(String fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public String getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(String idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getIdConceptoVenta() {
        return idConceptoVenta;
    }

    public void setIdConceptoVenta(String idConceptoVenta) {
        this.idConceptoVenta = idConceptoVenta;
    }

    public String getIdMotivoVenta() {
        return idMotivoVenta;
    }

    public void setIdMotivoVenta(String idMotivoVenta) {
        this.idMotivoVenta = idMotivoVenta;
    }

    public String getIdTipoPago() {
        return idTipoPago;
    }

    public void setIdTipoPago(String idTipoPago) {
        this.idTipoPago = idTipoPago;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public String getNumDocumentoSolicitante() {
        return numDocumentoSolicitante;
    }

    public void setNumDocumentoSolicitante(String numDocumentoSolicitante) {
        this.numDocumentoSolicitante = numDocumentoSolicitante;
    }

    public List<TO_ObjetoTipo> getListaPozos() {
        return listaPozos;
    }

    public void setListaPozos(List<TO_ObjetoTipo> listaPozos) {
        this.listaPozos = listaPozos;
    }

    public long getNumCompraVale() {
        return numCompraVale;
    }

    public void setNumCompraVale(long numCompraVale) {
        this.numCompraVale = numCompraVale;
    }

    public String getListaVias() {
        return listaVias;
    }

    public void setListaVias(String listaVias) {
        this.listaVias = listaVias;
    }

    public String getListaZonas() {
        return listaZonas;
    }

    public void setListaZonas(String listaZonas) {
        this.listaZonas = listaZonas;
    }

    public boolean isNecesitaDestino() {
        return necesitaDestino;
    }

    public void setNecesitaDestino(boolean necesitaDestino) {
        this.necesitaDestino = necesitaDestino;
    }

    public String getFecVencimientoVale() {
        return fecVencimientoVale;
    }

    public void setFecVencimientoVale(String fecVencimientoVale) {
        this.fecVencimientoVale = fecVencimientoVale;
    }

    public int getNumDiasVencimientoVale() {
        return numDiasVencimientoVale;
    }

    public void setNumDiasVencimientoVale(int numDiasVencimientoVale) {
        this.numDiasVencimientoVale = numDiasVencimientoVale;
    }

    public String getDescTipDocSolicitante() {
        return descTipDocSolicitante;
    }

    public void setDescTipDocSolicitante(String descTipDocSolicitante) {
        this.descTipDocSolicitante = descTipDocSolicitante;
    }

    public TO_ValeGuiaRemision getToGuiaRemision() {
        return toGuiaRemision;
    }

    public void setToGuiaRemision(TO_ValeGuiaRemision toGuiaRemision) {
        this.toGuiaRemision = toGuiaRemision;
    }

    public String getIdTipoMedioDespachoT() {
        return idTipoMedioDespachoT;
    }

    public void setIdTipoMedioDespachoT(String idTipoMedioDespachoT) {
        this.idTipoMedioDespachoT = idTipoMedioDespachoT;
    }

    public String getPlacaCisterna() {
        return placaCisterna;
    }

    public void setPlacaCisterna(String placaCisterna) {
        this.placaCisterna = placaCisterna;
    }

    public Integer getNumZona() {
        return numZona;
    }

    public void setNumZona(Integer numZona) {
        this.numZona = numZona;
    }

    public Integer getNumVia() {
        return numVia;
    }

    public void setNumVia(Integer numVia) {
        this.numVia = numVia;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }
    
}
