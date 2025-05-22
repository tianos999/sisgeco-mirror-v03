/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import comercial.helper.Parametro;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;

/**
 *
 * @author aandres
 */
public class DatosComprobantePagoElectronico implements Serializable {

    private String idTipoComprobante;
    private ArrayList<ServicioSolicitado> listaServicios;
    private String idTipoDocumentoCliente;
    private String idCliente;
    private String nombreCompletoCliente;
    private String direccionCliente;
    private String igvUtilizado;
    private int idUbigeo;
    private int idProvinciaGenera;
    private int idDistritoGenera;
    private String idTipoOperacion;
    private String idMotivoNota;
    private String descripcionMotivo;
    private BigDecimal redondeo;
    private BigDecimal igv;
    private BigDecimal total;
    private BigDecimal importe;
    private Long idComprobanteAfectado;
    private String idTipoDocCompAfectado;
    private Long numInscripcion;
    private Long numSolicitud;
    private Boolean esSujetoDetraccion;
    private Boolean esPagoCredito;
    private String fechaVencimiento;
    private ArrayList<CuotaPagoCredito> listaCuotas;

    public String getIdTipoComprobante() {
        return idTipoComprobante;
    }

    public void setIdTipoComprobante(String idTipoComprobante) {
        this.idTipoComprobante = idTipoComprobante;
    }

    public ArrayList<ServicioSolicitado> getListaServicios() {
        return listaServicios;
    }

    public void setListaServicios(ArrayList<ServicioSolicitado> listaServicios) {
        this.listaServicios = listaServicios;
    }

    public String getIdTipoDocumentoCliente() {
        return idTipoDocumentoCliente;
    }

    public void setIdTipoDocumentoCliente(String idTipoDocumentoCliente) {
        this.idTipoDocumentoCliente = idTipoDocumentoCliente;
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

    public String getDireccionCliente() {
        return direccionCliente;
    }

    public void setDireccionCliente(String direccionCliente) {
        this.direccionCliente = direccionCliente;
    }

    public int getIdUbigeo() {
        return idUbigeo;
    }

    public void setIdUbigeo(int idUbigeo) {
        this.idUbigeo = idUbigeo;
    }

    public int getIdProvinciaGenera() {
        return idProvinciaGenera;
    }

    public void setIdProvinciaGenera(int idProvinciaGenera) {
        this.idProvinciaGenera = idProvinciaGenera;
    }

    public int getIdDistritoGenera() {
        return idDistritoGenera;
    }

    public void setIdDistritoGenera(int idDistritoGenera) {
        this.idDistritoGenera = idDistritoGenera;
    }

    public BigDecimal getRedondeo() {
        return redondeo;
    }

    public void setRedondeo(BigDecimal redondeo) {
        this.redondeo = redondeo;
    }

    public BigDecimal getIgv() {
        return igv;
    }

    public void setIgv(BigDecimal igv) {
        this.igv = igv;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public BigDecimal getImporte() {
        return importe;
    }

    public void setImporte(BigDecimal importe) {
        this.importe = importe;
    }

    public String getIgvUtilizado() {
        return igvUtilizado;
    }

    public void setIgvUtilizado(String igvUtilizado) {
        this.igvUtilizado = igvUtilizado;
    }

    public Long getIdComprobanteAfectado() {
        return idComprobanteAfectado;
    }

    public void setIdComprobanteAfectado(Long idComprobanteAfectado) {
        this.idComprobanteAfectado = idComprobanteAfectado;
    }

    public String getIdTipoOperacion() {
        return idTipoOperacion;
    }

    public void setIdTipoOperacion(String idTipoOperacion) {
        this.idTipoOperacion = idTipoOperacion;
    }

    public String getIdMotivoNota() {
        return idMotivoNota;
    }

    public void setIdMotivoNota(String idMotivoNota) {
        this.idMotivoNota = idMotivoNota;
    }

    public String getDescripcionMotivo() {
        return descripcionMotivo;
    }

    public void setDescripcionMotivo(String descripcionMotivo) {
        this.descripcionMotivo = descripcionMotivo;
    }

    public String getIdTipoDocCompAfectado() {
        return idTipoDocCompAfectado;
    }

    public void setIdTipoDocCompAfectado(String idTipoDocCompAfectado) {
        this.idTipoDocCompAfectado = idTipoDocCompAfectado;
    }

    public Boolean esDocumAfectadoBoleta() {
        return Parametro.idTipoComprobanteFE_BOLETA_VENTA.getVal().equalsIgnoreCase(this.idTipoDocCompAfectado);
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public Boolean getEsSujetoDetraccion() {
        return esSujetoDetraccion;
    }

    public void setEsSujetoDetraccion(Boolean esSujetoDetraccion) {
        this.esSujetoDetraccion = esSujetoDetraccion;
    }

    public Boolean getEsPagoCredito() {
        return esPagoCredito;
    }

    public void setEsPagoCredito(Boolean esPagoCredito) {
        this.esPagoCredito = esPagoCredito;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public ArrayList<CuotaPagoCredito> getListaCuotas() {
        return listaCuotas;
    }

    public void setListaCuotas(ArrayList<CuotaPagoCredito> listaCuotas) {
        this.listaCuotas = listaCuotas;
    }

    @Override
    public String toString() {
        return "DatosComprobantePagoElectronico{" + "idTipoComprobante=" + idTipoComprobante + ", listaServicios=" + listaServicios + ", idTipoDocumentoCliente=" + idTipoDocumentoCliente + ", idCliente=" + idCliente + ", nombreCompletoCliente=" + nombreCompletoCliente + ", direccionCliente=" + direccionCliente + ", igvUtilizado=" + igvUtilizado + ", idUbigeo=" + idUbigeo + ", idProvinciaGenera=" + idProvinciaGenera + ", idDistritoGenera=" + idDistritoGenera + ", idTipoOperacion=" + idTipoOperacion + ", idMotivoNota=" + idMotivoNota + ", descripcionMotivo=" + descripcionMotivo + ", redondeo=" + redondeo + ", igv=" + igv + ", total=" + total + ", importe=" + importe + ", idComprobanteAfectado=" + idComprobanteAfectado + ", idTipoDocCompAfectado=" + idTipoDocCompAfectado + ", numInscripcion=" + numInscripcion + '}';
    }
}
