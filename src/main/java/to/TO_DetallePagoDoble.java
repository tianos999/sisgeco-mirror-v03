/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author Administrador
 */
public class TO_DetallePagoDoble implements Serializable{
    
    private String codRecibo;
    private String nombreCliente;
    private String direccionSuministro;
    private Long numInscripcion;
    private List<TO_DetalleReciboFacturacion> detalleRecibo;
    private Integer idEstadoReciboT;
    private Integer idTipoPagoReciboT;
    private String fechaVencimiento;
    private String fechaCancelado;
    private Long numSolicitud;
    private String establecimiento;

    public TO_DetallePagoDoble() {
    }

    public String getCodRecibo() {
        return codRecibo;
    }

    public void setCodRecibo(String codRecibo) {
        this.codRecibo = codRecibo;
    }

    public List<TO_DetalleReciboFacturacion> getDetalleRecibo() {
        return detalleRecibo;
    }

    public void setDetalleRecibo(List<TO_DetalleReciboFacturacion> detalleRecibo) {
        this.detalleRecibo = detalleRecibo;
    }

    public String getDireccionSuministro() {
        return direccionSuministro;
    }

    public void setDireccionSuministro(String direccionSuministro) {
        this.direccionSuministro = direccionSuministro;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public Integer getIdEstadoReciboT() {
        return idEstadoReciboT;
    }

    public void setIdEstadoReciboT(Integer idEstadoReciboT) {
        this.idEstadoReciboT = idEstadoReciboT;
    }

    public Integer getIdTipoPagoReciboT() {
        return idTipoPagoReciboT;
    }

    public void setIdTipoPagoReciboT(Integer idTipoPagoReciboT) {
        this.idTipoPagoReciboT = idTipoPagoReciboT;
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

    public String getFechaCancelado() {
        return fechaCancelado;
    }

    public void setFechaCancelado(String fechaCancelado) {
        this.fechaCancelado = fechaCancelado;
    }

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public String getEstablecimiento() {
        return establecimiento;
    }

    public void setEstablecimiento(String establecimiento) {
        this.establecimiento = establecimiento;
    }
    
}
