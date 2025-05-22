/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import to.TO_ComprobanteElectronico;

/**
 *
 * @author root
 */
public class PagoComprobanteElectronico implements Serializable {
    
    private String nroComprobante;
    private String fechaEmision;
    private String nombreCliente;
    private String tipoComprobante;
    private Long numInscripcion;
    private String direccion;
    private String aplicaDetraccion;
    private short idEstadoReciboT;
    private String fechaCancelado;
    private TO_ComprobanteElectronico comprobantePendiente;
    private List<TO_ComprobanteElectronico> listaComprobantesNotas;
    private BigDecimal totalAPagar;

    public String getNroComprobante() {
        return nroComprobante;
    }

    public void setNroComprobante(String nroComprobante) {
        this.nroComprobante = nroComprobante;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(String fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getAplicaDetraccion() {
        return aplicaDetraccion;
    }

    public short getIdEstadoReciboT() {
        return idEstadoReciboT;
    }

    public void setIdEstadoReciboT(short idEstadoReciboT) {
        this.idEstadoReciboT = idEstadoReciboT;
    }

    public String getFechaCancelado() {
        return fechaCancelado;
    }

    public void setFechaCancelado(String fechaCancelado) {
        this.fechaCancelado = fechaCancelado;
    }

    public void setAplicaDetraccion(String aplicaDetraccion) {
        this.aplicaDetraccion = aplicaDetraccion;
    }

    public TO_ComprobanteElectronico getComprobantePendiente() {
        return comprobantePendiente;
    }

    public void setComprobantePendiente(TO_ComprobanteElectronico comprobantePendiente) {
        this.comprobantePendiente = comprobantePendiente;
    }

    public List<TO_ComprobanteElectronico> getListaComprobantesNotas() {
        return listaComprobantesNotas;
    }

    public void setListaComprobantesNotas(List<TO_ComprobanteElectronico> listaComprobantesNotas) {
        this.listaComprobantesNotas = listaComprobantesNotas;
    }
    
    public String getTipoComprobante() {
        return tipoComprobante;
    }

    public void setTipoComprobante(String tipoComprobante) {
        this.tipoComprobante = tipoComprobante;
    }

    public BigDecimal getTotalAPagar() {
        return totalAPagar;
    }

    public void setTotalAPagar(BigDecimal totalAPagar) {
        this.totalAPagar = totalAPagar;
    }
    
}
