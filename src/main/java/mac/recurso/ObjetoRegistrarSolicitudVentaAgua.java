/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.recurso;

import java.io.Serializable;
import java.math.BigDecimal;

import comercial.entity.TbReciboColateral;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudServicio;
import to.TO_ChoferCisterna;
import to.TO_CisternaPlacas;

/**
 *
 * @author pjatoche
 */
public class ObjetoRegistrarSolicitudVentaAgua implements Serializable{

    private int idConceptoVentaT;
    private String idMotivoVentaT;
    private String idTipoPagoT;
    private String autorizadoPor;
    private String idCompraAguaT; //servidor   
    private Long idCategoria;
    private Long numInscripcion;
    private int cantidad;
    private boolean cliente;
    private boolean recupero; //servidor
    private boolean valesIguales;
    private int idTipoAgua;
    private BigDecimal precio;
//    private Date fechaVencimiento;
    private TbSolicitudDatosComplementarios tbSolicitudDatosComplementariosSolicititante;
    private TbSolicitudDatosComplementarios tbSolicitudDatosComplementariosPredio;
    private TbSolicitudServicio tbSolicitudServicioGenerada;
    private TbReciboColateral tbReciboColateralGenerada;
    private Integer destinoNumZona;
    private Integer destinoNumVia;
    private String destinoReferencia;
    private String observacion;
    /*private String numCertificadoDesinfeccion;
    private Date fechaEmisionCertificado;
    private Date fechaCaducidadCertificado;
    private String numLicenciaChofer;
    private String nombresChofer;
    private String apellidoMaternoChofer;
    private String apellidoPaternoChofer;
    private String telefonoChofer;
    private String direccionChofer;    
    private String tarjetaPropiedadVehiculo;
    private String numAutorizacionSanitaria;*/
    private TO_CisternaPlacas toCisterna;
    private TO_ChoferCisterna toChofer;

