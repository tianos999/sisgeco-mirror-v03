package controlador;

import catastro.delegate.DelegateCatastro;
import cobranza.delegate.DelegateCobranza;
import comercial.entity.TbAfiliadoPagoProgramadoVisanet;
import comercial.entity.TbCars;
import comercial.entity.TbCheque;
import comercial.entity.TbCierreCajeroAutorizado;
import comercial.entity.TbCierreOficinaAutorizado;
import comercial.entity.TbCliente;
import comercial.entity.TbDistrito;
import comercial.entity.TbLiquidacionDiaria;
import comercial.entity.TbNota;
import comercial.entity.TbOficinaRecaudacion;
import comercial.entity.TbPredioDeudasPendientesRecibos;
import comercial.entity.TbProvincia;
import comercial.entity.TbReaperturaCajeroAutorizado;
import comercial.entity.TbRecaudacionDiariaAnulacionAutorizada;
import comercial.entity.TbRecaudador;
import comercial.entity.TbRecaudadorCanalPago;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReciboFacturacionCargos;
import comercial.entity.TbSesionPagoVisaDetalleRecibos;
import comercial.entity.TbSolicitudClienteRucEstablecimiento;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministroAutorizacionPagoEspecial;
import comercial.entity.TbSupervisor;
import comercial.entity.TbTipoPagoRecibo;
import comercial.entity.TbTransaccionPagoExterna;
import comercial.helper.Parametro;
import static comercial.helper.Parametro.IdTipoNotaT_PAGO;
import comercial.helper.ParametroErrores;
import comercial.sesion.upload.ArchivosAvanceSubida;
import controlador.remoting.ControladorSOA;
import controlmedidores.delegate.GestionDelegate;
import exceptions.ExceptionAdministrarPagos;
import exceptions.ExceptionComercial;
import exceptions.ExceptionRecaudacion;
import helper.Fecha;
import helper.Funciones;
import helper.JSON_Util;
import helper.SubirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras;
import helper.Util_Request;
import helper.Utiles_Convert_Entidad_TO;
import helper.Utiles_Varios;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.net.URLDecoder;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.xml.bind.DatatypeConverter;
import mac.delegate.DelegateMAC;
import net.sf.jasperreports.engine.JRExporter;
import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import net.sf.json.JsonConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import pojo.entity.DatosAfiliacionDebitoAutomatico;
import pojo.DatosParaPagoEspecialSinSesion;
import pojo.entity.DatosPedidoPagoQR;
import pojo.entity.DatosPedidoPagoWeb;
import pojo.entity.DatosTicketPago;
import pojo.MontosVoucherBancario;
import pojo.OficinaRecaudacion;
import pojo.PagoComprobanteElectronico;
import pojo.PagoRecibo;
import pojo.entity.RecaudacionChequeDeposito;
import pojo.RecaudacionDiariaSustento;
import pojo.entity.RecaudacionTarjetaDeposito;
import pojo.Recaudador;
import pojo.SuministroRecibosPendientes;
import pojo.entity.SuministroSaldoFavor;
import pojo.Supervisor;
import pojo.entity.TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion;
import pojo.entity.TableBeanBinding_SuministroReciboFacturacion;
import pojo.entity.mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera;
import pojo.entity.rec_TablaBeanBinding_Cajeros_con_o_sin_Cierre;
import pojo.entity.rec_TableBeanBinding_DetalleLiquidacion;
import pojo.entity.rec_TableBeanBinding_DetalleReciboColat;
import pojo.entity.rec_TableBeanBinding_DetalleReciboNota;
import pojo.entity.rec_TableBeanBinding_DetalleRecibo_Suministro;
import pojo.entity.rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada;
import pojo.entity.rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada;
import pojo.entity.rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada;
import recaudacion.delegate.DelegateRecaudacion;
import seguridad.servicios.ServicioUsuario;
import servicio.ServicioListas;
import servicio.ServicioParametros;
import servicio.ServicioReportes;
import servicio.ServicioSubirFicheros;
import sisgeco.seguridad.entity.TbUsuario;
import to.TO_Cars;
import to.TO_ChequeTransferencia;
import to.TO_ComprobanteElectronico;
import to.TO_DepositoRemito;
import to.TO_DetallePagoDoble;
import to.TO_DetalleReciboFacturacion;
import to.TO_InfoComprobanteParaPagoElectronico;
import to.TO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro;
import to.TO_InfoDeudaTotalSuministro;
import to.TO_InfoSuministroParaPagoElectronico;
import to.TO_ObjetoTipo;
import to.TO_OficinaCars;
import to.TO_PagoReciboEntidadFinanciera;
import to.TO_RecaudacionDeposito;
import to.TO_RecaudacionDepositoDetalle;
import to.TO_RecaudacionRemito;
import to.TO_RecaudacionRemitoDetalle;
import to.TO_ReciboPagado;
import to.TO_Respuesta;
import to.TO_Ticket;
import to.TO_TicketDeposito;
import to.TO_TipoPagoRecibo;
import to.TO_Voucher;
import java.net.URLEncoder;
import org.springframework.web.bind.annotation.RequestMethod;
import pojo.entity.TableBeanBinding_App_Gotita_Cliente;
import pojo.entity.TableBeanBinding_App_Gotita_Pagos;
import pojo.entity.TableBeanBinding_App_Gotita_Recibos;

@Controller
@RequestMapping("/seguridadComercial")
public class ControladorRecaudacion {
    
    @Autowired
    private DelegateRecaudacion delegateRecaudacion;
    @Autowired
    private DelegateCatastro delegateCatastro;
    @Autowired
    private DelegateMAC delegateMac;
    @Autowired
    private GestionDelegate gestionDelegate;
    @Autowired
    private ServicioListas servicioListas1;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private ServicioSubirFicheros servicioSubirFicheros;
    @Autowired
    private DelegateCobranza delegateCobranza;
    @Autowired
    private ServicioReportes servicioReportes;
    @Autowired
    private ServicioParametros servicioParametros;
    
    // JAFETH
    /*
    @Autowired
    private ArchivosAvanceSubida archivosAvanceSubida;
    */

    public void setDelegateRecaudacion(DelegateRecaudacion delegateRecaudacion) {
        this.delegateRecaudacion = delegateRecaudacion;
    }

    public DelegateRecaudacion getDelegateRecaudacion() {
        return delegateRecaudacion;
    }

    public void setDelegateCatastro(DelegateCatastro delegateCatastro) {
        this.delegateCatastro = delegateCatastro;
    }

    public DelegateCatastro getDelegateCatastro() {
        return delegateCatastro;
    }

    public DelegateMAC getDelegateMac() {
        return delegateMac;
    }

    public void setDelegateMac(DelegateMAC delegateMac) {
        this.delegateMac = delegateMac;
    }

    public GestionDelegate getGestionDelegate() {
        return gestionDelegate;
    }

    public void setGestionDelegate(GestionDelegate gestionDelegate) {
        this.gestionDelegate = gestionDelegate;
    }

    public ServicioListas getServicioListas1() {
        return servicioListas1;
    }

    public void setServicioListas1(ServicioListas servicioListas1) {
        this.servicioListas1 = servicioListas1;
    }
    private static Logger verlog = LoggerFactory.getLogger(ControladorRecaudacion.class);

    @PostConstruct
    public void localizarControladorRecaudacion() {
        ControladorSOA.setMiControladorRecaudacion(this);
    }

