/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.recurso;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import comercial.entity.TbComprobantePago;
import comercial.entity.TbMedidoresRobados;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbSeguimientoSolicitudServicio;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServicioFactibilidad;
import comercial.entity.TbSolicitudServicioFactibilidadDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicioImpugnacion;
import comercial.entity.TbSolicitudServicioImpugnacionDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicioImpugnacionRecibos;
import comercial.entity.TbSolicitudServicioReclamo;
import comercial.entity.TbSolicitudServicioReclamoDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicioReclamoRecibos;
import comercial.entity.TbSolicitudServicioTipoUso;
import comercial.entity.TbSolicitudServicioWeb;
import comercial.entity.TbSolicitudServicioWebDocumentosAdjuntos;
import comercial.entity.TbSolicitudServiciosSolicitados;
import pojo.ServicioSolicitado;
import pojo.ServicioSolicitadoTipoUso;
import pojo.SolicitudConvenio;
import pojo.SolicitudRecuperoConsumoIndebido;
import reportes.beans.DatosAdjuntosSolicitud;

/**
 *
 * @author pablojesus
 */
public class ObjetoRegistrarSolicitudServicio implements Serializable {
    
    private String establecimiento;
    private Long oficioNumero;
    private int oficioAnio;
    private Date fecha_vencimiento;
    private String areaDerivar;    
    private String mensaje; //para mostrar en INGRESO DE SOLICITUD DE SERVICIO si cliente tiene deuda o no    
    private boolean generaReciboColateral;
    private boolean solicitaRecuperoConsumoIndebido;
    private boolean solicitaConsumoAguaNoFacturado;    
    private boolean solicitaCorteYOReapertura;
    private boolean solicitaCorteAguaPeticion;
    private boolean solicitaReaperturaProxMes;
    private boolean solicitaLucroCesante;
    private boolean solicitaConvenio;
    private boolean solicitaReclamo;
    private boolean solicitaFactibilidad;
    private boolean solicitaImpugnacion;
    private boolean solicitudServicioWeb;
    private TbSolicitudServicio tbSolicitudServicio;    
    private TbReciboColateral tbReciboColateralGenerado;
    private TbComprobantePago tbComprobantePago;
    private TbMedidoresRobados tbMedidorRobado;
    private TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio;    
    private SolicitudRecuperoConsumoIndebido solicitudRecupero;
    private SolicitudConvenio solicitudConvenio;    
    private List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses;
    private List<ServicioSolicitado> listaServicioSolicitados;
    private List<TbSolicitudDatosComplementarios> tbSolicitudDatosComplementarioses;
    private List<TbSolicitudServicioTipoUso> tbSolicitudServicioTipoUso;
    private List<ServicioSolicitadoTipoUso> listaServicioTipoUso;
    private List<DatosAdjuntosSolicitud> listaDocumentosAdjuntos;
    private TbSolicitudServicioReclamo tbSolicitudServicioReclamo;
    private List<TbSolicitudServicioReclamoDocumentosAdjuntos> tbSolicitudServicioReclamoDocumentosAdjuntosCollection;
    private List<TbSolicitudServicioReclamoRecibos> tbSolicitudServicioReclamoRecibosCollection;
    private TbSolicitudServicioFactibilidad tbSolicitudServicioFactibilidad;
    private List<TbSolicitudServicioFactibilidadDocumentosAdjuntos> tbSolicitudServicioFactibilidadDocumentosAdjuntosCollection;
    private TbSolicitudServicioImpugnacion tbSolicitudServicioImpugnacion;
    private List<TbSolicitudServicioImpugnacionDocumentosAdjuntos> tbSolicitudServicioImpugnacionDocumentosAdjuntosCollection;
    private List<TbSolicitudServicioImpugnacionRecibos> tbSolicitudServicioImpugnacionRecibosCollection;
    private TbSolicitudServicioWeb tbSolicitudServicioWeb;
    private List<TbSolicitudServicioWebDocumentosAdjuntos> tbSolicitudServicioWebDocumentosAdjuntosCollection;

    public ObjetoRegistrarSolicitudServicio() {
    }

    public ObjetoRegistrarSolicitudServicio(TbSolicitudServicio tbSolicitudServicio, String areaDerivar) {
        this.tbSolicitudServicio = tbSolicitudServicio;
        this.areaDerivar = areaDerivar;
    }

