/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbSolicitudServicio;
import helper.Fecha;
import java.io.Serializable;

/**
 *
 * @author jacosta
 */
public class TO_SolicitudServicio implements Serializable {

    private long numSolicitud;
    private Long numInscripcion;
    private int idProvincia;
    private int idDistrito;
    private String fecha;
    private int idEstadoPago;
    private String idTipoSolicitante;
    private String idMedidor;
    private String idEntidadEjecutora;
    private String observacion;
    private Double importe;
    private Double igv;
    private Double total;
    private int numSeguimientoUlt;
    private String fechaSeguimientoUlt;
    private String idEstadoAtencion;
    private String idEstadoPredio;
    private String idAreaInicial;
    private String idAreaSiguiente;
    private String idUsuario;
    private String idTipoServicio;
    private Integer idCategoria;
    private Double redondeo;
    private String descripcionProvincia;
    private String descripcionDistrito;
    private Long idSolicitudClienteRucEstablecimiento;
    private String descripcionClienteRucEstablecimiento;
    private String idCodesaDiametro;
    private String idCoaguaDiametro;

    public TO_SolicitudServicio() {
    }

    public TO_SolicitudServicio(TbSolicitudServicio tbSolicitudServicio) {
        this.numSolicitud = tbSolicitudServicio.getNumSolicitud();
        //this.numInscripcion = tbSolicitudServicio.getnumInscripcion;
        this.idProvincia = tbSolicitudServicio.getIdProvincia();
        this.idDistrito = tbSolicitudServicio.getIdDistrito();
        this.fecha = tbSolicitudServicio.getFecha() == null ? null : (new Fecha(tbSolicitudServicio.getFecha())).getFecha();
        this.idEstadoPago = tbSolicitudServicio.getIdEstadoPagoT();
        this.idTipoSolicitante = tbSolicitudServicio.getIdTipoSolicitanteT();
        this.idMedidor = tbSolicitudServicio.getIdMedidor();
        this.idEntidadEjecutora = tbSolicitudServicio.getIdEntidadEjecutoraT();
        this.observacion = tbSolicitudServicio.getObservacion();
        this.importe = tbSolicitudServicio.getImporte().doubleValue();
        this.igv = tbSolicitudServicio.getIgv().doubleValue();
        this.total = tbSolicitudServicio.getTotal().doubleValue();
        this.numSeguimientoUlt = tbSolicitudServicio.getNumSeguimientoUlt();
        this.fechaSeguimientoUlt = tbSolicitudServicio.getFechaSeguimientoUlt() == null ? null : (new Fecha(tbSolicitudServicio.getFechaSeguimientoUlt())).getFecha();
        this.idEstadoAtencion = tbSolicitudServicio.getIdEstadoAtencionT();
        this.idEstadoPredio = tbSolicitudServicio.getIdEstadoPredioT();
        this.idAreaInicial = tbSolicitudServicio.getIdAreaInicialT();
        this.idAreaSiguiente = tbSolicitudServicio.getIdAreaSiguienteT();
        this.idUsuario = tbSolicitudServicio.getIdUsuario();
        this.idTipoServicio = tbSolicitudServicio.getIdTipoServicioT();
        this.idCategoria = tbSolicitudServicio.getIdCategoria();
        this.redondeo = tbSolicitudServicio.getRedondeo().doubleValue();
        if (tbSolicitudServicio.getTbSolicitudClienteRucEstablecimiento() != null) {
            this.idSolicitudClienteRucEstablecimiento = tbSolicitudServicio.getTbSolicitudClienteRucEstablecimiento().getIdCorrSolicitudClienteRucEstablecimiento();
            this.descripcionClienteRucEstablecimiento = tbSolicitudServicio.getTbSolicitudClienteRucEstablecimiento().getRazonSocial();
        }
        this.idCoaguaDiametro = tbSolicitudServicio.getIdCoaguaDiametroT();
        this.idCodesaDiametro = tbSolicitudServicio.getIdCodesaDiametroT();
    }

