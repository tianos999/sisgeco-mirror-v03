/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import comercial.entity.TbSolicitudServicioFactibilidad;
import comercial.entity.TbSolicitudServicioFactibilidadDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicioImpugnacion;
import comercial.entity.TbSolicitudServicioImpugnacionDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicioImpugnacionRecibos;
import comercial.entity.TbSolicitudServicioReclamo;
import comercial.entity.TbSolicitudServicioReclamoDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicioReclamoRecibos;
import comercial.entity.TbSolicitudServicioWeb;
import comercial.entity.TbSolicitudServicioWebDocumentosAdjuntos;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import reportes.beans.DatosAdjuntosSolicitud;

/**
 *
 * @author root
 */
public class DatosSolicitudRecepcion implements Serializable {

    private String idUsuarioRecepcion;
    private String idEstadoAtencionT;
    private Long oficioNumero;
    private int oficioAnio;
    private int idProvincia;
    private int idDistrito;
    private Integer idCategoria;
    private Date fechaVencimiento;
    private Date fechaRecepcion;
    private String idTipoSolicitanteT;
    private String observacion;
    private String areaDerivar;
    private boolean documentosCompletos;
    private String idCoaguaDiametroT;
    private String idCodesaDiametroT;
    private String idMedidor;
    private String ciudadInsc;
    private Date fechaInsc;
    private Integer docAval;
    private String edificacion;
    private String numPartReg;
    private String tipoCompReg;    
    private DatosComplementarios datosComplementariosSolicitante;
    private DatosComplementarios datosComplementariosRepresentante;
    private DatosComplementarios datosComplementariosPredio;
    private Long numInscripcion;
    private Long idBase;
    private Date fechaRobado;
    private String idMedidorRobado;
    private boolean complementarios;
    private boolean porOficio;    
    private Long numPredio;
    private String idTipoServicioT;
    private Boolean flagIndependizacion;
    private Integer idCorrUVM;
    private BigDecimal montoUVM;
    private boolean flagFactura;
    private ArrayList<DatosAdjuntosSolicitud> listaDocumentosAdjuntos;
    private ArrayList<ServicioSolicitado> listaServicios;
    private ArrayList<ServicioSolicitadoTipoUso> listaTiposUso;
    private SolicitudRecuperoConsumoIndebido solicitudRecuperoConsumoIndebido;
    private SolicitudConvenio solicitudConvenio;    
    private TbSolicitudServicioReclamo tbSolicitudServicioReclamo;        
    private ArrayList<TbSolicitudServicioReclamoDocumentosAdjuntos> tbSolicitudServicioReclamoDocumentosAdjuntosCollection;
    private ArrayList<TbSolicitudServicioReclamoRecibos> tbSolicitudServicioReclamoRecibosCollection;
    private TbSolicitudServicioFactibilidad tbSolicitudServicioFactibilidad;    
    private ArrayList<TbSolicitudServicioFactibilidadDocumentosAdjuntos> tbSolicitudServicioFactibilidadDocumentosAdjuntosCollection;
    private TbSolicitudServicioImpugnacion tbSolicitudServicioImpugnacion;        
    private ArrayList<TbSolicitudServicioImpugnacionDocumentosAdjuntos> tbSolicitudServicioImpugnacionDocumentosAdjuntosCollection;
    private ArrayList<TbSolicitudServicioImpugnacionRecibos> tbSolicitudServicioImpugnacionRecibosCollection;
    private TbSolicitudServicioWeb tbSolicitudServicioWeb;        
    private ArrayList<TbSolicitudServicioWebDocumentosAdjuntos> tbSolicitudServicioWebDocumentosAdjuntosCollection;

    public DatosSolicitudRecepcion() {
    }

    public String getIdEstadoAtencionT() {
        return idEstadoAtencionT;
    }

    public void setIdEstadoAtencionT(String idEstadoAtencionT) {
        this.idEstadoAtencionT = idEstadoAtencionT;
    }

    public String getIdUsuarioRecepcion() {
        return idUsuarioRecepcion;
    }

    public void setIdUsuarioRecepcion(String idUsuarioRecepcion) {
        this.idUsuarioRecepcion = idUsuarioRecepcion;
    }

    public String getAreaDerivar() {
        return areaDerivar;
    }

    public void setAreaDerivar(String areaDerivar) {
        this.areaDerivar = areaDerivar;
    }

    public String getCiudadInsc() {
        return ciudadInsc;
    }

    public void setCiudadInsc(String ciudadInsc) {
        this.ciudadInsc = ciudadInsc;
    }

