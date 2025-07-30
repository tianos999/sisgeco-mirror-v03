package controlador;

import catastro.delegate.DelegateCatastro;
import comercial.dao.entity.TbConvenioRecibosCargosFacadeLocal;
import comercial.entity.TbBasesEnVenta;
import comercial.entity.TbCartera;
import comercial.entity.TbCarteraDetalle;
import comercial.entity.TbCategoria;
import comercial.entity.TbCisternaPlacas;
import comercial.entity.TbCliente;
import comercial.entity.TbClienteOficinaVirtual;
import comercial.entity.TbClientePK;
import comercial.entity.TbCompraVales;
import comercial.entity.TbContratoSuministro;
import comercial.entity.TbContratoSuministroPendiente;
import comercial.entity.TbConvenio;
import comercial.entity.TbConvenioSuspendido;
import comercial.entity.TbConvenioEncargatura;
import comercial.entity.TbConvenioRecibosCargos;
import comercial.entity.TbConveniosSuministro;
import comercial.entity.TbDatosUsuarioWeb;
import comercial.entity.TbDiasNegociacion;
import comercial.entity.TbDistrito;
import comercial.entity.TbEncuestador;
import comercial.entity.TbFactibilidad;
import comercial.entity.TbFactibilidadAnulacionAutorizada;
import comercial.entity.TbIncidencia;
import comercial.entity.TbInformeTecnicoOperacional;
import comercial.entity.TbInformeTecnicoOperacionalEdicionAutorizada;
import comercial.entity.TbLocalidad;
import comercial.entity.TbLocalidadParametros;
import comercial.entity.TbMedidor;
import comercial.entity.TbMedidoresRobados;
import comercial.entity.TbNegociacion;
import comercial.entity.TbNegociacionEdicionAutorizada;
import comercial.entity.TbNegociador;
import comercial.entity.TbNota;
import comercial.entity.TbNotaCobranza;
import comercial.entity.TbNotificacion;
import comercial.entity.TbNotificador;
import comercial.entity.TbNotificadorPK;
import comercial.entity.TbOficioRemisionExpedienteASunass;
import comercial.entity.TbOficioRpta;
import comercial.entity.TbOficioRptaAnulacionAutorizada;
import comercial.entity.TbOficioRptaDetalleServicios;
import comercial.entity.TbOficioRptaPK;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPozo;
import comercial.entity.TbPredio;
import comercial.entity.TbPredioDireccion;
import comercial.entity.TbProblema;
import comercial.entity.TbProblemaSolicitante;
import comercial.entity.TbProblemaDocumentosAdjuntos;
import comercial.entity.TbProblemaResponsable;
import comercial.entity.TbProgramaMantenimientoObras;
import comercial.entity.TbProgramaMantenimientoObrasActividades;
import comercial.entity.TbProvincia;
import comercial.entity.TbQueja;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReclamo;
import comercial.entity.TbReclamoActaExtrajudicial;
import comercial.entity.TbReclamoEliminacionAutorizada;
import comercial.entity.TbReclamoEliminado;
import comercial.entity.TbReclamoInspeccionExterna;
import comercial.entity.TbReclamoInspeccionInterna;
import comercial.entity.TbReclamoInspeccionPersona;
import comercial.entity.TbReclamoMedioProbatorio;
import comercial.entity.TbReclamosResoluciones;
import comercial.entity.TbReclamosResolucionesExtemporaneas;
import comercial.entity.TbReclamosResolucionesNotificacion;
import comercial.entity.TbRecursoApelacion;
import comercial.entity.TbRecursoApelacionPruebas;
import comercial.entity.TbRecursoApelacionResolucionSunass;
import comercial.entity.TbRecursoApelacionSolicitante;
import comercial.entity.TbRecursoReconsideracion;
import comercial.entity.TbRecursoReconsideracionPruebas;
import comercial.entity.TbRecursoReconsideracionSolicitante;
import comercial.entity.TbSeguimientoIncidencia;
import comercial.entity.TbSeguimientoProblema;
import comercial.entity.TbSeguimientoQuejas;
import comercial.entity.TbSeguimientoReclamos;
import comercial.entity.TbSeguimientoRecursoApelacion;
import comercial.entity.TbSeguimientoRecursoReconsideracion;
import comercial.entity.TbSeguimientoSolicitudServicio;
import comercial.entity.TbServicio;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudDatosComplementariosPK;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServicioFactibilidad;
import comercial.entity.TbSolicitudServicioReclamo;
import comercial.entity.TbSolicitudServicioReclamoDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicioReclamoRecibos;
import comercial.entity.TbSolicitudServiciosSolicitados;
import comercial.entity.TbSolicitudServiciosSolicitadosPK;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministroTitular;
import comercial.entity.TbSupervisorEncuesta;
import comercial.entity.TbTipoIncidencia;
import comercial.entity.TbTipoReclamoProblema;
import comercial.entity.TbZonalCartas;
import comercial.helper.Constantes;
import comercial.helper.Parametro;
import comercial.helper.ParametroErrores;
import comercial.helper.Sesion;
import controlador.remoting.ControladorSOA;
import controlmedidores.delegate.GestionDelegate;
import exceptions.ExcepcionSolicitudByContrato;
import exceptions.ExceptionAdministrarSolicitudes;
import exceptions.ExceptionAdministrarSuministro;
import exceptions.ExceptionComercial;
import exceptions.ExceptionReclamos;
import facturacion.delegate.DelegateFacturacion;
import helper.Fecha;
import helper.Funciones;
import helper.JSON_Util;
import helper.Util_Request;
import helper.Utiles_Convert_Entidad_TO;
import helper.Utiles_Varios;
import helperWeb.Utiles_Fecha_Cliente;
import incidencias.delegate.DelegateIncidencias;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import jakarta.annotation.PostConstruct;
import jakarta.persistence.NoResultException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mac.dao.AdministrarProblemaAlcanceGeneralBusiness;
import mac.dao.AdministrarProgramaMantenimientoObrasDAO;
import mac.delegate.DelegateMAC;
import mac.recurso.InfoSolicitudEmisionVales;
import mac.recurso.InfoSuministroVentaAgua;
import mac.recurso.InfoValeDespacho;
import mac.recurso.ObjetoRegistrarEmisionVales;
import mac.recurso.ObjetoRegistrarSolicitudServicio;
import mac.recurso.ObjetoRegistrarSolicitudVentaAgua;
import mac.recurso.SimulacionConvenio;
import medicion.delegate.DelegateMedicion;
import net.sf.jasperreports.engine.JRExporter;
import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.json.JSON;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import net.sf.json.JsonConfig;
import org.hibernate.Session;
import org.hibernate.exception.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.ServletRequestBindingException;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import pojo.AccionIncidencia;
import pojo.CargosSuministro;
import pojo.ContratoParametroConvenio;
import pojo.ConvenioCuota;
import pojo.ConvenioEncargatura;
import pojo.DataSuministroProblema;
import pojo.DataSuministroReclamo;
import pojo.DatoSolicitanteDeclaraciones;
import pojo.DatoSolicitanteReclamo;
import pojo.DatosComplementarios;
import pojo.DatosDerivarReclamo;
import pojo.DatosDocumentoNotificar;
import pojo.DatosDocumentosAdjuntos;
import pojo.DatosSolicitudConvenio;
import pojo.DatosSolicitudFactibilidad;
import pojo.DatosSolicitudRecepcion;
import pojo.DetalleServConc;
import pojo.Incidencia;
import pojo.entity.MontosSuministro;
import pojo.NegociacionEdicionAutorizada;
import pojo.ObjetoAutorizaVentaAguaCredito;
import pojo.ObjetoRegistrarConvenio;
import pojo.ObjetoNegociacion;
import pojo.ObjetoRegistrarReclamo;
import pojo.PojoReclamo;
import pojo.Problema;
import pojo.ProblemaDatos;
import pojo.ReclamoAtencion;
import pojo.ReclamoParaActaExtrajudicial;
import pojo.ReclamoParaApelacion;
import pojo.ReclamoParaNegociacion;
import pojo.ReclamoParaReconsideracion;
import pojo.RecuperoMasivoVentaAgua;
import pojo.RecuperoVentaAgua;
import pojo.RecursoApelacionResolucionSunass;
import pojo.RespuestaData;
import pojo.ServicioSolicitado;
import pojo.ServicioSolicitadoTipoUso;
import pojo.Solicitud;
import pojo.SolicitudAtencion;
import pojo.SolicitudConvenio;
import pojo.SolicitudRecuperoConsumoIndebido;
import pojo.SolicitudServicioConfirmacionRespuesta;
import pojo.SolicitudSuministro;
import pojo.SuministroParametroConvenioPorDeuda;
import pojo.entity.TableBeanBinding_BuscarPredioPorNumInscripcion;
import pojo.entity.TableBeanBinding_ConveniosAnular;
import pojo.entity.TableBeanBinding_Reclamo;
import pojo.entity.ca_TableBeanBinding_BuscarInformeTecnicoOperacional_ope;
import pojo.entity.ca_TableBeanBinding_ReclamosPendientes;
import pojo.entity.mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera;
import pojo.entity.mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle;
import pojo.entity.mac_TableBeanBinding_Consulta_Cuotas_Convenio;
import pojo.entity.mac_TableBeanBinding_Detalle_Recibos_x_Suministro;
import pojo.entity.mac_TableBeanBinding_Deudas_Cliente;
import pojo.entity.mac_TableBeanBinding_Documento;
import pojo.entity.mac_TableBeanBinding_Recibos_x_Suministro;
import pojo.entity.mac_TableBeanBinding_buscarConvenio;
import pojo.entity.mac_TableBeanBinding_buscarSuministro_Avanzada;
import recaudacion.delegate.DelegateRecaudacion;
import reclamos.business.ApelacionBusinessLocal;
import reclamos.business.ProblemasBusiness;
import reclamos.delegate.DelegateReclamos;
import reportes.beans.DatosAdjuntosSolicitud;
import seguridad.servicios.ServicioUsuario;
import servicio.ServicioFiltroListas;
import servicio.ServicioListas;
import servicio.ServicioParametros;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import sisgeco.seguridad.entity.TbUsuario;
import to.TO_BasesEnVenta;
import to.TO_Cargo;
import to.TO_CartaRoturaPavimento;
import to.TO_CartaUsuarioParametros;
import to.TO_ChoferCisterna;
import to.TO_Cliente;
import to.TO_Consulta_By_DNI_Nombre_Solicitud;
import to.TO_Consulta_Contrato;
import to.TO_ContratoSuministroPendiente;
import to.TO_CisternaPlacas;
import to.TO_Cliente_Problema_Web;
import to.TO_ConveniosPorSuministro;
import to.TO_ConveniosPorSuministroCliente;
import to.TO_DataConvenio;
import to.TO_DatosDespachoAgua;
import to.TO_DesagueIndustrialInspeccion;
import to.TO_DocumentoAdjuntosSolicitud;
import to.TO_EstadoArticulo;
import to.TO_Incidencia;
import to.TO_InspeccionInternaExterna;
import to.TO_Negociacion;
import to.TO_Nota;
import to.TO_ObjetoTipo;
import to.TO_OficioRptaSolicitud;
import to.TO_ParametroCarteraDetalle;
import to.TO_ReciboColateral;
import to.TO_ReciboFacturacion;
import to.TO_ReciboFacturacionParaNegociacion;
import to.TO_ReclamosResoluciones;
import to.TO_RecursoApelacion;
import to.TO_Respuesta;
import to.TO_SeguimientoReclamo;
import to.TO_Servicio;
import to.TO_SolicitudAnterior;
import to.TO_SolicitudFactibilidadOficioRpta;
import to.TO_SolicitudServicioMin;
import to.TO_SuministroHeader;
import to.TO_TableBeanBinding_ContratoRegSuministro;
import to.TO_TbReclamoInspeccionExterna;
import to.TO_TbReclamoInspeccionInterna;
import to.TO_TbReclamoInspeccionInternaInstalaciones;
import to.TO_TbSolicitudAplicacion;
import to.TO_TipoReclamoProblema;
import to.TO_UserSistema;
import to.TbCuentaCorrienteDetalleAvanzado;
import to.TO_TipoIncidencia;
import pojo.DatosSolicitudReclamo;
import pojo.SolicitudServicio;
import pojo.SolicitudServicioRecibos;
import pojo.SolicitudServicioDocumentosAdjuntos;
import to.TO_RecorridoSolicitud;
import pojo.DataSuministroFactibilidad;
import to.TO_TbSeguimientoSolicitud;
import comercial.entity.TbSolicitudServicioFactibilidadDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicioImpugnacion;
import comercial.entity.TbSolicitudServicioImpugnacionDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicioImpugnacionRecibos;
import comercial.entity.TbSolicitudServicioWeb;
import comercial.entity.TbSolicitudServicioWebDocumentosAdjuntos;
import comercial.entity.TbTasaMunicipal;
import comercial.entity.TbTasaMunicipalHistorico;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import controlador.remoting.HttpServletRequestSisgecoRemoto;
import facturacionelectronica.business.FacturacionElectronicaBusiness;
import helperWeb.HelperCadenas;
import helperWeb.Utiles_Reporte;
import java.text.SimpleDateFormat;
import pojo.DataReclamoEmailConfirmacion;
import pojo.DatosQuejaSolicitante;
import pojo.ObjetoRegistrarQueja;
import pojo.ParametrosFormularioOficinaVirtual;
import pojo.PojoQueja;
import pojo.entity.ca_TableBeanBinding_BuscarProblemaReclamo;
import to.TO_ReciboFacturacionParaSolicitudAplicacion;
import to.TO_SeguimientoQueja;
import pojo.DataSolicitudImpugnacion;
import pojo.DataSolicitudServicioWeb;
import pojo.DataSuministroEmpadronamientoCliente;
import pojo.DataSuministroClienteOficinaVirtual;
import pojo.DatosBasicosSuministro;
import pojo.DatosQuejaSunass;
import pojo.DatosClienteOficinaVirtual;
import pojo.DatosRegistroReclamo;
import pojo.DatosSolicitudImpugnacion;
import pojo.DatosRegistroRecursoApelacion;
import pojo.DatosRegistroRecursoReconsideracion;
import pojo.DatosSolicitudServicioWeb;
import pojo.QuejaResolucionSunass;
import pojo.entity.ca_TableBeanBinding_BuscarDatosDerivarQueja;
import pojo.entity.ca_TableBeanBinding_BuscarDatosQuejaSunass;
import pojo.entity.mac_TableBeanBinding_Incidencia;
import pojo.entity.mac_TableBeanBinding_Presion_Continuidad;
import pojo.entity.mac_TableBeanBinding_Solicitud_Impugnacion;
import pojo.entity.mac_TableBeanBinding_Solicitudes_Reclamos;
import pojo.mac_TableBeanBinding_TasasMunicipales;
import to.TO_ComprobantePago;
import to.TO_Cuota;
import to.TO_RecibosConvenio;
import to.TO_SeguimientoIncidencia;
import to.TO_SimuladorConvenio;
import to.TO_SolicitudServicioComprobante;
import to.TO_ValeGuiaRemision;

/**
 *
 * @author pablojesus
 */
@Controller
@RequestMapping("/seguridadComercial")
public class ControladorMAC {

  // @Resource(name = "archivos")
  // private Properties propArchivos;
  // TODO JAFETH

  private DelegateRecaudacion delegateRecaudacion;

  private DelegateMAC delegateMAC;

  private GestionDelegate delegateCM;

  private ServicioListas servicioListas;

  private ServicioParametros servicioParametros;

  private DelegateCatastro delegateCatastro;

  private DelegateMedicion delegateMedicion;

  @Autowired
  private ServicioFiltroListas servicioFiltroListas;
  @Autowired
  private ServicioUsuario serviUsuario;
  @Autowired
  private DelegateReclamos delegateReclamos;
  @Autowired
  private DelegateFacturacion delegateFacturacion;
  @Autowired
  private SeguridadDelegate gesDelegateSeguridad;
  @Autowired
  private ServicioUsuario servicioUsuario;
  @Autowired
  private ApelacionBusinessLocal apelacionBusinessLocal;
  @Autowired
  private DelegateIncidencias delegateIncidencias;
  @Autowired
  private FacturacionElectronicaBusiness facturacionElectronicaBusiness;
  @Autowired
  private TbConvenioRecibosCargosFacadeLocal tbConvenioRecibosCargosFacadeLocal;
  @Autowired
  private Utiles_Reporte utiles_Reporte;
  private static Logger verlog = LoggerFactory.getLogger(ControladorMAC.class);

  @PostConstruct
  public void localizarControladorMAC() {
    ControladorSOA.setMiControladorMAC(this);
  }

  public GestionDelegate getDelegateCM() {
    return delegateCM;
  }

  @Autowired
  public void setDelegateCM(@Lazy GestionDelegate delegateCM) {
    this.delegateCM = delegateCM;
  }

  @Autowired
  public void setDelegateMAC(@Lazy DelegateMAC delegateMAC) {
    this.delegateMAC = delegateMAC;
  }

  public DelegateMAC getDelegateMAC() {
    return delegateMAC;
  }

  @Autowired
  public void setServicioListas(@Lazy ServicioListas servicioListas) {
    this.servicioListas = servicioListas;
  }

  public ServicioListas getServicioListas() {
    return servicioListas;
  }

  public ServicioFiltroListas getServicioFiltroListas() {
    return servicioFiltroListas;
  }

  public void setServicioFiltroListas(ServicioFiltroListas servicioFiltroListas) {
    this.servicioFiltroListas = servicioFiltroListas;
  }

  public ServicioParametros getServicioParametros() {
    return servicioParametros;
  }

  @Autowired
  public void setServicioParametros(@Lazy ServicioParametros servicioParametros) {
    this.servicioParametros = servicioParametros;
  }

  public DelegateCatastro getDelegateCatastro() {
    return delegateCatastro;
  }

  @Autowired
  public void setDelegateCatastro(@Lazy DelegateCatastro delegateCatastro) {
    this.delegateCatastro = delegateCatastro;
  }

  @Autowired
  public void setDelegateRecaudacion(@Lazy DelegateRecaudacion delegateRecaudacion) {
    this.delegateRecaudacion = delegateRecaudacion;
  }

  public DelegateRecaudacion getDelegateRecaudacion() {
    return delegateRecaudacion;
  }

  public DelegateMedicion getDelegateMedicion() {
    return delegateMedicion;
  }

  @Autowired
  public void setDelegateMedicion(@Lazy DelegateMedicion delegateMedicion) {
    this.delegateMedicion = delegateMedicion;
  }

  public DelegateReclamos getDelegateReclamos() {
    return delegateReclamos;
  }

  public void setDelegateReclamos(DelegateReclamos delegateReclamos) {
    this.delegateReclamos = delegateReclamos;
  }

  @RequestMapping(value = "registrarSolicitudConfirmacionCambioTitular.htm")
  public @ResponseBody String registrarSolicitudConfirmacionCambioTitular(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    TbSolicitudServicio tbSolicitudServicio;
    try {
      String observacion = Util_Request.getStringUpper(request, "observacion");
      long oficioNumero = Util_Request.getLong(request, "oficioNumero");
      int oficioAnio = Util_Request.getInt(request, "oficioAnio");
      boolean existeRepresentante = Util_Request.getBoolean(request, "existeRepresentante");
      DatosComplementarios datosComplementarioRepresentante = null;
      TbSolicitudDatosComplementarios tbSolicitudDatosComplementariosRepresentante = null;
      if (existeRepresentante) {
        JSONObject objSolicitudDatosComplementariosRepresentante =
            JSONObject.fromObject(request.getParameter("objDatRepr"));
        datosComplementarioRepresentante = (DatosComplementarios) JSONObject
            .toBean(objSolicitudDatosComplementariosRepresentante, DatosComplementarios.class);
        tbSolicitudDatosComplementariosRepresentante =
            getTbSolicitudDatosComplementariosFromDatosComplementario(
                datosComplementarioRepresentante);
      }
      tbSolicitudServicio = delegateMAC.registrarSolicitudConfirmacionCambioTitular(oficioNumero,
          oficioAnio, observacion, tbSolicitudDatosComplementariosRepresentante);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setData("" + tbSolicitudServicio.getNumSolicitud());
      respuesta.setMensaje("LA SOLICITUD HA SIDO REGISTRADA CORRECTAMENTE, NÚMERO DE SOLICITUD "
          + tbSolicitudServicio.getNumSolicitud());
    } catch (ExceptionAdministrarSolicitudes e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(e.toString());
      verlog.warn(e.toString(), e);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCION: " + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  /*
   * numArchivo: va a estar dado segun el subsistema(consultar tabla tb_sistema de bd adminUsuarios)
   * al que pertenece el archivo. Por ejemplo para un archivo del subsistema de comercializacion el
   * numero de archivo comenzara con 09 seguido de tres digitos que se asigna al archivo 001 en si
   * el numero del archivo seria 09001 y segun el numero se obtendra el nombre de un archivo
   */
  private String getNombreArchivoSISGECO(int numArchivo) {
    String nombreArchivo = null;
    String nombrePropiedad = "formato.directorio";
    switch (numArchivo) {
      case 9001: {
        nombrePropiedad = "formato.convenio_encargatura";
        // nombreArchivo = propArchivos.getProperty(nombrePropiedad); // TODO JAFETH
        break;
      }
      default:
        throw new RuntimeException("CODIGO DE ARCHIVO NO ENCONTRADO");
    }

    if (nombreArchivo == null) {
      throw new RuntimeException("NO EXISTE PROPIEDAD " + nombrePropiedad);
    }

    return nombreArchivo;
  }

  private String descargarArchivoSISGECO(HttpServletResponse response, String archivoSistema)
      throws FileNotFoundException, IOException, URISyntaxException {
    ClassLoader loader = Thread.currentThread().getContextClassLoader();
    URL resource = loader.getResource(archivoSistema);
    String cadena = "";
    URI uriFile = resource.toURI();
    File file = new File(uriFile);
    if (file.exists()) {
      FileInputStream fileIn = new FileInputStream(file);
      int sizeTrama = 512;
      ServletOutputStream out = response.getOutputStream();
      response.setContentType("application/octet-stream");
      response.setHeader("Content-Disposition", "attachment;filename=" + file.getName());
      byte[] outputByte = new byte[sizeTrama];
      int available = fileIn.available();
      int x = 0;
      while (fileIn.read(outputByte, 0, sizeTrama) != -1) {
        if (x * sizeTrama + sizeTrama < available) {
          out.write(outputByte, 0, sizeTrama);
        } else {
          out.write(outputByte, 0, available - x * sizeTrama);
        }
        x++;
      }
      fileIn.close();
      cadena = "#";
      out.flush();
      out.close();
    } else {
      cadena = "ARCHIVO NO ENCONTRADO";
    }
    return cadena;

  }

  @RequestMapping(value = "downloadArchivosSistema.htm")
  public @ResponseBody String downloadArchivosSistema(HttpServletRequest request,
      HttpServletResponse response) {
    String cadena = "";
    try {
      int numArchivo = Util_Request.getInt(request, "numArchivo");
      String archivoSistema = getNombreArchivoSISGECO(numArchivo);
      verlog.debug("archivoSistema:" + archivoSistema);
      cadena = descargarArchivoSISGECO(response, archivoSistema);
      verlog.debug("cadena:" + cadena);
    } catch (Exception e) {
      cadena = e.toString();
      verlog.warn(e.toString(), e);
      verlog.warn(" ControladorMac descarga de archivos ----", e.getStackTrace());
    } finally {
      return cadena;
    }
  }

  @RequestMapping(value = "infoSuministroVentaAgua.htm")
  public @ResponseBody String obtenerInfoSuministroVentaAgua(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      int idObjetoVenta = Util_Request.getInt(request, "idObjetoVenta");
      long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      InfoSuministroVentaAgua isva =
          delegateMAC.buscarInfoSuministroVentaAgua(numInscripcion, idObjetoVenta);
      verlog.debug(JSONSerializer.toJSON(isva).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setData(JSONSerializer.toJSON(isva).toString());
      respuesta.setMensaje("SUMINISTRO ENCONTRADO");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("infoSuministroVentaAgua.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "despacharValeAgua.htm")
  public @ResponseBody String despacharValeAgua(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numCorrVale = Util_Request.getLong(request, "numCorrVale");
      String codigoMedidor = Util_Request.getString(request, "codigoMedidor");
      Date fechaDespacho = Util_Request.getDate(request, "fechaDespacho");
      int volumenInicial = Util_Request.getInt(request, "volumenInicial");
      int volumenFinal = Util_Request.getInt(request, "volumenFinal");
      Date horaInicial = Util_Request.getHora(request, "horaInicial");
      Date horaFinal = Util_Request.getHora(request, "horaFinal");
      String observaciones = Util_Request.getString(request, "observaciones");
      String nombreConductor = Util_Request.getString(request, "nombreConductor");
      String dniConductor = Util_Request.getString(request, "dniConductor");
      String dniUsuarioDespachador = Util_Request.getString(request, "dniUsuarioDespachador");
      Boolean flagRegistroExterno =
          Boolean.TRUE.equals(Util_Request.getBoolean(request, "flagRegistroExterno"));
      delegateMAC.despacharValeAgua(numCorrVale, volumenInicial, volumenFinal, codigoMedidor,
          horaInicial, horaFinal, observaciones, nombreConductor, dniConductor, fechaDespacho,
          dniUsuarioDespachador, flagRegistroExterno);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setData("");
      respuesta.setMensaje("SE HA REGISTRADO EL DESPACHO DEL VALE");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("despacharValeAgua.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarInfoValeDespacho.htm")
  public @ResponseBody String buscarInfoValeDespacho(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numCorrVale = Util_Request.getLong(request, "numCorrVale");
      String dniUsuarioDespachador = Util_Request.getString(request, "dniUsuarioDespachador");
      InfoValeDespacho ivd = delegateMAC.buscarInfoValeDespacho(numCorrVale, dniUsuarioDespachador);
      long id_corr_vale = ivd.getIdCorrVale();
      String zonal = delegateMAC.buscarInfoZonal(id_corr_vale);
      ivd.setZonal(zonal);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setData(JSONSerializer.toJSON(ivd).toString());
      respuesta.setMensaje("VALE ENCONTRADO");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarInfoValeDespacho.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarInfoSolicitudEmisionVales.htm")
  public @ResponseBody String buscarInfoSolicitudEmisionVales(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numSolicitud = Util_Request.getLong(request, "numSolicitud");
      InfoSolicitudEmisionVales isva = delegateMAC.buscarInfoSolicitudVentaAgua(numSolicitud);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setData(JSONSerializer.toJSON(isva).toString());
      if (isva.isExisteSaldo()) {
        respuesta.setMensaje("SOLICITUD ENCONTRADA");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("SOLICITUD ENCONTRADA, YA SE EMITIERON TODOS LOS VALES POSIBLES.");
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarInfoSolicitudEmisionVales.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "getPrecioM3EnDistritoCategoria.htm")
  public @ResponseBody String getPrecioM3EnDistritoCategoria(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      int idProvincia = Util_Request.getInt(request, "idProvincia");
      int idDistrito = Util_Request.getInt(request, "idDistrito");
      long idCategoria = Util_Request.getLong(request, "idCategoria");

      BigDecimal decimal =
          delegateMAC.getPrecioM3EnDistritoCategoria(idProvincia, idDistrito, idCategoria);
      TbDistrito buscarDistrito = servicioListas.buscarDistrito(idProvincia, idDistrito);
      String localidad = buscarDistrito.getTbProvincia().getDescripcionProvincia() + " - "
          + buscarDistrito.getDescripcionDistrito();
      respuesta.setData(decimal.toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("EL PRECIO DEL M<sup>3</sup> PARA LA CATEGORIA "
          + Parametro.getCategoria(String.valueOf(idCategoria)).getDescripcion() + " EN "
          + localidad + " ES " + decimal);
    } catch (ExceptionAdministrarSolicitudes e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(e.toString());
      verlog.warn(e.toString(), e);
    } catch (ExceptionComercial e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(e.toString());
      verlog.warn(e.toString(), e);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "registrarEmisionVale.htm")
  public @ResponseBody String registrarEmisionVale(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      JSONArray jsonaVales = JSONArray.fromObject(Util_Request.getString(request, "listVales"));
      List<ObjetoRegistrarEmisionVales> listOrev = new ArrayList<ObjetoRegistrarEmisionVales>();
      for (int i = 0; i < jsonaVales.size(); i++) {
        JSONObject objVales = jsonaVales.getJSONObject(i);
        ObjetoRegistrarEmisionVales objetoRegistrarEmisionVales =
            (ObjetoRegistrarEmisionVales) JSONObject.toBean(objVales,
                getJsonConfigObjetoRegistrarEmisionVales());
        listOrev.add(objetoRegistrarEmisionVales);
      }
      // verlog.info("cantidad de vales --> " + listOrev.size());
      // verlog.info(" listOrev.get(0) >>>>>>>>>>> " + listOrev.get(0));
      delegateMAC.registrarEmisionVales(listOrev);
      respuesta.setData(listOrev.get(0).getIdCorrValesGenerados());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje(" SE HA REGISTRADO LA EMISION DE VALE SATISFACTORIAMENTE ");
    } catch (ExceptionAdministrarSolicitudes e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(e.toString());
      verlog.warn(e.toString(), e);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarDatosPozoADespachar.htm")
  public @ResponseBody String buscarDatosPozoADespachar(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long idCorrPozo = Util_Request.getLong(request, "idCorrPozo");
      TO_DatosDespachoAgua toDespachoAgua = delegateMAC.buscarDatosPozoADespachar(idCorrPozo);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje(
          "TIENE " + toDespachoAgua.getNumDespachos() + " DESPACHO(S) DE AGUA POR LIQUIDAR");
      respuesta.setData(JSONSerializer.toJSON(toDespachoAgua).toString());
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDatosPozoADespachar.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "liquidarDespachosDeAgua.htm")
  public @ResponseBody String liquidarDespachosDeAgua(ModelMap modelo, HttpServletRequest request,
      HttpServletResponse response) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long idCorrPozo = Util_Request.getLong(request, "idCorrPozo");
      String descPozo = Util_Request.getString(request, "descPozo");
      String dniDespachador = Util_Request.getString(request, "dniDespachador");
      String nombreDespachador = Util_Request.getString(request, "nombreDespachador");
      Integer lecturaInicial = Util_Request.getInt(request, "lecturaInicial");
      Integer lecturaFinal = Util_Request.getInt(request, "lecturaFinal");
      Map parametros = new HashMap();
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      parametros.put("v_idCorrPozo", idCorrPozo);
      parametros.put("v_descPozo", descPozo);
      parametros.put("v_dniDespachador", dniDespachador);
      parametros.put("v_nombreDespachador", nombreDespachador);
      parametros.put("v_lecturaInicial", lecturaInicial);
      parametros.put("v_lecturaFinal", lecturaFinal);
      visualizarReporteWeb("pdf", parametros, "Rep_Mac_LiquidacionDespachoAgua", request, response,
          "LIQUIDACION DESPACHO DE AGUA DEL POZO " + descPozo);
      TO_DatosDespachoAgua toDespachoAgua = delegateMAC.liquidarDespachosDeAgua(idCorrPozo);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("HA LIQUIDADO " + toDespachoAgua.getNumDespachos()
          + " DESPACHO(S) DE AGUA EN EL  " + toDespachoAgua.getDescPozo());
      respuesta.setData(JSONSerializer.toJSON(toDespachoAgua).toString());
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDatosPozoADespachar.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "registrarSolicitudServicioVentaAgua.htm")
  public @ResponseBody String registrarSolicitudServicioVentaAgua(
      @RequestParam(required = false) String objRegVtaAgua) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      JSONObject jsono = JSONObject.fromObject(objRegVtaAgua, JSON_Util.getJsonConfigMayus());
      ObjetoRegistrarSolicitudVentaAgua orsva = (ObjetoRegistrarSolicitudVentaAgua) JSONObject
          .toBean(jsono, getJsonConfigObjetoRegistrarVentaAgua());
      TbSolicitudDatosComplementariosPK pkSolCompl = new TbSolicitudDatosComplementariosPK();
      pkSolCompl.setIdTipoComplementoSolicitudT(
          Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal());
      orsva.getTbSolicitudDatosComplementariosSolicititante()
          .setTbSolicitudDatosComplementariosPK(pkSolCompl);
      pkSolCompl = new TbSolicitudDatosComplementariosPK();
      pkSolCompl
          .setIdTipoComplementoSolicitudT(Parametro.IdTipoComplementoSolicitudT_PREDIO.getVal());
      orsva.getTbSolicitudDatosComplementariosPredio()
          .setTbSolicitudDatosComplementariosPK(pkSolCompl);
      delegateMAC.registrarSolicitudServicioVentaAgua(orsva);
      respuesta.setId(TO_Respuesta.EXITO);
      TbReciboColateral rc = orsva.getTbReciboColateralGenerada();
      TbSolicitudServicio tbSolicitudServicioGenerada = orsva.getTbSolicitudServicioGenerada();
      String data = String.valueOf(tbSolicitudServicioGenerada.getNumSolicitud());
      if (rc != null) {
        data += "&&&" + rc.getReccolSerie() + "-" + rc.getReccolCodigo() + "-"
            + rc.getReccolVerificacion();
      }
      respuesta.setData(data);
      respuesta.setMensaje("LA SOLICITUD HA SIDO REGISTRADA CORRECTAMENTE, N&deg; DE SOLICITUD "
          + tbSolicitudServicioGenerada.getNumSolicitud());
    } catch (ExceptionComercial e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(e.toString());
      verlog.warn(e.toString(), e);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  private JsonConfig getJsonConfigObjetoRegistrarVentaAgua() {
    JsonConfig jsonConfig = new JsonConfig();
    jsonConfig.setRootClass(ObjetoRegistrarSolicitudVentaAgua.class);
    Map<String, Class> classMap = new HashMap<String, Class>();
    classMap.put("toCisterna", TO_CisternaPlacas.class);
    classMap.put("toChofer", TO_ChoferCisterna.class);
    classMap.put("tbSolicitudServicioGenerada", TbSolicitudServicio.class);
    classMap.put("tbSolicitudDatosComplementariosSolicititante",
        TbSolicitudDatosComplementarios.class);
    classMap.put("tbSolicitudDatosComplementariosPredio", TbSolicitudDatosComplementarios.class);
    jsonConfig.setClassMap(classMap);
    return jsonConfig;
  }

  private void llenarListaSolicitudServiciosSolicitados(
      final List<TbSolicitudServiciosSolicitados> listSolicitudServiciosSolicitados,
      List<ServicioSolicitado> listaServicios, DatosSolicitudRecepcion datosSolicitud) {
    for (ServicioSolicitado serviciosSolicitados : listaServicios) {
      BigDecimal precioOrg = serviciosSolicitados.getCosto();
      BigDecimal precioNuevo = serviciosSolicitados.getCosto();
      double cantidad = serviciosSolicitados.getCantidad();
      TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados =
          new TbSolicitudServiciosSolicitados();
      if (datosSolicitud.getOficioNumero() != null && datosSolicitud.getOficioNumero() > 0) {
        precioNuevo = precioOrg;
      } else {
        precioNuevo = precioOrg.multiply(new BigDecimal(cantidad));
      }
      tbSolicitudServiciosSolicitados.setPrecio(precioNuevo.setScale(2, RoundingMode.HALF_EVEN));
      TbSolicitudServiciosSolicitadosPK tbSolicitudServiciosSolicitadosPK =
          new TbSolicitudServiciosSolicitadosPK();
      tbSolicitudServiciosSolicitadosPK.setNumServicio(serviciosSolicitados.getNumServicio());
      tbSolicitudServiciosSolicitados
          .setTbSolicitudServiciosSolicitadosPK(tbSolicitudServiciosSolicitadosPK);
      tbSolicitudServiciosSolicitados.setCantidad(serviciosSolicitados.getCantidad());
      tbSolicitudServiciosSolicitados
          .setTbServicio(new TbServicio(serviciosSolicitados.getNumServicio()));
      listSolicitudServiciosSolicitados.add(tbSolicitudServiciosSolicitados);
      if (serviciosSolicitados.getListaActividades() != null
          && !serviciosSolicitados.getListaActividades().isEmpty()) {
        llenarListaSolicitudServiciosSolicitados(listSolicitudServiciosSolicitados,
            serviciosSolicitados.getListaActividades(), datosSolicitud);
      }
    }
  }

  // private HashMap<ServicioSolicitado, List<ServicioSolicitado>>
  // obtenerMapSolicitudServiciosSolicitados(DatosSolicitudRecepcion datosSolicitud) {
  //
  // HashMap<ServicioSolicitado, List<ServicioSolicitado>> mapa = new HashMap<ServicioSolicitado,
  // List<ServicioSolicitado>>();
  // ArrayList<ServicioSolicitado> listaServicios = datosSolicitud.getListaServicios();
  // for (ServicioSolicitado servicioSolicitado : listaServicios) {
  // verlog.debug(Arrays.toString(servicioSolicitado.getListaActividades().toArray()));
  // mapa.put(servicioSolicitado, servicioSolicitado.getListaActividades());
  // }
  //
  // verlog.debug(Arrays.toString(mapa.keySet().toArray()));
  //// for (ServicioSolicitado serviciosSolicitados : listaServicios) {
  //// BigDecimal precioOrg = serviciosSolicitados.getCosto();
  //// BigDecimal precioNuevo = serviciosSolicitados.getCosto();
  //// int cantidad = serviciosSolicitados.getCantidad();
  //// TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados = new
  // TbSolicitudServiciosSolicitados();
  //// if (datosSolicitud.getOficioNumero() != null && datosSolicitud.getOficioNumero() > 0) {
  //// precioNuevo = precioOrg;
  //// } else {
  //// precioNuevo = precioOrg.multiply(new BigDecimal(cantidad));
  //// }
  //// tbSolicitudServiciosSolicitados.setPrecio(precioNuevo.setScale(2, RoundingMode.HALF_EVEN));
  //// TbSolicitudServiciosSolicitadosPK tbSolicitudServiciosSolicitadosPK = new
  // TbSolicitudServiciosSolicitadosPK();
  //// tbSolicitudServiciosSolicitadosPK.setNumServicio(serviciosSolicitados.getNumServicio());
  //// tbSolicitudServiciosSolicitados.setTbSolicitudServiciosSolicitadosPK(tbSolicitudServiciosSolicitadosPK);
  //// tbSolicitudServiciosSolicitados.setCantidad(serviciosSolicitados.getCantidad());
  //// tbSolicitudServiciosSolicitados.setTbServicio(new
  // TbServicio(serviciosSolicitados.getNumServicio()));
  //// listSolicitudServiciosSolicitados.add(tbSolicitudServiciosSolicitados);
  //// if (serviciosSolicitados.getListaActividades() != null &&
  // !serviciosSolicitados.getListaActividades().isEmpty()) {
  //// llenarListaSolicitudServiciosSolicitados(listSolicitudServiciosSolicitados,
  // serviciosSolicitados.getListaActividades(), datosSolicitud);
  //// }
  //// }
  //
  // return mapa;
  // }
  private TbSolicitudDatosComplementarios getTbSolicitudDatosComplementariosFromDatosComplementario(
      DatosComplementarios dc) {
    TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios =
        new TbSolicitudDatosComplementarios();
    String nombreCompletoCliente =
        Funciones.getNombreCompleto(dc.getNombre(), dc.getApePat(), dc.getApeMat());
    TbSolicitudDatosComplementariosPK pk = new TbSolicitudDatosComplementariosPK();
    pk.setIdTipoComplementoSolicitudT(dc.getTipoComp());
    tbSolicitudDatosComplementarios.setIdTipoDocumentoT(dc.getTipoDoc());
    tbSolicitudDatosComplementarios.setCodigoCliente(dc.getCodigo());
    tbSolicitudDatosComplementarios.setNombre(dc.getNombre());
    tbSolicitudDatosComplementarios.setApellidoPaterno(dc.getApePat());
    tbSolicitudDatosComplementarios.setApellidoMaterno(dc.getApeMat());
    tbSolicitudDatosComplementarios.setCelular(dc.getTelcel());
    tbSolicitudDatosComplementarios.setDireccion(dc.getDir());
    tbSolicitudDatosComplementarios.setEmail(dc.getEmail());
    tbSolicitudDatosComplementarios.setIdDistrito(dc.getDist());
    tbSolicitudDatosComplementarios.setIdProvincia(dc.getProv());
    tbSolicitudDatosComplementarios.setIdTipoEdificacionT(dc.getEdif());
    tbSolicitudDatosComplementarios.setIdTipoUsoT(dc.getTipoUso());
    tbSolicitudDatosComplementarios.setJuntaPropietarios(dc.getJuntaPropietarios());
    tbSolicitudDatosComplementarios.setLote(dc.getLote());
    tbSolicitudDatosComplementarios.setManzana(dc.getMzn());
    tbSolicitudDatosComplementarios.setNombreCompletoCliente(nombreCompletoCliente);
    tbSolicitudDatosComplementarios.setNroMunicipal(dc.getNumMun());
    tbSolicitudDatosComplementarios.setNumVia(dc.getNumVia());
    tbSolicitudDatosComplementarios.setNumZona(dc.getNumZona());
    tbSolicitudDatosComplementarios.setPredioFormal(dc.getPredioFormal());
    tbSolicitudDatosComplementarios.setPredioInscritoSunarp(dc.getInscritoSunarp());
    tbSolicitudDatosComplementarios.setPropiedadHorizontal(dc.getPropiedadHorizontal());
    tbSolicitudDatosComplementarios.setReferencia(dc.getRef());
    tbSolicitudDatosComplementarios.setTbSolicitudDatosComplementariosPK(pk);
    tbSolicitudDatosComplementarios.setTbSolicitudServicio(null);
    tbSolicitudDatosComplementarios.setTelefono(dc.getTelfijo());
    tbSolicitudDatosComplementarios.setUnidadGranConsumo(dc.getUnidadGranConsumo());
    tbSolicitudDatosComplementarios.setUnidadInmobiliaria(dc.getUnidadInmobiliaria());
    tbSolicitudDatosComplementarios.setIdConexionEspecial(dc.getIdConexionEspecial());
    tbSolicitudDatosComplementarios.setIdTipoServicioPredio(dc.getIdTipoServicioPredio());
    tbSolicitudDatosComplementarios.setIdSituacionPredio(dc.getIdSituacionPredio());
    tbSolicitudDatosComplementarios.setDescOtroSituacionPredio(dc.getDescOtroSituacionPredio());
    tbSolicitudDatosComplementarios.setFlagVigenciaConexion(dc.getFlagVigenciaConexion());
    tbSolicitudDatosComplementarios.setMesesVigenciaConexion(dc.getMesesVigenciaConexion());
    tbSolicitudDatosComplementarios.setNumMedidorInstalado(dc.getNumMedidorInstalado());
    return tbSolicitudDatosComplementarios;
  }

  private List<TbSolicitudDatosComplementarios> getListaTbSolicitudDatosComplementariosFromDatosComplementario(
      DatosComplementarios... dc) {
    List<TbSolicitudDatosComplementarios> lista = new ArrayList<TbSolicitudDatosComplementarios>();
    for (DatosComplementarios datosComplementario : dc) {
      if (datosComplementario != null) {
        lista.add(getTbSolicitudDatosComplementariosFromDatosComplementario(datosComplementario));
      }
    }
    return lista;
  }

  private JsonConfig getJsonConfigSolicitudServicio() {
    JsonConfig jsonConfig = new JsonConfig();
    jsonConfig.setRootClass(DatosSolicitudRecepcion.class);
    Map<String, Class> classMap = new HashMap<String, Class>();
    classMap.put("datosComplementariosSolicitante", DatosComplementarios.class);
    classMap.put("datosComplementariosRepresentante", DatosComplementarios.class);
    classMap.put("datosComplementariosPredio", DatosComplementarios.class);
    classMap.put("listaDocumentosAdjuntos", DatosAdjuntosSolicitud.class);
    classMap.put("listaServicios", ServicioSolicitado.class);
    classMap.put("listaActividades", ServicioSolicitado.class);
    classMap.put("listaTiposUso", ServicioSolicitadoTipoUso.class);
    classMap.put("solicitudRecuperoConsumoIndebido", SolicitudRecuperoConsumoIndebido.class);
    classMap.put("solicitudConvenio", SolicitudConvenio.class);
    jsonConfig.setClassMap(classMap);
    return jsonConfig;
  }

  private TbSolicitudServicio getTbSolicitudServicioParaRegistro(
      DatosSolicitudRecepcion datosSolicitud) throws Exception {
    TbSolicitudServicio tbSolicitudServicio = new TbSolicitudServicio();
    tbSolicitudServicio.setIdProvincia(datosSolicitud.getIdProvincia());
    tbSolicitudServicio.setIdDistrito(datosSolicitud.getIdDistrito());
    tbSolicitudServicio.setIdTipoSolicitanteT(datosSolicitud.getIdTipoSolicitanteT());
    if (datosSolicitud.getNumInscripcion() != null)
      tbSolicitudServicio.setTbSuministro(
          this.delegateCatastro.buscarSuministro_E(datosSolicitud.getNumInscripcion()));
    tbSolicitudServicio.setIdAreaSiguienteT(datosSolicitud.getAreaDerivar());
    tbSolicitudServicio.setObservacion(datosSolicitud.getObservacion());
    tbSolicitudServicio.setNumPredio(datosSolicitud.getNumPredio());
    tbSolicitudServicio.setIdTipoServicioT(datosSolicitud.getIdTipoServicioT());
    tbSolicitudServicio.setFecha(datosSolicitud.getFechaRecepcion());
    tbSolicitudServicio.setIdEstadoPagoT(Parametro.IdEstadoPagoSolicitudT_SIN_PAGO.getInt());
    tbSolicitudServicio.setIdMedidor(datosSolicitud.getIdMedidor());
    tbSolicitudServicio.setImporte(null);
    tbSolicitudServicio.setIgv(null);
    tbSolicitudServicio.setTotal(null);
    tbSolicitudServicio.setRedondeo(null);
    tbSolicitudServicio.setFechaSeguimientoUlt(datosSolicitud.getFechaRecepcion());
    tbSolicitudServicio.setIdEstadoAtencionT(datosSolicitud.getIdEstadoAtencionT());
    tbSolicitudServicio.setIdCategoria(datosSolicitud.getIdCategoria());
    tbSolicitudServicio.setIdCoaguaDiametroT(datosSolicitud.getIdCoaguaDiametroT());
    tbSolicitudServicio.setIdCodesaDiametroT(datosSolicitud.getIdCodesaDiametroT());
    tbSolicitudServicio.setIdUsuario(datosSolicitud.getIdUsuarioRecepcion());
    tbSolicitudServicio.setIdTipoPlataformaT(datosSolicitud.getIdUsuarioRecepcion()
        .equals(Parametro.idUsuarioSistema_USUARIO_WEB.getVal())
            ? Parametro.idTipoPlataformaT_PAGINA_WEB.getInt()
            : Parametro.idTipoPlataformaT_SISGECO.getInt());
    tbSolicitudServicio.setIdCorrUVM(datosSolicitud.getIdCorrUVM());
    tbSolicitudServicio.setMontoUVM(datosSolicitud.getMontoUVM());
    tbSolicitudServicio.setFlagGeneroFacturaElectronica(datosSolicitud.getFlagFactura());
    return tbSolicitudServicio;
  }

  private String getEstablecimientoDesdeSolicitud(DatosSolicitudRecepcion datosSolicitud) {
    String establecimiento = "";
    if (Parametro.IdTipoDocumentoT_RUC
        .compare(datosSolicitud.getDatosComplementariosSolicitante().getTipoDoc())) {
      if (datosSolicitud.getDatosComplementariosSolicitante().getEstablecimiento() != null
          && !datosSolicitud.getDatosComplementariosSolicitante().getEstablecimiento().isEmpty()) {
        establecimiento = datosSolicitud.getDatosComplementariosSolicitante().getEstablecimiento();
      } else {
        establecimiento = datosSolicitud.getDatosComplementariosSolicitante().getNombre();
      }
    }
    return establecimiento;
  }

  @RequestMapping(value = "obtenerSolServFromSolAnterior.htm")
  public @ResponseBody String obtenerSolServFromSolAnterior(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
      TO_SolicitudAnterior solicitudAnterior = delegateMAC.buscarTO_SolicitudAnterior(numSolicitud);
      if (solicitudAnterior != null) {
        respuesta.setId(TO_Respuesta.EXITO);
        JsonConfig x = new JsonConfig();
        JSON_Util.registrarValorPorDefecto(x, Integer.class, "");
        respuesta.setData(JSONSerializer.toJSON(solicitudAnterior, x).toString());
        respuesta.setMensaje("SE ENCONTR&Oacute; SOLICITUD ANTERIOR");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("NO SE ENCONTR&Oacute; SOLICITUD ANTERIOR");
      }
    } catch (ExceptionComercial ec) {
      respuesta.setMensaje(ec.toString());
      respuesta.setId(TO_Respuesta.FRACASO);
      verlog.warn(ec.toString());
    } catch (Exception ex) {
      respuesta.setMensaje(ex.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn(ex.toString());
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "registrarSolicitudServicioCambioTitular.htm")
  public @ResponseBody String registrarSolicitudServicioCambioTitular(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    JSONObject jsono;
    DatosSolicitudRecepcion datosSolicitud = new DatosSolicitudRecepcion();
    try {
      jsono = JSONObject.fromObject(Util_Request.getString(request, "datos"),
          JSON_Util.getJsonConfigMayus());
      datosSolicitud =
          (DatosSolicitudRecepcion) JSONObject.toBean(jsono, getJsonConfigSolicitudServicio());
      datosSolicitud.setFechaVencimiento(Calendar.getInstance().getTime());
      datosSolicitud.setFechaRecepcion(Calendar.getInstance().getTime());
      datosSolicitud.setIdUsuarioRecepcion(
          ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal())
              .getUsername().toUpperCase());
      datosSolicitud.setIdEstadoAtencionT(datosSolicitud.isDocumentosCompletos()
          ? Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.getVal()
          : Parametro.IdEstadoAtencionSolicitudT_ESPERA_DOCUMENTOS.getVal());

      List<DatosAdjuntosSolicitud> listaDocumentosAdjuntos =
          datosSolicitud.getListaDocumentosAdjuntos();
      List<TbSolicitudDatosComplementarios> listaTbSolicitudDatosComplementarioses =
          getListaTbSolicitudDatosComplementariosFromDatosComplementario(
              datosSolicitud.getDatosComplementariosSolicitante(),
              datosSolicitud.getDatosComplementariosRepresentante(),
              datosSolicitud.getDatosComplementariosPredio());

      String establecimiento = getEstablecimientoDesdeSolicitud(datosSolicitud);

      TbSolicitudServicio tbSolicitudServicio = getTbSolicitudServicioParaRegistro(datosSolicitud);
      if (datosSolicitud.getNumInscripcion() != null) {
        tbSolicitudServicio.setTbSuministro(new TbSuministro(datosSolicitud.getNumInscripcion()));
      }
      tbSolicitudServicio.setFlagD4(listaTbSolicitudDatosComplementarioses
          .size() == Parametro.IdTipoComplementoSolicitudT_PREDIO.getInt());

      ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio =
          new ObjetoRegistrarSolicitudServicio();
      objetoRegistrarSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
      objetoRegistrarSolicitudServicio.setFecha_vencimiento(datosSolicitud.getFechaVencimiento());
      objetoRegistrarSolicitudServicio.setListaServicioSolicitados(null);
      objetoRegistrarSolicitudServicio.setListaServicioTipoUso(null);
      objetoRegistrarSolicitudServicio
          .setTbSolicitudDatosComplementarioses(listaTbSolicitudDatosComplementarioses);
      objetoRegistrarSolicitudServicio.setEstablecimiento(establecimiento);
      objetoRegistrarSolicitudServicio.setAreaDerivar(datosSolicitud.getAreaDerivar());
      objetoRegistrarSolicitudServicio.setOficioNumero(null);
      objetoRegistrarSolicitudServicio.setOficioAnio(0);
      objetoRegistrarSolicitudServicio.setListaDocumentosAdjuntos(listaDocumentosAdjuntos);
      delegateMAC.registrarSolicitudServicioCambioTitular(objetoRegistrarSolicitudServicio);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setData("" + tbSolicitudServicio.getNumSolicitud());
      respuesta.setMensaje("LA SOLICITUD HA SIDO REGISTRADA CORRECTAMENTE, NÚMERO DE SOLICITUD "
          + tbSolicitudServicio.getNumSolicitud());
    } catch (ExceptionAdministrarSolicitudes e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(e.toString());
      verlog.warn(e.toString(), e);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "registrarSolicitudServicioFact.htm")
  public @ResponseBody String registrarSolicitudServicioFact(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    JSONObject jsono;
    DatosSolicitudRecepcion datosSolicitud;
    try {
      jsono = JSONObject.fromObject(Util_Request.getString(request, "datos"),
          JSON_Util.getJsonConfigMayus());
      datosSolicitud =
          (DatosSolicitudRecepcion) JSONObject.toBean(jsono, getJsonConfigSolicitudServicio());
      datosSolicitud.setFechaVencimiento(Calendar.getInstance().getTime());
      datosSolicitud.setFechaRecepcion(Calendar.getInstance().getTime());
      datosSolicitud.setIdUsuarioRecepcion(
          ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal())
              .getUsername().toUpperCase());
      datosSolicitud.setIdEstadoAtencionT(datosSolicitud.isDocumentosCompletos()
          ? Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.getVal()
          : Parametro.IdEstadoAtencionSolicitudT_ESPERA_DOCUMENTOS.getVal());

      List<DatosAdjuntosSolicitud> listaDocumentosAdjuntos =
          datosSolicitud.getListaDocumentosAdjuntos();
      List<TbSolicitudDatosComplementarios> listaTbSolicitudDatosComplementarioses =
          getListaTbSolicitudDatosComplementariosFromDatosComplementario(
              datosSolicitud.getDatosComplementariosSolicitante(),
              datosSolicitud.getDatosComplementariosRepresentante(),
              datosSolicitud.getDatosComplementariosPredio());

      String establecimiento = getEstablecimientoDesdeSolicitud(datosSolicitud);

      TbSolicitudServicio tbSolicitudServicio = getTbSolicitudServicioParaRegistro(datosSolicitud);
      if (datosSolicitud.getNumInscripcion() != null) {
        tbSolicitudServicio.setTbSuministro(new TbSuministro(datosSolicitud.getNumInscripcion()));
      }
      tbSolicitudServicio.setFlagD4(listaTbSolicitudDatosComplementarioses
          .size() == Parametro.IdTipoComplementoSolicitudT_PREDIO.getInt());
      tbSolicitudServicio.setFlagIndependizacion(datosSolicitud.getFlagIndependizacion());
      ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio =
          new ObjetoRegistrarSolicitudServicio();
      objetoRegistrarSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
      objetoRegistrarSolicitudServicio.setFecha_vencimiento(datosSolicitud.getFechaVencimiento());
      objetoRegistrarSolicitudServicio
          .setListaServicioSolicitados(datosSolicitud.getListaServicios());
      objetoRegistrarSolicitudServicio
          .setTbSolicitudDatosComplementarioses(listaTbSolicitudDatosComplementarioses);
      objetoRegistrarSolicitudServicio.setEstablecimiento(establecimiento);
      objetoRegistrarSolicitudServicio.setAreaDerivar(datosSolicitud.getAreaDerivar());
      objetoRegistrarSolicitudServicio.setOficioNumero(datosSolicitud.getOficioNumero());
      objetoRegistrarSolicitudServicio.setOficioAnio(datosSolicitud.getOficioAnio());
      objetoRegistrarSolicitudServicio.setListaDocumentosAdjuntos(listaDocumentosAdjuntos);
      objetoRegistrarSolicitudServicio.setListaServicioTipoUso(datosSolicitud.getListaTiposUso());

      delegateMAC.registrarSolicitudServicioFact(objetoRegistrarSolicitudServicio);
      // if (b) {
      boolean requirioPago = Parametro.IdEstadoPagoSolicitudT_EMITIDA
          .getInt() == objetoRegistrarSolicitudServicio.getTbSolicitudServicio().getIdEstadoPagoT();
      respuesta.setId(TO_Respuesta.EXITO);
      JSONObject flagrec = new JSONObject();
      flagrec.put("numSolicitud", tbSolicitudServicio.getNumSolicitud());
      flagrec.put("generaRecibo", requirioPago && datosSolicitud.isDocumentosCompletos());
      respuesta.setData(JSONSerializer.toJSON(flagrec).toString());
      respuesta.setMensaje("LA SOLICITUD HA SIDO REGISTRADA CORRECTAMENTE, NÚMERO DE SOLICITUD "
          + tbSolicitudServicio.getNumSolicitud() + ". "
          + ((objetoRegistrarSolicitudServicio.getMensaje() == null) ? ""
              : objetoRegistrarSolicitudServicio.getMensaje()));
      // }
    } catch (ExceptionComercial e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "registrarSolicitudServicioColateral.htm")
  public @ResponseBody String registrarSolicitudServicioColateral(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      JSONObject jsono = JSONObject.fromObject(Util_Request.getString(request, "datos"),
          JSON_Util.getJsonConfigMayus());
      DatosSolicitudRecepcion datosSolicitud =
          (DatosSolicitudRecepcion) JSONObject.toBean(jsono, getJsonConfigSolicitudServicio());
      datosSolicitud.setFechaVencimiento(Calendar.getInstance().getTime());
      datosSolicitud.setFechaRecepcion(Calendar.getInstance().getTime());
      datosSolicitud.setIdUsuarioRecepcion(
          ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal())
              .getUsername().toUpperCase());
      datosSolicitud.setIdEstadoAtencionT(datosSolicitud.isDocumentosCompletos()
          ? Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.getVal()
          : Parametro.IdEstadoAtencionSolicitudT_ESPERA_DOCUMENTOS.getVal());

      List<DatosAdjuntosSolicitud> listaDocumentosAdjuntos =
          datosSolicitud.getListaDocumentosAdjuntos();
      List<TbSolicitudDatosComplementarios> listaTbSolicitudDatosComplementarioses =
          getListaTbSolicitudDatosComplementariosFromDatosComplementario(
              datosSolicitud.getDatosComplementariosSolicitante(),
              datosSolicitud.getDatosComplementariosRepresentante(),
              datosSolicitud.getDatosComplementariosPredio());

      String establecimiento = getEstablecimientoDesdeSolicitud(datosSolicitud);

      TbSolicitudServicio tbSolicitudServicio = getTbSolicitudServicioParaRegistro(datosSolicitud);
      tbSolicitudServicio.setFlagD4(listaTbSolicitudDatosComplementarioses
          .size() == Parametro.IdTipoComplementoSolicitudT_PREDIO.getInt());

      ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio =
          new ObjetoRegistrarSolicitudServicio();
      objetoRegistrarSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
      objetoRegistrarSolicitudServicio.setFecha_vencimiento(datosSolicitud.getFechaVencimiento());
      objetoRegistrarSolicitudServicio
          .setListaServicioSolicitados(datosSolicitud.getListaServicios());
      objetoRegistrarSolicitudServicio
          .setTbSolicitudDatosComplementarioses(listaTbSolicitudDatosComplementarioses);
      objetoRegistrarSolicitudServicio.setEstablecimiento(establecimiento);
      objetoRegistrarSolicitudServicio.setAreaDerivar(datosSolicitud.getAreaDerivar());
      objetoRegistrarSolicitudServicio.setListaDocumentosAdjuntos(listaDocumentosAdjuntos);
      objetoRegistrarSolicitudServicio.setListaServicioTipoUso(datosSolicitud.getListaTiposUso()); // nuevo

      delegateMAC.registrarSolicitudServicioColateral(objetoRegistrarSolicitudServicio);
      // if (b) {
      boolean requirioPago = Parametro.IdEstadoPagoSolicitudT_EMITIDA
          .getInt() == objetoRegistrarSolicitudServicio.getTbSolicitudServicio().getIdEstadoPagoT();
      respuesta.setId(TO_Respuesta.EXITO);
      JSONObject flagrec = new JSONObject();
      flagrec.put("numSolicitud", tbSolicitudServicio.getNumSolicitud());
      flagrec.put("generaRecibo", requirioPago && datosSolicitud.isDocumentosCompletos());
      respuesta.setData(JSONSerializer.toJSON(flagrec).toString());
      respuesta.setMensaje("LA SOLICITUD HA SIDO REGISTRADA CORRECTAMENTE, NÚMERO DE SOLICITUD "
          + tbSolicitudServicio.getNumSolicitud() + ". "
          + ((objetoRegistrarSolicitudServicio.getMensaje() == null) ? ""
              : objetoRegistrarSolicitudServicio.getMensaje()));
      // }
    } catch (ExceptionComercial e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  private String getObservacionConCosto(String observacion, Long idBase) {
    String base = "BASE Nro " + idBase;
    String sep = " - ";
    if (observacion == null || observacion.isEmpty()) {
      observacion = base;
    } else {
      observacion = observacion + sep + base;
    }

    int lb = base.length();
    int lo = observacion.length();
    int ls = sep.length();
    int lm = 400;

    if (lo > lm) {
      observacion = observacion.substring(0, lm - (lb + ls));
      observacion = observacion + sep + base;
    }
    return observacion;
  }

  @RequestMapping(value = "registrarSolicitudServicioSinCosto.htm")
  public @ResponseBody String registrarSolicitudServicioSinCosto(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      JSONObject jsono = JSONObject.fromObject(Util_Request.getString(request, "datos"),
          JSON_Util.getJsonConfigMayus());
      DatosSolicitudRecepcion datosSolicitud =
          (DatosSolicitudRecepcion) JSONObject.toBean(jsono, getJsonConfigSolicitudServicio());
      datosSolicitud.setFechaVencimiento(Calendar.getInstance().getTime());
      datosSolicitud.setFechaRecepcion(Calendar.getInstance().getTime());
      datosSolicitud.setIdUsuarioRecepcion(
          ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal())
              .getUsername().toUpperCase());
      datosSolicitud
          .setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.getVal());

      List<DatosAdjuntosSolicitud> listaDocumentosAdjuntos =
          datosSolicitud.getListaDocumentosAdjuntos();
      List<TbSolicitudDatosComplementarios> listaTbSolicitudDatosComplementarioses =
          getListaTbSolicitudDatosComplementariosFromDatosComplementario(
              datosSolicitud.getDatosComplementariosSolicitante(),
              datosSolicitud.getDatosComplementariosRepresentante(),
              datosSolicitud.getDatosComplementariosPredio());
      String establecimiento = getEstablecimientoDesdeSolicitud(datosSolicitud);
      TbSolicitudServicio tbSolicitudServicio = getTbSolicitudServicioParaRegistro(datosSolicitud);
      tbSolicitudServicio.setIdEstadoPagoT(Parametro.IdEstadoPagoSolicitudT_SIN_PAGO.getInt());
      tbSolicitudServicio.setFlagD4(Boolean.FALSE);

      ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio =
          new ObjetoRegistrarSolicitudServicio();
      objetoRegistrarSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
      objetoRegistrarSolicitudServicio.setFecha_vencimiento(datosSolicitud.getFechaVencimiento());
      objetoRegistrarSolicitudServicio
          .setListaServicioSolicitados(datosSolicitud.getListaServicios());
      objetoRegistrarSolicitudServicio
          .setTbSolicitudDatosComplementarioses(listaTbSolicitudDatosComplementarioses);
      objetoRegistrarSolicitudServicio.setEstablecimiento(establecimiento);
      objetoRegistrarSolicitudServicio.setAreaDerivar(datosSolicitud.getAreaDerivar());
      objetoRegistrarSolicitudServicio.setListaDocumentosAdjuntos(listaDocumentosAdjuntos);

      for (ServicioSolicitado servicioSolicitado : datosSolicitud.getListaServicios()) {
        if (datosSolicitud.isComplementarios()) {
          String numServicio = "" + servicioSolicitado.getNumServicio();
          Parametro par = Parametro.getServicioComplementarioSolicitudServicio(numServicio);
          if (par != null) {
            switch (par) {
              case SERVICIO_DENUNCIA_ROBO_MEDIDOR_AGUA:
                TbMedidoresRobados tbMedidorRobado = new TbMedidoresRobados();
                tbMedidorRobado.setIdMedidor(datosSolicitud.getIdMedidorRobado());
                tbMedidorRobado.setFechaReporteRobado(datosSolicitud.getFechaRobado());
                objetoRegistrarSolicitudServicio.setTbMedidorRobado(tbMedidorRobado);
                break;
            }
          }
        }
      }
      delegateMAC.registrarSolicitudServicioSinCosto(objetoRegistrarSolicitudServicio);
      respuesta.setId(TO_Respuesta.EXITO);
      JSONObject flagrec = new JSONObject();
      flagrec.put("numSolicitud", tbSolicitudServicio.getNumSolicitud());
      respuesta.setData(JSONSerializer.toJSON(flagrec).toString());
      respuesta.setMensaje(
          "LA SOLICITUD SIN COSTO HA SIDO REGISTRADA CORRECTAMENTE, NÚMERO DE SOLICITUD "
              + tbSolicitudServicio.getNumSolicitud() + ". ");
    } catch (ExceptionAdministrarSolicitudes e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  private void verificarListaDocumentosAdjuntos(
      List<DatosAdjuntosSolicitud> listaDocumentosAdjuntos) {
    for (DatosAdjuntosSolicitud da : listaDocumentosAdjuntos) {
      if (da.getNumero() == null || da.getNumero().trim().isEmpty()) {
        throw new ExceptionComercial("EL CAMPO NUMERO DE DOCUMENTO ADJUNTO NO DEBE ESTAR VACIO");
      } else {
        da.setNumero(da.getNumero().trim().toUpperCase());
      }
      if (da.getLugar() == null || da.getLugar().trim().isEmpty()) {
        da.setLugar(null);
      } else {
        da.setLugar(da.getLugar().trim().toUpperCase());
      }
      if (da.getFecha() == null || da.getFecha().trim().isEmpty()) {
        da.setFecha(null);
      } else {
        da.setFecha(da.getFecha().trim().toUpperCase());
      }
    }
  }

  @RequestMapping(value = "registrarCisterna.htm")
  public @ResponseBody String registrarCisterna(
      @RequestParam(required = false, defaultValue = "") Boolean esNuevo,
      @RequestParam(required = false, defaultValue = "") String toCisterna)
      throws ServletRequestBindingException {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      TbCisternaPlacas tbCisternaPlacas;
      JSONObject jsono = JSONObject.fromObject(toCisterna, JSON_Util.getJsonConfigMayus());
      TO_CisternaPlacas cisterna =
          (TO_CisternaPlacas) JSONObject.toBean(jsono, TO_CisternaPlacas.class);
      if (esNuevo) {
        tbCisternaPlacas = delegateMAC.registrarTbCisternaPlacas(cisterna);
        respuesta.setMensaje("SE HA REGISTRADO SATISFACTORIAMENTE LA CISTERNA DE PLACA "
            + tbCisternaPlacas.getNumeroPlaca());
      } else {
        tbCisternaPlacas = delegateMAC.actualizarTbCisternaPlacas(cisterna);
        respuesta.setMensaje("SE HA ACTUALIZADO SATISFACTORIAMENTE LA CISTERNA DE PLACA "
            + tbCisternaPlacas.getNumeroPlaca());
      }
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.getMessage());
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "obtenerServicios.htm")
  public @ResponseBody String obtenerServicios(ModelMap modelo, HttpServletRequest request)
      throws ServletRequestBindingException {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      List<TbServicio> servicios = delegateMAC.buscarServiciosClaseColateral();
      JSONArray jsona = new JSONArray();
      for (TbServicio tbServicio : servicios) {
        TO_Servicio tos = new TO_Servicio(tbServicio);
        JSONObject jsono = (JSONObject) JSONSerializer.toJSON(tos);
        jsona.add(jsono);
      }
      respuesta.setData(JSONSerializer.toJSON(jsona).toString());
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "obtenerServiciosFactibilidad.htm")
  public @ResponseBody String obtenerServiciosFactibilidad(ModelMap modelo,
      HttpServletRequest request) throws ServletRequestBindingException {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      List<TbServicio> servicios = delegateMAC.buscarServiciosFactibilidad();
      JSONArray jsona = new JSONArray();
      for (TbServicio tbServicio : servicios) {
        TO_Servicio tos = new TO_Servicio(tbServicio);
        JSONObject jsono = (JSONObject) JSONSerializer.toJSON(tos);
        jsona.add(jsono);
      }
      respuesta.setData(JSONSerializer.toJSON(jsona).toString());
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "obtenerServiciosColaterales.htm")
  public @ResponseBody String obtenerServiciosColaterales(ModelMap modelo,
      HttpServletRequest request) throws ServletRequestBindingException {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      List<TbServicio> servicios = delegateMAC.buscarServiciosClaseColateral();
      JSONArray jsona = new JSONArray();
      for (TbServicio tbServicio : servicios) {
        TO_Servicio tos = new TO_Servicio(tbServicio);
        JSONObject jsono = (JSONObject) JSONSerializer.toJSON(tos);
        jsona.add(jsono);
      }
      respuesta.setData(JSONSerializer.toJSON(jsona).toString());
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "obtenerActividadesPorServicio.htm")
  public @ResponseBody String obtenerActividadesPorServicio(ModelMap modelo,
      HttpServletRequest request) throws ServletRequestBindingException {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      int numServicio = Util_Request.getInt(request, "numServicio");
      List<TbServicio> servicios = delegateMAC.buscarActividadesPorServicio(numServicio);
      JSONArray jsona = new JSONArray();
      for (TbServicio tbServicio : servicios) {
        TO_Servicio tos = new TO_Servicio(tbServicio);
        JSONObject jsono = (JSONObject) JSONSerializer.toJSON(tos);
        jsona.add(jsono);
      }
      respuesta.setMensaje("SE HAN ENCONTRADO " + servicios.size() + " ACTIVIDADES ASOCIADAS");
      respuesta.setData(JSONSerializer.toJSON(jsona).toString());
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "obtenerServiciosSinCosto.htm")
  public @ResponseBody String obtenerServiciosSinCosto(ModelMap modelo, HttpServletRequest request)
      throws ServletRequestBindingException {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      List<TbServicio> servicios = delegateMAC.buscarServiciosClaseSinCosto();
      JSONArray jsona = new JSONArray();
      for (TbServicio tbServicio : servicios) {
        TO_Servicio tos = new TO_Servicio(tbServicio);
        JSONObject jsono = (JSONObject) JSONSerializer.toJSON(tos);
        jsona.add(jsono);
      }
      respuesta.setData(JSONSerializer.toJSON(jsona).toString());
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "obtenerServiciosConCosto.htm")
  public @ResponseBody String obtenerServiciosConCosto(ModelMap modelo, HttpServletRequest request)
      throws ServletRequestBindingException {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      List<TbServicio> servicios = delegateMAC.buscarServiciosClaseConCosto();
      JSONArray jsona = new JSONArray();
      for (TbServicio tbServicio : servicios) {
        TO_Servicio tos = new TO_Servicio(tbServicio);
        JSONObject jsono = (JSONObject) JSONSerializer.toJSON(tos);
        jsona.add(jsono);
      }
      respuesta.setData(JSONSerializer.toJSON(jsona).toString());
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "obtenerServiciosParaComprobantePago.htm")
  public @ResponseBody String obtenerServiciosParaComprobantePago(ModelMap modelo,
      HttpServletRequest request) throws ServletRequestBindingException {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      List<TO_Servicio> servicios = delegateMAC.obtenerServiciosParaComprobantePago();
      respuesta.setData(JSONSerializer.toJSON(servicios).toString());
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "obtenerServiciosPorFactibilidad.htm")
  public @ResponseBody String obtenerServiciosPorFactibilidad(ModelMap modelo,
      HttpServletRequest request) {
    Long numFactibilidad = Util_Request.getLong(request, "numFactibilidad");
    String listServicios = "";
    try {
      TbFactibilidad tbFactibilidad = delegateCatastro.buscarFactibilidad(numFactibilidad);
      if (tbFactibilidad != null) {
        listServicios = servicioFiltroListas.getServicios_filtradoFactibilidad(tbFactibilidad);
      }
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(listServicios).toString();
  }

  @RequestMapping(value = "GenerarReporteMAC.htm")
  public @ResponseBody String GenerarReporteMAC(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) throws ParseException, Exception {
    int nro_rep = Util_Request.getInt(req, "nro_reporte");
    System.out.println("GenerarReporteMAC");
    String parametros_request = Util_Request.getString(req, "parametros");
    verlog.debug(parametros_request);
    JSONArray array_parametros = JSONArray.fromObject(parametros_request);
    Map parametros = Utiles_Varios.obtenerParametrosRequestFromArrayJSON(array_parametros);
    try {
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
    } catch (Exception ex) {
      verlog.warn(ex.toString());
    }
    String format = Util_Request.getString(req, "format");
    if (format.equals("xls")) {
      parametros.put("flag_excel", true);
    } else if (format.equals("pdf")) {
      parametros.put("flag_excel", false);
    }
    System.out.println(">>>>>>>>>>>>>>>>>: " + parametros.toString());
    switch (nro_rep) {
      // comercializacion
      case 1:
        visualizarReporteWeb(format, parametros, "Rep_Cmed_Detalle_Medidor", req, res,
            "DETALLE MEDIDOR-" + parametros.get("id_medidor"));// num_insc
        break;
      case 2:
        visualizarReporteWeb(format, parametros, "Rep_Mac_Solicitudes", req, res,
            "REPORTE DE SOLICITUDES");// num_insc
        break;
      case 3:
        visualizarReporteWeb(format, parametros, "Rep_Mac_Comportamiento_Comercial", req, res,
            "COMPORTAMIENTO COMERCIAL SUMINISTRO:" + parametros.get("num_inscripcion"));// num_insc
        break;
      case 4:
        visualizarReporteWeb(format, parametros, "Rep_Mac_Detalle_Conexiones_Ejecutadas", req, res,
            "TIEMPO DE EJECUCION DE LA CONEXION:" + parametros.get("num_inscripcion"));// num_insc
        break;
      case 5:
        visualizarReporteWeb(format, parametros, "Rep_Mac_Resumen_Conexiones_Ejecutadas", req, res,
            "TIEMPO DE EJECUCION DE LA CONEXION:" + parametros.get("num_inscripcion"));// num_insc
        break;
      case 6:
        visualizarReporteWeb(format, parametros, "Rep_Mac_SolicitudesVentaAgua", req, res,
            "REPORTE DE SOLICITUDES - VENTA DE AGUA");
        break;
      case 7:
        visualizarReporteWeb(format, parametros, "Rep_Mac_Reporte_Recuperos_Pendientes", req, res,
            "REPORTE RECUPEROS PENDIENTES - VENTA DE AGUA");
        break;
      case 8:
        visualizarReporteWeb(format, parametros, "Rep_Mac_ReporteDetalleImportesFonavi", req, res,
            "REPORTE DE IMPORTES A FONAVI");
        break;
      case 9:
        visualizarReporteWeb(format, parametros, "RepMacTrazaReclamo", req, res,
            "REPORTE TRAZA DE RECLAMO");
        break;
      case 10:
        visualizarReporteWeb(format, parametros, "Rep_Mac_Cartas_Usuario", req, res,
            "REPORTE CARTAS DE USUARIO");// num_insc
        break;
      case 11:
        visualizarReporteWeb(format, parametros, "Rep_Mac_LucroCesante", req, res,
            "SOLICITUDES DE RECUPERO Y LUCRO CESANTE");// num_insc
        break;
      case 12:
        // Verificamos si tiene permiso para todo
        Boolean tienePermisos = gesDelegateSeguridad.verificarPermisosByUsuarioRol(
            serviUsuario.getDniUsuario(), "PERFIL_MAC_REPORTE_COMERCIALIZACION_12_SUPERVISOR");
        parametros.put("dni_usuario",
            (tienePermisos ? parametros.get("id_usuario") : serviUsuario.getDniUsuario()));
        parametros.put("nombre_usuario",
            (tienePermisos ? parametros.get("nombre_usuario") : serviUsuario.getUsuarioLogueado()));
        visualizarReporteWeb(format, parametros, "Rep_Mac_DocumentosRegistradosPorUsuario", req,
            res, "DOCUMENTOS REGISTRADOS POR USUARIO");// num_insc
        break;
      // convenios
      case 101:
        visualizarReporteWeb(format, parametros, "Rep_Mac_ConvenioCronogramaCtaCte", req, res,
            "CRONOGRAMA DE PAGOS DEL CONVENIO NUM. " + parametros.get("id_corr_convenio"));
        break;
      case 102:
        visualizarReporteWeb(format, parametros, "Rep_Mac_Total_Cuotas_Convenio", req, res,
            "REPORTE TOTAL DE CUOTAS DE CONVENIO");// num_insc
        break;
      // problemas
      case 201:
        visualizarReporteWeb(format, parametros, "Rep_Mac_AtencionProblemas", req, res,
            "REPORTE DE ATENCION DE PROBLEMAS");
        break;

      case 301:
        if (parametros.get("idCorrReclamo") != null) {
          visualizarReporteWeb(format, parametros, "rep_mac_historico_facturacion_reclamante", req,
              res, "RESUMEN HISTORICO DE LA FACTURACION DEL RECLAMO Nro "
                  + parametros.get("idCorrReclamo"));
        }
        break;
      case 202:// este reporte se paso a pestaña "problemas"
      case 302:
      case 303:
        Object descUsuario = parametros.get("desc_usuario");
        Object descArea = parametros.get("desc_area");
        parametros.put("desc_usuario",
            descUsuario == null || descUsuario.toString().equals("") ? "TODOS" : descUsuario);
        parametros.put("desc_area",
            descArea == null || descArea.toString().equals("") ? "TODOS" : descArea);

        String resumen =
            Boolean.parseBoolean(parametros.get("detallado").toString()) ? "" : "_Resumen";
        String resumenTitulo =
            Boolean.parseBoolean(parametros.get("detallado").toString()) ? "" : "RESUMEN";
        verlog.debug(parametros.toString());
        // Set keySet = parametros.keySet();
        // for (Object object : keySet) {
        // verlog.debug(object.toString() + " -- " + parametros.get(object));
        // }
        switch (nro_rep) {
          case 202:// antes era 303
            visualizarReporteWeb(format, parametros, "Rep_Mac_Reporte_Problema" + resumen, req, res,
                "REPORTE " + resumenTitulo + " DE PROBLEMAS");
            break;
          case 302:
            visualizarReporteWeb(format, parametros, "Rep_Mac_Reporte_Reclamo" + resumen, req, res,
                "REPORTE " + resumenTitulo + " DE RECLAMOS");
            break;
          case 303:
            visualizarReporteWeb(format, parametros, "Rep_Mac_Reporte_Reconsideracion" + resumen,
                req, res, "REPORTE " + resumenTitulo + " DE RECONSIDERACIONES");
            break;
        }
        break;
      case 304:
        visualizarReporteWeb(format, parametros, "Rep_Mac_Reporte_Historico_Reclamos_Suministro",
            req, res, "HISTORICO DE RECLAMOS DEL USUARIO");
        break;
      case 305:
        visualizarReporteWeb(format, parametros, "Rep_Mac_Reporte_Problemas_Reclamos", req, res,
            "REPORTE DE PROBLEMAS RECLAMOS");
        break;
      case 306:
        visualizarReporteWeb(format, parametros, "Rep_Mac_Fecha_Negociaciones", req, res,
            "REPORTE FECHA DE INSPECCIONES Y NEGOCIACIONES DE RECLAMO");// num_insc
        break;
      case 307:
        visualizarReporteWeb(format, parametros, "Rep_Mac_Reclamos", req, res, "RECLAMOS");// num_insc
        break;
      case 308:
        visualizarReporteWeb(format, parametros, "Rep_Mac_RefacturacionesProcesoReclamo", req, res,
            "REPORTE GANANCIAS Y PERDIDAS DE REFACTURACIONES");// num_insc
        break;
      case 309:
        visualizarReporteWeb(format, parametros, "Rep_Mac_Negociaciones", req, res,
            "REPORTE NEGOCIACIONES");// num_insc
        break;
      case 310:
        visualizarReporteWeb(format, parametros, "Rep_Mac_Reporte_Reclamo_Inspecciones", req, res,
            "REPORTE INSPECCIONES DE RECLAMO");// num_insc
        break;
      case 311:
        Integer idProvincia311 = parametros.get("id_provincia") == null ? null
            : Integer.parseInt(parametros.get("id_provincia").toString());
        Integer idDistrito311 = parametros.get("id_distrito") == null ? null
            : Integer.parseInt(parametros.get("id_distrito").toString());
        String fechaInicio311 = parametros.get("fecha_inicio") == null ? null
            : Fecha.cambiarFormato(parametros.get("fecha_inicio").toString(),
                Fecha.DATE_FORMAT_DESCRIPICION_INGLES, Fecha.DATE_FORMAT_DEFAULT);
        String fechaFin311 = parametros.get("fecha_fin") == null ? null
            : Fecha.cambiarFormato(parametros.get("fecha_fin").toString(),
                Fecha.DATE_FORMAT_DESCRIPICION_INGLES, Fecha.DATE_FORMAT_DEFAULT);

        List<BigInteger> lista311 = delegateReclamos.obtenerReclamosParaImprimirFormato2Masivo(
            idProvincia311, idDistrito311, fechaInicio311, fechaFin311);
        System.out.println("lista : " + lista311.size());

        if (!lista311.isEmpty()) {
          List<JasperPrint> listaJasper = new ArrayList<JasperPrint>();
          for (BigInteger numReclamo : lista311) {
            Map parametrosJasper = new HashMap();
            parametrosJasper.put("numero_documento", numReclamo.longValue());
            parametrosJasper.put("duplicado", Boolean.FALSE);
            parametrosJasper.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            JasperPrint jasperPrint =
                delegateCM.generarReporte("Rep_MAC_Reclamo_Formato_2.jasper", parametrosJasper);
            listaJasper.add(jasperPrint);
          }
          utiles_Reporte.generarReporteWeb("pdf", null, listaJasper, null, req, res,
              "FORMATO 2 RECLAMOS MASIVO");
        } else {
          visualizarReporteWeb(format, parametros, "Rep_MAC_Reclamo_Formato_2", req, res,
              "FORMATO 2 RECLAMOS MASIVO"); // SOLO SE USA EL JASPER PARA QUE SALGA HOJA EN BLANCO
        }

        break;
      case 312:
        Integer idProvincia312 = parametros.get("id_provincia") == null ? null
            : Integer.parseInt(parametros.get("id_provincia").toString());
        Integer idDistrito312 = parametros.get("id_distrito") == null ? null
            : Integer.parseInt(parametros.get("id_distrito").toString());
        String fechaInicio312 = parametros.get("fecha_inicio") == null ? null
            : Fecha.cambiarFormato(parametros.get("fecha_inicio").toString(),
                Fecha.DATE_FORMAT_DESCRIPICION_INGLES, Fecha.DATE_FORMAT_DEFAULT);
        String fechaFin312 = parametros.get("fecha_fin") == null ? null
            : Fecha.cambiarFormato(parametros.get("fecha_fin").toString(),
                Fecha.DATE_FORMAT_DESCRIPICION_INGLES, Fecha.DATE_FORMAT_DEFAULT);

        List<BigInteger> lista312 = null; // delegateReclamos.obtenerNegociacionDeReclamosParaImprimirFormato2MasivoActaYResolucion(idProvincia312,
                                          // idDistrito312, fechaInicio312, fechaFin312);
        System.out.println("lista : " + lista312.size());

        if (!lista312.isEmpty()) {
          List<JasperPrint> listaJasper = new ArrayList<JasperPrint>();
          for (BigInteger idCorrNegociacion : lista312) {
            Map parametrosJasper = new HashMap();
            parametrosJasper.put("id_negociacion", idCorrNegociacion.longValue());
            parametrosJasper.put("duplicado", Boolean.TRUE);
            parametrosJasper.put("flag_imprimir_resolucion", Boolean.TRUE);
            parametrosJasper.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            JasperPrint jasperPrint = delegateCM
                .generarReporte("Rep_MAC_Negociacion_Resolucion.jasper", parametrosJasper);
            listaJasper.add(jasperPrint);
          }
          utiles_Reporte.generarReporteWeb("pdf", null, listaJasper, null, req, res,
              "FORMATO ACTA Y RESOLUCION MASIVO");
        } else {
          visualizarReporteWeb(format, parametros, "Rep_MAC_Negociacion_Resolucion", req, res,
              "FORMATO ACTA Y RESOLUCION MASIVO"); // SOLO SE USA EL JASPER PARA QUE SALGA HOJA EN
                                                   // BLANCO
        }

        break;
      case 401:
        visualizarReporteWeb(format, parametros, "Rep_Mac_Control_Despacho_Agua", req, res,
            "CONTROL Y DESPACHO AGUA VIA CISTERNAS/CILINDROS");
        break;
      case 402:
        visualizarReporteWeb(format, parametros, "Rep_Mac_Mensual_Venta_Despacho_Agua", req, res,
            "REPORTE MENSUAL DE VENTA Y DESPACHO DE AGUA POR CISTERNAS");
        break;
      case 403:
        visualizarReporteWeb(format, parametros, "Rep_Mac_Lectura_Medidores", req, res,
            "REPORTE LECTURA DE MEDIDORES");
        break;
      case 404:
        visualizarReporteWeb(format, parametros, "Rep_Mac_RepLiquidacionDespachoAguaPorDia", req,
            res, "REPORTE LIQUIDACION DE DESPACHO DE AGUA DEL " + parametros.get("v_diaDespacho"));
        break;
      case 405:
        visualizarReporteWeb(format, parametros, "Rep_Mac_vales_emitidos_despachados_por_cisterna",
            req, res, "REPORTE DE VALES DE AGUA EMITIDOS Y DESPACHO A VEHICULOS CISTERNA");
        break;
      case 501:
        visualizarReporteWeb(format, parametros, "Rep_Mac_Reporte_Quejas", req, res,
            "REPORTE DE QUEJAS");
        break;
      case 502:
        String[] parts = parametros.get("num_oficio").toString().split("-");
        Long numOficio = Long.parseLong(parametros.get("numero_oficio").toString());
        Integer anio = Integer.parseInt(parts[1]);
        parametros.put("num_oficio", numOficio);
        parametros.put("oficio_anio", Integer.parseInt(parts[1]));
        visualizarReporteWeb("xls", parametros, "Rep_Mac_Oficio_presupuestos", req, res,
            "REPORTE DE PRESUPUESTO AGUA Y DESAGUE OFICIO Nro " + numOficio + "-" + anio);
        break;
    }
    return "#";
  }

  @RequestMapping(value = "ImprimirComportamientoComercial.htm")
  public @ResponseBody String ImprimirFichaCatastral(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    String cad = "";
    long numInscripcion = Util_Request.getLong(req, "numInscripcion");
    try {
      TbSuministro suministro = delegateCatastro.buscarSuministro(numInscripcion, true);
      if (suministro != null) {
        Map parametros = new HashMap();
        parametros.put("num_inscripcion", numInscripcion);
        parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        visualizarReporteWeb("pdf", parametros, "Rep_Mac_Comportamiento_Comercial", req, res,
            "COMPORTAMIENTO COMERCIAL - SUMINISTRO:" + numInscripcion);// num_insc

      } else {
        throw new RuntimeException("SUMINISTRO NO ENCONTRADO");
      }
    } catch (ExceptionComercial ex) {
      verlog.warn("ImprimirComportamientoComercial.htm ------- " + ex.toString(), ex);
    } catch (Exception ex) {
      verlog.warn("ImprimirComportamientoComercial.htm ------- " + ex.toString(), ex);
    } finally {
      return "#";
    }
  }

  @RequestMapping(value = "ImprimirHistoricoLecturas.htm")
  public @ResponseBody String ImprimirHistoricoLecturas(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    long numInscripcion = Util_Request.getLong(req, "numInscripcion");
    try {
      TbSuministro suministro = delegateCatastro.buscarSuministro(numInscripcion, true);
      if (suministro != null) {
        Fecha fmenor = new Fecha();
        Fecha fmayor = new Fecha();
        fmenor.getCalendar().add(Calendar.MONTH, -18);
        Map parametros = new HashMap();
        parametros.put("num_inscripcion", numInscripcion);
        parametros.put("criticada", true);
        parametros.put("fechainicio", fmenor.getFecha());
        parametros.put("fechafin", fmayor.getFecha());
        parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        parametros.put("flagImprimirHistLectGraf", true);// Para imprimir el reporte de lecturas
                                                         // grafico
        visualizarReporteWeb("pdf", parametros, "Rep_Med_Historico_Lecturas_Principal", req, res,
            "REPORTE HISTORICO DE LECTURAS - SUMINISTRO:" + numInscripcion);
      } else {
        throw new RuntimeException("SUMINISTRO NO ENCONTRADO");
      }
    } catch (ExceptionComercial ex) {
      verlog.warn("ImprimirHistoricoLecturas.htm ------- " + ex.toString(), ex);
    } catch (Exception ex) {
      verlog.warn("ImprimirHistoricoLecturas.htm ------- " + ex.toString(), ex);
    } finally {
      return "#";
    }
  }

  @RequestMapping(value = "ImprimirHistoricoConsumos.htm")
  public @ResponseBody String ImprimirHistoricoConsumos(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    String cad = "";
    long numInscripcion = Util_Request.getLong(req, "numInscripcion");
    try {
      TbSuministro suministro = delegateCatastro.buscarSuministro(numInscripcion, true);
      if (suministro != null) {
        Map parametros = new HashMap();
        Fecha fmenor = new Fecha();
        Fecha fmayor = new Fecha();
        fmenor.getCalendar().add(Calendar.MONTH, -18);
        parametros.put("num_inscripcion", numInscripcion);
        parametros.put("anio1", fmenor.getAnio());
        parametros.put("mes1", fmenor.getMes() + 1);
        parametros.put("anio2", fmayor.getAnio());
        parametros.put("mes2", fmayor.getMes() + 1);
        parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        visualizarReporteWeb("pdf", parametros, "Rep_Me_Historico_Consumos_Unidad_Uso", req, res,
            "HISTORICO DE CONSUMOS POR UNIDAD DE USO - SUMINISTRO:" + numInscripcion);
      } else {
        throw new RuntimeException("SUMINISTRO NO ENCONTRADO");
      }
    } catch (ExceptionComercial ex) {
      verlog.warn("ImprimirHistoricoConsumos.htm ------- " + ex.toString(), ex);
    } catch (Exception ex) {
      verlog.warn("ImprimirHistoricoConsumos.htm ------- " + ex.toString(), ex);
    } finally {
      return "#";
    }
  }

  @RequestMapping(value = "ImprimirCronogramaPagosConvenio.htm")
  public @ResponseBody String ImprimirCronogramaPagosConvenio(ModelMap modelo,
      HttpServletRequest req, HttpServletResponse res) {
    Long id_corr_convenio = Util_Request.getLong(req, "idCorrConvenio");
    try {
      TbConvenio tbConvenio = delegateMAC.buscarConvenio(id_corr_convenio);
      if (tbConvenio != null) {
        Map parametros = new HashMap();
        parametros.put("id_corr_convenio", id_corr_convenio);
        parametros.put("duplicado", false);
        parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        visualizarReporteWeb("pdf", parametros, "Rep_Mac_ConvenioCronogramaCtaCte", req, res,
            "CRONOGRAMA DE PAGOS DEL CONVENIO NUM. " + id_corr_convenio);
      } else {
        throw new RuntimeException("CONVENIO NUM. " + id_corr_convenio + " NO ENCONTRADO");
      }
    } catch (ExceptionComercial ex) {
      verlog.warn("ImprimirCronogramaPagosConvenio.htm ------- " + ex.toString(), ex);
    } catch (Exception ex) {
      verlog.warn("ImprimirCronogramaPagosConvenio.htm ------- " + ex.toString(), ex);
    } finally {
      return "#";
    }
  }

  @RequestMapping(value = "ImprimirCuentaCorriente.htm")
  public @ResponseBody String ImprimirCuentaCorriente(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    String cad = "";
    long numInscripcion = Util_Request.getLong(req, "numInscripcion");
    try {
      TbSuministro suministro = delegateCatastro.buscarSuministro(numInscripcion, true);
      if (suministro != null) {
        Map parametros = new HashMap();
        parametros.put("num_inscripcion", numInscripcion);
        parametros.put("dni_usuario", servicioUsuario.getDniUsuario());
        parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        String format = Util_Request.getString(req, "format");
        if (format.equals("xls")) {
          parametros.put("flag_excel", true);
        } else if (format.equals("pdf")) {
          parametros.put("flag_excel", false);
        }

        /*
         * Por el momento hasta que toda la logica de montos de suministro se pase a funciones de BD
         */
        MontosSuministro montos = delegateMAC.obtenerMontosSuministro(numInscripcion);
        parametros.put("p_n_pensiones",
            montos.getRecibosFacturacion() != null ? montos.getRecibosFacturacion()
                : BigDecimal.ZERO);
        parametros.put("p_n_notas",
            montos.getRecibosNota() != null ? montos.getRecibosNota() : BigDecimal.ZERO);
        parametros.put("p_n_cuotas_facturadas",
            montos.getCuotasFacturadas() != null ? montos.getCuotasFacturadas() : BigDecimal.ZERO);
        parametros.put("p_n_notas_cobranza",
            montos.getNotasCobranza() != null ? montos.getNotasCobranza() : BigDecimal.ZERO);
        parametros.put("p_nn_judiciales",
            montos.getRecibosJudicial() != null ? montos.getRecibosJudicial() : BigDecimal.ZERO);
        parametros.put("p_nn_reclamo",
            montos.getRecibosReclamo() != null ? montos.getRecibosReclamo() : BigDecimal.ZERO);
        parametros.put("p_c_conexion",
            montos.getCuotasPendientesConvConexion() != null
                ? montos.getCuotasPendientesConvConexion()
                : BigDecimal.ZERO);
        parametros.put("p_c_deuda",
            montos.getCuotasPendientesConvDeuda() != null ? montos.getCuotasPendientesConvDeuda()
                : BigDecimal.ZERO);
        parametros.put("p_c_decreto",
            montos.getCuotasPendientesConvDecreto() != null
                ? montos.getCuotasPendientesConvDecreto()
                : BigDecimal.ZERO);
        parametros.put("p_s_saneamiento",
            montos.getRecibosSaneamiento() != null ? montos.getRecibosSaneamiento()
                : BigDecimal.ZERO);
        parametros.put("p_cargos_facturar",
            montos.getCargosPorFacturar() != null ? montos.getCargosPorFacturar()
                : BigDecimal.ZERO);
        parametros.put("p_n_facturas_bolet_elec",
            montos.getFacturasBoletasElectronicas() != null
                ? montos.getFacturasBoletasElectronicas()
                : BigDecimal.ZERO);
        parametros.put("p_n_notas_elec",
            montos.getNotasElectronicas() != null ? montos.getNotasElectronicas()
                : BigDecimal.ZERO);
        /**/
        visualizarReporteWeb(format, parametros, "Rep_Mac_Cta_Cte", req, res,
            "CUENTA CORRIENTE DEL SUMINISTRO " + numInscripcion);
      } else {
        throw new RuntimeException("SUMINISTRO NO ENCONTRADO");
      }
    } catch (ExceptionComercial ex) {
      verlog.warn("ImprimirCuentaCorriente.htm ------- " + ex.toString(), ex);
    } catch (Exception ex) {
      verlog.warn("ImprimirCuentaCorriente.htm ------- " + ex.toString(), ex);
    } finally {
      return "#";
    }
  }

  @RequestMapping(value = "ImprimirFormato2Vertical.htm")
  public @ResponseBody String ImprimirFormato2Vertical(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    String cad = "";
    Map parametros = new HashMap();
    Long numInscripcion = Util_Request.getLong(req, "num_inscripcion");
    Boolean cuentaCorriente = Util_Request.getBoolean(req, "cuenta_corriente");
    Boolean comportamientoComercial = Util_Request.getBoolean(req, "comportamiento_comercial");
    Boolean fichaCatastral = Util_Request.getBoolean(req, "ficha_catastral");
    Boolean hisLecCon = Util_Request.getBoolean(req, "his_lec_con");
    // CUENTA CORRIENTE
    try {
      TbSuministro suministro = delegateCatastro.buscarSuministro(numInscripcion, true);
      if (suministro != null) {

        parametros.put("num_inscripcion", numInscripcion);

        parametros.put("cuenta_corriente", cuentaCorriente);
        parametros.put("comportamiento_comercial", comportamientoComercial);
        parametros.put("ficha_catastral", fichaCatastral);
        parametros.put("his_lec_con", hisLecCon);

        parametros.put("dni_usuario", servicioUsuario.getDniUsuario());
        parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        String format = Util_Request.getString(req, "format");
        if (format.equals("xls")) {
          parametros.put("flag_excel", true);
        } else if (format.equals("pdf")) {
          parametros.put("flag_excel", false);
        }
        /*
         * Por el momento hasta que toda la logica de montos de suministro se pase a funciones de BD
         */
        MontosSuministro montos = delegateMAC.obtenerMontosSuministro(numInscripcion);
        parametros.put("p_n_pensiones",
            montos.getRecibosFacturacion() != null ? montos.getRecibosFacturacion()
                : BigDecimal.ZERO);
        parametros.put("p_n_notas",
            montos.getRecibosNota() != null ? montos.getRecibosNota() : BigDecimal.ZERO);
        parametros.put("p_n_cuotas_facturadas",
            montos.getCuotasFacturadas() != null ? montos.getCuotasFacturadas() : BigDecimal.ZERO);
        parametros.put("p_n_notas_cobranza",
            montos.getNotasCobranza() != null ? montos.getNotasCobranza() : BigDecimal.ZERO);
        parametros.put("p_nn_judiciales",
            montos.getRecibosJudicial() != null ? montos.getRecibosJudicial() : BigDecimal.ZERO);
        parametros.put("p_nn_reclamo",
            montos.getRecibosReclamo() != null ? montos.getRecibosReclamo() : BigDecimal.ZERO);
        parametros.put("p_c_conexion",
            montos.getCuotasPendientesConvConexion() != null
                ? montos.getCuotasPendientesConvConexion()
                : BigDecimal.ZERO);
        parametros.put("p_c_deuda",
            montos.getCuotasPendientesConvDeuda() != null ? montos.getCuotasPendientesConvDeuda()
                : BigDecimal.ZERO);
        parametros.put("p_s_saneamiento",
            montos.getRecibosSaneamiento() != null ? montos.getRecibosSaneamiento()
                : BigDecimal.ZERO);
        parametros.put("p_cargos_facturar",
            montos.getCargosPorFacturar() != null ? montos.getCargosPorFacturar()
                : BigDecimal.ZERO);
        /**/
      } else {
        throw new RuntimeException("SUMINISTRO NO ENCONTRADO");
      }
      // COMPORTAMIENTO COMERCIAL
      if (suministro != null) {
        parametros.put("num_inscripcion", numInscripcion);
        parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());

      } else {
        throw new RuntimeException("SUMINISTRO NO ENCONTRADO");
      }
      // FICHA CATASTRAL
      // solo envia suministro
      visualizarReporteWeb("PDF", parametros, "Rep_Mac_fomato_02_vertical", req, res,
          "FORMATO 2 " + numInscripcion);
    } catch (ExceptionComercial ex) {
      verlog.warn("ImprimirCuentaCorriente.htm ------- " + ex.toString(), ex);
    } catch (Exception ex) {
      verlog.warn("ImprimirCuentaCorriente.htm ------- " + ex.toString(), ex);
    } finally {
      return "#";
    }
  }

  @RequestMapping(value = "ImprimirFormato2Horizontal.htm")
  public @ResponseBody String ImprimirFormato2Horizontal(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    System.out.println("ImprimirFormato2Horizontal");
    String cad = "";
    Map parametros = new HashMap();
    Long numInscripcion = Util_Request.getLong(req, "num_inscripcion");
    Boolean historico_lecturas = Util_Request.getBoolean(req, "histo_lecturas");
    Boolean historico_consumo = Util_Request.getBoolean(req, "histo_consumos");
    Boolean historico_refacturacion = Util_Request.getBoolean(req, "histo_refacturacion");
    Boolean historico_cortes_reapertura = Util_Request.getBoolean(req, "histo_cortes_reapertura");
    Boolean historico_medidor = Util_Request.getBoolean(req, "histo_medidor");
    Boolean historico_reclamos = Util_Request.getBoolean(req, "histo_reclamos");
    Boolean historico_acciones = Util_Request.getBoolean(req, "histo_acciones");

    // CUENTA CORRIENTE
    try {
      TbSuministro suministro = delegateCatastro.buscarSuministro(numInscripcion, true);
      Integer anioPrimerConsumoParaCalculoUltimoPromedio = null;
      Integer mesPrimerConsumoParaCalculoUltimoPromedio = null;
      // HISTORICO DE LECTURAS
      if (suministro != null) {
        Fecha fmenor = new Fecha();
        Fecha fmayor = new Fecha();
        fmenor.getCalendar().add(Calendar.MONTH, -18);
        if (historico_lecturas || historico_consumo) {
          int ultimoVolumenPromedio = (int) suministro.getVolumenPromUlt();
          if (ultimoVolumenPromedio >= 0) {
            TbReciboFacturacion tbReciboFacturacion =
                this.delegateMedicion.obtenerReciboFacturacionSegunPrimerConsumoParaCalculoPromedio(
                    numInscripcion, ultimoVolumenPromedio);
            if (tbReciboFacturacion != null) {
              if (tbReciboFacturacion.getFechaLecturaAnterior() != null) {
                int periodoReciboEnMeses = tbReciboFacturacion.getAnioFacturacion() * 12
                    + tbReciboFacturacion.getMesFacturacion();
                TbPeriodo tbPeriodoActual = delegateMedicion.obtenerPeriodoActual();
                int periodoActualEnMeses = tbPeriodoActual.getTbPeriodoPK().getIdPeriodoAnio() * 12
                    + tbPeriodoActual.getTbPeriodoPK().getIdPeriodoMes();
                int diferencia = periodoActualEnMeses - periodoReciboEnMeses;
                if (diferencia > 18) {
                  fmenor = new Fecha(tbReciboFacturacion.getFechaLecturaAnterior());
                  anioPrimerConsumoParaCalculoUltimoPromedio =
                      tbReciboFacturacion.getAnioFacturacion();
                  mesPrimerConsumoParaCalculoUltimoPromedio =
                      tbReciboFacturacion.getMesFacturacion();
                }
              }
            }
          }
        }

        parametros.put("num_inscripcion", numInscripcion);

        parametros.put("historico_lecturas", historico_lecturas);
        parametros.put("historico_consumo", historico_consumo);
        parametros.put("historico_refacturacion", historico_refacturacion);
        parametros.put("historico_cortes_reapertura", historico_cortes_reapertura);
        parametros.put("historico_medidor", historico_medidor);
        parametros.put("historico_reclamos", historico_reclamos);
        parametros.put("historico_acciones", historico_acciones);

        parametros.put("criticada", false);
        parametros.put("fechainicio", fmenor.getFecha());
        parametros.put("fechafin", fmayor.getFecha());
        parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        parametros.put("flagImprimirHistLectGraf", true);// Para imprimir el reporte de lecturas
                                                         // grafico
      } else {
        throw new RuntimeException("SUMINISTRO NO ENCONTRADO");
      }
      // HISTORICO DE CONSUMOS
      Fecha fmenor = new Fecha();
      Fecha fmayor = new Fecha();
      int numeroUltimasFacturaciones = Integer.parseInt(
          servicioParametros.getParametro("NRO_ULTIMAS_FACTURACIONES_PARA_REP_HIST_CONSUMOS")) + 1;
      fmenor.getCalendar().add(Calendar.MONTH, -numeroUltimasFacturaciones);
      if (anioPrimerConsumoParaCalculoUltimoPromedio != null) {
        parametros.put("anio1", anioPrimerConsumoParaCalculoUltimoPromedio);
      } else {
        parametros.put("anio1", fmenor.getAnio());
      }
      if (mesPrimerConsumoParaCalculoUltimoPromedio != null) {
        parametros.put("mes1", mesPrimerConsumoParaCalculoUltimoPromedio);
      } else {
        parametros.put("mes1", fmenor.getMes() + 1);
      }
      parametros.put("anio2", fmayor.getAnio());
      parametros.put("mes2", fmayor.getMes() + 1);
      // HISTORICO DE REFACTURACIONES (MISMOS PARAMETROS ANTERIORES)
      // HISTORICO DE CORTES se envia solo suministro
      // HISTORICO DE MEDIDORES //MISMOS PARAMETROS ANTERIORES)
      // HISTORCO DE ACCIONES
      // parametros.put("v_cod_tipo_accion",parametros.get("v_cod_tipo_accion").toString().equals("-1")
      // ?null:parametros.get("v_cod_tipo_accion"));

      visualizarReporteWeb("PDF", parametros, "Rep_Mac_fomato_02_horizontal", req, res,
          "FORMATO 2 " + numInscripcion);
    } catch (ExceptionComercial ex) {
      verlog.warn("ImprimirCuentaCorriente.htm ------- " + ex.toString(), ex);
    } catch (Exception ex) {
      verlog.warn("ImprimirCuentaCorriente.htm ------- " + ex.toString(), ex);
    } finally {
      return "#";
    }
  }

  @RequestMapping(value = "imprimirHistoricoCorteReaperturaSuministro.htm")
  public @ResponseBody String imprimirHistoricoCorteReaperturaSuministro(ModelMap modelo,
      HttpServletRequest req, HttpServletResponse res) {
    String cad = "";
    long numInscripcion = Util_Request.getLong(req, "numInscripcion");
    try {
      TbSuministro suministro = delegateCatastro.buscarSuministro(numInscripcion, true);
      if (suministro != null) {
        Map parametros = new HashMap();
        parametros.put("num_inscripcion", numInscripcion);
        parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        visualizarReporteWeb("pdf", parametros, "Rep_Cob_HistoricoCortesReaperturasSuministro", req,
            res, "HISTÓRICO CORTES/REAPERTURAS DE SUMINISTRO " + numInscripcion);
      } else {
        throw new RuntimeException("SUMINISTRO NO ENCONTRADO");
      }
    } catch (ExceptionComercial ex) {
      verlog.warn("imprimirHistoricoCorteReaperturaSuministro.htm ------- " + ex.toString(), ex);
    } catch (Exception ex) {
      verlog.warn("imprimirHistoricoCorteReaperturaSuministro.htm ------- " + ex.toString(), ex);
    } finally {
      return "#";
    }
  }

  @RequestMapping(value = "imprimirHistoricoMedidoresSuministro.htm")
  public @ResponseBody String imprimirHistoricoMedidoresSuministro(ModelMap modelo,
      HttpServletRequest req, HttpServletResponse res) {
    String cad = "";
    long numInscripcion = Util_Request.getLong(req, "numInscripcion");
    try {
      TbSuministro suministro = delegateCatastro.buscarSuministro(numInscripcion, true);
      if (suministro != null) {
        Map parametros = new HashMap();
        parametros.put("num_inscripcion", numInscripcion);
        parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        visualizarReporteWeb("pdf", parametros,
            "Rep_Cmed_HistoricoMedidoresPruebasContrastacionSuministro", req, res,
            "HISTÓRICO MEDIDORES DE SUMINISTRO " + numInscripcion);
      } else {
        throw new RuntimeException("SUMINISTRO NO ENCONTRADO");
      }
    } catch (ExceptionComercial ex) {
      verlog.warn("imprimirHistoricoMedidoresSuministro.htm ------- " + ex.toString(), ex);
    } catch (Exception ex) {
      verlog.warn("imprimirHistoricoMedidoresSuministro.htm ------- " + ex.toString(), ex);
    } finally {
      return "#";
    }
  }

  @RequestMapping(value = "buscarInfoRptaSimpleSolicitudOficioRespuesta.htm")
  public @ResponseBody String buscarInfoRptaSimpleSolicitudOficioRespuesta(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
      SolicitudSuministro solicitudSuministro =
          delegateCatastro.buscarInfoRptaSimpleSolicitudOficioRespuesta(numSolicitud);
      respuesta.setMensaje("SOLICITUD ENCONTRADA");
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setData(JSONSerializer.toJSON(solicitudSuministro).toString());
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarInfoRptaSimpleSolicitudOficioRespuesta.htm --------- " + ec.getMessage(),
          ec);
    } catch (Exception e) {
      respuesta.setMensaje("EXCEPCI&Oacute;N " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn(e.toString(), e);
    }

    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarInfoOficioRptaCambioTitular.htm")
  public @ResponseBody String buscarInfoOficioRptaCambioTitular(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long oficioNumero = Util_Request.getLong(request, "oficio_numero");
      int oficioAnio = Util_Request.getInt(request, "oficio_anio");
      long idCorrZonal = Util_Request.getLong(request, "idCorrZonal");
      SolicitudSuministro solicitudSuministro = delegateCatastro
          .buscarInfoRptaSimpleSolicitudOficioRespuesta(oficioNumero, oficioAnio, idCorrZonal);
      respuesta.setMensaje("OFICIO ENCONTRADO");
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setData(JSONSerializer.toJSON(solicitudSuministro).toString());
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarInfoOficioRptaCambioTitular.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      respuesta.setMensaje("EXCEPCI&Oacute;N " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn(e.toString(), e);
    }

    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "guadarOficioRespuestaFactibilidad.htm")
  public @ResponseBody String guadarOficioRespuesta(HttpServletRequest request) throws Exception {
    TbOficioRpta tbOficioRpta = new TbOficioRpta();
    List<TbOficioRptaDetalleServicios> listaOficioRptaDetalleServicios =
        new ArrayList<TbOficioRptaDetalleServicios>();
    TO_Respuesta respuesta = new TO_Respuesta();
    long factibilidad = Long.parseLong(request.getParameter("numFactibilidad"));
    String observaciones = (!request.getParameter("observaciones").isEmpty())
        ? request.getParameter("observaciones").trim().toUpperCase()
        : null;
    Boolean tieneServicioRoturaPavimento =
        Util_Request.getBoolean(request, "tieneServicioRoturaPavimento");
    try {
      JSONArray arrayDetalleServicios =
          JSONArray.fromObject(request.getParameter("listaDetalleServicios"));
      for (int i = 0; i < arrayDetalleServicios.size(); i++) {
        TbOficioRptaDetalleServicios tbOficioRptaDetalleServicios =
            new TbOficioRptaDetalleServicios();
        JSONObject objDetalleServicios = arrayDetalleServicios.getJSONObject(i);
        TbServicio tbServicio = new TbServicio(objDetalleServicios.getInt("idServicio"));
        tbOficioRptaDetalleServicios.setTbServicio(tbServicio);
        tbOficioRptaDetalleServicios
            .setMontoSinIgv(new BigDecimal(objDetalleServicios.getDouble("montoSinIgv")));
        tbOficioRptaDetalleServicios.setTbOficioRpta(tbOficioRpta);
        tbOficioRptaDetalleServicios.setCantidad(objDetalleServicios.getDouble("cantidad"));
        tbOficioRptaDetalleServicios.setIdTipoServicioT(objDetalleServicios.getString("tConexion"));
        listaOficioRptaDetalleServicios.add(tbOficioRptaDetalleServicios);
        if (tbServicio.getNumServicio()
            .equals(Parametro.SERVICIO_RecuperoConsumoIndebidoAgua.getInt())) {
          tbOficioRptaDetalleServicios.setVolumenRecupero(objDetalleServicios.getInt("volumen"));
        }
      }
      TbOficioRptaPK tbOficioRptaPK = new TbOficioRptaPK();
      tbOficioRptaPK.setOficioAnio(new Fecha().getAnio());
      tbOficioRpta.setTbOficioRptaPK(tbOficioRptaPK);
      tbOficioRpta.setOficioArea("7");
      tbOficioRpta.setOficioAsunto("SOLICITUD DE FACTIBILIDAD");
      tbOficioRpta.setObservacion(observaciones);
      tbOficioRpta.setOficioFechaCreacion(new Fecha().getDate());
      tbOficioRpta.setTbFactibilidad(new TbFactibilidad(factibilidad));
      tbOficioRpta.setFlagTieneServicioRoturaPavimento(tieneServicioRoturaPavimento);
      tbOficioRpta
          .setFlagServidumbre(Boolean.parseBoolean(request.getParameter("flagServidumbre")));
      // tbOficioRpta.setFlagAmpliacionInfraestructura(Boolean.parseBoolean(request.getParameter("flagAmpliacionInfraestructura")));
      tbOficioRpta.setFlagSupervisionObra(
          Boolean.parseBoolean(request.getParameter("flagSupervisionObra")));
      // tbOficioRpta.setFlagRevisionProyecto(Boolean.parseBoolean(request.getParameter("flagRevisionProyecto")));
      boolean est = delegateMAC.registrarOficioRespuestaFactibilidad(tbOficioRpta,
          listaOficioRptaDetalleServicios);
      JSONArray jsonArray = new JSONArray();
      JSONObject jsonRpta = new JSONObject();
      if (tbOficioRpta.getIdCorrNumContratoPendiente() == null) {// Factibilidades denegadas
        jsonRpta.put("flagOficioContrato", false);
      } else {
        jsonRpta.put("flagOficioContrato", true);
      }
      jsonRpta.put("num_oficio",
          String.valueOf(tbOficioRpta.getTbOficioRptaPK().getOficioNumero()));
      jsonRpta.put("flagTieneServicioRoturaPavimento",
          tbOficioRpta.getFlagTieneServicioRoturaPavimento());
      jsonArray.add(jsonRpta);
      if (est) {// registrarPresupuestoFactibilidadAndOficioRespuesta(tbOficioRpta,
                // listaOficioRptaDetalleServicios)) {
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setData(JSONSerializer.toJSON(jsonArray).toString());
        respuesta.setMensaje(
            "EL OFICIO DE RESPUESTA SE HA GENERADO SATISFACTORIAMENTE. N&Uacute;MERO DE OFICIO "
                + String.format("%04d", tbOficioRpta.getOficioNumLocal()) + "-"
                + tbOficioRpta.getTbOficioRptaPK().getOficioAnio());
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("NO SE PUDO GUARDAR OFICIO DE RESPUESTA");
      }
    } catch (ExceptionComercial e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(e.getMessage());
      verlog.warn("guadarOficioRespuesta", e);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("Exception: " + e.toString());
      verlog.warn("guadarOficioRespuesta", e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "generarOficioRespuestaCambioTitular.htm")
  public @ResponseBody String registrarOficioRespuestaCambioTitular(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numSolicitud = Util_Request.getLong(request, "numSolicitud");
      String observaciones = Util_Request.getStringUpper(request, "observaciones");
      TbOficioRpta tbOficioRpta =
          delegateMAC.registrarOficioRespuestaCambioTitular(numSolicitud, observaciones);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setData(tbOficioRpta.getTbOficioRptaPK().getOficioNumero() + "-"
          + tbOficioRpta.getTbOficioRptaPK().getOficioAnio());
      respuesta.setMensaje(
          "EL OFICIO DE RESPUESTA SE HA GENERADO SATISFACTORIAMENTE. N&Uacute;MERO DE OFICIO "
              + String.format("%04d", tbOficioRpta.getOficioNumLocal()) + "-"
              + tbOficioRpta.getTbOficioRptaPK().getOficioAnio());
    } catch (NullPointerException e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(e.toString());
    } catch (ExceptionAdministrarSolicitudes e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(e.toString());
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn("generarOficioRespuestaCambioTitular.htm", e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "generarContratoNuevoSuministro.htm")
  public @ResponseBody String generarContratoNuevoSuministro(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long num_solicitud = Util_Request.getLong(request, "num_solicitud");
      BigDecimal couta_mensual = new BigDecimal(Util_Request.getString(request, "couta_mensual"));
      boolean flag_pto_agua = Util_Request.getString(request, "flag_pto_agua").equals("true");
      BigDecimal fondo_garantia = new BigDecimal(Util_Request.getString(request, "fondo_garantia"));
      String id_forma_pago_t = Util_Request.getString(request, "id_forma_pago_t");
      String id_duracion_contrato_t = Util_Request.getString(request, "id_duracion_contrato_t");
      // String id_tipo_servicio_t = Util_Request.getString(request, "id_tipo_servicio_t");
      BigDecimal interes = new BigDecimal(Util_Request.getString(request, "interes"));
      BigDecimal monto = new BigDecimal(Util_Request.getString(request, "monto"));
      int num_coutas = Util_Request.getInt(request, "num_coutas");
      int num_meses = Util_Request.getInt(request, "num_meses");
      BigDecimal penalidad = new BigDecimal(Util_Request.getString(request, "penalidad"));
      BigDecimal plazo = new BigDecimal(Util_Request.getString(request, "plazo"));// Util_Request.getInt(request,
                                                                                  // "plazo");
      TbContratoSuministroPendiente tbContratoSuministroPendiente =
          new TbContratoSuministroPendiente();
      tbContratoSuministroPendiente.setCuotaMensual(couta_mensual);
      tbContratoSuministroPendiente.setFlagPtoAgua(flag_pto_agua);
      tbContratoSuministroPendiente.setFondoGarantia(fondo_garantia);
      tbContratoSuministroPendiente.setIdFormaPagoT(id_forma_pago_t);
      tbContratoSuministroPendiente.setIdTipoDuracionContratoT(id_duracion_contrato_t);
      tbContratoSuministroPendiente.setInteres(interes);
      tbContratoSuministroPendiente.setMonto(monto);
      tbContratoSuministroPendiente.setNumCuotas(num_coutas);
      tbContratoSuministroPendiente.setNumMeses(num_meses);
      tbContratoSuministroPendiente.setPenalidad(penalidad);
      tbContratoSuministroPendiente.setPlazo(plazo);
      tbContratoSuministroPendiente.setNumSolicitud(num_solicitud);
      boolean est = delegateMAC.registrarContratoNuevoSuministro(tbContratoSuministroPendiente);
      if (est) {
        Integer numContrato = tbContratoSuministroPendiente.getIdCorrNumContratoPendiente();
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setData(numContrato.toString());
        respuesta.setMensaje("EL CONTRATO SE GUARD&Oacute; SATISFACTORIAMENTE CON NUM. CONTRATO "
            + numContrato.toString());
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("ERROR AL GUARDAR CONTRATO DE NUEVO SUMINISTRO");
      }
    } catch (ExcepcionSolicitudByContrato ex) {
      verlog.warn(ex.toString(), ex);
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "actualizarContrato_Firmado.htm")
  public @ResponseBody String actualizarContrato_Firmado(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {

      Integer num_contrato = Util_Request.getInt(request, "num_contrato");

      TbContratoSuministroPendiente contratoSuministroPendiente =
          delegateMAC.buscarContratoPendiente(num_contrato);
      TO_ContratoSuministroPendiente tO_ContratoSuministroPendiente =
          new TO_ContratoSuministroPendiente();
      BigDecimal couta_mensual = new BigDecimal(Util_Request.getString(request, "couta_mensual"));
      boolean flag_pto_agua = Util_Request.getString(request, "flag_pto_agua").equals("true");
      BigDecimal fondo_garantia = new BigDecimal(Util_Request.getString(request, "fondo_garantia"));
      String id_forma_pago_t = Util_Request.getString(request, "id_forma_pago_t");
      String id_duracion_contrato_t = Util_Request.getString(request, "id_duracion_contrato_t");
      // String id_tipo_servicio_t = Util_Request.getString(request, "id_tipo_servicio_t");
      BigDecimal interes = new BigDecimal(Util_Request.getString(request, "interes"));
      BigDecimal monto = new BigDecimal(Util_Request.getString(request, "monto"));
      BigDecimal inicialCuota =
          new BigDecimal(Util_Request.getString(request, "inicialCuota") != null
              ? Util_Request.getString(request, "inicialCuota")
              : "0.00");
      int num_coutas = Util_Request.getInt(request, "num_coutas");
      int num_meses = Util_Request.getInt(request, "num_meses");
      BigDecimal penalidad = new BigDecimal(Util_Request.getString(request, "penalidad"));
      BigDecimal plazo = new BigDecimal(Util_Request.getString(request, "plazo"));// Util_Request.getInt(request,
                                                                                  // "plazo");

      tO_ContratoSuministroPendiente.setIdCorrNumContratoPendiente(
          contratoSuministroPendiente.getIdCorrNumContratoPendiente());
      tO_ContratoSuministroPendiente
          .setCantUnidadUso(contratoSuministroPendiente.getCantUnidadUso());
      tO_ContratoSuministroPendiente.setFechaFin(contratoSuministroPendiente.getFechaFin());
      tO_ContratoSuministroPendiente.setFechaInicio(contratoSuministroPendiente.getFechaInicio());
      tO_ContratoSuministroPendiente.setIdCategoria(contratoSuministroPendiente.getIdCategoria());
      tO_ContratoSuministroPendiente
          .setIdDiametroConexionT(contratoSuministroPendiente.getIdDiametroConexionT());
      tO_ContratoSuministroPendiente
          .setIdDiametroDesagueT(contratoSuministroPendiente.getIdDiametroDesagueT());
      tO_ContratoSuministroPendiente
          .setIdTipoServicioT(contratoSuministroPendiente.getIdTipoServicioT());
      tO_ContratoSuministroPendiente.setNumSolicitud(contratoSuministroPendiente.getNumSolicitud());
      tO_ContratoSuministroPendiente.setUnidadesUso(contratoSuministroPendiente.getUnidadesUso());
      tO_ContratoSuministroPendiente
          .setNumInscripcion(contratoSuministroPendiente.getNumInscripcion());
      tO_ContratoSuministroPendiente.setCuotaMensual(couta_mensual);
      tO_ContratoSuministroPendiente.setFlagPtoAgua(flag_pto_agua);
      tO_ContratoSuministroPendiente.setFondoGarantia(fondo_garantia);
      tO_ContratoSuministroPendiente.setIdFormaPagoT(id_forma_pago_t);
      tO_ContratoSuministroPendiente.setIdTipoDuracionContratoT(id_duracion_contrato_t);
      tO_ContratoSuministroPendiente.setInteres(interes);
      tO_ContratoSuministroPendiente.setMonto(monto);
      tO_ContratoSuministroPendiente.setNumCuotas(num_coutas);
      tO_ContratoSuministroPendiente.setNumMeses(num_meses);
      tO_ContratoSuministroPendiente.setPenalidad(penalidad);
      tO_ContratoSuministroPendiente.setPlazo(plazo);
      tO_ContratoSuministroPendiente.setCuotaInicial(inicialCuota);
      delegateMAC.actualizarContratoFirmado(tO_ContratoSuministroPendiente);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setData("" + contratoSuministroPendiente.getIdCorrNumContratoPendiente());
      respuesta.setMensaje("EL CONTRATO SE GUARD&Oacute; SATISFACTORIAMENTE CON NUM. CONTRATO "
          + contratoSuministroPendiente.getIdCorrNumContratoPendiente());

    } catch (ExcepcionSolicitudByContrato ex) {
      verlog.warn(ex.toString(), ex);
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "GenerarRep_Mac_Solic_Acceso_Serv.htm")
  public @ResponseBody String GenerarRep_Mac_Solic_Acceso_Serv(ModelMap modelo,
      HttpServletRequest req, HttpServletResponse res) {
    int nro_solicitud = Integer.parseInt(req.getParameter("nro_solicitud"));
    boolean duplicado =
        (req.getParameter("duplicado") == null) ? false : Util_Request.getBoolean(req, "duplicado");
    String mensaje = "";
    if (duplicado) {
      mensaje = "DUPLICADO ";
    }
    Map parametros = new HashMap();
    parametros.put("nro_solicitud", nro_solicitud);
    parametros.put("duplicado", duplicado);
    try {
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
    visualizarReporteWeb("pdf", parametros, "Rep_Mac_Solicitud_Acceso_Servicio", req, res,
        mensaje + "SOLICITUD DE SERVICIOS Nro " + nro_solicitud);// num_insc
    return "#";
  }

  @RequestMapping(value = "GenerarRep_Mac_Recibo_Solitud.htm")
  public @ResponseBody String GenerarRep_Mac_Recibo_Solitud(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    Long nro_solicitud = Long.parseLong(req.getParameter("nro_solicitud"));
    boolean duplicado =
        (req.getParameter("duplicado") == null) ? false : Util_Request.getBoolean(req, "duplicado");
    boolean nuevaConexion;
    Long numServicio;
    String mensaje = "";
    if (duplicado) {
      mensaje = "DUPLICADO ";
    }
    Map parametros = new HashMap();
    TbReciboColateral colateral;
    String nombreReporte;

    try {
      colateral = delegateMAC.buscarReciboColateral(nro_solicitud);
      if (colateral == null) {
        throw new ExceptionComercial("NO SE ENCONTR&Oacute; RECIBO COLATERAL");
      }
      numServicio = delegateMAC.getNumServicioByNumSolicitud(nro_solicitud);

      if (numServicio == Parametro.SERVICIO_VENTA_AGUA_TANCADA.getInt()) {
        nombreReporte = "Rep_Mac_ReciboPago_1050";
      } else {
        nombreReporte = "Rep_Mac_ReciboPago";
      }

      nuevaConexion = colateral.getTbSolicitudServicio().getTbOficioRpta() != null;
      parametros.put("num_solicitud", nro_solicitud);
      parametros.put("duplicado", duplicado);
      parametros.put("nuevaConexion", nuevaConexion);
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      visualizarReporteWeb("pdf", parametros, nombreReporte, req, res,
          mensaje + "RECIBO Nro " + colateral.getReccolSerie() + "-" + colateral.getReccolCodigo()
              + "-" + colateral.getReccolVerificacion());// num_insc
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
    return "#";
  }

  @RequestMapping(value = "GenerarRep_Mac_Nota.htm")
  public @ResponseBody String GenerarRep_Mac_Nota(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    Integer nro_contrato = (req.getParameter("nro_contrato") == null) ? -1
        : Integer.parseInt(req.getParameter("nro_contrato"));
    boolean duplicado =
        (req.getParameter("duplicado") == null) ? false : Util_Request.getBoolean(req, "duplicado");
    Long numSolicitud =
        (req.getParameter("numSolicitud") == null) ? -1 : Util_Request.getLong(req, "numSolicitud");
    String mensaje = "";
    String nameReport = "";
    if (duplicado) {
      mensaje = "DUPLICADO ";
    }

    try {
      if (nro_contrato != -1) {
        TbContratoSuministro tbContratoSuministroPendiente =
            this.delegateMAC.buscarContrato(nro_contrato);
        if (tbContratoSuministroPendiente != null) {
          numSolicitud = tbContratoSuministroPendiente.getNumSolicitud();
          nameReport = "NOTA DE PAGO DE CONVENIO DE CONTRATO DE SUMINISTRO Nro " + nro_contrato;
        }
      } else if (numSolicitud != -1) {
        nameReport = "NOTA DE SOLICITUD Nro " + numSolicitud;
      }
      if (numSolicitud > 0) {
        Map parametros = new HashMap();
        parametros.put("num_solicitud", numSolicitud);
        parametros.put("duplicado", duplicado);
        parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        visualizarReporteWeb("pdf", parametros, "Rep_Mac_Nota_x_NumNota", req, res,
            mensaje + nameReport);// num_insc
      }
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
    return "#";
  }

  @RequestMapping(value = "GenerarRep_Mac_Recibo_Numero.htm")
  public @ResponseBody String GenerarRep_Mac_Recibo_Numero(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    String nro_solicitud = Util_Request.getString(req, "nro_recibo");
    boolean duplicado =
        (req.getParameter("duplicado") == null) ? false : Util_Request.getBoolean(req, "duplicado");
    boolean nuevaConexion;
    String mensaje = "";
    if (duplicado) {
      mensaje = "DUPLICADO ";
    }
    Map parametros = new HashMap();
    TbReciboColateral colateral;
    try {
      String s1, s2, s3;
      StringTokenizer st = new StringTokenizer(nro_solicitud, "-");
      s1 = st.nextToken();
      if (s1.indexOf("S") == 0) {
        s1 = "000" + s1;
        s1 = s1.substring(s1.length() - 4);
      } else {
        s1 = "000" + s1;
        s1 = s1.substring(s1.length() - 3);
      }
      s2 = st.nextToken();
      s2 = "00000000" + s2;
      s2 = s2.substring(s2.length() - 8);
      s3 = st.nextToken();
      s3 = "00" + s3;
      s3 = s3.substring(s3.length() - 2);
      TbReciboColateral recibocolateral = delegateRecaudacion.buscarReciboColateral(s1, s2, s3);
      long nrosolicitud = recibocolateral.getTbSolicitudServicio().getNumSolicitud();
      colateral = delegateMAC.buscarReciboColateral(nrosolicitud);
      Long numServicio = delegateMAC.getNumServicioByNumSolicitud(nrosolicitud);
      String nombreReporte;
      if (numServicio == Parametro.SERVICIO_VENTA_AGUA_TANCADA.getInt()) {
        nombreReporte = "Rep_Mac_ReciboPago_1050";
      } else {
        nombreReporte = "Rep_Mac_ReciboPago";
      }
      nuevaConexion = colateral.getTbSolicitudServicio().getTbOficioRpta() != null;
      parametros.put("num_solicitud", nrosolicitud);
      parametros.put("duplicado", duplicado);
      parametros.put("nuevaConexion", nuevaConexion);
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      visualizarReporteWeb("pdf", parametros, nombreReporte, req, res,
          mensaje + "RECIBO Nro " + colateral.getReccolSerie() + "-" + colateral.getReccolCodigo()
              + "-" + colateral.getReccolVerificacion());// num_insc
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
    return "#";
  }

  @RequestMapping(value = "GenerarRep_Mac_ContratoSuministro.htm")
  public @ResponseBody String GenerarRep_Mac_ContratoSuministro(ModelMap modelo,
      HttpServletRequest req, HttpServletResponse res) {
    int nro_contrato = Integer.parseInt(req.getParameter("nro_contrato"));
    boolean duplicado =
        (req.getParameter("duplicado") == null) ? false : Util_Request.getBoolean(req, "duplicado");
    String mensaje = "";
    if (duplicado) {
      mensaje = "DUPLICADO ";
    }
    Map parametros = new HashMap();
    parametros.put("num_contrato", nro_contrato);
    parametros.put("duplicado", duplicado);
    try {
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      visualizarReporteWeb("pdf", parametros, "Rep_Mac_Contrato_Suministro", req, res,
          mensaje + "CONTRATO Nro " + nro_contrato);// num_insc
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }

    return "#";
  }

  // Ya no se usa en duplicados Mac desde 21/10/2016
  @RequestMapping(value = "GenerarRep_Mac_ConvenioFactibilidadSuministro.htm")
  public @ResponseBody String GenerarRep_Mac_ConvenioFactibilidadSuministro(ModelMap modelo,
      HttpServletRequest req, HttpServletResponse res) {
    int nro_contrato = Integer.parseInt(req.getParameter("nro_contrato"));
    boolean duplicado =
        (req.getParameter("duplicado") == null) ? false : Util_Request.getBoolean(req, "duplicado");
    String mensaje = "";
    if (duplicado) {
      mensaje = "DUPLICADO ";
    }
    Map parametros = new HashMap();
    parametros.put("num_contrato", nro_contrato);
    parametros.put("duplicado", duplicado);
    try {
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      visualizarReporteWeb("pdf", parametros, "Rep_Mac_ConvenioPagoPlazos", req, res,
          mensaje + "CONVENIO DE CONTRATO DE SUMINISTRO Nro " + nro_contrato);// num_insc
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }

    return "#";
  }

  @RequestMapping(value = "GenerarRep_Mac_ConvenioPagoExtractoJudicialFactibilidadSuministro.htm")
  public @ResponseBody String GenerarRep_Mac_ConvenioPagoExtractoJudicialFactibilidadSuministro(
      ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
    int nro_contrato = Integer.parseInt(req.getParameter("nro_contrato"));
    boolean duplicado =
        (req.getParameter("duplicado") == null) ? false : Util_Request.getBoolean(req, "duplicado");
    String mensaje = (duplicado ? "DUPLICADO " : "");
    try {
      TbContratoSuministro tbContratoSuministroPendiente =
          this.delegateMAC.buscarContrato(nro_contrato);
      Map parametros = new HashMap();
      parametros.put("num_contrato", nro_contrato);
      parametros.put("num_inscripcion", tbContratoSuministroPendiente.getNumInscripcion());
      parametros.put("duplicado", duplicado);
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      visualizarReporteWeb("pdf", parametros, "Rep_Mac_ConvenioPagoPlazos_ExtraJudicial_Detalle",
          req, res, mensaje + "CONVENIO DE CONTRATO DE SUMINISTRO Nro " + nro_contrato);// num_insc
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }

    return "#";
  }

  @RequestMapping(value = "GenerarRep_Mac_OficioRpta.htm")
  public @ResponseBody String GenerarRep_Mac_OficioRpta(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {

    Fecha fecha = new Fecha();
    Long num_oficio = Long
        .parseLong((req.getParameter("num_oficio") == null) ? "0" : req.getParameter("num_oficio"));
    Integer anio = Util_Request.getInt(req, "anio_oficio") == null ? fecha.getAnio()
        : Util_Request.getInt(req, "anio_oficio");
    Boolean duplicado =
        (req.getParameter("duplicado") == null) ? false : Util_Request.getBoolean(req, "duplicado");
    String tipo_documento = Util_Request.getString(req, "tipo_documento") == null ? ""
        : Util_Request.getString(req, "tipo_documento");
    Long num_solicitud = Long.parseLong(
        (req.getParameter("num_solicitud") == null) ? "0" : req.getParameter("num_solicitud"));
    String docAdjuntos = Util_Request.getString(req, "listDocAdjuntos");
    JSONArray arrayDocAdjuntos = JSONArray.fromObject(docAdjuntos);
    Long num_factibilidad = null;

    Map parametros = new HashMap();
    parametros.put("duplicado", duplicado);
    parametros.put("num_oficio", num_oficio);
    parametros.put("oficio_anio", anio);
    if (arrayDocAdjuntos.size() > 0 && tipo_documento.equals("OFICIO")) {
      parametros.put("flagAdjuntaModeloContrato",
          Boolean.parseBoolean(arrayDocAdjuntos.getJSONObject(0).getString("flagAdjunto")));
      if (arrayDocAdjuntos.size() > 1) {// Estos parametros se enviaran desde la vista duplicados y
                                        // al registrar oficio de rpta
        parametros.put("flagAdjuntaPresupuestoCoagua",
            Boolean.parseBoolean(arrayDocAdjuntos.getJSONObject(1).getString("flagAdjunto")));
        parametros.put("flagAdjuntaPrespuestoCodesa",
            Boolean.parseBoolean(arrayDocAdjuntos.getJSONObject(2).getString("flagAdjunto")));
        parametros.put("flagAdjuntaSolRotPavimento",
            Boolean.parseBoolean(arrayDocAdjuntos.getJSONObject(3).getString("flagAdjunto")));
        parametros.put("flagAdjuntaFactibilidad",
            Boolean.parseBoolean(arrayDocAdjuntos.getJSONObject(4).getString("flagAdjunto")));
        parametros.put("flagAdjuntaCertificadoFactibilidad",
            Boolean.parseBoolean(arrayDocAdjuntos.getJSONObject(5).getString("flagAdjunto")));
      }
    }
    try {
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      TbOficioRpta tbOficioRpta = delegateMAC.buscarOficioRpta(num_oficio, anio);
      TbSolicitudServicio tbSolicitudServicio = null;

      if (tbOficioRpta != null) {
        tbSolicitudServicio = tbOficioRpta.getTbSolicitudServicio();
        num_solicitud = tbSolicitudServicio.getNumSolicitud();
        if (tbOficioRpta.getTbFactibilidad() != null) {
          num_factibilidad = tbOficioRpta.getTbFactibilidad().getNumFactibilidad();
        }
        parametros.put("num_factibilidad", num_factibilidad);
      }

      List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses =
          delegateMAC.buscarSolicitudServiciosSolicitados(num_solicitud);
      if (tbSolicitudServiciosSolicitadoses != null
          && !tbSolicitudServiciosSolicitadoses.isEmpty()) {
        TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados =
            tbSolicitudServiciosSolicitadoses.get(0);

        if (Parametro.SERVICIO_CAMBIO_TITULAR.getInt() == tbSolicitudServiciosSolicitados
            .getTbSolicitudServiciosSolicitadosPK().getNumServicio()) {
          visualizarReporteWeb("pdf", parametros, "Rep_Mac_Oficio_CambioTitular_Contrato", req, res,
              "OFICIO DE RESPUESTA CON Nro "
                  + String.format("%04d", tbOficioRpta.getOficioNumLocal()) + "-" + anio);
        } else if (tipo_documento.equalsIgnoreCase("CERTIFICADO")) {
          parametros.put("num_solicitud", num_solicitud);
          visualizarReporteWeb("pdf", parametros, "Rep_Ca_Certificado_Factibilidad", req, res,
              "" + "CERTIFICADO DE FACTIBILIDAD, Nro SOLICITUD " + num_solicitud);// num_insc
        } else {
          visualizarReporteWeb("pdf", parametros, "Rep_Mac_Oficio_Contrato", req, res,
              "" + "OFIC. RPTA Nro " + num_oficio);
        }
      }

    } catch (Exception ex) {
      ex.printStackTrace();
      verlog.warn(ex.toString(), ex);
    }
    return "#";
  }

  @RequestMapping(value = "GenerarRep_Mac_OficioRptaCambioTitular.htm")
  public @ResponseBody String GenerarRep_Mac_OficioRptaCambioTitular(ModelMap modelo,
      HttpServletRequest req, HttpServletResponse res) {
    long num_oficio = Util_Request.getLong(req, "num_oficio");
    int anio = Util_Request.getInt(req, "anio");
    Boolean duplicado = Util_Request.getBoolean(req, "duplicado");
    Map parametros = new HashMap();
    parametros.put("duplicado", duplicado);
    parametros.put("num_oficio", num_oficio);
    parametros.put("anio", anio);
    try {
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      visualizarReporteWeb("pdf", parametros, "Rep_Mac_Oficio_CambioTitular_Contrato", req, res,
          "OFICIO DE RESPUESTA CON Nro " + num_oficio + "-" + anio);
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
    return "#";
  }

  @RequestMapping(value = "GenerarRep_Mac_Vale.htm")
  public @ResponseBody String GenerarRep_Mac_Vale(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    String idCorrValesSeparadosComa = Util_Request.getString(req, "idCorrValesSeparadosComa");
    verlog.debug(idCorrValesSeparadosComa);

    long idCorrVale = Long.valueOf(idCorrValesSeparadosComa.split(",")[0]);
    TbCompraVales tbCompraVales = delegateMAC.buscarTbCompraValesPorVale(idCorrVale);
    if (tbCompraVales == null) {
      throw new ExceptionComercial("COMPRA VALE NO EXISTE");
    }
    try {

      Map parametros = new HashMap();
      parametros.put("id_tipo_pago_t", tbCompraVales.getIdTipoPagoT());
      parametros.put("vales_separados_comas", idCorrValesSeparadosComa);
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());

      // verlog.debug(">>" + idCorrValesSeparadosComa);
      Map par2 = new HashMap();
      par2.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      par2.put("vales_separados_comas", idCorrValesSeparadosComa);

      parametros.put("Rep_Mac_ListaGuiaRemision.jasper", par2);

      // verlog.debug(parametros.toString());
      visualizarReporteWeb("pdf", parametros, "Rep_Mac_ListaValeAgua", req, res,
          "VALES DE AGUA" + idCorrValesSeparadosComa);

    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
    return "#";
  }

  public void visualizarReporteWeb(String tipoDoc, Map parametros, String nomReporte,
      HttpServletRequest req, HttpServletResponse res, String fileName) {
    try {
      String name = (fileName != null && !fileName.isEmpty()) ? fileName : "reporte";
      this.generarReporteWeb(tipoDoc, parametros, nomReporte + ".jasper", req, res, name);
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
  }

  public void generarReporteWeb(String tipo, Map<String, String> params, String reporte,
      HttpServletRequest req, HttpServletResponse res, String fileName)
      throws ClassNotFoundException {
    if (tipo.trim().equalsIgnoreCase("pdf")) {
      tipo = "application/pdf";
    } else if (tipo.trim().equalsIgnoreCase("xls")) {
      tipo = "application/vnd.ms-excel";
    } else {
      tipo = "text/html";
    }
    try {
      JRExporter exporter = null;
      Iterator it = params.entrySet().iterator();
      List jasperPrintList = new ArrayList<JasperPrint>();
      while (it.hasNext()) {
        Map.Entry e = (Map.Entry) it.next();
        if (e.getValue() instanceof HashMap) {
          Map parAux = (HashMap) e.getValue();
          JasperPrint jasperPrintAux = delegateCM.generarReporte(e.getKey().toString(), parAux);
          jasperPrintList.add(jasperPrintAux);
          // exporterParameter=JRExporterParameter.JASPER_PRINT_LIST;
        }
      }
      JasperPrint jasperPrint = delegateCM.generarReporte(reporte, params);

      boolean mayorAcero = jasperPrintList.size() > 0;
      JRExporterParameter exporterParameter =
          (mayorAcero) ? JRExporterParameter.JASPER_PRINT_LIST : JRExporterParameter.JASPER_PRINT;
      Object obj = (mayorAcero) ? jasperPrintList : jasperPrint;
      if (mayorAcero) {
        jasperPrintList.add(0, jasperPrint);
      }

      HttpServletResponse response = res;
      if (req.getQueryString().indexOf("&visorpdf") == -1) {
        response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + ".pdf\";");
      } else {
        response.setHeader("x-frame-options", "SAMEORIGIN");
      }
      response.setContentType(tipo);

      if ("application/pdf".equals(tipo)) {
        exporter = new JRPdfExporter();
        // exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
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
        exporter.setParameter(JRXlsExporterParameter.IS_REMOVE_EMPTY_SPACE_BETWEEN_ROWS,
            Boolean.TRUE);
      }
      if (exporter != null) {
        exporter.exportReport();
      }

    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
  }

  @RequestMapping(value = "buscarSolicitudContrato.htm")
  public @ResponseBody String buscarSolicitudContrato(ModelMap modelo, HttpServletRequest request)
      throws ServletRequestBindingException {
    TO_Respuesta respuesta = new TO_Respuesta();
    Long numContrato = Util_Request.getLong(request, "numContrato");

    try {
      TbContratoSuministro contratoSuministro = null;
      TO_TableBeanBinding_ContratoRegSuministro obtenerObjetoSolicitudByContrato = null;
      contratoSuministro = delegateMAC.buscarContrato(numContrato.intValue());
      if (contratoSuministro != null) {
        respuesta.setMensaje("EL CONTRATO YA FUE CELEBRADO POR EL CLIENTE Y LA EMPRESA");
        respuesta.setId(TO_Respuesta.FRACASO);
      } else {
        TbContratoSuministroPendiente contratoSuministroPendiente =
            delegateMAC.buscarContratoPendiente(numContrato.intValue());
        if (contratoSuministroPendiente != null) {
          obtenerObjetoSolicitudByContrato =
              delegateMAC.buscarSolicitudContrato(contratoSuministroPendiente.getNumSolicitud(), 2);
          obtenerObjetoSolicitudByContrato
              .setModificaCuota(contratoSuministroPendiente.isFlagModificaCuotas());
          obtenerObjetoSolicitudByContrato
              .setModificaInicial(contratoSuministroPendiente.isFlagModificaInicial());
        } else {
          respuesta.setId(TO_Respuesta.FRACASO);
          respuesta.setMensaje("NUM CONTRATO NO ENCONTRADO");
        }

        if (obtenerObjetoSolicitudByContrato != null) {
          if (obtenerObjetoSolicitudByContrato.getIdFormaPagoT() == Parametro.IdFormaPagoT_CREDITO
              .getInt()) {
            String idTipoConvenioT = obtenerObjetoSolicitudByContrato
                .getIdServFactibles() == Parametro.IdTipoServicioT_AGUA.getInt()
                    ? Parametro.IdTipoConvenio_POR_CONEXION_AGUA.getVal()
                    : obtenerObjetoSolicitudByContrato
                        .getIdServFactibles() == Parametro.IdTipoServicioT_DESAGUE.getInt()
                            ? Parametro.IdTipoConvenio_POR_CONEXION_DESAGUE.getVal()
                            : obtenerObjetoSolicitudByContrato
                                .getIdServFactibles() == Parametro.IdTipoServicioT_AGUA_Y_DESAGUE
                                    .getInt()
                                        ? Parametro.IdTipoConvenio_POR_CONEXION_AGUA_DESAGUE
                                            .getVal()
                                        : "-1";
            if (!delegateMAC.suministroTieneConvenioActual(
                contratoSuministroPendiente.getNumInscripcion(), idTipoConvenioT)) {
              respuesta.setId(TO_Respuesta.EXITO);
              respuesta.setMensaje("NUM CONTRATO ENCONTRADO");
              respuesta.setData(JSONSerializer.toJSON(obtenerObjetoSolicitudByContrato).toString());
            }
          } else {
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("NUM CONTRATO ENCONTRADO");
            respuesta.setData(JSONSerializer.toJSON(obtenerObjetoSolicitudByContrato).toString());
          }
        }
      }

    } catch (ExcepcionSolicitudByContrato ex) {
      verlog.warn("buscarSolicitudContrato.htm", ex.toString());
      respuesta.setMensaje(ex.toString());
      respuesta.setId(TO_Respuesta.FRACASO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarSolicitudContrato.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      // verlog.warn("Excepcion ", ex);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
    }

    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "obtenerSolServFromOficioRpta.htm")
  public @ResponseBody String obtenerSolServFromOficioRpta(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long oficioNumero = Util_Request.getLong(request, "oficioNumero");
      Long idCorrZonal = Util_Request.getLong(request, "idCorrZonal");
      int oficioAnio = Util_Request.getInt(request, "oficioAnnio");
      TO_OficioRptaSolicitud oficioRptaSolicitud =
          delegateMAC.buscarTO_OficioRptaSolicitud(oficioNumero, oficioAnio, idCorrZonal);
      if (oficioRptaSolicitud != null) {
        respuesta.setId(TO_Respuesta.EXITO);
        JsonConfig x = new JsonConfig();
        JSON_Util.registrarValorPorDefecto(x, Integer.class, "");
        respuesta.setData(JSONSerializer.toJSON(oficioRptaSolicitud, x).toString());
        respuesta.setMensaje("SE ENCONTR&Oacute; INFORMACI&Oacute;N DEL CONTRATO");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("NO SE ENCONTR&Oacute; CONTRATO");
      }
    } catch (ExceptionComercial ec) {
      respuesta.setMensaje(ec.toString());
      respuesta.setId(TO_Respuesta.FRACASO);
    } catch (Exception ex) {
      respuesta.setMensaje(ex.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn("obtenerSolServFromOficioRpta.htm", ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarDuplicado.htm")
  public @ResponseBody String buscarDuplicado(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    TbSolicitudServicio tbSolcitudServ = null;
    try {
      String numDuplicado = Util_Request.getString(request, "numDuplicado");
      int anioDocumento = Util_Request.getInt(request, "anioDocumento") == null ? -1
          : Util_Request.getInt(request, "anioDocumento");
      int opcionDuplicado = Util_Request.getInt(request, "opcionDuplicado");
      Long idCorrZonal = Util_Request.getLong(request, "idCorrZonal");
      List<TbSolicitudServiciosSolicitados> listServiciosSolicitados = null;
      String tipoServicioSolicitado = "";
      String opcionImpresion = "";
      Parametro tipoAnexo = null;
      switch (opcionDuplicado) {
        case 1: {
          tbSolcitudServ = delegateMAC.buscarSolicitudServicio(Long.parseLong(numDuplicado));
          if (tbSolcitudServ != null) {
            listServiciosSolicitados =
                delegateMAC.buscarSolicitudServiciosSolicitados(tbSolcitudServ.getNumSolicitud());
            if (listServiciosSolicitados != null) {
              for (TbSolicitudServiciosSolicitados tmp : listServiciosSolicitados) {
                int idtipServi = tmp.getTbSolicitudServiciosSolicitadosPK().getNumServicio();
                if (idtipServi == Parametro.SERVICIO_FactibilidadAgua.getInt()
                    || idtipServi == Parametro.SERVICIO_FactibilidadDesague.getInt()
                    || idtipServi == Parametro.SERVICIO_FactibilidadAgua1a3UnidadesUso.getInt()
                    || idtipServi == Parametro.SERVICIO_FactibilidadAgua4a100UnidadesUso.getInt()
                    || idtipServi == Parametro.SERVICIO_FactibilidadAgua101a500UnidadesUso.getInt()
                    || idtipServi == Parametro.SERVICIO_FactibilidadAgua500amasUnidadesUso.getInt()
                    || idtipServi == Parametro.SERVICIO_FactibilidadDesague1a3UnidadesUso.getInt()
                    || idtipServi == Parametro.SERVICIO_FactibilidadDesague4a100UnidadesUso.getInt()
                    || idtipServi == Parametro.SERVICIO_FactibilidadDesague101a500UnidadesUso
                        .getInt()
                    || idtipServi == Parametro.SERVICIO_FactibilidadDesague500amasUnidadesUso
                        .getInt()
                    || idtipServi == Parametro.SERVICIO_CertificadoFactibilidadAgua.getInt()
                    || idtipServi == Parametro.SERVICIO_CertificadoFactibilidadDesague.getInt()
                    || idtipServi == Parametro.SERVICIO_DerechoInscripcionConexionesMasivas.getInt()
                    || idtipServi == Parametro.SERVICIO_ReaperturaConexionesNuevosClientes.getInt()
                    || idtipServi == Parametro.SERVICIO_SolicitudVerificacionPosterior.getInt()) {
                  tipoServicioSolicitado =
                      String.valueOf(tmp.getTbSolicitudServiciosSolicitadosPK().getNumServicio());
                  break;
                }
              }
            }
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(tipoServicioSolicitado);
            respuesta.setMensaje("NUM. DE SOLICITUD ENCONTRADA");
          } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("NUM. DE SOLICITUD NO EXISTE");
          }
          break;
        }
        case 2: {
          TbContratoSuministro tbContratoSuministroPendiente =
              delegateMAC.buscarContrato(Integer.parseInt(numDuplicado));
          if (tbContratoSuministroPendiente != null) {
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("NUM. DE CONTRATO ENCONTRADO");
          } else {
            TbContratoSuministroPendiente pendiente =
                delegateMAC.buscarContratoPendiente(Integer.parseInt(numDuplicado));
            if (pendiente != null) {
              respuesta.setId(TO_Respuesta.EXITO);
              respuesta.setMensaje("NUM. DE CONTRATO ENCONTRADO");
            } else {
              respuesta.setId(TO_Respuesta.FRACASO);
              respuesta.setMensaje("NUM. DE CONTRATO NO EXISTE");
            }
          }
          break;
        }
        case 3: {
          tbSolcitudServ = delegateMAC.buscarSolicitudServicio(Long.parseLong(numDuplicado));
          if (tbSolcitudServ != null) {
            TbReciboColateral tbReciboColateral =
                delegateMAC.buscarReciboColateral(Long.parseLong(numDuplicado));
            if (tbReciboColateral != null) {
              respuesta.setId(TO_Respuesta.EXITO);
              respuesta.setMensaje("NUM. DE RECIBO COLATERAL ENCONTRADO");
            } else {
              respuesta.setId(TO_Respuesta.FRACASO);
              respuesta.setMensaje("NUM. DE RECIBO COLATERAL NO EXISTE");
            }
          } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("NUM. DE SOLICITUD NO EXISTE");
          }
          break;
        }
        case 4: {
          TbOficioRpta tbOficioRpta = delegateMAC.buscarTbOficioRpta(Long.valueOf(numDuplicado),
              anioDocumento, idCorrZonal);
          if (tbOficioRpta != null) {
            if (Boolean.TRUE == tbOficioRpta.getFlagAnulado()) {
              respuesta.setId(TO_Respuesta.FRACASO);
              respuesta.setMensaje("EL OFICIO DE RESPUESTA SE ENCUENTA ANULADO");
            } else if (tbOficioRpta.getOficioAsunto().indexOf("CERTIFICADO") == -1) {
              respuesta.setId(TO_Respuesta.EXITO);
              respuesta.setData("" + tbOficioRpta.getTbOficioRptaPK().getOficioNumero());
              respuesta.setMensaje("NUM. DE OFICIO DE RESPUESTA ENCONTRADO");
            } else {
              respuesta.setId(TO_Respuesta.FRACASO);
              respuesta.setMensaje(
                  "LA SOLICITUD VINCULADA A ESTE OFICIO SOLICITA CERTIFICADO DE FACTIBILIDAD. IR A OPCION CERTIFICADO DE FACTIBILIDAD");
            }
          } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("NUM. DE OFICIO DE RESPUESTA NO ENCONTRADO");
          }
          break;
        }
        case 5: {
          TbFactibilidad buscarFactibilidad =
              delegateCatastro.buscarFactibilidadxNumSolicitud(Long.parseLong(numDuplicado));
          if (buscarFactibilidad != null) {
            respuesta.setData(buscarFactibilidad.getNumFactibilidad().toString());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("FACTIBILIDAD ENCONTRADA. FACTIBILIDAD Nro "
                + buscarFactibilidad.getNumFactibilidad());
          } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("FACTIBILIDAD NO ENCONTRADA");
          }
          break;
        }
        case 6: {
          String s1 = "", s2 = "", s3 = "";
          StringTokenizer st = new StringTokenizer(numDuplicado, "-");
          s1 = st.nextToken();
          s1 = "000" + s1;
          s1 = s1.substring(s1.length() - 3);
          s2 = st.nextToken();
          s2 = "00000000" + s2;
          s2 = s2.substring(s2.length() - 8);
          s3 = st.nextToken();
          s3 = "00" + s3;
          s3 = s3.substring(s3.length() - 2);
          TbReciboColateral recibocolateraltemporal =
              delegateRecaudacion.buscarReciboColateral(s1, s2, s3);
          if (recibocolateraltemporal != null) {
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(
                recibocolateraltemporal.getTbSolicitudServicio().getTbOficioRpta() != null ? "true"
                    : "false");
            respuesta.setMensaje("NUM. DE RECIBO ENCONTRADO");
          } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("NUM. DE RECIBO NO ENCONTRADO");
          }
          break;
        }
        case 7:
        case 8: {
          TbContratoSuministro tbContratoSuministroPendiente =
              delegateMAC.buscarContrato(Integer.parseInt(numDuplicado));
          if (tbContratoSuministroPendiente != null) {
            List<TbConveniosSuministro> tbConveniosSuministro =
                delegateMAC.buscarConvenioFactibilidad_NumInscripcion(
                    tbContratoSuministroPendiente.getNumInscripcion());
            if (tbConveniosSuministro != null && !tbConveniosSuministro.isEmpty()) {
              respuesta.setId(TO_Respuesta.EXITO);
              respuesta
                  .setMensaje("NUM. DE CONTRATO DE SUMINISTRO TIENE CONVENIO DE FACTIBILIDAD NUM. "
                      + tbConveniosSuministro.get(0).getTbConvenio().getIdCorrConvenios());
            } else {
              respuesta.setId(TO_Respuesta.FRACASO);
              respuesta.setMensaje(
                  "NUM. DE CONTRATO DE SUMINISTRO NO TIENE CONVENIO POR NUEVA CONEXIÓN GENERADO");
            }

          } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("NUM. DE CONTRATO DE SUMINISTRO NO EXISTE");
          }
          break;
        }
        case 9: {
          TbSolicitudServicio solicitudServicio =
              delegateMAC.buscarSolicitudServicio(Long.parseLong(numDuplicado));
          if (solicitudServicio != null) {
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("NUM. DE SOLICITUD ENCONTRADO.");
          } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("NUM. DE SOLICITUD DE SERVICIO NO EXISTE");
          }
        }
          break;
        case 10: {
          TbConvenio convenio = delegateMAC.buscarConvenio(Long.parseLong(numDuplicado));
          if (convenio != null) {

            // if (delegateMAC.is_existeDeclaracionJuradaConvenio(convenio.getIdCorrConvenios())) {
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("NUM. DE CONVENIO ENCONTRADO.");
            // } else {
            // respuesta.setId(TO_Respuesta.FRACASO);
            // respuesta.setMensaje("CONVENIO NO PRESENTA DECLARACION JURADA");
            // }

          } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("NUM. DE CONVENIO NO EXISTE");
          }
        }
          break;
        case 11: {
          TbReclamo tbReclamo = delegateReclamos.buscarTbReclamo(Long.valueOf(numDuplicado));
          if (tbReclamo != null) {
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("NUM. DE RECLAMO ENCONTRADO.");
          } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("NUM. RECLAMO NO ENCONTRADO");
          }
        }
          break;
        case 12:
          Problema problema = delegateReclamos.buscarProblema(Long.valueOf(numDuplicado));
          if (problema != null) {
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(problema.getIdTipoProblemaT());
            respuesta.setMensaje("PROBLEMA ENCONTRADO");
          } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("PROBLEMA NO ENCONTRADO");
          }
          break;
        case 13:
          PojoReclamo pReclamo = delegateReclamos.buscarPojoReclamo(Long.valueOf(numDuplicado));
          if (pReclamo != null) {
            JSONObject json_object = new JSONObject();
            // Clasificacion antigua.
            // json_object.put("flagReclamoRelativoFacturacion",
            // pReclamo.getIdTipoReclamo().equals(Parametro.IdTipoProblemaReclamo_COMERCIAL_RF.getVal()));
            // SI ES RELATIVO A LA FACTURACION SE VERIFICA CUANDO SE IMPRIME DUPLICADO
            // son_object.put("flagRequiereInspeccion", pReclamo.getRequiereInspeccion());
            // json_object.put("flagReclamoRelativoFacturacion",
            // pReclamo.getIdTipoReclamo().equals(Parametro.IdTipoReclamo_PARTICULAR_COMERCIAL_RF.getVal()));
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(json_object).toString());
            respuesta.setMensaje("NUM. DE RECLAMO ENCONTRADO.");
          } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("NUM. RECLAMO NO ENCONTRADO");
          }
          break;
        case 14:
          opcionImpresion = Util_Request.getString(request, "anexoDocumento");
          TbNegociacion tbNegociacion = null;
          if (Parametro.IdAnexo_RECLAMO.compare(opcionImpresion)) {
            TbReclamo tbReclamo = delegateReclamos.buscarTbReclamo(Long.valueOf(numDuplicado));
            if (tbReclamo != null) {
              tbNegociacion = tbReclamo.getTbNegociacion();
              if (tbNegociacion != null) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(tbNegociacion.getIdCorrNegociacion().toString());
                respuesta
                    .setMensaje("NEGOCIACION ENCONTRADA A PARTIR DE RECLAMO NUM. " + numDuplicado);
              } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje(
                    "NEGOCIACION NO ENCONTRADA A PARTIR DE RECLAMO NUM. " + numDuplicado);
              }
            } else {
              respuesta.setId(TO_Respuesta.FRACASO);
              respuesta.setMensaje("RECLAMO NO ENCONTRADO");
            }
          } else if (Parametro.IdAnexo_RECURSO_RECONSIDERACION.compare(opcionImpresion)) {
            TbRecursoReconsideracion tbRecursoReconsideracion =
                delegateReclamos.buscarTbRecursoReconsideracion(Long.valueOf(numDuplicado));
            if (tbRecursoReconsideracion != null) {
              tbNegociacion = tbRecursoReconsideracion.getTbNegociacion();
              if (tbNegociacion != null) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(tbNegociacion.getIdCorrNegociacion().toString());
                respuesta.setMensaje(
                    "NEGOCIACION ENCONTRADA A PARTIR DE RECONSIDERACION NUM. " + numDuplicado);
              } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje(
                    "NEGOCIACION NO ENCONTRADA A PARTIR DE RECONSIDERACION NUM. " + numDuplicado);
              }
            } else {
              respuesta.setId(TO_Respuesta.FRACASO);
              respuesta.setMensaje("RECURSO DE RECONSIDERACION NO ENCONTRADO");
            }
          }
          break;
        case 15:
          TbRecursoReconsideracion tbRecursoReconsideracion =
              delegateReclamos.buscarTbRecursoReconsideracion(Long.valueOf(numDuplicado));
          if (tbRecursoReconsideracion != null) {
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(tbRecursoReconsideracion.getFlagEsExtemporaneo().toString());
            respuesta.setMensaje("RECURSO DE RECONSIDERACION ENCONTRADO");
          } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("RECURSO DE RECONSIDERACION NO ENCONTRADO");
          }
          break;
        case 16:
          TbRecursoApelacion tbRecursoApelacion =
              delegateReclamos.buscarTbRecursoApelacion(Long.valueOf(numDuplicado));
          if (tbRecursoApelacion != null) {
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(tbRecursoApelacion.getFlagEsExtemporaneo().toString());
            respuesta.setMensaje("RECURSO DE APELACION ENCONTRADO");
          } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("RECURSO DE APELACION NO ENCONTRADO");
          }
          break;
        case 17:
          opcionImpresion = Util_Request.getString(request, "anexoDocumento");
          tipoAnexo = Parametro.getAnexoDocumento(opcionImpresion);
          TbReclamoActaExtrajudicial tbActaExtrajudicial;
          switch (tipoAnexo) {
            case IdAnexo_RECLAMO:
              TbReclamo tbReclamo = delegateReclamos.buscarTbReclamo(Long.valueOf(numDuplicado));
              if (tbReclamo != null) {
                if (tbReclamo.getFlagTieneActaExtrajudicial() != null
                    && tbReclamo.getFlagTieneActaExtrajudicial()) {
                  tbActaExtrajudicial = tbReclamo.getTbReclamoActaExtrajudicial();
                  if (tbActaExtrajudicial != null) {
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setData(
                        tbActaExtrajudicial.getIdCorrReclamoActaExtrajudicial().toString());
                    respuesta.setMensaje("ACTA EXTRAJUDICIAL ENCONTRADA");
                  } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("ACTA EXTRAJUDICIAL NO ENCONTRADA");
                  }
                } else {
                  respuesta.setId(TO_Respuesta.FRACASO);
                  respuesta.setMensaje("RECLAMO " + numDuplicado + " NO TIENE  ACTA EXTRAJUDICIAL");
                }
              } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("RECLAMO NO ENCONTRADO");
              }
              break;
            case IdAnexo_RECURSO_RECONSIDERACION:
              /* AUN NO SE GENERAN ACTAS POR RECONSIDERACION Y OTROS ANEXO */
              break;
          }
          break;
        case 18:
          String idsVales = delegateMAC.buscarValesAImprimir(Long.valueOf(numDuplicado));
          if (!idsVales.isEmpty()) {
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje(
                String.format("SE ENCONTRARON LOS VALES DE LA SOLICITUD DE VENTA DE AGUA N&deg; %s",
                    numDuplicado));
            respuesta.setData(idsVales);
          } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(String.format(
                "NO EXISTEN VALES EMITIDOS DE LA SOLICITUD DE VENTA DE AGUA N&deg; %s",
                numDuplicado));
          }
          break;
        case 19:
          opcionImpresion = Util_Request.getString(request, "anexoDocumento");
          tipoAnexo = Parametro.getAnexoDocumento(opcionImpresion);
          TbRecursoApelacionResolucionSunass resolucion = null;
          switch (tipoAnexo) {
            case IdAnexo_RESOLUCION_SUNASS:
              // recibe numero y año de resolucion de sunass
              resolucion = apelacionBusinessLocal.buscarResolucionSunassByNumeroAnio(numDuplicado,
                  anioDocumento);
              if (resolucion == null) {
                int c = numDuplicado.length();
                while (c < 5) {
                  numDuplicado = "0" + numDuplicado;
                  c++;
                }
                resolucion = apelacionBusinessLocal.buscarResolucionSunassByNumeroAnio(numDuplicado,
                    anioDocumento);
              }
              break;
            case IdAnexo_RECURSO_APELACION:
              // recibe numero de apelacion
              resolucion = apelacionBusinessLocal
                  .buscarResolucionSunassByApelacion(Long.valueOf(numDuplicado));
              break;
            case IdAnexo_RECLAMO:
              // recibe numero de reclamo
              resolucion = apelacionBusinessLocal
                  .buscarResolucionSunassByReclamo(Long.valueOf(numDuplicado));
              break;
          }
          if (resolucion == null) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setData("");
            respuesta.setMensaje("RESOLUCIÓN NO ENCONTRADA");
          } else {
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta
                .setData("" + resolucion.getTbRecursoApelacion().getTbReclamo().getIdCorrReclamo());
            respuesta.setMensaje("RESOLUCIÓN ENCONTRADA");
          }
          break;
        case 20:
          TbReclamo tbReclamo = delegateReclamos.buscarTbReclamo(Long.valueOf(numDuplicado));
          if (tbReclamo != null) {
            if (tbReclamo.getFlagReclamoFinalizado()) {
              if (tbReclamo.getIdTipoFinalizacionReclamoT() == 1
                  || tbReclamo.getIdTipoFinalizacionReclamoT() == 2
                  || tbReclamo.getIdTipoFinalizacionReclamoT() == 3) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("NUM. DE RECLAMO ENCONTRADO.");
              } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("RECLAMO Nro " + tbReclamo.getIdCorrReclamo()
                    + " NO HA FINALIZADO CON REFACTURACIÓN POR RECLAMO , REFACT. POR RECONSIDERACIÓN o REFACT. POR SOLICITUD APLICACIÓN");
              }
            } else {
              respuesta.setId(TO_Respuesta.FRACASO);
              respuesta
                  .setMensaje("RECLAMO Nro " + tbReclamo.getIdCorrReclamo() + " NO HA FINALIZADO");
            }
          } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("NUM. RECLAMO NO ENCONTRADO");
          }
          break;
        case 21:
          Integer idTipoDocumentoNotificarT =
              Util_Request.getInt(request, "idTipoDocumentoNotificarT");
          boolean esParaImprimirDuplicado = Boolean.TRUE;
          DatosDocumentoNotificar ddn = delegateMAC.buscarDatosDocumentoNotificar(
              idTipoDocumentoNotificarT, Long.parseLong(numDuplicado), esParaImprimirDuplicado);
          if (ddn != null) {
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData("" + ddn.getObjetoNegociacion().getToReclamosResoluciones()
                .getIdCorrReclamoResolucion());
            respuesta.setMensaje("CÉDULA ENCONTRADA.");
          } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("CÉDULA NO ENCONTRADA");
          }
          break;
        case 22:
          opcionImpresion = Util_Request.getString(request, "anexoDocumento");
          tipoAnexo = Parametro.getAnexoDocumento(opcionImpresion);
          TbInformeTecnicoOperacional informe = null;
          switch (tipoAnexo) {
            case IdAnexo_INFORME_TECNICO_OPERACIONAL:
              informe = delegateMAC.buscarInformeOperacional(Long.parseLong(numDuplicado));
              break;
            case IdAnexo_RECLAMO:
              informe =
                  delegateMAC.buscarInformeOperacionalByNumReclamo(Long.parseLong(numDuplicado));
              break;
          }
          if (informe != null) {
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData("" + informe.getNumReclamo());
            respuesta
                .setMensaje("NUM." + numDuplicado + " DE INFORME TECNICO OPERACIONAL ENCONTRADO ");
          } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(
                "NUM." + numDuplicado + " DE INFORME TECNICO OPERACIONAL NO ENCONTRADO");
          }
          break;
        case 23:
          TbQueja tbQueja = delegateReclamos.buscarQueja(Long.parseLong(numDuplicado));
          if (tbQueja != null) {
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("NUM. DE QUEJA ENCONTRADO ");
          } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("LA QUEJA NO EXISTE");
          }
          break;
      }
    } catch (ExceptionComercial _e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(_e.getMessage());
      verlog.warn(_e.toString(), _e);
    } catch (NumberFormatException ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: NUM. DE DUPLICADO NO ES UN NÚMERO VÁLIDO");
      verlog.warn(ex.toString(), ex);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
      ex.printStackTrace();
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarSolicitudesPorFecha.htm")
  public @ResponseBody String buscarSolicitudesPorFecha(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    String $fechaFin = Util_Request.getString(request, "fechaFin");
    String $fechaInicio = Util_Request.getString(request, "fechaInicio");
    Date fechaFin = null;
    Date fechaInicio = null;
    try {
      if ($fechaFin != null) {
        fechaFin = Fecha.getDate($fechaFin);
      }
      if ($fechaInicio != null) {
        fechaInicio = Fecha.getDate($fechaInicio);
      }
      List<Solicitud> listaSolicitudes =
          delegateMAC.buscarSolicitudesPorFecha(fechaInicio, fechaFin);
      if (!listaSolicitudes.isEmpty()) {
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("SE HA ENCONTRADO " + listaSolicitudes.size() + " SOLICITUD(ES)");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("NO SE HAN ENCONTRADO SOLICITUDES");
      }
      respuesta.setData(JSONSerializer.toJSON(listaSolicitudes).toString());
    } catch (RuntimeException ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarRecursoApelacionPorReclamoParaRegistrarResolucionSunass.htm")
  public @ResponseBody String buscarRecursoApelacionPorReclamoParaRegistrarResolucionSunass(
      ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();

    try {
      Long numReclamo = Util_Request.getLong(request, "numReclamo");
      TO_RecursoApelacion objRecursoApelacion =
          delegateMAC.buscarRecursoApelacionPorReclamoParaRegistrarResolucionSunass(numReclamo);
      if (objRecursoApelacion != null) {
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("SE HA ENCONTRADO RECURSO APELACI&Oacute;N Nro "
            + objRecursoApelacion.getNumeroRecursoApelacion());
        respuesta.setData(JSONSerializer.toJSON(objRecursoApelacion).toString());
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("RECLAMO Nro " + numReclamo + " NO TIENE RESOLUCIÓN APELADA.");
      }

    } catch (ExceptionComercial e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(e.getMessage());
      verlog.warn(e.toString(), e);
    } catch (RuntimeException ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } catch (Exception ex) {
      ex.printStackTrace();
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "viewComplementariosSolicitudServicio.htm")
  public String viewComplementariosSolicitudServicio(ModelMap modelo, HttpServletRequest request,
      HttpServletResponse response) {
    String numServicio = Util_Request.getString(request, "numServicio");
    String parametrosRequest = Util_Request.getString(request, "parametros") == null ? "[]"
        : Util_Request.getString(request, "parametros");
    JSONArray arrayParametros = JSONArray.fromObject(parametrosRequest);
    String parametrosRequestUVM = Util_Request.getString(request, "tiposUVM") == null ? "[]"
        : Util_Request.getString(request, "tiposUVM");
    JSONArray arrayParametrosUVM = JSONArray.fromObject(parametrosRequestUVM);
    String view = "";
    try {
      Parametro par = Parametro.getServicioComplementarioSolicitudServicio(numServicio);
      Map parametros = Utiles_Varios.obtenerParametrosRequestFromArrayJSON(arrayParametros);
      switch (par) {
        case SERVICIO_VENTA_BASES:
          modelo.put("listaBases", delegateMAC.getListaBasesVenta(false));
          view = "/flujo/mac_ingresoSolicitudServicioConCostoCompBases";
          break;
        case SERVICIO_LucroCesante:
        case SERVICIO_RecuperoConsumoIndebidoAgua:
          modelo.put("listaBases", delegateMAC.getListaBasesVenta(false));
          view = "/flujo/mac_ingresoSolicitudServicioComplemetarioConCosto";
          break;
        case SERVICIO_DENUNCIA_ROBO_MEDIDOR_AGUA:
          modelo.put("idMedidor", parametros.get("idMedidor"));
          view = "/flujo/mac_ingresoSolicitudServicioSinCostoCompRoboMedidor";
          break;
        case SERVICIO_SolicitudVerificacionPosterior:
          modelo.put("listaTipos", arrayParametrosUVM);
          view = "/flujo/mac_ingresoSolicitudServicioSinCostoCompVerificacionPosterior";
          break;
      }

    } catch (Exception r) {
      verlog.warn(r.toString(), r);
      return "#";
    }
    return view;
  }

  @RequestMapping(value = "guardarBaseVenta.htm")
  public @ResponseBody String guardarBaseVenta(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long idBase = Util_Request.getLong(request, "idBase");
      String descripcion = Util_Request.getString(request, "descripcion");
      boolean habilitado = Util_Request.getBoolean(request, "habilitado");
      double costo = Util_Request.getDouble(request, "costo");

      TO_BasesEnVenta tbBasesEnVenta = new TO_BasesEnVenta();
      tbBasesEnVenta.setDescripcion(descripcion);
      tbBasesEnVenta.setFlagHabilitado(habilitado);
      tbBasesEnVenta.setPrecioSinIgv(BigDecimal.valueOf(costo));
      tbBasesEnVenta.setIdCorrTbBasesEnVenta(idBase);
      if (idBase == -1) {
        delegateMAC.guardarBaseVenta(tbBasesEnVenta);
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("SE HA REGISTRADO SATISFACTORIAMENTE LA BASE EN VENTA");
      } else {
        delegateMAC.actualizarBaseVenta(tbBasesEnVenta);
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("SE HA ACTUALIZADO SATISFACTORIAMENTE LA BASE EN VENTA");
      }
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "obtenerDatosConvenioEncargatura.htm")
  public @ResponseBody String obtenerDatosConvenioEncargatura(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      List<ConvenioEncargatura> listaConvenioEncargaturas =
          delegateMAC.buscarListaTbConvenioEncargadura();
      if (listaConvenioEncargaturas != null) {
        String data = JSONSerializer.toJSON(listaConvenioEncargaturas).toString();
        respuesta.setData(data);
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta
            .setMensaje("SE HA ENCONTRADO " + listaConvenioEncargaturas.size() + " PROYECTO(S)");
      } else {
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("NO SE HAN ENCONTRADO PROYECTOS");
      }
    } catch (RuntimeException ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } catch (Exception ex) {

      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "registrarProyectoConvenioEncargatura.htm")
  public @ResponseBody String registrarProyectoConvenioEncargatura(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      JSONObject jsonProyecto = JSONObject.fromObject(request.getParameter("objProyecto"));
      ConvenioEncargatura convenioEncargatura =
          (ConvenioEncargatura) JSONObject.toBean(jsonProyecto, ConvenioEncargatura.class);
      TbConvenioEncargatura tbConvenioEncargatura =
          delegateMAC.registrarConvenioEncargatura(convenioEncargatura);

      respuesta.setId(TO_Respuesta.EXITO);

      respuesta.setMensaje("SE HA REGISTRADO SATISFACTORIAMENTE EL PROYECTO: "
          + tbConvenioEncargatura.getIdCorrConvenioEncargatura());
    } catch (RuntimeException ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "registrarRecursoApelacionResolucionSunass.htm")
  public @ResponseBody String registrarRecursoApelacionResolucionSunass(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long resolucionApelada = Long.parseLong(request.getParameter("resolucionApelada"));
      Long pkRecursoApelacion = delegateMAC.getIdCorrRecursoApelacion(resolucionApelada);
      if (pkRecursoApelacion != null) {
        String numero = Util_Request.getString(request, "numero");
        String anio = Util_Request.getString(request, "anio");
        String idTipoSala = Util_Request.getString(request, "idTipoSala");
        String fechaEmision = Util_Request.getString(request, "fechaEmision");
        String fechaRecepcion = Util_Request.getString(request, "fechaRecepcion");
        String visto = Util_Request.getString(request, "visto");
        String materiaControvertida = Util_Request.getString(request, "materiaControvertida");
        String analisis = Util_Request.getString(request, "analisis");
        String observacion = Util_Request.getString(request, "observacion");/**/
        Boolean reingreso = Util_Request.getBoolean(request, "reingreso");
        Date fechaHoraInicioAtencion = Util_Request.getDateFormato(request,
            "fechaHoraInicioAtencion", Fecha.DATE_FORMAT_NOW_MSEC);
        JSONArray arrayArticulos = JSONArray.fromObject(request.getParameter("listaArticulos"));

        RecursoApelacionResolucionSunass objRARS = new RecursoApelacionResolucionSunass();
        objRARS.setAnio(anio);
        objRARS.setIdTipoSalaT(idTipoSala);
        objRARS.setFechaRecepcion(fechaRecepcion);
        objRARS.setVisto(visto);
        objRARS.setMateriaControvertida(materiaControvertida);
        objRARS.setAnalisis(analisis);
        objRARS.setFechaEmision(fechaEmision);
        objRARS.setId_corr_recurso_apelacion(pkRecursoApelacion);
        objRARS.setNumero(numero);
        objRARS.setObservacion(observacion);
        objRARS.setReingreso(reingreso);
        objRARS.setResolucionSunass(
            "RESOLUCIÓN Nro " + String.format("%05d", Integer.parseInt(numero)) + "-" + anio
                + "-SUNASS/TRASS/SALA " + (Parametro.getTipoSala(idTipoSala)).getDescripcion());
        objRARS.setResolucionSunassArticulos(arrayArticulos);
        objRARS.setFechaHoraInicioAtencion(fechaHoraInicioAtencion);
        delegateMAC.registrarRecursoApelacionResolucionSunass(objRARS);
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje(
            "SE HA REGISTRADO SATISFACTORIAMENTE LA RESOLUCI\u00D3N SUNASS DE RECURSO DE APELACIÓN Nro "
                + pkRecursoApelacion);
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("No Existe Resolucion apelada.");
      }
    } catch (ExceptionComercial ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarSolicitudesPorDocumento.htm")
  public @ResponseBody String buscarSolicitudesPorDocumento(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    String idTipoDoc = Util_Request.getString(request, "tipoDoc");
    String doc = Util_Request.getString(request, "doc");
    try {
      List<Solicitud> listaSolicitudes = delegateMAC.buscarSolicitudesPorDocumento(idTipoDoc, doc);
      if (!listaSolicitudes.isEmpty()) {
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("SE HA ENCONTRADO " + listaSolicitudes.size() + " SOLICITUD(ES)");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("NO SE HAN ENCONTRADO SOLICITUDES");
      }
      respuesta.setData(JSONSerializer.toJSON(listaSolicitudes).toString());
    } catch (RuntimeException ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "obtenerEstadosArticulo.htm")
  public @ResponseBody String obtenerEstadosArticulo(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      List<TO_EstadoArticulo> lista = delegateMAC.listAllEstadoArticulo();
      if (!lista.isEmpty()) {
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("SE HA ENCONTRADO " + lista.size() + " ESTADO DE ARTICULOS");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("NO SE HAN ENCONTRADO ESTADO DE ARTICULOS");
      }
      respuesta.setData(JSONSerializer.toJSON(lista).toString());
    } catch (RuntimeException ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarSolicitudesPorNombreSolicitante.htm")
  public @ResponseBody String buscarSolicitudesPorNombreSolicitante(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    String nombreSolicitante = Util_Request.getString(request, "nombreSolicitante");
    try {
      List<Solicitud> listaSolicitudes =
          delegateMAC.buscarSolicitudesPorNombreSolicitante(nombreSolicitante);
      if (!listaSolicitudes.isEmpty() && listaSolicitudes != null) {
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("SE HA ENCONTRADO " + listaSolicitudes.size() + " SOLICITUD(ES)");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("NO SE HAN ENCONTRADO SOLICITUDES");
      }
      respuesta.setData(JSONSerializer.toJSON(listaSolicitudes).toString());
    } catch (RuntimeException ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  //
  @RequestMapping(value = "anularSolicitudServicio.htm")
  public @ResponseBody String anularSolicitudServicio(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numSolicitud = Util_Request.getLong(request, "numSolicitud");
      String motivo = Util_Request.getStringUpper(request, "motivo");
      motivo = (motivo.length() > 512) ? motivo.substring(0, 512) : motivo;
      delegateMAC.anularSolicitudServicio(numSolicitud, motivo);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE HA ANULADO SATISFACTORIAMENTE LA SOLICITUD DE SERVICIOS ");
    } catch (ExceptionComercial ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarSolicitudServicioAnular.htm")
  public @ResponseBody String buscarSolicitudServicio(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numSolicitud = Util_Request.getLong(request, "numSolicitud");
      TO_SolicitudServicioMin tossm = delegateMAC.buscarSolicitudServicioAnular(numSolicitud);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE ENCONTRO LA SOLICITUD DE SERVICIOS");
      respuesta.setData(JSONSerializer.toJSON(tossm).toString());
    } catch (RuntimeException ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarSolicitudes.htm")
  public @ResponseBody String buscarSolicitudes(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    String idTipoDoc = Util_Request.getString(request, "tipoDoc");
    String doc = Util_Request.getString(request, "doc");
    String $fechaFin = Util_Request.getString(request, "fechaFin");
    String $fechaInicio = Util_Request.getString(request, "fechaInicio");
    Date fechaFin = null;
    Date fechaInicio = null;
    try {
      if ($fechaFin != null) {
        fechaFin = Fecha.getDate($fechaFin);
      }
      if ($fechaInicio != null) {
        fechaInicio = Fecha.getDate($fechaInicio);
      }
      List<Solicitud> listaSolicitudes =
          delegateMAC.buscarSolicitudes(idTipoDoc, doc, fechaInicio, fechaFin);
      if (!listaSolicitudes.isEmpty()) {
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("SE HA ENCONTRADO " + listaSolicitudes.size() + " SOLICITUD(ES)");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("NO SE HAN ENCONTRADO SOLICITUDES");
      }
      respuesta.setData(JSONSerializer.toJSON(listaSolicitudes).toString());
    } catch (RuntimeException ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "verificarDisponibilidadConvenio.htm")
  public @ResponseBody String evaluarConvenio(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      int idTipoConvenio = Parametro.IdTipoConvenio_POR_DEUDA.getInt();
      RespuestaData rptaConvenioSuministro =
          delegateMAC.verificarDisponibilidadConvenio(numInscripcion, idTipoConvenio);
      respuesta.setData(JSONSerializer.toJSON(rptaConvenioSuministro).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SUMINISTRO ENCONTRADO");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("verificarDisponibilidadConvenio.htm --------- " + ec.getMessage(), ec);

    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "obtenerListaCategorias.htm")
  public @ResponseBody String obtenerListaCategorias(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      int idTipoConvenio = Parametro.IdTipoConvenio_POR_DEUDA.getInt();
      RespuestaData rptaConvenioSuministro =
          delegateMAC.getListaCategoriasSuministro(numInscripcion);
      respuesta.setData(JSONSerializer.toJSON(rptaConvenioSuministro).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SUMINISTRO ENCONTRADO");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("obtenerListaCategorias.htm --------- " + ec.getMessage(), ec);

    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "registrarConvenio.htm")
  public @ResponseBody String registrarConvenio(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String idTipoConvenio = Util_Request.getString(request, "idTipoConvenio");
      String idTipoSolicitanteConvenio =
          Util_Request.getString(request, "idTipoSolicitanteConvenio");
      long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      JSONObject jsonConvenioCuota =
          JSONObject.fromObject(request.getParameter("objConvenioCuota"));
      JSONObject jsonSolicitante = JSONObject.fromObject(request.getParameter("objSolicitante"));
      // boolean solicitaReapertura = Util_Request.getBoolean(request, "solReapertura");
      ConvenioCuota convenioCuota =
          (ConvenioCuota) JSONObject.toBean(jsonConvenioCuota, ConvenioCuota.class);
      DatoSolicitanteDeclaraciones solicitante = (DatoSolicitanteDeclaraciones) JSONObject
          .toBean(jsonSolicitante, DatoSolicitanteDeclaraciones.class);
      String idsRec = Util_Request.getString(request, "idsRec");
      String lConvenios = Util_Request.getString(request, "listaConvenios");
      JSONObject jo = JSONObject.fromObject(idsRec);
      JSONArray jafac = JSONArray.fromObject(jo.get("idsRecFac"));
      JSONArray janota = JSONArray.fromObject(jo.get("idsRecNota"));
      JSONArray jacol = JSONArray.fromObject(jo.get("idsRecCol"));
      JSONArray janotacobranza = JSONArray.fromObject(jo.get("idsRecNotaCobranza"));
      JSONArray jaconvenios = JSONArray.fromObject(lConvenios);
      List<Long> arrayIdsRecFac = new ArrayList<Long>(1);
      List<Long> arrayIdsRecNota = new ArrayList<Long>(1);
      List<Long> arrayIdsRecCol = new ArrayList<Long>(1);
      List<Long> arrayIdsRecNotaCobranza = new ArrayList<Long>(1);
      List<Long> arrayConvenios = new ArrayList<Long>(1);
      for (Iterator it = jafac.iterator(); it.hasNext();) {
        Long valueOf = Long.valueOf(it.next().toString());
        arrayIdsRecFac.add(valueOf);
      }

      for (Iterator it = janota.iterator(); it.hasNext();) {
        Long valueOf = Long.valueOf(it.next().toString());
        arrayIdsRecNota.add(valueOf);
      }

      for (Iterator it = jacol.iterator(); it.hasNext();) {
        Long valueOf = Long.valueOf(it.next().toString());
        arrayIdsRecCol.add(valueOf);
      }
      for (Iterator it = janotacobranza.iterator(); it.hasNext();) {
        Long valueOf = Long.valueOf(it.next().toString());
        arrayIdsRecNotaCobranza.add(valueOf);
      }
      for (Iterator it = jaconvenios.iterator(); it.hasNext();) {
        Long valueOf = Long.valueOf(it.next().toString());
        arrayConvenios.add(valueOf);
      }
      Parametro idTipoConvenioT = Parametro.getTipoConvenio(idTipoConvenio);
      Parametro idTipoSolicitanteConvenioT =
          Parametro.getTipoSolicitanteConvenio(idTipoSolicitanteConvenio);
      ObjetoRegistrarConvenio orc = new ObjetoRegistrarConvenio();

      orc.setListIdsRecFac(arrayIdsRecFac);
      orc.setListIdsRecNota(arrayIdsRecNota);
      orc.setListIdsRecCol(arrayIdsRecCol);
      orc.setListIdsRecNotaCobranza(arrayIdsRecNotaCobranza);
      orc.setListConvenios(arrayConvenios);
      orc.setIdTipoConvenioT(idTipoConvenioT);
      orc.setConvenioCuota(convenioCuota);
      orc.setIdTipoSolicitanteConvenioT(idTipoSolicitanteConvenioT);
      orc.setNumInscripcion(numInscripcion);
      // orc.setSolicitaReapertura(solicitaReapertura);
      orc.setSolicitante(solicitante);

      TbConvenio tbConvenio = delegateMAC.registrarConvenio(orc);
      long idCorrConvenios = tbConvenio.getIdCorrConvenios();
      Long idCorrTbNotaGenerada = orc.getIdCorrTbNotaGenerada();
      respuesta.setData(idCorrConvenios + "," + idCorrTbNotaGenerada);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta
          .setMensaje("SE HA REGISTRADO SATISFACTORIAMENTE EL CONVENIO NUMERO " + idCorrConvenios);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("registrarConvenio.htm --------- " + ec.getMessage(), ec);

    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "cargarRecibos_x_Suministros.htm")
  public @ResponseBody String cargarRecibos_x_Suministros(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta rpta = new TO_Respuesta();
    try {
      Long num_inscripcion = Util_Request.getLong(request, "num_inscripcion");
      int opcion = Util_Request.getInt(request, "opcion");
      String fecha1_s = request.getParameter("fecha1");
      String fecha2_s = request.getParameter("fecha2");
      TbSuministro suministro = delegateCatastro.consultarSuministro(num_inscripcion);
      List<mac_TableBeanBinding_Recibos_x_Suministro> lista = null;

      JSONArray data = new JSONArray();
      JSONObject obj_princ = new JSONObject();
      Date fecha1 = null;
      Date fecha2 = null;
      switch (opcion) {
        case 1: {
          fecha1 = null;
          fecha2 = null;
        }
          break;
        case 2: {
          fecha1 = new Fecha(fecha1_s).getDate();
          fecha2 = null;
        }
          break;
        case 3: {
          fecha1 = new Fecha(fecha1_s).getDate();
          fecha2 = new Fecha(fecha2_s).getDate();
        }
          break;
      }

      if (suministro == null) {
        rpta.setId(TO_Respuesta.FRACASO);
        rpta.setMensaje("SUMINISTRO NO SE ENCUENTRA REGISTRADO");
      } else {
        obj_princ.put("nombre", suministro.getNombreTitularSuministro());
        obj_princ.put("habilitado", suministro.getHabilitado());
        obj_princ.put("direccion", suministro.getDireccionPredio());
        obj_princ.put("cod_catastral",
            suministro.getIdProvincia() + "." + suministro.getIdDistrito() + "."
                + suministro.getIdSector() + "." + suministro.getIdManzana() + "."
                + suministro.getLote() + "." + suministro.getSublote());
        List<TbCategoria> listaCategorias;
        List<TO_ObjetoTipo> listCategorias;
        listaCategorias =
            delegateCatastro.obtenerCategoriasDelSuministro(suministro.getNumInscripcion());
        listCategorias = Utiles_Convert_Entidad_TO.convierteCategoriaATO(listaCategorias);
        obj_princ.put("listaCategorias", JSONSerializer.toJSON(listCategorias).toString());
        lista = delegateMAC.buscarRecibos_x_Suministro(num_inscripcion, fecha1, fecha2);
        for (mac_TableBeanBinding_Recibos_x_Suministro o : lista) {
          JSONObject jo = new JSONObject();
          jo.put("id_corr_recfac", o.getId_corr_recfac());
          jo.put("id_recibo",
              o.getReccol_serie() + "-" + o.getReccol_codigo() + "-" + o.getReccol_verificacion());
          jo.put("vencimiento", o.getVencimiento());
          jo.put("cancelado", o.getCancelado());
          jo.put("total", o.getTotal());
          jo.put("estado", o.getEstado());
          jo.put("cod_nota", o.getCod_nota());
          jo.put("total_pendiente", o.getTotalPendiente());
          jo.put("volumen_facturado", o.getVolumenFacturado());
          jo.put("tipo_consumo", o.getTipoConsumo());
          jo.put("lectura_anterior", o.getLecturaAnterior());
          jo.put("lectura_actual", o.getLecturaActual());
          data.add(jo);
        }
        obj_princ.put("data", JSONSerializer.toJSON(data).toString());
        rpta.setData(JSONSerializer.toJSON(obj_princ).toString());
        rpta.setMensaje("SUMINISTRO ENCONTRADO");
        rpta.setId(TO_Respuesta.EXITO);
      }
    } catch (ExceptionAdministrarSuministro ex) {
      rpta.setId(TO_Respuesta.FRACASO);
      rpta.setMensaje(ex.toString());
    } catch (ExceptionComercial ex) {
      rpta.setId(TO_Respuesta.FRACASO);
      rpta.setMensaje(ex.toString());
    } catch (Exception e) {
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje("EXCEPTION:" + e.toString());
      verlog.warn(e.toString(), e);

    }
    return JSONSerializer.toJSON(rpta).toString();
  }

  @RequestMapping(value = "cargarDetalleRecibos_x_Suministros.htm")
  public @ResponseBody String cargarDetalleRecibos_x_Suministros(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta rpta = new TO_Respuesta();
    try {
      Long id_corr_recfac = Util_Request.getLong(request, "id_corr_recfac");
      JSONArray data = new JSONArray();
      JSONObject objCabecera = new JSONObject();
      TbReciboFacturacion reciboFacturacion = delegateMAC.buscarReciboFacturacion(id_corr_recfac);
      List<mac_TableBeanBinding_Detalle_Recibos_x_Suministro> lista =
          delegateMAC.buscarDetalleReciboFacturacion_Pojo(id_corr_recfac);
      int i = 1;
      objCabecera.put("volumenAgua", reciboFacturacion.getVolumenAgua());
      objCabecera.put("volumenDesague", reciboFacturacion.getVolumenDesague());
      objCabecera.put("periodoReciboFacturacion",
          Utiles_Fecha_Cliente
              .getNombreMes(String.format("%02d", reciboFacturacion.getMesFacturacion())) + " "
              + reciboFacturacion.getAnioFacturacion());
      objCabecera.put("fechaEmision", new Fecha(reciboFacturacion.getFechaEmision()).getFecha());
      objCabecera.put("fechaVencimiento",
          new Fecha(reciboFacturacion.getFechaVencimiento()).getFecha());
      Parametro param = Parametro.getTipoOrigenConsumo(reciboFacturacion.getIdOrigenConsumoT());
      if (param == null) {
        objCabecera.put("origenConsumo", "");
      } else {
        objCabecera.put("origenConsumo", param.getDescripcion());
      }

      for (mac_TableBeanBinding_Detalle_Recibos_x_Suministro obj : lista) {
        JSONObject jo = new JSONObject();
        jo.put("id_cargo",
            obj.getMac_TableBeanBinding_Detalle_Recibos_x_SuministroPK().getCod_concepto());
        jo.put("cargo", obj.getMac_TableBeanBinding_Detalle_Recibos_x_SuministroPK()
            .getDescripcion().toUpperCase());
        jo.put("monto", (obj.getNo_imponible() == null ? 0 : obj.getNo_imponible().doubleValue())
            + (obj.getPrecio() == null ? 0 : obj.getPrecio().doubleValue()));
        jo.put("imponible", obj.getPrecio() != null);
        jo.put("detalle", true);
        data.add(jo);
      }

      JSONObject jo = new JSONObject();
      jo.put("id_cargo", "");
      jo.put("cargo", "SUB-TOTAL");
      jo.put("monto", reciboFacturacion.getMontoPendiente());
      jo.put("imponible", false);
      jo.put("detalle", false);
      data.add(jo);
      JSONObject jo1 = new JSONObject();
      jo1.put("id_cargo", "");
      jo1.put("cargo", "IGV " + reciboFacturacion.getIgvUtilizado() + "%");
      jo1.put("monto", reciboFacturacion.getIgvCalculado());
      jo1.put("imponible", false);
      jo1.put("detalle", false);
      data.add(jo1);
      JSONObject jo2 = new JSONObject();
      jo2.put("id_cargo", "");
      jo2.put("cargo", "REDONDEO");
      jo2.put("monto", reciboFacturacion.getRedondeo());
      jo2.put("imponible", false);
      jo2.put("detalle", false);
      data.add(jo2);
      JSONObject jo3 = new JSONObject();
      jo3.put("id_cargo", "");
      jo3.put("cargo", "TOTAL");
      jo3.put("monto", reciboFacturacion.getTotalPendiente());
      jo3.put("imponible", false);
      jo3.put("detalle", false);
      data.add(jo3);

      objCabecera.put("detalleCargos", JSONSerializer.toJSON(data).toString());
      rpta.setId(TO_Respuesta.EXITO);
      rpta.setMensaje("RECIBO DE FACTURACIÓN ENCONTRADO. " + "ID " + id_corr_recfac);
      rpta.setData(JSONSerializer.toJSON(objCabecera).toString());
    } catch (Exception e) {
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje("EXCEPTION:" + e.toString());
    }
    return JSONSerializer.toJSON(rpta).toString();
  }

  @RequestMapping(value = "GenerarReciboFacturacionMAC.htm")
  public @ResponseBody String GenerarReciboFacturacionMAC(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    Long id_corr = Util_Request.getLong(req, "id_corr");
    String id_recibo = req.getParameter("id_recibo");
    Map parametros = new HashMap();
    try {
      // duplicado
      parametros.put("duplicado", true);
      parametros.put("id_corr_recfac", id_corr);
      parametros.put("reccol_serie", null);
      parametros.put("reccol_codigo", null);
      parametros.put("reccol_verificacion", null);

      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());

      visualizarReporteWeb("pdf", parametros, "Rep_Mac_ReciboPago_x_NumRecibo", req, res,
          "RECIBO " + id_recibo);
    } catch (Exception ex) {
      ex.printStackTrace();
    }

    return "#";
  }

  @RequestMapping(value = "GenerarRepMacSolicAccesoServ.htm")
  public @ResponseBody String GenerarRep_MacSolicAccesoServ(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    Long nro_solicitud = Long.parseLong(req.getParameter("nro_solicitud"));
    boolean duplicado =
        (req.getParameter("duplicado") == null) ? false : Util_Request.getBoolean(req, "duplicado");
    String mensaje = "";
    if (duplicado) {
      mensaje = "DUPLICADO ";
    }
    Map parametros = new HashMap();
    try {
      parametros.put("nro_solicitud", nro_solicitud);
      parametros.put("duplicado", duplicado);
      // parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
    visualizarReporteWeb("pdf", parametros, "Rep_Mac_Solicitud_Servicion", req, res,
        mensaje + "SOLICITUD DE SERVICIOS Nro " + nro_solicitud);
    return "#";
  }

  @RequestMapping(value = "GenerarRepMacConvenio.htm")
  public @ResponseBody String GenerarRepMacConvenio(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    long idCorrConvenio = Long.parseLong(req.getParameter("idCorrConvenio"));
    String idTipoConvenio = Util_Request.getString(req, "idTipoConvenio");
    boolean duplicado =
        (req.getParameter("duplicado") == null) ? false : Util_Request.getBoolean(req, "duplicado");
    String mensaje = "";
    if (duplicado) {
      mensaje = "DUPLICADO ";
    }
    Map parametros = new HashMap();
    try {
      parametros.put("duplicado", duplicado);
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());

      Parametro idTipoConvenioT = Parametro.getTipoConvenio(idTipoConvenio);
      switch (idTipoConvenioT) {
        case IdTipoConvenio_POR_DEUDA:
          parametros.put("id_corr_convenio", idCorrConvenio);
          visualizarReporteWeb("pdf", parametros, "Rep_Mac_ConvenioPOR_DEUDA", req, res,
              mensaje + "CONVENIO POR DEUDA Nro " + idCorrConvenio);
          break;
        case IdTipoConvenio_POR_CONEXION_AGUA:
        case IdTipoConvenio_POR_CONEXION_DESAGUE:
        case IdTipoConvenio_POR_CONEXION_AGUA_DESAGUE:
          TbContratoSuministro tbContratoSuministroPendiente =
              this.delegateMAC.buscarContratoPorIdConvenio(idCorrConvenio);
          parametros.put("num_contrato", tbContratoSuministroPendiente.getIdCorrNumContrato());
          parametros.put("num_inscripcion", tbContratoSuministroPendiente.getNumInscripcion());
          visualizarReporteWeb("pdf", parametros,
              "Rep_Mac_ConvenioPagoPlazos_ExtraJudicial_Detalle", req, res,
              mensaje + "CONVENIO DE CONTRATO DE SUMINISTRO Nro "
                  + tbContratoSuministroPendiente.getIdCorrNumContrato());
          break;
        case IdTipoConvenio_POR_DECRETO_URGENCIA_036_2020:
          parametros.put("id_corr_convenio", idCorrConvenio);
          visualizarReporteWeb("pdf", parametros, "Rep_Mac_ConvenioPOR_DECRETO_URGENCIA", req, res,
              mensaje + "CONVENIO POR DECRETO DE URGENCIA Nro " + idCorrConvenio);
          break;
        default:
          break;
      }
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
    return "#";
  }

  @RequestMapping(value = "buscaDocumentosAdjuntosSolicitud.htm")
  public @ResponseBody String buscaDocumentosAdjuntosSolicitud(ModelMap modelo,
      HttpServletRequest request) {
    TO_DocumentoAdjuntosSolicitud todas;
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numsolicitud = Util_Request.getLong(request, "numSolicitud");
      todas = delegateMAC.buscarServicios_Solicitud(numsolicitud);
      if (todas != null) {
        if (todas.getListaDatosAdjuntosSolicitud().size() > 0) {
          respuesta.setId(TO_Respuesta.EXITO);
          respuesta.setData(JSONSerializer.toJSON(todas).toString());
          respuesta.setMensaje("SE ENCONTR&Oacute; DOCUMENTOS DE LA SOLICITUD");
        } else {
          respuesta.setId(TO_Respuesta.FRACASO);
          respuesta.setMensaje("LA SOLICITUD NO REQUIERE DOCUMENTOS ADJUNTOS");
        }
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("NO SE ENCONTR&Oacute; DOCUMENTOS DE LA SOLICITUD");
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscaDocumentosAdjuntosSolicitud.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "guardaDocumentosAdjuntosSolicitud.htm")
  public @ResponseBody String guardaDocumentosAdjuntosSolicitud(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String string = Util_Request.getString(request, "data");
      JSONObject json = JSONObject.fromObject(string);
      Map<String, Class> classMap = new HashMap<String, Class>();
      classMap.put("listaDatosAdjuntosSolicitud", DatosAdjuntosSolicitud.class);
      TO_DocumentoAdjuntosSolicitud todas = (TO_DocumentoAdjuntosSolicitud) JSONObject.toBean(json,
          TO_DocumentoAdjuntosSolicitud.class, classMap);
      // verificarListaDocumentosAdjuntos(todas.getListaDatosAdjuntosSolicitud());

      delegateMAC.actualizarDocumentosAdjuntosSolicitud(todas);

      respuesta.setId(TO_Respuesta.EXITO);

      respuesta.setMensaje(
          "SE HAN ACTUALIZADO LOS DOCUMENTOS ADJUNTOS DE LA SOLICITUD " + todas.getNumSolicitud());
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("guardaDocumentosAdjuntosSolicitud.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "cargarDatosSolicitudDerivadaAlCliente.htm")
  public @ResponseBody String cargarDatosSolicitudDerivadaAlCliente(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
      Integer areasPermitidas = Util_Request.getInt(request, "areasPermitidas");
      SolicitudAtencion sa =
          delegateMAC.buscarDatosSolicitudDerivadaAlCliente(numSolicitud, areasPermitidas);
      respuesta.setData(JSONSerializer.toJSON(sa).toString());
      respuesta.setMensaje("SOLICITUD NUM. " + numSolicitud + " ENCONTRADA");
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("cargarDatosSolicitudDerivadaAlCliente.htm --------- " + ec.getMessage(), ec);
    } catch (RuntimeException e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarSuministro_Avanzado.htm")
  public @ResponseBody String buscarSuministro_Avanzado(ModelMap modelo,
      HttpServletRequest request) {
    String nombre = "" + Util_Request.getString(request, "nombre") == null ? ""
        : Util_Request.getString(request, "nombre");
    String zona = "" + Util_Request.getString(request, "zona") == null ? ""
        : Util_Request.getString(request, "zona");
    String via = "" + Util_Request.getString(request, "via") == null ? ""
        : Util_Request.getString(request, "via");
    String direccion = "" + Util_Request.getString(request, "direccion") == null ? ""
        : Util_Request.getString(request, "direccion");

    TO_Respuesta rpta = new TO_Respuesta();

    if (nombre != null && nombre.length() > 0) {
      nombre = nombre.replace(' ', '%');
      nombre = "%" + nombre + "%";
    } else {
      nombre = "";
    }

    if (via != null && via.length() > 0) {
      via = via.replace(' ', '%');
      via = "%" + via + "%";
    } else {
      via = "";
    }

    if (zona != null && zona.length() > 0) {
      zona = zona.replace(' ', '%');
      zona = "%" + zona + "%";
    } else {
      zona = "";
    }

    if (direccion != null && direccion.length() > 0) {
      direccion = direccion.replace(' ', '%');
      direccion = "%" + direccion + "%";
    } else {
      direccion = "";
    }

    try {
      int provincia = Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia());
      int distrito = Integer.parseInt(servicioUsuario.getUsuarioLogueadoDistrito());
      List<mac_TableBeanBinding_buscarSuministro_Avanzada> lista =
          delegateMAC.buscarSuministro_Avanzada(nombre, via, zona, direccion, provincia, distrito);
      if (lista.size() > 0) {
        JSONArray data = new JSONArray();

        for (mac_TableBeanBinding_buscarSuministro_Avanzada obj : lista) {
          JSONObject ob = new JSONObject();
          ob.put("num_inscrip", obj.getNum_inscrip());
          ob.put("cod_catastral", obj.getCod_catastral());
          ob.put("nombre", obj.getNombre());
          ob.put("direccion", obj.getDireccion());
          data.add(ob);
        }
        rpta.setId(TO_Respuesta.EXITO);
        rpta.setMensaje("SE ENCONTRARON " + lista.size() + " SUMINISTROS");
        rpta.setData(JSONSerializer.toJSON(data).toString());
      } else {
        rpta.setId(TO_Respuesta.FRACASO);
        rpta.setMensaje("NO SE ENCONTRARON SUMINISTROS QUE COINCIDAN CON LA BUSQUEDA");
      }

    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(rpta).toString();

  }

  @RequestMapping(value = "verificarReportesMac.htm")
  public @ResponseBody String verificarReportesMac(ModelMap modelo, HttpServletRequest request) {
    Integer nro_reporte = Util_Request.getInt(request, "nro_reporte");
    String id_medidor = Util_Request.getString(request, "id_medidor");
    Long num_inscripcion = Util_Request.getLong(request, "num_inscripcion");
    Long numReclamo = Util_Request.getLong(request, "numReclamo");
    String num_oficio = Util_Request.getString(request, "num_oficio");
    Long idCorrZonal = Util_Request.getLong(request, "id_corr_zonal");

    TO_Respuesta rpta = new TO_Respuesta();
    try {
      switch (nro_reporte) {
        case 1: {
          TbMedidor medidor = delegateCM.buscarMedidor(id_medidor);
          if (medidor != null) {
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("MEDIDOR ENCONTRADO");
          } else {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("EL MEDIDOR NO EXISTE");
          }
        }
          break;
        case 2:
          rpta.setId(TO_Respuesta.EXITO);
          rpta.setMensaje("");
          break;
        case 3: {
          boolean permitirAnulados = true;
          TbSuministro tbSuministro =
              delegateCatastro.buscarSuministro(num_inscripcion, permitirAnulados);
          if (tbSuministro != null) {
            verlog.debug("suministro no null");
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SUMINISTRO ENCONTRADO");
          } else {
            verlog.debug("suministro null");
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("EL SUMINISTRO NO EXISTE");
          }
        }
          break;
        case 4:
        case 5:
        case 6:
        case 7:
        case 8:
        case 9:
        case 10:
        case 11:
        case 12:
        case 102:
        case 201:
          rpta.setId(TO_Respuesta.EXITO);
          rpta.setMensaje("");
          break;
        case 101:
          TbConveniosSuministro convenioPorSuministro =
              delegateMAC.obtenerConvenioActivoPorSuministro(num_inscripcion);
          TbConvenio tbConvenio = convenioPorSuministro.getTbConvenio();
          rpta.setData(tbConvenio.getIdCorrConvenios().toString());
          rpta.setId(TO_Respuesta.EXITO);
          rpta.setMensaje("CONVENIO NUM. " + tbConvenio.getIdCorrConvenios() + " DEL SUMINISTRO "
              + num_inscripcion + " ECONTRADO");
          break;
        case 301:
          if (numReclamo != null) {
            TbReclamo tbReclamo = delegateReclamos.buscarTbReclamo(numReclamo);
            if (tbReclamo != null) {
              rpta.setId(TO_Respuesta.EXITO);
              rpta.setMensaje("");
            } else {
              rpta.setId(TO_Respuesta.FRACASO);
              rpta.setMensaje("RECLAMO NO EXISTE");
            }
          } else {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("FALTA NUMERO DE RECLAMO");
          }
          break;
        case 302:
        case 202:
        case 303:
        case 305:
        case 306:
        case 307:
        case 308:
        case 309:
        case 310:
        case 311:
        case 312:
          rpta.setId(TO_Respuesta.EXITO);
          rpta.setMensaje("");
          break;
        case 304:
          TbSuministro tbSuministro = delegateCatastro.buscarSuministro_E(num_inscripcion);
          if (tbSuministro != null) {
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SUMINISTRO ENCONTRADO");
          } else {
            verlog.debug("suministro null");
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("EL SUMINISTRO NO EXISTE");
          }
          break;
        case 401:
        case 402:
        case 403:
        case 404:
        case 405:
          rpta.setId(TO_Respuesta.EXITO);
          rpta.setMensaje("");
          break;
        case 501:
          rpta.setId(TO_Respuesta.EXITO);
          rpta.setMensaje("");
          break;
        case 502:
          String[] parts = num_oficio.split("-");
          TbOficioRpta tbOficioRpta = delegateMAC.buscarTbOficioRpta(Long.parseLong(parts[0]),
              Integer.parseInt(parts[1]), idCorrZonal);
          if (tbOficioRpta != null) {
            if (Boolean.TRUE == tbOficioRpta.getFlagAnulado()) {
              rpta.setId(TO_Respuesta.FRACASO);
              rpta.setMensaje("EL OFICIO DE RESPUESTA SE ENCUENTA ANULADO");
            } else {
              rpta.setId(TO_Respuesta.EXITO);
              rpta.setData("" + tbOficioRpta.getTbOficioRptaPK().getOficioNumero());
              rpta.setMensaje("NUM. DE OFICIO DE RESPUESTA ENCONTRADO");
            }
          } else {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("NUM. DE OFICIO DE RESPUESTA NO ENCONTRADO");
          }
          break;
      }

    } catch (ExceptionAdministrarSuministro e) {
      rpta.setId(TO_Respuesta.FRACASO);
      rpta.setMensaje(e.getMessage());
      verlog.warn(e.getMessage());
    } catch (ExceptionComercial ex) {
      rpta.setId(TO_Respuesta.FRACASO);
      rpta.setMensaje(ex.getMessage());
      verlog.warn(ex.getMessage());
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
    }

    return JSONSerializer.toJSON(rpta).toString();

  }

  @RequestMapping(value = "buscarConveniosParaAnularAutomatico.htm")
  public @ResponseBody String buscarConveniosParaAnularAutomatico(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    int idProvincia = Util_Request.getInt(request, "idProvincia");
    int idDistrito = Util_Request.getInt(request, "idDistrito");
    int idCiclo = Util_Request.getInt(request, "idCiclo");
    String idSituacionConex = Util_Request.getString(request, "idSituacionConexion");
    int anioCiclo = Util_Request.getInt(request, "anio");
    int mesCiclo = Util_Request.getInt(request, "mes");

    try {

      List<TableBeanBinding_ConveniosAnular> listaConveniosAnulars =
          this.delegateMAC.obtenerConveniosAnularAutomatico(idProvincia, idDistrito, idCiclo,
              anioCiclo, mesCiclo, idSituacionConex);
      if (!listaConveniosAnulars.isEmpty()) {
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("SE HA ENCONTRADO " + listaConveniosAnulars.size() + " CONVENIO(S)");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("NO SE HAN ENCONTRADO CONVENIO(S)");
      }
      respuesta.setData(JSONSerializer.toJSON(listaConveniosAnulars).toString());
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarConveniosParaAnularAutomatico.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "anularConveniosAutomatico.htm")
  public @ResponseBody String anularConveniosAutomatico(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta rpta = new TO_Respuesta();
    try {
      String[] listaConvenioAnular = request.getParameterValues("listaConvenioAnular[]");

      List<Long> listConvenios = new ArrayList<Long>();
      for (String string : listaConvenioAnular) {
        listConvenios.add(Long.parseLong(string));
      }
      boolean todosConveniosAnulados = this.delegateMAC.anularConvenioAutomatico(listConvenios,
          Parametro.IdMotivoAnulacionConvenio_MASIVO.getVal());// MASIVO porque es anulacion
                                                               // automatico
      if (todosConveniosAnulados) {
        rpta.setId(TO_Respuesta.EXITO);
        rpta.setMensaje("SE ANULARON LOS CONVENIOS CON &Eacute;XITO");
      } else {
        rpta.setId(TO_Respuesta.FRACASO);
        rpta.setMensaje("NO SE ANULARON LOS CONVENIOS");
      }
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje("EXCEPTION:" + e.toString());
    }
    return JSONSerializer.toJSON(rpta).toString();
  }

  @RequestMapping(value = "anularConvenioIndividual.htm")
  public @ResponseBody String anularConvenioIndividual(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    boolean r = false;
    try {
      long numConvenio = Util_Request.getLong(request, "numConvenio");
      r = delegateMAC.anularConvenioIndividual(numConvenio);

      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("CONVENIO SE ANUL&Oacute; SATISFACTORIAMENTE");

    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("anularConvenioIndividual.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();

  }

  @RequestMapping(value = "buscarTitularsuministro.htm")
  public @ResponseBody String buscarTitularSuministro(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    JSONObject obj = new JSONObject();
    try {
      Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      TO_Cliente cliente = new TO_Cliente();
      cliente = delegateCatastro.buscarSuministroTitularService(numInscripcion);
      if (cliente != null) {
        respuesta.setData(JSONSerializer.toJSON(cliente).toString());
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("Suministro encontrado");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("Suministro no encontrado");
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarTitularsuministro.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  public String registrarUsuario(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numSuministro = Util_Request.getLong(request, "numInscripcion");
      String nombreCliente = Util_Request.getString(request, "nombreCliente");
      String dni = Util_Request.getString(request, "dni");
      Integer condicion = Util_Request.getInt(request, "condicion");
      String descripcionCondicion = Util_Request.getString(request, "descripcionCondicion");
      String telefono = Util_Request.getString(request, "telefono");
      String celular = Util_Request.getString(request, "celular");
      String email = Util_Request.getString(request, "email");
      TbDatosUsuarioWeb usuario = new TbDatosUsuarioWeb();
      usuario = delegateMAC.registrarUsuario(numSuministro, nombreCliente, dni, condicion,
          descripcionCondicion, telefono, celular, email);
      if (usuario != null) {
        respuesta.setData(JSONSerializer.toJSON(usuario).toString());
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("Se registro con exito");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("Suministro ya se registros");
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("registrarUsuario.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setParametroError(ParametroErrores.idError_EXCEPTION_ENCONTRADA);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarCuentaCorrienteSuministro.htm")
  public @ResponseBody String buscarCuentaCorrienteSuministro(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    JSONObject obj = new JSONObject();
    try {
      long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera> lista1 =
          delegateMAC.buscarConsultaCuentaCorrienteDatos(numInscripcion);
      if (lista1.size() > 0) {
        mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera datos = lista1.get(0);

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
        obj.put("situConeAgua",
            datos.getSituacionConeAgua() != null ? datos.getSituacionConeAgua() : "NO PRESENTA");
        obj.put("situConeDesague",
            datos.getSituacionConeDesague() != null ? datos.getSituacionConeDesague()
                : "NO PRESENTA");
        obj.put("estadoFacturacion", datos.getEstadoFacturacion());
        obj.put("estadoTomaLectura", datos.getEstadoTomaLectura());
        obj.put("saldoFavor",
            datos.getSaldoFavor() != null ? datos.getSaldoFavor() : "SIN SALDO A FAVOR");
        obj.put("estadoPredio", datos.getEstadoPredio());
        obj.put("numMedidor", datos.getNum_medidor());
        obj.put("categorias", datos.getCategorias());
        obj.put("ciclo", datos.getCiclo());
        obj.put("numInscripcionPadre", datos.getNumInscripcionPadre());
        obj.put("establecimientoSuministro", datos.getEstablecimientoSuministro());
        obj.put("grupoSuministro", datos.getGrupoSuministro());
        obj.put("mesesDeudaSuministro", datos.getMesesDeudaSuministro());
        obj.put("tipoEstratoSocioEconomico", datos.getTipoEstratoSocioEconomico());
        obj.put("enConsumoAtribuible", datos.getEnConsumoAtribuible());
        obj.put("suministroSubsidiado", datos.getSuministroSubsidiado());
        obj.put("fechaVigenciaSubsidio", datos.getFechaVigenciaSubsidio());
        obj.put("numFactibilidad", datos.getNumFactibilidad());
        obj.put("predioHabitado", datos.getPredioHabitado());
        obj.put("enProyectoOtass", datos.getEnProyectoOtass());
        obj.put("esInstitucionEducativa", datos.getEsInstitucionEducativa());
        obj.put("facturacionVMA", datos.getFacturacionVMA());

        List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle> lista2 =
            delegateMAC.buscarConsultaCuentaCorrienteDetalle(numInscripcion);
        obj.put("data", JSONSerializer.toJSON(lista2).toString());

        MontosSuministro ms = delegateMAC.obtenerMontosSuministro(numInscripcion);
        List<TO_Cargo> listaCargos = delegateFacturacion.buscarCargosSuministro(numInscripcion);
        obj.put("montos", JSONSerializer.toJSON(ms).toString());
        obj.put("cargos", JSONSerializer.toJSON(listaCargos).toString());

        respuesta.setData(JSONSerializer.toJSON(obj.toString()).toString());
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("CUENTA CORRIENTE ENCONTRADO");

      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("EL SUMINISTRO NO EXISTE");
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarCuentaCorrienteSuministro.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  private long[] getCargosDesdeCliente(String cadenaCargos) {
    long[] cargos = null;
    JSONArray jarray = JSONArray.fromObject(cadenaCargos);
    cargos = new long[jarray.size()];
    for (int i = 0; i < jarray.size(); i++) {
      Object object = jarray.get(i);
      JSONObject jobject = JSONObject.fromObject(object);
      cargos[i] = jobject.getLong("id");
    }
    return cargos;
  }

  @RequestMapping(value = "facturarCargosCtaCte.htm")
  public @ResponseBody String facturarCargosCtaCte(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    JSONObject obj = new JSONObject();
    try {
      long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      String cadenaCargos = Util_Request.getString(request, "cargos");
      verlog.debug(cadenaCargos);
      long[] cargos = getCargosDesdeCliente(cadenaCargos);
      verlog.debug(Arrays.toString(cargos));
      delegateMAC.facturarCargosCtaCte(numInscripcion, cargos);
      respuesta.setData(JSONSerializer.toJSON(obj.toString()).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE HAN FACTURADO LOS CARGOS EXITOSAMENTE");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("facturarCargosCtaCte.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "facturarCorteReaperturaParaConvenio.htm")
  public @ResponseBody String facturarCorteReaperturaParaConvenio(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    JSONObject obj = new JSONObject();
    try {
      long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      String cadenaServicios = Util_Request.getString(request, "servicios");
      verlog.debug(cadenaServicios);
      long[] servicios = getCargosDesdeCliente(cadenaServicios);
      verlog.debug(Arrays.toString(servicios));
      delegateMAC.facturarCorteReaperturaParaConvenio(numInscripcion, servicios);
      respuesta.setData(JSONSerializer.toJSON(obj.toString()).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE HAN FACTURADO LOS CARGOS EXITOSAMENTE");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("facturarCorteReaperturaParaConvenio.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "solicitudReaperturaProxMes.htm")
  public @ResponseBody String solicitudReaperturaProxMes(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      boolean esCorteDrastico =
          delegateRecaudacion.ultimoCorteSuministroEsCorteDrastico(numInscripcion);
      long[] servicios = new long[] {esCorteDrastico
          ? Parametro.SERVICIO_ReaperturaReposicionMedioMetroTuberiaConcepCargarFacturacion.getInt()
          : Parametro.SERVICIO_ReaperturaConexAguaPotableConcepCargarFacturacion.getInt()};
      verlog.debug(Arrays.toString(servicios));
      ObjetoRegistrarSolicitudServicio orss =
          delegateMAC.solicitudReaperturaProxMes(numInscripcion, servicios);
      JSONObject flagrec = new JSONObject();
      flagrec.put("numSolicitud", orss.getTbSolicitudServicio().getNumSolicitud());
      flagrec.put("generaRecibo", orss.isGeneraReciboColateral());
      respuesta.setData(JSONSerializer.toJSON(flagrec).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje(
          "SE HA REGISTRADO LA SOLICITUD DE REAPERTURA PARA EL PRÓXIMO MES SATISFACTORIAMENTE");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("solicitudReaperturaProxMes.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "solicitudReaperturaSimple.htm")
  public @ResponseBody String solicitudReaperturaSimple(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      boolean esCorteDrastico =
          delegateRecaudacion.ultimoCorteSuministroEsCorteDrastico(numInscripcion);
      long[] servicios = new long[] {esCorteDrastico
          ? Parametro.SERVICIO_ReaperturaReposicionMedioMetroTuberiaAguaPotable.getInt()
          : Parametro.SERVICIO_ReaperturaConexionDomiciliariaAguaPotable.getInt()};
      verlog.debug(Arrays.toString(servicios));
      ObjetoRegistrarSolicitudServicio orss =
          delegateMAC.solicitudReaperturaSimple(numInscripcion, servicios);
      JSONObject flagrec = new JSONObject();
      verlog.debug("-------" + orss);
      verlog.debug("-------" + orss.getTbSolicitudServicio());
      verlog.debug("-------" + orss.getTbSolicitudServicio().getNumSolicitud());
      verlog.debug("-------" + orss.isGeneraReciboColateral());
      flagrec.put("numSolicitud", orss.getTbSolicitudServicio().getNumSolicitud());
      flagrec.put("generaRecibo", orss.isGeneraReciboColateral());
      respuesta.setData(JSONSerializer.toJSON(flagrec).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje(
          "SE HA REGISTRADO LA SOLICITUD DE REAPERTURA SATISFACTORIAMENTE, PROCEDA A REALIZAR EL PAGO DEL COLATERAL");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("solicitudReaperturaSimple.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "ReporteConveniosAnulados.htm")
  public @ResponseBody String ReporteConveniosAnulados(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    String id_provincia = req.getParameter("idProvincia");
    String id_distrito = req.getParameter("idDistrito");
    String id_ciclo = req.getParameter("idCiclo");
    String id_situ_conex = req.getParameter("idSituacionConexion");
    try {
      Calendar calendario = Calendar.getInstance();
      Fecha miFecha = new Fecha(calendario.getTime());
      Map parametros = new HashMap();
      parametros.put("id_provincia", Integer.parseInt(id_provincia));
      parametros.put("id_distrito", Integer.parseInt(id_distrito));
      parametros.put("id_ciclo", Integer.parseInt(id_ciclo));
      parametros.put("id_situ_conex", id_situ_conex);
      parametros.put("fecha_anulacion", miFecha.getFecha());
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      this.generarReporteWeb("pdf", parametros, "Rep_Mac_convenios_anulados_by_fecha.jasper", req,
          res, "CONVENIOS ANULADOS");
    } catch (Exception ex) {
      verlog.warn("ReporteConveniosAnulados.htm", ex);
    }

    return "#";
  }

  @RequestMapping(value = "CargarListaTipoReclamoProblema.htm")
  public @ResponseBody String CargarListaTipoReclamoProblema(ModelMap modelo,
      HttpServletRequest req, HttpServletResponse res) {
    TO_Respuesta respuesta = new TO_Respuesta();

    JSONArray data = new JSONArray();

    try {
      List<TbTipoReclamoProblema> lista1 = delegateReclamos.buscarTodos_TipoReclamoProblema();
      if (lista1.size() > 0) {
        for (TbTipoReclamoProblema tbTipoReclamoProblema : lista1) {
          JSONObject o = new JSONObject();
          o.put("id", tbTipoReclamoProblema.getIdCorrTipoReclamoProblema());
          o.put("id_clase",
              (tbTipoReclamoProblema.getFlagEsProblema())
                  ? tbTipoReclamoProblema.getIdClaseProblemaT()
                  : tbTipoReclamoProblema.getIdClaseReclamoT());
          o.put("id_tipo",
              (tbTipoReclamoProblema.getFlagEsProblema())
                  ? tbTipoReclamoProblema.getIdTipoProblemaT()
                  : tbTipoReclamoProblema.getIdTipoReclamoT());
          o.put("flag_problema", tbTipoReclamoProblema.getFlagEsProblema() ? "SI" : "NO");
          o.put("flag_reclamo", tbTipoReclamoProblema.getFlagEsReclamo() ? "SI" : "NO");
          o.put("flag_requiere_inspeccion",
              (tbTipoReclamoProblema.isFlagRequiereInspeccion() != null)
                  ? (tbTipoReclamoProblema.isFlagRequiereInspeccion() ? "SI" : "NO")
                  : "OPC.");
          o.put("flag_requiere_num_inscripcion",
              tbTipoReclamoProblema.isFlagRequiereNumInscripcion() ? "SI" : "NO");
          o.put("descripcion", tbTipoReclamoProblema.getDescripcion());
          o.put("abreviatura", tbTipoReclamoProblema.getAbreviaturaSunass());
          o.put("id_subtipo", tbTipoReclamoProblema.getIdSubtipoFacturacionT());
          data.add(o);
        }

        respuesta.setData(JSONSerializer.toJSON(data.toString()).toString());
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("LISTA CARGADA");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("LA TABLA DE TIPO DE RECLAMOS-PROBLEMAS SE ENCUENTRA VACIA");
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("CargarListaTipoReclamoProblema.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarTipoReclamoProblema.htm")
  public @ResponseBody String buscarTipoReclamoProblema(ModelMap modelo, HttpServletRequest req) {
    TO_Respuesta respuesta = new TO_Respuesta();
    Long idCorrTipoReclamoProblema = Util_Request.getLong(req, "idCorrTipoReclamoProblema");
    try {
      TbTipoReclamoProblema tbTipoReclamoProblema =
          delegateReclamos.buscarTipoReclamoProblema(idCorrTipoReclamoProblema);
      if (tbTipoReclamoProblema != null) {
        TO_TipoReclamoProblema to_TipoReclamoProblema =
            Utiles_Convert_Entidad_TO.convierteTipoReclamoProblema(tbTipoReclamoProblema);
        respuesta.setData(JSONSerializer.toJSON(to_TipoReclamoProblema).toString());
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("TIPO DE RECLAMO ENCONTRADO");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("EL TIPO DE RECLAMO NO HA SIDO ENCONTRADO");
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarTipoReclamoProblema.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "registrar_actualizar_TipoReclamoProblema.htm")
  public @ResponseBody String registrarTipoReclamoProblema(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    TO_Respuesta respuesta = new TO_Respuesta();
    Long id = Util_Request.getLong(req, "id");
    String id_clase = Util_Request.getString(req, "id_clase");
    String id_tipo = Util_Request.getString(req, "id_tipo");
    String abreviatura = Util_Request.getString(req, "abreviatura");
    String descripcion = Util_Request.getString(req, "descripcion");
    String id_subtipo = Util_Request.getString(req, "id_subtipo");
    Boolean flag_problema = Util_Request.getBoolean(req, "flag_problema");
    Boolean flag_reclamo = Util_Request.getBoolean(req, "flag_reclamo");
    Boolean flag_requiere_inspeccion = Util_Request.getBoolean(req, "flag_requiere_inspeccion");
    boolean flag_requiere_num_inscripcion =
        Util_Request.getBoolean(req, "flag_requiere_num_inscripcion");
    Boolean flag_habilitado = Util_Request.getBoolean(req, "flag_habilitado");

    Integer dias_reclamo = Util_Request.getInt(req, "dias_reclamo");
    Integer dias_problema = Util_Request.getInt(req, "dias_problema");
    String tipo_dias_reclamo = Util_Request.getString(req, "tipo_dias_reclamo");
    String tipo_dias_problema = Util_Request.getString(req, "tipo_dias_problema");
    String id_area_siguiente = Util_Request.getString(req, "id_area_siguiente");
    String reclamo_problema = Util_Request.getString(req, "reclamo_problema");
    JSONArray arrayMedioProbatorio = JSONArray.fromObject(req.getParameter("listaMedioProbatorio"));

    TbTipoReclamoProblema reclamoProblema = null;

    try {
      if (id == -1) {
        reclamoProblema = new TbTipoReclamoProblema();
      } else {
        reclamoProblema = delegateReclamos.buscarTipoReclamoProblema(id);
        if (reclamoProblema == null) {
          throw new ExceptionComercial("TIPO RECLAMO PROBLEMA NO ENCONTRADO");
        }
      }
      reclamoProblema.setAbreviaturaSunass(abreviatura);
      reclamoProblema.setDescripcion(descripcion);
      // reclamoProblema.setIdTipoReclamoT(id_tipo);
      reclamoProblema.setFlagRequiereInspeccion(flag_requiere_inspeccion);
      reclamoProblema.setFlagRequiereNumInscripcion(flag_requiere_num_inscripcion);
      // reclamoProblema.setIdClaseReclamoT(id_clase);
      reclamoProblema.setIdSubtipoFacturacionT(id_subtipo);
      reclamoProblema.setFlagEsProblema(flag_problema);
      reclamoProblema.setFlagEsReclamo(flag_reclamo);
      reclamoProblema.setFlagHabilitado(flag_habilitado);
      reclamoProblema.setIdTipoDiasT1(tipo_dias_problema);
      reclamoProblema.setIdTipoDiasT2(tipo_dias_reclamo);
      reclamoProblema.setPlazoAtencionComoProblema(dias_problema);
      reclamoProblema.setPlazoAtencionComoReclamo(dias_reclamo);
      reclamoProblema.setIdAreaSiguienteT(id_area_siguiente);
      if (reclamo_problema.equals(Parametro.ReclamoProblema_PROBLEMA.getVal())) {
        reclamoProblema.setIdTipoProblemaT(id_tipo);
        reclamoProblema.setIdClaseProblemaT(id_clase);
      } else if (reclamo_problema.equals(Parametro.ReclamoProblema_RECLAMO.getVal())) {
        reclamoProblema.setIdTipoReclamoT(id_tipo);
        reclamoProblema.setIdClaseReclamoT(id_clase);
      } else {
        throw new ExceptionComercial("VALOR NO VÁLIDO PARA IDENTIFICAR SI ES RECLAMO O PROBLEMA");
      }

      if (id == -1) {
        delegateMAC.guardarTipoReclamoProblema(reclamoProblema, arrayMedioProbatorio);
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("TIPO DE RECLAMO SE GUARDÓ SATISFACTORIAMENTE");
      } else {
        delegateMAC.actualizarTipoReclamoProblema(reclamoProblema, arrayMedioProbatorio);
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("TIPO DE RECLAMO SE ACTUALIZÓ SATISFACTORIAMENTE");
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("registrar_actualizar_TipoReclamoProblema.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "eliminar_TipoReclamoProblema.htm")
  public @ResponseBody String eliminar_TipoReclamoProblema(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    TO_Respuesta respuesta = new TO_Respuesta();
    long id = Util_Request.getLong(req, "id");
    try {
      delegateMAC.eliminarTipoReclamoProblema(id);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("TIPO DE RECLAMO SE ELIMINO SATISFACTORIAMENTE");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("eliminar_TipoReclamoProblema.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "registrarProblema.htm")
  public @ResponseBody String registrarProblema(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    TO_Respuesta respuesta = new TO_Respuesta();
    TbTipoReclamoProblema tbTipoReclamoProblema = null;

    try {
      Long numSuministro = (req.getParameter("numSuministro").equals("")) ? null
          : Long.parseLong(req.getParameter("numSuministro"));
      String modAtencion = req.getParameter("modAtencion");
      String prioridadAtencion = req.getParameter("prioridadAtencion");
      String apePaterno = Util_Request.getStringUpper(req, "apePaterno");
      String apeMaterno = Util_Request.getStringUpper(req, "apeMaterno");
      String nombres = Util_Request.getStringUpper(req, "nombres");
      String numDocumentoIdentidad = Util_Request.getStringUpper(req, "numDocumento");
      String razSocial = Util_Request.getStringUpper(req, "razSocial");
      String calle = Util_Request.getStringUpper(req, "calle");
      String numero = Util_Request.getStringUpper(req, "numero");
      String manzana = Util_Request.getStringUpper(req, "manzana");
      String lote = Util_Request.getStringUpper(req, "lote");
      String barrio = Util_Request.getStringUpper(req, "barrio");
      int idDistrito = Util_Request.getInt(req, "idDistrito");
      int idProvincia = Util_Request.getInt(req, "idProvincia");
      int numZona = Util_Request.getInt(req, "numZona");
      int numVia = Util_Request.getInt(req, "numVia");
      String direccionCompleta = Util_Request.getStringUpper(req, "direccionCompleta");
      String telefono = Util_Request.getStringUpper(req, "telefono");
      String email = Util_Request.getStringUpper(req, "email");
      Long idProblema = Util_Request.getLong(req, "idProblema");//
      // String referencia01 = Util_Request.getString(req, "referencia01");
      // String referencia02 = Util_Request.getString(req, "referencia02");
      String referencia = Util_Request.getString(req, "referencia");
      String desProblema = Util_Request.getStringUpper(req, "desProblema");
      String breveDescripcionProblema =
          Util_Request.getStringUpper(req, "breveDescripcionProblema");
      String idTipoConocimientoProblema =
          Util_Request.getStringUpper(req, "idTipoConocimientoProblema");
      String tipoConocimientoProblemaOtro =
          Util_Request.getStringUpper(req, "tipoConocimientoProblemaOtro");
      String idTipoDocumentoT = Util_Request.getString(req, "idTipoDocumentoT");
      String idTipoSolicitanteProblemaT = Util_Request.getString(req, "idTipoSolicitanteProblemaT");
      Long solicitudNoAtendida = Util_Request.getLong(req, "solicitudNoAtendida");

      tbTipoReclamoProblema = delegateReclamos.buscarTipoReclamoProblema(idProblema);

      TbProblema tbProblema = new TbProblema();
      tbProblema.setTbTipoReclamoProblema(new TbTipoReclamoProblema(idProblema));
      tbProblema.setIdModalidadProblemaReclamoT(modAtencion);
      tbProblema.setTbSuministro(numSuministro == null ? null : new TbSuministro(numSuministro));
      // tbProblema.setFecha(new Fecha(fecha, Fecha.DATE_FORMAT_DEFAULT).getDate());
      tbProblema.setFecha(
          new Fecha(Calendar.getInstance().getTime(), Fecha.DATE_FORMAT_DEFAULT).getDate());
      // tbProblema.setHora(new Fecha(hora, Fecha.DATE_FORMAT_HOUR).getDate());
      tbProblema
          .setHora(new Fecha(Calendar.getInstance().getTime(), Fecha.DATE_FORMAT_HOUR).getDate());
      tbProblema.setDescripcionProblema(breveDescripcionProblema);
      tbProblema.setIdProblemaPrioridadT(prioridadAtencion);
      tbProblema.setOrdenTrabajoEntre01(referencia);
      tbProblema.setOrdenTrabajoEntre02(null);
      tbProblema.setPlazoAtencion(tbTipoReclamoProblema.getPlazoAtencionComoProblema());
      tbProblema.setFlagPendiente(true);
      tbProblema.setDniUsuarioRecepcion(serviUsuario.getDniUsuario());
      tbProblema.setIdProvincia(idProvincia);
      tbProblema.setIdDistrito(idDistrito);
      tbProblema.setIdTipoConocimientoProblemaT(idTipoConocimientoProblema);
      tbProblema.setTipoConocimientoProblemaOtro(tipoConocimientoProblemaOtro);
      tbProblema.setTbTipoReclamoProblema(tbTipoReclamoProblema);
      tbProblema.setIdEstadoProblemaT(Parametro.idEstadoProblema_EN_ATENCION.getVal());
      tbProblema.setIdTipoPlataformaT(Parametro.idTipoPlataformaT_SISGECO.getInt());
      tbProblema.setFlagDebeNotificarseEmail(email != null);
      tbProblema.setSolicitudNoAtendida(solicitudNoAtendida);

      // agregando responsable de problema(futuro historico)
      TbProblemaResponsable responsable = delegateMAC.restriccionProblemaResponsable(
          tbTipoReclamoProblema.getIdCorrTipoReclamoProblema(), idProvincia, idDistrito);
      if (responsable != null) {
        tbProblema.setDniResponsable(responsable.getDniResponsable());
        tbProblema.setNombreResponsable(responsable.getNombreResponsable());
      }

      TbProblemaSolicitante tbProblemaSolicitante = new TbProblemaSolicitante();
      // tbProblemaSolicitante.setIdCorrTbProblemas(tbProblema.getIdCorrTbProblemas());
      tbProblemaSolicitante.setApPaterno(apePaterno);
      tbProblemaSolicitante.setApMaterno(apeMaterno);
      tbProblemaSolicitante.setNombres(nombres);
      tbProblemaSolicitante.setDocumentoIdentidad(numDocumentoIdentidad);
      tbProblemaSolicitante.setRazonSocial(razSocial);
      tbProblemaSolicitante.setVia(calle);
      tbProblemaSolicitante.setZona(barrio);
      tbProblemaSolicitante.setIdProvincia(idProvincia);
      tbProblemaSolicitante.setIdDistrito(idDistrito);
      tbProblemaSolicitante.setNumVia(numVia);
      tbProblemaSolicitante.setNumZona(numZona);
      tbProblemaSolicitante.setTelefono(telefono);
      tbProblemaSolicitante.setEmail(email);
      tbProblemaSolicitante.setNumero(numero);
      tbProblemaSolicitante.setDireccionCompleta(direccionCompleta);
      tbProblemaSolicitante.setLote(lote);
      tbProblemaSolicitante.setManzana(manzana);
      tbProblemaSolicitante.setIdTipoDocumentoT(idTipoDocumentoT);
      tbProblemaSolicitante.setIdTipoSolicitanteProblemaT(idTipoSolicitanteProblemaT);
      tbProblemaSolicitante.setReferencia(referencia);

      delegateReclamos.registrarProblema(tbProblema, tbProblemaSolicitante, null);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje(
          "SE REGISTR&Oacute; SOLICITUD DE PROBLEMA N&deg; " + tbProblema.getIdCorrTbProblemas());

      JSONObject obj = new JSONObject();
      obj.put("fecha", new Fecha(tbProblema.getFecha(), Fecha.DATE_FORMAT_DEFAULT).getFecha());
      obj.put("hora", new Fecha(tbProblema.getHora(), Fecha.DATE_FORMAT_HOUR).getFecha());
      obj.put("numSolicitud", tbProblema.getIdCorrTbProblemas());
      respuesta.setData(JSONSerializer.toJSON(obj.toString()).toString());
    } catch (RuntimeException ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.error("RuntimeException registrarProblema: " + ex.toString(), ex);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.error("Exception registrarProblema: " + ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "verificarNumeroSuministroPasarProblemaAReclamo.htm")
  public @ResponseBody String verificarNumeroSuministroPasarProblemaAReclamo(ModelMap modelo,
      HttpServletRequest req, HttpServletResponse res) {
    TO_Respuesta respuesta = new TO_Respuesta();
    Long numSuministro = Util_Request.getLong(req, "numSuministro");
    Integer idProvincia = Util_Request.getInt(req, "idProvincia");
    Integer idDistrito = Util_Request.getInt(req, "idDistrito");
    try {
      if (delegateMAC.verificarNumeroSuministroPasarProblemaAReclamo(numSuministro, idProvincia,
          idDistrito)) {
        TableBeanBinding_BuscarPredioPorNumInscripcion predioSuministro =
            delegateCatastro.buscarPredioPorNumInscripcion(numSuministro);
        respuesta.setData(JSONSerializer.toJSON(predioSuministro).toString());
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("Suministro encontrado");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("Suministro no encontrado");
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("verificarNumSuministro.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarSuministroRegistrarProblema.htm")
  public @ResponseBody String buscarSuministro(HttpServletRequest req, HttpServletResponse res) {
    TO_Respuesta respuesta = new TO_Respuesta();
    Long numSuministro = Util_Request.getLong(req, "numSuministro");
    try {
      TO_Cliente cliente = new TO_Cliente();
      cliente = delegateCatastro.buscarSuministroTitular(numSuministro);
      if (cliente != null) {
        respuesta.setData(JSONSerializer.toJSON(cliente).toString());
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("Suministro encontrado");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("Suministro no encontrado");
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarSuministroRegistrarProblema.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();

  }

  @RequestMapping(value = "buscarDetalleCartera.htm")
  public @ResponseBody String buscarDetalleCartera(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long categoria = Util_Request.getInt(req, "id_categoria");
      int nroRecibos = Util_Request.getInt(req, "nro_recbos");
      Boolean flagPermiteUnRecibo = Util_Request.getBoolean(req, "flag_permite_un_recibo");
      BigDecimal totalDeuda = Util_Request.getBigDecimal(req, "total_deuda");
      // System.out.println("categoria: " + categoria + " / nroRecibos: " + nroRecibos + " /
      // flagPermiteUnRecibo: " + flagPermiteUnRecibo + "totalDeuda: "+ totalDeuda);
      TO_ParametroCarteraDetalle parametroCarteraDetalle = delegateMAC
          .buscarTO_CarteraDetalle(categoria, nroRecibos, flagPermiteUnRecibo, totalDeuda);
      // System.out.println("parametroCarteraDetalle: num_max_cuotas: " +
      // parametroCarteraDetalle.getNumeroCuotasMaximo() + " / cuota_minima: " +
      // parametroCarteraDetalle.getMontoCuotaInicialMinima() + " / PorcentajeCuotaInicialMinima:" +
      // parametroCarteraDetalle.getPorcentajeCuotaInicialMinima() + " / tasa: " +
      // parametroCarteraDetalle.getTasa() + " / tam: " + parametroCarteraDetalle.getTam());
      respuesta.setData(JSONSerializer.toJSON(parametroCarteraDetalle).toString());
      respuesta.setMensaje("VALIDACIÓN CORRECTA");

      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDetalleCartera.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarUsuarioSistema.htm")
  public @ResponseBody String buscarUsuarioSistema(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    TO_Respuesta respuesta = new TO_Respuesta();
    String dni = Util_Request.getString(req, "dni");
    try {
      TbUsuario tbUsuario = gesDelegateSeguridad.buscarUsuarioPorCodigo(dni);
      if (tbUsuario != null) {
        TO_UserSistema userSistema = new TO_UserSistema();
        userSistema.setApellidoPaterno(tbUsuario.getApellidoPaterno());
        userSistema.setApellidoMaterno(tbUsuario.getApellidoMaterno());
        userSistema
            .setApellidos(tbUsuario.getApellidoPaterno() + " " + tbUsuario.getApellidoMaterno());
        userSistema.setEstado("" + tbUsuario.getFlagHabilitado());
        userSistema.setIdUsuario(tbUsuario.getIdUsuario());
        userSistema.setNombre(tbUsuario.getNombres() + tbUsuario.getNombreEntidad());
        respuesta.setData(JSONSerializer.toJSON(userSistema).toString());
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("USUARIO ENCONTRADO");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("USUARIO NO ENCONTRADO");
      }
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "imprimirSolicitudAtencionProblema.htm")
  public @ResponseBody String imprimirSolicitudAtencionProblema(ModelMap modelo,
      HttpServletRequest req, HttpServletResponse res) {
    Map parametros = new HashMap();
    try {
      Long idCorrProblema = Util_Request.getLong(req, "idCorrProblema");
      // Integer idTipoProblema = Util_Request.getInt(req, "idTipoProblema");
      Boolean duplicado = (req.getParameter("duplicado") == null) ? false
          : Util_Request.getBoolean(req, "duplicado");
      Problema problema = delegateReclamos.buscarProblema(idCorrProblema);
      Integer idTipoProblema = Integer.valueOf(String.valueOf(problema.getIdTipoProblemaT()));
      String mensaje = "";
      if (duplicado) {
        mensaje = "DUPLICADO ";
      }
      parametros.put("id_corr_problema", idCorrProblema);
      parametros.put("duplicado", duplicado);
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());

      if (problema.getFlagMedioProbatorio()) {
        Map par0 = new HashMap();
        par0.put("id_tipo_documento", Parametro.IdTipoBusqueda_PROBLEMA.getInt());
        par0.put("num_problema_reclamo", idCorrProblema);
        par0.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        parametros.put("Rep_Mac_Reclamo_Medios_Probatorios.jasper", par0);
      }

      // if (idTipoProblema.equals(Parametro.IdTipoProblemaReclamo_OPERACIONALGENERAL.getInt()) ||
      // idTipoProblema.equals(Parametro.IdTipoProblemaReclamo_COMERCIAL_PARTICULAR_NRF.getInt()) ||
      // idTipoProblema.equals(Parametro.IdTipoProblemaReclamo_COMERCIAL_GENERAL_NRF.getInt())) {
      if (idTipoProblema.equals(Parametro.IdTipoProblema_GENERAL_COMERCIAL_NRF.getInt())
          || idTipoProblema.equals(Parametro.IdTipoProblema_GENERAL_COMERCIAL_RF.getInt())
          || idTipoProblema.equals(Parametro.IdTipoProblema_GENERAL_OPERACIONAL.getInt())) {
        Map par1 = new HashMap();
        par1.put("id_corr_problema", idCorrProblema);
        par1.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        parametros.put("Rep_Mac_Papeleta_Atencion_Problema.jasper", par1);
        visualizarReporteWeb("pdf", parametros,
            "Rep_Mac_Solicitud_Atencion_Problemas_Alcance_General", req, res, mensaje
                + "Solicitud de Atencion de Problemas de Alcance General Nro " + idCorrProblema);// ANEXO
                                                                                                 // 6
      } else// Parametro.IdTipoProblemaReclamo_OPERACIONALPARTICULAR
      if (idTipoProblema.equals(Parametro.IdTipoProblema_PARTICULAR_COMERCIAL_NRF.getInt())
          || idTipoProblema.equals(Parametro.IdTipoProblema_PARTICULAR_OPERACIONAL.getInt())) {
        // MOTRAR LITA DE REPORTES
        /*
         * List<JasperPrint> lista_jasper = new ArrayList<JasperPrint>(); JasperPrint jas1 =
         * delegateCM.generarReporte("Rep_Mac_Solicitud_Atencion_Problemas_Particulares.jasper",
         * parametros);//FORMATO 1 lista_jasper.add(jas1); JasperPrint jas2 =
         * delegateCM.generarReporte("Rep_MAC_OrdenTrabajoFormato3.jasper", parametros);
         * lista_jasper.add(jas2); generarReporteWebConjunto(lista_jasper, req, res,
         * "PROBLEMA PARTICULAR Nro " + idCorrProblema);
         */
        Map par1 = new HashMap();
        par1.put("id_corr_problema", idCorrProblema);
        par1.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        // parametros.put("Rep_MAC_OrdenTrabajoFormato3.jasper", par1);
        parametros.put("Rep_Mac_Papeleta_Atencion_Problema.jasper", par1);
        visualizarReporteWeb("pdf", parametros, "Rep_Mac_Solicitud_Atencion_Problemas_Particulares",
            req, res, mensaje + "Solicitud de Atencion de Problemas de Alcance Particular Nro "
                + idCorrProblema);
      } else {
        throw new ExceptionComercial("NO EXISTE EL TIPO DE PROBLEMA CON CÓDIGO: " + idTipoProblema);
      }

    } catch (Exception ex) {
      verlog.warn("ControladorMAC-->imprimirSolicitudAtencionProblema " + ex.toString());
      ex.printStackTrace();
    }
    return "#";
  }

  @RequestMapping(value = "buscarCarteraDetalleXIdCartera.htm")
  public @ResponseBody String buscarCarteraDetalleXIdCartera(ModelMap modelo,
      HttpServletRequest req, HttpServletResponse res) {
    TO_Respuesta respuesta = new TO_Respuesta();
    Long idCartera = Util_Request.getLong(req, "idCartera");
    try {

      TbCartera tbCartera = delegateMAC.buscarTbCarteraXIdCartera(idCartera);
      if (tbCartera != null) {
        JSONObject data = new JSONObject();
        data.put("mesesMinimo", tbCartera.getNumeroMesesMinimo());
        data.put("mesesMaximo", tbCartera.getNumeroMesesMaximo());
        List<TbCarteraDetalle> tbCarteraDetalle =
            delegateMAC.buscarTbCarteraDetalleXIdCartera(idCartera);

        if (tbCarteraDetalle != null && tbCarteraDetalle.size() > 0) {
          JSONArray listaDetalle = new JSONArray();
          for (TbCarteraDetalle obj : tbCarteraDetalle) {
            JSONObject jsono = new JSONObject();
            jsono.put("idCorrCarteraDetalle", obj.getIdCorrCarteraDetalle());// idCorrCarteraDetalle
            jsono.put("idCorrCartera", obj.getTbCartera().getIdCorrCartera());
            jsono.put("idCorrCategoria", obj.getTbCategoria().getIdCorrCategoria());
            jsono.put("descCategoria", obj.getTbCategoria().getDescripcionCategoria());
            jsono.put("nroRecibosDeuda", obj.getNroRecibosDeuda());
            jsono.put("cuotaInicialMinima", obj.getCuotaInicialMinima());
            jsono.put("numeroCuotasMaximo", obj.getNumeroCuotasMaximo());
            listaDetalle.add(jsono);
          }
          data.put("listaDetalle", JSONSerializer.toJSON(listaDetalle).toString());
          respuesta.setData(JSONSerializer.toJSON(data).toString());
          respuesta.setId(TO_Respuesta.EXITO);
          respuesta.setMensaje("DETALLE DE CARTERA ENCONTRADO");
        } else {
          respuesta.setId(TO_Respuesta.FRACASO);
          respuesta.setData(JSONSerializer.toJSON(data).toString());
          respuesta.setMensaje("NO SE ENCONTR&Oacute; DETALLE DE CARTERA");
        }
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("NO SE ENCONTR&Oacute; CARTERA");
      }

    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "eliminarCarteraDetalle.htm")
  public @ResponseBody String eliminarCarteraDetalle(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    TO_Respuesta respuesta = new TO_Respuesta();
    Long idCarteraDetalle = Util_Request.getLong(req, "idCarteraDetalle");

    try {
      TbCarteraDetalle tbCarteraDetalle = delegateMAC.buscarTbCarteraDetalle(idCarteraDetalle);
      if (tbCarteraDetalle != null) {
        boolean eliminarCarteraDetalle = delegateMAC.eliminarCarteraDetalle(tbCarteraDetalle);
        if (eliminarCarteraDetalle) {
          respuesta.setId(TO_Respuesta.EXITO);
          respuesta.setMensaje("EL DETALLE DE CARTERA SE ELIMIN&Oacute; SATISFACTORIAMENTE");
        } else {
          respuesta.setId(TO_Respuesta.FRACASO);
          respuesta.setMensaje("NO SE PUDO ELIMINAR EL DETALLE DE CARTERA");
        }

      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("NO SE ENCONTR&Oacute; DETALLE DE CARTERA");
      }

    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("eliminarCarteraDetalle.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarCarteraDetalle")
  public @ResponseBody String buscarCarteraDetalle(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long idCarteraDetalle = Util_Request.getLong(req, "idCarteraDetalle");

      TbCarteraDetalle tbCarteraDetalle = delegateMAC.buscarTbCarteraDetalle(idCarteraDetalle);
      if (tbCarteraDetalle != null) {
        JSONObject jsono = new JSONObject();
        jsono.put("idCorrCartera", tbCarteraDetalle.getTbCartera().getIdCorrCartera());
        jsono.put("idCorrCarteraDetalleAux", tbCarteraDetalle.getIdCorrCarteraDetalle());
        jsono.put("idCorrCategoria", tbCarteraDetalle.getTbCategoria().getIdCorrCategoria());
        jsono.put("nroRecibosDeuda", tbCarteraDetalle.getNroRecibosDeuda());
        jsono.put("cuotaInicialMinima", tbCarteraDetalle.getCuotaInicialMinima());
        jsono.put("numeroCuotasMaximo", tbCarteraDetalle.getNumeroCuotasMaximo());
        respuesta.setData(JSONSerializer.toJSON(jsono).toString());
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("SE ENCONTR&Oacute; DETALLE DE CARTERA");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("NO SE ENCONTR&Oacute; DETALLE DE CARTERA");
      }

    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "actualizarCarteraDetalle.htm")
  public @ResponseBody String actualizarCarteraDetalle(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {

      Long idCartera = Util_Request.getLong(req, "idCartera");
      Long idCarteraDetalle = (req.getParameter("idCarteraDetalle").equals("Auto")) ? 0
          : Util_Request.getLong(req, "idCarteraDetalle");// Util_Request.getLong(req,
                                                          // "idCarteraDetalle");
      Long idCategoria = Util_Request.getLong(req, "idCategoria");
      int nroRecibosDeuda = Util_Request.getInt(req, "nroRecibosDeuda");
      BigDecimal cuotaInicialMinima =
          BigDecimal.valueOf(Util_Request.getDouble(req, "cuotaInicialMinima"));
      int numeroCuotasMaxino = Util_Request.getInt(req, "numeroCuotasMaxino");
      int insertarActualizar = Util_Request.getInt(req, "insertarActualizar");

      if (insertarActualizar == 2) {
        verlog.debug("" + idCarteraDetalle);
        TbCarteraDetalle tbCarteraDetalle = delegateMAC.buscarTbCarteraDetalle(idCarteraDetalle);
        tbCarteraDetalle.setTbCategoria(new TbCategoria(idCategoria));
        tbCarteraDetalle.setNroRecibosDeuda(nroRecibosDeuda);
        tbCarteraDetalle.setCuotaInicialMinima(cuotaInicialMinima);
        tbCarteraDetalle.setNumeroCuotasMaximo(numeroCuotasMaxino);
        boolean resultadoGuardar = delegateMAC.actualizarCarteraDetalle(tbCarteraDetalle);
        if (resultadoGuardar) {
          respuesta.setId(TO_Respuesta.EXITO);
          respuesta.setMensaje("DETALLE DE CARTERA ACTUALIZADO CORRECTAMENTE");

        } else {
          respuesta.setId(TO_Respuesta.FRACASO);
          respuesta.setMensaje(
              "DETALLE DE CARTERA NO SE PUDO ACTUALIZAR. VERIFIQUE QUE ID CATEGORIA Y Nro DE RECIBOS DEUDA NO SE REPITA");
        }
      } else if (insertarActualizar == 1) {
        TbCarteraDetalle tbCarteraDetalle = new TbCarteraDetalle();
        tbCarteraDetalle.setTbCartera(new TbCartera(idCartera));
        tbCarteraDetalle.setTbCategoria(new TbCategoria(idCategoria));
        tbCarteraDetalle.setNroRecibosDeuda(nroRecibosDeuda);
        tbCarteraDetalle.setCuotaInicialMinima(cuotaInicialMinima);
        tbCarteraDetalle.setNumeroCuotasMaximo(numeroCuotasMaxino);
        boolean resultadoGuardar = delegateMAC.registrarCarteraDetalle(tbCarteraDetalle);
        if (resultadoGuardar) {
          respuesta.setId(TO_Respuesta.EXITO);
          respuesta.setMensaje("DETALLE DE CARTERA REGISTRADO CORRECTAMENTE");

        } else {
          respuesta.setId(TO_Respuesta.FRACASO);
          respuesta.setMensaje(
              "DETALLE DE CARTERA NO SE PUDO REGISTRAR. VERIFIQUE QUE ID CATEGORIA Y Nro DE RECIBOS DEUDA NO SE REPITA");
        }
      }
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  /*
   * NO SE USA
   * 
   * @RequestMapping(value = "buscarListaTipoReclamoProblemaOperacionalGeneral.htm")
   * public @ResponseBody String buscarListaTipoReclamoProblemaOperacionalGeneral(HttpServletRequest
   * request) { TO_Respuesta respuesta = new TO_Respuesta(); List<TbTipoReclamoProblema> lista =
   * null; try { lista = delegateReclamos.getListaTipoReclamoProblemaOperacionalGeneral();
   * List<TO_TipoReclamoProblema> listaConv =
   * Utiles_Convert_Entidad_TO.convierteTipoReclamoProblemaATO(lista); String toString =
   * JSONSerializer.toJSON(listaConv).toString(); respuesta.setId(TO_Respuesta.EXITO);
   * respuesta.setMensaje(""); respuesta.setData(toString); } catch (Exception ex) {
   * respuesta.setId(TO_Respuesta.ERROR_EXCEPCION); respuesta.setMensaje(ex.toString());
   * verlog.warn("buscarListaTipoReclamoProblemaGeneral.htm", ex); } finally { return
   * JSONSerializer.toJSON(respuesta).toString(); } }
   */
  // @RequestMapping(value = "buscarListaTipoReclamoProblemaParticular.htm")
  // public @ResponseBody
  // String buscarListaTipoReclamoProblemaParticular(HttpServletRequest request) {
  // TO_Respuesta respuesta = new TO_Respuesta();
  // List<TbTipoReclamoProblema> lista = null;
  // try {
  // lista = delegateReclamos.getListaTipoReclamoProblemaParticular();
  // List<TO_TipoReclamoProblema> listaConv =
  // Utiles_Convert_Entidad_TO.convierteTipoReclamoProblemaATO(lista);
  // String toString = JSONSerializer.toJSON(listaConv).toString();
  // respuesta.setId(TO_Respuesta.EXITO);
  // respuesta.setMensaje("");
  // respuesta.setData(toString);
  // } catch (Exception ex) {
  // respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
  // respuesta.setMensaje(ex.toString());
  // verlog.warn("buscarListaTipoReclamoProblemaParticular.htm", ex);
  // } finally {
  // return JSONSerializer.toJSON(respuesta).toString();
  // }
  // }
  /*
   * YA HAY UN METODO
   * 
   * @RequestMapping(value = "buscarTipoReclamoProblema.htm") public @ResponseBody String
   * buscarTipoReclamoProblema(HttpServletRequest request) { TO_Respuesta respuesta = new
   * TO_Respuesta(); Long idCorrTipoReclamoProblema = Util_Request.getLong(request,
   * "idCorrTipoReclamoProblema"); TbTipoReclamoProblema tbTipoReclamoProblema = null;
   * TO_TipoReclamoProblema to_TipoReclamoProblema = null; try { tbTipoReclamoProblema =
   * delegateReclamos.buscarTipoReclamoProblema(idCorrTipoReclamoProblema); to_TipoReclamoProblema =
   * Utiles_Convert_Entidad_TO.convierteTipoReclamoRecibo(tbTipoReclamoProblema);
   * respuesta.setId(TO_Respuesta.EXITO);
   * respuesta.setData(JSONSerializer.toJSON(to_TipoReclamoProblema).toString()); } catch (Exception
   * ex) { respuesta.setId(TO_Respuesta.ERROR_EXCEPCION); respuesta.setMensaje(ex.toString());
   * verlog.warn("buscarTipoReclamoProblema.htm", ex); } finally { return
   * JSONSerializer.toJSON(respuesta).toString(); } }
   */
  @RequestMapping(value = "buscarDatosProblemaParaConformidad.htm")
  public @ResponseBody String buscarDatosProblemaParaConformidad(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numProblema = Util_Request.getLong(request, "numProblema");
      ProblemaDatos problemaDatos =
          delegateReclamos.buscarDatosProblemaParaConformidad(numProblema);
      respuesta.setId(TO_Respuesta.EXITO);
      // if (problemaDatos.isPendiente()) respuesta.setMensaje("PROBLEMA ENCONTRADO");
      // else respuesta.setMensaje(problemaDatos.getMensajeBusquedaProblema());
      respuesta.setMensaje(problemaDatos.getMensajeBusquedaProblema());
      respuesta.setData(JSONSerializer.toJSON(problemaDatos).toString());
    } catch (RuntimeException ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn("buscarDatosProblema.htm", ex);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn("buscarDatosProblema.htm", ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "registrarResultadoOrdenTrabajo.htm")
  public @ResponseBody String registrarResultadoOrdenTrabajo(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numOrden = Util_Request.getLong(request, "numOrden");
      String resultado = Util_Request.getString(request, "resultado");
      delegateReclamos.registrarResultadoOrdenTrabajo(numOrden, resultado);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta
          .setMensaje("SE HA REGISTRADO SATISFACTORIAMENTE EL RESULTADO DE LA ORDEN DE TRABAJO");
    } catch (RuntimeException ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn("registrarResultadoOrdenTrabajo.htm", ex);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn("registrarResultadoOrdenTrabajo.htm", ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarDatosProblemaParaRegistrarReclamo.htm")
  public @ResponseBody String buscarDatosProblemaParaRegistrarReclamo(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numProblema = Util_Request.getLong(request, "numProblema");
      // Problema problema = delegateReclamos.buscarDatosProblemaParaRegistrarReclamo(numProblema);
      DataSuministroProblema dataSuministroProblema =
          delegateReclamos.buscarDatosProblemaParaRegistrarReclamo(numProblema);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("PROBLEMA ENCONTRADO");
      respuesta.setData(JSONSerializer.toJSON(dataSuministroProblema).toString());
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.error("buscarDatosProblemaParaRegistrarReclamo.htm", ec);

    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.error("buscarDatosProblemaParaRegistrarReclamo.htm", ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "registrarRecursoReconsideracion.htm")
  public @ResponseBody String registrarRecursoReconsideracion(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {

      Integer idTipoPlataformaT = Util_Request.getInt(request, "idTipoPlataformaT");
      long numReclamo = Util_Request.getLong(request, "numReclamo");
      long idTipoReclamoProblema = Util_Request.getLong(request, "idTipoReclamoProblema");
      String idTipoDocSol = Util_Request.getStringUpper(request, "idTipoDoc");
      String numDocSol = Util_Request.getString(request, "numDoc");
      String nombresSol = Util_Request.getStringUpper(request, "nombres");
      String apellidoPaternoSol = Util_Request.getStringUpper(request, "apellidoPaterno");
      String apellidoMaternoSol = Util_Request.getStringUpper(request, "apellidoMaterno");
      String razSocialSol = Util_Request.getStringUpper(request, "razSocial");
      String telefono = Util_Request.getStringUpper(request, "telefono");
      String email = Util_Request.getStringUpper(request, "email");
      String fundamento = Util_Request.getStringUpper(request, "fundamento");
      long resImpug = Util_Request.getLong(request, "resImpug");
      Boolean solContrst = Util_Request.getBoolean(request, "solContrst");
      Boolean solInspeccion = Util_Request.getBoolean(request, "solInspeccion");
      Boolean flagSolicituDePuroDerecho =
          Util_Request.getBoolean(request, "flagSolicituDePuroDerecho");
      Boolean flagAceptaNotificadoEmail = null;
      Boolean esExtemporaneo = Util_Request.getBoolean(request, "esExtemporaneo");
      int numDiasExtemporaneo = Util_Request.getInt(request, "numDiasExtemporaneo");
      Date fechaNotifica = Util_Request.getDate(request, "fechaNotifica");
      Date fechaMaxNotifica = Util_Request.getDate(request, "fechaMaxNotifica");
      Date fechaHoraInicioAtencion = Util_Request.getDateFormato(request, "fechaHoraInicioAtencion",
          Fecha.DATE_FORMAT_NOW_MSEC);
      String spruebas = Util_Request.getString(request, "pruebas");
      JSONArray jsonPruebas = JSONArray.fromObject(spruebas);

      TbRecursoReconsideracion tbRecursoReconsideracion = new TbRecursoReconsideracion();
      tbRecursoReconsideracion.setFechaMaximaNotificacionResolucion(fechaMaxNotifica);
      tbRecursoReconsideracion.setFechaNotificacion(fechaNotifica);
      tbRecursoReconsideracion.setFundamento(fundamento);
      tbRecursoReconsideracion.setTbReclamo(new TbReclamo(numReclamo));
      tbRecursoReconsideracion.setFlagUsuarioSolicitaContrastacion(solContrst);
      tbRecursoReconsideracion.setFlagUsuarioSolicitaInspeccion(solInspeccion);

      tbRecursoReconsideracion.setIdCorrTipoReclamoProblema(idTipoReclamoProblema);
      tbRecursoReconsideracion.setFlagSolicitudDePuroDerecho(flagSolicituDePuroDerecho);
      tbRecursoReconsideracion.setTbReclamosResoluciones(new TbReclamosResoluciones(resImpug));
      tbRecursoReconsideracion.setFlagEsExtemporaneo(esExtemporaneo);
      tbRecursoReconsideracion.setNumDiasExtemporaneo(numDiasExtemporaneo);
      tbRecursoReconsideracion.setNumDiasExtemporaneo(numDiasExtemporaneo);
      tbRecursoReconsideracion.setIdTipoPlataformaT(Parametro.idTipoPlataformaT_SISGECO.getInt());
      tbRecursoReconsideracion.setFechaHoraInicioAtencion(fechaHoraInicioAtencion);
      tbRecursoReconsideracion.setIdTipoPlataformaT(idTipoPlataformaT);
      // dependiendo de esExtemporaneo
      TbReclamosResolucionesExtemporaneas tbReclamosResolucionesExtemporaneas = null;
      if (esExtemporaneo) {
        // Solo pasa a atendido cuando se derive al cliente.
        tbRecursoReconsideracion
            .setIdEstadoReconsideracionT(Parametro.IdEstadoReconsideracion_EN_ATENCION.getVal());
        tbReclamosResolucionesExtemporaneas = new TbReclamosResolucionesExtemporaneas();
        tbReclamosResolucionesExtemporaneas.setAnio(new Fecha().getAnio());
        tbReclamosResolucionesExtemporaneas.setFechaProceso(new Fecha().getDate());
        tbReclamosResolucionesExtemporaneas.setResolucion(fundamento);
        tbReclamosResolucionesExtemporaneas.setIdUsuario(serviUsuario.getDniUsuario());
        tbReclamosResolucionesExtemporaneas.setNombreUsuario(serviUsuario.getUsuarioLogueado());
        // tbRecursoReconsideracion.setTbReclamosResolucionesExtemporaneas(tbReclamosResolucionesExtemporaneas);//Se
        // hace en el DAO
        tbRecursoReconsideracion.setFlagUsuarioSolicitaInspeccion(null);
      } else {
        tbRecursoReconsideracion
            .setIdEstadoReconsideracionT(Parametro.IdEstadoReconsideracion_EN_ATENCION.getVal());
      }

      List<TbRecursoReconsideracionPruebas> listaTbRecursoReconsideracionPruebas =
          new ArrayList<TbRecursoReconsideracionPruebas>(1);
      for (int i = 0; i < jsonPruebas.size(); i++) {
        Object get = jsonPruebas.get(i);
        TbRecursoReconsideracionPruebas tbRecursoReconsideracionPruebas =
            new TbRecursoReconsideracionPruebas();
        tbRecursoReconsideracionPruebas.setDescripcionPrueba(get.toString().toUpperCase());
        tbRecursoReconsideracionPruebas.setFlagNueva(Boolean.TRUE);
        listaTbRecursoReconsideracionPruebas.add(tbRecursoReconsideracionPruebas);
      }

      TbRecursoReconsideracionSolicitante tbRecursoReconsideracionSolicitante =
          new TbRecursoReconsideracionSolicitante();
      if (Parametro.IdTipoDocumentoT_RUC.compare(idTipoDocSol)) {
        tbRecursoReconsideracionSolicitante.setRazonSocial(razSocialSol);
      } else {
        tbRecursoReconsideracionSolicitante.setApMaterno(apellidoMaternoSol);
        tbRecursoReconsideracionSolicitante.setApPaterno(apellidoPaternoSol);
        tbRecursoReconsideracionSolicitante.setNombres(nombresSol);
      }
      tbRecursoReconsideracionSolicitante.setEmail(email);
      tbRecursoReconsideracionSolicitante.setTelefono(telefono);
      tbRecursoReconsideracionSolicitante.setIdTipoDocumentoT(idTipoDocSol);
      tbRecursoReconsideracionSolicitante.setIdCliente(numDocSol);

      delegateReclamos.registrarRecursoReconsideracion(tbRecursoReconsideracion,
          tbRecursoReconsideracionSolicitante, listaTbRecursoReconsideracionPruebas,
          tbReclamosResolucionesExtemporaneas);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setData(tbRecursoReconsideracion.getIdCorrRecursoReconsideracion().toString());
      respuesta.setMensaje("SE HA REGISTRADO SATISFACTORIAMENTE EL RECURSO DE RECONSIDERACIÓN Nro "
          + tbRecursoReconsideracion.getIdCorrRecursoReconsideracion());
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("registrarRecursoReconsideracion.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn("registrarRecursoReconsideracion.htm", ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "registrarRecursoApelacion.htm")
  public @ResponseBody String registrarRecursoApelacion(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Integer idTipoPlataformaT = Util_Request.getInt(request, "idTipoPlataformaT");
      long numReclamo = Util_Request.getLong(request, "numReclamo");
      long idTipoReclamoProblema = Util_Request.getLong(request, "idTipoReclamoProblema");
      String idTipoDocSol = Util_Request.getStringUpper(request, "idTipoDoc");
      String numDocSol = Util_Request.getString(request, "numDoc");
      String nombresSol = Util_Request.getStringUpper(request, "nombres");
      String apellidoPaternoSol = Util_Request.getStringUpper(request, "apellidoPaterno");
      String apellidoMaternoSol = Util_Request.getStringUpper(request, "apellidoMaterno");
      String razSocialSol = Util_Request.getStringUpper(request, "razSocial");
      String fundamento = Util_Request.getStringUpper(request, "fundamento");
      long resImpug = Util_Request.getLong(request, "resImpug");
      Boolean flagSolicituDePuroDerecho =
          Util_Request.getBoolean(request, "flagSolicituDePuroDerecho");
      Boolean flagAceptaNotificadoEmail = null;
      String cuerpoOficio = Util_Request.getString(request, "cuerpoOficio");
      boolean esExtemporaneo = Util_Request.getBoolean(request, "esExtemporaneo");
      int numDiasExtemporaneo = Util_Request.getInt(request, "numDiasExtemporaneo");
      Date fechaNotifica = Util_Request.getDate(request, "fechaNotifica");
      Date fechaMaxNotifica = Util_Request.getDate(request, "fechaMaxNotifica");
      Date fechaHoraInicioAtencion = Util_Request.getDateFormato(request, "fechaHoraInicioAtencion",
          Fecha.DATE_FORMAT_NOW_MSEC);
      String spruebas = Util_Request.getString(request, "pruebas");
      JSONArray jsonPruebas = JSONArray.fromObject(spruebas);

      // int idProvincia = Util_Request.getInt(request, "idProvincia");
      // int idDistrito = Util_Request.getInt(request, "idDistrito");

      TbRecursoApelacion tbRecursoApelacion = new TbRecursoApelacion();
      tbRecursoApelacion.setFechaMaximaNotificacionResolucion(fechaMaxNotifica);
      tbRecursoApelacion.setFechaNotificacion(fechaNotifica);
      tbRecursoApelacion.setFundamento(fundamento);
      tbRecursoApelacion.setTbReclamo(new TbReclamo(numReclamo));
      tbRecursoApelacion.setIdCorrTipoReclamoProblema(idTipoReclamoProblema);
      tbRecursoApelacion.setTbReclamosResoluciones(new TbReclamosResoluciones(resImpug));
      // tbRecursoApelacion.setIdDistrito(idDistrito);
      // tbRecursoApelacion.setIdProvincia(idProvincia);
      tbRecursoApelacion.setFlagSolicitudDePuroDerecho(flagSolicituDePuroDerecho);
      tbRecursoApelacion.setFlagEsExtemporaneo(esExtemporaneo);
      tbRecursoApelacion.setNumDiasExtemporaneo(numDiasExtemporaneo);
      tbRecursoApelacion.setFechaHoraInicioAtencion(fechaHoraInicioAtencion);

      TbReclamosResolucionesExtemporaneas tbReclamosResolucionesExtemporaneas = null;
      if (esExtemporaneo) {
        tbRecursoApelacion.setIdEstadoApelacionT(Parametro.IdEstadoApelacion_ATENDIDO.getVal());
        tbReclamosResolucionesExtemporaneas = new TbReclamosResolucionesExtemporaneas();
        tbReclamosResolucionesExtemporaneas.setAnio(new Fecha().getAnio());
        tbReclamosResolucionesExtemporaneas.setFechaProceso(new Fecha().getDate());
        tbReclamosResolucionesExtemporaneas.setResolucion(fundamento);
      } else {
        tbRecursoApelacion.setIdEstadoApelacionT(Parametro.IdEstadoApelacion_EN_ATENCION.getVal());
      }

      List<TbRecursoApelacionPruebas> listTbRecursoApelacionPruebases =
          new ArrayList<TbRecursoApelacionPruebas>(1);
      for (int i = 0; i < jsonPruebas.size(); i++) {
        Object get = jsonPruebas.get(i);
        TbRecursoApelacionPruebas tbRecursoApelacionPruebas = new TbRecursoApelacionPruebas();
        tbRecursoApelacionPruebas.setDescripcionPrueba(get.toString().toUpperCase());
        tbRecursoApelacionPruebas.setFlagNueva(Boolean.TRUE);
        listTbRecursoApelacionPruebases.add(tbRecursoApelacionPruebas);
      }

      TbRecursoApelacionSolicitante tbRecursoApelacionSolicitante =
          new TbRecursoApelacionSolicitante();
      if (Parametro.IdTipoDocumentoT_RUC.compare(idTipoDocSol)) {
        tbRecursoApelacionSolicitante.setRazonSocial(razSocialSol);
      } else {
        tbRecursoApelacionSolicitante.setApMaterno(apellidoMaternoSol);
        tbRecursoApelacionSolicitante.setApPaterno(apellidoPaternoSol);
        tbRecursoApelacionSolicitante.setNombres(nombresSol);
      }
      tbRecursoApelacionSolicitante.setIdTipoDocumentoT(idTipoDocSol);
      tbRecursoApelacionSolicitante.setIdCliente(numDocSol);

      TbOficioRemisionExpedienteASunass tbOficioRemisionExpedienteASunass =
          new TbOficioRemisionExpedienteASunass();
      tbOficioRemisionExpedienteASunass.setCuerpoOficio(cuerpoOficio);

      delegateReclamos.registrarRecursoApelacion(tbRecursoApelacion, tbRecursoApelacionSolicitante,
          listTbRecursoApelacionPruebases, tbReclamosResolucionesExtemporaneas,
          tbOficioRemisionExpedienteASunass);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setData(tbRecursoApelacion.getIdCorrRecursoApelacion().toString());
      respuesta.setMensaje("SE HA REGISTRADO SATISFACTORIAMENTE EL RECURSO DE APELACION NUMERO "
          + tbRecursoApelacion.getIdCorrRecursoApelacion());
    } catch (RuntimeException ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn("registrarApelacion.htm", ex);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn("registrarApelacion.htm", ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  // ESTE METDO ES EL MISMO PARA LA OFICINA VIRTUAL
  @RequestMapping(value = "buscarDatosReclamoParaReconsideracion.htm")
  public @ResponseBody String buscarDatosReclamoParaReconsideracion(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      int idTipoPlataformaT = Util_Request.getInt(request, "idTipoPlataformaT");
      long numReclamo = Util_Request.getLong(request, "numReclamo");
      // LOS CAMPOS idTipoDocumento Y numDocumento SON PARA VALIDAR SI TIENE CUENTA EN LA OFICINA
      // VIRTUAL
      String idTipoDocumento = Util_Request.getString(request, "idTipoDocumento");
      String numDocumento = Util_Request.getString(request, "numDocumento");

      ReclamoParaReconsideracion reclamoParaReconsideracion =
          delegateReclamos.buscarDatosReclamoParaReconsideracion(numReclamo, idTipoPlataformaT,
              idTipoDocumento, numDocumento);
      String mensaje = "SE VALIDÁ  RECLAMO Nro " + numReclamo + " CORRECTAMENTE";
      reclamoParaReconsideracion.setMensaje(mensaje);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje(mensaje);
      respuesta.setData(JSONSerializer.toJSON(reclamoParaReconsideracion).toString());//
      // if
      // (Parametro.IdEstadoReclamo_EN_ATENCION.compare(reclamoParaReconsideracion.getIdEstadoReclamo()))
      // respuesta.setMensaje("RECLAMO PENDIENTE ENCONTRADO");
      // else respuesta.setMensaje("RECLAMO SE ENCUENTRA EN ESTADO " +
      // reclamoParaReconsideracion.getDescEstadoReclamo());
      // EL SISTEMA YA CONTROLA CUANDO FINALIZAR RECLAMOS
      // if (reclamoParaReconsideracion.getNumDiasExtemporaneo() > 0) respuesta.setMensaje("PLAZO
      // VENCIDO PARA PRESENTAR RECURSO DE RECONSIDERACION. SE GENERARA RESOLUCION POR
      // EXTEMPORANEIDAD SIN MAYOR TRÁMITE");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDatosReclamoParaReconsideracion.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);

    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarDatosReclamoParaApelacion.htm")
  public @ResponseBody String buscarDatosReclamoParaApelacion(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Integer idTipoPlataformaT = Util_Request.getInt(request, "idTipoPlataformaT");
      long numReclamo = Util_Request.getLong(request, "numReclamo");
      // LOS CAMPOS idTipoDocumento Y numDocumento SON PARA VALIDAR SI TIENE CUENTA EN LA OFICINA
      // VIRTUAL
      String idTipoDocumento = Util_Request.getString(request, "idTipoDocumento");
      String numDocumento = Util_Request.getString(request, "numDocumento");

      ReclamoParaApelacion reclamoParaApelacion = delegateReclamos.buscarDatosReclamoParaApelacion(
          numReclamo, idTipoPlataformaT, idTipoDocumento, numDocumento);
      respuesta.setId(TO_Respuesta.EXITO);
      if (Parametro.IdEstadoReclamo_EN_ATENCION.compare(reclamoParaApelacion.getIdEstadoReclamo()))
        respuesta.setMensaje("RECLAMO PENDIENTE ENCONTRADO");
      else
        respuesta.setMensaje(
            "RECLAMO SE ENCUENTRA EN ESTADO " + reclamoParaApelacion.getDescEstadoReclamo());
      if (reclamoParaApelacion.getNumDiasExtemporaneo() > 0)
        respuesta.setMensaje(
            "PLAZO VENCIDO PARA PRESENTAR RECURSO DE APELACION. SE GENERARA RESOLUCION POR EXTEMPORANEIDAD SIN MAYOR TRÁMITE");
      if (reclamoParaApelacion
          .getNumDiasTranscToApelacion() > Parametro.NumDiasMaximoParaNotificarResolucion.getInt()
              + Parametro.NumDiasMaximoParaPresentarRecursoApelacion.getInt())
        respuesta.setMensaje(
            "LA PRESENTACION DEL RECURSO DEVIENE EN EXTEMPORANEO POR HABERSE EXCEDIDO EL PLAZO DESDE LA FECHA DE NOTIFICACION");

      respuesta.setData(JSONSerializer.toJSON(reclamoParaApelacion).toString());
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDatosReclamoParaApelacion.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "darConformidadNotificarProblema.htm")
  public @ResponseBody String darConformidadNotificarProblema(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numProblema = Util_Request.getLong(request, "numProblema");
      String dni = Util_Request.getStringUpper(request, "dni");
      String nombre = Util_Request.getStringUpper(request, "nombre");
      Date fechaSolucionado = Util_Request.getDate(request, "fechaSolucionado");
      Date horaSolucionado =
          Fecha.getTimeFromHourString(Util_Request.getString(request, "horaSolucionado"));
      String observacion = Util_Request.getStringUpper(request, "observacion");
      int codAccion = Util_Request.getInt(request, "codAccion");
      String numOrdenServicio = Util_Request.getStringUpper(request, "numOrdenServicio");
      String causaIncumplimentoPlazo =
          Util_Request.getStringUpper(request, "causaIncumplimentoPlazo");
      String justificacionIncumplimentoPlazo =
          Util_Request.getStringUpper(request, "justificacionIncumplimentoPlazo");
      String placaHidrojet = Util_Request.getStringUpper(request, "placaHidrojet");
      Double metraje = Util_Request.getDouble(request, "metraje");
      Integer tipoConducto = Util_Request.getInt(request, "tipoConducto");
      Integer diametroRed = Util_Request.getInt(request, "diametroRed");
      Integer numBuzon = Util_Request.getInt(request, "numBuzon");
      String materialRed = Util_Request.getStringUpper(request, "materialRed");
      delegateReclamos.darConformidadNotificarProblema(numProblema, dni, nombre, fechaSolucionado,
          horaSolucionado, observacion, codAccion, numOrdenServicio, causaIncumplimentoPlazo,
          justificacionIncumplimentoPlazo, placaHidrojet, metraje, tipoConducto, diametroRed,
          numBuzon, materialRed);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje(
          Parametro.codigoAccionAtencionProblema_REGISTRAR_CONFORMIDAD.getInt() == codAccion
              ? "SE HA REGISTRADO LA CONFORMIDAD AL PROBLEMA Nro " + numProblema
              : "SE HA ENVIADO EMAIL AL CLIENTE SOBRE ATENCION DEL PROBLEMA Nro " + numProblema);
      respuesta.setData("");
    } catch (ExceptionComercial ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn("darConformidadNotificarProblemaRE.htm", ex);
    } catch (RuntimeException ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn("darConformidadNotificarProblemaEx.htm", ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarListaConvenioEncargatura.htm")
  public @ResponseBody String buscarListaConvenioEncargatura(HttpServletRequest request) {
    TO_Respuesta rpta = new TO_Respuesta();
    List<ConvenioEncargatura> lista = null;
    try {
      lista = delegateMAC.buscarListaTbConvenioEncargadura();
      JSONArray array = new JSONArray();
      for (ConvenioEncargatura obj : lista) {
        JSONObject o = new JSONObject();
        o.put("id", obj.getIdCorrConvenioEncargatura());
        o.put("descripcion", obj.getDescripcion());
        array.add(o);
      }
      rpta.setId(TO_Respuesta.EXITO);
      rpta.setMensaje("LISTA CARGADA");
      rpta.setData(JSONSerializer.toJSON(array).toString());

    } catch (Exception ex) {
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje(ex.toString());
      verlog.warn("buscarListaConvenioEncargatura.htm", ex);
    } finally {
      return JSONSerializer.toJSON(rpta).toString();
    }
  }

  @RequestMapping(value = "obtenerConveniosPorSuministro.htm")
  public @ResponseBody String obtenerConveniosPorSuministro(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    TO_ConveniosPorSuministro conveniosPorSuministro = null;
    try {
      long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      conveniosPorSuministro = delegateMAC.obtenerConveniosPorSuministro(numInscripcion);
      respuesta.setData(JSONSerializer.toJSON(conveniosPorSuministro).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      boolean empty = conveniosPorSuministro.getListaDataConvenio().isEmpty();
      if (empty) {
        respuesta.setMensaje("SUMINISTRO NO TIENE CONVENIOS REGISTRADOS");
      } else {
        respuesta
            .setMensaje("SE HAN ENCONTRADO " + conveniosPorSuministro.getListaDataConvenio().size()
                + " CONVENIO(S) DEL SUMINISTRO " + numInscripcion);
      }
    } catch (RuntimeException e) {
      verlog.warn(e.toString(), e);
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(e.toString());
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "obtenerConvenioActivoPorSuministro.htm")
  public @ResponseBody String obtenerConvenioActivoPorSuministro(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    TbConveniosSuministro convenioPorSuministro = null;
    try {
      long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      convenioPorSuministro = delegateMAC.obtenerConvenioActivoPorSuministro(numInscripcion);
      respuesta.setData(convenioPorSuministro.getTbConvenio().getIdCorrConvenios().toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE HA ENCONTRADO EL CONVENIO ACTIVO Nro "
          + convenioPorSuministro.getTbConvenio().getIdCorrConvenios() + " DEL SUMINISTRO "
          + numInscripcion);
    } catch (RuntimeException e) {
      verlog.warn(e.toString(), e);
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(e.toString());
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "obtenerDataConvenio.htm")
  public @ResponseBody String obtenerDataConvenio(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    TO_DataConvenio dataConvenio = null;
    try {
      Long numConvenio = Util_Request.getLong(request, "numConvenio");
      dataConvenio = delegateMAC.obtenerDataConvenioPorConvenio(numConvenio.longValue());
      respuesta.setData(JSONSerializer.toJSON(dataConvenio).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("CONVENIO ENCONTRADO");
    } catch (RuntimeException e) {
      verlog.warn(e.toString());
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(e.toString());
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarCuotasConveniosPagoAdelantado.htm")
  public @ResponseBody String buscar_cuotas_convenios(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    TO_DataConvenio dataConvenio = null;
    try {
      long numConvenio = Util_Request.getLong(request, "id_convenio");
      dataConvenio = delegateMAC.obtenerDataConvenioParaPagoAdelantado(numConvenio);
      respuesta.setData(JSONSerializer.toJSON(dataConvenio).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("CONVENIO ENCONTRADO");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarCuotasConveniosPagoAdelantado.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn("buscarCuotasConveniosPagoAdelantado.htm----------" + ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "verCuotasConvenios.htm")
  public @ResponseBody String verCuotasConvenios(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    TO_DataConvenio dataConvenio = null;
    JSONObject obj = new JSONObject();

    try {
      int opcion = Util_Request.getInt(request, "opcion");
      long numConvenio = Util_Request.getLong(request, "num_convenio");
      if (opcion == 1) {
        Double tam = Util_Request.getDouble(request, "tam");
        Double amortizacion = Util_Request.getDouble(request, "amortizacion");
        int cant_cuotas = Util_Request.getInt(request, "cant_cuotas");
        Double cuotaFija = Util_Request.getDouble(request, "cuotaFija");
        String periodo_inicial = Util_Request.getString(request, "periodo_inicial");
        dataConvenio = delegateMAC.obtenerDataConvenioParaPagoAdelantado(numConvenio, tam,
            amortizacion, cant_cuotas, cuotaFija, periodo_inicial);
      } else {
        int cant_cuotas_pagar = Util_Request.getInt(request, "cant_cuotas_pagar");
        dataConvenio =
            delegateMAC.obtenerDataConvenioParaPagoAdelantado(numConvenio, cant_cuotas_pagar);
      }
      respuesta.setData(JSONSerializer.toJSON(dataConvenio).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("CONVENIO ENCONTRADO");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarCuotasConveniosPagoAdelantado.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      verlog.warn("buscarCuotasConveniosPagoAdelantado.htm----------" + ex.toString(), ex);
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "mantenimiento_numero_cuotas.htm")
  public @ResponseBody String mantenimiento_numero_cuotas(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      int n_cuotas = Util_Request.getInt(request, "n_cuotas");
      String opcion_cuotas = Util_Request.getString(request, "opcion_cuotas");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("mantenimiento_numero_cuotas.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      verlog.warn("mantenimiento_numero_cuotas.htm----------" + ex.toString(), ex);
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "calcular_monto_pago_adelantado.htm")
  public @ResponseBody String calcular_monto_pago_adelantado(HttpServletRequest request) {
    TO_Respuesta rpta = new TO_Respuesta();
    Long id_convenio = Util_Request.getLong(request, "id_convenio");
    Integer cantCuotas = Util_Request.getInt(request, "cant_cuotas");
    Integer contadorCuotas = 0;
    BigDecimal sumaCuotas = BigDecimal.ZERO;
    JSONObject obj = new JSONObject();
    try {
      List<mac_TableBeanBinding_Consulta_Cuotas_Convenio> lista =
          delegateMAC.buscarCuotasConvenios(id_convenio);
      for (mac_TableBeanBinding_Consulta_Cuotas_Convenio cuotas : lista) {
        if (cuotas.getId_estado_cuota() == 0) {
          if (contadorCuotas < cantCuotas) {
            sumaCuotas = sumaCuotas.add(BigDecimal.valueOf(cuotas.getMonto()));
            contadorCuotas++;
          }
        }
      }
      obj.put("suma_cuotas", sumaCuotas);
      obj.put("nuevo_pendiente",
          BigDecimal.valueOf(lista.get(0).getMonto_total_pend()).subtract(sumaCuotas));
      obj.put("igv_utilzado", BigDecimal.ZERO);
      obj.put("igv_calculado", BigDecimal.ZERO);
      obj.put("monto_total", sumaCuotas.add(BigDecimal.ZERO));

      rpta.setId(TO_Respuesta.EXITO);
      rpta.setMensaje("MONTO CALCULADO");
      rpta.setData(JSONSerializer.toJSON(obj.toString()).toString());

    } catch (Exception ex) {
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje(ex.toString());
      verlog.warn("buscar_cuotas_convenios.htm", ex);
    } finally {
      return JSONSerializer.toJSON(rpta).toString();
    }
  }

  @RequestMapping(value = "generar_nota_pago_adelantado_cuotas_convenio.htm")
  public @ResponseBody String generar_nota_pago_adelantado_cuotas_convenio(
      HttpServletRequest request) {
    TO_Respuesta rpta = new TO_Respuesta();
    Long id_convenio = Util_Request.getLong(request, "id_convenio");
    Integer cant_cuotas = Util_Request.getInt(request, "cant_cuotas");

    JSONObject obj = new JSONObject();
    try {
      ArrayList<String> notas =
          delegateMAC.generarNota_Pago_Adelanto_Convenios(id_convenio, cant_cuotas);

      rpta.setId(TO_Respuesta.EXITO);
      JSONArray data = new JSONArray();
      String msg = "NOTA(S) GENERADA(S) SATISFACTORIAMENTE :";
      for (String nota : notas) {
        JSONObject o = new JSONObject();
        o.put("id_nota", nota);
        msg = msg + " " + nota + ". ";
        data.add(JSONSerializer.toJSON(o).toString().toString());

      }

      rpta.setMensaje(msg);

      // String[] arr = cad_rpta.split("-");
      // obj.put("serie", arr[0]);
      // obj.put("codigo", arr[1]);
      // obj.put("verificacion", arr[2]);
      rpta.setData(JSONSerializer.toJSON(data).toString());

    } catch (Exception ex) {
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje(ex.toString());
      verlog.warn("buscar_cuotas_convenios.htm", ex);
    } finally {
      return JSONSerializer.toJSON(rpta).toString();
    }
  }

  @RequestMapping(value = "deshabilitaDiaNegociacion.htm")
  public @ResponseBody String deshabilitaDiaNegociacion(ModelMap modelo, HttpServletRequest req) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long corrLocalidad = Util_Request.getLong(req, "corrLocalidad");
      int deshabilitarDiasEspecialAnioDiaMDNeg_Mac =
          Util_Request.getInt(req, "txtDeshabilitarDiasEspecialAnioDiaMDNeg_Mac") != null
              ? Util_Request.getInt(req, "txtDeshabilitarDiasEspecialAnioDiaMDNeg_Mac")
              : 0;
      int deshabilitarDiasEspecialAnioAnioMDNeg_Mac =
          Util_Request.getInt(req, "txtDeshabilitarDiasEspecialAnioAnioMDNeg_Mac") != null
              ? Util_Request.getInt(req, "txtDeshabilitarDiasEspecialAnioAnioMDNeg_Mac")
              : 0;

      String listaFechas = Util_Request.getString(req, "fechas");

      boolean rpta = delegateReclamos.deshabilitaDiaNegociacion(corrLocalidad, listaFechas,
          deshabilitarDiasEspecialAnioDiaMDNeg_Mac, deshabilitarDiasEspecialAnioAnioMDNeg_Mac);
      if (rpta) {
        respuesta.setMensaje("D&Iacute;A DE NEGOCIACI&Oacute;N DESHABILITADO CORRECTAMENTE");
        respuesta.setId(TO_Respuesta.EXITO);
      } else {
        respuesta.setMensaje("OCURRIÓ UN ERROR AL DESHABILITAR D&Iacute;A DE NEGOCIACI&OIacute;N ");
        respuesta.setId(TO_Respuesta.FRACASO);
      }

    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("deshabilitaDiaNegociacion.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      respuesta.setMensaje("EXCEPCI&Oacute;N " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn(e.toString(), e);
    }

    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarDiaNegociacion.htm")
  public @ResponseBody String buscarDiaNegociacion(ModelMap modelo, HttpServletRequest req) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long corrLocalidad = Util_Request.getLong(req, "corrLocalidad");
      String fecha = Util_Request.getString(req, "fecha");
      TbDiasNegociacion tbDiasNegociacion =
          delegateReclamos.buscarDiaNegociacion(corrLocalidad, new Fecha(fecha).getDate());
      if (tbDiasNegociacion != null) {
        JSONObject jsono = new JSONObject();
        jsono.put("numInspectores", tbDiasNegociacion.getNumeroInspectores());
        jsono.put("numNegociadores", tbDiasNegociacion.getNumeroNegociadores());
        respuesta.setData(JSONSerializer.toJSON(jsono).toString());
        respuesta.setMensaje("N&Uacute;MERO DE INSPECTORES Y NEGOCIADORES ENCONTRADOS");
        respuesta.setId(TO_Respuesta.EXITO);
      } else {
        respuesta.setMensaje("NO SE ENCONTRO N&Uacute;MERO DE INSPECTORES Y NEGOCIADORES");
        respuesta.setId(TO_Respuesta.FRACASO);
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDiaNegociacion.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      respuesta.setMensaje("EXCEPCI&Oacute;N " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn(e.toString(), e);
    }

    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "modificarNumInpectoresNegociadores.htm")
  public @ResponseBody String modificarNumInpectoresNegociadores(ModelMap modelo,
      HttpServletRequest req) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long corrLocalidad = Util_Request.getLong(req, "corrLocalidad");
      String fecha = Util_Request.getString(req, "fecha");
      int numInspectores = Util_Request.getInt(req, "numInspectores");
      int numNegociadores = Util_Request.getInt(req, "numNegociadores");
      Boolean flagAsignarInsNegPorDiaMes =
          Util_Request.getBoolean(req, "flagAsignarInsNegPorDiaMes");
      boolean modificar = delegateReclamos.modificarNumInpectoresNegociadores(corrLocalidad,
          new Fecha(fecha).getDate(), numInspectores, numNegociadores, flagAsignarInsNegPorDiaMes);
      if (modificar) {
        respuesta
            .setMensaje("N&Uacute;MERO DE INSPECTORES Y NEGOCIADORES MODIFICADO CORRECTAMENTE");
        respuesta.setId(TO_Respuesta.EXITO);
      } else {
        respuesta.setMensaje("NO SE PUDO MODIFICAR N&Uacute;MERO DE INSPECTORES Y NEGOCIADORES ");
        respuesta.setId(TO_Respuesta.FRACASO);
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("modificarNumInpectoresNegociadores.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      respuesta.setMensaje("EXCEPCI&Oacute;N " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn(e.toString(), e);
    }

    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "guardaDiaNegociacion.htm")
  public @ResponseBody String guardaDiaNegociacion(ModelMap modelo, HttpServletRequest req) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long corrLocalidad = Util_Request.getLong(req, "corrLocalidad");
      int todosDiasAnio = Util_Request.getInt(req, "txtTodosDiasAnioMDNeg_Mac") != null
          ? Util_Request.getInt(req, "txtTodosDiasAnioMDNeg_Mac")
          : 0;
      int todosDiasMesAnioMes = Util_Request.getInt(req, "txtTodosDiasMesAnioMesMDNeg_Mac") != null
          ? Util_Request.getInt(req, "txtTodosDiasMesAnioMesMDNeg_Mac")
          : 0;
      int todosDiasMesAnioAnio =
          Util_Request.getInt(req, "txtTodosDiasMesAnioAnioMDNeg_Mac") != null
              ? Util_Request.getInt(req, "txtTodosDiasMesAnioAnioMDNeg_Mac")
              : 0;
      String todosDiasDiaAnioDias = Util_Request.getString(req, "txtTodosDiasDiaAnioDiasMDNeg_Mac");
      boolean filtroSabados = Util_Request.getBoolean(req, "filtroSabados");
      boolean filtroDomingos = Util_Request.getBoolean(req, "filtroDomingos");

      boolean rpta =
          delegateReclamos.guardaDiaNegociacion(corrLocalidad, todosDiasAnio, todosDiasMesAnioMes,
              todosDiasMesAnioAnio, todosDiasDiaAnioDias, filtroSabados, filtroDomingos);

      if (rpta) {
        respuesta.setMensaje("D&Iacute;A DE NEGOCIACI&Oacute;N DESHABILITADO CORRECTAMENTE");
        respuesta.setId(TO_Respuesta.EXITO);
      } else {
        respuesta.setMensaje("OCURRIÓ UN ERROR AL REGISTRAR D&Iacute;A DE NEGOCIACI&Oacute;N");
        respuesta.setId(TO_Respuesta.FRACASO);
      }

    } catch (Exception e) {
      respuesta.setMensaje("EXCEPCI&Oacute;N " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn(e.toString(), e);
    }

    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "mostrarTodosDiasNegociacion.htm")
  public @ResponseBody String mostrarTodosDiasNegociacion(ModelMap modelo, HttpServletRequest req) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long corrLocalidad = Util_Request.getLong(req, "corrLocalidad");
      List<TbDiasNegociacion> todosDiasNegociacion =
          delegateReclamos.mostrarTodosDiasNegociacion(corrLocalidad);
      if (todosDiasNegociacion.size() > 0) {
        JSONArray jsona = new JSONArray();
        for (TbDiasNegociacion tbDiasNegociacion : todosDiasNegociacion) {
          JSONObject jsono = new JSONObject();
          jsono.put("fecha",
              new Fecha(tbDiasNegociacion.getDia(), Fecha.DATE_FORMAT_DEFAULT).getFecha());
          jsona.add(jsono);
        }
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("SE ENCONTRARON FECHAS DESHABILITADAS");
        respuesta.setData(JSONSerializer.toJSON(jsona.toString()).toString());
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("NO SE ENCONTRARON FECHAS DESHABILITADAS");
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("mostrarTodosDiasNegociacion.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      respuesta.setMensaje("EXCEPCI&Oacute;N " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn(e.toString(), e);
    }

    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "GenerarRep_Mac_Nota_CodigoNota.htm")
  public @ResponseBody String GenerarRep_Mac_Nota_CodigoNota(ModelMap modelo,
      HttpServletRequest req, HttpServletResponse res) {
    String arrayRutas_cadena = Util_Request.getString(req, "id_notas");
    JSONArray arrayRutas = JSONArray.fromObject(arrayRutas_cadena);
    Long id_convenio = Util_Request.getLong(req, "id_convenio");
    try {
      List<JasperPrint> lista_jasper = new ArrayList<JasperPrint>();
      ArrayList<Map<String, String>> lista_parametros = new ArrayList<Map<String, String>>();
      for (int i = 0; i < arrayRutas.size(); i++) {
        JSONObject obj_ruta = arrayRutas.getJSONObject(i);
        verlog.debug(">>>>>>>>>>" + obj_ruta.getString("id_nota"));
        String[] aux = obj_ruta.getString("id_nota").trim().split("-");
        TbNota nota = delegateRecaudacion.buscarReciboNota(aux[0], aux[1], aux[2]);
        Map parametros = new HashMap();
        parametros.put("v_id_corr", nota.getIdCorrTbNota());
        parametros.put("duplicado", false);
        parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        JasperPrint jasperPrint =
            delegateCM.generarReporte("Rep_Mac_Nota_x_Id_corr.jasper", parametros);
        lista_jasper.add(jasperPrint);
      }
      generarReporteWebConjunto(lista_jasper, req, res,
          "ADELANTO DE PAGOS CONVENIO :" + id_convenio);
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
    return "#";
  }

  @RequestMapping(value = "generarReporteFormato8Sunass.htm") // Recurso de reconsideracion
  public @ResponseBody String generarReporteFormato8Sunass(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    try {
      long numRecurso = Util_Request.getLong(req, "numRecurso");
      boolean esExtemporaneo = Util_Request.getBoolean(req, "esExtemporaneo");
      Boolean duplicado = (req.getParameter("duplicado") == null) ? false
          : Util_Request.getBoolean(req, "duplicado");
      TbRecursoReconsideracion tbRecursoReconsideracion =
          delegateReclamos.buscarTbRecursoReconsideracion(numRecurso);
      if (tbRecursoReconsideracion == null) {
        throw new ExceptionComercial("NO EXISTE RECURSO DE RECONSIDERACION " + numRecurso);
      }
      Map parametros = new HashMap();
      parametros.put("v_id_corr_recurso_reconsideracion", numRecurso);
      parametros.put("duplicado", duplicado);
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      if (!esExtemporaneo) {
        if (tbRecursoReconsideracion.getFlagUsuarioSolicitaInspeccion() != null
            && tbRecursoReconsideracion.getFlagUsuarioSolicitaInspeccion()) {
          Map par1 = new HashMap();
          par1.put("num_reclamo", null);
          par1.put("num_recurso", tbRecursoReconsideracion.getIdCorrRecursoReconsideracion());
          par1.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
          parametros.put("Rep_Mac_Resumen_Acta_Inspeccion_Interna.jasper", par1);// Formato 5

          Map par2 = new HashMap();
          par2.put("num_reclamo", null);
          par2.put("num_recurso", tbRecursoReconsideracion.getIdCorrRecursoReconsideracion());
          parametros.put("Rep_Mac_Resumen_Acta_Inspeccion_Externa.jasper", par2);// Formato 6

          Map par4 = new HashMap();
          par4.put("num_reclamo", null);
          par4.put("num_recurso", tbRecursoReconsideracion.getIdCorrRecursoReconsideracion());
          par4.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
          parametros.put("Rep_Mac_Notificacion_Ext_Int.jasper", par4);
        }
      } else {
        Map par5 = new HashMap();

        par5.put("num_recurso", tbRecursoReconsideracion.getIdCorrRecursoReconsideracion());
        par5.put("v_nombre_recurso", "RECONSIDERACIÓN");
        par5.put("v_id_reclamo", tbRecursoReconsideracion.getTbReclamo().getIdCorrReclamo());
        par5.put("v_desc_reclamo", tbRecursoReconsideracion.getTbReclamo().getBreveDescripcion());
        par5.put("v_fund_reconsideracion", tbRecursoReconsideracion.getFundamento());
        par5.put("v_num_inscripcion", tbRecursoReconsideracion.getNumInscripcion());
        par5.put("v_dato_usuario",
            tbRecursoReconsideracion.getTbRecursoReconsideracionSolicitante().getNombres() + " "
                + tbRecursoReconsideracion.getTbRecursoReconsideracionSolicitante().getApPaterno()
                + " "
                + tbRecursoReconsideracion.getTbRecursoReconsideracionSolicitante().getApMaterno());
        par5.put("v_fecha_reclamo", tbRecursoReconsideracion.getTbReclamo().getFechaReclamo());
        par5.put("v_desc_provincia",
            servicioUsuario.getDescripcionProvincia(tbRecursoReconsideracion.getIdProvincia()));
        par5.put("v_desc_distrito", servicioUsuario.getDescripcionDistrito(
            tbRecursoReconsideracion.getIdProvincia(), tbRecursoReconsideracion.getIdDistrito()));
        // par5.put("v_desc_fecha_reso", (new
        // ArrayList<TbReclamosResolucionesExtemporaneas>(tbRecursoReconsideracion.getTbReclamosResolucionesExtemporaneasCollection())).get(0).getFechaProceso());
        par5.put("v_desc_fecha_reso",
            tbRecursoReconsideracion.getTbReclamosResolucionesExtemporaneas().getFechaProceso());
        par5.put("v_id_resolucion",
            tbRecursoReconsideracion.getTbReclamosResolucionesExtemporaneas()
                .getIdCorrTbReclamosResolucionesExtemporaneas());
        par5.put("v_anio_reso", tbRecursoReconsideracion.getTbReclamosResoluciones().getAnio());
        par5.put("v_id_provincia", tbRecursoReconsideracion.getIdProvincia());
        par5.put("v_id_distrito", tbRecursoReconsideracion.getIdDistrito());
        par5.put("v_num_dias_extemporaneo", tbRecursoReconsideracion.getNumDiasExtemporaneo());
        par5.put("v_abreviatura_zonal", servicioUsuario.getAbreviaturaZonal(
            tbRecursoReconsideracion.getIdProvincia(), tbRecursoReconsideracion.getIdDistrito()));
        par5.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        parametros.put("Rep_MAC_Resolucion_Por_Extemporaneo.jasper", par5);
      }
      /*
       * A PEDIDO DEL OBLEA PORQUE NO SE NOTIFICA CON ESOS FORMATOS Map par3 = new HashMap();
       * par3.put("num_reclamo", tbRecursoReconsideracion.getTbReclamo().getIdCorrReclamo());
       * par3.put("num_recurso", tbRecursoReconsideracion.getIdCorrRecursoReconsideracion());
       * par3.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
       * parametros.put("Rep_Mac_Notificacion_Audiencia_Acuerdo_Partes.jasper", par3);
       * 
       * Map par6 = new HashMap(); par6.put("v_id_codreclamo",
       * tbRecursoReconsideracion.getTbReclamo().getIdCorrReclamo());
       * parametros.put("Rep_MAC_CedulaNotificacion_audiencia.jasper", par6);
       */
      visualizarReporteWeb("pdf", parametros, "Rep_MAC_Reconsideracion_Presentacion", req, res,
          "RECURSO DE RECONSIDERACION NUMERO " + numRecurso);// num_insc
    } catch (RuntimeException ex) {
      verlog.warn(ex.toString());
      ex.printStackTrace();
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
      ex.printStackTrace();
    }
    return "#";
  }

  @RequestMapping(value = "generarReporteFormato9Sunass.htm")
  public @ResponseBody String generarReporteFormato9Sunass(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    try {
      Long numRecurso = Util_Request.getLong(req, "numRecurso");
      boolean esExtemporaneo = Util_Request.getBoolean(req, "esExtemporaneo");
      Boolean duplicado = (req.getParameter("duplicado") == null) ? false
          : Util_Request.getBoolean(req, "duplicado");
      TbRecursoApelacion tbRecursoApelacion = delegateReclamos.buscarTbRecursoApelacion(numRecurso);
      if (tbRecursoApelacion == null) {
        throw new ExceptionComercial("NO EXISTE RECURSO DE APELACION " + numRecurso);
      }
      Map parametros = new HashMap();
      parametros.put("v_id_corr_recurso_apelacion", numRecurso);
      parametros.put("duplicado", duplicado);
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());

      if (esExtemporaneo) {
        Map par1 = new HashMap();
        verlog.debug("tbRecursoApelacion: " + tbRecursoApelacion.toString());
        par1.put("num_recurso", tbRecursoApelacion.getIdCorrRecursoApelacion());
        par1.put("v_nombre_recurso", "APELACIÓN");
        par1.put("v_id_reclamo", tbRecursoApelacion.getTbReclamo().getIdCorrReclamo());
        par1.put("v_desc_reclamo", tbRecursoApelacion.getTbReclamo().getBreveDescripcion());
        par1.put("v_fund_reconsideracion", tbRecursoApelacion.getFundamento());
        par1.put("v_num_inscripcion", tbRecursoApelacion.getNumInscripcion());
        par1.put("v_dato_usuario",
            tbRecursoApelacion.getTbRecursoApelacionSolicitante().getNombres() + " "
                + tbRecursoApelacion.getTbRecursoApelacionSolicitante().getApPaterno() + " "
                + tbRecursoApelacion.getTbRecursoApelacionSolicitante().getApMaterno());
        par1.put("v_fecha_reclamo", tbRecursoApelacion.getTbReclamo().getFechaReclamo());
        par1.put("v_desc_provincia",
            servicioUsuario.getDescripcionProvincia(tbRecursoApelacion.getIdProvincia()));
        par1.put("v_desc_distrito", servicioUsuario.getDescripcionDistrito(
            tbRecursoApelacion.getIdProvincia(), tbRecursoApelacion.getIdDistrito()));
        // par1.put("v_desc_fecha_reso", (new
        // ArrayList<TbReclamosResolucionesExtemporaneas>(tbRecursoReconsideracion.getTbReclamosResolucionesExtemporaneasCollection())).get(0).getFechaProceso());
        par1.put("v_desc_fecha_reso",
            tbRecursoApelacion.getTbReclamosResolucionesExtemporaneas().getFechaProceso());
        par1.put("v_id_resolucion", tbRecursoApelacion.getTbReclamosResolucionesExtemporaneas()
            .getIdCorrTbReclamosResolucionesExtemporaneas());
        par1.put("v_anio_reso", tbRecursoApelacion.getTbReclamosResoluciones().getAnio());
        par1.put("v_id_provincia", tbRecursoApelacion.getIdProvincia());
        par1.put("v_id_distrito", tbRecursoApelacion.getIdDistrito());
        par1.put("v_num_dias_extemporaneo", tbRecursoApelacion.getNumDiasExtemporaneo());
        par1.put("v_abreviatura_zonal", servicioUsuario.getAbreviaturaZonal(
            tbRecursoApelacion.getIdProvincia(), tbRecursoApelacion.getIdDistrito()));
        par1.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        parametros.put("Rep_MAC_Resolucion_Por_Extemporaneo.jasper", par1);
      }

      visualizarReporteWeb("pdf", parametros, "Rep_MAC_Apelacion_Presentacion", req, res,
          "RECURSO DE APELACION NUMERO " + numRecurso);// num_insc
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
    return "#";
  }

  public void generarReporteWebConjunto(List<JasperPrint> lista_jasper, HttpServletRequest req,
      HttpServletResponse res, String fileName) {
    try {
      JRExporter exporter = null;
      HttpServletResponse response = res;
      HttpServletRequest request = req;
      if (req.getQueryString().indexOf("&visorpdf") == -1) {
        response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + ".pdf\";");
      } else {
        response.setHeader("x-frame-options", "SAMEORIGIN");
      }
      response.setContentType("application/pdf");
      exporter = new JRPdfExporter();
      exporter.setParameter(JRExporterParameter.JASPER_PRINT_LIST, lista_jasper);
      // exporter.setParameter(JRExporterParameter.OUTPUT_FILE, new java.io.File("reporteCM.pdf"));
      exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, response.getOutputStream());
      if (exporter != null) {
        exporter.exportReport();
      }
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
  }

  @RequestMapping(value = "registrarNegociador.htm")
  public @ResponseBody String registrarNegociador(ModelMap modelo, HttpServletRequest req) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String dni = Util_Request.getString(req, "dni");
      String nombres = Util_Request.getString(req, "nombres");
      Boolean habilitado = Util_Request.getBoolean(req, "habilitado");
      TbNegociador negociador = delegateReclamos.buscarNegociador(dni);
      if (negociador == null) {
        negociador = new TbNegociador();
      }

      negociador.setDniNegociador(dni);
      negociador.setFechaAlta(Calendar.getInstance().getTime());
      negociador.setFlagHabilitado(habilitado);
      negociador.setNombres(nombres);
      delegateReclamos.guardarTbNegociador(negociador);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("EL NEGOCIADOR SE REGISTRO SATISFACTORIAMENTE");

    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("registrarNegociador.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      respuesta.setMensaje("EXCEPCI&Oacute;N " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn(e.toString(), e);
    }

    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "actualizarNegociador.htm")
  public @ResponseBody String actualizarNegociador(ModelMap modelo, HttpServletRequest req) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String dni = Util_Request.getString(req, "dni");
      String nombres = Util_Request.getString(req, "nombres");
      Boolean habilitado = Util_Request.getBoolean(req, "habilitado");

      TbNegociador negociador = delegateReclamos.buscarNegociador(dni);
      negociador.setDniNegociador(dni);
      negociador.setFechaAlta(Calendar.getInstance().getTime());
      negociador.setFlagHabilitado(habilitado);
      negociador.setNombres(nombres);
      delegateReclamos.actualizarTbNegociador(negociador);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("EL NEGOCIADOR SE ACTUALIZO SATISFACTORIAMENTE");

    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("actualizarNegociador.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      respuesta.setMensaje("EXCEPCI&Oacute;N " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn(e.toString(), e);
    }

    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarDatosReclamoParaNegociacion.htm")
  public @ResponseBody String buscarDatosReclamoParaNegociacion(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numReclamo = Util_Request.getLong(request, "numReclamo");
      Integer idTipoOperacionNegociacion =
          Util_Request.getInt(request, "idTipoOperacionNegociacion"); // 1: registro, 2: edicion
      ReclamoParaNegociacion reclamoParaNegociacion = delegateReclamos
          .buscarDatosReclamoParaNegociacion(numReclamo, idTipoOperacionNegociacion);
      JsonConfig x = new JsonConfig();
      JSON_Util.registrarValorPorDefecto(x, Long.class, null);
      respuesta.setData(JSONSerializer.toJSON(reclamoParaNegociacion, x).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("RECLAMO ENCONTRADO");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDatosReclamoParaNegociacion.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);

    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarDatosReconsideracionParaNegociacion.htm")
  public @ResponseBody String buscarDatosReconsideracionParaNegociacion(
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numReconsideracion = Util_Request.getLong(request, "numReconsideracion");
      Integer idTipoOperacionNegociacion =
          Util_Request.getInt(request, "idTipoOperacionNegociacion"); // 1: registro, 2: edicion
      ReclamoParaNegociacion reclamoParaNegociacion =
          delegateReclamos.buscarDatosReconsideracionParaNegociacion(numReconsideracion,
              idTipoOperacionNegociacion);
      JsonConfig x = new JsonConfig();
      JSON_Util.registrarValorPorDefecto(x, Long.class, null);
      respuesta.setData(JSONSerializer.toJSON(reclamoParaNegociacion, x).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("RECURSO DE RECONSIDERACI\u00d3N ENCONTRADO");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDatosReconsideracionParaNegociacion.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);

    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  // METODO USADO TAMBIEN POR LA OFICINA VIRTUAL

  @RequestMapping(value = "buscarDataSuministroReclamo.htm")
  public @ResponseBody String buscarDataSuministroReclamo(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      int idTipoPlataformaT = Util_Request.getInt(request, "idTipoPlataformaT"); // para reutilizar
                                                                                 // metodo que usara
                                                                                 // tanto sisheco
                                                                                 // como pagina web
                                                                                 // (oficina
                                                                                 // virtual)
      long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      Integer idTipoSolicitante = Util_Request.getInt(request, "idTipoSolicitante");
      // LOS CAMPOS idTipoDocumento Y numDocumento SON PARA VALIDAR SI TIENE CUENTA EN LA OFICINA
      // VIRTUAL
      String idTipoDocumento = Util_Request.getString(request, "idTipoDocumento");
      String numDocumento = Util_Request.getString(request, "numDocumento");

      DataSuministroReclamo dataSuministroReclamo = delegateReclamos.buscarDataSuministroReclamo(
          numInscripcion, idTipoSolicitante, idTipoPlataformaT, idTipoDocumento, numDocumento);
      JsonConfig x = new JsonConfig();
      // no se hace el jsonconfig para el Boolean flagTieneDeuda; porque siempre se va a setear
      // false o true, nunca null. Si fuera null usar el config
      // USAR EL MÉTODO get no is para los booleanos. porque no se generara atributo en el json
      JSON_Util.registrarValorPorDefecto(x, Long.class, null); // Para tiempoMesesConexionAgua
                                                               // tiempoMesesConexionDesague que
                                                               // pueden recibir nullos, si no se
                                                               // poner valor por defecto en js
                                                               // llegan con cero.
      JSON js = JSONSerializer.toJSON(dataSuministroReclamo, x);
      respuesta.setData(js.toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SUMINISTRO ENCONTRADO");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDataSuministroReclamo.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "verificarDiaNegociacionInspeccion.htm")
  public @ResponseBody String verificarDiaNegociacionInspeccion(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    Boolean requiereInspeccion = Util_Request.getBoolean(request, "requiereInspeccion");
    Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
    Boolean diasNegociacionInspeccion[];
    try {
      diasNegociacionInspeccion =
          delegateReclamos.existeDiasNegociacionInspeccion(requiereInspeccion, numInscripcion);
      JSONObject obj = new JSONObject();
      obj.put("existeDiaNegociacion", diasNegociacionInspeccion[0]);// negociacion
      obj.put("existeDiaInspeccion", diasNegociacionInspeccion[1]);// inspeccion
      respuesta.setData(JSONSerializer.toJSON(obj).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("VERIFICADO DÍA DE NEGOCIACIÓN E INSPECCIÓN");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("verificarDiaNegociacionInspeccion.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarListaTipoReclamoComercial.htm")
  public @ResponseBody String buscarListaTipoReclamoComercial(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    List<TbTipoReclamoProblema> lista = null;
    int idTipo = Util_Request.getInt(request, "tipoReclamoSelect");
    try {
      switch (idTipo) {
        case 1:
          lista = delegateReclamos.getListaTipoReclamoComercialRelativoFacturacion();
          break;
        case 2:
          lista = delegateReclamos.getListaTipoReclamoComercialParticularNoRelativoFacturacion();
          break;
        // case 3:
        // lista = delegateReclamos.getListaTipoReclamoOperacional();
        // break;
        case 4: // relativos a VMA
          lista = delegateReclamos.getListaTipoReclamoRelativoVMA();
          break;
      }
      if (lista != null) {
        List<TO_TipoReclamoProblema> listaReclamoProblemas =
            Utiles_Convert_Entidad_TO.convierteTipoReclamoProblemaATO(lista);
        String toString = JSONSerializer.toJSON(listaReclamoProblemas).toString();
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("");
        respuesta.setData(toString);
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("NO HAY TIPO DE RECLAMOS");
      }

    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn("buscarListaTipoReclamoProblemaGeneral.htm", ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarPozo.htm")
  public @ResponseBody String buscarPozo(HttpServletRequest request) {
    TO_Respuesta rpta = new TO_Respuesta();

    Long idPozo = Util_Request.getLong(request, "idPozo");
    try {
      TbPozo pozo = delegateMAC.buscarTbPozo(idPozo);
      if (pozo != null) {
        rpta.setId(TO_Respuesta.EXITO);
        rpta.setMensaje("POZO ENCONTRADO");
        JSONObject o = new JSONObject();
        o.put("descripcion", pozo.getDescripcion());
        o.put("id", pozo.getIdCorrPozo());
        o.put("id_distrito", pozo.getIdDistrito());
        o.put("id_provincia", pozo.getIdProvincia());
        o.put("habilitado", pozo.isHabilitado());
        rpta.setData(JSONSerializer.toJSON(o.toString()).toString());
      } else {
        rpta.setId(TO_Respuesta.FRACASO);
        rpta.setMensaje("POZO NO ENCONTRADO");
      }

    } catch (Exception ex) {
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje(ex.toString());
      verlog.warn("buscarPozo.htm", ex);
    } finally {
      return JSONSerializer.toJSON(rpta).toString();
    }
  }

  @RequestMapping(value = "guardarPozo.htm")
  public @ResponseBody String guardarPozo(HttpServletRequest request) {
    TO_Respuesta rpta = new TO_Respuesta();

    Long idPozo = Util_Request.getLong(request, "idPozo");
    Integer idProvincia = Util_Request.getInt(request, "id_provincia");
    Integer idDistrito = Util_Request.getInt(request, "id_distrito");
    String descripcion = Util_Request.getStringUpper(request, "descripcion");
    Boolean habilitado = Util_Request.getBoolean(request, "habilitado");

    TbPozo pozo = null;
    try {

      if (idPozo == -1) {
        pozo = new TbPozo();
        pozo.setHabilitado(true);
      } else {
        pozo = delegateMAC.buscarTbPozo(idPozo);
        pozo.setHabilitado(habilitado);
      }
      pozo.setDescripcion(descripcion);
      pozo.setIdDistrito(idDistrito);
      pozo.setIdProvincia(idProvincia);
      delegateMAC.guardarTbPozo(pozo);

      rpta.setId(TO_Respuesta.EXITO);
      if (idPozo == -1) {
        rpta.setMensaje("SE REGISTRO SATISFACTORIAMENTE EL POZO");
      } else {
        rpta.setMensaje("SE ACTUALIZO SATISFACTORIAMENTE EL POZO");

      }
    } catch (Exception ex) {
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje(ex.toString());
      verlog.warn("buscarPozo.htm", ex);
    } finally {
      return JSONSerializer.toJSON(rpta).toString();
    }
  }

  @RequestMapping(value = "buscarContratoParametrizarConvenio.htm")
  public @ResponseBody String buscarContratoParametrizarConvenio(HttpServletRequest request) {
    TO_Respuesta rpta = new TO_Respuesta();
    long numContrato = Util_Request.getLong(request, "numContrato");
    try {
      ContratoParametroConvenio convenio =
          delegateMAC.buscarContratoParametrizarConvenio(numContrato);
      rpta.setId(TO_Respuesta.EXITO);
      rpta.setMensaje("CONTRATO ENCONTRADO");
      rpta.setData(JSONSerializer.toJSON(convenio).toString());
    } catch (RuntimeException ex) {
      rpta.setId(TO_Respuesta.FRACASO);
      rpta.setMensaje(ex.toString());
      verlog.warn("buscarContratoParametrizarConvenio.htm", ex);
    } catch (Exception ex) {
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje(ex.toString());
      verlog.warn("buscarContratoParametrizarConvenio.htm", ex);
    } finally {
      return JSONSerializer.toJSON(rpta).toString();
    }
  }

  @RequestMapping(value = "buscarSuministroParametrizarConvenioPorDeuda.htm")
  public @ResponseBody String buscarSuministroParametrizarConvenioPorDeuda(ModelMap modelo,
      HttpServletRequest req, HttpServletResponse res) {
    TO_Respuesta rpta = new TO_Respuesta();
    try {
      Long numInscripcion = Util_Request.getLong(req, "numInscripcion");
      SuministroParametroConvenioPorDeuda spcpd =
          delegateMAC.buscarSuministroParametrizarConvenioPorDeuda(numInscripcion);
      rpta.setId(TO_Respuesta.EXITO);
      rpta.setMensaje("SUMINISTRO ENCONTRADO");
      rpta.setData(JSONSerializer.toJSON(spcpd).toString());
    } catch (RuntimeException ex) {
      rpta.setId(TO_Respuesta.FRACASO);
      rpta.setMensaje(ex.toString());
      verlog.warn("buscarSuministroParametrizarConvenioPorDeuda.htm", ex);
    } catch (Exception ex) {
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje(ex.toString());
      verlog.warn("buscarSuministroParametrizarConvenioPorDeuda.htm", ex);
    } finally {
      return JSONSerializer.toJSON(rpta).toString();
    }
  }

  @RequestMapping(value = "buscarSuministroAutorizarVentaAguaCredito.htm")
  public @ResponseBody String buscarSuministroAutorizarVentaAguaCredito(ModelMap modelo,
      HttpServletRequest req, HttpServletResponse res) {
    TO_Respuesta rpta = new TO_Respuesta();
    try {
      Long numInscripcion = Util_Request.getLong(req, "numInscripcion");
      TO_SuministroHeader toSuministro =
          delegateMAC.buscarSuministroAutorizarVentaAguaCredito(numInscripcion);
      rpta.setId(TO_Respuesta.EXITO);
      rpta.setMensaje("SUMINISTRO ENCONTRADO");
      rpta.setData(JSONSerializer.toJSON(toSuministro).toString());
    } catch (RuntimeException ex) {
      rpta.setId(TO_Respuesta.FRACASO);
      rpta.setMensaje(ex.toString());
      verlog.warn("buscarSuministroAutorizarVentaAguaCredito.htm", ex);
    } catch (Exception ex) {
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje(ex.toString());
      verlog.warn("buscarSuministroAutorizarVentaAguaCredito.htm", ex);
    } finally {
      return JSONSerializer.toJSON(rpta).toString();
    }
  }

  @RequestMapping(value = "parametrizarContratoConvenio.htm")
  public @ResponseBody String parametrizarContratoConvenio(HttpServletRequest request) {
    TO_Respuesta rpta = new TO_Respuesta();
    long numContrato = Util_Request.getLong(request, "numContrato");
    boolean autorizaInicial = Util_Request.getBoolean(request, "autorizaInicial");
    boolean autorizaCuotas = Util_Request.getBoolean(request, "autorizaCuotas");
    try {
      delegateMAC.parametrizarContratoConvenio(numContrato, autorizaInicial, autorizaCuotas);
      rpta.setId(TO_Respuesta.EXITO);
      rpta.setMensaje("SE HA AUTORIZADOS LOS CAMBIOS PARA LA GENERACION DEL CONVENIO");
    } catch (RuntimeException ex) {
      rpta.setId(TO_Respuesta.FRACASO);
      rpta.setMensaje(ex.toString());
      verlog.warn("parametrizarContratoConvenio.htm", ex);
    } catch (Exception ex) {
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje(ex.toString());
      verlog.warn("parametrizarContratoConvenio.htm", ex);
    } finally {
      return JSONSerializer.toJSON(rpta).toString();
    }
  }

  @RequestMapping(value = "parametrizarConvenioPorDeuda.htm")
  public @ResponseBody String parametrizarConvenioPorDeuda(HttpServletRequest request) {
    TO_Respuesta rpta = new TO_Respuesta();
    Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
    Boolean flagAutorizaCuotaInicial = Util_Request.getBoolean(request, "flagAutorizaCuotaInicial");
    Boolean flagAutorizaNumeroCuotas = Util_Request.getBoolean(request, "flagAutorizaNumeroCuotas");
    Boolean flagPermiteUnRecibo = Util_Request.getBoolean(request, "flagPermiteUnRecibo");
    try {
      SuministroParametroConvenioPorDeuda spcpd = new SuministroParametroConvenioPorDeuda();
      spcpd.setNumInscripcion(numInscripcion);
      spcpd.setFlagAutorizaCuotaInicial(flagAutorizaCuotaInicial);
      spcpd.setFlagAutorizaNumeroCuotas(flagAutorizaNumeroCuotas);
      spcpd.setFlagPermiteUnRecibo(flagPermiteUnRecibo);
      delegateMAC.parametrizarConvenioPorDeuda(spcpd);
      rpta.setId(TO_Respuesta.EXITO);
      rpta.setMensaje(
          "SE AUTORIZ&Oacute; LOS CAMBIOS PARA LA GENERACION DEL CONVENIO POR DEUDA DEL SUMINISTRO "
              + numInscripcion);
    } catch (RuntimeException ex) {
      rpta.setId(TO_Respuesta.FRACASO);
      rpta.setMensaje(ex.toString());
      verlog.warn("parametrizarConvenioPorDeuda.htm", ex);
    } catch (Exception ex) {
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje(ex.toString());
      verlog.warn("parametrizarConvenioPorDeuda.htm", ex);
    } finally {
      return JSONSerializer.toJSON(rpta).toString();
    }
  }

  @RequestMapping(value = "autorizarVentaAguaAlCredito.htm")
  public @ResponseBody String autorizarVentaAguaAlCredito(HttpServletRequest request) {
    TO_Respuesta rpta = new TO_Respuesta();
    try {
      JSONObject datos = JSONObject.fromObject(Util_Request.getString(request, "datos"));
      ObjetoAutorizaVentaAguaCredito oavac = (ObjetoAutorizaVentaAguaCredito) JSONObject
          .toBean(datos, ObjetoAutorizaVentaAguaCredito.class);
      delegateMAC.autorizarVentaAguaAlCredito(oavac);

      rpta.setId(TO_Respuesta.EXITO);

      rpta.setMensaje("SE " + (oavac.isAutorizado() ? "AUTORIZ&Oacute;" : "DESAUTORIZ&Oacute;")
          + " LA VENTA DE AGUA AL CREDITO AL SUMINISTRO " + oavac.getNumInscripcion());
    } catch (RuntimeException ex) {
      rpta.setId(TO_Respuesta.FRACASO);
      rpta.setMensaje(ex.toString());
      verlog.warn("autorizarVentaAguaAlCredito.htm", ex);
    } catch (Exception ex) {
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje(ex.toString());
      verlog.warn("autorizarVentaAguaAlCredito.htm", ex);
    } finally {
      return JSONSerializer.toJSON(rpta).toString();
    }
  }

  @RequestMapping(value = "buscarSolicitudPorConfirmar.htm")
  public @ResponseBody String buscarSolicitudPorConfirmar(HttpServletRequest request) {
    TO_Respuesta rpta = new TO_Respuesta();

    long numSolicitud = Util_Request.getLong(request, "numSolicitud");
    try {
      SolicitudAtencion solicitudServicio = delegateMAC.buscarSolicitudPorConfirmar(numSolicitud);
      rpta.setId(TO_Respuesta.EXITO);
      rpta.setMensaje("SOLICITUD ENCONTRADA");
      rpta.setData(JSONSerializer.toJSON(solicitudServicio).toString());
    } catch (RuntimeException ex) {
      rpta.setId(TO_Respuesta.FRACASO);
      rpta.setMensaje(ex.toString());
      verlog.warn("buscarSolicitudPorConfirmar.htm", ex);
    } catch (Exception ex) {
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje(ex.toString());
      verlog.warn("buscarSolicitudPorConfirmar.htm", ex);
    } finally {
      return JSONSerializer.toJSON(rpta).toString();
    }
  }

  @RequestMapping(value = "confirmarSolicitudServicio.htm")
  public @ResponseBody String confirmarSolicitudServicio(HttpServletRequest request) {
    TO_Respuesta rpta = new TO_Respuesta();
    long numSolicitud = Util_Request.getLong(request, "numSolicitud");
    try {
      SolicitudServicioConfirmacionRespuesta solicitudServicioConfirmacionRespuesta =
          new SolicitudServicioConfirmacionRespuesta(numSolicitud);
      delegateMAC.confirmarSolicitudServicio(solicitudServicioConfirmacionRespuesta);
      rpta.setId(TO_Respuesta.EXITO);
      rpta.setData(JSONSerializer.toJSON(solicitudServicioConfirmacionRespuesta).toString());
      rpta.setMensaje("SE HA CONFIRMADO LA SOLICITUD "
          + solicitudServicioConfirmacionRespuesta.getNumSolicitud());
    } catch (RuntimeException ex) {
      rpta.setId(TO_Respuesta.FRACASO);
      rpta.setMensaje(ex.toString());
      verlog.warn("confirmarSolicitudServicio.htm", ex);
    } catch (Exception ex) {
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje(ex.toString());
      verlog.warn("confirmarSolicitudServicio.htm", ex);
    } finally {
      return JSONSerializer.toJSON(rpta).toString();
    }
  }

  /*
   * documentoBusqueda: 1: SOLICITUD 2: PROBLEMA 3: RECLAMO 4: NEGOCIACION 5: RECONSIDERACION 6:
   * APELACION 7: APLICACION tipoBusqueda: 1: POR NOMBRE DEL SOLICITANTE / CLIENTE 2: POR TIPO DE
   * DOCUMENTO DEL SOLICITANTE / CLIENTE 3: POR FECHAS
   */
  @RequestMapping(value = "buscarDocumento.htm")
  public @ResponseBody String buscarDocumento(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      int documentoBusqueda = Util_Request.getInt(request, "documentoBusqueda");
      int tipoBusqueda = Util_Request.getInt(request, "tipoBusqueda");

      String idTipoDocumento = Util_Request.getString(request, "idTipoDocumento");
      String numDocumento = Util_Request.getString(request, "numDocumento");
      String nombres = Util_Request.getString(request, "nombres");
      Boolean anulados = Util_Request.getBoolean(request, "anulados");
      String sfechaMay = Util_Request.getString(request, "fechaMay");
      String sfechaMen = Util_Request.getString(request, "fechaMen");
      Date fechaMay = null;
      Date fechaMen = null;
      int limite = 100;

      if (tipoBusqueda == 3) {
        fechaMay = Fecha.getDate(sfechaMay);
        fechaMen = Fecha.getDate(sfechaMen);
      }
      List<mac_TableBeanBinding_Documento> listaDocumento = null;
      switch (documentoBusqueda) {
        case 1:
          listaDocumento = delegateMAC.buscarDocumentosSolicitud(tipoBusqueda, nombres,
              idTipoDocumento, numDocumento, fechaMen, fechaMay, limite, anulados);
          break;
        case 2:
          listaDocumento = delegateMAC.buscarDocumentosProblema(tipoBusqueda, nombres,
              idTipoDocumento, numDocumento, fechaMen, fechaMay, limite, anulados);
          break;
        case 3:
          listaDocumento = delegateMAC.buscarDocumentosReclamo(tipoBusqueda, nombres,
              idTipoDocumento, numDocumento, fechaMen, fechaMay, limite, anulados);
          break;
        case 4:
          listaDocumento = delegateMAC.buscarDocumentosNegociacion(tipoBusqueda, nombres,
              idTipoDocumento, numDocumento, fechaMen, fechaMay, limite, anulados);
          break;
        case 5:
          listaDocumento = delegateMAC.buscarDocumentosReconsideracion(tipoBusqueda, nombres,
              idTipoDocumento, numDocumento, fechaMen, fechaMay, limite, anulados);
          break;
        case 6:
          listaDocumento = delegateMAC.buscarDocumentosApelacion(tipoBusqueda, nombres,
              idTipoDocumento, numDocumento, fechaMen, fechaMay, limite, anulados);
          break;
        case 7:
          listaDocumento = delegateMAC.buscarDocumentosAplicacion(tipoBusqueda, nombres,
              idTipoDocumento, numDocumento, fechaMen, fechaMay, limite, anulados);
          break;
      }
      respuesta.setData(JSONSerializer.toJSON(listaDocumento).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje(sfechaMay);

    } catch (RuntimeException ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn("buscarDocumento.htm", ex);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn("buscarDocumento.htm", ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }

  }

  @RequestMapping(value = "buscarContratoPendiente.htm")
  public @ResponseBody String buscarContratoPendiente(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      int tipoBusqueda = Util_Request.getInt(request, "tipoBusqueda");
      String idTipoDocumentoT = Util_Request.getString(request, "idTipoDocumentoT");
      String numDocumento = Util_Request.getString(request, "numDocumento");
      String nombreSolicitante = Util_Request.getString(request, "nombreSolicitante");
      int limite = 100;

      List<TO_Consulta_Contrato> listaContrato = null;

      listaContrato = delegateMAC.buscarContratoPendienteDniSolicitante(tipoBusqueda,
          idTipoDocumentoT, numDocumento, nombreSolicitante, limite);

      respuesta.setData(JSONSerializer.toJSON(listaContrato).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("mensaje");

    } catch (RuntimeException ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn("buscarDocumento.htm", ex);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn("buscarDocumento.htm", ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }

  }

  @RequestMapping(value = "buscarOficioRespuesta.htm")
  public @ResponseBody String buscarOficioRespuesta(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      int tipoBusqueda = Util_Request.getInt(request, "tipoBusqueda");
      String idTipoDoc = Util_Request.getString(request, "idTipoDoc");
      String numDoc = Util_Request.getString(request, "numDoc");
      String nombres = Util_Request.getString(request, "nombres");
      int limite = 100;
      List<TO_Consulta_By_DNI_Nombre_Solicitud> listaDocumento = null;
      listaDocumento =
          delegateMAC.buscarOficioRespuesta(tipoBusqueda, idTipoDoc, numDoc, nombres, limite);

      respuesta.setData(JSONSerializer.toJSON(listaDocumento).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("mensaje");

    } catch (RuntimeException ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn("buscarDocumento.htm", ex);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn("buscarDocumento.htm", ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }

  }

  @RequestMapping(value = "registrarReclamo.htm")
  public @ResponseBody String registrarReclamo(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      System.out.println("pk registrarReclamo.htm");
      int idTipoPlataformaT = Util_Request.getInt(request, "idTipoPlataformaT");
      String idCorrTipoReclamoProblema =
          Util_Request.getString(request, "idCorrTipoReclamoProblema");
      Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      String idDocumentoIdentidadTitular =
          Util_Request.getString(request, "idDocumentoIdentidadTitular");
      String idTipoSolicitanteReclamo = Util_Request.getString(request, "idTipoSolicitanteReclamo");
      String fundamentoReclamo = Util_Request.getString(request, "fundamentoReclamo");
      String idTipoFrecuenciaServicio = Util_Request.getString(request, "idTipoFrecuenciaServicio");
      String idTipoContinuidadServicio =
          Util_Request.getString(request, "idTipoContinuidadServicio");
      Integer idModalidadProblemaReclamo =
          Util_Request.getInt(request, "idModalidadProblemaReclamo");
      Date fechaHoraInicioAtencion = Util_Request.getDateFormato(request, "fechaHoraInicioAtencion",
          Fecha.DATE_FORMAT_NOW_MSEC);
      Boolean flagAceptaNotificadoEmail =
          Util_Request.getBoolean(request, "flagAceptaNotificadoEmail");
      Boolean flagSolicitaContrastacion =
          Util_Request.getBoolean(request, "flagSolicitaContrastacion");
      Boolean flagEntregaCartilla = Util_Request.getBoolean(request, "flagEntregaCartilla");
      Boolean flagSolicitaInspeccion = Util_Request.getBoolean(request, "flagSolicitaInspeccion");
      Boolean flagImprimirFormatosAdicionales =
          Util_Request.getBoolean(request, "flagImprimirFormatosAdicionales");
      Boolean flagPredioFactibleDeuda = Util_Request.getBoolean(request, "flagPredioFactibleDeuda");
      JSONObject jsonSolicitante = JSONObject.fromObject(request.getParameter("objSolicitante"));
      JSONArray recibosSeleccionados = JSONArray.fromObject(request.getParameter("recibosSele"));
      JSONArray listaPruebas = JSONArray.fromObject(request.getParameter("pruebas"));
      System.out.println("==== recibosSeleccionados: " + recibosSeleccionados);
      System.out.println("==== fechaHoraInicioAtencion: " + fechaHoraInicioAtencion);

      List<TO_ReciboFacturacion> listaRecibosFacturacion = new ArrayList<TO_ReciboFacturacion>(1);
      Date fecha = Calendar.getInstance().getTime();
      boolean permitirAnulados = true;
      PojoReclamo pojoReclamo = new PojoReclamo();
      pojoReclamo.setIdProvinciaReclamo(servicioUsuario.getIdProvinciaUsuario());
      pojoReclamo.setIdDistritoReclamo(servicioUsuario.getIdDistritoUsuario());
      pojoReclamo.setFechaReclamo(fecha);
      pojoReclamo.setIdCorrTipoReclamoProblema(idCorrTipoReclamoProblema);
      pojoReclamo.setNumInscripcion(numInscripcion);
      pojoReclamo.setFlagEntregaCartilla(flagEntregaCartilla);
      pojoReclamo.setFlagSolicitaContrastacion(flagSolicitaContrastacion);
      pojoReclamo.setFundamentoReclamo(fundamentoReclamo);
      pojoReclamo.setIdTipoSolicitanteReclamo(idTipoSolicitanteReclamo);
      pojoReclamo.setIdDocumentoIdentidadTitular(idDocumentoIdentidadTitular);// Por data viene
                                                                              // id_tipo_documento_t
                                                                              // = 9,
                                                                              // "CORRE.PRO-DIS" e
                                                                              // idCliente =
                                                                              // num_inscripcion
      pojoReclamo.setIdUsuarioRegistroReclamo(serviUsuario.getDniUsuarioPlataforma());
      pojoReclamo.setNombreUsuarioRegistroReclamo(serviUsuario.getUsuarioLogueadoPlataforma());
      pojoReclamo.setIdEstadoReclamoT(Parametro.IdEstadoReclamo_EN_ATENCION.getVal());// RECEPCIONADO
                                                                                      // SERÁ LUEGO
                                                                                      // DEFIIDO
      pojoReclamo.setFechaInspeccion(Calendar.getInstance().getTime());
      pojoReclamo.setFechaNegociacion(Calendar.getInstance().getTime());
      pojoReclamo.setNumSeguimientoUlt(Parametro.IdEstadoReclamo_RECEPCIONADO.getInt());
      pojoReclamo.setFechaSeguimientoUlt(fecha);
      pojoReclamo.setFlagImprimirFormatosAdicionales(flagImprimirFormatosAdicionales);
      pojoReclamo.setFlagPredioFactibleDeuda(flagPredioFactibleDeuda);
      pojoReclamo.setRequiereInspeccion(flagSolicitaInspeccion);
      pojoReclamo.setFlagAceptaNotificadoEmail(flagAceptaNotificadoEmail);
      TbSuministro tbSuministro =
          this.delegateCatastro.buscarSuministro(numInscripcion, permitirAnulados);
      DatoSolicitanteReclamo solicitante =
          (DatoSolicitanteReclamo) JSONObject.toBean(jsonSolicitante, DatoSolicitanteReclamo.class);
      pojoReclamo
          .setIdProvinciaSuministro(tbSuministro == null ? solicitante.getId_provincia_procesal()
              : tbSuministro.getIdProvincia());
      pojoReclamo
          .setIdDistritoSuministro(tbSuministro == null ? solicitante.getId_distrito_procesal()
              : tbSuministro.getIdDistrito());

      Long idCorrProblemaOriginal = Util_Request.getLong(request, "idCorrProblemaOriginal");
      pojoReclamo.setIdCorrProblema(idCorrProblemaOriginal);
      String breveDescripcionReclamo = "";
      if (idCorrProblemaOriginal != null) {
        breveDescripcionReclamo = "NO HAY RECIBOS INCLUIDOS EN EL RECLAMO";
      }

      for (int i = 0; i < recibosSeleccionados.size(); i++) {
        JSONObject miReciboJSON = recibosSeleccionados.getJSONObject(i);
        if (i < recibosSeleccionados.size() - 1) {
          if (Parametro.IdTipoDocumentoPago_RF
              .compare(miReciboJSON.getString("reciboPreferencia"))) {
            breveDescripcionReclamo = breveDescripcionReclamo + "Recibo: "
                + miReciboJSON.getString("reciboFact") + " del Periodo "
                + miReciboJSON.getString("periodoFact").replace("-", "/") + " con Monto: "
                + miReciboJSON.getString("montoTotal") + " y Volumen Facturado: "
                + miReciboJSON.getString("volumenFacturado") + " m3; ";
          } else {
            breveDescripcionReclamo = breveDescripcionReclamo + "Nota: "
                + miReciboJSON.getString("reciboNota") + " del Periodo "
                + miReciboJSON.getString("periodoFact").replace("-", "/") + " con Monto: "
                + miReciboJSON.getString("montoTotal") + " y Volumen Facturado: "
                + miReciboJSON.getString("volumenFacturado") + " m3; ";
          }
        } else {
          if (Parametro.IdTipoDocumentoPago_RF
              .compare(miReciboJSON.getString("reciboPreferencia"))) {
            breveDescripcionReclamo =
                breveDescripcionReclamo + "Recibo: " + miReciboJSON.getString("reciboFact")
                    + " del Periodo " + miReciboJSON.getString("periodoFact").replace("-", "/")
                    + " con Monto: " + miReciboJSON.getString("montoTotal")
                    + " y Volumen Facturado: " + miReciboJSON.getString("volumenFacturado") + " m3";
          } else {
            breveDescripcionReclamo =
                breveDescripcionReclamo + "Recibo: " + miReciboJSON.getString("reciboNota")
                    + " del Periodo " + miReciboJSON.getString("periodoFact").replace("-", "/")
                    + " con Monto: " + miReciboJSON.getString("montoTotal")
                    + " y Volumen Facturado: " + miReciboJSON.getString("volumenFacturado") + " m3";
          }
        }

        System.out.println("breveDescripcionReclamo: " + breveDescripcionReclamo);
        TO_ReciboFacturacion torf = new TO_ReciboFacturacion();
        if (Parametro.IdTipoDocumentoPago_RF.compare(miReciboJSON.getString("reciboPreferencia"))) {
          torf.setIdCorrRecFac(Long.parseLong(miReciboJSON.getString("id")));
        } else {
          torf.setIdCorrNota(Long.parseLong(miReciboJSON.getString("id")));
        }

        torf.setMontoTotal(new BigDecimal(miReciboJSON.getString("montoTotal")));
        torf.setAnioFacturacion(
            Integer.parseInt(miReciboJSON.getString("periodoFact").split("-")[0]));
        torf.setMesFacturacion(
            Integer.parseInt(miReciboJSON.getString("periodoFact").split("-")[1]));
        torf.setIdEstadoReciboT(miReciboJSON.getString("idEstadoReciboT"));
        listaRecibosFacturacion.add(torf);
      }
      pojoReclamo.setBreveDescripcionReclamo(breveDescripcionReclamo);
      pojoReclamo.setIdTipoFrecuenciaServicio(idTipoFrecuenciaServicio);
      pojoReclamo.setIdTipoContinuidadServicio(idTipoContinuidadServicio);
      pojoReclamo.setIdTipoPlataformaT(idTipoPlataformaT);
      pojoReclamo.setIdModalidadProblemaReclamoT(idModalidadProblemaReclamo);
      pojoReclamo.setFechaHoraInicioAtencion(fechaHoraInicioAtencion);
      List<String> relacionPruebasPresentadas = new ArrayList<String>(1);
      System.out.println("listaPruebas: " + listaPruebas.toString());
      System.out.println("=== listaPruebas.size(): " + listaPruebas.size());
      for (int i = 0; i < listaPruebas.size(); i++) {
        JSONObject miPruebaJSON = listaPruebas.optJSONObject(i); // cambiamos getJSONObject por
                                                                 // optJSONObject porque el primero
                                                                 // me genera un objeto nullo que
                                                                 // llego en JSonArray en variable
                                                                 // listaPruebas
        if (miPruebaJSON != null) {
          System.out.println("miPruebaJSON: " + miPruebaJSON);
          relacionPruebasPresentadas.add(miPruebaJSON.getString("descripcion"));
        }
      }

      ObjetoRegistrarReclamo orr = new ObjetoRegistrarReclamo();
      orr.setDatoSolicitanteReclamo(solicitante);
      orr.setRelacionPruebasEntregadas(relacionPruebasPresentadas);
      orr.setListaRecibosFacturacion(listaRecibosFacturacion);
      orr.setPojoReclamo(pojoReclamo);
      TbReclamoInspeccionExterna tbReclamoInspeccionExterna = null;
      TbReclamoInspeccionPersona tbReclamoInspeccionPersona = null;
      TbReclamoInspeccionInterna tbReclamoInspeccionInterna = null;
      // if (tbTipoReclamoProblema.isFlagRequiereInspeccion()) {
      if (flagSolicitaInspeccion) { // Se supone que para problemas que pasan a reclamo no deberian
                                    // nunca solicitar inspepccion
        tbReclamoInspeccionExterna = new TbReclamoInspeccionExterna();
        // tbReclamoInspeccionExterna.setTbReclamo(tbReclamo);antes save TbReclamo luego save
        // tbReclamoInspeccionExterna --> transaction
        tbReclamoInspeccionExterna.setNumInscripcion(pojoReclamo.getNumInscripcion());
        // tbReclamoInspeccionExterna.setFecha(Calendar.getInstance().getTime());
        // delegateReclamos.registrarTbReclamoInspeccionExterna(tbReclamoInspeccionExterna);//en
        // reclamoDao
        TbPredio tbPredio = (tbSuministro == null) ? null
            : delegateCatastro.buscarPredio(tbSuministro.getTbPredio().getNumPredio());
        tbReclamoInspeccionPersona = new TbReclamoInspeccionPersona();
        tbReclamoInspeccionInterna = new TbReclamoInspeccionInterna();
        tbReclamoInspeccionInterna.setNumInscripcion(pojoReclamo.getNumInscripcion());
        tbReclamoInspeccionInterna.setApPaterno(solicitante.getApellidoPaterno());
        tbReclamoInspeccionInterna.setApMaterno(solicitante.getApellidoMaterno());
        tbReclamoInspeccionInterna.setNombres(solicitante.getNombreCliente());
        tbReclamoInspeccionInterna.setRazonSocial(solicitante.getRazon_social());
        tbReclamoInspeccionInterna.setIdCliente(solicitante.getIdCliente());
        if (numInscripcion == null) { // Para reclamos sin num de suministro
          tbReclamoInspeccionInterna.setIdProvincia(solicitante.getId_provincia_procesal());
          tbReclamoInspeccionInterna.setIdDistrito(solicitante.getId_distrito_procesal());
          tbReclamoInspeccionInterna.setVia(solicitante.getDescripcion_via_procesal());
          tbReclamoInspeccionInterna.setZona(solicitante.getDescripcion_zona_procesal());
          tbReclamoInspeccionInterna.setNumero(solicitante.getNumero_procesal());
          tbReclamoInspeccionInterna.setManzana(solicitante.getManzana_procesal());
          tbReclamoInspeccionInterna.setLote(solicitante.getLote_procesal());
        } else {
          tbReclamoInspeccionInterna.setIdProvincia(tbSuministro.getIdProvincia());
          tbReclamoInspeccionInterna.setIdDistrito(tbSuministro.getIdDistrito());
          tbReclamoInspeccionInterna
              .setVia(tbPredio.getTbPredioDireccion().getTbVia().getDescripcionVia());
          tbReclamoInspeccionInterna
              .setZona(tbPredio.getTbPredioDireccion().getTbZona().getDescripcionZona());
          tbReclamoInspeccionInterna.setNumero(tbPredio.getTbPredioDireccion().getNumero());
          tbReclamoInspeccionInterna.setManzana(tbPredio.getTbPredioDireccion().getManzana());
          tbReclamoInspeccionInterna.setLote(tbPredio.getTbPredioDireccion().getLote());
        }
      }
      orr.setTbReclamoInspeccionExterna(tbReclamoInspeccionExterna);
      orr.setTbReclamoInspeccionPersona(tbReclamoInspeccionPersona);
      orr.setTbReclamoInspeccionInterna(tbReclamoInspeccionInterna);
      TbReclamo tbReclamo = delegateReclamos.registrarReclamo(orr);
      long idCorrReclamo = tbReclamo.getIdCorrReclamo();
      respuesta.setData("" + idCorrReclamo);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta
          .setMensaje("SE HA REGISTRADO SATISFACTORIAMENTE EL RECLAMO NÚMERO " + idCorrReclamo);

    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("registrarReclamo.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "GenerarRepMacReclamo.htm")
  public @ResponseBody String GenerarRepMacReclamo(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    long idCorrReclamo = Long.parseLong(req.getParameter("idCorrReclamo"));
    boolean duplicado =
        (req.getParameter("duplicado") == null) ? false : Util_Request.getBoolean(req, "duplicado");
    // boolean flagRequiereInspeccion = Util_Request.getBoolean(req, "flagRequiereInspeccion");
    // boolean flagReclamoRelativoFacturacion = Util_Request.getBoolean(req,
    // "flagReclamoRelativoFacturacion");
    String mensaje = "";
    if (duplicado) {
      mensaje = "DUPLICADO ";
    }
    Map parametros = new HashMap();
    try {
      PojoReclamo pojoReclamo = delegateReclamos.buscarPojoReclamo(idCorrReclamo);
      parametros.put("num_reclamo", idCorrReclamo);
      parametros.put("duplicado", duplicado);
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());

      if (pojoReclamo.getFlagMedioProbatorio()) {
        Map par0 = new HashMap();
        par0.put("id_tipo_documento", Parametro.IdTipoBusqueda_RECLAMO.getInt());
        par0.put("num_problema_reclamo", idCorrReclamo);
        par0.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        parametros.put("Rep_Mac_Reclamo_Medios_Probatorios.jasper", par0);
      }
      // nuevo campo en formato 2. no sera necesario este formato
      // if (pojoReclamo.getFlagAceptaNotificadoEmail()) {
      // Map parAceptaNotificadoEmail = new HashMap();
      // parAceptaNotificadoEmail.put("id_corr_reclamo", idCorrReclamo);
      // parAceptaNotificadoEmail.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      // parametros.put("Rep_Mac_Reclamo_Declaracon_Jurada_Notificacion_Email.jasper",
      // parAceptaNotificadoEmail);
      // }

      // mostrar FORMATO DE RECLAMO REFERIDO A VMA
      if (pojoReclamo.getIdTipoReclamoT()
          .equals(Parametro.IdTipoReclamo_PARTICULAR_RELATIVO_VMA.getVal())) {
        visualizarReporteWeb("pdf", parametros, "Rep_MAC_FormatoReclamoReferidoVMA_Nuevo", req, res,
            mensaje + "RECLAMO Nro " + idCorrReclamo);
      } else {

        if (pojoReclamo.getRequiereInspeccion()) {
          /* FORMATOS USADO POR TRIVECA */
          // Mostrar formatos para tipo 28, sr. Cavero.
          if (pojoReclamo.getIdCorrReclamoProblema() != null
              && pojoReclamo
                  .getIdCorrReclamoProblema() == Parametro.idTipoReclamoProblema_ASIGNACION_CONSUMO
                      .getLong()
              && Boolean.TRUE == pojoReclamo.getFlagImprimirFormatosAdicionales()) {
            Map par1 = new HashMap();
            par1.put("num_reclamo", idCorrReclamo);
            par1.put("num_recurso", null);
            par1.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            parametros.put("Rep_Mac_Resumen_Acta_Inspeccion_Interna.jasper", par1);// Formato 5

            Map par2 = new HashMap();
            par2.put("num_reclamo", idCorrReclamo);
            par2.put("num_recurso", null);
            parametros.put("Rep_Mac_Resumen_Acta_Inspeccion_Externa.jasper", par2);// Formato 6
          }
          /*
           * Se termino contrato con Triveca. Map par4 = new HashMap(); par4.put("num_reclamo",
           * idCorrReclamo); par4.put("num_recurso", null); par4.put("SUBREPORT_DIR",
           * helper.Utiles_Recursos.getSUBREPORT_DIR());
           * parametros.put("Rep_Mac_Notificacion_Ext_Int.jasper", par4);
           */
          /*
           * FORMATOS USADO POR TRIVECA, FORMATO 10 Map par6 = new HashMap();
           * par6.put("v_id_codreclamo", idCorrReclamo);
           * parametros.put("Rep_MAC_CedulaNotificacion_Inspeccion.jasper", par6);
           */
        }
        /*
         * FORMATOS USADO POR TRIVECA Map par7 = new HashMap(); par7.put("v_id_codreclamo",
         * idCorrReclamo); parametros.put("Rep_MAC_CedulaNotificacion_audiencia.jasper", par7);
         */
        /*
         * NOTIFICACION PARA REUNION INDUCE A ERROR AL CLIENTE PORQUE REUNIONES SON VIRTUALES Map
         * par3 = new HashMap(); par3.put("num_reclamo", idCorrReclamo); par3.put("num_recurso",
         * null); par3.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
         * parametros.put("Rep_Mac_Notificacion_Audiencia_Acuerdo_Partes.jasper", par3);
         */
        // if (flagReclamoRelativoFacturacion) {
        /* MOMENTANEO TEST */

        if (pojoReclamo.getIdTipoReclamoT()
            .equals(Parametro.IdTipoReclamo_PARTICULAR_COMERCIAL_RF.getVal())) {
          Map par5 = new HashMap();
          par5.put("idCorrReclamo", idCorrReclamo);
          par5.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
          parametros.put("rep_mac_historico_facturacion_reclamante.jasper", par5);
        }
        visualizarReporteWeb("pdf", parametros, "Rep_MAC_Reclamo_Presentacion", req, res,
            mensaje + "RECLAMO Nro " + idCorrReclamo);
      }
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);

    }
    return "#";
  }

  @RequestMapping(value = "GenerarRepMacFormato7.htm")
  public @ResponseBody String GenerarRepMacFormato7(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {

    int tipoDocumento = Util_Request.getInt(req, "tipoDocumento");
    Long numDocumento = Long.parseLong(req.getParameter("idCorrDocumento"));// Puede ser reclamos o
                                                                            // reconsideracion
    boolean duplicado =
        (req.getParameter("duplicado") == null) ? false : Util_Request.getBoolean(req, "duplicado");
    Map parametros = new HashMap();
    String mensaje = "";
    if (duplicado) {
      mensaje = "DUPLICADO ";
    }

    try {
      parametros.put("num_documento", numDocumento);
      parametros.put("tipo_documento", tipoDocumento);
      parametros.put("duplicado", duplicado);
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      String descipcionDocumento =
          (tipoDocumento == 1) ? "RECLAMO" : (tipoDocumento == 2 ? "RECONSIDERACION" : "SOLICITUD");
      // Rep_Mac_Solicitud_Contrastacion_Medidor_Potable
      visualizarReporteWeb("pdf", parametros, "Rep_Mac_Solicitud_Verificacion_Posterior", req, res,
          mensaje + "FORMATO 7 DE " + descipcionDocumento + " Nro " + numDocumento);
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
    return "#";
  }

  @RequestMapping(value = "BuscarDeudasCliente.htm")
  public @ResponseBody String BuscarDeudasCliente(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    TO_Respuesta respuesta = new TO_Respuesta();
    String idTipoDocumentoT = req.getParameter("tipoDocumento").trim();
    String idCliente = req.getParameter("idCliente").trim();

    try {
      List<mac_TableBeanBinding_Deudas_Cliente> deudasCliente =
          delegateMAC.buscarDeudasClientes(idTipoDocumentoT, idCliente);
      if (deudasCliente.size() > 0) {
        respuesta.setData(JSONSerializer.toJSON(deudasCliente).toString());
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta
            .setMensaje("EL CLIENTE CON N&deg; DE DOCUMENTO " + idCliente + " PRESENTA DEUDAS");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta
            .setMensaje("EL CLIENTE CON N&deg; DE DOCUMENTO " + idCliente + " NO PRESENTA DEUDAS");
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("BuscarDeudasCliente.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.getMessage(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  private TO_ReclamosResoluciones obtenerDatosReclamosResolucionesParaNegociacion(
      HttpServletRequest request) throws Exception {
    /*
     * String visto = Util_Request.getStringConLimite(request, "visto", "visto", "visto",
     * TbReclamosResoluciones.class); String consideracion =
     * Util_Request.getStringConLimite(request, "consideracion", "consideracion", "consideracion",
     * TbReclamosResoluciones.class); String analisis = Util_Request.getStringConLimite(request,
     * "analisis", "analisis", "analisis", TbReclamosResoluciones.class); String resolucion =
     * Util_Request.getStringConLimite(request, "resolucion", "resolucion", "resolucion",
     * TbReclamosResoluciones.class);
     */
    String visto = Util_Request.getString(request, "visto");
    String consideracion = Util_Request.getString(request, "consideracion");
    String analisis = Util_Request.getString(request, "analisis");
    String resolucion = Util_Request.getString(request, "resolucion");

    TO_ReclamosResoluciones toReclamosResoluciones = new TO_ReclamosResoluciones();
    toReclamosResoluciones.setVisto(visto);
    toReclamosResoluciones.setConsideracion(consideracion);
    toReclamosResoluciones.setAnalisis(analisis);
    toReclamosResoluciones.setResolucion(resolucion);
    toReclamosResoluciones.setFechaProceso(Fecha
        .cambiarFormatoInmediato(Calendar.getInstance().getTime(), Fecha.DATE_FORMAT_NOW_MSEC));
    return toReclamosResoluciones;
  }

  private TO_Negociacion obtenerDatosNegociacionParaNegociacion(HttpServletRequest request)
      throws Exception {
    Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
    String horaIniNego = Util_Request.getString(request, "horaIniNego");
    /*
     * Cualquie String prop_eps = Util_Request.getStringConLimite(request, "prop_eps",
     * "PROPUESTA DE EPS", "propuestaEps", TbNegociacion.class); String prop_reclamante =
     * Util_Request.getStringConLimite(request, "prop_reclamante", "PROPUESTA RECLAMANTE",
     * "propuestaReclamante", TbNegociacion.class); String puntos_acuerdo =
     * Util_Request.getStringConLimite(request, "puntos_acuerdo", "PUNTOS ACUERDO", "puntosAcuerdo",
     * TbNegociacion.class); String puntos_desacuerdo = Util_Request.getStringConLimite(request,
     * "puntos_desacuerdo", "PUNTOS DESACUERDO", "puntosDesacuerdo", TbNegociacion.class); String
     * observaciones = Util_Request.getStringConLimite(request, "observaciones", "OBSERVACIONES",
     * "observaciones", TbNegociacion.class);
     */
    String prop_eps = Util_Request.getString(request, "prop_eps");
    String prop_reclamante = Util_Request.getString(request, "prop_reclamante");
    String puntos_acuerdo = Util_Request.getString(request, "puntos_acuerdo");
    String puntos_desacuerdo = Util_Request.getString(request, "puntos_desacuerdo");
    String observaciones = Util_Request.getString(request, "observaciones");
    boolean subsisteReclamo = Util_Request.getBoolean(request, "subsisteReclamo");
    boolean clientePresente = Util_Request.getBoolean(request, "clientePresente");
    boolean clienteDesacuerdoTotal = Util_Request.getBoolean(request, "clienteDesacuerdoTotal");
    boolean clienteDesacuerdoParcial = Util_Request.getBoolean(request, "clienteDesacuerdoParcial");
    boolean negoFavorEPS = Util_Request.getBoolean(request, "negoFavorEPS");
    boolean reclamoFundado = Util_Request.getBoolean(request, "reclamoFundado");
    Boolean reclamoImprocedente = Util_Request.getBoolean(request, "reclamoImprocedente");
    boolean hayResolucion = Util_Request.getBoolean(request, "hayResolucion");
    boolean liberarRecibos = Util_Request.getBoolean(request, "liberarRecibos");
    Long idCorrNegociacion = Util_Request.getLong(request, "idCorrNegociacion");

    Calendar now = Calendar.getInstance();
    Date fechaNegociacion = new Fecha(now.getTime(), Fecha.DATE_FORMAT_DEFAULT).getDate();
    Date horaIniNegociacion = new Fecha(horaIniNego, Fecha.DATE_FORMAT_HOUR).getDate();
    Date horaFinNegociacion = new Fecha(now.getTime(), Fecha.DATE_FORMAT_HOUR).getDate();

    TO_Negociacion toNegociacion = new TO_Negociacion();
    toNegociacion.setIdCorrNegociacion(idCorrNegociacion);// si es null registro de neg, si no es
                                                          // edicion
    toNegociacion.setFechaNegociacion(
        Fecha.cambiarFormatoInmediato(now.getTime(), Fecha.DATE_FORMAT_DEFAULT));
    toNegociacion.setFlagClienteDesacuerdo(clienteDesacuerdoTotal);
    toNegociacion.setFlagClienteDesacuerdoParcial(clienteDesacuerdoParcial);
    toNegociacion.setFlagClientePresente(clientePresente);
    System.out.println("reclamoFundado: " + reclamoFundado);
    toNegociacion.setFlagFundado(reclamoFundado);
    toNegociacion.setFlagImprocedente(reclamoImprocedente);
    toNegociacion.setFlagNegociacionAFavorEps(negoFavorEPS);
    toNegociacion.setFlagSubsisteReclamo(subsisteReclamo);
    toNegociacion.setHoraInicioNegociacion(horaIniNego);
    toNegociacion.setHoraFinNegociacion(
        Fecha.cambiarFormatoInmediato(now.getTime(), Fecha.DATE_FORMAT_HOUR_MSEC));
    toNegociacion.setNumInscripcion(numInscripcion);
    toNegociacion.setObservaciones(observaciones);
    toNegociacion.setPropuestaEps(prop_eps);
    toNegociacion.setPropuestaReclamante(prop_reclamante == null ? "" : prop_reclamante);
    toNegociacion.setPuntosAcuerdo(puntos_acuerdo);
    toNegociacion.setPuntosDesacuerdo(puntos_desacuerdo);
    toNegociacion.setFlagTieneResolucion(hayResolucion);
    toNegociacion.setFlagLiberarRecibos(liberarRecibos);
    return toNegociacion;
  }

  @RequestMapping(value = "registrarNegociacion.htm")
  public @ResponseBody String registrarNegociacion(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numReclamo = Util_Request.getLong(request, "numReclamo");
      Long numReconsideracion = Util_Request.getLong(request, "numReconsideracion");
      JSONArray recibosSeleccionados = JSONArray.fromObject(request.getParameter("recibosSele"));
      Integer idTipoOperacionNegociacion =
          Util_Request.getInt(request, "idTipoOperacionNegociacion");
      Boolean flagEdicionResolucion = Util_Request.getBoolean(request, "flagEdicionResolucion");
      Boolean flagEdicionActa = Util_Request.getBoolean(request, "flagEdicionActa");
      Boolean flagEdicionRecibo = Util_Request.getBoolean(request, "flagEdicionRecibo");
      List<TO_ReciboFacturacionParaNegociacion> listaRecibosFacturacionNegociacion =
          obtenerTO_ReciboFacturacionParaNegociacion(recibosSeleccionados);
      TO_ReclamosResoluciones toReclamosResoluciones =
          obtenerDatosReclamosResolucionesParaNegociacion(request);
      TO_Negociacion toNegociacion = obtenerDatosNegociacionParaNegociacion(request);
      ObjetoNegociacion orn = new ObjetoNegociacion();
      orn.setToNegociacion(toNegociacion);
      orn.setToReclamosResoluciones(toReclamosResoluciones);
      orn.setListaRecibosFacturacionNegociacion(listaRecibosFacturacionNegociacion);
      orn.setNumReclamo(numReclamo);
      orn.setNumRecursoReconsideracion(numReconsideracion);
      orn.setIdTipoOperacionNegociacion(idTipoOperacionNegociacion);
      orn.setNegociacionEdicionAutorizada(new NegociacionEdicionAutorizada(flagEdicionResolucion,
          flagEdicionActa, flagEdicionRecibo));
      orn.setNegociacionEdicionAutorizada(new NegociacionEdicionAutorizada(flagEdicionResolucion,
          flagEdicionActa, flagEdicionRecibo));
      delegateReclamos.registrarNegociacion(orn);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setData("" + toNegociacion.getIdCorrNegociacion());
      respuesta.setMensaje("SE "
          + ((orn.getIdTipoOperacionNegociacion() == Parametro.idTipoOperacionNegociacion_REGISTRO
              .getInt()) ? "REGISTRÓ" : "EDITÓ")
          + " NEGOCIACIÓN Nro " + toNegociacion.getIdCorrNegociacion() + ". "
          + orn.getMensajeRegistroNegociacion());
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.info("registrarNegociacion.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.info("registrarNegociacion.htm", ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  private List<TO_ReciboFacturacionParaNegociacion> obtenerTO_ReciboFacturacionParaNegociacion(
      JSONArray recibosSeleccionados) {
    List<TO_ReciboFacturacionParaNegociacion> listaRecibosFacturacionNegociacion =
        new ArrayList<TO_ReciboFacturacionParaNegociacion>(1);
    for (int i = 0; i < recibosSeleccionados.size(); i++) {
      JSONObject miReciboJSON = recibosSeleccionados.getJSONObject(i);
      verlog.debug(miReciboJSON.getString("id") + "/" + miReciboJSON.getString("nuevoMonto") + "/"
          + miReciboJSON.getString("nuevoVolumen") + "/" + miReciboJSON.getString("modo") + "/"
          + miReciboJSON.getString("montoNota"));
      int modo = miReciboJSON.getInt("modo");
      TO_ReciboFacturacionParaNegociacion torf = new TO_ReciboFacturacionParaNegociacion();
      torf.setIdCorrRecFac(Long.parseLong(miReciboJSON.getString("id")));
      torf.setIdTipoNotaGeneradaT(miReciboJSON.getInt("tipoNotaGenerada"));
      if (modo == 2) { // por importes
        torf.setNuevoMonto(new BigDecimal((miReciboJSON.getString("nuevoMonto") == null
            || miReciboJSON.getString("nuevoMonto").equals("")) ? "0"
                : miReciboJSON.getString("nuevoMonto")));
        torf.setNuevoVolumen(-1);
        String servconcs = miReciboJSON.getString("servconcs");
        JSONArray arrayConceptos = JSONArray.fromObject(servconcs);
        verlog.debug(servconcs);
        verlog.debug(arrayConceptos.toString());
        List<DetalleServConc> listaServConc = obtenerFiltrarListaServConc(arrayConceptos);
        torf.setListaDetalleConceptos(listaServConc);
        torf.setMontoNota(new BigDecimal(miReciboJSON.getString("montoNota")));
        verlog.debug("torf.getMontoNota2: " + torf.getMontoNota());
      } else if (modo == 1) { // por volumen
        torf.setNuevoMonto(BigDecimal.ONE.negate());
        torf.setNuevoVolumen(miReciboJSON.getInt("nuevoVolumen"));
        torf.setMontoNota(null);
      } else {
        throw new ExceptionComercial("modo de refacturación errada");
      }
      listaRecibosFacturacionNegociacion.add(torf);
    }
    return listaRecibosFacturacionNegociacion;
  }

  private List<DetalleServConc> obtenerFiltrarListaServConc(JSONArray arrayConceptos) {
    List<DetalleServConc> lista = null;
    if (arrayConceptos == null) {
      return lista;
    }
    lista = new ArrayList<DetalleServConc>(arrayConceptos.size());
    for (int i = 0; i < arrayConceptos.size(); i++) {
      JSONObject concepto = arrayConceptos.getJSONObject(i);
      String idConcepto = concepto.getString("serv");

      if (Parametro.IdConcepto_DIFERENCIA.compare(idConcepto)
          || Parametro.IdConcepto_TOTAL.compare(idConcepto)
          || Parametro.IdConcepto_REDONDEO.compare(idConcepto)
          || Parametro.IdConcepto_IGV.compare(idConcepto)) {
        continue;
      }
      DetalleServConc detalle = new DetalleServConc();
      detalle.setIdConcepto(concepto.getInt("serv"));
      detalle.setIdCorrRecFac(concepto.getLong("idCorrRecFac"));
      detalle.setMonto(concepto.getDouble("monto"));
      detalle.setCantidad(1);
      lista.add(detalle);
    }
    return lista;
  }

  @RequestMapping(value = "ejecutarRecupero.htm")
  public @ResponseBody String ejecutarRecupero(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long codigoVenta = Util_Request.getLong(request, "codigoVenta");
      delegateMAC.ejecutarRecupero(codigoVenta);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE REGISTRO EL RECUPERO SATISFACTORIAMENTE");
      respuesta.setData("");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("ejecutarRecupero.htm --------- " + ec.getMessage(), ec);
    } catch (Exception re) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(re.toString());
      verlog.warn(re.getMessage(), re);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "validarAsientoDeServicio.htm")
  public @ResponseBody String validarAsientoDeServicio(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      int numServicio = Util_Request.getInt(request, "numServicio");
      boolean validacion = delegateMAC.validarAsientoDeServicio(numServicio);
      if (validacion) {
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("SERVICIO SI CUENTA CON INTERFAZ CONTABLE PARA GENERAR ASIENTOS");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("SERVICIO NO CUENTA CON INTERFAZ CONTABLE PARA GENERAR ASIENTOS");
      }
      respuesta.setData("");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("validarAsientoDeServicio.htm --------- " + ec.getMessage(), ec);
    } catch (Exception re) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(re.toString());
      verlog.warn(re.getMessage(), re);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarDataCompraVentaAguaRecupero.htm")
  public @ResponseBody String buscarDataCompraVentaAguaRecupero(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numDocumento = Util_Request.getLong(request, "numDoc");
      int tipoDoc = Util_Request.getInt(request, "tipoDoc"); // 2 suministro
      List<RecuperoVentaAgua> listaRecuperoVentaAgua = null;

      listaRecuperoVentaAgua = delegateMAC.buscarDataCompraVentaAguaRecupero(tipoDoc, numDocumento);

      if (tipoDoc == 2 && listaRecuperoVentaAgua.isEmpty()) {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("SUMINISTRO " + numDocumento + " NO TIENE RECUPEROS PENDIENTES");
      } else {
        respuesta.setId(TO_Respuesta.EXITO);
        if (tipoDoc == 2 && listaRecuperoVentaAgua.size() > 1) {
          respuesta.setMensaje("SUMINISTRO " + numDocumento + " TIENE "
              + listaRecuperoVentaAgua.size() + " RECUPEROS PENDIENTES");
        } else {
          respuesta.setMensaje("SE ENCONTRO EL RECUPERO PENDIENTE");
        }
      }
      JsonConfig x = new JsonConfig();
      JSON_Util.registrarProcesoParaFecha(x);
      respuesta.setData(JSONSerializer.toJSON(listaRecuperoVentaAgua, x).toString());
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDataCompraVentaAguaRecupero.htm --------- " + ec.getMessage(), ec);
    } catch (Exception re) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(re.toString());
      verlog.warn(re.getMessage(), re);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "listarReclamosPendientes.htm") // mac_monitorear_avance_reclamos.js
  public @ResponseBody String listarReclamosPendientes(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numDoc = Util_Request.getLong(request, "numDoc");
      String tipoDoc = Util_Request.getString(request, "tipoDoc");
      String idAreaSig = Util_Request.getString(request, "idAreaSig");
      int idProvincia = Util_Request.getInt(request, "idProvincia");
      int idDistrito = Util_Request.getInt(request, "idDistrito");
      String fechaInicial = Util_Request.getString(request, "fechaInicial");
      fechaInicial = ((fechaInicial == null) ? ("") : (fechaInicial));
      String fechaFinal = Util_Request.getString(request, "fechaFinal");
      Integer estadoProblema = Util_Request.getInt(request, "estadoProblema");
      fechaFinal = ((fechaFinal == null) ? ("") : (fechaFinal));
      Parametro tipoReclamo = Parametro.getTipoDocumentoReclamo(tipoDoc);
      boolean todos = Util_Request.getBoolean(request, "todos");
      if (todos) {
        idAreaSig = "";
      }
      List<ca_TableBeanBinding_ReclamosPendientes> listaPendienteses =
          delegateReclamos.obtenerReclamosPendientes(numDoc, tipoReclamo, idAreaSig, idProvincia,
              idDistrito, fechaInicial, fechaFinal, estadoProblema);
      respuesta.setId(TO_Respuesta.EXITO);
      if (listaPendienteses == null || listaPendienteses.isEmpty()) {
        if (numDoc == -1) {
          respuesta.setMensaje("NO EXISTEN " + tipoReclamo.getDescripcion() + "(S)");
        } else {
          respuesta.setId(TO_Respuesta.FRACASO);
          respuesta.setMensaje(
              "NO SE ENCONTR&Oacute; " + tipoReclamo.getDescripcion() + " NUM. " + numDoc);
        }
      } else {
        respuesta.setMensaje("SE ENCONTRARON " + listaPendienteses.size() + " "
            + tipoReclamo.getDescripcion() + ((listaPendienteses.size() == 1) ? ("")
                : (((tipoReclamo.getInt() == 1 || tipoReclamo.getInt() == 2) ? ("ES") : ("S")))));
      }
      JsonConfig x = new JsonConfig();
      JSON_Util.registrarProcesoParaFecha(x);
      respuesta.setData(JSONSerializer.toJSON(listaPendienteses, x).toString());
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("listarReclamosPendientes.htm --------- " + ec.getMessage(), ec);
    } catch (Exception re) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(re.toString());
      verlog.warn(re.getMessage(), re);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "generarReporteNegociacion.htm")
  public @ResponseBody String generarReporteNegociacion(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    try {
      Long numNego = Util_Request.getLong(req, "numNegociacion");
      Boolean duplicado = (req.getParameter("duplicado") == null) ? false
          : Util_Request.getBoolean(req, "duplicado");
      Map parametros = new HashMap();
      parametros.put("id_negociacion", numNego);
      parametros.put("duplicado", duplicado);
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      visualizarReporteWeb("pdf", parametros, "Rep_MAC_Negociacion_Resolucion", req, res,
          "NEGOCIACIÓN NÚMERO " + numNego);
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
    return "#";
  }

  @RequestMapping(value = "registrarLocalidadParametros.htm")
  public @ResponseBody String registrarLocalidadParametros(HttpServletRequest request) {

    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long idCorrLocalidadParametro = Util_Request.getLong(request, "idCorrLocalidadParametro");
      Long idCorrLocalidad = Util_Request.getLong(request, "idCorrLocalidad");
      Date horarioNegociacion01Inicio = Util_Request.getHora(request, "horarioNegociacion01Inicio");
      Date horarioNegociacion01Fin = Util_Request.getHora(request, "horarioNegociacion01Fin");
      Date horarioNegociacion02Inicio = Util_Request.getHora(request, "horarioNegociacion02Inicio");
      Date horarioNegociacion02Fin = Util_Request.getHora(request, "horarioNegociacion02Fin");
      Date horarioInspeccion01Inicio = Util_Request.getHora(request, "horarioInspeccion01Inicio");
      Date horarioInspeccion01Fin = Util_Request.getHora(request, "horarioInspeccion01Fin");
      Date horarioInspeccion02Inicio = Util_Request.getHora(request, "horarioInspeccion02Inicio");
      Date horarioInspeccion02Fin = Util_Request.getHora(request, "horarioInspeccion02Fin");
      int intervaloNegociaciones = Util_Request.getInt(request, "intervaloNegociaciones");
      int intervaloInspecciones = Util_Request.getInt(request, "intervaloInspecciones");

      String msje = "";
      TbLocalidadParametros tbLocalidadParametros = new TbLocalidadParametros();
      if (idCorrLocalidadParametro != -1) {
        tbLocalidadParametros.setIdCorrLocalidadParametro(idCorrLocalidadParametro);
        msje = "SE ACTUALIZO SATISFACTORIAMENTE. REDIRECCIONANDO...";
      } else {
        msje = "SE REGISTRO SATISFACTORIAMENTE. REDIRECCIONANDO...";
      }
      tbLocalidadParametros.setTbLocalidad(new TbLocalidad(idCorrLocalidad));
      tbLocalidadParametros.setHorarioInspeccion01Inicio(horarioInspeccion01Inicio);
      tbLocalidadParametros.setHorarioInspeccion01Fin(horarioInspeccion01Fin);
      tbLocalidadParametros.setHorarioInspeccion02Inicio(horarioInspeccion02Inicio);
      tbLocalidadParametros.setHorarioInspeccion02Fin(horarioInspeccion02Fin);
      tbLocalidadParametros.setHorarioNegociacion01Inicio(horarioNegociacion01Inicio);
      tbLocalidadParametros.setHorarioNegociacion01Fin(horarioNegociacion01Fin);
      tbLocalidadParametros.setHorarioNegociacion01Fin(horarioNegociacion01Fin);
      tbLocalidadParametros.setHorarioNegociacion02Inicio(horarioNegociacion02Inicio);
      tbLocalidadParametros.setHorarioNegociacion02Fin(horarioNegociacion02Fin);
      tbLocalidadParametros.setIntervaloNegociaciones(intervaloNegociaciones);
      tbLocalidadParametros.setIntervaloInspecciones(intervaloInspecciones);

      tbLocalidadParametros = delegateMAC.registrarTbLocalidadParametros(tbLocalidadParametros);
      respuesta.setData("" + tbLocalidadParametros.getIdCorrLocalidadParametro().longValue());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje(msje);

    } catch (ParseException ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.getMessage());
      verlog.warn("registrarLocalidadParametros.htm", ex);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.getMessage());
      verlog.warn("registrarLocalidadParametros.htm", ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarProblemaParaResultado.htm")
  public @ResponseBody String buscarProblemaParaResultado(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      int tipoDoc = Util_Request.getInt(request, "tipoDoc");
      long numDoc = Util_Request.getLong(request, "numDoc");
      ProblemaDatos problemaDatos = delegateReclamos.buscarDatosProblema(tipoDoc, numDoc);
      respuesta.setData(JSONSerializer.toJSON(problemaDatos).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      if (tipoDoc == 1) {
        respuesta.setMensaje("SE ENCONTR&Oacute; EL PROBLEMA Nro " + problemaDatos.getIdProblema());
      } else {
        respuesta.setMensaje(
            "SE ENCONTR&Oacute; LA ORDEN DE TRABAJO Nro " + problemaDatos.getIdCorrOrdenTrabajo());
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarProblemaParaResultado.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("OCURRIÓ UN ERROR AL BUSCAR " + ex.getMessage());
      verlog.warn("buscarProblemaParaResultado", ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "listaRecorridoProblema.htm")
  public @ResponseBody String listaRecorridoProblema(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numProblema = Util_Request.getLong(request, "numProblema");
      TO_SeguimientoReclamo seguimientoProblema =
          delegateReclamos.buscarSeguimientoProblema(numProblema);
      respuesta.setData(JSONSerializer.toJSON(seguimientoProblema).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE ENCONTR&Oacute; " + seguimientoProblema.getLista().size()
          + " RECORRIDO(S) PARA EL PROBLEMA  Nro " + numProblema);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("listaRecorridoProblema.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("OCURRIÓ UN ERROR AL BUSCAR " + ex.getMessage());
      verlog.warn("listaRecorridoProblema", ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "listaRecorridoReclamo.htm")
  public @ResponseBody String listaRecorridoReclamo(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numReclamo = Util_Request.getLong(request, "numRec");
      TO_SeguimientoReclamo seguimientoReclamo =
          delegateReclamos.buscarSeguimientoReclamo(numReclamo);
      JsonConfig x = new JsonConfig();
      JSON_Util.registrarValorPorDefecto(x, Long.class, null); // los valores null no pasen como
                                                               // cero
      respuesta.setData(JSONSerializer.toJSON(seguimientoReclamo, x).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE ENCONTR&Oacute; " + seguimientoReclamo.getLista().size()
          + " RECORRIDO(S) PARA RECLAMO Nro " + numReclamo);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("listaRecorridoReclamo.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("OCURRIÓ UN ERROR AL BUSCAR");
      verlog.warn("listaRecorridoReclamo", ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "listaRecorridoRecursoReconsideracion.htm")
  public @ResponseBody String listaRecorridoRecursoReconsideracion(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numReconsideracion = Util_Request.getLong(request, "numRec");
      TO_SeguimientoReclamo seguimientoReclamo =
          delegateReclamos.buscarSeguimientoRecursoReconsideracion(numReconsideracion);
      respuesta.setData(JSONSerializer.toJSON(seguimientoReclamo).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE ENCONTR&Oacute; " + seguimientoReclamo.getLista().size()
          + " RECORRIDO(S) PARA RECONSIDERACION Nro " + numReconsideracion);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("listaRecorridoReconsideracion.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("OCURRIÓ UN ERROR AL BUSCAR");
      verlog.warn("listaRecorridoReconsideracion", ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "listaRecorridoRecursoApelacion.htm")
  public @ResponseBody String listaRecorridoRecursoApelacion(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numApelacion = Util_Request.getLong(request, "numRec");
      TO_SeguimientoReclamo seguimientoReclamo =
          delegateReclamos.buscarSeguimientoRecursoApelacion(numApelacion);
      respuesta.setData(JSONSerializer.toJSON(seguimientoReclamo).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE ENCONTR&Oacute; " + seguimientoReclamo.getLista().size()
          + " RECORRIDO(S) PARA APELACION Nro " + numApelacion);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("listaRecorridoApelacion.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("OCURRIÓ UN ERROR AL BUSCAR");
      verlog.warn("listaRecorridoApelacion.htm", ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "cargarDatosSolicitudParaDerivar.htm")
  public @ResponseBody String cargarDatosSolicitudParaDerivar(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
      int idArea = Util_Request.getInt(request, "idArea");
      SolicitudAtencion sa = delegateMAC.buscarDatosSolicitudAtencion(idArea, numSolicitud);
      respuesta.setData(JSONSerializer.toJSON(sa).toString());
      respuesta.setMensaje("SOLICITUD ENCONTRADA");
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("cargarDatosSolicitudParaDerivar.htm --------- " + ec.getMessage(), ec);
    } catch (RuntimeException e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "cargarDatosSolicitudParaDerivarDesdeCualquierArea.htm")
  public @ResponseBody String cargarDatosSolicitudParaDerivarDesdeCualquierArea(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
      Integer areasPermitidas = Util_Request.getInt(request, "areasPermitidas"); // areasPermitidas:
                                                                                 // 1; todas areas,
                                                                                 // 2: solo desde
                                                                                 // cliente, 3: solo
                                                                                 // de otras areas
      SolicitudAtencion sa =
          delegateMAC.buscarDatosSolicitudDerivadaAlCliente(numSolicitud, areasPermitidas);
      respuesta.setData(JSONSerializer.toJSON(sa).toString());
      respuesta.setMensaje("SOLICITUD NUM. " + numSolicitud + " ENCONTRADA");
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn(
          "cargarDatosSolicitudParaDerivarDesdeCualquierArea.htm --------- " + ec.getMessage(), ec);
    } catch (RuntimeException e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarDatosProblemaParaDerivar.htm")
  public @ResponseBody String buscarDatosProblemaParaDerivar(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numProblema = Util_Request.getLong(request, "numProblema");
      int idArea = Util_Request.getInt(request, "idArea");
      ReclamoAtencion ra = delegateReclamos.buscarDatosProblemaParaDerivar(idArea, numProblema);
      respuesta.setData(JSONSerializer.toJSON(ra).toString());
      respuesta.setMensaje("PROBLEMA ENCONTRADO");
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDatosProblemaParaDerivar.htm --------- " + ec.getMessage(), ec);
    } catch (RuntimeException e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarDatosProblemaParaDerivarDesdeCualquierArea.htm")
  public @ResponseBody String buscarDatosProblemaParaDerivarDesdeCualquierArea(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numProblema = Util_Request.getLong(request, "numProblema");
      Integer areasPermitidas = Util_Request.getInt(request, "areasPermitidas");
      ReclamoAtencion ra = delegateReclamos
          .buscarDatosProblemaParaDerivarDesdeCualquierArea(areasPermitidas, numProblema);
      respuesta.setData(JSONSerializer.toJSON(ra).toString());
      respuesta.setMensaje("PROBLEMA ENCONTRADO");
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDatosProblemaAtencion.htm --------- " + ec.getMessage(), ec);
    } catch (RuntimeException e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarDatosReclamoParaDerivar.htm")
  public @ResponseBody String buscarDatosReclamoParaDerivar(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numReclamo = Util_Request.getLong(request, "numReclamo");
      int idArea = Util_Request.getInt(request, "idArea");
      ReclamoAtencion ra = delegateReclamos.buscarDatosReclamoParaDerivar(idArea, numReclamo);
      respuesta.setData(JSONSerializer.toJSON(ra).toString());
      respuesta.setMensaje("RECLAMO ENCONTRADO");
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionReclamos er) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(er.toString());
      verlog.warn("buscarDatosReclamoAtencion.htm --------- " + er.getMessage(), er);
    } catch (RuntimeException e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarDatosReclamoFinalizacion.htm")
  public @ResponseBody String buscarDatosReclamoFinalizacion(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numReclamo = Util_Request.getLong(request, "numReclamo");
      ReclamoAtencion ra = delegateReclamos.buscarDatosReclamoFinalizacion(numReclamo);
      respuesta.setData(JSONSerializer.toJSON(ra).toString());
      respuesta.setMensaje("RECLAMO ENCONTRADO");
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionReclamos er) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(er.toString());
      verlog.warn("buscarDatosReclamoFinalizacion.htm --------- " + er.getMessage(), er);
    } catch (RuntimeException e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  /*
   * METODO NUNCA USADO
   * 
   * @RequestMapping(value = "finalizarProcesoReclamo.htm") public @ResponseBody String
   * finalizarProcesoReclamo(ModelMap modelo, HttpServletRequest request) { TO_Respuesta respuesta =
   * new TO_Respuesta(); try { long numReclamo = Util_Request.getLong(request, "numReclamo"); String
   * observacion = Util_Request.getStringUpper(request, "observacion");
   * delegateReclamos.finalizarProcesoReclamo(numReclamo, observacion);
   * respuesta.setMensaje("PROCESO DEL RECLAMO " + numReclamo + "  FINALIZADO SATISFACTORIAMENTE");
   * respuesta.setId(TO_Respuesta.EXITO); } catch (ExceptionReclamos er) {
   * respuesta.setId(TO_Respuesta.FRACASO); respuesta.setMensaje(er.toString());
   * verlog.warn("buscarDatosReclamoFinalizacion.htm --------- " + er.getMessage(), er); } catch
   * (RuntimeException e) { respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
   * respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString()); verlog.warn(e.toString(), e); }
   * finally { return JSONSerializer.toJSON(respuesta).toString(); } }
   */
  @RequestMapping(value = "buscarDatosReconsideracionAtencion.htm")
  public @ResponseBody String buscarDatosReconsideracionAtencion(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numReconsideracion = Util_Request.getLong(request, "numReconsideracion");
      int idArea = Util_Request.getInt(request, "idArea");
      ReclamoAtencion ra =
          delegateReclamos.buscarDatosReconsideracionAtencion(idArea, numReconsideracion);
      respuesta.setData(JSONSerializer.toJSON(ra).toString());
      respuesta.setMensaje("RECURSO DE RECONSIDERACION ENCONTRADO");
      respuesta.setId(TO_Respuesta.EXITO);

    } catch (ExceptionReclamos er) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(er.toString());
      verlog.warn("buscarDatosReconsideracionAtencion.htm --------- " + er.getMessage(), er);
    } catch (RuntimeException e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarDatosApelacionAtencion.htm")
  public @ResponseBody String buscarDatosApelacionAtencion(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numApelacion = Util_Request.getLong(request, "numApelacion");
      int idArea = Util_Request.getInt(request, "idArea");
      ReclamoAtencion ra = delegateReclamos.buscarDatosApelacionAtencion(idArea, numApelacion);
      respuesta.setData(JSONSerializer.toJSON(ra).toString());
      respuesta.setMensaje("RECURSO DE APELACION ENCONTRADO");
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDatosApelacionAtencion.htm --------- " + ec.getMessage(), ec);
    } catch (RuntimeException e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarDatosApelacion.htm")
  public @ResponseBody String buscarDatosApelacion(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numApelacion = Util_Request.getLong(request, "numApelacion");
      System.out.println("numApelacion: " + numApelacion);
      ReclamoAtencion ra = delegateReclamos.buscarDatosApelacionParaDerivarASunass(numApelacion);
      JsonConfig x = new JsonConfig();
      JSON_Util.registrarValorPorDefecto(x, Long.class, null); // los valores null no pasen como
                                                               // cero
      respuesta.setData(JSONSerializer.toJSON(ra, x).toString());
      respuesta.setMensaje("RECURSO DE APELACION ENCONTRADO");
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDatosApelacionAtencion.htm --------- " + ec.getMessage(), ec);
    } catch (RuntimeException e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "enviarRecursoApelacionASunass.htm")
  public @ResponseBody String enviarRecursoApelacionASunass(ModelMap modelo,
      HttpServletRequest request) {// Enviar apelacion a Sunass es muy similar a derivar apelacion
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numApelacion = Util_Request.getLong(request, "numApelacion");
      String idAreaActual = Util_Request.getString(request, "idAreaActual");
      String fechaEnvio = Util_Request.getString(request, "fechaEnvio");
      String idusuario = servicioUsuario.getDniUsuario();
      DatosDerivarReclamo ddr = new DatosDerivarReclamo();
      ddr.setIdAreaActual(idAreaActual);
      ddr.setIdAreaSiguiente(Parametro.IdArea_SUNASS.getVal());
      ddr.setIdusuario(idusuario);
      ddr.setNumApelacion(numApelacion);
      ddr.setTareaAreaSiguiente("DICTAMEN DE SUNASS");
      ddr.setTareaRealizada("ENVIO DE EXPEDIENTE A SUNASS");
      ddr.setFechaTareaRealizada(fechaEnvio);
      TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacion =
          delegateReclamos.enviarRecursoApelacionASunass(ddr);
      respuesta.setMensaje("EL RECURSO DE APELACION " + numApelacion
          + " FUE ENVIADO CORRECTAMENTE A SUNASS CON NUM." + " DE SEGUIMIENTO "
          + tbSeguimientoRecursoApelacion.getIdCorrSeguimientoRecursoApelacion());
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("enviarRecursoApelacionASunass.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "derivarProblema.htm")
  public @ResponseBody String derivarProblema(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numProblema = Util_Request.getLong(request, "numProblema");
      String fechaTareaRealizada = Util_Request.getString(request, "fechaTareaRealizada");
      String idAreaActual = Util_Request.getString(request, "idAreaActual");
      String tareaRealizada = Util_Request.getStringUpper(request, "tareaAreaActual");
      String idAreaSiguiente = Util_Request.getString(request, "idAreaSiguiente");
      String tareaAreaSiguiente = Util_Request.getStringUpper(request, "tareaAreaSiguiente");
      Integer areasPermitidas = Util_Request.getInt(request, "areasPermitidas");
      String idusuario = servicioUsuario.getDniUsuario();

      DatosDerivarReclamo ddr = new DatosDerivarReclamo();
      ddr.setFechaTareaRealizada(fechaTareaRealizada);
      ddr.setIdAreaActual(idAreaActual);
      ddr.setIdAreaSiguiente(idAreaSiguiente);
      ddr.setIdusuario(idusuario);
      ddr.setNumReclamo(numProblema);
      ddr.setTareaAreaSiguiente(tareaAreaSiguiente);
      ddr.setTareaRealizada(tareaRealizada);

      TbSeguimientoProblema tbSeguimientoProblema = delegateReclamos.derivarProblema(ddr);
      respuesta.setMensaje("EL PROBLEMA " + numProblema + " FUE ATENDIDO CORRECTAMENTE CON NUM."
          + " DE SEGUIMIENTO " + tbSeguimientoProblema.getIdCorrSeguimientoProblemas());
      respuesta.setData(String.valueOf(tbSeguimientoProblema.getIdCorrSeguimientoProblemas()));
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("derivarProblema.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "derivarReclamo.htm")
  public @ResponseBody String atenderReclamo(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numReclamo = Util_Request.getLong(request, "numReclamo");
      String fechaTareaRealizada = Util_Request.getString(request, "fechaTareaRealizada");
      String idAreaActual = Util_Request.getString(request, "idAreaActual");
      String tareaRealizada = Util_Request.getStringUpper(request, "tareaAreaActual");
      String idAreaSiguiente = Util_Request.getString(request, "idAreaSiguiente");
      String tareaAreaSiguiente = Util_Request.getStringUpper(request, "tareaAreaSiguiente");
      String idusuario = servicioUsuario.getDniUsuario();

      DatosDerivarReclamo ddr = new DatosDerivarReclamo();
      ddr.setFechaTareaRealizada(fechaTareaRealizada);
      ddr.setIdAreaActual(idAreaActual);
      ddr.setIdAreaSiguiente(idAreaSiguiente);
      ddr.setIdusuario(idusuario);
      ddr.setNumReclamo(numReclamo);
      ddr.setTareaAreaSiguiente(tareaAreaSiguiente);
      ddr.setTareaRealizada(tareaRealizada);

      TbSeguimientoReclamos tbSeguimientoReclamos = delegateReclamos.derivarReclamo(ddr);

      respuesta.setMensaje("EL RECLAMO " + numReclamo + " FUE ATENDIDO CORRECTAMENTE CON NUM."
          + " DE SEGUIMIENTO " + tbSeguimientoReclamos.getIdCorrSeguimientoReclamos());
      respuesta.setData(tbSeguimientoReclamos.getIdCorrSeguimientoReclamos().toString());
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("atenderReclamo.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "derivarRecursoReconsideracion.htm")
  public @ResponseBody String derivarRecursoReconsideracion(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numReconsideracion = Util_Request.getLong(request, "numReconsideracion");
      String fechaTareaRealizada = Util_Request.getString(request, "fechaTareaRealizada");
      String idAreaActual = Util_Request.getString(request, "idAreaActual");
      String tareaRealizada = Util_Request.getStringUpper(request, "tareaAreaActual");
      String idAreaSiguiente = Util_Request.getString(request, "idAreaSiguiente");
      String tareaAreaSiguiente = Util_Request.getStringUpper(request, "tareaAreaSiguiente");
      String idusuario = servicioUsuario.getDniUsuario();
      DatosDerivarReclamo ddr = new DatosDerivarReclamo();
      ddr.setFechaTareaRealizada(fechaTareaRealizada);
      ddr.setIdAreaActual(idAreaActual);
      ddr.setIdAreaSiguiente(idAreaSiguiente);
      ddr.setIdusuario(idusuario);
      ddr.setNumReconsideracion(numReconsideracion);
      ddr.setTareaAreaSiguiente(tareaAreaSiguiente);
      ddr.setTareaRealizada(tareaRealizada);
      TbSeguimientoRecursoReconsideracion tbSeguimientoRecursoRecosideracion =
          delegateReclamos.derivarRecursoReconsideracion(ddr);
      respuesta.setMensaje("EL RECURSO DE RECONSIDERACION " + numReconsideracion
          + " FUE ATENDIDO CORRECTAMENTE CON NUM." + " DE SEGUIMIENTO "
          + tbSeguimientoRecursoRecosideracion.getIdCorrSeguimientoRecursoReconsideracion());
      respuesta.setData(tbSeguimientoRecursoRecosideracion
          .getIdCorrSeguimientoRecursoReconsideracion().toString());
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("atenderReconsideracion.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "derivarRecursoApelacion.htm")
  public @ResponseBody String derivarRecursoApelacion(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numApelacion = Util_Request.getLong(request, "numApelacion");
      String fechaTareaRealizada = Util_Request.getString(request, "fechaTareaRealizada");
      String idAreaActual = Util_Request.getString(request, "idAreaActual");
      String tareaRealizada = Util_Request.getStringUpper(request, "tareaAreaActual");
      String idAreaSiguiente = Util_Request.getString(request, "idAreaSiguiente");
      String tareaAreaSiguiente = Util_Request.getStringUpper(request, "tareaAreaSiguiente");
      String idusuario = servicioUsuario.getDniUsuario();
      DatosDerivarReclamo ddr = new DatosDerivarReclamo();
      ddr.setFechaTareaRealizada(fechaTareaRealizada);
      ddr.setNumApelacion(numApelacion);
      ddr.setIdAreaActual(idAreaActual);
      ddr.setIdAreaSiguiente(idAreaSiguiente);
      ddr.setIdusuario(idusuario);
      ddr.setTareaAreaSiguiente(tareaAreaSiguiente);
      ddr.setTareaRealizada(tareaRealizada);
      TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacion =
          delegateReclamos.derivarRecursoApelacion(ddr);
      respuesta.setMensaje("EL RECURSO DE APELACION " + numApelacion
          + " FUE ATENDIDO CORRECTAMENTE CON NUM." + " DE SEGUIMIENTO "
          + tbSeguimientoRecursoApelacion.getIdCorrSeguimientoRecursoApelacion());
      respuesta
          .setData(tbSeguimientoRecursoApelacion.getIdCorrSeguimientoRecursoApelacion().toString());
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("atenderApelacion.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarInspeccionInternaExterna.htm")
  public @ResponseBody String buscarInspeccionInternaExterna(ModelMap modelMap,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Integer tipoBusqueda = Util_Request.getInt(request, "tipoBusqueda");
      Long numDocumento = Util_Request.getLong(request, "numDocumento");
      TO_InspeccionInternaExterna inspeccionInternaExterna =
          delegateReclamos.buscarInspeccionInternaExterna(tipoBusqueda, numDocumento);
      if (inspeccionInternaExterna != null) {
        respuesta.setData(JSONSerializer.toJSON(inspeccionInternaExterna).toString());
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("INSPECCION INTERNA Y EXTERNA ENCONTRADOS");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("NO SE ENCONTRARON INSPECCION INTERNA Y EXTERNA");
      }

    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarInspeccionInternaExterna.htm --------- " + ec.getMessage(), ec);

    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "guardarInspeccionInternaExterna.htm")
  public @ResponseBody String guardarInspeccionInternaExterna(ModelMap modelMap,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Integer tipoBusqueda = Util_Request.getInt(request, "tipoBusqueda");
      Long numDocumento = Util_Request.getLong(request, "numDocumento");

      String fechaI = Util_Request.getString(request, "inspeccionInterna[fecha]");
      String horaInicioI = Util_Request.getString(request, "inspeccionInterna[horaInicio]");
      String horaFinI = Util_Request.getString(request, "inspeccionInterna[horaFin]");
      String idMedidorI = Util_Request.getString(request, "inspeccionInterna[idMedidor]");
      String diametroMedidorI =
          Util_Request.getString(request, "inspeccionInterna[diametroMedidor]");
      Integer medidorUltimaLecturaI =
          Util_Request.getInt(request, "inspeccionInterna[medidorUltimaLectura]");
      Integer nroSocialI = Util_Request.getInt(request, "inspeccionInterna[nroSocial]");
      Integer nroDomesticaI = Util_Request.getInt(request, "inspeccionInterna[nroDomestica]");
      Integer nroComercialI = Util_Request.getInt(request, "inspeccionInterna[nroComercial]");
      Integer nroIndustrialI = Util_Request.getInt(request, "inspeccionInterna[nroIndustrial]");
      Integer nroEstatalI = Util_Request.getInt(request, "inspeccionInterna[nroEstatal]");
      Integer nIdProvinciaI = Util_Request.getInt(request, "inspeccionInterna[nIdProvincia]");
      Integer nIdDistritoI = Util_Request.getInt(request, "inspeccionInterna[nIdDistrito]");
      String nViaI = Util_Request.getString(request, "inspeccionInterna[nVia]");
      String nZonaI = Util_Request.getString(request, "inspeccionInterna[nZona]");
      String nNumeroI = Util_Request.getString(request, "inspeccionInterna[nNumero]");
      String nManzanaI = Util_Request.getString(request, "inspeccionInterna[nManzana]");
      String nLoteI = Util_Request.getString(request, "inspeccionInterna[nLote]");
      Integer nroSocialOcupadaI =
          Util_Request.getInt(request, "inspeccionInterna[nroSocialOcupada]");
      Integer nroSocialDesocupadaI =
          Util_Request.getInt(request, "inspeccionInterna[nroSocialDesocupada]");
      Integer nroDomesticaOcupadaI =
          Util_Request.getInt(request, "inspeccionInterna[nroDomesticaOcupada]");
      Integer nroDomesticaDesocupadaI =
          Util_Request.getInt(request, "inspeccionInterna[nroDomesticaDesocupada]");
      Integer nroComercialOcupadaI =
          Util_Request.getInt(request, "inspeccionInterna[nroComercialOcupada]");
      Integer nroComercialDesocupadaI =
          Util_Request.getInt(request, "inspeccionInterna[nroComercialDesocupada]");
      Integer nroIndustrialOcupadaI =
          Util_Request.getInt(request, "inspeccionInterna[nroIndustrialOcupada]");
      Integer nroIndustrialDesocupadaI =
          Util_Request.getInt(request, "inspeccionInterna[nroIndustrialDesocupada]");
      Integer nroEstatalOcupadaI =
          Util_Request.getInt(request, "inspeccionInterna[nroEstatalOcupada]");
      Integer nroEstatalDesocupadaI =
          Util_Request.getInt(request, "inspeccionInterna[nroEstatalDesocupada]");
      Integer idEstadoAbastecimientoInspeccionTI =
          Util_Request.getInt(request, "inspeccionInterna[idEstadoAbastecimientoInspeccionT]");
      String personaPresenteNombresI =
          Util_Request.getString(request, "inspeccionInterna[personaPresenteNombres]");
      String personaPresenteDniI =
          Util_Request.getString(request, "inspeccionInterna[personaPresenteDni]");
      Boolean personaPresenteFlagEsReclamanteI =
          Util_Request.getBoolean(request, "inspeccionInterna[personaPresenteFlagEsReclamante]");
      String idPersonaPresenteTipoTI =
          Util_Request.getString(request, "inspeccionInterna[idPersonaPresenteTipoT]");
      String personaPresenteObservacionesI =
          Util_Request.getString(request, "inspeccionInterna[personaPresenteObservaciones]");
      String totalInstalaccionesInternasI =
          Util_Request.getString(request, "inspeccionInterna[totalInstalaccionesInternas]");
      String observacionInstalacionesI =
          Util_Request.getString(request, "inspeccionInterna[observacionInstalacion]");
      Boolean flagFugaVisibleI =
          Util_Request.getBoolean(request, "inspeccionInterna[flagFugaVisible]");
      Boolean flagFugaNoVisibleI =
          Util_Request.getBoolean(request, "inspeccionInterna[flagFugaNoVisible]");
      Boolean flagInspeccionInternaRealizada =
          Util_Request.getBoolean(request, "inspeccionInterna[flagInspeccionInternaRealizada]");
      Integer numActaInspeccionInterna = Util_Request.getInt(request, "inspeccionInterna[numActa]");

      String fechaE = Util_Request.getString(request, "inspeccionExterna[fecha]");
      String horaInicioE = Util_Request.getString(request, "inspeccionExterna[horaInicio]");
      String horaFinE = Util_Request.getString(request, "inspeccionExterna[horaFin]");
      String idMedidorE = Util_Request.getString(request, "inspeccionExterna[idMedidor]");
      String diametroMedidorE =
          Util_Request.getString(request, "inspeccionExterna[diametroMedidor]");
      Integer medidorUltimaLecturaE =
          Util_Request.getInt(request, "inspeccionExterna[medidorUltimaLectura]");
      Boolean flagFuncionaE = Util_Request.getBoolean(request, "inspeccionExterna[flagFunciona]");
      Boolean flagFugaEnCajaE =
          Util_Request.getBoolean(request, "inspeccionExterna[flagFugaEnCaja]");
      String idTipoFugaCajaMedidorTE =
          Util_Request.getString(request, "inspeccionExterna[idTipoFugaCajaMedidorT]");
      String idUbicacionCajaAguaTE =
          Util_Request.getString(request, "inspeccionExterna[idUbicacionCajaAguaT]");
      String observacionesMedidorE =
          Util_Request.getString(request, "inspeccionExterna[observacionesMedidor]");
      String idEstadoSuministroInspeccionTE =
          Util_Request.getString(request, "inspeccionExterna[idEstadoSuministroInspeccionT]");
      String idTipoAbastecimientoInspeccionTE =
          Util_Request.getString(request, "inspeccionExterna[idTipoAbastecimientoInspeccionT]");
      String observacionesSuministro =
          Util_Request.getString(request, "inspeccionExterna[observacionesSuministro]");
      Integer numeroHorasServicioE =
          Util_Request.getInt(request, "inspeccionExterna[numeroHorasServicio]");
      String personaPresenteNombresE =
          Util_Request.getString(request, "inspeccionExterna[personaPresenteNombres]");
      String personaPresenteDniE =
          Util_Request.getString(request, "inspeccionExterna[personaPresenteDni]");
      Boolean personaPresenteFlagEsReclamanteE =
          Util_Request.getBoolean(request, "inspeccionExterna[personaPresenteFlagEsReclamante]");
      String idPersonaPresenteTipoTE =
          Util_Request.getString(request, "inspeccionExterna[idPersonaPresenteTipoT]");
      String personaPresenteObservacionesE =
          Util_Request.getString(request, "inspeccionExterna[personaPresenteObservaciones]");
      Boolean flagFugaVisibleE =
          Util_Request.getBoolean(request, "inspeccionExterna[flagFugaVisible]");
      Boolean flagFugaNoVisibleE =
          Util_Request.getBoolean(request, "inspeccionExterna[flagFugaNoVisible]");
      Boolean presionNormalE = Util_Request.getBoolean(request, "inspeccionExterna[presionNormal]");
      Boolean conexionClandestinaE =
          Util_Request.getBoolean(request, "inspeccionExterna[conexionClandestina]");
      Integer nroPisosE = Util_Request.getInt(request, "inspeccionExterna[nroPisos]");
      Boolean flagInspeccionExternaRealizada =
          Util_Request.getBoolean(request, "inspeccionExterna[flagInspeccionExternaRealizada]");
      Integer numActaInspeccionExterna = Util_Request.getInt(request, "inspeccionExterna[numActa]");
      Date fechaHoraInicioAtencion = Util_Request.getDateFormato(request, "fechaHoraInicioAtencion",
          Fecha.DATE_FORMAT_NOW_MSEC);

      TO_TbReclamoInspeccionInterna totrii = new TO_TbReclamoInspeccionInterna();
      totrii.setFecha(new Fecha(fechaI).getDate());
      totrii.setHoraInicio(Fecha.getTimeFromHourString(horaInicioI));
      totrii.setHoraFin(Fecha.getTimeFromHourString(horaFinI));
      totrii.setIdMedidor(idMedidorI);
      totrii.setDiametroMedidor(diametroMedidorI);
      totrii.setMedidorUltimaLectura(medidorUltimaLecturaI);
      totrii.setNroSocial(nroSocialI);
      totrii.setNroComercial(nroComercialI);
      totrii.setNroDomestica(nroDomesticaI);
      totrii.setNroIndustrial(nroIndustrialI);
      totrii.setNroEstatal(nroEstatalI);
      totrii.setNIdProvincia(nIdProvinciaI);
      totrii.setNIdDistrito(nIdDistritoI);
      totrii.setNVia(nViaI);
      totrii.setNZona(nZonaI);
      totrii.setNManzana(nManzanaI);
      totrii.setNLote(nLoteI);
      totrii.setNNumero(nNumeroI);
      totrii.setNroSocialOcupada(nroSocialOcupadaI);
      totrii.setNroSocialDesocupada(nroSocialDesocupadaI);
      totrii.setNroDomesticaOcupada(nroDomesticaOcupadaI);
      totrii.setNroDomesticaDesocupada(nroDomesticaDesocupadaI);
      totrii.setNroComercialOcupada(nroComercialOcupadaI);
      totrii.setNroComercialDesocupada(nroComercialDesocupadaI);
      totrii.setNroIndustrialOcupada(nroIndustrialOcupadaI);
      totrii.setNroIndustrialDesocupada(nroIndustrialDesocupadaI);
      totrii.setNroEstatalOcupada(nroEstatalOcupadaI);
      totrii.setNroEstatalDesocupada(nroEstatalDesocupadaI);
      totrii.setIdEstadoAbastecimientoInspeccionT(idEstadoAbastecimientoInspeccionTI);
      totrii.setPersonaPresenteNombres(personaPresenteNombresI);
      totrii.setPersonaPresenteDni(personaPresenteDniI);
      totrii.setIdPersonaPresenteTipoT(idPersonaPresenteTipoTI);
      totrii.setPersonaPresenteFlagEsReclamante(personaPresenteFlagEsReclamanteI);
      totrii.setPersonaPresenteObservaciones(personaPresenteObservacionesI);
      totrii.setFlagFugasNovisibles(flagFugaNoVisibleI);
      totrii.setFlagFugasVisibles(flagFugaVisibleI);
      totrii.setFlagInspeccionInternaRealizada(flagInspeccionInternaRealizada);
      totrii.setNumActa(numActaInspeccionInterna);

      List<TO_TbReclamoInspeccionInternaInstalaciones> instalaciones =
          new ArrayList<TO_TbReclamoInspeccionInternaInstalaciones>();
      JSONArray fromObject = JSONArray.fromObject(totalInstalaccionesInternasI);
      int idTipo = 1;
      for (Iterator tipo = fromObject.iterator(); tipo.hasNext();) {
        JSONArray array = JSONArray.fromObject(tipo.next());
        int idEstado = 1;
        for (Iterator estado = array.iterator(); estado.hasNext();) {
          Integer cantidad = (Integer) estado.next();
          TO_TbReclamoInspeccionInternaInstalaciones triii =
              new TO_TbReclamoInspeccionInternaInstalaciones();
          triii.setIdTipoInstalacionT(String.valueOf(idTipo));
          triii.setIdTipoEstadoInstalacionT(String.valueOf(idEstado));
          triii.setCantidad(cantidad);
          instalaciones.add(triii);
          idEstado++;
        }
        idTipo++;
      }
      totrii.setInstalaciones(instalaciones);
      totrii.setObservacionInstalaciones(observacionInstalacionesI);

      TO_TbReclamoInspeccionExterna totrie = new TO_TbReclamoInspeccionExterna();
      totrie.setFecha(new Fecha(fechaE).getDate());
      totrie.setHoraInicio(Fecha.getTimeFromHourString(horaInicioE));
      totrie.setHoraFin(Fecha.getTimeFromHourString(horaFinE));
      totrie.setIdMedidor(idMedidorE);
      totrie.setIdDiametroT(diametroMedidorE);
      totrie.setMedidorLectura(medidorUltimaLecturaE);
      totrie.setFlagFunciona(flagFuncionaE);
      totrie.setFlagFugaEnCaja(flagFugaEnCajaE);
      totrie.setIdTipoFugaCajaMedidorT(idTipoFugaCajaMedidorTE);
      totrie.setIdUbicacionCajaAguaT(idUbicacionCajaAguaTE);
      totrie.setObservacionesMedidor(observacionesMedidorE);
      totrie.setIdEstadoSuministroInspeccionT(idEstadoSuministroInspeccionTE);
      totrie.setIdTipoAbastecimientoInspeccionT(idTipoAbastecimientoInspeccionTE);
      totrie.setNumeroHorasServicio(numeroHorasServicioE);
      totrie.setObservacionesSuministro(observacionesSuministro);
      totrie.setPersonaPresenteNombres(personaPresenteNombresE);
      totrie.setPersonaPresenteDni(personaPresenteDniE);
      totrie.setIdPersonaPresenteTipoT(idPersonaPresenteTipoTE);
      totrie.setPersonaPresenteFlagEsReclamante(personaPresenteFlagEsReclamanteE);
      totrie.setPersonaPresenteObservaciones(personaPresenteObservacionesE);
      totrie.setFlagFugaVisible(flagFugaVisibleE);
      totrie.setFlagFugaNoVisible(flagFugaNoVisibleE);
      totrie.setFlagPresionNormal(presionNormalE);
      totrie.setFlagConexionClandestina(conexionClandestinaE);
      totrie.setNumeroPisos(nroPisosE);
      totrie.setFlagInspeccionExternaRealizada(flagInspeccionExternaRealizada);
      totrie.setNumActa(numActaInspeccionExterna);
      totrie.setFechaHoraInicioAtencion(fechaHoraInicioAtencion);

      switch (tipoBusqueda) {
        case 1:
          totrii.setIdReclamo(numDocumento);
          break;

        case 2:
          totrii.setIdCorrRecursoReconsideracion(numDocumento);
          break;

      }

      boolean guardarInspeccionInternaExterna =
          delegateReclamos.guardarInspeccionInternaExterna(tipoBusqueda, totrii, totrie);
      if (guardarInspeccionInternaExterna) {
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("SE GUARDO INSPECCI&Oacute;N INTERNA Y EXTERNA SATISFACTORIAMENTE");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("NO SE PUDO GUARDAR INSPECCI&Oacute;N INTERNA Y EXTERNA");
      }

    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(
      value = "buscarDatosRecursoApelacionParaSolicitudAplicacionDesdeResolucionSUNASS.htm")
  public @ResponseBody String buscarDatosRecursoApelacionParaSolicitudAplicacion(
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String anio = Util_Request.getString(request, "anio");
      String numResolucionSunass = Util_Request.getString(request, "numResolucionSunass");
      ReclamoParaApelacion reclamoParaApelacion = delegateReclamos
          .buscarDatosRecursoApelacionDesdeResolucionSUNASS(numResolucionSunass, anio);
      if (reclamoParaApelacion != null) {
        respuesta.setData(JSONSerializer.toJSON(reclamoParaApelacion).toString());
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("DATOS DE RECURSO DE APELACI&Oacute;N ENCONTRADOS");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("NO SE ENCONTRARON DATOS DE RECURSO DE APELACI&Oacute;N");
      }

    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarRecursoApelacionParaSolicitudAplicacion.htm --------- " + ec.getMessage(),
          ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarDatosReclamoParaRegistrarActaExtrajudicial.htm")
  public @ResponseBody String buscarDatosReclamoParaRegistrarActaExtrajudicial(
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numReclamo = Util_Request.getLong(request, "numReclamo");
      ReclamoParaActaExtrajudicial reclamoParaActaExtrajudicial =
          delegateReclamos.buscarDatosReclamoParaRegistrarActaExtrajudicial(numReclamo);
      respuesta.setData(JSONSerializer.toJSON(reclamoParaActaExtrajudicial).toString());
      respuesta.setMensaje("RECLAMO ENCONTRADO");
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDatosReclamoParaActaExtrajudicial.htm --------- " + ec.getMessage());
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "guardarSolicitudAplicacion.htm")
  public @ResponseBody String guardaSolicitudAplicacion(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    JSONObject jsono = new JSONObject();
    String mensaje = null;
    try {
      String numResolucionSunass = Util_Request.getString(request, "numResolucionSunass");
      String anioResolucionSunass = Util_Request.getString(request, "anioResolucionSunass");
      Boolean promedioFlagEstablecer = Util_Request.getBoolean(request, "establecePromedio");
      Integer promedioCantidad = Util_Request.getInt(request, "metrosCubicos");
      Integer promedioDuracion = Util_Request.getInt(request, "periodosFacturacion");
      String contenido = Util_Request.getString(request, "contenido");
      Date fechaHoraInicioAtencion = Util_Request.getDateFormato(request, "fechaHoraInicioAtencion",
          Fecha.DATE_FORMAT_NOW_MSEC);
      JSONArray recibosSeleccionados = JSONArray.fromObject(request.getParameter("listaRecibos"));
      List<TO_ReciboFacturacionParaSolicitudAplicacion> listaRecibosFacturacionParaSolicitudAplicacion =
          obtenerTO_ReciboFacturacionParaSolicitudAplicacion(recibosSeleccionados);
      TO_TbSolicitudAplicacion totsa = new TO_TbSolicitudAplicacion();
      totsa.setNumResolucionSunass(numResolucionSunass);
      totsa.setAnioResolucionSunass(anioResolucionSunass);
      totsa.setPromedioCantidad(promedioCantidad);
      totsa.setPromedioDuracion(promedioDuracion);
      totsa.setPromedioFlagEstablecer(promedioFlagEstablecer);
      totsa.setContenido(contenido);
      totsa.setListaRecibosFacturacionParaSolicitudAplicacion(
          listaRecibosFacturacionParaSolicitudAplicacion);
      totsa.setFechaHoraInicioAtencion(fechaHoraInicioAtencion);
      Long idCorrTbSolicitudAplicacion = delegateReclamos.guardarTbSolicitudAplicacion(totsa);
      if (idCorrTbSolicitudAplicacion != null) {
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("SE REGISTRÓ CORRECTAMENTE LA SOLICITUD DE APLICACIÓN Nro "
            + idCorrTbSolicitudAplicacion);
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("NO SE PUDO GUARDAR SOLICITUD DE APLICACI&Oacute;N.");
      }

    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("guardaSolicitudAplicacion.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarConvenio_BSC.htm")
  public @ResponseBody String buscarSuministro__BSU(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta rpta = new TO_Respuesta();
    try {
      Long numInscripcion = Long.parseLong(request.getParameter("numInscripcion") == null ? "0"
          : request.getParameter("numInscripcion"));
      String direccionSuministro = request.getParameter("direccionSuministro");
      String nombreUsuarioSuministro = request.getParameter("nombreUsuarioSuministro");
      String tipoDocumento = Util_Request.getString(request, "tipoDocumento");
      String numeroDocumento = Util_Request.getString(request, "numeroDocumento");
      Integer tipo_busq = Util_Request.getInt(request, "tipo_busq");
      Boolean anulados = Util_Request.getBoolean(request, "anulados");
      if (anulados == null) {
        anulados = true;
      }

      List<mac_TableBeanBinding_buscarConvenio> listaConvenioPorSuministro = null;
      JSONObject resp = new JSONObject();
      int numRegistrosDevolver = 100;
      int pagina = 0;
      int inicioPaginaActual = pagina * numRegistrosDevolver;

      if (tipo_busq == 1) {
        TbSuministro tbSuministro = delegateCatastro.buscarSuministro_E(numInscripcion);
        if (tbSuministro != null) {
          if (anulados == false && !tbSuministro.getHabilitado()) {
            throw new ExceptionComercial("SUMINISTRO SE ENCUENTRA ANULADO");
          }
          listaConvenioPorSuministro = delegateMAC.buscarConvenioNumIncripcionPaginado(
              numInscripcion, numRegistrosDevolver, inicioPaginaActual);
          resp.put("isMax", false);
          resp.put("lista", listaConvenioPorSuministro);
          if (listaConvenioPorSuministro != null && !(listaConvenioPorSuministro.isEmpty())) {
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE ENCONTRARON " + listaConvenioPorSuministro.size() + " CONVENIO(S)");
          } else {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("SUMINISTRO NO TIENE CONVENIOS");
          }

          rpta.setData(resp.toString());
        } else {
          rpta.setId(TO_Respuesta.FRACASO);
          rpta.setMensaje("NO SE ENCONTR&Oacute; SUMINISTRO");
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

        List<mac_TableBeanBinding_buscarConvenio> listaAvanzada =
            delegateMAC.buscarConvenioNombreDireccionPaginado(nombreUsuarioSuministro,
                direccionSuministro, numRegistrosDevolver, inicioPaginaActual);
        if (listaAvanzada != null && !(listaAvanzada.isEmpty())) {
          resp.put("isMax", false);
          resp.put("lista", listaAvanzada);
          rpta.setId(TO_Respuesta.EXITO);
          rpta.setMensaje("SE ENCONTRARON " + listaAvanzada.size() + " CONVENIO(S)");
          rpta.setData(resp.toString());
        } else {
          rpta.setId(TO_Respuesta.FRACASO);
          rpta.setMensaje("NO SE ENCONTRARON CONVENIOS QUE COINCIDAN CON LA BUSQUEDA");
        }
      }
      if (tipo_busq == 4) {
        String msjFracaso = "";
        if (tipoDocumento.compareToIgnoreCase(Parametro.IdTipoDocumentoT_DNI.getVal()) == 0) {
          if (numeroDocumento.length() != Parametro.cantidadDigitos_DNI.getInt()) {
            msjFracaso = "EL DOCUMENTO DEL CLIENTE DEBE TENER "
                + Parametro.cantidadDigitos_DNI.getInt() + " CARACTERES";
          }
        } else if (tipoDocumento
            .compareToIgnoreCase(Parametro.IdTipoDocumentoT_RUC.getVal()) == 0) {
          if (numeroDocumento.length() != Parametro.cantidadDigitos_RUC.getInt()) {
            msjFracaso = "EL DOCUMENTO DEL CLIENTE DEBE TENER "
                + Parametro.cantidadDigitos_RUC.getInt() + " CARACTERES";
          }
        }
        if (msjFracaso.trim().length() == 0) {
          List<mac_TableBeanBinding_buscarConvenio> listaConveniosXNumDocumentoTitularSuministro =
              delegateMAC.buscarConvenioNumeroDocumentoTitularSuministroPaginado(tipoDocumento,
                  numeroDocumento, numRegistrosDevolver, inicioPaginaActual);
          if (listaConveniosXNumDocumentoTitularSuministro != null
              && !(listaConveniosXNumDocumentoTitularSuministro.isEmpty())) {
            resp.put("isMax", false);
            resp.put("lista", listaConveniosXNumDocumentoTitularSuministro);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE ENCONTRARON " + listaConveniosXNumDocumentoTitularSuministro.size()
                + " CONVENIO(S)");
            rpta.setData(resp.toString());
          } else {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("NO SE ENCONTRARON CONVENIOS QUE COINCIDAN CON LA BUSQUEDA");
          }
        } else {
          rpta.setId(TO_Respuesta.FRACASO);
          rpta.setMensaje(msjFracaso);
        }
      }

    } catch (ExceptionComercial e) {
      rpta.setId(TO_Respuesta.FRACASO);
      rpta.setMensaje(e.toString());
      verlog.warn("buscarConvenio_BSC.htm --------", e);
    } catch (Exception e) {
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje("EXCEPTION: " + e.toString());
      verlog.warn("buscarConvenio_BSC.htm --------", e);
    } finally {
      return JSONSerializer.toJSON(rpta).toString();
    }
  }

  @RequestMapping(value = "buscarColateralCRC_MAC.htm")
  public @ResponseBody String buscarColateralCRC_MAC(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta rpta = new TO_Respuesta();
    try {
      Integer opcBusqueda = Util_Request.getInt(request, "opcBusqueda");
      String numRecibo = Util_Request.getString(request, "numRecibo");
      Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
      String idTipoDoc = Util_Request.getString(request, "idTipoDoc");
      String numDoc = Util_Request.getString(request, "numDoc");
      List<TO_ReciboColateral> listReciboColateral = delegateMAC
          .buscarColateralCRC__MAC(opcBusqueda, numRecibo, numSolicitud, idTipoDoc, numDoc);
      if (listReciboColateral != null && !(listReciboColateral.isEmpty())) {
        rpta.setData(JSONSerializer.toJSON(listReciboColateral).toString());
        rpta.setId(TO_Respuesta.EXITO);
        rpta.setMensaje(
            "SE ENCONTRARON " + listReciboColateral.size() + " RECIBO(S) COLATERAL(ES)");
      } else {
        rpta.setId(TO_Respuesta.FRACASO);
        rpta.setMensaje("NO SE ENCONTRARON RECIBOS COLATERALES QUE COINCIDAN CON LA BUSQUEDA");
      }
    } catch (ExceptionComercial e) {
      rpta.setId(TO_Respuesta.FRACASO);
      rpta.setMensaje(e.toString());
      verlog.warn("buscarColateralCRC__MAC.htm --------", e);
    } catch (Exception e) {
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje("EXCEPTION: " + e.toString());
      verlog.warn("buscarColateralCRC__MAC.htm --------", e);
    } finally {
      return JSONSerializer.toJSON(rpta).toString();
    }
  }

  @RequestMapping(value = "detalleVMA.htm")
  public @ResponseBody String detalleVMA(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta rpta = new TO_Respuesta();
    try {

      Long num_inscripcion = Util_Request.getLong(request, "num_inscripcion");
      TO_DesagueIndustrialInspeccion obj = delegateMAC.detalleVMAImporteFacturado(num_inscripcion);
      if (obj != null) {
        rpta.setData(JSONSerializer.toJSON(obj).toString());
        rpta.setId(TO_Respuesta.EXITO);
        rpta.setMensaje("");
      } else {
        rpta.setId(TO_Respuesta.FRACASO);
        rpta.setMensaje("");
      }
    } catch (ExceptionComercial e) {
      rpta.setId(TO_Respuesta.FRACASO);
      rpta.setMensaje(e.toString());
      verlog.warn("detalleVMA.htm --------", e);
    } catch (Exception e) {
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje("EXCEPTION: " + e.toString());
      verlog.warn("detalleVMA.htm --------", e);
    } finally {
      return JSONSerializer.toJSON(rpta).toString();
    }
  }

  @RequestMapping(value = "buscarNotaCNP_MAC.htm")
  public @ResponseBody String buscarNotaCNP__MAC(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta rpta = new TO_Respuesta();
    try {
      Integer opcBusqueda = Util_Request.getInt(request, "opcBusqueda");
      String numNota = Util_Request.getString(request, "numNota");
      Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
      String idTipoDoc = Util_Request.getString(request, "idTipoDoc");
      String numDoc = Util_Request.getString(request, "numDoc");
      List<TO_Nota> listNotas =
          delegateMAC.buscarNotaCNP__MAC(opcBusqueda, numNota, numSolicitud, idTipoDoc, numDoc);
      if (listNotas != null && !(listNotas.isEmpty())) {
        rpta.setData(JSONSerializer.toJSON(listNotas).toString());
        rpta.setId(TO_Respuesta.EXITO);
        rpta.setMensaje("SE ENCONTRARON " + listNotas.size() + " NOTA(S)");
      } else {
        rpta.setId(TO_Respuesta.FRACASO);
        rpta.setMensaje("NO SE ENCONTRARON NOTAS QUE COINCIDAN CON LA BUSQUEDA");
      }
    } catch (ExceptionComercial e) {
      rpta.setId(TO_Respuesta.FRACASO);
      rpta.setMensaje(e.toString());
      verlog.warn("buscarNotaCNP_MAC.htm --------", e);
    } catch (Exception e) {
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje("EXCEPTION: " + e.toString());
      verlog.warn("buscarNotaCNP_MAC.htm --------", e);
    } finally {
      return JSONSerializer.toJSON(rpta).toString();
    }
  }

  @RequestMapping(value = "buscarRecuperoMasivoProvinciaDistritoCiclo.htm")
  public @ResponseBody String buscarRecuperoMasivoProvinciaDistritoCiclo(
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      int idProvincia = Util_Request.getInt(request, "idProvincia");
      int idDistrito = Util_Request.getInt(request, "idDistrito");
      int idCiclo = Util_Request.getInt(request, "idCiclo");
      List<RecuperoMasivoVentaAgua> listaRecuperosMasivo =
          delegateMAC.buscarListaRecuperosMasivoPendientes(idProvincia, idDistrito, idCiclo);
      if (listaRecuperosMasivo != null && listaRecuperosMasivo.size() > 0) {
        respuesta.setData(JSONSerializer.toJSON(listaRecuperosMasivo).toString());
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("SE ENCONTR&Oacute; " + listaRecuperosMasivo.size()
            + " SUMINISTRO(S) PARA HACER RECUPERO");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("NO SE ENCONTR&Oacute; SUMINISTRO(S) CON RECUPEROS PENDIENTES");
      }

    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarRecuperoMasivoProvinciaDistritoCiclo.htm --------- " + ec.getMessage(),
          ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("OCURRIÓ UN ERROR AL BUSCAR");
      verlog.warn("buscarRecuperoMasivoProvinciaDistritoCiclo.htm", ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarDataCompraVentaAguaRecuperoXSuministro.htm")
  public @ResponseBody String buscarDataCompraVentaAguaRecuperoXSuministro(
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numInscripcion = Util_Request.getLong(request, "numSuministro");
      List<RecuperoVentaAgua> listaRecuperoVentaAgua = null;

      listaRecuperoVentaAgua =
          delegateMAC.buscarDataCompraVentaAguaRecuperoXSuministro(numInscripcion);

      if (listaRecuperoVentaAgua != null && !listaRecuperoVentaAgua.isEmpty()) {
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setData(JSONSerializer.toJSON(listaRecuperoVentaAgua).toString());
        respuesta.setMensaje("SUMINISTRO " + numInscripcion + " TIENE "
            + listaRecuperoVentaAgua.size() + " RECUPERO(S) PENDIENTE(S)");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("SUMINISTRO SIN RECUPEROS PENDIENTES");
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDataCompraVentaAguaRecupero.htm --------- " + ec.getMessage(), ec);
    } catch (Exception re) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(re.toString());
      verlog.warn(re.getMessage(), re);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "ejecutarRecuperoMasivo.htm")
  public @ResponseBody String ejecutarRecuperoMasivo(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String[] listaSuministrosRequest = request.getParameterValues("listaSuministros[]");

      List<Long> listSuministros = new ArrayList<Long>();
      for (String string : listaSuministrosRequest) {
        listSuministros.add(Long.parseLong(string));
      }
      delegateMAC.ejecutarRecuperoMasivo(listSuministros);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE REGISTRO EL RECUPERO MASIVO SATISFACTORIAMENTE");
      respuesta.setData("");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("ejecutarRecuperoMasivo.htm --------- " + ec.getMessage(), ec);
    } catch (Exception re) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(re.toString());
      verlog.warn(re.getMessage(), re);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "registrarActaExtrajudicial.htm")
  public @ResponseBody String registrarActaExtrajudicial(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {

      Long numReclamo = Util_Request.getLong(request, "numReclamo");
      String acuerdo = Util_Request.getString(request, "acuerdo");
      Boolean flagAcuerdo = Util_Request.getBoolean(request, "flagAcuerdo");
      Boolean flagDesistimiento = Util_Request.getBoolean(request, "flagDesistimiento");
      Integer idProvincia = Util_Request.getInt(request, "idProvincia");
      Integer idDistrito = Util_Request.getInt(request, "idDistrito");
      String idTipoDocumentoRepresentante =
          Util_Request.getString(request, "idTipoDocumentoRepresentante");
      String idRepresentante = Util_Request.getString(request, "idRepresentante");
      String nombreRepresentante = Util_Request.getString(request, "nombreRepresentante");
      String desistimiento = Util_Request.getString(request, "desistimiento");
      Date fechaProceso = Calendar.getInstance().getTime();
      int anio = new Fecha(fechaProceso).getAnio();
      String idUsuario = servicioUsuario.getDniUsuario();
      String nombreUsuario = servicioUsuario.getUsuarioLogueado();

      TbReclamoActaExtrajudicial tbReclamoActaExtrajudicial = new TbReclamoActaExtrajudicial();
      tbReclamoActaExtrajudicial.setAcuerdo(acuerdo);
      tbReclamoActaExtrajudicial.setAnio(anio);
      tbReclamoActaExtrajudicial.setFechaProceso(fechaProceso);
      tbReclamoActaExtrajudicial.setTbReclamo(new TbReclamo(numReclamo));
      tbReclamoActaExtrajudicial.setIdUsuario(idUsuario);
      tbReclamoActaExtrajudicial.setNombreUsuario(nombreUsuario);
      tbReclamoActaExtrajudicial
          .setIdCorrLocalidad(servicioUsuario.getIdLocalidad(idProvincia, idDistrito));
      tbReclamoActaExtrajudicial.setDescripcionLocalidad(
          servicioUsuario.getDescripcionLocalidad(idProvincia, idDistrito));
      tbReclamoActaExtrajudicial.setFlagDesistimiento(flagDesistimiento);
      // if(!flagAcuerdo){
      tbReclamoActaExtrajudicial.setIdTipoDocumentoRepresentante(idTipoDocumentoRepresentante);
      tbReclamoActaExtrajudicial.setIdRepresentante(idRepresentante);
      tbReclamoActaExtrajudicial.setNombreRepresentante(nombreRepresentante);
      tbReclamoActaExtrajudicial.setDesistimiento(desistimiento);
      // }
      Long numReclamoActaExtrajudicial =
          delegateReclamos.registrarActaExtrajudicial(tbReclamoActaExtrajudicial);
      respuesta.setData("" + numReclamoActaExtrajudicial);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje(
          "SE GUARDADO CORRECTAMENTE ACTA EXTRAJUDICIAL Nro " + numReclamoActaExtrajudicial);

    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("guardaActaExtrajudicial.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "generarActaExtrajudicial.htm")
  public @ResponseBody String generarActaExtrajudicial(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    try {
      Long num_acta_extrajudicial = Util_Request.getLong(req, "numActaExtrajudicial");
      Boolean duplicado = Util_Request.getBoolean(req, "duplicado");
      Map parametros = new HashMap();
      parametros.put("num_acta_extrajudicial", num_acta_extrajudicial);
      parametros.put("duplicado", duplicado);
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      visualizarReporteWeb("pdf", parametros, "Rep_Mac_Acta_Extrajudicial", req, res,
          "ACTA EXTRAJUDICIAL Nro" + num_acta_extrajudicial);
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
    return "#";
  }

  @RequestMapping(value = "buscarCartaRoturaPavimento.htm")
  public @ResponseBody String buscarCartaRoturaPavimento(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long corrCartaMunicipalidadRoturaPavimento =
          Util_Request.getLong(request, "corrCartaMunicipalidadRoturaPavimento");
      int cartaAnio = Util_Request.getInt(request, "cartaAnio");
      Long idCorrZonal = Util_Request.getLong(request, "idCorrZonal");
      TO_CartaRoturaPavimento toCartaRoturaPavimento = null;

      toCartaRoturaPavimento = delegateMAC.buscarCartaRoturaPavimento(
          corrCartaMunicipalidadRoturaPavimento, cartaAnio, idCorrZonal);
      respuesta.setData(JSONSerializer.toJSON(toCartaRoturaPavimento).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE ENCONTR&Oacute; CARTA A LA MUNICIPALIDAD DE ROTURA DE PAVIMENTO Nro "
          + String.format("%04d", corrCartaMunicipalidadRoturaPavimento) + "-" + cartaAnio);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarCartaRoturaPavimento.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "registrarRespuestaRoturaPavimento.htm")
  public @ResponseBody String registrarRespuestaRoturaPavimento(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long corrCartaMunicipalidadRoturaPavimento =
          Util_Request.getLong(request, "corrCartaMunicipalidadRoturaPavimento");
      Long oficioNumero = Util_Request.getLong(request, "oficioNumero");
      Integer oficioAnio = Util_Request.getInt(request, "oficioAnio");
      Boolean flagAutorizaRoturaPavimento =
          Util_Request.getBoolean(request, "flagAutorizaRoturaPavimento");
      String documentoMunicipalidadRoturaPavimento =
          Util_Request.getString(request, "documentoMunicipalidadRoturaPavimento");
      Date fechaDocumentoMunicipalidad =
          Util_Request.getDate(request, "fechaDocumentoMunicipalidad");
      String observacion = Util_Request.getString(request, "observacion");
      delegateMAC.registrarRespuestaRoturaPavimento(corrCartaMunicipalidadRoturaPavimento,
          oficioNumero, oficioAnio, flagAutorizaRoturaPavimento,
          documentoMunicipalidadRoturaPavimento, fechaDocumentoMunicipalidad, observacion);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("LA MUNICIPALIDAD "
          + (flagAutorizaRoturaPavimento ? "AUTORIZ&Oacute;" : "NO AUTORIZ&Oacute;")
          + " LA ROTURA DE PAVIMENTO A LA CARTA Nro "
          + String.format("%04d", corrCartaMunicipalidadRoturaPavimento) + "-" + oficioAnio);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("registrarRespuestaRoturaPavimento.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarSuministroParaEmitirCarta.htm")
  public @ResponseBody String buscarHistoricoCortesReaperturasSuministro_CHCR_Cob(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta rpta = new TO_Respuesta();
    try {
      Long numInscripcion = Util_Request.getLong(request, "numSuministro");
      Long idModeloCartaUsuario = Util_Request.getLong(request, "idModeloCartaUsuario");
      Integer idProvinciaSeleccionado = Util_Request.getInt(request, "idProvinciaSeleccionado");
      Integer idDistritoSeleccionado = Util_Request.getInt(request, "idDistritoSeleccionado");
      TbSuministro tbSuministro = null;
      TbCliente cliente = null;
      TO_CartaUsuarioParametros tO_CartaUsuarioParametros = null;
      JSONObject objeto = new JSONObject();
      tbSuministro = this.delegateCatastro.consultarSuministro(numInscripcion);
      if (tbSuministro != null) {
        servicioUsuario.verificarProvDistSeleccionado(tbSuministro.getIdProvincia(),
            tbSuministro.getIdDistrito(), idProvinciaSeleccionado, idDistritoSeleccionado);
        cliente = delegateCatastro.buscarPropietario(numInscripcion);
        tO_CartaUsuarioParametros = this.delegateReclamos
            .obtenerParametrosCartaUsuario(numInscripcion, idModeloCartaUsuario);
        rpta.setId(TO_Respuesta.EXITO);
        rpta.setMensaje("SUMINISTRO ENCONTRADO");
        objeto.put("miTOCartaUsuarioParametros",
            JSONSerializer
                .toJSON(Utiles_Convert_Entidad_TO.convierteSuministroParaRedactarCartaATO(cliente,
                    tbSuministro, tO_CartaUsuarioParametros))
                .toString());
        rpta.setData(JSONSerializer.toJSON(objeto.toString()).toString());
      }
    } catch (ExceptionComercial e) {
      rpta.setId(TO_Respuesta.FRACASO);
      rpta.setMensaje(e.getMessage());
    } catch (Exception e) {
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje("EXCEPTION: " + e.toString());
      verlog.warn("buscarSuministrosConImpedimento_CSIP_Cas.htm --------", e);
    }
    return JSONSerializer.toJSON(rpta).toString();
  }

  @RequestMapping(value = "registrarCartaUsuario.htm")
  public @ResponseBody String registrarCartaUsuario(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String nombreDestinatario = Util_Request.getString(request, "nombreDestinatario");
      String direccionDestino = Util_Request.getString(request, "direccionDestino");
      String asuntoCarta = Util_Request.getString(request, "asuntoCarta");
      String referenciaCarta = Util_Request.getString(request, "referenciaCarta");
      String cuerpoCarta = Util_Request.getString(request, "cuerpoCarta");
      Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      Integer idProvincia = Util_Request.getInt(request, "idProvincia");
      Integer idDistrito = Util_Request.getInt(request, "idDistrito");
      Long idModeloCartaUsuario = Util_Request.getLong(request, "idModeloCartaUsuario");

      TO_CartaUsuarioParametros tO_CartaUsuarioParametros = null;
      TbZonalCartas tbZonalCartas = null;
      tbZonalCartas = new TbZonalCartas();
      tbZonalCartas.setAsuntoCarta(asuntoCarta);
      tbZonalCartas.setCuerpoCarta(cuerpoCarta);
      tbZonalCartas.setDireccionDestinoCarta(direccionDestino);
      tbZonalCartas.setNombreUsuarioDestino(nombreDestinatario);
      tbZonalCartas.setReferenciaCarta(referenciaCarta);
      tbZonalCartas.setNumInscripcion(numInscripcion);
      tbZonalCartas.setIdProvincia(idProvincia);
      tbZonalCartas.setIdDistrito(idDistrito);
      tbZonalCartas.setIdUsuarioRegistro(serviUsuario.getDniUsuario());
      tbZonalCartas.setNombreUsuarioRegistro(serviUsuario.getUsuarioLogueado());
      tbZonalCartas.setIdModeloCartaUsuario(idModeloCartaUsuario);
      tO_CartaUsuarioParametros = this.delegateReclamos.registraCartaUsuario(tbZonalCartas);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setData(JSONSerializer.toJSON(tO_CartaUsuarioParametros).toString());
      respuesta.setMensaje("SE HA REGISTRADO SATISFACTORIAMENTE");
    } catch (RuntimeException ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn("registrarCartaUsuario.htm", ex);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn("registrarCartaUsuario.htm", ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "generarReporteCartaUsuario.htm")
  public @ResponseBody String generarReporteCartaUsuario(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    try {
      Long numCarta = Util_Request.getLong(req, "numCarta");
      TbZonalCartas tbZonalCartas = delegateReclamos.buscarTbZonalCartas(numCarta);
      if (tbZonalCartas == null) {
        throw new ExceptionComercial("NO EXISTE CARTA A USUARIO Nro " + numCarta);
      }
      Map parametros = new HashMap();
      parametros.put("v_id_corr_carta", numCarta);
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      visualizarReporteWeb("pdf", parametros, "Rep_Mac_CartaUsuario", req, res,
          "CARTA USUARIO Nro " + numCarta);// num_insc
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
    return "#";
  }

  @RequestMapping(value = "ctacte/{correlativo}.htm")
  public String obtenerCuentaCorrienteDetallado(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res, @PathVariable(value = "correlativo") Long correlativoCtaCte) {
    // verlog.info("obtenerCuentaCorrienteDetallado=" + correlativoCtaCte);
    modelo.put("detalle", delegateMAC.buscarDetalleCuentaCorriente(correlativoCtaCte));
    return "flujo/mac_cuenta_corriente_detallado";
  }

  public String obtenerInformacionRecaudacionByIdCtaCteDetalleWS(ModelMap modelo,
      HttpServletRequest req) {
    List<TbCuentaCorrienteDetalleAvanzado> listaTbCuentaCorrienteDetalleAvanzado =
        new ArrayList<TbCuentaCorrienteDetalleAvanzado>(1);
    try {
      Long correlativoCtaCte = Util_Request.getLong(req, "correlativoCtaCte");
      listaTbCuentaCorrienteDetalleAvanzado =
          delegateMAC.buscarDetalleCuentaCorriente(correlativoCtaCte);
    } catch (Exception e) {
      verlog.warn(
          "obtenerInformacionRecaudacionByIdCtaCteDetalleWS.htm --------- " + e.getMessage(), e);
    }
    return JSONSerializer
        .toJSON(listaTbCuentaCorrienteDetalleAvanzado, Utiles_Varios.obtenerDateSqlJsonConfig())
        .toString();
  }

  @RequestMapping(value = "cargarDetalleNota_x_idCorrTbNota.htm")
  public @ResponseBody String cargarDetalleNota_x_idCorrTbNota(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta rpta = new TO_Respuesta();
    try {
      Long idCorrTbNota = Util_Request.getLong(request, "idCorrTbNota");
      JSONArray data = new JSONArray();
      JSONObject objCabecera = new JSONObject();
      TbNota tbNota = delegateRecaudacion.buscarNotaXIdCorrTbNota(idCorrTbNota);
      TbReciboFacturacion reciboFacturacion = tbNota.getTbReciboFacturacion();
      if (tbNota.getIdTipoNota() != Parametro.IdTipoNotaT_PAGO.getInt()) {
        if (reciboFacturacion != null) {
          objCabecera.put("volumenAgua", reciboFacturacion.getVolumenAgua());
          objCabecera.put("volumenDesague", reciboFacturacion.getVolumenDesague());
          objCabecera.put("numeroReciboFacturacion",
              reciboFacturacion.getReccolSerie() + "-" + reciboFacturacion.getReccolCodigo() + "-"
                  + reciboFacturacion.getReccolVerificacion());
          objCabecera.put("periodoReciboFacturacion",
              Utiles_Fecha_Cliente
                  .getNombreMes(String.format("%02d", reciboFacturacion.getMesFacturacion())) + " "
                  + reciboFacturacion.getAnioFacturacion());
          Parametro param = Parametro.getTipoOrigenConsumo(reciboFacturacion.getIdOrigenConsumoT());
          if (param == null) {
            objCabecera.put("origenConsumo", "");
          } else {
            objCabecera.put("origenConsumo", param.getDescripcion());
          }
        } else {
          TbReciboColateral reciboColateral = tbNota.getTbReciboColateral();
          if (reciboColateral != null) {
            objCabecera.put("volumenAgua", "");
            objCabecera.put("volumenDesague", "");
            objCabecera.put("numeroReciboFacturacion",
                reciboColateral.getReccolSerie() + "-" + reciboColateral.getReccolCodigo() + "-"
                    + reciboColateral.getReccolVerificacion());
            Fecha fechaEmisionRC = new Fecha(reciboColateral.getFechaEmision());
            objCabecera.put("periodoReciboFacturacion",
                Utiles_Fecha_Cliente
                    .getNombreMes(String.format("%02d", fechaEmisionRC.getMes() + 1)) + " "
                    + fechaEmisionRC.getAnio());
            objCabecera.put("origenConsumo", "");
          }
        }
      }
      if (tbNota.getVolAguaFacturado() != null) {
        objCabecera.put("volumenAguaRebajado", tbNota.getVolAguaFacturado());
      } else {
        objCabecera.put("volumenAguaRebajado", "REBAJADO POR IMPORTES");
      }

      if (tbNota.getVolDesagueFacturado() != null) {
        objCabecera.put("volumenDesagueRebajado", tbNota.getVolDesagueFacturado());
      } else {
        objCabecera.put("volumenDesagueRebajado", "REBAJADO POR IMPORTES");
      }

      List<mac_TableBeanBinding_Detalle_Recibos_x_Suministro> lista =
          delegateMAC.buscarDetalleNota_Pojo(idCorrTbNota);
      for (mac_TableBeanBinding_Detalle_Recibos_x_Suministro obj : lista) {
        JSONObject jo = new JSONObject();
        jo.put("id_cargo",
            obj.getMac_TableBeanBinding_Detalle_Recibos_x_SuministroPK().getCod_concepto());
        jo.put("cargo", obj.getMac_TableBeanBinding_Detalle_Recibos_x_SuministroPK()
            .getDescripcion().toUpperCase());
        jo.put("monto", (obj.getNo_imponible() == null ? 0 : obj.getNo_imponible().doubleValue())
            + (obj.getPrecio() == null ? 0 : obj.getPrecio().doubleValue()));
        jo.put("imponible", obj.getPrecio() != null);
        jo.put("detalle", true);
        data.add(jo);
      }

      JSONObject jo = new JSONObject();
      jo.put("id_cargo", "");
      jo.put("cargo", "SUB-TOTAL");
      jo.put("monto", tbNota.getMontoPendiente());
      jo.put("imponible", false);
      jo.put("detalle", false);
      data.add(jo);
      JSONObject jo1 = new JSONObject();
      jo1.put("id_cargo", "");
      jo1.put("cargo", "IGV " + tbNota.getIgvUtilizado() + "%");
      jo1.put("monto", tbNota.getIgvCalculado());
      jo1.put("imponible", false);
      jo1.put("detalle", false);
      data.add(jo1);
      JSONObject jo2 = new JSONObject();
      jo2.put("id_cargo", "");
      jo2.put("cargo", "REDONDEO");
      jo2.put("monto", tbNota.getRedondeo());
      jo2.put("imponible", false);
      jo2.put("detalle", false);
      data.add(jo2);
      JSONObject jo3 = new JSONObject();
      jo3.put("id_cargo", "");
      jo3.put("cargo", "TOTAL");
      jo3.put("monto", tbNota.getTotalNota());
      jo3.put("imponible", false);
      jo3.put("detalle", false);
      data.add(jo3);

      objCabecera.put("detalleCargos", JSONSerializer.toJSON(data).toString());
      rpta.setId(TO_Respuesta.EXITO);
      rpta.setMensaje("NOTA ENCONTRADA");
      rpta.setData(JSONSerializer.toJSON(objCabecera).toString());
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje("EXCEPTION:" + e.toString());
    }
    return JSONSerializer.toJSON(rpta).toString();
  }

  @RequestMapping(value = "getListaReclamoProblemaPorTipo.htm")
  public @ResponseBody String getListaReclamoProblemaPorTipo(ModelMap modelo,
      HttpServletRequest request) {

    String idTipoReclamoProblema = request.getParameter("idTipoReclamoProblema");
    String idTipoReclamoProblemaAdicional = null;
    int reclamoProblema = Integer.parseInt(request.getParameter("reclamoProblema"));// 1: RECLAMO,
                                                                                    // 2: PROBLEMA
                                                                                    // 3: TODOS LOS
                                                                                    // RECLAMOS 4:
                                                                                    // TODOS LOS
                                                                                    // PROBLEMAS
    List<TbTipoReclamoProblema> listaTbTipoReclamoProblema = null;
    List<TO_TipoReclamoProblema> listaTbTipoReclamoProblemaConv = null;
    try {
      listaTbTipoReclamoProblema = delegateReclamos.getListaReclamoProblemaPorTipo(reclamoProblema,
          idTipoReclamoProblema, idTipoReclamoProblemaAdicional);
      listaTbTipoReclamoProblemaConv =
          Utiles_Convert_Entidad_TO.convierteTipoReclamoProblemaATO(listaTbTipoReclamoProblema);
    } catch (Exception ex) {
      verlog.error(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(listaTbTipoReclamoProblemaConv).toString();
  }

  @RequestMapping(value = "buscarCargosPorSuministro.htm")
  public @ResponseBody String buscarCargosPorSuministro(
      @RequestParam(required = false, defaultValue = "") Long numInscripcion,
      @RequestParam(required = false, defaultValue = "") String idEstCargoT,
      @RequestParam(required = false, defaultValue = "") Long idConcepto,
      @RequestParam(required = false, defaultValue = "") Boolean flagAnulados) {
    TO_Respuesta rpta = new TO_Respuesta();
    try {
      if (numInscripcion != null && idEstCargoT != null && flagAnulados != null) {
        List<CargosSuministro> lista = delegateMAC.buscarCargosPorSuministro(numInscripcion,
            idEstCargoT, idConcepto, flagAnulados);
        rpta.setId(TO_Respuesta.EXITO);
        rpta.setMensaje(
            "B&Uacute;SQUEDA EXITOSA. SE ENCONTRARON " + lista.size() + " RESULTADO(S)");
        rpta.setData(JSONSerializer.toJSON(lista).toString());
      } else {
        rpta.setId(TO_Respuesta.FRACASO);
        rpta.setMensaje("NO SE HA RECONOCIDO LOS PAR&Aacute;METROS DE B&Uacute;SQUEDA");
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

  @RequestMapping(value = "ImprimirHistoricoRefacturacion.htm")
  public @ResponseBody String ImprimirHistoricoRefacturacion(ModelMap modelo,
      HttpServletRequest req, HttpServletResponse res) {
    String cad = "";
    long numInscripcion = Util_Request.getLong(req, "numInscripcion");
    try {
      TbSuministro suministro = delegateCatastro.buscarSuministro(numInscripcion, true);
      if (suministro != null) {
        Map parametros = new HashMap();
        Fecha fmenor = new Fecha();
        Fecha fmayor = new Fecha();
        fmenor.getCalendar().add(Calendar.MONTH, -19);
        parametros.put("num_inscripcion", numInscripcion);
        parametros.put("anio1", fmenor.getAnio());
        parametros.put("mes1", fmenor.getMes() + 1);
        parametros.put("anio2", fmayor.getAnio());
        parametros.put("mes2", fmayor.getMes() + 1);
        parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        visualizarReporteWeb("pdf", parametros, "Rep_Mac_HistoricoRefacturacionPorSuministro", req,
            res, "HISTORICO DE REFACTURACIONES - SUMINISTRO:" + numInscripcion);
      } else {
        throw new RuntimeException("SUMINISTRO NO ENCONTRADO");
      }
    } catch (ExceptionComercial ex) {
      verlog.warn("ImprimirHistoricoRefacturacion.htm ------- " + ex.toString(), ex);
    } catch (Exception ex) {
      verlog.warn("ImprimirHistoricoRefacturacion.htm ------- " + ex.toString(), ex);
    } finally {
      return "#";
    }
  }

  @RequestMapping(value = "GenerarRep_Mac_Solitud_Servicios_Jasper.htm")
  public @ResponseBody String GenerarRep_Mac_Solitud_Servicios_Jasper(ModelMap modelo,
      HttpServletRequest req, HttpServletResponse res) {
    Long nro_solicitud = Long.parseLong(req.getParameter("nro_solicitud"));
    Integer numServicio = Util_Request.getInt(req, "numServicio");
    boolean duplicado =
        (req.getParameter("duplicado") == null) ? false : Util_Request.getBoolean(req, "duplicado");
    int tipo = Util_Request.getInt(req, "tipo");
    String mensaje = "";
    if (duplicado) {
      mensaje = "DUPLICADO ";
    }
    Map parametros = new HashMap();
    String nombreJasperReport = "";
    String tituloReporte = "";
    try {
      TbSolicitudServicio tbSolicitudServicio = delegateMAC.buscarSolicitudServicio(nro_solicitud);
      if (tipo == 1) {
        // if
        // (Parametro.IdEstadoAtencionSolicitudT_ESPERA_DOCUMENTOS.compare(tbSolicitudServicio.getIdEstadoAtencionT()))
        // {
        // nombreJasperReport = "Rep_Mac_Solicitud_Acceso_Servicio_Notificacion";
        // tituloReporte = "NOTIFICACIÓN DE DOCUMENTOS FALTANTES";
        // } else {
        nombreJasperReport = "Rep_Mac_Solicitud_Acceso_Servicio";
        tituloReporte = "SOLICITUD DE SERVICIOS Nro " + nro_solicitud;
        // }
        parametros.put("nro_solicitud", nro_solicitud);
        parametros.put("duplicado", duplicado);
        parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        visualizarReporteWeb("pdf", parametros, nombreJasperReport, req, res,
            mensaje + tituloReporte);
      } else { // Tipo 2, para solicitdues sin costo
        boolean solicitudTieneActividadColateral =
            delegateMAC.solicitudServiciosTieneActividadColateral(nro_solicitud);
        parametros.put("nro_solicitud", nro_solicitud);
        parametros.put("duplicado", duplicado);
        parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        parametros.put("id_provincia", tbSolicitudServicio.getIdProvincia());
        parametros.put("num_documento", nro_solicitud);
        parametros.put("tipo_documento", "3");
        /*
         * parametros.put("num_documento", numDocumento); parametros.put("tipo_documento",
         * tipoDocumento); parametros.put("duplicado", duplicado); parametros.put("SUBREPORT_DIR",
         * helper.Utiles_Recursos.getSUBREPORT_DIR());
         */

        tituloReporte = "SOLICITUD DE SERVICIOS Nro " + nro_solicitud;
        if (solicitudTieneActividadColateral) {
          nombreJasperReport = "Rep_Mac_Solicitud_Servicion_Principal";
        } else if (Parametro.SERVICIO_SolicitudVerificacionPosterior.getInteger()
            .equals(numServicio)) {
          System.out.println("SERVICIO_SolicitudVerificacionPosterior");
          // Rep_Mac_Solicitud_Verificacion_Posterior
          nombreJasperReport = "Rep_Mac_Solicitud_Verificacion_Posterior";
        } else {
          nombreJasperReport = "Rep_Mac_Solicitud_Servicion_Actividad_No_Colateral";
        }
        visualizarReporteWeb("pdf", parametros, nombreJasperReport, req, res,
            mensaje + tituloReporte);
      }

    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
    return "#";
  }

  // para programa de mantenimiento y obras de eps
  @Autowired
  private AdministrarProgramaMantenimientoObrasDAO administrarProgramaMantenimientoObrasDAO;

  // se deja de usar por la funcion que le sigue
  @RequestMapping(value = "obtenerProgramasDeMantenimientoyObrasByProvinciaDistrito.htm")
  public @ResponseBody String obtenerProgramasDeMantenimientoyObrasByProvinciaDistrito(
      ModelMap modelo, HttpServletRequest request) throws Exception {
    String idProvincia = Util_Request.getString(request, "idProvincia");
    String idDistrito = Util_Request.getString(request, "idDistrito");
    // List<TO_ProyectoConexiones> listaProyectos;
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      respuesta = administrarProgramaMantenimientoObrasDAO
          .obtenerProgramasDeMantenimientoyObrasByProvinciaDistrito(idProvincia, idDistrito);
      if (!respuesta.getData().equals("")) {
        respuesta.setMensaje("SE ENCONTRARON PROGRAMA DE MANTENIMIENTO Y OBRAS");
      } else {
        respuesta.setMensaje("PROVINCIA Y DISTRITO NO TIENE PROGRAMA DE MANTENIMIENTO Y OBRAS");
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setData("");
      }
    } catch (NoResultException e) {
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
    } catch (Exception ex) {
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn("obtenerProgramasDeMantenimientoyObrasByProvinciaDistrito.htm --------", ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "obtenerProgramasDeMantenimientoyObrasByProvinciaDistritoTipoEstado.htm")
  public @ResponseBody String obtenerProgramasDeMantenimientoyObrasByProvinciaDistritoTipoEstado(
      ModelMap modelo, HttpServletRequest request) throws Exception {
    String idProvincia = Util_Request.getString(request, "idProvincia");
    String idDistrito = Util_Request.getString(request, "idDistrito");
    String tipoPrograma = Util_Request.getString(request, "tipoPrograma");
    String estadoPrograma = Util_Request.getString(request, "estadoPrograma");
    String descripcionTipoPrograma = "";
    String descripcionEstadoPrograma = "";
    switch (Integer.parseInt(tipoPrograma)) {
      case 0:
        descripcionTipoPrograma = "MANTENIMIENTO Y/U OBRAS";
        break;
      case 1:
        descripcionTipoPrograma = "MANTENIMIENTO";
        break;
      case 2:
        descripcionTipoPrograma = "OBRAS";
        break;
    }
    switch (Integer.parseInt(estadoPrograma)) {
      case 0:
        descripcionEstadoPrograma = "EN PROCESO Y/O CONCLUIDO";
        break;
      case 1:
        descripcionEstadoPrograma = "EN PROCESO";
        break;
      case 2:
        descripcionEstadoPrograma = "CONCLUIDO";
        break;
    }
    // List<TO_ProyectoConexiones> listaProyectos;
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      respuesta = administrarProgramaMantenimientoObrasDAO
          .obtenerProgramasDeMantenimientoyObrasByProvinciaDistritoTipoEstado(idProvincia,
              idDistrito, tipoPrograma, estadoPrograma);
      if (!respuesta.getData().equals("")) {
        respuesta.setMensaje("SE ENCONTRARON PROGRAMAS DE: " + descripcionTipoPrograma
            + ", EN ESTADO: " + descripcionEstadoPrograma);
      } else {
        respuesta.setMensaje("PROVINCIA Y DISTRITO SELECCIONADOS NO TIENE PROGRAMAS DE: "
            + descripcionTipoPrograma + ", " + descripcionEstadoPrograma);
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setData("");
      }
    } catch (NoResultException e) {
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
    } catch (Exception ex) {
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn("obtenerProgramasDeMantenimientoyObrasByProvinciaDistrito.htm --------", ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "obtenerInformeTecnicoOperacional_OPE.htm")
  public @ResponseBody String buscarInformeTecnicoOperacional(
      @RequestParam(required = true, defaultValue = "") Long numReclamo) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      ca_TableBeanBinding_BuscarInformeTecnicoOperacional_ope informacionReclamo =
          delegateReclamos.buscarReclamoIto(numReclamo);
      respuesta.setId((informacionReclamo == null) ? TO_Respuesta.FRACASO : TO_Respuesta.EXITO);
      respuesta.setMensaje((informacionReclamo == null) ? "NO SE ENCONTRÓ RECLAMO Nro " + numReclamo
          : "SE ENCONTRÓ RECLAMO Nro " + informacionReclamo.getNumReclamo());
      JsonConfig x = new JsonConfig();
      JSON_Util.registrarValorPorDefecto(x, Long.class, null); // los valores null no pasen como
                                                               // cero
      JSON_Util.registrarValorPorDefecto(x, Integer.class, null); // los valores null no pasen como
                                                                  // cero
      respuesta.setData(JSONSerializer.toJSON(informacionReclamo, x).toString());
    } catch (ExceptionReclamos ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("obtenerInformeTecnicoOperacional_OPE.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn("Exception buscarReclamo.htm --------- " + ex.getMessage(), ex);

    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "registrarInformeTecnicoOperacional.htm")
  public @ResponseBody String registrarInformeTecnicoOperacional(ModelMap modelo,
      HttpServletRequest request) throws Exception {
    TO_Respuesta respuesta = new TO_Respuesta();
    String usuarioDni = "";
    try {
      Long idNumReclamo = Util_Request.getLong(request, "numReclamo");
      Boolean interrupcionAbastecimiento =
          Util_Request.getBoolean(request, "interrupcionAbastecimiento");
      Boolean reporteInterrupciones = Util_Request.getBoolean(request, "reporteInterrupciones");
      Boolean vpaZona = Util_Request.getBoolean(request, "vpaZona");
      Boolean vpaOperativo = Util_Request.getBoolean(request, "vpaOperativo");
      Boolean vpaPlanoCurvo = Util_Request.getBoolean(request, "vpaPlanoCurvo");
      String reportePresion = Util_Request.getString(request, "reportePresion");
      String observaciones = Util_Request.getString(request, "observaciones");
      String conclusiones = Util_Request.getString(request, "conclusiones");
      Date fechaInforme = Util_Request.getDate(request, "fechaInforme");
      Boolean edicion = Util_Request.getBoolean(request, "edicion");
      Long idCorrInformeTecAutorizacion =
          Util_Request.getLong(request, "idCorrInformeTecAutorizacion");
      Date fechaRegistro = new Fecha().getDate();
      String msje = null;
      TbInformeTecnicoOperacional informeTecnico = new TbInformeTecnicoOperacional();
      informeTecnico.setNumReclamo(idNumReclamo);
      informeTecnico.setFlagInterrupcionAbastecimiento(interrupcionAbastecimiento);
      informeTecnico.setFlagReporteInterrupciones(reporteInterrupciones);
      informeTecnico.setFlagVpaZona(vpaZona);
      informeTecnico.setFlagVpaOperativo(vpaOperativo);
      informeTecnico.setFlagVpaPlanoCurvo(vpaPlanoCurvo);
      informeTecnico.setReportePresion(reportePresion);
      informeTecnico.setObservaciones(observaciones);
      informeTecnico.setConclusiones(conclusiones);
      informeTecnico.setFechaRegistro(fechaRegistro);
      informeTecnico.setIdUsuarioRegistro(serviUsuario.getDniUsuario());
      informeTecnico.setFlagHabilitado(true);
      informeTecnico.setFechaInforme(fechaInforme);
      delegateReclamos.registrarInformeTecnico(informeTecnico, edicion);
      if (edicion) {
        msje = "SE ACTUALIZO SATISFACTORIAMENTE EL INFORME TÉCNICO OPERACIONAL Nro: "
            + informeTecnico.getIdCorrInformeTec();
      } else {
        msje = "SE REGISTRO SATISFACTORIAMENTE INFORME TÉCNICO OPERACIONAL Nro: "
            + informeTecnico.getIdCorrInformeTec();
      }
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje(msje);
      respuesta.setData(informeTecnico.getIdCorrInformeTec().toString());

    } catch (ConstraintViolationException ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje("error al registrar");

    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.getMessage());
      verlog.warn("registrarInformeTecnicoOperacional.htm", ex);
      verlog.warn("registrarInformeTecnicoOperacional.htm", ((SQLException) ex).getNextException());
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarInformeTecnicoOperacional.htm")
  public @ResponseBody String buscarInformeTecnicoOperacionalPorInforme(
      @RequestParam(required = true, defaultValue = "") Long idCorrInformeTec) {
    TO_Respuesta respuesta = new TO_Respuesta();
    TbInformeTecnicoOperacional informe = new TbInformeTecnicoOperacional();
    try {

      informe = delegateMAC.buscarInformeOperacional(idCorrInformeTec);
      if (informe != null) {
        JSONObject obj = new JSONObject();
        obj.put("idCorrReclamo", informe.getNumReclamo());
        obj.put("flagInterrupcionAbastecimiento", informe.getFlagInterrupcionAbastecimiento());
        obj.put("flagReporteInterrupciones", informe.getFlagReporteInterrupciones());
        obj.put("flagVpaZona", informe.getFlagVpaZona());
        obj.put("flagVpaOperativo", informe.getFlagVpaOperativo());
        obj.put("flagVpaPlanoCurvo", informe.getFlagVpaPlanoCurvo());
        obj.put("reportePresion", informe.getReportePresion());
        obj.put("conclusiones", informe.getConclusiones());
        obj.put("observaciones", informe.getObservaciones());
        obj.put("fechaInforme", informe.getFechaInforme().toString());
        obj.put("idUsuarioRegistro", informe.getIdUsuarioRegistro());
        TbUsuario user = new TbUsuario();
        user = servicioUsuario.getUsuario(informe.getIdUsuarioRegistro());
        String nombreUsuario =
            user.getApellidoPaterno() + " " + user.getApellidoMaterno() + " " + user.getNombres();
        obj.put("nombreUsuario", nombreUsuario);
        respuesta.setData(JSONSerializer.toJSON(obj.toString()).toString());
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("SE ENCONTRÓ INFORME TÉCNICO OPERACIONAL Nro " + idCorrInformeTec);
      } else {
        throw new ExceptionComercial(
            "EL INFORME TÉCNICO OPERACIONAL Nro " + idCorrInformeTec + " NO HA SIDO ENCONTRADO");
      }

    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn("Exception buscarReclamo.htm --------- " + ex.getMessage(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "autorizarEdicionInformeTecnicoOperacional.htm")
  public @ResponseBody String autorizarEdicionInformeTecnicoOperacional(ModelMap modelo,
      HttpServletRequest request) throws Exception {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long id_corr_informe_tec = Util_Request.getLong(request, "id_corr_informe_tec");
      Long idCorrReclamo = Util_Request.getLong(request, "idCorrReclamo");
      Boolean flagInterrupcionAbastecimiento =
          Util_Request.getBoolean(request, "flagInterrupcionAbastecimiento");
      Boolean flagReporteInterrupciones =
          Util_Request.getBoolean(request, "flagReporteInterrupciones");
      Boolean flagVpaZona = Util_Request.getBoolean(request, "flagVpaZona");
      Boolean flagVpaOperativo = Util_Request.getBoolean(request, "flagVpaOperativo");
      Boolean flagVpaPlanoCurvo = Util_Request.getBoolean(request, "flagVpaPlanoCurvo");
      String reportePresion = Util_Request.getString(request, "reportePresion");
      String conclusiones = Util_Request.getString(request, "conclusiones");
      String observaciones = Util_Request.getString(request, "observaciones");
      String fecha = Util_Request.getString(request, "fechaInforme");
      Date fechaInforme = new Date(fecha.replace("-", "/"));
      String idUsuarioEdicion = Util_Request.getString(request, "idUsuarioEdicion");
      String nombreUsuarioEdicion = Util_Request.getString(request, "nombreUsuarioEdicion");
      String observacionAutorizacion = Util_Request.getString(request, "observacionAutorizacion");
      TbInformeTecnicoOperacionalEdicionAutorizada tbInformeTecnicoOperacionalAutorizacion =
          new TbInformeTecnicoOperacionalEdicionAutorizada();
      tbInformeTecnicoOperacionalAutorizacion.setIdCorrInformeTec(id_corr_informe_tec);
      tbInformeTecnicoOperacionalAutorizacion.setNumReclamo(idCorrReclamo);
      tbInformeTecnicoOperacionalAutorizacion
          .setFlagInterrupcionAbastecimiento(flagInterrupcionAbastecimiento);
      tbInformeTecnicoOperacionalAutorizacion
          .setFlagReporteInterrupciones(flagReporteInterrupciones);
      tbInformeTecnicoOperacionalAutorizacion.setFlagVpaZona(flagVpaZona);
      tbInformeTecnicoOperacionalAutorizacion.setFlagVpaPlanoCurvo(flagVpaPlanoCurvo);
      tbInformeTecnicoOperacionalAutorizacion.setFlagVpaOperativo(flagVpaOperativo);
      tbInformeTecnicoOperacionalAutorizacion.setReportePresion(reportePresion);
      tbInformeTecnicoOperacionalAutorizacion.setConclusiones(conclusiones);
      tbInformeTecnicoOperacionalAutorizacion.setObservaciones(observaciones);
      tbInformeTecnicoOperacionalAutorizacion.setFechaInforme(fechaInforme);
      tbInformeTecnicoOperacionalAutorizacion.setIdUsuarioEdicion(idUsuarioEdicion);
      tbInformeTecnicoOperacionalAutorizacion.setNombreUsuarioEdicion(nombreUsuarioEdicion);
      tbInformeTecnicoOperacionalAutorizacion.setObservacionDeAutorizacion(observacionAutorizacion);
      tbInformeTecnicoOperacionalAutorizacion
          .setFechaAutorizacion(Calendar.getInstance().getTime());
      tbInformeTecnicoOperacionalAutorizacion
          .setIdUsuarioAutorizacion(servicioUsuario.getDniUsuario());
      tbInformeTecnicoOperacionalAutorizacion
          .setNombreUsuarioAutorizacion(servicioUsuario.getUsuarioLogueado());

      TbInformeTecnicoOperacional informe = new TbInformeTecnicoOperacional();
      informe = delegateMAC.buscarInformeOperacional(id_corr_informe_tec);

      delegateReclamos.autorizarEdicionInformeTecnico(tbInformeTecnicoOperacionalAutorizacion,
          informe);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje(
          "SE AUTORIZÁ LA EDICIÓN DEL INFORME TECNICO OPERACION Nro " + id_corr_informe_tec);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("autorizarEdicionInformeTecnicoOperacional.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);

    }
    return JSONSerializer.toJSON(respuesta).toString();

  }

  @RequestMapping(value = "GenerarInformeTecnicoOperacional.htm")
  public @ResponseBody String generarInformeTecnicoOperacional(ModelMap modelo,
      HttpServletRequest request, HttpServletResponse response) throws Exception {
    long numInforme = Util_Request.getLong(request, "numInforme");
    boolean duplicado = (request.getParameter("duplicado") == null) ? false
        : Util_Request.getBoolean(request, "duplicado");
    String mensaje = "";
    if (duplicado) {
      mensaje = "DUPLICADO ";
    }
    Map parametros = new HashMap();
    try {
      parametros.put("num_informe", numInforme);
      parametros.put("duplicado", duplicado);
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
    } catch (Exception ex) {
      verlog.warn("GenerarInformeTecnicoOperacional.htm", ex);
    }
    visualizarReporteWeb("pdf", parametros, "Rep_Ope_informe_tecnico_operacional", request,
        response, "INFORME TECNICO OPERACIONAL Nro :" + numInforme);
    return "#";
  }

  @RequestMapping(value = "obtenerProgramaDeMantenimientoObrasByIdCorrPrograma.htm")
  public @ResponseBody String obtenerProgramaDeMantenimientoObrasByIdCorrPrograma(ModelMap modelo,
      HttpServletRequest request) throws Exception {
    Long idCorrPrograma = Util_Request.getLong(request, "idCorrPrograma");
    // List<TO_ProyectoConexiones> listaProyectos;
    TO_Respuesta respuesta = new TO_Respuesta();
    JSONArray arrayPrograma = new JSONArray();
    TbProgramaMantenimientoObras tbProgramaMantenimientoObras = new TbProgramaMantenimientoObras();
    try {
      tbProgramaMantenimientoObras = administrarProgramaMantenimientoObrasDAO
          .buscarProgramaMantenimientoObrasByIdCorrPrograma(idCorrPrograma);
      if (tbProgramaMantenimientoObras != null) {
        respuesta.setMensaje("SE CARGÓ CORRECTAMENTE PROGRAMA DE MANTENIMIENTO Y OBRAS");
        respuesta.setId(TO_Respuesta.EXITO);
        JSONObject jsono = new JSONObject();
        jsono.put("id_distrito", tbProgramaMantenimientoObras.getIdDistrito());
        jsono.put("id_provincia", tbProgramaMantenimientoObras.getIdProvincia());
        TbDistrito distrito = servicioListas.buscarDistrito(
            Integer.parseInt(tbProgramaMantenimientoObras.getIdProvincia()),
            Integer.parseInt(tbProgramaMantenimientoObras.getIdDistrito()));
        jsono.put("desc_distrito", distrito.getDescripcionDistrito());
        TbProvincia provincia = servicioListas
            .buscarProvincia(Integer.parseInt(tbProgramaMantenimientoObras.getIdProvincia()));
        jsono.put("desc_provincia", provincia.getDescripcionProvincia());
        jsono.put("nombre_programa", tbProgramaMantenimientoObras.getNombrePrograma());
        jsono.put("direccion", tbProgramaMantenimientoObras.getDireccion());
        jsono.put("id_estado_pm",
            tbProgramaMantenimientoObras.getIdEstadoProgramaMantenimientoObrasT());
        jsono.put("id_tipo_pm", tbProgramaMantenimientoObras.getIdTipoProgramaT());
        Fecha fecha_temp1 =
            new Fecha(tbProgramaMantenimientoObras.getFechaInicio(), Fecha.DATE_FORMAT_DEFAULT);
        jsono.put("fecha_inicio", fecha_temp1.getFecha());
        Fecha fecha_temp2 =
            new Fecha(tbProgramaMantenimientoObras.getFechaFin(), Fecha.DATE_FORMAT_DEFAULT);
        jsono.put("fecha_fin", fecha_temp2.getFecha());
        jsono.put("consecuencias", tbProgramaMantenimientoObras.getConsecuencias());
        arrayPrograma.add(jsono);
        respuesta.setData(arrayPrograma.toString());
        // respuesta.setMensaje("PROYECTO(S) DE CONEXION(ES) ENCONTRADO(S)");
      } else {
        respuesta.setMensaje("NO SE ENCONTRO PROGRAMA DE MANTENIMIENTO Y OBRAS");
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setData("");
      }
    } catch (NoResultException e) {
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
    } catch (Exception ex) {
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn("obtenerProgramasDeMantenimientoyObrasByProvinciaDistrito.htm --------", ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "guardarProgramaDeMantenimientoyObrasEPS.htm")
  public @ResponseBody String guardarProgramaDeMantenimientoyObrasEPS(ModelMap modelo,
      HttpServletRequest request) throws ParseException, Exception {
    Long idCorrPrograma = Util_Request.getLong(request, "idCorrPrograma");
    String idProvincia = Util_Request.getString(request, "idProvincia");
    String idDistrito = Util_Request.getString(request, "idDistrito");
    String idTipoPrograma = Util_Request.getString(request, "idTipoPrograma");
    String idEstadoPrograma = Util_Request.getString(request, "idEstadoPrograma");
    String nombrePrograma = Util_Request.getString(request, "nombrePrograma");
    String localizacion = Util_Request.getString(request, "localizacion");
    String fechaIncial = Util_Request.getString(request, "fechaIncial");
    String fechaFinal = Util_Request.getString(request, "fechaFinal");
    String consecuencias = Util_Request.getString(request, "consecuencias");
    String idUsuarioRegistro = Util_Request.getString(request, "idUsuarioRegistro");
    String actividades = Util_Request.getString(request, "actividades");

    // List<TO_ProyectoConexiones> listaProyectos;
    TO_Respuesta respuesta = new TO_Respuesta();
    // JSONArray arrayPrograma = new JSONArray();
    TbProgramaMantenimientoObras tbProgramaMantenimientoObras = new TbProgramaMantenimientoObras();
    try {
      if (idCorrPrograma > 0) {// es actualizado
        tbProgramaMantenimientoObras = administrarProgramaMantenimientoObrasDAO
            .buscarProgramaMantenimientoObrasByIdCorrPrograma(idCorrPrograma);
        if (tbProgramaMantenimientoObras != null) {// se encontro programa para actualizar
          tbProgramaMantenimientoObras.setIdProvincia(idProvincia);
          tbProgramaMantenimientoObras.setIdDistrito(idDistrito);
          tbProgramaMantenimientoObras.setIdTipoProgramaT(idTipoPrograma);
          tbProgramaMantenimientoObras.setIdEstadoProgramaMantenimientoObrasT(idEstadoPrograma);
          tbProgramaMantenimientoObras.setNombrePrograma(nombrePrograma);
          tbProgramaMantenimientoObras.setDireccion(localizacion);
          tbProgramaMantenimientoObras.setFechaInicio(new Fecha(fechaIncial).getDate());
          tbProgramaMantenimientoObras.setFechaFin(new Fecha(fechaFinal).getDate());
          tbProgramaMantenimientoObras.setFechaRegistro(new Fecha().getDate());
          tbProgramaMantenimientoObras.setConsecuencias(consecuencias);
          tbProgramaMantenimientoObras.setIdUsuarioRegistro(idUsuarioRegistro);
          tbProgramaMantenimientoObras
              .setNombreUsuarioRegistro(servicioUsuario.getUsuario().getNombreCalculado());
          // si existen actividades
          JSONArray jsona = JSONArray.fromObject(actividades);
          List<TbProgramaMantenimientoObrasActividades> listaActividades =
              new ArrayList<TbProgramaMantenimientoObrasActividades>();
          for (int i = 0; i < jsona.size(); i++) {
            TbProgramaMantenimientoObrasActividades tbProgramaMantenimientoObrasActividades =
                new TbProgramaMantenimientoObrasActividades();
            JSONObject jSONObject = jsona.getJSONObject(i);
            Long id = jSONObject.getLong("id");
            String fecha = jSONObject.getString("fecha");
            String descripcion = jSONObject.getString("descripcion");
            String fechaPrevistaFin = jSONObject.getString("fecha_prevista_fin");
            String fechaFin = jSONObject.getString("fecha_fin");

            String observacion = jSONObject.getString("observaciones");
            if (id > 0) {
              tbProgramaMantenimientoObrasActividades
                  .setIdCorrProgramaMantenimientoObrasActividades(id);
            }

            tbProgramaMantenimientoObrasActividades
                .setIdCorrProgramaMantenimientoObras(tbProgramaMantenimientoObras);
            tbProgramaMantenimientoObrasActividades.setDescripcion(descripcion);
            tbProgramaMantenimientoObrasActividades.setFechaInicio(new Fecha(fecha).getDate());
            if (!fechaFin.equals("")) {
              tbProgramaMantenimientoObrasActividades.setFechaFin(new Fecha(fechaFin).getDate());
            }
            tbProgramaMantenimientoObrasActividades.setObservacion(observacion);
            tbProgramaMantenimientoObrasActividades
                .setFechaPrevistaFin(new Fecha(fechaPrevistaFin).getDate());
            listaActividades.add(tbProgramaMantenimientoObrasActividades);
          }
          //
          tbProgramaMantenimientoObras
              .setTbProgramaMantenimientoObrasActividadesCollection(listaActividades);
          administrarProgramaMantenimientoObrasDAO
              .actualizarProgramaMantenimientoObras(tbProgramaMantenimientoObras);
          respuesta.setMensaje("SE ACTUALIZÓ PROGRAMA DE MANTENIMIENTO Y OBRAS");
          respuesta.setId(TO_Respuesta.EXITO);
          respuesta.setData(idCorrPrograma.toString());
        } else {// no se encontro prograra para actualizar
          respuesta.setMensaje("NO SE ENCONTRÓ PROGRAMA DE MANTENIMIENTO Y OBRAS PARA ACTUALIZAR");
          respuesta.setId(TO_Respuesta.FRACASO);
          respuesta.setData("");
        }
      } else {// es guardado
        tbProgramaMantenimientoObras.setIdProvincia(idProvincia);
        tbProgramaMantenimientoObras.setIdDistrito(idDistrito);
        tbProgramaMantenimientoObras.setIdTipoProgramaT(idTipoPrograma);
        tbProgramaMantenimientoObras.setIdEstadoProgramaMantenimientoObrasT(idEstadoPrograma);
        tbProgramaMantenimientoObras.setNombrePrograma(nombrePrograma);
        tbProgramaMantenimientoObras.setDireccion(localizacion);
        tbProgramaMantenimientoObras.setFechaInicio(new Fecha(fechaIncial).getDate());
        tbProgramaMantenimientoObras.setFechaFin(new Fecha(fechaFinal).getDate());
        tbProgramaMantenimientoObras.setFechaRegistro(new Fecha().getDate());
        tbProgramaMantenimientoObras.setConsecuencias(consecuencias);
        tbProgramaMantenimientoObras.setIdUsuarioRegistro(idUsuarioRegistro);
        tbProgramaMantenimientoObras
            .setNombreUsuarioRegistro(servicioUsuario.getUsuario().getNombreCalculado());
        // si existen actividades
        JSONArray jsona = JSONArray.fromObject(actividades);
        List<TbProgramaMantenimientoObrasActividades> listaActividades =
            new ArrayList<TbProgramaMantenimientoObrasActividades>();
        for (int i = 0; i < jsona.size(); i++) {
          TbProgramaMantenimientoObrasActividades tbProgramaMantenimientoObrasActividades =
              new TbProgramaMantenimientoObrasActividades();
          JSONObject jSONObject = jsona.getJSONObject(i);
          String fecha = jSONObject.getString("fecha");
          String descripcion = jSONObject.getString("descripcion");
          String fechaPrevistaFin = jSONObject.getString("fecha_prevista_fin");
          String fechaFin = jSONObject.getString("fecha_fin");
          String observacion = jSONObject.getString("observaciones");

          tbProgramaMantenimientoObrasActividades
              .setIdCorrProgramaMantenimientoObras(tbProgramaMantenimientoObras);
          tbProgramaMantenimientoObrasActividades.setDescripcion(descripcion);
          tbProgramaMantenimientoObrasActividades.setFechaInicio(new Fecha(fecha).getDate());
          if (!fechaFin.equals("")) {
            tbProgramaMantenimientoObrasActividades.setFechaFin(new Fecha(fechaFin).getDate());
          }
          tbProgramaMantenimientoObrasActividades.setObservacion(observacion);
          tbProgramaMantenimientoObrasActividades
              .setFechaPrevistaFin(new Fecha(fechaPrevistaFin).getDate());
          listaActividades.add(tbProgramaMantenimientoObrasActividades);
        }
        //
        tbProgramaMantenimientoObras
            .setTbProgramaMantenimientoObrasActividadesCollection(listaActividades);
        administrarProgramaMantenimientoObrasDAO
            .crearProgramaMantenimientoObras(tbProgramaMantenimientoObras);

        respuesta.setMensaje("SE GUARDÓ PROGRAMA DE MANTENIMIENTO Y OBRAS");
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta
            .setData(tbProgramaMantenimientoObras.getIdCorrProgramaMantenimientoObras().toString());
      }

    } catch (NoResultException e) {
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
    } catch (Exception ex) {
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn("obtenerProgramasDeMantenimientoyObrasByProvinciaDistrito.htm --------", ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "obtenerActividadesProgramaDeMantenimientoyObrasByIdCorrPrograma.htm")
  public @ResponseBody String obtenerActividadesProgramaDeMantenimientoyObrasByIdCorrPrograma(
      ModelMap modelo, HttpServletRequest request) throws Exception {
    Long idCorrPrograma = Util_Request.getLong(request, "idCorrPrograma");
    TO_Respuesta respuesta = new TO_Respuesta();
    TbProgramaMantenimientoObras tbProgramaMantenimientoObras = new TbProgramaMantenimientoObras();
    try {
      tbProgramaMantenimientoObras = administrarProgramaMantenimientoObrasDAO
          .buscarProgramaMantenimientoObrasByIdCorrPrograma(idCorrPrograma);
      respuesta = administrarProgramaMantenimientoObrasDAO
          .obtenerActividadesProgramaDeMantenimientoyObrasByIdCorrPrograma(
              tbProgramaMantenimientoObras);
      if (!respuesta.getData().equals("")) {
        respuesta.setMensaje(
            "SE CARGARON CORRECTAMENTE ACTIVIDADES DE PROGRAMA DE MANTENIMIENTO Y OBRAS");
        // respuesta.setMensaje("PROYECTO(S) DE CONEXION(ES) ENCONTRADO(S)");
      } else {
        respuesta.setMensaje("PROGRAMA NO TIENE ACTIVIDADES REGISTRADAS");
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setData("");
      }
    } catch (NoResultException e) {
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
    } catch (Exception ex) {
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn("obtenerActividadesProgramaDeMantenimientoyObrasByIdCorrPrograma.htm --------",
          ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarCisternaPorPlaca.htm")
  public @ResponseBody String buscarCisternaPorPlaca(
      @RequestParam(required = false, defaultValue = "") String placa) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      TO_CisternaPlacas toCisterna;
      toCisterna = delegateMAC.buscarCisternaPorPlaca(placa);
      respuesta.setMensaje("SE ENCONTRÓ LOS DATOS DE LA CISTERNA DE PLACA " + placa);
      respuesta.setData(JSONSerializer.toJSON(toCisterna).toString());
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.getMessage());
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarChoferPorCodigo.htm")
  public @ResponseBody String buscarChoferPorCodigo(
      @RequestParam(required = false, defaultValue = "") String idTipoDocT,
      @RequestParam(required = false, defaultValue = "") String idChofer) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      TO_ChoferCisterna toChofer;
      toChofer = delegateMAC.buscarChoferPorCodigo(idTipoDocT, idChofer);
      respuesta.setMensaje("SE ENCONTRÓ LOS DATOS DEL CHOFER");
      respuesta.setData(JSONSerializer.toJSON(toChofer).toString());
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.getMessage());
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "administrarDetalleChofer.htm")
  public @ResponseBody String administrarDetalleChofer(
      @RequestParam(required = false, defaultValue = "") Boolean esNuevo,
      @RequestParam(required = false, defaultValue = "") String toChofer) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      JSONObject jsono = JSONObject.fromObject(toChofer, JSON_Util.getJsonConfigMayus());
      TO_ChoferCisterna chofer =
          (TO_ChoferCisterna) JSONObject.toBean(jsono, TO_ChoferCisterna.class);
      Parametro tipoDoc = Parametro.getTipoDocumento(chofer.getIdTipoDocumentoT());
      if (esNuevo) {
        delegateMAC.registrarChofer(chofer);
        respuesta.setMensaje(
            String.format("SE HA REGISTRADO SATISFACTORIAMENTE EL CHOFER CON %s N&deg; %s",
                tipoDoc.getDescripcion(), chofer.getIdChofer()));
      } else {
        delegateMAC.actualizarChofer(chofer);
        respuesta.setMensaje(String.format(
            "SE HA ACTUALIZADO SATISFACTORIAMENTE LOS DATOS DEL CHOFER CON %s N&deg; %s",
            tipoDoc.getDescripcion(), chofer.getIdChofer()));
      }
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.getMessage());
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "obtenerCisternasPorMedioDespacho.htm")
  public @ResponseBody String obtenerCisternasPorMedioDespacho(
      @RequestParam(required = false, defaultValue = "") String idTipoMedioDespachoT) {
    List<TO_ObjetoTipo> listaCisternas = null;
    try {
      List<TbCisternaPlacas> lista =
          delegateMAC.obtenerCisternasPorMedioDespacho(idTipoMedioDespachoT);
      listaCisternas = Utiles_Convert_Entidad_TO.convierteListTbCisternasATO(lista);
    } catch (Exception ex) {
      verlog.warn(ex.toString());
    }
    return JSONSerializer.toJSON(listaCisternas).toString();
  }

  // ******************************************************************************************
  // De Prueba, se debe eliminar
  @Autowired
  private ProblemasBusiness problemasBusiness;

  @RequestMapping(value = "enviarMailPrueba.htm")
  public @ResponseBody String enviarMailPrueba(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    TO_Respuesta respuesta = new TO_Respuesta();
    TbTipoReclamoProblema tbTipoReclamoProblema = new TbTipoReclamoProblema((long) 37);
    tbTipoReclamoProblema.setDescripcion("Obras inconclusas (vereda pendiente)");
    tbTipoReclamoProblema.setIdTipoReclamoT("3");
    tbTipoReclamoProblema.setIdTipoProblemaT("3");
    tbTipoReclamoProblema.setIdTipoDiasT1("1");
    TbProblema tbProblema = new TbProblema();
    tbProblema.setDescripcionProblema("PROBLEMA DE PRUEBA");
    tbProblema.setPlazoAtencion(48);
    tbProblema.setIdCorrTbProblemas(Long.valueOf(85438));
    tbProblema.setTbTipoReclamoProblema(tbTipoReclamoProblema);
    tbProblema.setFecha(new Date());
    tbProblema.setHora(new Date());
    tbProblema.setOrdenTrabajoEntre01("AV BRASIL");
    tbProblema.setOrdenTrabajoEntre02("AV NEW YORK");

    try {
      final Session s = Sesion.getSesionComercial();
      problemasBusiness.enviarCorreoProblemaAlcanceGeneral(s, tbProblema);
      // respuesta.setData(JSONSerializer.toJSON(obj.toString()).toString());
    } catch (RuntimeException ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.error("RuntimeException enviarMailPrueba: " + ex.toString(), ex);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.error("Exception registrarProblema: " + ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "imprimirResolucionSunass.htm")
  public @ResponseBody String imprimirResolucionSunass(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    String cad = "";
    long idCorrReclamo = Util_Request.getLong(req, "idCorrReclamo");
    try {
      TbReclamo tbReclamo = delegateReclamos.buscarTbReclamo(idCorrReclamo);
      if (tbReclamo != null) {
        Map parametros = new HashMap();
        parametros.put("id_reclamo", idCorrReclamo);
        parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        visualizarReporteWeb("pdf", parametros, "Rep_MAC_Resolucion_Sunass", req, res,
            "RESOLUCION SUNASS DE RECLAMO:" + idCorrReclamo);
      } else {
        throw new RuntimeException("RECLAMO NO ENCONTRADO");
      }
    } catch (ExceptionComercial ex) {
      verlog.warn("imprimirResolucionSunass.htm ------- " + ex.toString(), ex);
    } catch (Exception ex) {
      verlog.warn("imprimirResolucionSunass.htm ------- " + ex.toString(), ex);
    } finally {
      return "#";
    }
  }

  @Autowired
  private AdministrarProblemaAlcanceGeneralBusiness administrarProblemaAlcanceGeneralBusiness;

  @RequestMapping(value = "buscarDatosProblemaOperacionalAlcanceGeneral.htm")
  public @ResponseBody String buscarDatosProblemaOperacionalAlcanceGeneral(
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numProblema = Util_Request.getLong(request, "numProblema");
      // Problema problema = delegateReclamos.buscarDatosProblemaParaRegistrarReclamo(numProblema);

      String dataProblema =
          administrarProblemaAlcanceGeneralBusiness.buscarDatosProblemaParaInspeccion(numProblema);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("PROBLEMA ENCONTRADO");
      respuesta.setData(dataProblema);
    } catch (RuntimeException ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn("buscarDatosProblemaOperacionalAlcanceGeneral.htm", ex);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn("buscarDatosProblemaOperacionalAlcanceGeneral.htm", ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarNegociacion.htm")
  public @ResponseBody String buscarNegociacion(
      @RequestParam(required = true, defaultValue = "") Integer idTipoDocumento,
      @RequestParam(required = true, defaultValue = "") Long numDocumento,
      @RequestParam(required = true, defaultValue = "") Integer caso) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      // Caso: 1 autorizar edicion 2 registrar notificacion
      // CASO DOS YA NO SE UTILIZA, SE PUEDE REMOVER
      ObjetoNegociacion on =
          delegateReclamos.buscarNegociacion(idTipoDocumento, numDocumento, caso);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE ENCONTRÓ NEGOCIACIÓN DE "
          + (idTipoDocumento == 1 ? "RECLAMO " : "RECONSIDERACIÓN ") + numDocumento);
      JsonConfig x = new JsonConfig();
      JSON_Util.registrarValorPorDefecto(x, Long.class, null); // los valores null no pasen como
                                                               // cero
      respuesta.setData(JSONSerializer.toJSON(on, x).toString());
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarNegociacion.htm --------- " + ec.getMessage(), ec);
    } catch (InvocationTargetException ex) {
      verlog.warn(ex.toString(), ex);
      ex.getCause().printStackTrace();
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);

    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "autorizarEdicionNegociacion.htm")
  public @ResponseBody String autorizarEdicionNegociacion(
      @RequestParam(required = true, defaultValue = "") Long numNegociacion,
      @RequestParam(required = true, defaultValue = "") Boolean flagEdicionResolucion,
      @RequestParam(required = true, defaultValue = "") Boolean flagEdicionActa,
      @RequestParam(required = true, defaultValue = "") Boolean flagEdicionRecibo,
      @RequestParam(required = true, defaultValue = "") String observacion) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      TbNegociacionEdicionAutorizada tbNegociacionEdicionAutorizada =
          new TbNegociacionEdicionAutorizada();
      tbNegociacionEdicionAutorizada.setFechaAutorizacion(Calendar.getInstance().getTime());
      tbNegociacionEdicionAutorizada.setIdUsuarioAutorizacion(servicioUsuario.getDniUsuario());
      tbNegociacionEdicionAutorizada
          .setNombreUsuarioAutorizacion(servicioUsuario.getUsuarioLogueado());
      tbNegociacionEdicionAutorizada.setFlagEdicionResolucion(flagEdicionResolucion);
      tbNegociacionEdicionAutorizada.setFlagEdicionActa(flagEdicionActa);
      tbNegociacionEdicionAutorizada.setFlagEdicionRecibo(flagEdicionRecibo);
      tbNegociacionEdicionAutorizada.setTbNegociacion(new TbNegociacion(numNegociacion));
      tbNegociacionEdicionAutorizada.setObservacion(observacion);
      delegateReclamos.autorizarEdicionNegociacion(tbNegociacionEdicionAutorizada);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE AUTORIZÁ LA EDICIÓN DE NEGOCIACIÓN Nro " + numNegociacion);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("autorizarEdicionNegociacion.htm --------- " + ec.getMessage(), ec);
    } catch (InvocationTargetException ex) {
      verlog.warn(ex.toString(), ex);
      ex.getCause().printStackTrace();
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);

    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "registrarNotificacion.htm")
  public @ResponseBody String registrarNotificacion(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    String mensaje = "";
    try {
      String idTipoDocumentoNotificarT =
          Util_Request.getString(request, "idTipoDocumentoNotificarT");
      Long idCorrDocumentoNotificarT = Util_Request.getLong(request, "idCorrDocumentoNotificarT");
      Integer idPeriodoMes = Util_Request.getInt(request, "idPeriodoMes");
      Integer idPeriodoAnio = Util_Request.getInt(request, "idPeriodoAnio");
      JSONArray arrayNotificacion = JSONArray.fromObject(request.getParameter("listaNotificacion"));
      String diasTranscurridosNotificacion =
          delegateReclamos.registrarNotificacion(idTipoDocumentoNotificarT,
              idCorrDocumentoNotificarT, idPeriodoMes, idPeriodoAnio, arrayNotificacion);
      respuesta.setId(TO_Respuesta.EXITO);
      Parametro tipoDocumento = Parametro.getTipoDocumentoNotificar(idTipoDocumentoNotificarT);
      switch (tipoDocumento) {
        case idTipoDocumentoNotificar_RESOLUCION_NEGOCIACION_RECLAMO:
        case idTipoDocumentoNotificar_RESOLUCION_NEGOCIACION_RECONSIDERACION:
          mensaje = "DE DOCUMENTO Nro " + idCorrDocumentoNotificarT + ". "
              + diasTranscurridosNotificacion;
          break;
        case idTipoDocumentoNotificar_INSPECCION_INTERNA_EXTERNA_CONSUMO_ATIPICO:
        case idTipoDocumentoNotificar_REPARACION_FUGA_CONSUMO_ATIPICO:
          mensaje = "DE CONSUMO ATÍPICO DE SUMINISTRO " + idCorrDocumentoNotificarT + " EN PERÍODO "
              + (Parametro.getMes(idPeriodoMes)).getDescripcion() + " " + idPeriodoAnio;
          break;
      }
      respuesta.setMensaje("SE REGITRÓ NOTIFICACIÓN " + mensaje);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("registrarNotificacion.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);

    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "obtenerNotificacionesResolucion.htm")
  public @ResponseBody String obtenerNotificacionesResolucion(HttpServletRequest request)
      throws Exception {
    Long idCorrReclamoResolucion = Util_Request.getLong(request, "idCorrReclamoResolucion");
    TO_Respuesta respuesta = new TO_Respuesta();
    List<TbReclamosResolucionesNotificacion> listTbReclamosResolucionesNotificacion = null;
    JSONArray listaNotificaciones = new JSONArray();
    try {
      listTbReclamosResolucionesNotificacion =
          delegateReclamos.obtenerNotificacionesResolucion(idCorrReclamoResolucion);
      if (listTbReclamosResolucionesNotificacion != null
          && !listTbReclamosResolucionesNotificacion.isEmpty()) {
        Collections.sort(listTbReclamosResolucionesNotificacion,
            new Comparator<TbReclamosResolucionesNotificacion>() {
              @Override
              public int compare(TbReclamosResolucionesNotificacion o1,
                  TbReclamosResolucionesNotificacion o2) {
                return o1.getNumeroVisitaNotificacion() - o2.getNumeroVisitaNotificacion();
              }
            });
        for (TbReclamosResolucionesNotificacion tbReclamosResolucionesNotificacion : listTbReclamosResolucionesNotificacion) {
          JSONObject jsono = new JSONObject();
          jsono.put("numero_visita",
              tbReclamosResolucionesNotificacion.getNumeroVisitaNotificacion());
          jsono.put("fecha_notificacion",
              Fecha.cambiarFormatoInmediato(
                  tbReclamosResolucionesNotificacion.getFechaNotificacion(),
                  Fecha.DATE_FORMAT_DEFAULT));
          jsono.put("hora_notificacion", Fecha.cambiarFormatoInmediato(
              tbReclamosResolucionesNotificacion.getFechaNotificacion(), Fecha.HORA_FORMAT_LOCALE));
          jsono.put("id_usuario_notificacion",
              tbReclamosResolucionesNotificacion.getIdUsuarioNotificacion());
          jsono.put("nombre_usuario_notificacion",
              tbReclamosResolucionesNotificacion.getNombreUsuarioNotificacion());
          jsono.put("id_tipo_entrega_notificacion_t",
              tbReclamosResolucionesNotificacion.getIdTipoEntregaNotificacionT());
          jsono.put("id_cliente_recepcion_notificacion",
              tbReclamosResolucionesNotificacion.getIdClienteRecepcionNotificacion());
          jsono.put("nombre_cliente_recepcion_notificacion",
              tbReclamosResolucionesNotificacion.getNombreClienteRecepcionNotificacion());
          jsono.put("numero_cedula_notificacion",
              tbReclamosResolucionesNotificacion.getNumeroCedulaNotificacion());
          jsono.put("observacion_notificacion",
              tbReclamosResolucionesNotificacion.getObservacionNotificacion());
          listaNotificaciones.add(jsono);
        }
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setData(listaNotificaciones.toString());
        respuesta.setMensaje("SE ENCONTRÓ NOTIFICACIONES");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setData("");
        respuesta.setMensaje("NO SE ENCONTRÓ NOTIFICACIONES");
      }
    } catch (Exception ex) {
      respuesta.setMensaje("EXCEPCIÓN: " + ex.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn("obtenerNotificacionesResolucion.htm --------", ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "verificarDisponibilidadRefinanciamientoConvenio.htm")
  public @ResponseBody String evaluarRefinanciamientoConvenio(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      int idTipoConvenio = Parametro.IdTipoConvenio_POR_DEUDA.getInt();
      RespuestaData rptaConvenioSuministro = delegateMAC
          .verificarDisponibilidadRefinanciamientoConvenio(numInscripcion, idTipoConvenio);
      //// verlog.info("pk_verificarDisponibilidadRefinanciamientoConvenio_pk");
      // verlog.info("categoria: " +
      //// rptaConvenioSuministro.getSuministroHeader().getIdCorrCategoria() + " / cantidad: " +
      //// (rptaConvenioSuministro.getListaReciboFacturacion().size() +
      //// rptaConvenioSuministro.getListaConveniosActivos().size()) + " / permite_un_recibo: " +
      //// rptaConvenioSuministro.getFlagPermiteUnRecibo());
      TO_ParametroCarteraDetalle to_ParametroCarteraDetalle = delegateMAC.buscarTO_CarteraDetalle(
          rptaConvenioSuministro.getSuministroHeader().getIdCorrCategoria(),
          (rptaConvenioSuministro.getListaReciboFacturacion().size()
              + rptaConvenioSuministro.getListaConveniosActivos().size()),
          rptaConvenioSuministro.getFlagPermiteUnRecibo(), rptaConvenioSuministro.getTotalDeuda());
      rptaConvenioSuministro.setParametroCarteraDetalle(to_ParametroCarteraDetalle);
      // verlog.info("getTotalDeuda: " + rptaConvenioSuministro.getTotalDeuda() + " /
      // getCuotaInicialMinima: " + to_ParametroCarteraDetalle.getPorcentajeCuotaInicialMinima() + "
      // / getNumeroCuotasMaximo: " + to_ParametroCarteraDetalle.getNumeroCuotasMaximo() + " / tam:
      // " + to_ParametroCarteraDetalle.getTam());
      respuesta.setData(JSONSerializer.toJSON(rptaConvenioSuministro).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("VALIDACION CORRECTA");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("verificarDisponibilidadConvenio.htm --------- " + ec.getMessage(), ec);

    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "guardarMedioProbatorioMac.htm")
  public @ResponseBody String guardarMedioProbatorioMac(ModelMap model,
      HttpServletRequest request) {
    String msg = "";
    TO_Respuesta respuesta = new TO_Respuesta();
    Fecha fecha_actual = new Fecha();
    try {
      Long idMedioProbatorio = Util_Request.getLong(request, "idMedioProbatorio");
      String descripcionMedio = Util_Request.getString(request, "descripcionMedio");
      String responsableMedio = Util_Request.getString(request, "responsableMedio");
      boolean isUpdate = Util_Request.getBoolean(request, "isUpdate");
      TbReclamoMedioProbatorio tbReclamoMedioProbatorio = null;

      if (isUpdate) {
        tbReclamoMedioProbatorio = delegateMAC.buscarTbReclamoMedioProbatorio(idMedioProbatorio);
        if (tbReclamoMedioProbatorio == null) {
          msg = "MEDIO PROBATORIO NO SE ENCUENTRA REGISTRADO";
          respuesta.setMensaje(msg);
          respuesta.setId(TO_Respuesta.FRACASO);
        } else {
          tbReclamoMedioProbatorio.setDescripcionMedioProbatorio(descripcionMedio);
          tbReclamoMedioProbatorio.setResponsableEmision(responsableMedio);
          tbReclamoMedioProbatorio.setFechaRegistro(fecha_actual.getDate());
          tbReclamoMedioProbatorio.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
          tbReclamoMedioProbatorio.setNombreUsuarioRegistro(servicioUsuario.getUsuarioLogueado());

          delegateMAC.actualizarTbReclamoMedioProbatorio(tbReclamoMedioProbatorio);
          msg = "SE GUARD&Oacute; SATISFACTORIAMENTE";
          respuesta.setMensaje(msg);
          respuesta.setId(TO_Respuesta.EXITO);
        }
      } else {
        tbReclamoMedioProbatorio = delegateMAC.buscarTbReclamoMedioProbatorio(idMedioProbatorio);
        if (tbReclamoMedioProbatorio == null) {
          tbReclamoMedioProbatorio = new TbReclamoMedioProbatorio();
          tbReclamoMedioProbatorio.setDescripcionMedioProbatorio(descripcionMedio);
          tbReclamoMedioProbatorio.setResponsableEmision(responsableMedio);
          tbReclamoMedioProbatorio.setFechaRegistro(fecha_actual.getDate());
          tbReclamoMedioProbatorio.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
          tbReclamoMedioProbatorio.setNombreUsuarioRegistro(servicioUsuario.getUsuarioLogueado());

          delegateMAC.guardarTbReclamoMedioProbatorio(tbReclamoMedioProbatorio);
          msg = "SE GUARD&Oacute; SATISFACTORIAMENTE";
          respuesta.setMensaje(msg);
          respuesta.setId(TO_Respuesta.EXITO);
        } else {
          msg = "EL MEDIO PROBATORIO " + idMedioProbatorio + " YA SE ENCUENTRA REGISTRADO";
          respuesta.setMensaje(msg);
          respuesta.setId(TO_Respuesta.FRACASO);
        }
      }
    } catch (Exception ex) {
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "generarSimulacionCuotasConvenio.htm")
  public @ResponseBody String generarSimulacionCuotasConvenio(ModelMap modelo,
      HttpServletRequest request, HttpServletResponse response) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      BigDecimal cuotaInicial = new BigDecimal(Util_Request.getString(request, "cuotaInicial"));
      BigDecimal saldoFinanciar = new BigDecimal(Util_Request.getString(request, "saldoFinanciar"));
      BigDecimal numCuotas = new BigDecimal(Util_Request.getString(request, "numCuotas"));
      BigDecimal tasa = new BigDecimal(Util_Request.getString(request, "tasa"));
      BigDecimal cuotaFija = new BigDecimal(Util_Request.getString(request, "cuotaFija"));
      Long numSuministro = Util_Request.getLong(request, "numInscripcion");
      TO_SimuladorConvenio tO_SimuladorConvenio = delegateMAC.generarSimulacionCuotasConvenio(
          cuotaInicial, saldoFinanciar, numCuotas, cuotaFija, tasa, numSuministro);
      if (tO_SimuladorConvenio != null && tO_SimuladorConvenio.getListaSimulacionConvenio() != null
          && tO_SimuladorConvenio.getListaSimulacionConvenio().size() > 0) {
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("CUOTAS GENERADAS CORRECTAMENTE");
        respuesta.setData(JSONSerializer.toJSON(tO_SimuladorConvenio).toString());
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("ERROR AL GENERAR CUOTAS EN SIMULACIÓN DE CONVENIO");
      }
    } catch (ExceptionComercial ex) {
      verlog.warn("generarSimulacionCuotasConvenio.htm ------- " + ex.toString(), ex);
    } catch (Exception ex) {
      verlog.warn("generarSimulacionCuotasConvenio.htm ------- " + ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "imprimirSimulacionConvenio.htm")
  public @ResponseBody String imprimirSimulacionConvenio(ModelMap modelo,
      HttpServletRequest request, HttpServletResponse response) {
    try {
      // String cuotasString = Util_Request.getString(request, "cuotas");
      String suministro = Util_Request.getString(request, "suministro");
      String montoTotal = Util_Request.getString(request, "montoTotal");
      BigDecimal cuotaInicial = new BigDecimal(Util_Request.getString(request, "cuotaInicial"));
      BigDecimal saldoFinanciar = new BigDecimal(Util_Request.getString(request, "saldoFinanciar"));
      BigDecimal numCuotas = new BigDecimal(Util_Request.getString(request, "numCuotas"));
      BigDecimal tasa = new BigDecimal(Util_Request.getString(request, "tasa"));
      BigDecimal cuotaFija = new BigDecimal(Util_Request.getString(request, "cuotaFija"));
      Long numSuministro = suministro != null ? Long.parseLong(suministro) : 0L;
      TO_SimuladorConvenio tO_SimuladorConvenio = delegateMAC.generarSimulacionCuotasConvenio(
          cuotaInicial, saldoFinanciar, numCuotas, cuotaFija, tasa, numSuministro);
      List<SimulacionConvenio> lista = tO_SimuladorConvenio.getListaSimulacionConvenio();
      Map<String, String> parametros = new HashMap<String, String>();
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      parametros.put("suministro", suministro);
      parametros.put("monto_total", montoTotal);
      generarReporteWebSinConexion("pdf", parametros, "Rep_Mac_SimulacionConvenio.jasper",
          "CONVENIO SIMULADO", lista, request, response);

    } catch (ExceptionComercial ex) {
      verlog.warn("imprimirSimulacionConvenio.htm ------- " + ex.toString(), ex);
    } catch (Exception ex) {
      verlog.warn("imprimirSimulacionConvenio.htm ------- " + ex.toString(), ex);
    } finally {
      return "#";
    }
  }

  public void generarReporteWebSinConexion(String tipo, Map<String, String> params, String reporte,
      String nombreReporte, List lista, HttpServletRequest req, HttpServletResponse res)
      throws ClassNotFoundException {
    if (tipo.trim().equalsIgnoreCase("pdf")) {
      tipo = "application/pdf";
    } else if (tipo.trim().equalsIgnoreCase("xls")) {
      tipo = "application/vnd.ms-excel";
    } else {
      tipo = "text/html";
    }
    try {
      JRExporter exporter = null;
      JasperPrint jasperPrint =
          this.delegateCatastro.generarReporteSinConexion(reporte, params, lista);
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
      } else if ("application/vnd.ms-excel".equals(tipo)) {
        response.setHeader("Content-Disposition",
            "attachment; filename=\"" + nombreReporte + ".xls\";");
        response.setContentType(tipo);
        exporter = new JRXlsExporter();
        exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
        exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, response.getOutputStream());
        exporter.setParameter(JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.FALSE);
        exporter.setParameter(JRXlsExporterParameter.IS_DETECT_CELL_TYPE, Boolean.TRUE);
        exporter.setParameter(JRXlsExporterParameter.IS_WHITE_PAGE_BACKGROUND, Boolean.FALSE);
        exporter.setParameter(JRXlsExporterParameter.IS_REMOVE_EMPTY_SPACE_BETWEEN_ROWS,
            Boolean.TRUE);
      }
      if (exporter != null) {
        exporter.exportReport();
      }
    } catch (Exception ex) {
      verlog.warn("generarReporteWebSinConexion", ex);
    }
  }

  @RequestMapping(value = "obtenerConveniosPorSuministroCliente.htm")
  public @ResponseBody String obtenerConveniosPorSuministroCliente(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    TO_ConveniosPorSuministroCliente conveniosPorSuministro = null;
    try {
      long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      conveniosPorSuministro = delegateMAC.obtenerConveniosPorSuministroCliente(numInscripcion);
      respuesta.setData(JSONSerializer.toJSON(conveniosPorSuministro).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      boolean empty = conveniosPorSuministro.getListaDataConvenio().isEmpty();
      if (empty) {
        respuesta.setMensaje("SUMINISTRO NO TIENE CONVENIOS REGISTRADOS");
      } else {
        respuesta
            .setMensaje("SE HAN ENCONTRADO " + conveniosPorSuministro.getListaDataConvenio().size()
                + " CONVENIO(S) ACTIVOS y/O SUSPENDIDOS DEL SUMINISTRO " + numInscripcion);
      }
    } catch (RuntimeException e) {
      verlog.warn(e.toString(), e);
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(e.toString());
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "guardarSuspensionDeConvenios.htm")
  public @ResponseBody String guardarSuspensionDeConvenios(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    TbConvenioSuspendido tbConvenioSuspendido = null;
    try {
      String idTipoSolicitante = Util_Request.getString(request, "idTipoSolicitante");
      String idTipoDocumento = Util_Request.getString(request, "idTipoDocumento");
      String idSolicitante = Util_Request.getString(request, "idSolicitante");
      String apePatSolicitante = Util_Request.getString(request, "apePatSolicitante");
      String apeMatSolicitante = Util_Request.getString(request, "apeMatSolicitante");
      String nombreSolicitante = Util_Request.getString(request, "nombreSolicitante");
      String emailSolicitante = Util_Request.getString(request, "emailSolicitante");
      String telSolicitante = Util_Request.getString(request, "telSolicitante");
      String tipoFiliacion = Util_Request.getString(request, "tipoFiliacion");
      String otroTipoFiliacion = Util_Request.getString(request, "otroTipoFiliacion");
      String motivo = Util_Request.getString(request, "motivo");
      String observacion = Util_Request.getString(request, "observacion");
      String listaConvenios = Util_Request.getString(request, "convenios");

      JSONArray jsona = JSONArray.fromObject(listaConvenios);
      for (int i = 0; i < jsona.size(); i++) {
        JSONObject jSONObject = jsona.getJSONObject(i);
        tbConvenioSuspendido = new TbConvenioSuspendido();
        Long idCorrConvenios = jSONObject.getLong("id");
        Integer cantMeses = jSONObject.getInt("cantMeses");
        tbConvenioSuspendido.setIdTipoSolicitanteT(idTipoSolicitante);
        tbConvenioSuspendido.setIdTipoDocumentoT(idTipoDocumento);
        tbConvenioSuspendido.setIdSolicitante(idSolicitante);
        tbConvenioSuspendido.setApellidoPaternoSolicitante(apePatSolicitante);
        tbConvenioSuspendido.setApellidoMaternoSolicitante(apeMatSolicitante);
        tbConvenioSuspendido.setNombreSolicitante(nombreSolicitante);
        tbConvenioSuspendido.setEmailSolicitante(emailSolicitante);
        tbConvenioSuspendido.setTelefonoSolicitante(telSolicitante);
        tbConvenioSuspendido.setIdTipoFiliacionT(tipoFiliacion);
        tbConvenioSuspendido.setFiliacionOtro(otroTipoFiliacion);
        tbConvenioSuspendido.setMotivo(motivo);
        tbConvenioSuspendido.setObservacion(observacion);
        tbConvenioSuspendido.setNumeroMeses(cantMeses);
        tbConvenioSuspendido.setTbConvenio(new TbConvenio(idCorrConvenios));
        tbConvenioSuspendido.setFechaSuspension(Calendar.getInstance().getTime());
        tbConvenioSuspendido.setIdUsuarioSuspension(servicioUsuario.getDniUsuario());
        tbConvenioSuspendido.setNombreUsuarioSuspension(servicioUsuario.getUsuarioLogueado());
        Fecha fecha = new Fecha();
        Date dosMesesDespues = fecha.sumarMesesFecha(Calendar.getInstance().getTime(), cantMeses);
        tbConvenioSuspendido.setMesFinSuspension((new Fecha(dosMesesDespues).getMes()) + 1);
        tbConvenioSuspendido.setAnioFinSuspension(new Fecha(dosMesesDespues).getAnio());

        delegateMAC.guardarSuspensionDeConvenio(tbConvenioSuspendido);
      }
      respuesta.setData("");
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE GUARDÓ CORRECTAMENTE LA SUSPENSIÓN DE CONVENIO(S)");

    } catch (RuntimeException e) {
      verlog.warn(e.toString(), e);
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(e.toString());
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "getListaReclamoMedioProbatorio.htm")
  public @ResponseBody String getListaReclamoMedioProbatorio(ModelMap modelo,
      HttpServletRequest request) {

    List<TbReclamoMedioProbatorio> listaTbReclamoMedioProbatorio = null;
    List<TO_ObjetoTipo> listaTbReclamoMedioProbatorioTO = null;
    try {
      listaTbReclamoMedioProbatorio = servicioListas.getListaReclamoMedioProbatorio();
      Collections.sort(listaTbReclamoMedioProbatorio, new Comparator<TbReclamoMedioProbatorio>() {
        @Override
        public int compare(TbReclamoMedioProbatorio o1, TbReclamoMedioProbatorio o2) {
          return o1.getIdMedioProbatorio().compareTo(o2.getIdMedioProbatorio());
        }
      });
      listaTbReclamoMedioProbatorioTO = Utiles_Convert_Entidad_TO
          .convierteListaReclamoMedioProbatorio(listaTbReclamoMedioProbatorio);
    } catch (Exception ex) {
      verlog.error(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(listaTbReclamoMedioProbatorioTO).toString();
  }

  @RequestMapping(value = "imprimirHistoricoOcurrenciasFacturacion.htm")
  public @ResponseBody String imprimirHistoricoOcurrenciasFacturacion(ModelMap modelo,
      HttpServletRequest req, HttpServletResponse res) {
    String cad = "";
    long numInscripcion = Util_Request.getLong(req, "numInscripcion");
    try {
      TbSuministro suministro = delegateCatastro.buscarSuministro(numInscripcion, true);
      if (suministro != null) {
        Map parametros = new HashMap();
        parametros.put("num_inscripcion", numInscripcion);
        parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        visualizarReporteWeb("pdf", parametros, "Rep_Fac_Historico_Ocurrencias_Facturacion", req,
            res, "HISTÓRICO OCURRENCIAS DE FACTURACIÓN " + numInscripcion);
      } else {
        throw new RuntimeException("SUMINISTRO NO ENCONTRADO");
      }
    } catch (ExceptionComercial ex) {
      verlog.warn("imprimirHistoricoOcurrenciasFacturacion.htm ------- " + ex.toString(), ex);
    } catch (Exception ex) {
      verlog.warn("imprimirHistoricoOcurrenciasFacturacion.htm ------- " + ex.toString(), ex);
    } finally {
      return "#";
    }
  }

  @RequestMapping(value = "buscarOficioRptaBySolicitudParaAutorizarAnulacion.htm")
  public @ResponseBody String buscarOficioRptaBySolicitud(
      @RequestParam(required = true, defaultValue = "") Long numSolicitud) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      TO_SolicitudFactibilidadOficioRpta datosOficio;
      datosOficio = delegateMAC.buscarOficioBySolicitud(numSolicitud);
      serviUsuario.verificarUsuarioProvDist(datosOficio.getId_provincia(),
          datosOficio.getId_distrito());
      TbOficioRptaAnulacionAutorizada tbOficioRptaAnulacionAutorizada =
          delegateMAC.buscarTbOficioRptaAnulacionAutorizadaBySolicitud(numSolicitud);

      Calendar fechaLimite1 = Calendar.getInstance();
      if (datosOficio.getFecha_oficio() != null) {
        fechaLimite1.setTime(new Fecha(datosOficio.getFecha_oficio()).getDate());
      }
      fechaLimite1.add(Calendar.DATE, servicioParametros.getPlazoOficioRespuesta());
      Calendar fechaLimite2 = (Calendar) fechaLimite1.clone();
      fechaLimite2.add(Calendar.DATE, 1);
      Date now = Calendar.getInstance().getTime();

      if (datosOficio.getOficio_numero() == null) {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje(
            "NO SE ENCONTRÓ OFICIO DE RESPUESTA PROVENIENTE DE SOLICITUD " + numSolicitud);
        respuesta.setData("");
      } else if (datosOficio
          .getId_estado_solicitud() == Parametro.IdEstadoAtencionSolicitudT_ANULADO.getInt()) {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("LA SOLICITUD SE ENCUENTRA ANULADA");
        respuesta.setData("");
      } else if (datosOficio.getNum_factibilidad() == null
          && Boolean.FALSE.equals(datosOficio.getFlag_solicitud_cambio_titular())) {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("EL OFICIO DE RESPUESTA " + datosOficio.getOficio()
            + " NO PROVIENE DE UNA SOLICITUD DE ACCESO A LOS SERVICIOS O DE CAMBIO DE TITULAR");
        respuesta.setData("");
      } else if (datosOficio.getContrato() != null) {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta
            .setMensaje("LA SOLICITUD YA TIENE CONTRATO GENERADO Nro " + datosOficio.getContrato());
        respuesta.setData("");
      } else if (datosOficio.getContrato_pendiente() != null
          && !datosOficio.getNum_solicitud().equals(datosOficio.getNum_solicitud_precontrato())
          && !datosOficio.getId_estado_solicitud_confirmacion()
              .equals(Parametro.IdEstadoAtencionSolicitudT_ANULADO.getVal())) {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("LA SOLICITUD YA TIENE SOLICITUD DE CONFIRMACIÓN");
        respuesta.setData("");
      } else if (datosOficio.getId_area_actual_solicitud() == Parametro.IdArea_CLIENTE.getInt()) {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("LA SOLICITUD YA SE ENCUENTRA EN ÁREA : CLIENTE");
        respuesta.setData("");
      } else if (now.after(fechaLimite2.getTime())) {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje(
            "EL PLAZO PARA SOLICITAR LA AUTORIZACIÓN HA EXPIRADO (180 DÍAS), FECHA DE EMISIÓN: "
                + new Fecha(datosOficio.getFecha_oficio()).getFecha() + " , FECHA LÍMITE:  "
                + new Fecha(fechaLimite1.getTime()).getFecha());
        respuesta.setData("");
      } else if (tbOficioRptaAnulacionAutorizada != null
          && new Fecha(tbOficioRptaAnulacionAutorizada.getFechaAutorizacion(),
              Fecha.DATE_FORMAT_DEFAULT).getFecha().equals(
                  new Fecha(Calendar.getInstance().getTime(), Fecha.DATE_FORMAT_DEFAULT).getFecha())
          && !tbOficioRptaAnulacionAutorizada.getFlagAutorizacionUsada()) {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje(
            "EL OFICIO DE RESPUESTA " + datosOficio.getOficio() + ", PROVENIENTE DE LA SOLICITUD "
                + numSolicitud + ", YA TIENE AUTORIZACIÓN DE ANULACIÓN");
        respuesta.setData("");
      } else {
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("SE ENCONTRÓ OFICIO DE RESPUESTA");
        JsonConfig x = new JsonConfig();
        JSON_Util.registrarValorPorDefecto(x, BigInteger.class, null); // los valores null no pasen
                                                                       // como cero
        respuesta.setData(JSONSerializer.toJSON(datosOficio, x).toString());
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarOficionbySolicitud.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarFactibilidadBySolicitud.htm")
  public @ResponseBody String buscarFactibilidadBySolicitud(
      @RequestParam(required = true, defaultValue = "") Long numSolicitud) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      TO_SolicitudFactibilidadOficioRpta datosFactibilidad;
      datosFactibilidad = delegateMAC.buscarFactibilidadBySolicitud(numSolicitud);
      serviUsuario.verificarUsuarioProvDist(datosFactibilidad.getId_provincia(),
          datosFactibilidad.getId_distrito());
      TbFactibilidadAnulacionAutorizada tbFactibilidadAnulacionAutorizada =
          delegateMAC.buscarTbFactibilidadAnulacionAutorizadaBySolicitud(numSolicitud);
      Calendar fechaLimite1 = Calendar.getInstance();
      int plazoLimite = 30;
      String mensajePlazo = "EL PLAZO PARA SOLICITAR LA AUTORIZACIÓN HA EXPIRADO";
      if (datosFactibilidad.getOficio() != null) {// pregunatmos si tuvo generado oficio de
                                                  // respuesta
        fechaLimite1.setTime(new Fecha(datosFactibilidad.getFecha_oficio()).getDate());
        plazoLimite = 180;
        mensajePlazo += " (180 DÍAS DESDE OFICIO DE RESPUESTA), FECHA DE OFICIO: "
            + new Fecha(datosFactibilidad.getFecha_oficio()).getFecha();
      } else if (datosFactibilidad.getFecha_factibilidad() != null) {
        fechaLimite1.setTime(new Fecha(datosFactibilidad.getFecha_factibilidad()).getDate());
        mensajePlazo += " (30 DÍAS), FECHA DE FACTIBILIDAD: "
            + new Fecha(datosFactibilidad.getFecha_factibilidad()).getFecha();
      }
      fechaLimite1.add(Calendar.DATE, plazoLimite);
      Calendar fechaLimite2 = (Calendar) fechaLimite1.clone();
      fechaLimite2.add(Calendar.DATE, 1);
      Date now = Calendar.getInstance().getTime();
      if (datosFactibilidad.getNum_factibilidad() == null) {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta
            .setMensaje("NO SE ENCONTRÓ FACTIBILIDAD PROVENIENTE DE SOLICITUD " + numSolicitud);
        respuesta.setData("");
      } else if (datosFactibilidad
          .getId_estado_solicitud() == Parametro.IdEstadoAtencionSolicitudT_ANULADO.getInt()) {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("LA SOLICITUD SE ENCUENTRA ANULADA");
        respuesta.setData("");
      } else if (datosFactibilidad.getOficio() != null
          && !datosFactibilidad.getFlag_oficio_rpta_anulado()) {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje(
            "LA SOLICITUD TIENE GENERADO OFICIO DE RESPUESTA Nro " + datosFactibilidad.getOficio()
                + ", FECHA DE CREACIÓN " + datosFactibilidad.getFecha_oficio());
        respuesta.setData("");
      } else if (datosFactibilidad.getId_area_actual_solicitud() == Parametro.IdArea_CLIENTE
          .getInt()) {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("LA SOLICITUD YA SE ENCUENTRA EN ÁREA : CLIENTE");
        respuesta.setData("");
      } else if (now.after(fechaLimite2.getTime())) {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje(
            mensajePlazo + " , FECHA LÍMITE:  " + new Fecha(fechaLimite1.getTime()).getFecha());
        respuesta.setData("");
      } else if (tbFactibilidadAnulacionAutorizada != null
          && new Fecha(tbFactibilidadAnulacionAutorizada.getFechaAutorizacion(),
              Fecha.DATE_FORMAT_DEFAULT).getFecha().equals(
                  new Fecha(Calendar.getInstance().getTime(), Fecha.DATE_FORMAT_DEFAULT).getFecha())
          && !tbFactibilidadAnulacionAutorizada.getFlagAutorizacionUsada()) {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("LA FACTIBILIDAD " + datosFactibilidad.getNum_factibilidad()
            + ", PROVENIENTE DE LA SOLICITUD " + numSolicitud
            + ", YA TIENE AUTORIZACIÓN DE ANULACIÓN");
        respuesta.setData("");
      } else {
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("SE ENCONTRÓ FACTIBILIDAD");
        respuesta.setData(JSONSerializer.toJSON(datosFactibilidad).toString());
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarFactibilidadBySolicitud.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "autorizarAnulacionOficioRpta.htm")
  public @ResponseBody String autorizarAnulacionOficioRpta(ModelMap modelo,
      HttpServletRequest request, HttpServletResponse response) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numOficioRpta = Util_Request.getLong(request, "numOficioRpta");
      Long numLocalOficioRpta = Util_Request.getLong(request, "numLocalOficioRpta");
      Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
      Integer anioOficioRpta = Util_Request.getInt(request, "anioOficioRpta");
      String observacion = Util_Request.getString(request, "observacion");
      String flagSolicitudCambioTitular =
          Util_Request.getString(request, "flagSolicitudCambioTitular");

      TbOficioRptaAnulacionAutorizada tbOficioRptaAnulacionAutorizada =
          new TbOficioRptaAnulacionAutorizada();
      tbOficioRptaAnulacionAutorizada.setFechaAutorizacion(Calendar.getInstance().getTime());
      tbOficioRptaAnulacionAutorizada.setIdUsuarioAutorizacion(servicioUsuario.getDniUsuario());
      tbOficioRptaAnulacionAutorizada
          .setNombreUsuarioAutorizacion(servicioUsuario.getUsuarioLogueado());
      tbOficioRptaAnulacionAutorizada
          .setTbOficioRpta(new TbOficioRpta(numOficioRpta, anioOficioRpta));
      tbOficioRptaAnulacionAutorizada.setObservacionAutorizacion(observacion);
      tbOficioRptaAnulacionAutorizada.setOficioNumLocal(numLocalOficioRpta);
      tbOficioRptaAnulacionAutorizada.setNumSolicitud(numSolicitud);

      TbSolicitudServicio tbSolicitud = delegateMAC.buscarSolicitudServicio(numSolicitud);
      TbSeguimientoSolicitudServicio tbSeguimientoSolicitudUltimo =
          delegateMAC.buscarUltimoSeguimientoSolicitudServicio(numSolicitud);
      TbSeguimientoSolicitudServicio tbSeguimientoSolicitud = new TbSeguimientoSolicitudServicio();
      tbSeguimientoSolicitud.setFechaSeguimiento(Calendar.getInstance().getTime());
      tbSeguimientoSolicitud.setFechaTareaRealizada(Calendar.getInstance().getTime());
      tbSeguimientoSolicitud.setIdAreaActualT(tbSeguimientoSolicitudUltimo.getIdAreaSiguienteT());
      tbSeguimientoSolicitud.setTareaAreaActual("SE AUTORIZÁ ANULACIÓN DE OFICIO DE RESPUESTA Nro "
          + String.format("%04d", numLocalOficioRpta) + "-" + anioOficioRpta + " POR USUARIO "
          + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
      tbSeguimientoSolicitud.setTareaAreaSiguiente(
          "ANULAR OFICIO DE RESPUESTA Nro " + String.format("%04d", numLocalOficioRpta) + "-"
              + anioOficioRpta + "(DERIVACIÓN AUTOMÁTICA)");
      tbSeguimientoSolicitud
          .setIdAreaSiguienteT(tbSeguimientoSolicitudUltimo.getIdAreaSiguienteT());
      tbSeguimientoSolicitud.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
      tbSeguimientoSolicitud.setTbSolicitudServicio(tbSolicitud);
      delegateMAC.autorizarAnulacionOficioRpta(tbOficioRptaAnulacionAutorizada,
          (tbSolicitud.getTbSuministro() != null ? tbSolicitud.getTbSuministro().getNumInscripcion()
              : null));
      boolean est = delegateMAC.derivarSolicitud(tbSeguimientoSolicitud);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE AUTORIZÁ LA ANULACIÓN DE OFICIO DE RESPUESTA Nro "
          + String.format("%04d", numLocalOficioRpta) + "-" + anioOficioRpta);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("autorizarAnulacionOficioRpta.htm --------- " + ec.getMessage(), ec);
    } catch (InvocationTargetException ex) {
      verlog.warn(ex.toString(), ex);
      ex.getCause().printStackTrace();
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "autorizarAnulacionFactibilidad.htm")
  public @ResponseBody String autorizarAnulacionFactibilidad(ModelMap modelo,
      HttpServletRequest request, HttpServletResponse response) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numFactibilidad = Util_Request.getLong(request, "numFactibilidad");
      Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
      String observacion = Util_Request.getString(request, "observacion");

      TbFactibilidadAnulacionAutorizada tbFactibilidadAnulacionAutorizada =
          new TbFactibilidadAnulacionAutorizada();
      tbFactibilidadAnulacionAutorizada.setFechaAutorizacion(Calendar.getInstance().getTime());
      tbFactibilidadAnulacionAutorizada.setIdUsuarioAutorizacion(servicioUsuario.getDniUsuario());
      tbFactibilidadAnulacionAutorizada
          .setNombreUsuarioAutorizacion(servicioUsuario.getUsuarioLogueado());
      tbFactibilidadAnulacionAutorizada.setObservacionAutorizacion(observacion);
      tbFactibilidadAnulacionAutorizada.setTbFactibilidad(new TbFactibilidad(numFactibilidad));
      tbFactibilidadAnulacionAutorizada.setNumSolicitud(numSolicitud);

      TbSolicitudServicio tbSolicitud = delegateMAC.buscarSolicitudServicio(numSolicitud);
      TbSeguimientoSolicitudServicio tbSeguimientoSolicitudUltimo =
          delegateMAC.buscarUltimoSeguimientoSolicitudServicio(numSolicitud);
      TbSeguimientoSolicitudServicio tbSeguimientoSolicitud = new TbSeguimientoSolicitudServicio();
      tbSeguimientoSolicitud.setFechaSeguimiento(Calendar.getInstance().getTime());
      tbSeguimientoSolicitud.setFechaTareaRealizada(Calendar.getInstance().getTime());
      tbSeguimientoSolicitud.setIdAreaActualT(tbSeguimientoSolicitudUltimo.getIdAreaSiguienteT());
      tbSeguimientoSolicitud.setTareaAreaActual(
          "SE AUTORIZÁ ANULACIÓN DE FACTIBILIDAD Nro " + numFactibilidad + " POR USUARIO "
              + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
      tbSeguimientoSolicitud.setTareaAreaSiguiente("ANULAR FACTIBILIDAD (DERIVACIÓN AUTOMÁTICA)");
      tbSeguimientoSolicitud
          .setIdAreaSiguienteT(tbSeguimientoSolicitudUltimo.getIdAreaSiguienteT());
      tbSeguimientoSolicitud.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
      tbSeguimientoSolicitud.setTbSolicitudServicio(tbSolicitud);
      delegateMAC.autorizarAnulacionFactibilidad(tbFactibilidadAnulacionAutorizada,
          (tbSolicitud.getTbSuministro() != null ? tbSolicitud.getTbSuministro().getNumInscripcion()
              : null));
      boolean est = delegateMAC.derivarSolicitud(tbSeguimientoSolicitud);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE AUTORIZÁ LA ANULACIÓN DE FACTIBILIDAD Nro " + numFactibilidad);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("autorizarAnulacionFactibilidad.htm --------- " + ec.getMessage(), ec);
    } catch (InvocationTargetException ex) {
      verlog.warn(ex.toString(), ex);
      ex.getCause().printStackTrace();
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarOficioRptaParaAnularBySolicitud.htm")
  public @ResponseBody String buscarOficioRptaParaAnularBySolicitud(
      @RequestParam(required = true, defaultValue = "") Long numSolicitud) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      TO_SolicitudFactibilidadOficioRpta datosOficio;
      TbOficioRptaAnulacionAutorizada tbOficioRptaAnulacionAutorizada =
          delegateMAC.buscarTbOficioRptaAnulacionAutorizadaBySolicitud(numSolicitud);
      if (tbOficioRptaAnulacionAutorizada == null) {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje(
            "NO SE ENCONTRÓ AUTORIZACIÓN DE ANULACIÓN PENDIENTE PARA OFICIO DE RESPUESTA PROVENIENTE DE SOLICITUD "
                + numSolicitud);
        respuesta.setData("");
      } else if (tbOficioRptaAnulacionAutorizada.getFlagAutorizacionUsada() == true) {
        respuesta.setId(TO_Respuesta.FRACASO);// aqui
        respuesta.setMensaje("OFICIO DE RESPUESTA Nro "
            + String.format("%04d",
                tbOficioRptaAnulacionAutorizada.getTbOficioRpta().getOficioNumLocal())
            + "-"
            + tbOficioRptaAnulacionAutorizada.getTbOficioRpta().getTbOficioRptaPK().getOficioAnio()
            + " DE LA SOLICITUD Nro " + numSolicitud + " HA SIDO ANULADO POR USUARIO "
            + tbOficioRptaAnulacionAutorizada.getIdUsuarioAnulacion() + " - "
            + tbOficioRptaAnulacionAutorizada.getNombreUsuarioAnulacion());
        respuesta.setData("");
      } else {
        datosOficio = delegateMAC.buscarOficioBySolicitud(numSolicitud);
        serviUsuario.verificarUsuarioProvDist(datosOficio.getId_provincia(),
            datosOficio.getId_distrito());

        Calendar fechaLimite1 = Calendar.getInstance();
        if (datosOficio.getFecha_oficio() != null) {
          fechaLimite1
              .setTime(new Fecha(tbOficioRptaAnulacionAutorizada.getFechaAutorizacion()).getDate());
        }
        Calendar fechaLimite2 = (Calendar) fechaLimite1.clone();
        fechaLimite2.add(Calendar.DATE, 1);
        Date now = Calendar.getInstance().getTime();

        if (datosOficio.getFlag_oficio_rpta_anulado()) {
          respuesta.setId(TO_Respuesta.FRACASO);
          respuesta.setMensaje("EL OFICIO DE RESPUESTA SE ENCUENTRA ANULADO");
          respuesta.setData("");
        } else if (datosOficio
            .getId_estado_solicitud() == Parametro.IdEstadoAtencionSolicitudT_ANULADO.getInt()) {
          respuesta.setId(TO_Respuesta.FRACASO);
          respuesta.setMensaje("LA SOLICITUD SE ENCUENTRA ANULADA");
          respuesta.setData("");
        } else if (datosOficio.getNum_factibilidad() == null
            && Boolean.FALSE.equals(datosOficio.getFlag_solicitud_cambio_titular())) {
          respuesta.setId(TO_Respuesta.FRACASO);
          respuesta.setMensaje("EL OFICIO DE RESPUESTA " + datosOficio.getOficio()
              + " NO PROVIENE DE UNA SOLICITUD DE ACCESO A LOS SERVICIOS O DE CAMBIO DE TITULAR");
          respuesta.setData("");
        } else if (datosOficio.getContrato() != null) {
          respuesta.setId(TO_Respuesta.FRACASO);
          respuesta.setMensaje("LA SOLICITUD YA TIENE CONTRATO GENERADO");
          respuesta.setData("");
        } else if (datosOficio.getContrato_pendiente() != null
            && !datosOficio.getNum_solicitud().equals(datosOficio.getNum_solicitud_precontrato())
            && !datosOficio.getId_estado_solicitud_confirmacion()
                .equals(Parametro.IdEstadoAtencionSolicitudT_ANULADO.getVal())) {
          respuesta.setId(TO_Respuesta.FRACASO);
          respuesta.setMensaje("LA SOLICITUD YA TIENE SOLICITUD DE CONFIRMACIÓN");
          respuesta.setData("");
        } else if (datosOficio.getId_area_actual_solicitud() == Parametro.IdArea_CLIENTE.getInt()) {
          respuesta.setId(TO_Respuesta.FRACASO);
          respuesta.setMensaje("LA SOLICITUD YA SE ENCUENTRA EN ÁREA : CLIENTE");
          respuesta.setData("");
        } else if (!Fecha.esIgualAFecha(tbOficioRptaAnulacionAutorizada.getFechaAutorizacion(),
            Calendar.getInstance().getTime())) {
          respuesta.setId(TO_Respuesta.FRACASO);
          respuesta.setMensaje(
              "EL PLAZO PARA ANULAR OFICIO DE RESPUESTA HA EXPIRADO (SÓLO VÁLIDO POR 1 DÍA), FECHA DE AUTORIZACIÓN: "
                  + new Fecha(tbOficioRptaAnulacionAutorizada.getFechaAutorizacion()).getFecha()
                  + " , FECHA LÍMITE:  " + new Fecha(fechaLimite1.getTime()).getFecha());
          respuesta.setData("");
        } else {
          respuesta.setId(TO_Respuesta.EXITO);
          respuesta.setMensaje("SE ENCONTRÓ OFICIO DE RESPUESTA PARA ANULAR");
          respuesta.setData(JSONSerializer.toJSON(datosOficio).toString());
        }
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarOficioRptaParaAnularBySolicitud.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarFactibilidadParaAnularBySolicitud.htm")
  public @ResponseBody String buscarFactibilidadParaAnularBySolicitud(
      @RequestParam(required = true, defaultValue = "") Long numSolicitud) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      TO_SolicitudFactibilidadOficioRpta datosFactibilidad;
      TbFactibilidadAnulacionAutorizada tbFactibilidadAnulacionAutorizada =
          delegateMAC.buscarTbFactibilidadAnulacionAutorizadaBySolicitud(numSolicitud);

      if (tbFactibilidadAnulacionAutorizada == null) {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje(
            "NO SE ENCONTRÓ AUTORIZACIÓN DE ANULACIÓN PENDIENTE PARA FACTIBILIDAD PROVENIENTE DE SOLICITUD "
                + numSolicitud);
        respuesta.setData("");
      } else if (tbFactibilidadAnulacionAutorizada.getFlagAutorizacionUsada() == true) {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("FACTIBILIDAD Nro "
            + tbFactibilidadAnulacionAutorizada.getTbFactibilidad().getNumFactibilidad()
            + " DE LA SOLICITUD Nro " + numSolicitud + " HA SIDO ANULADA POR USUARIO "
            + tbFactibilidadAnulacionAutorizada.getIdUsuarioAnulacion() + " - "
            + tbFactibilidadAnulacionAutorizada.getNombreUsuarioAnulacion());
        respuesta.setData("");
      } else {
        datosFactibilidad = delegateMAC.buscarFactibilidadBySolicitud(numSolicitud);
        serviUsuario.verificarUsuarioProvDist(datosFactibilidad.getId_provincia(),
            datosFactibilidad.getId_distrito());

        Calendar fechaLimite1 = Calendar.getInstance();
        if (datosFactibilidad.getFecha_factibilidad() != null) {
          fechaLimite1.setTime(
              new Fecha(tbFactibilidadAnulacionAutorizada.getFechaAutorizacion()).getDate());
        }

        Calendar fechaLimite2 = (Calendar) fechaLimite1.clone();
        fechaLimite2.add(Calendar.DATE, 1);
        Date now = Calendar.getInstance().getTime();

        if (datosFactibilidad.getFlag_factibilidad_anulada()) {
          respuesta.setId(TO_Respuesta.FRACASO);
          respuesta.setMensaje("LA FACTIBILIDAD SE ENCUENTRA ANULADA");
          respuesta.setData("");
        } else if (datosFactibilidad
            .getId_estado_solicitud() == Parametro.IdEstadoAtencionSolicitudT_ANULADO.getInt()) {
          respuesta.setId(TO_Respuesta.FRACASO);
          respuesta.setMensaje("LA SOLICITUD SE ENCUENTRA ANULADA");
          respuesta.setData("");
        } else if (datosFactibilidad.getOficio() != null
            && !datosFactibilidad.getFlag_oficio_rpta_anulado()) {
          respuesta.setId(TO_Respuesta.FRACASO);
          respuesta.setMensaje("LA SOLICITUD YA TIENE GENERADO OFICIO DE RESPUESTA Nro "
              + datosFactibilidad.getOficio() + ", FECHA DE CREACIÓN "
              + datosFactibilidad.getFecha_oficio());
          respuesta.setData("");
        } else if (datosFactibilidad.getId_area_actual_solicitud() == Parametro.IdArea_CLIENTE
            .getInt()) {
          respuesta.setId(TO_Respuesta.FRACASO);
          respuesta.setMensaje("LA SOLICITUD YA SE ENCUENTRA EN ÁREA : CLIENTE");
          respuesta.setData("");
        } else if (now.after(fechaLimite2.getTime())) {
          respuesta.setId(TO_Respuesta.FRACASO);
          respuesta.setMensaje(
              "EL PLAZO PARA ANULAR LA FACTIBILIDAD HA EXPIRADO (1 DÍA), FECHA DE AUTORIZACIÓN: "
                  + new Fecha(tbFactibilidadAnulacionAutorizada.getFechaAutorizacion()).getFecha()
                  + " , FECHA LÍMITE:  " + new Fecha(fechaLimite1.getTime()).getFecha());
          respuesta.setData("");
        } else {
          respuesta.setId(TO_Respuesta.EXITO);
          respuesta.setMensaje("SE ENCONTRÓ FACTIBILIDAD PARA ANULAR");
          respuesta.setData(JSONSerializer.toJSON(datosFactibilidad).toString());
        }
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarFactibilidadParaAnularBySolicitud.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "anularOficioRpta.htm")
  public @ResponseBody String anularOficioRpta(ModelMap modelo, HttpServletRequest request,
      HttpServletResponse response) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numLocalOficioRpta = Util_Request.getLong(request, "numLocalOficioRpta");
      Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
      Integer anioOficioRpta = Util_Request.getInt(request, "anioOficioRpta");
      String observacion = Util_Request.getString(request, "observacion");

      TbOficioRptaAnulacionAutorizada tbOficioRptaAnulacionAutorizada =
          delegateMAC.buscarTbOficioRptaAnulacionAutorizadaBySolicitud(numSolicitud);
      tbOficioRptaAnulacionAutorizada.setFechaAnulacion(Calendar.getInstance().getTime());
      tbOficioRptaAnulacionAutorizada.setIdUsuarioAnulacion(servicioUsuario.getDniUsuario());
      tbOficioRptaAnulacionAutorizada
          .setNombreUsuarioAnulacion(servicioUsuario.getUsuarioLogueado());
      tbOficioRptaAnulacionAutorizada.setObservacionAnulacion(observacion);
      tbOficioRptaAnulacionAutorizada.setFlagAutorizacionUsada(true);

      TbSolicitudServicio tbSolicitud = delegateMAC.buscarSolicitudServicio(numSolicitud);
      TbSeguimientoSolicitudServicio tbSeguimientoSolicitudUltimo =
          delegateMAC.buscarUltimoSeguimientoSolicitudServicio(numSolicitud);
      TbSeguimientoSolicitudServicio tbSeguimientoSolicitud = new TbSeguimientoSolicitudServicio();
      tbSeguimientoSolicitud.setFechaSeguimiento(Calendar.getInstance().getTime());
      tbSeguimientoSolicitud.setFechaTareaRealizada(Calendar.getInstance().getTime());
      tbSeguimientoSolicitud.setIdAreaActualT(tbSeguimientoSolicitudUltimo.getIdAreaSiguienteT());
      tbSeguimientoSolicitud.setTareaAreaActual("SE REALIZÓ ANULACIÓN DE OFICIO DE RESPUESTA Nro "
          + String.format("%04d", numLocalOficioRpta) + "-" + anioOficioRpta + " POR USUARIO "
          + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
      tbSeguimientoSolicitud.setTareaAreaSiguiente("CONTINUAR PROCESO (DERIVACIÓN AUTOMÁTICA)");
      tbSeguimientoSolicitud.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
      tbSeguimientoSolicitud.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
      tbSeguimientoSolicitud.setTbSolicitudServicio(tbSolicitud);
      delegateMAC.anularOficioRpta(tbOficioRptaAnulacionAutorizada,
          (tbSolicitud.getTbSuministro() != null ? tbSolicitud.getTbSuministro().getNumInscripcion()
              : null));
      boolean est = delegateMAC.derivarSolicitud(tbSeguimientoSolicitud);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE ANULÓ CORRECTAMENTE EL OFICIO DE RESPUESTA Nro "
          + String.format("%04d", numLocalOficioRpta) + "-" + anioOficioRpta);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("autorizarAnulacionOficioRpta.htm --------- " + ec.getMessage(), ec);
    } catch (InvocationTargetException ex) {
      verlog.warn(ex.toString(), ex);
      ex.getCause().printStackTrace();
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "anularFactibilidad.htm")
  public @ResponseBody String anularFactibilidad(ModelMap modelo, HttpServletRequest request,
      HttpServletResponse response) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numFactibilidad = Util_Request.getLong(request, "numFactibilidad");
      Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
      String observacion = Util_Request.getString(request, "observacion");

      TbFactibilidadAnulacionAutorizada tbFactibilidadAnulacionAutorizada =
          delegateMAC.buscarTbFactibilidadAnulacionAutorizadaBySolicitud(numSolicitud);
      tbFactibilidadAnulacionAutorizada.setFechaAnulacion(Calendar.getInstance().getTime());
      tbFactibilidadAnulacionAutorizada.setIdUsuarioAnulacion(servicioUsuario.getDniUsuario());
      tbFactibilidadAnulacionAutorizada
          .setNombreUsuarioAnulacion(servicioUsuario.getUsuarioLogueado());
      tbFactibilidadAnulacionAutorizada.setObservacionAnulacion(observacion);
      tbFactibilidadAnulacionAutorizada.setFlagAutorizacionUsada(true);

      TbSolicitudServicio tbSolicitud = delegateMAC.buscarSolicitudServicio(numSolicitud);
      TbSeguimientoSolicitudServicio tbSeguimientoSolicitudUltimo =
          delegateMAC.buscarUltimoSeguimientoSolicitudServicio(numSolicitud);
      TbSeguimientoSolicitudServicio tbSeguimientoSolicitud = new TbSeguimientoSolicitudServicio();
      tbSeguimientoSolicitud.setFechaSeguimiento(Calendar.getInstance().getTime());
      tbSeguimientoSolicitud.setFechaTareaRealizada(Calendar.getInstance().getTime());
      tbSeguimientoSolicitud.setIdAreaActualT(tbSeguimientoSolicitudUltimo.getIdAreaSiguienteT());
      tbSeguimientoSolicitud.setTareaAreaActual(
          "SE REALIZÓ ANULACIÓN DE FACTIBILIDAD Nro " + numFactibilidad + " POR USUARIO "
              + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
      tbSeguimientoSolicitud.setTareaAreaSiguiente("CONTINUAR PROCESO (DERIVACIÓN AUTOMÁTICA)");
      tbSeguimientoSolicitud.setIdAreaSiguienteT(Parametro.IdArea_OPERACIONAL.getVal());
      tbSeguimientoSolicitud.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
      tbSeguimientoSolicitud.setTbSolicitudServicio(tbSolicitud);
      delegateMAC.anularFactibilidad(tbFactibilidadAnulacionAutorizada,
          (tbSolicitud.getTbSuministro() != null ? tbSolicitud.getTbSuministro().getNumInscripcion()
              : null));
      boolean est = delegateMAC.derivarSolicitud(tbSeguimientoSolicitud);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE ANULÓ CORRECTAMENTE LA FACTIBILIDAD Nro " + numFactibilidad);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("anularFactibilidad.htm --------- " + ec.getMessage(), ec);
    } catch (InvocationTargetException ex) {
      verlog.warn(ex.toString(), ex);
      ex.getCause().printStackTrace();
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarSolicitudServicioByNumSolicitud.htm")
  public @ResponseBody String buscarSolicitudServicioByNumSolicitud(
      @RequestParam(required = true, defaultValue = "") Long numSolicitud) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      TbSolicitudServicio tbSolicitudServicio = delegateMAC.buscarSolicitudServicio(numSolicitud);

      List<TbSolicitudServiciosSolicitados> lista =
          delegateMAC.buscarSolicitudServiciosSolicitados(numSolicitud);
      JSONObject objeto = new JSONObject();
      if (tbSolicitudServicio == null) {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("NO SE ENCONTRÓ SOLICITUD Nro " + numSolicitud);
        respuesta.setData("");
      } else if (lista == null) {
        respuesta.setId(TO_Respuesta.FRACASO);// aqui
        respuesta.setMensaje("NO CUENTA CON SERVICIOS SOLICITADOS");
        respuesta.setData("");
      } else if (lista.get(0).getTbServicio()
          .getNumServicio() == Parametro.SERVICIO_RegulaInternaFacturacion.getInt()
          || lista.get(0).getTbServicio()
              .getNumServicio() == Parametro.SERVICIO_RegulaInternaCobranza.getInt()
          || lista.get(0).getTbServicio()
              .getNumServicio() == Parametro.SERVICIO_RegulaInternaMedicion.getInt()
          || lista.get(0).getTbServicio()
              .getNumServicio() == Parametro.SERVICIO_RegulaInternaCatastro.getInt()
          || lista.get(0).getTbServicio()
              .getNumServicio() == Parametro.SERVICIO_DevolucionDePagoCheque.getInt()
          || lista.get(0).getTbServicio()
              .getNumServicio() == Parametro.SERVICIO_DevolucionDePagoCompensacion.getInt()) {
        Boolean esSolicitudDevolucion = lista.get(0).getTbServicio()
            .getNumServicio() == Parametro.SERVICIO_DevolucionDePagoCheque.getInt()
            || lista.get(0).getTbServicio()
                .getNumServicio() == Parametro.SERVICIO_DevolucionDePagoCompensacion.getInt();
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("SE ENCONTRÓ SOLICITUD DE REGULARIZACIÓN INTERNA");
        objeto.put("numInscripcion",
            (esSolicitudDevolucion)
                ? ((tbSolicitudServicio.getTbSuministro() == null) ? null
                    : tbSolicitudServicio.getTbSuministro().getNumInscripcion())
                : tbSolicitudServicio.getTbSuministro().getNumInscripcion());
        objeto.put("servicioSolicitado", lista.get(0).getTbServicio().getDescripcion());
        objeto.put("flagSolicitudDevolucionPago",
            (lista.get(0).getTbServicio()
                .getNumServicio() == Parametro.SERVICIO_DevolucionDePagoCheque.getInt()
                || lista.get(0).getTbServicio()
                    .getNumServicio() == Parametro.SERVICIO_DevolucionDePagoCompensacion.getInt()));
        respuesta.setData(JSONSerializer.toJSON(objeto).toString());
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("SOLICITUD Nro " + numSolicitud
            + " NO ES DE REGULARIZACIÓN INTERNA DE CATASTRO, COBRANZA, FACTURACIÓN O MEDICIÓN");
        respuesta.setData("");
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarSolicitudServicioByNumSolicitud.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "imprimirMonitoreoReclamos.htm")
  public @ResponseBody String imprimirMonitoreoReclamos(ModelMap modelo, HttpServletRequest request,
      HttpServletResponse response) {
    try {
      long numDoc = Util_Request.getLong(request, "numDoc");
      String tipoDoc = Util_Request.getString(request, "tipoDoc");
      String idAreaSig = Util_Request.getString(request, "idAreaSig");
      int idProvincia = Util_Request.getInt(request, "idProvincia");
      int idDistrito = Util_Request.getInt(request, "idDistrito");
      String fechaInicial = Util_Request.getString(request, "fechaInicial");
      fechaInicial = ((fechaInicial == null) ? ("") : (fechaInicial));
      String fechaFinal = Util_Request.getString(request, "fechaFinal");
      Integer estadoProblema = Util_Request.getInt(request, "estadoProblema");
      fechaFinal = ((fechaFinal == null) ? ("") : (fechaFinal));
      Parametro tipoReclamo = Parametro.getTipoDocumentoReclamo(tipoDoc);
      boolean todos = Util_Request.getBoolean(request, "todos");
      String format = Util_Request.getString(request, "format");
      if (todos) {
        idAreaSig = "";
      }
      List<ca_TableBeanBinding_ReclamosPendientes> listaPendienteses =
          delegateReclamos.obtenerReclamosPendientes(numDoc, tipoReclamo, idAreaSig, idProvincia,
              idDistrito, fechaInicial, fechaFinal, estadoProblema);
      Collections.sort(listaPendienteses, new Comparator<ca_TableBeanBinding_ReclamosPendientes>() {
        @Override
        public int compare(ca_TableBeanBinding_ReclamosPendientes o1,
            ca_TableBeanBinding_ReclamosPendientes o2) {
          if (((Integer) o1.getIdEstadoTiempoAtencion())
              .equals((Integer) o2.getIdEstadoTiempoAtencion())) {
            return ((Integer) o2.getTiempoAtencionCola())
                .compareTo((Integer) o1.getTiempoAtencionCola());
          } else {
            return ((Integer) o2.getIdEstadoTiempoAtencion())
                .compareTo((Integer) o1.getIdEstadoTiempoAtencion());
          }
        }
      });
      Map parametros = new HashMap();
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      parametros.put("tipoDoc", tipoDoc);
      parametros.put("idAreaSig", idAreaSig);
      parametros.put("fechaInicial", fechaInicial);
      parametros.put("fechaFinal", fechaFinal);
      parametros.put("idProvincia", idProvincia);
      parametros.put("idDistrito", idDistrito);
      parametros.put("descProvincia", servicioUsuario.getDescripcionProvincia(idProvincia));
      parametros.put("descDistrito",
          servicioUsuario.getDescripcionDistrito(idProvincia, idDistrito));
      parametros.put("estadoProblema", estadoProblema == null ? ""
          : Parametro.getEstadoProblema(estadoProblema.toString()).getDescripcion());
      if (format.equals("xls")) {
        parametros.put("flag_excel", true);
      } else if (format.equals("pdf")) {
        parametros.put("flag_excel", false);
      }
      generarReporteWebSinConexion(format, parametros, "Rep_Mac_MonitoreoAvanceReclamos.jasper",
          "MONITOREO DE AVANCE DE RECLAMOS", listaPendienteses, request, response);
    } catch (ExceptionComercial ex) {
      verlog.warn("imprimirMonitoreoReclamos.htm ------- " + ex.toString(), ex);
    } catch (Exception ex) {
      verlog.warn("imprimirMonitoreoReclamos.htm ------- " + ex.toString(), ex);
    } finally {
      return "#";
    }
  }

  @RequestMapping(value = "buscarRecibosFacturacionByReclamo.htm")
  public @ResponseBody String buscarRecibosFacturacionByReclamo(ModelMap modelo,
      HttpServletRequest request, HttpServletResponse response) {
    TO_Respuesta respuesta = new TO_Respuesta();
    String listaMeses = null;
    try {
      long numReclamo = Util_Request.getLong(request, "numReclamo");
      listaMeses = delegateReclamos.buscarRecibosFacturacionByReclamo(numReclamo);
      if (listaMeses != null) {
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setData(listaMeses);
        respuesta
            .setMensaje("SE ENCONTRÓ " + JSONArray.fromObject(listaMeses).size() + " RECIBO(S)");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setData("");
        respuesta.setMensaje("NO SE ENCONTRÓ RECIBOS RECLAMADOS EN RECLAMO Nro " + numReclamo);
      }
    } catch (ExceptionComercial ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.getMessage());
      verlog.warn(ex.toString(), ex);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "imprimirOficioRefacturacion.htm")
  public @ResponseBody String imprimirOficioRefacturacion(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    Long idCorrReclamo = Util_Request.getLong(req, "idCorrReclamo");
    Boolean duplicado = Util_Request.getBoolean(req, "duplicado");
    try {
      TbReclamo tbReclamo = delegateReclamos.buscarTbReclamo(idCorrReclamo);
      if (tbReclamo != null) {
        Map parametros = new HashMap();
        parametros.put("id_corr_reclamo", idCorrReclamo);
        parametros.put("flag_duplicado", (duplicado != null ? duplicado : false));
        parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        visualizarReporteWeb("pdf", parametros, "Rep_Mac_OficioRefacturacion", req, res,
            "OFICIO REFACTURACIÓN DE RECLAMO Nro " + idCorrReclamo);
      } else {
        throw new RuntimeException("RECLAMO NO ENCONTRADO");
      }
    } catch (ExceptionComercial ex) {
      verlog.warn("imprimirOficioRefacturacion.htm ------- " + ex.toString(), ex);
    } catch (Exception ex) {
      verlog.warn("imprimirOficioRefacturacion.htm ------- " + ex.toString(), ex);
    } finally {
      return "#";
    }
  }

  @RequestMapping(value = "imprimirInformeTecnicoOperacional.htm")
  public @ResponseBody String imprimirInformeTecnicoOperacional(ModelMap modelo,
      HttpServletRequest req, HttpServletResponse res) {
    Long numReclamo = Util_Request.getLong(req, "numReclamo");
    Boolean duplicado = Util_Request.getBoolean(req, "duplicado");
    try {
      TbInformeTecnicoOperacional tbInforme =
          delegateMAC.buscarInformeOperacionalByNumReclamo(numReclamo);
      if (tbInforme != null) {
        Map parametros = new HashMap();
        parametros.put("num_informe", tbInforme.getIdCorrInformeTec());
        parametros.put("duplicado", (duplicado != null ? duplicado : false));
        parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        visualizarReporteWeb("pdf", parametros, "Rep_Ope_informe_tecnico_operacional", req, res,
            "INFORME TECNICO OPERACIONAL Nro " + tbInforme.getIdCorrInformeTec()
                + " DE RECLAMO Nro " + numReclamo);
      } else {
        throw new RuntimeException("INFORME TECNICO OPERACIONAL NO ENCONTRADO");
      }
    } catch (ExceptionComercial ex) {
      verlog.warn("imprimirInformeTecnicoOperacional.htm ------- " + ex.toString(), ex);
    } catch (Exception ex) {
      verlog.warn("imprimirInformeTecnicoOperacional.htm ------- " + ex.toString(), ex);
    } finally {
      return "#";
    }
  }

  @RequestMapping(value = "buscarDatosDocumentoNotificar.htm")
  public @ResponseBody String buscarDatosDocumentoNotificar(
      @RequestParam(required = true, defaultValue = "") Integer idTipoDocumentoNotificarT,
      @RequestParam(required = true, defaultValue = "") Long numDocumento,
      @RequestParam(required = true, defaultValue = "") Integer caso) {
    TO_Respuesta respuesta = new TO_Respuesta();
    boolean esParaImprimirDuplicado = Boolean.FALSE;
    try {
      DatosDocumentoNotificar ddn = delegateMAC.buscarDatosDocumentoNotificar(
          idTipoDocumentoNotificarT, numDocumento, esParaImprimirDuplicado);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE ENCONTRÓ DATOS DEL DOCUMENTO INGRESADO");
      JsonConfig x = new JsonConfig();
      JSON_Util.registrarValorPorDefecto(x, Long.class, null); // los valores null no pasen como
                                                               // cero
      respuesta.setData(JSONSerializer.toJSON(ddn, x).toString());
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDatosDocumentoNotificar.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "obtenerNotificaciones.htm")
  public @ResponseBody String obtenerNotificaciones(HttpServletRequest request) throws Exception {
    Long idCorrDocumentoNotificar = Util_Request.getLong(request, "idCorrDocumentoNotificar");
    String idTipoDocumentoNotificarT = Util_Request.getString(request, "idTipoDocumentoNotificarT");
    Integer mes = Util_Request.getInt(request, "mes");
    Integer anio = Util_Request.getInt(request, "anio");
    TO_Respuesta respuesta = new TO_Respuesta();
    List<TbNotificacion> listaTbNotificacion;
    JSONArray listaNotificaciones = new JSONArray();
    try {
      listaTbNotificacion = delegateReclamos.obtenerNotificaciones(idTipoDocumentoNotificarT,
          idCorrDocumentoNotificar, mes, anio);
      if (listaTbNotificacion != null && !listaTbNotificacion.isEmpty()) {
        Collections.sort(listaTbNotificacion, new Comparator<TbNotificacion>() {
          @Override
          public int compare(TbNotificacion o1, TbNotificacion o2) {
            return o1.getNumeroVisita() - o2.getNumeroVisita();
          }
        });
        for (TbNotificacion tbNotificacion : listaTbNotificacion) {
          JSONObject jsono = new JSONObject();
          jsono.put("id_corr_notificacion", tbNotificacion.getIdCorrNotificacion());
          jsono.put("fecha_registro", tbNotificacion.getFechaRegistro());
          jsono.put("numero_visita", tbNotificacion.getNumeroVisita());
          jsono.put("flag_notificacion_sede", tbNotificacion.getFlagNotificacionSede());
          jsono.put("flag_predio_desocupado", tbNotificacion.getFlagPredioDesocupado());
          jsono.put("flag_predio_equivocado", tbNotificacion.getFlagPredioEquivocado());
          jsono.put("flag_predio_inexistente", tbNotificacion.getFlagPredioInexistente());
          jsono.put("fecha_notificacion", Fecha.cambiarFormatoInmediato(
              tbNotificacion.getFechaNotificacion(), Fecha.DATE_FORMAT_DEFAULT));
          jsono.put("hora_notificacion", (((tbNotificacion.getIdTipoDocumentoNotificarT()
              .equals(Parametro.idTipoDocumentoNotificar_INSPECCION_INTERNA_EXTERNA_CONSUMO_ATIPICO
                  .getVal())
              || tbNotificacion.getIdTipoDocumentoNotificarT().equals(
                  Parametro.idTipoDocumentoNotificar_REPARACION_FUGA_CONSUMO_ATIPICO.getVal()))
              && ("12:00 AM")
                  .equals((new Fecha(tbNotificacion.getFechaNotificacion())).getHoraFormateada()))
                      ? ""
                      : Fecha.cambiarFormatoInmediato(tbNotificacion.getFechaNotificacion(),
                          Fecha.HORA_FORMAT_LOCALE)));
          jsono.put("id_usuario_notificacion", tbNotificacion.getIdUsuarioNotificacion());
          jsono.put("nombre_usuario_notificacion", tbNotificacion.getNombreUsuarioNotificacion());
          jsono.put("id_tipo_entrega_notificacion_t",
              tbNotificacion.getIdTipoEntregaNotificacionT());
          jsono.put("id_tipo_documento_cliente_recepcion_notificacion_t",
              tbNotificacion.getIdTipoDocumentoClienteRecepcionNotificacionT());
          jsono.put("id_cliente_recepcion_notificacion",
              tbNotificacion.getIdClienteRecepcionNotificacion());
          jsono.put("nombre_cliente_recepcion_notificacion",
              tbNotificacion.getNombreClienteRecepcionNotificacion());
          jsono.put("numero_cedula_notificacion", tbNotificacion.getNumeroCedulaNotificacion());
          jsono.put("caracteristicas_fachada", tbNotificacion.getCaracteristicasFachada());
          jsono.put("numero_suministro_energia_electrica",
              tbNotificacion.getNumeroSuministroEnergiaElectrica());
          jsono.put("observacion_notificacion", tbNotificacion.getObservacionNotificacion());
          jsono.put("fecha_programada",
              (tbNotificacion.getFechaProgramada() == null ? ""
                  : Fecha.cambiarFormatoInmediato(tbNotificacion.getFechaProgramada(),
                      Fecha.DATE_FORMAT_DEFAULT)));
          jsono.put("hora_programada",
              (tbNotificacion.getFechaProgramada() == null ? ""
                  : Fecha.cambiarFormatoInmediato(tbNotificacion.getFechaProgramada(),
                      Fecha.HORA_FORMAT_LOCALE)));
          listaNotificaciones.add(jsono);
        }
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setData(listaNotificaciones.toString());
        respuesta.setMensaje("SE ENCONTRÓ NOTIFICACIONES");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setData("");
        respuesta.setMensaje("NO SE ENCONTRÓ NOTIFICACIONES, PROCEDA A REGISTRAR");
      }
    } catch (Exception ex) {
      respuesta.setMensaje("EXCEPCIÓN: " + ex.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn("obtenerNotificaciones.htm --------", ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "guardarNotificador.htm")
  public @ResponseBody String registrarNotificador(ModelMap modelo, HttpServletRequest req) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String dni = Util_Request.getString(req, "dni");
      String nombre = Util_Request.getString(req, "nombre");
      Integer idProvincia = Util_Request.getInt(req, "idProvincia");
      Integer idDistrito = Util_Request.getInt(req, "idDistrito");
      Boolean habilitado = Util_Request.getBoolean(req, "habilitado");
      Boolean isUpdate = Util_Request.getBoolean(req, "isUpdate");
      if (Boolean.FALSE.equals(isUpdate)) {
        TbNotificador notificador =
            delegateMAC.buscarNotificador(Parametro.IdTipoDocumentoT_DNI.getVal(), dni);
        if (notificador != null) {
          respuesta.setId(TO_Respuesta.FRACASO);
          respuesta.setMensaje("YA SE TIENE REGISTRADO NOTIFICADOR CON DNI Nro " + dni);
        } else {
          notificador = new TbNotificador();
          notificador.setTbNotificadorPK(
              new TbNotificadorPK(Parametro.IdTipoDocumentoT_DNI.getVal(), dni));
          notificador.setFechaAlta(Calendar.getInstance().getTime());
          notificador.setFlagHabilitado(habilitado);
          notificador.setNombreNotificador(nombre);
          notificador.setIdProvincia(idProvincia);
          notificador.setIdDistrito(idDistrito);
          delegateMAC.guardarTbNotificador(notificador);
          respuesta.setId(TO_Respuesta.EXITO);
          respuesta.setMensaje("EL NOTIFICADOR SE REGISTRO SATISFACTORIAMENTE");
        }
      } else {
        TbNotificador notificador =
            delegateMAC.buscarNotificador(Parametro.IdTipoDocumentoT_DNI.getVal(), dni);
        if (notificador != null) {
          notificador.setTbNotificadorPK(
              new TbNotificadorPK(Parametro.IdTipoDocumentoT_DNI.getVal(), dni));
          notificador.setFechaAlta(Calendar.getInstance().getTime());
          notificador.setFlagHabilitado(habilitado);
          notificador.setNombreNotificador(nombre);
          notificador.setIdProvincia(idProvincia);
          notificador.setIdDistrito(idDistrito);
          delegateMAC.guardarTbNotificador(notificador);
          respuesta.setId(TO_Respuesta.EXITO);
          respuesta.setMensaje("EL NOTIFICADOR SE ACTUALIZO SATISFACTORIAMENTE");
        } else {
          respuesta.setId(TO_Respuesta.FRACASO);
          respuesta.setMensaje("NO SE ENCONTRÓ NOTIFICADOR REGISTRADO CON DNI Nro " + dni);
        }
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("registrarNotificador.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      respuesta.setMensaje("EXCEPCI&Oacute;N " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "getListaNotificador.htm")
  public @ResponseBody String getListaListaNotificador(ModelMap modelo,
      HttpServletRequest request) {

    List<TbNotificador> listaTbNotificador = null;
    List<TO_ObjetoTipo> listaTbNotificadorTO = null;
    try {
      listaTbNotificador = servicioListas.getListaNotificador();
      listaTbNotificadorTO =
          Utiles_Convert_Entidad_TO.convierteTbNotificadorATO(listaTbNotificador);
    } catch (Exception ex) {
      verlog.error(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(listaTbNotificadorTO).toString();
  }

  @RequestMapping(value = "getListaNotificadorPorProvincia.htm")
  public @ResponseBody String getListaNotificadorPorProvincia(ModelMap modelo,
      HttpServletRequest request) {

    Integer idProvincia = Util_Request.getInt(request, "idProvincia");
    List<TbNotificador> listaTbNotificador = null;
    List<TO_ObjetoTipo> listaTbNotificadorTO = null;
    try {
      listaTbNotificador = delegateMAC.getListaTbNotificadorPorProvincia(idProvincia);
      listaTbNotificadorTO =
          Utiles_Convert_Entidad_TO.convierteTbNotificadorATO(listaTbNotificador);
    } catch (Exception ex) {
      verlog.error(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(listaTbNotificadorTO).toString();
  }

  @RequestMapping(value = "buscarNotificador.htm")
  public @ResponseBody String buscarNotificador(ModelMap modelo, HttpServletRequest req) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String dni = Util_Request.getString(req, "dni");
      TbNotificador notificador =
          delegateMAC.buscarNotificador(Parametro.IdTipoDocumentoT_DNI.getVal(), dni);
      if (notificador != null) {
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setData(JSONSerializer.toJSON(notificador).toString());
        respuesta.setMensaje("SE ENCONTRÓ NOTIFICADOR");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("NO SE TIENE REGISTRADO NOTIFICADOR CON DNI Nro " + dni);
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("registrarNotificador.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      respuesta.setMensaje("EXCEPCI&Oacute;N " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "imprimirCedulaNotificacion.htm")
  public @ResponseBody String imprimirCedulaNotificacion(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    try {
      Integer idTipoDocumentoNotificarT = Util_Request.getInt(req, "idTipoDocumentoNotificarT");
      Long idCorrDocumentoNotificarT = Util_Request.getLong(req, "idCorrDocumentoNotificarT");
      Boolean duplicado = Util_Request.getBoolean(req, "duplicado");
      // Boolean duplicado = Util_Request.getBoolean(req, "duplicado");
      Map parametros = new HashMap();
      parametros.put("p_id_tipo_documento_notificar_t", idTipoDocumentoNotificarT);
      parametros.put("p_id_corr_documento_notificar_t", idCorrDocumentoNotificarT);
      parametros.put("p_duplicado", duplicado);
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      visualizarReporteWeb("pdf", parametros, "Rep_MAC_CedulaNotificacion", req, res,
          "CÉDULA DE NOTIFICACION");
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
    return "#";
  }

  @RequestMapping(value = "cargarDetalleNotaCobranza_x_idCorrNcob.htm")
  public @ResponseBody String cargarDetalleNotaCobranza_x_idCorrNcob(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta rpta = new TO_Respuesta();
    try {
      Long idCorrNcob = Util_Request.getLong(request, "idCorrNcob");
      JSONArray data = new JSONArray();
      JSONObject objCabecera = new JSONObject();
      TbNotaCobranza tbNotaCobranza = delegateRecaudacion.buscarNotaCobranzaXIdCorrNcob(idCorrNcob);
      if (tbNotaCobranza != null) {
        objCabecera.put("observacionNotaCobranza",
            (tbNotaCobranza.getObservacion() != null ? tbNotaCobranza.getObservacion() : ""));
        Parametro param =
            Parametro.getTipoOrigenNotaCobranza(tbNotaCobranza.getIdTipoOrigenNotaCobranzaT());
        if (param == null) {
          objCabecera.put("origenNotaCobranza", "");
        } else {
          objCabecera.put("origenNotaCobranza", param.getDescripcion());
        }
      }

      JSONObject jo = new JSONObject();
      jo.put("id_cargo", tbNotaCobranza.getIdConcepto());
      jo.put("cargo", tbNotaCobranza.getDescripcionConcepto().toUpperCase());
      jo.put("monto", tbNotaCobranza.getTotalPendiente());
      jo.put("imponible", false);
      jo.put("detalle", true);
      data.add(jo);
      JSONObject jo1 = new JSONObject();
      jo1.put("id_cargo", "");
      jo1.put("cargo", "SUB-TOTAL");
      jo1.put("monto", tbNotaCobranza.getTotalPendiente());
      jo1.put("imponible", false);
      jo1.put("detalle", false);
      data.add(jo1);
      JSONObject jo2 = new JSONObject();
      jo2.put("id_cargo", "");
      jo2.put("cargo", "REDONDEO");
      jo2.put("monto", tbNotaCobranza.getRedondeo());
      jo2.put("imponible", false);
      jo2.put("detalle", false);
      data.add(jo2);
      JSONObject jo3 = new JSONObject();
      jo3.put("id_cargo", "");
      jo3.put("cargo", "TOTAL");
      jo3.put("monto", tbNotaCobranza.getTotalPendiente());
      jo3.put("imponible", false);
      jo3.put("detalle", false);
      data.add(jo3);

      objCabecera.put("detalleCargos", JSONSerializer.toJSON(data).toString());
      rpta.setId(TO_Respuesta.EXITO);
      rpta.setMensaje("NOTA DE COBRANZA ENCONTRADA");
      rpta.setData(JSONSerializer.toJSON(objCabecera).toString());
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje("EXCEPTION:" + e.toString());
    }
    return JSONSerializer.toJSON(rpta).toString();
  }

  public String listaRecorridoReclamoWS(ModelMap modelo, HttpServletRequest req) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numReclamo = Util_Request.getLong(req, "numRec");
      TO_SeguimientoReclamo seguimientoReclamo =
          delegateReclamos.buscarSeguimientoReclamo(numReclamo);
      respuesta.setData(JSONSerializer.toJSON(seguimientoReclamo).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE ENCONTR&Oacute; " + seguimientoReclamo.getLista().size()
          + " RECORRIDO(S) PARA RECLAMO Nro " + numReclamo);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("OCURRIÓ UN ERROR AL BUSCAR");
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  public String listaRecorridoProblemaWS(ModelMap modelo, HttpServletRequest req) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numProblema = Util_Request.getLong(req, "numProblema");
      TO_SeguimientoReclamo seguimientoProblema =
          delegateReclamos.buscarSeguimientoProblema(numProblema);
      respuesta.setData(JSONSerializer.toJSON(seguimientoProblema).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE ENCONTR&Oacute; " + seguimientoProblema.getLista().size()
          + " RECORRIDO(S) PARA EL PROBLEMA  Nro " + numProblema);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("OCURRIÓ UN ERROR AL BUSCAR " + ex.getMessage());
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  public String buscarDatosProblemaAtencionWS(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numProblema = Util_Request.getLong(request, "numProblema");
      int idArea = Util_Request.getInt(request, "idArea");
      ReclamoAtencion reclamoAtencion =
          delegateReclamos.buscarDatosProblemaParaDerivar(idArea, numProblema);
      respuesta.setData(JSONSerializer.toJSON(reclamoAtencion).toString());
      respuesta.setMensaje("PROBLEMA ENCONTRADO");
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDatosProblemaAtencionWS.htm --------- " + ec.getMessage(), ec);
    } catch (RuntimeException e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  public String atenderProblemaWS(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numProblema = Util_Request.getLong(request, "numProblema");
      String fechaTareaRealizada = Util_Request.getString(request, "fechaTareaRealizada");
      String idAreaActual = Util_Request.getString(request, "idAreaActual");
      String tareaRealizada = Util_Request.getStringUpper(request, "tareaAreaActual");
      String idAreaSiguiente = Util_Request.getString(request, "idAreaSiguiente");
      String tareaAreaSiguiente = Util_Request.getStringUpper(request, "tareaAreaSiguiente");
      String idusuario = Util_Request.getString(request, "idUsuario");

      DatosDerivarReclamo ddr = new DatosDerivarReclamo();
      ddr.setFechaTareaRealizada(fechaTareaRealizada);
      ddr.setIdAreaActual(idAreaActual);
      ddr.setIdAreaSiguiente(idAreaSiguiente);
      ddr.setIdusuario(idusuario);
      ddr.setNumReclamo(numProblema);
      ddr.setTareaAreaSiguiente(tareaAreaSiguiente);
      ddr.setTareaRealizada(tareaRealizada);

      TbSeguimientoProblema tbSeguimientoProblema = delegateReclamos.derivarProblema(ddr);

      respuesta.setMensaje("EL PROBLEMA " + numProblema + " FUE ATENDIDO CORRECTAMENTE CON NUM."
          + " DE SEGUIMIENTO " + tbSeguimientoProblema.getIdCorrSeguimientoProblemas());
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("atenderProblemaWS.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarPozosHabilitadosEnProvDist.htm")
  public @ResponseBody String buscarPozosHabilitadosEnProvDist(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Integer idProvincia = Util_Request.getInt(request, "id_provincia");
      String provincia = Util_Request.getString(request, "provincia");
      Integer idDistrito = Util_Request.getInt(request, "id_distrito");
      String distrito = Util_Request.getString(request, "distrito");
      List<TO_ObjetoTipo> listaPozos =
          delegateMAC.pozosHabilitadosByProvinciaDistrito(idProvincia, idDistrito);
      if (listaPozos != null && !listaPozos.isEmpty()) {
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("PROVINCIA Y DISTRITO CORRECTO");
        respuesta.setData(JSONSerializer.toJSON(listaPozos).toString());
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("NO SE ENCONTARON POZOS HABILITADOS EN PROVINCIA " + provincia
            + ", DISTRITO " + distrito);
        respuesta.setData("");
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarPozosHabilitadosEnProvDist.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "imprimirDocumentoNotificado.htm")
  public @ResponseBody String imprimirDocumentoNotificado(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    try {
      Integer idTipoDocumentoNotificarT = Util_Request.getInt(req, "idTipoDocumentoNotificarT");
      Long idCorrDocumentoNotificarT = Util_Request.getLong(req, "idCorrDocumentoNotificarT");
      // Boolean duplicado = Util_Request.getBoolean(req, "duplicado");
      Map parametros = new HashMap();
      parametros.put("p_id_tipo_documento_notificar_t", idTipoDocumentoNotificarT);
      parametros.put("p_id_corr_documento_notificar_t", idCorrDocumentoNotificarT);
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      visualizarReporteWeb("pdf", parametros, "Rep_MAC_CedulaNotificacion", req, res,
          "CÉDULA DE NOTIFICACION");
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
    return "#";
  }

  @RequestMapping(value = "getListaEncuestador.htm")
  public @ResponseBody String getListaEncuestador(ModelMap modelo, HttpServletRequest request) {

    List<TbEncuestador> listaTbEncuestador = null;
    List<TO_ObjetoTipo> listaTbEncuestadorTO = null;
    try {
      listaTbEncuestador = servicioListas.getListaEncuestador();
      listaTbEncuestadorTO =
          Utiles_Convert_Entidad_TO.convierteTbEncuestadorATO(listaTbEncuestador);
    } catch (Exception ex) {
      verlog.error(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(listaTbEncuestadorTO).toString();
  }

  @RequestMapping(value = "getListaSupervisorEncuesta.htm")
  public @ResponseBody String getListaSupervisorEncuesta(ModelMap modelo,
      HttpServletRequest request) {

    List<TbSupervisorEncuesta> listaTbSupervisorEncuesta = null;
    List<TO_ObjetoTipo> listaTbSupervisorEncuestaTO = null;
    try {
      listaTbSupervisorEncuesta = servicioListas.getListaSupervisorEncuesta();
      listaTbSupervisorEncuestaTO =
          Utiles_Convert_Entidad_TO.convierteTbSupervisorEncuestaATO(listaTbSupervisorEncuesta);
    } catch (Exception ex) {
      verlog.error(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(listaTbSupervisorEncuestaTO).toString();
  }

  @RequestMapping(value = "buscarReclamo.htm")
  public @ResponseBody String buscarReclamo(
      @RequestParam(required = true, defaultValue = "") Long numReclamo) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      TableBeanBinding_Reclamo tableBeanBinding_Reclamo =
          delegateReclamos.buscarReclamo(numReclamo);
      respuesta
          .setId((tableBeanBinding_Reclamo == null) ? TO_Respuesta.FRACASO : TO_Respuesta.EXITO);
      respuesta.setMensaje(
          (tableBeanBinding_Reclamo == null) ? "NO SE ENCONTRÓ RECLAMO Nro " + numReclamo
              : "SE ENCONTRÓ RECLAMO Nro " + tableBeanBinding_Reclamo.getNum_reclamo());
      JsonConfig x = new JsonConfig();
      JSON_Util.registrarValorPorDefecto(x, Long.class, null); // los valores null no pasen como
                                                               // cero
      JSON_Util.registrarValorPorDefecto(x, Integer.class, null); // los valores null no pasen como
                                                                  // cero
      respuesta.setData(JSONSerializer.toJSON(tableBeanBinding_Reclamo, x).toString());
    } catch (ExceptionReclamos ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarReclamo.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn("Exception buscarReclamo.htm --------- " + ex.getMessage(), ex);

    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "finalizarProcesoReclamo.htm")
  public @ResponseBody String finalizarProcesoReclamo(
      @RequestParam(required = true, defaultValue = "") Long numReclamo,
      @RequestParam(required = true,
          defaultValue = "") Integer diasTrancurridosDesdeUltimaNotificacionResolucion) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      delegateReclamos.finalizarProcesoReclamo(numReclamo,
          diasTrancurridosDesdeUltimaNotificacionResolucion);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE FINALIZÓ RECLAMO Nro " + numReclamo);
    } catch (ExceptionReclamos ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("finalizarProcesoReclamo.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);

    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarReclamoParaRevertirFinalizacion.htm")
  public @ResponseBody String buscarReclamoParaRevertirFinalizacion(
      @RequestParam(required = true, defaultValue = "") Long numReclamo) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      TableBeanBinding_Reclamo tableBeanBinding_Reclamo =
          delegateReclamos.buscarReclamoParaRevertirFinalizacion(numReclamo);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE ENCONTRÓ RECLAMO Nro " + tableBeanBinding_Reclamo.getNum_reclamo());
      JsonConfig x = new JsonConfig();
      JSON_Util.registrarValorPorDefecto(x, Long.class, null); // los valores null no pasen como
                                                               // cero
      JSON_Util.registrarValorPorDefecto(x, Integer.class, null); // los valores null no pasen como
                                                                  // cero
      respuesta.setData(JSONSerializer.toJSON(tableBeanBinding_Reclamo, x).toString());
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarReclamoParaRevertirFinalizacion.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn("Exception buscarReclamo.htm --------- " + ex.getMessage(), ex);

    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "revertirFinalizacionProcesoReclamo.htm")
  public @ResponseBody String revertirFinalizacionProcesoReclamo(
      @RequestParam(required = true, defaultValue = "") Long numReclamo,
      @RequestParam(required = true,
          defaultValue = "") Integer diasTrancurridosDesdeUltimaNotificacionResolucion) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      delegateReclamos.revertirFinalizacionProcesoReclamo(numReclamo);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE REVIRTIÓ INALIZACIÓN DE RECLAMO Nro " + numReclamo);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("revertirFinalizacionProcesoReclamo.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);

    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "getListaIncidenciasPorTipo.htm")
  public @ResponseBody String getListaIncidenciasPorTipo(ModelMap modelo,
      HttpServletRequest request) {

    String idTipoIncidenciaT = request.getParameter("idTipoIncidenciaT");

    List<TbTipoIncidencia> listaTbTipoIncidencia;
    List<TO_TipoIncidencia> listaToTipoIncidencia = new ArrayList<TO_TipoIncidencia>();
    try {
      listaTbTipoIncidencia = delegateIncidencias.getListaIncidenciasPorTipo(idTipoIncidenciaT);
      if (listaTbTipoIncidencia != null) {
        TO_TipoIncidencia to_TipoIncidencia;
        for (TbTipoIncidencia tbTipoIncidencia : listaTbTipoIncidencia) {
          to_TipoIncidencia = new TO_TipoIncidencia(tbTipoIncidencia.getIdCorrTipoIncidencia(),
              tbTipoIncidencia.getDescripcion(),
              String.valueOf(tbTipoIncidencia.getDiasEstimadoSolucion()));
          listaToTipoIncidencia.add(to_TipoIncidencia);
        }
      }
    } catch (Exception ex) {
      verlog.error(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(listaToTipoIncidencia).toString();
  }

  @RequestMapping(value = "buscarDatosIncidencia.htm")
  public @ResponseBody String buscarDatosIncidencia(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numIncidencia = Util_Request.getLong(request, "numIncidencia");

      Incidencia incidencia = delegateIncidencias.buscarDatosIncidencia(numIncidencia);
      respuesta.setData(JSONSerializer.toJSON(incidencia).toString());
      respuesta.setMensaje("INCIDENCIA ENCONTRADO");
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDatosIncidencia.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "registrarAccionIncidencia.htm")
  public @ResponseBody String registrarAccionIncidencia(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numIncidencia = Util_Request.getLong(request, "numIncidencia");
      String fechaAccionRealizada = Util_Request.getString(request, "fechaAccionRealizada");
      String accionRealizada = Util_Request.getStringUpper(request, "accionRealizada");
      boolean incidenciaSolucionada = Util_Request.getBoolean(request, "incidenciaSolucionada");
      String idusuario = servicioUsuario.getDniUsuario();

      AccionIncidencia accionIncidencia = new AccionIncidencia();
      accionIncidencia.setAccionRealizada(accionRealizada);
      accionIncidencia.setFechaAccionRealizada(fechaAccionRealizada);
      accionIncidencia.setIdUsuario(idusuario);
      accionIncidencia.setIncidenciaSolucionada(incidenciaSolucionada);
      accionIncidencia.setNumIncidencia(numIncidencia);

      TbSeguimientoIncidencia tbSeguimientoIncidencia =
          delegateIncidencias.registrarAccionIncidencia(accionIncidencia);

      respuesta
          .setMensaje("SE REGISTRO CORRECTAMENTE LA ACCIÓN DE LA INCIDENCIA Nro" + numIncidencia);
      respuesta.setData(String.valueOf(tbSeguimientoIncidencia.getIdCorrSeguimientoIncidencias()));
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("registrarAccionIncidencia.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "obtenerIncidenciasRangoFechas.htm")
  public @ResponseBody String obtenerIncidenciasRangoFechas(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta rpta = new TO_Respuesta();
    List<Incidencia> listaIncidencias;
    List<TO_Incidencia> listaIncidenciasTO = new ArrayList<TO_Incidencia>();
    TO_Incidencia tO_Incidencia;
    TbDistrito tbDistrito;
    Fecha fecha_temp;
    String fecha;
    try {
      fecha = Util_Request.getString(request, "inicio");
      fecha_temp = new Fecha(fecha);
      Date inicio = fecha_temp.getDate();

      fecha = Util_Request.getString(request, "fin");
      fecha_temp = new Fecha(fecha);
      Date fin = fecha_temp.getDate();

      listaIncidencias = delegateIncidencias.obtenerIncidenciasPorRangoFechas(inicio, fin);

      for (Incidencia inc : listaIncidencias) {
        tO_Incidencia = new TO_Incidencia();
        tbDistrito = servicioListas.buscarDistrito(inc.getIdProvincia(), inc.getIdDistrito());
        tO_Incidencia.setDesIncidencia(inc.getDesIncidencia());
        tO_Incidencia.setNumIncidencia(inc.getNumIncidencia());
        tO_Incidencia.setEstado(inc.getFlagPendiente() ? "PENDIENTE" : "SOLUCIONADA");
        tO_Incidencia.setDistrito(tbDistrito.getDescripcionDistrito());
        tO_Incidencia.setProvincia(tbDistrito.getTbProvincia().getDescripcionProvincia());
        tO_Incidencia.setFecha(Fecha.cambiarFormatoInmediato(inc.getFecha(), "dd/MM/yyyy"));
        tO_Incidencia.setDireccion(inc.getDireccion());
        listaIncidenciasTO.add(tO_Incidencia);
      }

      rpta.setId(TO_Respuesta.EXITO);
      rpta.setMensaje("SE ENCONTRARON " + listaIncidenciasTO.size() + " INCIDENCIAS(S)");
      rpta.setData(JSONSerializer.toJSON(listaIncidenciasTO).toString());
    } catch (Exception e) {
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje("EXCEPTION: " + e.toString());
      verlog.warn("obtenerIncidenciasRangoFechas.htm --------", e);
    } finally {
      return JSONSerializer.toJSON(rpta).toString();
    }
  }

  @RequestMapping(value = "listaRecorridoIncidenciaOld.htm")
  public @ResponseBody String obtenerAccionesPorIncidencia(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    List<TbSeguimientoIncidencia> listaSeguimientoIncidencias;
    List<TO_SeguimientoIncidencia> listaSeguimientoIncidencia =
        new ArrayList<TO_SeguimientoIncidencia>();
    TO_SeguimientoIncidencia tO_SeguimientoIncidencia;
    try {
      long numIncidencia = Util_Request.getLong(request, "numIncidencia");
      listaSeguimientoIncidencias = delegateIncidencias.getAccionesPorIncidencia(numIncidencia);
      for (TbSeguimientoIncidencia tbSeguimientoIncidencia : listaSeguimientoIncidencias) {
        tO_SeguimientoIncidencia = new TO_SeguimientoIncidencia();
        tO_SeguimientoIncidencia.setTareaAreaActual(tbSeguimientoIncidencia.getTareaAreaActual());
        tO_SeguimientoIncidencia
            .setNumSeguimientoIncidencia(tbSeguimientoIncidencia.getIdCorrSeguimientoIncidencias());
        tO_SeguimientoIncidencia.setFecha(Fecha.cambiarFormatoInmediato(
            tbSeguimientoIncidencia.getFechaTareaRealizada(), "dd/MM/yyyy"));
        listaSeguimientoIncidencia.add(tO_SeguimientoIncidencia);
      }
      respuesta.setData(JSONSerializer.toJSON(listaSeguimientoIncidencia).toString());
      respuesta.setMensaje("ACCIONES ENCONTRADAS");
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("obtenerAccionesPorIncidencia.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  public @ResponseBody String obtenerPozosAguaNoLiquidadosPorDespachador(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    String dniDespachador = Util_Request.getString(request, "dniDespachador");
    Integer idProvincia = Util_Request.getInt(request, "idProvincia");
    Integer idDistrito = Util_Request.getInt(request, "idDistrito");
    String fechaDespacho = Util_Request.getString(request, "fechaDespacho");
    try {
      List<TbPozo> listaPozos = delegateMAC.obtenerPozosAguaNoLiquidadosPorDespachador(
          dniDespachador, idProvincia, idDistrito, fechaDespacho);
      respuesta.setData(JSONSerializer.toJSON(listaPozos).toString());
      respuesta.setMensaje("SE ENCONTR&Oacute; " + listaPozos.size()
          + " POZOS QUE TIENEN VALES DESPACHOS PERO NO LIQUIDADOS DEL DESPACHADOR CON DNI Nro"
          + dniDespachador);
    } catch (RuntimeException ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  public String liquidarDespachosDeAguaWS(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long idCorrPozo = Util_Request.getLong(request, "idCorrPozo");
      String descPozo = Util_Request.getString(request, "descPozo");
      String dniDespachador = Util_Request.getString(request, "dniDespachador");
      String nombreDespachador = Util_Request.getString(request, "nombreDespachador");
      Integer lecturaInicial = Util_Request.getInt(request, "lecturaInicial");
      Integer lecturaFinal = Util_Request.getInt(request, "lecturaFinal");
      // Map parametros = new HashMap();
      // parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      // parametros.put("v_idCorrPozo", idCorrPozo);
      // parametros.put("v_descPozo", descPozo);
      // parametros.put("v_dniDespachador", dniDespachador);
      // parametros.put("v_nombreDespachador", nombreDespachador);
      // parametros.put("v_lecturaInicial", lecturaInicial);
      // parametros.put("v_lecturaFinal", lecturaFinal);
      // visualizarReporteWeb("pdf", parametros, "Rep_Mac_LiquidacionDespachoAgua", request,
      // response, "LIQUIDACION DESPACHO DE AGUA DEL POZO " + descPozo);
      TO_DatosDespachoAgua toDespachoAgua = delegateMAC.liquidarDespachosDeAgua(idCorrPozo);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("HA LIQUIDADO " + toDespachoAgua.getNumDespachos()
          + " DESPACHO(S) DE AGUA EN EL  " + toDespachoAgua.getDescPozo());
      respuesta.setData(JSONSerializer.toJSON(toDespachoAgua).toString());
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDatosPozoADespachar.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarTrabajadorEPS.htm")
  public @ResponseBody String buscarTrabajadorEPS(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    TO_Respuesta respuesta = new TO_Respuesta();
    String dni = Util_Request.getString(req, "dni_trabajador");
    try {
      TbUsuario tbUsuario = gesDelegateSeguridad.buscarUsuarioPorCodigo(dni);
      if (tbUsuario != null) {
        Parametro param = Parametro.getTipoUsuarioSISGECO("" + tbUsuario.getIdTipoUsuario());
        if (param != null) {
          switch (param) {
            case idTipoUsuarioSISGECO_PERSONAL_EPS:
            case idTipoUsuarioSISGECO_PRACTICANTE_EPS:
              TO_UserSistema userSistema = new TO_UserSistema();
              userSistema.setApellidos(
                  tbUsuario.getApellidoPaterno() + " " + tbUsuario.getApellidoMaterno());
              userSistema.setEstado("" + tbUsuario.getFlagHabilitado());
              userSistema.setIdUsuario(tbUsuario.getIdUsuario());
              userSistema.setNombre(tbUsuario.getNombres() + tbUsuario.getNombreEntidad());
              respuesta.setData(JSONSerializer.toJSON(userSistema).toString());
              respuesta.setId(TO_Respuesta.EXITO);
              respuesta.setMensaje("TRABAJADOR ENCONTRADO");
              break;
            default:
              respuesta.setId(TO_Respuesta.FRACASO);
              respuesta.setMensaje("EL TIPO DE USUARIO " + param.getDescripcion()
                  + ". NO SE LE PUEDE ASIGNAR CARGA DE TRABAJO");
          }
        }

      } else {// BUSCAR EN BD RRHH
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("TRABAJADOR NO ENCONTRADO");
      }
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  // Remoto
  public String evaluarRefinanciamientoConvenioDecretoUrgencia(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      System.out.println("EVALUACION_REFINANCIAMIENTO");;
      long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      String titularSuministro = Util_Request.getString(request, "titularSuministro");
      String numeroRUC = Util_Request.getString(request, "numeroRUC");
      RespuestaData rptaConvenioSuministro =
          delegateMAC.verificarDisponibilidadRefinanciamientoConvenio_POR_DECRETO_URGENCIA(
              numInscripcion, titularSuministro, numeroRUC);
      respuesta.setData(JSONSerializer.toJSON(rptaConvenioSuministro).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SUMINISTRO ENCONTRADO");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("evaluarRefinanciamientoConvenioDecretoUrgencia.htm --------- " + ec.getMessage(),
          ec);

    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  public String registrarSolicitudYConvenioPorDecretoUrgencia(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String idTipoSolicitanteConvenio =
          Util_Request.getString(request, "idTipoSolicitanteConvenio");
      long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      JSONObject jsonConvenioCuota =
          JSONObject.fromObject(request.getParameter("datosCuotasConvenio"));
      JSONObject jsonSolicitante = JSONObject.fromObject(request.getParameter("datosSolicitante"));
      ConvenioCuota convenioCuota =
          (ConvenioCuota) JSONObject.toBean(jsonConvenioCuota, ConvenioCuota.class);
      DatoSolicitanteDeclaraciones solicitante = (DatoSolicitanteDeclaraciones) JSONObject
          .toBean(jsonSolicitante, DatoSolicitanteDeclaraciones.class);
      String listaRecibos = Util_Request.getString(request, "recibos");
      String listaNotas = Util_Request.getString(request, "notas");
      JSONArray jsonaRecibos = JSONArray.fromObject(listaRecibos);
      JSONArray jsonaNotas = JSONArray.fromObject(listaNotas);
      List<Long> arrayIdsRecibosFacturacion = new ArrayList<Long>(1);
      List<Long> arrayIdsNotas = new ArrayList<Long>(1);
      for (int i = 0; i < jsonaRecibos.size(); i++) {
        JSONObject documento = jsonaRecibos.getJSONObject(i);
        Long idCorrRecibo = documento.getLong("idCorrRecibo");
        arrayIdsRecibosFacturacion.add(idCorrRecibo);
      }
      for (int i = 0; i < jsonaNotas.size(); i++) {
        JSONObject documento = jsonaNotas.getJSONObject(i);
        Long idCorrNota = documento.getLong("idCorrNota");
        arrayIdsNotas.add(idCorrNota);
      }
      Parametro idTipoConvenioT = Parametro.IdTipoConvenio_POR_DECRETO_URGENCIA_036_2020;
      Parametro idTipoSolicitanteConvenioT =
          Parametro.getTipoSolicitanteConvenio(idTipoSolicitanteConvenio);
      ObjetoRegistrarConvenio orc = new ObjetoRegistrarConvenio();

      orc.setListIdsRecFac(arrayIdsRecibosFacturacion);
      orc.setListIdsRecNota(arrayIdsNotas);
      orc.setIdTipoConvenioT(idTipoConvenioT);
      orc.setConvenioCuota(convenioCuota);
      orc.setIdTipoSolicitanteConvenioT(idTipoSolicitanteConvenioT);
      orc.setNumInscripcion(numInscripcion);
      // orc.setSolicitaReapertura(solicitaReapertura);
      orc.setSolicitante(solicitante);

      TbConvenio tbConvenio = delegateMAC.registrarSolicitudYConvenioPorDecretoUrgencia(orc);
      long idCorrConvenios = tbConvenio.getIdCorrConvenios();
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setData("" + idCorrConvenios);
      respuesta
          .setMensaje("SE HA REGISTRADO SATISFACTORIAMENTE EL CONVENIO NÚMERO " + idCorrConvenios);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("registrarSolicitudYConvenioPorDecretoUrgencia.htm --------- " + ec.getMessage(),
          ec);

    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.error(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "registrarSolicitudServicioConCosto.htm")
  public @ResponseBody String registrarSolicitudServicioConCosto(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {

      JSONObject jsono = JSONObject.fromObject(Util_Request.getString(request, "datos"),
          JSON_Util.getJsonConfigMayus());
      DatosSolicitudRecepcion datosSolicitud =
          (DatosSolicitudRecepcion) JSONObject.toBean(jsono, getJsonConfigSolicitudServicio());
      datosSolicitud.setFechaVencimiento(Calendar.getInstance().getTime());
      datosSolicitud.setFechaRecepcion(Calendar.getInstance().getTime());
      datosSolicitud.setIdUsuarioRecepcion(
          ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal())
              .getUsername().toUpperCase());
      datosSolicitud
          .setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.getVal());

      List<DatosAdjuntosSolicitud> listaDocumentosAdjuntos =
          datosSolicitud.getListaDocumentosAdjuntos();
      List<TbSolicitudDatosComplementarios> listaTbSolicitudDatosComplementarioses =
          getListaTbSolicitudDatosComplementariosFromDatosComplementario(
              datosSolicitud.getDatosComplementariosSolicitante(),
              datosSolicitud.getDatosComplementariosRepresentante(),
              datosSolicitud.getDatosComplementariosPredio());
      String establecimiento = getEstablecimientoDesdeSolicitud(datosSolicitud);
      TbSolicitudServicio tbSolicitudServicio = getTbSolicitudServicioParaRegistro(datosSolicitud);
      for (ServicioSolicitado servicioSolicitado : datosSolicitud.getListaServicios()) {
        if (Parametro.SERVICIO_VENTA_BASES
            .compare(String.valueOf(servicioSolicitado.getNumServicio()))) {
          tbSolicitudServicio.setTbBasesEnVenta(new TbBasesEnVenta(datosSolicitud.getIdBase()));
          datosSolicitud.setObservacion(
              getObservacionConCosto(datosSolicitud.getObservacion(), datosSolicitud.getIdBase()));
          tbSolicitudServicio.setObservacion(datosSolicitud.getObservacion());
        }
      }
      tbSolicitudServicio.setIdTipoServicioT(Parametro.IdTipoServicioT_SIN_SERVICIO.getVal());
      tbSolicitudServicio.setFlagD4(Boolean.FALSE);

      ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio =
          new ObjetoRegistrarSolicitudServicio();
      objetoRegistrarSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
      objetoRegistrarSolicitudServicio.setFecha_vencimiento(datosSolicitud.getFechaVencimiento());
      objetoRegistrarSolicitudServicio
          .setListaServicioSolicitados(datosSolicitud.getListaServicios());
      objetoRegistrarSolicitudServicio
          .setTbSolicitudDatosComplementarioses(listaTbSolicitudDatosComplementarioses);
      objetoRegistrarSolicitudServicio.setEstablecimiento(establecimiento);
      objetoRegistrarSolicitudServicio.setAreaDerivar(datosSolicitud.getAreaDerivar());
      objetoRegistrarSolicitudServicio.setListaDocumentosAdjuntos(listaDocumentosAdjuntos);
      objetoRegistrarSolicitudServicio
          .setSolicitudRecupero(datosSolicitud.getSolicitudRecuperoConsumoIndebido());
      delegateMAC.registrarSolicitudServicioConCosto(objetoRegistrarSolicitudServicio);
      respuesta.setId(TO_Respuesta.EXITO);
      JSONObject flagrec = new JSONObject();
      flagrec.put("numSolicitud", tbSolicitudServicio.getNumSolicitud());
      flagrec.put("generaRecibo", objetoRegistrarSolicitudServicio.isGeneraReciboColateral());
      respuesta.setData(JSONSerializer.toJSON(flagrec).toString());
      respuesta.setMensaje(
          "LA SOLICITUD CON COSTO HA SIDO REGISTRADA CORRECTAMENTE, NÚMERO DE SOLICITUD "
              + tbSolicitudServicio.getNumSolicitud() + ". ");
      // }
    } catch (ExceptionAdministrarSolicitudes e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  private JsonConfig getJsonConfigSolicitudServicioConvenio() {
    JsonConfig jsonConfig = new JsonConfig();
    jsonConfig.setRootClass(DatosSolicitudConvenio.class);
    Map<String, Class> classMap = new HashMap<String, Class>();
    classMap.put("listaDocumentosAdjuntos", DatosDocumentosAdjuntos.class);
    jsonConfig.setClassMap(classMap);
    return jsonConfig;
  }
  // SOLICITUD DE CONVENIO
  // REMOTO MODELO verificarDisponibilidadRefinanciamientoConvenio.htm

  public String validarSuministroParaSolicitudConvenio(HttpServletRequest request) {
    // Usa las mismas validaciones que verificarDisponibilidadRefinanciamientoConvenio.htm
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      String titularSuministro = Util_Request.getString(request, "titularSuministro");
      int idTipoConvenio = Parametro.IdTipoConvenio_POR_DEUDA.getInt();
      // delegateMAC.verificarSiEsTitularDelSuministro(numInscripcion, titularSuministro);
      delegateMAC.verificarSiTieneSolicitudConvenioPendiente(numInscripcion);
      RespuestaData respuestaDataConvenioSuministro = delegateMAC
          .verificarDisponibilidadRefinanciamientoConvenio(numInscripcion, idTipoConvenio);
      // verlog.info("getIdCorrCategoria: " +
      // respuestaDataConvenioSuministro.getSuministroHeader().getIdCorrCategoria() + "/
      // getIdCorrCategoria: " +
      // respuestaDataConvenioSuministro.getSuministroHeader().getIdCorrCategoria() + "/
      // size_recibos_convenio: " +
      // (respuestaDataConvenioSuministro.getListaReciboFacturacion().size() +
      // respuestaDataConvenioSuministro.getListaConveniosActivos().size()) + "/ permite_un_recibo:
      // " + respuestaDataConvenioSuministro.getFlagPermiteUnRecibo() + "/ getTotalDeuda: " +
      // respuestaDataConvenioSuministro.getTotalDeuda() + "getTotalDeudaSinNegociables: " +
      // respuestaDataConvenioSuministro.getTotalDeudaSinMontoNoNegociable());
      if (respuestaDataConvenioSuministro.getListaReciboFacturacion().isEmpty()) {
        throw new ExceptionComercial("NO TIENE RECIBOS PENDIENTES");
      }
      TO_ParametroCarteraDetalle to_ParametroCarteraDetalle = delegateMAC.buscarTO_CarteraDetalle(
          respuestaDataConvenioSuministro.getSuministroHeader().getIdCorrCategoria(),
          (respuestaDataConvenioSuministro.getListaReciboFacturacion().size()
              + respuestaDataConvenioSuministro.getListaConveniosActivos().size()),
          respuestaDataConvenioSuministro.getFlagPermiteUnRecibo(),
          respuestaDataConvenioSuministro.getTotalDeudaSinMontoNoNegociable());
      respuestaDataConvenioSuministro.setParametroCarteraDetalle(to_ParametroCarteraDetalle);
      // verlog.info("getTotalDeuda: " + respuestaDataConvenioSuministro.getTotalDeuda() + "/
      // getPorcentajeCuotaInicialMinima: " +
      // to_ParametroCarteraDetalle.getPorcentajeCuotaInicialMinima() + "/
      // getMontoCuotaInicialMinima: " + to_ParametroCarteraDetalle.getMontoCuotaInicialMinima() +
      // "/ getNumeroCuotasMaximo: " + to_ParametroCarteraDetalle.getNumeroCuotasMaximo() + " /
      // Tasa: " + to_ParametroCarteraDetalle.getTasa() + "/ TAM: " +
      // to_ParametroCarteraDetalle.getTam());
      respuesta.setData(JSONSerializer.toJSON(respuestaDataConvenioSuministro).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("VALIDACION CORRECTA");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("validarSuministroParaSolicitudConvenio.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  // remoto
  public String confirmarSolicitudConvenio(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String tokenConfirmacion = Util_Request.getString(request, "tokenConfirmacion");
      RespuestaData respuestaDataSisgeco =
          delegateMAC.confirmarSolicitudConvenio(tokenConfirmacion);
      respuesta.setData(JSONSerializer.toJSON(respuestaDataSisgeco).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("CONFIRMACIÓN SATISFACTORIA");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("confirmarSolicitudConvenio.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  // REMOTO PLANTILLA SOLICITUD CON COSTO
  public String registrarSolicitudConvenio(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String idTipoSolicitanteConvenioT =
          Util_Request.getString(request, "idTipoSolicitanteConvenioT");
      JSONObject jsonDatosSolictudConvenio =
          JSONObject.fromObject(request.getParameter("datosSolictudConvenio"));
      JSONObject jsonDatosComplementariosSolicitanteRepresentante = JSONObject
          .fromObject(request.getParameter("datosComplementariosSolicitanteRepresentante"));
      JSONArray jsonRecibos = JSONArray.fromObject(request.getParameter("recibos"));
      List<Long> arrayIdsRecibosFacturacion = new ArrayList<Long>(1);
      for (int i = 0; i < jsonRecibos.size(); i++) {
        JSONObject documento = jsonRecibos.getJSONObject(i);
        Long idCorrRecibo = documento.getLong("idCorrRecibo");
        arrayIdsRecibosFacturacion.add(idCorrRecibo);
      }
      /*
       * JSONArray listaDocumentosAdjuntos =
       * JSONArray.fromObject(request.getParameter("listaDocumentosAdjuntos"));
       * List<DatosDocumentosAdjuntos> datosDocumentosAdjuntos = new
       * ArrayList<DatosDocumentosAdjuntos>(); for (int i = 0; i < listaDocumentosAdjuntos.size();
       * i++) { JSONObject documento = listaDocumentosAdjuntos.getJSONObject(i);
       * verlog.info("documento_url: " + documento.getString("url"));
       * verlog.info("documento_archivo: " + documento.getString("archivo")); }
       */
      DatosSolicitudConvenio datosSolicitudConvenio = (DatosSolicitudConvenio) JSONObject
          .toBean(jsonDatosSolictudConvenio, getJsonConfigSolicitudServicioConvenio());
      datosSolicitudConvenio.setListaRecibos(arrayIdsRecibosFacturacion);
      DatosComplementarios datosComplementariosSolicitanteRepresentante =
          (DatosComplementarios) JSONObject.toBean(jsonDatosComplementariosSolicitanteRepresentante,
              DatosComplementarios.class);
      TbSuministro tbSuministro =
          delegateCatastro.buscarSuministro(datosSolicitudConvenio.getNumInscripcion(), false);
      Date fechaAhora = Calendar.getInstance().getTime();
      DatosSolicitudRecepcion datosSolicitud =
          generarDatosRecepcionSolicitudConvenio(tbSuministro, idTipoSolicitanteConvenioT,
              fechaAhora, datosComplementariosSolicitanteRepresentante, datosSolicitudConvenio);
      TbSolicitudServicio tbSolicitudServicio = getTbSolicitudServicioParaRegistro(datosSolicitud);
      List<TbSolicitudDatosComplementarios> listaTbSolicitudDatosComplementarioses =
          getListaTbSolicitudDatosComplementariosFromDatosComplementario(
              datosSolicitud.getDatosComplementariosSolicitante(),
              datosSolicitud.getDatosComplementariosRepresentante(),
              datosSolicitud.getDatosComplementariosPredio());
      String establecimiento = getEstablecimientoDesdeSolicitud(datosSolicitud);
      ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio =
          new ObjetoRegistrarSolicitudServicio();
      objetoRegistrarSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
      objetoRegistrarSolicitudServicio.setFecha_vencimiento(datosSolicitud.getFechaVencimiento());
      objetoRegistrarSolicitudServicio
          .setListaServicioSolicitados(datosSolicitud.getListaServicios());
      objetoRegistrarSolicitudServicio
          .setTbSolicitudDatosComplementarioses(listaTbSolicitudDatosComplementarioses);
      objetoRegistrarSolicitudServicio.setEstablecimiento(establecimiento);
      objetoRegistrarSolicitudServicio.setAreaDerivar(datosSolicitud.getAreaDerivar());
      objetoRegistrarSolicitudServicio.setSolicitudConvenio(datosSolicitud.getSolicitudConvenio());
      delegateMAC.registrarSolicitudConvenio(objetoRegistrarSolicitudServicio);
      System.out.println("SOLICITUD_CON_REGISTRADA: " + tbSolicitudServicio.getNumSolicitud());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setData("" + datosSolicitud.getSolicitudConvenio().getToken_confirmacion() + ","
          + servicioParametros.getParametro("MAX_MINUTOS_CONFIRMAR_SOLICITUD_CONVENIO"));
      respuesta.setMensaje("SE HA REGISTRADO SATISFACTORIAMENTE LA SOLICITUD DE CONVENIO  Nro"
          + tbSolicitudServicio.getNumSolicitud());
      // }
    } catch (ExceptionAdministrarSolicitudes e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  public DatosSolicitudRecepcion generarDatosRecepcionSolicitudConvenio(TbSuministro tbSuministro,
      String idTipoSolicitanteConvenioT, Date fechaAhora,
      DatosComplementarios datosComplementariosSolicitanteRepresentante,
      DatosSolicitudConvenio datosSolicitudConvenio) {

    DatosSolicitudRecepcion datosSolicitudRecepcion = new DatosSolicitudRecepcion();
    String categoria = Parametro
        .getCategoria(String.valueOf(datosSolicitudConvenio.getIdCorrCategoria())).getDescripcion();
    String observacionSolicitudConvenio = "SE SOLICITA CONVENIO PARA EL SUMINISTRO "
        + tbSuministro.getNumInscripcion() + " CON CATEGORIA " + categoria + " POR LA DEUDA DE S/ "
        + datosSolicitudConvenio.getMontoTotalRecibos();
    String observacionAdicional = Constantes.OBSERVACION_SOLICITUD_CONVENIO;
    String observacion = observacionSolicitudConvenio + ". " + observacionAdicional;
    // DATOS PARA LLENAR TbSolicitudServicio
    datosSolicitudRecepcion.setIdProvincia(tbSuministro.getIdProvincia());
    datosSolicitudRecepcion.setIdDistrito(tbSuministro.getIdDistrito());
    datosSolicitudRecepcion
        .setIdTipoSolicitanteT(Parametro.IdTipoSolicitanteConvenio_REPRESENTANTE.getVal().equals(
            idTipoSolicitanteConvenioT) ? Parametro.IdTipoSolicitanteT_REPRESENTANTE.getVal()
                : Parametro.IdTipoSolicitanteT_TITULAR.getVal());
    datosSolicitudRecepcion.setNumInscripcion(tbSuministro.getNumInscripcion());
    datosSolicitudRecepcion.setFechaRecepcion(fechaAhora);
    datosSolicitudRecepcion.setIdMedidor(null);
    datosSolicitudRecepcion
        .setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_NO_CONFIRMADO.getVal());
    datosSolicitudRecepcion.setIdCategoria(datosSolicitudConvenio.getIdCorrCategoria());
    datosSolicitudRecepcion.setIdCoaguaDiametroT(null);
    datosSolicitudRecepcion.setIdCodesaDiametroT(null);
    datosSolicitudRecepcion.setAreaDerivar(Parametro.IdArea_COMERCIALIZACION.getVal());
    datosSolicitudRecepcion.setDocumentosCompletos(true);
    datosSolicitudRecepcion.setObservacion(observacion);
    datosSolicitudRecepcion.setNumPredio(null);
    datosSolicitudRecepcion.setIdTipoServicioT(tbSuministro.getIdTipoServicioT());
    datosSolicitudRecepcion
        .setIdUsuarioRecepcion(servicioUsuario.getIdUsuarioLogueadoTipoPlataforma());
    datosSolicitudRecepcion.setFechaVencimiento(fechaAhora); // PAra setear directo
                                                             // ObjetoRegistrarSolicitudServicio

    // DATOS COMPLEMENTARIOS
    TbPredio tbPredio = tbSuministro.getTbPredio();
    TbPredioDireccion tbPredioDireccion = tbPredio.getTbPredioDireccion();

    datosComplementariosSolicitanteRepresentante.setDir(tbSuministro.getDireccionPredio());
    datosComplementariosSolicitanteRepresentante.setEstablecimiento("");
    datosComplementariosSolicitanteRepresentante.setDist(tbSuministro.getIdDistrito());
    datosComplementariosSolicitanteRepresentante.setProv(tbSuministro.getIdProvincia());
    datosComplementariosSolicitanteRepresentante
        .setTipoComp(Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal());
    datosComplementariosSolicitanteRepresentante.setLote(tbPredioDireccion.getLote());
    datosComplementariosSolicitanteRepresentante.setMzn(tbPredioDireccion.getManzana());
    datosComplementariosSolicitanteRepresentante.setNumMun(tbPredioDireccion.getNumero());
    datosComplementariosSolicitanteRepresentante
        .setNumVia(tbPredioDireccion.getTbVia().getNumVia());
    datosComplementariosSolicitanteRepresentante
        .setNumZona(tbPredioDireccion.getTbZona().getNumZona());
    datosComplementariosSolicitanteRepresentante.setRef(tbPredioDireccion.getReferencia());

    DatosComplementarios datosComplementariosSolicitante = new DatosComplementarios();
    DatosComplementarios datosComplementariosRepresentante = new DatosComplementarios();
    if (Parametro.IdTipoSolicitanteConvenio_REPRESENTANTE.getVal()
        .equals(idTipoSolicitanteConvenioT)) {

      List<TbSuministroTitular> listaTitular =
          new ArrayList<TbSuministroTitular>(tbSuministro.getTbSuministroTitularCollection());
      TbSuministroTitular tbSuministroTitular = null;
      for (TbSuministroTitular tbSuministroTitularAux : listaTitular) {
        if (Boolean.TRUE.equals(tbSuministroTitularAux.getHabilitado()) && tbSuministroTitularAux
            .getIdTipoResponsableT().equals(Parametro.IdTipoResponsableT_PROPIETARIO.getVal())) {
          tbSuministroTitular = tbSuministroTitularAux;
        }
      }
      TbCliente tbCliente = tbSuministroTitular.getTbCliente();
      datosComplementariosSolicitante.setTipoDoc(tbCliente.getTbClientePK().getIdTipoDocumentoT());
      datosComplementariosSolicitante.setCodigo(tbCliente.getTbClientePK().getIdCliente());
      datosComplementariosSolicitante.setNombre(tbCliente.getNombreCliente());
      datosComplementariosSolicitante.setApePat(tbCliente.getApellidoPaterno() == null ? ""
          : tbCliente.getApellidoPaterno().trim().toUpperCase());
      datosComplementariosSolicitante.setApeMat(tbCliente.getApellidoMaterno() == null ? ""
          : tbCliente.getApellidoMaterno().trim().toUpperCase());
      // datosComplementariosSolicitante.setEmail(tbCliente.getEmailCliente() == null ?
      // datosComplementariosSolicitanteRepresentante.getEmail() :
      // tbCliente.getEmailCliente().trim());
      datosComplementariosSolicitante.setEmail(tbCliente.getEmailCliente() == null ? ""
          : datosComplementariosSolicitanteRepresentante.getEmail().trim());
      datosComplementariosSolicitante.setTelcel(
          tbCliente.getCelularCliente() == null ? "" : tbCliente.getCelularCliente().trim());
      datosComplementariosSolicitante.setTelfijo(
          tbCliente.getTelefonoCliente() == null ? "" : tbCliente.getTelefonoCliente().trim());

      datosComplementariosSolicitante.setDir(tbSuministro.getDireccionPredio());
      datosComplementariosSolicitante.setEstablecimiento("");
      datosComplementariosSolicitante.setDist(tbSuministro.getIdDistrito());
      datosComplementariosSolicitante.setProv(tbSuministro.getIdProvincia());
      datosComplementariosSolicitante
          .setTipoComp(Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal());
      datosComplementariosSolicitante.setLote(tbPredioDireccion.getLote());
      datosComplementariosSolicitante.setMzn(tbPredioDireccion.getManzana());
      datosComplementariosSolicitante.setNumMun(tbPredioDireccion.getNumero());
      datosComplementariosSolicitante.setNumVia(tbPredioDireccion.getTbVia().getNumVia());
      datosComplementariosSolicitante.setNumZona(tbPredioDireccion.getTbZona().getNumZona());
      datosComplementariosSolicitante.setRef(tbPredioDireccion.getReferencia());

      datosComplementariosRepresentante = datosComplementariosSolicitanteRepresentante;
      datosComplementariosRepresentante
          .setTipoComp(Parametro.IdTipoComplementoSolicitudT_REPRESENTANTE.getVal());
      datosSolicitudRecepcion.setDatosComplementariosSolicitante(datosComplementariosSolicitante);
      datosSolicitudRecepcion
          .setDatosComplementariosRepresentante(datosComplementariosRepresentante);
    } else {
      datosComplementariosSolicitante = datosComplementariosSolicitanteRepresentante;
      datosComplementariosRepresentante = null;
      datosSolicitudRecepcion
          .setDatosComplementariosSolicitante(datosComplementariosSolicitanteRepresentante);
      datosSolicitudRecepcion
          .setDatosComplementariosRepresentante(datosComplementariosRepresentante);
    }

    DatosComplementarios datosComplementariosPredio = new DatosComplementarios();
    datosComplementariosPredio.setNombre("");
    datosComplementariosPredio.setApePat("");
    datosComplementariosPredio.setApeMat("");
    datosComplementariosPredio.setEstablecimiento("");
    datosComplementariosPredio.setCodigo(datosComplementariosSolicitante.getCodigo());
    datosComplementariosPredio.setDir(tbSuministro.getDireccionPredio());
    datosComplementariosPredio.setDist(tbSuministro.getIdDistrito());
    datosComplementariosPredio.setProv(tbSuministro.getIdProvincia());
    datosComplementariosPredio.setTipoComp(Parametro.IdTipoComplementoSolicitudT_PREDIO.getVal());
    datosComplementariosPredio.setTipoDoc(datosComplementariosSolicitante.getTipoDoc());
    datosComplementariosPredio.setLote(tbPredioDireccion.getLote());
    datosComplementariosPredio.setMzn(tbPredioDireccion.getManzana());
    datosComplementariosPredio.setNumMun(tbPredioDireccion.getNumero());
    datosComplementariosPredio.setNumVia(tbPredioDireccion.getTbVia().getNumVia());
    datosComplementariosPredio.setNumZona(tbPredioDireccion.getTbZona().getNumZona());
    datosComplementariosPredio.setTelcel(datosComplementariosSolicitante.getTelcel());
    datosComplementariosPredio.setTelfijo(datosComplementariosSolicitante.getTelfijo());
    datosComplementariosPredio.setEmail(datosComplementariosSolicitante.getEmail());
    datosComplementariosPredio.setRef(datosComplementariosSolicitante.getRef());
    datosSolicitudRecepcion.setDatosComplementariosPredio(datosComplementariosPredio);

    // SERVICIOS
    ArrayList<ServicioSolicitado> listaServicios = new ArrayList<ServicioSolicitado>();
    ServicioSolicitado servicioSolicitado = new ServicioSolicitado();
    servicioSolicitado.setNumServicio(Parametro.SERVICIO_SolicitudConvenio.getInt());
    servicioSolicitado.setCantidad(1);
    servicioSolicitado.setCosto(BigDecimal.ZERO);
    listaServicios.add(servicioSolicitado);
    datosSolicitudRecepcion.setListaServicios(listaServicios);

    // SERVICIO CONVENIO
    SolicitudConvenio solicitudConvenio = new SolicitudConvenio();
    solicitudConvenio.setNum_inscripcion(tbSuministro.getNumInscripcion());
    // CAMPOS PARA EL TITULAR
    solicitudConvenio
        .setId_tipo_documento_titular_t(datosSolicitudConvenio.getIdTipoDocumentoTitularT());
    solicitudConvenio.setId_titular(datosSolicitudConvenio.getIdTitular());
    solicitudConvenio.setNombre_titular(datosSolicitudConvenio.getNombreTitular());
    solicitudConvenio
        .setApellido_paterno_titular(datosSolicitudConvenio.getApellidoPaternoTitular());
    solicitudConvenio
        .setApellido_materno_titular(datosSolicitudConvenio.getApellidoMaternoTitular());

    solicitudConvenio.setNombre_completo_titular(datosSolicitudConvenio.getNombreCompletoTitular());
    solicitudConvenio.setId_provincia(tbSuministro.getIdProvincia());
    solicitudConvenio.setId_distrito(tbSuministro.getIdDistrito());
    solicitudConvenio.setDireccion_predio(tbSuministro.getDireccionPredio());
    solicitudConvenio.setFecha_registro(fechaAhora);
    solicitudConvenio
        .setId_estado_atencion_t(Parametro.IdEstadoAtencionSolicitudT_NO_CONFIRMADO.getVal());
    solicitudConvenio.setId_usuario_registro(servicioUsuario.getIdUsuarioLogueadoTipoPlataforma());
    solicitudConvenio.setId_tipo_solicitante_convenio_t(idTipoSolicitanteConvenioT);
    solicitudConvenio
        .setId_tipo_documento_solicitante_t(datosComplementariosSolicitante.getTipoDoc());
    solicitudConvenio.setId_solicitante(datosComplementariosSolicitante.getCodigo());
    solicitudConvenio
        .setDigito_verificador_solicitante(datosSolicitudConvenio.getDigitoVerificador());
    solicitudConvenio.setNombre_solicitante(datosComplementariosSolicitante.getNombre());
    solicitudConvenio.setApellido_paterno_solicitante(datosComplementariosSolicitante.getApePat());
    solicitudConvenio.setApellido_materno_solicitante(datosComplementariosSolicitante.getApeMat());
    solicitudConvenio.setNombre_completo_solicitante(Funciones.getNombreCompletoApellidosNombre(
        datosComplementariosSolicitante.getNombre(), datosComplementariosSolicitante.getApePat(),
        datosComplementariosSolicitante.getApeMat()));
    solicitudConvenio.setDireccion_solicitante(datosComplementariosSolicitante.getDir());
    solicitudConvenio.setTelefono_celular_solicitante(datosComplementariosSolicitante.getTelcel());
    solicitudConvenio.setEmail_solicitante(datosComplementariosSolicitante.getEmail());

    if (datosComplementariosRepresentante != null) {
      solicitudConvenio
          .setId_tipo_documento_representante_t(datosComplementariosRepresentante.getTipoDoc());
      solicitudConvenio.setId_representante(datosComplementariosRepresentante.getCodigo());
      solicitudConvenio.setDigito_verificador_solicitante(null);
      solicitudConvenio
          .setDigito_verificador_representante(datosSolicitudConvenio.getDigitoVerificador());
      solicitudConvenio.setNombre_representante(datosComplementariosRepresentante.getNombre());
      solicitudConvenio
          .setApellido_paterno_representante(datosComplementariosRepresentante.getApePat());
      solicitudConvenio
          .setApellido_materno_representante(datosComplementariosRepresentante.getApeMat());
      solicitudConvenio.setNombre_completo_representante(
          Funciones.getNombreCompletoApellidosNombre(datosComplementariosRepresentante.getNombre(),
              datosComplementariosRepresentante.getApePat(),
              datosComplementariosRepresentante.getApeMat()));
      solicitudConvenio.setDireccion_representante(datosComplementariosRepresentante.getDir());
      solicitudConvenio
          .setTelefono_celular_representante(datosComplementariosRepresentante.getTelcel());
      solicitudConvenio.setEmail_representante(datosComplementariosRepresentante.getEmail());
    }

    solicitudConvenio.setId_tipo_convenio_t(Parametro.IdTipoConvenio_POR_DEUDA.getVal());
    solicitudConvenio.setId_tipo_filiacion_t(datosSolicitudConvenio.getIdTipoFiliacionT());
    solicitudConvenio.setFiliacion_otro(datosSolicitudConvenio.getFiliciacionOtro());
    solicitudConvenio.setId_corr_categoria(datosSolicitudConvenio.getIdCorrCategoria());
    solicitudConvenio.setTam(datosSolicitudConvenio.getTam());
    solicitudConvenio.setTasa(datosSolicitudConvenio.getTasa());
    solicitudConvenio
        .setId_corr_convenio_anterior(datosSolicitudConvenio.getIdCorrConvenioAnterior());
    solicitudConvenio.setMonto_convenio_anterior(datosSolicitudConvenio.getMontoConvenioAnterior());

    solicitudConvenio.setNum_recibos(datosSolicitudConvenio.getNumRecibos());
    solicitudConvenio.setMonto_total_recibos(datosSolicitudConvenio.getMontoTotalRecibos());
    solicitudConvenio.setMin_cuota_inicial(datosSolicitudConvenio.getMinCuotaInicial());
    solicitudConvenio.setMax_num_cuotas(datosSolicitudConvenio.getMaxNumeroCuotas());
    solicitudConvenio.setMonto_cuota_inicial(datosSolicitudConvenio.getMontoCuotaInicial());
    solicitudConvenio.setMonto_saldo(datosSolicitudConvenio.getMontoSaldo());
    solicitudConvenio.setNum_cuotas(datosSolicitudConvenio.getNumCuotas());
    solicitudConvenio.setMonto_cuota(datosSolicitudConvenio.getMontoCuota());
    solicitudConvenio.setMonto_cuota_fija(datosSolicitudConvenio.getMontoCuotaFija());

    solicitudConvenio.setNum_documentos_adjuntos(datosSolicitudConvenio.getNumDocumentosAdjuntos());
    solicitudConvenio.setObservacion(observacion);
    solicitudConvenio
        .setFlag_acepta_notificado_email(datosSolicitudConvenio.getFlagAceptaNotificadoEmail());
    // solicitudConvenio.setFlag_solicita_facilidades_pago(datosSolicitudConvenio.getFlagSolicitaFacilidadesPago());
    solicitudConvenio.setFlag_confirmado(Boolean.FALSE);
    solicitudConvenio
        .setToken_confirmacion(sisgeco.seguridad.helper.Funciones.generaTokenAleatorio());

    List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos =
        datosSolicitudConvenio.getListaDocumentosAdjuntos();
    /*
     * for (DatosDocumentosAdjuntos datosDocumentosAdjuntos : listaDocumentosAdjuntos) {
     * verlog.info("====DOCUMENTOS_ADJUNTOS"); verlog.info(datosDocumentosAdjuntos.toString()); }
     */
    solicitudConvenio.setListaDocumentosAdjuntos(listaDocumentosAdjuntos);
    List<Long> listaRecibos = datosSolicitudConvenio.getListaRecibos();
    solicitudConvenio.setListaRecibos(listaRecibos);

    datosSolicitudRecepcion.setSolicitudConvenio(solicitudConvenio);

    return datosSolicitudRecepcion;
  }

  public byte[] generarRepMacConvenioPorDecretoUrgencia(HttpServletRequest req) {
    long idCorrConvenio = Long.parseLong(req.getParameter("idCorrConvenio"));
    boolean duplicado = Boolean.FALSE;
    byte[] resp = null;
    Map parametros = new HashMap();
    try {
      parametros.put("duplicado", duplicado);
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      parametros.put("id_corr_convenio", idCorrConvenio);
      JasperPrint jasperPrint =
          delegateCM.generarReporte("Rep_Mac_ConvenioPOR_DECRETO_URGENCIA.jasper", parametros);
      resp = JasperExportManager.exportReportToPdf(jasperPrint);
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
    return resp;
  }

  // REMOTO
  // USADO PARA LAS SLICITUDES WD DE CONVENIO, RECLAMO, FACTIBILIDAD
  public byte[] generarReporteSolicitudServicioActividadNoColateral(HttpServletRequest req) {
    long numSolicitud = Long.parseLong(req.getParameter("numSolicitud"));
    int idProvincia = Integer.parseInt(req.getParameter("idProvincia"));
    boolean duplicado = Boolean.FALSE;
    byte[] resp = null;
    Map parametros = new HashMap();
    try {
      parametros.put("duplicado", duplicado);
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      parametros.put("nro_solicitud", numSolicitud);
      parametros.put("id_provincia", idProvincia);
      verlog.info("nro_solicitud: " + numSolicitud);
      verlog.info("id_provincia: " + idProvincia);
      JasperPrint jasperPrint = delegateCM
          .generarReporte("Rep_Mac_Solicitud_Servicion_Actividad_No_Colateral.jasper", parametros);
      resp = JasperExportManager.exportReportToPdf(jasperPrint);
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
    return resp;
  }

  @RequestMapping(value = "guardarResponsableProblema.htm")
  public @ResponseBody String registrarResponsableProblema(ModelMap modelo,
      HttpServletRequest req) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long idCorrProblemaResponsable = Util_Request.getLong(req, "idCorrProblemaResponsable");
      Long idCorrTipoReclamoProblema = Util_Request.getLong(req, "idCorrTipoReclamoProblema");
      String dniResponsable = Util_Request.getString(req, "dniResponsable");
      String nombreResponsable = Util_Request.getString(req, "nombreResponsable");
      Integer idProvincia = Util_Request.getInt(req, "idProvincia");
      Integer idDistrito = Util_Request.getInt(req, "idDistrito");
      String telefonoResponsable = Util_Request.getString(req, "telefonoResponsable");
      Boolean isUpdate = Util_Request.getBoolean(req, "isUpdate");

      TbProblemaResponsable responsable = delegateMAC
          .restriccionProblemaResponsable(idCorrTipoReclamoProblema, idProvincia, idDistrito);
      if (responsable != null && !isUpdate) {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje(
            "YA EXISTE RESPONSABLE PARA ESTE PROBLEMA, DNI Nro " + responsable.getDniResponsable()
                + " PROVINCIA " + idProvincia + " DISTRITO " + idDistrito);
      } else {
        responsable = new TbProblemaResponsable();
        if (isUpdate) {
          responsable.setIdCorrProblemaResponsable(idCorrProblemaResponsable);
        }
        responsable.setIdCorrTipoReclamoProblema(idCorrTipoReclamoProblema);
        responsable.setDniResponsable(dniResponsable);
        responsable.setNombreResponsable(nombreResponsable);
        responsable.setIdProvincia(idProvincia);
        responsable.setIdDistrito(idDistrito);
        responsable.setFechaRegistro(new Fecha().getDate());
        responsable.setTelefonoResponsable(telefonoResponsable);
        responsable.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
        responsable.setNombreUsuarioRegistro(serviUsuario.getUsuario().getApellidoPaterno() + " "
            + serviUsuario.getUsuario().getApellidoMaterno() + " "
            + serviUsuario.getUsuario().getNombres());
        delegateMAC.guardarActualizarTbProblemaResponsable(responsable, isUpdate);
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje(
            "EL RESPONSABLE SE " + (isUpdate ? "ACTUALIZO" : "REGISTRO") + " SATISFACTORIAMENTE");
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("registrarResponsable.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      respuesta.setMensaje("EXCEPCI&Oacute;N " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarSuministroProblema.htm")
  public @ResponseBody String buscarSuministroProblema(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    Long numSuministro = Util_Request.getLong(request, "numInscripcion");
    TO_Cliente_Problema_Web cliente_web = new TO_Cliente_Problema_Web();
    try {

      cliente_web = delegateCatastro.buscarSuministroProblemaService(numSuministro);
      if (cliente_web != null) {
        respuesta.setData(JSONSerializer.toJSON(cliente_web).toString());
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("" + "Suministro encontrado");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("Suministro no encontrado");
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarSuministroRegistrarProblema.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();

  }

  @RequestMapping(value = "buscarTipoReclamoProblemas.htm")
  public @ResponseBody String buscarTipoReclamoProblemas(ModelMap modelo,
      HttpServletRequest request) {
    String idTipoReclamoProblema = Util_Request.getString(request, "idTipo");
    int reclamoProblema = 2;// 1: RECLAMO, 2: PROBLEMA
    List<TbTipoReclamoProblema> listaTbTipoReclamoProblema = null;
    List<TO_TipoReclamoProblema> listaTbTipoReclamoProblemaConv = null;
    try {
      listaTbTipoReclamoProblema = delegateReclamos.getListaReclamoProblemaPorTipo(reclamoProblema,
          idTipoReclamoProblema, null);
      listaTbTipoReclamoProblemaConv =
          Utiles_Convert_Entidad_TO.convierteTipoReclamoProblemaATO(listaTbTipoReclamoProblema);
    } catch (Exception ex) {
      verlog.error(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(listaTbTipoReclamoProblemaConv).toString();
  }

  public String registrarProblemaWeb(HttpServletRequest req) {
    TO_Respuesta respuesta = new TO_Respuesta();
    TbTipoReclamoProblema tbTipoReclamoProblema = null;

    try {
      Long numSuministro = (req.getParameter("numSuministro").equals("")) ? null
          : Long.parseLong(req.getParameter("numSuministro"));
      String modAtencion = req.getParameter("modAtencion");
      String prioridadAtencion = req.getParameter("prioridadAtencion");
      String apePaterno = Util_Request.getStringUpper(req, "apePaterno");
      String apeMaterno = Util_Request.getStringUpper(req, "apeMaterno");
      String nombres = Util_Request.getStringUpper(req, "nombres");
      String numDocumentoIdentidad = Util_Request.getStringUpper(req, "numDocumento");
      String razSocial = Util_Request.getStringUpper(req, "razSocial");
      String calle = Util_Request.getStringUpper(req, "calle");
      String numero = Util_Request.getStringUpper(req, "numero");
      String manzana = Util_Request.getStringUpper(req, "manzana");
      String lote = Util_Request.getStringUpper(req, "lote");
      String barrio = Util_Request.getStringUpper(req, "barrio");
      int idDistrito = Util_Request.getInt(req, "idDistrito");
      int idProvincia = Util_Request.getInt(req, "idProvincia");
      int numZona = Util_Request.getInt(req, "numZona");
      int numVia = Util_Request.getInt(req, "numVia");
      String direccionCompleta = Util_Request.getStringUpper(req, "direccionCompleta");
      String telefono = Util_Request.getStringUpper(req, "telefono");
      String email = Util_Request.getStringUpper(req, "email");
      Long idProblema = Util_Request.getLong(req, "idProblema");//
      String referenciaProblema = Util_Request.getString(req, "referenciaProblema");
      String desProblema = Util_Request.getStringUpper(req, "desProblema");
      String breveDescripcionProblema =
          Util_Request.getStringUpper(req, "breveDescripcionProblema");
      String idTipoConocimientoProblema =
          Util_Request.getStringUpper(req, "idTipoConocimientoProblema");
      String tipoConocimientoProblemaOtro =
          Util_Request.getStringUpper(req, "tipoConocimientoProblemaOtro");
      String idTipoDocumentoT = Util_Request.getString(req, "idTipoDocumentoT");
      String idTipoSolicitanteProblemaT = Util_Request.getString(req, "idTipoSolicitanteProblemaT");
      Long solicitudNoAtendida = Util_Request.getLong(req, "solicitudNoAtendida");
      tbTipoReclamoProblema = delegateReclamos.buscarTipoReclamoProblema(idProblema);

      TbProblema tbProblema = new TbProblema();
      // tbProblema.setIdCorrTbProblemas(tipProblema);//autoincremental
      tbProblema.setTbTipoReclamoProblema(new TbTipoReclamoProblema(idProblema));
      tbProblema.setIdModalidadProblemaReclamoT(modAtencion);
      tbProblema.setTbSuministro(numSuministro == null ? null : new TbSuministro(numSuministro));
      // tbProblema.setFecha(new Fecha(fecha, Fecha.DATE_FORMAT_DEFAULT).getDate());
      tbProblema.setFecha(
          new Fecha(Calendar.getInstance().getTime(), Fecha.DATE_FORMAT_DEFAULT).getDate());
      // tbProblema.setHora(new Fecha(hora, Fecha.DATE_FORMAT_HOUR).getDate());
      tbProblema
          .setHora(new Fecha(Calendar.getInstance().getTime(), Fecha.DATE_FORMAT_HOUR).getDate());
      tbProblema.setDescripcionProblema(breveDescripcionProblema);
      tbProblema.setIdProblemaPrioridadT(prioridadAtencion);
      tbProblema.setOrdenTrabajoEntre01(referenciaProblema);
      tbProblema.setOrdenTrabajoEntre02(null);
      tbProblema.setPlazoAtencion(tbTipoReclamoProblema.getPlazoAtencionComoProblema());
      tbProblema.setFlagPendiente(true);
      tbProblema.setDniUsuarioRecepcion(Parametro.idUsuarioSistema_USUARIO_WEB.getVal());
      tbProblema.setIdProvincia(idProvincia);
      tbProblema.setIdDistrito(idDistrito);
      tbProblema.setIdTipoConocimientoProblemaT(idTipoConocimientoProblema);
      tbProblema.setTipoConocimientoProblemaOtro(tipoConocimientoProblemaOtro);
      tbProblema.setTbTipoReclamoProblema(tbTipoReclamoProblema);
      tbProblema.setIdTipoPlataformaT(Parametro.idTipoPlataformaT_PAGINA_WEB.getInt());
      tbProblema.setIdEstadoProblemaT(Parametro.idEstadoProblema_EN_ATENCION.getVal());
      tbProblema.setFlagDebeNotificarseEmail(true);
      tbProblema.setSolicitudNoAtendida(solicitudNoAtendida);

      TbProblemaSolicitante tbProblemaSolicitante = new TbProblemaSolicitante();
      // tbProblemaSolicitante.setIdCorrTbProblemas(tbProblema.getIdCorrTbProblemas());
      tbProblemaSolicitante.setApPaterno(apePaterno);
      tbProblemaSolicitante.setApMaterno(apeMaterno);
      tbProblemaSolicitante.setNombres(nombres);
      tbProblemaSolicitante.setDocumentoIdentidad(numDocumentoIdentidad);
      tbProblemaSolicitante.setRazonSocial(razSocial);
      tbProblemaSolicitante.setVia(calle);
      tbProblemaSolicitante.setZona(barrio);
      tbProblemaSolicitante.setIdProvincia(idProvincia);
      tbProblemaSolicitante.setIdDistrito(idDistrito);
      tbProblemaSolicitante.setNumVia(numVia);
      tbProblemaSolicitante.setNumZona(numZona);
      tbProblemaSolicitante.setTelefono(telefono);
      tbProblemaSolicitante.setEmail(email);
      tbProblemaSolicitante.setNumero(numero);
      tbProblemaSolicitante.setDireccionCompleta(direccionCompleta);
      tbProblemaSolicitante.setLote(lote);
      tbProblemaSolicitante.setManzana(manzana);
      tbProblemaSolicitante.setIdTipoDocumentoT(idTipoDocumentoT);
      tbProblemaSolicitante.setIdTipoSolicitanteProblemaT(idTipoSolicitanteProblemaT);

      TbProblemaDocumentosAdjuntos documentoProblema = new TbProblemaDocumentosAdjuntos();
      JSONArray listaDocumentosAdjuntos =
          JSONArray.fromObject(req.getParameter("listaDocumentosAdjuntos"));
      List<DatosDocumentosAdjuntos> datosDocumentosAdjuntos =
          new ArrayList<DatosDocumentosAdjuntos>();
      for (int i = 0; i < listaDocumentosAdjuntos.size(); i++) {
        JSONObject documento = listaDocumentosAdjuntos.getJSONObject(i);
        documentoProblema.setNombreArchivo(documento.getString("nombreArchivo"));
        documentoProblema.setContentType(documento.getString("contentType"));
        documentoProblema.setUrl(documento.getString("url"));
        documentoProblema.setExtension(documento.getString("extension"));
        verlog.info("documento_url: " + documento.getString("url"));
        verlog.info("documento_archivo: " + documento.getString("archivo"));
      }
      delegateReclamos.registrarProblema(tbProblema, tbProblemaSolicitante, documentoProblema);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje(
          "SE REGISTRÓ LA SOLICITUD DE PROBLEMA Nro " + tbProblema.getIdCorrTbProblemas());

      // obteniendo provincia - distrito y cogrreo del operador mac
      TbDistrito distrito = servicioListas.buscarDistrito(idProvincia, idDistrito);
      TbProvincia provincia = servicioListas.buscarProvincia(idProvincia);
      String correoMac = servicioUsuario.getEmailZonal(idProvincia, idDistrito);
      //
      JSONObject obj = new JSONObject();
      obj.put("idCorrProblema", tbProblema.getIdCorrTbProblemas().toString());
      obj.put("emailSolicitante", tbProblemaSolicitante.getEmail());
      obj.put("urlArchivo", documentoProblema.getUrl());
      obj.put("nombreArchivo", documentoProblema.getNombreArchivo());
      obj.put("emailUsuarioMac", correoMac);
      obj.put("descProvincia", provincia.getDescripcionProvincia());
      obj.put("descDistrito", distrito.getDescripcionDistrito());
      obj.put("numSuministro", numSuministro);
      respuesta.setData(JSONSerializer.toJSON(obj.toString()).toString());
    } catch (RuntimeException ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.error("RuntimeException registrarProblema: " + ex.toString(), ex);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.error("Exception registrarProblema: " + ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  public byte[] generarRepMacProblema(HttpServletRequest req) {
    long idCorrProblema = Long.parseLong(req.getParameter("idCorrProblema"));
    boolean duplicado = Boolean.FALSE;
    byte[] resp = null;
    Map parametros = new HashMap();
    Problema problema = delegateReclamos.buscarProblema(idCorrProblema);
    Integer idTipoProblema = Integer.valueOf(String.valueOf(problema.getIdTipoProblemaT()));
    try {
      parametros.put("duplicado", duplicado);
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      parametros.put("id_corr_problema", idCorrProblema);
      JasperPrint jasperPrint = null;
      if (idTipoProblema.equals(Parametro.IdTipoProblema_GENERAL_COMERCIAL_NRF.getInt())
          || idTipoProblema.equals(Parametro.IdTipoProblema_GENERAL_COMERCIAL_RF.getInt())
          || idTipoProblema.equals(Parametro.IdTipoProblema_GENERAL_OPERACIONAL.getInt())) {
        jasperPrint = delegateCM.generarReporte(
            "Rep_Mac_Solicitud_Atencion_Problemas_Alcance_General.jasper", parametros);
      } else if (idTipoProblema.equals(Parametro.IdTipoProblema_PARTICULAR_COMERCIAL_NRF.getInt())
          || idTipoProblema.equals(Parametro.IdTipoProblema_PARTICULAR_OPERACIONAL.getInt())) {
        jasperPrint = delegateCM
            .generarReporte("Rep_Mac_Solicitud_Atencion_Problemas_Particulares.jasper", parametros);
      } else {
        throw new ExceptionComercial("NO EXISTE EL TIPO DE PROBLEMA CON CÓDIGO: " + idTipoProblema);
      }
      resp = JasperExportManager.exportReportToPdf(jasperPrint);
    } catch (Exception ex) {
      verlog.warn(ex.toString(), ex);
    }
    return resp;
  }

  public String confirmaClienteConformidadProblema(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String tokenParaConfirmacion = Util_Request.getString(request, "tokenParaConfirmacion");
      delegateReclamos.confirmaClienteConformidadProblema(tokenParaConfirmacion);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("CONFIRMACIÓN SATISFACTORIA");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("confirmaClienteConformidadProblema.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  // SOLICITUD DE RECLAMO
  // MODELO buscarDataSuministroReclamo.htm
  public String validarSuministroParaSolicitudReclamo(HttpServletRequest request) {
    // Usa las mismas validaciones que verificarDisponibilidadRefinanciamientoConvenio.htm
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numInscripcion = Util_Request.getLong(request, "numInscripcion"); // delegateMAC.verificarSiEsTitularDelSuministro(numInscripcion,
                                                                             // titularSuministro);
      delegateMAC.verificarSiTieneSolicitudReclamoPendiente(numInscripcion);
      DataSuministroReclamo dataSuministroReclamo = delegateReclamos.buscarDataSuministroReclamo(
          numInscripcion, 0, Parametro.idTipoPlataformaT_PAGINA_WEB.getInt(), null, null);
      if (dataSuministroReclamo.getListaReciboFacturacion().isEmpty())
        throw new ExceptionComercial("NO TIENE RECIBOS DISPONIBLES PARA SOLICITAR RECLAMO");
      JsonConfig x = new JsonConfig(); // no se hace el jsonconfig para el Boolean flagTieneDeuda;
                                       // porque siempre se va a setear false o true, nunca null. Si
                                       // fuera null usar el config
      // USAR EL MÉTODO get no is para los booleanos. porque no se generara atributo en el json
      JSON_Util.registrarValorPorDefecto(x, Long.class, null); // Para tiempoMesesConexionAgua
                                                               // tiempoMesesConexionDesague que
                                                               // pueden recibir nullos, si no se
                                                               // poner valor por defecto en js
                                                               // llegan con cero.
      JSON js = JSONSerializer.toJSON(dataSuministroReclamo, x);
      respuesta.setData(js.toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("VALIDACION CORRECTA");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("validarSuministroParaSolicitudReclamo.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  // REMOTO
  public String registrarSolicitudReclamo(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String idTipoSolicitanteReclamoT =
          Util_Request.getString(request, "idTipoSolicitanteReclamoT");
      JSONObject jsonDatosSolictudReclamo =
          JSONObject.fromObject(request.getParameter("datosSolictudReclamo"));
      JSONObject jsonDatosComplementariosSolicitanteRepresentante = JSONObject
          .fromObject(request.getParameter("datosComplementariosSolicitanteRepresentante"));
      JSONArray jsonRecibos = JSONArray.fromObject(request.getParameter("recibos"));
      List<Long> arrayIdsRecibosFacturacion = new ArrayList<Long>(1);
      for (int i = 0; i < jsonRecibos.size(); i++) {
        JSONObject documento = jsonRecibos.getJSONObject(i);
        Long idCorrRecibo = documento.getLong("idCorrRecibo");
        arrayIdsRecibosFacturacion.add(idCorrRecibo);
      }
      DatosSolicitudReclamo datosSolicitudReclamo = (DatosSolicitudReclamo) JSONObject
          .toBean(jsonDatosSolictudReclamo, getJsonConfigSolicitudServicioReclamo());
      datosSolicitudReclamo.setListaRecibos(arrayIdsRecibosFacturacion);
      DatosComplementarios datosComplementariosSolicitanteRepresentante =
          (DatosComplementarios) JSONObject.toBean(jsonDatosComplementariosSolicitanteRepresentante,
              DatosComplementarios.class);
      TbSuministro tbSuministro =
          delegateCatastro.buscarSuministro(datosSolicitudReclamo.getNumInscripcion(), false);
      Date fechaAhora = Calendar.getInstance().getTime();
      DatosSolicitudRecepcion datosSolicitud =
          generarDatosRecepcionSolicitudReclamo(tbSuministro, idTipoSolicitanteReclamoT, fechaAhora,
              datosComplementariosSolicitanteRepresentante, datosSolicitudReclamo);
      TbSolicitudServicio tbSolicitudServicio = getTbSolicitudServicioParaRegistro(datosSolicitud);
      List<TbSolicitudDatosComplementarios> listaTbSolicitudDatosComplementarioses =
          getListaTbSolicitudDatosComplementariosFromDatosComplementario(
              datosSolicitud.getDatosComplementariosSolicitante(),
              datosSolicitud.getDatosComplementariosRepresentante(),
              datosSolicitud.getDatosComplementariosPredio());
      String establecimiento = getEstablecimientoDesdeSolicitud(datosSolicitud);
      ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio =
          new ObjetoRegistrarSolicitudServicio();
      objetoRegistrarSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
      objetoRegistrarSolicitudServicio.setFecha_vencimiento(datosSolicitud.getFechaVencimiento());
      objetoRegistrarSolicitudServicio
          .setListaServicioSolicitados(datosSolicitud.getListaServicios());
      objetoRegistrarSolicitudServicio
          .setTbSolicitudDatosComplementarioses(listaTbSolicitudDatosComplementarioses);
      objetoRegistrarSolicitudServicio.setEstablecimiento(establecimiento);
      objetoRegistrarSolicitudServicio.setAreaDerivar(datosSolicitud.getAreaDerivar());
      objetoRegistrarSolicitudServicio
          .setTbSolicitudServicioReclamo(datosSolicitud.getTbSolicitudServicioReclamo());
      objetoRegistrarSolicitudServicio.setTbSolicitudServicioReclamoDocumentosAdjuntosCollection(
          datosSolicitud.getTbSolicitudServicioReclamoDocumentosAdjuntosCollection());
      objetoRegistrarSolicitudServicio.setTbSolicitudServicioReclamoRecibosCollection(
          datosSolicitud.getTbSolicitudServicioReclamoRecibosCollection());
      delegateMAC.registrarSolicitudServicioReclamo(objetoRegistrarSolicitudServicio);
      System.out.println("SOLICITUD_REC_REGISTRADA: " + tbSolicitudServicio.getNumSolicitud());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setData("" + datosSolicitud.getTbSolicitudServicioReclamo().getTokenConfirmacion()
          + "," + servicioParametros.getParametro("MAX_MINUTOS_CONFIRMAR_SOLICITUD_CONVENIO"));
      respuesta.setMensaje("SE HA REGISTRADO SATISFACTORIAMENTE LA SOLICITUD DE CONVENIO  Nro"
          + tbSolicitudServicio.getNumSolicitud());

    } catch (ExceptionAdministrarSolicitudes e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  private JsonConfig getJsonConfigSolicitudServicioReclamo() {
    JsonConfig jsonConfig = new JsonConfig();
    jsonConfig.setRootClass(DatosSolicitudReclamo.class);
    Map<String, Class> classMap = new HashMap<String, Class>();
    classMap.put("listaDocumentosAdjuntos", DatosDocumentosAdjuntos.class);
    jsonConfig.setClassMap(classMap);
    return jsonConfig;
  }

  public DatosSolicitudRecepcion generarDatosRecepcionSolicitudReclamo(TbSuministro tbSuministro,
      String idTipoSolicitanteReclamoT, Date fechaAhora,
      DatosComplementarios datosComplementariosSolicitanteRepresentante,
      DatosSolicitudReclamo datosSolicitudReclamo) throws Exception {

    DatosSolicitudRecepcion datosSolicitudRecepcion = new DatosSolicitudRecepcion();
    String tipologia = datosSolicitudReclamo.getIdCorrTipoReclamoProblema() == null ? "NO INDICADA"
        : datosSolicitudReclamo.getIdCorrTipoReclamoProblema().toString() + " "
            + datosSolicitudReclamo.getDesTipoReclamoProblema();
    String observacionSolicitudReclamo = "SE SOLICITA RECLAMO PARA EL SUMINISTRO "
        + tbSuministro.getNumInscripcion() + " CON TIPOLOGIA " + tipologia + " POR "
        + datosSolicitudReclamo.getListaRecibos().size() + " RECIBO(S): "
        + datosSolicitudReclamo.getPeriodos() + ". FUNDAMENTO: "
        + datosSolicitudReclamo.getFundamentoReclamo();
    String observacionAdicional = Constantes.OBSERVACION_SOLICITUD_RECLAMO;
    String observacion = observacionSolicitudReclamo + ". " + observacionAdicional;
    // DATOS PARA LLENAR TbSolicitudServicio
    datosSolicitudRecepcion.setIdProvincia(tbSuministro.getIdProvincia());
    datosSolicitudRecepcion.setIdDistrito(tbSuministro.getIdDistrito());
    datosSolicitudRecepcion
        .setIdTipoSolicitanteT(Parametro.IdTipoSolicitanteReclamo_REPRESENTANTE_LEGAL.getVal()
            .equals(idTipoSolicitanteReclamoT) ? Parametro.IdTipoSolicitanteT_REPRESENTANTE.getVal()
                : Parametro.IdTipoSolicitanteT_TITULAR.getVal());
    datosSolicitudRecepcion.setNumInscripcion(tbSuministro.getNumInscripcion());
    datosSolicitudRecepcion.setFechaRecepcion(fechaAhora);
    datosSolicitudRecepcion.setIdMedidor(null);
    datosSolicitudRecepcion
        .setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_NO_CONFIRMADO.getVal());
    datosSolicitudRecepcion.setIdCategoria(datosSolicitudReclamo.getIdCorrCategoria());
    datosSolicitudRecepcion.setIdCoaguaDiametroT(null);
    datosSolicitudRecepcion.setIdCodesaDiametroT(null);
    datosSolicitudRecepcion.setAreaDerivar(Parametro.IdArea_COMERCIALIZACION.getVal());
    datosSolicitudRecepcion.setDocumentosCompletos(true);
    datosSolicitudRecepcion.setObservacion(observacion);
    datosSolicitudRecepcion.setNumPredio(null);
    datosSolicitudRecepcion.setIdTipoServicioT(tbSuministro.getIdTipoServicioT());
    datosSolicitudRecepcion
        .setIdUsuarioRecepcion(servicioUsuario.getIdUsuarioLogueadoTipoPlataforma());
    datosSolicitudRecepcion.setFechaVencimiento(fechaAhora); // PAra setear directo
                                                             // ObjetoRegistrarSolicitudServicio

    // DATOS COMPLEMENTARIOS
    TbPredio tbPredio = tbSuministro.getTbPredio();
    TbPredioDireccion tbPredioDireccion = tbPredio.getTbPredioDireccion();

    datosComplementariosSolicitanteRepresentante.setDir(tbSuministro.getDireccionPredio());
    datosComplementariosSolicitanteRepresentante.setEstablecimiento("");
    datosComplementariosSolicitanteRepresentante.setDist(tbSuministro.getIdDistrito());
    datosComplementariosSolicitanteRepresentante.setProv(tbSuministro.getIdProvincia());
    datosComplementariosSolicitanteRepresentante
        .setTipoComp(Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal());
    datosComplementariosSolicitanteRepresentante.setLote(tbPredioDireccion.getLote());
    datosComplementariosSolicitanteRepresentante.setMzn(tbPredioDireccion.getManzana());
    datosComplementariosSolicitanteRepresentante.setNumMun(tbPredioDireccion.getNumero());
    datosComplementariosSolicitanteRepresentante
        .setNumVia(tbPredioDireccion.getTbVia().getNumVia());
    datosComplementariosSolicitanteRepresentante
        .setNumZona(tbPredioDireccion.getTbZona().getNumZona());
    datosComplementariosSolicitanteRepresentante.setRef(tbPredioDireccion.getReferencia());

    DatosComplementarios datosComplementariosSolicitante = new DatosComplementarios();
    DatosComplementarios datosComplementariosRepresentante = new DatosComplementarios();
    if (Parametro.IdTipoSolicitanteReclamo_REPRESENTANTE_LEGAL.getVal()
        .equals(idTipoSolicitanteReclamoT)) {

      List<TbSuministroTitular> listaTitular =
          new ArrayList<TbSuministroTitular>(tbSuministro.getTbSuministroTitularCollection());
      TbSuministroTitular tbSuministroTitular = null;
      for (TbSuministroTitular tbSuministroTitularAux : listaTitular) {
        if (Boolean.TRUE.equals(tbSuministroTitularAux.getHabilitado()) && tbSuministroTitularAux
            .getIdTipoResponsableT().equals(Parametro.IdTipoResponsableT_PROPIETARIO.getVal())) {
          tbSuministroTitular = tbSuministroTitularAux;
        }
      }
      TbCliente tbCliente = tbSuministroTitular.getTbCliente();
      datosComplementariosSolicitante.setTipoDoc(tbCliente.getTbClientePK().getIdTipoDocumentoT());
      datosComplementariosSolicitante.setCodigo(tbCliente.getTbClientePK().getIdCliente());
      datosComplementariosSolicitante.setNombre(tbCliente.getNombreCliente());
      datosComplementariosSolicitante.setApePat(tbCliente.getApellidoPaterno() == null ? ""
          : tbCliente.getApellidoPaterno().trim().toUpperCase());
      datosComplementariosSolicitante.setApeMat(tbCliente.getApellidoMaterno() == null ? ""
          : tbCliente.getApellidoMaterno().trim().toUpperCase());
      // datosComplementariosSolicitante.setEmail(tbCliente.getEmailCliente() == null ?
      // datosComplementariosSolicitanteRepresentante.getEmail() :
      // tbCliente.getEmailCliente().trim());
      datosComplementariosSolicitante.setEmail(tbCliente.getEmailCliente() == null ? ""
          : datosComplementariosSolicitanteRepresentante.getEmail().trim());
      datosComplementariosSolicitante.setTelcel(
          tbCliente.getCelularCliente() == null ? "" : tbCliente.getCelularCliente().trim());
      datosComplementariosSolicitante.setTelfijo(
          tbCliente.getTelefonoCliente() == null ? "" : tbCliente.getTelefonoCliente().trim());

      datosComplementariosSolicitante.setDir(tbSuministro.getDireccionPredio());
      datosComplementariosSolicitante.setEstablecimiento("");
      datosComplementariosSolicitante.setDist(tbSuministro.getIdDistrito());
      datosComplementariosSolicitante.setProv(tbSuministro.getIdProvincia());
      datosComplementariosSolicitante
          .setTipoComp(Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal());
      datosComplementariosSolicitante.setLote(tbPredioDireccion.getLote());
      datosComplementariosSolicitante.setMzn(tbPredioDireccion.getManzana());
      datosComplementariosSolicitante.setNumMun(tbPredioDireccion.getNumero());
      datosComplementariosSolicitante.setNumVia(tbPredioDireccion.getTbVia().getNumVia());
      datosComplementariosSolicitante.setNumZona(tbPredioDireccion.getTbZona().getNumZona());
      datosComplementariosSolicitante.setRef(tbPredioDireccion.getReferencia());

      datosComplementariosRepresentante = datosComplementariosSolicitanteRepresentante;
      datosComplementariosRepresentante
          .setTipoComp(Parametro.IdTipoComplementoSolicitudT_REPRESENTANTE.getVal());
      datosSolicitudRecepcion.setDatosComplementariosSolicitante(datosComplementariosSolicitante);
      datosSolicitudRecepcion
          .setDatosComplementariosRepresentante(datosComplementariosRepresentante);
    } else {
      datosComplementariosSolicitante = datosComplementariosSolicitanteRepresentante;
      datosComplementariosRepresentante = null;
      datosSolicitudRecepcion
          .setDatosComplementariosSolicitante(datosComplementariosSolicitanteRepresentante);
      datosSolicitudRecepcion
          .setDatosComplementariosRepresentante(datosComplementariosRepresentante);
    }

    DatosComplementarios datosComplementariosPredio = new DatosComplementarios();
    datosComplementariosPredio.setNombre("");
    datosComplementariosPredio.setApePat("");
    datosComplementariosPredio.setApeMat("");
    datosComplementariosPredio.setEstablecimiento("");
    datosComplementariosPredio.setCodigo(datosComplementariosSolicitante.getCodigo());
    datosComplementariosPredio.setDir(tbSuministro.getDireccionPredio());
    datosComplementariosPredio.setDist(tbSuministro.getIdDistrito());
    datosComplementariosPredio.setProv(tbSuministro.getIdProvincia());
    datosComplementariosPredio.setTipoComp(Parametro.IdTipoComplementoSolicitudT_PREDIO.getVal());
    datosComplementariosPredio.setTipoDoc(datosComplementariosSolicitante.getTipoDoc());
    datosComplementariosPredio.setLote(tbPredioDireccion.getLote());
    datosComplementariosPredio.setMzn(tbPredioDireccion.getManzana());
    datosComplementariosPredio.setNumMun(tbPredioDireccion.getNumero());
    datosComplementariosPredio.setNumVia(tbPredioDireccion.getTbVia().getNumVia());
    datosComplementariosPredio.setNumZona(tbPredioDireccion.getTbZona().getNumZona());
    datosComplementariosPredio.setTelcel(datosComplementariosSolicitante.getTelcel());
    datosComplementariosPredio.setTelfijo(datosComplementariosSolicitante.getTelfijo());
    datosComplementariosPredio.setEmail(datosComplementariosSolicitante.getEmail());
    datosComplementariosPredio.setRef(datosComplementariosSolicitante.getRef());
    datosSolicitudRecepcion.setDatosComplementariosPredio(datosComplementariosPredio);

    // SERVICIOS
    ArrayList<ServicioSolicitado> listaServicios = new ArrayList<ServicioSolicitado>();
    ServicioSolicitado servicioSolicitado = new ServicioSolicitado();
    servicioSolicitado.setNumServicio(Parametro.SERVICIO_SolicitudReclamo.getInt());
    servicioSolicitado.setCantidad(1);
    servicioSolicitado.setCosto(BigDecimal.ZERO);
    listaServicios.add(servicioSolicitado);
    datosSolicitudRecepcion.setListaServicios(listaServicios);

    // SERVICIO RECLAMO (SE GUARADARA -> TABLA)
    TbSolicitudServicioReclamo tbSolicitudServicioReclamo = new TbSolicitudServicioReclamo();
    tbSolicitudServicioReclamo.setTbSuministro(tbSuministro);
    // CAMPOS PARA EL TITULAR
    tbSolicitudServicioReclamo
        .setIdTipoDocumentoTitularT(datosSolicitudReclamo.getIdTipoDocumentoTitularT());
    tbSolicitudServicioReclamo.setIdTitular(datosSolicitudReclamo.getIdTitular());
    tbSolicitudServicioReclamo.setNombreTitular(datosSolicitudReclamo.getNombreTitular());
    tbSolicitudServicioReclamo
        .setApellidoPaternoTitular(datosSolicitudReclamo.getApellidoPaternoTitular());
    tbSolicitudServicioReclamo
        .setApellidoMaternoTitular(datosSolicitudReclamo.getApellidoMaternoTitular());

    tbSolicitudServicioReclamo
        .setNombreCompletoTitular(datosSolicitudReclamo.getNombreCompletoTitular());
    tbSolicitudServicioReclamo.setIdProvincia(tbSuministro.getIdProvincia());
    tbSolicitudServicioReclamo.setIdDistrito(tbSuministro.getIdDistrito());
    tbSolicitudServicioReclamo.setDireccionPredio(tbSuministro.getDireccionPredio());
    tbSolicitudServicioReclamo.setFechaRegistro(fechaAhora);
    tbSolicitudServicioReclamo
        .setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_NO_CONFIRMADO.getVal());
    tbSolicitudServicioReclamo
        .setIdUsuarioRegistro(servicioUsuario.getIdUsuarioLogueadoTipoPlataforma());
    tbSolicitudServicioReclamo.setIdTipoSolicitanteReclamoT(idTipoSolicitanteReclamoT);
    tbSolicitudServicioReclamo
        .setIdTipoDocumentoSolicitanteT(datosComplementariosSolicitante.getTipoDoc());
    tbSolicitudServicioReclamo.setIdSolicitante(datosComplementariosSolicitante.getCodigo());
    tbSolicitudServicioReclamo
        .setDigitoVerificadorSolicitante(datosSolicitudReclamo.getDigitoVerificador());
    tbSolicitudServicioReclamo.setNombreSolicitante(datosComplementariosSolicitante.getNombre());
    tbSolicitudServicioReclamo
        .setApellidoPaternoSolicitante(datosComplementariosSolicitante.getApePat());
    tbSolicitudServicioReclamo
        .setApellidoMaternoSolicitante(datosComplementariosSolicitante.getApeMat());
    tbSolicitudServicioReclamo.setNombreCompletoSolicitante(
        Funciones.getNombreCompletoApellidosNombre(datosComplementariosSolicitante.getNombre(),
            datosComplementariosSolicitante.getApePat(),
            datosComplementariosSolicitante.getApeMat()));
    tbSolicitudServicioReclamo.setDireccionSolicitante(datosComplementariosSolicitante.getDir());
    tbSolicitudServicioReclamo
        .setTelefonoCelularSolicitante(datosComplementariosSolicitante.getTelcel());
    tbSolicitudServicioReclamo.setEmailSolicitante(datosComplementariosSolicitante.getEmail());

    if (datosComplementariosRepresentante != null) {
      tbSolicitudServicioReclamo
          .setIdTipoDocumentoRepresentanteT(datosComplementariosRepresentante.getTipoDoc());
      tbSolicitudServicioReclamo.setIdRepresentante(datosComplementariosRepresentante.getCodigo());
      tbSolicitudServicioReclamo.setDigitoVerificadorSolicitante(null);
      tbSolicitudServicioReclamo
          .setDigitoVerificadorRepresentante(datosSolicitudReclamo.getDigitoVerificador());
      tbSolicitudServicioReclamo
          .setNombreRepresentante(datosComplementariosRepresentante.getNombre());
      tbSolicitudServicioReclamo
          .setApellidoPaternoRepresentante(datosComplementariosRepresentante.getApePat());
      tbSolicitudServicioReclamo
          .setApellidoMaternoRepresentante(datosComplementariosRepresentante.getApeMat());
      tbSolicitudServicioReclamo.setNombreCompletoRepresentante(
          Funciones.getNombreCompleto(datosComplementariosRepresentante.getNombre(),
              datosComplementariosRepresentante.getApePat(),
              datosComplementariosRepresentante.getApeMat()));
      tbSolicitudServicioReclamo
          .setDireccionRepresentante(datosComplementariosRepresentante.getDir());
      tbSolicitudServicioReclamo
          .setTelefonoCelularRepresentante(datosComplementariosRepresentante.getTelcel());
      tbSolicitudServicioReclamo
          .setEmailRepresentante(datosComplementariosRepresentante.getEmail());
    }

    tbSolicitudServicioReclamo.setIdTipoFiliacionT(datosSolicitudReclamo.getIdTipoFiliacionT());
    tbSolicitudServicioReclamo.setFiliacionOtro(datosSolicitudReclamo.getFiliciacionOtro());
    tbSolicitudServicioReclamo.setIdCorrCategoria(datosSolicitudReclamo.getIdCorrCategoria());
    /* DATOS DEL RECLAMO */
    // tb_reclamo
    tbSolicitudServicioReclamo
        .setIdCorrTipoReclamoProblema(datosSolicitudReclamo.getIdCorrTipoReclamoProblema());
    tbSolicitudServicioReclamo.setFundamentoReclamo(datosSolicitudReclamo.getFundamentoReclamo());
    tbSolicitudServicioReclamo
        .setFlagSolicitaInspeccion(datosSolicitudReclamo.getFlagSolicitaInspeccion());
    tbSolicitudServicioReclamo.setFlagUsuarioSolicitaContrastacion(Boolean.FALSE);
    tbSolicitudServicioReclamo.setFlagEpsEntregaCartilla(Boolean.FALSE);
    tbSolicitudServicioReclamo.setFlagPredioFactibleDeuda(null);
    tbSolicitudServicioReclamo.setIdTipoFrecuenciaServicioT(null);
    tbSolicitudServicioReclamo.setIdTipoContinuidadServicioT(null);
    // tb_reclamo_solicitante
    tbSolicitudServicioReclamo.setProvincia(tbPredioDireccion.getIdProvincia());
    tbSolicitudServicioReclamo.setDistrito(tbPredioDireccion.getIdDistrito());
    tbSolicitudServicioReclamo.setNumZona(tbPredioDireccion.getTbZona().getNumZona());
    tbSolicitudServicioReclamo.setZona(ServicioListas
        .obtenerTbObjetoTipo(servicioListas.getListaTipoZonas(),
            tbPredioDireccion.getTbZona().getIdTipoZonaT())
        .getAbreviatura() + " " + tbPredioDireccion.getTbZona().getDescripcionZona());
    tbSolicitudServicioReclamo.setNumVia(tbPredioDireccion.getTbVia().getNumVia());
    tbSolicitudServicioReclamo.setVia(ServicioListas
        .obtenerTbObjetoTipo(servicioListas.getListaTipoVia(),
            tbPredioDireccion.getTbVia().getIdTipoViaT())
        .getAbreviatura() + " " + tbPredioDireccion.getTbVia().getDescripcionVia());
    tbSolicitudServicioReclamo.setManzana(tbPredioDireccion.getManzana());
    tbSolicitudServicioReclamo.setLote(tbPredioDireccion.getLote());
    tbSolicitudServicioReclamo.setNumero(tbPredioDireccion.getNumero());
    tbSolicitudServicioReclamo.setTitularSuministro(
        Parametro.getTipoDocumento(datosSolicitudReclamo.getIdTipoDocumentoTitularT())
            .getDescripcion() + " " + datosSolicitudReclamo.getIdTitular() + " "
            + datosSolicitudReclamo.getNombreCompletoTitular());
    // tb_reclamo_medidor_pc
    tbSolicitudServicioReclamo.setIdMedidor(null); // datosSolicitudReclamo.getIdMedidor()
    // ==================
    tbSolicitudServicioReclamo.setNumRecibos(datosSolicitudReclamo.getNumRecibos());
    tbSolicitudServicioReclamo.setMontoTotalRecibos(datosSolicitudReclamo.getMontoTotalRecibos());
    tbSolicitudServicioReclamo
        .setNumDocumentosAdjuntos(datosSolicitudReclamo.getNumDocumentosAdjuntos());
    tbSolicitudServicioReclamo.setObservacion(observacion);
    tbSolicitudServicioReclamo
        .setFlagAceptaNotificadoEmail(datosSolicitudReclamo.getFlagAceptaNotificadoEmail());
    tbSolicitudServicioReclamo
        .setTokenConfirmacion(sisgeco.seguridad.helper.Funciones.generaTokenAleatorio());
    tbSolicitudServicioReclamo.setFlagConfirmado(Boolean.FALSE);

    Collection<TbSolicitudServicioReclamoDocumentosAdjuntos> tbSolicitudServicioReclamoDocumentosAdjuntosCollection;
    List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos =
        datosSolicitudReclamo.getListaDocumentosAdjuntos();
    if (!listaDocumentosAdjuntos.isEmpty()) {
      tbSolicitudServicioReclamoDocumentosAdjuntosCollection =
          new ArrayList<TbSolicitudServicioReclamoDocumentosAdjuntos>();
      for (DatosDocumentosAdjuntos datosDocumentosAdjuntos : listaDocumentosAdjuntos) {
        TbSolicitudServicioReclamoDocumentosAdjuntos tbSolicitudServicioReclamoDocumentosAdjuntos =
            new TbSolicitudServicioReclamoDocumentosAdjuntos();
        tbSolicitudServicioReclamoDocumentosAdjuntos
            .setTbSolicitudServicioReclamo(tbSolicitudServicioReclamo);
        tbSolicitudServicioReclamoDocumentosAdjuntos.setTbSuministro(tbSuministro);
        tbSolicitudServicioReclamoDocumentosAdjuntos
            .setIdTipoDocumentoAdjuntoT(datosDocumentosAdjuntos.getIdTipoDocumentoAdjuntoT());
        tbSolicitudServicioReclamoDocumentosAdjuntos.setDesTipoDocumentoAdjuntoT(
            ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaTipoDocumentosAdjuntos(),
                datosDocumentosAdjuntos.getIdTipoDocumentoAdjuntoT()));
        tbSolicitudServicioReclamoDocumentosAdjuntos.setUrl(datosDocumentosAdjuntos.getUrl());
        tbSolicitudServicioReclamoDocumentosAdjuntos
            .setNombreArchivo(datosDocumentosAdjuntos.getNombreArchivo());
        tbSolicitudServicioReclamoDocumentosAdjuntos
            .setContentType(datosDocumentosAdjuntos.getContentType());
        tbSolicitudServicioReclamoDocumentosAdjuntos
            .setExtension(datosDocumentosAdjuntos.getExtension());
        tbSolicitudServicioReclamoDocumentosAdjuntos
            .setTbSolicitudServicioReclamo(tbSolicitudServicioReclamo);
        tbSolicitudServicioReclamoDocumentosAdjuntosCollection
            .add(tbSolicitudServicioReclamoDocumentosAdjuntos);
      }
      datosSolicitudRecepcion.setTbSolicitudServicioReclamoDocumentosAdjuntosCollection(
          (ArrayList<TbSolicitudServicioReclamoDocumentosAdjuntos>) tbSolicitudServicioReclamoDocumentosAdjuntosCollection);
    }
    String breveDescripcionReclamo = "";
    Collection<TbSolicitudServicioReclamoRecibos> tbSolicitudServicioReclamoRecibosCollection;
    List<Long> listaRecibos = datosSolicitudReclamo.getListaRecibos();
    if (!listaRecibos.isEmpty()) {
      tbSolicitudServicioReclamoRecibosCollection =
          new ArrayList<TbSolicitudServicioReclamoRecibos>();
      for (Long idRecibo : listaRecibos) {
        TbSolicitudServicioReclamoRecibos tbSolicitudServicioReclamoRecibos =
            new TbSolicitudServicioReclamoRecibos();
        tbSolicitudServicioReclamoRecibos.setTbSolicitudServicioReclamo(tbSolicitudServicioReclamo);
        // tbSolicitudServicioReclamoRecibos.setTbSolicitudServicio(tbSolicitudServicio);
        tbSolicitudServicioReclamoRecibos.setTbSuministro(tbSuministro);
        TbReciboFacturacion tbReciboFacturacion = delegateMAC.buscarReciboFacturacion(idRecibo);
        tbSolicitudServicioReclamoRecibos
            .setIdTipoReciboT(Parametro.idTipoReciboSolicitudConvenioT_RECIBO_FACTURACION.getVal()); // =
                                                                                                     // que
                                                                                                     // solicitud
                                                                                                     // de
                                                                                                     // convenio
        tbSolicitudServicioReclamoRecibos.setDesTipoReciboT("RECIBO FACTURACION");
        tbSolicitudServicioReclamoRecibos.setIdCorrRecibo(idRecibo);
        String codigoRecibo =
            (tbReciboFacturacion.getReccolSerie() + "-" + tbReciboFacturacion.getReccolCodigo()
                + "-" + tbReciboFacturacion.getReccolVerificacion());
        tbSolicitudServicioReclamoRecibos.setCodigoRecibo(codigoRecibo);
        tbSolicitudServicioReclamoRecibos
            .setIdEstadoReciboT(String.valueOf(tbReciboFacturacion.getIdEstadoReciboT()));
        tbSolicitudServicioReclamoRecibos.setDesEstadoReciboT(
            Parametro.getEstadoPagoRF(tbReciboFacturacion.getIdEstadoReciboT()).getDescripcion());
        tbSolicitudServicioReclamoRecibos.setFechaEmision(tbReciboFacturacion.getFechaEmision());
        tbSolicitudServicioReclamoRecibos
            .setAnioFacturacion(tbReciboFacturacion.getAnioFacturacion());
        tbSolicitudServicioReclamoRecibos
            .setMesFacturacion(tbReciboFacturacion.getMesFacturacion());
        tbSolicitudServicioReclamoRecibos.setMonto(tbReciboFacturacion.getTotalPendiente());
        tbSolicitudServicioReclamoRecibos.setVolumen(tbReciboFacturacion.getVolumenAgua());
        tbSolicitudServicioReclamoRecibos.setTbSolicitudServicioReclamo(tbSolicitudServicioReclamo);
        tbSolicitudServicioReclamoRecibosCollection.add(tbSolicitudServicioReclamoRecibos);
        breveDescripcionReclamo += "Recibo: " + codigoRecibo + " del Periodo "
            + (tbReciboFacturacion.getAnioFacturacion() + "/"
                + String.format("%02d", tbReciboFacturacion.getMesFacturacion()))
            + " con Monto: " + tbReciboFacturacion.getTotalPendiente() + " y Volumen Facturado: "
            + tbReciboFacturacion.getVolumenAgua() + " m3; ";
      }
      datosSolicitudRecepcion.setTbSolicitudServicioReclamoRecibosCollection(
          (ArrayList<TbSolicitudServicioReclamoRecibos>) tbSolicitudServicioReclamoRecibosCollection);
      tbSolicitudServicioReclamo.setBreveDescripcionReclamo(
          breveDescripcionReclamo.substring(0, breveDescripcionReclamo.length() - 2));
    }
    datosSolicitudRecepcion.setTbSolicitudServicioReclamo(tbSolicitudServicioReclamo);

    return datosSolicitudRecepcion;
  }

  // remoto SOLICITUD DE RECLAMO
  public String confirmarSolicitudReclamo(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String tokenConfirmacion = Util_Request.getString(request, "tokenConfirmacion");
      DataSuministroReclamo respuestaDataSisgeco =
          delegateMAC.confirmarSolicitudReclamo(tokenConfirmacion);
      respuesta.setData(JSONSerializer.toJSON(respuestaDataSisgeco).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("CONFIRMACIÓN SATISFACTORIA");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("confirmarSolicitudReclamo.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  // =======HERRAMIENTA SOLICITUD DE RECLAMO
  @RequestMapping(value = "buscarSolicitudesReclamos.htm")
  public @ResponseBody String buscarSolicitudReclamo(ModelMap modelo, HttpServletRequest request)
      throws Exception {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Integer idProvincia = Util_Request.getInt(request, "idProvincia");
      Integer idDistrito = Util_Request.getInt(request, "idDistrito");
      String idEstadoAtencion = Util_Request.getString(request, "idEstadoAtencion");

      List<mac_TableBeanBinding_Solicitudes_Reclamos> listaSolicitudReclamo;
      listaSolicitudReclamo =
          delegateMAC.buscarSolicitudesReclamos(idProvincia, idDistrito, idEstadoAtencion);
      if (listaSolicitudReclamo != null && !listaSolicitudReclamo.isEmpty()) {
        JsonConfig x = new JsonConfig();
        JSON_Util.registrarValorPorDefecto(x, Long.class, "");
        respuesta.setMensaje(
            listaSolicitudReclamo.size() + " SOLICITUD(ES) DE RECLAMO(S) ENCONTRADA(S)");
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setData(JSONSerializer.toJSON(listaSolicitudReclamo, x).toString());
      } else {
        respuesta.setMensaje("PROVINCIA Y DISTRITO NO TIENE SOLICITUDES DE RECLAMO");
        respuesta.setId(TO_Respuesta.FRACASO);
      }
    } catch (Exception ex) {
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn("buscarSolicitudReclamo.htm --------", ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  // remoto SOLICITUD DE RECLAMO
  public String confirmarEmailReclamo(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String tokenConfirmacion = Util_Request.getString(request, "tokenConfirmacion");
      DataReclamoEmailConfirmacion respuestaDataSisgeco =
          delegateMAC.confirmarEmailReclamo(tokenConfirmacion);
      respuesta.setData(JSONSerializer.toJSON(respuestaDataSisgeco).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("CONFIRMACIÓN SATISFACTORIA");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("confirmarSolicitudReclamo.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarDetalleSolicitudReclamo.htm")
  public @ResponseBody String buscarDetalleSolicitudReclamo(ModelMap modelo,
      HttpServletRequest request) throws Exception {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
      // Date hora1 = Calendar.getInstance().getTime(); System.out.println("TIEMPO_1: " + hora1);
      TbSolicitudServicioReclamo tbSolicitudServicioReclamo =
          delegateMAC.buscarSolicitudServicioReclamo(numSolicitud);
      // Date hora2 = Calendar.getInstance().getTime(); System.out.println("TIEMPO_2: " + hora2);
      // long diferencia1 = Fecha.getDiff(hora2, hora1, Fecha.CHAR_SECOND);
      // System.out.println("DIFERECIA_1=====> " + diferencia1);
      TbTipoReclamoProblema tbTipoReclamoProblema =
          tbSolicitudServicioReclamo.getIdCorrTipoReclamoProblema() == null ? null
              : delegateReclamos.buscarTipoReclamoProblema(
                  tbSolicitudServicioReclamo.getIdCorrTipoReclamoProblema());
      SolicitudServicio solicitudServicioReclamo = new SolicitudServicio();
      solicitudServicioReclamo.setNumSolicitud(numSolicitud);
      solicitudServicioReclamo.setFecha(Fecha.cambiarFormatoInmediato(
          tbSolicitudServicioReclamo.getFechaRegistro(), Fecha.DATE_FORMAT_NOW_2));
      solicitudServicioReclamo.setNombreCompletoTitular(
          Parametro.getTipoDocumento(tbSolicitudServicioReclamo.getIdTipoDocumentoTitularT())
              .getDescripcion() + " - " + tbSolicitudServicioReclamo.getIdTitular() + " - "
              + tbSolicitudServicioReclamo.getNombreCompletoTitular());
      solicitudServicioReclamo.setDesTipoSolicitanteReclamo(Parametro
          .getTipoSolicitanteReclamo(tbSolicitudServicioReclamo.getIdTipoSolicitanteReclamoT())
          .getDescripcion());
      solicitudServicioReclamo
          .setNumInscripcion(tbSolicitudServicioReclamo.getTbSuministro().getNumInscripcion());
      solicitudServicioReclamo.setDireccionPredio(tbSolicitudServicioReclamo.getDireccionPredio());
      solicitudServicioReclamo.setTipoReclamoProblema(tbTipoReclamoProblema == null ? ""
          : tbTipoReclamoProblema.getIdCorrTipoReclamoProblema() + " - "
              + tbTipoReclamoProblema.getDescripcion());
      solicitudServicioReclamo
          .setFundamentoReclamo(tbSolicitudServicioReclamo.getFundamentoReclamo());
      solicitudServicioReclamo.setIdCorrReclamoGenerado(
          tbSolicitudServicioReclamo.getIdCorrReclamoGenerado() == null ? ""
              : tbSolicitudServicioReclamo.getIdCorrReclamoGenerado().toString());
      solicitudServicioReclamo.setFechaReclamoGenerado(
          tbSolicitudServicioReclamo.getIdCorrReclamoGenerado() == null ? ""
              : Fecha.cambiarFormatoInmediato(tbSolicitudServicioReclamo.getFechaReclamoGenerado(),
                  Fecha.DATE_FORMAT_NOW_2));
      solicitudServicioReclamo.setIdCorrTipoReclamoProblemaFinal(
          tbSolicitudServicioReclamo.getIdCorrReclamoGenerado() == null ? ""
              : String.valueOf(tbSolicitudServicioReclamo.getIdCorrTipoReclamoProblemaFinal()));
      solicitudServicioReclamo.setRequiereInspeccionFinal(
          tbSolicitudServicioReclamo.getIdCorrReclamoGenerado() == null ? ""
              : (tbSolicitudServicioReclamo.getFlagSolicitaInspeccionFinal() ? "SI" : "NO"));
      // Date hora4 = Calendar.getInstance().getTime(); System.out.println("TIEMPO_4: " + hora4);
      List<SolicitudServicioRecibos> listaRecibos = new ArrayList<SolicitudServicioRecibos>();
      List<TbSolicitudServicioReclamoRecibos> listaTbSolicitudServicioReclamoRecibos =
          delegateMAC.buscarSolicitudServicioReclamoRecibos(
              tbSolicitudServicioReclamo.getNumSolicitudServicioReclamo());
      if (listaTbSolicitudServicioReclamoRecibos != null
          && !listaTbSolicitudServicioReclamoRecibos.isEmpty()) {
        for (TbSolicitudServicioReclamoRecibos tbSolicitudServicioReclamoRecibos : listaTbSolicitudServicioReclamoRecibos) {
          TbReciboFacturacion reciboFacturacion = delegateMAC
              .buscarReciboFacturacion(tbSolicitudServicioReclamoRecibos.getIdCorrRecibo());
          SolicitudServicioRecibos solicitudServicioRecibos = new SolicitudServicioRecibos();
          solicitudServicioRecibos
              .setCodigoRecibo(tbSolicitudServicioReclamoRecibos.getCodigoRecibo());
          solicitudServicioRecibos
              .setEstadoReciboRegistro(tbSolicitudServicioReclamoRecibos.getDesEstadoReciboT());
          solicitudServicioRecibos.setEstadoReciboActual(
              Parametro.getEstadoPagoRF(reciboFacturacion.getIdEstadoReciboT()).getDescripcion());
          solicitudServicioRecibos.setPeriodo(
              String.format("%02d", tbSolicitudServicioReclamoRecibos.getMesFacturacion()) + "/"
                  + tbSolicitudServicioReclamoRecibos.getAnioFacturacion());
          solicitudServicioRecibos
              .setMonto(tbSolicitudServicioReclamoRecibos.getMonto().toString());
          listaRecibos.add(solicitudServicioRecibos);
        }
      }
      // Date hora5 = Calendar.getInstance().getTime(); System.out.println("TIEMPO_5: " + hora5);
      // long diferencia2 = Fecha.getDiff(hora5, hora4, Fecha.CHAR_SECOND);
      // System.out.println("DIFERECIA_2=====> " + diferencia2);
      List<SolicitudServicioDocumentosAdjuntos> listaDocumentosAdjuntos =
          new ArrayList<SolicitudServicioDocumentosAdjuntos>();
      List<TbSolicitudServicioReclamoDocumentosAdjuntos> listaTbSolicitudServicioReclamoDocumentosAdjuntos =
          delegateMAC.buscarSolicitudServicioReclamoDocumentosAdjuntos(
              tbSolicitudServicioReclamo.getNumSolicitudServicioReclamo());
      if (listaTbSolicitudServicioReclamoRecibos != null
          && !listaTbSolicitudServicioReclamoRecibos.isEmpty()) {
        for (TbSolicitudServicioReclamoDocumentosAdjuntos tbSolicitudServicioReclamoDocumentosAdjuntos : listaTbSolicitudServicioReclamoDocumentosAdjuntos) {
          SolicitudServicioDocumentosAdjuntos solicitudServicioDocumentosAdjuntos =
              new SolicitudServicioDocumentosAdjuntos();
          solicitudServicioDocumentosAdjuntos.setDesTipoDocumentoAdjuntoT(
              tbSolicitudServicioReclamoDocumentosAdjuntos.getDesTipoDocumentoAdjuntoT());
          solicitudServicioDocumentosAdjuntos
              .setNombreArchivo(tbSolicitudServicioReclamoDocumentosAdjuntos.getNombreArchivo());
          solicitudServicioDocumentosAdjuntos
              .setUrl(tbSolicitudServicioReclamoDocumentosAdjuntos.getUrl());
          listaDocumentosAdjuntos.add(solicitudServicioDocumentosAdjuntos);
        }
      }
      // Date hora6 = Calendar.getInstance().getTime(); System.out.println("TIEMPO_6: " + hora6);
      // long diferencia3 = Fecha.getDiff(hora6, hora5, Fecha.CHAR_SECOND);
      // System.out.println("DIFERECIA_3=====> " + diferencia3);
      TO_RecorridoSolicitud recorridoSolicitud = delegateMAC.buscarRecorridoSolicitud(numSolicitud);
      // Date hora7 = Calendar.getInstance().getTime(); System.out.println("TIEMPO_7: " + hora7);
      // long diferencia4 = Fecha.getDiff(hora7, hora6, Fecha.CHAR_SECOND);
      // System.out.println("DIFERECIA_4=====> " + diferencia4);
      List<TO_TbSeguimientoSolicitud> listaSeguimientoSolicitud =
          recorridoSolicitud.getListSeguimientoSolicitud();

      JSONObject jsonObject = new JSONObject();
      jsonObject.put("solicitudServicioReclamo", solicitudServicioReclamo);
      jsonObject.put("listaRecibos", listaRecibos);
      jsonObject.put("listaDocumentosAdjuntos", listaDocumentosAdjuntos);
      jsonObject.put("listaSeguimientoSolicitud", listaSeguimientoSolicitud);
      // jsonObject.put("listaSeguimientoSolicitud", "");

      respuesta.setMensaje("SE ENCONTRO DETALLE DE LA SOLICITUD Nro " + numSolicitud);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setData(JSONSerializer.toJSON(jsonObject).toString());
    } catch (Exception ex) {
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn("buscarDetalleSolicitudReclamo.htm --------", ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "generarReclamoDesdeSolicitud.htm")
  public @ResponseBody String generarReclamoDesdeSolicitud(ModelMap modelo,
      HttpServletRequest request) throws Exception {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      int cont = 0;
      JSONArray jsonResultados = new JSONArray();
      JSONArray jsonaSolicitudes =
          JSONArray.fromObject(Util_Request.getString(request, "arraySolicitudes"));
      for (Object jsonaSolicitud : jsonaSolicitudes) {
        JSONObject jsonSolicitud = (JSONObject) jsonaSolicitud;
        TbSolicitudServicioReclamo tbSolicitudServicioReclamo =
            delegateMAC.buscarSolicitudServicioReclamo(jsonSolicitud.getLong("numSolicitud"));
        delegateMAC.solicitudHabilitadaParaConvertirseReclamo(
            tbSolicitudServicioReclamo.getNumSolicitudServicioReclamo(),
            tbSolicitudServicioReclamo.getIdEstadoAtencionT());
        List<TbSolicitudServicioReclamoRecibos> listaTbSolicitudServicioReclamoRecibos =
            delegateMAC.buscarSolicitudServicioReclamoRecibos(
                tbSolicitudServicioReclamo.getNumSolicitudServicioReclamo());
        List<TbSolicitudServicioReclamoDocumentosAdjuntos> listaTbSolicitudServicioReclamoDocumentosAdjuntos =
            delegateMAC.buscarSolicitudServicioReclamoDocumentosAdjuntos(
                tbSolicitudServicioReclamo.getNumSolicitudServicioReclamo());
        TbReclamo tbReclamo = tbSolicitudServicioReclamo.getIdCorrReclamoGenerado() == null
            ? registrarReclamoDesdeSolicitud(tbSolicitudServicioReclamo,
                listaTbSolicitudServicioReclamoRecibos,
                listaTbSolicitudServicioReclamoDocumentosAdjuntos,
                jsonSolicitud.getString("idCorrTipoReclamoProblema"),
                jsonSolicitud.getBoolean("flagRequiereInspeccion"),
                jsonSolicitud.getString("observacionAdicional"),
                jsonSolicitud.getBoolean("solicitaVerificacionPosterior"),
                jsonSolicitud.getString("idTipoReclamoT"))
            : null;
        JSONObject jsonResultado = new JSONObject();
        jsonResultado.put("numeroSolicitud",
            tbSolicitudServicioReclamo.getTbSolicitudServicio().getNumSolicitud());
        jsonResultado.put("numeroReclamo", tbReclamo == null ? null : tbReclamo.getIdCorrReclamo());
        jsonResultados.add(jsonResultado);
        cont++;
      }
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setData(jsonResultados.toString());
      respuesta.setMensaje(
          "SE GENERARON " + cont + " RECLAMOS A PARTIR DE LAS SOLICITUD(ES) DE RECLAMO(S)");

    } catch (ExceptionComercial ex) {
      respuesta.setMensaje(ex.toString());
      respuesta.setId(TO_Respuesta.FRACASO);
      verlog.warn("generarReclamoDesdeSolicitud.htm --------", ex);
    } catch (Exception ex) {
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn("generarReclamoDesdeSolicitud.htm --------", ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  // LUEGO SE DEBE USAR UN SOLO METODO PAR EL REGISTRO DE RECLAMOS registrarReclamo.htm
  public TbReclamo registrarReclamoDesdeSolicitud(
      TbSolicitudServicioReclamo tbSolicitudServicioReclamo,
      List<TbSolicitudServicioReclamoRecibos> listaTbSolicitudServicioReclamoRecibos,
      List<TbSolicitudServicioReclamoDocumentosAdjuntos> listaTbSolicitudServicioReclamoDocumentosAdjuntos,
      String idCorrTipoReclamoProblema, boolean flagRequiereInspeccion, String observacionAdicional,
      boolean solicitaVerificacionPosterior, String idTipoReclamoT) throws Exception {

    String cambioTipologia = !idCorrTipoReclamoProblema
        .equals(String.valueOf(tbSolicitudServicioReclamo.getIdCorrTipoReclamoProblema()))
        && tbSolicitudServicioReclamo.getIdCorrTipoReclamoProblema() != null
            ? ". OBSERVACIÓN: SE CAMBIO TIPOLOGÍA DE Nro "
                + tbSolicitudServicioReclamo.getIdCorrTipoReclamoProblema() + " A Nro "
                + idCorrTipoReclamoProblema + " POR SER LA TIPOLOGÍA MÁS ADECUADA. "
            : "";
    String observacionAdicionalAux = observacionAdicional.trim().length() > 0
        ? ". OBSERVACIÓN ADICIONAL: " + observacionAdicional + "."
        : observacionAdicional;
    // String idTipoReclamo =
    // idTipoReclamoProblema;//String.valueOf(tbSolicitudServicioReclamo.getIdCorrTipoReclamoProblema());
    // // idTipoReclamo ahora es idCorrTipoReclamoProblema
    Long numInscripcion = tbSolicitudServicioReclamo.getTbSuministro().getNumInscripcion();
    Boolean flagSolicitaContrastacion = solicitaVerificacionPosterior;// tbSolicitudServicioReclamo.getFlagUsuarioSolicitaContrastacion();
    Boolean flagEntregaCartilla = Boolean.TRUE;// tbSolicitudServicioReclamo.getFlagEpsEntregaCartilla();
    Boolean flagSolicitaInspeccion = flagRequiereInspeccion;// tbSolicitudServicioReclamo.getFlagSolicitaInspeccion();
    Boolean flagImprimirFormatosAdicionales = Boolean.FALSE;
    Boolean flagPredioFactibleDeuda = tbSolicitudServicioReclamo.getFlagPredioFactibleDeuda();
    String fundamentoReclamo = tbSolicitudServicioReclamo.getFundamentoReclamo();
    String idDocumentoIdentidadTitular = tbSolicitudServicioReclamo.getIdTitular();
    String idTipoSolicitanteReclamo = tbSolicitudServicioReclamo.getIdTipoSolicitanteReclamoT();
    String idTipoFrecuenciaServicio = tbSolicitudServicioReclamo.getIdTipoFrecuenciaServicioT();
    String idTipoContinuidadServicio = tbSolicitudServicioReclamo.getIdTipoContinuidadServicioT();
    Boolean flagAceptaNotificadoEmail = Boolean.TRUE;
    // SE MANDAN LISTAS POR PARAMETROS
    // JSONArray recibosSeleccionados =
    // JSONArray.fromObject(tbSolicitudServicioReclamo.getTbSolicitudServicioReclamoRecibosCollection());
    // JSONArray listaPruebas =
    // JSONArray.fromObject(tbSolicitudServicioReclamo.getTbSolicitudServicioReclamoDocumentosAdjuntosCollection());
    // jsonSolicitante ES UN JSON QUE RECIBE LOS DATOS DE LA LLAMADA AJAX DEL FRONT, DEBEMOS ARMARLO
    // JSONObject jsonSolicitante = JSONObject.fromObject(request.getParameter("objSolicitante"));
    DatoSolicitanteReclamo datoSolicitanteReclamo = new DatoSolicitanteReclamo();
    if (!Parametro.IdTipoSolicitanteReclamo_REPRESENTANTE_LEGAL.getVal()
        .equals(tbSolicitudServicioReclamo.getIdTipoSolicitanteReclamoT())) {
      datoSolicitanteReclamo.setIdTipoSolicitanteReclamoT(
          tbSolicitudServicioReclamo.getIdTipoDocumentoSolicitanteT());
      datoSolicitanteReclamo.setIdCliente(tbSolicitudServicioReclamo.getIdSolicitante());
      datoSolicitanteReclamo
          .setIdTipoDocumentoT(tbSolicitudServicioReclamo.getIdTipoDocumentoSolicitanteT());
      datoSolicitanteReclamo.setNombreCliente(tbSolicitudServicioReclamo.getNombreSolicitante());
      datoSolicitanteReclamo
          .setApellidoPaterno(tbSolicitudServicioReclamo.getApellidoPaternoSolicitante());
      datoSolicitanteReclamo
          .setApellidoMaterno(tbSolicitudServicioReclamo.getApellidoMaternoSolicitante());
      datoSolicitanteReclamo.setEmailCliente(tbSolicitudServicioReclamo.getEmailSolicitante());
      datoSolicitanteReclamo
          .setTelefonoCliente(tbSolicitudServicioReclamo.getTelefonoCelularSolicitante());
      datoSolicitanteReclamo.setEmail_procesal(tbSolicitudServicioReclamo.getEmailSolicitante());
      datoSolicitanteReclamo
          .setCelular_procesal(tbSolicitudServicioReclamo.getTelefonoCelularSolicitante());
    } else {
      datoSolicitanteReclamo.setIdTipoSolicitanteReclamoT(
          tbSolicitudServicioReclamo.getIdTipoDocumentoRepresentanteT());
      datoSolicitanteReclamo.setIdCliente(tbSolicitudServicioReclamo.getIdRepresentante());
      datoSolicitanteReclamo
          .setIdTipoDocumentoT(tbSolicitudServicioReclamo.getIdTipoDocumentoRepresentanteT());
      datoSolicitanteReclamo.setNombreCliente(tbSolicitudServicioReclamo.getNombreRepresentante());
      datoSolicitanteReclamo
          .setApellidoPaterno(tbSolicitudServicioReclamo.getApellidoPaternoRepresentante());
      datoSolicitanteReclamo
          .setApellidoMaterno(tbSolicitudServicioReclamo.getApellidoMaternoRepresentante());
      datoSolicitanteReclamo.setEmailCliente(tbSolicitudServicioReclamo.getEmailRepresentante());
      datoSolicitanteReclamo
          .setTelefonoCliente(tbSolicitudServicioReclamo.getTelefonoCelularRepresentante());
      datoSolicitanteReclamo.setEmail_procesal(tbSolicitudServicioReclamo.getEmailRepresentante());
      datoSolicitanteReclamo
          .setCelular_procesal(tbSolicitudServicioReclamo.getTelefonoCelularRepresentante());
    }

    datoSolicitanteReclamo.setId_provincia(tbSolicitudServicioReclamo.getIdProvincia());
    datoSolicitanteReclamo.setId_distrito(tbSolicitudServicioReclamo.getIdDistrito());
    datoSolicitanteReclamo.setZona(tbSolicitudServicioReclamo.getZona());
    datoSolicitanteReclamo.setVia(tbSolicitudServicioReclamo.getVia());
    datoSolicitanteReclamo.setManzana(tbSolicitudServicioReclamo.getManzana());
    datoSolicitanteReclamo.setLote(tbSolicitudServicioReclamo.getLote());
    datoSolicitanteReclamo.setNumero(tbSolicitudServicioReclamo.getNumero());
    datoSolicitanteReclamo.setDireccionPredio(tbSolicitudServicioReclamo.getDireccionPredio());

    datoSolicitanteReclamo.setId_provincia_procesal(tbSolicitudServicioReclamo.getIdProvincia());
    datoSolicitanteReclamo.setId_distrito_procesal(tbSolicitudServicioReclamo.getIdDistrito());
    datoSolicitanteReclamo.setZona_procesal(tbSolicitudServicioReclamo.getZona());
    datoSolicitanteReclamo.setVia_procesal(tbSolicitudServicioReclamo.getVia());
    datoSolicitanteReclamo.setManzana_procesal(tbSolicitudServicioReclamo.getManzana());
    datoSolicitanteReclamo.setLote_procesal(tbSolicitudServicioReclamo.getLote());
    datoSolicitanteReclamo.setNumero_procesal(tbSolicitudServicioReclamo.getNumero());
    datoSolicitanteReclamo.setDireccion_procesal(tbSolicitudServicioReclamo.getDireccionPredio());

    datoSolicitanteReclamo.setTitularSuministro(tbSolicitudServicioReclamo.getTitularSuministro());

    List<TO_ReciboFacturacion> listaRecibosFacturacionReclamo =
        new ArrayList<TO_ReciboFacturacion>(1);
    Date fecha = Calendar.getInstance().getTime();
    boolean permitirAnulados = true;
    PojoReclamo pojoReclamo = new PojoReclamo();
    pojoReclamo.setIdProvinciaReclamo(servicioUsuario.getIdProvinciaUsuario());
    pojoReclamo.setIdDistritoReclamo(servicioUsuario.getIdDistritoUsuario());
    pojoReclamo.setFechaReclamo(fecha);
    pojoReclamo.setIdCorrTipoReclamoProblema(idCorrTipoReclamoProblema);
    pojoReclamo.setNumInscripcion(numInscripcion);
    pojoReclamo.setFlagEntregaCartilla(flagEntregaCartilla);
    pojoReclamo.setFlagSolicitaContrastacion(flagSolicitaContrastacion);
    pojoReclamo.setFundamentoReclamo(fundamentoReclamo + cambioTipologia + observacionAdicionalAux);
    pojoReclamo.setIdTipoSolicitanteReclamo(idTipoSolicitanteReclamo);
    pojoReclamo.setIdDocumentoIdentidadTitular(idDocumentoIdentidadTitular);// Por data viene
                                                                            // id_tipo_documento_t =
                                                                            // 9, "CORRE.PRO-DIS" e
                                                                            // idCliente =
                                                                            // num_inscripcion
    pojoReclamo.setIdUsuarioRegistroReclamo(serviUsuario.getDniUsuario());
    pojoReclamo.setNombreUsuarioRegistroReclamo(serviUsuario.getUsuarioLogueado());
    pojoReclamo.setIdEstadoReclamoT(Parametro.IdEstadoReclamo_EN_ATENCION.getVal());// RECEPCIONADO
                                                                                    // SERÁ LUEGO
                                                                                    // DEFIIDO
    pojoReclamo.setFechaInspeccion(Calendar.getInstance().getTime());
    pojoReclamo.setFechaNegociacion(Calendar.getInstance().getTime());
    pojoReclamo.setNumSeguimientoUlt(Parametro.IdEstadoReclamo_RECEPCIONADO.getInt());
    pojoReclamo.setFechaSeguimientoUlt(fecha);
    pojoReclamo.setFlagImprimirFormatosAdicionales(flagImprimirFormatosAdicionales);
    pojoReclamo.setFlagPredioFactibleDeuda(flagPredioFactibleDeuda);
    pojoReclamo.setRequiereInspeccion(flagSolicitaInspeccion);
    pojoReclamo.setFlagAceptaNotificadoEmail(flagAceptaNotificadoEmail);
    pojoReclamo.setIdTipoReclamoT(idTipoReclamoT);
    TbSuministro tbSuministro =
        this.delegateCatastro.buscarSuministro(numInscripcion, permitirAnulados);
    DatoSolicitanteReclamo solicitante = datoSolicitanteReclamo;// (DatoSolicitanteReclamo)
                                                                // JSONObject.toBean(jsonSolicitante,
                                                                // DatoSolicitanteReclamo.class);
    pojoReclamo
        .setIdProvinciaSuministro(tbSuministro == null ? solicitante.getId_provincia_procesal()
            : tbSuministro.getIdProvincia());
    pojoReclamo.setIdDistritoSuministro(tbSuministro == null ? solicitante.getId_distrito_procesal()
        : tbSuministro.getIdDistrito());
    /*
     * CUANDO EL RECLAMO VENGA DE PROBLEMA (AHORA NO DISPONIBLE) Long idCorrProblemaOriginal =
     * Util_Request.getLong(request, "idCorrProblemaOriginal");
     * pojoReclamo.setIdCorrProblema(idCorrProblemaOriginal); String breveDescripcionReclamo = "";
     * if(idCorrProblemaOriginal != null) breveDescripcionReclamo =
     * "NO HAY RECIBOS INCLUIDOS EN EL RECLAMO";
     * 
     * for (int i = 0; i < recibosSeleccionados.size(); i++) {
     * 
     * JSONObject miReciboJSON = recibosSeleccionados.getJSONObject(i); if (i <
     * recibosSeleccionados.size() - 1) if
     * (Parametro.IdTipoDocumentoPago_RF.compare(miReciboJSON.getString("reciboPreferencia")))
     * breveDescripcionReclamo = breveDescripcionReclamo + "Recibo: " +
     * miReciboJSON.getString("reciboFact") + " del Periodo " +
     * miReciboJSON.getString("periodoFact").replace("-", "/") + " con Monto: " +
     * miReciboJSON.getString("montoTotal") + " y Volumen Facturado: " +
     * miReciboJSON.getString("volumenFacturado") + " m3; "; else breveDescripcionReclamo =
     * breveDescripcionReclamo + "Nota: " + miReciboJSON.getString("reciboNota") + " del Periodo " +
     * miReciboJSON.getString("periodoFact").replace("-", "/") + " con Monto: " +
     * miReciboJSON.getString("montoTotal") + " y Volumen Facturado: " +
     * miReciboJSON.getString("volumenFacturado") + " m3; "; else if
     * (Parametro.IdTipoDocumentoPago_RF.compare(miReciboJSON.getString("reciboPreferencia")))
     * breveDescripcionReclamo = breveDescripcionReclamo + "Recibo: " +
     * miReciboJSON.getString("reciboFact") + " del Periodo " +
     * miReciboJSON.getString("periodoFact").replace("-", "/") + " con Monto: " +
     * miReciboJSON.getString("montoTotal") + " y Volumen Facturado: " +
     * miReciboJSON.getString("volumenFacturado") + " m3"; else breveDescripcionReclamo =
     * breveDescripcionReclamo + "Recibo: " + miReciboJSON.getString("reciboNota") + " del Periodo "
     * + miReciboJSON.getString("periodoFact").replace("-", "/") + " con Monto: " +
     * miReciboJSON.getString("montoTotal") + " y Volumen Facturado: " +
     * miReciboJSON.getString("volumenFacturado") + " m3";
     * 
     * TO_ReciboFacturacion torf = new TO_ReciboFacturacion(); if
     * (Parametro.IdTipoDocumentoPago_RF.compare(miReciboJSON.getString("reciboPreferencia")))
     * torf.setIdCorrRecFac(Long.parseLong(miReciboJSON.getString("id"))); else
     * torf.setIdCorrNota(Long.parseLong(miReciboJSON.getString("id")));
     * 
     * torf.setMontoTotal(new BigDecimal(miReciboJSON.getString("montoTotal")));
     * torf.setAnioFacturacion(Integer.parseInt(miReciboJSON.getString("periodoFact").split("-")[0])
     * );
     * torf.setMesFacturacion(Integer.parseInt(miReciboJSON.getString("periodoFact").split("-")[1]))
     * ; torf.setIdEstadoReciboT(miReciboJSON.getString("idEstadoReciboT"));
     * listaRecibosFacturacionReclamo.add(torf); }
     */
    for (TbSolicitudServicioReclamoRecibos tbSolicitudServicioReclamoRecibos : listaTbSolicitudServicioReclamoRecibos) {
      TO_ReciboFacturacion torf = new TO_ReciboFacturacion();
      torf.setIdCorrRecFac(tbSolicitudServicioReclamoRecibos.getIdCorrRecibo());
      torf.setMontoTotal(tbSolicitudServicioReclamoRecibos.getMonto());
      torf.setAnioFacturacion(tbSolicitudServicioReclamoRecibos.getAnioFacturacion());
      torf.setMesFacturacion(tbSolicitudServicioReclamoRecibos.getMesFacturacion());
      torf.setIdEstadoReciboT(tbSolicitudServicioReclamoRecibos.getIdEstadoReciboT());
      listaRecibosFacturacionReclamo.add(torf);
    }

    String breveDescripcionReclamo = tbSolicitudServicioReclamo.getBreveDescripcionReclamo();
    pojoReclamo.setBreveDescripcionReclamo(breveDescripcionReclamo);
    pojoReclamo.setIdTipoFrecuenciaServicio(idTipoFrecuenciaServicio);
    pojoReclamo.setIdTipoContinuidadServicio(idTipoContinuidadServicio);
    pojoReclamo.setIdTipoPlataformaT(Parametro.idTipoPlataformaT_SISGECO.getInt());
    pojoReclamo
        .setIdModalidadProblemaReclamoT(Parametro.IdModalidadProblemaReclamo_WEB.getInteger());
    // NUEVOS CAMPOS
    pojoReclamo.setFlagVieneDeSolicitudReclamo(Boolean.TRUE);
    pojoReclamo
        .setNumSolicitud(tbSolicitudServicioReclamo.getTbSolicitudServicio().getNumSolicitud());
    pojoReclamo.setObservacionAdicional(observacionAdicional);
    List<String> relacionPruebasPresentadas = new ArrayList<String>(1);
    /*
     * for (int i = 0; i < listaPruebas.size(); i++) { JSONObject miPruebaJSON =
     * listaPruebas.getJSONObject(i);
     * relacionPruebasPresentadas.add(miPruebaJSON.getString("descripcion")); }
     */
    for (TbSolicitudServicioReclamoDocumentosAdjuntos tbSolicitudServicioReclamoDocumentosAdjuntos : listaTbSolicitudServicioReclamoDocumentosAdjuntos) {
      relacionPruebasPresentadas
          .add(tbSolicitudServicioReclamoDocumentosAdjuntos.getDesTipoDocumentoAdjuntoT() + ": "
              + tbSolicitudServicioReclamoDocumentosAdjuntos.getNombreArchivo());
    }

    ObjetoRegistrarReclamo orr = new ObjetoRegistrarReclamo();
    orr.setDatoSolicitanteReclamo(solicitante);
    orr.setRelacionPruebasEntregadas(relacionPruebasPresentadas);
    orr.setListaRecibosFacturacion(listaRecibosFacturacionReclamo);
    orr.setPojoReclamo(pojoReclamo);
    TbReclamoInspeccionExterna tbReclamoInspeccionExterna = null;
    TbReclamoInspeccionPersona tbReclamoInspeccionPersona = null;
    TbReclamoInspeccionInterna tbReclamoInspeccionInterna = null;
    // if (tbTipoReclamoProblema.isFlagRequiereInspeccion()) {
    if (flagSolicitaInspeccion) { // Se supone que para problemas que pasan a reclamo no deberían
                                  // nunca solicitar inspepccion
      tbReclamoInspeccionExterna = new TbReclamoInspeccionExterna();
      // tbReclamoInspeccionExterna.setTbReclamo(tbReclamo);antes save TbReclamo luego save
      // tbReclamoInspeccionExterna --> transaction
      tbReclamoInspeccionExterna.setNumInscripcion(pojoReclamo.getNumInscripcion());
      // tbReclamoInspeccionExterna.setFecha(Calendar.getInstance().getTime());
      // delegateReclamos.registrarTbReclamoInspeccionExterna(tbReclamoInspeccionExterna);//en
      // reclamoDao
      TbPredio tbPredio = (tbSuministro == null) ? null
          : delegateCatastro.buscarPredio(tbSuministro.getTbPredio().getNumPredio());
      tbReclamoInspeccionPersona = new TbReclamoInspeccionPersona();
      tbReclamoInspeccionInterna = new TbReclamoInspeccionInterna();
      tbReclamoInspeccionInterna.setNumInscripcion(pojoReclamo.getNumInscripcion());
      tbReclamoInspeccionInterna.setApPaterno(solicitante.getApellidoPaterno());
      tbReclamoInspeccionInterna.setApMaterno(solicitante.getApellidoMaterno());
      tbReclamoInspeccionInterna.setNombres(solicitante.getNombreCliente());
      tbReclamoInspeccionInterna.setRazonSocial(solicitante.getRazon_social());
      tbReclamoInspeccionInterna.setIdCliente(solicitante.getIdCliente());
      if (numInscripcion == null) { // Para reclamos sin num de suministro
        tbReclamoInspeccionInterna.setIdProvincia(solicitante.getId_provincia_procesal());
        tbReclamoInspeccionInterna.setIdDistrito(solicitante.getId_distrito_procesal());
        tbReclamoInspeccionInterna.setVia(solicitante.getDescripcion_via_procesal());
        tbReclamoInspeccionInterna.setZona(solicitante.getDescripcion_zona_procesal());
        tbReclamoInspeccionInterna.setNumero(solicitante.getNumero_procesal());
        tbReclamoInspeccionInterna.setManzana(solicitante.getManzana_procesal());
        tbReclamoInspeccionInterna.setLote(solicitante.getLote_procesal());
      } else {
        tbReclamoInspeccionInterna.setIdProvincia(tbSuministro.getIdProvincia());
        tbReclamoInspeccionInterna.setIdDistrito(tbSuministro.getIdDistrito());
        tbReclamoInspeccionInterna
            .setVia(tbPredio.getTbPredioDireccion().getTbVia().getDescripcionVia());
        tbReclamoInspeccionInterna
            .setZona(tbPredio.getTbPredioDireccion().getTbZona().getDescripcionZona());
        tbReclamoInspeccionInterna.setNumero(tbPredio.getTbPredioDireccion().getNumero());
        tbReclamoInspeccionInterna.setManzana(tbPredio.getTbPredioDireccion().getManzana());
        tbReclamoInspeccionInterna.setLote(tbPredio.getTbPredioDireccion().getLote());
      }
    }
    orr.setTbReclamoInspeccionExterna(tbReclamoInspeccionExterna);
    orr.setTbReclamoInspeccionPersona(tbReclamoInspeccionPersona);
    orr.setTbReclamoInspeccionInterna(tbReclamoInspeccionInterna);
    TbReclamo tbReclamo = delegateReclamos.registrarReclamo(orr);
    return tbReclamo;
  }

  @RequestMapping(value = "enviarEmailSolicitanteSolictudReclamo.htm")
  public @ResponseBody String enviarEmailSolicitanteSolictudReclamo(ModelMap modelo,
      HttpServletRequest request) throws Exception {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String emailOrigen = Util_Request.getString(request, "emailOrigen");
      String passwordEmailOrigen = Util_Request.getString(request, "passwordEmailOrigen");
      String emailDestino = Util_Request.getString(request, "emailDestino");
      String asunto = Util_Request.getString(request, "asunto");
      String mensaje = Util_Request.getString(request, "mensaje");
      Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
      Boolean flagDenegarSolicitud = Util_Request.getBoolean(request, "flagDenegarSolicitud");
      delegateMAC.enviarEmailSolicitanteSolicitudReclamo(emailOrigen, passwordEmailOrigen,
          emailDestino, asunto, mensaje, numSolicitud, flagDenegarSolicitud);
      respuesta.setMensaje("SE ENVÍO EMAIL AL SOLICITANTE"
          + (flagDenegarSolicitud ? " Y SE ATENDIO LA SOLICITUD" : ""));
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (Exception ex) {
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn("enviarEmailSolicitanteSolictudReclamo.htm --------", ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  // SOLICITUD DE FACTIBILIDAD
  // REMOTO MODELO obtenerServiciosFaltantesSuministro.htm en ControladorCatastro.java
  public String validarSuministroParaSolicitudFactibilidad(HttpServletRequest request) {
    // Usa las mismas validaciones que verificarDisponibilidadRefinanciamientoConvenio.htm
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      String titularSuministro = Util_Request.getString(request, "titularSuministro");
      // delegateMAC.verificarSiEsTitularDelSuministro(numInscripcion, titularSuministro);
      // delegateMAC.verificarSiTieneSolicitudFactibilidadPendiente(numInscripcion);
      DataSuministroFactibilidad tosfs =
          delegateCatastro.buscarServiciosSuministro(numInscripcion, null);
      if (tosfs.getFaltante() != null) {
        respuesta.setMensaje("EL SUMINISTRO " + numInscripcion + " PUEDE SOLICITAR CONEXIÓN DE "
            + tosfs.getFaltante().getDescripcion());
        respuesta.setId(TO_Respuesta.EXITO);
      } else {
        respuesta.setMensaje(
            "EL SUMINISTRO " + numInscripcion + " YA TIENE EL SERVICIO DE AGUA Y DESAGÚE");
        respuesta.setId(TO_Respuesta.FRACASO);
      }
      tosfs.setMensaje(respuesta.getMensaje());
      JsonConfig x = new JsonConfig();
      JSON_Util.registrarValorPorDefecto(x, Integer.class, "");
      respuesta.setData(JSONSerializer.toJSON(tosfs, x).toString());

    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("validarSuministroParaSolicitudFactibilidad.htm --------- " + ec.getMessage(),
          ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  // REMOTO SOLICITUD FACTIBILIDAD
  public String registrarSolicitudFactibilidad(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String idTipoSolicitanteFactibilidadT =
          Util_Request.getString(request, "idTipoSolicitanteFactibilidadT");
      JSONObject jsonDatosSolictudFactibilidad =
          JSONObject.fromObject(request.getParameter("datosSolictudFactibilidad"));
      JSONObject jsonDatosComplementariosSolicitanteRepresentante = JSONObject
          .fromObject(request.getParameter("datosComplementariosSolicitanteRepresentante"));
      DatosSolicitudFactibilidad datosSolicitudFactibilidad =
          (DatosSolicitudFactibilidad) JSONObject.toBean(jsonDatosSolictudFactibilidad,
              getJsonConfigSolicitudServicioFactibilidad());
      DatosComplementarios datosComplementariosSolicitanteRepresentante =
          (DatosComplementarios) JSONObject.toBean(jsonDatosComplementariosSolicitanteRepresentante,
              DatosComplementarios.class);
      TbSuministro tbSuministro = datosSolicitudFactibilidad.getIdTipoSolicitudFactibilidadT()
          .equals(Parametro.IdTipoSolicitudFactibilidad_SERVICIO_ADICIONAL_SUMINISTRO.getVal())
              ? delegateCatastro.buscarSuministro(datosSolicitudFactibilidad.getNumInscripcion(),
                  false)
              : new TbSuministro();
      Date fechaAhora = Calendar.getInstance().getTime();
      DatosSolicitudRecepcion datosSolicitud =
          generarDatosRecepcionSolicitudFactibilidad(tbSuministro, idTipoSolicitanteFactibilidadT,
              fechaAhora, datosComplementariosSolicitanteRepresentante, datosSolicitudFactibilidad);
      TbSolicitudServicio tbSolicitudServicio = getTbSolicitudServicioParaRegistro(datosSolicitud);
      List<TbSolicitudDatosComplementarios> listaTbSolicitudDatosComplementarioses =
          getListaTbSolicitudDatosComplementariosFromDatosComplementario(
              datosSolicitud.getDatosComplementariosSolicitante(),
              datosSolicitud.getDatosComplementariosRepresentante(),
              datosSolicitud.getDatosComplementariosPredio());
      String establecimiento = getEstablecimientoDesdeSolicitud(datosSolicitud);
      ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio =
          new ObjetoRegistrarSolicitudServicio();
      objetoRegistrarSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
      objetoRegistrarSolicitudServicio.setFecha_vencimiento(datosSolicitud.getFechaVencimiento());
      objetoRegistrarSolicitudServicio
          .setListaServicioSolicitados(datosSolicitud.getListaServicios());
      objetoRegistrarSolicitudServicio
          .setTbSolicitudDatosComplementarioses(listaTbSolicitudDatosComplementarioses);
      objetoRegistrarSolicitudServicio.setEstablecimiento(establecimiento);
      objetoRegistrarSolicitudServicio.setAreaDerivar(datosSolicitud.getAreaDerivar());
      objetoRegistrarSolicitudServicio
          .setTbSolicitudServicioFactibilidad(datosSolicitud.getTbSolicitudServicioFactibilidad());
      objetoRegistrarSolicitudServicio
          .setTbSolicitudServicioFactibilidadDocumentosAdjuntosCollection(
              datosSolicitud.getTbSolicitudServicioFactibilidadDocumentosAdjuntosCollection());
      // objetoRegistrarSolicitudServicio.setTbSolicitudServicioFactibilidadRecibosCollection(datosSolicitud.getTbSolicitudServicioFactibilidadRecibosCollection());
      delegateMAC.registrarSolicitudServicioFactibilidad(objetoRegistrarSolicitudServicio);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta
          .setData("" + datosSolicitud.getTbSolicitudServicioFactibilidad().getTokenConfirmacion()
              + "," + servicioParametros.getParametro("MAX_MINUTOS_CONFIRMAR_SOLICITUD_CONVENIO"));
      respuesta.setMensaje("SE HA REGISTRADO SATISFACTORIAMENTE LA SOLICITUD DE CONVENIO  Nro"
          + tbSolicitudServicio.getNumSolicitud());
      // }
    } catch (ExceptionAdministrarSolicitudes e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  private JsonConfig getJsonConfigSolicitudServicioFactibilidad() {
    JsonConfig jsonConfig = new JsonConfig();
    jsonConfig.setRootClass(DatosSolicitudFactibilidad.class);
    Map<String, Class> classMap = new HashMap<String, Class>();
    classMap.put("listaDocumentosAdjuntos", DatosDocumentosAdjuntos.class);
    jsonConfig.setClassMap(classMap);
    return jsonConfig;
  }

  public DatosSolicitudRecepcion generarDatosRecepcionSolicitudFactibilidad(
      TbSuministro tbSuministro, String idTipoSolicitanteFactibilidadT, Date fechaAhora,
      DatosComplementarios datosComplementariosSolicitanteRepresentante,
      DatosSolicitudFactibilidad datosSolicitudFactibilidad) throws Exception {

    String idTipoSolicitudFactibilidadT =
        datosSolicitudFactibilidad.getIdTipoSolicitudFactibilidadT();
    String idTipoServicioT = datosSolicitudFactibilidad.getIdTipoServicioT();
    String solicitud = "";
    String desServicioAgua =
        (Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal().equals(idTipoServicioT)
            || Parametro.IdTipoServicioT_AGUA.getVal().equals(idTipoServicioT))
                ? " DE AGUA CON DIÁMETRO DE CONEXIÓN DE " + HelperCadenas.convierteQuotHtmlComillas(
                    ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaDiametroConagua(),
                        datosSolicitudFactibilidad.getIdCoaguaDiametroT()))
                : "";
    String desServicioDesague =
        (Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal().equals(idTipoServicioT)
            || Parametro.IdTipoServicioT_DESAGUE.getVal().equals(idTipoServicioT))
                ? " DE DESAGÚE CON DIÁMETRO DE CONEXIÓN DE "
                    + HelperCadenas.convierteQuotHtmlComillas(ServicioListas
                        .descripcionIdObjetoTipo(servicioListas.getListaDiametroCodesa(),
                            datosSolicitudFactibilidad.getIdCodesaDiametroT()))
                : "";
    String conectosDesServicio =
        (Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal().equals(idTipoServicioT)) ? " Y " : "";
    String desServicio = desServicioAgua + conectosDesServicio + desServicioDesague;
    if (idTipoSolicitudFactibilidadT
        .equals(Parametro.IdTipoSolicitudFactibilidad_NUEVA_CONEXION.getVal())) {
      solicitud = "NUEVA CONEXIÓN";
      tbSuministro.setIdProvincia(datosComplementariosSolicitanteRepresentante.getProv());
      tbSuministro.setIdDistrito(datosComplementariosSolicitanteRepresentante.getDist());
      tbSuministro.setDireccionPredio(datosComplementariosSolicitanteRepresentante.getDir());
      TbPredio tbPredio = new TbPredio();
      TbPredioDireccion tbPredioDireccion = new TbPredioDireccion();
      tbPredioDireccion.setLote(datosComplementariosSolicitanteRepresentante.getLote());
      tbPredioDireccion.setManzana(datosComplementariosSolicitanteRepresentante.getMzn());
      tbPredioDireccion.setNumero(datosComplementariosSolicitanteRepresentante.getNumMun());
      TbVia tbVia = new TbVia();
      tbVia.setNumVia(datosComplementariosSolicitanteRepresentante.getNumVia());
      tbPredioDireccion.setTbVia(tbVia);
      TbZona tbZona = new TbZona();
      tbZona.setNumZona(datosComplementariosSolicitanteRepresentante.getNumZona());
      tbPredioDireccion.setTbZona(tbZona);
      tbPredio.setTbPredioDireccion(tbPredioDireccion);
      tbSuministro.setTbPredio(tbPredio);
      if (Parametro.IdTipoSolicitanteFactibilidad_REPRESENTANTE.getVal()
          .equals(idTipoSolicitanteFactibilidadT)) {
        TbClientePK tbClientePK = new TbClientePK();
        tbClientePK.setIdTipoDocumentoT(Parametro.IdTipoDocumentoT_RUC.getVal());
        tbClientePK.setIdCliente(datosSolicitudFactibilidad.getNumRuc());
        TbCliente tbCliente = new TbCliente();
        tbCliente.setTbClientePK(tbClientePK);
        tbCliente.setNombreCliente(datosSolicitudFactibilidad.getRazSoc());
        tbCliente.setApellidoPaterno("");
        tbCliente.setApellidoMaterno("");
        tbCliente.setEmailCliente(null);
        tbCliente.setCelularCliente(null);
        tbCliente.setTelefonoCliente(null);
        TbSuministroTitular tbSuministroTitular = new TbSuministroTitular();
        tbSuministroTitular.setHabilitado(Boolean.TRUE);
        tbSuministroTitular
            .setIdTipoResponsableT(Parametro.IdTipoResponsableT_PROPIETARIO.getVal());
        tbSuministroTitular.setTbCliente(tbCliente);
        List<TbSuministroTitular> listaTitular = new ArrayList<TbSuministroTitular>();
        listaTitular.add(tbSuministroTitular);
        Collection<TbSuministroTitular> tbSuministroTitularCollection =
            new ArrayList<TbSuministroTitular>(listaTitular);
        tbSuministro.setTbSuministroTitularCollection(tbSuministroTitularCollection);
      }

    }
    if (idTipoSolicitudFactibilidadT
        .equals(Parametro.IdTipoSolicitudFactibilidad_SERVICIO_ADICIONAL_SUMINISTRO.getVal())) {
      solicitud = "SUMINISTRO " + tbSuministro.getNumInscripcion() + " CONEXIÓN FALTANTE";
    }
    DatosSolicitudRecepcion datosSolicitudRecepcion = new DatosSolicitudRecepcion();
    String observacionSolicitudFactibilidad =
        "SE SOLICITA FACTIBILIDAD PARA " + solicitud + desServicio;
    String observacionAdicional = Constantes.OBSERVACION_SOLICITUD_FACTIBILIDAD;
    String observacion = observacionSolicitudFactibilidad + ". " + observacionAdicional;
    // if(true) throw new Exception("PK_SISGECO");
    // DATOS PARA LLENAR TbSolicitudServicio
    datosSolicitudRecepcion.setIdProvincia(tbSuministro.getIdProvincia());
    datosSolicitudRecepcion.setIdDistrito(tbSuministro.getIdDistrito());
    datosSolicitudRecepcion.setIdTipoSolicitanteT(idTipoSolicitanteFactibilidadT);
    datosSolicitudRecepcion.setNumInscripcion(tbSuministro.getNumInscripcion());
    datosSolicitudRecepcion.setFechaRecepcion(fechaAhora);
    datosSolicitudRecepcion.setIdMedidor(null);
    datosSolicitudRecepcion
        .setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_NO_CONFIRMADO.getVal());
    datosSolicitudRecepcion.setIdCategoria(datosSolicitudFactibilidad.getIdCorrCategoria());
    datosSolicitudRecepcion.setIdCoaguaDiametroT(datosSolicitudFactibilidad.getIdCoaguaDiametroT());
    datosSolicitudRecepcion.setIdCodesaDiametroT(datosSolicitudFactibilidad.getIdCodesaDiametroT());
    datosSolicitudRecepcion.setAreaDerivar(Parametro.IdArea_COMERCIALIZACION.getVal());
    datosSolicitudRecepcion.setDocumentosCompletos(true);
    datosSolicitudRecepcion.setObservacion(observacion);
    datosSolicitudRecepcion.setNumPredio(null);
    datosSolicitudRecepcion.setIdTipoServicioT(datosSolicitudFactibilidad.getIdTipoServicioT());
    datosSolicitudRecepcion
        .setIdUsuarioRecepcion(servicioUsuario.getIdUsuarioLogueadoTipoPlataforma());
    datosSolicitudRecepcion.setFechaVencimiento(fechaAhora); // PAra setear directo
                                                             // ObjetoRegistrarSolicitudServicio

    // DATOS COMPLEMENTARIOS
    TbPredio tbPredio = tbSuministro.getTbPredio();
    TbPredioDireccion tbPredioDireccion = tbPredio.getTbPredioDireccion();

    datosComplementariosSolicitanteRepresentante.setDir(tbSuministro.getDireccionPredio());
    datosComplementariosSolicitanteRepresentante.setEstablecimiento("");
    datosComplementariosSolicitanteRepresentante.setDist(tbSuministro.getIdDistrito());
    datosComplementariosSolicitanteRepresentante.setProv(tbSuministro.getIdProvincia());
    datosComplementariosSolicitanteRepresentante
        .setTipoComp(Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal());
    datosComplementariosSolicitanteRepresentante.setLote(tbPredioDireccion.getLote());
    datosComplementariosSolicitanteRepresentante.setMzn(tbPredioDireccion.getManzana());
    datosComplementariosSolicitanteRepresentante.setNumMun(tbPredioDireccion.getNumero());
    datosComplementariosSolicitanteRepresentante
        .setNumVia(tbPredioDireccion.getTbVia().getNumVia());
    datosComplementariosSolicitanteRepresentante
        .setNumZona(tbPredioDireccion.getTbZona().getNumZona());
    datosComplementariosSolicitanteRepresentante.setRef(tbPredioDireccion.getReferencia());

    DatosComplementarios datosComplementariosSolicitante = new DatosComplementarios();
    DatosComplementarios datosComplementariosRepresentante = new DatosComplementarios();
    if (Parametro.IdTipoSolicitanteFactibilidad_REPRESENTANTE.getVal()
        .equals(idTipoSolicitanteFactibilidadT)) {
      List<TbSuministroTitular> listaTitular =
          new ArrayList<TbSuministroTitular>(tbSuministro.getTbSuministroTitularCollection());
      TbSuministroTitular tbSuministroTitular = null;
      for (TbSuministroTitular tbSuministroTitularAux : listaTitular) {
        if (Boolean.TRUE.equals(tbSuministroTitularAux.getHabilitado()) && tbSuministroTitularAux
            .getIdTipoResponsableT().equals(Parametro.IdTipoResponsableT_PROPIETARIO.getVal())) {
          tbSuministroTitular = tbSuministroTitularAux;
        }
      }
      TbCliente tbCliente = tbSuministroTitular.getTbCliente();
      // System.out.println("1: " + tbCliente.getTbClientePK().getIdTipoDocumentoT() + " / "+
      // tbCliente.getTbClientePK().getIdCliente());
      // System.out.println("2: " + tbCliente.getNombreCliente() + " / " +
      // tbCliente.getApellidoPaterno().trim().toUpperCase() + " / " +
      // tbCliente.getApellidoMaterno().trim().toUpperCase());
      // System.out.println("3: " + tbCliente.getEmailCliente() + " / " +
      // tbCliente.getCelularCliente() + " / " + tbCliente.getCelularCliente());
      datosComplementariosSolicitante.setTipoDoc(tbCliente.getTbClientePK().getIdTipoDocumentoT());
      datosComplementariosSolicitante.setCodigo(tbCliente.getTbClientePK().getIdCliente());
      datosComplementariosSolicitante.setNombre(tbCliente.getNombreCliente());
      datosComplementariosSolicitante.setApePat(tbCliente.getApellidoPaterno() == null ? ""
          : tbCliente.getApellidoPaterno().trim().toUpperCase());
      datosComplementariosSolicitante.setApeMat(tbCliente.getApellidoMaterno() == null ? ""
          : tbCliente.getApellidoMaterno().trim().toUpperCase());
      datosComplementariosSolicitante.setEmail(tbCliente.getEmailCliente() == null ? ""
          : datosComplementariosSolicitanteRepresentante.getEmail().trim());
      datosComplementariosSolicitante.setTelcel(
          tbCliente.getCelularCliente() == null ? "" : tbCliente.getCelularCliente().trim());
      datosComplementariosSolicitante.setTelfijo(
          tbCliente.getTelefonoCliente() == null ? "" : tbCliente.getTelefonoCliente().trim());
      datosComplementariosSolicitante.setDir(tbSuministro.getDireccionPredio());
      datosComplementariosSolicitante.setEstablecimiento("");
      datosComplementariosSolicitante.setDist(tbSuministro.getIdDistrito());
      datosComplementariosSolicitante.setProv(tbSuministro.getIdProvincia());
      datosComplementariosSolicitante
          .setTipoComp(Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal());
      datosComplementariosSolicitante.setLote(tbPredioDireccion.getLote());
      datosComplementariosSolicitante.setMzn(tbPredioDireccion.getManzana());
      datosComplementariosSolicitante.setNumMun(tbPredioDireccion.getNumero());
      datosComplementariosSolicitante.setNumVia(tbPredioDireccion.getTbVia().getNumVia());
      datosComplementariosSolicitante.setNumZona(tbPredioDireccion.getTbZona().getNumZona());
      datosComplementariosSolicitante.setRef(tbPredioDireccion.getReferencia());

      datosComplementariosRepresentante = datosComplementariosSolicitanteRepresentante;
      datosComplementariosRepresentante
          .setTipoComp(Parametro.IdTipoComplementoSolicitudT_REPRESENTANTE.getVal());
      datosSolicitudRecepcion.setDatosComplementariosSolicitante(datosComplementariosSolicitante);
      datosSolicitudRecepcion
          .setDatosComplementariosRepresentante(datosComplementariosRepresentante);
    } else {
      datosComplementariosSolicitante = datosComplementariosSolicitanteRepresentante;
      datosComplementariosRepresentante = null;
      datosSolicitudRecepcion
          .setDatosComplementariosSolicitante(datosComplementariosSolicitanteRepresentante);
      datosSolicitudRecepcion
          .setDatosComplementariosRepresentante(datosComplementariosRepresentante);
    }

    DatosComplementarios datosComplementariosPredio = new DatosComplementarios();
    datosComplementariosPredio.setNombre("");
    datosComplementariosPredio.setApePat("");
    datosComplementariosPredio.setApeMat("");
    datosComplementariosPredio.setEstablecimiento("");
    datosComplementariosPredio.setCodigo(datosComplementariosSolicitante.getCodigo());
    datosComplementariosPredio.setDir(tbSuministro.getDireccionPredio());
    datosComplementariosPredio.setDist(tbSuministro.getIdDistrito());
    datosComplementariosPredio.setProv(tbSuministro.getIdProvincia());
    datosComplementariosPredio.setTipoComp(Parametro.IdTipoComplementoSolicitudT_PREDIO.getVal());
    datosComplementariosPredio.setTipoDoc(datosComplementariosSolicitante.getTipoDoc());
    datosComplementariosPredio.setLote(tbPredioDireccion.getLote());
    datosComplementariosPredio.setMzn(tbPredioDireccion.getManzana());
    datosComplementariosPredio.setNumMun(tbPredioDireccion.getNumero());
    datosComplementariosPredio.setNumVia(tbPredioDireccion.getTbVia().getNumVia());
    datosComplementariosPredio.setNumZona(tbPredioDireccion.getTbZona().getNumZona());
    datosComplementariosPredio.setTelcel(datosComplementariosSolicitante.getTelcel());
    datosComplementariosPredio.setTelfijo(datosComplementariosSolicitante.getTelfijo());
    datosComplementariosPredio.setEmail(datosComplementariosSolicitante.getEmail());
    datosComplementariosPredio.setRef(datosComplementariosSolicitante.getRef());
    datosSolicitudRecepcion.setDatosComplementariosPredio(datosComplementariosPredio);

    // SERVICIOS
    ArrayList<ServicioSolicitado> listaServicios = new ArrayList<ServicioSolicitado>();
    ServicioSolicitado servicioSolicitado = new ServicioSolicitado();
    servicioSolicitado.setNumServicio(Parametro.SERVICIO_SolicitudFactibilidad.getInt());
    servicioSolicitado.setCantidad(1);
    servicioSolicitado.setCosto(BigDecimal.ZERO);
    listaServicios.add(servicioSolicitado);
    datosSolicitudRecepcion.setListaServicios(listaServicios);
    // SERVICIO FACTIBILIDAD (SE GUARADARA -> TABLA)
    TbSolicitudServicioFactibilidad tbSolicitudServicioFactibilidad =
        new TbSolicitudServicioFactibilidad();
    tbSolicitudServicioFactibilidad.setIdTipoSolicitudFactibilidadT(idTipoSolicitudFactibilidadT);// PARA
                                                                                                  // SOL
                                                                                                  // FACT
    tbSolicitudServicioFactibilidad.setTbSuministro(idTipoSolicitudFactibilidadT.equals(
        Parametro.IdTipoSolicitudFactibilidad_SERVICIO_ADICIONAL_SUMINISTRO.getVal()) ? tbSuministro
            : null);
    // CAMPOS PARA EL TITULAR
    tbSolicitudServicioFactibilidad
        .setIdTipoDocumentoTitularT(datosSolicitudFactibilidad.getIdTipoDocumentoTitularT());
    tbSolicitudServicioFactibilidad.setIdTitular(datosSolicitudFactibilidad.getIdTitular());
    tbSolicitudServicioFactibilidad.setNombreTitular(datosSolicitudFactibilidad.getNombreTitular());
    tbSolicitudServicioFactibilidad
        .setApellidoPaternoTitular(datosSolicitudFactibilidad.getApellidoPaternoTitular());
    tbSolicitudServicioFactibilidad
        .setApellidoMaternoTitular(datosSolicitudFactibilidad.getApellidoMaternoTitular());

    tbSolicitudServicioFactibilidad
        .setNombreCompletoTitular(datosSolicitudFactibilidad.getNombreCompletoTitular());
    tbSolicitudServicioFactibilidad.setIdProvincia(tbSuministro.getIdProvincia());
    tbSolicitudServicioFactibilidad.setIdDistrito(tbSuministro.getIdDistrito());
    tbSolicitudServicioFactibilidad.setDireccionPredio(tbSuministro.getDireccionPredio());
    tbSolicitudServicioFactibilidad.setFechaRegistro(fechaAhora);
    tbSolicitudServicioFactibilidad
        .setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_NO_CONFIRMADO.getVal());
    tbSolicitudServicioFactibilidad
        .setIdUsuarioRegistro(servicioUsuario.getIdUsuarioLogueadoTipoPlataforma());
    // tbSolicitudServicioFactibilidad.setIdTipoSolicitanteFactibilidadT(null);
    tbSolicitudServicioFactibilidad
        .setIdTipoSolicitanteFactibilidadT(idTipoSolicitanteFactibilidadT);
    tbSolicitudServicioFactibilidad
        .setIdTipoDocumentoSolicitanteT(datosComplementariosSolicitante.getTipoDoc());
    tbSolicitudServicioFactibilidad.setIdSolicitante(datosComplementariosSolicitante.getCodigo());
    tbSolicitudServicioFactibilidad
        .setDigitoVerificadorSolicitante(datosSolicitudFactibilidad.getDigitoVerificador());
    tbSolicitudServicioFactibilidad
        .setNombreSolicitante(datosComplementariosSolicitante.getNombre());
    tbSolicitudServicioFactibilidad
        .setApellidoPaternoSolicitante(datosComplementariosSolicitante.getApePat());
    tbSolicitudServicioFactibilidad
        .setApellidoMaternoSolicitante(datosComplementariosSolicitante.getApeMat());
    tbSolicitudServicioFactibilidad.setNombreCompletoSolicitante(
        Funciones.getNombreCompletoApellidosNombre(datosComplementariosSolicitante.getNombre(),
            datosComplementariosSolicitante.getApePat(),
            datosComplementariosSolicitante.getApeMat()));
    tbSolicitudServicioFactibilidad
        .setTelefonoCelularSolicitante(datosComplementariosSolicitante.getTelcel());
    tbSolicitudServicioFactibilidad.setEmailSolicitante(datosComplementariosSolicitante.getEmail());
    // Direccion Solicittante
    tbSolicitudServicioFactibilidad
        .setIdProvinciaSolicitante(datosComplementariosSolicitante.getProv());
    tbSolicitudServicioFactibilidad
        .setIdDistritoSolicitante(datosComplementariosSolicitante.getDist());
    tbSolicitudServicioFactibilidad
        .setNumZonaSolicitante(datosComplementariosSolicitante.getNumZona());
    tbSolicitudServicioFactibilidad
        .setNumViaSolicitante(datosComplementariosSolicitante.getNumVia());
    tbSolicitudServicioFactibilidad.setManzanaSolicitante(datosComplementariosSolicitante.getMzn());
    tbSolicitudServicioFactibilidad.setLoteSolicitante(datosComplementariosSolicitante.getLote());
    tbSolicitudServicioFactibilidad
        .setNumeroSolicitante(datosComplementariosSolicitante.getNumMun());
    tbSolicitudServicioFactibilidad
        .setReferenciaSolicitante(datosComplementariosSolicitante.getRef());
    tbSolicitudServicioFactibilidad
        .setDireccionSolicitante(datosComplementariosSolicitante.getDir());

    // datos nuevos
    tbSolicitudServicioFactibilidad
        .setDireccionTitular(datosSolicitudFactibilidad.getDireccionSolicitante().toUpperCase());
    tbSolicitudServicioFactibilidad
        .setIdTipUnidadUso(datosSolicitudFactibilidad.getIdTipUnidadUso());
    tbSolicitudServicioFactibilidad.setNumUnidadUso(datosSolicitudFactibilidad.getNumUnidadUso());
    tbSolicitudServicioFactibilidad.setFlagTemporal(datosSolicitudFactibilidad.getFlagTemporal());
    tbSolicitudServicioFactibilidad
        .setTemporalNumMeses(datosSolicitudFactibilidad.getTemporalNumMeses());
    // fin de datos nuevos

    if (datosComplementariosRepresentante != null) {
      tbSolicitudServicioFactibilidad
          .setIdTipoDocumentoRepresentanteT(datosComplementariosRepresentante.getTipoDoc());
      tbSolicitudServicioFactibilidad
          .setIdRepresentante(datosComplementariosRepresentante.getCodigo());
      tbSolicitudServicioFactibilidad.setDigitoVerificadorSolicitante(null);
      tbSolicitudServicioFactibilidad
          .setDigitoVerificadorRepresentante(datosSolicitudFactibilidad.getDigitoVerificador());
      tbSolicitudServicioFactibilidad
          .setNombreRepresentante(datosComplementariosRepresentante.getNombre());
      tbSolicitudServicioFactibilidad
          .setApellidoPaternoRepresentante(datosComplementariosRepresentante.getApePat());
      tbSolicitudServicioFactibilidad
          .setApellidoMaternoRepresentante(datosComplementariosRepresentante.getApeMat());
      tbSolicitudServicioFactibilidad.setNombreCompletoRepresentante(
          Funciones.getNombreCompleto(datosComplementariosRepresentante.getNombre(),
              datosComplementariosRepresentante.getApePat(),
              datosComplementariosRepresentante.getApeMat()));
      tbSolicitudServicioFactibilidad
          .setTelefonoCelularRepresentante(datosComplementariosRepresentante.getTelcel());
      tbSolicitudServicioFactibilidad
          .setEmailRepresentante(datosComplementariosRepresentante.getEmail());
      // Direccion Solicittante
      tbSolicitudServicioFactibilidad
          .setIdProvinciaRepresentante(datosComplementariosRepresentante.getProv());
      tbSolicitudServicioFactibilidad
          .setIdDistritoRepresentante(datosComplementariosRepresentante.getDist());
      tbSolicitudServicioFactibilidad
          .setNumZonaRepresentante(datosComplementariosRepresentante.getNumZona());
      tbSolicitudServicioFactibilidad
          .setNumViaRepresentante(datosComplementariosRepresentante.getNumVia());
      tbSolicitudServicioFactibilidad
          .setManzanaRepresentante(datosComplementariosRepresentante.getMzn());
      tbSolicitudServicioFactibilidad
          .setLoteRepresentante(datosComplementariosRepresentante.getLote());
      tbSolicitudServicioFactibilidad
          .setNumeroRepresentante(datosComplementariosRepresentante.getNumMun());
      tbSolicitudServicioFactibilidad
          .setReferenciaRepresentante(datosComplementariosRepresentante.getRef());
      tbSolicitudServicioFactibilidad
          .setDireccionRepresentante(datosComplementariosRepresentante.getDir());
    }
    // if(true) throw new Exception("TEST_PK");
    // Direccion Predio
    tbSolicitudServicioFactibilidad.setIdProvinciaPredio(datosComplementariosPredio.getProv());
    tbSolicitudServicioFactibilidad.setIdDistritoPredio(datosComplementariosPredio.getDist());
    tbSolicitudServicioFactibilidad.setNumZonaPredio(datosComplementariosPredio.getNumZona());
    tbSolicitudServicioFactibilidad.setNumViaPredio(datosComplementariosPredio.getNumVia());
    tbSolicitudServicioFactibilidad.setManzanaPredio(datosComplementariosPredio.getMzn());
    tbSolicitudServicioFactibilidad.setLotePredio(datosComplementariosPredio.getLote());
    tbSolicitudServicioFactibilidad.setNumeroPredio(datosComplementariosPredio.getNumMun());
    tbSolicitudServicioFactibilidad.setReferenciaPredio(datosComplementariosPredio.getRef());
    tbSolicitudServicioFactibilidad.setDireccionPredio(datosComplementariosPredio.getDir());

    tbSolicitudServicioFactibilidad
        .setIdCorrCategoria(datosSolicitudFactibilidad.getIdCorrCategoria());
    tbSolicitudServicioFactibilidad
        .setIdTipoServicioT(datosSolicitudFactibilidad.getIdTipoServicioT());
    tbSolicitudServicioFactibilidad
        .setIdCoaguaDiametroT(datosSolicitudFactibilidad.getIdCoaguaDiametroT());
    tbSolicitudServicioFactibilidad
        .setIdCodesaDiametroT(datosSolicitudFactibilidad.getIdCodesaDiametroT());
    tbSolicitudServicioFactibilidad.setCosto(datosSolicitudFactibilidad.getCosto());

    tbSolicitudServicioFactibilidad
        .setNumDocumentosAdjuntos(datosSolicitudFactibilidad.getNumDocumentosAdjuntos());
    tbSolicitudServicioFactibilidad.setObservacion(observacion);
    tbSolicitudServicioFactibilidad
        .setFlagAceptaNotificadoEmail(datosSolicitudFactibilidad.getFlagAceptaNotificadoEmail());
    tbSolicitudServicioFactibilidad
        .setTokenConfirmacion(sisgeco.seguridad.helper.Funciones.generaTokenAleatorio());
    tbSolicitudServicioFactibilidad.setFlagConfirmado(Boolean.FALSE);

    Collection<TbSolicitudServicioFactibilidadDocumentosAdjuntos> tbSolicitudServicioFactibilidadDocumentosAdjuntosCollection;
    List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos =
        datosSolicitudFactibilidad.getListaDocumentosAdjuntos();
    if (!listaDocumentosAdjuntos.isEmpty()) {
      tbSolicitudServicioFactibilidadDocumentosAdjuntosCollection =
          new ArrayList<TbSolicitudServicioFactibilidadDocumentosAdjuntos>();
      for (DatosDocumentosAdjuntos datosDocumentosAdjuntos : listaDocumentosAdjuntos) {
        TbSolicitudServicioFactibilidadDocumentosAdjuntos tbSolicitudServicioFactibilidadDocumentosAdjuntos =
            new TbSolicitudServicioFactibilidadDocumentosAdjuntos();
        tbSolicitudServicioFactibilidadDocumentosAdjuntos
            .setTbSolicitudServicioFactibilidad(tbSolicitudServicioFactibilidad);
        tbSolicitudServicioFactibilidadDocumentosAdjuntos
            .setTbSuministro(idTipoSolicitudFactibilidadT.equals(
                Parametro.IdTipoSolicitudFactibilidad_SERVICIO_ADICIONAL_SUMINISTRO.getVal())
                    ? tbSuministro
                    : null);
        tbSolicitudServicioFactibilidadDocumentosAdjuntos
            .setIdTipoDocumentoAdjuntoT(datosDocumentosAdjuntos.getIdTipoDocumentoAdjuntoT());
        tbSolicitudServicioFactibilidadDocumentosAdjuntos.setDesTipoDocumentoAdjuntoT(ServicioListas
            .descripcionIdObjetoTipo(servicioListas.getListaDocumentosAdjuntosFactibilidad(),
                datosDocumentosAdjuntos.getIdTipoDocumentoAdjuntoT()));
        tbSolicitudServicioFactibilidadDocumentosAdjuntos.setUrl(datosDocumentosAdjuntos.getUrl());
        tbSolicitudServicioFactibilidadDocumentosAdjuntos
            .setNombreArchivo(datosDocumentosAdjuntos.getNombreArchivo());
        tbSolicitudServicioFactibilidadDocumentosAdjuntos
            .setContentType(datosDocumentosAdjuntos.getContentType());
        tbSolicitudServicioFactibilidadDocumentosAdjuntos
            .setExtension(datosDocumentosAdjuntos.getExtension());
        tbSolicitudServicioFactibilidadDocumentosAdjuntos
            .setTbSolicitudServicioFactibilidad(tbSolicitudServicioFactibilidad);
        tbSolicitudServicioFactibilidadDocumentosAdjuntosCollection
            .add(tbSolicitudServicioFactibilidadDocumentosAdjuntos);
      }
      datosSolicitudRecepcion.setTbSolicitudServicioFactibilidadDocumentosAdjuntosCollection(
          (ArrayList<TbSolicitudServicioFactibilidadDocumentosAdjuntos>) tbSolicitudServicioFactibilidadDocumentosAdjuntosCollection);
    }

    datosSolicitudRecepcion.setTbSolicitudServicioFactibilidad(tbSolicitudServicioFactibilidad);

    return datosSolicitudRecepcion;
  }

  // remoto SOLICITUD DE FACTIBILIDAD
  public String confirmarSolicitudFactibilidad(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String tokenConfirmacion = Util_Request.getString(request, "tokenConfirmacion");
      DataSuministroFactibilidad respuestaDataSisgeco =
          delegateMAC.confirmarSolicitudFactibilidad(tokenConfirmacion);
      JsonConfig x = new JsonConfig();
      JSON_Util.registrarValorPorDefecto(x, Long.class, null);// Para caso que no tiene suministro
                                                              // Long numSuministro llega 0 a
                                                              // Contrlador ws
      respuesta.setData(JSONSerializer.toJSON(respuestaDataSisgeco, x).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("CONFIRMACIÓN SATISFACTORIA");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("confirmarSolicitudFactibilidad.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  // remoto SOLICITUD DE FACTIBILIDAD
  public String parametrosFormularioOficinaVirtual() {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      ParametrosFormularioOficinaVirtual parametrosFormularioOficinaVirtual =
          delegateMAC.parametrosFormularioOficinaVirtual();
      respuesta.setData(JSONSerializer.toJSON(parametrosFormularioOficinaVirtual).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("PARAMETROS CARGADOS");
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  private List<TO_ReciboFacturacionParaSolicitudAplicacion> obtenerTO_ReciboFacturacionParaSolicitudAplicacion(
      JSONArray recibosSeleccionados) {
    List<TO_ReciboFacturacionParaSolicitudAplicacion> listaRecibosFacturacionParaSolicitudAplicacion =
        new ArrayList<TO_ReciboFacturacionParaSolicitudAplicacion>(1);
    for (int i = 0; i < recibosSeleccionados.size(); i++) {
      JSONObject miReciboJSON = recibosSeleccionados.getJSONObject(i);
      verlog.debug(miReciboJSON.getString("id") + "/" + miReciboJSON.getString("nuevoMonto") + "/"
          + miReciboJSON.getString("nuevoVolumen") + "/" + miReciboJSON.getString("modo") + "/"
          + miReciboJSON.getString("montoNota"));
      int modo = miReciboJSON.getInt("modo");
      TO_ReciboFacturacionParaSolicitudAplicacion torf =
          new TO_ReciboFacturacionParaSolicitudAplicacion();
      torf.setIdCorrRecFac(Long.parseLong(miReciboJSON.getString("id")));
      torf.setIdTipoNotaGeneradaT(miReciboJSON.getInt("tipoNotaGenerada"));
      if (modo == 2) { // por importes
        torf.setNuevoMonto(new BigDecimal((miReciboJSON.getString("nuevoMonto") == null
            || miReciboJSON.getString("nuevoMonto").equals("")) ? "0"
                : miReciboJSON.getString("nuevoMonto")));
        torf.setNuevoVolumen(-1);
        String servconcs = miReciboJSON.getString("servconcs");
        JSONArray arrayConceptos = JSONArray.fromObject(servconcs);
        verlog.debug(servconcs);
        verlog.debug(arrayConceptos.toString());
        List<DetalleServConc> listaServConc = obtenerFiltrarListaServConc(arrayConceptos);
        torf.setListaDetalleConceptos(listaServConc);
        torf.setMontoNota(new BigDecimal(miReciboJSON.getString("montoNota")));
        verlog.debug("torf.getMontoNota2: " + torf.getMontoNota());
      } else if (modo == 1) { // por volumen
        torf.setNuevoMonto(BigDecimal.ONE.negate());
        torf.setNuevoVolumen(miReciboJSON.getInt("nuevoVolumen"));
        torf.setMontoNota(null);
      } else {
        throw new ExceptionComercial("modo de refacturación errada");
      }
      listaRecibosFacturacionParaSolicitudAplicacion.add(torf);
    }
    return listaRecibosFacturacionParaSolicitudAplicacion;
  }

  // ESTE METDO ES EL MISMO PARA LA OFICINA VIRTUAL
  @RequestMapping(value = "buscarDataProblemaReclamo.htm")
  public @ResponseBody String buscarDataProblemaReclamo(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String tipoProblemaReclamo = Util_Request.getString(request, "tipoProblemaReclamo");
      Integer idProblemaReclamo = Util_Request.getInt(request, "idProblemaReclamo");
      Integer opcion = Util_Request.getInt(request, "opcion"); // opcion uno para registro, opcion
                                                               // dos para busqueda sunass
      ca_TableBeanBinding_BuscarProblemaReclamo dataProblemaReclamo =
          delegateReclamos.buscarProblemaReclamo(tipoProblemaReclamo, idProblemaReclamo, opcion);
      JsonConfig x = new JsonConfig();
      JSON_Util.registrarValorPorDefecto(x, Long.class, null); // los valores null no pasen como
                                                               // cero
      JSON_Util.registrarValorPorDefecto(x, Integer.class, null); // los valores null no pasen como
                                                                  // cero
      String mensaje = (tipoProblemaReclamo.equals("R") ? "RECLAMO " : "PROBLEMA ") + "Nro "
          + idProblemaReclamo + " ENCONTRADO";
      dataProblemaReclamo.setMensaje(mensaje);
      respuesta.setMensaje(mensaje);
      respuesta.setData(JSONSerializer.toJSON(dataProblemaReclamo, x).toString());
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDataProblemaReclamo.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  // ESTE MEOTOD ES USADO TAMBIEN POR LA OFICINA VIRTUAL
  @RequestMapping(value = "registrarQueja.htm")
  public @ResponseBody String registrarQueja(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Integer idProvincia = Util_Request.getInt(request, "idProvincia");
      Integer idDistrito = Util_Request.getInt(request, "idDistrito");
      Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      Long idCorrProblemaReclamo = Util_Request.getLong(request, "idCorrProblemaReclamo");
      String fundamentoProblemaReclamo =
          Util_Request.getString(request, "fundamentoProblemaReclamo");
      String fundamento = Util_Request.getString(request, "fundamento");
      String idTipoDocumentoQuejaT = Util_Request.getString(request, "idTipoDocumentoQuejaT");
      String idCorrTipoReclamoProblema =
          Util_Request.getString(request, "idCorrTipoReclamoProblema");
      String idEstadoProblemaReclamo = Util_Request.getString(request, "idEstadoProblemaReclamo");
      Boolean flagAceptaNotificadoEmail =
          Util_Request.getBoolean(request, "flagAceptaNotificadoEmail");
      Integer idTipoPlataformaT = Util_Request.getInt(request, "idTipoPlataformaT");
      JSONArray listaPruebas = JSONArray.fromObject(request.getParameter("pruebas"));
      JSONObject jsonSolicitante = JSONObject.fromObject(request.getParameter("objSolicitante"));
      ObjetoRegistrarQueja objq = new ObjetoRegistrarQueja();
      // llenando datos queja
      PojoQueja pojoQueja = new PojoQueja();
      Date fecha = Calendar.getInstance().getTime();
      pojoQueja.setIdProvinciaQueja(idProvincia);
      pojoQueja.setIdDistritoQueja(idDistrito);
      pojoQueja.setIdCorrProblemaReclamo(idCorrProblemaReclamo);
      pojoQueja.setIdEstadoProblemaReclamo(idEstadoProblemaReclamo);
      pojoQueja.setIdCorrTipoReclamoProblema(idCorrTipoReclamoProblema);
      pojoQueja.setNumInscripcion(numInscripcion);
      pojoQueja.setFundamentoProblemaReclamo(fundamentoProblemaReclamo);
      pojoQueja.setFundamento(fundamento);
      pojoQueja.setFecha(fecha);
      pojoQueja.setIdTipoDocumentoQuejaT(idTipoDocumentoQuejaT);
      pojoQueja.setIdEstadoQuejaT(Parametro.IdEstadoQueja_RECEPCIONADO.getVal());// RECEPCIONADO
                                                                                 // SERÁ LUEGO
                                                                                 // DEFIIDO
      pojoQueja.setIdTipoPlataformaT(idTipoPlataformaT);
      pojoQueja.setNumSeguimientoUlt(Parametro.IdEstadoQueja_RECEPCIONADO.getInt());
      pojoQueja.setFechaSeguimientoUlt(fecha);
      pojoQueja.setFlagAceptaNotificadoEmail(flagAceptaNotificadoEmail);
      // llenando datos pruebas
      objq.setPojoQueja(pojoQueja);
      // List<String> relacionPruebasPresentadas = new ArrayList<String>(1);
      List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos =
          new ArrayList<DatosDocumentosAdjuntos>(1);
      for (int i = 0; i < listaPruebas.size(); i++) {
        JSONObject miPruebaJSON = listaPruebas.getJSONObject(i);
        // relacionPruebasPresentadas.add(miPruebaJSON.getString("descripcion"));
        DatosDocumentosAdjuntos datosDocumentosAdjuntos = new DatosDocumentosAdjuntos();
        datosDocumentosAdjuntos.setIdTipoDocumentoAdjuntoT(
            Util_Request.getStringFromJSONObject(miPruebaJSON, "idTipoDocumentoAdjuntoT"));
        datosDocumentosAdjuntos
            .setNombreArchivo(Util_Request.getStringFromJSONObject(miPruebaJSON, "nombreArchivo"));
        datosDocumentosAdjuntos.setUrl(Util_Request.getStringFromJSONObject(miPruebaJSON, "url"));
        datosDocumentosAdjuntos
            .setContentType(Util_Request.getStringFromJSONObject(miPruebaJSON, "contentType"));
        datosDocumentosAdjuntos
            .setExtension(Util_Request.getStringFromJSONObject(miPruebaJSON, "extension"));
        datosDocumentosAdjuntos
            .setDescripcion(Util_Request.getStringFromJSONObject(miPruebaJSON, "descripcion"));
        listaDocumentosAdjuntos.add(datosDocumentosAdjuntos);

      }
      // objq.setRelacionPruebasEntregadas(relacionPruebasPresentadas);
      objq.setListaDocumentosAdjuntos(listaDocumentosAdjuntos);
      DatosQuejaSolicitante solicitante =
          (DatosQuejaSolicitante) JSONObject.toBean(jsonSolicitante, DatosQuejaSolicitante.class);

      if (idTipoPlataformaT.equals(Parametro.idTipoPlataformaT_PAGINA_WEB.getInteger())) {
        TbSuministro tbSuministro = delegateCatastro.buscarSuministro(numInscripcion, false);
        TbPredio tbPredio = tbSuministro.getTbPredio();
        TbPredioDireccion tbPredioDireccion = tbPredio.getTbPredioDireccion();

        solicitante.setId_provincia(tbPredioDireccion.getIdProvincia());
        solicitante.setId_distrito(tbPredioDireccion.getIdDistrito());
        solicitante.setNum_zona(tbPredioDireccion.getTbZona().getNumZona());
        solicitante.setNum_via(tbPredioDireccion.getTbVia().getNumVia());
        solicitante.setManzana(tbPredioDireccion.getManzana());
        solicitante.setLote(tbPredioDireccion.getLote());
        solicitante.setNumero(tbPredioDireccion.getNumero());
        solicitante.setDireccion_solicitante(tbSuministro.getDireccionPredio());
      }
      objq.setDatoSolicitanteQueja(solicitante);
      TbQueja tbQueja = delegateReclamos.registrarQueja(objq);
      long idCorrQueja = tbQueja.getIdCorrQueja();
      respuesta.setData("" + idCorrQueja);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE HA REGISTRADO SATISFACTORIAMENTE LA QUEJA NÚMERO " + idCorrQueja);

    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("registrarQueja.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "listaRecorridoQueja.htm")
  public @ResponseBody String listaRecorridoQueja(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numQueja = Util_Request.getLong(request, "numQueja");
      TO_SeguimientoQueja seguimientoQueja = delegateReclamos.buscarSeguimientoQueja(numQueja);
      JsonConfig x = new JsonConfig();
      JSON_Util.registrarValorPorDefecto(x, Long.class, null); // los valores null no pasen como
                                                               // cero
      respuesta.setData(JSONSerializer.toJSON(seguimientoQueja, x).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE ENCONTR&Oacute; " + seguimientoQueja.getLista().size()
          + " RECORRIDO(S) PARA QUEJA Nro " + numQueja);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("listaRecorridoReclamo.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("OCURRIÓ UN ERROR AL BUSCAR");
      verlog.warn("listaRecorridoReclamo", ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "imprimirQueja.htm")
  public @ResponseBody String imprimirQueja(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    Long numQueja = Util_Request.getLong(req, "numQueja");
    Boolean duplicado = Util_Request.getBoolean(req, "duplicado");
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      TbQueja tbQueja = delegateReclamos.buscarQueja(numQueja);
      if (tbQueja != null) {
        Map parametros = new HashMap();
        parametros.put("num_queja", numQueja);
        parametros.put("duplicado", (duplicado != null ? duplicado : false));
        parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        visualizarReporteWeb("pdf", parametros, "Rep_Mac_Queja", req, res, "QUEJA Nro " + numQueja);
      } else {
        throw new RuntimeException("QUEJA NO ENCONTRADA");
      }
    } catch (ExceptionReclamos ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarReclamo.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn("Exception buscarReclamo.htm --------- " + ex.getMessage(), ex);
    } finally {
      return "#";
    }
  }

  @RequestMapping(value = "buscarDatosQueja.htm")
  public @ResponseBody String buscarDatosQueja(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    Long numQueja = Util_Request.getLong(request, "numQueja");
    try {
      ca_TableBeanBinding_BuscarDatosQuejaSunass tbQueja =
          delegateReclamos.buscarDatosQuejaParaDerivarASunass(numQueja);
      JsonConfig x = new JsonConfig();
      JSON_Util.registrarValorPorDefecto(x, Long.class, null); // los valores null no pasen como
                                                               // cero
      respuesta.setData(JSONSerializer.toJSON(tbQueja, x).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE ENCONTR&Oacute; QUEJA Nro " + numQueja);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDatosQueja.htm --------- " + ec.getMessage(), ec);
    } catch (RuntimeException e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "enviarQuejaASunass.htm")
  public @ResponseBody String enviarQuejaASunass(ModelMap modelo, HttpServletRequest request) {// Enviar
                                                                                               // apelacion
                                                                                               // a
                                                                                               // Sunass
                                                                                               // es
                                                                                               // muy
                                                                                               // similar
                                                                                               // a
                                                                                               // derivar
                                                                                               // apelacion
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numQueja = Util_Request.getLong(request, "numQueja");
      Long numRecclamoProblema = Util_Request.getLong(request, "numRecPro");
      String idAreaActual = Util_Request.getString(request, "idAreaActual");
      String fecha = Util_Request.getString(request, "fechaEnvio");
      String idusuario = servicioUsuario.getDniUsuario();
      DatosDerivarReclamo ddr = new DatosDerivarReclamo(); // se reusa clase
      ddr.setIdAreaActual(idAreaActual);
      ddr.setIdAreaSiguiente(Parametro.IdArea_SUNASS.getVal());
      ddr.setIdusuario(idusuario);
      ddr.setNumApelacion(numQueja); // numero queja
      ddr.setNumReclamo(numRecclamoProblema);
      ddr.setTareaAreaSiguiente("DICTAMEN DE SUNASS");
      ddr.setTareaRealizada("ENVIO DE EXPEDIENTE A SUNASS");
      ddr.setFechaTareaRealizada(fecha);
      TbSeguimientoQuejas tbSeguimientoQueja = delegateReclamos.enviarQuejaASunass(ddr);
      respuesta
          .setMensaje("LA QUEJA Nro " + numQueja + " FUE ENVIADO CORRECTAMENTE A SUNASS CON NUM."
              + " DE SEGUIMIENTO " + tbSeguimientoQueja.getIdCorrSeguimientoQuejas());
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("enviarRecursoApelacionASunass.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarDatosQuejaParaDerivar.htm")
  public @ResponseBody String buscarDatosQuejaDerivar(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    Long numQueja = Util_Request.getLong(request, "numQueja");
    try {
      ca_TableBeanBinding_BuscarDatosDerivarQueja tbQueja =
          delegateReclamos.buscarDatosQuejaParaDerivar(numQueja);
      JsonConfig x = new JsonConfig();
      JSON_Util.registrarValorPorDefecto(x, Long.class, null); // los valores null no pasen como
                                                               // cero
      respuesta.setData(JSONSerializer.toJSON(tbQueja, x).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE ENCONTR&Oacute; QUEJA Nro " + numQueja);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDatosQueja.htm --------- " + ec.getMessage(), ec);
    } catch (RuntimeException e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "derivarQueja.htm")
  public @ResponseBody String derivarQueja(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numQueja = Util_Request.getLong(request, "numQueja");
      String fechaTareaRealizada = Util_Request.getString(request, "fechaTareaRealizada");
      String idAreaActual = Util_Request.getString(request, "idAreaActual");
      String tareaRealizada = Util_Request.getStringUpper(request, "tareaAreaActual");
      String idAreaSiguiente = Util_Request.getString(request, "idAreaSiguiente");
      String tareaAreaSiguiente = Util_Request.getStringUpper(request, "tareaAreaSiguiente");
      String idusuario = servicioUsuario.getDniUsuario();

      DatosDerivarReclamo ddr = new DatosDerivarReclamo();
      ddr.setFechaTareaRealizada(fechaTareaRealizada);
      ddr.setIdAreaActual(idAreaActual);
      ddr.setIdAreaSiguiente(idAreaSiguiente);
      ddr.setIdusuario(idusuario);
      ddr.setNumReclamo(numQueja);
      ddr.setTareaAreaSiguiente(tareaAreaSiguiente);
      ddr.setTareaRealizada(tareaRealizada);

      TbSeguimientoQuejas tbSeguimientoQuejas = delegateReclamos.derivarQuejaOtraArea(ddr);

      respuesta.setMensaje("LA QUEJA Nro " + numQueja + " FUE ATENDIDO CORRECTAMENTE CON NUM."
          + " DE SEGUIMIENTO " + tbSeguimientoQuejas.getIdCorrSeguimientoQuejas());
      respuesta.setData(tbSeguimientoQuejas.getIdCorrSeguimientoQuejas().toString());
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("atenderReclamo.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarDatosRegistroResolucionSunass.htm")
  public @ResponseBody String buscarDatosRegistroResolucionSunass(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String tipoProblemaReclamo = Util_Request.getString(request, "tipoProblemaReclamo");
      Integer idProblemaReclamo = Util_Request.getInt(request, "idProblemaReclamo");
      DatosQuejaSunass dataProblemaReclamo = delegateReclamos
          .buscarDatosRegistroResolucionSunass(tipoProblemaReclamo, idProblemaReclamo);
      JsonConfig x = new JsonConfig();
      JSON_Util.registrarValorPorDefecto(x, Long.class, null); // los valores null no pasen como
                                                               // cero
      JSON_Util.registrarValorPorDefecto(x, Integer.class, null); // los valores null no pasen como
                                                                  // cero
      respuesta.setData(JSONSerializer.toJSON(dataProblemaReclamo, x).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje((tipoProblemaReclamo.equals("R") ? "RECLAMO" : "PROBLEMA") + " Nro "
          + idProblemaReclamo + " ECONTRADO");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDatosRegistroResolucionSunass.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "registrarQuejaResolucionSunass.htm")
  public @ResponseBody String registrarQuejaResolucionSunass(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numQueja = Long.parseLong(request.getParameter("numQueja"));
      Long numReclamoProblema = Long.parseLong(request.getParameter("numReclamoProblema"));
      String numero = Util_Request.getString(request, "numero");
      String anio = Util_Request.getString(request, "anio");
      String idTipoSala = Util_Request.getString(request, "idTipoSala");
      String fechaEmision = Util_Request.getString(request, "fechaEmision");
      String fechaRecepcion = Util_Request.getString(request, "fechaRecepcion");
      String visto = Util_Request.getString(request, "visto");
      String materiaControvertida = Util_Request.getString(request, "materiaControvertida");
      String analisis = Util_Request.getString(request, "analisis");
      String observacion = Util_Request.getString(request, "observacion");/**/
      String tipoDocumentoQueja = Util_Request.getString(request, "tipoDocumentoQueja");
      JSONArray arrayArticulos = JSONArray.fromObject(request.getParameter("listaArticulos"));
      JSONArray recibosSeleccionados = JSONArray.fromObject(request.getParameter("listaRecibos"));

      List<TO_ReciboFacturacionParaSolicitudAplicacion> listaRecibosFacturacion =
          obtenerTO_ReciboFacturacionParaSolicitudAplicacion(recibosSeleccionados);
      QuejaResolucionSunass objQRS = new QuejaResolucionSunass();
      objQRS.setAnio(anio);
      objQRS.setIdTipoSalaT(idTipoSala);
      objQRS.setFechaRecepcion(fechaRecepcion);
      objQRS.setVisto(visto);
      objQRS.setMateriaControvertida(materiaControvertida);
      objQRS.setAnalisis(analisis);
      objQRS.setFechaEmision(fechaEmision);
      objQRS.setIdCorrQueja(numQueja);
      objQRS.setNumero(numero);
      objQRS.setObservacion(observacion);
      objQRS.setResolucionSunass(
          "RESOLUCIÓN Nro " + String.format("%05d", Integer.parseInt(numero)) + "-" + anio
              + "-SUNASS/TRASS/SALA " + (Parametro.getTipoSala(idTipoSala)).getDescripcion());
      objQRS.setResolucionSunassArticulos(arrayArticulos);
      objQRS.setListaRecibosFacturacionParaQueja(listaRecibosFacturacion);
      objQRS.setTipoDocumentoQueja(tipoDocumentoQueja);
      Long numQuejaResolucionSunass = delegateReclamos.registrarQuejaResolucionSunass(objQRS);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE HA REGISTRADO SATISFACTORIAMENTE LA RESOLUCI\u00D3N SUNASS Nro "
          + String.format("%05d", Integer.parseInt(numero)) + "-" + anio + " DE LA QUEJA Nro "
          + numQueja);
    } catch (ExceptionReclamos ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "imprimirQuejaResolucionSunass.htm")
  public @ResponseBody String imprimirQuejaResolucionSunass(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    String cad = "";
    long idCorrQueja = Util_Request.getLong(req, "idCorrQueja");
    try {
      Map parametros = new HashMap();
      parametros.put("id_queja", idCorrQueja);
      parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
      visualizarReporteWeb("pdf", parametros, "Rep_Mac_Queja_Resolucion_Sunass", req, res,
          "QUEJA RESOLUCION SUNASS DE QUEJA Nro:" + idCorrQueja);
    } catch (ExceptionComercial ex) {
      verlog.warn("imprimirResolucionSunass.htm ------- " + ex.toString(), ex);
    } catch (Exception ex) {
      verlog.warn("imprimirResolucionSunass.htm ------- " + ex.toString(), ex);
    } finally {
      return "#";
    }
  }

  // REMOTO SOLICITUD IMPUGNACION
  public @ResponseBody String validarReclamoParaSolicitudImpugnacion(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numReclamo = Util_Request.getLong(request, "numReclamo");
      delegateMAC.verificarSiTieneSolicitudImpugnacionPendiente(numReclamo);
      DataSolicitudImpugnacion dataSolicitudImpugnacion =
          delegateReclamos.buscarDataSolicitudImpugnacion(numReclamo);
      String mensaje = "SE VALIDÁ  RECLAMO Nro " + numReclamo + " CORRECTAMENTE";
      dataSolicitudImpugnacion.setMensaje(mensaje);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje(mensaje);
      respuesta.setData(JSONSerializer.toJSON(dataSolicitudImpugnacion).toString());//
      // if
      // (Parametro.IdEstadoReclamo_EN_ATENCION.compare(reclamoParaReconsideracion.getIdEstadoReclamo()))
      // respuesta.setMensaje("RECLAMO PENDIENTE ENCONTRADO");
      // else respuesta.setMensaje("RECLAMO SE ENCUENTRA EN ESTADO " +
      // reclamoParaReconsideracion.getDescEstadoReclamo());
      // EL SISTEMA YA CONTROLA CUANDO FINALIZAR RECLAMOS
      // if (reclamoParaReconsideracion.getNumDiasExtemporaneo() > 0) respuesta.setMensaje("PLAZO
      // VENCIDO PARA PRESENTAR RECURSO DE RECONSIDERACION. SE GENERARA RESOLUCION POR
      // EXTEMPORANEIDAD SIN MAYOR TRÁMITE");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDatosReclamoParaReconsideracion.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  // REMOTO PLANTILLA registrarSolicitudReclamo
  public String registrarSolicitudImpugnacion(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String idTipoSolicitanteImpugnacionT =
          Util_Request.getString(request, "idTipoSolicitanteImpugnacionT");
      JSONObject jsonDatosSolictudImpugnacion =
          JSONObject.fromObject(request.getParameter("datosSolictudImpugnacion"));
      JSONObject jsonDatosComplementariosSolicitanteRepresentante = JSONObject
          .fromObject(request.getParameter("datosComplementariosSolicitanteRepresentante"));
      JSONArray jsonRecibos = JSONArray.fromObject(request.getParameter("recibos"));
      List<Long> arrayIdsRecibosFacturacion = new ArrayList<Long>(1);
      for (int i = 0; i < jsonRecibos.size(); i++) {
        JSONObject documento = jsonRecibos.getJSONObject(i);
        Long idCorrRecibo = documento.getLong("idCorrRecibo");
        arrayIdsRecibosFacturacion.add(idCorrRecibo);
      }

      DatosSolicitudImpugnacion datosSolicitudImpugnacion = (DatosSolicitudImpugnacion) JSONObject
          .toBean(jsonDatosSolictudImpugnacion, getJsonConfigSolicitudServicioImpugnacion());
      datosSolicitudImpugnacion.setListaRecibos(arrayIdsRecibosFacturacion);
      DatosComplementarios datosComplementariosSolicitanteRepresentante =
          (DatosComplementarios) JSONObject.toBean(jsonDatosComplementariosSolicitanteRepresentante,
              DatosComplementarios.class);
      TbSuministro tbSuministro =
          delegateCatastro.buscarSuministro(datosSolicitudImpugnacion.getNumInscripcion(), false);
      Date fechaAhora = Calendar.getInstance().getTime();
      DatosSolicitudRecepcion datosSolicitud =
          generarDatosRecepcionSolicitudImpugnacion(tbSuministro, idTipoSolicitanteImpugnacionT,
              fechaAhora, datosComplementariosSolicitanteRepresentante, datosSolicitudImpugnacion);
      TbSolicitudServicio tbSolicitudServicio = getTbSolicitudServicioParaRegistro(datosSolicitud);
      List<TbSolicitudDatosComplementarios> listaTbSolicitudDatosComplementarioses =
          getListaTbSolicitudDatosComplementariosFromDatosComplementario(
              datosSolicitud.getDatosComplementariosSolicitante(),
              datosSolicitud.getDatosComplementariosRepresentante(),
              datosSolicitud.getDatosComplementariosPredio());
      String establecimiento = getEstablecimientoDesdeSolicitud(datosSolicitud);
      ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio =
          new ObjetoRegistrarSolicitudServicio();
      objetoRegistrarSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
      objetoRegistrarSolicitudServicio.setFecha_vencimiento(datosSolicitud.getFechaVencimiento());
      objetoRegistrarSolicitudServicio
          .setListaServicioSolicitados(datosSolicitud.getListaServicios());
      objetoRegistrarSolicitudServicio
          .setTbSolicitudDatosComplementarioses(listaTbSolicitudDatosComplementarioses);
      objetoRegistrarSolicitudServicio.setEstablecimiento(establecimiento);
      objetoRegistrarSolicitudServicio.setAreaDerivar(datosSolicitud.getAreaDerivar());
      objetoRegistrarSolicitudServicio
          .setTbSolicitudServicioImpugnacion(datosSolicitud.getTbSolicitudServicioImpugnacion());
      objetoRegistrarSolicitudServicio
          .setTbSolicitudServicioImpugnacionDocumentosAdjuntosCollection(
              datosSolicitud.getTbSolicitudServicioImpugnacionDocumentosAdjuntosCollection());
      objetoRegistrarSolicitudServicio.setTbSolicitudServicioImpugnacionRecibosCollection(
          datosSolicitud.getTbSolicitudServicioImpugnacionRecibosCollection());
      delegateMAC.registrarSolicitudServicioImpugnacion(objetoRegistrarSolicitudServicio);
      System.out.println("SOLICITUD_REC_REGISTRADA: " + tbSolicitudServicio.getNumSolicitud());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta
          .setData("" + datosSolicitud.getTbSolicitudServicioImpugnacion().getTokenConfirmacion()
              + "," + servicioParametros.getParametro("MAX_MINUTOS_CONFIRMAR_SOLICITUD_CONVENIO"));
      respuesta.setMensaje("SE HA REGISTRADO SATISFACTORIAMENTE LA SOLICITUD DE CONVENIO  Nro"
          + tbSolicitudServicio.getNumSolicitud());
      // }
    } catch (ExceptionAdministrarSolicitudes e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  private JsonConfig getJsonConfigSolicitudServicioImpugnacion() {
    JsonConfig jsonConfig = new JsonConfig();
    jsonConfig.setRootClass(DatosSolicitudImpugnacion.class);
    Map<String, Class> classMap = new HashMap<String, Class>();
    classMap.put("listaDocumentosAdjuntos", DatosDocumentosAdjuntos.class);
    jsonConfig.setClassMap(classMap);
    return jsonConfig;
  }

  // modelo generarDatosRecepcionSolicitudReclamo
  public DatosSolicitudRecepcion generarDatosRecepcionSolicitudImpugnacion(
      TbSuministro tbSuministro, String idTipoSolicitanteImpugnacionT, Date fechaAhora,
      DatosComplementarios datosComplementariosSolicitanteRepresentante,
      DatosSolicitudImpugnacion datosSolicitudImpugnacion) throws Exception {

    DatosSolicitudRecepcion datosSolicitudRecepcion = new DatosSolicitudRecepcion();
    // String tipologia = datosSolicitudImpugnacion.getIdCorrTipoReclamoProblema() == null ? "NO
    // INDICADA" : datosSolicitudImpugnacion.getIdCorrTipoReclamoProblema().toString() + " "+
    // datosSolicitudImpugnacion.getDesTipoReclamoProblema();
    String observacionSolicitudImpugnacion = "SE SOLICITA IMPUGNACION, SOLICITANTE "
        + datosSolicitudImpugnacion.getMensajeResolucionUltima() + ". FUNDAMENTO: "
        + datosSolicitudImpugnacion.getFundamentoImpugnacion() + ". VERIFICACIÓN POSTERIOR: "
        + (datosSolicitudImpugnacion.getFlagUsuarioSolicitaContrastacion() ? "SÍ" : "NO");
    String observacionAdicional = Constantes.OBSERVACION_SOLICITUD_IMPUGNACION;
    String observacion = observacionSolicitudImpugnacion + ". " + observacionAdicional;
    // DATOS PARA LLENAR TbSolicitudServicio
    datosSolicitudRecepcion.setIdProvincia(tbSuministro.getIdProvincia());
    datosSolicitudRecepcion.setIdDistrito(tbSuministro.getIdDistrito());
    datosSolicitudRecepcion.setIdTipoSolicitanteT(
        Parametro.IdTipoSolicitanteReclamo_REPRESENTANTE_LEGAL.getVal().equals(
            idTipoSolicitanteImpugnacionT) ? Parametro.IdTipoSolicitanteT_REPRESENTANTE.getVal()
                : Parametro.IdTipoSolicitanteT_TITULAR.getVal());
    datosSolicitudRecepcion.setNumInscripcion(tbSuministro.getNumInscripcion());
    datosSolicitudRecepcion.setFechaRecepcion(fechaAhora);
    datosSolicitudRecepcion.setIdMedidor(null);
    datosSolicitudRecepcion
        .setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_NO_CONFIRMADO.getVal());
    datosSolicitudRecepcion.setIdCategoria(datosSolicitudImpugnacion.getIdCorrCategoria());
    datosSolicitudRecepcion.setIdCoaguaDiametroT(null);
    datosSolicitudRecepcion.setIdCodesaDiametroT(null);
    datosSolicitudRecepcion.setAreaDerivar(Parametro.IdArea_COMERCIALIZACION.getVal());
    datosSolicitudRecepcion.setDocumentosCompletos(true);
    datosSolicitudRecepcion.setObservacion(observacion);
    datosSolicitudRecepcion.setNumPredio(null);
    datosSolicitudRecepcion.setIdTipoServicioT(tbSuministro.getIdTipoServicioT());
    datosSolicitudRecepcion
        .setIdUsuarioRecepcion(servicioUsuario.getIdUsuarioLogueadoTipoPlataforma());
    datosSolicitudRecepcion.setFechaVencimiento(fechaAhora); // PAra setear directo
                                                             // ObjetoRegistrarSolicitudServicio

    // DATOS COMPLEMENTARIOS
    TbPredio tbPredio = tbSuministro.getTbPredio();
    TbPredioDireccion tbPredioDireccion = tbPredio.getTbPredioDireccion();

    datosComplementariosSolicitanteRepresentante.setDir(tbSuministro.getDireccionPredio());
    datosComplementariosSolicitanteRepresentante.setEstablecimiento("");
    datosComplementariosSolicitanteRepresentante.setDist(tbSuministro.getIdDistrito());
    datosComplementariosSolicitanteRepresentante.setProv(tbSuministro.getIdProvincia());
    datosComplementariosSolicitanteRepresentante
        .setTipoComp(Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal());
    datosComplementariosSolicitanteRepresentante.setLote(tbPredioDireccion.getLote());
    datosComplementariosSolicitanteRepresentante.setMzn(tbPredioDireccion.getManzana());
    datosComplementariosSolicitanteRepresentante.setNumMun(tbPredioDireccion.getNumero());
    datosComplementariosSolicitanteRepresentante
        .setNumVia(tbPredioDireccion.getTbVia().getNumVia());
    datosComplementariosSolicitanteRepresentante
        .setNumZona(tbPredioDireccion.getTbZona().getNumZona());
    datosComplementariosSolicitanteRepresentante.setRef(tbPredioDireccion.getReferencia());

    DatosComplementarios datosComplementariosSolicitante = new DatosComplementarios();
    DatosComplementarios datosComplementariosRepresentante = new DatosComplementarios();
    if (Parametro.IdTipoSolicitanteReclamo_REPRESENTANTE_LEGAL.getVal()
        .equals(idTipoSolicitanteImpugnacionT)) {

      List<TbSuministroTitular> listaTitular =
          new ArrayList<TbSuministroTitular>(tbSuministro.getTbSuministroTitularCollection());
      TbSuministroTitular tbSuministroTitular = null;
      for (TbSuministroTitular tbSuministroTitularAux : listaTitular) {
        if (Boolean.TRUE.equals(tbSuministroTitularAux.getHabilitado()) && tbSuministroTitularAux
            .getIdTipoResponsableT().equals(Parametro.IdTipoResponsableT_PROPIETARIO.getVal())) {
          tbSuministroTitular = tbSuministroTitularAux;
        }
      }
      TbCliente tbCliente = tbSuministroTitular.getTbCliente();
      datosComplementariosSolicitante.setTipoDoc(tbCliente.getTbClientePK().getIdTipoDocumentoT());
      datosComplementariosSolicitante.setCodigo(tbCliente.getTbClientePK().getIdCliente());
      datosComplementariosSolicitante.setNombre(tbCliente.getNombreCliente());
      datosComplementariosSolicitante.setApePat(tbCliente.getApellidoPaterno() == null ? ""
          : tbCliente.getApellidoPaterno().trim().toUpperCase());
      datosComplementariosSolicitante.setApeMat(tbCliente.getApellidoMaterno() == null ? ""
          : tbCliente.getApellidoMaterno().trim().toUpperCase());
      // datosComplementariosSolicitante.setEmail(tbCliente.getEmailCliente() == null ?
      // datosComplementariosSolicitanteRepresentante.getEmail() :
      // tbCliente.getEmailCliente().trim());
      datosComplementariosSolicitante.setEmail(tbCliente.getEmailCliente() == null ? ""
          : datosComplementariosSolicitanteRepresentante.getEmail().trim());
      datosComplementariosSolicitante.setTelcel(
          tbCliente.getCelularCliente() == null ? "" : tbCliente.getCelularCliente().trim());
      datosComplementariosSolicitante.setTelfijo(
          tbCliente.getTelefonoCliente() == null ? "" : tbCliente.getTelefonoCliente().trim());

      datosComplementariosSolicitante.setDir(tbSuministro.getDireccionPredio());
      datosComplementariosSolicitante.setEstablecimiento("");
      datosComplementariosSolicitante.setDist(tbSuministro.getIdDistrito());
      datosComplementariosSolicitante.setProv(tbSuministro.getIdProvincia());
      datosComplementariosSolicitante
          .setTipoComp(Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal());
      datosComplementariosSolicitante.setLote(tbPredioDireccion.getLote());
      datosComplementariosSolicitante.setMzn(tbPredioDireccion.getManzana());
      datosComplementariosSolicitante.setNumMun(tbPredioDireccion.getNumero());
      datosComplementariosSolicitante.setNumVia(tbPredioDireccion.getTbVia().getNumVia());
      datosComplementariosSolicitante.setNumZona(tbPredioDireccion.getTbZona().getNumZona());
      datosComplementariosSolicitante.setRef(tbPredioDireccion.getReferencia());

      datosComplementariosRepresentante = datosComplementariosSolicitanteRepresentante;
      datosComplementariosRepresentante
          .setTipoComp(Parametro.IdTipoComplementoSolicitudT_REPRESENTANTE.getVal());
      datosSolicitudRecepcion.setDatosComplementariosSolicitante(datosComplementariosSolicitante);
      datosSolicitudRecepcion
          .setDatosComplementariosRepresentante(datosComplementariosRepresentante);
    } else {
      datosComplementariosSolicitante = datosComplementariosSolicitanteRepresentante;
      datosComplementariosRepresentante = null;
      datosSolicitudRecepcion
          .setDatosComplementariosSolicitante(datosComplementariosSolicitanteRepresentante);
      datosSolicitudRecepcion
          .setDatosComplementariosRepresentante(datosComplementariosRepresentante);
    }

    DatosComplementarios datosComplementariosPredio = new DatosComplementarios();
    datosComplementariosPredio.setNombre("");
    datosComplementariosPredio.setApePat("");
    datosComplementariosPredio.setApeMat("");
    datosComplementariosPredio.setEstablecimiento("");
    datosComplementariosPredio.setCodigo(datosComplementariosSolicitante.getCodigo());
    datosComplementariosPredio.setDir(tbSuministro.getDireccionPredio());
    datosComplementariosPredio.setDist(tbSuministro.getIdDistrito());
    datosComplementariosPredio.setProv(tbSuministro.getIdProvincia());
    datosComplementariosPredio.setTipoComp(Parametro.IdTipoComplementoSolicitudT_PREDIO.getVal());
    datosComplementariosPredio.setTipoDoc(datosComplementariosSolicitante.getTipoDoc());
    datosComplementariosPredio.setLote(tbPredioDireccion.getLote());
    datosComplementariosPredio.setMzn(tbPredioDireccion.getManzana());
    datosComplementariosPredio.setNumMun(tbPredioDireccion.getNumero());
    datosComplementariosPredio.setNumVia(tbPredioDireccion.getTbVia().getNumVia());
    datosComplementariosPredio.setNumZona(tbPredioDireccion.getTbZona().getNumZona());
    datosComplementariosPredio.setTelcel(datosComplementariosSolicitante.getTelcel());
    datosComplementariosPredio.setTelfijo(datosComplementariosSolicitante.getTelfijo());
    datosComplementariosPredio.setEmail(datosComplementariosSolicitante.getEmail());
    datosComplementariosPredio.setRef(datosComplementariosSolicitante.getRef());
    datosSolicitudRecepcion.setDatosComplementariosPredio(datosComplementariosPredio);

    // SERVICIOS
    ArrayList<ServicioSolicitado> listaServicios = new ArrayList<ServicioSolicitado>();
    ServicioSolicitado servicioSolicitado = new ServicioSolicitado();
    servicioSolicitado.setNumServicio(Parametro.SERVICIO_SolicitudImpugnacion.getInt());
    servicioSolicitado.setCantidad(1);
    servicioSolicitado.setCosto(BigDecimal.ZERO);
    listaServicios.add(servicioSolicitado);
    datosSolicitudRecepcion.setListaServicios(listaServicios);

    // SERVICIO RECLAMO (SE GUARADARA -> TABLA)
    TbSolicitudServicioImpugnacion tbSolicitudServicioImpugnacion =
        new TbSolicitudServicioImpugnacion();
    tbSolicitudServicioImpugnacion.setTbSuministro(tbSuministro);
    // CAMPOS PARA EL TITULAR
    tbSolicitudServicioImpugnacion
        .setIdTipoDocumentoTitularT(datosSolicitudImpugnacion.getIdTipoDocumentoTitularT());
    tbSolicitudServicioImpugnacion.setIdTitular(datosSolicitudImpugnacion.getIdTitular());
    tbSolicitudServicioImpugnacion.setNombreTitular(datosSolicitudImpugnacion.getNombreTitular());
    tbSolicitudServicioImpugnacion
        .setApellidoPaternoTitular(datosSolicitudImpugnacion.getApellidoPaternoTitular());
    tbSolicitudServicioImpugnacion
        .setApellidoMaternoTitular(datosSolicitudImpugnacion.getApellidoMaternoTitular());

    tbSolicitudServicioImpugnacion
        .setNombreCompletoTitular(datosSolicitudImpugnacion.getNombreCompletoTitular());
    tbSolicitudServicioImpugnacion.setIdProvincia(tbSuministro.getIdProvincia());
    tbSolicitudServicioImpugnacion.setIdDistrito(tbSuministro.getIdDistrito());
    tbSolicitudServicioImpugnacion.setDireccionPredio(tbSuministro.getDireccionPredio());
    tbSolicitudServicioImpugnacion.setFechaRegistro(fechaAhora);
    tbSolicitudServicioImpugnacion
        .setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_NO_CONFIRMADO.getVal());
    tbSolicitudServicioImpugnacion
        .setIdUsuarioRegistro(servicioUsuario.getIdUsuarioLogueadoTipoPlataforma());
    tbSolicitudServicioImpugnacion.setIdTipoSolicitanteImpugnacionT(idTipoSolicitanteImpugnacionT);
    tbSolicitudServicioImpugnacion
        .setIdTipoDocumentoSolicitanteT(datosComplementariosSolicitante.getTipoDoc());
    tbSolicitudServicioImpugnacion.setIdSolicitante(datosComplementariosSolicitante.getCodigo());
    tbSolicitudServicioImpugnacion
        .setDigitoVerificadorSolicitante(datosSolicitudImpugnacion.getDigitoVerificador());
    tbSolicitudServicioImpugnacion
        .setNombreSolicitante(datosComplementariosSolicitante.getNombre());
    tbSolicitudServicioImpugnacion
        .setApellidoPaternoSolicitante(datosComplementariosSolicitante.getApePat());
    tbSolicitudServicioImpugnacion
        .setApellidoMaternoSolicitante(datosComplementariosSolicitante.getApeMat());
    tbSolicitudServicioImpugnacion.setNombreCompletoSolicitante(
        Funciones.getNombreCompletoApellidosNombre(datosComplementariosSolicitante.getNombre(),
            datosComplementariosSolicitante.getApePat(),
            datosComplementariosSolicitante.getApeMat()));
    tbSolicitudServicioImpugnacion
        .setDireccionSolicitante(datosComplementariosSolicitante.getDir());
    tbSolicitudServicioImpugnacion
        .setTelefonoCelularSolicitante(datosComplementariosSolicitante.getTelcel());
    tbSolicitudServicioImpugnacion.setEmailSolicitante(datosComplementariosSolicitante.getEmail());

    if (datosComplementariosRepresentante != null) {
      tbSolicitudServicioImpugnacion
          .setIdTipoDocumentoRepresentanteT(datosComplementariosRepresentante.getTipoDoc());
      tbSolicitudServicioImpugnacion
          .setIdRepresentante(datosComplementariosRepresentante.getCodigo());
      tbSolicitudServicioImpugnacion.setDigitoVerificadorSolicitante(null);
      tbSolicitudServicioImpugnacion
          .setDigitoVerificadorRepresentante(datosSolicitudImpugnacion.getDigitoVerificador());
      tbSolicitudServicioImpugnacion
          .setNombreRepresentante(datosComplementariosRepresentante.getNombre());
      tbSolicitudServicioImpugnacion
          .setApellidoPaternoRepresentante(datosComplementariosRepresentante.getApePat());
      tbSolicitudServicioImpugnacion
          .setApellidoMaternoRepresentante(datosComplementariosRepresentante.getApeMat());
      tbSolicitudServicioImpugnacion.setNombreCompletoRepresentante(
          Funciones.getNombreCompleto(datosComplementariosRepresentante.getNombre(),
              datosComplementariosRepresentante.getApePat(),
              datosComplementariosRepresentante.getApeMat()));
      tbSolicitudServicioImpugnacion
          .setDireccionRepresentante(datosComplementariosRepresentante.getDir());
      tbSolicitudServicioImpugnacion
          .setTelefonoCelularRepresentante(datosComplementariosRepresentante.getTelcel());
      tbSolicitudServicioImpugnacion
          .setEmailRepresentante(datosComplementariosRepresentante.getEmail());
    }

    tbSolicitudServicioImpugnacion
        .setIdTipoFiliacionT(datosSolicitudImpugnacion.getIdTipoFiliacionT());
    tbSolicitudServicioImpugnacion.setFiliacionOtro(datosSolicitudImpugnacion.getFiliciacionOtro());
    tbSolicitudServicioImpugnacion
        .setIdCorrCategoria(datosSolicitudImpugnacion.getIdCorrCategoria());
    /* DATOS DEL RECLAMO */
    // tb_reclamo
    tbSolicitudServicioImpugnacion.setIdCorrReclamo(datosSolicitudImpugnacion.getIdCorrReclamo());
    tbSolicitudServicioImpugnacion.setIdCorrRecursoReconsideracion(
        datosSolicitudImpugnacion.getIdCorrRecursoReconsideracion());
    tbSolicitudServicioImpugnacion.setIdTipoDocumentoNegociacionUltima(
        datosSolicitudImpugnacion.getIdTipoDocumentoNegociacionUltima());
    tbSolicitudServicioImpugnacion
        .setIdCorrNegociacionUltima(datosSolicitudImpugnacion.getIdCorrNegociacionUltima());
    tbSolicitudServicioImpugnacion.setIdCorrReclamoResolucionUltima(
        datosSolicitudImpugnacion.getIdCorrReclamoResolucionUltima());
    // tbSolicitudServicioImpugnacion.setFechaResolucionUltima(datosSolicitudImpugnacion.getFechaResolucionUltima());
    tbSolicitudServicioImpugnacion
        .setFechaResolucionUltima(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS")
            .parse(datosSolicitudImpugnacion.getFechaResolucionUltima()));
    tbSolicitudServicioImpugnacion
        .setMensajeResolucionUltima(datosSolicitudImpugnacion.getMensajeResolucionUltima());
    tbSolicitudServicioImpugnacion
        .setIdCorrTipoReclamoProblema(datosSolicitudImpugnacion.getIdCorrTipoReclamoProblema());
    tbSolicitudServicioImpugnacion
        .setFundamentoImpugnacion(datosSolicitudImpugnacion.getFundamentoImpugnacion());
    tbSolicitudServicioImpugnacion
        .setFlagSolicitaInspeccion(datosSolicitudImpugnacion.getFlagSolicitaInspeccion());
    tbSolicitudServicioImpugnacion.setFlagUsuarioSolicitaContrastacion(
        datosSolicitudImpugnacion.getFlagUsuarioSolicitaContrastacion());
    // tbSolicitudServicioImpugnacion.setFlagEpsEntregaCartilla(Boolean.FALSE);
    // tbSolicitudServicioImpugnacion.setFlagPredioFactibleDeuda(null);
    // tbSolicitudServicioImpugnacion.setIdTipoFrecuenciaServicioT(null);
    // tbSolicitudServicioImpugnacion.setIdTipoContinuidadServicioT(null);
    // tb_reclamo_solicitante
    tbSolicitudServicioImpugnacion.setProvincia(tbPredioDireccion.getIdProvincia());
    tbSolicitudServicioImpugnacion.setDistrito(tbPredioDireccion.getIdDistrito());
    tbSolicitudServicioImpugnacion.setNumZona(tbPredioDireccion.getTbZona().getNumZona());
    tbSolicitudServicioImpugnacion.setZona(ServicioListas
        .obtenerTbObjetoTipo(servicioListas.getListaTipoZonas(),
            tbPredioDireccion.getTbZona().getIdTipoZonaT())
        .getAbreviatura() + " " + tbPredioDireccion.getTbZona().getDescripcionZona());
    tbSolicitudServicioImpugnacion.setNumVia(tbPredioDireccion.getTbVia().getNumVia());
    tbSolicitudServicioImpugnacion.setVia(ServicioListas
        .obtenerTbObjetoTipo(servicioListas.getListaTipoVia(),
            tbPredioDireccion.getTbVia().getIdTipoViaT())
        .getAbreviatura() + " " + tbPredioDireccion.getTbVia().getDescripcionVia());
    tbSolicitudServicioImpugnacion.setManzana(tbPredioDireccion.getManzana());
    tbSolicitudServicioImpugnacion.setLote(tbPredioDireccion.getLote());
    tbSolicitudServicioImpugnacion.setNumero(tbPredioDireccion.getNumero());
    tbSolicitudServicioImpugnacion.setTitularSuministro(
        Parametro.getTipoDocumento(datosSolicitudImpugnacion.getIdTipoDocumentoTitularT())
            .getDescripcion() + " " + datosSolicitudImpugnacion.getIdTitular() + " "
            + datosSolicitudImpugnacion.getNombreCompletoTitular());
    // tb_reclamo_medidor_pc
    tbSolicitudServicioImpugnacion.setIdMedidor(null); // datosSolicitudImpugnacion.getIdMedidor()
    // ==================
    tbSolicitudServicioImpugnacion.setNumRecibos(datosSolicitudImpugnacion.getNumRecibos());
    tbSolicitudServicioImpugnacion
        .setMontoTotalRecibos(datosSolicitudImpugnacion.getMontoTotalRecibos());
    tbSolicitudServicioImpugnacion
        .setNumDocumentosAdjuntos(datosSolicitudImpugnacion.getNumDocumentosAdjuntos());
    tbSolicitudServicioImpugnacion.setObservacion(observacion);
    tbSolicitudServicioImpugnacion
        .setFlagAceptaNotificadoEmail(datosSolicitudImpugnacion.getFlagAceptaNotificadoEmail());
    tbSolicitudServicioImpugnacion
        .setTokenConfirmacion(sisgeco.seguridad.helper.Funciones.generaTokenAleatorio());
    tbSolicitudServicioImpugnacion.setFlagConfirmado(Boolean.FALSE);

    Collection<TbSolicitudServicioImpugnacionDocumentosAdjuntos> tbSolicitudServicioImpugnacionDocumentosAdjuntosCollection;
    List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos =
        datosSolicitudImpugnacion.getListaDocumentosAdjuntos();
    if (!listaDocumentosAdjuntos.isEmpty()) {
      tbSolicitudServicioImpugnacionDocumentosAdjuntosCollection =
          new ArrayList<TbSolicitudServicioImpugnacionDocumentosAdjuntos>();
      for (DatosDocumentosAdjuntos datosDocumentosAdjuntos : listaDocumentosAdjuntos) {
        TbSolicitudServicioImpugnacionDocumentosAdjuntos tbSolicitudServicioImpugnacionDocumentosAdjuntos =
            new TbSolicitudServicioImpugnacionDocumentosAdjuntos();
        tbSolicitudServicioImpugnacionDocumentosAdjuntos
            .setTbSolicitudServicioImpugnacion(tbSolicitudServicioImpugnacion);
        tbSolicitudServicioImpugnacionDocumentosAdjuntos.setTbSuministro(tbSuministro);
        tbSolicitudServicioImpugnacionDocumentosAdjuntos
            .setIdTipoDocumentoAdjuntoT(datosDocumentosAdjuntos.getIdTipoDocumentoAdjuntoT());
        tbSolicitudServicioImpugnacionDocumentosAdjuntos.setDesTipoDocumentoAdjuntoT(
            ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaTipoDocumentosAdjuntos(),
                datosDocumentosAdjuntos.getIdTipoDocumentoAdjuntoT()));
        tbSolicitudServicioImpugnacionDocumentosAdjuntos.setUrl(datosDocumentosAdjuntos.getUrl());
        tbSolicitudServicioImpugnacionDocumentosAdjuntos
            .setNombreArchivo(datosDocumentosAdjuntos.getNombreArchivo());
        tbSolicitudServicioImpugnacionDocumentosAdjuntos
            .setContentType(datosDocumentosAdjuntos.getContentType());
        tbSolicitudServicioImpugnacionDocumentosAdjuntos
            .setExtension(datosDocumentosAdjuntos.getExtension());
        tbSolicitudServicioImpugnacionDocumentosAdjuntos
            .setTbSolicitudServicioImpugnacion(tbSolicitudServicioImpugnacion);
        tbSolicitudServicioImpugnacionDocumentosAdjuntosCollection
            .add(tbSolicitudServicioImpugnacionDocumentosAdjuntos);
      }
      datosSolicitudRecepcion.setTbSolicitudServicioImpugnacionDocumentosAdjuntosCollection(
          (ArrayList<TbSolicitudServicioImpugnacionDocumentosAdjuntos>) tbSolicitudServicioImpugnacionDocumentosAdjuntosCollection);
    }
    // String breveDescripcionImpugnacion="";
    Collection<TbSolicitudServicioImpugnacionRecibos> tbSolicitudServicioImpugnacionRecibosCollection;
    List<Long> listaRecibos = datosSolicitudImpugnacion.getListaRecibos();
    if (!listaRecibos.isEmpty()) {
      tbSolicitudServicioImpugnacionRecibosCollection =
          new ArrayList<TbSolicitudServicioImpugnacionRecibos>();
      for (Long idRecibo : listaRecibos) {
        TbSolicitudServicioImpugnacionRecibos tbSolicitudServicioImpugnacionRecibos =
            new TbSolicitudServicioImpugnacionRecibos();
        tbSolicitudServicioImpugnacionRecibos
            .setTbSolicitudServicioImpugnacion(tbSolicitudServicioImpugnacion);
        // tbSolicitudServicioImpugnacionRecibos.setTbSolicitudServicio(tbSolicitudServicio);
        tbSolicitudServicioImpugnacionRecibos.setTbSuministro(tbSuministro);
        TbReciboFacturacion tbReciboFacturacion = delegateMAC.buscarReciboFacturacion(idRecibo);
        tbSolicitudServicioImpugnacionRecibos
            .setIdTipoReciboT(Parametro.idTipoReciboSolicitudConvenioT_RECIBO_FACTURACION.getVal()); // =
                                                                                                     // que
                                                                                                     // solicitud
                                                                                                     // de
                                                                                                     // convenio
        tbSolicitudServicioImpugnacionRecibos.setDesTipoReciboT("RECIBO FACTURACION");
        tbSolicitudServicioImpugnacionRecibos.setIdCorrRecibo(idRecibo);
        String codigoRecibo =
            (tbReciboFacturacion.getReccolSerie() + "-" + tbReciboFacturacion.getReccolCodigo()
                + "-" + tbReciboFacturacion.getReccolVerificacion());
        tbSolicitudServicioImpugnacionRecibos.setCodigoRecibo(codigoRecibo);
        tbSolicitudServicioImpugnacionRecibos
            .setIdEstadoReciboT(String.valueOf(tbReciboFacturacion.getIdEstadoReciboT()));
        tbSolicitudServicioImpugnacionRecibos.setDesEstadoReciboT(
            Parametro.getEstadoPagoRF(tbReciboFacturacion.getIdEstadoReciboT()).getDescripcion());
        tbSolicitudServicioImpugnacionRecibos
            .setFechaEmision(tbReciboFacturacion.getFechaEmision());
        tbSolicitudServicioImpugnacionRecibos
            .setAnioFacturacion(tbReciboFacturacion.getAnioFacturacion());
        tbSolicitudServicioImpugnacionRecibos
            .setMesFacturacion(tbReciboFacturacion.getMesFacturacion());
        tbSolicitudServicioImpugnacionRecibos.setMonto(tbReciboFacturacion.getTotalPendiente());
        tbSolicitudServicioImpugnacionRecibos.setVolumen(tbReciboFacturacion.getVolumenAgua());
        tbSolicitudServicioImpugnacionRecibos
            .setTbSolicitudServicioImpugnacion(tbSolicitudServicioImpugnacion);
        tbSolicitudServicioImpugnacionRecibosCollection.add(tbSolicitudServicioImpugnacionRecibos);
        // breveDescripcionImpugnacion+= "Recibo: " + codigoRecibo + " del Periodo " +
        // (tbReciboFacturacion.getAnioFacturacion()+"/"+ String.format("%02d",
        // tbReciboFacturacion.getMesFacturacion())) + " con Monto: " +
        // tbReciboFacturacion.getTotalPendiente() + " y Volumen Facturado: " +
        // tbReciboFacturacion.getVolumenAgua() + " m3; ";
      }
      datosSolicitudRecepcion.setTbSolicitudServicioImpugnacionRecibosCollection(
          (ArrayList<TbSolicitudServicioImpugnacionRecibos>) tbSolicitudServicioImpugnacionRecibosCollection);
      // tbSolicitudServicioImpugnacion.setBreveDescripcionImpugnacion(breveDescripcionImpugnacion.substring(0,
      // breveDescripcionImpugnacion.length()-2));
    }
    datosSolicitudRecepcion.setTbSolicitudServicioImpugnacion(tbSolicitudServicioImpugnacion);

    return datosSolicitudRecepcion;
  }

  // remoto SOLICITUD DE IMPUGNACION confirmarSolicitudReclamo
  public String confirmarSolicitudImpugnacion(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String tokenConfirmacion = Util_Request.getString(request, "tokenConfirmacion");
      DataSolicitudImpugnacion respuestaDataSisgeco =
          delegateMAC.confirmarSolicitudImpugnacion(tokenConfirmacion);
      respuesta.setData(JSONSerializer.toJSON(respuestaDataSisgeco).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("CONFIRMACIÓN SATISFACTORIA");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("confirmarSolicitudImpugnacion.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarTasasMunicipalesByProvinciaDistrito.htm")
  public @ResponseBody String buscarTasasMunicipalesByProvinciaDistrito(ModelMap modelo,
      HttpServletRequest request) throws Exception {
    int idProvincia = Util_Request.getInt(request, "idProvi");
    int idDistrito = Util_Request.getInt(request, "idDistri");
    List<mac_TableBeanBinding_TasasMunicipales> listaTasasMunicipales;
    TO_Respuesta respuesta = new TO_Respuesta();

    try {
      listaTasasMunicipales =
          delegateMAC.buscarTasasMunicipalesByProvinciaDistrito(idProvincia, idDistrito);
      if (listaTasasMunicipales != null) {
        if (listaTasasMunicipales.isEmpty()) {
          respuesta.setMensaje("PROVINCIA DISTRITO NO TIENE TASA(S) MUNICIPAL(ES) REGISTRADA(S)");
        } else {
          respuesta
              .setMensaje(listaTasasMunicipales.size() + " TASA(S) MUNICIPAL(ES) ENCONTRADA(S)");
        }
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setData(JSONSerializer.toJSON(listaTasasMunicipales).toString());
      } else {
        respuesta.setMensaje("ERROR: TASAS MUNICIPALES NO ENCONTRADAS ");
        respuesta.setId(TO_Respuesta.FRACASO);
      }
    } catch (NoResultException e) {
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
    } catch (Exception ex) {
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn("buscarTasasMunicipalesByProvinciaDistrito.htm --------", ex.toString());
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "guardarTbTasaMunicipal.htm")
  public @ResponseBody String guardarTbTasaMunicipal(ModelMap model, HttpServletRequest request) {
    String msg;
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Integer idProvincia = Util_Request.getInt(request, "idProvincia");
      Integer idDistrito = Util_Request.getInt(request, "idDistrito");
      Long idCorrTasaMunicipal = Util_Request.getLong(request, "idCorrTasaMunicipal");
      String descripcion = Util_Request.getString(request, "descripcion");
      BigDecimal precio = Util_Request.getBigDecimal(request, "precio");
      Boolean isUpdate = Util_Request.getBoolean(request, "isUpdate");
      Boolean flagHabilitado = Util_Request.getBoolean(request, "flagHabilitado");
      String cambios = "";
      Boolean hayCambios = false;
      TbTasaMunicipal tbTasaMunicipal;
      TbTasaMunicipalHistorico tbTasaMunicipalHistorico;
      if (isUpdate) {
        tbTasaMunicipal = delegateMAC.buscarTasaMunicipalById(idCorrTasaMunicipal);
        if (tbTasaMunicipal == null) {
          msg = "TASA MUNICIPAL NO SE ENCUENTRA REGISTRADA";
          respuesta.setMensaje(msg);
          respuesta.setId(TO_Respuesta.FRACASO);
        } else {
          tbTasaMunicipalHistorico = new TbTasaMunicipalHistorico();
          tbTasaMunicipal.setIdCorrTasaMunicipal(idCorrTasaMunicipal);
          tbTasaMunicipal.setIdProvincia(idProvincia);
          tbTasaMunicipal.setIdDistrito(idDistrito);

          tbTasaMunicipalHistorico.setIdCorrTasaMunicipal(tbTasaMunicipal);
          tbTasaMunicipalHistorico.setNombreAnterior(tbTasaMunicipal.getDescripcion());
          tbTasaMunicipalHistorico.setNombreNuevo(descripcion);

          if (!descripcion.equalsIgnoreCase(tbTasaMunicipal.getDescripcion())) {
            cambios = cambios + "SE CAMBIÓ NOMBRE DE " + tbTasaMunicipal.getDescripcion() + " A "
                + descripcion + ". ";
            tbTasaMunicipal.setDescripcion(descripcion);
            hayCambios = true;
          }
          tbTasaMunicipalHistorico.setPrecioAnterior(tbTasaMunicipal.getPrecio());
          tbTasaMunicipalHistorico.setPrecioNuevo(precio);
          if (!(precio.compareTo(tbTasaMunicipal.getPrecio()) == 0)) {
            cambios = cambios + "SE CAMBIÓ PRECIO DE " + tbTasaMunicipal.getPrecio() + " A "
                + precio + ". ";
            tbTasaMunicipal.setPrecio(precio);
            hayCambios = true;
          }
          tbTasaMunicipalHistorico.setFlagHabilitadoAnterior(tbTasaMunicipal.getFlagHabilitado());
          tbTasaMunicipalHistorico.setFlagHabilitadoNuevo(flagHabilitado);
          if (flagHabilitado != tbTasaMunicipal.getFlagHabilitado()) {
            cambios = cambios + "SE CAMBIÓ ESTADO DE "
                + (tbTasaMunicipal.getFlagHabilitado() ? "HABILITADO" : "DESHABILITADO") + " A "
                + (flagHabilitado ? "HABILITADO" : "DESHABILITADO") + ". ";
            if (!flagHabilitado) {
              tbTasaMunicipal.setIdUsuarioBaja(servicioUsuario.getDniUsuario());
              tbTasaMunicipal.setFechaBaja(new Fecha().getDate());
              tbTasaMunicipal.setMotivoBaja("POR SISTEMA");
              tbTasaMunicipalHistorico.setMotivoBaja("POR SISTEMA");
            }
            tbTasaMunicipal.setFlagHabilitado(flagHabilitado);
            hayCambios = true;
          }
          tbTasaMunicipalHistorico.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
          tbTasaMunicipalHistorico.setFechaRegistro(new Fecha().getDate());
          tbTasaMunicipalHistorico.setCambios(cambios);
          if (hayCambios) {
            delegateMAC.guardarTasaMunicipal(tbTasaMunicipal, tbTasaMunicipalHistorico);
            msg = "SE GUARD&Oacute; SATISFACTORIAMENTE";
            respuesta.setMensaje(msg);
            respuesta.setData("" + tbTasaMunicipal.getIdCorrTasaMunicipal());
            respuesta.setId(TO_Respuesta.EXITO);
          } else {
            msg = "NO SE DETECTARON CAMBIOS";
            respuesta.setMensaje(msg);
            respuesta.setData("");
            respuesta.setId(TO_Respuesta.FRACASO);
          }
        }
      } else {
        tbTasaMunicipal = new TbTasaMunicipal();
        tbTasaMunicipal.setIdProvincia(idProvincia);
        tbTasaMunicipal.setIdDistrito(idDistrito);
        tbTasaMunicipal.setDescripcion(descripcion);
        tbTasaMunicipal.setPrecio(precio);
        tbTasaMunicipal.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
        tbTasaMunicipal.setFechaRegistro(new Fecha().getDate());
        tbTasaMunicipal.setFlagHabilitado(true);
        delegateMAC.guardarTasaMunicipal(tbTasaMunicipal, null);
        msg = "SE GUARD&Oacute; SATISFACTORIAMENTE";
        respuesta.setMensaje(msg);
        respuesta.setData("" + tbTasaMunicipal.getIdCorrTasaMunicipal());
        respuesta.setId(TO_Respuesta.EXITO);
      }
    } catch (Exception ex) {
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn("guardarTbTasaMunicipal.htm --------", ex);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }
  // =======HERRAMIENTA SOLICITUD DE IMPUGNACIONSolicitudImpugnac

  @RequestMapping(value = "buscarSolicitudImpugnacion.htm")
  public @ResponseBody String buscarSolicitudImpugnacion(ModelMap modelo,
      HttpServletRequest request) throws Exception {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Integer idProvincia = Util_Request.getInt(request, "idProvincia");
      Integer idDistrito = Util_Request.getInt(request, "idDistrito");
      String idEstadoAtencion = Util_Request.getString(request, "idEstadoAtencion");

      List<mac_TableBeanBinding_Solicitud_Impugnacion> listaSolicitudImpugnacion;
      listaSolicitudImpugnacion =
          delegateMAC.buscarSolicitudImpugnacion(idProvincia, idDistrito, idEstadoAtencion);
      if (listaSolicitudImpugnacion != null && !listaSolicitudImpugnacion.isEmpty()) {
        JsonConfig x = new JsonConfig();
        JSON_Util.registrarValorPorDefecto(x, Long.class, "");
        respuesta.setMensaje(
            listaSolicitudImpugnacion.size() + " SOLICITUD(ES) DE IMPUGNACION(ES) ENCONTRADA(S)");
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setData(JSONSerializer.toJSON(listaSolicitudImpugnacion, x).toString());
      } else {
        respuesta.setMensaje("PROVINCIA Y DISTRITO NO TIENE SOLICITUDES DE IMPUGNACION");
        respuesta.setId(TO_Respuesta.FRACASO);
      }
    } catch (Exception ex) {
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn("buscarSolicitudImpugnacion.htm --------", ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "buscarDetalleSolicitudImpugnacion.htm")
  public @ResponseBody String buscarDetalleSolicitudImpugnacion(ModelMap modelo,
      HttpServletRequest request) throws Exception {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
      // Date hora1 = Calendar.getInstance().getTime(); System.out.println("TIEMPO_1: " + hora1);
      TbSolicitudServicioReclamo tbSolicitudServicioReclamo =
          delegateMAC.buscarSolicitudServicioReclamo(numSolicitud);
      // Date hora2 = Calendar.getInstance().getTime(); System.out.println("TIEMPO_2: " + hora2);
      // long diferencia1 = Fecha.getDiff(hora2, hora1, Fecha.CHAR_SECOND);
      // System.out.println("DIFERECIA_1=====> " + diferencia1);
      TbTipoReclamoProblema tbTipoReclamoProblema =
          tbSolicitudServicioReclamo.getIdCorrTipoReclamoProblema() == null ? null
              : delegateReclamos.buscarTipoReclamoProblema(
                  tbSolicitudServicioReclamo.getIdCorrTipoReclamoProblema());
      SolicitudServicio solicitudServicioImpugnacion = new SolicitudServicio();
      solicitudServicioImpugnacion.setNumSolicitud(numSolicitud);
      solicitudServicioImpugnacion.setFecha(Fecha.cambiarFormatoInmediato(
          tbSolicitudServicioReclamo.getFechaRegistro(), Fecha.DATE_FORMAT_NOW_2));
      solicitudServicioImpugnacion.setNombreCompletoTitular(
          Parametro.getTipoDocumento(tbSolicitudServicioReclamo.getIdTipoDocumentoTitularT())
              .getDescripcion() + " - " + tbSolicitudServicioReclamo.getIdTitular() + " - "
              + tbSolicitudServicioReclamo.getNombreCompletoTitular());
      solicitudServicioImpugnacion.setDesTipoSolicitanteReclamo(Parametro
          .getTipoSolicitanteReclamo(tbSolicitudServicioReclamo.getIdTipoSolicitanteReclamoT())
          .getDescripcion());
      solicitudServicioImpugnacion
          .setNumInscripcion(tbSolicitudServicioReclamo.getTbSuministro().getNumInscripcion());
      solicitudServicioImpugnacion
          .setDireccionPredio(tbSolicitudServicioReclamo.getDireccionPredio());
      solicitudServicioImpugnacion.setTipoReclamoProblema(tbTipoReclamoProblema == null ? ""
          : tbTipoReclamoProblema.getIdCorrTipoReclamoProblema() + " - "
              + tbTipoReclamoProblema.getDescripcion());
      solicitudServicioImpugnacion
          .setFundamentoReclamo(tbSolicitudServicioReclamo.getFundamentoReclamo());
      solicitudServicioImpugnacion.setIdCorrReclamoGenerado(
          tbSolicitudServicioReclamo.getIdCorrReclamoGenerado() == null ? ""
              : tbSolicitudServicioReclamo.getIdCorrReclamoGenerado().toString());
      solicitudServicioImpugnacion.setFechaReclamoGenerado(
          tbSolicitudServicioReclamo.getIdCorrReclamoGenerado() == null ? ""
              : Fecha.cambiarFormatoInmediato(tbSolicitudServicioReclamo.getFechaReclamoGenerado(),
                  Fecha.DATE_FORMAT_NOW_2));
      solicitudServicioImpugnacion.setIdCorrTipoReclamoProblemaFinal(
          tbSolicitudServicioReclamo.getIdCorrReclamoGenerado() == null ? ""
              : String.valueOf(tbSolicitudServicioReclamo.getIdCorrTipoReclamoProblemaFinal()));
      solicitudServicioImpugnacion.setRequiereInspeccionFinal(
          tbSolicitudServicioReclamo.getIdCorrReclamoGenerado() == null ? ""
              : (tbSolicitudServicioReclamo.getFlagSolicitaInspeccionFinal() ? "SI" : "NO"));
      // Date hora4 = Calendar.getInstance().getTime(); System.out.println("TIEMPO_4: " + hora4);
      List<SolicitudServicioRecibos> listaRecibos = new ArrayList<SolicitudServicioRecibos>();
      List<TbSolicitudServicioReclamoRecibos> listaTbSolicitudServicioReclamoRecibos =
          delegateMAC.buscarSolicitudServicioReclamoRecibos(
              tbSolicitudServicioReclamo.getNumSolicitudServicioReclamo());
      if (listaTbSolicitudServicioReclamoRecibos != null
          && !listaTbSolicitudServicioReclamoRecibos.isEmpty()) {
        for (TbSolicitudServicioReclamoRecibos tbSolicitudServicioReclamoRecibos : listaTbSolicitudServicioReclamoRecibos) {
          TbReciboFacturacion reciboFacturacion = delegateMAC
              .buscarReciboFacturacion(tbSolicitudServicioReclamoRecibos.getIdCorrRecibo());
          SolicitudServicioRecibos solicitudServicioRecibos = new SolicitudServicioRecibos();
          solicitudServicioRecibos
              .setCodigoRecibo(tbSolicitudServicioReclamoRecibos.getCodigoRecibo());
          solicitudServicioRecibos
              .setEstadoReciboRegistro(tbSolicitudServicioReclamoRecibos.getDesEstadoReciboT());
          solicitudServicioRecibos.setEstadoReciboActual(
              Parametro.getEstadoPagoRF(reciboFacturacion.getIdEstadoReciboT()).getDescripcion());
          solicitudServicioRecibos.setPeriodo(
              String.format("%02d", tbSolicitudServicioReclamoRecibos.getMesFacturacion()) + "/"
                  + tbSolicitudServicioReclamoRecibos.getAnioFacturacion());
          solicitudServicioRecibos
              .setMonto(tbSolicitudServicioReclamoRecibos.getMonto().toString());
          listaRecibos.add(solicitudServicioRecibos);
        }
      }
      // Date hora5 = Calendar.getInstance().getTime(); System.out.println("TIEMPO_5: " + hora5);
      // long diferencia2 = Fecha.getDiff(hora5, hora4, Fecha.CHAR_SECOND);
      // System.out.println("DIFERECIA_2=====> " + diferencia2);
      List<SolicitudServicioDocumentosAdjuntos> listaDocumentosAdjuntos =
          new ArrayList<SolicitudServicioDocumentosAdjuntos>();
      List<TbSolicitudServicioReclamoDocumentosAdjuntos> listaTbSolicitudServicioReclamoDocumentosAdjuntos =
          delegateMAC.buscarSolicitudServicioReclamoDocumentosAdjuntos(
              tbSolicitudServicioReclamo.getNumSolicitudServicioReclamo());
      if (listaTbSolicitudServicioReclamoRecibos != null
          && !listaTbSolicitudServicioReclamoRecibos.isEmpty()) {
        for (TbSolicitudServicioReclamoDocumentosAdjuntos tbSolicitudServicioReclamoDocumentosAdjuntos : listaTbSolicitudServicioReclamoDocumentosAdjuntos) {
          SolicitudServicioDocumentosAdjuntos solicitudServicioDocumentosAdjuntos =
              new SolicitudServicioDocumentosAdjuntos();
          solicitudServicioDocumentosAdjuntos.setDesTipoDocumentoAdjuntoT(
              tbSolicitudServicioReclamoDocumentosAdjuntos.getDesTipoDocumentoAdjuntoT());
          solicitudServicioDocumentosAdjuntos
              .setNombreArchivo(tbSolicitudServicioReclamoDocumentosAdjuntos.getNombreArchivo());
          solicitudServicioDocumentosAdjuntos
              .setUrl(tbSolicitudServicioReclamoDocumentosAdjuntos.getUrl());
          listaDocumentosAdjuntos.add(solicitudServicioDocumentosAdjuntos);
        }
      }
      // Date hora6 = Calendar.getInstance().getTime(); System.out.println("TIEMPO_6: " + hora6);
      // long diferencia3 = Fecha.getDiff(hora6, hora5, Fecha.CHAR_SECOND);
      // System.out.println("DIFERECIA_3=====> " + diferencia3);
      TO_RecorridoSolicitud recorridoSolicitud = delegateMAC.buscarRecorridoSolicitud(numSolicitud);
      // Date hora7 = Calendar.getInstance().getTime(); System.out.println("TIEMPO_7: " + hora7);
      // long diferencia4 = Fecha.getDiff(hora7, hora6, Fecha.CHAR_SECOND);
      // System.out.println("DIFERECIA_4=====> " + diferencia4);
      List<TO_TbSeguimientoSolicitud> listaSeguimientoSolicitud =
          recorridoSolicitud.getListSeguimientoSolicitud();

      JSONObject jsonObject = new JSONObject();
      jsonObject.put("solicitudServicioImpugnacion", solicitudServicioImpugnacion);
      jsonObject.put("listaRecibos", listaRecibos);
      jsonObject.put("listaDocumentosAdjuntos", listaDocumentosAdjuntos);
      jsonObject.put("listaSeguimientoSolicitud", listaSeguimientoSolicitud);
      // jsonObject.put("listaSeguimientoSolicitud", "");

      respuesta.setMensaje("SE ENCONTRO DETALLE DE LA SOLICITUD Nro " + numSolicitud);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setData(JSONSerializer.toJSON(jsonObject).toString());
    } catch (Exception ex) {
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn("buscarDetalleSolicitudReclamo.htm --------", ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "obtenerServiciosFacturaFromSolicitud.htm")
  public @ResponseBody String obtenerServiciosFacturaFromSolicitud(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    TO_ComprobantePago toComprobantePago;
    try {
      Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
      JSONObject datosSolicitud = new JSONObject();
      datosSolicitud.put("numSolicitud", numSolicitud);
      TO_SolicitudServicioComprobante tossc =
          delegateMAC.buscarSolicitudServicioComprobante(numSolicitud);

      datosSolicitud.put("idTipoDocumentoSol", tossc.getIdTipoDocumentoSolicitante());
      datosSolicitud.put("numDocumentoSol", tossc.getNumDocumentoSolicitante());
      datosSolicitud.put("suministro", tossc.getNumInscripcion());
      datosSolicitud.put("idProvincia", tossc.getIdProvincia());
      datosSolicitud.put("idDistrito", tossc.getIdDistrito());
      TbDistrito tbDistrito =
          servicioListas.buscarDistrito(tossc.getIdProvincia(), tossc.getIdDistrito());
      datosSolicitud.put("descProvincia", tbDistrito.getTbProvincia().getDescripcionProvincia());
      datosSolicitud.put("descDistrito", tbDistrito.getDescripcionDistrito());
      datosSolicitud.put("toServiciosSolicitados",
          JSONSerializer.toJSON(tossc.getListaServiciosSolicitados()).toString());

      toComprobantePago =
          facturacionElectronicaBusiness.obtenerTOComprobantePagoNumSolicitud(numSolicitud);
      if (toComprobantePago != null) {
        if (!(toComprobantePago.getIdEstado() == Parametro.idEstadoReciboFE_ANULADO.getShort()
            && toComprobantePago.getIdEstado() == Parametro.idEstadoReciboFE_ANULADO_SUNAT
                .getShort())) {
          throw new ExceptionAdministrarSolicitudes(
              "SOLICITUD Nro " + numSolicitud + " YA GENERÁ EL COMPROBANTE ELECTRÓNICO "
                  + toComprobantePago.getSerie() + "-" + toComprobantePago.getNumero());
        }
      }
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setData(JSONSerializer.toJSON(datosSolicitud).toString());
      respuesta.setMensaje("SE ENCONTRARON SERVICIOS");
    } catch (ExceptionAdministrarSolicitudes e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  private JsonConfig getJsonConfigObjetoRegistrarEmisionVales() {
    JsonConfig jsonConfig = new JsonConfig();
    jsonConfig.setRootClass(ObjetoRegistrarEmisionVales.class);
    Map<String, Class> classMap = new HashMap<String, Class>();
    classMap.put("toValeGuiaRemision", TO_ValeGuiaRemision.class);
    jsonConfig.setClassMap(classMap);
    return jsonConfig;
  }

  @RequestMapping(value = "obtenerDatosConvenio.htm")
  public @ResponseBody String obtenerDatosConvenio(ModelMap modelo, HttpServletRequest request) {
    // Usa las mismas validaciones que verificarDisponibilidadRefinanciamientoConvenio.htm
    TO_Respuesta respuesta = new TO_Respuesta();
    TO_ConveniosPorSuministro conveniosPorSuministro = null;
    TO_DataConvenio dataConvenio = null;
    Long numConvenio = Util_Request.getLong(request, "numConvenio");
    try {
      // falta lanzar excepcion si ya esta anulado
      // conveniosPorSuministro = delegateMAC.obtenerConveniosPorSuministro(numInscripcion);
      dataConvenio = delegateMAC.obtenerDataConvenioPorConvenio(numConvenio);
      Parametro paramEstadoConvenio =
          Parametro.getEstadoConvenio(dataConvenio.getEstadoConvenio().getId());
      if (paramEstadoConvenio != null) {
        switch (paramEstadoConvenio) {
          case IdEstadoConvenio_ACTIVO:
            break;
          default:
            throw new ExceptionComercial("NO SE PUEDE ANULAR EL FRACCIONAMIENTO Nro " + numConvenio
                + " YA QUE SE ENCUENTRA EN ESTADO: " + paramEstadoConvenio.getDescripcion());
        }
      }
      Parametro paramTipoConvenio =
          Parametro.getTipoConvenio(dataConvenio.getTipoConvenio().getId());
      if (paramTipoConvenio != null) {
        switch (paramTipoConvenio) {
          case IdTipoConvenio_POR_DECRETO_URGENCIA_036_2020:
            break;
          default:
            throw new ExceptionComercial("EL CONVENIO Nro " + numConvenio
                + " NO ES FRACCIONAMIENTO POR DECRETO DE URGENCIA");
        }
      }
      // validando que no tenga ninguna cuota facturada o pagada
      List<TO_Cuota> listaTOCuotas = dataConvenio.getListaCuotas();
      for (TO_Cuota tO_Cuota : listaTOCuotas) {
        if (!tO_Cuota.getEsCuotaInicial()) {
          Parametro paramEstadoCuotas =
              Parametro.getEstadoCuotaConvenio(tO_Cuota.getEstadoCuota().getId());
          if (paramEstadoCuotas != null) {
            switch (paramEstadoCuotas) {
              case IdEstadoCuotaConvenioT_PENDIENTE:
                break;
              default:
                throw new ExceptionComercial("FRACCIONAMIENTO Nro " + numConvenio
                    + " NO SE PUEDE ANULAR PORQUE POSEA CUOTA(S) EN ESTADO: "
                    + paramEstadoCuotas.getDescripcion());
            }
          }
        }
      }
      // validando si tiene notas
      List<TO_RecibosConvenio> listaTORecibosConvenio = dataConvenio.getListaRecibosConvenio();
      for (TO_RecibosConvenio tO_RecibosConvenio : listaTORecibosConvenio) {
        if ((tO_RecibosConvenio.getTipo_recibo()).equals("NOTA")) {
          throw new ExceptionComercial("FRACCIONAMIENTO Nro " + numConvenio
              + " POSEE NOTAS COMUNICARSE CON OFIN PARA SU ELIMINACIÓN");
        }
      }
      Session s = Sesion.getSesionComercial();
      for (TO_RecibosConvenio tO_RecibosConvenio : listaTORecibosConvenio) {
        List<TbConvenioRecibosCargos> listaTbConvenioRecibosCargos =
            tbConvenioRecibosCargosFacadeLocal.buscarTbConvenioRecibosCargosXIdCorrConvDocumento(s,
                tO_RecibosConvenio.getId_corr_convenio_documento().longValue());
        // for (TbConvenioRecibosCargos tbConvenioRecibosCargos:listaTbConvenioRecibosCargos) {
        // if(tbConvenioRecibosCargos.getIdConvenio()!=null){
        // throw new ExceptionComercial("FRACCIONAMIENTO Nro "+numConvenio+" NO SE PUEDE ANULAR
        // PORQUE POSEE CUOTAS DE CONVENIO Nro "+tbConvenioRecibosCargos.getIdConvenio());
        // }
        // }
      }
      JsonConfig x = new JsonConfig();
      JSON_Util.registrarValorPorDefecto(x, Long.class, null); // los valores null no pasen como
                                                               // cero
      respuesta.setData(JSONSerializer.toJSON(dataConvenio, x).toString());
      respuesta.setMensaje("SE HA ENCONTRADO EL FRACCIONAMIENTO Nro " + numConvenio
          + " PARA EL SUMINISTRO " + dataConvenio.getNumInscripcion());
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("obtenerDatosConvenio.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "anularFraccionamiento.htm")
  public @ResponseBody String AnularFraccionamiento(ModelMap modelo, HttpServletRequest request) {
    // Usa las mismas validaciones que verificarDisponibilidadRefinanciamientoConvenio.htm
    TO_Respuesta respuesta = new TO_Respuesta();
    Long numConvenio = Util_Request.getLong(request, "numConvenio");
    String dniUsuarioAnulacion = Util_Request.getString(request, "dni_usuario_anulacion");
    String nombreUsuarioAnulacion = Util_Request.getString(request, "nombre_usuario_anulacion");
    String motivoAnulacion = Util_Request.getString(request, "motivo_anulacion");
    try {
      String mensaje = delegateMAC.anularFraccionamiento(numConvenio, dniUsuarioAnulacion,
          nombreUsuarioAnulacion, motivoAnulacion);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje(mensaje);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("obtenerDatosConvenio.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "registrarIncidencia.htm")
  public @ResponseBody String registrarIncidencia(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Boolean flagIncidenciaRegistradaPorAppGIZ =
          Util_Request.getBoolean(req, "flagIncidenciaRegistradaPorAppGIZ");
      Integer idCorrTipoIncidencia = Util_Request.getInt(req, "idCorrTipoIncidencia");
      String descripcionIncidencia = Util_Request.getStringUpper(req, "descripcionIncidencia");
      Long numSuministro = Util_Request.getLong(req, "numSuministro");
      String idIncidenciaPrioridadT = Util_Request.getString(req, "idIncidenciaPrioridadT");
      Integer diasEstimadoSolucion = Util_Request.getInt(req, "diasEstimadoSolucion");

      Integer idProvincia = Util_Request.getInt(req, "idProvincia");
      Integer idDistrito = Util_Request.getInt(req, "idDistrito");
      String zona = Util_Request.getStringUpper(req, "zona");
      String via = Util_Request.getStringUpper(req, "via");
      String manzana = Util_Request.getStringUpper(req, "manzana");
      String lote = Util_Request.getStringUpper(req, "lote");
      String numero = Util_Request.getStringUpper(req, "numero");
      String referencia = Util_Request.getStringUpper(req, "referencia");

      // para app
      // String idOpcion = Util_Request.getString(req, "idOpcion");
      Double latitud = Util_Request.getDouble(req, "latitud");
      Double longitud = Util_Request.getDouble(req, "longitud");
      String direccionFormateada = Util_Request.getString(req, "direccionFormateada");
      String areaAdministrativaNivel2 = Util_Request.getString(req, "areaAdministrativaNivel2");
      String enlaceGoogleMaps = Util_Request.getString(req, "enlaceGoogleMaps");
      String nombreImagen = Util_Request.getString(req, "nombreImagen");
      String url = Util_Request.getString(req, "url");
      String contentType = Util_Request.getString(req, "contentType");
      String extension = Util_Request.getString(req, "extension");
      if (servicioUsuario.getIdProvinciaUsuario(areaAdministrativaNivel2) == null) {
        throw new ExceptionComercial("No se pudo registrar incidencia porque la localidad de "
            + areaAdministrativaNivel2 + " no es  administrada por EPS GRAU.");
      }
      TbTipoIncidencia tbTipoIncidencia =
          delegateIncidencias.buscarTbTipoIncidencia(idCorrTipoIncidencia);
      // L System.out.println("tbTipoIncidencia: " + tbTipoIncidencia.getDescripcion());
      TbIncidencia tbIncidencia = new TbIncidencia();
      tbIncidencia.setFlagIncidenciaRegistradaPorAppGIZ(flagIncidenciaRegistradaPorAppGIZ);
      tbIncidencia.setTbTipoIncidencia(tbTipoIncidencia);
      tbIncidencia.setDescripcionIncidencia(descripcionIncidencia);
      tbIncidencia.setTbSuministro(numSuministro == null ? null : new TbSuministro(numSuministro));
      tbIncidencia.setFechaIncidencia(
          new Fecha(Calendar.getInstance().getTime(), Fecha.DATE_FORMAT_BD_2).getDate());
      tbIncidencia.setFechaRegistroIncidencia(
          new Fecha(Calendar.getInstance().getTime(), Fecha.DATE_FORMAT_BD_2).getDate());
      // tbIncidencia.setHora(new Fecha(Calendar.getInstance().getTime(),
      // Fecha.DATE_FORMAT_HOUR).getDate());
      tbIncidencia.setIdUsuarioRegistro(serviUsuario.getIdUsuarioLogueadoTipoPlataforma());
      tbIncidencia
          .setNombreCompletoUsuarioRegistro(serviUsuario.getIdUsuarioLogueadoTipoPlataforma());
      tbIncidencia.setIdEstadoIncidenciaT(Parametro.idEstadoProblema_EN_ATENCION.getVal());
      tbIncidencia.setIdTipoPlataformaT(Boolean.TRUE.equals(flagIncidenciaRegistradaPorAppGIZ)
          ? Parametro.idTipoPlataformaT_APP_GIZ.getVal()
          : Parametro.idTipoPlataformaT_SISGECO.getVal());
      tbIncidencia
          .setIdTipoSoSmartphoneT(Parametro.idTipoSistemaOperativoSmartPhoneT_ANDROID.getVal());
      tbIncidencia.setIdIncidenciaPrioridadT(idIncidenciaPrioridadT);
      // tbIncidencia.setDiasEstimadoSolucion(diasEstimadoSolucion);
      tbIncidencia.setFlagPendiente(true);
      tbIncidencia.setLongitud(longitud);
      tbIncidencia.setLatitud(latitud);
      tbIncidencia.setIdProvincia(Boolean.TRUE.equals(flagIncidenciaRegistradaPorAppGIZ)
          ? servicioUsuario.getIdProvinciaUsuario(areaAdministrativaNivel2)
          : idProvincia);
      tbIncidencia.setIdDistrito(Boolean.TRUE.equals(flagIncidenciaRegistradaPorAppGIZ)
          ? servicioUsuario.getIdDistritoUsuario(areaAdministrativaNivel2)
          : idDistrito);
      // tbIncidencia.setNumZona(barrio);
      // tbIncidencia.setZona(zona);
      // tbIncidencia.setNumVia(calle);
      // tbIncidencia.setVia(via);
      tbIncidencia.setManzana(manzana);
      tbIncidencia.setNumero(numero);
      tbIncidencia.setLote(lote);
      tbIncidencia.setDireccionFormateada(direccionFormateada);
      tbIncidencia.setEnlaceGoogleMaps(enlaceGoogleMaps);

      tbIncidencia.setNombreArchivo(nombreImagen);
      tbIncidencia.setUrl(url);
      tbIncidencia.setContentType(contentType);
      tbIncidencia.setExtension(extension);
      delegateReclamos.registrarIncidencia(tbIncidencia);
      respuesta.setId(TO_Respuesta.EXITO);
      // respuesta.setMensaje("SE REGISTR&Oacute; INCIDENCIA N&deg; " +
      // tbIncidencia.getIdCorrIncidencia());
      respuesta.setMensaje("SE REGISTRÓ LA INCIDENCIA Nro " + tbIncidencia.getIdCorrIncidencia());

      JSONObject obj = new JSONObject();
      obj.put("fecha",
          new Fecha(tbIncidencia.getFechaRegistroIncidencia(), Fecha.DATE_FORMAT_BD_2).getFecha());
      obj.put("numIncidencia", tbIncidencia.getIdCorrIncidencia());
      respuesta.setData(JSONSerializer.toJSON(obj.toString()).toString());

    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("ExceptionComercial_registrarIncidencia: " + ec.getMessage(), ec);

    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.error("Exception_registrarIncidencia: " + ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  // PLANTILLA buscarDatosProblemaParaDerivar
  @RequestMapping(value = "buscarDatosIncidenciaParaDerivar.htm")
  public @ResponseBody String buscarDatosIncidenciaParaDerivar(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numIncidencia = Util_Request.getLong(request, "numIncidencia");
      int idArea = Util_Request.getInt(request, "idArea");
      ReclamoAtencion ra = delegateReclamos.buscarDatosIncidenciaParaDerivar(idArea, numIncidencia);
      respuesta.setData(JSONSerializer.toJSON(ra).toString());
      respuesta.setMensaje("PROBLEMA ENCONTRADO");
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarDatosIncidenciaParaDerivar.htm --------- " + ec.getMessage(), ec);
    } catch (RuntimeException e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  // plantila derivarProblema
  @RequestMapping(value = "derivarIncidencia.htm")
  public @ResponseBody String derivarIncidencia(ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numIncidencia = Util_Request.getLong(request, "numIncidencia");
      String fechaTareaRealizada = Util_Request.getString(request, "fechaTareaRealizada");
      String idAreaActual = Util_Request.getString(request, "idAreaActual");
      String tareaRealizada = Util_Request.getStringUpper(request, "tareaAreaActual");
      String idAreaSiguiente = Util_Request.getString(request, "idAreaSiguiente");
      String tareaAreaSiguiente = Util_Request.getStringUpper(request, "tareaAreaSiguiente");
      Integer areasPermitidas = Util_Request.getInt(request, "areasPermitidas");
      String idusuario = servicioUsuario.getDniUsuario();

      DatosDerivarReclamo ddr = new DatosDerivarReclamo();
      ddr.setFechaTareaRealizada(fechaTareaRealizada);
      ddr.setIdAreaActual(idAreaActual);
      ddr.setIdAreaSiguiente(idAreaSiguiente);
      ddr.setIdusuario(idusuario);
      ddr.setNumReclamo(numIncidencia);
      ddr.setTareaAreaSiguiente(tareaAreaSiguiente);
      ddr.setTareaRealizada(tareaRealizada);

      TbSeguimientoIncidencia tbSeguimientoIncidencia = delegateReclamos.derivarIncidencia(ddr);
      respuesta.setMensaje("LA INCIDENCIA " + numIncidencia + " FUE ATENDIDA CORRECTAMENTE CON NUM."
          + " DE SEGUIMIENTO " + tbSeguimientoIncidencia.getIdCorrSeguimientoIncidencias());
      respuesta.setData(String.valueOf(tbSeguimientoIncidencia.getIdCorrSeguimientoIncidencias()));
      respuesta.setId(TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("derivarIncidencia.htm --------- " + ec.getMessage(), ec);
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  // Pantilla String listaRecorridoProblema(HttpServletRequest request)
  @RequestMapping(value = "listaRecorridoIncidencia.htm")
  public @ResponseBody String listaRecorridoIncidencia(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numIncidencia = Util_Request.getLong(request, "numIncidencia");
      TO_SeguimientoReclamo seguimientoIncidencia =
          delegateReclamos.buscarSeguimientoIncidencia(numIncidencia);
      respuesta.setData(JSONSerializer.toJSON(seguimientoIncidencia).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE ENCONTR&Oacute; " + seguimientoIncidencia.getLista().size()
          + " RECORRIDO(S) PARA LA INCIDENCIA Nro " + numIncidencia);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("listaRecorridoIncidencia.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("OCURRIÓ UN ERROR AL BUSCAR " + ex.getMessage());
      verlog.warn("listaRecorridoIncidencia", ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  // PLANTILLA buscarSolicitudReclamo.htm
  @RequestMapping(value = "buscarIncidencia.htm")
  public @ResponseBody String buscarIncidencia(ModelMap modelo, HttpServletRequest request)
      throws Exception {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Integer idProvincia = Util_Request.getInt(request, "idProvincia");
      Integer idDistrito = Util_Request.getInt(request, "idDistrito");
      String idEstadoAtencion = Util_Request.getString(request, "idEstadoAtencion");

      List<mac_TableBeanBinding_Incidencia> listaIncidencia;
      listaIncidencia =
          delegateReclamos.buscarIncidencia(idProvincia, idDistrito, idEstadoAtencion);
      if (listaIncidencia != null && !listaIncidencia.isEmpty()) {
        JsonConfig x = new JsonConfig();
        JSON_Util.registrarValorPorDefecto(x, Long.class, "");
        respuesta.setMensaje(listaIncidencia.size() + " INCIDENCIA(S) ENCONTRADA(S)");
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setData(JSONSerializer.toJSON(listaIncidencia, x).toString());
      } else {
        respuesta.setMensaje("PROVINCIA Y DISTRITO NO TIENEN INCIDENCIAS");
        respuesta.setId(TO_Respuesta.FRACASO);
      }
    } catch (Exception ex) {
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      verlog.warn("buscarIncidencia.htm --------", ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "evaluarSuministroParaAgregarReciboNotasAFraccionamientoPorDU.htm")
  public @ResponseBody String evaluarSuministroParaAgregarReciboNotasAFraccionamientoPorDU(
      ModelMap modelo, HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      RespuestaData rptaConvenioSuministro =
          delegateMAC.evaluarSuministroParaAgregarReciboNotasAFraccionamientoPorDU(numInscripcion);
      respuesta.setData(JSONSerializer.toJSON(rptaConvenioSuministro).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("VALIDACION CORRECTA");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("evaluarSuministroParaAgregarReciboNotasAFraccionamientoPorDU.htm --------- "
          + ec.getMessage(), ec);

    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "agregandoReciboNotasAFraccionamientoPorDU.htm")
  public @ResponseBody String agregandoReciboNotasAFraccionamientoPorDU(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      Long numFraccionamientoAAgregarRecibosNotas =
          Util_Request.getLong(request, "numFraccionamiento");
      Integer nuevoNumeroCuotas = Util_Request.getInt(request, "nuevoNumeroCuotas");
      String idRecibos = Util_Request.getString(request, "idsRec");
      JSONObject jo = JSONObject.fromObject(idRecibos);
      JSONArray jafac = JSONArray.fromObject(jo.get("idsRecFac"));
      JSONArray janota = JSONArray.fromObject(jo.get("idsRecNota"));
      List<Long> arrayIdsRecFac = new ArrayList<Long>(1);
      List<Long> arrayIdsRecNota = new ArrayList<Long>(1);
      for (Iterator it = jafac.iterator(); it.hasNext();) {
        Long valueOf = Long.valueOf(it.next().toString());
        arrayIdsRecFac.add(valueOf);
      }

      for (Iterator it = janota.iterator(); it.hasNext();) {
        Long valueOf = Long.valueOf(it.next().toString());
        arrayIdsRecNota.add(valueOf);
      }
      ObjetoRegistrarConvenio orc = new ObjetoRegistrarConvenio();

      orc.setListIdsRecFac(arrayIdsRecFac);
      orc.setListIdsRecNota(arrayIdsRecNota);
      orc.setNumInscripcion(numInscripcion);
      orc.setNumFraccionamientoAAgregarRecibosNotas(numFraccionamientoAAgregarRecibosNotas);
      orc.setNuevoNumCuotasFraccionamiento(nuevoNumeroCuotas);
      TbConvenio tbConvenio = delegateMAC.agregandoReciboNotasAFraccionamientoPorDU(orc);
      long idCorrConvenios = tbConvenio.getIdCorrConvenios();
      respuesta.setData("" + idCorrConvenios);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje(
          "SE AGREGARON LOS RECIBOS SATISFACTORIAMENTE AL FRACCIONAMIENTO POR DU NUMERO "
              + idCorrConvenios);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("agregandoReciboNotasAFraccionamientoPorDU.htm --------- " + ec.getMessage(), ec);

    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "registrarPresionContinuidadGIZ.htm")
  public @ResponseBody String registrarPresionContinuidadGIZ(ModelMap modelo,
      HttpServletRequest req, HttpServletResponse res) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numInscripcion = Util_Request.getLong(req, "numInscripcion");
      Double presion = Util_Request.getDouble(req, "presion");
      Double continuidad = Util_Request.getDouble(req, "continuidad");
      String fecha = Util_Request.getString(req, "fecha");
      String hora = Util_Request.getString(req, "hora");
      String usuario = Util_Request.getString(req, "usuario");
      String observacion = Util_Request.getString(req, "observacion");
      String ubicacionRegistro = Util_Request.getString(req, "ubicacionRegistro");
      String mensaje = delegateMAC.registrarPresionContinuidadGIZ(numInscripcion, presion,
          continuidad, fecha, hora, usuario, observacion, ubicacionRegistro);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje(mensaje);

      /// falta el mensaje
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("registrarPresionContinuidadGIZ.htm --------- " + ec.getMessage(), ec);

    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "logeoUsuarioGis.htm")
  public @ResponseBody String logeoUsuarioGis(ModelMap modelo, HttpServletRequest req,
      HttpServletResponse res) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String usuario = Util_Request.getString(req, "usuario");
      String contrasenia = Util_Request.getString(req, "contrasenia");
      String mensaje = delegateMAC.logeoUsuarioGis(usuario, contrasenia);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje(mensaje);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("logeoUsuarioGis.htm --------- " + ec.getMessage(), ec);

    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  public @ResponseBody String listarPresionContinuidadPorUsuario(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    String usuario = Util_Request.getString(request, "usuario");
    JSONArray jsonArray = new JSONArray();
    JSONObject jsonRpta;
    try {
      List<mac_TableBeanBinding_Presion_Continuidad> listaPC =
          delegateMAC.listarPresionContinuidadPorUsuario(usuario);
      for (mac_TableBeanBinding_Presion_Continuidad pc : listaPC) {
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
        String fecha = formatter.format(pc.getFecha_presion_s());
        jsonRpta = new JSONObject();
        jsonRpta.put("id_corr_presion_continuidad_s", pc.getId_corr_presion_continuidad_s());
        jsonRpta.put("suministro_s", pc.getSuministro_s());
        jsonRpta.put("fecha_presion_s", fecha);
        jsonRpta.put("hora_s", pc.getHora_s());
        jsonRpta.put("presion_s", pc.getPresion_s());
        jsonRpta.put("continuidad_s", pc.getContinuidad_s());
        jsonArray.add(jsonRpta);
      }
    } catch (RuntimeException ex) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ex.toString());
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
    }
    return JSONSerializer.toJSON(jsonArray).toString();
  }

  public String validarSuministroParaSolicitudCambioTitularPendiente(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      delegateMAC.verificarSiTieneSolicitudCambioTitularPendiente(numInscripcion);
      DataSolicitudServicioWeb dataSolicitudServicioWeb =
          this.delegateMAC.buscarDataSuministroSolicitudWeb(numInscripcion, 0,
              Parametro.idTipoPlataformaT_SISGECO.getInt());
      JsonConfig x = new JsonConfig();
      JSON_Util.registrarValorPorDefecto(x, Long.class, null);
      JSON js = JSONSerializer.toJSON(dataSolicitudServicioWeb, x);
      respuesta.setData(js.toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("VALIDACION CORRECTA");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("validarSuministroParaSolicitudWeb.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  public String registrarSolicitudServicioWeb(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String idTipoSolicitanteT = Util_Request.getString(request, "idTipoSolicitanteT");
      JSONObject jsonDatosSolictudServicioWeb =
          JSONObject.fromObject(request.getParameter("datosSolictudServicioWeb"));
      JSONObject jsonDatosComplementariosSolicitanteRepresentante = JSONObject
          .fromObject(request.getParameter("datosComplementariosSolicitanteRepresentante"));
      DatosSolicitudServicioWeb datosSolicitudServicioWeb = (DatosSolicitudServicioWeb) JSONObject
          .toBean(jsonDatosSolictudServicioWeb, getJsonConfigSolicitudServicioWeb());
      DatosComplementarios datosComplementariosSolicitanteRepresentante =
          (DatosComplementarios) JSONObject.toBean(jsonDatosComplementariosSolicitanteRepresentante,
              DatosComplementarios.class);
      TbSuministro tbSuministro =
          delegateCatastro.buscarSuministro(datosSolicitudServicioWeb.getNumInscripcion(), false);
      Date fechaAhora = Calendar.getInstance().getTime();
      DatosSolicitudRecepcion datosSolicitud =
          generarDatosRecepcionSolicitudServicioWeb(tbSuministro, idTipoSolicitanteT, fechaAhora,
              datosComplementariosSolicitanteRepresentante, datosSolicitudServicioWeb);
      TbSolicitudServicio tbSolicitudServicio = getTbSolicitudServicioParaRegistro(datosSolicitud);
      List<TbSolicitudDatosComplementarios> listaTbSolicitudDatosComplementarioses =
          getListaTbSolicitudDatosComplementariosFromDatosComplementario(
              datosSolicitud.getDatosComplementariosSolicitante(),
              datosSolicitud.getDatosComplementariosRepresentante(),
              datosSolicitud.getDatosComplementariosPredio());
      String establecimiento = getEstablecimientoDesdeSolicitud(datosSolicitud);
      ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio =
          new ObjetoRegistrarSolicitudServicio();
      objetoRegistrarSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
      objetoRegistrarSolicitudServicio.setFecha_vencimiento(datosSolicitud.getFechaVencimiento());
      objetoRegistrarSolicitudServicio
          .setListaServicioSolicitados(datosSolicitud.getListaServicios());
      objetoRegistrarSolicitudServicio
          .setTbSolicitudDatosComplementarioses(listaTbSolicitudDatosComplementarioses);
      objetoRegistrarSolicitudServicio.setEstablecimiento(establecimiento);
      objetoRegistrarSolicitudServicio.setAreaDerivar(datosSolicitud.getAreaDerivar());
      objetoRegistrarSolicitudServicio
          .setTbSolicitudServicioWeb(datosSolicitud.getTbSolicitudServicioWeb());
      objetoRegistrarSolicitudServicio.setTbSolicitudServicioWebDocumentosAdjuntosCollection(
          datosSolicitud.getTbSolicitudServicioWebDocumentosAdjuntosCollection());
      delegateMAC.registrarSolicitudServicioCambioTitular(objetoRegistrarSolicitudServicio);
      System.out.println("SOLICITUD_SERV_WEB_REGISTRADA: " + tbSolicitudServicio.getNumSolicitud());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setData("" + datosSolicitud.getTbSolicitudServicioReclamo().getTokenConfirmacion()
          + "," + servicioParametros.getParametro("MAX_MINUTOS_CONFIRMAR_SOLICITUD_CONVENIO"));
      respuesta.setMensaje(
          "SE HA REGISTRADO SATISFACTORIAMENTE LA SOLICITUD DE CAMBIO DE TITULARIDAD  Nro"
              + tbSolicitudServicio.getNumSolicitud());
    } catch (ExceptionAdministrarSolicitudes e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  private DatosSolicitudRecepcion generarDatosRecepcionSolicitudServicioWeb(
      TbSuministro tbSuministro, String idTipoSolicitanteT, Date fechaAhora,
      DatosComplementarios datosComplementariosSolicitanteRepresentante,
      DatosSolicitudServicioWeb datosSolicitudServicioWeb) throws Exception {
    DatosSolicitudRecepcion datosSolicitudRecepcion = new DatosSolicitudRecepcion();
    String observacionSolicitudReclamo =
        "SE SOLICITA CAMBIO DE TITULAR PARA EL SUMINISTRO " + tbSuministro.getNumInscripcion();
    String observacionAdicional = Constantes.OBSERVACION_SOLICITUD_SERVICIO_WEB;
    String observacion = observacionSolicitudReclamo + ". " + observacionAdicional;
    // DATOS PARA LLENAR TbSolicitudServicio
    datosSolicitudRecepcion.setIdProvincia(tbSuministro.getIdProvincia());
    datosSolicitudRecepcion.setIdDistrito(tbSuministro.getIdDistrito());
    datosSolicitudRecepcion.setIdTipoSolicitanteT(
        Parametro.IdTipoSolicitanteReclamo_REPRESENTANTE_LEGAL.getVal().equals(idTipoSolicitanteT)
            ? Parametro.IdTipoSolicitanteT_REPRESENTANTE.getVal()
            : Parametro.IdTipoSolicitanteT_TITULAR.getVal());
    datosSolicitudRecepcion.setNumInscripcion(tbSuministro.getNumInscripcion());
    datosSolicitudRecepcion.setFechaRecepcion(fechaAhora);
    datosSolicitudRecepcion.setIdMedidor(null);
    datosSolicitudRecepcion
        .setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_NO_CONFIRMADO.getVal());
    datosSolicitudRecepcion.setIdCategoria(datosSolicitudServicioWeb.getIdCorrCategoria());
    datosSolicitudRecepcion.setIdCoaguaDiametroT(null);
    datosSolicitudRecepcion.setIdCodesaDiametroT(null);
    datosSolicitudRecepcion.setAreaDerivar(Parametro.IdArea_COMERCIALIZACION.getVal());
    datosSolicitudRecepcion.setDocumentosCompletos(true);
    datosSolicitudRecepcion.setObservacion(observacion);
    datosSolicitudRecepcion.setNumPredio(null);
    datosSolicitudRecepcion.setIdTipoServicioT(tbSuministro.getIdTipoServicioT());
    datosSolicitudRecepcion
        .setIdUsuarioRecepcion(servicioUsuario.getIdUsuarioLogueadoTipoPlataforma());
    datosSolicitudRecepcion.setFechaVencimiento(fechaAhora); // PAra setear directo
                                                             // ObjetoRegistrarSolicitudServicio

    // DATOS COMPLEMENTARIOS
    TbPredio tbPredio = tbSuministro.getTbPredio();
    TbPredioDireccion tbPredioDireccion = tbPredio.getTbPredioDireccion();

    datosComplementariosSolicitanteRepresentante.setDir(tbSuministro.getDireccionPredio());
    datosComplementariosSolicitanteRepresentante.setEstablecimiento("");
    datosComplementariosSolicitanteRepresentante.setDist(tbSuministro.getIdDistrito());
    datosComplementariosSolicitanteRepresentante.setProv(tbSuministro.getIdProvincia());
    datosComplementariosSolicitanteRepresentante
        .setTipoComp(Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal());
    datosComplementariosSolicitanteRepresentante.setLote(tbPredioDireccion.getLote());
    datosComplementariosSolicitanteRepresentante.setMzn(tbPredioDireccion.getManzana());
    datosComplementariosSolicitanteRepresentante.setNumMun(tbPredioDireccion.getNumero());
    datosComplementariosSolicitanteRepresentante
        .setNumVia(tbPredioDireccion.getTbVia().getNumVia());
    datosComplementariosSolicitanteRepresentante
        .setNumZona(tbPredioDireccion.getTbZona().getNumZona());
    datosComplementariosSolicitanteRepresentante.setRef(tbPredioDireccion.getReferencia());

    DatosComplementarios datosComplementariosSolicitante = new DatosComplementarios();
    DatosComplementarios datosComplementariosRepresentante = null;
    datosComplementariosSolicitante = datosComplementariosSolicitanteRepresentante;
    datosSolicitudRecepcion
        .setDatosComplementariosSolicitante(datosComplementariosSolicitanteRepresentante);
    datosSolicitudRecepcion.setDatosComplementariosRepresentante(datosComplementariosRepresentante);

    DatosComplementarios datosComplementariosPredio = new DatosComplementarios();
    datosComplementariosPredio.setNombre("");
    datosComplementariosPredio.setApePat("");
    datosComplementariosPredio.setApeMat("");
    datosComplementariosPredio.setEstablecimiento("");
    datosComplementariosPredio.setCodigo(datosComplementariosSolicitante.getCodigo());
    datosComplementariosPredio.setDir(tbSuministro.getDireccionPredio());
    datosComplementariosPredio.setDist(tbSuministro.getIdDistrito());
    datosComplementariosPredio.setProv(tbSuministro.getIdProvincia());
    datosComplementariosPredio.setTipoComp(Parametro.IdTipoComplementoSolicitudT_PREDIO.getVal());
    datosComplementariosPredio.setTipoDoc(datosComplementariosSolicitante.getTipoDoc());
    datosComplementariosPredio.setLote(tbPredioDireccion.getLote());
    datosComplementariosPredio.setMzn(tbPredioDireccion.getManzana());
    datosComplementariosPredio.setNumMun(tbPredioDireccion.getNumero());
    datosComplementariosPredio.setNumVia(tbPredioDireccion.getTbVia().getNumVia());
    datosComplementariosPredio.setNumZona(tbPredioDireccion.getTbZona().getNumZona());
    datosComplementariosPredio.setTelcel(datosComplementariosSolicitante.getTelcel());
    datosComplementariosPredio.setTelfijo(datosComplementariosSolicitante.getTelfijo());
    datosComplementariosPredio.setEmail(datosComplementariosSolicitante.getEmail());
    datosComplementariosPredio.setRef(datosComplementariosSolicitante.getRef());
    datosSolicitudRecepcion.setDatosComplementariosPredio(datosComplementariosPredio);

    // SERVICIOS
    ArrayList<ServicioSolicitado> listaServicios = new ArrayList<ServicioSolicitado>();
    ServicioSolicitado servicioSolicitado = new ServicioSolicitado();
    servicioSolicitado.setNumServicio(Parametro.SERVICIO_SolicitudCambioTitular.getInt());
    servicioSolicitado.setCantidad(1);
    servicioSolicitado.setCosto(BigDecimal.ZERO);
    listaServicios.add(servicioSolicitado);
    datosSolicitudRecepcion.setListaServicios(listaServicios);

    // SERVICIO RECLAMO (SE GUARDARA -> TABLA)
    TbSolicitudServicioWeb tbSolicitudServicioWeb = new TbSolicitudServicioWeb();
    tbSolicitudServicioWeb.setTbSuministro(tbSuministro);
    // CAMPOS PARA EL TITULAR
    tbSolicitudServicioWeb
        .setIdTipoDocumentoTitularT(datosSolicitudServicioWeb.getIdTipoDocumentoTitularT());
    tbSolicitudServicioWeb.setIdTitular(datosSolicitudServicioWeb.getIdTitular());
    tbSolicitudServicioWeb.setNombreTitular(datosSolicitudServicioWeb.getNombreTitular());
    tbSolicitudServicioWeb
        .setApellidoPaternoTitular(datosSolicitudServicioWeb.getApellidoPaternoTitular());
    tbSolicitudServicioWeb
        .setApellidoMaternoTitular(datosSolicitudServicioWeb.getApellidoMaternoTitular());

    tbSolicitudServicioWeb
        .setNombreCompletoTitular(datosSolicitudServicioWeb.getNombreCompletoTitular());
    tbSolicitudServicioWeb.setIdProvincia(tbSuministro.getIdProvincia());
    tbSolicitudServicioWeb.setIdDistrito(tbSuministro.getIdDistrito());
    tbSolicitudServicioWeb.setDireccionPredio(tbSuministro.getDireccionPredio());
    tbSolicitudServicioWeb.setFechaRegistro(fechaAhora);
    tbSolicitudServicioWeb
        .setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_NO_CONFIRMADO.getVal());
    tbSolicitudServicioWeb
        .setIdUsuarioRegistro(servicioUsuario.getIdUsuarioLogueadoTipoPlataforma());
    tbSolicitudServicioWeb.setIdTipoSolicitanteT(idTipoSolicitanteT);
    tbSolicitudServicioWeb
        .setIdTipoDocumentoSolicitanteT(datosComplementariosSolicitante.getTipoDoc());
    tbSolicitudServicioWeb.setIdSolicitante(datosComplementariosSolicitante.getCodigo());
    tbSolicitudServicioWeb
        .setDigitoVerificadorSolicitante(datosSolicitudServicioWeb.getDigitoVerificador());
    tbSolicitudServicioWeb.setNombreSolicitante(datosComplementariosSolicitante.getNombre());
    tbSolicitudServicioWeb
        .setApellidoPaternoSolicitante(datosComplementariosSolicitante.getApePat());
    tbSolicitudServicioWeb
        .setApellidoMaternoSolicitante(datosComplementariosSolicitante.getApeMat());
    tbSolicitudServicioWeb.setNombreCompletoSolicitante(Funciones.getNombreCompletoApellidosNombre(
        datosComplementariosSolicitante.getNombre(), datosComplementariosSolicitante.getApePat(),
        datosComplementariosSolicitante.getApeMat()));
    tbSolicitudServicioWeb.setDireccionSolicitante(datosComplementariosSolicitante.getDir());
    tbSolicitudServicioWeb
        .setTelefonoCelularSolicitante(datosComplementariosSolicitante.getTelcel());
    tbSolicitudServicioWeb.setEmailSolicitante(datosComplementariosSolicitante.getEmail());

    if (datosComplementariosRepresentante != null) {
      tbSolicitudServicioWeb
          .setIdTipoDocumentoRepresentanteT(datosComplementariosRepresentante.getTipoDoc());
      tbSolicitudServicioWeb.setIdRepresentante(datosComplementariosRepresentante.getCodigo());
      tbSolicitudServicioWeb.setDigitoVerificadorSolicitante(null);
      tbSolicitudServicioWeb
          .setDigitoVerificadorRepresentante(datosSolicitudServicioWeb.getDigitoVerificador());
      tbSolicitudServicioWeb.setNombreRepresentante(datosComplementariosRepresentante.getNombre());
      tbSolicitudServicioWeb
          .setApellidoPaternoRepresentante(datosComplementariosRepresentante.getApePat());
      tbSolicitudServicioWeb
          .setApellidoMaternoRepresentante(datosComplementariosRepresentante.getApeMat());
      tbSolicitudServicioWeb.setNombreCompletoRepresentante(
          Funciones.getNombreCompleto(datosComplementariosRepresentante.getNombre(),
              datosComplementariosRepresentante.getApePat(),
              datosComplementariosRepresentante.getApeMat()));
      tbSolicitudServicioWeb.setDireccionRepresentante(datosComplementariosRepresentante.getDir());
      tbSolicitudServicioWeb
          .setTelefonoCelularRepresentante(datosComplementariosRepresentante.getTelcel());
      tbSolicitudServicioWeb.setEmailRepresentante(datosComplementariosRepresentante.getEmail());
    }

    tbSolicitudServicioWeb
        .setNumDocumentosAdjuntos(datosSolicitudServicioWeb.getNumDocumentosAdjuntos());
    tbSolicitudServicioWeb.setObservacion(observacion);
    tbSolicitudServicioWeb
        .setFlagAceptaNotificadoEmail(datosSolicitudServicioWeb.getFlagAceptaNotificadoEmail());
    tbSolicitudServicioWeb
        .setTokenConfirmacion(sisgeco.seguridad.helper.Funciones.generaTokenAleatorio());
    tbSolicitudServicioWeb.setFlagConfirmado(Boolean.FALSE);

    Collection<TbSolicitudServicioWebDocumentosAdjuntos> tbSolicitudServicioWebDocumentosAdjuntosCollection;
    List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos =
        datosSolicitudServicioWeb.getListaDocumentosAdjuntos();
    if (!listaDocumentosAdjuntos.isEmpty()) {
      tbSolicitudServicioWebDocumentosAdjuntosCollection =
          new ArrayList<TbSolicitudServicioWebDocumentosAdjuntos>();
      for (DatosDocumentosAdjuntos datosDocumentosAdjuntos : listaDocumentosAdjuntos) {
        TbSolicitudServicioWebDocumentosAdjuntos tbSolicitudServicioWebDocumentosAdjuntos =
            new TbSolicitudServicioWebDocumentosAdjuntos();
        tbSolicitudServicioWebDocumentosAdjuntos.setTbSolicitudServicioWeb(tbSolicitudServicioWeb);
        tbSolicitudServicioWebDocumentosAdjuntos.setTbSuministro(tbSuministro);
        tbSolicitudServicioWebDocumentosAdjuntos
            .setIdTipoDocumentoAdjuntoT(datosDocumentosAdjuntos.getIdTipoDocumentoAdjuntoT());
        tbSolicitudServicioWebDocumentosAdjuntos.setDesTipoDocumentoAdjuntoT(
            ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaTipoDocumentosAdjuntos(),
                datosDocumentosAdjuntos.getIdTipoDocumentoAdjuntoT()));
        tbSolicitudServicioWebDocumentosAdjuntos.setUrl(datosDocumentosAdjuntos.getUrl());
        tbSolicitudServicioWebDocumentosAdjuntos
            .setNombreArchivo(datosDocumentosAdjuntos.getNombreArchivo());
        tbSolicitudServicioWebDocumentosAdjuntos
            .setContentType(datosDocumentosAdjuntos.getContentType());
        tbSolicitudServicioWebDocumentosAdjuntos
            .setExtension(datosDocumentosAdjuntos.getExtension());
        tbSolicitudServicioWebDocumentosAdjuntos.setTbSolicitudServicioWeb(tbSolicitudServicioWeb);
        tbSolicitudServicioWebDocumentosAdjuntosCollection
            .add(tbSolicitudServicioWebDocumentosAdjuntos);
      }
      datosSolicitudRecepcion.setTbSolicitudServicioWebDocumentosAdjuntosCollection(
          (ArrayList<TbSolicitudServicioWebDocumentosAdjuntos>) tbSolicitudServicioWebDocumentosAdjuntosCollection);
    }

    datosSolicitudRecepcion.setTbSolicitudServicioWeb(tbSolicitudServicioWeb);

    return datosSolicitudRecepcion;
  }

  private JsonConfig getJsonConfigSolicitudServicioWeb() {
    JsonConfig jsonConfig = new JsonConfig();
    jsonConfig.setRootClass(DatosSolicitudServicioWeb.class);
    Map<String, Class> classMap = new HashMap<String, Class>();
    classMap.put("listaDocumentosAdjuntos", DatosDocumentosAdjuntos.class);
    jsonConfig.setClassMap(classMap);
    return jsonConfig;
  }

  public String confirmarSolicitudServicioWeb(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String tokenConfirmacion = Util_Request.getString(request, "tokenConfirmacion");
      DataSolicitudServicioWeb respuestaDataSisgeco =
          delegateMAC.confirmarSolicitudServicioWeb(tokenConfirmacion);
      respuesta.setData(JSONSerializer.toJSON(respuestaDataSisgeco).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("CONFIRMACIÓN SATISFACTORIA");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("confirmarSolicitudServicioWeb.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  // EMPADRONAMIENTO - OFICINA VIRTUAL
  public String validarSuministroParaEmpadronamientoClienteUND(HttpServletRequest request) {

    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      DataSuministroEmpadronamientoCliente dataSuministroEmpadronamientoCliente =
          delegateMAC.buscarDataSuministroEmpadronamientoCliente(numInscripcion, 0,
              Parametro.idTipoPlataformaT_PAGINA_WEB.getInt());
      JSON js = JSONSerializer.toJSON(dataSuministroEmpadronamientoCliente);
      respuesta.setData(js.toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("VALIDACION CORRECTA");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("validarSuministroParaEmpadronamientoClienteUND.htm --------- " + ec.getMessage(),
          ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  public String buscarSuministroBasico_Tipo_Documento(HttpServletRequest request) {
    String idTipoDocumento = Util_Request.getString(request, "idTipoDocumento");
    String numeroDocumento = Util_Request.getString(request, "numeroDocumento");
    TO_Respuesta rpta = new TO_Respuesta();
    try {
      List<DatosBasicosSuministro> lista =
          delegateMAC.buscarSuministroBasico_Tipo_Documento(idTipoDocumento, numeroDocumento);
      rpta.setId(TO_Respuesta.EXITO);
      rpta.setMensaje("SE ENCONTRARON " + lista.size() + " SUMINISTROS");
      rpta.setData(JSONSerializer.toJSON(lista).toString());
    } catch (ExceptionComercial ec) {
      rpta.setId(TO_Respuesta.FRACASO);
      rpta.setMensaje(ec.getMessage());
      verlog.warn("buscarSuministroBasico_Tipo_Documento.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje("EXCEPTION: " + ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(rpta).toString();
  }

  public String enviarNotificacionSunassCorreo(HttpServletRequest request) {
    String idUsuario = Util_Request.getString(request, "idUsuario");
    String correoElectronicoDestinatario =
        Util_Request.getString(request, "correoElectronicoDestinatario");
    String asuntoEmail = Util_Request.getString(request, "asuntoEmail");
    String mensajeMail = Util_Request.getString(request, "mensajeMail");
    String rutaArchivoEnviarAdjunto = Util_Request.getString(request, "rutaArchivoEnviarAdjunto");
    TO_Respuesta rpta = new TO_Respuesta();
    try {
      String mensajeEnvioCorreo = this.delegateMAC.enviarNotificacionSunassCorreo(idUsuario,
          correoElectronicoDestinatario, asuntoEmail, mensajeMail, rutaArchivoEnviarAdjunto);
      rpta.setId(TO_Respuesta.EXITO);
      rpta.setMensaje(mensajeEnvioCorreo);
    } catch (ExceptionComercial ec) {
      rpta.setId(TO_Respuesta.FRACASO);
      rpta.setMensaje(ec.getMessage());
      verlog.warn("enviarNotificacionSunassCorreo.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
      rpta.setMensaje("EXCEPTION: " + ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(rpta).toString();
  }

  @RequestMapping(value = "buscarReclamoEliminar.htm")
  public @ResponseBody String buscarReclamoEliminar(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    Long numReclamo = Util_Request.getLong(request, "numReclamo");
    try {
      PojoReclamo reclamo = delegateReclamos.buscarReclamoEliminar(numReclamo);
      respuesta.setMensaje((reclamo == null) ? "NO SE ENCONTRÓ RECLAMO Nro " + numReclamo
          : "SE ENCONTRÓ RECLAMO Nro " + reclamo.getIdCorrReclamo());
      respuesta.setData(JSONSerializer.toJSON(reclamo).toString());
      respuesta.setId((reclamo == null) ? TO_Respuesta.FRACASO : TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarReclamoEliminar.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn("Exception buscarReclamoEliminar.htm --------- " + ex.getMessage(), ex);

    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "autorizarReclamoEliminar.htm")
  public @ResponseBody String autorizarReclamoEliminar(ModelMap modelo, HttpServletRequest request)
      throws Exception {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numReclamo = Util_Request.getLong(request, "numReclamo");
      String motivo = Util_Request.getString(request, "motivo");
      TbReclamoEliminacionAutorizada tbReclamoEliminacionAutorizada =
          new TbReclamoEliminacionAutorizada();
      Date fechaRegistro = new Fecha().getDate();
      tbReclamoEliminacionAutorizada.setIdCorrReclamo(numReclamo);
      tbReclamoEliminacionAutorizada.setMotivoEliminacion(motivo);
      tbReclamoEliminacionAutorizada.setFechaRegistro(fechaRegistro);
      tbReclamoEliminacionAutorizada.setDniUsuarioAutorizacion(serviUsuario.getDniUsuario());
      tbReclamoEliminacionAutorizada.setNombreUsuarioAutorizacion(serviUsuario.getNombreCompleto());
      tbReclamoEliminacionAutorizada.setFlagAutorizacionUsada(Boolean.FALSE);
      delegateReclamos.autorizarEliminarReclamo(tbReclamoEliminacionAutorizada);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE AUTORIZÁ LA ELIMINACIÓN DEL RECLAMO " + numReclamo);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("autorizarReclamoEliminar.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);

    }
    return JSONSerializer.toJSON(respuesta).toString();

  }

  @RequestMapping(value = "buscarAutorizacionReclamoEliminar.htm")
  public @ResponseBody String buscarAutorizacionReclamoEliminar(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    Long numReclamo = Util_Request.getLong(request, "numReclamo");
    try {
      PojoReclamo reclamo = delegateReclamos.buscarAutorizacionReclamoEliminar(numReclamo);
      respuesta.setMensaje((reclamo == null) ? "NO SE ENCONTRÓ RECLAMO Nro " + numReclamo
          : "SE ENCONTRÓ RECLAMO Nro " + reclamo.getIdCorrReclamo());
      respuesta.setData(JSONSerializer.toJSON(reclamo).toString());
      respuesta.setId((reclamo == null) ? TO_Respuesta.FRACASO : TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarAutorizacionReclamoEliminar.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn("Exception buscarAutorizacionReclamoEliminar.htm --------- " + ex.getMessage(),
          ex);

    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "eliminarReclamo.htm")
  public @ResponseBody String EliminarReclamo(ModelMap modelo, HttpServletRequest request)
      throws Exception {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numReclamo = Util_Request.getLong(request, "numReclamo");
      String motivoEliminacion = Util_Request.getString(request, "motivo");
      TbReclamoEliminado tbReclamoEliminado = new TbReclamoEliminado();
      Date fechaRegistro = new Fecha().getDate();
      tbReclamoEliminado.setIdCorrReclamo(numReclamo);
      tbReclamoEliminado.setMotivoEliminacion(motivoEliminacion);
      tbReclamoEliminado.setDniUsuarioEliminacion(serviUsuario.getDniUsuario());
      tbReclamoEliminado.setFechaRegistro(fechaRegistro);
      String mensaje = delegateReclamos.eliminarReclamo(tbReclamoEliminado);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje(mensaje);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("eliminarReclamo.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);

    }
    return JSONSerializer.toJSON(respuesta).toString();

  }

  @RequestMapping(value = "validandoCierreOficinaDeRecaudacion.htm")
  public @ResponseBody String validandoCierreOficinaDeRecaudacion(ModelMap modelo,
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Integer idProvincia = Util_Request.getInt(request, "idProvincia");
      Integer idDistrito = Util_Request.getInt(request, "idDistrito");
      delegateMAC.validandoCierreOficinaDeRecaudacion(idProvincia, idDistrito);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("OFICINA DE RECAUDACIÓN ABIERTA");
    } catch (ExceptionComercial e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  @RequestMapping(value = "buscarReclamoParaAutorizarRevertirFinalizacion.htm")
  public @ResponseBody String buscarReclamoParaAutorizarRevertirFinalizacion(
      HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    Long numReclamo = Util_Request.getLong(request, "numReclamo");
    try {
      PojoReclamo reclamo =
          delegateReclamos.buscarReclamoParaAutorizarRevertirFinalizacion(numReclamo);
      respuesta.setMensaje((reclamo == null) ? "NO SE ENCONTRÓ RECLAMO Nro " + numReclamo
          : "SE ENCONTRÓ RECLAMO Nro " + reclamo.getIdCorrReclamo());
      respuesta.setData(JSONSerializer.toJSON(reclamo).toString());
      respuesta.setId((reclamo == null) ? TO_Respuesta.FRACASO : TO_Respuesta.EXITO);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("buscarReclamoParaAutorizarRevertirFinalizacion.htm --------- " + ec.getMessage(),
          ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn("Exception buscarReclamoParaAutorizarRevertirFinalizacion.htm --------- "
          + ex.getMessage(), ex);

    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "autorizarReversionFinalizacionReclamo.htm")
  public @ResponseBody String autorizarReversionFinalizacionReclamo(ModelMap modelo,
      HttpServletRequest request) throws Exception {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numReclamo = Util_Request.getLong(request, "numReclamo");
      String motivo = Util_Request.getString(request, "motivo");
      delegateReclamos.autorizarReversionFinalizacionReclamo(numReclamo, motivo);
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("SE AUTORIZÁ LA REVERSIÓN DE LA FINALIZACIÓN DEL RECLAMO " + numReclamo);
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("autorizarReversionFinalizacionReclamo.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);

    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  // =====================================================================================
  // REGISTRO CLIENTE - OFICINA VIRTUAL

  public @ResponseBody String validarSuministroParaRegistroClienteOficinaVirtual(
      HttpServletRequest request) {

    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
      String titularSuministro = Util_Request.getString(request, "titularSuministro");
      DataSuministroClienteOficinaVirtual dataSuministroRegistroClienteOficinaVirtual =
          delegateMAC.validarSuministroParaRegistroClienteOficinaVirtual(numInscripcion,
              titularSuministro, Parametro.idTipoPlataformaT_PAGINA_WEB.getInt());
      JSON js = JSONSerializer.toJSON(dataSuministroRegistroClienteOficinaVirtual);
      respuesta.setData(js.toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("VALIDACION CORRECTA");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn(
          "validarSuministroParaRegistroClienteOficinaVirtual.htm --------- " + ec.getMessage(),
          ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  @RequestMapping(value = "registrarClienteOficinaVirtual.htm")
  public @ResponseBody String registrarClienteOficinaVirtual(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      Long numInscripion = Util_Request.getLong(request, "numInscripion");
      JSONObject jsonDatosClienteOficinaVirtual =
          JSONObject.fromObject(request.getParameter("datosEmpadronamientoCliente"));
      DatosClienteOficinaVirtual datosClienteOficinaVirtual =
          (DatosClienteOficinaVirtual) JSONObject.toBean(jsonDatosClienteOficinaVirtual,
              DatosClienteOficinaVirtual.class);

      TbSuministro tbSuministro = delegateCatastro.buscarSuministro(numInscripion, true);
      TbClienteOficinaVirtual tbClienteOficinaVirtual = new TbClienteOficinaVirtual();
      String tokenConfirmacion = sisgeco.seguridad.helper.Funciones.generaTokenAleatorio();

      tbClienteOficinaVirtual.setIdTipoClienteRegistradoOficinaVirtualT(
          datosClienteOficinaVirtual.getIdTipoClienteRegistradoOficinaVirtualT());
      tbClienteOficinaVirtual.setIdTipoDocumentoT(datosClienteOficinaVirtual.getIdTipoDocumentoT());
      tbClienteOficinaVirtual.setIdCliente(datosClienteOficinaVirtual.getIdCliente());
      tbClienteOficinaVirtual
          .setDigitoVerificadorDni(datosClienteOficinaVirtual.getDigitoVerificadorDni());
      tbClienteOficinaVirtual.setNombreCliente(datosClienteOficinaVirtual.getNombreCliente());
      tbClienteOficinaVirtual.setApellidoPaterno(datosClienteOficinaVirtual.getApellidoPaterno());
      tbClienteOficinaVirtual.setApellidoMaterno(datosClienteOficinaVirtual.getApellidoMaterno());
      tbClienteOficinaVirtual.setTelefonoCliente(datosClienteOficinaVirtual.getTelefonoCliente());
      tbClienteOficinaVirtual.setCelularCliente(datosClienteOficinaVirtual.getCelularCliente());
      tbClienteOficinaVirtual.setWhatsappCliente(datosClienteOficinaVirtual.getWhatsappCliente());
      tbClienteOficinaVirtual.setEmailCliente(datosClienteOficinaVirtual.getEmailCliente());
      tbClienteOficinaVirtual.setUrlImagenDocumentoIdentidad(
          datosClienteOficinaVirtual.getUrlImagenDocumentoIdentidad());
      tbClienteOficinaVirtual.setIdTipoPlataformaT(Parametro.idTipoPlataformaT_PAGINA_WEB.getInt());
      tbClienteOficinaVirtual.setTokenConfirmacion(tokenConfirmacion);
      tbClienteOficinaVirtual.setFechaSolicitudRegistro(new Fecha().getDate());
      tbClienteOficinaVirtual
          .setIdUsuarioRegistro(servicioUsuario.getIdUsuarioLogueadoTipoPlataforma());
      tbClienteOficinaVirtual.setFlagConfirmado(Boolean.FALSE);
      tbClienteOficinaVirtual.setTbSuministron(tbSuministro);
      delegateCatastro.registrarClienteOficinaVirtual(tbClienteOficinaVirtual);


      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setData("" + tokenConfirmacion + "," + servicioParametros
          .getParametro("MAX_MINUTOS_CONFIRMAR_REGISTRO_CLIENTE_OFICINA_VIRTUAL"));
      respuesta.setMensaje("SE REGISTRO SATISFACTORIAMENTE");
    } catch (Exception e) {
      System.out.println("========== EXCEPTION " + e.toString());
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
    } finally {
      return JSONSerializer.toJSON(respuesta).toString();
    }
  }

  public String confirmarRegistroClienteOficinaVirtual(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      String tokenConfirmacion = Util_Request.getString(request, "tokenConfirmacion");
      DataSuministroClienteOficinaVirtual respuestaDataSisgeco =
          delegateMAC.confirmarRegistroClienteOficinaVirtual(tokenConfirmacion);
      respuesta.setData(JSONSerializer.toJSON(respuestaDataSisgeco).toString());
      respuesta.setId(TO_Respuesta.EXITO);
      respuesta.setMensaje("CONFIRMACIÓN SATISFACTORIA REGISTRO DE CLIENTE EN OFICINA VIRTUAL");
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("confirmarRegistroClienteOficinaVirtual.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  // REMOTO REGISTRO RECLAMO EN OV
  public String registrarReclamoDeOficinaVirtual(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {
      // RECIBIMOS LOD DATOS COMO EN registrarSolicitudReclamo
      Integer idTipoPlataformaT = Util_Request.getInt(request, "idTipoPlataformaT");
      String idTipoSolicitanteReclamoT =
          Util_Request.getString(request, "idTipoSolicitanteReclamoT");

      JSONObject jsonDatoSolicitanteReclamo =
          JSONObject.fromObject(request.getParameter("datoSolicitanteReclamo"));
      System.out.println("jsonDatoSolicitanteReclamo: " + jsonDatoSolicitanteReclamo);
      JSONObject jsonDatosRegistroReclamo =
          JSONObject.fromObject(request.getParameter("datosRegistroReclamo"));
      System.out.println("jsonDatosRegistroReclamo: " + jsonDatosRegistroReclamo);
      JSONArray jsonRecibos = JSONArray.fromObject(request.getParameter("recibos"));
      System.out.println("jsonRecibos: " + jsonRecibos);
      JSONArray jsonListaDocumentosAdjuntos =
          JSONArray.fromObject(request.getParameter("listaDocumentosAdjuntos"));
      System.out.println("jsonListaDocumentosAdjuntos: " + jsonListaDocumentosAdjuntos);

      for (int i = 0; i < jsonListaDocumentosAdjuntos.size(); i++) {
        JSONObject documento = jsonRecibos.getJSONObject(i);
        String nombreArchivo = documento.getString("nombreArchivo");
        System.out.println("nombreArchivo: " + nombreArchivo);
      }

      JSONArray recibosSele = new JSONArray();
      for (int i = 0; i < jsonRecibos.size(); i++) {
        JSONObject documento = jsonRecibos.getJSONObject(i);
        Long idCorrRecibo = documento.getLong("idCorrRecibo");
        TbReciboFacturacion tbReciboFacturacion = delegateMAC.buscarReciboFacturacion(idCorrRecibo);
        JSONObject jsonReciboSele = new JSONObject();
        String codigoRecibo =
            (tbReciboFacturacion.getReccolSerie() + "-" + tbReciboFacturacion.getReccolCodigo()
                + "-" + tbReciboFacturacion.getReccolVerificacion());
        String estado =
            Parametro.getEstadoPagoRF(tbReciboFacturacion.getIdEstadoReciboT()).getDescripcion();
        String idEstadoReciboT = String.valueOf(tbReciboFacturacion.getIdEstadoReciboT());
        String periodoFact = tbReciboFacturacion.getAnioFacturacion() + "-"
            + String.format("%02d", tbReciboFacturacion.getMesFacturacion());
        String fechaVencimiento = Fecha.cambiarFormatoInmediato(
            tbReciboFacturacion.getFechaVencimiento(), Fecha.DATE_FORMAT_BASIC_2);
        String montoTotal = tbReciboFacturacion.getTotalPendiente().toString();
        String volumenFacturado = String.valueOf(tbReciboFacturacion.getVolumenAgua());

        jsonReciboSele.put("id", idCorrRecibo.toString());
        jsonReciboSele.put("reciboPreferencia", Parametro.IdTipoDocumentoPago_RF.getVal());
        jsonReciboSele.put("reciboFact", codigoRecibo);
        jsonReciboSele.put("reciboNota", "");
        jsonReciboSele.put("estado", estado);
        jsonReciboSele.put("idEstadoReciboT", idEstadoReciboT);
        jsonReciboSele.put("periodoFact", periodoFact);
        jsonReciboSele.put("fechaVencimiento", fechaVencimiento);
        jsonReciboSele.put("montoTotal", montoTotal);
        jsonReciboSele.put("volumenFacturado", volumenFacturado);
        System.out.println("jsonReciboSele: " + jsonReciboSele.toString());
        recibosSele.add(jsonReciboSele);
      }

      DatosRegistroReclamo datosRegistroReclamo = (DatosRegistroReclamo) JSONObject
          .toBean(jsonDatosRegistroReclamo, getJsonConfigRegistroReclamo());
      System.out.println("datosSolicitudReclamo: " + datosRegistroReclamo.toString());
      HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
      remoto.put("idTipoPlataformaT", idTipoPlataformaT.toString());
      remoto.put("idCorrTipoReclamoProblema",
          datosRegistroReclamo.getIdCorrTipoReclamoProblema().toString());
      remoto.put("numInscripcion", String.valueOf(datosRegistroReclamo.getNumInscripcion()));
      remoto.put("idDocumentoIdentidadTitular", datosRegistroReclamo.getIdTitular());
      remoto.put("idTipoSolicitanteReclamo", idTipoSolicitanteReclamoT);
      remoto.put("fundamentoReclamo", datosRegistroReclamo.getFundamentoReclamo());
      remoto.put("idTipoFrecuenciaServicio", null);
      remoto.put("idTipoContinuidadServicio", null);
      remoto.put("idModalidadProblemaReclamo", Parametro.IdModalidadProblemaReclamo_WEB.getVal());
      remoto.put("fechaHoraInicioAtencion", datosRegistroReclamo.getFechaHoraInicioAtencion());
      remoto.put("flagAceptaNotificadoEmail",
          String.valueOf(datosRegistroReclamo.getFlagAceptaNotificadoEmail()));
      remoto.put("flagSolicitaContrastacion",
          String.valueOf(datosRegistroReclamo.getFlagUsuarioSolicitaContrastacion()));
      remoto.put("flagEntregaCartilla", String.valueOf(Boolean.FALSE));
      remoto.put("flagSolicitaInspeccion",
          String.valueOf(datosRegistroReclamo.getFlagSolicitaInspeccion()));
      remoto.put("flagImprimirFormatosAdicionales", String.valueOf(Boolean.FALSE));
      remoto.put("flagPredioFactibleDeuda", null);
      remoto.put("objSolicitante", jsonDatoSolicitanteReclamo.toString());
      remoto.put("recibosSele", recibosSele.toString());
      remoto.put("pruebas", null);
      return this.registrarReclamo(null, remoto);

    } catch (ExceptionAdministrarSolicitudes e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  private JsonConfig getJsonConfigRegistroReclamo() {
    JsonConfig jsonConfig = new JsonConfig();
    jsonConfig.setRootClass(DatosRegistroReclamo.class);
    Map<String, Class> classMap = new HashMap<String, Class>();
    classMap.put("listaDocumentosAdjuntos", DatosDocumentosAdjuntos.class);
    jsonConfig.setClassMap(classMap);
    return jsonConfig;
  }

  // REMOTO REGISTRO RECURSO RECONSIDERACION EN OV
  public String registrarRecursoReconsideraconDeOficinaVirtual(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {

      Integer idTipoPlataformaT = Util_Request.getInt(request, "idTipoPlataformaT");
      JSONObject jsonDatosRegistroRecursoReconsideracion =
          JSONObject.fromObject(request.getParameter("datosRegistroRecursoReconsideracion"));
      System.out.println(
          "jsonDatosRegistroRecursoReconsideracion: " + jsonDatosRegistroRecursoReconsideracion);
      JSONArray jsonListaDocumentosAdjuntos =
          JSONArray.fromObject(request.getParameter("listaDocumentosAdjuntos"));
      System.out.println("jsonListaDocumentosAdjuntos: " + jsonListaDocumentosAdjuntos);

      DatosRegistroRecursoReconsideracion datosRegistoRecursoReconsideracion =
          (DatosRegistroRecursoReconsideracion) JSONObject.toBean(
              jsonDatosRegistroRecursoReconsideracion,
              getJsonConfigRegistroRecursoReconsideracion());

      HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
      remoto.put("idTipoPlataformaT", idTipoPlataformaT.toString());
      remoto.put("numReclamo", String.valueOf(datosRegistoRecursoReconsideracion.getNumReclamo()));
      remoto.put("idCorrTipoReclamoProblema",
          String.valueOf(datosRegistoRecursoReconsideracion.getIdTipoReclamoProblema()));
      remoto.put("idTipoDoc", datosRegistoRecursoReconsideracion.getIdTipoDocSol());
      remoto.put("numDoc", datosRegistoRecursoReconsideracion.getNumDocSol());
      remoto.put("nombres", datosRegistoRecursoReconsideracion.getNombresSol());
      remoto.put("apellidoPaterno", datosRegistoRecursoReconsideracion.getApellidoPaternoSol());
      remoto.put("apellidoMaterno", datosRegistoRecursoReconsideracion.getApellidoMaternoSol());
      remoto.put("razSocial", datosRegistoRecursoReconsideracion.getRazSocialSol());
      remoto.put("telefono", datosRegistoRecursoReconsideracion.getTelefono());
      remoto.put("email", datosRegistoRecursoReconsideracion.getEmail());
      remoto.put("fundamento", datosRegistoRecursoReconsideracion.getFundamento());
      remoto.put("resImpug", String.valueOf(datosRegistoRecursoReconsideracion.getResImpug()));
      remoto.put("solContrst", String.valueOf(datosRegistoRecursoReconsideracion.getSolContrst()));
      remoto.put("solInspeccion",
          String.valueOf(datosRegistoRecursoReconsideracion.getSolInspeccion()));
      remoto.put("flagSolicituDePuroDerecho",
          String.valueOf(datosRegistoRecursoReconsideracion.getFlagSolicituDePuroDerecho()));
      remoto.put("flagAceptaNotificadoEmail",
          String.valueOf(datosRegistoRecursoReconsideracion.getFlagAceptaNotificadoEmail()));
      remoto.put("esExtemporaneo",
          String.valueOf(datosRegistoRecursoReconsideracion.getEsExtemporaneo()));
      remoto.put("numDiasExtemporaneo",
          String.valueOf(datosRegistoRecursoReconsideracion.getNumDiasExtemporaneo()));
      remoto.put("fechaNotifica", datosRegistoRecursoReconsideracion.getFechaNotifica().toString());
      remoto.put("fechaMaxNotifica",
          datosRegistoRecursoReconsideracion.getFechaMaxNotifica().toString());
      remoto.put("fechaHoraInicioAtencion",
          datosRegistoRecursoReconsideracion.getFechaHoraInicioAtencion().toString());
      remoto.put("pruebas", null);

      return this.registrarRecursoReconsideracion(remoto);

    } catch (ExceptionAdministrarSolicitudes e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  private JsonConfig getJsonConfigRegistroRecursoReconsideracion() {
    JsonConfig jsonConfig = new JsonConfig();
    jsonConfig.setRootClass(DatosRegistroRecursoReconsideracion.class);
    Map<String, Class> classMap = new HashMap<String, Class>();
    classMap.put("listaDocumentosAdjuntos", DatosDocumentosAdjuntos.class);
    jsonConfig.setClassMap(classMap);
    return jsonConfig;
  }

  // REMOTO REGISTRO RECURSO APELACION EN OV
  public String registrarRecursoApelacionDeOficinaVirtual(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    try {

      String idTipoPlataformaT = Util_Request.getString(request, "idTipoPlataformaT");
      JSONObject jsonDatosRegistroRecursoApelacion =
          JSONObject.fromObject(request.getParameter("datosRegistroRecursoApelacion"));
      System.out.println("jsonDatosRegistroRecursoApelacion: " + jsonDatosRegistroRecursoApelacion);
      JSONArray jsonListaDocumentosAdjuntos =
          JSONArray.fromObject(request.getParameter("listaDocumentosAdjuntos"));
      System.out.println("jsonListaDocumentosAdjuntos: " + jsonListaDocumentosAdjuntos);

      DatosRegistroRecursoApelacion datosRegistroRecursoApelacion =
          (DatosRegistroRecursoApelacion) JSONObject.toBean(jsonDatosRegistroRecursoApelacion,
              getJsonConfigRegistroRecursoApelacion());

      HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
      remoto.put("idTipoPlataformaT", idTipoPlataformaT);
      remoto.put("numReclamo", String.valueOf(datosRegistroRecursoApelacion.getNumReclamo()));
      remoto.put("idCorrTipoReclamoProblema",
          String.valueOf(datosRegistroRecursoApelacion.getIdTipoReclamoProblema()));
      remoto.put("idTipoDoc", datosRegistroRecursoApelacion.getIdTipoDocSol());
      remoto.put("numDoc", datosRegistroRecursoApelacion.getNumDocSol());
      remoto.put("nombres", datosRegistroRecursoApelacion.getNombresSol());
      remoto.put("apellidoPaterno", datosRegistroRecursoApelacion.getApellidoPaternoSol());
      remoto.put("apellidoMaterno", datosRegistroRecursoApelacion.getApellidoMaternoSol());
      remoto.put("razSocial", datosRegistroRecursoApelacion.getRazSocialSol());
      // remoto.put("telefono", datosRegistroRecursoApelacion.getTelefono());
      // remoto.put("email", datosRegistroRecursoApelacion.getEmail());
      remoto.put("fundamento", datosRegistroRecursoApelacion.getFundamento());
      remoto.put("resImpug", String.valueOf(datosRegistroRecursoApelacion.getResImpug()));
      remoto.put("flagSolicituDePuroDerecho",
          String.valueOf(datosRegistroRecursoApelacion.getFlagSolicituDePuroDerecho()));
      remoto.put("flagAceptaNotificadoEmail",
          String.valueOf(datosRegistroRecursoApelacion.getFlagAceptaNotificadoEmail()));
      remoto.put("cuerpoOficio", String.valueOf(datosRegistroRecursoApelacion.getCuerpoOficio()));
      remoto.put("esExtemporaneo",
          String.valueOf(datosRegistroRecursoApelacion.getEsExtemporaneo()));
      remoto.put("numDiasExtemporaneo",
          String.valueOf(datosRegistroRecursoApelacion.getNumDiasExtemporaneo()));
      remoto.put("fechaNotifica", datosRegistroRecursoApelacion.getFechaNotifica().toString());
      remoto.put("fechaMaxNotifica",
          datosRegistroRecursoApelacion.getFechaMaxNotifica().toString());
      remoto.put("fechaHoraInicioAtencion",
          datosRegistroRecursoApelacion.getFechaHoraInicioAtencion().toString());
      remoto.put("pruebas", null);

      return this.registrarRecursoApelacion(remoto);

    } catch (ExceptionAdministrarSolicitudes e) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje("" + e.toString());
      verlog.warn(e.toString(), e);
    } catch (Exception e) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
      verlog.warn(e.toString(), e);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  public String obtenerNombreTitularSuministro(HttpServletRequest request) {
    TO_Respuesta respuesta = new TO_Respuesta();
    JSONObject obj = new JSONObject();
    try {
      String stringParameter = request.getParameter("numSuministro");
      if (stringParameter == null || stringParameter.isEmpty()) {
        throw new ExceptionComercial("DEBE INGRESAR UN VALOR NUMÉRICO");
      }
      stringParameter = stringParameter.trim();
      if (stringParameter.length() < 3 || stringParameter.length() > 8) {
        throw new ExceptionComercial("LONGITUD INCORRECTA DEL NÚMERO DE SUMINISTRO");
      }
      if (!stringParameter.matches("[0-9]+")) {
        throw new ExceptionComercial("FORMATO NO NUMÉRICO. DEBE INGRESAR UN NÚMERO");
      }
      Long numInscripcion = Long.parseLong(stringParameter);
      String nombreTitularSuministro =
          delegateCatastro.obtenerNombreTitularSuministro(numInscripcion);
      if (nombreTitularSuministro != null) {
        respuesta.setData(nombreTitularSuministro);
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("SUMINISTRO ENCONTRADO");
      } else {
        respuesta.setId(TO_Respuesta.FRACASO);
        respuesta.setMensaje("SUMINISTRO NO ENCONTRADO");
      }
    } catch (ExceptionComercial ec) {
      respuesta.setId(TO_Respuesta.FRACASO);
      respuesta.setMensaje(ec.toString());
      verlog.warn("obtenerNombreTitularSuministro.htm --------- " + ec.getMessage(), ec);
    } catch (Exception ex) {
      respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
      respuesta.setMensaje(ex.toString());
      verlog.warn(ex.toString(), ex);
    }
    return JSONSerializer.toJSON(respuesta).toString();
  }

  private JsonConfig getJsonConfigRegistroRecursoApelacion() {
    JsonConfig jsonConfig = new JsonConfig();
    jsonConfig.setRootClass(DatosRegistroRecursoApelacion.class);
    Map<String, Class> classMap = new HashMap<String, Class>();
    classMap.put("listaDocumentosAdjuntos", DatosDocumentosAdjuntos.class);
    jsonConfig.setClassMap(classMap);
    return jsonConfig;
  }
}