    public String getDescripcionClienteRucEstablecimiento() {
        return descripcionClienteRucEstablecimiento;
    }

    public void setDescripcionClienteRucEstablecimiento(String descripcionClienteRucEstablecimiento) {
        this.descripcionClienteRucEstablecimiento = descripcionClienteRucEstablecimiento;
    }

    public String getDescripcionDistrito() {
        return descripcionDistrito;
    }

    public void setDescripcionDistrito(String descripcionDistrito) {
        this.descripcionDistrito = descripcionDistrito;
    }

    public String getDescripcionProvincia() {
        return descripcionProvincia;
    }

    public void setDescripcionProvincia(String descripcionProvincia) {
        this.descripcionProvincia = descripcionProvincia;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getFechaSeguimientoUlt() {
        return fechaSeguimientoUlt;
    }

    public void setFechaSeguimientoUlt(String fechaSeguimientoUlt) {
        this.fechaSeguimientoUlt = fechaSeguimientoUlt;
    }

    public String getIdAreaInicial() {
        return idAreaInicial;
    }

    public void setIdAreaInicial(String idAreaInicial) {
        this.idAreaInicial = idAreaInicial;
    }

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getIdEntidadEjecutora() {
        return idEntidadEjecutora;
    }

    public void setIdEntidadEjecutora(String idEntidadEjecutora) {
        this.idEntidadEjecutora = idEntidadEjecutora;
    }

    public String getIdEstadoAtencion() {
        return idEstadoAtencion;
    }

    public void setIdEstadoAtencion(String idEstadoAtencion) {
        this.idEstadoAtencion = idEstadoAtencion;
    }

    public int getIdEstadoPago() {
        return idEstadoPago;
    }

    public void setIdEstadoPago(int idEstadoPago) {
        this.idEstadoPago = idEstadoPago;
    }

    public String getIdEstadoPredio() {
        return idEstadoPredio;
    }

    public void setIdEstadoPredio(String idEstadoPredio) {
        this.idEstadoPredio = idEstadoPredio;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Long getIdSolicitudClienteRucEstablecimiento() {
        return idSolicitudClienteRucEstablecimiento;
    }

    public void setIdSolicitudClienteRucEstablecimiento(Long idSolicitudClienteRucEstablecimiento) {
        this.idSolicitudClienteRucEstablecimiento = idSolicitudClienteRucEstablecimiento;
    }

    public String getIdTipoServicio() {
        return idTipoServicio;
    }

    public void setIdTipoServicio(String idTipoServicio) {
        this.idTipoServicio = idTipoServicio;
    }

    public String getIdTipoSolicitante() {
        return idTipoSolicitante;
    }

    public void setIdTipoSolicitante(String idTipoSolicitante) {
        this.idTipoSolicitante = idTipoSolicitante;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Double getIgv() {
        return igv;
    }

    public void setIgv(Double igv) {
        this.igv = igv;
    }

    public Double getImporte() {
        return importe;
    }

    public void setImporte(Double importe) {
        this.importe = importe;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public int getNumSeguimientoUlt() {
        return numSeguimientoUlt;
    }

    public void setNumSeguimientoUlt(int numSeguimientoUlt) {
        this.numSeguimientoUlt = numSeguimientoUlt;
    }

    public long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Double getRedondeo() {
        return redondeo;
    }

    public void setRedondeo(Double redondeo) {
        this.redondeo = redondeo;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public String getIdCoaguaDiametro() {
        return idCoaguaDiametro;
    }

    public void setIdCoaguaDiametro(String idCoaguaDiametro) {
        this.idCoaguaDiametro = idCoaguaDiametro;
    }

    public String getIdCodesaDiametro() {
        return idCodesaDiametro;
    }

    public void setIdCodesaDiametro(String idCodesaDiametro) {
        this.idCodesaDiametro = idCodesaDiametro;
    }

    public String getIdAreaSiguiente() {
        return idAreaSiguiente;
    }

    public void setIdAreaSiguiente(String idAreaSiguiente) {
        this.idAreaSiguiente = idAreaSiguiente;
    }
}