    public Integer getDocAval() {
        return docAval;
    }

    public void setDocAval(Integer docAval) {
        this.docAval = docAval;
    }

    public boolean isDocumentosCompletos() {
        return documentosCompletos;
    }

    public void setDocumentosCompletos(boolean documentosCompletos) {
        this.documentosCompletos = documentosCompletos;
    }

    public String getIdCoaguaDiametroT() {
        return idCoaguaDiametroT;
    }

    public void setIdCoaguaDiametroT(String idCoaguaDiametroT) {
        this.idCoaguaDiametroT = idCoaguaDiametroT;
    }

    public String getIdCodesaDiametroT() {
        return idCodesaDiametroT;
    }

    public void setIdCodesaDiametroT(String idCodesaDiametroT) {
        this.idCodesaDiametroT = idCodesaDiametroT;
    }

    public String getEdificacion() {
        return edificacion;
    }

    public void setEdificacion(String edificacion) {
        this.edificacion = edificacion;
    }

    public Date getFechaRecepcion() {
        return fechaRecepcion;
    }

    public void setFechaRecepcion(Date fechaRecepcion) {
        this.fechaRecepcion = fechaRecepcion;
    }

    public Date getFechaInsc() {
        return fechaInsc;
    }

    public void setFechaInsc(Date fechaInsc) {
        this.fechaInsc = fechaInsc;
    }