    @RequestMapping(value = "pagarrecibocolateral.htm")
    public @ResponseBody
    String pagarReciboColateral(HttpServletRequest request) {
        String rpta;
        String[] codigoRecibo = new String[4];
        int idProvincia;
        int idDistrito;
        TO_Respuesta respuesta = new TO_Respuesta();
        TbOficinaRecaudacion tbOficinaRecaudacion;
        TO_ReciboPagado toReciboPagado;
        try {
            JSONObject jsono = JSONObject.fromObject(Util_Request.getString(request, "datos"), JSON_Util.getJsonConfigMayus());
            PagoRecibo pagoRecibo = (PagoRecibo) JSONObject.toBean(jsono, getJsonConfigPagoRecibo());
            String codrec = pagoRecibo.getCodigoRecibo() == null ? "**" : pagoRecibo.getCodigoRecibo();
            if (codrec.isEmpty()) {
                rpta = "ERROR: N&Uacute;MERO DE RECIBO COLATERAL NO PUEDE SER VAC&Iacute;O";
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje(rpta);
            } else if (codrec.compareTo("**") != 0) {
                codigoRecibo = Funciones.getCodigosRecibo(codrec);
            }
            if (codigoRecibo[3].length() == 15 || codigoRecibo[3].length() == 16) {
                TbReciboColateral recibocolateraltemporal;
                try {
                    recibocolateraltemporal = delegateRecaudacion.buscarReciboColateral(codigoRecibo[0], codigoRecibo[1], codigoRecibo[2]);
                } catch (Exception e) {
                    respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
                    rpta = "EXCEPCI&Oacute;N: AL BUSCAR RECIBO COLATERAL, C&Oacute;DIGO= " + codigoRecibo[3] + " , " + e.toString();
                    respuesta.setMensaje(rpta);
                    recibocolateraltemporal = null;
                }
                if (recibocolateraltemporal != null) {
                    try {
                        tbOficinaRecaudacion = delegateRecaudacion.obtenerOficinaRecaudacionDeRecaudador(servicioUsuario.getDniUsuario());
                        recibocolateraltemporal.setIpUsuarioPago(request.getRemoteAddr());
                        recibocolateraltemporal.setHostUsuarioPago(request.getRemoteHost());
                        recibocolateraltemporal.setMacUsuarioPago(request.getRemoteAddr());
                        idProvincia = recibocolateraltemporal.getTbSolicitudServicio().getIdProvincia();
                        idDistrito = recibocolateraltemporal.getTbSolicitudServicio().getIdDistrito();
                        recibocolateraltemporal.setIdProvinciaCancelado(tbOficinaRecaudacion.getIdProvincia());
                        recibocolateraltemporal.setIdDistritoCancelado(tbOficinaRecaudacion.getIdDistrito());
                        recibocolateraltemporal.setTbTipoPagoRecibo(new TbTipoPagoRecibo(pagoRecibo.getIdTipoPagoT()));
                        pagoRecibo.setTotalAPagar(recibocolateraltemporal.getTotalPendiente());
                        if (!delegateRecaudacion.isLiquidacionDiaria(new Fecha().getFecha(), idProvincia, idDistrito)) {
                            if (recibocolateraltemporal.getIdEstadoReciboT() == Parametro.IdEstadoPagoRC_PENDIENTE.getInt()) {
                                toReciboPagado = delegateRecaudacion.pagarReciboColateral(recibocolateraltemporal, pagoRecibo);
                                if (toReciboPagado != null) {
                                    respuesta.setId(TO_Respuesta.EXITO);
                                    toReciboPagado.setNumReciboPagado(codigoRecibo[3]);
                                    rpta = "EL RECIBO COLATERAL " + codigoRecibo[3] + " HA SIDO PAGADO EN EL SISTEMA. TICKET Nro " + toReciboPagado.getIdCorrTicket();
                                    respuesta.setMensaje(rpta);
                                    respuesta.setData(JSONSerializer.toJSON(toReciboPagado).toString());
                                } else {
                                    respuesta.setId(TO_Respuesta.FRACASO);
                                    rpta = "UN ERROR INTERNO IMPIDE PAGAR ESTE RECIBO COLATERAL";
                                    respuesta.setMensaje(rpta);
                                }
                            } else if (recibocolateraltemporal.getIdEstadoReciboT() == Parametro.IdEstadoPagoRC_CANCELADO.getInt()) {
                                respuesta.setId(TO_Respuesta.FRACASO);
                                rpta = "EL RECIBO COLATERAL YA HA SIDO PAGADO EL D&Iacute;A " + new Fecha(recibocolateraltemporal.getFechaCancelado()).getFecha();
                                respuesta.setMensaje(rpta);
                            } else {
                                respuesta.setId(TO_Respuesta.FRACASO);
                                rpta = "EL RECIBO COLATERAL NO PUEDE CANCELARSE, ESTADO_RECIBO_COLATERAL:" + recibocolateraltemporal.getIdEstadoReciboT();
                                respuesta.setMensaje(rpta);
                            }
                        } else {
                            TbProvincia tbProvincia = servicioListas1.buscarProvincia(idProvincia);
                            TbDistrito tbDistrito = servicioListas1.buscarDistrito(idProvincia, idDistrito);
                            respuesta.setId(TO_Respuesta.FRACASO);
                            respuesta.setMensaje("YA SE HA LIQUIDADO EL D&Iacute;A EN " + tbProvincia.getDescripcionProvincia() + " - " + tbDistrito.getDescripcionDistrito());
                        }

                    } catch (ExceptionRecaudacion e) {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje(e.getMessage());
                    } catch (ExceptionAdministrarPagos e) {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        rpta = "" + e.toString();
                        respuesta.setMensaje(rpta);
                    } catch (Exception e) {
                        respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
                        rpta = "EXCEPCI&Oacute;N AL PAGAR RECIBO COLATERAL, C&Oacute;DIGO: " + codigoRecibo[3] + " , " + e.toString();
                        respuesta.setMensaje(rpta);
                    }
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    rpta = "EL RECIBO COLATERAL NO EXISTE";
                    respuesta.setMensaje(rpta);
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                rpta = "EL C&Oacute;DIGO ES INCORRECTO";
                respuesta.setMensaje(rpta);
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta = "EXCEPCI&Oacute;N: AL BUSCAR RECIBO COLATERAL " + e.toString();
            respuesta.setMensaje(rpta);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "pagarrecibonota.htm")
    public @ResponseBody
    String pagarReciboNota(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        String codrec = null;
        TO_ReciboPagado toReciboPagado;
        try {
            JSONObject jsono = JSONObject.fromObject(Util_Request.getString(request, "datos"), JSON_Util.getJsonConfigMayus());
            PagoRecibo pagoRecibo = (PagoRecibo) JSONObject.toBean(jsono, getJsonConfigPagoRecibo());
            codrec = pagoRecibo.getCodigoRecibo() == null ? "**" : pagoRecibo.getCodigoRecibo();
            String[] codigoRecibo = Funciones.getCodigosRecibo(codrec);
            pagoRecibo.setSerie(codigoRecibo[0]);
            pagoRecibo.setCodigo(codigoRecibo[1]);
            pagoRecibo.setVerficacion(codigoRecibo[2]);
            toReciboPagado = delegateRecaudacion.pagarReciboNota(pagoRecibo);
            toReciboPagado.setNumReciboPagado(codigoRecibo[3]);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("LA NOTA " + codigoRecibo[3] + " HA SIDO PAGADO EN EL SISTEMA. TICKET Nro " + toReciboPagado.getIdCorrTicket());
            respuesta.setData(JSONSerializer.toJSON(toReciboPagado).toString());
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.getMessage());
            verlog.warn("pagarrecibonota1.htm --------- " + codrec, ec);
        } catch (RuntimeException re) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(re.getMessage());
            verlog.warn("pagarrecibonota2.htm --------- " + codrec, re);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(e.getMessage());
            verlog.warn("pagarrecibonota3.htm --------- " + codrec, e);
        }
        return JSONSerializer.toJSON(respuesta).toString();

//        String rpta = "Sin ejecutar acci&oacute;n";//, s1 = "", s2 = "", s3 = "";
//        String codrec = request.getParameter("codrec") != null ? request.getParameter("codrec").toString().trim() : "**";
//        Integer idTipoPago = Integer.parseInt(request.getParameter("idTipoPago") == null ? "0" : request.getParameter("idTipoPago"));//Util_Request.getInt(request,request.getParameter("idTipoPago"));
//        String[] codigoRecibo = new String[4];
//        int idProvincia = -1;
//        int idDistrito = -1;
//
//        if (codrec.isEmpty()) {
//            rpta = "ERROR: N&Uacute;MERO DE NOTA NO PUEDE SER VAC&Iacute;O";
//            respuesta.setId(TO_Respuesta.FRACASO);
//            respuesta.setMensaje(rpta);
//        } else if (codrec.compareTo("**") != 0) {
//            codigoRecibo = Funciones.getCodigosRecibo(codrec);
//        }
//        if (codigoRecibo[3].length() == 15) {
//            //TbReciboColateral recibocolateraltemporal = null;
//            TbNota tbNotaTemp = null;
//            try {
//                delegateRecaudacion.verificarUsuarioRecaudador();
//                tbNotaTemp = delegateRecaudacion.buscarReciboNota(codigoRecibo[0], codigoRecibo[1], codigoRecibo[2]);
//            } catch (Exception e) {
//                respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
//                rpta = "EXCEPCI&Oacute;N: AL BUSCAR NOTA, C&Oacute;DIGO= " + codigoRecibo[3] + " , " + e.toString();
//                respuesta.setMensaje(rpta);
//                tbNotaTemp = null;
//            }
//            if (tbNotaTemp != null) {
//                try {
//                    boolean cajeroCerrado = delegateRecaudacion.isCajeroCerrado(servicioUsuario.getDniUsuario());
//                    if (cajeroCerrado) {
//                        throw new ExceptionAdministrarPagos("CAJA CERRADA. NO PUEDE RECAUDAR");
//                    }
//                    boolean oficinaCerrada = delegateRecaudacion.isOficinaCerrada(servicioUsuario.getDniUsuario());
//                    if (oficinaCerrada) {
//                        throw new ExceptionAdministrarPagos("OFICINA CERRADA, NO PUEDE RECAUDAR");
//                    }
//                    //idProvincia = recibocolateraltemporal.getTbSolicitudServicio().getIdProvincia();
//                    idProvincia = tbNotaTemp.getIdProvincia();
//                    //idDistrito = recibocolateraltemporal.getTbSolicitudServicio().getIdDistrito();
//                    idDistrito = tbNotaTemp.getIdDistrito();
//                    tbNotaTemp.setIdProvinciaCancelado(Integer.parseInt(this.servicioUsuario.getUsuarioLogueadoProvincia().trim()));
//                    tbNotaTemp.setIdDistritoCancelado(Integer.parseInt(this.servicioUsuario.getUsuarioLogueadoDistrito().trim()));
//                    tbNotaTemp.setTbTipoPagoRecibo(new TbTipoPagoRecibo(idTipoPago));
//                    if (!delegateRecaudacion.isLiquidacionDiaria(new Fecha().getFecha(), idProvincia, idDistrito)) {
//                        if (tbNotaTemp.getIdEstadoNotaT() == 1) {
//                            if (delegateRecaudacion.pagarReciboNota(tbNotaTemp)) {
//                                respuesta.setId(TO_Respuesta.EXITO);
//                                rpta = "LA NOTA " + codigoRecibo[3] + " HA SIDO PAGADO EN EL SISTEMA";
//                                respuesta.setMensaje(rpta);
//                            } else {
//                                respuesta.setId(TO_Respuesta.FRACASO);
//                                rpta = "UN ERROR INTERNO IMPIDE PAGAR ESTA NOTA";
//                                respuesta.setMensaje(rpta);
//                            }
//                        } else if (tbNotaTemp.getIdEstadoNotaT() == 2) {
//                            respuesta.setId(TO_Respuesta.FRACASO);
//                            rpta = "LA NOTA YA HA SIDO PAGADO EL D&Iacute;A " + new Fecha(tbNotaTemp.getFechaCancelado()).getFecha();
//                            respuesta.setMensaje(rpta);
//                        } else {
//                            respuesta.setId(TO_Respuesta.FRACASO);
//                            rpta = "LA NOTA NO PUEDE CANCELARSE, ESTADO_NOTA=" + tbNotaTemp.getIdEstadoNotaT();
//                            respuesta.setMensaje(rpta);
//                        }
//                    } else {
//                        TbProvincia tbProvincia = servicioListas1.buscarProvincia(idProvincia);
//                        TbDistrito tbDistrito = servicioListas1.buscarDistrito(idProvincia, idDistrito);
//                        respuesta.setId(TO_Respuesta.FRACASO);
//                        respuesta.setMensaje("YA SE A LIQUIDADO EL D&Iacute;A EN " + tbProvincia.getDescripcionProvincia() + " - " + tbDistrito.getDescripcionDistrito());
//                    }
//
//                } catch (ExceptionAdministrarPagos eap) {
//                    respuesta.setId(TO_Respuesta.FRACASO);
//                    respuesta.setMensaje(eap.getMessage());
//                } catch (Exception e) {
//                    respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
//                    rpta = "EXCEPCI&Oacute;N AL PAGAR NOTA, C&Oacute;DIGO= " + codigoRecibo[3] + " , " + e.toString();
//                    respuesta.setMensaje(rpta);
//                    verlog.warn("===pagarReciboNota==> " + e.toString(), e);
//                }
//            } else {
//                respuesta.setId(TO_Respuesta.FRACASO);
//                rpta = "LA NOTA NO EXISTE";
//                respuesta.setMensaje(rpta);
//            }
//        } else {
//            respuesta.setId(TO_Respuesta.FRACASO);
//            rpta = "EL C&Oacute;DIGO ES INCORRECTO";
//            respuesta.setMensaje(rpta);
//        }
//        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "pagarReciboFacturacion.htm")
    public @ResponseBody
    String pagarReciboFacturacion(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        String codrec = null;
        try {
            TO_ReciboPagado toReciboPagado;
            JSONObject jsono = JSONObject.fromObject(Util_Request.getString(request, "datos"));
            PagoRecibo pagoRecibo = (PagoRecibo) JSONObject.toBean(jsono, getJsonConfigPagoRecibo());
            codrec = pagoRecibo.getCodigoRecibo() == null ? "**" : pagoRecibo.getCodigoRecibo();
//            Integer idTipoPago = (idTipoPago = Util_Request.getInt(request, "idTipoPago")) == null ? 0 : idTipoPago;
            String[] codigoRecibo = Funciones.getCodigosRecibo(codrec);
//            PagoRecibo pagoRecibo = new PagoRecibo(codigoRecibo[0], codigoRecibo[1], codigoRecibo[2], idTipoPago);
            pagoRecibo.setSerie(codigoRecibo[0]);
            pagoRecibo.setCodigo(codigoRecibo[1]);
            pagoRecibo.setVerficacion(codigoRecibo[2]);
            toReciboPagado = delegateRecaudacion.pagarReciboFacturacion(pagoRecibo);
            toReciboPagado.setNumReciboPagado(codigoRecibo[3]);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(toReciboPagado).toString());
            respuesta.setMensaje("EL RECIBO DE FACTURACION " + codigoRecibo[3] + " HA SIDO PAGADO EN EL SISTEMA. TICKET Nro " + toReciboPagado.getIdCorrTicket());
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.getMessage());
            verlog.warn("pagarReciboFacturacion.htm --------- " + codrec, ec.getMessage());
        } catch (RuntimeException re) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(re.getMessage());
            verlog.warn("pagarReciboFacturacion.htm --------- " + codrec, re);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(e.getMessage());
            verlog.warn("pagarReciboFacturacion.htm --------- " + codrec, e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
//        String rpta = "Sin ejecutar acci&oacute;n";//, s1 = "", s2 = "", s3 = "";
//        String codrec = request.getParameter("codrec") != null ? request.getParameter("codrec").toString().trim() : "**";
//        Integer idTipoPago = Integer.parseInt(request.getParameter("idTipoPago") == null ? "0" : request.getParameter("idTipoPago"));//Util_Request.getInt(request,request.getParameter("idTipoPago"));
//        String[] codigoRecibo = new String[4];
//        int idProvincia = -1;
//        int idDistrito = -1;
//        TO_Respuesta respuesta = new TO_Respuesta();
//        codigoRecibo = Funciones.getCodigosRecibo(codrec);
//
//        if (codigoRecibo[3].length() == 15) {
//            TbReciboFacturacion tbReciboFacturacion = null;
//            try {
//                boolean cajeroCerrado = delegateRecaudacion.isCajeroCerrado(servicioUsuario.getDniUsuario());
//                if(cajeroCerrado){
//                    throw new ExceptionAdministrarPagos("CAJA CERRADA. NO PUEDE RECAUDAR");
//                }
//                boolean oficinaCerrada = delegateRecaudacion.isOficinaCerrada(servicioUsuario.getDniUsuario());
//                if(oficinaCerrada){
//                    throw new ExceptionAdministrarPagos("OFICINA CERRADA, NO PUEDE RECAUDAR");
//                }
//                tbReciboFacturacion = delegateRecaudacion.buscarReciboFacturacion(codigoRecibo[0], codigoRecibo[1], codigoRecibo[2]);
//                if (tbReciboFacturacion != null) {
//                    if (tbReciboFacturacion.getIdEstadoReciboT() == 1) {
//                        tbReciboFacturacion.setTbTipoPagoRecibo(new TbTipoPagoRecibo(idTipoPago));
//                        boolean estaEnSaneamiento = false;
//                        if (delegateRecaudacion.pagarReciboFacturacion(tbReciboFacturacion, false)) {
//                            respuesta.setId(TO_Respuesta.EXITO);
//                            rpta = "EL RECIBO DE FACTURACION " + codigoRecibo[3] + " HA SIDO PAGADO EN EL SISTEMA";
//                            respuesta.setMensaje(rpta);
//                        } else if (tbReciboFacturacion.getIdEstadoReciboT() == 1) {
//                            respuesta.setId(TO_Respuesta.FRACASO);
//                            rpta = "UN ERROR INTERNO IMPIDE PAGAR ESTE RECIBO DE FACTURACION";
//                            respuesta.setMensaje(rpta);
//                        }
//                    } else if (tbReciboFacturacion.getIdEstadoReciboT() == 2) {
//                        respuesta.setId(TO_Respuesta.FRACASO);
//                        rpta = "EL RECIBO DE FACTURACION YA HA SIDO PAGADO EL D&Iacute;A " + new Fecha(tbReciboFacturacion.getFechaCancelado()).getFecha();
//                        respuesta.setMensaje(rpta);
//                    }
//                } else {
//                    respuesta.setId(TO_Respuesta.FRACASO);
//                    rpta = "EL RECIBO DE FACTURACION NO EXISTE";
//                    respuesta.setMensaje(rpta);
//                }
//            } catch (ExceptionAdministrarPagos e) {
//                respuesta.setId(TO_Respuesta.FRACASO);
//                rpta = "" + e.toString();
//                respuesta.setMensaje(rpta);
//            } catch (Exception e) {
//                respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
//                rpta = "EXCEPCI&Oacute;N AL PAGAR CON RECIBO DE FACTURACION " + codigoRecibo[3] + " <BR> " + e.toString();
//                respuesta.setMensaje(rpta);
//                verlog.warn("===pagarReciboFacturacion==> " + e.toString(), e);
//            }
//        }

    }

    @RequestMapping(value = "pagarReciboSaneamiento.htm")
    public @ResponseBody
    String pagarReciboSaneamiento(HttpServletRequest request) {
        String rpta = "Sin ejecutar acci&oacute;n";//, s1 = "", s2 = "", s3 = "";
//        String codrec = request.getParameter("codrec") != null ? request.getParameter("codrec").toString().trim() : "**";
//        Integer idTipoPago = Integer.parseInt(request.getParameter("idTipoPago") == null ? "0" : request.getParameter("idTipoPago"));//Util_Request.getInt(request,request.getParameter("idTipoPago"));
        String[] codigoRecibo = new String[4];
        TO_Respuesta respuesta = new TO_Respuesta();
        TO_ReciboPagado toReciboPagado = null;
        try {
            JSONObject jsono = JSONObject.fromObject(Util_Request.getString(request, "datos"));
            PagoRecibo pagoRecibo = (PagoRecibo) JSONObject.toBean(jsono, getJsonConfigPagoRecibo());
            String codrec = pagoRecibo.getCodigoRecibo() == null ? "**" : pagoRecibo.getCodigoRecibo();
            codigoRecibo = Funciones.getCodigosRecibo(codrec);
            if (codigoRecibo[3].length() == 15 || codigoRecibo[3].length() == 16) {
                TbReciboFacturacion tbReciboFacturacion = null;
                try {
                    tbReciboFacturacion = delegateRecaudacion.buscarReciboFacturacion(codigoRecibo[0], codigoRecibo[1], codigoRecibo[2]);
                    if (tbReciboFacturacion != null) {
                        if (tbReciboFacturacion.getIdEstadoReciboT() == 1) {
                            tbReciboFacturacion.setTbTipoPagoRecibo(new TbTipoPagoRecibo(pagoRecibo.getIdTipoPagoT()));
                            //pagarReciboFacturacion()
                            boolean estaEnSaneamiento = true;
                            toReciboPagado = delegateRecaudacion.pagarReciboFacturacion(tbReciboFacturacion, estaEnSaneamiento, pagoRecibo);
                            if (toReciboPagado != null) {
                                toReciboPagado.setNumReciboPagado(codigoRecibo[3]);
                                respuesta.setId(TO_Respuesta.EXITO);
                                rpta = "EL RECIBO DE FACTURACION " + codigoRecibo[3] + " HA SIDO PAGADO EN EL SISTEMA";
                                respuesta.setMensaje(rpta);
                                respuesta.setData(JSONSerializer.toJSON(toReciboPagado).toString());
                            } else if (tbReciboFacturacion.getIdEstadoReciboT() == 1) {
                                respuesta.setId(TO_Respuesta.FRACASO);
                                rpta = "UN ERROR INTERNO IMPIDE PAGAR ESTE RECIBO DE FACTURACION";
                                respuesta.setMensaje(rpta);
                            }
                        } else if (tbReciboFacturacion.getIdEstadoReciboT() == 2) {
                            respuesta.setId(TO_Respuesta.FRACASO);
                            rpta = "EL RECIBO DE FACTURACION YA HA SIDO PAGADO EL D&Iacute;A " + new Fecha(tbReciboFacturacion.getFechaCancelado()).getFecha();
                            respuesta.setMensaje(rpta);
                        }
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        rpta = "EL RECIBO DE FACTURACION NO EXISTE";
                        respuesta.setMensaje(rpta);
                    }
                } catch (ExceptionAdministrarPagos e) {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    rpta = "" + e.toString();
                    respuesta.setMensaje(rpta);
                } catch (Exception e) {
                    respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
                    rpta = "EXCEPCI&Oacute;N AL PAGAR CON RECIBO DE FACTURACION " + codigoRecibo[3] + " <BR> " + e.toString();
                    respuesta.setMensaje(rpta);
                    verlog.warn("===pagarReciboFacturacion==> " + e.toString(), e);
                }
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta = "EXCEPCI&Oacute;N AL PAGAR CON RECIBO DE FACTURACION " + e.toString();
            respuesta.setMensaje(rpta);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "pagarReciboFacturacionCheque.htm")
    public @ResponseBody
    String pagarReciboFacturacionCheque(HttpServletRequest request) {
        String rpta = "Sin ejecutar acci&oacute;n";//, s1 = "", s2 = "", s3 = "";
        String num_cheque = request.getParameter("num_cheque");
        Integer id_banco = Util_Request.getInt(request, "id_banco");
        float monto = Util_Request.getFloat(request, "monto");
        TO_Respuesta respuesta = new TO_Respuesta();
        TO_ReciboPagado toReciboPagado = null;
        JSONArray listaRecibos = JSONArray.fromObject(request.getParameter("listaRecibos"));
        List<String> lista_recibos = new ArrayList<String>();
        for (int i = 1; i < listaRecibos.size(); i++) {
            lista_recibos.add(listaRecibos.getString(i));
        }
//        for (int i = 0; i < lista_recibos.size(); i++)
//            verlog.debug("" + lista_recibos.get(i));
        try {
            boolean cajeroCerrado = delegateRecaudacion.isCajeroCerrado(servicioUsuario.getDniUsuario());
            if (cajeroCerrado) {
                throw new ExceptionAdministrarPagos("CAJA CERRADA. NO PUEDE RECAUDAR");
            }
            boolean oficinaCerrada = delegateRecaudacion.isOficinaCerrada(servicioUsuario.getDniUsuario());
            if (oficinaCerrada) {
                throw new ExceptionAdministrarPagos("OFICINA CERRADA, NO PUEDE RECAUDAR");
            }
            TbCheque tbCheque = new TbCheque();
            tbCheque.setCodigoCheque(num_cheque);
            //tbCheque.setIdBanco(id_banco);
            tbCheque.setMonto(new BigDecimal(monto));
            //boolean exito=delegateRecaudacion.pagarReciboFacturacionCheque(num_cheque, id_banco, monto);
            //FALTA VERIFICAR SI ESTADO DEL RECIBO ES 1
            toReciboPagado = delegateRecaudacion.pagarReciboFacturacionCheque(tbCheque, lista_recibos);
            if (toReciboPagado != null) {
                toReciboPagado.setNumReciboPagado(num_cheque);
                respuesta.setId(TO_Respuesta.EXITO);
                rpta = "LOS RECIBOS DE LA LISTA FUERON PAGADOS EXITOSAMENTE CON EL CHEQUE " + num_cheque + ". TICKET Nro " + toReciboPagado.getIdCorrTicket();
                respuesta.setMensaje(rpta);
                respuesta.setData(JSONSerializer.toJSON(toReciboPagado).toString());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                rpta = "UN ERROR INTERNO IMPIDE PAGAR LOS RECIBOS,";
                respuesta.setMensaje(rpta);
            }
        } catch (ExceptionAdministrarPagos eap) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(eap.getMessage());
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta = "EXCEPCI&Oacute;N AL PAGAR CON CHEQUE " + num_cheque + " , " + e.toString();
            respuesta.setMensaje(rpta);
            verlog.warn("===pagarReciboFacturacionCheque==> " + e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarReciboFacturacionCheque.htm")
    public @ResponseBody//Cuando se va a cancelar con cheque
    String buscarReciboFacturacion(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        JSONArray miJsonArray = new JSONArray();
        List<TableBeanBinding_SuministroReciboFacturacion> tbbsrf = null;
        //TableBeanBinding_SuministroReciboFacturacion tbbsrf = null;
        Long inscripcionOgrupo = Util_Request.getLong(request, "inscripcion_grupo");
        int tipoBusqueda = Util_Request.getInt(request, "tipo_busqueda");
        try {

            if (tipoBusqueda == 1 || tipoBusqueda == 2) {
                if (tipoBusqueda == 1) {
                    delegateCatastro.verificarSuministro(inscripcionOgrupo);
                }
                tbbsrf = delegateRecaudacion.buscarReciboFacturacion(inscripcionOgrupo, tipoBusqueda);//sp_rec_buscarrecibofacnumins(?,?)
                if (tbbsrf.size() > 0) {
                    rpta.setId(TO_Respuesta.EXITO);
                    if (tipoBusqueda == 1) {
                        rpta.setMensaje("SE ENCONTR&Oacute; RECIBO " + tbbsrf.get(0).getId() + " PARA SUMINISTRO " + inscripcionOgrupo);
                    } else {
                        rpta.setMensaje("SE ENCONTR&Oacute; " + tbbsrf.size() + " RECIBO(S) PARA GRUPO " + inscripcionOgrupo);
                    }
                    for (TableBeanBinding_SuministroReciboFacturacion aux : tbbsrf) {
                        miJsonArray.add(aux);
                    }
                    rpta.setData(JSONSerializer.toJSON(miJsonArray).toString());
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("NO SE ENCONTR&Oacute; RECIBO DE FACTURACI&Oacute;N ");
                }
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("PAR&Aacute;METRO INV&Aacute;LIDO");
            }
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "detallarrecibofacturacion.htm")
    public @ResponseBody
    String detallarReciboFacturacion(HttpServletRequest request) {

        TO_Respuesta respuesta = new TO_Respuesta();
        String[] codigoRecibo = new String[4];
        codigoRecibo = Funciones.getCodigosRecibo(Util_Request.getString(request, "codrec"));
        if (codigoRecibo[3].length() == 15 || codigoRecibo[3].length() == 16) {
            try {
                delegateRecaudacion.verificarUsuarioRecaudador();
                boolean cajeroCerrado = delegateRecaudacion.isCajeroCerrado(servicioUsuario.getDniUsuario());
                if (cajeroCerrado) {
                    throw new ExceptionRecaudacion("CAJA CERRADA. NO PUEDE RECAUDAR");
                }
                boolean oficinaCerrada = delegateRecaudacion.isOficinaCerrada(servicioUsuario.getDniUsuario());
                if (oficinaCerrada) {
                    throw new ExceptionRecaudacion("OFICINA CERRADA, NO PUEDE RECAUDAR");
                }
                TbReciboFacturacion tbReciboFacturacion = delegateRecaudacion.buscarReciboFacturacion(codigoRecibo[0], codigoRecibo[1], codigoRecibo[2]);
                if (tbReciboFacturacion != null) {
                    if (tbReciboFacturacion.getFlagSaneado() && delegateRecaudacion.getPredioDeudasPendientesRecibosXIdCorrRecFac(tbReciboFacturacion.getIdCorrRecfac()) == null) {
                        throw new ExceptionRecaudacion("RECIBO SE ENCUENTRA SANEADO PERO NO EXISTE EN DEUDAS PENDIENTES DEL PREDIO");
                    }
                    List<TbReciboFacturacionCargos> lista = delegateRecaudacion.buscarTbReciboFacturacionCargos(tbReciboFacturacion.getIdCorrRecfac());
                    if (lista != null) {
                        if (!lista.isEmpty()) {
                            List<TO_DetalleReciboFacturacion> detalleReciboFacturacions = new ArrayList<TO_DetalleReciboFacturacion>();
                            for (TbReciboFacturacionCargos tbReciboFacturacionCargos : lista) {
                                if (tbReciboFacturacionCargos.getTbConceptos().getIdConcepto() != Parametro.IdConcepto_IGV.getInt() && tbReciboFacturacionCargos.getTbConceptos().getIdConcepto() != Parametro.IdConcepto_REDONDEO.getInt()) {
                                    detalleReciboFacturacions.add(new TO_DetalleReciboFacturacion(
                                            tbReciboFacturacionCargos.getTbConceptos().getIdConcepto(),
                                            tbReciboFacturacionCargos.getConceptoCargo(),
                                            BigDecimal.ZERO,
                                            tbReciboFacturacionCargos.getMontoCargado()));
                                }
                            }
                            //TbPredioDeudasPendientesRecibos tbPredioDeudasPendientesRecibos=null;
                            //if(tbReciboFacturacion.getFlagSaneado())
                            //    tbPredioDeudasPendientesRecibos = delegateRecaudacion.getPredioDeudasPendientesRecibosXIdCorrRecFac(tbReciboFacturacion.getIdCorrRecfac());

                            detalleReciboFacturacions.add(new TO_DetalleReciboFacturacion(-1, "SUBTOTAL", tbReciboFacturacion.getMontoPendienteNoImponible(), tbReciboFacturacion.getMontoPendiente()));

                            detalleReciboFacturacions.add(new TO_DetalleReciboFacturacion(-1, "IGV " + Double.parseDouble(tbReciboFacturacion.getIgvUtilizado()) * 100 + " %", BigDecimal.ZERO, tbReciboFacturacion.getIgvCalculado()));
                            detalleReciboFacturacions.add(new TO_DetalleReciboFacturacion(-1, "REDONDEO", BigDecimal.ZERO, tbReciboFacturacion.getRedondeo()));
                            //detalleReciboFacturacions.add(new TO_DetalleReciboFacturacion(-1, "TOTAL A PAGAR", BigDecimal.ZERO, tbReciboFacturacion.getTotalPendiente()));
                            boolean flag_saneado = tbReciboFacturacion.getFlagSaneado();
                            Long id_corr_rec_fac = tbReciboFacturacion.getIdCorrRecfac();
                            TbPredioDeudasPendientesRecibos tbpdp = delegateRecaudacion.getPredioDeudasPendientesRecibosXIdCorrRecFac(id_corr_rec_fac);
                            if (tbpdp == null) {
                                verlog.debug("flag_saneado: " + flag_saneado + "\nid_corr_rec_fac: " + id_corr_rec_fac + "\nTbPredioDeudasPendientesRecibos: " + tbpdp);
                            }
                            if (flag_saneado) {
                                verlog.debug("MontoSaneamiento:" + (tbpdp).getMontoSaneamiento());
                            }
                            BigDecimal total_pendiente = tbReciboFacturacion.getTotalPendiente();
                            verlog.debug("total_pendiente:" + total_pendiente);
                            detalleReciboFacturacions.add(new TO_DetalleReciboFacturacion(-1, "TOTAL A PAGAR " + ((tbReciboFacturacion.getFlagSaneado()) ? "(MODIFICADO)" : ""), BigDecimal.ZERO, (tbReciboFacturacion.getFlagSaneado()) ? (delegateRecaudacion.getPredioDeudasPendientesRecibosXIdCorrRecFac(tbReciboFacturacion.getIdCorrRecfac())).getMontoSaneamiento() : tbReciboFacturacion.getTotalPendiente()));

                            JSONObject jsono = new JSONObject();
                            jsono.put("codigo_recibo", codigoRecibo[3]);
                            jsono.put("nombre_cliente", tbReciboFacturacion.getIdCliente() + " - " + tbReciboFacturacion.getNombreCompletoCliente());
                            jsono.put("direccion_suministro", tbReciboFacturacion.getDireccionCompleta());
                            jsono.put("nro_suministro", tbReciboFacturacion.getTbSuministro().getNumInscripcion());
                            jsono.put("detalle_recibo", detalleReciboFacturacions);
                            jsono.put("idEstado", tbReciboFacturacion.getIdEstadoReciboT());
                            TbTipoPagoRecibo tipoPago = tbReciboFacturacion.getTbTipoPagoRecibo();
                            jsono.put("idTipoPago", (tipoPago == null) ? "0" : tbReciboFacturacion.getTbTipoPagoRecibo().getIdCorrTipoPagoRecibo());
                            respuesta.setId(TO_Respuesta.EXITO);
                            Fecha vencimiento = new Fecha(tbReciboFacturacion.getFechaVencimiento());
                            jsono.put("fechaVencimientoRecibo", vencimiento.getFecha());

                            TO_Respuesta respuestaRecibo = delegateRecaudacion.verificarPagarReciboFacturacion(tbReciboFacturacion);
                            jsono.put("aptoParaPagar", respuestaRecibo.getId());
                            jsono.put("mensaje", respuestaRecibo.getMensaje());
                            respuesta.setData(JSONSerializer.toJSON(jsono).toString());

                        } else {
                            respuesta.setId(TO_Respuesta.FRACASO);
                            respuesta.setMensaje("NO SE ENCONTR&Oacute; CARGOS DE RECIBO CON C&Oacute;DIGO " + codigoRecibo[3]);
                            verlog.debug("===LISTA VACIA===");
                        }
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("ERROR: AL OBTENER LOS CARGOS  DEL RECIBO DE FACTURACION. NO EXISTEN CARGOS");
                        verlog.debug("===LISTA NULA===");
                    }
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("NO SE ENCONTR&Oacute; RECIBO CON C&Oacute;DIGO " + codigoRecibo[3]);
                }

            } catch (ExceptionRecaudacion e) {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("EXCEPCI&Oacute;N: AL BUSCAR RECIBO CON C&Oacute;DIGO= " + codigoRecibo[3] + " , " + e.toString());
                verlog.warn("===ERROR EN detallarrecibofacturacion==> " + e.toString(), e);
                verlog.warn(e.toString(), e);
            } catch (Exception e) {
                respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
                respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
                verlog.warn("===ERROR EN detallarrecibofacturacion==> " + e.toString(), e);
                verlog.warn(e.toString(), e);
                e.printStackTrace();
            }
        } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("C&Oacute;DIGO DE RECIBO INCORRECTO");
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "detallarrecibocolateral.htm")
    public @ResponseBody
    String detallarReciboColateral(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        String[] codigoRecibo = new String[4];
        try {
            String codrec = request.getParameter("codrec") != null ? request.getParameter("codrec").trim() : "**";
            if (codrec.trim().isEmpty()) {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("ERROR: N&Uacute;MERO DE RECIBO COLATERAL NO PUEDE SER VAC&Iacute;O");
            } else if (codrec.compareTo("**") != 0) {
                codigoRecibo = Funciones.getCodigosRecibo(codrec);
                //devuelve las partes del recibo: codigo[0]=serie, codigo[1]= num de recibo, codigo[2]=verificacion, codigo[3]= recibo
            }
            //if (codrec.length() == 15) {
            if (codigoRecibo[3].length() == 15 || codigoRecibo[3].length() == 16) {
                TbReciboColateral recibocolateraltemporal;
                delegateRecaudacion.verificarUsuarioRecaudador();
                boolean cajeroCerrado = delegateRecaudacion.isCajeroCerrado(servicioUsuario.getDniUsuario());
                if (cajeroCerrado) {
                    throw new ExceptionAdministrarPagos("CAJA CERRADA. NO PUEDE RECAUDAR");
                }
                boolean oficinaCerrada = delegateRecaudacion.isOficinaCerrada(servicioUsuario.getDniUsuario());
                if (oficinaCerrada) {
                    throw new ExceptionAdministrarPagos("OFICINA CERRADA, NO PUEDE RECAUDAR");
                }
                recibocolateraltemporal = delegateRecaudacion.buscarReciboColateral(codigoRecibo[0], codigoRecibo[1], codigoRecibo[2]);

                if (recibocolateraltemporal != null) {
                    JSONObject obj = new JSONObject();
                    //try {
                    List<rec_TableBeanBinding_DetalleReciboColat> detalleRecibo = delegateRecaudacion.getDetalleRecibo(
                            recibocolateraltemporal.getReccolSerie(),
                            recibocolateraltemporal.getReccolCodigo(),
                            recibocolateraltemporal.getReccolVerificacion());
                    if (detalleRecibo != null) {
                        if (detalleRecibo.size() > 0) {
                            detalleRecibo.add(new rec_TableBeanBinding_DetalleReciboColat(-1, "SUB-TOTAL", recibocolateraltemporal.getMontoPendiente()));
                            detalleRecibo.add(new rec_TableBeanBinding_DetalleReciboColat(-1, "IGV " + recibocolateraltemporal.getIgvUtilizado(), recibocolateraltemporal.getIgvCalculado()));
                            detalleRecibo.add(new rec_TableBeanBinding_DetalleReciboColat(-1, "REDONDEO", recibocolateraltemporal.getRedondeo()));
                            detalleRecibo.add(new rec_TableBeanBinding_DetalleReciboColat(-1, "TOTAL", recibocolateraltemporal.getTotalPendiente()));

                            TbSolicitudServicio tbss = delegateMac.buscarSolicitudServicio_DC(recibocolateraltemporal.getTbSolicitudServicio().getNumSolicitud());//getTbSolicitudServicio().getNumSolicitud()

                            TbSolicitudClienteRucEstablecimiento tscre = tbss.getTbSolicitudClienteRucEstablecimiento();
                            String nombres = "", direccion;
                            List<String> datosUsuarioRecibo = new ArrayList();
                            List<TbSolicitudDatosComplementarios> temp = (List<TbSolicitudDatosComplementarios>) tbss.getTbSolicitudDatosComplementariosCollection();//getTbSolicitudDatosComplementariosCollection()
                            TbSolicitudDatosComplementarios tsdc = temp.get(0);

                            for (TbSolicitudDatosComplementarios tsdc_temp : temp) {
                                if (tsdc_temp.getNombre() != null && tsdc_temp.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT().equals(Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal())) {
                                    if (tsdc_temp.getIdTipoDocumentoT().equals(Parametro.IdTipoDocumentoT_RUC.getVal())) {
                                        nombres = tsdc.getCodigoCliente().trim() + " - " + tsdc_temp.getNombre();
                                    } else {
                                        nombres = tsdc.getCodigoCliente().trim() + " - " + tsdc_temp.getApellidoPaterno() + " " + tsdc_temp.getApellidoMaterno() + ", " + tsdc_temp.getNombre();
                                    }
                                    break;
                                }
                            }
                            datosUsuarioRecibo.add(nombres);
                            String provincia = delegateCatastro.buscarProvincia(tsdc.getIdProvincia()).getDescripcion();
                            String distrito = delegateCatastro.buscarDistrito(tsdc.getIdProvincia(), tsdc.getIdDistrito()).getDescripcion();
                            direccion = tsdc.getDireccion() + ", " + distrito + "-" + provincia;
                            datosUsuarioRecibo.add(direccion);
                            datosUsuarioRecibo.add(codigoRecibo[3]);

                            JSONObject jsono = new JSONObject();
                            jsono.put("detalleRecibo", detalleRecibo);
                            jsono.put("datosUsuarioRecibo", datosUsuarioRecibo);
                            jsono.put("numSolicitud", tbss.getNumSolicitud());
                            jsono.put("establecimiento", tscre == null ? null : tscre.getRazonSocial());
                            //jsono.put("idEstado", recibocolateraltemporal.getIdEstadoReciboT());
                            TbTipoPagoRecibo tipoPago = recibocolateraltemporal.getTbTipoPagoRecibo();
                            jsono.put("idTipoPago", (tipoPago == null) ? "0" : recibocolateraltemporal.getTbTipoPagoRecibo().getIdCorrTipoPagoRecibo());
                            jsono.put("estaVencido", false);
                            Fecha vencimiento = new Fecha(recibocolateraltemporal.getFechaVencimiento());
                            jsono.put("fechaVencimientoRecibo", vencimiento.getFecha());
                            obj.put("data", JSONSerializer.toJSON(jsono).toString());
                            respuesta.setId(TO_Respuesta.EXITO);

                            TO_Respuesta rptaColateral = delegateRecaudacion.verificarPagarReciboColateral(recibocolateraltemporal, tbss);
                            obj.put("aptoParaPagar", rptaColateral.getId());
                            obj.put("mensaje", rptaColateral.getMensaje());
                            respuesta.setData(JSONSerializer.toJSON(obj).toString());
                            respuesta.setId(TO_Respuesta.EXITO);
                        } else {
                            respuesta.setId(TO_Respuesta.FRACASO);
                            respuesta.setMensaje("ERROR: AL OBTENER DETALLE DEL RECIBO COLATERAL, NO EXISTE DETALLE");
                            verlog.debug("===LISTA VACIA===");
                        }
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("ERROR: AL OBTENER DETALLE DEL RECIBO COLATERAL, NO EXISTE DETALLE");
                        verlog.debug("===LISTA NULA===");
                    }
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("NO SE ENCONTR&Oacute; RECIBO COLATERAL CON C&Oacute;DIGO " + codigoRecibo[3]);
                }

            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("ERROR: EL C&Oacute;DIGO ES INCORRECTO");
            }

        } catch (ExceptionAdministrarPagos eap) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(eap.toString());
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "detallarrecibonota.htm")
    public @ResponseBody
    String detallarReciboNota(HttpServletRequest request) {

        TO_Respuesta respuesta = new TO_Respuesta();
        String[] codigoRecibo = new String[4];

        try {
            codigoRecibo = Funciones.getCodigosRecibo(Util_Request.getString(request, "codrec"));
            if (codigoRecibo[3].length() == 15 || codigoRecibo[3].length() == 16) {
                delegateRecaudacion.verificarUsuarioRecaudador();
                boolean cajeroCerrado = delegateRecaudacion.isCajeroCerrado(servicioUsuario.getDniUsuario());
                if (cajeroCerrado) {
                    throw new ExceptionAdministrarPagos("CAJA CERRADA. NO PUEDE RECAUDAR");
                }
                boolean oficinaCerrada = delegateRecaudacion.isOficinaCerrada(servicioUsuario.getDniUsuario());
                if (oficinaCerrada) {
                    throw new ExceptionAdministrarPagos("OFICINA CERRADA, NO PUEDE RECAUDAR");
                }
                TbNota tbNotaTemp = delegateRecaudacion.buscarReciboNota(codigoRecibo[0], codigoRecibo[1], codigoRecibo[2]);
                if (tbNotaTemp != null) {
                    Parametro tipoNota = Parametro.getTipoNota(tbNotaTemp.getIdTipoNota());
                    if (tipoNota == null) {
                        throw new ExceptionAdministrarPagos("TIPO DE NOTA NO ENCONTRADO");
                    }
                    switch (tipoNota) {
                        case IdTipoNotaT_PAGO: // SÓLO NOTAS DE PAGO SE PUEDEN CANCELAR EN ESTA OPCIÓN
                            break;
                        default:
                            throw new ExceptionAdministrarPagos("ES NOTA DE " + tipoNota.getDescripcion() + ". NO SE PUEDE CANCELAR EN ESTA OPCIÓN.");
                    }
                    JSONObject obj = new JSONObject();
                    List<rec_TableBeanBinding_DetalleReciboNota> detalleReciboNota = delegateRecaudacion.getDetalleReciboNota(tbNotaTemp.getIdCorrTbNota());
                    List<rec_TableBeanBinding_DetalleReciboNota> listaEliminarIGVRedondeo = new ArrayList<rec_TableBeanBinding_DetalleReciboNota>(1);
                    if (detalleReciboNota != null) {
                        if (detalleReciboNota.size() > 0) {
                            for (rec_TableBeanBinding_DetalleReciboNota temp : detalleReciboNota) {
                                if (temp.getId_concepto() == Parametro.IdConcepto_IGV.getInt()) {
                                    listaEliminarIGVRedondeo.add(temp);
                                }
                                if (temp.getId_concepto() == Parametro.IdConcepto_REDONDEO.getInt()) {
                                    listaEliminarIGVRedondeo.add(temp);
                                }
                            }

                            if (!listaEliminarIGVRedondeo.isEmpty()) {
                                detalleReciboNota.removeAll(listaEliminarIGVRedondeo);
                            }
                            detalleReciboNota.add(new rec_TableBeanBinding_DetalleReciboNota(-1L, -1L, "SUB-TOTAL", tbNotaTemp.getMontoPendiente()));
                            detalleReciboNota.add(new rec_TableBeanBinding_DetalleReciboNota(-1L, -1L, "IGV " + tbNotaTemp.getIgvUtilizado(), tbNotaTemp.getIgvCalculado()));
                            detalleReciboNota.add(new rec_TableBeanBinding_DetalleReciboNota(-1L, -1L, "REDONDEO", tbNotaTemp.getRedondeo()));
                            detalleReciboNota.add(new rec_TableBeanBinding_DetalleReciboNota(-1L, -1L, "TOTAL", tbNotaTemp.getTotalPagoUsuario()));
                            //verlog.debug("=>" + ((rec_TableBeanBinding_DetalleReciboNota) detalleReciboNota.get(0)).getId_concepto() + "/" + ((rec_TableBeanBinding_DetalleReciboNota) detalleReciboNota.get(0)).getConcepto_cargo() + "/" + ((rec_TableBeanBinding_DetalleReciboNota) detalleReciboNota.get(0)).getMonto_cargado());

                            TbSolicitudServicio tbss = delegateMac.buscarSolicitudServicio_DC(tbNotaTemp.getNumSolicitud());//getTbSolicitudServicio().getNumSolicitud()

                            TbSolicitudClienteRucEstablecimiento tscre = tbss == null ? null : tbss.getTbSolicitudClienteRucEstablecimiento();
                            List<TbSolicitudDatosComplementarios> temp = tbss == null ? new ArrayList<TbSolicitudDatosComplementarios>() : (List<TbSolicitudDatosComplementarios>) tbss.getTbSolicitudDatosComplementariosCollection();
                            String direccion = "";
                            for (TbSolicitudDatosComplementarios tsdc_temp : temp) {
                                if (tsdc_temp.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT().equals(Parametro.IdTipoComplementoSolicitudT_PREDIO.getVal())) {
                                    direccion = tsdc_temp.getDireccion();
                                    break;
                                }
                            }
                            boolean permitirAnulados = false;
                            direccion = tbss == null ? delegateCatastro.buscarSuministro(tbNotaTemp.getNumInscripcion(), permitirAnulados).getDireccionPredio() : direccion;
                            List<String> datosUsuarioReciboNota = new ArrayList();
                            String provincia = delegateCatastro.buscarProvincia(tbss == null ? tbNotaTemp.getIdProvincia() : tbss.getIdProvincia()).getDescripcion();
                            String distrito = delegateCatastro.buscarDistrito(tbss == null ? tbNotaTemp.getIdProvincia() : tbss.getIdProvincia(), tbss == null ? tbNotaTemp.getIdDistrito() : tbss.getIdDistrito()).getDescripcion();
                            datosUsuarioReciboNota.add(tbNotaTemp.getIdCliente() + " - " + tbNotaTemp.getNombreCompletoCliente());
                            datosUsuarioReciboNota.add(direccion + ", " + distrito + " - " + provincia);
                            datosUsuarioReciboNota.add(codigoRecibo[3]);

                            JSONObject jsono = new JSONObject();
                            jsono.put("detalleReciboNota", detalleReciboNota);
                            jsono.put("datosUsuarioReciboNota", datosUsuarioReciboNota);
                            jsono.put("numSolicitud", tbNotaTemp.getNumSolicitud());
                            jsono.put("establecimiento", tscre == null ? null : tscre.getRazonSocial());
                            respuesta.setId(TO_Respuesta.EXITO);
                            TbTipoPagoRecibo tipoPago = tbNotaTemp.getTbTipoPagoRecibo();
                            obj.put("idTipoPago", (tipoPago == null) ? "0" : tbNotaTemp.getTbTipoPagoRecibo().getIdCorrTipoPagoRecibo());
                            obj.put("data", JSONSerializer.toJSON(jsono).toString());
                            Fecha vencimiento = new Fecha(tbNotaTemp.getFechaVencimiento());
                            obj.put("fechaVencimientoRecibo", vencimiento.getFecha());
                            TO_Respuesta rptaNota = delegateRecaudacion.verificarPagarNota(tbNotaTemp, tbss);
                            obj.put("aptaParaPagar", rptaNota.getId());

                            obj.put("mensaje", rptaNota.getMensaje());
                            respuesta.setData(JSONSerializer.toJSON(obj).toString());

                        } else {
                            respuesta.setId(TO_Respuesta.FRACASO);
                            respuesta.setMensaje("ERROR: AL OBTENER DETALLE DE LA NOTA, NO EXISTE DETALLE");
                            verlog.debug("===LISTA VACIA===");
                        }
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("ERROR: AL OBTENER DETALLE DE LA NOTA, NO EXISTE DETALLE");
                        verlog.debug("===LISTA NULA===");
                    }
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("NO SE ENCONTR&Oacute; NOTA CON C&Oacute;DIGO " + codigoRecibo[3]);
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("ERROR: EL C&Oacute;DIGO ES INCORRECTO");
            }
        } catch (ExceptionAdministrarPagos eap) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(eap.getMessage());
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn("===ERROR EN detallarReciboNota==> " + e.toString(), e);
            e.printStackTrace();
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "detallarReciboSaneamiento.htm")
    public @ResponseBody
    String detallarReciboSaneamiento(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        String[] codigoRecibo = new String[4];
        codigoRecibo = Funciones.getCodigosRecibo(Util_Request.getString(request, "codrec"));
        if (codigoRecibo[3].length() == 15 || codigoRecibo[3].length() == 16) {
            try {
                delegateRecaudacion.verificarUsuarioRecaudador();
                //Flags 1:flagAfectadoNota,2:flagEnConvenio,3:flagJudicial,4:flagSaneado
                TbReciboFacturacion tbReciboFacturacion = delegateRecaudacion.buscarReciboXFlag(codigoRecibo[0], codigoRecibo[1], codigoRecibo[2], 4);

                if (tbReciboFacturacion != null) {
                    TbPredioDeudasPendientesRecibos tbPredioDeudasPendientesRecibos = delegateRecaudacion.getPredioDeudasPendientesRecibosXIdCorrRecFac(tbReciboFacturacion.getIdCorrRecfac());
                    List<TbReciboFacturacionCargos> lista = delegateRecaudacion.buscarTbReciboFacturacionCargos(tbReciboFacturacion.getIdCorrRecfac());
                    if (lista != null) {
                        if (tbPredioDeudasPendientesRecibos != null) {

                            List<TO_DetalleReciboFacturacion> detalleReciboFacturacions = new ArrayList<TO_DetalleReciboFacturacion>();
                            for (TbReciboFacturacionCargos tbReciboFacturacionCargos : lista) {
                                detalleReciboFacturacions.add(new TO_DetalleReciboFacturacion(
                                        tbReciboFacturacionCargos.getTbConceptos().getIdConcepto(),
                                        tbReciboFacturacionCargos.getConceptoCargo(),
                                        BigDecimal.ZERO,
                                        tbReciboFacturacionCargos.getMontoCargado()));
                            }

                            detalleReciboFacturacions.add(new TO_DetalleReciboFacturacion(-1, "SUBTOTAL", tbReciboFacturacion.getMontoPendienteNoImponible(), tbReciboFacturacion.getMontoPendiente()));
                            detalleReciboFacturacions.add(new TO_DetalleReciboFacturacion(-1, "IGV " + Double.parseDouble(tbReciboFacturacion.getIgvUtilizado()) * 100 + "%", BigDecimal.ZERO, tbReciboFacturacion.getIgvCalculado()));
                            detalleReciboFacturacions.add(new TO_DetalleReciboFacturacion(-1, "REDONDEO", BigDecimal.ZERO, tbReciboFacturacion.getRedondeo()));
                            //detalleReciboFacturacions.add(new TO_DetalleReciboFacturacion(-1, "TOTAL A PAGAR", BigDecimal.ZERO, tbReciboFacturacion.getTotalPendiente()));
                            detalleReciboFacturacions.add(new TO_DetalleReciboFacturacion(-1, "TOTAL A PAGAR (MODIFICADO)", BigDecimal.ZERO, tbPredioDeudasPendientesRecibos.getMontoSaneamiento()));

                            JSONObject jsono = new JSONObject();
                            jsono.put("codigo_recibo", codigoRecibo[3]);
                            jsono.put("nombre_cliente", tbReciboFacturacion.getIdCliente() + " - " + tbReciboFacturacion.getNombreCompletoCliente());
                            jsono.put("direccion_suministro", tbReciboFacturacion.getDireccionCompleta());
                            jsono.put("detalle_recibo", detalleReciboFacturacions);
                            jsono.put("idEstado", tbReciboFacturacion.getIdEstadoReciboT());
                            TbTipoPagoRecibo tipoPago = tbReciboFacturacion.getTbTipoPagoRecibo();
                            jsono.put("idTipoPago", (tipoPago == null) ? "0" : tbReciboFacturacion.getTbTipoPagoRecibo().getIdCorrTipoPagoRecibo());

                            if (tbReciboFacturacion.getIdEstadoReciboT() == 1) {
                                jsono.put("mensaje", "RECIBO FACTURACION PENDIENTE DE PAGO");
                            } else {
                                jsono.put("mensaje", "El RECIBO FACTURACION YA HA SIDO PAGADO EL D&Iacute;A " + new Fecha(tbReciboFacturacion.getFechaCancelado()).getFecha());
                            }
                            respuesta.setId(TO_Respuesta.EXITO);
                            //jsono.put("mensaje", "RECIBO FACTURACION CARGADO CORRECTAMENTE");
                            respuesta.setData(JSONSerializer.toJSON(jsono).toString());

                        } else {
                            respuesta.setId(TO_Respuesta.FRACASO);
                            respuesta.setMensaje("ERROR: RECIBO SE ENCUENTRA SANEADO PERO NO EXISTE; EN DEUDAS PENDIENTES DEL PREDIO");
                            verlog.debug("===LISTA VACIA===");
                        }
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("ERROR: AL OBTENER LOS CARGOS  DEL RECIBO DE FACTURACION. NO EXISTEN CARGOS");
                        verlog.debug("===LISTA NULA===");
                    }
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("NO SE ENCONTR&Oacute; RECIBO CON C&Oacute;DIGO " + codigoRecibo[3] + " EN SANEAMIENTO");
                }

            } catch (ExceptionRecaudacion e) {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("EXCEPCI&Oacute;N: AL BUSCAR RECIBO CON C&Oacute;DIGO= " + codigoRecibo[3] + " , " + e.toString());
            } catch (Exception e) {
                respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
                respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
                verlog.warn("===ERROR EN detallarreciboSaneamiento==> " + e.toString(), e);
                verlog.warn(e.toString(), e);
                e.printStackTrace();
            }
        } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("C&Oacute;DIGO DE RECIBO INCORRECTO");
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    /*@RequestMapping(value = "detallarRecibo.htm")
     public @ResponseBody//RECIBO COLATERAL
     String detallarRecibo(HttpServletRequest request) {
     TO_Respuesta respuesta = new TO_Respuesta();
     String[] codigoRecibo = new String[4];
     try {
     TbReciboColateral recibocolateraltemporal = null;
     String codrec = request.getParameter("codrec") != null ? request.getParameter("codrec").toString().trim() : "**";
     if (codrec.trim().isEmpty()) {
     respuesta.setId(TO_Respuesta.FRACASO);
     respuesta.setMensaje("ERROR: N&Uacute;MERO DE RECIBO NO PUEDE SER VAC&Iacute;O");
     } else if (codrec.compareTo("**") != 0) {
     codigoRecibo = Funciones.getCodigosRecibo(codrec);
     }
     if (codigoRecibo[3].length() == 15) {
     try {
     recibocolateraltemporal = delegateRecaudacion.buscarReciboColateral(codigoRecibo[0], codigoRecibo[1], codigoRecibo[2]);
     } catch (Exception e) {
     respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
     respuesta.setMensaje("EXCEPCI&Oacute;N: AL BUSCAR RECIBO, CO;DIGO= " + codigoRecibo[3] + " , " + e.toString());
     recibocolateraltemporal = null;
     }
     if (recibocolateraltemporal != null) {
     JSONObject obj = new JSONObject();
    
     List<rec_TableBeanBinding_DetalleReciboColat> detalleRecibo = delegateRecaudacion.getDetalleRecibo(
     recibocolateraltemporal.getReccolSerie(),
     recibocolateraltemporal.getReccolCodigo(),
     recibocolateraltemporal.getReccolVerificacion());
     if (detalleRecibo.size() > 0) {
    
     TbSolicitudServicio tbss = delegateMac.buscarSolicitudServicio_DC(recibocolateraltemporal.getTbSolicitudServicio().getNumSolicitud());//getTbSolicitudServicio().getNumSolicitud()
     String nombres = "", direccion = "";
     List<String> datosUsuarioRecibo = new ArrayList();
     List<TbSolicitudDatosComplementarios> temp = (List<TbSolicitudDatosComplementarios>) tbss.getTbSolicitudDatosComplementariosCollection();//getTbSolicitudDatosComplementariosCollection()
     TbSolicitudDatosComplementarios tsdc = temp.get(0);
     if (tsdc.getApellidoMaterno() != null && !tsdc.getApellidoMaterno().isEmpty() && tsdc.getApellidoPaterno() != null && !tsdc.getApellidoPaterno().isEmpty()) {
     nombres = tsdc.getApellidoPaterno() + " " + tsdc.getApellidoMaterno() + "," + tsdc.getNombre();
     } else {
     nombres = tsdc.getNombre();
     }
     datosUsuarioRecibo.add(nombres);
     String provincia = delegateCatastro.buscarProvincia(tsdc.getIdProvincia()).getDescripcion();
     String distrito = delegateCatastro.buscarDistrito(tsdc.getIdProvincia(), tsdc.getIdDistrito()).getDescripcion();
     direccion = tsdc.getDireccion() + ", " + distrito + "-" + provincia;
     datosUsuarioRecibo.add(direccion);
     datosUsuarioRecibo.add(codigoRecibo[3]);
     JSONObject jsono = new JSONObject();
     jsono.put("detalleRecibo", detalleRecibo);
     jsono.put("datosUsuarioRecibo", datosUsuarioRecibo);
     jsono.put("numSolicitud", tbss.getNumSolicitud());
     respuesta.setId(TO_Respuesta.EXITO);
    
     obj.put("idEstado", recibocolateraltemporal.getIdEstadoReciboT());
     obj.put("data", JSONSerializer.toJSON(jsono).toString());
    
     if (recibocolateraltemporal.getIdEstadoReciboT() == 1) {
     respuesta.setMensaje("RECIBO PENDIENTE DE PAGO");
     obj.put("mensaje", "RECIBO PENDIENTE DE PAGO");
     } else {
     respuesta.setMensaje("EL RECIBO YA HA SIDO PAGADO EL DIA " + new Fecha(recibocolateraltemporal.getFechaCancelado()).getFecha());
     obj.put("mensaje", "EL RECIBO YA HA SIDO PAGADO EL DIA " + new Fecha(recibocolateraltemporal.getFechaCancelado()).getFecha());
     }
     respuesta.setData(JSONSerializer.toJSON(obj).toString());
     } else {
     respuesta.setId(TO_Respuesta.FRACASO);
     respuesta.setMensaje("ERROR: AL OBTENER DETALLE DEL RECIBO, NO EXISTE DETALLE");
     }
     } else {
     respuesta.setId(TO_Respuesta.FRACASO);
     respuesta.setMensaje("EL RECIBO NO EXISTE");
     }
     } else {
     respuesta.setId(TO_Respuesta.FRACASO);
     respuesta.setMensaje("ERROR: EL C&Oacute;DIGO ES INCORRECTO");
     }
     } catch (Exception e) {
     respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
     respuesta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
     }
     return JSONSerializer.toJSON(respuesta).toString();
     }
     */
    @RequestMapping(value = "buscarReciboPorNumSolcicitud.htm")
    public @ResponseBody
    String buscarReciboPorNumSolcicitud(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();

        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscar_liquidacion_dia.htm")
    public @ResponseBody
    String buscar_liquidacion_dia(HttpServletRequest req) {
        TO_Respuesta rpta = new TO_Respuesta();
//        Fecha f = new Fecha();

        String fecha = req.getParameter("fecha");
        Integer id_provincia = Integer.parseInt(req.getParameter("id_provincia") == null ? "0" : req.getParameter("id_provincia"));
        Integer id_distrito = Integer.parseInt(req.getParameter("id_distrito") == null ? "0" : req.getParameter("id_distrito"));
        List<rec_TableBeanBinding_DetalleLiquidacion> lista = null;
        JSONArray data = new JSONArray();
        TbLiquidacionDiaria diaria;
        try {
            diaria = delegateRecaudacion.buscarLiquidacionDiariobyFecha(fecha, id_provincia, id_distrito);
            if (diaria == null) {
                lista = delegateRecaudacion.buscarConceptos_LiquidacionDiaria(fecha, id_provincia, id_distrito);
                if (lista.size() > 0) {
                    double total = 0;
                    for (rec_TableBeanBinding_DetalleLiquidacion o : lista) {
                        Double importe = o.getImporte() != null ? o.getImporte().doubleValue() : 0;
                        JSONObject obj = new JSONObject();
                        obj.put("cod_concepto", o.getCodConcepto());
                        obj.put("concepto", o.getConcepto());
                        obj.put("importe", importe);
                        obj.put("numero_cuenta", o.getNumCuenta());
                        data.add(obj);
                        total = total + importe;
                    }
                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setMensaje("CONCEPTOS ENCONTRADOS");

                    JSONObject o1 = new JSONObject();
                    o1.put("num_liquidacion", "0");
                    o1.put("data", JSONSerializer.toJSON(data).toString());

                    rpta.setData(JSONSerializer.toJSON(o1).toString());
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("NO SE ENCONTRARON CONCEPTOS A LIQUIDAR");

                }
            } else {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("LA LIQUIDACIÓN YA HA SIDO REGISTRADA EN ESTE DIA");
                JSONObject o1 = new JSONObject();
                o1.put("num_liquidacion", "" + diaria.getIdLiquidacion());
                o1.put("data", "");

                rpta.setData(JSONSerializer.toJSON(o1).toString());

            }

        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "guardar_liquidacion_dia.htm")
    public @ResponseBody
    String guardar_liquidacion_dia(HttpServletRequest req) {
        TO_Respuesta rpta = new TO_Respuesta();
        String fecha = req.getParameter("fecha");
        Integer id_provincia = Integer.parseInt(req.getParameter("id_provincia") == null ? "0" : req.getParameter("id_provincia"));
        Integer id_distrito = Integer.parseInt(req.getParameter("id_distrito") == null ? "0" : req.getParameter("id_distrito"));
        Double totalImporte = Util_Request.getDouble(req, "total_importe");//para cuando sea > 0 valide cierre de oficina

        try {
            String now = Fecha.cambiarFormatoInmediato(Calendar.getInstance().getTime(), Fecha.DATE_FORMAT_DEFAULT);
            if (fecha.equals(now) && totalImporte > 0) {
                boolean oficinaCerrada = delegateRecaudacion.isOficinaCerrada(servicioUsuario.getDniUsuario());
                if (!oficinaCerrada) {
                    throw new ExceptionAdministrarPagos("LA OFICINA DEBE ESTAR CERRADA PARA PODER LIQUIDAR");
                }
            }
            Long num_liquidacion = delegateRecaudacion.guardarConceptos_LiquidacionDiaria(fecha, id_provincia, id_distrito);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("Liquidacion de Cobranza Nro :" + num_liquidacion);
            rpta.setData("" + num_liquidacion);
        } catch (ExceptionAdministrarPagos eap) {
            verlog.warn(eap.toString());
            verlog.warn(eap.toString());
            verlog.warn(eap.toString(), eap);
            verlog.warn(eap.toString(), eap);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("" + eap.toString());
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("Exception:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    public void visualizarReporteWeb(String tipo_doc, Map parametros, String nomReporte, HttpServletRequest req, HttpServletResponse res, String fileName) {
        try {
            this.generarReporteWeb(tipo_doc, parametros, nomReporte + ".jasper", req, res, fileName);
        } catch (Exception e) {
        }
    }

    public void generarReporteWeb(String tipo, Map<String, String> params, String reporte, HttpServletRequest req, HttpServletResponse res, String fileName) throws ClassNotFoundException {
        if (tipo.trim().equalsIgnoreCase("pdf")) {
            tipo = "application/pdf";
        } else if (tipo.trim().equalsIgnoreCase("txt")) {
            tipo = "text/html";
        } else if (tipo.trim().equalsIgnoreCase("xls")) {
            tipo = "application/vnd.ms-excel";
        }
        try {
            JRExporter exporter = null;
            Iterator it = params.entrySet().iterator();
            List jasperPrintList = new ArrayList<JasperPrint>();
            while (it.hasNext()) {
                Map.Entry e = (Map.Entry) it.next();
                if (e.getValue() instanceof HashMap) {
                    Map parAux = (HashMap) e.getValue();
                    JasperPrint jasperPrintAux = gestionDelegate.generarReporte(e.getKey().toString(), parAux);
                    jasperPrintList.add(jasperPrintAux);
                    //exporterParameter=JRExporterParameter.JASPER_PRINT_LIST;
                }
            }
            JasperPrint jasperPrint = gestionDelegate.generarReporte(reporte, params);
            verlog.debug("1: " + jasperPrintList.size());
            boolean mayorAcero = jasperPrintList.size() > 0;
            JRExporterParameter exporterParameter = (mayorAcero) ? JRExporterParameter.JASPER_PRINT_LIST : JRExporterParameter.JASPER_PRINT;
            Object obj = (mayorAcero) ? jasperPrintList : jasperPrint;
            if (mayorAcero) {
                jasperPrintList.add(0, jasperPrint);
            }
            verlog.debug("2: " + jasperPrintList.size());

            HttpServletResponse response = res;
            if (req.getQueryString().indexOf("&visorpdf") == -1) {
                response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + ".pdf\";");
            } else {
                response.setHeader("x-frame-options", "SAMEORIGIN");
            }
            response.setContentType(tipo);

            if ("application/pdf".equals(tipo)) {
                exporter = new JRPdfExporter();
                //exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                exporter.setParameter(exporterParameter, obj);
                exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, response.getOutputStream());

            } else if ("text/html".equals(tipo)) {
                exporter = new JRHtmlExporter();
                exporter.setParameter(exporterParameter, obj);
                exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, response.getWriter());
            } else if ("application/vnd.ms-excel".equals(tipo)) {
                response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + ".xls\";");
                response.setContentType(tipo);
                exporter = new JRXlsExporter();
                exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, response.getOutputStream());
                exporter.setParameter(JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.FALSE);
                exporter.setParameter(JRXlsExporterParameter.IS_DETECT_CELL_TYPE, Boolean.TRUE);
                exporter.setParameter(JRXlsExporterParameter.IS_WHITE_PAGE_BACKGROUND, Boolean.FALSE);
                exporter.setParameter(JRXlsExporterParameter.IS_REMOVE_EMPTY_SPACE_BETWEEN_ROWS, Boolean.TRUE);
            }
            if (exporter != null) {
                exporter.exportReport();
            }

        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
        /*try {
         JRExporter exporter = null;
         JasperPrint jasperPrint = gestionDelegate.generarReporte(reporte, params);

         HttpServletResponse response = res;
         HttpServletRequest request = req;

         if ("application/pdf".equals(tipo)) {
         if (req.getQueryString().indexOf("&visorpdf") == -1) {
         response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + ".pdf\";");
         } else {
         response.setHeader("x-frame-options", "SAMEORIGIN");
         }
         response.setContentType(tipo);
         exporter = new JRPdfExporter();
         exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
         exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, response.getOutputStream());
         } else if ("text/html".equals(tipo)) {
         exporter = new JRHtmlExporter();
         exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
         exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, response.getWriter());
         } else if ("application/vnd.ms-excel".equals(tipo)) {
         response.setHeader("Content-Disposition", "attachment; filename=\"Reporte.xls\";");
         response.setContentType(tipo);
         exporter = new JRXlsExporter();
         exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
         exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, response.getOutputStream());
         exporter.setParameter(JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.FALSE);
         exporter.setParameter(JRXlsExporterParameter.IS_DETECT_CELL_TYPE, Boolean.TRUE);
         exporter.setParameter(JRXlsExporterParameter.IS_WHITE_PAGE_BACKGROUND, Boolean.FALSE);
         exporter.setParameter(JRXlsExporterParameter.IS_REMOVE_EMPTY_SPACE_BETWEEN_ROWS, Boolean.TRUE);
         // exporter.setParameter (JRXlsExporterParameter.IGNORE_PAGE_MARGINS, Boolean.TRUE); 
                
         JRXlsExporter exporter = new JRXlsExporter ();
         exporter.setParameter (JRExporterParameter.JASPER_PRINT, jasperPrint);
         exporter.setParameter (JRExporterParameter.OUTPUT_FILE_NAME, xlsFileName);
         exporter.setParameter (JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.TRUE);
         exporter.exportReport ();
         -----
         ExporterXLS JRXlsExporter = new JRXlsExporter ();
         exporterXLS.setParameter (JRXlsExporterParameter.JA SPER_PRINT, impresion);
         exporterXLS.setParameter (JRXlsExporterParameter.OU TPUT_STREAM, outputByteArray);
         exporterXLS.setParameter (JRXlsExporterParameter.IS _ONE_PAGE_PER_SHEET, Boolean.FALSE);
         exporterXLS.setParameter (JRXlsExporterParameter.IS _AUTO_DETECT_CELL_TYPE, Boolean.TRUE);
         exporterXLS.setParameter (JRXlsExporterParameter.IS _WHITE_PAGE_BACKGROUND, Boolean.FALSE);
         exporterXLS.setParameter (JRXlsExporterParameter.IS _REMOVE_EMPTY_SPACE_BETWEEN_ROWS, Boolean.TRUE); 
                 
         }
         if (exporter != null) {
         exporter.exportReport();
         }
         } catch (Exception e) {
         verlog.warn(e.toString(), e);
         }*/
    }

    @RequestMapping(value = "GenerarReporteLiquidacionDiaria.htm")
    public @ResponseBody
    String GenerarReporteLiquidacionDiaria(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {

        try {
            Long num_liquidacion = Long.parseLong((req.getParameter("num_liquidacion") == null || req.getParameter("num_liquidacion").trim().equals("")) ? "0" : req.getParameter("num_liquidacion"));
            Date fecha = Util_Request.getDate(req, "fecha");
            Integer id_provincia = Integer.parseInt(req.getParameter("id_provincia") == null ? "0" : req.getParameter("id_provincia"));
            Integer id_distrito = Integer.parseInt(req.getParameter("id_distrito") == null ? "0" : req.getParameter("id_distrito"));

            verlog.debug(fecha.toString() + "-" + id_provincia + "-" + id_distrito);

            Map parametros = new HashMap();

            parametros.put("num_liquidacion", num_liquidacion);
            parametros.put("fecha", fecha);
            parametros.put("id_provincia", id_provincia);
            parametros.put("id_distrito", id_distrito);
            //System.out.println(">>>>>>>>>>>>>>>" + num_liquidacion);        
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            visualizarReporteWeb("pdf", parametros, "Rep_Rec_Liquidacion_Cobranza_Diaria_Diferenciada", req, res, "LIQUIDACION DIARA NUM: " + num_liquidacion);
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
        }
        return "#";
    }

    @RequestMapping(value = "registrarRecaudador.htm")
    public @ResponseBody
    String registrarRecaudador(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            String dni = Util_Request.getString(req, "dni");
            Integer idOficina = Util_Request.getInt(req, "idOficina");
            Boolean habilitado = Util_Request.getBoolean(req, "habilitado");
            Boolean cars = Util_Request.getBoolean(req, "cars");
            Long idCorrCars = Util_Request.getLong(req, "idCorrCars");
            Boolean administradorCars = Util_Request.getBoolean(req, "administradorCars");
            Integer idGrupoRecaudador = Util_Request.getInt(req, "idGrupoRecaudador");
            Recaudador recaudador = new Recaudador();
            recaudador.setDni(dni);
            recaudador.setHabilitado(habilitado);
            recaudador.setCars(cars);
            recaudador.setIdCorrCars(idCorrCars);
            recaudador.setAdministradorCars(administradorCars);
            recaudador.setIdGrupoRecaudador(idGrupoRecaudador);
            OficinaRecaudacion oficinaRecaudacion = new OficinaRecaudacion();
            oficinaRecaudacion.setIdOficinaRecaudacion(idOficina);
            recaudador.setOficinaRecaudacion(oficinaRecaudacion);
            TbRecaudador tbRecaudador = delegateRecaudacion.registrarRecaudador(recaudador);
            rpta.setData(tbRecaudador.getTbRecaudadorPK().getDniRecaudador());
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE HA REGISTRADO SATISFACTORIAMENTE EL RECAUDADOR CON DNI: " + tbRecaudador.getTbRecaudadorPK().getDniRecaudador());
        } catch (RuntimeException e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.getMessage());
            verlog.warn(e.toString(), e);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "actualizarRecaudador.htm")
    public @ResponseBody
    String actualizarRecaudador(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            String dni = Util_Request.getString(req, "dni");
            Integer idOficina = Util_Request.getInt(req, "idOficina");
            Boolean habilitado = Util_Request.getBoolean(req, "habilitado");
            Boolean cars = Util_Request.getBoolean(req, "cars");
            Long idCorrCars = Util_Request.getLong(req, "idCorrCars");
            Boolean administradorCars = Util_Request.getBoolean(req, "administradorCars");
            Integer idGrupoRecaudador = Util_Request.getInt(req, "idGrupoRecaudador");
            Recaudador recaudador = new Recaudador();
            recaudador.setDni(dni);
            recaudador.setHabilitado(habilitado);
            recaudador.setCars(cars);
            recaudador.setIdCorrCars(idCorrCars);
            recaudador.setAdministradorCars(administradorCars);
            OficinaRecaudacion oficinaRecaudacion = new OficinaRecaudacion();
            oficinaRecaudacion.setIdOficinaRecaudacion(idOficina);
            recaudador.setOficinaRecaudacion(oficinaRecaudacion);
            recaudador.setIdGrupoRecaudador(idGrupoRecaudador);
            TbRecaudador tbRecaudador = delegateRecaudacion.actualizarRecaudador(recaudador);
            rpta.setData(tbRecaudador.getTbRecaudadorPK().getDniRecaudador());
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE HA ACTUALIZADO SATISFACTORIAMENTE EL RECAUDADOR CON DNI: " + tbRecaudador.getTbRecaudadorPK().getDniRecaudador() + ". REDIRECCIONANDO...");
        } catch (RuntimeException e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "registrarSupervisor.htm")
    public @ResponseBody
    String registrarSupervisor(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            String dni = Util_Request.getString(req, "dni");
            Integer idOficina = Util_Request.getInt(req, "idOficina");
            Boolean habilitado = Util_Request.getBoolean(req, "habilitado");
            Boolean admAdm = Util_Request.getBoolean(req, "admAdm");
            Boolean administra = Util_Request.getBoolean(req, "administrar");
            Supervisor supervisor = new Supervisor();
            supervisor.setDniSupervisor(dni);
            supervisor.setFlagHabilitado(habilitado);
            if (admAdm) {
                supervisor.setFlagAdmin(administra);
            }
            OficinaRecaudacion oficinaRecaudacion = new OficinaRecaudacion();
            oficinaRecaudacion.setIdOficinaRecaudacion(idOficina);
            supervisor.setOficinaRecaudacion(oficinaRecaudacion);
            TbSupervisor tbSupervisor = delegateRecaudacion.registrarSupervisor(supervisor);
            rpta.setData(tbSupervisor.getDniSupervisor());
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE HA REGISTRADO SATISFACTORIAMENTE EL SUPERVISOR CON DNI: " + tbSupervisor.getDniSupervisor());
        } catch (RuntimeException e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "obtenerRecaudadoresPorSupervisor.htm")
    public @ResponseBody
    String obtenerRecaudadoresPorSupervisor(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            String dniSupervisor = Util_Request.getString(req, "dniSupervisor");
            List<Recaudador> listaRecaudadores = delegateRecaudacion.obtenerRecaudadoresPorSupervisor(dniSupervisor);
            List<TO_ObjetoTipo> listaRecaudadoresTO = Utiles_Convert_Entidad_TO.convierteRecaudadorATO(listaRecaudadores);
            rpta.setData(JSONSerializer.toJSON(listaRecaudadoresTO).toString());
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("RECAUDADORES ENCONTRADOS");
        } catch (RuntimeException e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "actualizarSupervisor.htm")
    public @ResponseBody
    String actualizarSupervisor(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            String dni = Util_Request.getString(req, "dni");
            Integer idOficina = Util_Request.getInt(req, "idOficina");
            Boolean habilitado = Util_Request.getBoolean(req, "habilitado");
            Boolean admAdm = Util_Request.getBoolean(req, "admAdm");
            Boolean administra = Util_Request.getBoolean(req, "administrar");
            Supervisor supervisor = new Supervisor();
            supervisor.setDniSupervisor(dni);
            supervisor.setFlagHabilitado(habilitado);
            OficinaRecaudacion oficinaRecaudacion = new OficinaRecaudacion();
            oficinaRecaudacion.setIdOficinaRecaudacion(idOficina);
            supervisor.setOficinaRecaudacion(oficinaRecaudacion);
            if (admAdm) {
                supervisor.setFlagAdmin(administra);
            }
            TbSupervisor tbSupervisor = delegateRecaudacion.actualizarSupervisor(supervisor);
            rpta.setData(tbSupervisor.getDniSupervisor());
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE HA ACTUALIZADO SATISFACTORIAMENTE EL SUPERVISOR CON DNI: " + tbSupervisor.getDniSupervisor());
        } catch (RuntimeException e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

//    @RequestMapping(value = "registrar_actualizar_Supervisor.htm")
//    public @ResponseBody
//    String registrar_actualizar_Supervisor(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
//        TO_Respuesta respuesta = new TO_Respuesta();
//        Long id = Util_Request.getLong(req, "id");
//        String dni = Util_Request.getString(req, "dni");
//        Long id_oficina = Util_Request.getLong(req, "id_oficina");
//        Boolean flag_habilitado = Util_Request.getBoolean(req, "flag_habilitado");
//        TbSupervisor supervisor = null;
//        try {
//            if (id == -1) {
//                supervisor = new TbSupervisor();
//            } else {
//                supervisor = delegateRecaudacion.buscarTbSupervisor(dni);
//            }
//            supervisor.setDniSupervisor(dni);
//            supervisor.setFlagHabilitado(flag_habilitado);
//            supervisor.setTbOficinaRecaudacion(new TbOficinaRecaudacion(id_oficina));
//            if (id == -1) {
//                delegateRecaudacion.guardarTbSupervisor(supervisor);
//                respuesta.setId(TO_Respuesta.EXITO);
//                respuesta.setMensaje("EL SUPERVISOR SE GUARDO SATISFACTORIAMENTE");
//            } else {
//                delegateRecaudacion.actualizarTbSupervisor(supervisor);
//                respuesta.setId(TO_Respuesta.EXITO);
//                respuesta.setMensaje("EL SUPERVISOR SE ACTUALIZO SATISFACTORIAMENTE");
//            }
//
//
//
//        } catch (ExceptionComercial ec) {
//            respuesta.setId(TO_Respuesta.FRACASO);
//            respuesta.setMensaje(e.toString());
//            verlog.warn(e.toString(), e);
//        } catch (Exception e) {
//            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
//            respuesta.setMensaje(e.toString());
//            verlog.warn(e.toString(), e);
//        }
//        return JSONSerializer.toJSON(respuesta).toString();
//    }
    //
    @RequestMapping(value = "registrarAutorizacionRecaudador.htm")
    public @ResponseBody
    String registrarAutorizacionRecaudador(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            String dniRecaudador = Util_Request.getString(req, "dniRecaudador");
            Date fechaAutorizada = Util_Request.getDate(req, "fecha");
            TbCierreCajeroAutorizado tbCierreCajeroAutorizado = delegateRecaudacion.registrarAutorizacionCierreCajaRecaudador(dniRecaudador, fechaAutorizada);
            Date fechaAutorizada1 = tbCierreCajeroAutorizado.getFechaAutorizada();
            Fecha fa = new Fecha(fechaAutorizada1);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE HA REGISTRADO SATISFACTORIAMENTE LA AUTORIZACION DEL RECAUDADOR: " + tbCierreCajeroAutorizado.getDniRecaudador() + " PARA EL DIA " + fa.getFecha());
        } catch (RuntimeException e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "registrarAutorizacionOficina.htm")
    public @ResponseBody
    String registrarAutorizacionOficina(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            long idOficina = Util_Request.getInt(req, "idOficina");
            String descOficina = Util_Request.getStringUpper(req, "descOficina");
            Date fechaAutorizada = Util_Request.getDate(req, "fecha");
            TbCierreOficinaAutorizado tbCierreOficinaAutorizado = delegateRecaudacion.registrarAutorizacionCierreCajaOficina(idOficina, fechaAutorizada);
            Date fechaAutorizada1 = tbCierreOficinaAutorizado.getFechaAutorizada();
            Fecha fa = new Fecha(fechaAutorizada1);
            long idCorrOficinaRecaudacion = tbCierreOficinaAutorizado.getIdCorrOficinaRecaudacion();
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE HA REGISTRADO SATISFACTORIAMENTE LA AUTORIZACION DE LA OFICINA: " + descOficina + " PARA EL DIA " + fa.getFecha());
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("registrarAutorizacionOficina.htm --------- " + ec.getMessage(), ec);
        } catch (RuntimeException e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "verificarReportesRecaudacion.htm")
    public @ResponseBody
    String verificarReportesRecaudacion(ModelMap modelo, HttpServletRequest request) {

        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Integer nro_reporte = Util_Request.getInt(request, "nro_reporte");
            switch (nro_reporte) {
                case 1: {
//                    int idProvincia = Util_Request.getInt(request, "id_provincia");
//                    int idDistrito = Util_Request.getInt(request, "id_distrito");
//                    String dni_recaudador = Util_Request.getString(request, "dni_recaudador");
//                    delegateRecaudacion.verificaOrigenRecaudador(idProvincia, idDistrito, dni_recaudador);
                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setMensaje("VALIDACIÓN CORRECTA");
                    break;
                }
                case 2: {
                    Long idOficina = Util_Request.getLong(request, "id_oficina");
                    TbOficinaRecaudacion oficinaRecaudacion;
                    oficinaRecaudacion = delegateRecaudacion.buscarOficinaRecaudacion(idOficina);
                    if (oficinaRecaudacion != null) {
                        rpta.setId(TO_Respuesta.EXITO);
                        rpta.setMensaje("");
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO EXISTE OFICINA DE RECAUDACION");
                    }
                    break;
                }
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21: 
                case 22:       
                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setMensaje("VALIDACI&Oacute;N CORRECTA");
                    break;
                case 10:
                    String codigoGenerado = Util_Request.getString(request, "codigo_generado");
                    TO_ChequeTransferencia to_Cheque;
                    to_Cheque = delegateCobranza.buscarChequeTransferenciaCodigoGeneradoTO(codigoGenerado);
                    if (to_Cheque != null) {
                        if (Short.parseShort(Parametro.IdEstadoCheque_ACTIVO.getVal()) == to_Cheque.getIdEstadoChequeT()) {
                            rpta.setId(TO_Respuesta.EXITO);
                            rpta.setMensaje(Parametro.getTipoChequeTransferencia(to_Cheque.getIdTipoChequeTransferencia()).getDescripcion() + " " + codigoGenerado + " ENCONTRADO");
                        } else {
                            rpta.setId(TO_Respuesta.FRACASO);
                            rpta.setMensaje(to_Cheque.getCodigoGenerado() + " SE ENCUENTRA ANULADO");
                        }
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("CHEQUE/TRANFERENCIA NO ENCONTRADO");
                    }
                    break;
            }
            verlog.debug("NUMERO DE REPORTE: " + nro_reporte);
        } catch (ExceptionRecaudacion er) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(er.getMessage());
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(rpta).toString();

    }

    @RequestMapping(value = "GenerarReporteRecaudacion.htm")
    public @ResponseBody
    String GenerarReporteRecaudacion(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) throws Exception {
        String parametros_request = Util_Request.getString(req, "parametros");
        JSONArray array_parametros = JSONArray.fromObject(parametros_request);
        int nro_rep = Util_Request.getInt(req, "nro_rep");
        String format = Util_Request.getString(req, "format");
        Map parametros = Utiles_Varios.obtenerParametrosRequestFromArrayJSON(array_parametros);

        try {
            boolean oficinaCerrada = false;
            boolean cerrado;
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            parametros.put("flag_excel", format.equals("xls"));
            switch (nro_rep) {
                case 1:
//                    parametros.put("id_usuario", dni_usuario);
                    cerrado = delegateRecaudacion.isCajeroCerradoFecha(parametros.get("id_usuario").toString(), (Date) parametros.get("fecha_recaudacion"));
//                    System.out.println("caja cerrada" + oficinaCerrada);
                    parametros.put("cerrado", cerrado);
                    visualizarReporteWeb("pdf", parametros, "Rep_Rec_Recaudacion_Diaria_x_Usuario", req, res, "RESUMEN DE RECAUDACION DIARIA POR USUARIO");//num_insc
                    break;
                case 2:
//                    parametros.put("id_oficina", id_oficina);
                    oficinaCerrada = delegateRecaudacion.isOficinaCerrada(Integer.parseInt(parametros.get("id_oficina").toString()), (Date) parametros.get("fecha_recaudacion"));
                    parametros.put("oficina_cerrada", oficinaCerrada);
                    visualizarReporteWeb("pdf", parametros, "Rep_Rec_Recaudacion_Diaria_x_Oficina", req, res, "RESUMEN DE RECAUDACION DIARIA POR OFICINA");//oficina
                    break;
                case 3:
                    visualizarReporteWeb("pdf", parametros, "Rep_Rec_ResumenRecaudacionEntidadesFinancieras", req, res, "RESUMEN DE RECAUDACION POR ENTIDADES FINANCIERAS");
                    break;
                case 4:
                    visualizarReporteWeb("pdf", parametros, "Rep_Rec_TicketsRecaudadosPorCAR", req, res, "TICKETS RECAUDADOS POR CAR");
                    break;
                case 5:
                    visualizarReporteWeb("pdf", parametros, "Rep_Rec_VoucherDepositosPorEstado", req, res, "VOUCHERS BANCARIOS DE DEPOSITO COMERCIAL");
                    break;
                case 6:
                    visualizarReporteWeb("pdf", parametros, "Rep_Rec_ConsolidadoDepositosPorOficina", req, res, "RESUMEN DE COBRANZA Y DEPOSITOS COMERCIALES");
                    break;
                case 7:
                    visualizarReporteWeb("pdf", parametros, "Rep_Rec_PagosEnPlanillaBanco", req, res, "PAGOS EN BANCO");
                    break;
                case 8:
                    visualizarReporteWeb("pdf", parametros, "Rep_Rec_ControlDePlanillasDeBancosPorMes", req, res, "CONTROL DE PLANILLAS DE BANCOS POR MES");
                    break;
                case 9:
                    visualizarReporteWeb(format, parametros, "Rep_Rec_CierreCajerosPorDia", req, res, "CIERRE DE CAJEROS POR FECHA");
                    break;
                case 10:
                    visualizarReporteWeb("pdf", parametros, "Rep_Rec_PagosDeChequeTransferencia", req, res, "PAGOS DE CHEQUE/TRANSFERENCIA");
                    break;
                case 11:
                    visualizarReporteWeb("pdf", parametros, "Rep_Rec_ChequesTransferenciasPorPeriodo", req, res, "CHEQUES/TRANSFERENCIAS POR FECHA DE REGISTRO");
                    break;
                case 12:
                    visualizarReporteWeb(format, parametros, "Rep_Rec_OperacionFinancieraSuministroByPeriodo", req, res, parametros.get("desc_operacion_financiera") + " DE SUMINISTRO " + parametros.get("suministro"));
                    break;
                case 13:
                    visualizarReporteWeb("xls", parametros, "Rep_Rec_PlanillaPagosReportadaPorBancos", req, res, "PLANILLA DE PAGOS REPORTADA POR BANCOS");
                    break;
                case 14:
                    visualizarReporteWeb(format, parametros, "Rep_Rec_PagosPorTicketDeposito", req, res, "PAGOS POR TICKET DE DEPOSITO");
                    break;
                case 15:
                    visualizarReporteWeb(format, parametros, "Rep_Rec_UsuariosPagoProgramado", req, res, "USUARIOS PAGO PROGRAMADO");
                    break;
                case 16:
                    visualizarReporteWeb(format, parametros, "Rep_Rec_TicketDePagoPorRecaudador", req, res, "TICKETS DE PAGO POR RECAUDADOR");
                    break;
                case 17:
                    visualizarReporteWeb(format, parametros, "Rep_Rec_FacturacionRecaudacionDocumentosConVMA", req, res, parametros.get("desc_accion") + " DE DOCUMENTOS CON CONCEPTOS VMA");
                    break;
                case 18:
                    visualizarReporteWeb(format, parametros, "Rep_Rec_DetalleNotasCobranzaPorAnticipos", req, res, " NOTAS DE COBRANZA POR ANTICIPOS");
                    break;
                case 19:
                    visualizarReporteWeb(format, parametros, "Rep_Rec_Transferencias_No_Usadas_Completamente", req, res, " TRANSFERENCIAS NO USADAS COMPLETAMENTE");
                    break;
                case 20:
                    visualizarReporteWeb("xls", parametros, "Rep_Rec_pagosSuministrosEspecialesPeriodos", req, res, " PAGOS DE SUMINISTROS ESPECIALES POR PERIODO");
                    break;
                case 21:
                    visualizarReporteWeb(format, parametros, "Rep_Rec_CierreOficinas", req, res, " CIERRE DE OFICINAS DE RECAUDACIÓN");
                    break;
                case 22:
                    visualizarReporteWeb(format, parametros, "Rep_Rec_CobranzaRecaudadoresElectronicos", req, res, "COBRANZA DE RECAUDADORES ELECTRONICOS");
                    break;    
            }
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
//            System.out.println("Error" + e.toString());
        }
        return "#";
    }

    @RequestMapping(value = "GenerarReporteRecibosPagadosPorEntidadesFinancieras.htm")
    public @ResponseBody
    String GenerarReporteRecibosPagadosPorEntidadesFinancieras(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        int nroReporte = Util_Request.getInt(req, "nroReporte");
        int idEntidadFinanciera = Util_Request.getInt(req, "idEntidadFinanciera");
        String descEntidadFinanciera = Util_Request.getString(req, "descEntidadFinanciera");
        String planillaEntidadFinanciera = Util_Request.getString(req, "planillaEntidadFinanciera");
        try {
            Map parametros = new HashMap();
            parametros.put("id_entidad_financiera", idEntidadFinanciera);
            parametros.put("desc_entidad_financiera", descEntidadFinanciera);
            parametros.put("planilla_entidad_financiera", planillaEntidadFinanciera);
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            switch (nroReporte) {
                case 1:
                    visualizarReporteWeb("pdf", parametros, "Rep_Rec_RecibosPagadosEntidadesFinancieras", req, res, "RECIBOS PAGADOS POR ENTIDADES FINANCIERAS");
                    break;
                case 2:
                    visualizarReporteWeb("pdf", parametros, "Rep_Rec_RecibosNoPagadosEntidadesFinancieras", req, res, "RECIBOS NO PAGADOS POR ENTIDADES FINANCIERAS");
                    break;
                case 3:
                    visualizarReporteWeb("pdf", parametros, "Rep_Rec_PagosDobles", req, res, "PAGOS DOBLES DE RECIBOS");
                    break;
            }
        } catch (Exception e) {
            verlog.warn("ReporteEntidadFinanciera", e);
        }
        return "#";
    }

    @RequestMapping(value = "consultar_recibos_suministros.htm")
    public @ResponseBody
    String consultar_recibos_suministros(ModelMap modelo, HttpServletRequest request) {
        Long nro_inscripcion = Util_Request.getLong(request, "nro_inscripcion");
        TO_Respuesta rpta = new TO_Respuesta();
        TbSuministro suministro = null;
        JSONObject obj = new JSONObject();
        try {
            boolean permitirAnulados = false;
            suministro = delegateCatastro.buscarSuministro(nro_inscripcion, permitirAnulados);
            if (suministro != null) {
                TbCliente tbCliente = delegateCatastro.buscarPropietario(nro_inscripcion);
                obj.put("num_inscripcion", suministro.getNumInscripcion());
                obj.put("nombre", tbCliente.getTbClientePK().getIdCliente() + " - " + suministro.getNombreTitularSuministro());

                obj.put("direccion", suministro.getDireccionPredio());
                obj.put("cod_catastral", suministro.getIdProvincia() + "." + suministro.getIdDistrito() + "." + suministro.getIdManzana() + "." + suministro.getIdSector() + "." + suministro.getLote() + "." + suministro.getSublote());

                List<TbReciboFacturacion> lista = delegateRecaudacion.buscarRecibos_del_Suministros(nro_inscripcion);
                JSONArray array = new JSONArray();
                for (TbReciboFacturacion recibo : lista) {
                    JSONObject o = new JSONObject();
                    o.put("id_corr_recfac", recibo.getIdCorrRecfac());
                    o.put("periodo", recibo.getAnioFacturacion() + "-" + (recibo.getMesFacturacion() < 10 ? "0" + recibo.getMesFacturacion() : recibo.getMesFacturacion()));
                    o.put("codigo", recibo.getReccolSerie() + "-" + recibo.getReccolCodigo() + "-" + recibo.getReccolVerificacion());
                    o.put("fecha_vencimiento", new Fecha(recibo.getFechaVencimiento()).getFecha());
                    o.put("fecha_pago", recibo.getFechaCancelado() != null ? new Fecha(recibo.getFechaCancelado()).getFecha() : "");
                    o.put("total_pendiente", recibo.getTotalPendiente());
                    o.put("flag_afectado_nota", recibo.getFlagAfectadoNota());
                    o.put("flag_en_convenio", recibo.getFlagEnConvenio());
                    Parametro estadoPagoRF = Parametro.getEstadoPagoRF(recibo.getIdEstadoReciboT());
                    o.put("estado_recibo", estadoPagoRF.getDescripcion());
                    if (recibo.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_CANCELADO.getInt()) {
                        o.put("monto_pagado", recibo.getTotalPendiente());
                    } else {
                        o.put("monto_pagado", "");
                    }
                    verlog.debug(">>>>" + recibo.getMesFacturacion());
                    array.add(o);
                }
                obj.put("data", JSONSerializer.toJSON(array.toString()).toString());
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SUMINISTRO ENCONTRADO");
                rpta.setData(JSONSerializer.toJSON(obj.toString()).toString());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("EL SUMINISTRO NO EXISTE");
            }
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();

    }

    @RequestMapping(value = "consultar_detalle_recibos_suministros.htm")
    public @ResponseBody
    String consultar_detalle_recibos_suministros(ModelMap modelo, HttpServletRequest request) {
        Long id_recibo = Util_Request.getLong(request, "id_recibo");
        TO_Respuesta rpta = new TO_Respuesta();
        TbSuministro suministro = null;
        JSONObject obj = new JSONObject();
        try {
            List<rec_TableBeanBinding_DetalleRecibo_Suministro> lista = delegateRecaudacion.buscarDetalle_Recibos_del_Suministros(id_recibo);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SUMINISTRO ENCONTRADO");
            rpta.setData(JSONSerializer.toJSON(lista).toString());

        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("Exception:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();

    }

    @RequestMapping(value = "cargarListaOficinasProvDist.htm")
    public @ResponseBody
    String cargarListaOficinasProvDist(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        int idProvincia = Util_Request.getInt(request, "prov");
        int idDistrito = Util_Request.getInt(request, "dist");

        JSONArray data = new JSONArray();
        try {
            List<TbOficinaRecaudacion> lista = delegateRecaudacion.buscarOficinaxProvDist(idProvincia, idDistrito);
            if (lista != null) {
                for (TbOficinaRecaudacion oficina : lista) {
                    JSONObject o = new JSONObject();
                    o.put("id", oficina.getIdCorrOficinaRecaudacion());
                    o.put("descripcion", oficina.getDescripcion());
                    data.add(o);
                }
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("OFICINAS ENCONTRADAS");
                rpta.setData(JSONSerializer.toJSON(data).toString());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO HAY OFICINAS EN ESTA PROVINCIA");
                rpta.setData(JSONSerializer.toJSON(data).toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("Exception:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();

    }

    @RequestMapping(value = "cargarListaOficinasRecaudadoras.htm")
    public @ResponseBody
    String cargarListaOficinasRecaudadoras(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        Integer idProvincia = Util_Request.getInt(request, "prov");
        Integer idDistrito = Util_Request.getInt(request, "dist");

        JSONArray data = new JSONArray();
        try {
            List<TbOficinaRecaudacion> lista = delegateRecaudacion.buscarTodasOficinasRecaudacion();
            if (lista.size() > 0) {
                for (TbOficinaRecaudacion oficina : lista) {
                    JSONObject o = new JSONObject();
                    o.put("descripcion", oficina.getDescripcion());
                    o.put("id", oficina.getIdCorrOficinaRecaudacion());

                    o.put("provincia", delegateCatastro.buscarProvincia(oficina.getIdProvincia()).getDescripcion());
                    o.put("distrito", delegateCatastro.buscarDistrito(oficina.getIdProvincia(), oficina.getIdDistrito()).getDescripcion());
                    o.put("cantidad", oficina.getTbRecaudadorCollection().size());
                    o.put("cantidad2", oficina.getTbSupervisorCollection().size());
                    o.put("habilitado", oficina.getFlagHabilitado());

                    data.add(o);

                }
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("LA LISTA CARGADA");
                rpta.setData(JSONSerializer.toJSON(data.toString()).toString());

            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("LA LISTA DE OFICINAS DE RECAUDACION SE ENCUENTRA VACIO");
            }
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("Exception:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();

    }

    @RequestMapping(value = "cargarListaRecaudadores_x_Oficina.htm")
    public @ResponseBody
    String cargarListaRecaudadores_x_Oficina(ModelMap modelo, HttpServletRequest request) {
        Long id_oficina = Util_Request.getLong(request, "id_oficina");
        TO_Respuesta rpta = new TO_Respuesta();
        TbSuministro suministro = null;

        JSONArray data = new JSONArray();
        try {
            List<TbRecaudador> lista = delegateRecaudacion.buscarRecaudadores_x_Oficina(id_oficina);
            if (lista.size() > 0) {
                for (TbRecaudador recaudador : lista) {
                    JSONObject o = new JSONObject();

                    o.put("dni", recaudador.getTbRecaudadorPK().getDniRecaudador());
                    o.put("nombre", recaudador.getNombres());
                    data.add(o);

                }
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("LA LISTA CARGADA");
                rpta.setData(JSONSerializer.toJSON(data.toString()).toString());

            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("LA LISTA DE RECAUDADORES SE ENCUENTRA VACIA");
            }
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("Exception:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();

    }

    @RequestMapping(value = "cargarListaSupervisores_x_Oficina.htm")
    public @ResponseBody
    String cargarListaSupervisores_x_Oficina(ModelMap modelo, HttpServletRequest request) {
    	
        Long id_oficina = Util_Request.getLong(request, "id_oficina");
        TO_Respuesta rpta = new TO_Respuesta();
        TbSuministro suministro = null;
        JSONArray data = new JSONArray();
        
        try {
            List<TbSupervisor> lista = (List<TbSupervisor>) delegateRecaudacion.buscarOficinaRecaudacion(id_oficina).getTbSupervisorCollection();
            if (lista.size() > 0) {
                for (TbSupervisor supervisor : lista) {
                    JSONObject o = new JSONObject();
                    if (supervisor.getFlagHabilitado()) {
                        o.put("dni", supervisor.getDniSupervisor());
                        o.put("nombre", supervisor.getNombres());
                        data.add(o);
                    }
                }
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("LA LISTA CARGADA");
                rpta.setData(JSONSerializer.toJSON(data.toString()).toString());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("LA LISTA DE SUPERVISORES SE ENCUENTRA VACIA");
            }
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("Exception:" + e.toString());
        }
        
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "registrar_actualizar_OficinaRecaudacion.htm")
    public @ResponseBody
    String registrar_actualizar_OficinaRecaudacion(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
    	
        TO_Respuesta respuesta = new TO_Respuesta();
        Long id = Util_Request.getLong(req, "id");
        Integer id_provincia = Util_Request.getInt(req, "id_provincia");
        Integer id_distrito = Util_Request.getInt(req, "id_distrito");
        String descripcion = Util_Request.getStringUpper(req, "descripcion");
        boolean flag_habilitado = Util_Request.getBoolean(req, "flag_habilitado");
        TbOficinaRecaudacion oficinaRecaudacion = null;
        
        try {
            if (id == -1) {
                oficinaRecaudacion = new TbOficinaRecaudacion();
            } else {
                oficinaRecaudacion = delegateRecaudacion.buscarOficinaRecaudacion(id);
            }

            oficinaRecaudacion.setDescripcion(descripcion);
            oficinaRecaudacion.setFlagHabilitado(true);
            oficinaRecaudacion.setIdDistrito(id_distrito);
            oficinaRecaudacion.setIdProvincia(id_provincia);
            oficinaRecaudacion.setFlagHabilitado(flag_habilitado);

            if (id == -1) {
                delegateRecaudacion.registrarOficinaRecaudacion(oficinaRecaudacion);
                respuesta.setData(oficinaRecaudacion.getIdCorrOficinaRecaudacion().toString());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("OFICINA DE RECAUDACION SE GUARDO SATISFACTORIAMENTE. REDIRECCIONANDO...");
            } else {
                delegateRecaudacion.actualizarOficinaRecaudacion(oficinaRecaudacion);
                respuesta.setData(oficinaRecaudacion.getIdCorrOficinaRecaudacion().toString());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("OFICINA DE RECAUDACION SE ACTUALIZO SATISFACTORIAMENTE. REDIRECCIONANDO...");
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("registrar_actualizar_OficinaRecaudacion.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "dar_Baja_OficinaRecaudacion.htm")
    public @ResponseBody
    String dar_Baja_OficinaRecaudacion(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta respuesta = new TO_Respuesta();
        Long id = Util_Request.getLong(req, "id");
        TbOficinaRecaudacion oficinaRecaudacion = null;
        try {
            oficinaRecaudacion = delegateRecaudacion.buscarOficinaRecaudacion(id);
            oficinaRecaudacion.setFlagHabilitado(false);
            delegateRecaudacion.actualizarOficinaRecaudacion(oficinaRecaudacion);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("OFICINA DE RECAUDACION SE DIO DE BAJA");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("dar_Baja_OficinaRecaudacion.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "GenerarRepRepCierreCaja.htm")
    public @ResponseBody
    String GenerarRepRepCierreCaja(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {

        try {
            Boolean duplicado = (duplicado = Util_Request.getBoolean(req, "duplicado")) == null ? false : duplicado;
            Boolean saneados = (saneados = Util_Request.getBoolean(req, "saneados")) == null ? false : saneados;
            String idTipoRep = Util_Request.getString(req, "idTipoRep");
            Date fecha = Util_Request.getDate(req, "fecha");
            String dniUsuario = (dniUsuario = Util_Request.getString(req, "dniRecaudador")) == null ? servicioUsuario.getDniUsuario() : dniUsuario;
            String mensaje = "";
            if (duplicado) {
                mensaje = "DUPLICADO ";
            }
            Map parametros = new HashMap();
            try {
                parametros.put("dni_recaudador", dniUsuario);
                parametros.put("fecha_recaudacion", fecha);
                parametros.put("duplicado", duplicado);
                parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            } catch (Exception e) {
                verlog.warn(e.toString(), e);
            }

            Parametro idTipoRepR = Parametro.getTipoDocumentoPagado(idTipoRep);
            if (idTipoRepR != null) {
                parametros.put("previo", false);
                switch (idTipoRepR) {
                    case IdTipoDocumentoPago_RC:
                        visualizarReporteWeb("pdf", parametros, "Rep_Rec_recaudacion_diaria_recibos_colateral_x_cajero", req, res, mensaje + "PLANILLA DE RECAUDACION DE " + idTipoRepR.getDescripcion() + " DIARIO " + (new Fecha(fecha, Fecha.DATE_FORMAT_SIMPLE).getFecha()) + ", RECAUDADOR: " + dniUsuario);
                        break;
                    case IdTipoDocumentoPago_RF:
                        if (!saneados) {
                            visualizarReporteWeb("pdf", parametros, "Rep_Rec_recaudacion_diaria_recibos_x_cajero", req, res, mensaje + "PLANILLA DE RECAUDACION DE " + idTipoRepR.getDescripcion() + " DIARIO " + (new Fecha(fecha, Fecha.DATE_FORMAT_SIMPLE).getFecha()) + ", RECAUDADOR: " + dniUsuario);
                        } else {
                            visualizarReporteWeb("pdf", parametros, "Rep_Rec_recaudacion_diaria_recibos_saneados_x_cajero", req, res, mensaje + "PLANILLA DE RECAUDACION DE " + idTipoRepR.getDescripcion() + " SANEADO DIARIO " + (new Fecha(fecha, Fecha.DATE_FORMAT_SIMPLE).getFecha()) + ", RECAUDADOR: " + dniUsuario);
                        }
                        break;
                    case IdTipoDocumentoPago_NOTA:
                        visualizarReporteWeb("pdf", parametros, "Rep_Rec_recaudacion_diaria_notas_x_cajero", req, res, mensaje + "PLANILLA DE RECAUDACION DE " + idTipoRepR.getDescripcion() + " DIARIO " + (new Fecha(fecha, Fecha.DATE_FORMAT_SIMPLE).getFecha()) + ", RECAUDADOR: " + dniUsuario);
                        break;
                    case IdTipoDocumentoPago_NOTA_COBRANZA:
                        visualizarReporteWeb("pdf", parametros, "Rep_Rec_recaudacion_diaria_notas_cobranza_x_cajero", req, res, mensaje + "PLANILLA DE RECAUDACION DE " + idTipoRepR.getDescripcion() + " DIARIO " + (new Fecha(fecha, Fecha.DATE_FORMAT_SIMPLE).getFecha()) + ", RECAUDADOR: " + dniUsuario);
                        break;
                    case IdTipoDocumentoPago_COMPROBANTE_ELECTRONICO:
                        visualizarReporteWeb("pdf", parametros, "Rep_Rec_recaudacion_diaria_comprobantes_electronicos_x_cajero", req, res, mensaje + "PLANILLA DE RECAUDACION DE " + idTipoRepR.getDescripcion() + " DIARIO " + (new Fecha(fecha, Fecha.DATE_FORMAT_SIMPLE).getFecha()) + ", RECAUDADOR: " + dniUsuario);
                        break;
                }
            } else {
                parametros.put("previo", true);
                visualizarReporteWeb("pdf", parametros, "Rep_Rec_recaudacion_planillas_x_cajero", req, res, mensaje + "PLANILLA DE RECAUDACION DE: " + dniUsuario + ", DIARIO " + (new Fecha(fecha, Fecha.DATE_FORMAT_SIMPLE).getFecha()));
            }
        } catch (RuntimeException e) {
            verlog.warn(e.toString(), e);
        } finally {
            return "#";
        }
    }

    @RequestMapping(value = "GenerarRepRepCierreOficina.htm")
    public @ResponseBody
    String GenerarRepRepCierreOficina(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {

        try {
            Boolean duplicado = (duplicado = Util_Request.getBoolean(req, "duplicado")) == null ? false : duplicado;
            Boolean saneados = (saneados = Util_Request.getBoolean(req, "saneados")) == null ? false : saneados;
            String idTipoDocPago = Util_Request.getString(req, "idTipoDocPago");
            long idOficina = Util_Request.getLong(req, "idOficina");
            Date fecha = Util_Request.getDate(req, "fecha");
            String mensaje = "";
            if (duplicado) {
                mensaje = "DUPLICADO ";
            }
            Map parametros = new HashMap();
            try {
                parametros.put("id_oficina", idOficina);
                parametros.put("fecha_recaudacion", fecha);
                parametros.put("duplicado", duplicado);
                parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            } catch (Exception e) {
                verlog.warn(e.toString(), e);
            }

            Parametro idTipoDocPagoT = Parametro.getTipoDocumentoPagado(idTipoDocPago);
            if (idTipoDocPagoT != null) {
                parametros.put("previo", false);
                switch (idTipoDocPagoT) {
                    case IdTipoDocumentoPago_RC:
                        visualizarReporteWeb("pdf", parametros, "Rep_Rec_recaudacion_diaria_recibos_colateral_x_oficina", req, res, mensaje + "PLANILLA DE RECAUDACION DE " + idTipoDocPagoT.getDescripcion() + " DIARIO " + (new Fecha(fecha, Fecha.DATE_FORMAT_SIMPLE).getFecha()) + ", OFICINA: " + idOficina);
                        break;
                    case IdTipoDocumentoPago_RF:
                        if (!saneados) {
                            visualizarReporteWeb("pdf", parametros, "Rep_Rec_recaudacion_diaria_recibos_x_oficina", req, res, mensaje + "PLANILLA DE RECAUDACION DE " + idTipoDocPagoT.getDescripcion() + " DIARIO " + (new Fecha(fecha, Fecha.DATE_FORMAT_SIMPLE).getFecha()) + ", OFICINA: " + idOficina);
                        } else {
                            visualizarReporteWeb("pdf", parametros, "Rep_Rec_recaudacion_diaria_recibos_saneados_x_oficina", req, res, mensaje + "PLANILLA DE RECAUDACION DE " + idTipoDocPagoT.getDescripcion() + " SANEADO DIARIO " + (new Fecha(fecha, Fecha.DATE_FORMAT_SIMPLE).getFecha()) + ", OFICINA: " + idOficina);
                        }
                        break;
                    case IdTipoDocumentoPago_NOTA:
                        visualizarReporteWeb("pdf", parametros, "Rep_Rec_recaudacion_diaria_notas_x_oficina", req, res, mensaje + "PLANILLA DE RECAUDACION DE " + idTipoDocPagoT.getDescripcion() + " DIARIO " + (new Fecha(fecha, Fecha.DATE_FORMAT_SIMPLE).getFecha()) + ", OFICINA: " + idOficina);
                        break;
                    case IdTipoDocumentoPago_NOTA_COBRANZA:
                        visualizarReporteWeb("pdf", parametros, "Rep_Rec_recaudacion_diaria_notas_cobranza_x_oficina", req, res, mensaje + "PLANILLA DE RECAUDACION DE " + idTipoDocPagoT.getDescripcion() + " DIARIO " + (new Fecha(fecha, Fecha.DATE_FORMAT_SIMPLE).getFecha()) + ", OFICINA: " + idOficina);
                        break;
                    case IdTipoDocumentoPago_COMPROBANTE_ELECTRONICO:
                        visualizarReporteWeb("pdf", parametros, "Rep_Rec_recaudacion_diaria_comprobantes_electronicos_x_oficina", req, res, mensaje + "PLANILLA DE RECAUDACION DE " + idTipoDocPagoT.getDescripcion() + " DIARIO " + (new Fecha(fecha, Fecha.DATE_FORMAT_SIMPLE).getFecha()) + ", OFICINA: " + idOficina);
                        break;
                }
            } else {
                parametros.put("previo", true);
                TbOficinaRecaudacion tbOficina = delegateRecaudacion.buscarOficinaRecaudacion(idOficina);
                visualizarReporteWeb("pdf", parametros, "Rep_Rec_recaudacion_planillas_x_oficina", req, res, mensaje + "PLANILLA DE RECAUDACION DE: " + tbOficina.getDescripcion() + ", DIARIO " + (new Fecha(fecha, Fecha.DATE_FORMAT_SIMPLE).getFecha()));
            }
        } catch (RuntimeException e) {
            verlog.warn(e.toString(), e);
        } finally {
            return "#";
        }
    }

    @RequestMapping(value = "buscar_OficinaRecaudacion.htm")
    public @ResponseBody
    String buscar_OficinaRecaudacion(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta respuesta = new TO_Respuesta();
        Long id = Util_Request.getLong(req, "id_oficina");

        TbOficinaRecaudacion oficinaRecaudacion;
        JSONObject obj = new JSONObject();

        try {

            oficinaRecaudacion = delegateRecaudacion.buscarOficinaRecaudacion(id);
            obj.put("id", oficinaRecaudacion.getIdCorrOficinaRecaudacion());
            obj.put("descripcion", oficinaRecaudacion.getDescripcion());
            obj.put("flag_habilitado", oficinaRecaudacion.getFlagHabilitado());
            obj.put("id_distrito", oficinaRecaudacion.getIdDistrito());
            obj.put("id_provincia", oficinaRecaudacion.getIdProvincia());

            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("OFICINA DE RECAUDACION ENCONTRADA");
            respuesta.setData(JSONSerializer.toJSON(obj.toString()).toString());

        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscar_OficinaRecaudacion.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "cargarListaSupervisores.htm")
    public @ResponseBody
    String cargarListaSupervisores(ModelMap modelo, HttpServletRequest request) {
        Long id_recibo = Util_Request.getLong(request, "id_recibo");
        TO_Respuesta rpta = new TO_Respuesta();
        TbSuministro suministro = null;

        JSONArray data = new JSONArray();
        try {
            List<TbSupervisor> lista = delegateRecaudacion.buscarTodosSupervisores();
            if (lista.size() > 0) {
                for (TbSupervisor supervisor : lista) {
                    JSONObject o = new JSONObject();
                    o.put("descripcion", supervisor.getNombres());
                    o.put("id", supervisor.getIdCorrTbSupervisor());
                    o.put("Nombre", supervisor.getNombres());
                    o.put("oficina", delegateRecaudacion.buscarOficinaRecaudacion(supervisor.getTbOficinaRecaudacion().getIdCorrOficinaRecaudacion()).getDescripcion());

                    data.add(o);

                }
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("LA LISTA CARGADA");
                rpta.setData(JSONSerializer.toJSON(data.toString()).toString());

            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("LA LISTA DE SUPERVISORES SE ENCUENTRA VACIA");
            }
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("Exception:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();

    }

    @RequestMapping(value = "cerrarCajaDiariaPorRecaudador.htm")
    public @ResponseBody
    String cerrarCajaDiariaPorRecaudador(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            delegateRecaudacion.cerrarCajaDiariaPorRecaudador();
            String dniUsuario = servicioUsuario.getDniUsuario();
            String nombreUsuario = servicioUsuario.getUsuarioLogueado();
            respuesta.setMensaje("SE HA REGISTRADO SATISFACTORIAMENTE EL CIERRE DE CAJA DEL RECAUDADOR: " + dniUsuario + " - " + nombreUsuario);
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("cerrarCajaDiariaPorRecaudador.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "cerrarCajaDiariaPorOficina.htm")
    public @ResponseBody
    String cerrarCajaDiariaPorOficina(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            delegateRecaudacion.cerrarCajaDiariaPorOficina();
            respuesta.setMensaje("SE HA REGISTRADO SATISFACTORIAMENTE EL CIERRE DE CAJA DE LA OFICINA");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("cerrarCajaDiariaPorOficina.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "dar_Baja_Supervisor.htm")
    public @ResponseBody
    String dar_Baja_Supervisor(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta respuesta = new TO_Respuesta();
        String dni = Util_Request.getString(req, "dni");
        TbSupervisor supervisor = null;
        try {

            supervisor = delegateRecaudacion.buscarTbSupervisor(dni);
            supervisor.setFlagHabilitado(false);
            delegateRecaudacion.actualizarTbSupervisor(supervisor);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("EL SUPERVISOR SE DIO DE BAJA");

        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("dar_Baja_Supervisor.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscar_Supervisor.htm")
    public @ResponseBody
    String buscar_Supervisor(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta respuesta = new TO_Respuesta();
        String dni = Util_Request.getString(req, "dni");
        TbSupervisor supervisor = null;
        JSONObject obj = new JSONObject();
        try {

            supervisor = delegateRecaudacion.buscarTbSupervisor(dni);
            obj.put("id", supervisor.getIdCorrTbSupervisor());
            obj.put("nombres", supervisor.getNombres());
            obj.put("flag_habilitado", supervisor.getFlagHabilitado());
            obj.put("dni", supervisor.getDniSupervisor());
            obj.put("id_oficina", supervisor.getTbOficinaRecaudacion().getIdCorrOficinaRecaudacion());

            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SUPERVISOR ENCONTRADO");
            respuesta.setData(JSONSerializer.toJSON(obj.toString()).toString());

        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscar_Supervisor.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscar_CajerosCerrados_y_Pendientes.htm")
    public @ResponseBody
    String buscar_CajerosCerrados(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta respuesta = new TO_Respuesta();
        String dni = Util_Request.getString(req, "dni");
        String fecha = Util_Request.getString(req, "fecha");
        TbSupervisor supervisor = null;
        JSONObject obj = new JSONObject();

        double total;
        double total2;
        try {
            Fecha fec = new Fecha(fecha);
            total = 0;
            total2 = 0;
            supervisor = delegateRecaudacion.buscarTbSupervisor(dni);
            if (supervisor != null) {
                if (supervisor.getFlagHabilitado()) {
                    List<rec_TablaBeanBinding_Cajeros_con_o_sin_Cierre> lista = delegateRecaudacion.buscarCajerosCerrados(supervisor.getTbOficinaRecaudacion().getIdCorrOficinaRecaudacion(), fec.getDate());
                    JSONArray data1 = new JSONArray();
                    JSONArray data2 = new JSONArray();
                    for (rec_TablaBeanBinding_Cajeros_con_o_sin_Cierre cierre : lista) {
                        JSONObject o = new JSONObject();
                        o.put("dni", cierre.getDni_recaudador());
                        o.put("total", cierre.getMonto());
                        o.put("nombre", cierre.getRecaudador());
                        o.put("grupo", cierre.getGrupo());
                        if (cierre.getTipo() == 0) {
                            data1.add(o);
                            total = total + cierre.getMonto();
                        } else {
                            total2 = total2 + cierre.getMonto();
                            data2.add(o);
                        }
                    }

                    respuesta.setId(TO_Respuesta.EXITO);
                    Fecha ahora = new Fecha();
                    if (fec.getFecha().equalsIgnoreCase(ahora.getFecha())) {
                        respuesta.setMensaje("INFORMACION PERTENECIENTE AL DIA DE HOY " + fecha);
                    } else {
                        respuesta.setMensaje("INFORMACION PERTENECIENTE AL DIA " + fecha);
                    }
                    obj.put("data1", JSONSerializer.toJSON(data1.toString()).toString());
                    obj.put("data2", JSONSerializer.toJSON(data2.toString()).toString());
                    obj.put("total", total);
                    obj.put("total2", total2);
                    obj.put("id_oficina", supervisor.getTbOficinaRecaudacion().getIdCorrOficinaRecaudacion());

                    respuesta.setData(JSONSerializer.toJSON(obj.toString()).toString());
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("SUPERVISOR NO HABILITADO");
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO ESTA REGISTRADO COMO SUPERVISOR");

            }

        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscar_CajerosCerrados_y_Pendientes.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "GenerarReporteCierreCajas_Cerradas_Pendientes.htm")
    public @ResponseBody
    String GenerarReporteCierreCajas_Cerradas_Pendientes(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        String cad = "";
        Long id_oficina = Util_Request.getLong(req, "id_oficina");
        String fecha = Util_Request.getString(req, "fecha");
        Map parametros = new HashMap();
        parametros.put("id_oficina", id_oficina);
        parametros.put("dia", fecha);
        //System.out.println(">>>>>>>>>>>>>>>" + num_liquidacion);
        try {
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            visualizarReporteWeb("pdf", parametros, "Rep_Rec_Cajeros_Cerrados", req, res, "RESUMEN CIERRES OFICINA: " + id_oficina + " DIA " + fecha);
        } catch (Exception e) {
        }
        return "#";
    }

    @RequestMapping(value = "obtenerListaOficinasRecaudacionHabilitadas.htm")
    public @ResponseBody
    String obtenerListaOficinasRecaudacionHabilitadas(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            List<TbOficinaRecaudacion> listaOficinasRecaudacion = this.delegateRecaudacion.buscarTodasOficinasRecaudacionHabilitadas();
            List<TO_ObjetoTipo> listaObjetoTipos = Utiles_Convert_Entidad_TO.convierteListTbOficinaRecaudacionAListObjetoTipo(listaOficinasRecaudacion);
            respuesta.setData(JSONSerializer.toJSON(listaObjetoTipos).toString());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("LISTA CARGADA");
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("LISTA NO CARGADA");
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarReciboFacturacion_BSRF.htm")
    public @ResponseBody
    String buscarReciboFacturacion_busqueda_avanzada(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numInscripcion = Long.parseLong(request.getParameter("numInscripcion") == null ? "0" : request.getParameter("numInscripcion"));
            Boolean anulados = Util_Request.getBoolean(request, "anulados");
            Boolean soloRecibosPendientes = Util_Request.getBoolean(request, "soloRecibosPendientes");

            List<rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada> lista = delegateRecaudacion.buscarReciboFacturacion_x_numInscripcion(numInscripcion, anulados, soloRecibosPendientes);
            JSONObject resp = new JSONObject();
            if (lista != null && lista.size() > 0) {
                resp.put("isMax", lista.size() >= 100);
                resp.put("lista", lista);
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("ENCONTRADO(S) " + lista.size() + " RECIBO(S) DE FACTURACIÓN");
                rpta.setData(resp.toString());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTRARON COINCIDENCIAS");
            }
            /*
             if (tipo_busq == 2) {
             lista = delegateCatastro.buscarSuministros_CodCast(idProvincia, idDistrito, idSector, idManzana, (lote == null ? -1 : lote), (sublote == null ? -1 : sublote));
             if (lista != null) {
             List<ca_TableBeanBinding_Suministros_x_CodCastastral> listaf = new ArrayList<ca_TableBeanBinding_Suministros_x_CodCastastral>(lista.size());
             for (ca_TableBeanBinding_Suministros_x_CodCastastral ca : lista) {
             if (anulados == true || ca.isHabilitado()) {
             listaf.add(ca);
             }
             }
             if (!listaf.isEmpty()) {
             //                        int total = (int) listaf.get(0).getId_ciclo();
             int total;
             if (!anulados) {
             total = listaf.size();
             resp.put("lista", listaf);
             } else {
             total = listaf.size() - 1;
             resp.put("lista", listaf.subList(1, listaf.size()));
             }
             resp.put("total", total);
             resp.put("isMax", (total >= 100) ? true : false);
             if (total > 0) {
             rpta.setId(TO_Respuesta.EXITO);
             rpta.setMensaje("ENCONTRADOS " + total + " SUMINISTROS(S)");
             rpta.setData(resp.toString());
             } else {
             rpta.setId(TO_Respuesta.FRACASO);
             rpta.setMensaje("NO SE ENCONTR&Oacute; SUMINISTROS CON LA INFORMACI&Oacute;N CATASTRAL INGRESADA");
             }
             } else {
             rpta.setId(TO_Respuesta.FRACASO);
             rpta.setMensaje("NO SE ENCONTR&Oacute; SUMINISTROS CON LA INFORMACI&Oacute;N CATASTRAL INGRESADA");
             }
             } else {
             rpta.setId(TO_Respuesta.FRACASO);
             rpta.setMensaje("NO SE ENCONTR&Oacute; SUMINISTROS CON ESA INFORMACI&Oacute;N CATASTRAL");
             }
             }
             if (tipo_busq == 3) {
             if (nombreUsuarioSuministro != null && nombreUsuarioSuministro.length() > 0) {
             nombreUsuarioSuministro = nombreUsuarioSuministro.replace(' ', '%');
             nombreUsuarioSuministro = "%" + nombreUsuarioSuministro + "%";
             } else {
             nombreUsuarioSuministro = "";
             }
             if (direccionSuministro != null && direccionSuministro.length() > 0) {
             direccionSuministro = direccionSuministro.replace(' ', '%');
             direccionSuministro = "%" + direccionSuministro + "%";
             } else {
             direccionSuministro = "";
             }
             List<mac_TableBeanBinding_buscarSuministro_Avanzada> listaAvanzada = delegateMAC.buscarSuministro_Avanzada(nombreUsuarioSuministro, "", "", direccionSuministro);
             if (listaAvanzada.size() > 0) {
             lista = new ArrayList<ca_TableBeanBinding_Suministros_x_CodCastastral>();
             for (mac_TableBeanBinding_buscarSuministro_Avanzada obj : listaAvanzada) {
             if (anulados == false && !obj.getHabilitado()) {
             continue;
             }
             ca_TableBeanBinding_Suministros_x_CodCastastral temp = new ca_TableBeanBinding_Suministros_x_CodCastastral();
             temp.setNum_inscripcion(BigInteger.valueOf(obj.getNum_inscrip()));
             temp.setCod_catastral(obj.getCod_catastral());
             temp.setNom_completo(obj.getNombre());
             temp.setDireccion(obj.getDireccion());
             temp.setTipo_suministro(obj.getTipo_suministro());
             temp.setHabilitado(obj.getHabilitado());
             lista.add(temp);
             }
             resp.put("isMax", false);
             resp.put("lista", lista);
             rpta.setId(TO_Respuesta.EXITO);
             rpta.setMensaje("SE ENCONTRARON " + lista.size() + " SUMINISTRO(S)");
             rpta.setData(resp.toString());
             } else {
             rpta.setId(TO_Respuesta.FRACASO);
             rpta.setMensaje("NO SE ENCONTRARON SUMINISTROS QUE COINCIDAN CON LA BUSQUEDA");
             }
             }
             if (tipo_busq == 4) {
             String msjFracaso = "";
             if (tipoDocumento.compareToIgnoreCase(Parametro.IdTipoDocumentoT_DNI.getVal()) == 0) {
             if (numeroDocumento.length() != 8) {
             msjFracaso = "EL DOCUMENTO DEL CLIENTE DEBE TENER 8 CARACTERES";
             }
             } else if (tipoDocumento.compareToIgnoreCase(Parametro.IdTipoDocumentoT_RUC.getVal()) == 0) {
             if (numeroDocumento.length() != 11) {
             msjFracaso = "EL DOCUMENTO DEL CLIENTE DEBE TENER 11 CARACTERES";
             }
             }
             if (msjFracaso.trim().length() == 0) {
             List<mac_TableBeanBinding_buscarSuministro_Avanzada> suministrosTipoDocumento = delegateMAC.buscarSuministro_Tipo_Documento(tipoDocumento, numeroDocumento);
             if (suministrosTipoDocumento.size() > 0) {
             lista = new ArrayList<ca_TableBeanBinding_Suministros_x_CodCastastral>();
             for (mac_TableBeanBinding_buscarSuministro_Avanzada obj : suministrosTipoDocumento) {
             if (anulados == false && !obj.getHabilitado()) {
             continue;
             }
             ca_TableBeanBinding_Suministros_x_CodCastastral temp = new ca_TableBeanBinding_Suministros_x_CodCastastral();
             temp.setNum_inscripcion(BigInteger.valueOf(obj.getNum_inscrip()));
             temp.setCod_catastral(obj.getCod_catastral());
             temp.setNom_completo(obj.getNombre());
             temp.setDireccion(obj.getDireccion());
             temp.setTipo_suministro(obj.getTipo_suministro());
             temp.setHabilitado(obj.getHabilitado());
             lista.add(temp);
             }
             resp.put("isMax", false);
             resp.put("lista", lista);
             rpta.setId(TO_Respuesta.EXITO);
             rpta.setMensaje("SE ENCONTRARON " + lista.size() + " SUMINISTRO(S)");
             rpta.setData(resp.toString());
             } else {
             rpta.setId(TO_Respuesta.FRACASO);
             rpta.setMensaje("NO SE ENCONTRARON SUMINISTROS QUE COINCIDAN CON LA BUSQUEDA");
             }
             } else {
             rpta.setId(TO_Respuesta.FRACASO);
             rpta.setMensaje(msjFracaso);
             }
             }                          
             */
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
            verlog.warn("buscarPredio_AP_Cat.htm --------", e);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("buscarPredio_AP_Cat.htm --------", e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "buscarReciboColateralBusquedaAvanzada.htm")
    public @ResponseBody
    String buscarReciboColateral_busqueda_avanzada(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numInscripcion = Long.parseLong(request.getParameter("numInscripcion") == null ? "0" : request.getParameter("numInscripcion"));
            Long numSolicitud = Long.parseLong(request.getParameter("numSolicitud") == null ? "0" : request.getParameter("numSolicitud"));
            String direccion = request.getParameter("direccion");
            String nombre = request.getParameter("nombre");
            String tipoDocumento = Util_Request.getString(request, "tipoDocumento");
            String numeroDocumento = Util_Request.getString(request, "numeroDocumento");
            Integer tipo_busq = Util_Request.getInt(request, "tipo_busq");
            Boolean anulados = Util_Request.getBoolean(request, "anulados");

            List<rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada> lista = delegateRecaudacion.buscarReciboColateralBusquedaAvanzada(tipo_busq, numSolicitud, numInscripcion, tipoDocumento, numeroDocumento, nombre, direccion, anulados);
            JSONObject resp = new JSONObject();
            if (lista != null && lista.size() > 0) {
                resp.put("isMax", lista.size() >= 100);
                resp.put("lista", lista);
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("ENCONTRADO(S) " + lista.size() + " RECIBO(S) COLATERAL(ES)");
                rpta.setData(resp.toString());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTRARON COINCIDENCIAS");
            }
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
            verlog.warn("buscarReciboColateralBusquedaAvanzada.htm --------", e);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("buscarReciboColateralBusquedaAvanzada.htm --------", e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "buscarNotaPagoBusquedaAvanzada.htm")
    public @ResponseBody
    String buscarNotaPago_busqueda_avanzada(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numInscripcion = Long.parseLong(request.getParameter("numInscripcion") == null ? "0" : request.getParameter("numInscripcion"));
            Long numSolicitud = Long.parseLong(request.getParameter("numSolicitud") == null ? "-1" : request.getParameter("numSolicitud"));
            String direccion = request.getParameter("direccion");
            String nombre = request.getParameter("nombre");
            String tipoDocumento = Util_Request.getString(request, "tipoDocumento");
            String numeroDocumento = Util_Request.getString(request, "numeroDocumento");
            Integer tipo_busq = Util_Request.getInt(request, "tipo_busq");
            Boolean anulados = Util_Request.getBoolean(request, "anulados");

            List<rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada> lista = delegateRecaudacion.buscarNotaPagoBusquedaAvanzada(tipo_busq, numSolicitud, numInscripcion, tipoDocumento, numeroDocumento, nombre, direccion, anulados);
            JSONObject resp = new JSONObject();
            if (lista != null && lista.size() > 0) {
                resp.put("isMax", lista.size() >= 100);
                resp.put("lista", lista);
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("ENCONTRADO(S) " + lista.size() + " NOTA(S) PAGO");
                rpta.setData(resp.toString());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTRARON COINCIDENCIAS");
            }
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
            verlog.warn("buscarNotaPagoBusquedaAvanzada.htm --------", e);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("buscarNotaPagoBusquedaAvanzada.htm --------", e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "obtenerTipoPagoRecibo.htm")
    public @ResponseBody
    String obtenerTipoPagoRecibo(ModelMap modelo, HttpServletRequest request) {
        List<TO_TipoPagoRecibo> listaTO = new ArrayList<TO_TipoPagoRecibo>();
        try {
            List<TbTipoPagoRecibo> lista = delegateRecaudacion.buscarTbTipoPagoRecibo();
            listaTO = Utiles_Convert_Entidad_TO.convierteTipoPagoReciboATO((ArrayList) lista);
        } catch (RuntimeException ex) {
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(listaTO).toString();
    }

    @RequestMapping(value = "obtenerTipoPagoReciboRecaudadorElect.htm")
    public @ResponseBody
    String obtenerTipoPagoReciboRecaudadorElect(ModelMap modelo, HttpServletRequest request) {
        List<TO_TipoPagoRecibo> listaTO = new ArrayList<TO_TipoPagoRecibo>();
        try {
            List<TbTipoPagoRecibo> lista = delegateRecaudacion.buscarTbTipoPagoReciboRecaudadorElectronico();
            listaTO = Utiles_Convert_Entidad_TO.convierteTipoPagoReciboATO((ArrayList) lista);
        } catch (RuntimeException ex) {
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(listaTO).toString();
    }

    @RequestMapping(value = "obtenerRecaudadoresElectronicos.htm")
    public @ResponseBody
    String obtenerRecaudadoresElectronicos(ModelMap modelo, HttpServletRequest request) {
        List<TO_ObjetoTipo> listaTO = new ArrayList<TO_ObjetoTipo>();
        try {
            List<TbRecaudador> lista = delegateRecaudacion.buscarTbRecaudadoresElectronicos();
            listaTO = Utiles_Convert_Entidad_TO.convierteRecaudadorATO((ArrayList) lista);
        } catch (RuntimeException ex) {
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(listaTO).toString();
    }

    @RequestMapping(value = "buscarRecibosFacturacionPendientesSuministro.htm")
    public @ResponseBody
    String buscarRecibosFacturacionPendientesSuministro(HttpServletRequest request) {

        TO_Respuesta respuesta = new TO_Respuesta();
        Long numSuministro = Util_Request.getLong(request, "numSuministro");
        SuministroRecibosPendientes suministroRecibosPendientes = null;
        if (numSuministro != null) {
            try {
                delegateRecaudacion.verificarUsuarioRecaudador();
                boolean cajeroCerrado = delegateRecaudacion.isCajeroCerrado(servicioUsuario.getDniUsuario());
                if (cajeroCerrado) {
                    throw new ExceptionRecaudacion("CAJA CERRADA. NO PUEDE RECAUDAR");
                }
                boolean oficinaCerrada = delegateRecaudacion.isOficinaCerrada(servicioUsuario.getDniUsuario());
                if (oficinaCerrada) {
                    throw new ExceptionRecaudacion("OFICINA CERRADA, NO PUEDE RECAUDAR");
                }

                suministroRecibosPendientes = delegateRecaudacion.buscarDocumentos_del_SuministroPendiente(numSuministro);
//                JsonConfig x = new JsonConfig();
//                JSON_Util.registrarValorPorDefecto(x, Long.class, null);
                if (suministroRecibosPendientes != null) {
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setMensaje("EL SUMINISTRO " + numSuministro + " TIENE " + suministroRecibosPendientes.getListaDocumentosNegocioPendientes().size() + " DOCUMENTOS(S) PENDIENTE(S)");
                    respuesta.setData(JSONSerializer.toJSON(suministroRecibosPendientes).toString());
                }

            } catch (ExceptionRecaudacion e) {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("" + e.toString());
                // verlog.warn("===ERROR EN buscarRecibosFacturacionPendientesSuministro==> " + e.toString(), e);
                verlog.warn(e.toString(), e);
            } catch (Exception e) {
                respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
                respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
                verlog.warn("===ERROR EN buscarRecibosFacturacionPendientesSuministro==> " + e.toString(), e);
                verlog.warn(e.toString(), e);
                e.printStackTrace();
            }
        } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("C&Oacute;DIGO DE RECIBO INCORRECTO");
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    //PAGO POR VENTANILLA
    @RequestMapping(value = "pagarRecibosFacturacionSuministro.htm")
    public @ResponseBody
    String pagarRecibosFacturacionSuministro(@RequestParam(required = false, defaultValue = "") String recibos,
            @RequestParam(required = false, defaultValue = "") String datosPago, @RequestParam(required = false, defaultValue = "") Long idCorrSuministroAutorizacionPagoEspecial) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            JSONObject jsono = JSONObject.fromObject(datosPago, JSON_Util.getJsonConfigMayus());
            JSONArray jsona = JSONArray.fromObject(recibos);
            PagoRecibo pagoRecibo = (PagoRecibo) JSONObject.toBean(jsono, getJsonConfigPagoRecibo());
            TO_ReciboPagado toReciboPagado;
            List<Long> recibosPagar = new ArrayList<Long>(1);
            List<Long> notasDebito = new ArrayList<Long>(1);
            List<Long> notasCredito = new ArrayList<Long>(1);
            List<Long> notasCobranza = new ArrayList<Long>(1);

            for (int i = 0; i < jsona.size(); i++) {
                JSONObject documento = jsona.getJSONObject(i);
                Long idCorr = documento.getLong("idCorr");
                switch (Parametro.getTipoDocumentoSustento(documento.getString("tipoDoc"))) {
                    case IdTipoDocumentoSustento_RF: {
                        recibosPagar.add(idCorr);
                        break;
                    }
                    case IdTipoDocumentoSustento_ND: {
                        notasDebito.add(idCorr);
                        break;
                    }
                    case IdTipoDocumentoSustento_NC: {
                        notasCredito.add(idCorr);
                        break;
                    }
                    case IdTipoDocumentoSustento_NCOB: {
                        notasCobranza.add(idCorr);
                    }
                }
            }

            toReciboPagado = delegateRecaudacion.pagarRecibosFacturacionSuministro(pagoRecibo, recibosPagar, notasDebito, notasCredito, notasCobranza, idCorrSuministroAutorizacionPagoEspecial);
            if (toReciboPagado != null) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setData(JSONSerializer.toJSON(toReciboPagado).toString());
                rpta.setMensaje("SE PAGARON " + recibosPagar.size() + " RECIBOS DE FACTURACIÓN CON ÉXITO. TICKET Nro " + toReciboPagado.getIdCorrTicket());
            }
        } catch (ExceptionRecaudacion e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.getMessage());
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.getMessage());
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    private JsonConfig getJsonConfigPagoRecibo() {
        JsonConfig jsonConfig = new JsonConfig();
        jsonConfig.setRootClass(PagoRecibo.class);
        Map<String, Class> classMap = new HashMap<String, Class>();
        classMap.put("listaDetallesRecaudacion", RecaudacionDiariaSustento.class);
        jsonConfig.setClassMap(classMap);
        return jsonConfig;
    }

    @RequestMapping(value = "buscarDuplicadoRec.htm")
    public @ResponseBody
    String buscarDuplicado(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String[] parametros = Util_Request.getString(request, "numDuplicado").split("-");
            String numDuplicado = parametros[0];
            int opcionDuplicado = Util_Request.getInt(request, "opcionDuplicado");
            Long ticketDeposito, idCorrOficina;
            String dniRecaudador;
            Fecha fecha;
            switch (opcionDuplicado) {
                case 1: {
                    Long idCorrTicket = delegateRecaudacion.buscarTbRecaudacionDiariaPorTicket(Long.parseLong(numDuplicado));
                    if (idCorrTicket != null) {
                        respuesta.setId(TO_Respuesta.EXITO);
                        respuesta.setData(idCorrTicket.toString());
                        respuesta.setMensaje("NUM. DE TICKET ENCONTRADO");
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("ERROR: NUM. DE TICKET NO EXISTE");
                    }
                    break;
                }
                case 2:
                    fecha = new Fecha(parametros[0]);
                    dniRecaudador = parametros[1];
                    Boolean cajaCerrada = delegateRecaudacion.verificarCierreCajero(dniRecaudador, fecha.getDate());
                    if (cajaCerrada) {
                        respuesta.setId(TO_Respuesta.EXITO);
                        respuesta.setMensaje("RECAUDADOR " + dniRecaudador + " HA CERRADO CAJA. GENERANDO REPORTE, ESPERE POR FAVOR ...");
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("RECAUDADOR " + dniRecaudador + " NO HA CERRADO CAJA EL DÍA " + fecha.getFecha());
                    }
                    break;
                case 3:
                    fecha = new Fecha(parametros[0]);
                    idCorrOficina = Long.valueOf(parametros[1]);
                    Boolean oficinaCerrada = delegateRecaudacion.verificarCierreOficina(idCorrOficina, fecha.getDate());
                    if (oficinaCerrada) {
                        respuesta.setId(TO_Respuesta.EXITO);
                        respuesta.setMensaje("OFICINA RECAUDACI&Oacute;N CERRADA. GENERANDO REPORTE, ESPERE POR FAVOR ...");
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("OFICINA RECAUDACI&Oacute;N NO HA CERRADO EL DÍA " + fecha.getFecha());
                    }
                    break;
                case 4:
                    ticketDeposito = Long.valueOf(parametros[0]);
                    dniRecaudador = parametros[1];
                    delegateRecaudacion.verificarDuplicadoPlanillaDeposito(ticketDeposito, dniRecaudador);
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setMensaje("PLANILLA DE DEP&Oacute;SITO ENCONTRADA. GENERANDO REPORTE, ESPERE POR FAVOR ...");
                    break;
                case 5:
                    ticketDeposito = Long.valueOf(parametros[0]);
                    idCorrOficina = Long.valueOf(parametros[1]);
                    delegateRecaudacion.verificarDuplicadoPlanillaRemito(ticketDeposito, idCorrOficina);
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setMensaje("PLANILLA DE REMITO ENCONTRADA. GENERANDO REPORTE, ESPERE POR FAVOR ...");
                    break;
                case 6:
                    ticketDeposito = Long.valueOf(parametros[0]);
                    idCorrOficina = Long.valueOf(parametros[1]);
                    delegateRecaudacion.verificarDuplicadoComprobanteVoucher(ticketDeposito, idCorrOficina);
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setMensaje("COMPROBRANTE DE VOUCHER DE DEP&Oacute;SITO ENCONTRADO. GENERANDO REPORTE, ESPERE POR FAVOR ...");
                    break;
            }
        } catch (ExceptionComercial e) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(e.getMessage());
            verlog.warn(e.toString(), e);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "pagarRecibosFacturacionPorEntidadFinanciera.htm")
    public @ResponseBody
    String pagarRecibosFacturacionPorEntidadFinanciera(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            String idEntidadFinancieraT = Util_Request.getString(request, "idEntidadFinancieraT");
            String planillaEntidadFinanciera = Util_Request.getString(request, "planillaEntidadFinanciera");
            String recibosAPagar = Util_Request.getString(request, "recibosAPagar");
            JSONArray jsona = JSONArray.fromObject(recibosAPagar);
            List<TO_PagoReciboEntidadFinanciera> listRecibos = new ArrayList<TO_PagoReciboEntidadFinanciera>(1);
            JSONObject jSONObject;
            TO_PagoReciboEntidadFinanciera pagoRecibo;
            for (int i = 0; i < jsona.size(); i++) {
                jSONObject = jsona.getJSONObject(i);
                pagoRecibo = new TO_PagoReciboEntidadFinanciera();
                pagoRecibo.setNumInscripcion(jSONObject.getLong("numInscripcion"));
                pagoRecibo.setIdCorrRecFac(jSONObject.getLong("idCorrRecFac"));
                pagoRecibo.setFechaPago(jSONObject.getString("fechaPago"));
                pagoRecibo.setFlagPago(Boolean.FALSE);
                pagoRecibo.setMonto(new BigDecimal(jSONObject.getDouble("montoRecibo")));
                pagoRecibo.setMontoRedondeo(new BigDecimal(jSONObject.getDouble("montoRedondeo")));
                listRecibos.add(pagoRecibo);
            }
            int size = listRecibos.size();
            delegateRecaudacion.pagarRecibosFacturacionPorEntidadFinanciera(idEntidadFinancieraT, planillaEntidadFinanciera, listRecibos);
            if (listRecibos.isEmpty()) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("TODOS LOS RECIBOS SE PAGARON EXITOSAMENTE");
            } else if (size == listRecibos.size()) {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NING&Uacute;N RECIBO PUDO SER PAGADO");
            } else {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE PAGARON " + (size - listRecibos.size()) + " RECIBO(S) Y NO SE PAGARON " + listRecibos.size() + " RECIBOS(S)");
            }
            rpta.setData(JSONSerializer.toJSON(listRecibos).toString());
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.getMessage());
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "registrarPagosDobles.htm")
    public @ResponseBody
    String registrarPagosDobles(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            String idEntidadFinancieraT = Util_Request.getString(request, "idEntidadFinancieraT");
            String planillaEntidadFinanciera = Util_Request.getString(request, "planillaEntidadFinanciera");
            String recibosPagoDoble = Util_Request.getString(request, "recibosPagoDoble");
            JSONArray jsona = JSONArray.fromObject(recibosPagoDoble);
            List<TO_PagoReciboEntidadFinanciera> listRecibos = new ArrayList<TO_PagoReciboEntidadFinanciera>(1);
            JSONObject jSONObject;
            TO_PagoReciboEntidadFinanciera pagoDoble;
            for (int i = 0; i < jsona.size(); i++) {
                jSONObject = jsona.getJSONObject(i);
                pagoDoble = new TO_PagoReciboEntidadFinanciera();
                pagoDoble.setNumInscripcion(jSONObject.getLong("numInscripcion"));
                pagoDoble.setIdCorrRecFac(jSONObject.getLong("idCorrRecFac"));
                pagoDoble.setIdTipoDocumentoPagado(Parametro.IdTipoDocumentoPago_RF.getInt());
                pagoDoble.setMonto(new BigDecimal(jSONObject.getString("monto")));
                pagoDoble.setFlagPago(Boolean.FALSE);
                pagoDoble.setFechaPago(jSONObject.getString("fechaPago"));
                listRecibos.add(pagoDoble);
            }
            int size = listRecibos.size();
            delegateRecaudacion.registrarPagosDobles(idEntidadFinancieraT, planillaEntidadFinanciera, listRecibos);
            if (size == listRecibos.size()) {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE REGISTR&Oacute; NING&Uacute;N PAGO DOBLE");
            } else if (listRecibos.isEmpty()) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE REGISTRARON TODOS LOS PAGOS DOBLES EXITOSAMENTE");
            } else {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE REGISTRARON " + (size - listRecibos.size()) + " PAGOS DOBLES Y NO SE REGISTRARON " + listRecibos.size());
            }
            rpta.setData(JSONSerializer.toJSON(listRecibos).toString());
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("ERROR: " + e.getMessage());
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "registrarPagosNoEncontrados.htm")
    public @ResponseBody
    String registrarPagosNoEncontrados(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            String idEntidadFinancieraT = Util_Request.getString(request, "idEntidadFinancieraT");
            String planillaEntidadFinanciera = Util_Request.getString(request, "planillaEntidadFinanciera");
            String listaNoEncontrados = Util_Request.getString(request, "listaNoEncontrados");
            JSONArray jsona = JSONArray.fromObject(listaNoEncontrados);
            List<TO_PagoReciboEntidadFinanciera> listPagos = new ArrayList<TO_PagoReciboEntidadFinanciera>(1);
            JSONObject jSONObject;
            TO_PagoReciboEntidadFinanciera pagoNoEncontrado;
            for (int i = 0; i < jsona.size(); i++) {
                jSONObject = jsona.getJSONObject(i);
                pagoNoEncontrado = new TO_PagoReciboEntidadFinanciera();
                pagoNoEncontrado.setNumInscripcion(jSONObject.getLong("numInscripcion"));
                pagoNoEncontrado.setMonto(new BigDecimal(jSONObject.getString("monto")));
                pagoNoEncontrado.setFlagPago(Boolean.FALSE);
                pagoNoEncontrado.setFechaPago(jSONObject.getString("fechaPago"));
                listPagos.add(pagoNoEncontrado);
            }
            int size = listPagos.size();
            delegateRecaudacion.registrarPagosNoEncontrados(idEntidadFinancieraT, planillaEntidadFinanciera, listPagos);
            if (size == listPagos.size()) {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE REGISTR&Oacute; NING&Uacute;N PAGO NO ENCONTRADO");
            } else if (listPagos.isEmpty()) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE REGISTRARON TODOS LOS PAGOS NO ENCONTRADOS EXITOSAMENTE");
            } else {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE REGISTRARON " + (size - listPagos.size()) + " PAGOS NO ENCONTRADOS Y NO SE REGISTRARON " + listPagos.size());
            }
            rpta.setData(JSONSerializer.toJSON(listPagos).toString());
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("ERROR: " + e.getMessage());
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "registrarPagoDobleManual.htm")
    public @ResponseBody
    String registrarPagoDobleManual(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        TO_ReciboPagado toReciboPagado;
        JSONObject jsono;
        PagoRecibo pagoRecibo;
        try {
            jsono = JSONObject.fromObject(Util_Request.getString(request, "data"), JSON_Util.getJsonConfigMayus());
            pagoRecibo = (PagoRecibo) JSONObject.toBean(jsono, getJsonConfigPagoRecibo());
            toReciboPagado = delegateRecaudacion.registrarPagoDobleManual(pagoRecibo);
            if (toReciboPagado != null) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setData(JSONSerializer.toJSON(toReciboPagado).toString());
                rpta.setMensaje("PAGO DOBLE DE RECIBO " + pagoRecibo.getCodigoRecibo() + " REGISTRADO EXITOSAMENTE. SE GENERÁ NOTA DE COBRANZA " + toReciboPagado.getNumReciboPagado() + ". Nro DE TICKET " + toReciboPagado.getIdCorrTicket() + ".");
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("ERROR AL REGISTRAR PAGO DOBLE");
            }
        } catch (ExceptionAdministrarPagos e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.getMessage());
        } catch (ExceptionComercial e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.getMessage());
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarReciboPagoDoble.htm")
    public @ResponseBody
    String buscarReciboPagoDoble(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            TO_DetallePagoDoble toDetallePagoDoble;
            Integer idTipoDocumentoPagoT = Util_Request.getInt(request, "idTipoDocumentoPagoT");
            String codRecibo = Util_Request.getString(request, "codRecibo");
            toDetallePagoDoble = delegateRecaudacion.buscarReciboPagoDoble(idTipoDocumentoPagoT, codRecibo);
            Parametro tipoDocumentoPago = Parametro.getTipoDocumentoPagado(idTipoDocumentoPagoT.toString());
            Parametro estadoRecibo = null;
            Boolean exito = false;
            switch (tipoDocumentoPago) {
                case IdTipoDocumentoPago_RF:
                    estadoRecibo = Parametro.getEstadoPagoRF(Short.parseShort(toDetallePagoDoble.getIdEstadoReciboT().toString()));
                    exito = Parametro.IdEstadoPagoRF_CANCELADO.compare(estadoRecibo.getVal());
                    break;
                case IdTipoDocumentoPago_RC:
                    estadoRecibo = Parametro.getEstadoPagoRC(Short.parseShort(toDetallePagoDoble.getIdEstadoReciboT().toString()));
                    exito = Parametro.IdEstadoPagoRC_CANCELADO.compare(estadoRecibo.getVal());
                    break;
                case IdTipoDocumentoPago_NOTA:
                    estadoRecibo = Parametro.getEstadoPagoN(Short.parseShort(toDetallePagoDoble.getIdEstadoReciboT().toString()));
                    exito = Parametro.IdEstadoPagoN_CANCELADO.compare(estadoRecibo.getVal());
                    break;
            }
            if (exito) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("RECIBO ENCONTRADO PROCEDA A REGISTRAR EL PAGO DOBLE");
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE PUEDE REGISTRAR PAGO DOBLE PORQUE EL RECIBO SE ENCUENTRA EN ESTADO " + estadoRecibo.getDescripcion());
            }
            rpta.setData(JSONSerializer.toJSON(toDetallePagoDoble).toString());
        } catch (ExceptionAdministrarPagos e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("ERROR AL BUSCAR RECIBO, " + e.toString());
        } catch (ExceptionComercial e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("ERROR: " + e.getMessage());
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarSuministroPagoAnticipo.htm")
    public @ResponseBody
    String buscarSuministroPagoAnticipo(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            SuministroRecibosPendientes srp;
            Long suministro = Util_Request.getLong(request, "suministro");
            srp = delegateRecaudacion.buscarSuministroPagoAnticipo(suministro);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SUMINISTRO ENCONTRADO. PROCEDA A PAGAR ANTICIPO");
            rpta.setData(JSONSerializer.toJSON(srp).toString());
        } catch (ExceptionAdministrarPagos e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (ExceptionComercial e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("ERROR: " + e.getMessage());
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "realizarPagoAnticipo.htm")
    public @ResponseBody
    String realizarPagoAnticipo(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        JSONObject jsono;
        PagoRecibo pagoRecibo;
        TO_ReciboPagado toReciboPagado;
        try {
            jsono = JSONObject.fromObject(Util_Request.getString(request, "data"), JSON_Util.getJsonConfigMayus());
            pagoRecibo = (PagoRecibo) JSONObject.toBean(jsono, getJsonConfigPagoRecibo());
            toReciboPagado = delegateRecaudacion.realizarPagoAnticipo(pagoRecibo);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(toReciboPagado).toString());
            rpta.setMensaje("SE REALIZ&Oacute; PAGO ANTICIPO EXITOSAMENTE. SE GENER&Oacute; NOTA DE COBRANZA " + toReciboPagado.getNumReciboPagado() + ". Nro DE TICKET " + toReciboPagado.getIdCorrTicket() + ".");
        } catch (ExceptionAdministrarPagos e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.getMessage());
        } catch (ExceptionComercial e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.getMessage());
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarSuministroPagoACuenta.htm")
    public @ResponseBody
    String buscarSuministroPagoACuenta(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            SuministroRecibosPendientes sumRecPen;
            Long suministro = Util_Request.getLong(request, "suministro");
            sumRecPen = delegateRecaudacion.buscarSuministroPagoACuenta(suministro);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SUMINISTRO ENCONTRADO. PROCEDA A REALIZAR PAGO A CUENTA");
            rpta.setData(JSONSerializer.toJSON(sumRecPen).toString());
        } catch (ExceptionAdministrarPagos e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (ExceptionComercial e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("ERROR: " + e.getMessage());
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "realizarPagoACuenta.htm")
    public @ResponseBody
    String realizarPagoACuenta(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        JSONObject jsono;
        PagoRecibo pagoRecibo;
        TO_ReciboPagado toReciboPagado;
        try {
            jsono = JSONObject.fromObject(Util_Request.getString(request, "data"), JSON_Util.getJsonConfigMayus());
            pagoRecibo = (PagoRecibo) JSONObject.toBean(jsono, getJsonConfigPagoRecibo());
            toReciboPagado = delegateRecaudacion.realizarPagoACuenta(pagoRecibo);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(toReciboPagado).toString());
            rpta.setMensaje("SE REALIZ&Oacute; PAGO A CUENTA EXITOSAMENTE. SE GENER&Oacute; NOTA DE COBRANZA " + toReciboPagado.getNumReciboPagado() + ". Nro DE TICKET " + toReciboPagado.getIdCorrTicket() + ".");
        } catch (ExceptionAdministrarPagos e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.getMessage());
        } catch (ExceptionComercial e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.getMessage());
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    public void generarReporteWebSinConexion(String tipo, Map<String, String> params, String reporte, List lista, HttpServletRequest req, HttpServletResponse res) throws ClassNotFoundException {
        if (tipo.trim().equalsIgnoreCase("pdf")) {
            tipo = "application/pdf";
        } else {
            tipo = "text/html";
        }
        try {
            JRExporter exporter = null;
            JasperPrint jasperPrint = this.delegateCatastro.generarReporteSinConexion(reporte, params, lista);
            HttpServletResponse response = res;
            HttpServletRequest request = req;
            if (req.getQueryString().indexOf("&visorpdf") == -1) {
                response.setHeader("Content-Disposition", "attachment; filename=\"reporte.pdf\";");
            } else {
                response.setHeader("x-frame-options", "SAMEORIGIN");
            }
            response.setContentType(tipo);

            if ("application/pdf".equals(tipo)) {
                exporter = new JRPdfExporter();
                exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, response.getOutputStream());
            } else if ("text/html".equals(tipo)) {
                exporter = new JRHtmlExporter();
                exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, response.getWriter());
            }
            if (exporter != null) {
                exporter.exportReport();
            }
        } catch (Exception ex) {
            verlog.warn("generarReporteWebSinConexion()", ex);
        }
    }

    @RequestMapping(value = "generarTicketDeposito.htm")
    public @ResponseBody
    String generarTicketDeposito(
            @RequestParam(required = false, defaultValue = "") String fechaRecaudacion,
            @RequestParam(required = false, defaultValue = "") String lOficinasCars) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            if (fechaRecaudacion != null) {
                JSONArray arrOficinasCars = JSONArray.fromObject(lOficinasCars);
                List<TO_OficinaCars> listOficinasCars = getOficinasCars(arrOficinasCars);
                delegateRecaudacion.generarTicketsDepositos(new Fecha(fechaRecaudacion).getDate(), listOficinasCars);
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("LOS TICKETS DE DEP&Oacute;SITOS SE GENERARON SATISFACTORIAMENTE. REDIRECCIONANDO...");
            } else if (fechaRecaudacion == null) {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE HA RECONOCIDO LA FECHA DE RECAUDACI&Oacute;N");
            }
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "obtenerRecaudacionPendienteDeposito.htm")
    public @ResponseBody
    String obtenerRecaudacionPendienteDeposito(
            @RequestParam(required = false, defaultValue = "") Boolean soloEfectivo) {
        TO_Respuesta rpta = new TO_Respuesta();
        List<TO_RecaudacionDeposito> recDepositar;
        try {
            recDepositar = delegateRecaudacion.buscarRecaudacionPendienteDeposito(servicioUsuario.getDniUsuario(), soloEfectivo);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE ENCONTR&Oacute; RECAUDACI&Oacute;N PENDIENTE A DEPOSITAR. "
                    + (soloEfectivo ? "SE HA CARGADO S&Oacute;LO EL DINERO EN EFECTIVO." : "SE HA CARGADO LO RECAUDADO POR TODOS LOS TIPOS DE PAGO.") + " POR FAVOR, PROCEDA A DETALLAR");
            rpta.setData(JSONSerializer.toJSON(recDepositar).toString());
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarTicketDeposito.htm")
    public @ResponseBody
    String buscarTicketDeposito(
            @RequestParam(required = false, defaultValue = "") Long idCorrTicket,
            @RequestParam(required = false, defaultValue = "") String fechaRecaudacion) {
        TO_Respuesta rpta = new TO_Respuesta();
        if (idCorrTicket != null && fechaRecaudacion != null) {
            try {
                TO_TicketDeposito td = delegateRecaudacion.buscarTicketDeposito(idCorrTicket, new Fecha(fechaRecaudacion).getDate());
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("TICKET DE DEP&Oacute;SITO NUM. " + td.getIdCorrTicketDeposito() + " ENCONTRADO. POR FAVOR PROCEDA A DETALLAR SU RECAUDACI&Oacute;N");
                rpta.setData(JSONSerializer.toJSON(td).toString());
            } catch (ExceptionComercial ec) {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje(ec.getMessage());
            } catch (Exception ex) {
                rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
                rpta.setMensaje(ex.getMessage());
            }
        } else if (idCorrTicket == null) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("NO SE HA RECONOCIDO EL CODIGO DEL DEPOSITO");
        } else if (fechaRecaudacion == null) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("NO SE HA RECONOCIDO LA FECHA DE RECAUDACI&Oacute;N");
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "marcarRecaudacionParaDeposito.htm")
    public @ResponseBody
    String marcarRecaudacionParaDeposito(
            @RequestParam(required = false) String lRecDeposito,
            @RequestParam(required = false) Boolean soloEfectivo
    ) {
        TO_Respuesta rpta = new TO_Respuesta();
        String idsTickets;
        try {
            if (lRecDeposito != null) {
                JSONArray listDepositos = JSONArray.fromObject(lRecDeposito);
                List<TO_RecaudacionDeposito> lTORecDeposito = getRecaudacionesDeposito(listDepositos);
                idsTickets = delegateRecaudacion.marcarRecaudacionParaDeposito(lTORecDeposito, soloEfectivo);
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE MARC&Oacute; Y ASIGN&Oacute; RECAUDACI&Oacute;N PARA DEP&Oacute;SITO EXITOSAMENTE " + (soloEfectivo ? "(ENTREGA PARCIAL)" : "(ENTREGA TOTAL)"));
                rpta.setData(idsTickets);
            } else if (lRecDeposito == null) {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE HA RECONOCIDO EL DETALLE DEL DEP&Oacute;SITO");
            }
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "generarPlanillasDepositoCajero.htm")
    public @ResponseBody
    String generarPlanillasDepositoCajero(
            @RequestParam(required = false) String idsTickets,
            @RequestParam(required = false) String dniUsuario,
            @RequestParam(required = false) Boolean duplicado,
            HttpServletRequest req, HttpServletResponse res) {
        TbUsuario usuario;
        try {
            if (idsTickets != null) {
                if (dniUsuario == null) {
                    usuario = servicioUsuario.getUsuario();
                    if (usuario != null) {
                        dniUsuario = usuario.getIdUsuario();
                    }
                }
                Map parametros = new HashMap();
                parametros.put("lista_tickets", idsTickets);
                parametros.put("dni_recaudador", dniUsuario);
                parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
                parametros.put("duplicado", duplicado);
                visualizarReporteWeb("pdf", parametros, "Rep_Rec_ListaDepositosCajero", req, res, "PLANILLAS DE DEPOSITOS DE CAJERO: " + dniUsuario);
            }
        } catch (Exception ex) {
            verlog.error("Error generarPlanillasDepositoCajero", ex);
        }
        return "#";
    }

    @RequestMapping(value = "registrarVouchersDeposito.htm")
    public @ResponseBody
    String registrarVouchersDeposito(
            @RequestParam(required = false, defaultValue = "") Long idCorrTicket,
            @RequestParam(required = false, defaultValue = "") String codigoCheque,
            @RequestParam(required = false, defaultValue = "") String lVouchers
    ) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            if (lVouchers != null) {
                JSONArray listVouchers = JSONArray.fromObject(lVouchers);
                List<TO_Voucher> lTOVouchers = getVouchersDeposito(listVouchers);
                delegateRecaudacion.registrarVouchersDeposito(idCorrTicket, codigoCheque, lTOVouchers);
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE REGISTRARON LOS VOUCHERS DE DEP&Oacute;SITOS EXITOSAMENTE PARA EL TICKET " + idCorrTicket);
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE HA RECONOCIDO LOS DATOS DE VOUCHERS A REGISTRAR");
            }
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "obtenerDepositosARegistrarVouchers.htm")
    public @ResponseBody
    String obtenerDepositosARegistrarVouchers(
            @RequestParam(required = false, defaultValue = "") String fecRecaudacion
    ) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Fecha fecha = new Fecha(fecRecaudacion);
            List<TO_DepositoRemito> lDepositos = delegateRecaudacion.obtenerDepositosARegistrarVouchers(fecha.getDate());
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(lDepositos).toString());
            rpta.setMensaje("EXISTE(N) " + lDepositos.size() + " DEP&Oacute;SITO(S) REMITIDO(S) PARA " + fecha.getFecha() + ", PROCEDA A REGISTRAR LOS VOUCHERS");
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    private List<TO_OficinaCars> getOficinasCars(JSONArray listOficinasCars) {
        List<TO_OficinaCars> lTOOficinasCars = new ArrayList<TO_OficinaCars>();
        TO_OficinaCars ofinCars;
        for (Object jobj : listOficinasCars) {
            JSONObject jsono = JSONObject.fromObject(jobj, JSON_Util.getJsonConfigMayus());
            ofinCars = (TO_OficinaCars) JSONObject.toBean(jsono, TO_OficinaCars.class);
            lTOOficinasCars.add(ofinCars);
        }
        return lTOOficinasCars;
    }

    private List<TO_RecaudacionDeposito> getRecaudacionesDeposito(JSONArray listDepositos) {
        List<TO_RecaudacionDeposito> lTORecDeposito = new ArrayList<TO_RecaudacionDeposito>();
        TO_RecaudacionDeposito recDep;
        for (Object jobj : listDepositos) {
            recDep = (TO_RecaudacionDeposito) JSONObject.toBean(JSONObject.fromObject(jobj.toString()), getJsonConfigRecaudacionDeposito());
            lTORecDeposito.add(recDep);
        }
        return lTORecDeposito;
    }

    private List<TO_Voucher> getVouchersDeposito(JSONArray listVouchers) {
        List<TO_Voucher> lTOVouchers = new ArrayList<TO_Voucher>();
        TO_Voucher voucher;
        for (Object jobj : listVouchers) {
            voucher = (TO_Voucher) JSONObject.toBean(JSONObject.fromObject(jobj.toString(), JSON_Util.getJsonConfigMayus()), TO_Voucher.class);
            lTOVouchers.add(voucher);
        }
        return lTOVouchers;
    }

    @RequestMapping(value = "generarRemitoDeDeposito.htm")
    public @ResponseBody
    String generarRemitoDeDeposito(
            @RequestParam(required = false, defaultValue = "") String listRecRemito) {
        TO_Respuesta rpta = new TO_Respuesta();
        String idsTickets;
        try {
            if (listRecRemito != null) {
                JSONArray listaRecRemito = JSONArray.fromObject(listRecRemito);
                List<TO_RecaudacionRemito> lTORecRemito = getRecaudacionesRemito(listaRecRemito);
                idsTickets = delegateRecaudacion.generarRemitoDeDeposito(lTORecRemito);
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE GENER&Oacute; REMITO DE DEP&Oacute;SITO EXITOSAMENTE. PARA CONTINUAR CON LOS DEM&Aacute;S TICKETS DE DEP&Oacute;SITO DEBE ACTUALIZAR LA LISTA");
                rpta.setData(idsTickets);
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE HA RECONOCIDO LOS DATOS DE LA RECAUDACI&Oacute;N A REMITIR");
            }
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "obtenerRecaudacionParaRemito.htm")
    public @ResponseBody
    String obtenerRecaudacionParaRemito() {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            List<TO_RecaudacionRemito> listRemitos = delegateRecaudacion.obtenerRecaudacionParaRemito();
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(listRemitos).toString());
            rpta.setMensaje("SE ACTUALIZ&Oacute; RECAUDACI&Oacute;N A GENERAR REMITO SATISFACTORIAMENTE. PROCEDA A GENERAR REMITO DE DEP&Oacute;SITO");
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    private List<TO_RecaudacionRemito> getRecaudacionesRemito(JSONArray listaRecRemito) {
        List<TO_RecaudacionRemito> lTORecRemito = new ArrayList<TO_RecaudacionRemito>();
        TO_RecaudacionRemito recRemito;
        for (Object jobj : listaRecRemito) {
            recRemito = (TO_RecaudacionRemito) JSONObject.toBean(JSONObject.fromObject(jobj.toString()), TO_RecaudacionRemito.class);
            lTORecRemito.add(recRemito);
        }
        return lTORecRemito;
    }

    private JsonConfig getJsonConfigRecaudacionDeposito() {
        JsonConfig jsonConfig = new JsonConfig();
        jsonConfig.setRootClass(TO_RecaudacionDeposito.class);
        Map<String, Class> classMap = new HashMap<String, Class>();
        classMap.put("listaDetalles", TO_RecaudacionDepositoDetalle.class);
        jsonConfig.setClassMap(classMap);
        return jsonConfig;
    }

    @RequestMapping(value = "generarPlanillasRemitoSupervisor.htm")
    public @ResponseBody
    String generarPlanillasRemitoSupervisor(
            @RequestParam(required = false) String idsTickets,
            @RequestParam(required = false) Boolean duplicado,
            HttpServletRequest req, HttpServletResponse res) {
        try {
            if (idsTickets != null) {
                Map parametros = new HashMap();
                parametros.put("lista_tickets", idsTickets);
                parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
                parametros.put("duplicado", duplicado);
                visualizarReporteWeb("pdf", parametros, "Rep_Rec_ListaRemitosOficina", req, res, "PLANILLAS DE DEPOSITOS DE OFICINA NUM. : " + idsTickets);
            }
        } catch (Exception ex) {
            verlog.error("Error generarPlanillasRemitoSupervisor", ex);
        }
        return "#";
    }

    @RequestMapping(value = "obtenerRecaudacionChequeDeposito.htm")
    public @ResponseBody
    String obtenerRecaudacionChequeDeposito(
            @RequestParam(required = false, defaultValue = "") String fechaRecaudacion) {
        TO_Respuesta rpta = new TO_Respuesta();
        if (fechaRecaudacion != null) {
            try {
                List<RecaudacionChequeDeposito> listaRecaudacion = delegateRecaudacion.obtenerRecaudacionChequeDeposito(new Fecha(fechaRecaudacion).getDate());
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("DETALLES DE LA RECAUDACI&Oacute;N POR " + Parametro.idTipoPagoRecibo_CHEQUE.getDescripcion() + " ENCONTRADOS. REVISE LA LISTA DE CHEQUES RECAUDADOS");
                rpta.setData(JSONSerializer.toJSON(listaRecaudacion).toString());
            } catch (ExceptionComercial ec) {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje(ec.getMessage());
            } catch (Exception ex) {
                rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
                rpta.setMensaje(ex.getMessage());
            }
        } else {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("NO SE HA RECONOCIDO LA FECHA DE RECAUDACI&Oacute;N");
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "obtenerRecaudacionTarjetaDeposito.htm")
    public @ResponseBody
    String obtenerRecaudacionTarjetaDeposito(
            @RequestParam(required = false, defaultValue = "") String fechaRecaudacion,
            @RequestParam(required = false, defaultValue = "") Integer idTarjeta) {
        TO_Respuesta rpta = new TO_Respuesta();
        if (fechaRecaudacion != null && idTarjeta != null) {
            try {
                List<RecaudacionTarjetaDeposito> listaRecaudacion = delegateRecaudacion.obtenerRecaudacionTarjetaDeposito(new Fecha(fechaRecaudacion).getDate(), idTarjeta);
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("DETALLES DE LA RECAUDACI&Oacute;N POR " + Parametro.getTipoPagoRecibo(idTarjeta.toString()).getDescripcion() + " ENCONTRADOS. REVISE LA LISTA DE OPERACIONES");
                rpta.setData(JSONSerializer.toJSON(listaRecaudacion).toString());
            } catch (ExceptionComercial ec) {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje(ec.getMessage());
            } catch (Exception ex) {
                rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
                rpta.setMensaje(ex.getMessage());
            }
        } else if (fechaRecaudacion == null) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("NO SE HA RECONOCIDO LA FECHA DE RECAUDACI&Oacute;N");
        } else if (idTarjeta == null) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("NO SE HA RECONOCIDO LA TARJETA ELECTR&Oacute;NICA");
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "obtenerDetallesRemitoPorTicket.htm")
    public @ResponseBody
    String obtenerDetallesRemitoPorTicket(
            @RequestParam(required = false, defaultValue = "") Long idCorrTicket) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            List<TO_RecaudacionRemitoDetalle> lista = delegateRecaudacion.obtenerDetallesRemitoXTicket(idCorrTicket);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(lista).toString());
            rpta.setMensaje("DETALLES DEL REMITO DEL TICKET NUM. " + idCorrTicket + " ENCONTRADOS. PROCEDA A REVISAR LA INFORMACI&Oacute;N");
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "generarComprobantesVouchers.htm")
    public @ResponseBody
    String generarComprobantesVouchers(
            @RequestParam(required = false) Long idCorrTicket,
            @RequestParam(required = false) Long idCorrCheque,
            @RequestParam(required = false) Boolean duplicado,
            HttpServletRequest req, HttpServletResponse res) {
        try {
            if (idCorrTicket != null) {
                Map parametros = new HashMap();
                parametros.put("id_corr_ticket", idCorrTicket);
                parametros.put("id_corr_cheque", idCorrCheque);
                parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
                parametros.put("duplicado", duplicado);
                visualizarReporteWeb("pdf", parametros, "Rep_Rec_ComprobantesVouchersPorTicket", req, res, "COMPROBANTES DE VOUCHERS DE DEPOSITO NUM. : " + idCorrTicket);
            }
        } catch (Exception ex) {
            verlog.error("Error generarPlanillasRemitoSupervisor", ex);
        }
        return "#";
    }

    @RequestMapping(value = "obtenerCarsPorOficina.htm")
    public @ResponseBody
    String obtenerCarsPorOficina(@RequestParam(required = false, defaultValue = "") Long idCorrOficina) {
        List<TO_ObjetoTipo> listaCars = null;
        try {
            List<TbCars> lCars = delegateRecaudacion.buscarCarsPorOficina(idCorrOficina);
            listaCars = Utiles_Convert_Entidad_TO.convierteListTbCarsATO(lCars);
        } catch (Exception ex) {
            verlog.warn(ex.toString());
        }
        return JSONSerializer.toJSON(listaCars).toString();
    }

    @RequestMapping(value = "administrarDetalleCars.htm")
    public @ResponseBody
    String administrarDetalleCars(
            @RequestParam(required = false, defaultValue = "") Boolean esNuevo,
            @RequestParam(required = false, defaultValue = "") String toCars) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            JSONObject jsono = JSONObject.fromObject(toCars, JSON_Util.getJsonConfigMayus());
            TO_Cars cars = (TO_Cars) JSONObject.toBean(jsono, TO_Cars.class);
            if (esNuevo) {
                delegateRecaudacion.registrarCars(cars);
                rpta.setMensaje("SE REGISTR&Oacute; CARS SATISFACTORIAMENTE.");
            } else {
                delegateRecaudacion.actualizarCars(cars);
                rpta.setMensaje("SE ACTUALIZ&Oacute; CARS SATISFACTORIAMENTE.");
            }
            rpta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarTicketsDepositosParaRecaudador.htm")
    public @ResponseBody
    String buscarTicketsDepositosParaRecaudador(
            @RequestParam(required = false, defaultValue = "") Long idCorrOficina,
            @RequestParam(required = false, defaultValue = "") Long idCorrCars,
            @RequestParam(required = false, defaultValue = "") String fechaRecaudacion) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            List<TO_TicketDeposito> listaDepositos = delegateRecaudacion.buscarDepositosParaRecaudador(idCorrOficina, idCorrCars, new Fecha(fechaRecaudacion).getDate());
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE ENCONTRARON " + listaDepositos.size() + " TICKETS DE DEP&Oacute;SITOS");
            rpta.setData(JSONSerializer.toJSON(listaDepositos).toString());
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarTicketPagoCorregir.htm")
    public @ResponseBody
    String buscarTicketPagoCorregir(
            @RequestParam(required = false, defaultValue = "") Long idCorrTicket) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            DatosTicketPago ticket = delegateRecaudacion.buscarTicketPagoCorregir(idCorrTicket);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE ENCONTR&Oacute; TICKET DE PAGO NUM. " + ticket.getIdCorrTicket() + ". PROCEDA A ACTUALIZAR LOS DATOS.");
            rpta.setData(JSONSerializer.toJSON(ticket).toString());
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "corregirTipoPagoEnTicket.htm")
    public @ResponseBody
    String corregirTipoPagoEnTicket(
            @RequestParam(required = false, defaultValue = "") String pagoRecibo) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            JSONObject jsono = JSONObject.fromObject(pagoRecibo, JSON_Util.getJsonConfigMayus());
            PagoRecibo pRecibo = (PagoRecibo) JSONObject.toBean(jsono, getJsonConfigPagoRecibo());
            delegateRecaudacion.corregirTipoPagoEnTicket(pRecibo);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE CORRIGI&Oacute; TICKET DE PAGO NUM. " + pRecibo.getIdCorrTicket() + " EXITOSAMENTE");
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "anularTicketsDeposito.htm")
    public @ResponseBody
    String anularTicketsDeposito(
            @RequestParam(required = false, defaultValue = "") String listaTickets) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            if (listaTickets != null) {
                JSONArray lTickets = JSONArray.fromObject(listaTickets);
                List<Long> listTickets = getTicketsAnular(lTickets);
                delegateRecaudacion.anularTicketsDeposito(listTickets);
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE ANUL&Oacute; TICKETS DE DEP&Oacute;SITO EXITOSAMENTE. TICKET(S) ANULADO(S) " + listTickets.size());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE RECONOCIERON LOS DATOS ENVIADOS");
            }
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    private List<Long> getTicketsAnular(JSONArray listaTickets) {
        List<Long> tickets = new ArrayList<Long>();
        for (Object jobj : listaTickets) {
            tickets.add(new Long(jobj.toString()));
        }
        return tickets;
    }

    @RequestMapping(value = "obtenerVouchersAConfirmar.htm")
    public @ResponseBody
    String obtenerVouchersAConfirmar(@RequestParam(required = false, defaultValue = "") Long ticketDeposito) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            JSONObject jsono = new JSONObject();
            MontosVoucherBancario montosVoucherBancario = delegateRecaudacion.obtenerMontosVoucherBancario(ticketDeposito);
            jsono.put("montos", montosVoucherBancario);
            List<TO_Voucher> lista = delegateRecaudacion.obtenerVouchersAConfirmar(ticketDeposito);
            jsono.put("lista", lista);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(jsono).toString());
            rpta.setMensaje("SE ENCONTR&Oacute; " + lista.size() + " VOUCHER(S) DEP&Oacute;SITO(S). PROCEDA A REVISAR.");
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "confirmarVoucherDeposito.htm")
    public @ResponseBody
    String confirmarVoucherDeposito(@RequestParam(required = false, defaultValue = "") Long idCorrVoucher) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            delegateRecaudacion.confirmarVoucherDeposito(idCorrVoucher);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE REALIZ&Oacute; CONFIRMACI&Oacute;N DE VOUCHER DE DEP&Oacute;SITO " + idCorrVoucher + " SATISFACTORIAMENTE. POR FAVOR ESPERE PARA ACTUALIZAR LISTA DE VOUCHERS");
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "corregirVoucherDeposito.htm")
    public @ResponseBody
    String corregirVoucherDeposito(@RequestParam(required = false, defaultValue = "") String toVoucher) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            JSONObject jsono = JSONObject.fromObject(toVoucher, JSON_Util.getJsonConfigMayus());
            TO_Voucher tVoucher = (TO_Voucher) JSONObject.toBean(jsono, TO_Voucher.class);
            delegateRecaudacion.corregirVoucherDeposito(tVoucher);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE REALIZ&Oacute; CORRECCI&Oacute;N DE VOUCHER DE DEP&Oacute;SITO " + tVoucher.getIdCorrVoucher() + " SATISFACTORIAMENTE. POR FAVOR ESPERE PARA ACTUALIZAR LISTA DE VOUCHERS");
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "generarArchivoBanco.htm")
    public @ResponseBody
    String generarArchivoBanco(
            HttpServletResponse res,
            @RequestParam(required = false, defaultValue = "") String listBancos
    ) {
        TO_Respuesta rpta = new TO_Respuesta();
        String rutaArcComprimido;
        try {
            if (listBancos != null) {
                JSONArray lBancos = JSONArray.fromObject(listBancos);
                List<String> listaBancos = getBancosGenerarArchivo(lBancos);
                rutaArcComprimido = delegateRecaudacion.generarArchivoBanco(listaBancos);
                rutaArcComprimido += ".tar.gz";
                verlog.info("ruta comprimido " + rutaArcComprimido);
                enviarArchivoComprimidoWeb(res, rutaArcComprimido);
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE GENER&Oacute; ARCHIVO DE COBRANZA PARA BANCOS EXITOSAMENTE");
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE RECONOCIERON LOS DATOS ENVIADOS");
            }
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.getMessage());
        }
        return "#";
    }

    private List<String> getBancosGenerarArchivo(JSONArray listBancos) {
        List<String> lista = new ArrayList<String>();
        for (Object jobj : listBancos) {
            lista.add(jobj.toString());
        }
        return lista;
    }

    @RequestMapping(value = "verificarCierreCajero.htm")
    public @ResponseBody
    String verificarCierreCajero(ModelMap modelo, HttpServletRequest request) throws Exception {
        String fechaRecaudacion = Util_Request.getString(request, "fecha");
        String dniRecaudador = Util_Request.getString(request, "dniRecaudador");
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Fecha fecha = new Fecha(fechaRecaudacion);
            Boolean cajaCerrada = delegateRecaudacion.verificarCierreCajero(dniRecaudador, fecha.getDate());
            if (cajaCerrada != null && cajaCerrada) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("CAJERO HA CERRADO CAJA");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO HA CERRADO CAJA EL DÍA " + fechaRecaudacion);
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.getMessage());
            verlog.warn("verificarCierreCajero.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION: " + ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "uploadArchivoEntidadesFinancieras.htm")
    public @ResponseBody
    String uploadArchivoAvanceLecturas0(
            @RequestParam(value = "idEntidadFinanciera", defaultValue = "") String idEntidadFinanciera,
            @RequestParam(value = "planillaEntidadFinanciera", defaultValue = "") String planillaEntidadFinanciera,
            @RequestParam(value = "partes", defaultValue = "") Integer partes,
            @RequestParam(value = "extension", defaultValue = "") String extension
    ) {
        //return archivosAvanceSubida.generaArchivoBancos(planillaEntidadFinanciera, partes, extension);
    	// JAFETH
    	return null;
    }

    @RequestMapping(value = "uploadArchivoEntidadesFinancieras1.htm")
    public @ResponseBody
    String uploadArchivoAvanceLecturas1(
            @RequestParam(value = "idEntidadFinanciera", defaultValue = "") String idEntidadFinanciera,
            @RequestParam(value = "planillaEntidadFinanciera") String planillaEntidadFinanciera,
            @RequestParam(value = "nombre") String p_nombre,
            @RequestParam(value = "parte") Integer p_parte,
            @RequestParam(value = "partes") Integer p_partes,
            @RequestParam(value = "datos") String p_datos
    ) {
        byte[] p_datos_decodificado = DatatypeConverter.parseBase64Binary(p_datos);
        
        // JAFETH
        /*
        archivosAvanceSubida.asignarParte(p_nombre, p_parte, p_datos_decodificado);
        if (archivosAvanceSubida.verificarCompleto(p_nombre)) {
            Path path = Paths.get(archivosAvanceSubida.obtenerRutaFisica(p_nombre));
            try {
                Files.write(path, archivosAvanceSubida.todos(p_nombre));
                SubirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras rpta = servicioSubirFicheros.guardaryLeerArchivoEnviadoPorEntidadFinanciera(archivosAvanceSubida.obtenerRutaFisica(p_nombre), idEntidadFinanciera, planillaEntidadFinanciera);
                if (rpta.isSubidaExitosa()) {
                    return JSONSerializer.toJSON(rpta).toString();
                } else {
                    archivosAvanceSubida.liberarMemoriaArchivo(p_nombre);
                    return JSONSerializer.toJSON(rpta).toString();
                }
            } catch (IOException ex) {
                archivosAvanceSubida.liberarMemoriaArchivo(p_nombre);
                verlog.warn("uploadArchivoEntidadesFinancieras1.htm", ex);
            }
        } else {
            return "true";
        }
        */
        
        return "";
    }

    @RequestMapping(value = "consultaBuscarRecibosFacturacionPendientesSuministro.htm")
    public @ResponseBody
    String consultaBuscarRecibosFacturacionPendientesSuministro(HttpServletRequest request) {

        TO_Respuesta respuesta = new TO_Respuesta();
        Long numSuministro = Util_Request.getLong(request, "numSuministro");
        SuministroRecibosPendientes suministroRecibosPendientes = null;
        if (numSuministro != null) {
            try {
                suministroRecibosPendientes = delegateRecaudacion.buscarDocumentos_del_SuministroPendiente(numSuministro);
                if (suministroRecibosPendientes != null) {
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setMensaje("EL SUMINISTRO " + numSuministro + " TIENE " + suministroRecibosPendientes.getListaDocumentosNegocioPendientes().size() + " DOCUMENTOS(S) PENDIENTE(S)");
                    respuesta.setData(JSONSerializer.toJSON(suministroRecibosPendientes).toString());

                }

            } catch (ExceptionRecaudacion e) {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("" + e.toString());
            } catch (Exception e) {
                respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
                e.printStackTrace();
            }
        } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("C&Oacute;DIGO DE RECIBO INCORRECTO");
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "consultarReciboFacturacion.htm")
    public @ResponseBody
    String consultarReciboFacturacion(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        String[] codigoRecibo = new String[4];
        codigoRecibo = Funciones.getCodigosRecibo(Util_Request.getString(request, "codrec"));
        if (codigoRecibo[3].length() == 15 || codigoRecibo[3].length() == 16) {
            try {
                TbReciboFacturacion tbReciboFacturacion = delegateRecaudacion.buscarReciboFacturacion(codigoRecibo[0], codigoRecibo[1], codigoRecibo[2]);
                if (tbReciboFacturacion != null) {
                    if (tbReciboFacturacion.getFlagSaneado() && delegateRecaudacion.getPredioDeudasPendientesRecibosXIdCorrRecFac(tbReciboFacturacion.getIdCorrRecfac()) == null) {
                        throw new ExceptionRecaudacion("RECIBO SE ENCUENTRA SANEADO PERO NO EXISTE EN DEUDAS PENDIENTES DEL PREDIO");
                    }
                    List<TbReciboFacturacionCargos> lista = delegateRecaudacion.buscarTbReciboFacturacionCargos(tbReciboFacturacion.getIdCorrRecfac());
                    if (lista != null) {
                        if (!lista.isEmpty()) {
                            List<TO_DetalleReciboFacturacion> detalleReciboFacturacions = new ArrayList<TO_DetalleReciboFacturacion>();
                            for (TbReciboFacturacionCargos tbReciboFacturacionCargos : lista) {
                                if (tbReciboFacturacionCargos.getTbConceptos().getIdConcepto() != Parametro.IdConcepto_IGV.getInt() && tbReciboFacturacionCargos.getTbConceptos().getIdConcepto() != Parametro.IdConcepto_REDONDEO.getInt()) {
                                    detalleReciboFacturacions.add(new TO_DetalleReciboFacturacion(
                                            tbReciboFacturacionCargos.getTbConceptos().getIdConcepto(),
                                            tbReciboFacturacionCargos.getConceptoCargo(),
                                            BigDecimal.ZERO,
                                            tbReciboFacturacionCargos.getMontoCargado()));
                                }
                            }

                            detalleReciboFacturacions.add(new TO_DetalleReciboFacturacion(-1, "SUBTOTAL", tbReciboFacturacion.getMontoPendienteNoImponible(), tbReciboFacturacion.getMontoPendiente()));

                            detalleReciboFacturacions.add(new TO_DetalleReciboFacturacion(-1, "IGV " + Double.parseDouble(tbReciboFacturacion.getIgvUtilizado()) * 100 + " %", BigDecimal.ZERO, tbReciboFacturacion.getIgvCalculado()));
                            detalleReciboFacturacions.add(new TO_DetalleReciboFacturacion(-1, "REDONDEO", BigDecimal.ZERO, tbReciboFacturacion.getRedondeo()));

                            boolean flag_saneado = tbReciboFacturacion.getFlagSaneado();
                            Long id_corr_rec_fac = tbReciboFacturacion.getIdCorrRecfac();
                            TbPredioDeudasPendientesRecibos tbpdp = delegateRecaudacion.getPredioDeudasPendientesRecibosXIdCorrRecFac(id_corr_rec_fac);
                            if (tbpdp == null) {
                                verlog.debug("flag_saneado: " + flag_saneado + "\nid_corr_rec_fac: " + id_corr_rec_fac + "\nTbPredioDeudasPendientesRecibos: " + tbpdp);
                            }
                            if (flag_saneado) {
                                verlog.debug("MontoSaneamiento:" + (tbpdp).getMontoSaneamiento());
                            }
                            BigDecimal total_pendiente = tbReciboFacturacion.getTotalPendiente();
                            verlog.debug("total_pendiente:" + total_pendiente);
                            detalleReciboFacturacions.add(new TO_DetalleReciboFacturacion(-1, "TOTAL A PAGAR " + ((tbReciboFacturacion.getFlagSaneado()) ? "(MODIFICADO)" : ""), BigDecimal.ZERO, (tbReciboFacturacion.getFlagSaneado()) ? (delegateRecaudacion.getPredioDeudasPendientesRecibosXIdCorrRecFac(tbReciboFacturacion.getIdCorrRecfac())).getMontoSaneamiento() : tbReciboFacturacion.getTotalPendiente()));

                            JSONObject jsono = new JSONObject();
                            jsono.put("codigo_recibo", codigoRecibo[3]);
                            jsono.put("nombre_cliente", tbReciboFacturacion.getIdCliente() + " - " + tbReciboFacturacion.getNombreCompletoCliente());
                            jsono.put("direccion_suministro", tbReciboFacturacion.getDireccionCompleta());
                            jsono.put("nro_suministro", tbReciboFacturacion.getTbSuministro().getNumInscripcion());
                            jsono.put("detalle_recibo", detalleReciboFacturacions);
                            jsono.put("idEstado", tbReciboFacturacion.getIdEstadoReciboT());
                            TbTipoPagoRecibo tipoPago = tbReciboFacturacion.getTbTipoPagoRecibo();
                            jsono.put("idTipoPago", (tipoPago == null) ? "0" : tbReciboFacturacion.getTbTipoPagoRecibo().getIdCorrTipoPagoRecibo());
                            respuesta.setId(TO_Respuesta.EXITO);
                            Fecha vencimiento = new Fecha(tbReciboFacturacion.getFechaVencimiento());
                            jsono.put("fechaVencimientoRecibo", vencimiento.getFecha());

                            TO_Respuesta respuestaRecibo = delegateRecaudacion.verificarPagarReciboFacturacion(tbReciboFacturacion);
                            jsono.put("aptoParaPagar", respuestaRecibo.getId());
                            jsono.put("mensaje", respuestaRecibo.getMensaje());
                            respuesta.setData(JSONSerializer.toJSON(jsono).toString());

                        } else {
                            respuesta.setId(TO_Respuesta.FRACASO);
                            respuesta.setMensaje("NO SE ENCONTR&Oacute; CARGOS DE RECIBO CON C&Oacute;DIGO " + codigoRecibo[3]);
                            verlog.debug("===LISTA VACIA===");
                        }
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("ERROR: AL OBTENER LOS CARGOS  DEL RECIBO DE FACTURACION. NO EXISTEN CARGOS");
                        verlog.debug("===LISTA NULA===");
                    }
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("NO SE ENCONTR&Oacute; RECIBO CON C&Oacute;DIGO " + codigoRecibo[3]);
                }

            } catch (ExceptionRecaudacion e) {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("EXCEPCI&Oacute;N: AL BUSCAR RECIBO CON C&Oacute;DIGO= " + codigoRecibo[3] + " , " + e.toString());
                verlog.warn("===ERROR EN consultarReciboFacturacion==> " + e.toString(), e);
                verlog.warn(e.toString(), e);
            } catch (Exception e) {
                respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
                respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
                verlog.warn("===ERROR EN consultarReciboFacturacion==> " + e.toString(), e);
                verlog.warn(e.toString(), e);
                e.printStackTrace();
            }
        } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("C&Oacute;DIGO DE RECIBO INCORRECTO");
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    private void enviarArchivoComprimidoWeb(HttpServletResponse res, String fileName) {
        try {
            File miFile = new File(fileName);
            res.setHeader("Content-Disposition", "attachment; filename=\"" + miFile.getName() + "\";");
            res.setContentType("application/x-gzip");

            FileInputStream fis = new FileInputStream(miFile);
            byte[] band = new byte[4096];
            int leidos;
            while ((leidos = fis.read(band)) != -1) {
                res.getOutputStream().write(band, 0, leidos);
            }
            res.getOutputStream().flush();
            res.getOutputStream().close();
            fis.close();
            if (miFile.exists()) {
                verlog.info("Proceso concluido de generacion de Archivo Bancos");
                miFile.delete();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @RequestMapping(value = "aplicarSaldoAFavorMasivo.htm")
    public @ResponseBody
    String aplicarSaldoAFavorMasivo(
            @RequestParam(required = false, defaultValue = "") String listSuministros
    ) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            JSONArray arrSuministros = JSONArray.fromObject(listSuministros);
            List<Long> suministros = getSuministrosAplicarSaldoAFavor(arrSuministros);
            delegateRecaudacion.aplicarSaldoAFavorMasivo(suministros);
            rpta.setId(TO_Respuesta.EXITO);
//            rpta.setData(JSONSerializer.toJSON(toReciboPagado).toString());
            rpta.setMensaje("SE REALIZ&Oacute; APLICACI&Oacute;N DE SALDO A FAVOR MASIVO EXITOSAMENTE");
        } catch (ExceptionAdministrarPagos e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.getMessage());
        } catch (ExceptionComercial e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.getMessage());
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    private List<Long> getSuministrosAplicarSaldoAFavor(JSONArray arrSuministros) {
        List<Long> suministros = new ArrayList<Long>();
        for (Object jobj : arrSuministros) {
            suministros.add(new Long(jobj.toString()));
        }
        return suministros;
    }

    @RequestMapping(value = "obtenerSuministrosSaldoAFavor.htm")
    public @ResponseBody
    String obtenerSuministrosSaldoAFavor(
            @RequestParam(value = "idProv") Integer idProvincia,
            @RequestParam(value = "idDist") Integer idDistrito,
            @RequestParam(value = "numSuministro") Long numSuministro,
            @RequestParam(value = "optionSearch") Integer optionSearch
    ) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            List<SuministroSaldoFavor> listaSuministroSaldoFavor = new ArrayList<SuministroSaldoFavor>();
            switch (optionSearch) {
                case 1:
                    listaSuministroSaldoFavor = delegateRecaudacion.obtenerSuministrosSaldoAFavor(idProvincia, idDistrito);
                    break;
                case 2:
                    SuministroSaldoFavor suministroSaldoFavor = this.delegateRecaudacion.obtenerSuministrosSaldoAFavorPorSuministro(numSuministro);
                    if (suministroSaldoFavor != null) {
                        listaSuministroSaldoFavor.add(suministroSaldoFavor);
                    }
                    break;
            }
            verlog.info("Cantidad suministros con saldo a favor " + listaSuministroSaldoFavor.size());
            if (!listaSuministroSaldoFavor.isEmpty()) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setData(JSONSerializer.toJSON(listaSuministroSaldoFavor).toString());
                rpta.setMensaje("SE ENCONTRARON " + listaSuministroSaldoFavor.size() + " SUMINISTRO(S) PARA APLICAR SALDO A FAVOR");
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO EXISTEN SUMINISTROS CON SALDO A FAVOR CON LOS PARÁMETROS INGRESADOS");
            }
        } catch (ExceptionComercial e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.getMessage());
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "verificarExistenciaReciboFacturacion.htm")
    public @ResponseBody
    String verificarExistenciaReciboFacturacion(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        Integer mes = Util_Request.getInt(request, "mes");
        Integer anio = Util_Request.getInt(request, "anio");
        Long suministro = Util_Request.getLong(request, "suministro");
        try {
            TbReciboFacturacion tbReciboFacturacion = delegateRecaudacion.buscarReciboFacturacionByMesAnioSuministro(mes, anio, suministro);
            if (tbReciboFacturacion != null) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("RECIBO ENCONTRADO");
                JSONObject jsono = new JSONObject();
                jsono.put("idCorrRecfac", tbReciboFacturacion.getIdCorrRecfac());
                jsono.put("suministro", tbReciboFacturacion.getTbSuministro().getNumInscripcion());
                jsono.put("serie", tbReciboFacturacion.getReccolSerie());
                jsono.put("codigo", tbReciboFacturacion.getReccolCodigo());
                jsono.put("verificacion", tbReciboFacturacion.getReccolVerificacion());
                Parametro mesFacturado = Parametro.getMes(tbReciboFacturacion.getMesFacturacion());
                jsono.put("periodo", mesFacturado.getDescripcion() + " " + tbReciboFacturacion.getAnioFacturacion());
                Parametro estadoPagoRF = Parametro.getEstadoPagoRF(tbReciboFacturacion.getIdEstadoReciboT());
                jsono.put("estado", estadoPagoRF.getDescripcion());
                respuesta.setData(JSONSerializer.toJSON(jsono).toString());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE ENCONTR&Oacute; RECIBO DE PERÍODO " + Parametro.getMes(mes).getDescripcion() + " " + anio + " DE SUMINISTRO " + suministro);
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
            e.printStackTrace();
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarComprobanteElectronico.htm")
    public @ResponseBody
    String buscarComprobanteElectronico(@RequestParam(required = false, defaultValue = "") String codComprobante) {
        TO_Respuesta rpta = new TO_Respuesta();
        PagoComprobanteElectronico pagoComprobante;
        int idRpta;
        String mensaje;
        try {
            pagoComprobante = delegateRecaudacion.buscarComprobanteElectronico(codComprobante);
            if (pagoComprobante != null) {
                Parametro estadoPago = Parametro.getEstadoPagoComprobanteElectronico(pagoComprobante.getIdEstadoReciboT());
                switch (estadoPago) {
                    case idEstadoReciboFE_PENDIENTE:
                        idRpta = TO_Respuesta.EXITO;
                        mensaje = "COMPROBANTE ELECTR&Oacute;NICO " + pagoComprobante.getNroComprobante() + " ENCONTRADO, PROCEDA A REALIZAR EL PAGO";
                        break;
                    case idEstadoReciboFE_EN_NOTA_CREDITO:
                        idRpta = TO_Respuesta.EXITO;
                        mensaje = "COMPROBANTE ELECTR&Oacute;NICO " + pagoComprobante.getNroComprobante() + " ENCONTRADO, PROCEDA A REALIZAR EL PAGO. PUEDE APLICAR REBAJA REALIZADA AL COMPROBANTE";
                        break;
                    case idEstadoReciboFE_EN_NOTA_DEBITO:
                        idRpta = TO_Respuesta.EXITO;
                        mensaje = "COMPROBANTE ELECTR&Oacute;NICO " + pagoComprobante.getNroComprobante() + " ENCONTRADO, PROCEDA A REALIZAR EL PAGO. COMPROBANTE TIENE UN INCREMENTO";
                        break;
                    case idEstadoReciboFE_CANCELADO:
                        idRpta = TO_Respuesta.FRACASO;
                        mensaje = "COMPROBANTE ELECTR&Oacute;NICO " + pagoComprobante.getNroComprobante() + " NO PUEDE SER CANCELADO PORQUE YA FUE CANCELADO EL D&Iacute;A " + pagoComprobante.getFechaCancelado();
                        break;
                    default:
                        idRpta = TO_Respuesta.FRACASO;
                        mensaje = "COMPROBANTE ELECTR&Oacute;NICO " + pagoComprobante.getNroComprobante() + " NO PUEDE SER CANCELADO PORQUE SE ENCUENTRA EN ESTADO " + estadoPago.getDescripcion();
                        break;
                }
            } else {
                idRpta = TO_Respuesta.FRACASO;
                mensaje = "COMPROBANTE ELECTR&Oacute;NICO " + codComprobante + " NO ENCONTRADO, REVISE EL C&Oacute;DIGO INGRESADO";
            }
            rpta.setId(idRpta);
            rpta.setData(JSONSerializer.toJSON(pagoComprobante).toString());
            rpta.setMensaje(mensaje);
        } catch (ExceptionAdministrarPagos e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.getMessage());
        } catch (ExceptionComercial e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.getMessage());
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "pagarComprobanteElectronico.htm")
    public @ResponseBody
    String pagarComprobanteElectronico(
            @RequestParam(required = false, defaultValue = "") String comprobantes,
            @RequestParam(required = false, defaultValue = "") String datosPago) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            JSONObject jsono = JSONObject.fromObject(datosPago, JSON_Util.getJsonConfigMayus());
            PagoRecibo pagoRecibo = (PagoRecibo) JSONObject.toBean(jsono, getJsonConfigPagoRecibo());
            JSONArray jsona = JSONArray.fromObject(comprobantes);
            List<TO_ComprobanteElectronico> listComprobantes = getComprobantesAPagar(jsona);
            TO_ReciboPagado toReciboPagado = delegateRecaudacion.pagarComprobanteElectronico(pagoRecibo, listComprobantes);
            if (toReciboPagado != null) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setData(JSONSerializer.toJSON(toReciboPagado).toString());
                rpta.setMensaje("SE PAG&Oacute; " + listComprobantes.size() + " COMPROBANTE(S) DE FACTURACI&Oacute;N ELECTR&Oacute;NICA. TICKET Nro " + toReciboPagado.getIdCorrTicket());
            }
        } catch (ExceptionRecaudacion e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.getMessage());
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.getMessage());
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    private List<TO_ComprobanteElectronico> getComprobantesAPagar(JSONArray arrComprobantes) {
        List<TO_ComprobanteElectronico> comprobantes = new ArrayList<TO_ComprobanteElectronico>();
        TO_ComprobanteElectronico compelect;
        for (Object jobj : arrComprobantes) {
            compelect = (TO_ComprobanteElectronico) JSONObject.toBean(JSONObject.fromObject(jobj.toString(), JSON_Util.getJsonConfigMayus()), TO_ComprobanteElectronico.class);
            comprobantes.add(compelect);
        }
        return comprobantes;
    }

    @RequestMapping(value = "buscarSuministroAutorizarPagoEspecialRecibos.htm")
    public @ResponseBody
    String buscarSuministroAutorizarPagoEspecialRecibos(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numInscripcion = Util_Request.getLong(req, "numInscripcion");
            mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera datos = delegateMac.buscarConsultaCuentaCorrienteDatosPojo(numInscripcion);
            if (datos == null) {
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }
            JSONObject obj = new JSONObject();
            obj.put("cod_catastral", datos.getCod_catastral());
            obj.put("contrato", datos.getContrato());
            obj.put("direccion", datos.getDireccion());
            obj.put("servicio_activo", datos.getId_servicio_activo());
            obj.put("nombre", datos.getNombre());
            obj.put("nro_cliente", datos.getNro_cliente());
            obj.put("num_inscrip", datos.getNum_inscrip());
            obj.put("id_tipo_documento", datos.getId_tipo_documento());
            obj.put("tipo_documento", datos.getTipo_documento());
            obj.put("tipo_servicio", datos.getTipo_servicio());
            obj.put("tipo_suministro", datos.getTipo_suministro());
            obj.put("habilitado", datos.getHabilitado());
            obj.put("volumenPromedio", datos.getVolumenPromedio());
            obj.put("situConeAgua", datos.getSituacionConeAgua() != null ? datos.getSituacionConeAgua() : "NO PRESENTA");
            obj.put("situConeDesague", datos.getSituacionConeDesague() != null ? datos.getSituacionConeDesague() : "NO PRESENTA");
            obj.put("estadoFacturacion", datos.getEstadoFacturacion());
            obj.put("estadoTomaLectura", datos.getEstadoTomaLectura());
            obj.put("saldoFavor", datos.getSaldoFavor() != null ? datos.getSaldoFavor() : "SIN SALDO A FAVOR");
            obj.put("estadoPredio", datos.getEstadoPredio());
            obj.put("numMedidor", datos.getNum_medidor());
            obj.put("categorias", datos.getCategorias());
            obj.put("ciclo", datos.getCiclo());
            obj.put("numInscripcionPadre", datos.getNumInscripcionPadre());
            obj.put("establecimientoSuministro", datos.getEstablecimientoSuministro());
            obj.put("grupoSuministro", datos.getGrupoSuministro());
            obj.put("enConsumoAtribuible", datos.getEnConsumoAtribuible());

            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SUMINISTRO ENCONTRADO");
            rpta.setData(JSONSerializer.toJSON(obj).toString());
        } catch (ExceptionComercial ex) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ex.getMessage());
            verlog.warn("buscarSuministroAutorizarPagoEspecialRecibosSuministro.htm", ex);
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.toString());
            verlog.warn("buscarSuministroAutorizarPagoEspecialRecibosSuministro.htm", ex);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "autorizarPagoEspecialRecibos.htm")
    public @ResponseBody
    String autorizarEdicionNegociacion(@RequestParam(required = true, defaultValue = "") Long numInscripcion, @RequestParam(required = true, defaultValue = "") String observacion) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            TbSuministroAutorizacionPagoEspecial tbSuministroAutorizacionPagoEspecial = new TbSuministroAutorizacionPagoEspecial();
            tbSuministroAutorizacionPagoEspecial.setTbSuministro(new TbSuministro(numInscripcion));
            tbSuministroAutorizacionPagoEspecial.setFechaAutorizacion(Calendar.getInstance().getTime());
            tbSuministroAutorizacionPagoEspecial.setIdUsuarioAutorizacion(servicioUsuario.getDniUsuario());
            tbSuministroAutorizacionPagoEspecial.setNombreUsuarioAutorizacion(servicioUsuario.getUsuarioLogueado());
            tbSuministroAutorizacionPagoEspecial.setFlagAutorizacionUsada(Boolean.FALSE);
            tbSuministroAutorizacionPagoEspecial.setObservacion(observacion);
            delegateRecaudacion.autorizarPagoEspecialRecibos(tbSuministroAutorizacionPagoEspecial);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE AUTORIZÁ PAGO ESPECIAL A SUMINISTRO Nro " + numInscripcion);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("autorizarEdicionNegociacion.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "verificarAccesoUsuarioHost.htm")
    public @ResponseBody
    String verificarAccesoUsuarioHost(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            delegateRecaudacion.verificarAccesoUsuarioHost();
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("HOST PERMITIO PARA USO DE LA OPCIÓN.");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.info("verificarAccesoUsuarioHost.htm " + ec.getMessage());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "buscarTicketPago.htm")
    public @ResponseBody
    String buscarTicketPago(HttpServletRequest reques) {
        TO_Respuesta rpta = new TO_Respuesta();
        TO_Ticket toTicket;
        DatosTicketPago ticket;
        try {
            Integer idTipoBusqueda = Util_Request.getInt(reques, "idTipoBusqueda");
            Long idCorrTicket = Util_Request.getLong(reques, "idCorrTicket");
            String numDocumento = Util_Request.getString(reques, "numDocumento");
            ticket = delegateRecaudacion.buscarTicketPago(idTipoBusqueda, idCorrTicket, numDocumento);

            toTicket = servicioReportes.buscarRecaudacionDiariaTicket(ticket.getIdCorrTicket());
            ticket.setListRecibosPagados(toTicket.getListRecibosPagados());
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE ENCONTR&Oacute; TICKET DE PAGO NUM. " + ticket.getIdCorrTicket() + ".");
            rpta.setData(JSONSerializer.toJSON(ticket).toString());
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    public String obtenerTO_InfoSuministroParaPagoElectronico(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            long numSuministro = Util_Request.getLong(request, "numSuministro");
            String idTipoRecaudadorElectronico = Util_Request.getString(request, "idTipoRecaudadorElectronico");
            String idRecaudadorElectronico = null;
            Parametro miParametroTipoRecaudadorElectronico = Parametro.getTipoRecaudadorElectronico(idTipoRecaudadorElectronico);
            if (miParametroTipoRecaudadorElectronico == null) {
                throw new ExceptionComercial("TIPO DE RECAUDADOR ELECTRÓNICO NO ENCONTRADO");
            }
            idRecaudadorElectronico = this.delegateRecaudacion.buscarIdRecaudadorElectronico(idTipoRecaudadorElectronico);
            boolean cajeroElectronicoCerrado = delegateRecaudacion.isCajeroCerrado(idRecaudadorElectronico);
            if (cajeroElectronicoCerrado) {
                throw new ExceptionComercial("CAJA ELECTRÓNICA CERRADA.");
            }
            TO_InfoSuministroParaPagoElectronico tO_InfoSuministroParaPago = delegateRecaudacion.obtenerTO_InfoSuministroParaPagoElectronico(numSuministro);
            respuesta.setData(JSONSerializer.toJSON(tO_InfoSuministroParaPago).toString());
            respuesta.setMensaje("SUMINISTRO ENCONTRADO");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            //verlog.warn("obtenerTO_InfoSuministroParaPago.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    public String obtenerTO_InfoSuministroParaPagoElectronicoVigente(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String tokenParaPago = Util_Request.getString(request, "tokenParaPago");
            TO_InfoSuministroParaPagoElectronico tO_InfoSuministroParaPago = delegateRecaudacion.obtenerTO_InfoSuministroParaPagoElectronicoVigente(tokenParaPago);
            respuesta.setData(JSONSerializer.toJSON(tO_InfoSuministroParaPago).toString());
            respuesta.setMensaje("SUMINISTRO ENCONTRADO");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("obtenerTO_InfoSuministroParaPago.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    public String actualizarFechaFinalizacionSesion(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String tokenParaPago = Util_Request.getString(request, "tokenParaPago");
            Long fechaFinalizacionSesionLong = Util_Request.getLong(request, "fechaFinalizacionSesionLong");
            Date fechaFinalizacionSesion = new Date(fechaFinalizacionSesionLong);
            delegateRecaudacion.actualizarFechaFinalizacionSesion(tokenParaPago, fechaFinalizacionSesion);
            respuesta.setMensaje("SE ACTUALIZÓ CORRECTAMENTE LA FECHA DE FINALIZACIÓN DE SESIÓN DE PAGO");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("actualizarFechaFinalizacionSesion.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    public String registroPagoElectronico(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String tokenParaPago = Util_Request.getString(request, "tokenParaPago");
            String idTipoRecaudadorElectronico = Util_Request.getString(request, "idTipoRecaudadorElectronico");
            String tipoPagoElectronicoRecibo = Util_Request.getString(request, "tipoPagoElectronicoRecibo");
            String idRecaudadorElectronico = null;
            Parametro miParametroTipoRecaudadorElectronico = Parametro.getTipoRecaudadorElectronico(idTipoRecaudadorElectronico);
            if (miParametroTipoRecaudadorElectronico == null) {
                throw new ExceptionComercial("TIPO DE RECAUDADOR ELECTRÓNICO NO ENCONTRADO");
            }
            idRecaudadorElectronico = this.delegateRecaudacion.buscarIdRecaudadorElectronico(idTipoRecaudadorElectronico);
            boolean cajeroElectronicoCerrado = delegateRecaudacion.isCajeroCerrado(idRecaudadorElectronico);
            if (cajeroElectronicoCerrado) {
                throw new ExceptionComercial("CAJA ELECTRÓNICA CERRADA.");
            }
            delegateRecaudacion.registroPagoElectronico(tokenParaPago, idRecaudadorElectronico, tipoPagoElectronicoRecibo);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE REGISTRÓ PAGO ELECTRÓNICO SATISFACTORIAMENTE");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("registroPagoElectronico.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    public String obtenerTO_InfoSuministroParaPagoElectronicoDNIRecaudador(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            long numSuministro = Util_Request.getLong(request, "numSuministro");
            String dniRecaudadorElectronico = Util_Request.getString(request, "dniRecaudadorElectronico");
            Recaudador recaudador = delegateRecaudacion.buscarRecaudador(dniRecaudadorElectronico);
            if (recaudador == null) {
                respuesta.setParametroError(ParametroErrores.idError_RECAUDADOR_NO_ENCONTRADO);
                throw new ExceptionComercial("RECAUDADOR NO ENCONTRADO.");
            }
            boolean cajeroElectronicoCerrado = delegateRecaudacion.isCajeroCerrado(recaudador.getDni());
            if (cajeroElectronicoCerrado) {
                respuesta.setParametroError(ParametroErrores.idError_CAJA_RECAUDACION_CERRADA);
                throw new ExceptionComercial("CAJA ELECTRÓNICA CERRADA.");
            }
            TO_InfoSuministroParaPagoElectronico tO_InfoSuministroParaPago;
            if (dniRecaudadorElectronico.equals(Parametro.codRecaudadorVISANET.getVal())) {
                tO_InfoSuministroParaPago = delegateRecaudacion.obtenerTO_InfoSuministroParaPagoElectronico(numSuministro);
            } else {
                tO_InfoSuministroParaPago = delegateRecaudacion.obtenerTO_InfoSuministroParaPagoElectronicoSinSession(numSuministro);
            }
            respuesta.setData(JSONSerializer.toJSON(tO_InfoSuministroParaPago).toString());
            respuesta.setMensaje("SUMINISTRO ENCONTRADO");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setParametroError(ParametroErrores.idError_SUMINISTRO_NO_ENCONTRADO);
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("obtenerTO_InfoSuministroParaPago.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setParametroError(ParametroErrores.idError_EXCEPTION_ENCONTRADA);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    public String registroPagoCajeroElectronicoSinSession(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long numSuministro = Util_Request.getLong(request, "numSuministro");
            String dniRecaudadorElectronico = Util_Request.getString(request, "dniRecaudadorElectronico");
            BigDecimal montoDeuda = Util_Request.getBigDecimal(request, "montoDeuda");
            String tipoPagoElectronicoRecibo = Util_Request.getString(request, "tipoPagoElectronicoRecibo");
            String idTransaccion = Util_Request.getString(request, "idTransaccion");

            Recaudador recaudador = delegateRecaudacion.buscarRecaudador(dniRecaudadorElectronico);
            if (recaudador == null) {
                respuesta.setParametroError(ParametroErrores.idError_RECAUDADOR_NO_ENCONTRADO);
                throw new ExceptionComercial("RECAUDADOR NO ENCONTRADO.");
            }
            boolean cajeroElectronicoCerrado = delegateRecaudacion.isCajeroCerrado(recaudador.getDni());
            if (cajeroElectronicoCerrado) {
                respuesta.setParametroError(ParametroErrores.idError_CAJA_RECAUDACION_CERRADA);
                throw new ExceptionComercial("CAJA ELECTRÓNICA CERRADA.");
            }
            if (idTransaccion != null && !idTransaccion.isEmpty()) {
                delegateRecaudacion.registrarTbTransaccionPagoExterna(idTransaccion, dniRecaudadorElectronico, numSuministro, montoDeuda);
            }
            Long idCorrTicket = delegateRecaudacion.registroPagoCajeroElectronicoSinSession(numSuministro, montoDeuda, dniRecaudadorElectronico, tipoPagoElectronicoRecibo, idTransaccion);
            if (idCorrTicket == null) {
                respuesta.setParametroError(ParametroErrores.idError_TICKET_PAGO_NO_GENERADO);
                throw new ExceptionComercial("TICKET DE PAGO NO GENERADO");
            }
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(idCorrTicket.toString());
            respuesta.setMensaje("SE REGISTRÓ PAGO ELECTRÓNICO SATISFACTORIAMENTE");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("registroPagoElectronico.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setParametroError(ParametroErrores.idError_EXCEPTION_ENCONTRADA);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "anularPagoTicketRecaudacion.htm")
    public @ResponseBody
    String anularPagoTicketRecaudacion(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        JSONObject obj = new JSONObject();
        try {
            long nroTicket = Util_Request.getLong(request, "nroTicket");
            String idUsuarioAnulacion = Util_Request.getString(request, "idUsuarioAnulacion");
            String motivoAnulacion = Util_Request.getString(request, "motivoAnulacion");
            String nombreUsuarioAnulacion = "";
            if (idUsuarioAnulacion == null || idUsuarioAnulacion.isEmpty()) {
                idUsuarioAnulacion = servicioUsuario.getDniUsuario();
                nombreUsuarioAnulacion = servicioUsuario.getUsuarioLogueado();
            } else {
                TbUsuario tbUsuario = this.servicioUsuario.getUsuario(idUsuarioAnulacion);
                if (tbUsuario == null) {
                    throw new ExceptionComercial("USUARIO Nro " + idUsuarioAnulacion + " NO ENCONTRADO");
                }
                idUsuarioAnulacion = tbUsuario.getIdUsuario();
                nombreUsuarioAnulacion = tbUsuario.getNombreCalculado();
            }
            TbRecaudacionDiariaAnulacionAutorizada tbRecaudacionDiariaAnulacionAutorizada = this.delegateRecaudacion.buscarTbRecaudacionDiariaAnulacionAutorizadaByTicket(nroTicket);
            if (tbRecaudacionDiariaAnulacionAutorizada != null) {
                tbRecaudacionDiariaAnulacionAutorizada.setFechaAnulacion(Calendar.getInstance().getTime());
                tbRecaudacionDiariaAnulacionAutorizada.setIdUsuarioAnulacion(idUsuarioAnulacion);
                tbRecaudacionDiariaAnulacionAutorizada.setNombreUsuarioAnulacion(nombreUsuarioAnulacion);
                tbRecaudacionDiariaAnulacionAutorizada.setMotivoAnulacion(motivoAnulacion);
                tbRecaudacionDiariaAnulacionAutorizada.setFlagAutorizacionUsada(Boolean.TRUE);
            }
            List<TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion> listaComprobantesAnulados = this.delegateRecaudacion.anularPagoTicketRecaudacion(nroTicket, idUsuarioAnulacion, motivoAnulacion, tbRecaudacionDiariaAnulacionAutorizada);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE ANULÓ PAGO SATISFACTORIAMENTE");
            respuesta.setData(JSONSerializer.toJSON(listaComprobantesAnulados).toString());
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("anularPagoTicketRecaudacion.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "autorizarAnulacionPagoTicketRecaudacion.htm")
    public @ResponseBody
    String autorizarAnulacionPagoTicketRecaudacion(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long idCorrTicket = Util_Request.getLong(request, "idCorrTicket");
            String observacion = Util_Request.getString(request, "observacion");
            String dniUsuarioGeneraAutorizacion = Util_Request.getString(request, "dniUsuarioGeneraAutorizacion");
            String nombreUsuarioAutorizacion = "";
            if (dniUsuarioGeneraAutorizacion == null || dniUsuarioGeneraAutorizacion.isEmpty()) {
                dniUsuarioGeneraAutorizacion = servicioUsuario.getDniUsuario();
                nombreUsuarioAutorizacion = servicioUsuario.getUsuarioLogueado();
            } else {
                TbUsuario tbUsuario = this.servicioUsuario.getUsuario(dniUsuarioGeneraAutorizacion);
                if (tbUsuario == null) {
                    throw new ExceptionComercial("USUARIO Nro " + dniUsuarioGeneraAutorizacion + " NO ENCONTRADO");
                }
                dniUsuarioGeneraAutorizacion = tbUsuario.getIdUsuario();
                nombreUsuarioAutorizacion = tbUsuario.getNombreCalculado();
            }
            TbRecaudacionDiariaAnulacionAutorizada tbRecaudacionDiariaAnulacionAutorizada = new TbRecaudacionDiariaAnulacionAutorizada();
            tbRecaudacionDiariaAnulacionAutorizada.setIdCorrTicket(idCorrTicket);
            tbRecaudacionDiariaAnulacionAutorizada.setFechaAutorizacion(Calendar.getInstance().getTime());
            tbRecaudacionDiariaAnulacionAutorizada.setIdUsuarioAutorizacion(dniUsuarioGeneraAutorizacion);
            tbRecaudacionDiariaAnulacionAutorizada.setNombreUsuarioAutorizacion(nombreUsuarioAutorizacion);
            tbRecaudacionDiariaAnulacionAutorizada.setObservacionAutorizacion(observacion);
            this.delegateRecaudacion.autorizarAnulacionPagoTicketRecaudacion(tbRecaudacionDiariaAnulacionAutorizada);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE AUTORIZÁ LA ANULACIÓN DE TICKET DE PAGO Nro " + idCorrTicket);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("autorizarAnulacionPagoTicketRecaudacion.htm --------- " + ec.getMessage(), ec);
        } catch (InvocationTargetException ex) {
            verlog.warn(ex.toString(), ex);
            ex.getCause().printStackTrace();
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarTicketPagoParaAutorizarAnulacion.htm")
    public @ResponseBody
    String buscarTicketPagoParaAutorizarAnulacion(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        TO_Ticket toTicket;
        
        try {
            Long idCorrTicket = Util_Request.getLong(request, "idCorrTicket");
            DatosTicketPago ticket = delegateRecaudacion.buscarTicketPagoParaAnulacion(idCorrTicket);
            toTicket = servicioReportes.buscarRecaudacionDiariaTicket(idCorrTicket);
            ticket.setListRecibosPagados(toTicket.getListRecibosPagados());

            TbRecaudacionDiariaAnulacionAutorizada tbRecaudacionDiariaAnulacionAutorizada = this.delegateRecaudacion.buscarTbRecaudacionDiariaAnulacionAutorizadaByTicket(idCorrTicket);

            if (tbRecaudacionDiariaAnulacionAutorizada != null && new Fecha(tbRecaudacionDiariaAnulacionAutorizada.getFechaAutorizacion(), Fecha.DATE_FORMAT_DEFAULT).getFecha().equals(new Fecha(Calendar.getInstance().getTime(), Fecha.DATE_FORMAT_DEFAULT).getFecha()) && !tbRecaudacionDiariaAnulacionAutorizada.getFlagAutorizacionUsada()) {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("EL TICKET DE PAGO Nro" + idCorrTicket + ", YA TIENE AUTORIZACIÓN DE ANULACIÓN");
                respuesta.setData("");
            } else {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE ENCONTR&Oacute; TICKET DE PAGO NUM. " + ticket.getIdCorrTicket() + ".");
                respuesta.setData(JSONSerializer.toJSON(ticket).toString());
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarTicketPagoParaAutorizarAnulacion.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarTicketPagoParaAnulacion.htm")
    public @ResponseBody
    String buscarTicketPagoParaAnulacion(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        TO_Ticket toTicket;
        try {
            Long idCorrTicket = Util_Request.getLong(request, "idCorrTicket");
            TbRecaudacionDiariaAnulacionAutorizada tbRecaudacionDiariaAnulacionAutorizada = this.delegateRecaudacion.buscarTbRecaudacionDiariaAnulacionAutorizadaByTicket(idCorrTicket);
            if (tbRecaudacionDiariaAnulacionAutorizada == null) {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE ENCONTRÓ AUTORIZACIÓN DE ANULACIÓN PENDIENTE PARA TICKET DE PAGO " + idCorrTicket);
                respuesta.setData("");
            } else if (tbRecaudacionDiariaAnulacionAutorizada.getFlagAutorizacionUsada() == true) {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("TICKET DE PAGO Nro " + tbRecaudacionDiariaAnulacionAutorizada.getIdCorrTicket() + " HA SIDO ANULADO POR USUARIO " + tbRecaudacionDiariaAnulacionAutorizada.getIdUsuarioAnulacion() + " - " + tbRecaudacionDiariaAnulacionAutorizada.getNombreUsuarioAnulacion());
                respuesta.setData("");
            } else {
                DatosTicketPago ticket = delegateRecaudacion.buscarTicketPagoParaAnulacion(idCorrTicket);
                toTicket = servicioReportes.buscarRecaudacionDiariaTicket(idCorrTicket);
                ticket.setListRecibosPagados(toTicket.getListRecibosPagados());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE ENCONTR&Oacute; TICKET DE PAGO NUM. " + ticket.getIdCorrTicket() + ".");
                respuesta.setData(JSONSerializer.toJSON(ticket).toString());
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarTicketPagoParaAnulacion.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "registrarVouchersDepositoCorregir.htm")
    public @ResponseBody
    String registrarVouchersDepositoCorregir(
            @RequestParam(required = false, defaultValue = "") Long idCorrTicket,
            @RequestParam(required = false, defaultValue = "") String codigoCheque,
            @RequestParam(required = false, defaultValue = "") String lVouchers
    ) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            if (lVouchers != null) {
                JSONArray listVouchers = JSONArray.fromObject(lVouchers);
                List<TO_Voucher> lTOVouchers = getVouchersDeposito(listVouchers);
                delegateRecaudacion.registrarVouchersDepositoCorregir(idCorrTicket, codigoCheque, lTOVouchers);
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE REGISTRÓ VOUCHER DE DEP&Oacute;SITOS EXITOSAMENTE PARA EL TICKET " + idCorrTicket);
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE HA RECONOCIDO LOS DATOS DE VOUCHER A REGISTRAR");
            }
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    public String actualizarFechaFinalizacionSesionNeoVISA(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String tokenParaPago = Util_Request.getString(request, "tokenParaPago");
            String tokenSeguridadVISA = Util_Request.getString(request, "tokenSeguridadVISA");
            String tokenSessionVISA = Util_Request.getString(request, "tokenSessionVISA");
            Long fechaFinalizacionSesionLong = Util_Request.getLong(request, "fechaFinalizacionSesionLong");
            Date fechaFinalizacionSesion = new Date(fechaFinalizacionSesionLong);
            delegateRecaudacion.actualizarFechaFinalizacionSesionNeoVISA(tokenParaPago, tokenSeguridadVISA, tokenSessionVISA, fechaFinalizacionSesion);
            respuesta.setMensaje("SE ACTUALIZÓ CORRECTAMENTE LA FECHA DE FINALIZACIÓN DE SESIÓN DE PAGO");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("actualizarFechaFinalizacionSesion.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "pagarSuministrosPagoProgramado.htm")
    public @ResponseBody
    String pagarSuministrosPagoProgramado(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        Boolean resp;
        try {
            resp = delegateRecaudacion.pagarSuministrosPagoProgramado();
            respuesta.setId(resp ? TO_Respuesta.EXITO : TO_Respuesta.FRACASO);
            respuesta.setData("");
            respuesta.setMensaje(resp ? "SE PAGARON LOS RECIBOS CORRECTAMENTE" : "HUBO ERROR AL PAGAR RECIBOS");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.getMessage());
            verlog.warn("creacionCargos.htm --------- " + ec.getMessage(), ec);
        } catch (RuntimeException e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn(e.toString(), e);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION: " + ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    public String anularPagoTicketRecaudacionByIdTransaccion(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        JSONObject obj = new JSONObject();
        String idTransaccion = Util_Request.getString(request, "idTransaccion");
        String idUsuarioAnulacion = Util_Request.getString(request, "idUsuarioAnulacion");
        String motivoAnulacion = Util_Request.getString(request, "motivoAnulacion");
        try {
            String nombreUsuarioAnulacion = "";
            if (idUsuarioAnulacion == null || idUsuarioAnulacion.isEmpty()) {
                idUsuarioAnulacion = servicioUsuario.getDniUsuario();
                nombreUsuarioAnulacion = servicioUsuario.getUsuarioLogueado();
            } else {
                TbUsuario tbUsuario = this.servicioUsuario.getUsuario(idUsuarioAnulacion);
                if (tbUsuario == null) {
                    respuesta.setParametroError(ParametroErrores.idError_USUARIO_SISTEMA_NO_ENCONTRADO);
                    throw new ExceptionComercial("USUARIO Nro " + idUsuarioAnulacion + " NO ENCONTRADO");
                }
                idUsuarioAnulacion = tbUsuario.getIdUsuario();
                nombreUsuarioAnulacion = tbUsuario.getNombreCalculado();
            }
            TbTransaccionPagoExterna tbTransaccionPagoExterna = this.delegateRecaudacion.buscarTbTransaccionPagoExterna(idTransaccion, idUsuarioAnulacion);
            if (tbTransaccionPagoExterna != null) {
                Long nroTicket = tbTransaccionPagoExterna.getIdCorrTicket();
                TbRecaudacionDiariaAnulacionAutorizada tbRecaudacionDiariaAnulacionAutorizada = this.delegateRecaudacion.buscarTbRecaudacionDiariaAnulacionAutorizadaByTicket(nroTicket);
                if (tbRecaudacionDiariaAnulacionAutorizada != null) {
                    tbRecaudacionDiariaAnulacionAutorizada.setFechaAnulacion(Calendar.getInstance().getTime());
                    tbRecaudacionDiariaAnulacionAutorizada.setIdUsuarioAnulacion(idUsuarioAnulacion);
                    tbRecaudacionDiariaAnulacionAutorizada.setNombreUsuarioAnulacion(nombreUsuarioAnulacion);
                    tbRecaudacionDiariaAnulacionAutorizada.setMotivoAnulacion(motivoAnulacion);
                    tbRecaudacionDiariaAnulacionAutorizada.setFlagAutorizacionUsada(Boolean.TRUE);
                }
                List<TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion> listaComprobantesAnulados = this.delegateRecaudacion.anularPagoTicketRecaudacionNoTRACE(nroTicket, idUsuarioAnulacion, motivoAnulacion, tbRecaudacionDiariaAnulacionAutorizada, tbTransaccionPagoExterna);
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE ANULÓ PAGO SATISFACTORIAMENTE");
                respuesta.setData(JSONSerializer.toJSON(listaComprobantesAnulados).toString());
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("anularPagoTicketRecaudacion.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setParametroError(ParametroErrores.idError_EXCEPTION_ENCONTRADA);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
            try {
                this.delegateRecaudacion.registrarTbTransaccionPagoExternaReversoNoTerminado(idTransaccion, idUsuarioAnulacion, motivoAnulacion);
            } catch (Exception exceptionRegistrarReversoTransaccion) {
                respuesta.setParametroError(ParametroErrores.idError_REVERSO_NO_TERMINADO_DE_TRANSACCION_PAGO_EXTERNA);
                respuesta.setMensaje(exceptionRegistrarReversoTransaccion.toString());
                verlog.warn(ex.toString(), exceptionRegistrarReversoTransaccion);
            }
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    public String obtenerTO_InfoDeudaTotalSuministro(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            long numSuministro = Util_Request.getLong(request, "numSuministro");
            TO_InfoDeudaTotalSuministro tO_InfoDeudaTotalSuministro = delegateRecaudacion.obtenerTO_InfoDeudaTotalSuministro(numSuministro);
            respuesta.setData(JSONSerializer.toJSON(tO_InfoDeudaTotalSuministro).toString());
            respuesta.setMensaje("SUMINISTRO ENCONTRADO");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("obtenerTO_InfoDeudaTotalSuministro.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    public String obtenerInformacionSuministroParaPagoElectronico_Especial(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        
        try {
            long numSuministro = Util_Request.getLong(request, "numSuministro");
            String idTipoRecaudadorElectronico = Util_Request.getString(request, "idTipoRecaudadorElectronico");
            String idRecaudadorElectronico = null;
            Parametro miParametroTipoRecaudadorElectronico = Parametro.getTipoRecaudadorElectronico(idTipoRecaudadorElectronico);
            if (miParametroTipoRecaudadorElectronico == null) {
                throw new ExceptionComercial("TIPO DE RECAUDADOR ELECTRÓNICO NO ENCONTRADO");
            }
            idRecaudadorElectronico = this.delegateRecaudacion.buscarIdRecaudadorElectronico(idTipoRecaudadorElectronico);
            boolean cajeroElectronicoCerrado = delegateRecaudacion.isCajeroCerrado(idRecaudadorElectronico);
            if (cajeroElectronicoCerrado) {
                throw new ExceptionComercial("CAJA ELECTRÓNICA CERRADA.");
            }
            TO_InfoSuministroParaPagoElectronico tO_InfoSuministroParaPago = delegateRecaudacion.obtenerInformacionSuministroParaPagoElectronico_Especial(numSuministro);
            respuesta.setData(JSONSerializer.toJSON(tO_InfoSuministroParaPago).toString());
            respuesta.setMensaje("SUMINISTRO ENCONTRADO");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("obtenerTO_InfoSuministroParaPago.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
        }
        
        return JSONSerializer.toJSON(respuesta).toString();
    }

    public String actualizarFechaFinalizacionSesion_PagoEspecial(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        
        try {
            String tokenParaPago = Util_Request.getString(request, "tokenParaPago");
            Long fechaFinalizacionSesionLong = Util_Request.getLong(request, "fechaFinalizacionSesionLong");
            String recibos = Util_Request.getString(request, "recibos");
            BigDecimal montoTotalAPagar = Util_Request.getBigDecimal(request, "montoTotalAPagar");
            BigDecimal sumatoriaMontoTotalRecibos = BigDecimal.ZERO;
            JSONArray jsona = JSONArray.fromObject(recibos);
            Date fechaFinalizacionSesion = new Date(fechaFinalizacionSesionLong);
            Date fechaActual = Calendar.getInstance().getTime();
            List<TbSesionPagoVisaDetalleRecibos> listaSesionPagoVisaDetalleRecibos = new ArrayList<TbSesionPagoVisaDetalleRecibos>(1);
            
            for (int i = 0; i < jsona.size(); i++) {
                JSONObject documento = jsona.getJSONObject(i);
                Long idCorrRecibo = documento.getLong("idCorrRecibo");
                String tipoDocumento = documento.getString("tipoDocumento");
                Parametro param = Parametro.getTipoDocumentoSustento(tipoDocumento);
                if (param == null) {
                    throw new ExceptionComercial("TIPO DE DOCUMENTO A PAGAR NO ENCONTRADO");
                }
                BigDecimal montoRecibo = new BigDecimal(documento.getString("montoRecibo"));
                sumatoriaMontoTotalRecibos = sumatoriaMontoTotalRecibos.add(montoRecibo);
                TbSesionPagoVisaDetalleRecibos tbSesionPagoVisaDetalleRecibos = new TbSesionPagoVisaDetalleRecibos();
                tbSesionPagoVisaDetalleRecibos.setIdCorrRecibo(idCorrRecibo);
                tbSesionPagoVisaDetalleRecibos.setIdTipoDocumentoSustentoT(tipoDocumento);
                tbSesionPagoVisaDetalleRecibos.setFechaGeneracion(fechaActual);
                tbSesionPagoVisaDetalleRecibos.setMontoRecibo(montoRecibo);
                listaSesionPagoVisaDetalleRecibos.add(tbSesionPagoVisaDetalleRecibos);
            }
            if (sumatoriaMontoTotalRecibos.compareTo(montoTotalAPagar) != 0) {
                throw new ExceptionComercial("MONTO TOTAL A PAGAR: " + montoTotalAPagar + ", ES DIFERENTE A LA SUMATORIA DE LOS MONTOS DE LOS RECIBOS A PAGAR: " + sumatoriaMontoTotalRecibos);
            }
            delegateRecaudacion.actualizarFechaFinalizacionSesion_PagoEspecial(tokenParaPago, fechaFinalizacionSesion, listaSesionPagoVisaDetalleRecibos, montoTotalAPagar);
            respuesta.setMensaje("SE ACTUALIZÓ CORRECTAMENTE LA FECHA DE FINALIZACIÓN DE SESIÓN DE PAGO");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("actualizarFechaFinalizacionSesion.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    public String registroPagoElectronico_Especial(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String tokenParaPago = Util_Request.getString(request, "tokenParaPago");
            String idTipoRecaudadorElectronico = Util_Request.getString(request, "idTipoRecaudadorElectronico");
            String tipoPagoElectronicoRecibo = Util_Request.getString(request, "tipoPagoElectronicoRecibo");
            String idRecaudadorElectronico = null;
            Parametro miParametroTipoRecaudadorElectronico = Parametro.getTipoRecaudadorElectronico(idTipoRecaudadorElectronico);
            if (miParametroTipoRecaudadorElectronico == null) {
                throw new ExceptionComercial("TIPO DE RECAUDADOR ELECTRÓNICO NO ENCONTRADO");
            }
            idRecaudadorElectronico = this.delegateRecaudacion.buscarIdRecaudadorElectronico(idTipoRecaudadorElectronico);
            boolean cajeroElectronicoCerrado = delegateRecaudacion.isCajeroCerrado(idRecaudadorElectronico);
            if (cajeroElectronicoCerrado) {
                throw new ExceptionComercial("CAJA ELECTRÓNICA CERRADA.");
            }
            delegateRecaudacion.registroPagoElectronico_Especial(tokenParaPago, idRecaudadorElectronico, tipoPagoElectronicoRecibo);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE REGISTRÓ PAGO ELECTRÓNICO SATISFACTORIAMENTE");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("registroPagoElectronico_Especial.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    public String consultarComprobanteAPagar_WS(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String idTipoRecaudadorElectronico = Util_Request.getString(request, "idTipoRecaudadorElectronico");
            String tipoComprobante = Util_Request.getString(request, "tipoComprobante");
            String idRecaudadorElectronico = null;
            Parametro miParametroTipoRecaudadorElectronico = Parametro.getTipoRecaudadorElectronico(idTipoRecaudadorElectronico);
            if (miParametroTipoRecaudadorElectronico == null) {
                throw new ExceptionComercial("TIPO DE RECAUDADOR ELECTRÓNICO NO ENCONTRADO");
            }

            idRecaudadorElectronico = this.delegateRecaudacion.buscarIdRecaudadorElectronico(idTipoRecaudadorElectronico);
            boolean cajeroElectronicoCerrado = delegateRecaudacion.isCajeroCerrado(idRecaudadorElectronico);
            if (cajeroElectronicoCerrado) {
                throw new ExceptionComercial("CAJA ELECTRÓNICA CERRADA.");
            }
            String[] arregloCodigoRecibo = Funciones.getCodigoComprobantePagarPorWEB(Util_Request.getString(request, "numComprobante"));
            String serieRecibo = arregloCodigoRecibo[0];
            String codigoRecibo = arregloCodigoRecibo[1];
            String verificacionRecibo = Parametro.CodigoVerificacion_GENERAL.getVal();
            TO_InfoComprobanteParaPagoElectronico tO_InfoComprobanteParaPagoElectronico = delegateRecaudacion.obtenerTO_InfoComprobanteParaPagoElectronico(serieRecibo, codigoRecibo, verificacionRecibo, tipoComprobante);
            respuesta.setData(JSONSerializer.toJSON(tO_InfoComprobanteParaPagoElectronico).toString());
            respuesta.setMensaje("SUMINISTRO ENCONTRADO");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial eap) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(eap.getMessage());
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            e.printStackTrace();
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    public String registrarPagoOtrosComprobantes_WS(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String tokenParaPago = Util_Request.getString(request, "tokenParaPago");
            String idTipoRecaudadorElectronico = Util_Request.getString(request, "idTipoRecaudadorElectronico");
            String tipoPagoElectronicoRecibo = Util_Request.getString(request, "tipoPagoElectronicoRecibo");
            String idRecaudadorElectronico = null;
            Parametro miParametroTipoRecaudadorElectronico = Parametro.getTipoRecaudadorElectronico(idTipoRecaudadorElectronico);
            if (miParametroTipoRecaudadorElectronico == null) {
                throw new ExceptionComercial("TIPO DE RECAUDADOR ELECTRÓNICO NO ENCONTRADO");
            }
            idRecaudadorElectronico = this.delegateRecaudacion.buscarIdRecaudadorElectronico(idTipoRecaudadorElectronico);
            boolean cajeroElectronicoCerrado = delegateRecaudacion.isCajeroCerrado(idRecaudadorElectronico);
            if (cajeroElectronicoCerrado) {
                throw new ExceptionComercial("CAJA ELECTRÓNICA CERRADA.");
            }
            delegateRecaudacion.registrarPagoOtrosComprobantes_WS(tokenParaPago, idRecaudadorElectronico, tipoPagoElectronicoRecibo);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE REGISTRÓ PAGO ELECTRÓNICO SATISFACTORIAMENTE");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("registrarPagoOtrosComprobantes_WS.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarAfiliadoDebitoAutomatico.htm")
    public @ResponseBody
    String buscarAfiliadoDebitoAutomatico(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        
        try {
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            DatosAfiliacionDebitoAutomatico afiliacion = delegateRecaudacion.buscarDatosAfiliacionDebitoAutomatico(numInscripcion);
            if (afiliacion != null) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE ENCONTR&Oacute; AFILIACIÓN DE SUMINISTRO Nro " + numInscripcion + ".");
                respuesta.setData(JSONSerializer.toJSON(afiliacion).toString());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE ENCONTR&Oacute; AFILIACIÓN ACTIVA DE SUMINISTRO Nro " + numInscripcion + ".");
                respuesta.setData("");
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarAfiliadoDebitoAutomatico.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "actualizarAfiliacionDebitoAutomatico.htm")
    public @ResponseBody
    String actualizarAfiliacionDebitoAutomatico(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        TbAfiliadoPagoProgramadoVisanet afiliado;
        String descripcion = "";
        String idTipoAsuntoEmail = "";
        
        try {
            Long idCorrAfiliacion = Util_Request.getLong(request, "idCorrAfiliacion");
            Boolean flagDesafiliacion = Util_Request.getBoolean(request, "flagDesafiliacion");
            String descripcionDesafiliacion = Util_Request.getString(request, "descripcionDesafiliacion");
            String diaPago = Util_Request.getString(request, "diaPago");
            BigDecimal montoMaximo = Util_Request.getBigDecimal(request, "montoMaximo");
            String celular = Util_Request.getString(request, "celular");
            String correo = Util_Request.getString(request, "correo");
            afiliado = delegateRecaudacion.getAfiliadoDebitoAutomatico(idCorrAfiliacion);
            Fecha hoy = new Fecha();

            if (flagDesafiliacion) {
                afiliado.setIdEstadoAfiliacionT(Parametro.idEstadoAfiliacionVisanetPagoProgramado_DESAFILIADO.getVal());
                afiliado.setIdUsuarioBaja(servicioUsuario.getDniUsuario());
                afiliado.setFechaBaja(hoy.getDate());
                afiliado.setDescripcionDesafiliacion(descripcionDesafiliacion);
                descripcion = "SE DESAFILIÓ CORRECTAMENTE A DÉBITO AUTOMÁTICO. " + descripcionDesafiliacion;
                idTipoAsuntoEmail = Parametro.idTipoAsuntoEmailNiubiz_DESAFILIACION_DEBITO_AUTOMATICO.getVal();
            } else {
                String datosActualizados = "";
                if (diaPago != null) {
                    afiliado.setDiaPago(diaPago);
                    datosActualizados = datosActualizados + "DÍA DE DÉBITO " + diaPago + " DE CADA MES. ";
                }
                if (montoMaximo != null) {
                    afiliado.setMontoMaximo(montoMaximo);
                    datosActualizados = datosActualizados + "MONTO MÁXIMO S/ " + montoMaximo + " SOLES. ";
                }
                if (celular != null) {
                    afiliado.setCelularTarjetahabiente(celular);
                    datosActualizados = datosActualizados + "CELULAR " + celular + ". ";
                }
                if (correo != null) {
                    afiliado.setCorreoTarjetahabiente(correo);
                    datosActualizados = datosActualizados + "CORREO ELECTRÓNICO " + correo + ". ";
                }
                descripcion = "SE ACTUALIZÓ CORRECTAMENTE LOS SIGUIENTES DATOS: " + datosActualizados;
                idTipoAsuntoEmail = Parametro.idTipoAsuntoEmailNiubiz_ACTUALIZACION_AFILIACION_DEBITO_AUTOMATICO.getVal();
            }
            
            TbAfiliadoPagoProgramadoVisanet afiliadoActualizado = delegateRecaudacion.actualizarAfiliadoPagoProgramadoVisanet(afiliado, idTipoAsuntoEmail, descripcion);

            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE MODIFICÓ LA AFILIACIÓN A DÉBITO AUTOMÁTICO SATISFACTORIAMENTE");
            respuesta.setData("");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("actualizarAfiliacionDebitoAutomatico.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarPedidoPagoWeb.htm")
    public @ResponseBody
    String buscarPedidoPagoWeb(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        
        try {
            Long numPedido = Util_Request.getLong(request, "numPedido");
            DatosPedidoPagoWeb pedido = delegateRecaudacion.buscarDatosPedidoPagoWeb(numPedido);
            if (pedido != null) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE ENCONTR&Oacute; PEDIDO Nro " + numPedido + ".");
                respuesta.setData(JSONSerializer.toJSON(pedido).toString());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE ENCONTR&Oacute; PEDIDO Nro " + numPedido + ".");
                respuesta.setData("");
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarPedidoPagoWeb.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "consultar_recibos_suministros_con_notas.htm")
    public @ResponseBody
    String consultar_recibos_suministros_con_notas(ModelMap modelo, HttpServletRequest request) {
        Long nro_inscripcion = Util_Request.getLong(request, "nro_inscripcion");
        TO_Respuesta rpta = new TO_Respuesta();
        TbSuministro suministro = null;
        JSONObject obj = new JSONObject();
        
        try {
            boolean permitirAnulados = false;
            suministro = delegateCatastro.buscarSuministro(nro_inscripcion, permitirAnulados);
            
            if (suministro != null) {
                List<TbReciboFacturacion> lista = delegateRecaudacion.buscarRecibos_del_Suministros_con_nota(nro_inscripcion);
                JSONArray array = new JSONArray();
                for (TbReciboFacturacion recibo : lista) {
                    JSONObject o = new JSONObject();
                    o.put("id", recibo.getIdCorrRecfac());
                    o.put("periodoRecibo", recibo.getAnioFacturacion() + "-" + (recibo.getMesFacturacion() < 10 ? "0" + recibo.getMesFacturacion() : recibo.getMesFacturacion()));
                    o.put("codigo", recibo.getReccolSerie() + "-" + recibo.getReccolCodigo() + "-" + recibo.getReccolVerificacion());
                    o.put("fechaVencimiento", new Fecha(recibo.getFechaVencimiento()).getFecha());
                    o.put("montoPendiente", recibo.getTotalPendiente());
                    Parametro estadoPagoRF = Parametro.getEstadoPagoRF(recibo.getIdEstadoReciboT());
                    o.put("estadoRecibo", estadoPagoRF.getDescripcion());
                    array.add(o);
                }
                
                if (lista.isEmpty()) {
                    rpta.setMensaje("EL SUMINISTRO INGRESADO NO TIENE RECIBOS CON NOTAS");
                }
                
                obj.put("data", JSONSerializer.toJSON(array.toString()).toString());
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setData(JSONSerializer.toJSON(obj.toString()).toString());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("EL SUMINISTRO NO EXISTE");
            }
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();

    }

    @RequestMapping(value = "buscarPedidoPagoQR.htm")
    public @ResponseBody
    String buscarPedidoPagoQR(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        
        try {
            Long numPedido = Util_Request.getLong(request, "numPedido");
            DatosPedidoPagoQR pedido = delegateRecaudacion.buscarDatosPedidoPagoQR(numPedido);
            if (pedido != null) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE ENCONTR&Oacute; PEDIDO Nro " + numPedido + ".");
                respuesta.setData(JSONSerializer.toJSON(pedido).toString());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE ENCONTR&Oacute; PEDIDO Nro " + numPedido + ".");
                respuesta.setData("");
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarPedidoPagoQR.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    public String obtenerTO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        
        try {
            long numSuministro = Util_Request.getLong(request, "numSuministro");
            int cantidadRecibosAConsultar = Util_Request.getInt(request, "cantidadRecibosAConsultar");
            boolean isBCP = Util_Request.getBoolean(request, "isBCP");
            TO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro tO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro = delegateRecaudacion.obtenerTO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro(numSuministro, cantidadRecibosAConsultar, isBCP);
            respuesta.setData(JSONSerializer.toJSON(tO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro).toString());
            respuesta.setMensaje("SUMINISTRO ENCONTRADO");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("obtenerTO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    public String registroPagoEspecialCajeroElectronicoSinSession(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        
        try {
            Long numSuministro = Util_Request.getLong(request, "numSuministro");
            String dniRecaudadorElectronico = Util_Request.getString(request, "dniRecaudadorElectronico");
            BigDecimal montoDeudaAPagar = Util_Request.getBigDecimal(request, "montoDeudaAPagar");
            String tipoPagoElectronicoRecibo = Util_Request.getString(request, "tipoPagoElectronicoRecibo");
            String idTransaccion = Util_Request.getString(request, "idTransaccion");
            String listaRecibos = Util_Request.getString(request, "recibos");
            String idCanal = Util_Request.getString(request, "idCanal");
            JSONArray jsonaRecibos = JSONArray.fromObject(listaRecibos);
            List<Long> arrayIdsRecibosFacturacion = new ArrayList<Long>(1);
            boolean isPagoGenerico = Boolean.FALSE;
            int cantidadComprobantesAPagar = 0;
            
            for (int i = 0; i < jsonaRecibos.size(); i++) {
                JSONObject documento = jsonaRecibos.getJSONObject(i);
                Long idCorrRecibo = documento.getLong("idCorrRecibo");
                arrayIdsRecibosFacturacion.add(idCorrRecibo);
                if (idCorrRecibo == Parametro.idCorrRecFac_GENERICO.getLong()) {
                    if (cantidadComprobantesAPagar > 1) {
                        throw new ExceptionComercial("CANTIDAD DE COMPROBANTES A PAGAR NO PUEDE SER MAYOR A UNO CUANDO ES PAGO GENÉRICO.");
                    }
                    isPagoGenerico = Boolean.TRUE;
                }
            }
            
            Recaudador recaudador = delegateRecaudacion.buscarRecaudador(dniRecaudadorElectronico);
            if (recaudador == null) {
                respuesta.setParametroError(ParametroErrores.idError_RECAUDADOR_NO_ENCONTRADO);
                throw new ExceptionComercial("RECAUDADOR NO ENCONTRADO.");
            }
            
            if(idCanal != null && !idCanal.isEmpty()) {
                TbRecaudadorCanalPago tbRecaudadorCanalPago = this.delegateRecaudacion.buscarTbRecaudadorCanalPago(dniRecaudadorElectronico, idCanal);
                if(tbRecaudadorCanalPago == null) {
                    throw new ExceptionComercial("CANAL DE PAGO DEL RECAUDADOR ELECTRÓNICO NO ENCONTRADO.");
                }
            }
            
            boolean cajeroElectronicoCerrado = delegateRecaudacion.isCajeroCerrado(recaudador.getDni());
            if (cajeroElectronicoCerrado) {
                respuesta.setParametroError(ParametroErrores.idError_CAJA_RECAUDACION_CERRADA);
                throw new ExceptionComercial("CAJA ELECTRÓNICA CERRADA.");
            }
            
            if (idTransaccion != null && !idTransaccion.isEmpty()) {
                delegateRecaudacion.registrarTbTransaccionPagoExterna(idTransaccion, dniRecaudadorElectronico, numSuministro, montoDeudaAPagar);
            }
            
            DatosParaPagoEspecialSinSesion datosParaPagoEspecialSinSesion = new DatosParaPagoEspecialSinSesion();
            datosParaPagoEspecialSinSesion.setNumSuministro(numSuministro);
            datosParaPagoEspecialSinSesion.setDniRecaudadorElectronico(dniRecaudadorElectronico);
            datosParaPagoEspecialSinSesion.setMontoDeudaAPagar(montoDeudaAPagar);
            datosParaPagoEspecialSinSesion.setTipoPagoElectronicoRecibo(tipoPagoElectronicoRecibo);
            datosParaPagoEspecialSinSesion.setIdTransaccion(idTransaccion);
            datosParaPagoEspecialSinSesion.setArrayIdsRecibosFacturacion(arrayIdsRecibosFacturacion);
            datosParaPagoEspecialSinSesion.setIdCanal(idCanal);
            Long idCorrTicket = !isPagoGenerico ? this.delegateRecaudacion.registroPagoEspecialCajeroElectronicoSinSession(datosParaPagoEspecialSinSesion) : this.delegateRecaudacion.registroPagoElectronicoGenericoDeRecaudadoresE(datosParaPagoEspecialSinSesion);
            
            if (idCorrTicket == null) {
                respuesta.setParametroError(ParametroErrores.idError_TICKET_PAGO_NO_GENERADO);
                throw new ExceptionComercial("TICKET DE PAGO NO GENERADO");
            }
            
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(idCorrTicket.toString());
            respuesta.setMensaje("SE REGISTRÓ PAGO ELECTRÓNICO SATISFACTORIAMENTE");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("registroPagoEspecialCajeroElectronicoSinSession.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setParametroError(ParametroErrores.idError_EXCEPTION_ENCONTRADA);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
        }
        
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "registrarAutorizacionReaperturaCajaRecaudador.htm")
    public @ResponseBody
    String registrarAutorizacionReaperturaCajaRecaudador(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta rpta = new TO_Respuesta();
        
        try {
            String dniRecaudador = Util_Request.getString(req, "dniRecaudador");
            Date fechaAutorizada = Util_Request.getDate(req, "fecha");
            TbReaperturaCajeroAutorizado tbReaperturaCajeroAutorizado = delegateRecaudacion.registrarAutorizacionReaperturaCajaRecaudador(dniRecaudador, fechaAutorizada);
            Date fechaAutorizada1 = tbReaperturaCajeroAutorizado.getFechaAutorizadaReaperturaCaja();
            Fecha fa = new Fecha(fechaAutorizada1);
            
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE HA REGISTRADO SATISFACTORIAMENTE LA AUTORIZACION DE REAPERTURA DE CAJA AL RECAUDADOR: " + tbReaperturaCajeroAutorizado.getDniRecaudador() + " PARA EL DIA " + fa.getFecha());
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "reaperturandoCajaARecaudador.htm")
    public @ResponseBody
    String reaperturandoCajaARecaudador(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta respuesta = new TO_Respuesta();
        
        try {
            delegateRecaudacion.reaperturandoCajaARecaudador();
            String dniUsuario = servicioUsuario.getDniUsuario();
            String nombreUsuario = servicioUsuario.getUsuarioLogueado();
            respuesta.setMensaje("SE HA REAPERTURADO SATISFACTORIAMENTE LA CAJA DEL RECAUDADOR: " + dniUsuario + " - " + nombreUsuario);
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("reaperturandoCajaARecaudador.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    // ============== APP GOTITAS =====================
    @RequestMapping(value = "obtenerTerminosYCondiciones.htm")
    public @ResponseBody
    String obtenerTerminosYCondiciones() {
        TO_Respuesta respuesta = new TO_Respuesta();
        
        try {
            String terminosYCondiciones = servicioParametros.getParametro("TERMINOS_CONDICIONES_PAGO_APP_GOTITA");
            String terminosYCondicionesCodificados = URLEncoder.encode(terminosYCondiciones, "UTF-8");
            respuesta.setData(terminosYCondicionesCodificados);
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn("obtenerTerminosYCondiciones.htm: " + e.toString(), e);
        }
        
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "obtenerCliente.htm", method = RequestMethod.POST)
    public @ResponseBody
    String obtenerCliente(HttpServletRequest req) {
        TO_Respuesta respuesta = new TO_Respuesta();
        
        try {
            System.out.println("======== obtenerCliente.htm");
            Long nroinscripcion = Util_Request.getLong(req, "nroinscripcion");
            System.out.println("nroinscripcion : " + nroinscripcion);
            TableBeanBinding_App_Gotita_Cliente tableBeanBinding_App_Gotita_Cliente = delegateRecaudacion.obtenerCliente(nroinscripcion);
            if (tableBeanBinding_App_Gotita_Cliente == null) {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE ENCONTRÓ DATOS DE SUMINISTRO");
            } else {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(tableBeanBinding_App_Gotita_Cliente).toString());
                respuesta.setMensaje("SE ENCONTRÓ DATOS DE SUMINISTRO");
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn("obtenerCliente.htm " + e.toString(), e);
        }
        
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "obtenerRecibos.htm", method = RequestMethod.POST)
    public @ResponseBody
    String obtenerRecibos(HttpServletRequest req) {
        TO_Respuesta respuesta = new TO_Respuesta();
        
        try {
            System.out.println("======== obtenerCliente.htm");
            Long nroinscripcion = Util_Request.getLong(req, "nroinscripcion");
            System.out.println("nroinscripcion : " + nroinscripcion);
            List<TableBeanBinding_App_Gotita_Recibos> listaRecibos = delegateRecaudacion.obtenerRecibos(nroinscripcion);
            if (listaRecibos == null || listaRecibos.isEmpty()) {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE ENCONTRÓ DATOS DE SUMINISTRO");
            } else {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(listaRecibos).toString());
                respuesta.setMensaje("SE ENCONTRÓ DATOS DE SUMINISTRO");
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn("obtenerRecibos.htm " + e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "obtenerPagos.htm", method = RequestMethod.POST)
    public @ResponseBody
    String obtenerPagos(HttpServletRequest req) {
        TO_Respuesta respuesta = new TO_Respuesta();
        
        try {
            System.out.println("======== obtenerPagos.htm");
            Long nroinscripcion = Util_Request.getLong(req, "nroinscripcion");
            System.out.println("nroinscripcion : " + nroinscripcion);
            List<TableBeanBinding_App_Gotita_Pagos> listaPagos = delegateRecaudacion.obtenerPagos(nroinscripcion);
            
            if (listaPagos == null || listaPagos.isEmpty()) {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE ENCONTRARON PAGOS");
            } else {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(listaPagos).toString());
                respuesta.setMensaje("SE ENCONTRARON PAGOS");
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn("obtenerPagos.htm " + e.toString(), e);
        }
        
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "buscarTicketPagoCambioRecaudador.htm")
    public @ResponseBody
    String buscarTicketPagoCambioRecaudador(HttpServletRequest reques) {
    	
        TO_Respuesta rpta = new TO_Respuesta();
        TO_Ticket toTicket;
        DatosTicketPago ticket;
        
        try {
            Integer idTipoBusqueda = Util_Request.getInt(reques, "idTipoBusqueda");
            Long idCorrTicket = Util_Request.getLong(reques, "idCorrTicket");
            String numDocumento = Util_Request.getString(reques, "numDocumento");
            ticket = delegateRecaudacion.buscarTicketPagoCambioRecaudador(idCorrTicket);
            toTicket = servicioReportes.buscarRecaudacionDiariaTicket(ticket.getIdCorrTicket());
            ticket.setListRecibosPagados(toTicket.getListRecibosPagados());
            
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE ENCONTR&Oacute; TICKET DE PAGO NUM. " + ticket.getIdCorrTicket() + ".");
            rpta.setData(JSONSerializer.toJSON(ticket).toString());
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    @RequestMapping(value = "cambiarTicketPagoCambioRecaudador.htm")
    public @ResponseBody
    String cambiarTicketPagoCambioRecaudador(HttpServletRequest reques) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long idCorrTicket = Util_Request.getLong(reques, "idCorrTicket");
            String dniRecaudador=Util_Request.getString(reques, "dniRecaudador");
            System.out.println(idCorrTicket+".............."+dniRecaudador);
            delegateRecaudacion.cambiarTicketPagoCambioRecaudador(idCorrTicket,dniRecaudador);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE ACTUALIZÓ EL RECAUDADOR DEL TICKET Nro "+idCorrTicket);
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
}