    public ObjetoRegistrarSolicitudVentaAgua() {
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public boolean isCliente() {
        return cliente;
    }

    public void setCliente(boolean cliente) {
        this.cliente = cliente;
    }

//    public Date getFechaVencimiento() {
//        return fechaVencimiento;
//    }

//    public void setFechaVencimiento(Date fechaVencimiento) {
//        this.fechaVencimiento = fechaVencimiento;
//    }

    public Long getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Long idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getIdCompraAguaT() {
        return idCompraAguaT;
    }

    public void setIdCompraAguaT(String idCompraAguaT) {
        this.idCompraAguaT = idCompraAguaT;
    }

    public int getIdConceptoVentaT() {
        return idConceptoVentaT;
    }

    public void setIdConceptoVentaT(int idConceptoVentaT) {
        this.idConceptoVentaT = idConceptoVentaT;
    }

    public String getIdMotivoVentaT() {
        return idMotivoVentaT;
    }

    public void setIdMotivoVentaT(String idMotivoVentaT) {
        this.idMotivoVentaT = idMotivoVentaT;
    }

    public int getIdTipoAgua() {
        return idTipoAgua;
    }

    public void setIdTipoAgua(int idTipoAgua) {
        this.idTipoAgua = idTipoAgua;
    }

    public String getIdTipoPagoT() {
        return idTipoPagoT;
    }

    public void setIdTipoPagoT(String idTipoPagoT) {
        this.idTipoPagoT = idTipoPagoT;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public boolean isRecupero() {
        return recupero;
    }

    public void setRecupero(boolean recupero) {
        this.recupero = recupero;
    }

    public TbReciboColateral getTbReciboColateralGenerada() {
        return tbReciboColateralGenerada;
    }

    public void setTbReciboColateralGenerada(TbReciboColateral tbReciboColateralGenerada) {
        this.tbReciboColateralGenerada = tbReciboColateralGenerada;
    }

    public TbSolicitudDatosComplementarios getTbSolicitudDatosComplementariosPredio() {
        return tbSolicitudDatosComplementariosPredio;
    }

    public void setTbSolicitudDatosComplementariosPredio(TbSolicitudDatosComplementarios tbSolicitudDatosComplementariosPredio) {
        this.tbSolicitudDatosComplementariosPredio = tbSolicitudDatosComplementariosPredio;
    }

    public TbSolicitudDatosComplementarios getTbSolicitudDatosComplementariosSolicititante() {
        return tbSolicitudDatosComplementariosSolicititante;
    }

    public void setTbSolicitudDatosComplementariosSolicititante(TbSolicitudDatosComplementarios tbSolicitudDatosComplementariosSolicititante) {
        this.tbSolicitudDatosComplementariosSolicititante = tbSolicitudDatosComplementariosSolicititante;
    }

    public TbSolicitudServicio getTbSolicitudServicioGenerada() {
        return tbSolicitudServicioGenerada;
    }

    public void setTbSolicitudServicioGenerada(TbSolicitudServicio tbSolicitudServicioGenerada) {
        this.tbSolicitudServicioGenerada = tbSolicitudServicioGenerada;
    }

    public boolean isValesIguales() {
        return valesIguales;
    }

    public void setValesIguales(boolean valesIguales) {
        this.valesIguales = valesIguales;
    }

    public String getAutorizadoPor() {
        return autorizadoPor;
    }

    public void setAutorizadoPor(String autorizadoPor) {
        this.autorizadoPor = autorizadoPor;
    }

    public Integer getDestinoNumVia() {
        return destinoNumVia;
    }

    public void setDestinoNumVia(Integer destinoNumVia) {
        this.destinoNumVia = destinoNumVia;
    }

    public Integer getDestinoNumZona() {
        return destinoNumZona;
    }

    public void setDestinoNumZona(Integer destinoNumZona) {
        this.destinoNumZona = destinoNumZona;
    }

    public String getDestinoReferencia() {
        return destinoReferencia;
    }

    public void setDestinoReferencia(String destinoReferencia) {
        this.destinoReferencia = destinoReferencia;
    }

    /*public String getApellidoMaternoChofer() {
        return apellidoMaternoChofer;
    }

    public void setApellidoMaternoChofer(String apellidoMaternoChofer) {
        this.apellidoMaternoChofer = apellidoMaternoChofer;
    }

    public String getApellidoPaternoChofer() {
        return apellidoPaternoChofer;
    }

    public void setApellidoPaternoChofer(String apellidoPaternoChofer) {
        this.apellidoPaternoChofer = apellidoPaternoChofer;
    }

    public String getDireccionChofer() {
        return direccionChofer;
    }

    public void setDireccionChofer(String direccionChofer) {
        this.direccionChofer = direccionChofer;
    }

    public Date getFechaCaducidadCertificado() {
        return fechaCaducidadCertificado;
    }

    public void setFechaCaducidadCertificado(Date fechaCaducidadCertificado) {
        this.fechaCaducidadCertificado = fechaCaducidadCertificado;
    }

    public Date getFechaEmisionCertificado() {
        return fechaEmisionCertificado;
    }

    public void setFechaEmisionCertificado(Date fechaEmisionCertificado) {
        this.fechaEmisionCertificado = fechaEmisionCertificado;
    }

    public String getNombresChofer() {
        return nombresChofer;
    }

    public void setNombresChofer(String nombresChofer) {
        this.nombresChofer = nombresChofer;
    }

    public String getNumAutorizacionSanitaria() {
        return numAutorizacionSanitaria;
    }

    public void setNumAutorizacionSanitaria(String numAutorizacionSanitaria) {
        this.numAutorizacionSanitaria = numAutorizacionSanitaria;
    }

    public String getNumCertificadoDesinfeccion() {
        return numCertificadoDesinfeccion;
    }

    public void setNumCertificadoDesinfeccion(String numCertificadoDesinfeccion) {
        this.numCertificadoDesinfeccion = numCertificadoDesinfeccion;
    }

    public String getNumLicenciaChofer() {
        return numLicenciaChofer;
    }

    public void setNumLicenciaChofer(String numLicenciaChofer) {
        this.numLicenciaChofer = numLicenciaChofer;
    }

    public String getTarjetaPropiedadVehiculo() {
        return tarjetaPropiedadVehiculo;
    }

    public void setTarjetaPropiedadVehiculo(String tarjetaPropiedadVehiculo) {
        this.tarjetaPropiedadVehiculo = tarjetaPropiedadVehiculo;
    }
    
    public String getTelefonoChofer() {
        return telefonoChofer;
    }

    public void setTelefonoChofer(String telefonoChofer) {
        this.telefonoChofer = telefonoChofer;
    }*/

    public TO_CisternaPlacas getToCisterna() {
        return toCisterna;
    }

    public void setToCisterna(TO_CisternaPlacas toCisterna) {
        this.toCisterna = toCisterna;
    }

    public TO_ChoferCisterna getToChofer() {
        return toChofer;
    }

    public void setToChofer(TO_ChoferCisterna toChofer) {
        this.toChofer = toChofer;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;//observacion;
    }
    
    
}