    public Date getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(Date fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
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

    public String getIdTipoSolicitanteT() {
        return idTipoSolicitanteT;
    }

    public void setIdTipoSolicitanteT(String idTipoSolicitanteT) {
        this.idTipoSolicitanteT = idTipoSolicitanteT;
    }

    public ArrayList<DatosAdjuntosSolicitud> getListaDocumentosAdjuntos() {
        return listaDocumentosAdjuntos;
    }

    public void setListaDocumentosAdjuntos(ArrayList<DatosAdjuntosSolicitud> listaDocumentosAdjuntos) {
        this.listaDocumentosAdjuntos = listaDocumentosAdjuntos;
    }

    public ArrayList<ServicioSolicitado> getListaServicios() {
        return listaServicios;
    }

    public void setListaServicios(ArrayList<ServicioSolicitado> listaServicios) {
        this.listaServicios = listaServicios;
    }

    public ArrayList<ServicioSolicitadoTipoUso> getListaTiposUso() {
        return listaTiposUso;
    }

    public void setListaTiposUso(ArrayList<ServicioSolicitadoTipoUso> listaTiposUso) {
        this.listaTiposUso = listaTiposUso;
    }

    public String getNumPartReg() {
        return numPartReg;
    }

    public void setNumPartReg(String numPartReg) {
        this.numPartReg = numPartReg;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public int getOficioAnio() {
        return oficioAnio;
    }

    public void setOficioAnio(int oficioAnio) {
        this.oficioAnio = oficioAnio;
    }

    public Long getOficioNumero() {
        return oficioNumero;
    }

    public void setOficioNumero(Long oficioNumero) {
        this.oficioNumero = oficioNumero;
    }

    public String getTipoCompReg() {
        return tipoCompReg;
    }

    public void setTipoCompReg(String tipoCompReg) {
        this.tipoCompReg = tipoCompReg;
    }

    public DatosComplementarios getDatosComplementariosSolicitante() {
        return datosComplementariosSolicitante;
    }

    public void setDatosComplementariosSolicitante(DatosComplementarios datosComplementariosSolicitante) {
        this.datosComplementariosSolicitante = datosComplementariosSolicitante;
    }

    public DatosComplementarios getDatosComplementariosRepresentante() {
        return datosComplementariosRepresentante;
    }

    public void setDatosComplementariosRepresentante(DatosComplementarios datosComplementariosRepresentante) {
        this.datosComplementariosRepresentante = datosComplementariosRepresentante;
    }

    public DatosComplementarios getDatosComplementariosPredio() {
        return datosComplementariosPredio;
    }

    public void setDatosComplementariosPredio(DatosComplementarios datosComplementariosPredio) {
        this.datosComplementariosPredio = datosComplementariosPredio;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Long getIdBase() {
        return idBase;
    }

    public void setIdBase(Long idBase) {
        this.idBase = idBase;
    }

    public Date getFechaRobado() {
        return fechaRobado;
    }

    public void setFechaRobado(Date fechaRobado) {
        this.fechaRobado = fechaRobado;
    }

    public boolean isComplementarios() {
        return complementarios;
    }

    public void setComplementarios(boolean complementarios) {
        this.complementarios = complementarios;
    }

    public String getIdMedidorRobado() {
        return idMedidorRobado;
    }

    public void setIdMedidorRobado(String idMedidorRobado) {
        this.idMedidorRobado = idMedidorRobado;
    }

    public boolean isPorOficio() {
        return porOficio;
    }

    public void setPorOficio(boolean porOficio) {
        this.porOficio = porOficio;
    }

    public SolicitudRecuperoConsumoIndebido getSolicitudRecuperoConsumoIndebido() {
        return solicitudRecuperoConsumoIndebido;
    }

    public void setSolicitudRecuperoConsumoIndebido(SolicitudRecuperoConsumoIndebido solicitudRecuperoConsumoIndebido) {
        this.solicitudRecuperoConsumoIndebido = solicitudRecuperoConsumoIndebido;
    }

    public Long getNumPredio() {
        return numPredio;
    }

    public void setNumPredio(Long numPredio) {
        this.numPredio = numPredio;
    }

    public String getIdTipoServicioT() {
        return idTipoServicioT;
    }

    public void setIdTipoServicioT(String idTipoServicioT) {
        this.idTipoServicioT = idTipoServicioT;
    }

    public Boolean getFlagIndependizacion() {
        return flagIndependizacion;
    }

    public void setFlagIndependizacion(Boolean flagIndependizacion) {
        this.flagIndependizacion = flagIndependizacion;
    }

    public Integer getIdCorrUVM() {
        return idCorrUVM;
    }

    public void setIdCorrUVM(Integer idCorrUVM) {
        this.idCorrUVM = idCorrUVM;
    }

    public BigDecimal getMontoUVM() {
        return montoUVM;
    }

    public void setMontoUVM(BigDecimal montoUVM) {
        this.montoUVM = montoUVM;
    }

    public boolean getFlagFactura() {
        return flagFactura;
    }

    public void setFlagFactura(boolean flagFactura) {
        this.flagFactura = flagFactura;
    }
    
    public SolicitudConvenio getSolicitudConvenio() {
        return solicitudConvenio;
    }

    public void setSolicitudConvenio(SolicitudConvenio solicitudConvenio) {
        this.solicitudConvenio = solicitudConvenio;
    }

    public TbSolicitudServicioReclamo getTbSolicitudServicioReclamo() {
        return tbSolicitudServicioReclamo;
    }

    public void setTbSolicitudServicioReclamo(TbSolicitudServicioReclamo tbSolicitudServicioReclamo) {
        this.tbSolicitudServicioReclamo = tbSolicitudServicioReclamo;
    }
    
    public ArrayList<TbSolicitudServicioReclamoDocumentosAdjuntos> getTbSolicitudServicioReclamoDocumentosAdjuntosCollection() {
        return tbSolicitudServicioReclamoDocumentosAdjuntosCollection;
    }

    public void setTbSolicitudServicioReclamoDocumentosAdjuntosCollection(ArrayList<TbSolicitudServicioReclamoDocumentosAdjuntos> tbSolicitudServicioReclamoDocumentosAdjuntosCollection) {
        this.tbSolicitudServicioReclamoDocumentosAdjuntosCollection = tbSolicitudServicioReclamoDocumentosAdjuntosCollection;
    }

    public ArrayList<TbSolicitudServicioReclamoRecibos> getTbSolicitudServicioReclamoRecibosCollection() {
        return tbSolicitudServicioReclamoRecibosCollection;
    }

    public void setTbSolicitudServicioReclamoRecibosCollection(ArrayList<TbSolicitudServicioReclamoRecibos> tbSolicitudServicioReclamoRecibosCollection) {
        this.tbSolicitudServicioReclamoRecibosCollection = tbSolicitudServicioReclamoRecibosCollection;
    }

    public TbSolicitudServicioFactibilidad getTbSolicitudServicioFactibilidad() {
        return tbSolicitudServicioFactibilidad;
    }

    public void setTbSolicitudServicioFactibilidad(TbSolicitudServicioFactibilidad tbSolicitudServicioFactibilidad) {
        this.tbSolicitudServicioFactibilidad = tbSolicitudServicioFactibilidad;
    }

    public ArrayList<TbSolicitudServicioFactibilidadDocumentosAdjuntos> getTbSolicitudServicioFactibilidadDocumentosAdjuntosCollection() {
        return tbSolicitudServicioFactibilidadDocumentosAdjuntosCollection;
    }

    public void setTbSolicitudServicioFactibilidadDocumentosAdjuntosCollection(ArrayList<TbSolicitudServicioFactibilidadDocumentosAdjuntos> tbSolicitudServicioFactibilidadDocumentosAdjuntosCollection) {
        this.tbSolicitudServicioFactibilidadDocumentosAdjuntosCollection = tbSolicitudServicioFactibilidadDocumentosAdjuntosCollection;
    }

    public TbSolicitudServicioImpugnacion getTbSolicitudServicioImpugnacion() {
        return tbSolicitudServicioImpugnacion;
    }

    public void setTbSolicitudServicioImpugnacion(TbSolicitudServicioImpugnacion tbSolicitudServicioImpugnacion) {
        this.tbSolicitudServicioImpugnacion = tbSolicitudServicioImpugnacion;
    }

    public ArrayList<TbSolicitudServicioImpugnacionDocumentosAdjuntos> getTbSolicitudServicioImpugnacionDocumentosAdjuntosCollection() {
        return tbSolicitudServicioImpugnacionDocumentosAdjuntosCollection;
    }

    public void setTbSolicitudServicioImpugnacionDocumentosAdjuntosCollection(ArrayList<TbSolicitudServicioImpugnacionDocumentosAdjuntos> tbSolicitudServicioImpugnacionDocumentosAdjuntosCollection) {
        this.tbSolicitudServicioImpugnacionDocumentosAdjuntosCollection = tbSolicitudServicioImpugnacionDocumentosAdjuntosCollection;
    }

    public ArrayList<TbSolicitudServicioImpugnacionRecibos> getTbSolicitudServicioImpugnacionRecibosCollection() {
        return tbSolicitudServicioImpugnacionRecibosCollection;
    }

    public void setTbSolicitudServicioImpugnacionRecibosCollection(ArrayList<TbSolicitudServicioImpugnacionRecibos> tbSolicitudServicioImpugnacionRecibosCollection) {
        this.tbSolicitudServicioImpugnacionRecibosCollection = tbSolicitudServicioImpugnacionRecibosCollection;
    }

    public TbSolicitudServicioWeb getTbSolicitudServicioWeb() {
        return tbSolicitudServicioWeb;
    }

    public void setTbSolicitudServicioWeb(TbSolicitudServicioWeb tbSolicitudServicioWeb) {
        this.tbSolicitudServicioWeb = tbSolicitudServicioWeb;
    }

    public ArrayList<TbSolicitudServicioWebDocumentosAdjuntos> getTbSolicitudServicioWebDocumentosAdjuntosCollection() {
        return tbSolicitudServicioWebDocumentosAdjuntosCollection;
    }

    public void setTbSolicitudServicioWebDocumentosAdjuntosCollection(ArrayList<TbSolicitudServicioWebDocumentosAdjuntos> tbSolicitudServicioWebDocumentosAdjuntosCollection) {
        this.tbSolicitudServicioWebDocumentosAdjuntosCollection = tbSolicitudServicioWebDocumentosAdjuntosCollection;
    }
    
    @Override
    public String toString() {
        return "DatosRecepcionSolicitud{" + "idUsuarioRecepcion=" + idUsuarioRecepcion + ", idEstadoAtencionT=" + idEstadoAtencionT + ", oficioNumero=" + oficioNumero + ", oficioAnio=" + oficioAnio + ", idProvincia=" + idProvincia + ", idDistrito=" + idDistrito + ", idCategoria=" + idCategoria + ", fechaVencimiento=" + fechaVencimiento + ", fechaRecepcion=" + fechaRecepcion + ", idTipoSolicitanteT=" + idTipoSolicitanteT + ", observacion=" + observacion + ", areaDerivar=" + areaDerivar + ", documentosCompletos=" + documentosCompletos + ", idDiametroCoaguaT=" + idCoaguaDiametroT  + ", idDiametroCodesaT=" + idCodesaDiametroT + ", idMedidor=" + idMedidor + ", ciudadInsc=" + ciudadInsc + ", fechaInsc=" + fechaInsc + ", docAval=" + docAval + ", edificacion=" + edificacion + ", numPartReg=" + numPartReg + ", tipoCompReg=" + tipoCompReg + ", listaDocumentosAdjuntos=" + listaDocumentosAdjuntos + ", listaServicios=" + listaServicios + ", datosSolicitante=" + datosComplementariosSolicitante + ", datosRepresentante=" + datosComplementariosRepresentante + ", datosPredio=" + datosComplementariosPredio + '}';
    }
}
