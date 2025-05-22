/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.math.BigDecimal;
import to.TO_ObjetoTipo;

/**
 *
 * @author pjatoche
 */
public class RecuperoVentaAgua {

    private long codigoVenta;
    private long numSolicitud;
    private String fechaSolicitud;
    private long numInscripcion;
    private TO_ObjetoTipo categoriaT;
    private TO_ObjetoTipo conceptoT;
    private TO_ObjetoTipo motivoT;
    private TO_ObjetoTipo pagoT;
    private int cantidad;
    private BigDecimal precioM3;
    private BigDecimal monto;
    private String docCliente;
    private String nombreCliente;
    private Boolean usuarioConMedidor;
    private String decision;

    public RecuperoVentaAgua() {
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public TO_ObjetoTipo getCategoriaT() {
        return categoriaT;
    }

    public void setCategoriaT(TO_ObjetoTipo categoriaT) {
        this.categoriaT = categoriaT;
    }

    public long getCodigoVenta() {
        return codigoVenta;
    }

    public void setCodigoVenta(long codigoVenta) {
        this.codigoVenta = codigoVenta;
    }

    public TO_ObjetoTipo getConceptoT() {
        return conceptoT;
    }

    public void setConceptoT(TO_ObjetoTipo conceptoT) {
        this.conceptoT = conceptoT;
    }

    public String getDecision() {
        return decision;
    }

    public void setDecision(String decision) {
        this.decision = decision;
    }

    public String getDocCliente() {
        return docCliente;
    }

    public void setDocCliente(String docCliente) {
        this.docCliente = docCliente;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public TO_ObjetoTipo getMotivoT() {
        return motivoT;
    }

    public void setMotivoT(TO_ObjetoTipo motivoT) {
        this.motivoT = motivoT;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public String getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(String fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public TO_ObjetoTipo getPagoT() {
        return pagoT;
    }

    public void setPagoT(TO_ObjetoTipo pagoT) {
        this.pagoT = pagoT;
    }

    public BigDecimal getPrecioM3() {
        return precioM3;
    }

    public void setPrecioM3(BigDecimal precioM3) {
        this.precioM3 = precioM3;
    }

    public Boolean getUsuarioConMedidor() {
        return usuarioConMedidor;
    }

    public void setUsuarioConMedidor(Boolean usuarioConMedidor) {
        this.usuarioConMedidor = usuarioConMedidor;
    }
}