    public TbSolicitudServicio getTbSolicitudServicio() {
        return tbSolicitudServicio;
    }

    public void setTbSolicitudServicio(TbSolicitudServicio tbSolicitudServicio) {
        this.tbSolicitudServicio = tbSolicitudServicio;
    }

    public List<DatosAdjuntosSolicitud> getListaDocumentosAdjuntos() {
        return listaDocumentosAdjuntos;
    }

    public void setListaDocumentosAdjuntos(List<DatosAdjuntosSolicitud> listaDocumentosAdjuntos) {
        this.listaDocumentosAdjuntos = listaDocumentosAdjuntos;
    }

    public List<TbSolicitudServiciosSolicitados> getTbSolicitudServiciosSolicitadoses() {
        return tbSolicitudServiciosSolicitadoses;
    }

    public void setTbSolicitudServiciosSolicitadoses(List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses) {
        this.tbSolicitudServiciosSolicitadoses = tbSolicitudServiciosSolicitadoses;
    }

//    public ObjetoDatoComplementario getObjetoDatoComplementario() {
//        return objetoDatoComplementario;
//    }
//
//    public void setObjetoDatoComplementario(ObjetoDatoComplementario objetoDatoComplementario) {
//        this.objetoDatoComplementario = objetoDatoComplementario;
//    }
    public void setTbSolicitudDatosComplementarioses(List<TbSolicitudDatosComplementarios> tbSolicitudDatosComplementarioses) {
        this.tbSolicitudDatosComplementarioses = tbSolicitudDatosComplementarioses;
    }

    public List<TbSolicitudDatosComplementarios> getTbSolicitudDatosComplementarioses() {
        return tbSolicitudDatosComplementarioses;
    }

    public void setOficioNumero(Long oficioNumero) {
        this.oficioNumero = oficioNumero;
    }

    public Long getOficioNumero() {
        return oficioNumero;
    }

    public String getEstablecimiento() {
        return establecimiento;
    }

    public void setEstablecimiento(String establecimiento) {
        this.establecimiento = establecimiento;
    }

    public Date getFecha_vencimiento() {
        return fecha_vencimiento;
    }

    public void setFecha_vencimiento(Date fecha_vencimiento) {
        this.fecha_vencimiento = fecha_vencimiento;
    }

    public String getAreaDerivar() {
        return areaDerivar;
    }

