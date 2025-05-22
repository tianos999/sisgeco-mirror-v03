/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.util.List;

/**
 *
 * @author LuisGabriel
 */
public class TO_SolicitudServicioComprobante {

    private Integer IdProvincia;
    private Integer IdDistrito;
    private Long numSolicitud;
    private Long numInscripcion;
    private TO_ObjetoTipo estadoAtencionSolicitud;
    private TO_ObjetoTipo estadoPagoSolicitud;
    private String fechaEmision;
    private String nombreSolicitante;
    private String idTipoDocumentoSolicitante;
    private String numDocumentoSolicitante;
    private String direccionSolicitante;
    private String reciboColateral;
    private String fechaEmisionReciboColateral;
    private String fechaVencimientoReciboColateral;
    private String comprobanteElectronico;
    private String fechaEmisionComprobanteElectronico;
    private String fechaVencimientoComprobanteElectronico;
    private Boolean flagGeneraFacturaElectronica;
    private TO_ObjetoTipo estadoReciboColateral;
    private TO_ObjetoTipo estadoComprobanteElectronico;
    private TO_ObjetoTipo areaSiguienteUltimoMovimiento;
    List<TO_SolicitudServiciosSolicitados> listaServiciosSolicitados;

    public TO_SolicitudServicioComprobante() {
    }

    public Integer getIdProvincia() {
        return IdProvincia;
    }

    public void setIdProvincia(Integer IdProvincia) {
        this.IdProvincia = IdProvincia;
    }

    public Integer getIdDistrito() {
        return IdDistrito;
    }

    public void setIdDistrito(Integer IdDistrito) {
        this.IdDistrito = IdDistrito;
    }

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public TO_ObjetoTipo getEstadoAtencionSolicitud() {
        return estadoAtencionSolicitud;
    }

    public void setEstadoAtencionSolicitud(TO_ObjetoTipo estadoAtencionSolicitud) {
        this.estadoAtencionSolicitud = estadoAtencionSolicitud;
    }

    public TO_ObjetoTipo getEstadoPagoSolicitud() {
        return estadoPagoSolicitud;
    }

    public void setEstadoPagoSolicitud(TO_ObjetoTipo estadoPagoSolicitud) {
        this.estadoPagoSolicitud = estadoPagoSolicitud;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(String fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public String getNombreSolicitante() {
        return nombreSolicitante;
    }

    public void setNombreSolicitante(String nombreSolicitante) {
        this.nombreSolicitante = nombreSolicitante;
    }

    public String getIdTipoDocumentoSolicitante() {
        return idTipoDocumentoSolicitante;
    }

    public void setIdTipoDocumentoSolicitante(String idTipoDocumentoSolicitante) {
        this.idTipoDocumentoSolicitante = idTipoDocumentoSolicitante;
    }

    public String getNumDocumentoSolicitante() {
        return numDocumentoSolicitante;
    }

    public void setNumDocumentoSolicitante(String numDocumentoSolicitante) {
        this.numDocumentoSolicitante = numDocumentoSolicitante;
    }

    public String getDireccionSolicitante() {
        return direccionSolicitante;
    }

    public void setDireccionSolicitante(String direccionSolicitante) {
        this.direccionSolicitante = direccionSolicitante;
    }

    public String getReciboColateral() {
        return reciboColateral;
    }

    public void setReciboColateral(String reciboColateral) {
        this.reciboColateral = reciboColateral;
    }

    public String getFechaEmisionReciboColateral() {
        return fechaEmisionReciboColateral;
    }

    public void setFechaEmisionReciboColateral(String fechaEmisionReciboColateral) {
        this.fechaEmisionReciboColateral = fechaEmisionReciboColateral;
    }

    public String getFechaVencimientoReciboColateral() {
        return fechaVencimientoReciboColateral;
    }

    public void setFechaVencimientoReciboColateral(String fechaVencimientoReciboColateral) {
        this.fechaVencimientoReciboColateral = fechaVencimientoReciboColateral;
    }

    public String getComprobanteElectronico() {
        return comprobanteElectronico;
    }

    public void setComprobanteElectronico(String comprobanteElectronico) {
        this.comprobanteElectronico = comprobanteElectronico;
    }

    public String getFechaEmisionComprobanteElectronico() {
        return fechaEmisionComprobanteElectronico;
    }

    public void setFechaEmisionComprobanteElectronico(String fechaEmisionComprobanteElectronico) {
        this.fechaEmisionComprobanteElectronico = fechaEmisionComprobanteElectronico;
    }

    public String getFechaVencimientoComprobanteElectronico() {
        return fechaVencimientoComprobanteElectronico;
    }

    public void setFechaVencimientoComprobanteElectronico(String fechaVencimientoComprobanteElectronico) {
        this.fechaVencimientoComprobanteElectronico = fechaVencimientoComprobanteElectronico;
    }

    public Boolean getFlagGeneraFacturaElectronica() {
        return flagGeneraFacturaElectronica;
    }

    public void setFlagGeneraFacturaElectronica(Boolean flagGeneraFacturaElectronica) {
        this.flagGeneraFacturaElectronica = flagGeneraFacturaElectronica;
    }

    public TO_ObjetoTipo getEstadoReciboColateral() {
        return estadoReciboColateral;
    }

    public void setEstadoReciboColateral(TO_ObjetoTipo estadoReciboColateral) {
        this.estadoReciboColateral = estadoReciboColateral;
    }

    public TO_ObjetoTipo getEstadoComprobanteElectronico() {
        return estadoComprobanteElectronico;
    }

    public void setEstadoComprobanteElectronico(TO_ObjetoTipo estadoComprobanteElectronico) {
        this.estadoComprobanteElectronico = estadoComprobanteElectronico;
    }

    public List<TO_SolicitudServiciosSolicitados> getListaServiciosSolicitados() {
        return listaServiciosSolicitados;
    }

    public void setListaServiciosSolicitados(List<TO_SolicitudServiciosSolicitados> listaServiciosSolicitados) {
        this.listaServiciosSolicitados = listaServiciosSolicitados;
    }

    public TO_ObjetoTipo getAreaSiguienteUltimoMovimiento() {
        return areaSiguienteUltimoMovimiento;
    }

    public void setAreaSiguienteUltimoMovimiento(TO_ObjetoTipo areaSiguienteUltimoMovimiento) {
        this.areaSiguienteUltimoMovimiento = areaSiguienteUltimoMovimiento;
    }

}