    public void setAreaDerivar(String areaDerivar) {
        this.areaDerivar = areaDerivar;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public TbMedidoresRobados getTbMedidorRobado() {
        return tbMedidorRobado;
    }

    public void setTbMedidorRobado(TbMedidoresRobados tbMedidorRobado) {
        this.tbMedidorRobado = tbMedidorRobado;
    }

    public int getOficioAnio() {
        return oficioAnio;
    }

    public void setOficioAnio(int oficioAnio) {
        this.oficioAnio = oficioAnio;
    }

     public List<TbSolicitudServicioTipoUso> getTbSolicitudServicioTipoUso() {
        return tbSolicitudServicioTipoUso;
    }

    public void setTbSolicitudServicioTipoUso(List<TbSolicitudServicioTipoUso> tbSolicitudServicioTipoUso) {
        this.tbSolicitudServicioTipoUso = tbSolicitudServicioTipoUso;
    }

    public List<ServicioSolicitadoTipoUso> getListaServicioTipoUso() {
        return listaServicioTipoUso;
    }

    public void setListaServicioTipoUso(List<ServicioSolicitadoTipoUso> listaServicioTipoUso) {
        this.listaServicioTipoUso = listaServicioTipoUso;
    }

    public List<ServicioSolicitado> getListaServicioSolicitados() {
        return listaServicioSolicitados;
    }

    public void setListaServicioSolicitados(List<ServicioSolicitado> listaServicioSolicitados) {
        this.listaServicioSolicitados = listaServicioSolicitados;
    }

    public TbSeguimientoSolicitudServicio getTbSeguimientoSolicitudServicio() {
        return tbSeguimientoSolicitudServicio;
    }

    public void setTbSeguimientoSolicitudServicio(TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio) {
        this.tbSeguimientoSolicitudServicio = tbSeguimientoSolicitudServicio;
    }

    public SolicitudRecuperoConsumoIndebido getSolicitudRecupero() {
        return solicitudRecupero;
    }

    public void setSolicitudRecupero(SolicitudRecuperoConsumoIndebido solicitudRecupero) {
        this.solicitudRecupero = solicitudRecupero;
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

    public List<TbSolicitudServicioReclamoDocumentosAdjuntos> getTbSolicitudServicioReclamoDocumentosAdjuntosCollection() {
        return tbSolicitudServicioReclamoDocumentosAdjuntosCollection;
    }

    public void setTbSolicitudServicioReclamoDocumentosAdjuntosCollection(List<TbSolicitudServicioReclamoDocumentosAdjuntos> tbSolicitudServicioReclamoDocumentosAdjuntosCollection) {
        this.tbSolicitudServicioReclamoDocumentosAdjuntosCollection = tbSolicitudServicioReclamoDocumentosAdjuntosCollection;
    }

    public List<TbSolicitudServicioReclamoRecibos> getTbSolicitudServicioReclamoRecibosCollection() {
        return tbSolicitudServicioReclamoRecibosCollection;
    }

    public void setTbSolicitudServicioReclamoRecibosCollection(List<TbSolicitudServicioReclamoRecibos> tbSolicitudServicioReclamoRecibosCollection) {
        this.tbSolicitudServicioReclamoRecibosCollection = tbSolicitudServicioReclamoRecibosCollection;
    }
    
    public boolean isGeneraReciboColateral() {
        return generaReciboColateral;
    }

    public void setGeneraReciboColateral(boolean generaReciboColateral) {
        this.generaReciboColateral = generaReciboColateral;
    }

    public boolean isSolicitaRecuperoConsumoIndebido() {
        return solicitaRecuperoConsumoIndebido;
    }

    public void setSolicitaRecuperoConsumoIndebido(boolean solicitaRecuperoConsumoIndebido) {
        this.solicitaRecuperoConsumoIndebido = solicitaRecuperoConsumoIndebido;
    }

    public boolean isSolicitaConsumoAguaNoFacturado() {
        return solicitaConsumoAguaNoFacturado;
    }

    public void setSolicitaConsumoAguaNoFacturado(boolean solicitaConsumoAguaNoFacturado) {
        this.solicitaConsumoAguaNoFacturado = solicitaConsumoAguaNoFacturado;
    }

    public void setTbReciboColateralGenerado(TbReciboColateral tbReciboColateral) {
        this.tbReciboColateralGenerado = tbReciboColateral;
    }

    public TbReciboColateral getTbReciboColateralGenerado() {
        return tbReciboColateralGenerado;
    }

    public boolean isSolicitaCorteYOReapertura() {
        return solicitaCorteYOReapertura;
    }

    public void setSolicitaCorteYOReapertura(boolean solicitaCorteYOReapertura) {
        this.solicitaCorteYOReapertura = solicitaCorteYOReapertura;
    }

    public boolean isSolicitaCorteAguaPeticion() {
        return solicitaCorteAguaPeticion;
    }

    public void setSolicitaCorteAguaPeticion(boolean solicitaCorteAguaPeticion) {
        this.solicitaCorteAguaPeticion = solicitaCorteAguaPeticion;
    }

    public boolean isSolicitaReaperturaProxMes() {
        return solicitaReaperturaProxMes;
    }

    public void setSolicitaReaperturaProxMes(boolean solicitaReaperturaProxMes) {
        this.solicitaReaperturaProxMes = solicitaReaperturaProxMes;
    }

    public boolean isSolicitaLucroCesante() {
        return solicitaLucroCesante;
    }

    public void setSolicitaLucroCesante(boolean solicitaLucroCesante) {
        this.solicitaLucroCesante = solicitaLucroCesante;
    }

    public boolean isSolicitaConvenio() {
        return solicitaConvenio;
    }

    public void setSolicitaConvenio(boolean solicitaConvenio) {
        this.solicitaConvenio = solicitaConvenio;
    }
    
    public boolean isSolicitaReclamo() {
        return solicitaReclamo;
    }

    public void setSolicitaReclamo(boolean solicitaReclamo) {
        this.solicitaReclamo = solicitaReclamo;
    }    

    public boolean isSolicitaFactibilidad() {
        return solicitaFactibilidad;
    }

    public void setSolicitaFactibilidad(boolean solicitaFactibilidad) {
        this.solicitaFactibilidad = solicitaFactibilidad;
    }

    public boolean isSolicitaImpugnacion() {
        return solicitaImpugnacion;
    }

    public void setSolicitaImpugnacion(boolean solicitaImpugnacion) {
        this.solicitaImpugnacion = solicitaImpugnacion;
    }

    public boolean isSolicitudServicioWeb() {
        return solicitudServicioWeb;
    }

    public void setSolicitudServicioWeb(boolean solicitudServicioWeb) {
        this.solicitudServicioWeb = solicitudServicioWeb;
    }
    
    public TbSolicitudServicioFactibilidad getTbSolicitudServicioFactibilidad() {
        return tbSolicitudServicioFactibilidad;
    }

    public void setTbSolicitudServicioFactibilidad(TbSolicitudServicioFactibilidad tbSolicitudServicioFactibilidad) {
        this.tbSolicitudServicioFactibilidad = tbSolicitudServicioFactibilidad;
    }    

    public List<TbSolicitudServicioFactibilidadDocumentosAdjuntos> getTbSolicitudServicioFactibilidadDocumentosAdjuntosCollection() {
        return tbSolicitudServicioFactibilidadDocumentosAdjuntosCollection;
    }

    public void setTbSolicitudServicioFactibilidadDocumentosAdjuntosCollection(List<TbSolicitudServicioFactibilidadDocumentosAdjuntos> tbSolicitudServicioFactibilidadDocumentosAdjuntosCollection) {
        this.tbSolicitudServicioFactibilidadDocumentosAdjuntosCollection = tbSolicitudServicioFactibilidadDocumentosAdjuntosCollection;
    }

    public TbSolicitudServicioImpugnacion getTbSolicitudServicioImpugnacion() {
        return tbSolicitudServicioImpugnacion;
    }

    public void setTbSolicitudServicioImpugnacion(TbSolicitudServicioImpugnacion tbSolicitudServicioImpugnacion) {
        this.tbSolicitudServicioImpugnacion = tbSolicitudServicioImpugnacion;
    }

    public List<TbSolicitudServicioImpugnacionDocumentosAdjuntos> getTbSolicitudServicioImpugnacionDocumentosAdjuntosCollection() {
        return tbSolicitudServicioImpugnacionDocumentosAdjuntosCollection;
    }

    public void setTbSolicitudServicioImpugnacionDocumentosAdjuntosCollection(List<TbSolicitudServicioImpugnacionDocumentosAdjuntos> tbSolicitudServicioImpugnacionDocumentosAdjuntosCollection) {
        this.tbSolicitudServicioImpugnacionDocumentosAdjuntosCollection = tbSolicitudServicioImpugnacionDocumentosAdjuntosCollection;
    }

    public List<TbSolicitudServicioImpugnacionRecibos> getTbSolicitudServicioImpugnacionRecibosCollection() {
        return tbSolicitudServicioImpugnacionRecibosCollection;
    }

    public void setTbSolicitudServicioImpugnacionRecibosCollection(List<TbSolicitudServicioImpugnacionRecibos> tbSolicitudServicioImpugnacionRecibosCollection) {
        this.tbSolicitudServicioImpugnacionRecibosCollection = tbSolicitudServicioImpugnacionRecibosCollection;
    }

    public TbComprobantePago getTbComprobantePago() {
        return tbComprobantePago;
    }

    public void setTbComprobantePago(TbComprobantePago tbComprobantePago) {
        this.tbComprobantePago = tbComprobantePago;
    }

    public TbSolicitudServicioWeb getTbSolicitudServicioWeb() {
        return tbSolicitudServicioWeb;
    }

    public void setTbSolicitudServicioWeb(TbSolicitudServicioWeb tbSolicitudServicioWeb) {
        this.tbSolicitudServicioWeb = tbSolicitudServicioWeb;
    }

    public List<TbSolicitudServicioWebDocumentosAdjuntos> getTbSolicitudServicioWebDocumentosAdjuntosCollection() {
        return tbSolicitudServicioWebDocumentosAdjuntosCollection;
    }

    public void setTbSolicitudServicioWebDocumentosAdjuntosCollection(List<TbSolicitudServicioWebDocumentosAdjuntos> tbSolicitudServicioWebDocumentosAdjuntosCollection) {
        this.tbSolicitudServicioWebDocumentosAdjuntosCollection = tbSolicitudServicioWebDocumentosAdjuntosCollection;
    }
    
    
}