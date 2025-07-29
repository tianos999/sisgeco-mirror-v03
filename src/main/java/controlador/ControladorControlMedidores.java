/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import catastro.delegate.DelegateCatastro;
import comercial.entity.TbCliente;
import comercial.entity.TbConexionAgua;
import comercial.entity.TbDetalleClienteMedidorHistorico;
import comercial.entity.TbDistrito;
import comercial.entity.TbMantenimiento;
import comercial.entity.TbMarca;
import comercial.entity.TbMedidor;
import comercial.entity.TbMedidorEnvioLaboratorio;
import comercial.entity.TbMedidoresInoperativos;
import comercial.entity.TbModeloMarca;
import comercial.entity.TbModeloMarcaPK;
import comercial.entity.TbMovimientoMedidor;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbObjetoTipoPK;
import comercial.entity.TbPlanMantenimiento;
import comercial.entity.TbPrecinto;
import comercial.entity.TbPruebaContrastacion;
import comercial.entity.TbSecuenciaLectura;
import comercial.entity.TbSuministro;
import comercial.helper.Parametro;
import comercial.helper.SysStreamsLogger;
import controlmedidores.delegate.GestionDelegate;
import exceptions.ExceptionComercial;
import helper.Fecha;
import helper.SeudoTO;
import helper.Util_Request;
import helper.Utiles_Cadena;
import helper.Utiles_Convert_Entidad_TO;
import helper.Utiles_Recursos;
import helper.Utiles_Varios;
import helperWeb.HelperCadenas;
import helperWeb.Utiles_Fecha_Cliente;
import helperWeb.Utiles_Hora_Cliente;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.persistence.NoResultException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jxl.SheetSettings;
import jxl.Workbook;
import jxl.format.Alignment;
import jxl.format.Border;
import jxl.format.BorderLineStyle;
import jxl.format.Colour;
import jxl.format.PageOrientation;
import jxl.format.VerticalAlignment;
import jxl.write.Label;
import jxl.write.WritableCellFormat;
import jxl.write.WritableFont;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.Number;
import medicion.delegate.DelegateMedicion;
import net.sf.jasperreports.engine.JRExporter;
import net.sf.jasperreports.engine.JRExporterParameter;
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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import pojo.BeanGestionMedidores;
import pojo.DatosEnvioMedidorLaboratorio;
import pojo.RegistroConsumoBean;
import pojo.entity.TableBeanBinding_BuscarMedidor;
import pojo.entity.TableBeanBinding_CabPlanMantenimiento;
import pojo.entity.TableBeanBinding_DetalleClienteMedidor;
import pojo.entity.TableBeanBinding_DetalleMedidorCliente;
import pojo.entity.TableBeanBinding_DetalleMedidorZonaSICI;
import pojo.TableBeanBinding_EstadisticosConsumos;
import pojo.entity.TableBeanBinding_MovimientoMedidor;
import pojo.TableBeanBinding_PeriodosProcesados;
import pojo.entity.TableBeanBinding_PlanMantenimiento;
import pojo.entity.TableBeanBinding_PlanMantenimientoMedidor;
import pojo.entity.TableBeanBinding_Precinto;
import pojo.entity.TableBeanBinding_PruebaCMedidor;
import pojo.entity.me_TableBeanBinding_PruebasContrastacionXReclamo;
import seguridad.servicios.ServicioUsuario;
import seguridad.servicios.ServicioListasFiltrarZonal;
import servicio.ServicioDescObjetoTipo;
import servicio.ServicioFiltroListas;
import servicio.ServicioListas;
import servicio.ServicioParametros;
import servicio.ServiciosGenerales;
import sisgeco.seguridad.helper.Funciones;
import to.TO_MarcaModelo;
import to.TO_MedidorUltimoMovimiento;
import to.TO_ObjetoTipo;
import to.TO_Respuesta;
import to.TO_VerificacionMedidor;

/**
 *
 * @author Propietario
 */
@Controller
@RequestMapping("/seguridadComercial")
public class ControladorControlMedidores {

    private ServicioListas servicioListas1;
    private ServicioFiltroListas filtroListas;
    private GestionDelegate gestionDelegate;
    
    @Autowired
    private ServicioParametros servicioParametros;
    private ServicioListasFiltrarZonal servicioListasFiltrarZonal;
    private ServicioDescObjetoTipo servicioDescObjetoTipo;
    private DelegateMedicion delegateMedicion;
    private DelegateCatastro delegateCatastro;
    private ServiciosGenerales serviciosGenerales;
    private String directorio_tmp;
    private static Logger verlog = LoggerFactory.getLogger(ControladorControlMedidores.class);
    @Autowired
    private ServicioUsuario servicioUsuario;

    public DelegateMedicion getDelegateMedicion() {
        return delegateMedicion;
    }

    public DelegateCatastro getDelegateCatastro() {
        return delegateCatastro;
    }

    public ServicioFiltroListas getFiltroListas() {
        return filtroListas;
    }

    public void setFiltroListas(ServicioFiltroListas filtroListas) {
        this.filtroListas = filtroListas;
    }

    public void setDelegateCatastro(DelegateCatastro delegateCatastro) {
        this.delegateCatastro = delegateCatastro;
    }

    public void setDelegateMedicion(DelegateMedicion delegateMedicion) {
        this.delegateMedicion = delegateMedicion;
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

    public ServiciosGenerales getServiciosGenerales() {
        return serviciosGenerales;
    }

    public void setServiciosGenerales(ServiciosGenerales serviciosGenerales) {
        this.serviciosGenerales = serviciosGenerales;
    }

    public void setServicioParametros(ServicioParametros servicioParametros) {
        this.servicioParametros = servicioParametros;
    }

    public ServicioParametros getServicioParametros() {
        return servicioParametros;
    }

    public ServicioListasFiltrarZonal getServicioListasFiltrarZonal() {
        return servicioListasFiltrarZonal;
    }

    public void setServicioListasFiltrarZonal(ServicioListasFiltrarZonal servicioListasFiltrarZonal) {
        this.servicioListasFiltrarZonal = servicioListasFiltrarZonal;
    }

    public ServicioDescObjetoTipo getServicioDescObjetoTipo() {
        return servicioDescObjetoTipo;
    }

    public void setServicioDescObjetoTipo(ServicioDescObjetoTipo servicioDescObjetoTipo) {
        this.servicioDescObjetoTipo = servicioDescObjetoTipo;
    }

    public void setDirectorio_tmp(String directorio_tmp) {
        this.directorio_tmp = directorio_tmp;
    }

    @PostConstruct
    public void callMetodosPostConstruct() {
        try {            
            servicioParametros.cargaParametrosGlobales();
            SysStreamsLogger.bindSystemStreams();
            verlog.debug("Redirigido System.out System.err a SLF4j");
            servicioDescObjetoTipo.cargaListaObjetoTipo();
            verlog.debug("Listas Objeto Tipo Cargadas Correctamente");
            servicioListas1.cargaListasGlobales();
            verlog.debug("Listas Cargadas Correctamente");
            serviciosGenerales.servicioActualizarSecuenciasDependientes();
            verlog.debug("Secuencias Actualizadas Correctamente");
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
        }

    }
//    public void cargaParametrosGlobales() throws Exception {
//        servicioParametros.cargaParametrosGlobales();
//    }
//
//    @PostConstruct
//    public void redirigeSystemLogging() throws Exception {
//        SysStreamsLogger.bindSystemStreams();
//        verlog.debug("Redirigido System.out System.err a SLF4j");
//    }
//    
//    @PostConstruct
//    public void cargaListasTbObjetoTipo() throws Exception {
//        servicioDescObjetoTipo.cargaListaObjetoTipo();
//        verlog.debug("Listas Objeto Tipo Cargadas Correctamente");
//    }
//
//    @PostConstruct
//    public void cargaListasGlobales() throws Exception {
//        servicioListas1.cargaListasGlobales();
//        verlog.debug("Listas Cargadas Correctamente");
//    }

    @PreDestroy
    public void vaciarListas() {
        servicioListas1.destruirListas();

    }

    @PreDestroy
    public void vaciarParametros() {
        servicioParametros.destruirParametros();

    }

    @PreDestroy
    public void destruirObjetosInnecesarios() {
        try {
            Enumeration drivers = DriverManager.getDrivers();
            while (drivers.hasMoreElements()) {
                Object driver = drivers.nextElement();

                try {
                    if (driver.getClass() == org.postgresql.Driver.class) {
                        DriverManager.deregisterDriver((org.postgresql.Driver) driver);
                    }
                } catch (SQLException e) {
                }
            }
        } catch (Exception e) {
        }
    }

    public void setServicioListas1(ServicioListas servicioListas1) {
        this.servicioListas1 = servicioListas1;
    }

    //Analisis de Consumos
    @RequestMapping(value = "cargarACPeriodosProcesados.htm")
    public @ResponseBody
    String tablaPeriodosprocesados(ModelMap modelo, HttpServletRequest request) {
        String periodo = "";
        periodo = request.getParameter("seleccion").toString();
        List<TableBeanBinding_PeriodosProcesados> lista = null;
        JSONArray jsonArray = new JSONArray();
        try {
            lista = this.gestionDelegate.getTableBeanBinding_PeriodosProcesados(periodo);
            try {
                for (int i = 0; i < lista.size(); i++) {
                    JSONObject jsonObject = new JSONObject();
                    jsonObject.put("descripcion_provincia", lista.get(i).getDescripcion_provincia());
                    jsonObject.put("descripcion_distrito", lista.get(i).getDescripcion_distrito());
                    jsonObject.put("anio", lista.get(i).getAnio());
                    jsonObject.put("mes", lista.get(i).getMes());
                    jsonObject.put("categoria", lista.get(i).getCategoria());
                    jsonObject.put("num", lista.get(i).getNum());
                    jsonArray.add(jsonObject);
                }
            } catch (Exception e) {
            }
        } catch (Exception ex) {
        }
        if (lista == null) {
            lista = new ArrayList<TableBeanBinding_PeriodosProcesados>();
        }
        return jsonArray.toString();
    }

    @RequestMapping(value = "acverificarestadisticas.htm")
    public @ResponseBody
    String acverificarEstadisticas(HttpServletRequest request) {

        int provincia = Integer.parseInt(request.getParameter("provincia"));
        int distrito = Integer.parseInt(request.getParameter("distrito"));
        int categoria = Integer.parseInt(request.getParameter("categoria"));
        String per = request.getParameter("periodo").toString();
        String periodo = per.substring(0, 2) + per.substring(2, 6);
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            //Verificar si el periodo ya ha sido procesado para la region
            int num = gestionDelegate.verificarDatosCaidaConsumoPeriodo(provincia, distrito, categoria, periodo);
            if (num > 0) {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("EL PERIODO YA HA SIDO PROCESADO");
            } else {
                rpta.setId(TO_Respuesta.EXITO);
            }
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N:CAUSADA POR " + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "acprocesarestadisticas.htm")
    public @ResponseBody
    String acprocesarEstadisticas(HttpServletRequest request) {
        // String MsgPaginas = "";
        TO_Respuesta rpta = new TO_Respuesta();
        int provincia = Integer.parseInt(request.getParameter("provincia"));
        int distrito = Integer.parseInt(request.getParameter("distrito"));
        int categoria = Integer.parseInt(request.getParameter("categoria"));
        String per = request.getParameter("periodo").toString();
        String periodo = per.substring(0, 2) + per.substring(2, 6);
        try {
            gestionDelegate.procesarDatosCaidaConsumoPeriodo(provincia, distrito, categoria, periodo);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("EL PERIODO " + periodo + " SE PROCESO SATISFACTORIAMENTE");

            //MsgPaginas = "El proceso concluyo satisfactoriamente";
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "acProcesarEstadisticasPeriodo.htm")
    public String aCProcesarEstadisticas(ModelMap modelo) {
        return "aCProcesarEstadisticas";
    }
//ADAPTACION CON WEBFLOW ************************************************************

    @RequestMapping(value = "obtenerModelosDesdeMarca.htm")
    public @ResponseBody
    String obtenerModelosDesdeMarca(ModelMap modelo, HttpServletRequest request) {
        String codigoMarca = "", cadena = "";
        List<TbModeloMarca> lista;
        TbMarca marca = null;
        codigoMarca = request.getParameter("marca").toString();
        TO_Respuesta respuesta = new TO_Respuesta();

        if (codigoMarca.isEmpty()) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("EL C&Oacute;DIGO DE MARCA DE MEDIDOR NO PUEDE SER VAC&Iacute;O");
        } else {
            try {
                marca = this.gestionDelegate.buscarTbMarca(codigoMarca);
                if (marca != null) {
                    lista = servicioListas1.getListaModelos(marca.getIdMarca());
                    if (lista != null) {
                        List<TO_MarcaModelo> listaMarcaModelo = new ArrayList<TO_MarcaModelo>();
                        listaMarcaModelo.clear();
                        for (int i = 0; i < lista.size(); i++) {
                            TO_MarcaModelo marcaModelo = new TO_MarcaModelo();
                            marcaModelo.setModelo(lista.get(i).getTbModeloMarcaPK().getIdModelo());
                            marcaModelo.setDescripcion(lista.get(i).getDescripcion());
                            listaMarcaModelo.add(marcaModelo);
                        }
                        String jsonLista = JSONSerializer.toJSON(listaMarcaModelo).toString();
                        respuesta.setId(TO_Respuesta.EXITO);
                        respuesta.setData(JSONArray.fromObject(listaMarcaModelo).toString());
                        respuesta.setMensaje("SE OBTUVIERON " + lista.size() + " MODELOS DE LA MARCA " + marca.getDescripcion());
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("NO SE OBTUVO LOS MODELOS DE LA LISTA");
                    }
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("MARCA DE MEDIDOR NO ENCONTRADA");
                }
            } catch (Exception ex) {
                respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
                respuesta.setMensaje(ex.toString());
                return JSONSerializer.toJSON(respuesta).toString();
            }
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "obtenerDistritos.htm")
    public @ResponseBody
    String obtenerDistritos(ModelMap modelo, HttpServletRequest request) {
        int provincia = Integer.parseInt(request.getParameter("idProvincia").toString());
        int distritoUser = Integer.parseInt(request.getParameter("idDistrito").toString());
        boolean todos = Util_Request.getBoolean(request, "todos");
        List<TbDistrito> tbds;
        JSONArray jsona = new JSONArray();
        try {
//            tbds = (todos) ? ((distritoUser != 0) ? servicioListasFiltrarZonal.filtrarListadoDistritos(provincia, distritoUser) : servicioListas1.getListadoDistritos()) : servicioListasFiltrarZonal.filtrarListadoDistritos(provincia, distritoUser);
            //Se comento la linea anterior porque antes si todos era true Devolvia todos los distritos sin importar la provincia .
            tbds = servicioListasFiltrarZonal.filtrarListadoDistritos(provincia, distritoUser, todos);
            for (TbDistrito tbd : tbds) {
//                if (tbd.getTbDistritoPK().getIdProvincia() == provincia && tbd.getTbDistritoPK().getIdDistrito() != -1) {
                JSONObject ob = new JSONObject();
                ob.put("id", tbd.getTbDistritoPK().getIdDistrito());
                ob.put("descripcion", tbd.getDescripcionDistrito());
                jsona.add(ob);
//                }
            }
        } catch (Exception ex) {
            verlog.warn(ex.toString());
        }
        return JSONSerializer.toJSON(jsona).toString();
    }

    @RequestMapping(value = "obtenerDistritosUsuario.htm")
    public @ResponseBody
    String obtenerDistritosUsuario(ModelMap modelo, HttpServletRequest request) {
        int provincia;
        String cadena = "";
        provincia = Integer.parseInt(request.getParameter("idProvincia").toString());
        List<TbDistrito> tbds;
        JSONArray jsona = new JSONArray();
        try {
            tbds = servicioListasFiltrarZonal.filtrarListadoDistritosUsuario(provincia); //servicioListas1.getListadoDistritos();
            for (TbDistrito tbd : tbds) {
                if (tbd.getTbDistritoPK().getIdProvincia() == provincia && tbd.getTbDistritoPK().getIdDistrito() != -1) {
                    JSONObject ob = new JSONObject();
                    ob.put("id", tbd.getTbDistritoPK().getIdDistrito());
                    ob.put("descripcion", tbd.getDescripcionDistrito());
                    jsona.add(ob);
                }
            }
        } catch (Exception ex) {
            verlog.warn(ex.toString());
        }
        return JSONSerializer.toJSON(jsona).toString();
    }

    @RequestMapping(value = "obtenerLocalidades.htm")
    public @ResponseBody
    String obtenerLocalidades(ModelMap modelo, HttpServletRequest request) throws Exception {
        Integer codigoProvincia, codigoDistrito;

        codigoProvincia = Integer.parseInt(request.getParameter("id_provincia"));
        codigoDistrito = Integer.parseInt(request.getParameter("id_distrito"));
        String localidades = "";
        try {
            localidades = filtroListas.getLocalidades(servicioListas1.getListadoDistritos(), codigoProvincia, codigoDistrito);
        } catch (Exception ex) {

            verlog.warn(ex.toString(), ex);
        }
        return localidades;
    }

    @RequestMapping(value = "obtenerZona.htm")
    public @ResponseBody
    String obtenerZona(ModelMap modelo, HttpServletRequest request) throws Exception {
        Integer codigoProvincia, codigoDistrito;

        codigoProvincia = Integer.parseInt(request.getParameter("id_provincia"));
        codigoDistrito = Integer.parseInt(request.getParameter("id_distrito"));
        String zonas = (new servicio.ServicioFiltroListas()).getZonas(servicioListas1.getListaZona(), codigoProvincia, codigoDistrito);
        return zonas;
    }

    @RequestMapping(value = "obtenerVias.htm")
    public @ResponseBody
    String obtenerVias(ModelMap modelo, HttpServletRequest request) throws Exception {
        Integer codigoProvincia, codigoDistrito;
        codigoProvincia = Integer.parseInt(request.getParameter("id_provincia"));
        codigoDistrito = Integer.parseInt(request.getParameter("id_distrito"));
        String vias = (new servicio.ServicioFiltroListas()).getVias(servicioListas1.getListaVia(), codigoProvincia, codigoDistrito);
        return JSONSerializer.toJSON(vias).toString();
        //return vias;
    }

//******************************************************************
    @RequestMapping(value = "buscarMedidorPreliminar.htm")
    public @ResponseBody
    String buscarMedidor(HttpServletRequest request) {
        String codigoMedidor = request.getParameter("codigoMedidor").toString().trim();
        TO_Respuesta respuesta = new TO_Respuesta();
        if (codigoMedidor.length() > 0) {
            try {
                TbMedidor medidor = this.gestionDelegate.buscarMedidor(codigoMedidor);
                if (medidor != null) {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("EL MEDIDOR " + codigoMedidor + " YA SE ENCUENTRA REGISTRADO" + (gestionDelegate.esMedidorRobado(codigoMedidor) ? ". PERO HA SIDO REPORTADO COMO ROBADO" : "."));
                } else {
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setMensaje("EL MEDIDOR " + codigoMedidor + " ESTA DISPONIBLE PARA REGISTRAR");
                }
            } catch (Exception e) {
                respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
                respuesta.setMensaje(e.toString());
            }
        } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("DEBE INGRESAR CÓDIGO");
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "registrarMedidor.htm")
    public @ResponseBody
    String registrarMedidor(HttpServletRequest request) {
        String id_marca = request.getParameter("idMarca");
        String id_modelo = request.getParameter("idModelo");
        String MsgPaginas = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String codMedidor = request.getParameter("codMedi").toString().trim();
            TbMedidor tbMedidor;
            tbMedidor = new TbMedidor();
            tbMedidor.setIdMedidor(codMedidor);
            tbMedidor.setIdCondicionIngresoT(request.getParameter("Condicion"));
            tbMedidor.setIdTipoMedidorT(request.getParameter("tipoMedi"));
            tbMedidor.setIdLugarFabricacionT(request.getParameter("Lugar"));
            tbMedidor.setIdSubtipoMedidorT(request.getParameter("subTipo"));
            tbMedidor.setIdClaseMedidorT(request.getParameter("clase"));
            tbMedidor.setIdProcedenciaT(request.getParameter("proceden"));
            tbMedidor.setIdCapacidadMedidorT(request.getParameter("capaci"));
            tbMedidor.setIdDiametroT(request.getParameter("diam"));
            tbMedidor.setIdTipoTransmisionT(request.getParameter("Transmi"));
            tbMedidor.setIdTipoEsferaT(request.getParameter("esfer"));
            tbMedidor.setIdColorMedidorT(request.getParameter("color"));
            tbMedidor.setIdSentidoFlujoT(request.getParameter("flujo"));
            tbMedidor.setIdMaterialMedidorT(request.getParameter("materi"));
            tbMedidor.setIdTipoLecturaT(request.getParameter("tipoLectura"));
            tbMedidor.setAnio(request.getParameter("anioFab"));
            tbMedidor.setNumPrecinto(request.getParameter("precin"));
            tbMedidor.setIdTipoMedicionMedidorT(request.getParameter("idTipoMediMedidor"));
            tbMedidor.setIdEstadoConservacionT(request.getParameter("idEstadoConservacion"));
            tbMedidor.setIdTipoUvmT(request.getParameter("idTipoUVM"));
            tbMedidor.setIdTipoCertificadoAprobacionT(request.getParameter("idTipoCertificadoAprobacion"));
            tbMedidor.setIdFabricanteMedidorT(request.getParameter("fabricante"));
            tbMedidor.setIdAlcanceMedidorT(request.getParameter("alcance"));
            tbMedidor.setPmaMedidor(Util_Request.getBigDecimal(request, "pma"));
            tbMedidor.setTmaMedidor(Util_Request.getBigDecimal(request, "tma"));
            tbMedidor.setIdSensibilidadMedidorT(request.getParameter("sensibilidad"));
            tbMedidor.setIdTipoVerificacion(request.getParameter("idTipoVerificacionMedidor"));
            tbMedidor.setIdTipoSolicitanteVerificacion(request.getParameter("idTipoSolicitanteVerificacionMedidor"));
            tbMedidor.setNroCertificadoVerificacion(request.getParameter("nroCertificadoVerificacion"));
            tbMedidor.setFechaVerificacion(Util_Request.getDate(request, "fechaVerificacion"));
            BigDecimal errorRelativoQPermanente = Util_Request.getBigDecimal(request, "errorRelativoQPermanente");
            if(errorRelativoQPermanente != null) {
                tbMedidor.setErrorRelativoQPermanente(errorRelativoQPermanente.setScale(2, RoundingMode.HALF_UP));
            }
            BigDecimal errorRelativoQTransicion = Util_Request.getBigDecimal(request, "errorRelativoQTransicion");
            if(errorRelativoQTransicion != null) {
                tbMedidor.setErrorRelativoQTransicion(errorRelativoQTransicion.setScale(2, RoundingMode.HALF_UP));
            }
            BigDecimal errorRelativoQMinimo = Util_Request.getBigDecimal(request, "errorRelativoQMinimo");
            if(errorRelativoQMinimo != null) {
                tbMedidor.setErrorRelativoQMinimo(errorRelativoQMinimo.setScale(2, RoundingMode.HALF_UP));
            }
            tbMedidor.setIdResultadoT(request.getParameter("idTipoResultadoVerificacion"));
            if (existeMedidor(codMedidor)) {
                MsgPaginas = verificarDatos(tbMedidor, id_marca, id_modelo);
                if (MsgPaginas.isEmpty()) {
                    tbMedidor.setFecRegistro(Calendar.getInstance().getTime());
                    tbMedidor.setOperador(servicioUsuario.getDniUsuario());
                    gestionDelegate.registrarMedidor(tbMedidor);
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setMensaje("MEDIDOR GUARDADO SATISFACTORIAMENTE");
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje(MsgPaginas.toUpperCase());
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("MEDIDOR YA SE ENCUENTRA REGISTRADO");
            }
            return JSONSerializer.toJSON(respuesta).toString();
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "cargarMedidor.htm")
    public @ResponseBody
    String cargarMedidor(ModelMap modelo, HttpServletRequest request) throws Exception {
        String rpta = null;
        String codigoMedidor = request.getParameter("codigoMedidor").toString().trim();
        TbMedidor medidorTemporalFlujo;
        TO_Respuesta respuesta = new TO_Respuesta();
        if (codigoMedidor.length() > 3) {
            try {
                medidorTemporalFlujo = this.gestionDelegate.buscarMedidor(codigoMedidor);
                if (medidorTemporalFlujo != null) {
                    List<TableBeanBinding_MovimientoMedidor> listMovimientos = gestionDelegate.buscarListaMovimientosMedidor(medidorTemporalFlujo);
                    List<TableBeanBinding_PruebaCMedidor> listaPruebas = gestionDelegate.buscarListaPruebasContMedidor(medidorTemporalFlujo);
                    List<TableBeanBinding_PlanMantenimientoMedidor> listaMantenimiento = gestionDelegate.buscarListaPlanMantenimientoMedidor(medidorTemporalFlujo);
                    List<TableBeanBinding_Precinto> listaPrecintos = gestionDelegate.buscarListaPrecintoMedidor(medidorTemporalFlujo);
                    TbSuministro suministro_actual = null;
                    try {
                        suministro_actual = this.gestionDelegate.buscarClienteActualMedidor(medidorTemporalFlujo);
                    } catch (Exception e) {
                        verlog.warn(e.toString(), e);
                        suministro_actual = null;
                    }
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setData(Utiles_Convert_Entidad_TO.convierteMedidorToAdministrarMedidorTO(
                            suministro_actual, medidorTemporalFlujo, listMovimientos,
                            listaPruebas, listaMantenimiento, listaPrecintos,
                            servicioListas1.getListadoProvincias(),
                            servicioListas1.getListadoDistritos(), gestionDelegate.esMedidorRobado(codigoMedidor)));
                    respuesta.setMensaje("MEDIDOR ENCONTRADO");
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("EL MEDIDOR NO SE ENCUENTRA REGISTRADO");
                }
            } catch (NoResultException e) {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("EL MEDIDOR NO SE ENCUENTRA REGISTRADO - EXCEPCI&Oacute;N");
                return JSONSerializer.toJSON(respuesta).toString();
            } catch (Exception ex) {
                verlog.warn("EXCEPCI&Oacute;N ", ex);
                respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
                respuesta.setMensaje(ex.toString());
                return JSONSerializer.toJSON(respuesta).toString();
            }
        } else {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("EL C&Oacute;DIGO DEL MEDIDOR DEBE TENER MAS DE 3 CARACTERES");
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarMedidor.htm")
    public @ResponseBody
    String buscarMedidor(ModelMap model, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String codigoMedidor = Util_Request.getString(request, "codigoMedidor");
            TbMedidor medi = this.gestionDelegate.buscarMedidor(codigoMedidor);
            if (medi != null) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SI EXITE EL MEDIDOR : " + codigoMedidor);
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("EL MEDIDOR NO SE ENCUENTRA REGISTRADO");
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarMedidor.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            return JSONSerializer.toJSON(respuesta).toString();
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }

    }

    @RequestMapping(value = "eliminarMedidor.htm")
    public @ResponseBody
    String eliminarMedidor(ModelMap model, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String codigoMedidor = request.getParameter("codigoMedidor") != null ? request.getParameter("codigoMedidor").toString().trim() : null;
            if (codigoMedidor != null && codigoMedidor.length() > 5) {
                TbMedidor medi = this.gestionDelegate.buscarMedidor(codigoMedidor);
                if (medi != null) {
                    List<TableBeanBinding_MovimientoMedidor> listMovimientos = gestionDelegate.buscarListaMovimientosMedidor(medi);
                    if (listMovimientos != null && !listMovimientos.isEmpty()) {
                        throw new ExceptionComercial("El medidor no se puede eliminar debido a que tiene movimientos");
                    }
                    List<TableBeanBinding_PruebaCMedidor> listaPruebas = gestionDelegate.buscarListaPruebasContMedidor(medi);
                    if (listaPruebas != null && !listaPruebas.isEmpty()) {
                        throw new ExceptionComercial("El medidor no se puede eliminar debido a que tiene pruebas");
                    }
                    List<TableBeanBinding_PlanMantenimientoMedidor> listaMantenimiento = gestionDelegate.buscarListaPlanMantenimientoMedidor(medi);
                    if (listaMantenimiento != null && !listaMantenimiento.isEmpty()) {
                        throw new ExceptionComercial("El medidor no se puede eliminar debido a que tiene mantenimientos");
                    }
                    List<TableBeanBinding_Precinto> listaPrecintos = gestionDelegate.buscarListaPrecintoMedidor(medi);
                    if (listaPrecintos != null && !listaPrecintos.isEmpty()) {
                        throw new ExceptionComercial("El medidor no se puede eliminar debido a que tiene precintos");
                    }
                    if (gestionDelegate.esMedidorRobado(codigoMedidor)) {
                        throw new ExceptionComercial("El medidor no se puede eliminar debido a que ha sido reportado como robado");
                    }

                    gestionDelegate.eliminarMedidor(medi);
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setMensaje("EL MEDIDOR SE ELIMIN&Oacute; SATISFACTORIAMENTE");
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("EL MEDIDOR NO SE ENCUENTRA REGISTRADO");
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("EL C&Oacute;DIGO DEL MEDIDOR DEBE TENER MA;S DE 5 CARACTERES");
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("eliminarMedidor.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            return JSONSerializer.toJSON(respuesta).toString();
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }
    //******Luicox

    @RequestMapping(value = "cargarMedidor_Cons.htm")
    public @ResponseBody
    String cargarMedidor_Cons(ModelMap modelo, HttpServletRequest request) throws Exception {
        String codigoMedidor = request.getParameter("id").toString().trim();
        TbMedidor medidorTemporalFlujo;
        TO_Respuesta respuesta = new TO_Respuesta();
        if (codigoMedidor.length() > 0) {
            try {
                medidorTemporalFlujo = this.gestionDelegate.buscarMedidor(codigoMedidor);
                if (medidorTemporalFlujo != null) {
                    List<TableBeanBinding_MovimientoMedidor> listMovimientos = gestionDelegate.buscarListaMovimientosMedidor(medidorTemporalFlujo);
                    List<TableBeanBinding_PruebaCMedidor> listaPruebas = gestionDelegate.buscarListaPruebasContMedidor(medidorTemporalFlujo);
                    TbSuministro suministro_actual = null;
                    try {
                        suministro_actual = this.gestionDelegate.buscarClienteActualMedidor(medidorTemporalFlujo);
                    } catch (Exception e) {
                        suministro_actual = null;
                    }
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setData(Utiles_Convert_Entidad_TO.convierteMedidorToAdministrarMedidorTO(
                            suministro_actual, medidorTemporalFlujo, listMovimientos,
                            listaPruebas, null, null,
                            servicioListas1.getListadoProvincias(),
                            servicioListas1.getListadoDistritos(), gestionDelegate.esMedidorRobado(codigoMedidor)));
                    respuesta.setMensaje("MEDIDOR ENCONTRADO");
                    return JSONSerializer.toJSON(respuesta).toString();

                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("EL MEDIDOR NO SE ENCUENTRA REGISTRADO");

                }
            } catch (NoResultException e) {
                respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
                respuesta.setMensaje("MEDIDOR NO EXISTE");
            } catch (Exception ex) {
                respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
                respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());

            }
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "cargarMedidorConUltimoMovimiento.htm")
    public @ResponseBody
    String cargarMedidorConUltimoMovimiento(ModelMap modelo, HttpServletRequest request) throws Exception {
        String codigoMedidor = request.getParameter("id").toString().trim();
        TbMedidor medidorTemporalFlujo;
        TO_Respuesta respuesta = new TO_Respuesta();
        TO_MedidorUltimoMovimiento toMUM;
        String mensaje = "";
        if (codigoMedidor.length() > 0) {
            try {
                medidorTemporalFlujo = this.gestionDelegate.buscarMedidor(codigoMedidor);
                if (medidorTemporalFlujo != null) {
                    List<TableBeanBinding_MovimientoMedidor> listMovimientos = gestionDelegate.buscarListaMovimientosMedidor(medidorTemporalFlujo);
                    TableBeanBinding_MovimientoMedidor ultMovimiento = null;
                    int cantMovimientos = 0;
                    if (listMovimientos != null && !listMovimientos.isEmpty()) {
                        cantMovimientos = listMovimientos.size();
                        ultMovimiento = listMovimientos.get(0);//Se escoge el primero porque la lista devuelve ordenados por fecha descendemente
                    } else {
                        mensaje = "MEDIDOR ENCONTRADO " + codigoMedidor + " NO PRESENTA MOVIMIENTOS PARA REGISTRAR PRUEBA DE CONTRASTACION";
                    }
                    List<TableBeanBinding_PruebaCMedidor> listaPruebas = gestionDelegate.buscarListaPruebasContMedidor(medidorTemporalFlujo);
                    TbSuministro suministro_actual = null;
                    try {
                        suministro_actual = this.gestionDelegate.buscarClienteActualMedidor(medidorTemporalFlujo);
                    } catch (Exception e) {
                        suministro_actual = null;
                    }
                    toMUM = new TO_MedidorUltimoMovimiento();
                    toMUM.setIdMedidor(medidorTemporalFlujo.getIdMedidor());
                    toMUM.setNumInscripcion(suministro_actual != null ? suministro_actual.getNumInscripcion() : -1);
                    toMUM.setTitular(suministro_actual != null ? suministro_actual.getNombreTitularSuministro() : "NO HAY TITULAR ASOCIADO AL MEDIDOR");
                    toMUM.setDireccion(suministro_actual != null ? HelperCadenas.convierteComillasQuotHtml(suministro_actual.getDireccionTitularSuministro()) : "NO HAY DIRECCION ASOCIADA");
                    toMUM.setUltimoMovimiento(ultMovimiento);
                    toMUM.setCantMovimientos(cantMovimientos);
                    toMUM.setIdEstadoMedidor(medidorTemporalFlujo.getIdEstadoMedidorT());
                    toMUM.setDescEstadoMedidor(medidorTemporalFlujo.getIdEstadoMedidorT() != null && !medidorTemporalFlujo.getIdEstadoMedidorT().isEmpty() ? Parametro.getEstadoMedidor(medidorTemporalFlujo.getIdEstadoMedidorT()).getDescripcion() : "");
                    toMUM.setCantPruebas((listaPruebas != null && !listaPruebas.isEmpty()) ? listaPruebas.size() : 0);
                    toMUM.setTieneMovimientos(cantMovimientos > 0);
                    toMUM.setIdDiametro(medidorTemporalFlujo.getIdDiametroT());
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setData(JSONSerializer.toJSON(toMUM).toString());
                    respuesta.setMensaje(mensaje.length() == 0 ? "MEDIDOR ENCONTRADO." : mensaje);
                    return JSONSerializer.toJSON(respuesta).toString();

                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("EL MEDIDOR NO SE ENCUENTRA REGISTRADO");

                }
            } catch (NoResultException e) {
                respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
                respuesta.setMensaje("MEDIDOR NO EXISTE");
                verlog.debug("cargarMedidorConUltimoMovimiento.htm ---> " + e.getMessage());
            } catch (Exception ex) {
                respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
                respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
                verlog.debug("cargarMedidorConUltimoMovimiento.htm", ex);
            }
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    //******Luicox

    @RequestMapping(value = "actualizarMedidor.htm")
    public @ResponseBody
    String actualizarMedidor(HttpServletRequest request) throws Exception {
        String id_marca = request.getParameter("idMarca");
        String id_modelo = request.getParameter("idModelo");
        String MsgPaginas = "";
        TO_Respuesta respuesta = new TO_Respuesta();

        try {
            TbMedidor medidorTemporalFlujo;
            medidorTemporalFlujo = gestionDelegate.buscarMedidor(request.getParameter("id").trim());
            medidorTemporalFlujo.setIdCondicionIngresoT(request.getParameter("Condicion"));
            medidorTemporalFlujo.setIdTipoMedidorT(request.getParameter("tipoMedi"));
            medidorTemporalFlujo.setIdLugarFabricacionT(request.getParameter("Lugar"));
            medidorTemporalFlujo.setIdSubtipoMedidorT(request.getParameter("subTipo"));
            medidorTemporalFlujo.setIdClaseMedidorT(request.getParameter("clase"));
            medidorTemporalFlujo.setIdProcedenciaT(request.getParameter("proceden"));
            medidorTemporalFlujo.setIdCapacidadMedidorT(request.getParameter("capaci"));
            medidorTemporalFlujo.setIdDiametroT(request.getParameter("diam"));
            medidorTemporalFlujo.setIdTipoTransmisionT(request.getParameter("Transmi"));
            medidorTemporalFlujo.setIdTipoEsferaT(request.getParameter("esfer"));
            medidorTemporalFlujo.setIdColorMedidorT(request.getParameter("color"));
            medidorTemporalFlujo.setIdSentidoFlujoT(request.getParameter("flujo"));
            medidorTemporalFlujo.setIdMaterialMedidorT(request.getParameter("materi"));
            medidorTemporalFlujo.setIdTipoLecturaT(request.getParameter("tipoLectura"));
            medidorTemporalFlujo.setAnio(request.getParameter("fecha"));
            medidorTemporalFlujo.setNumPrecinto(request.getParameter("precin"));
            medidorTemporalFlujo.setIdTipoMedicionMedidorT(request.getParameter("idTipoMediMedidor"));
            medidorTemporalFlujo.setIdEstadoConservacionT(request.getParameter("idEstadoConservacion"));
            medidorTemporalFlujo.setIdTipoUvmT(request.getParameter("idTipoUVM"));
            medidorTemporalFlujo.setIdTipoCertificadoAprobacionT(request.getParameter("idTipoCertificadoAprobacion"));
            medidorTemporalFlujo.setIdFabricanteMedidorT(request.getParameter("fabricante"));
            medidorTemporalFlujo.setIdAlcanceMedidorT(request.getParameter("alcance"));
            medidorTemporalFlujo.setPmaMedidor(Util_Request.getBigDecimal(request, "pma"));
            medidorTemporalFlujo.setTmaMedidor(Util_Request.getBigDecimal(request, "tma"));
            medidorTemporalFlujo.setIdSensibilidadMedidorT(request.getParameter("sensibilidad"));
            medidorTemporalFlujo.setIdTipoVerificacion(request.getParameter("idTipoVerificacionMedidor"));
            medidorTemporalFlujo.setIdTipoSolicitanteVerificacion(request.getParameter("idTipoSolicitanteVerificacionMedidor"));
            medidorTemporalFlujo.setNroCertificadoVerificacion(request.getParameter("nroCertificadoVerificacion"));
            medidorTemporalFlujo.setFechaVerificacion(Util_Request.getDate(request, "fechaVerificacion"));
            BigDecimal errorRelativoQPermanente = Util_Request.getBigDecimal(request, "errorRelativoQPermanente");
            if(errorRelativoQPermanente != null) {
                medidorTemporalFlujo.setErrorRelativoQPermanente(errorRelativoQPermanente.setScale(2, RoundingMode.HALF_UP));
            }
            BigDecimal errorRelativoQTransicion = Util_Request.getBigDecimal(request, "errorRelativoQTransicion");
            if(errorRelativoQTransicion != null) {
                medidorTemporalFlujo.setErrorRelativoQTransicion(errorRelativoQTransicion.setScale(2, RoundingMode.HALF_UP));
            }
            BigDecimal errorRelativoQMinimo = Util_Request.getBigDecimal(request, "errorRelativoQMinimo");
            if(errorRelativoQMinimo != null) {
                medidorTemporalFlujo.setErrorRelativoQMinimo(errorRelativoQMinimo.setScale(2, RoundingMode.HALF_UP));
            }
            medidorTemporalFlujo.setIdResultadoT(request.getParameter("idTipoResultadoVerificacion"));
            MsgPaginas = verificarDatos(medidorTemporalFlujo, id_marca, id_modelo);
            if (MsgPaginas.isEmpty()) {
                if (gestionDelegate.esMedidorRobado(medidorTemporalFlujo.getIdMedidor())) {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("NO SE PUEDE ACTUALIZAR MEDIDOR DEBIDO A QUE HA SIDO REPORTADO COMO ROBADO");
                } else {
                    gestionDelegate.actualizarMedidor(medidorTemporalFlujo);
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setMensaje("EL MEDIDOR SE ACTUALIZ&Oacute; CORRECTAMENTE");
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje(MsgPaginas);
            }
            return JSONSerializer.toJSON(respuesta).toString();
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "guardarMovimiento.htm")
    public @ResponseBody
    String guardarMovimiento(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        String msgPaginas = "";
        TbMovimientoMedidor movimientoTemporal = new TbMovimientoMedidor();
        movimientoTemporal.setNumMovimiento(request.getParameter("idMov") != null ? Integer.parseInt(request.getParameter("idMov").trim()) : null);
        movimientoTemporal.setIdMotivoT(request.getParameter("Motiv").trim());
        try {
            if (request.getParameter("fecha").toString().trim().length() > 0) {
                //Date fec = new Utiles_Fecha_Cliente(request.getParameter("fecha").toString().trim()).getDate();
                movimientoTemporal.setFecha(Util_Request.getDate(request, "fecha"));
            }
            movimientoTemporal.setIdTipoMovimientoT(Util_Request.getString(request, "tipoMov"));
            movimientoTemporal.setProyecto(Util_Request.getStringUpper(request, "proyecto"));
            movimientoTemporal.setDocReferencia(Util_Request.getStringUpper(request, "DocRef"));

            TbMedidor medidortemporal = gestionDelegate.buscarMedidor(request.getParameter("idMed").toString().trim());
            movimientoTemporal.setTbMedidor(medidortemporal);
            msgPaginas = verificarDatosTbMovimiento(movimientoTemporal, medidortemporal);
            if (medidortemporal != null) {
                if (movimientoTemporal.getIdTipoMovimientoT().equals(Parametro.IdTipoMovimientoMedidorT_INGRESO.toString()) && //Tipo Movimiento INGRESO
                        gestionDelegate.esMedidorRobado(medidortemporal.getIdMedidor())) {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("No se puede guardar movimiento del medidor " + medidortemporal.getIdMedidor() + " debido a que ha sido reportado como robado");
                } else if (msgPaginas.isEmpty()) {
                    if (movimientoTemporal.getNumMovimiento() == null) {
                        gestionDelegate.registrarMovimientoMedidor(movimientoTemporal);
                        //gestionDelegate.actualizarUltimoMovimiento(movimientoTemporal);
                        respuesta.setId(TO_Respuesta.EXITO);
                        respuesta.setData(movimientoTemporal.getNumMovimiento().toString());
                        msgPaginas = "Se guard&oacute; el Movimiento satisfactoriamente";
                        respuesta.setMensaje(msgPaginas);
                    } else {
                        gestionDelegate.actualizarMovimientoMedidor(movimientoTemporal);
                        msgPaginas = "Los cambios se Actualizaron satisfactoriamente";
                        respuesta.setId(TO_Respuesta.EXITO);
                        respuesta.setMensaje(msgPaginas);
                    }
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                msgPaginas = "Medidor No Existe";
                respuesta.setMensaje(msgPaginas);
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            msgPaginas = "EXCEPCI&Oacute;N: Al Actualizar," + ex.toString();
            respuesta.setMensaje(msgPaginas);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "eliminaMovimiento.htm")
    public @ResponseBody
    String eliminarMovimiento(ModelMap model, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Integer idMovimiento = Util_Request.getInt(request, "id");
            TbMovimientoMedidor tb = gestionDelegate.buscarMovimientoMedidor(idMovimiento);
            if (tb == null) {
                throw new ExceptionComercial("El movimiento no existe");
            }
            List<TbMantenimiento> mantenimientos = gestionDelegate.buscarMantenimientosDesdeMovimientos(idMovimiento);
            if (mantenimientos != null && !mantenimientos.isEmpty()) {
                throw new ExceptionComercial("El movimiento no se puede eliminar debido a que tiene mantenimientos");
            }

            List<TbPruebaContrastacion> pruebas = gestionDelegate.buscarPruebasContrastacionDesdeMovimientos(idMovimiento);
            if (pruebas != null && !pruebas.isEmpty()) {
                throw new ExceptionComercial("El movimiento no se puede eliminar debido a que tiene pruebas de contrastaciON");
            }

            gestionDelegate.eliminarMovimientoMedidor(tb);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("El Movimiento se ELIMIN&Oacute; satisfactoriamente");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N :" + ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "declararMedidorInoperativo.htm")
    public @ResponseBody
    String declararMedidorInoperativo(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        TbMedidoresInoperativos tbMedidoresInoperativos;
        TbMedidor tbMedidor;
        try {
            String medidor = "", motivo = "", fecha = "", observacion = "", movimiento = "";
            medidor = Util_Request.getString(request, "medidor");
            motivo = Util_Request.getString(request, "motivo");
            fecha = Util_Request.getString(request, "fecha");
            observacion = Util_Request.getString(request, "observacion");
            movimiento = Util_Request.getString(request, "movimiento");

            tbMedidoresInoperativos = new TbMedidoresInoperativos();
            tbMedidoresInoperativos.setIdMotivoT(motivo);
            tbMedidoresInoperativos.setObservacion(observacion);
            tbMedidoresInoperativos.setNumMovimiento(Integer.parseInt(movimiento));
            tbMedidoresInoperativos.setFecha(Fecha.getDate(fecha));
            tbMedidoresInoperativos.setVigente(Boolean.TRUE);
            tbMedidor = new TbMedidor();
            tbMedidor.setIdMedidor(medidor);

            gestionDelegate.declararMedidorInoperativo(tbMedidor, tbMedidoresInoperativos);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("EL MEDIDOR SE HA DECLARADO INOPERATIVO SATISFACTORIAMENTE");
        } catch (ParseException ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: La fecha es inválida, " + ex.toString());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "declararMedidorOperativo.htm")
    public @ResponseBody
    String declararMedidorOperativo(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String idMedidor = request.getParameter("medidor");
//            gestionDelegate.eliminarMedidorInoperativo(idMedidor);
            gestionDelegate.declararMedidorOperativo(idMedidor);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("Medidor paso a Estado OPERATIVO");
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "cargaTablaPlanesMantto.htm")
    public @ResponseBody
    String cargaTablaPlanesMantto(ModelMap modelo, HttpServletRequest req) {
        String tipoPlan = req.getParameter("tipoPlan");



        Integer anio = Util_Request.getInt(req, "anio");
        Integer mes = Util_Request.getInt(req, "mes");
//        Integer id_provincia = Util_Request.getInt(req, "id_region");
//        Integer id_distrito = Util_Request.getInt(req, "id_zona");


        TO_Respuesta rpta = new TO_Respuesta();
        List<TableBeanBinding_CabPlanMantenimiento> listaTablas = new ArrayList<TableBeanBinding_CabPlanMantenimiento>();
        try {
            listaTablas = gestionDelegate.buscarListaPlanMantenimiento(tipoPlan, anio, mes);
            if (listaTablas.size() > 0) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE OBTUVO  " + listaTablas.size() + " PLAN(ES) DE MANTENIMIENTO, PERIODO : " + ((mes == -1) ? "TODOS LOS MESES" : "" + mes) + "-" + anio);
                JSONArray array = new JSONArray();

                for (TableBeanBinding_CabPlanMantenimiento row : listaTablas) {
                    JSONObject obj = new JSONObject();
                    obj.put("cantidad", row.getCantidad());
                    obj.put("fecha", row.getFecha());
                    obj.put("idTipoPlanT", row.getIdTipoPlanT());
                    obj.put("numPlanMantenimiento", row.getNumPlanMantenimiento());
                    array.add(obj);
                }
                rpta.setData(array.toString());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE OBTUVO RESULTADOS DE LA B&Uacute;SQUEDA, PERIODO NO PROCESADO");
            }
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N:" + ex.toString());

        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "CargaHistMed.htm")
    public @ResponseBody
    String cargaHistoricoMedidor(ModelMap modelo, HttpServletRequest request) {
        String num_inscripcion = request.getParameter("txtNroInsHM");
        TbSuministro suministro = null;
        TO_Respuesta respuesta = new TO_Respuesta();
        String ultimo_mov = "";
        boolean habilitar_nuevo = false;
        JSONObject obj = new JSONObject();
        String msg2 = "";
        try {
            suministro = gestionDelegate.buscarSuministro(num_inscripcion);
            TbCliente cliente = delegateCatastro.buscarPropietario(Long.parseLong(num_inscripcion));

            if (suministro != null) {
                if (suministro.getHabilitado()) {
                    List<TableBeanBinding_DetalleClienteMedidor> ldcm = gestionDelegate.buscarListaDetalleClienteMedidor(suministro);
                    if (ldcm.size() > 0 && ldcm.get(0) != null) {
                        modelo.put("id_medidor_ult", ldcm.get(0).getIdMedidor());
                        modelo.addAttribute("id_medidor_ult", ldcm.get(0).getIdMedidor());
                        ultimo_mov = ldcm.get(ldcm.size() - 1).getId_tipo_movimiento();
                    }
                    respuesta.setId(TO_Respuesta.EXITO);

                    obj.put("data", JSONSerializer.toJSON(helper.Utiles_Convert_Entidad_TO.convierteHistoricoMedidorATO(cliente, suministro, ldcm)).toString());

                    verlog.debug(">>>>" + ultimo_mov);

                    if ((ultimo_mov.equals(Parametro.IdTipoMovimientoT_RETIRO_TEMPORAL.getVal()) || ultimo_mov.equals(Parametro.IdTipoMovimientoT_RETIRO_DEFINITIVO.getVal()) || ldcm.size() == 0)) {
                        if (suministro.getIdTipoServicioT().equals(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal()) || suministro.getIdTipoServicioT().equals(Parametro.IdTipoServicioT_AGUA.getVal())) {
                            TbConexionAgua conexionAgua = delegateCatastro.buscarConexionAgua(Long.parseLong(num_inscripcion));
                            if (conexionAgua != null) {
                                if(!conexionAgua.getIdSituacionConaguaT().equals(Parametro.IdSituacionConexion_SIN_CONEXION.getVal())){
                                    habilitar_nuevo = true;
                                    respuesta.setMensaje(" SUMINISTRO ENCONTRADO ");
                                    msg2 = " SUMINISTRO ENCONTRADO ";
                                }else{
                                    msg2 = "LA SITUACIÓN DE LA CONEXIÓN DE AGUA ES: SIN CONEXIÓN";
                                }
                            } else {
                                msg2 = "EL SUMINISTRO NO TIENE CONEXIÓN DE AGUA";

                            }
                        } else {
                            msg2 = "EL SUMINISTRO NO CUENTA CON EL SERVICIO DE AGUA";

                        }
                    } else {
                        msg2 = " SUMINISTRO ENCONTRADO ";
                        habilitar_nuevo = true;
                        respuesta.setMensaje(" SUMINISTRO ENCONTRADO ");
                    }
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("EL SUMINISTRO SE ENCUENTRA ANULADO");
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje(" Suministro No encontrado");
            }
            obj.put("habilitar_nuevo", habilitar_nuevo);
            obj.put("msg2", msg2);

            respuesta.setData(JSONSerializer.toJSON(obj.toString()).toString());


        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn(ec.toString(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }
    //UUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUU

    public boolean existeMedidor(String codMedidor) {
        boolean guardar = false;
        String MsgPaginas;
        try {
            if (codMedidor.length() > 0) {
                if (codMedidor != null && !codMedidor.equals("")) {
                    TbMedidor medidor = gestionDelegate.buscarMedidor(codMedidor);
                    if (medidor != null) {
                        MsgPaginas = "Medidor ya se encuentra registrado";
                    } else {
                        guardar = true;
                    }
                } else {
                    MsgPaginas = "Ingrese el código del medidor";
                }
            } else {
                MsgPaginas = "Ingrese el código del medidor";
            }
        } catch (Exception e) {
            MsgPaginas = "ERROR:" + e.toString();
        }
        return guardar;
    }

    public String verificarDatos(TbMedidor tbMedidor, String id_marca, String id_modelo) {
        String cad = "";
        String MsgPaginas = "";
        try {
            if (tbMedidor == null) {
                MsgPaginas = "Medidor no válido";
                return MsgPaginas;
            }
            try {
                cad = tbMedidor.getIdMedidor();
            } catch (Exception e) {
                cad = "";
            }
            if (cad != null && !cad.trim().equals("")) {
                tbMedidor.setIdEstadoMedidorT(Parametro.IdEstadoMedidorT_OPERATIVO.getVal()); //"01");
            } else {
                MsgPaginas = "Número de medidor inválido";
                return MsgPaginas;
            }

            cad = tbMedidor.getIdCondicionIngresoT();
            if (cad == null || cad.trim().equals("-1")) {
                MsgPaginas = "Condición de Ingreso del medidor inválido";
                return MsgPaginas;
            }
            if (tbMedidor.getAnio() == null || tbMedidor.getAnio().trim().isEmpty() || tbMedidor.getAnio().trim().equals("-1")) {
                MsgPaginas = "Año de Fabricación del medidor inválido";
                return MsgPaginas;
            }

            cad = tbMedidor.getIdDiametroT();
            if (cad == null || cad.trim().equals("-1")) {
                MsgPaginas = "Diámetro Nominal del medidor inválido";
                return MsgPaginas;
            }
            TbModeloMarca tbModeloMarca = null;
            try {
                if (id_modelo.equals("-1") || id_marca.equals("-1")) {
                    tbModeloMarca = null;
                } else {
                    tbModeloMarca = buscarTbModeloMarca(id_modelo, id_marca);
                }
            } catch (Exception e) {
                tbModeloMarca = null;
            }
            if (tbModeloMarca != null) {
                tbMedidor.setTbModeloMarca(tbModeloMarca);
            } else {
                MsgPaginas = "Modelo del medidor inválido";
                return MsgPaginas;
            }
            cad = tbMedidor.getIdClaseMedidorT();
            if (cad == null || cad.trim().equals("-1")) {
                MsgPaginas = "Clase de medidor inválido";
                return MsgPaginas;
            }
            cad = tbMedidor.getIdProcedenciaT();
            if (cad == null || cad.trim().equals("-1")) {
                MsgPaginas = "Procedencia de medidor inválido";
                return MsgPaginas;
            }
            cad = tbMedidor.getIdCapacidadMedidorT();
            if (cad == null || cad.trim().equals("-1")) {
                MsgPaginas = "Capacidad de medidor inválido";
                return MsgPaginas;
            }
        } catch (Exception ex) {
            MsgPaginas = "ERROR  al obtener los datos...." + ex.toString();
            return MsgPaginas;
        }
        return MsgPaginas;
    }

    public TbModeloMarca buscarTbModeloMarca(String idModelo, String idMarca) throws Exception {
        TbModeloMarcaPK tbModeloMarcaPK = new TbModeloMarcaPK();
        tbModeloMarcaPK.setIdMarca(idMarca);
        tbModeloMarcaPK.setIdModelo(idModelo);
        TbModeloMarca modelo = null;
        List<TbModeloMarca> listaTbModeloMarca = gestionDelegate.buscarListaTbModeloMarca(new TbMarca(idMarca));
        for (TbModeloMarca o : listaTbModeloMarca) {
            if (o.getTbModeloMarcaPK().equals(tbModeloMarcaPK)) {
                modelo = o;
            }
        }
        return modelo;
    }

    public String verificarDatosTbMovimiento(TbMovimientoMedidor tmm, TbMedidor mt) {
        String MsgPaginas = "";
        try {
            String cad;
            tmm.setTbMedidor(mt);
            cad = tmm.getIdTipoMovimientoT();
            if (cad == null || cad.trim().equals("-1")) {
                MsgPaginas = "Tipo de Movimiento inválido";
                return MsgPaginas;
            }
            cad = tmm.getIdMotivoT();
            if (cad == null || cad.trim().equals("-1")) {
                MsgPaginas = "Motivo de Movimiento inválido";
                return MsgPaginas;
            }
            if (tmm.getFecha() == null) {
                MsgPaginas = "Fecha del Movimiento inválido";
                return MsgPaginas;
            }
        } catch (Exception e) {
            MsgPaginas = "ERROR: " + e.toString();
            return MsgPaginas;
        }
        return MsgPaginas;
    }
//**********************************************************************************
//**********************************************************************************
//**********************************************************************************

    @RequestMapping(value = "guardarObjetoTipo.htm")
    public @ResponseBody
    String guardarObjetoTipo(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String idTabla = Util_Request.getString(request, "idTabla");
            String idObjetoTipo = Util_Request.getString(request, "idObjetoTipo");
            String descripcion = Util_Request.getString(request, "descripcion");
            String abreviatura = Util_Request.getString(request, "abreviatura");
            boolean esNuevo = Util_Request.getBoolean(request, "nuevo");
            TbObjetoTipoPK tbObjetoTipoPK = new TbObjetoTipoPK(idTabla, idObjetoTipo);
            TbObjetoTipo tbObjetoTipo = new TbObjetoTipo(tbObjetoTipoPK);
            tbObjetoTipo.setDescripcion(descripcion);
            tbObjetoTipo.setAbreviatura(abreviatura);
            gestionDelegate.registrarActualizarTbObjetoTipo(tbObjetoTipo, esNuevo);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE GUARD&Oacute; SATISFACTORIAMENTE");
        } catch (ExceptionComercial ec) {
            verlog.warn("guardarObjetoTipo.htm --------- " + ec.getMessage(), ec);
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
        } catch (RuntimeException re) {
            verlog.warn(re.toString(), re);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(re.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "eliminarObjetoTipo.htm")
    public @ResponseBody
    String eliminarObjetoTipo(HttpServletRequest request) {
        String idTabla = Util_Request.getString(request, "idTablaTipo");
        String idObjetoTipo = Util_Request.getString(request, "idObjetoTipo");
        TbObjetoTipoPK tbObjetoTipoPK = new TbObjetoTipoPK(idTabla, idObjetoTipo);
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            gestionDelegate.eliminarObjetoTablaTipo(tbObjetoTipoPK);
            respuesta.setMensaje("SE ELIMIN&Oacute; SATISFACTORIAMENTE");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            verlog.warn("eliminarObjetoTipo.htm --------- " + ec.getMessage(), ec);
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
        } catch (RuntimeException re) {
            verlog.warn(re.toString(), re);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(re.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }
    //Codigo para Reportes******************************************************

    @RequestMapping(value = "generarReporteMedidores.htm")
    public @ResponseBody
    String generarReporteMedidores(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) throws Exception {
        String parametros_request = Util_Request.getString(req, "parametros");
        String format = Util_Request.getString(req, "format");
        JSONArray array_parametros = JSONArray.fromObject(parametros_request);
        int nro_rep = Util_Request.getInt(req, "nro_rep");        
        Map parametros = Utiles_Varios.obtenerParametrosRequestFromArrayJSON(array_parametros);        
        if (format.equals("xls")) {
            parametros.put("flag_excel", true);
        } else if (format.equals("pdf")) {
            parametros.put("flag_excel", false);
        }
        try {
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());            
            verlog.info("nro reporte: "+ nro_rep);
            switch (nro_rep) {
                case 1:
                    visualizarReporteWeb("pdf", parametros, "Rep_Cmed_EstadisticoMedidores", req, res, "RESUMEN MEDIDORES", false);
                    break;
                case 2:
                    visualizarReporteWeb(format, parametros, "Rep_Cmed_PadronMedidores", req, res, "MEDIDORES INSTALADOS", false);
                    break;
                case 3://noo hay buenos datos para formar
                    visualizarReporteWeb("pdf", parametros, "Rep_Cmed_MedidoresEnMantenimiento", req, res, "MEDIDORES EN MANTENIMIENTO", false);
                    break;
                case 4://envio datos por la puras
                    visualizarReporteWeb("pdf", parametros, "Rep_Cmed_CantidadMedidoresPorDiametroSituacion", req, res, "RESUMEN MEDIDORES DIAMETRO", false);//rebizar data
                    break;
                case 5://envio datos por la puras
                    visualizarReporteWeb("pdf", parametros, "Rep_Cmed_ConexionActivaCortadaPorZonal", req, res, "CONEXIONES ACTIVAS CORTADAS", false);
                    break;
                case 6://correcto
                    visualizarReporteWeb("pdf", parametros, "Rep_Cmed_PruebasContrastacion_por_region", req, res, "PRUEBAS DE CONTRASTACION", false);//exiten resultados 02,03
                    break;
                case 7://correcto pero me falta data de medidores descartados
                    visualizarReporteWeb("pdf", parametros, "Rep_Cmed_MedidoresDescartados", req, res, "MEDIDORES DESCARTADOS", false);
                    break;
                case 8://correcto select * from sp_cmed_datosclientesmedidoresporfecha(2000,01,1,1)
                    visualizarReporteWeb("pdf", parametros, "Rep_Cmed_EstadisticoMedidores_Antiguedad", req, res, "MEDIDORES ANTIGUOS", false);
                    break;
                case 9:
                    visualizarReporteWeb("pdf", parametros, "Rep_Cmed_PlanMantenimientos", req, res, "PLAN DE MANTENIMIENTOS", false);
                    break;
//                case 10:
//                    visualizarReporteWeb("pdf", parametros, "Rep_Cmed_PruebasContrastacion_por_region", req, res, "PRUEBAS CONTRASTACION REGION (" + parametros.get("MES") + "/" + parametros.get("ANIO") + ")");
//                    break;
                case 11:                    
                    parametros.put("MES_NOMBRE",Funciones.getNombreMes(Integer.parseInt(parametros.get("MES").toString())));
                    parametros.put("MES_FINAL_NOMBRE",Funciones.getNombreMes(Integer.parseInt(parametros.get("MES_FINAL").toString())));                    
                    visualizarReporteWeb(format, parametros, "Rep_Cmed_PruebasContrastacion_por_reclamo", req, res, "PRUEBAS CONTRASTACION POR RECLAMO", false);
                    break;
                case 12:
                    visualizarReporteWeb(format, parametros, "Rep_Cmed_EstadisticaMensualContrastaciones", req, res, "ESTADISTICA MENSUAL DE CONTRASTACIONES(" + parametros.get("MES") + "/" + parametros.get("ANIO") + ")", false);
                    break;
                case 13:
                    visualizarReporteWeb("pdf", parametros, "Rep_Cmed_PruebasContrastacion_por_region_asignados", req, res, "PRUEBAS_CONTRASTACION REGION ASIGNADOS ", false);
                    break;
                case 14:
                    visualizarReporteWeb("pdf", parametros, "Rep_Cmed_MedidoresSinAsignar_Usados", req, res, "MEDIDORES SIN ASIGNAR USADOS", false);
                    break;
                case 15:
                    visualizarReporteWeb("pdf", parametros, "Rep_Cmed_Medidores_CambioKit", req, res, "PRUEBAS CON CAMBIO KIT", false);
                    break;
                case 16:
                    visualizarReporteWeb("pdf", parametros, "Rep_Cmed_MedidoresDescartadosByFecha", req, res, "MEDIDORES DESCARTADOS POR FECHA", false);
                    break;
                case 17:
                    visualizarReporteWeb("pdf", parametros, "Rep_Cmed_Medidores_CambioKitByFecha", req, res, "PRUEBAS CON CAMBIO KIT", false);
                    break;
                case 18:
                    visualizarReporteWeb("pdf", parametros, "Rep_Cmed_MedidoresEnviadosLaboratorioByFecha", req, res, "MEDIDORES ENVIADOS AL LABORATORIO POR FECHA", false);
                    break;
                case 19:
                    visualizarReporteWeb("pdf", parametros, "Rep_Cmed_HistoricoMedidoresSuministro", req, res, "HISTÓRICO MEDIDORES DE SUMINISTRO", false);
                    break;
                case 20:
                    visualizarReporteWeb("pdf", parametros, "Rep_Cmed_ListadoMedidoresRobados", req, res, "LISTADO DE MEDIDORES ROBADOS", false);
                    break;
                case 21:
                    visualizarReporteWeb("pdf", parametros, "Rep_MedidoresSinAsignar_por_DIametro", req, res, "DETALLE DE MEDIDORES NO ASIGNADOS POR DIAMETRO", false);
                    break;
                case 22:
                    visualizarReporteWeb(format, parametros, "Rep_Cmed_MedidoresManipuladosSegunPruebaAfericion", req, res, "MEDIDORES MANIPULADOS SEGUN PRUEBA AFERICION", false);
                    break;
                case 23:
                    visualizarReporteWeb(format, parametros, "Rep_Cmed_SituacionMedidoresPorSector", req, res, "SITUACION DE MEDIDORES POR SECTOR", false);
                    break;
                case 24:
                    visualizarReporteWeb(format, parametros, "Rep_Cmed_EstadoSituacionalMedidoresContrastacion", req, res, "ESTADO SITUACIONAL DE MEDIDORES EN PROCESO DE CONTRASTACION", false);
                    break;
                case 25:
                    parametros.put("MES_NOMBRE", Funciones.getNombreMes(Integer.parseInt(parametros.get("MES").toString())));
                    parametros.put("MES_FINAL_NOMBRE", Funciones.getNombreMes(Integer.parseInt(parametros.get("MES_FINAL").toString())));
                    visualizarReporteWeb(format, parametros, "Rep_Cmed_PruebasContrastacion_por_mantenimiento", req, res, "PRUEBAS CONTRASTACION POR MANTENIMIENTO", false);
                    break;
                case 26:
                    visualizarReporteWeb(format, parametros, "Rep_Cmed_ParqueMedidores", req, res, "PARQUE_DE_MEDIDORES", true);
                    break;
                case 27:
                    visualizarReporteWeb(format, parametros, "Rep_Cmed_VerificacionMedidoresRegistrados", req, res, "VERIFICACION_MEDIDORES_REGISTRADOS", false);
                    break;    
            }
        } catch (Exception ex) {
            verlog.debug(ex.getMessage());
            throw ex;
        }
        return "#";
    }

    public void visualizarReporteWeb(String tipo_doc, Map parametros, String nomReporte, HttpServletRequest req, HttpServletResponse res, String fileName, Boolean comprimido) {
        try {
            this.generarReporteWeb(tipo_doc, parametros, nomReporte + ".jasper", req, res, fileName, comprimido);
        } catch (Exception ex) {
            verlog.warn("ControladorCotrolMedidores, visualizarReporteWeb-->" + ex.toString());
        }
    }

    public void generarReporteWeb(String tipo, Map<String, String> params, String reporte, HttpServletRequest req, HttpServletResponse res, String fileName, Boolean comprimido) throws ClassNotFoundException {
        File outputArchivo = null;
        if (comprimido) {
            String nombreArchivo = fileName + "." + tipo.trim();
            String rutaArchivo = directorio_tmp + nombreArchivo;
            outputArchivo = new File(rutaArchivo);
        }
        
        if (tipo.trim().equalsIgnoreCase("pdf")) {
            tipo = "application/pdf";
        } else if (tipo.trim().equalsIgnoreCase("txt")) {
            tipo = "text/html";
        } else if (tipo.trim().equalsIgnoreCase("xls")) {
            tipo = "application/vnd.ms-excel";
        }
        try {
            JRExporter exporter = null;
            JasperPrint jasperPrint = gestionDelegate.generarReporte(reporte, params);

            HttpServletResponse response = res;
            HttpServletRequest request = req;

            if ("application/pdf".equals(tipo)) {
                if(req.getQueryString().indexOf("&visorpdf") == -1){
                    response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + ".pdf\";");
                }else{
                    response.setHeader("x-frame-options", "SAMEORIGIN");
                }
                response.setContentType(tipo);
                exporter = new JRPdfExporter();
                exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                if (comprimido) {
                    exporter.setParameter(JRExporterParameter.OUTPUT_FILE, outputArchivo);
                } else {
                    exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, response.getOutputStream());
                }
            } else if ("text/html".equals(tipo)) {
                exporter = new JRHtmlExporter();
                exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, response.getWriter());
            } else if ("application/vnd.ms-excel".equals(tipo)) {
                response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + ".xls\";");
                response.setContentType(tipo);
                exporter = new JRXlsExporter();
                exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                if (comprimido) {
                    exporter.setParameter(JRExporterParameter.OUTPUT_FILE, outputArchivo);
                } else {
                    exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, response.getOutputStream());
                }
                exporter.setParameter(JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.FALSE);
                exporter.setParameter(JRXlsExporterParameter.IS_DETECT_CELL_TYPE, Boolean.TRUE);
                exporter.setParameter(JRXlsExporterParameter.IS_WHITE_PAGE_BACKGROUND, Boolean.FALSE);
                exporter.setParameter(JRXlsExporterParameter.IS_REMOVE_EMPTY_SPACE_BETWEEN_ROWS, Boolean.TRUE);
                // exporter.setParameter (JRXlsExporterParameter.IGNORE_PAGE_MARGINS, Boolean.TRUE); 
                /*
                 * JRXlsExporter exporter = new JRXlsExporter ();
                 * exporter.setParameter (JRExporterParameter.JASPER_PRINT,
                 * jasperPrint); exporter.setParameter
                 * (JRExporterParameter.OUTPUT_FILE_NAME, xlsFileName);
                 * exporter.setParameter
                 * (JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.TRUE);
                 * exporter.exportReport (); ----- ExporterXLS JRXlsExporter =
                 * new JRXlsExporter (); exporterXLS.setParameter
                 * (JRXlsExporterParameter.JA SPER_PRINT, impresion);
                 * exporterXLS.setParameter (JRXlsExporterParameter.OU
                 * TPUT_STREAM, outputByteArray); exporterXLS.setParameter
                 * (JRXlsExporterParameter.IS _ONE_PAGE_PER_SHEET,
                 * Boolean.FALSE); exporterXLS.setParameter
                 * (JRXlsExporterParameter.IS _AUTO_DETECT_CELL_TYPE,
                 * Boolean.TRUE); exporterXLS.setParameter
                 * (JRXlsExporterParameter.IS _WHITE_PAGE_BACKGROUND,
                 * Boolean.FALSE); exporterXLS.setParameter
                 * (JRXlsExporterParameter.IS _REMOVE_EMPTY_SPACE_BETWEEN_ROWS,
                 * Boolean.TRUE);
                 */
            }
            if (exporter != null) {
                exporter.exportReport();
            }
            if (comprimido) {
                if (outputArchivo.exists()) {
                    String comando = "tar -C " + directorio_tmp + " -czvf " + fileName + ".tar.gz " + outputArchivo.getName();
                    Process process = Runtime.getRuntime().exec(comando);
                    process.waitFor();
                }
                enviarArchivoComprimidoWeb(res, fileName + ".tar.gz");
                outputArchivo.deleteOnExit();
            }
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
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
                verlog.info("GENERACIÓN DE ARCHIVO TERMINADA");
                miFile.delete();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void generarArchivoTxtWeb(List<TableBeanBinding_DetalleMedidorZonaSICI> dat, HttpServletResponse res) throws ClassNotFoundException {
        try {
            String contentType = "text/plain";
            HttpServletResponse response = res;
            response.setContentType(contentType);
            response.setHeader("Content-Disposition", "attachment; filename=\"SICI.txt\";");
            ServletOutputStream out;
            try {
                out = response.getOutputStream();
                int nfila = dat.size();
                int ncol = 7;
                for (int i = 0; i < nfila; i++) {
                    String cade = "" + Utiles_Cadena.completaEspaciosInicio("" + dat.get(i).getRegion(), 2) + "|"
                            + Utiles_Cadena.completaEspaciosInicio("" + dat.get(i).getZona(), 2) + "|"
                            + Utiles_Cadena.completaEspaciosInicio("" + dat.get(i).getNumInscrip(), 8) + "|"
                            + Utiles_Cadena.completaEspaciosInicio("" + dat.get(i).getMedidor(), 15) + "|"
                            + Utiles_Cadena.completaEspaciosInicio("" + dat.get(i).getDiametro(), 2) + "|"
                            + Utiles_Cadena.completaEspaciosInicio(dat.get(i).getFechaInstalacion() == null ? "" : dat.get(i).getFechaInstalacion(), 10) + "|"
                            + Utiles_Cadena.completaCeros(dat.get(i).getLectura() + "", 8) + "|"
                            + Utiles_Cadena.completaEspaciosInicio("" + dat.get(i).getCapacidad(), 1) + "|"
                            + Utiles_Cadena.completaEspaciosInicio("" + dat.get(i).getUsuario(), 15) + "|"
                            + Utiles_Cadena.completaEspaciosInicio("" + dat.get(i).getTipoMov(), 2) + "|"
                            + Utiles_Cadena.completaEspaciosInicio("" + dat.get(i).getRutaLectura(), 8) + " \r\n";
                    out.write(cade.getBytes(), 0, cade.length());
                }
                out.flush();
                out.close();

            } catch (Exception ex) {
            }

        } finally {
        }
    }

    public Resource getRecurso() {
        Resource resource = null;
        try {

//            ApplicationContext appContext =
//                    new ClassPathXmlApplicationContext("/config/Spring-Reporter.xml");
//            ReporterService reporter = (ReporterService) appContext.getBean("reporterService");
//            ReporterService reporter = Utiles_Recursos.generarRecursoSpring("classpath:/report/");
            resource = Utiles_Recursos.generarRecursoSpring("report/");
        } catch (Exception e) {
        }
        return resource;
    }

    //Analisis de Consumos
    @RequestMapping(value = "cargarACConsultarEstadisticasConsumo.htm")
    public @ResponseBody
    void tablaEstadisticosDetalle(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) throws IOException {
        int provincia = 0, distrito = -1, sector = -1, zona = -1, via = -1, subgrupo = -1, categoria = -1;
        double volumen = 0;
        int start = 0;
        int total = 0;
        int total_pages = 0;
        int intpage = Util_Request.getInt(request, "page");
        int limit = Util_Request.getInt(request, "rows");

        String parametro_orden = Util_Request.getString(request, "sidx");
        String orden = Util_Request.getString(request, "sord");
        String fec_instalacion = "", periodo = "", prob_sub = "";
        String data = Util_Request.getString(request, "data");

        JSONObject fromObject = JSONObject.fromObject(data);

        periodo = fromObject.get("periodo").toString();
        String _provincia = fromObject.get("provincia").toString();
        provincia = Integer.parseInt(_provincia);
        String _distrito = fromObject.get("distrito").toString();
        distrito = Integer.parseInt(_distrito);

        String _sector = fromObject.get("sector").toString();
        if (_sector != null && !_sector.isEmpty()) {
            sector = Integer.parseInt(_sector);
        }
        String _zona = fromObject.get("zona").toString();
        if (_zona != null && !_zona.isEmpty()) {
            zona = Integer.parseInt(_zona);
        }
        String _via = fromObject.get("via").toString();
        if (_via != null && !_via.isEmpty()) {
            via = Integer.parseInt(_via);
        }
        String _subgrupo = fromObject.get("subgrupo").toString();
        if (_subgrupo != null && !_subgrupo.isEmpty()) {
            subgrupo = Integer.parseInt(_subgrupo);
        }
        String _categoria = fromObject.get("categoria").toString();
        if (_categoria != null && !_categoria.isEmpty()) {
            categoria = Integer.parseInt(_categoria);
        }
        String _volumen = fromObject.get("volumen").toString();
        if (_volumen != null && !_volumen.isEmpty()) {
            volumen = Integer.parseInt(_volumen);
        }

        fec_instalacion = fromObject.get("fec_instalacion").toString();
        prob_sub = fromObject.get("prob_sub").toString().equals("") ? "-1" : fromObject.get("prob_sub").toString();

        List<TableBeanBinding_EstadisticosConsumos> lista = null;

        total = this.gestionDelegate.getCantidadEstadisticosDetalle(provincia, distrito, sector, zona, via, subgrupo, categoria, volumen, fec_instalacion, periodo, prob_sub);
        //System.out.println("total getCantidadEstadisticosDetalle:\t" + total);
        if (total > 0) {
            double d = Math.ceil((double) (total) / (double) (limit));
            total_pages = (int) (d);
        } else {
            total_pages = 0;
        }

        if (intpage > total_pages) {
            intpage = total_pages;
        }
        start = limit * intpage - limit;

        if (start < 0) {
            start = 0;
        }

        JSONObject jsono = new JSONObject();
        jsono.put("total", total_pages);
        jsono.put("page", intpage);
        jsono.put("records", total);
        JSONArray jsa = new JSONArray();
        intpage--;
        try {
            lista = this.gestionDelegate.getEstadisticosDetalle(intpage, limit, parametro_orden, orden, provincia, distrito, sector, zona, via, subgrupo, categoria, volumen, fec_instalacion, periodo, prob_sub);
            try {
                //System.out.println("listaConsultarAnalisisEstadistico:\t" + lista.size());
                for (int i = 0; i < lista.size(); i++) {
                    JSONObject json = new JSONObject();
                    json.put("num_inscripcion", (lista.get(i).getNum_inscripcion().intValue() == 0) ? "" : "" + lista.get(i).getNum_inscripcion());
                    json.put("cod_catastral", (lista.get(i).getCod_catastral() == null) ? "" : lista.get(i).getCod_catastral());
                    json.put("nombre", (lista.get(i).getNombre() == null) ? "" : lista.get(i).getNombre());
                    json.put("reclamo_actual", "" + lista.get(i).isReclamo_actual());
                    json.put("situacion_con", (lista.get(i).getSituacion_con() == null) ? "" : lista.get(i).getSituacion_con());
                    json.put("estado_cliente", (lista.get(i).getEstado_cliente() == null) ? "" : lista.get(i).getEstado_cliente());
                    json.put("per_ini_usuario", (lista.get(i).getPer_ini_usuario() == null) ? "" : lista.get(i).getPer_ini_usuario());
                    json.put("per_fin_usuario", (lista.get(i).getPer_fin_usuario() == null) ? "" : lista.get(i).getPer_fin_usuario());
                    json.put("prob_subregistro", (lista.get(i).getProb_subregistro() == null) ? "" : lista.get(i).getProb_subregistro());
                    json.put("provincia", (lista.get(i).getProvincia() == 0) ? "" : "" + lista.get(i).getProvincia());
                    json.put("distrito", (lista.get(i).getDistrito() == 0) ? "" : "" + lista.get(i).getDistrito());
                    jsa.add(json);
                }
            } catch (Exception e) {
            }
        } catch (Exception ex) {
        }
        if (lista == null) {
            lista = new ArrayList<TableBeanBinding_EstadisticosConsumos>();
        }
        jsono.put("rows", jsa);
        response.setContentType("application/json");
        PrintWriter w = response.getWriter();
        w.write(JSONSerializer.toJSON(jsono).toString());
        w.flush();
    }

    @RequestMapping(value = "buscarMedidor_AdminHistMed.htm")
    public @ResponseBody
    String buscarMedidor_AdminHistMed(ModelMap modelo, HttpServletRequest req) {

        TO_Respuesta respuesta = new TO_Respuesta();
        String idMedidor = Util_Request.getString(req, "id");
        long num_inscripcion = Util_Request.getLong(req, "numInscr");
        JSONObject jsonObject = new JSONObject();
        try {
            TbMedidor obj = gestionDelegate.buscarMedidor(idMedidor);
            if (obj != null) {

                List<TO_ObjetoTipo> listaTipoHistTipoMovFiltrada = gestionDelegate.buscarListaTipoHistTipoMovFiltrada(num_inscripcion, obj.getIdMedidor());
                JSON toJSON = JSONSerializer.toJSON(listaTipoHistTipoMovFiltrada);

                jsonObject.element("idMedidor", "" + obj.getIdMedidor());
                String cap = "";
                for (TbObjetoTipo ob : servicioListas1.getListaCapacidad()) {
                    if (ob.getTbObjetoTipoPK().getIdObjetoTipo().equals(obj.getIdCapacidadMedidorT())) {
                        jsonObject.element("capacidad", "" + ob.getDescripcion());
                    }
                }
                for (TbObjetoTipo ob : servicioListas1.getListaCondicion()) {
                    if (ob.getTbObjetoTipoPK().getIdObjetoTipo().equals(obj.getIdCondicionIngresoT())) {
                        jsonObject.element("condicion", "" + ob.getDescripcion());
                    }
                }
                for (TbObjetoTipo ob : servicioListas1.getListaDiametro()) {
                    if (ob.getTbObjetoTipoPK().getIdObjetoTipo().equals(obj.getIdDiametroT())) {
                        jsonObject.element("diametro", "" + ob.getDescripcion());
                    }
                }
                jsonObject.element("modelo", "" + buscarTbModeloMarca(obj.getTbModeloMarca().getTbModeloMarcaPK().getIdModelo(), obj.getTbModeloMarca().getTbMarca().getIdMarca()).getDescripcion());
                jsonObject.element("marca", "" + obj.getTbModeloMarca().getTbMarca().getDescripcion());
                jsonObject.element("fechaFabMedidor", "" + obj.getAnio());
                jsonObject.element("listaTipoHistTipoMov", "" + toJSON);

                Long num_inscripcion_medidor = gestionDelegate.buscarSuministroAsignado(obj.getIdMedidor());
                jsonObject.element("numInscripcionUlt", "" + num_inscripcion_medidor);//getNumInscripcionUlt

                String idEstadoMedidorT = obj.getIdEstadoMedidorT();
                if (idEstadoMedidorT == null) {
                    throw new RuntimeException("FALTAN CAMPOS DEL MEDIDOR");
                }

                if (obj.getIdEstadoMedidorT().equals(Parametro.IdEstadoMedidorT_DESCARTADO.getVal())) {   // "02")) {
                    respuesta.setMensaje("EL MEDIDOR SE ENCUENTRA " + Parametro.IdEstadoMedidorT_DESCARTADO.getDescripcion());
                    respuesta.setId(TO_Respuesta.FRACASO);
                } else {
                    if (num_inscripcion_medidor != null && (num_inscripcion != num_inscripcion_medidor)) {
                        respuesta.setMensaje("El Medidor ya esta Asignado A una Persona");
                        respuesta.setId(TO_Respuesta.FRACASO);
                    } else {
                        respuesta.setMensaje("C&oacute;digo de Medidor encontrado");
                        respuesta.setId(TO_Respuesta.EXITO);
                    }
                }

            } else {
                respuesta.setMensaje("El Medidor No se Encuentra Registrado");
                respuesta.setId(TO_Respuesta.FRACASO);
                //   msg = "El Medidor No se Encuentra Registrado";
                jsonObject.element("idMedidor", "");
                jsonObject.element("capacidad", "");
                jsonObject.element("condicion", "");
                jsonObject.element("diametro", "");
                jsonObject.element("modelo", "");
                jsonObject.element("marca", "");
                jsonObject.element("fechaFabMedidor", "");
                jsonObject.element("numInscripcionUlt", "");
                jsonObject.element("btn_isEnabled", "disabled");
                List<TbObjetoTipo> listaTipoHistTipoMov = servicioListas1.getListaTipoHistTipoMov();
                List<TO_ObjetoTipo> lista = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(listaTipoHistTipoMov);
                JSON toJSON = JSONSerializer.toJSON(lista);
                jsonObject.element("listaTipoHistTipoMov", toJSON);
            }

            respuesta.setData(JSONSerializer.toJSON(jsonObject).toString());
        } catch (ExceptionComercial e) {
            respuesta.setMensaje("" + e.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
            verlog.warn(e.toString(), e);
        } catch (RuntimeException e) {
            respuesta.setMensaje("EXCEPCI&Oacute;N " + e.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn(e.toString(), e);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }

        //jsonObject.element("msg", msg);

    }

    @RequestMapping(value = "guardarHistMed.htm")
    public @ResponseBody
    String guardarHistMed(ModelMap modelo, HttpServletRequest req) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String id = req.getParameter("id");
            String numDetalle = req.getParameter("numDetalle");
            String cb_tipo_movAHM = req.getParameter("cb_tipo_movAHM");
            String fechaAHM = req.getParameter("fechaAHM");
            String lecturaAHM = req.getParameter("lecturaAHM");
            //String flag_retAHM = req.getParameter("flag_retAHM");
            Boolean flag_retAHM = Util_Request.getBoolean(req, "flag_retAHM") == null ? false : true;
            String cmb_motivoAHM = req.getParameter("cmb_motivoAHM");
            String rut_lecturaAHM = req.getParameter("rut_lecturaAHM");
            String ubicacionAHM = req.getParameter("ubicacionAHM");
            String numInscripcionAHM = req.getParameter("numInscripcionAHM");
//            String flag_punterogirandoAHM = req.getParameter("flag_punterogirandoAHM");
//            String flag_precintoseguridadAHM = req.getParameter("flag_precintoseguridadAHM");
//            String flag_visorlecturaAHM = req.getParameter("flag_visorlecturaAHM");
            Boolean flag_punterogirandoAHM = Util_Request.getBoolean(req, "flag_punterogirandoAHM") == null ? false : true;
            Boolean flag_precintoseguridadAHM = Util_Request.getBoolean(req, "flag_precintoseguridadAHM") == null ? false : true;
            Boolean flag_visorlecturaAHM = Util_Request.getBoolean(req, "flag_visorlecturaAHM") == null ? false : true;
            String cb_tipocajaAHM = req.getParameter("cb_tipocajaAHM");
            String cb_estadocajaAHM = req.getParameter("cb_estadocajaAHM");
            String txtobser = req.getParameter("txtObsAHM");
            String idusuario = servicioUsuario.getDniUsuario();
            TbDetalleClienteMedidorHistorico objDetalleM;
            if (numDetalle.equals("")) {
                objDetalleM = new TbDetalleClienteMedidorHistorico();
                TbMedidor miMedidor = gestionDelegate.buscarMedidor(id.trim());
                if (miMedidor == null) {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("EL c&Oacute;digo de medidor no existe");
                    return JSONSerializer.toJSON(respuesta).toString();
                }

                if (!cb_tipo_movAHM.equals(Parametro.IdTipoMovimientoT_RETIRO_DEFINITIVO.toString()) && gestionDelegate.esMedidorRobado(id.trim())) {
                    throw new ExceptionComercial("NO SE PUEDE GUARDAR EL MOVIMIENTO DEL MEDIDOR " + id.trim() + " DEBIDO A QUE SE HA REPORTADO COMO ROBADO");
                }

                objDetalleM.setIdMedidor("" + miMedidor.getIdMedidor());

                TbSuministro sum_obj = gestionDelegate.buscarSuministro(numInscripcionAHM);
                objDetalleM.setNumInscripcion(sum_obj.getNumInscripcion());
                objDetalleM.setIdDistrito(sum_obj.getIdDistrito());
                objDetalleM.setIdProvincia(sum_obj.getIdProvincia());
            } else {
                objDetalleM = gestionDelegate.buscarTbDetalleClienteMedidor(Integer.parseInt(numDetalle));
            }

            objDetalleM.setLecturaInicial(Integer.parseInt(lecturaAHM));
            objDetalleM.setRutaLectura(0);
            objDetalleM.setIdUbicacionMedidorT(ubicacionAHM);
            objDetalleM.setIdMotivoT(cmb_motivoAHM);
            objDetalleM.setIdTipoMovT(cb_tipo_movAHM);
            objDetalleM.setFlagDefinitivo(flag_retAHM);
            objDetalleM.setFlagPunteroGirando(flag_punterogirandoAHM);
            objDetalleM.setFlagPrecintoSeguridad(flag_precintoseguridadAHM);
            objDetalleM.setFlagVisorImposibilidadLectura(flag_visorlecturaAHM);
            objDetalleM.setIdTipoCajaT(cb_tipocajaAHM.trim());
            objDetalleM.setIdEstadoCajaMedidorT(cb_estadocajaAHM.trim());
            objDetalleM.setObservaciones(txtobser == null ? "" : txtobser.trim().toUpperCase());
            objDetalleM.setFechaInstalacion(Fecha.getDate(fechaAHM));
            objDetalleM.setFechaProceso(Calendar.getInstance().getTime());
            objDetalleM.setUsuario(idusuario);
            if (numDetalle.equals("")) {
                String msg_BBDD = gestionDelegate.registrarTbDetalleClienteMedidor(objDetalleM);
                if (msg_BBDD.split("::")[0].equals("Exito")) {
                    TbSecuenciaLectura secuenciaLectura = delegateMedicion.buscar_TbSecuenciaLectura(Long.parseLong(numInscripcionAHM));
                    respuesta.setId(TO_Respuesta.EXITO);
                    if (secuenciaLectura != null) {
                        respuesta.setMensaje("EL DETALLE SE GUARD&Oacute; SATISFACTORIAMENTE. " + msg_BBDD.split("::")[1]);
                    } else {
                        respuesta.setMensaje("EL DETALLE SE GUARD&Oacute; SATISFACTORIAMENTE." + msg_BBDD.split("::")[1] + "<br/>NO OLVIDE ASIGNAR UNA SECUENCIA DE LECTURA AL SUMINISTRO ");
                    }
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje(msg_BBDD.toUpperCase());
                }

            } else {
                gestionDelegate.actualizarTbDetalleClienteMedidor(objDetalleM);
                if (cb_tipo_movAHM.equals(Parametro.IdTipoMovimientoT_RETIRO_DEFINITIVO.getVal())
                        || cb_tipo_movAHM.equals(Parametro.IdTipoMovimientoT_RETIRO_TEMPORAL.getVal())) {
                    gestionDelegate.actualizarSecuenciaLecturaHabilitada(Long.parseLong(numInscripcionAHM), false);
                }
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("EL Detalle SE ACTUALIZ&Oacute; SATISFACTORIAMENTE");
            }
        } catch (ExceptionComercial e) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("" + e.getMessage());
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N : " + e.toString());
            verlog.warn(e.toString(), e);

        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "eliminarHistMed.htm")
    public @ResponseBody
    String eliminarHistMed(ModelMap modelo, HttpServletRequest req) throws Exception {
        String id = req.getParameter("txt_codMedidorAHM");
        TO_Respuesta respuesta = new TO_Respuesta();
        String numDetalle = req.getParameter("numDetalle");
        TbDetalleClienteMedidorHistorico objDetalleM = gestionDelegate.buscarTbDetalleClienteMedidor(Integer.parseInt(numDetalle));
        try {
            gestionDelegate.eliminarTbDetalleClienteMedidor(objDetalleM);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("EL DETALLE SE ELIMIN&Oacute; SATISFACTORIAMENTE");

        } catch (Exception e) {
            //msg = "Ocurrio un ERROR" + e.toString();
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXEPCION : " + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "CargaHistMedSici.htm")
    public @ResponseBody
    String CargaHistMedSici(ModelMap modelo, HttpServletRequest req) throws Exception {
        int provincia = Integer.parseInt(req.getParameter("provincia"));
        int distrito = Integer.parseInt(req.getParameter("distrito"));
        String buscarpor = req.getParameter("buscarpor");
        String fec_ini = req.getParameter("fec_ini");
        String fec_fin = req.getParameter("fec_fin");
        List<TableBeanBinding_DetalleMedidorZonaSICI> lista = null;
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            if (buscarpor.equals("2")) {
                lista = gestionDelegate.buscarListaDatosArchivoSICIHistoricoClienteMedidor(provincia, distrito, fec_ini, fec_fin);
            } else {
                lista = gestionDelegate.buscarListaDatosArchivoSICIHistoricoClienteMedidorPorFechaInstalacion(provincia, distrito, fec_ini, fec_fin);
            }

            if (lista.size() > 0) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(lista).toString());
                respuesta.setMensaje("SE OBTUVO RESULTADOS, N&Uacute;MERO DE REGISTROS: " + lista.size());
                return JSONSerializer.toJSON(respuesta).toString();
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE OBTUVO RESULTADOS EN LA BUSQUEDA");
                return JSONSerializer.toJSON(respuesta).toString();
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION: " + ex.toString());
            return JSONSerializer.toJSON(respuesta).toString();
        }

    }

    @RequestMapping(value = "GenerarArchivoTxt.htm")
    public @ResponseBody
    void GenerarArchivoTxt(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) throws Exception {
        int provincia = Util_Request.getInt(req, "prov");
        int distrito = Util_Request.getInt(req, "dist");
        String buscarpor = Util_Request.getString(req, "idFecha");
        String fec_ini = Util_Request.getString(req, "finicio");
        String fec_fin = Util_Request.getString(req, "ffin");

        List<TableBeanBinding_DetalleMedidorZonaSICI> lista = null;
        if (buscarpor.equals("2")) {
            lista = gestionDelegate.buscarListaDatosArchivoSICIHistoricoClienteMedidor(provincia, distrito, fec_ini, fec_fin);
        } else {
            lista = gestionDelegate.buscarListaDatosArchivoSICIHistoricoClienteMedidorPorFechaInstalacion(provincia, distrito, fec_ini, fec_fin);
        }

        if (lista.size() > 0) {
            try {
                generarArchivoTxtWeb(lista, res);
            } catch (ClassNotFoundException ex) {
            }
        } else {
            modelo.addAttribute("msjGenArcSici", "La lista esta vacia");
            modelo.put("msjGenArcSici", "La lista esta vacia");
        }
        //return "";
    }

    @RequestMapping(value = "cargarACConsultarEstadisticasConsumoSuministro.htm")
    public @ResponseBody
    String tablaEstadisticosDetalleSuministro(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        List<TableBeanBinding_EstadisticosConsumos> lista = null;
        JSONArray jsonArray = new JSONArray();
        try {
            Long num_inscripcion = Util_Request.getLong(request, "num_inscripcion");
            String periodo = Util_Request.getString(request, "periodo");
            lista = this.gestionDelegate.getEstadisticosDetalleUsuario(periodo, num_inscripcion.toString(), 0);
            for (int i = 0; i < lista.size(); i++) {
                JSONObject json = new JSONObject();
                json.put("num_inscripcion", (lista.get(i).getNum_inscripcion().intValue() == 0) ? "" : "" + lista.get(i).getNum_inscripcion());
                json.put("cod_catastral", (lista.get(i).getCod_catastral() == null) ? "" : lista.get(i).getCod_catastral());
                json.put("nombre", (lista.get(i).getNombre() == null) ? "" : lista.get(i).getNombre());
                json.put("reclamo_actual", "" + lista.get(i).isReclamo_actual());
                json.put("situacion_con", (lista.get(i).getSituacion_con() == null) ? "" : lista.get(i).getSituacion_con());
                json.put("estado_cliente", (lista.get(i).getEstado_cliente() == null) ? "" : lista.get(i).getEstado_cliente());
                json.put("per_ini_usuario", (lista.get(i).getPer_ini_usuario() == null) ? "" : lista.get(i).getPer_ini_usuario());
                json.put("per_fin_usuario", (lista.get(i).getPer_fin_usuario() == null) ? "" : lista.get(i).getPer_fin_usuario());
                json.put("prob_subregistro", (lista.get(i).getProb_subregistro() == null) ? "" : lista.get(i).getProb_subregistro());
                json.put("provincia", (lista.get(i).getProvincia() == 0) ? "" : "" + lista.get(i).getProvincia());
                json.put("distrito", (lista.get(i).getDistrito() == 0) ? "" : "" + lista.get(i).getDistrito());
                jsonArray.add(json);
            }
            respuesta.setMensaje("SE HAN OBTENIDO " + jsonArray.size() + " SUMINISTRO(S)");
            respuesta.setData(jsonArray.toString());
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "obtenerNumMedidorPlanMantenimientoCorrectivoActual.htm")
    public @ResponseBody
    String obtenerNumMedidorPlanMantenimientoCorrectivoActual(ModelMap modelo, HttpServletRequest request) {
//        int id_provincia = 0;
//        int id_distrito = 0;
//        String id_prob = "";
        /*
         * String obser = ""; int cod_sector = 0; int cod_zona = 0; int cod_via
         * = 0; int cod_subgrupo = 0; int cod_cate = 0;
         */
        int res = 0;
        boolean reclamo = false;
//        id_provincia = Integer.parseInt(request.getParameter("id_provincia"));
//        id_distrito = Integer.parseInt(request.getParameter("id_distrito"));

//        provincias - distritos parametros
        String listaProvincias = Util_Request.getString(request, "array_provincias");
        String listaDistritos = Util_Request.getString(request, "array_distritos");
        JSONArray arrayProvincias = JSONArray.fromObject(listaProvincias);
        JSONArray arrayDistritos = JSONArray.fromObject(listaDistritos);
        Integer listProvincias[] = new Integer[arrayProvincias.size()];
        Integer listDistritos[] = new Integer[arrayDistritos.size()];

        for (int i = 0; i < arrayProvincias.size(); i++) {
            JSONObject jsonProvincia = arrayProvincias.getJSONObject(i);
            JSONObject jsonDistrito = arrayDistritos.getJSONObject(i);
            Integer idProvincia = jsonProvincia.getInt("value");
            Integer idDistrito = jsonDistrito.getInt("value");
            listProvincias[i] = idProvincia;
            listDistritos[i] = idDistrito;
        }

//        id_prob = request.getParameter("probabilidad");
        Integer anio = Util_Request.getInt(request, "anio");
        /*
         * cod_sector = Integer.parseInt(request.getParameter("sector"));
         * cod_zona = Integer.parseInt(request.getParameter("zona")); cod_via =
         * Integer.parseInt(request.getParameter("via")); cod_subgrupo =
         * Integer.parseInt(request.getParameter("grupo")); cod_cate = Integer.parseInt(request.getParameter("categoria"));
         */
        reclamo = Boolean.parseBoolean(request.getParameter("flag_reclamo"));
        TO_Respuesta rpta = new TO_Respuesta();

        try {
            res = this.gestionDelegate.obtenerNumMedidorPlanMantenimientoCorrectivoActual(listProvincias, listDistritos, anio, anio, reclamo);
            if (res > 0) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE OBTUVIERON RESULTADOS, " + res + " MEDIDORES AFECTADOS");
                rpta.setData("" + res);
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE OBTUVIERON RESULTADOS, " + res + " MEDIDORES AFECTADOS");
                rpta.setData("" + res);
            }

        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            rpta.setData("" + res);

        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "generarPlanMantenimientoCorrectivoActual.htm")
    public @ResponseBody
    String generarPlanMantenimientoCorrectivoActual(ModelMap modelo, HttpServletRequest request) {
        /*
         * int id_provincia = 0; int id_distrito = 0; String id_prob = "";
         * String obser = ""; int cod_sector = 0; int cod_zona = 0; int cod_via
         * = 0; int cod_subgrupo = 0;
         */
        Integer cod_cate = 0;
        int res = 0;
        Boolean reclamo = false;
        /*
         * id_provincia =
         * Integer.parseInt(request.getParameter("id_provincia")); id_distrito =
         * Integer.parseInt(request.getParameter("id_distrito")); id_prob =
         * request.getParameter("probabilidad"); cod_sector =
         * Integer.parseInt(request.getParameter("sector")); cod_zona =
         * Integer.parseInt(request.getParameter("zona")); cod_via =
         * Integer.parseInt(request.getParameter("via")); cod_subgrupo = Integer.parseInt(request.getParameter("grupo"));
         */

//        provincias - distritos parametros
        String listaProvincias = Util_Request.getString(request, "array_provincias");
        String listaDistritos = Util_Request.getString(request, "array_distritos");
        JSONArray arrayProvincias = JSONArray.fromObject(listaProvincias);
        JSONArray arrayDistritos = JSONArray.fromObject(listaDistritos);
        Integer listProvincias[] = new Integer[arrayProvincias.size()];
        Integer listDistritos[] = new Integer[arrayDistritos.size()];

        for (int i = 0; i < arrayProvincias.size(); i++) {
            JSONObject jsonProvincia = arrayProvincias.getJSONObject(i);
            JSONObject jsonDistrito = arrayDistritos.getJSONObject(i);
            Integer idProvincia = jsonProvincia.getInt("value");
            Integer idDistrito = jsonDistrito.getInt("value");
            listProvincias[i] = idProvincia;
            listDistritos[i] = idDistrito;
        }
        cod_cate = Integer.parseInt(request.getParameter("categoria"));
        reclamo = Boolean.parseBoolean(request.getParameter("flag_reclamo"));
        Integer num_anios = Util_Request.getInt(request, "anio");
        Integer cantidad = Util_Request.getInt(request, "cantidad");

        TO_Respuesta rpta = new TO_Respuesta();
        try {
            String cad = this.gestionDelegate.generarPlanMantenimientoCorrectivoActual(listProvincias, listDistritos, cod_cate, num_anios, reclamo, cantidad);
            res = Integer.parseInt(cad.length() > 9 ? "-1" : cad);
            if (res > 0) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE OBTUVIERON RESULTADOS, " + res + " MEDIDOR(ES) AFECTADO(S) EN EL PLAN DE MANTENIMIENTO CORRECTIVO");
                rpta.setData("" + res);
            } else if (res != -1) {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE OBTUVIERON RESULTADOS, " + res + " MEDIDORES AFECTADOS EN EL PLAN DE MANTENIMIENTO CORRECTIVO");
                rpta.setData("" + res);
            } else if (res == -1) {
                rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
                rpta.setMensaje("NO SE OBTUVIERON RESULTADOS, " + cad);
                rpta.setData("" + res);
            }
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            verlog.debug(ex.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "obtenerNumMedidoresPlanMattoPreventivo.htm")
    public @ResponseBody
    String obtenerNumMedidoresPlanMattoPreventivo(ModelMap modelo, HttpServletRequest req) {
        int res = 0;


        Integer anio = Util_Request.getInt(req, "anio");
        Integer meses = Util_Request.getInt(req, "mes");
        String id_marca = Util_Request.getString(req, "marca");
        Integer id_diametro = Util_Request.getInt(req, "diametro");
//        Integer idProvincia = Util_Request.getInt(req, "id_provincia");
//        Integer idDistrito = Util_Request.getInt(req, "id_distrito");

        Integer cod_sector = Util_Request.getInt(req, "sector");
        Integer cod_urba = Util_Request.getInt(req, "zona");
        Integer cod_calle = Util_Request.getInt(req, "via");
        Integer id_grupo = Util_Request.getInt(req, "grupo");
        Integer cod_cate = Util_Request.getInt(req, "categoria");
        Integer volumen = Util_Request.getInt(req, "promedio");
        Integer cantidad = Util_Request.getInt(req, "cantidad");

//        provincias - distritos parametros
        String listaProvincias = Util_Request.getString(req, "array_provincias");
        String listaDistritos = Util_Request.getString(req, "array_distritos");
        JSONArray arrayProvincias = JSONArray.fromObject(listaProvincias);
        JSONArray arrayDistritos = JSONArray.fromObject(listaDistritos);
        Integer listProvincias[] = new Integer[arrayProvincias.size()];
        Integer listDistritos[] = new Integer[arrayDistritos.size()];

        for (int i = 0; i < arrayProvincias.size(); i++) {
            JSONObject jsonProvincia = arrayProvincias.getJSONObject(i);
            JSONObject jsonDistrito = arrayDistritos.getJSONObject(i);
            Integer idProvincia = jsonProvincia.getInt("value");
            Integer idDistrito = jsonDistrito.getInt("value");
            listProvincias[i] = idProvincia;
            listDistritos[i] = idDistrito;
        }

        TO_Respuesta rpta = new TO_Respuesta();
        try {
            //System.out.println("anio"+anio+"-meses"+ meses+"-id_marca"+ id_marca+"-id_diametro"+id_diametro+"-id_provincia"+ id_provincia+"-id_distrito"+id_distrito+"-anio_inst"+ anio_inst+"-cod_sector"+ cod_sector+"-cod_zona"+cod_zona+"-cod_via"+ cod_via+"-cod_subgrupo"+cod_subgrupo+"-cod_cate"+cod_cate+"-obser"+obser+"-volumen"+volumen+"-cantidad"+ cantidad);
            res = this.gestionDelegate.obtenerNumMedidorPlanMantenimientoActual(listProvincias, listDistritos, cod_sector, cod_cate, cod_urba, cod_calle, meses, anio, id_marca, id_diametro, volumen, id_grupo, cantidad);
            //  res = this.gestionDelegate.obtenerNumMedidorPlanMantenimientoActual(-1, -1, "-1","-1", 1, 0, 0, 0, 0, 0, 0, 0, "", 0, 50);
            if (res > 0) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE OBTUVIERON RESULTADOS, " + res + " MEDIDORES AFECTADOS");
                rpta.setData("" + res);
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE OBTUVIERON RESULTADOS, " + res + " MEDIDORES AFECTADOS");
                rpta.setData("" + res);
            }

        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            rpta.setData("" + res);

        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "generarPlanMantenimientoPreventivoActual.htm")
    public @ResponseBody
    String generarPlanMantenimientoPreventivoActual(ModelMap modelo, HttpServletRequest req) {
        int res = 0;
//        int anio = (!request.getParameter("anio").equals("0")) ? Integer.parseInt(request.getParameter("anio")) : -1;
//        int meses = (!request.getParameter("mes").equals("0")) ? Integer.parseInt(request.getParameter("mes")) : -1;
//        String id_marca = (!request.getParameter("marca").equals("0")) ? request.getParameter("marca") : "-1";
//        String id_diametro = (!request.getParameter("diametro").equals("0")) ? request.getParameter("diametro") : "-1";
//        int id_provincia = (!request.getParameter("id_provincia").equals("0")) ? Integer.parseInt(request.getParameter("id_provincia")) : -1;
//        int id_distrito = (!request.getParameter("id_distrito").equals("0")) ? Integer.parseInt(request.getParameter("id_distrito")) : -1;
//        int anio_inst = 0;
//        int cod_sector = (!request.getParameter("sector").equals("0")) ? Integer.parseInt(request.getParameter("sector")) : -1;
//        int cod_zona = (!request.getParameter("zona").equals("0")) ? Integer.parseInt(request.getParameter("zona")) : -1;
//        int cod_via = (!request.getParameter("via").equals("0")) ? Integer.parseInt(request.getParameter("via")) : -1;
//        int cod_subgrupo = (!request.getParameter("grupo").equals("0")) ? Integer.parseInt(request.getParameter("grupo")) : -1;
//        int cod_cate = (!request.getParameter("categoria").equals("0")) ? Integer.parseInt(request.getParameter("categoria")) : -1;
//        float volumen = Float.parseFloat(request.getParameter("promedio"));
//        int cantidad = Integer.parseInt(request.getParameter("cantidad") == null ? "0" : request.getParameter("cantidad"));
        Integer anio = Util_Request.getInt(req, "anio");
        Integer meses = Util_Request.getInt(req, "mes");
        String id_marca = Util_Request.getString(req, "marca");
        Integer id_diametro = Util_Request.getInt(req, "diametro");
//        Integer idProvincia = Util_Request.getInt(req, "id_provincia");
//        Integer idDistrito = Util_Request.getInt(req, "id_distrito");
        Integer cod_sector = Util_Request.getInt(req, "sector");
        Integer cod_urba = Util_Request.getInt(req, "zona");
        Integer cod_calle = Util_Request.getInt(req, "via");
        Integer id_grupo = Util_Request.getInt(req, "grupo");
        Integer cod_cate = Util_Request.getInt(req, "categoria");
        Integer volumen = Util_Request.getInt(req, "promedio");
        Integer cantidad = Util_Request.getInt(req, "cantidad");

//        provincias - distritos parametros
        String listaProvincias = Util_Request.getString(req, "array_provincias");
        String listaDistritos = Util_Request.getString(req, "array_distritos");
        JSONArray arrayProvincias = JSONArray.fromObject(listaProvincias);
        JSONArray arrayDistritos = JSONArray.fromObject(listaDistritos);
        Integer listProvincias[] = new Integer[arrayProvincias.size()];
        Integer listDistritos[] = new Integer[arrayDistritos.size()];


        for (int i = 0; i < arrayProvincias.size(); i++) {
            JSONObject jsonProvincia = arrayProvincias.getJSONObject(i);
            JSONObject jsonDistrito = arrayDistritos.getJSONObject(i);
            Integer idProvincia = jsonProvincia.getInt("value");
            Integer idDistrito = jsonDistrito.getInt("value");
            listProvincias[i] = idProvincia;
            listDistritos[i] = idDistrito;
        }

        TO_Respuesta rpta = new TO_Respuesta();
        try {
            String cad = this.gestionDelegate.generarPlanMantenimientoActual(listProvincias, listDistritos, cod_sector, cod_cate, cod_urba, cod_calle, meses, anio, id_marca, id_diametro, volumen, id_grupo, cantidad);

            res = Integer.parseInt(cad.length() > 9 ? "-1" : cad);
            if (res > 0) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE OBTUVIERON RESULTADOS, " + res + " MEDIDOR(ES) AFECTADO(S) EN EL PLAN DE MANTENIMIENTO");
                rpta.setData("" + res);
            } else if (res != -1) {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE OBTUVIERON RESULTADOS, " + res + " MEDIDOR(ES) AFECTADO(S) EN EL PLAN DE MANTENIMIENTO");
                rpta.setData("" + res);
            } else if (res == -1) {
                rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
                rpta.setMensaje("NO SE OBTUVIERON RESULTADOS, " + cad);
                rpta.setData("" + res);
            }
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            verlog.debug(ex.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "obtenerConsumosDeSuministro.htm")
    public @ResponseBody
    String consumonsSuministros(ModelMap modelo, HttpServletRequest request) {

        String num_inscripcion = request.getParameter("num_inscripcion");
        String per_ini = request.getParameter("periodo_inicial");
        String per_fin = request.getParameter("periodo_fin");
        int provincia = Integer.parseInt(request.getParameter("provincia"));
        int distrito = Integer.parseInt(request.getParameter("distrito"));
        List<RegistroConsumoBean> lista = null;
        JSONObject jsono = new JSONObject();
        JSONArray jsonArray = new JSONArray();
        try {
            lista = this.gestionDelegate.getHisConsPor(per_ini, per_fin, num_inscripcion, provincia, distrito);
            try {
                for (int i = 0; i < lista.size(); i++) {
                    JSONObject json = new JSONObject();
                    json.put("mesL", Utiles_Fecha_Cliente.getNombreMes(lista.get(i).getMes().toString()));
                    json.put("anoL", lista.get(i).getAno().toString());
                    json.put("fecha", (lista.get(i).getAno() == null || lista.get(i).getMes() == null) ? "2000-01-01" : lista.get(i).getAno().toString() + "-" + lista.get(i).getMes().toString() + "-" + "30");
                    json.put("consumo", (lista.get(i).getConsumo() == null) ? "0" : lista.get(i).getConsumo().intValue());
                    jsonArray.add(json);
                }
                jsono.put("consumos", jsonArray);
            } catch (Exception e) {
            }
        } catch (Exception ex) {
        }
        if (lista == null) {
            lista = new ArrayList<RegistroConsumoBean>();
        }
        return jsonArray.toString();
    }

    @RequestMapping(value = "calcularPrueba.htm")
    public @ResponseBody
    String calcularPrueba(ModelMap modelo, HttpServletRequest request) {
        JSONObject jsonObject = new JSONObject();
        caudalPermanente(modelo, request, jsonObject);
        caudalTransicion(modelo, request, jsonObject);
        caudalMinimo(modelo, request, jsonObject);
        calcularResultado(modelo, request, jsonObject);
        return JSONSerializer.toJSON(jsonObject).toString();
    }

    void caudalPermanente(ModelMap modelo, HttpServletRequest request, JSONObject jsonObject) {
        try {
            double dif = 0, e_relativo_per = 0, volumen = 0;
            dif = (Double.parseDouble(request.getParameter("txtP6").toString().trim()) - Double.parseDouble(request.getParameter("txtP5").toString().trim()));
            dif = Utiles_Varios.redondear(dif);
            jsonObject.put("txtP7", dif);
            volumen = Double.parseDouble(request.getParameter("txtP4").toString().trim());
            e_relativo_per = (dif / volumen - 1) * 100;
            e_relativo_per = Utiles_Varios.redondear(e_relativo_per);
            modelo.addAttribute("txtP8", e_relativo_per);
            jsonObject.put("txtP8", e_relativo_per);
        } catch (Exception e) {
        }
    }

    void caudalTransicion(ModelMap modelo, HttpServletRequest request, JSONObject jso) {
        try {
            double dif = 0, volumen = 0, e_relativo_tran;
            dif = (Double.parseDouble(request.getParameter("txtT6").toString().trim()) - Double.parseDouble(request.getParameter("txtT5").toString().trim()));
            dif = Utiles_Varios.redondear(dif);
            jso.put("txtT7", dif);
            volumen = Double.parseDouble(request.getParameter("txtT4").toString().trim());
            e_relativo_tran = (dif / volumen - 1) * 100;
            e_relativo_tran = e_relativo_tran + 0.00000001;
            e_relativo_tran = Utiles_Varios.redondear(e_relativo_tran);
            jso.put("txtT8", e_relativo_tran);
        } catch (Exception e) {
        }
    }

    void caudalMinimo(ModelMap modelo, HttpServletRequest request, JSONObject jso) {
        try {
            double dif = 0, volumen = 0, e_relativo_min = 0;
            dif = (Double.parseDouble(request.getParameter("txtM6").trim()) - Double.parseDouble(request.getParameter("txtM5").trim()));
            dif = Utiles_Varios.redondear(dif);
            jso.put("txtM7", dif);
            volumen = Double.parseDouble(request.getParameter("txtM4").toString().trim());
            e_relativo_min = (dif / volumen - 1) * 100;
            e_relativo_min = e_relativo_min + 0.00000001;
            e_relativo_min = Utiles_Varios.redondear(e_relativo_min);
            jso.put("txtM8", e_relativo_min);
        } catch (Exception e) {
        }
    }

    void calcularResultado(ModelMap modelo, HttpServletRequest request, JSONObject jso) {
        int resultado = 0;//0 Operativo, 1 Subregistra, 2 Sobreregistra.
        int num_aprob = 0, num_nega = 0, num_posi = 0;
        double dif = 0;//, dif1 = 0,dif2 = 0;
        double dif_per = 0, dif_tran = 0, dif_min = 0;
        Double ERROR_per = 0.0, ERROR_tran = 0.0, ERROR_min = 0.0;

        //Verificar en el caudal permanente
        //Calcular el ERROR relativo en el caudal permanente
        double ERROR_relativo_per = 0;
        ERROR_per = Double.parseDouble(request.getParameter("txtP9").toString());
        ERROR_relativo_per = Double.parseDouble(jso.getString("txtP8"));

        if (-ERROR_per <= ERROR_relativo_per && ERROR_relativo_per <= ERROR_per) {
            num_aprob++;
        } else {
            if (ERROR_relativo_per < -ERROR_per) {
                num_nega++;
            } else {
                num_posi++;
            }
        }
        //Verificar en el caudal de transicion
        //Calcular el ERROR relativo en el caudal transcicion
        double ERROR_relativo_tran = 0;
        ERROR_tran = Double.parseDouble(request.getParameter("txtT9").toString());
        ERROR_relativo_tran = Double.parseDouble(jso.getString("txtT8"));
        if (-ERROR_tran <= ERROR_relativo_tran && ERROR_relativo_tran <= ERROR_tran) {
            num_aprob++;
        } else {
            if (ERROR_relativo_tran < -ERROR_tran) {
                num_nega++;
            } else {
                num_posi++;
            }
        }
        //Verificar en el caudal de minimo
        //Calcular el ERROR relativo en el caudal minimo
        double ERROR_relativo_min = 0;
        ERROR_relativo_min = Double.parseDouble(jso.getString("txtM8"));
        ERROR_min = Double.parseDouble(request.getParameter("txtM9").toString());
        if (-ERROR_min <= ERROR_relativo_min && ERROR_relativo_min <= ERROR_min) {
            num_aprob++;
        } else {
            if (ERROR_relativo_min < -ERROR_min) {
                num_nega++;
            } else {
                num_posi++;
            }
        }

        String id_resultado = null;
        if (num_aprob == 3) {//Operativo
            id_resultado = "01";
        } else {
            if (num_aprob == 2) {
                if (num_nega > 0) {
                    id_resultado = "10";//SUB REGISTRA
                } else {
                    id_resultado = "09";//SOBRE REGISTRA
                }
            } else {
                if (num_aprob == 1) {
                    if (num_posi > 0) {
                        id_resultado = "09";
                    } else {
                        id_resultado = "10";
                    }
                } else {
                    if (num_posi > 0) {
                        id_resultado = "09";//SOBRE REGISTRA
                    } else {
                        id_resultado = "10";//SUB REGISTRA
                    }
                }
            }
        }

        jso.put("cmbResultado", id_resultado);
    }

    @RequestMapping(value = "guardarPrueba.htm")
    public @ResponseBody
    String guardarPrueba(ModelMap modelo, HttpServletRequest request) {
        String numPrue = request.getParameter("numPrueba");
        String idMed = "";
        TbPruebaContrastacion tbPruebaContrastacion = null;
        TO_Respuesta respuesta = new TO_Respuesta();
        Boolean medidorParaDescarte = Util_Request.getBoolean(request, "descartarMedidor");
        try {
            if (numPrue.equals("Por Generar")) {
                idMed = request.getParameter("idMed");
                tbPruebaContrastacion = new TbPruebaContrastacion();
                tbPruebaContrastacion.setTbMovimientoMedidor(gestionDelegate.buscarMovimientoMedidor(Integer.parseInt(request.getParameter("numMovMed"))));
                tbPruebaContrastacion.setIdMedidor(idMed);
            } else {
                int num = Integer.parseInt(numPrue);
                tbPruebaContrastacion = gestionDelegate.buscarTbPruebaContrastacion(num);
            }
            String numInscrip = request.getParameter("numInscripPC");
            TbSuministro sumin = null;
            if (numInscrip != null && !numInscrip.isEmpty()) {
                sumin = gestionDelegate.buscarSuministro(numInscrip);
            }
            if (sumin != null) {
                tbPruebaContrastacion.setNumInscrip(sumin.getNumInscripcion());
                tbPruebaContrastacion.setNombre(sumin.getNombreTitularSuministro());
                tbPruebaContrastacion.setIdProvincia(sumin.getIdProvincia());
                tbPruebaContrastacion.setIdDistrito(sumin.getIdDistrito());
                tbPruebaContrastacion.setDomicilio(sumin.getDireccionPredio());
            }
            tbPruebaContrastacion.setFecha(Util_Request.getDate(request, "txtFecha"));
            tbPruebaContrastacion.setHoraInicio(request.getParameter("txtHoraInicio") == null ? "00:00" : Utiles_Hora_Cliente.parseToBD(request.getParameter("txtHoraInicio")));//Utiles_Hora_Cliente.parseToBD(request.getParameter("txtHoraInicio")));
            tbPruebaContrastacion.setHoraFin(request.getParameter("txtHoraFin") == null ? "00:00" : Utiles_Hora_Cliente.parseToBD(request.getParameter("txtHoraFin")));
            tbPruebaContrastacion.setVolumenInicio(Double.parseDouble(request.getParameter("txtVolInicio")));
            tbPruebaContrastacion.setVolumenFinal(Double.parseDouble((request.getParameter("txtVolFin"))));
            tbPruebaContrastacion.setIdOperador(request.getParameter("txtOperador"));
            tbPruebaContrastacion.setFlagSegundaPrueba(Util_Request.getBoolean(request, "chkSegundaPrueba") == null ? false : Util_Request.getBoolean(request, "chkSegundaPrueba"));

            tbPruebaContrastacion.setValorCaudalPer(Double.parseDouble(request.getParameter("txtP1")));
            tbPruebaContrastacion.setPresionPer(Double.parseDouble(request.getParameter("txtP2")));
            tbPruebaContrastacion.setTemperaturaPer(Double.parseDouble(request.getParameter("txtP3")));
            tbPruebaContrastacion.setVolumenPatronPer(Double.parseDouble(request.getParameter("txtP4")));
            tbPruebaContrastacion.setLecInicialPer(Double.parseDouble(request.getParameter("txtP5")));
            tbPruebaContrastacion.setLecFinalPer(Double.parseDouble(request.getParameter("txtP6")));
            tbPruebaContrastacion.setDiferenciaPer(Double.parseDouble(request.getParameter("txtP7")));
            tbPruebaContrastacion.setErrorRelativoPer(Double.parseDouble(request.getParameter("txtP8")));
            tbPruebaContrastacion.setErrorPermisiblePer(Double.parseDouble(request.getParameter("txtP9")));

            tbPruebaContrastacion.setValorCaudalTran(Double.parseDouble(request.getParameter("txtT1")));
            tbPruebaContrastacion.setPresionTran(Double.parseDouble(request.getParameter("txtT2")));
            tbPruebaContrastacion.setTemperaturaTran(Double.parseDouble(request.getParameter("txtT3")));
            tbPruebaContrastacion.setVolumenPatronTran(Double.parseDouble(request.getParameter("txtT4")));
            tbPruebaContrastacion.setLecInicialTran(Double.parseDouble(request.getParameter("txtT5")));
            tbPruebaContrastacion.setLecFinalTran(Double.parseDouble(request.getParameter("txtT6")));
            tbPruebaContrastacion.setDiferenciaTran(Double.parseDouble(request.getParameter("txtT7")));
            tbPruebaContrastacion.setErrorRelativoTran(Double.parseDouble(request.getParameter("txtT8")));
            tbPruebaContrastacion.setErrorPermisibleTran(Double.parseDouble(request.getParameter("txtT9")));


            tbPruebaContrastacion.setValorCaudalMin(Double.parseDouble(request.getParameter("txtM1")));
            tbPruebaContrastacion.setPresionMin(Double.parseDouble(request.getParameter("txtM2")));
            tbPruebaContrastacion.setTemperaturaMin(Double.parseDouble(request.getParameter("txtM3")));
            tbPruebaContrastacion.setVolumenPatronMin(Double.parseDouble(request.getParameter("txtM4")));
            tbPruebaContrastacion.setLecInicialMin(Double.parseDouble(request.getParameter("txtM5")));
            tbPruebaContrastacion.setLecFinalMin(Double.parseDouble(request.getParameter("txtM6")));
            tbPruebaContrastacion.setDiferenciaMin(Double.parseDouble(request.getParameter("txtM7")));
            tbPruebaContrastacion.setErrorRelativoMin(Double.parseDouble(request.getParameter("txtM8")));
            tbPruebaContrastacion.setErrorPermisibleMin(Double.parseDouble(request.getParameter("txtM9")));

            tbPruebaContrastacion.setIdResultadoT(request.getParameter("cmbResultado"));
            tbPruebaContrastacion.setTbLugarContrastacion(gestionDelegate.buscarLugarContrastacion(request.getParameter("cmbLugarCtratc")));
            tbPruebaContrastacion.setIdMapreT(request.getParameter("cmbMapre"));
            tbPruebaContrastacion.setIdMacoT(request.getParameter("cmbMacro"));
            tbPruebaContrastacion.setIdTipoPruebaT("01");
            tbPruebaContrastacion.setFlagManipulado(Util_Request.getBoolean(request, "chkManipulado") == null ? false : Util_Request.getBoolean(request, "chkManipulado"));//((request.getParameter("chkManipulado").equals("true")));
            tbPruebaContrastacion.setObservacion(request.getParameter("txtObs"));
            TbMedidor med = gestionDelegate.buscarMedidor(idMed);

            if (med != null) {
                tbPruebaContrastacion.setMedidorDiametro(med.getIdDiametroT());
                tbPruebaContrastacion.setMedidorCapacidad(med.getIdCapacidadMedidorT());
                tbPruebaContrastacion.setMedidorMarca(med.getTbModeloMarca().getTbMarca().getIdMarca());
                tbPruebaContrastacion.setMedidorModelo(med.getTbModeloMarca().getTbModeloMarcaPK().getIdModelo());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("Datos del Medidor inválidos, Actualice datos del medidor.");
            }

            //Obtener nombre del contrastador y jefe del laboratorio
            try {
                tbPruebaContrastacion.setJefeLab(gestionDelegate.buscarObjeto("310", "01").getDescripcion());
                tbPruebaContrastacion.setContrastadorLab(gestionDelegate.buscarObjeto("309", "01").getDescripcion());
            } catch (Exception exception) {

                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("error al obtener jefe y contrastador del lab: " + exception.toString());
            }
            if (tbPruebaContrastacion.getNumPrueba() == null) {
                gestionDelegate.registrarTbPruebaContrastacion(tbPruebaContrastacion, medidorParaDescarte);
            } else {
                gestionDelegate.actualizarTbPruebaContrastacion(tbPruebaContrastacion);
            }
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: Al guardar Prueba " + e.toString());
            return JSONSerializer.toJSON(respuesta).toString();
        }
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("La prueba de contrastación se guard&oacute; satisfactoriamente. Num. Prueba : " + tbPruebaContrastacion.getNumPrueba());
        respuesta.setData(tbPruebaContrastacion.getNumPrueba().toString());
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "ReporteContrast.htm")
    public @ResponseBody
    String ReporteContrast(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        String numPrue = req.getParameter("numPruebaC");
        if (numPrue != null) {
            Map parametros = new HashMap();
            parametros.put("NUM_PRUEBA", Integer.parseInt(numPrue));
            try {
                this.generarReporteWeb("pdf", parametros, "Rep_Acta_Contrastacion.jasper", req, res, "PRUEBA CONTRASTACION Nro: " + numPrue, false);
            } catch (Exception ex) {
                verlog.warn("ReporteContrast.htm", ex);
            }
        } else {
        }
        return "#";
    }

    @RequestMapping(value = "eliminarPrueba.htm")
    public @ResponseBody
    String eliminarPrueba(ModelMap modelo, HttpServletRequest request) throws Exception {
        String numPrue = request.getParameter("numPruebaC");
        TO_Respuesta respuesta = new TO_Respuesta();
        String sal;
        if (numPrue == null) {
            sal = "La prueba de contrastaciON no ha sido registrada";
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(sal);
        } else {
            TbPruebaContrastacion prueba = gestionDelegate.buscarTbPruebaContrastacion(Integer.parseInt(numPrue));
            gestionDelegate.eliminarTbPruebaContrastacion(prueba);
            sal = "La prueba de contrastaciON se ELIMIN&Oacute; satisfactoriamente";
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje(sal);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "consultaERROR.htm")
    public @ResponseBody
    String consultaERROR(HttpServletRequest req) {
        TbMedidor medidorTemporalFlujo;
        String msg = "";
        JSONArray rpta;
        try {
            medidorTemporalFlujo = gestionDelegate.buscarMedidor(req.getParameter("id"));
            rpta = new JSONArray();
            JSONObject temp = new JSONObject();
            if (medidorTemporalFlujo.getIdCondicionIngresoT().trim().equals("02")) {
                temp.put("txtP9", "2");
                temp.put("txtT9", "2");
                temp.put("txtM9", "5");
            } else {
                temp.put("txtP9", "4");
                temp.put("txtT9", "4");
                temp.put("txtM9", "10");
            }
            rpta.add(temp);
        } catch (Exception ex) {
            msg = "ERROR: medidor no existe" + ex.toString();
            return msg;
        }
        return rpta.toString();
    }

    @RequestMapping(value = "cargaTablaPlanesManttoDetalle.htm")
    public @ResponseBody
    String cargaTablaPlanesManttoDetalle(HttpServletRequest req) {
        JSONArray obj = new JSONArray();
        try {
            String num_plan = req.getParameter("numPlan");
            TbPlanMantenimiento plan = gestionDelegate.buscarTbPlanMantenimiento(Integer.parseInt(num_plan));
            List<TableBeanBinding_PlanMantenimiento> lista = gestionDelegate.buscarListaDetallePlanMantenimiento(plan);
            if (lista != null && lista.size() > 0) {
                JSONObject objCabeza = new JSONObject();
                objCabeza.element("fecha", lista.get(0).getFecha());
                objCabeza.element("cantidad", lista.size());
                objCabeza.element("tipo", lista.get(0).getIdTipoPlanT());

                JSONArray objcuerpo = new JSONArray();
                JSONObject objfila;
                for (int i = 0; i < lista.size(); i++) {
                    objfila = new JSONObject();
                    objfila.element("id_provincia", lista.get(i).getDesregion());
                    objfila.element("id_distrito", lista.get(i).getDeszona());
                    objfila.element("id_Medidor", lista.get(i).getIdMedidor().trim());
                    objfila.element("id_NumInscrip", lista.get(i).getNumInscrip());
                    objfila.element("nombre", lista.get(i).getNombre().trim());
                    objcuerpo.add(objfila);
                }
                obj.add(objCabeza);
                obj.add(objcuerpo);
            }
        } catch (Exception ex) {
            verlog.warn("cargaTablaPlanesManttoDetalle.htm", ex);
        }
        return obj.toString();
    }

    @RequestMapping(value = "guardaprecinto.htm")
    public @ResponseBody
    String guardaprecinto(ModelMap modelo, HttpServletRequest request) throws ParseException {
        TO_Respuesta respuesta = new TO_Respuesta();
        TbPrecinto tbPrecinto = new TbPrecinto();
        String codMed = request.getParameter("idMedidor");
        String fecha = request.getParameter("fecha");
        String motivo = request.getParameter("moti").toUpperCase();
        String idPrecinto = request.getParameter("idPreci");
        tbPrecinto.setTbMedidor(new TbMedidor(codMed));
        tbPrecinto.setIdPrecinto(idPrecinto);
        tbPrecinto.setFecInstalacion(new SimpleDateFormat("dd/MM/yyyy").parse(fecha));
        tbPrecinto.setMotivoCambio(motivo);
        try {
            String operacion = request.getParameter("op");
            if (gestionDelegate.esMedidorRobado(codMed)) {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("No se puede " + (operacion.trim().compareTo("0") == 0 ? "guardar" : "actualizar") + " el precinto debido a que el medidor ha sido reportado como robado");
            } else if (operacion.trim().compareTo("0") == 0) {
                gestionDelegate.registrarPrecinto(tbPrecinto);
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("El precinto se guard&Oacute; satisfactoriamente");
            } else {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("El precinto Se actuzaliz&oacute; satisfactoriamente");
                gestionDelegate.actualizarPrecinto(tbPrecinto);
            }
        } catch (ExceptionComercial e) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(e.toString());
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N : " + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "eliminarprecinto.htm")
    public @ResponseBody
    String eliminarprecinto(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        TbPrecinto tbPrecinto = new TbPrecinto();
        String codMedidor = request.getParameter("idMedidor");
        String fecha = request.getParameter("fecha");
        String motivo = request.getParameter("moti");
        String idPrecinto = request.getParameter("idPreci");
        try {
            Date fecInstalacion = Fecha.getDate(fecha);
            tbPrecinto.setTbMedidor(new TbMedidor(codMedidor));
            tbPrecinto.setIdPrecinto(idPrecinto);
            tbPrecinto.setFecInstalacion(fecInstalacion);
            tbPrecinto.setMotivoCambio(motivo);


            gestionDelegate.eliminarPrecinto(tbPrecinto);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("El precinto se ELIMIN&Oacute; satisfactoriamente");
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "busqAvanzada.htm")
    public @ResponseBody
    String cargaTablaAvanzada(HttpServletRequest request) {
        List<TableBeanBinding_BuscarMedidor> listaMedidores = null;
        String codigoMedidor = request.getParameter("medi").toString().trim();
        JSONArray jsonArray = new JSONArray();
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            listaMedidores = gestionDelegate.buscarListaBuscarMedidor(codigoMedidor);
            for (int i = 0; i < listaMedidores.size(); i++) {
                JSONObject jsonObject = new JSONObject();
                jsonObject.put("medidor", listaMedidores.get(i).getMedidor() != null ? listaMedidores.get(i).getMedidor().trim() : "");
                jsonObject.put("Provincia", listaMedidores.get(i).getRegion());
                jsonObject.put("Distrito", listaMedidores.get(i).getZona());
                jsonObject.put("numInscri", listaMedidores.get(i).getNumInscrip() != null ? listaMedidores.get(i).getNumInscrip() : "");
                jsonObject.put("nombre", listaMedidores.get(i).getNombre() != null ? listaMedidores.get(i).getNombre().trim() : "");
                jsonObject.put("fechaInst", listaMedidores.get(i).getFechaInstalacion() != null ? listaMedidores.get(i).getFechaInstalacion() : "");
                jsonObject.put("fechaReg", listaMedidores.get(i).getFechaRegistro() != null ? listaMedidores.get(i).getFechaRegistro() : "");
                jsonObject.put("operador", listaMedidores.get(i).getOperador() != null ? listaMedidores.get(i).getOperador().trim() : "");
                jsonArray.add(jsonObject);
            }
            if (!listaMedidores.isEmpty()) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(jsonArray).toString());
                respuesta.setMensaje("N&Uacute;MERO DE MEDIDORES ENCONTRADOS:" + jsonArray.size());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE OBTUVO RESULTADOS EN LA B&Uacute;SQUEDA");
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
            return JSONSerializer.toJSON(respuesta).toString();
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "listaCombosManten.htm")
    public @ResponseBody
    String comboMantenimiento(HttpServletRequest request) {
        String cli = request.getParameter("numMant").trim();
        String cade = "";
        try {
            if (cli.length() > 0) {
                TbMantenimiento tbMantenimientoTemp = this.gestionDelegate.buscarMantenimiento(Integer.parseInt(cli));
                TbObjetoTipo objeto = this.gestionDelegate.buscarObjeto(helperWeb.NombreTabla.mantto_tipo.getId(), tbMantenimientoTemp.getIdMotivo());
                cade = tbMantenimientoTemp.getIdMotivo();
            }
        } catch (Exception e) {
        }
        return cade;
    }

    @RequestMapping(value = "ReporteContrast_Cons.htm")
    public @ResponseBody
    String ReporteContrast_Cons(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        String numPrue = req.getParameter("btnRepConsMedidor");
        if (numPrue != null) {
            Map parametros = new HashMap();
            parametros.put("NUM_PRUEBA", Integer.parseInt(numPrue));
            try {
                this.generarReporteWeb("pdf", parametros, "Rep_Acta_Contrastacion.jasper", req, res, "PRUEBA CONTRASTACION Nro: " + numPrue, false);
            } catch (Exception ex) {
                verlog.warn("ReporteContrast_Cons.htm", ex);
            }
        }
        return "#";
    }

    @RequestMapping(value = "guardarMante.htm")
    public @ResponseBody
    String guardarMantenimiento(HttpServletRequest request) {
        String[] cadena = new String[2];
        String mensaje = "";
        TbMantenimiento tbMantenimiento = null;
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String numMante = request.getParameter("idMante");
            String operacion = request.getParameter("ope");
            String opeMant = request.getParameter("opeMan");
            String idMedidor = request.getParameter("codMedi");
            if (operacion.compareTo("1") == 0) {
                tbMantenimiento = gestionDelegate.buscarMantenimiento(Integer.parseInt(numMante));
                if (tbMantenimiento != null) {
                    tbMantenimiento.setIdMotivo(request.getParameter("Motivo").toString().trim());
                    if (request.getParameter("fecha").toString().trim().length() > 0) {
                        String fecha = request.getParameter("fecha").toString().trim();
                        tbMantenimiento.setFecMantenimiento(new SimpleDateFormat("dd/MM/yyyy").parse(fecha));
                    }
                    tbMantenimiento.setObservacion(request.getParameter("Obser").toString().trim());
                    tbMantenimiento.setIdOperacionT(opeMant);
                    gestionDelegate.actualizarMantenimiento(tbMantenimiento);
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setData(tbMantenimiento.getIdMantenimiento().toString());
                    respuesta.setMensaje("MANTENIMIENTO SE GUARD&Oacute; SATISFACTORIAMENTE");
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("MANTENIMIENTO NO ENCONTRADO");
                }
            }
            if (operacion.compareTo("0") == 0) {
                String numMovi = request.getParameter("numMovi").trim();
                TbMovimientoMedidor tbMoviMedi = gestionDelegate.buscarMovimientoMedidor(Integer.parseInt(numMovi));
                tbMantenimiento = new TbMantenimiento();
                tbMantenimiento.setTbMovimientoMedidor(tbMoviMedi);
                tbMantenimiento.setIdMedidor(idMedidor.trim());
                tbMantenimiento.setIdMotivo(request.getParameter("Motivo").toString().trim());
                tbMantenimiento.setObservacion(request.getParameter("Obser").toString().trim());
                tbMantenimiento.setIdOperacionT(opeMant);
                if (request.getParameter("fecha").toString().trim().length() > 0) {
                    String fecha = request.getParameter("fecha").toString().trim();
                    tbMantenimiento.setFecMantenimiento(new SimpleDateFormat("dd/MM/yyyy").parse(fecha));
                }
                gestionDelegate.registrarMantenimiento(tbMantenimiento);
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(tbMantenimiento.getIdMantenimiento().toString());
                respuesta.setMensaje("MANTENIMIENTO SE GUARD&Oacute; SATISFACTORIAMENTE");
            }
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
        }

        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "eliminaMantenimiento.htm")
    public @ResponseBody
    String eliminarMantenimiento(ModelMap model, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String numMante = request.getParameter("idMante");
            if (numMante != null) {
                TbMantenimiento tbMantenimiento = gestionDelegate.buscarMantenimiento(Integer.parseInt(numMante.trim()));
                gestionDelegate.eliminarMantenimiento(tbMantenimiento);
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("MANTENIMIENTO SE ELIMIN&Oacute; SATISFACTORIAMENTE");
            } else {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("MANTENIMIENTO NO SE PUDO ELIMINAR");
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N :" + ex.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "actualizaMarca.htm")
    public @ResponseBody
    String actualizaMarca(ModelMap model, HttpServletRequest request) {
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String idMarca = request.getParameter("idMarca");
            String desc = request.getParameter("desc");
            String H_IdMarca = Util_Request.getString(request, "H_IdMarca");
            TbMarca tbMarca = null;
            if (H_IdMarca == null) {
                tbMarca = gestionDelegate.buscarTbMarca(idMarca.trim());
                if (tbMarca != null) {
                    msg = "ID MARCA YA SE ENCUENTRA REGISTRADO";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.FRACASO);
                } else {
                    tbMarca = new TbMarca(idMarca);
                    tbMarca.setDescripcion(desc);
                    gestionDelegate.registrarTbMarca(tbMarca);
                    servicioListas1.cargaListaMarca();
                    msg = "SE GUARD&Oacute; SATISFACTORIAMENTE";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.EXITO);
                }

            } else {
                tbMarca = gestionDelegate.buscarTbMarca(idMarca.trim());
                tbMarca.setDescripcion(desc);
                gestionDelegate.actualizarTbMarca(tbMarca);
                servicioListas1.cargaListaMarca();
                msg = "SE GUARD&Oacute; SATISFACTORIAMENTE";
                respuesta.setMensaje(msg);
                respuesta.setId(TO_Respuesta.EXITO);
            }
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "eliminarMarca.htm")
    public @ResponseBody
    String eliminarMarca(ModelMap model, HttpServletRequest request) {
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String idMarca = request.getParameter("idMarca");
            if (idMarca != null) {
                TbMarca tbMarca = gestionDelegate.buscarTbMarca(idMarca.trim());
                gestionDelegate.eliminarTbMarca(tbMarca);
                servicioListas1.cargaListaMarca();
                msg = "SE ELIMIN&Oacute; SATISFACTORIAMENTE";
                respuesta.setMensaje(msg);
                respuesta.setId(TO_Respuesta.EXITO);
            } else {
                msg = "" + idMarca.trim() + " NO ENCONTRADO";
                respuesta.setMensaje(msg);
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (Exception ex) {

            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "traerModelos.htm")
    public @ResponseBody
    String traerModelos(ModelMap model, HttpServletRequest request) {
        String objJon = "";
        try {
            String idMarca = request.getParameter("idMarca");
            if (idMarca != null) {
                objJon = SeudoTO.getListaModelos(servicioListas1.getListaModelos(idMarca)).toString();
                //gestionDelegate.getListaMarca_STO(new TbMarca(idMarca));
            } else {
                objJon = "La Marca no ha sido registrada";
            }
        } catch (Exception ex) {


            objJon = "ERROR: ERROR en el metodo traerModelos";
        }
        return objJon;
    }

    @RequestMapping(value = "obtenerMarcas.htm")
    public @ResponseBody
    String obtenerMarcas(ModelMap model, HttpServletRequest request) {
        JSONArray listaMarcas = new JSONArray();
        try {
            Boolean todos = Util_Request.getBoolean(request, "todos");
            List<TbMarca> listaMarca = servicioListas1.getListaMarca();
            listaMarcas = SeudoTO.getListaMarcas(listaMarca);
            if (todos) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", "-1");
                jSONObject.put("descripcion", "TODOS");
                listaMarcas.add(0, jSONObject);
            }
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(listaMarcas).toString();
        }
    }

    @RequestMapping(value = "actualizaModelo.htm")
    public @ResponseBody
    String actualizaModelo(ModelMap model, HttpServletRequest request) {
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String idMarca = request.getParameter("idMarca");
            String idModelo = request.getParameter("idModelo");
            String desc = request.getParameter("desc");
            String isNuevo = request.getParameter("isNuevo");
            TbModeloMarca tbModeloMarca;
            if (idModelo != null) {
                if (isNuevo.length() > 0) {
                    tbModeloMarca = gestionDelegate.buscarTbModeloMarca(idMarca, idModelo);
                    tbModeloMarca.setDescripcion(desc.toUpperCase());
                    gestionDelegate.actualizarTbModeloMarca(tbModeloMarca);
                    servicioListas1.cargaListaModelos();
                    msg = "SE GUARD&Oacute; SATISFACTORIAMENTE";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.EXITO);
                } else {
                    if (gestionDelegate.buscarTbModeloMarca(idMarca, idModelo) == null) {
                        TbModeloMarcaPK pk = new TbModeloMarcaPK();
                        pk.setIdMarca(idMarca);
                        pk.setIdModelo(idModelo);
                        tbModeloMarca = new TbModeloMarca(pk);
                        tbModeloMarca.setDescripcion(desc);
                        gestionDelegate.registrarTbModeloMarca(tbModeloMarca);
                        servicioListas1.cargaListaModelos();
                        msg = "SE GUARD&Oacute; SATISFACTORIAMENTE";
                        respuesta.setMensaje(msg);
                        respuesta.setId(TO_Respuesta.EXITO);
                    } else {
                        msg = "EL ID MODELO YA SE ENCUENTRA REGISTRADO";
                        respuesta.setMensaje(msg);
                        respuesta.setId(TO_Respuesta.FRACASO);
                    }
                }

            } else {
                msg = "ID MODELO ES NULO";
                respuesta.setMensaje(msg);
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (Exception ex) {

            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "eliminarModelo.htm")
    public @ResponseBody
    String eliminarModelo(ModelMap model, HttpServletRequest request) {
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String idMarca = request.getParameter("idMarca");
            String idModelo = request.getParameter("idModelo");
            if (idMarca != null) {
                TbModeloMarca tbModeloMarcaMarca = gestionDelegate.buscarTbModeloMarca(idMarca, idModelo);
                if (tbModeloMarcaMarca != null) {
                    gestionDelegate.eliminarTbModeloMarca(tbModeloMarcaMarca);
                    servicioListas1.cargaListaModelos();
                    msg = "SE ELIMIN&Oacute; SATISFACTORIAMENTE";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.EXITO);

                } else {
                    msg = "" + idMarca.trim() + "-" + idModelo.trim() + " NO ENCONTRADO";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.FRACASO);
                }

            } else {
                msg = "ID MARCA ES NULO";
                respuesta.setMensaje(msg);
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (Exception ex) {

            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    public void generarArchivoExcelWebAC(List<TableBeanBinding_EstadisticosConsumos> dat, HttpServletResponse response) throws ClassNotFoundException {
        try {
            Date now = Calendar.getInstance().getTime();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
            response.setContentType("application/octet-stream");
            response.setHeader("Content-Disposition", "attachment;filename=reporteAnalisisConsumo_" + sdf.format(now) + ".xls");
            ServletOutputStream out;
            try {
                out = response.getOutputStream();
                int nfila = dat.size();
                String cabecera = "Nro Inscrip. \t Cod catastral \t Nombre \t Reclamo \t Situación \t Estado \t Per. Ini. \t Per. Fin. \t Prob. \t Prov \t Dist \r\n";
                out.write(cabecera.getBytes(), 0, cabecera.length());
                for (int i = 0; i < nfila; i++) {
                    String cadena = "" + dat.get(i).getNum_inscripcion() + "\t"
                            + "" + dat.get(i).getCod_catastral() + "\t"
                            + "" + dat.get(i).getNombre() + "\t"
                            + "" + dat.get(i).isReclamo_actual() + "\t"
                            + "" + dat.get(i).getSituacion_con() + "\t"
                            + "" + dat.get(i).getEstado_cliente() + "\t"
                            + "" + dat.get(i).getPer_ini_usuario() + "\t"
                            + "" + dat.get(i).getPer_fin_usuario() + "\t"
                            + "" + dat.get(i).getProb_subregistro() + "\t"
                            + "" + dat.get(i).getProvincia() + "\t"
                            + "" + dat.get(i).getDistrito() + " \r\n";
                    out.write(cadena.getBytes(), 0, cadena.length());
                }
                out.flush();
                out.close();
            } catch (Exception ex) {
            }
        } finally {
        }
    }

    @RequestMapping(value = "GenerarArchivoExcelAC.htm")
    public @ResponseBody
    String GenerarArchivoExcelAC(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) throws Exception {
        int total = 0;
        int provincia = 0, distrito = 0, sector = 0, zona = 0, via = 0, subgrupo = 0, categoria = 0;
        double volumen = 0;
        String fec_instalacion = "", periodo = "", prob_sub = "";
        List<TableBeanBinding_EstadisticosConsumos> lista = null;
        try {
            provincia = Integer.parseInt(request.getParameter("cmbProvinciaAC"));
            distrito = Integer.parseInt(request.getParameter("cmbDistritoAC"));
            sector = Integer.parseInt(request.getParameter("cmbSectorAC"));
            zona = Integer.parseInt(request.getParameter("cmbZonaAC"));
            via = Integer.parseInt(request.getParameter("cmbViaAC"));
            subgrupo = Integer.parseInt(request.getParameter("cmbGruposAC"));
            categoria = Integer.parseInt(request.getParameter("cmbCategoriaAC"));
            volumen = Double.parseDouble(request.getParameter("txtVolPromAC"));
        } catch (NumberFormatException nfe) {
        }
        fec_instalacion = request.getParameter("txtFechInstAC");
        periodo = request.getParameter("txtPeriodoacConsultar");
        prob_sub = request.getParameter("cmbProbAC").trim();
        total = this.gestionDelegate.getCantidadEstadisticosDetalle(provincia, distrito, sector, zona, via, subgrupo, categoria, volumen, fec_instalacion, periodo, prob_sub);
        lista = this.gestionDelegate.getEstadisticosDetalle(0, total, provincia, distrito, sector, zona, via, subgrupo, categoria, volumen, fec_instalacion, periodo, prob_sub);
        if (lista.size() > 0) {
            try {
                generarArchivoExcelWebAC(lista, response);
            } catch (ClassNotFoundException ex) {
                verlog.warn("EXCEPCI&Oacute;N: GenerarArchivoExcelAC.htm");
            }
        } else {
        }
        return "#";
    }

    @RequestMapping(value = "GenerarReporte_DetallePlanMantenimiento.htm")
    public @ResponseBody
    String GenerarReporte_DetallePlanMantenimiento(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {

        String cad = "";

        int num_plan = Integer.parseInt(req.getParameter("num_plan"));
        String tipo_archivo = req.getParameter("tipo_archivo");

        Map parametros = new HashMap();
        parametros.put("num_plan", num_plan);

        try {
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        } catch (IOException ex) {
            verlog.warn("EXCEPCI&Oacute;N: GenerarReporte_DetallePlanMantenimiento.htm" + ex.toString());
        }

        if (tipo_archivo.equalsIgnoreCase("pdf")) {
            visualizarReporteWeb(tipo_archivo, parametros, "Rep_Cmed_MedidoresEnMantenimiento_x_NumPlan", req, res, "Detalle Plan de Mantenimiento Nro:" + num_plan, false);
        } else {
            visualizarReporteWeb(tipo_archivo, parametros, "Rep_Cmed_MedidoresEnMantenimiento_x_NumPlan_XLS", req, res, "Detalle Plan de Mantenimiento Nro:" + num_plan, false);
            //"Criticas_"+id_provincia+"_"+id_distrito+"_"+id_sector+"_"+id_ciclo+"-Per_"+mes+"_"+anio
        }

        return "#";
    }

    @RequestMapping(value = "CargaHistMedidorCliente.htm")
    public @ResponseBody
    String cargaHistMedidorCliente(ModelMap modelo, HttpServletRequest request) {
        String idMedidor = request.getParameter("txtNroMedidor_CHMC");
        TbSuministro suministro = null;
        TO_Respuesta respuesta = new TO_Respuesta();
        List<TableBeanBinding_DetalleMedidorCliente> ldcm = new ArrayList<TableBeanBinding_DetalleMedidorCliente>(1);
        JSONObject obj = new JSONObject();
        try {
            TbMedidor tbMedidor = gestionDelegate.buscarMedidor(idMedidor);
            if (tbMedidor == null) {
                throw new ExceptionComercial("MEDIDOR NO ENCONTRADO");
            }

            for (TbObjetoTipo ob : servicioListas1.getListaCapacidad()) {
                if (ob.getTbObjetoTipoPK().getIdObjetoTipo().equals(tbMedidor.getIdCapacidadMedidorT())) {
                    obj.element("capacidad", "" + ob.getDescripcion());
                }
            }
            for (TbObjetoTipo ob : servicioListas1.getListaCondicion()) {
                if (ob.getTbObjetoTipoPK().getIdObjetoTipo().equals(tbMedidor.getIdCondicionIngresoT())) {
                    obj.element("condicion", "" + ob.getDescripcion());
                }
            }
            for (TbObjetoTipo ob : servicioListas1.getListaDiametro()) {
                if (ob.getTbObjetoTipoPK().getIdObjetoTipo().equals(tbMedidor.getIdDiametroT())) {
                    obj.element("diametro", "" + ob.getDescripcion());
                }
            }
            obj.element("modelo", "" + buscarTbModeloMarca(tbMedidor.getTbModeloMarca().getTbModeloMarcaPK().getIdModelo(), tbMedidor.getTbModeloMarca().getTbMarca().getIdMarca()).getDescripcion());
            obj.element("marca", "" + tbMedidor.getTbModeloMarca().getTbMarca().getDescripcion());
            obj.element("anioFabMedidor", "" + tbMedidor.getAnio());
            suministro = this.gestionDelegate.buscarClienteActualMedidor(tbMedidor);
            ldcm = gestionDelegate.buscarListaDetalleMedidorCliente(idMedidor);
            obj.element("listaSuministrosHistorico", JSONSerializer.toJSON(ldcm).toString());

            if (suministro != null) {
                TbCliente cliente = delegateCatastro.buscarPropietario(suministro.getNumInscripcion());
                obj.element("numeroSuministro", suministro.getNumInscripcion());
                obj.element("nombreTitularSuministro", cliente.getTbClientePK().getIdCliente() + " - " + suministro.getNombreTitularSuministro());
                obj.element("direccionSuministro", HelperCadenas.convierteComillasQuotHtml(suministro.getDireccionTitularSuministro()));

            } else {
                obj.element("numeroSuministro", "SUMINISTRO NO ASIGNADO");
                obj.element("nombreTitularSuministro", "NO HAY CLIENTE ASOCIADO AL MEDIDOR");
                obj.element("direccionSuministro", "NO HAY DIRECCION ASOCIADA");
            }
            obj.element("esMedidorRobado", gestionDelegate.esMedidorRobado(idMedidor));
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(obj).toString());
            respuesta.setMensaje("MEDIDOR ENCONTRADO ");

        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn(ec.toString(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "buscarMedidor_envioLaboratorio.htm")
    public @ResponseBody
    String buscarMedidor_envioLaboratorio(ModelMap modelo, HttpServletRequest req) {

        TO_Respuesta respuesta = new TO_Respuesta();
        String idMedidor = Util_Request.getString(req, "id_medidor");
        JSONObject jsonObject = new JSONObject();
        try {
            TbMedidor obj = gestionDelegate.buscarMedidor(idMedidor);

            if (obj != null) {
                if (gestionDelegate.esMedidorRobado(idMedidor)) {
                    throw new ExceptionComercial("EL MEDIDOR " + idMedidor + " NO PUEDE SER ENVIADO A LABORATORIO DEBIDO A QUE HA SIDO REPORTADO COMO ROBADO");
                }
                boolean tieneEnvioPendiente = gestionDelegate.medidorTieneEnvioLaboratorioPendiente(idMedidor);
                if (tieneEnvioPendiente) {
                    throw new ExceptionComercial("MEDIDOR TIENE ENVIO AL LABORATORIO Y NO SE LE HA REALIZADO PRUEBA DE CONTRASTACIÓN");
                }
                jsonObject.element("idMedidor", "" + obj.getIdMedidor());
                String cap = "";
                for (TbObjetoTipo ob : servicioListas1.getListaCapacidad()) {
                    if (ob.getTbObjetoTipoPK().getIdObjetoTipo().equals(obj.getIdCapacidadMedidorT())) {
                        jsonObject.element("capacidad", "" + ob.getDescripcion());
                    }
                }
                for (TbObjetoTipo ob : servicioListas1.getListaCondicion()) {
                    if (ob.getTbObjetoTipoPK().getIdObjetoTipo().equals(obj.getIdCondicionIngresoT())) {
                        jsonObject.element("condicion", "" + ob.getDescripcion());
                    }
                }
                for (TbObjetoTipo ob : servicioListas1.getListaDiametro()) {
                    if (ob.getTbObjetoTipoPK().getIdObjetoTipo().equals(obj.getIdDiametroT())) {
                        jsonObject.element("diametro", "" + ob.getDescripcion());
                    }
                }
                jsonObject.element("modelo", "" + buscarTbModeloMarca(obj.getTbModeloMarca().getTbModeloMarcaPK().getIdModelo(), obj.getTbModeloMarca().getTbMarca().getIdMarca()).getDescripcion());
                jsonObject.element("marca", "" + obj.getTbModeloMarca().getTbMarca().getDescripcion());
                jsonObject.element("fechaFabMedidor", "" + obj.getAnio());

                Long num_inscripcion_medidor = gestionDelegate.buscarSuministroAsignado(obj.getIdMedidor());
                if (num_inscripcion_medidor != null) {
                    TbSuministro suministro = delegateCatastro.consultarSuministro(num_inscripcion_medidor);
                    TbCliente cliente = delegateCatastro.buscarPropietario(num_inscripcion_medidor);
                    jsonObject.element("numInscripcionUlt", "" + num_inscripcion_medidor);
                    jsonObject.element("propietarioSuministro", cliente.getTbClientePK().getIdCliente() + " - " + suministro.getNombreTitularSuministro());
                    jsonObject.element("direccionSuministro", HelperCadenas.convierteComillasQuotHtml(suministro.getDireccionTitularSuministro()));
                } else {
                    jsonObject.element("numInscripcionUlt", "SUMINISTRO NO ASIGNADO");
                    jsonObject.element("propietarioSuministro", "NO HAY CLIENTE ASOCIADO AL MEDIDOR");
                    jsonObject.element("direccionSuministro", "NO HAY DIRECCION ASOCIADA");
                }

                String idEstadoMedidorT = obj.getIdEstadoMedidorT();
                if (idEstadoMedidorT == null) {
                    throw new RuntimeException("FALTAN CAMPOS DEL MEDIDOR");
                }

                if (obj.getIdEstadoMedidorT().equals(Parametro.IdEstadoMedidorT_DESCARTADO.getVal())) {   // "02")) {
                    respuesta.setMensaje("EL MEDIDOR SE ENCUENTRA " + Parametro.IdEstadoMedidorT_DESCARTADO.getDescripcion());
                    respuesta.setId(TO_Respuesta.FRACASO);
                } else {
                    respuesta.setMensaje("C&oacute;digo de Medidor encontrado");
                    respuesta.setId(TO_Respuesta.EXITO);
                }

            } else {
                respuesta.setMensaje("MEDIDOR NO ENCONTRADO");
                respuesta.setId(TO_Respuesta.FRACASO);
            }

            respuesta.setData(JSONSerializer.toJSON(jsonObject).toString());
        } catch (ExceptionComercial ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.getMessage());
            verlog.warn("buscarMedidor_envioLaboratorio.htm", ex);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.getMessage());
            verlog.warn("buscarMedidor_envioLaboratorio.htm", ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }

    }

    @RequestMapping(value = "enviarMedidorALaboratorio.htm")
    public @ResponseBody
    String enviarMedidorALaboratorio(HttpServletRequest request) {

        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String idMedidor = Util_Request.getString(request, "id_medidor");
            String idMotivoEnvioT = Util_Request.getString(request, "id_motivo_t");
            String fechaCitacion = Util_Request.getString(request, "fecha_citacion");
            Date horaCitacion = Util_Request.getHora(request, "hora_citacion");
            Integer lectura = Util_Request.getInt(request, "lectura");

            DatosEnvioMedidorLaboratorio datosEnvioMedidorLaboratorio = new DatosEnvioMedidorLaboratorio();
            datosEnvioMedidorLaboratorio.setIdMedidor(idMedidor);
            datosEnvioMedidorLaboratorio.setIdMotivoEnvio(idMotivoEnvioT);
            datosEnvioMedidorLaboratorio.setUsuarioRegistro(servicioUsuario.getDniUsuario());
            datosEnvioMedidorLaboratorio.setFechaCitacion(fechaCitacion);
            datosEnvioMedidorLaboratorio.setHoraCitacion(horaCitacion);
            datosEnvioMedidorLaboratorio.setLectura(lectura);

            TbMedidorEnvioLaboratorio tbMedidorEnvioLaboratorio = gestionDelegate.enviarMedidorToLaboratorio(datosEnvioMedidorLaboratorio);

            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE ENVIO MEDIDOR A LABORATORIO SATISFACTORIAMENTE. NNroDE ENVIO: " + tbMedidorEnvioLaboratorio.getIdEnvio());

        } catch (ExceptionComercial ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.getMessage());
            verlog.warn("enviarMedidorALaboratorio.htm", ex);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.getMessage());
            verlog.warn("enviarMedidorALaboratorio.htm", ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "revalidarsesion.htm")
    public @ResponseBody
    String revalidarsesion(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        respuesta.setId(TO_Respuesta.EXITO);
        respuesta.setMensaje("OK");
        return JSONSerializer.toJSON(respuesta).toString();
    }

    private void exportarExcelPruebasContrastacionPorReclamo(Map parametros, HttpServletRequest req, HttpServletResponse res) {
        try {
            List<me_TableBeanBinding_PruebasContrastacionXReclamo> lista = new ArrayList<me_TableBeanBinding_PruebasContrastacionXReclamo>();          
            lista = gestionDelegate.buscarPruebasDeContrastacionPorReclamo(parametros);
            //lista.add(new me_TableBeanBinding_PruebasContrastacionXReclamo(1L, "Piura", "Catacaos", "nombre 1", "dir1", "calif 1", "2014-09-11", "estatado 1", "marca 1", "diametro 1", 1000L, "med001", (Double) 3.5, (Double) 2.5, (Double) 1.5, "septiembre", "tipo 1"));
            //lista.add(new me_TableBeanBinding_PruebasContrastacionXReclamo(2L, "Piura", "Piura", "nombre 2", "dir2", "calif 2", "2014-09-11", "estatado 2", "marca 2", "diametro 2", 1000L, "med002", (Double) 3.5, (Double) 2.5, (Double) 1.5, "septiembre", "tipo 2"));

            int mesIni = (Integer) parametros.get("MES");
            int anioIni = (Integer) parametros.get("ANIO");
            int mesFin = (Integer) parametros.get("MES_FINAL");
            int anioFin = (Integer) parametros.get("ANIO_FINAL");

            String fileName = directorio_tmp + "pruebasDeContrastacionPorReclamo_" + mesIni + "-" + anioIni + "_" + mesFin + "-" + anioFin+".xls";
            int fuente01 = 10, fuente02 = 9;
            int anchoCol1 = 10, anchoCol2 = 15, anchoCol3 = 40;
            int posXTabla = 3;

            File miFile = new File(fileName);
            WritableWorkbook workbook = Workbook.createWorkbook(miFile);
            WritableSheet sheet = workbook.createSheet("Pruebas de contrastacion por reclamo", 0);
            sheet.setPageSetup(PageOrientation.LANDSCAPE);
            SheetSettings sheetSetting = sheet.getSettings();
            sheetSetting.setScaleFactor(45);
            WritableFont wf1 = new WritableFont(WritableFont.TIMES, fuente01, WritableFont.BOLD, true);
            wf1.setColour(Colour.BLACK);
            WritableFont wf2 = new WritableFont(WritableFont.TIMES, fuente01, WritableFont.NO_BOLD, false);
            wf1.setColour(Colour.BLACK);

            WritableCellFormat cf = new WritableCellFormat(wf1);
            cf.setBackground(Colour.GRAY_50);
            cf.setAlignment(Alignment.CENTRE);
            cf.setShrinkToFit(true);
            cf.setVerticalAlignment(VerticalAlignment.CENTRE);
            cf.setBorder(Border.ALL, BorderLineStyle.THIN);

            WritableFont wfTitulo = new WritableFont(WritableFont.TIMES, fuente01, WritableFont.BOLD, true);
            wfTitulo.setColour(Colour.BLACK);

            WritableCellFormat cfTitle = new WritableCellFormat(wfTitulo);
            cfTitle.setAlignment(Alignment.CENTRE);
            cfTitle.setVerticalAlignment(VerticalAlignment.CENTRE);
            cfTitle.setWrap(true);

            WritableCellFormat cfInfo = new WritableCellFormat(wf1);
            cfInfo.setAlignment(Alignment.LEFT);
            cfInfo.setVerticalAlignment(VerticalAlignment.TOP);
            cfInfo.setWrap(true);
            
            WritableCellFormat cfInfoValor = new WritableCellFormat(wf2);
            cfInfo.setAlignment(Alignment.LEFT);
            cfInfo.setVerticalAlignment(VerticalAlignment.TOP);
            cfInfo.setWrap(true);
            //Posicion y tamaño de las celdas            
            sheet.setColumnView(0, anchoCol2);
            sheet.setColumnView(1, anchoCol2);
            sheet.setColumnView(2, anchoCol2);
            sheet.setColumnView(3, anchoCol2);
            sheet.setColumnView(4, anchoCol2);
            sheet.setColumnView(5, anchoCol2);
            sheet.setColumnView(6, anchoCol2);
            sheet.setColumnView(7, anchoCol2);
            sheet.setColumnView(8, anchoCol3);
            sheet.setColumnView(9, anchoCol3);
            sheet.setColumnView(10, anchoCol2);
            sheet.setColumnView(11, anchoCol2);
            sheet.setColumnView(12, anchoCol2);

            sheet.setRowView(0, 500);
            sheet.setRowView(1, 470);
            sheet.setRowView(3, 430);           

            Label labelTitulo = new Label(0, 0, "REPORTE DE CONTRASTACIÓN EN EL LABORATORIO DE MEDIDORES DE AGUA POTABLE", cfTitle);
            sheet.addCell(labelTitulo);
            sheet.mergeCells(0, 0, 16, 0);

            Label labelInfoProvincia = new Label(0, 1, "PROVINCIA: ", cfInfo);
            sheet.addCell(labelInfoProvincia);
            
            Label labelInfoPeriodoIni = new Label(2, 1, "PERIODO INICIAL: ", cfInfo);
            sheet.addCell(labelInfoPeriodoIni);
            
            Label labelInfoPeriodoFin = new Label(4, 1, "PERIODO FINAL: ", cfInfo);
            sheet.addCell(labelInfoPeriodoFin);

            String[] nombreColumnas = {"Nro REGISTRO", "Nro INSCRIPCION", "ID MEDIDOR", "MARCA", "DIAMETRO", "ALTA", "MEDIA", "BAJA",
                "NOMBRE", "DIRECCION", "DISTRITO", "FECHA", "CALIFICACION"};

            Label label1 = new Label(0, posXTabla, nombreColumnas[0], cf);
            sheet.addCell(label1);
            Label label2 = new Label(1, posXTabla, nombreColumnas[1], cf);
            sheet.addCell(label2);
            Label label3 = new Label(2, posXTabla, nombreColumnas[2], cf);
            sheet.addCell(label3);
            Label label4 = new Label(3, posXTabla, nombreColumnas[3], cf);
            sheet.addCell(label4);
            Label label5 = new Label(4, posXTabla, nombreColumnas[4], cf);
            sheet.addCell(label5);
            Label label6 = new Label(5, posXTabla, nombreColumnas[5], cf);
            sheet.addCell(label6);
            Label label7 = new Label(6, posXTabla, nombreColumnas[6], cf);
            sheet.addCell(label7);
            Label label8 = new Label(7, posXTabla, nombreColumnas[7], cf);
            sheet.addCell(label8);
            Label label9 = new Label(8, posXTabla, nombreColumnas[8], cf);
            sheet.addCell(label9);
            Label label10 = new Label(9, posXTabla, nombreColumnas[9], cf);
            sheet.addCell(label10);
            Label label11 = new Label(10, posXTabla, nombreColumnas[10], cf);
            sheet.addCell(label11);
            Label label12 = new Label(11, posXTabla, nombreColumnas[11], cf);
            sheet.addCell(label12);
            Label label13 = new Label(12, posXTabla, nombreColumnas[12], cf);
            sheet.addCell(label13);

            WritableFont wfcontenido = new WritableFont(WritableFont.TIMES, fuente02, WritableFont.NO_BOLD, false);
            wfcontenido.setColour(Colour.BLACK);
            WritableCellFormat cf2 = new WritableCellFormat(wfcontenido);
            cf2.setLocked(false);
            cf2.setBorder(Border.ALL, BorderLineStyle.THIN);
            cf2.setWrap(true);

            WritableCellFormat cf3 = new WritableCellFormat(wfcontenido);
            cf3.setBorder(Border.ALL, BorderLineStyle.THIN);
            cf3.setAlignment(Alignment.CENTRE);
            cf3.setVerticalAlignment(VerticalAlignment.CENTRE);
            cf3.setWrap(true);

            WritableCellFormat cf4 = new WritableCellFormat(wfcontenido);
            cf4.setBorder(Border.ALL, BorderLineStyle.THIN);
            cf4.setVerticalAlignment(VerticalAlignment.CENTRE);
            cf4.setWrap(true);

            if(lista==null)verlog.debug("nulo");
            if(lista.isEmpty())verlog.debug("lista vacia");
            Label labelProvincia = new Label(1, 1, ((lista==null || lista.isEmpty())?"NO ASIGNADO":lista.get(0).getProvincia()), cfInfoValor);
            sheet.addCell(labelProvincia);
            
            Label labelPeriodoIni = new Label(3, 1, parametros.get("MES_NOMBRE").toString()+" "+parametros.get("ANIO"), cfInfoValor);
            sheet.addCell(labelPeriodoIni);
            
            Label labelPeriodoFin = new Label(5, 1, parametros.get("MES_FINAL_NOMBRE").toString()+" "+parametros.get("ANIO_FINAL"), cfInfoValor);
            sheet.addCell(labelPeriodoFin);
                     
            int i = posXTabla+1;
            int j = posXTabla+1;
            for (me_TableBeanBinding_PruebasContrastacionXReclamo temp : lista) {
                Label etiqueta = new Label(0, i++, String.valueOf(temp.getNumeroRegistro()), cf3);
                //Number etiqueta = new Number(0, i++, temp.getNum_secuencia(), cf3);
                sheet.addCell(etiqueta);
                sheet.setRowView(j++, 450);
            }
            i = posXTabla+1;
            for (me_TableBeanBinding_PruebasContrastacionXReclamo temp : lista) {
                Label etiqueta = new Label(1, i++, String.valueOf(temp.getNumInscripcion()), cf3);
                sheet.addCell(etiqueta);
            }
            i = posXTabla+1;
            for (me_TableBeanBinding_PruebasContrastacionXReclamo temp : lista) {
                Label etiqueta = new Label(2, i++, temp.getIdMedidor(), cf3);
                sheet.addCell(etiqueta);
            }
            i = posXTabla+1;
            for (me_TableBeanBinding_PruebasContrastacionXReclamo temp : lista) {
                Label etiqueta = new Label(3, i++, temp.getMarca(), cf3);
                sheet.addCell(etiqueta);
            }
            i = posXTabla+1;
            for (me_TableBeanBinding_PruebasContrastacionXReclamo temp : lista) {
                Label etiqueta = new Label(4, i++, temp.getDiametro(), cf3);
                sheet.addCell(etiqueta);
            }
            i = posXTabla+1;
            for (me_TableBeanBinding_PruebasContrastacionXReclamo temp : lista) {
                Number etiqueta = new Number(5, i++, temp.getAlta(), cf3);
                sheet.addCell(etiqueta);
            }
            i = posXTabla+1;
            for (me_TableBeanBinding_PruebasContrastacionXReclamo temp : lista) {
                Number etiqueta = new Number(6, i++, temp.getMedia(), cf3);
                sheet.addCell(etiqueta);
            }
            i = posXTabla+1;
            for (me_TableBeanBinding_PruebasContrastacionXReclamo temp : lista) {
                Number etiqueta = new Number(7, i++, temp.getBaja(), cf3);
                sheet.addCell(etiqueta);
            }
            i = posXTabla+1;
            for (me_TableBeanBinding_PruebasContrastacionXReclamo temp : lista) {
                Label etiqueta = new Label(8, i++, temp.getNombre(), cf4);
                sheet.addCell(etiqueta);
            }
            i = posXTabla+1;
            for (me_TableBeanBinding_PruebasContrastacionXReclamo temp : lista) {
                Label etiqueta = new Label(9, i++, temp.getDireccion(), cf4);
                sheet.addCell(etiqueta);
            }
            i = posXTabla+1;
            for (me_TableBeanBinding_PruebasContrastacionXReclamo temp : lista) {
                Label etiqueta = new Label(10, i++, temp.getDistrito(), cf4);
                sheet.addCell(etiqueta);
            }
            i = posXTabla+1;
            for (me_TableBeanBinding_PruebasContrastacionXReclamo temp : lista) {
                Label etiqueta = new Label(11, i++, temp.getFecha(), cf3);
                sheet.addCell(etiqueta);
            }
            i = posXTabla+1;
            for (me_TableBeanBinding_PruebasContrastacionXReclamo temp : lista) {
                Label etiqueta = new Label(12, i++, temp.getCalificacion(), cf3);
                sheet.addCell(etiqueta);
            }

            sheetSetting.setLeftMargin(0.4);
            sheetSetting.setRightMargin(0.3);
            sheetSetting.setTopMargin(0.2);
            sheetSetting.setBottomMargin(0.2);
            sheetSetting.setScaleFactor(50);
            workbook.write();
            workbook.close();
           
            String comando = "tar -czvf " + fileName + ".tar.gz " + fileName;
            Process process = Runtime.getRuntime().exec(comando);
            process.waitFor();
            archivoComprimidoDirectorioPruebasDeContrastacionPorReclamo(res, fileName + ".tar.gz");
            File archivoExcelPadron = new File(fileName);
            verlog.debug("ARCHIVO EXCEL ELIMINADO: " + archivoExcelPadron.delete());


        } catch (Exception e) {
            verlog.warn("EXCEPTION en exportarExcelPruebasContrastacionPorReclamo(): ", e);
        }
    }

    private void archivoComprimidoDirectorioPruebasDeContrastacionPorReclamo(HttpServletResponse res, String fileName) {
        try {
            File miFile = new File(fileName);
            res.setHeader("Content-Disposition", "attachment; filename=\"" + miFile.getName() + "\";");
            res.setContentType("application/x-gzip");

            FileInputStream fis = new FileInputStream(miFile);
            byte[] band = new byte[4096];
            int leidos=-1;
            while ((leidos=fis.read(band)) != -1) {
                res.getOutputStream().write(band,0,leidos);
            }
            res.getOutputStream().flush();
            res.getOutputStream().close();
            fis.close();
            if (miFile.exists()) {
                verlog.debug("SE ELIMIN&Oacute; ARCHIVO COMPRIMIDO TEMPORAL: " + miFile.delete());
            }

        } catch (Exception e) {
            verlog.warn("EXCEPTION en archivoComprimidoDirectorioPadronLecturas(): ", e);
        }

    }
    
    @RequestMapping(value = "obtenerResumenGestionMedidores.htm")
    public @ResponseBody
    String obtenerResumenGestionMedidores(
            @RequestParam(required = false, defaultValue = "") Integer idProvincia,
            @RequestParam(required = false, defaultValue = "") Integer idDistrito,
            @RequestParam(required = false, defaultValue = "") Integer idSector) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            if (idProvincia != null && idDistrito != null && idSector != null) {
                List<BeanGestionMedidores> lista = gestionDelegate.obtenerResumenGestionMedidores(idProvincia, idDistrito, idSector);
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("INFORMACI&Oacute;N OBTENIDA SATISFACTORIAMENTE. PROCEDA A REVISAR");
                rpta.setData(JSONSerializer.toJSON(lista).toString());
            } else{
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
    
    @RequestMapping(value = "obtenerDataVerificacionInicial.htm")
    public @ResponseBody
    String obtenerDataVerificacionInicial(ModelMap modelo, HttpServletRequest request) throws Exception {
        String codigoMedidor = request.getParameter("idMedidor").toString().trim();
        TbMedidor tbMedidor;
        TO_Respuesta respuesta = new TO_Respuesta();
        TO_VerificacionMedidor toVerificacionMedidor;
        String mensaje = "";
        String idMarcaMedidor;
        String idModeloMedidor;
        if (codigoMedidor.length() > 0) {
            try {
                tbMedidor = gestionDelegate.buscarMedidor(codigoMedidor);
                if (tbMedidor != null) {
                    toVerificacionMedidor = gestionDelegate.buscarVerificacionInicial(codigoMedidor);
                    if (toVerificacionMedidor != null) {
                        mensaje = "MEDIDOR ENCONTRADO " + codigoMedidor + ". YA SE REGISTRÓ VERIFICACIÓN INICIAL, PUEDE ACTUALIZAR INFORMACIÓN";
                    } else {
                        toVerificacionMedidor = new TO_VerificacionMedidor();
                    }
                    toVerificacionMedidor.setIdMedidor(tbMedidor.getIdMedidor());
                    toVerificacionMedidor.setIdTipoCertificadoAprobacionT(tbMedidor.getIdTipoCertificadoAprobacionT());
                    idMarcaMedidor = tbMedidor.getTbModeloMarca().getTbModeloMarcaPK().getIdMarca();
                    toVerificacionMedidor.setIdMarcaMedidor(idMarcaMedidor);
                    TbMarca tbMarca = gestionDelegate.buscarTbMarca(idMarcaMedidor);
                    toVerificacionMedidor.setDescMarcaMedidor(tbMarca.getDescripcion());
                    idModeloMedidor = tbMedidor.getTbModeloMarca().getTbModeloMarcaPK().getIdModelo();
                    TbModeloMarca tbModeloMarca = gestionDelegate.buscarTbModeloMarca(idMarcaMedidor, idModeloMedidor);
                    toVerificacionMedidor.setIdModeloMedidor(idModeloMedidor);
                    toVerificacionMedidor.setDescModeloMedidor(tbModeloMarca.getDescripcion());
                    toVerificacionMedidor.setIdFabricanteMedidor(tbMedidor.getIdFabricanteMedidorT());
                    toVerificacionMedidor.setIdLugarFabricacionT(tbMedidor.getIdLugarFabricacionT());
                    toVerificacionMedidor.setAnio(tbMedidor.getAnio());
                    toVerificacionMedidor.setIdTipoCertificadoAprobacionT(tbMedidor.getIdTipoCertificadoAprobacionT());
                    toVerificacionMedidor.setIdDiametroT(tbMedidor.getIdDiametroT());
                    toVerificacionMedidor.setIdCaudalMedidorT(tbMedidor.getIdCapacidadMedidorT());
                    toVerificacionMedidor.setIdAlcanceMedidorT(tbMedidor.getIdAlcanceMedidorT());
                    toVerificacionMedidor.setIdTipoMedidorT(tbMedidor.getIdTipoMedidorT());//Tipo Chorro
                    toVerificacionMedidor.setPmaMedidor(tbMedidor.getPmaMedidor());
                    toVerificacionMedidor.setTmaMedidor(tbMedidor.getTmaMedidor());
                    toVerificacionMedidor.setIdSensibilidadMedidorT(tbMedidor.getIdSensibilidadMedidorT());

                    System.out.println("JSONSerializer.toJSON(toVerificacionMedidor).toString() = " + JSONSerializer.toJSON(toVerificacionMedidor).toString());
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setData(JSONSerializer.toJSON(toVerificacionMedidor).toString());
                    respuesta.setMensaje(mensaje.length() == 0 ? "MEDIDOR ENCONTRADO, PROCEDA A REGISTRAR VERIFICACIÓN INICIAL." : mensaje);
                    return JSONSerializer.toJSON(respuesta).toString();
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("EL MEDIDOR NO SE ENCUENTRA REGISTRADO");
                }
            } catch (NoResultException e) {
                respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
                respuesta.setMensaje("MEDIDOR NO EXISTE");
                verlog.warn("obtenerDataVerificacionInicial.htm ---> " + e.getMessage());
            } catch (Exception ex) {
                respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
                respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
                verlog.warn("obtenerDataVerificacionInicial.htm", ex);
                System.out.println("ex Cau::" + ex.getCause());
                System.out.println("ex Tos::" + ex.toString());

            }
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "guardarVerificacionInicial.htm")
    public @ResponseBody
    String guardarVerificacionInicial(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        TO_VerificacionMedidor toVerificacionMedidor;
        String mensaje = "";
        JSONObject jsono;
        try {
            String toVerificacion = Util_Request.getString(request, "toVerificacionMedidor");
            jsono = JSONObject.fromObject(toVerificacion);
            toVerificacionMedidor = (TO_VerificacionMedidor) JSONObject.toBean(jsono, getJsonConfigVerificacionMedidor());
            System.out.println("toVerificacionMedidor.getIdCorrVerificacionInicial() = " + toVerificacionMedidor.getIdCorrVerificacionInicial());
            gestionDelegate.guardarVerificacionInicial(toVerificacionMedidor);
            if (toVerificacionMedidor.getIdCorrVerificacionInicial() != null) {
                System.out.println("Existe verificacion Inicial");
            } else {
                System.out.println("No existe verificacion Inicial");
            }
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(toVerificacionMedidor).toString());
            respuesta.setMensaje("SE GUARDÓ CORRECTAMENTE LA VERIFICACION INICIAL");
            return JSONSerializer.toJSON(respuesta).toString();
        } catch (NoResultException e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("MEDIDOR NO EXISTE");
            verlog.warn("guardarVerificacionInicial.htm ---> " + e.getMessage());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            verlog.warn("guardarVerificacionInicial.htm", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    private JsonConfig getJsonConfigVerificacionMedidor() {
        JsonConfig jsonConfig = new JsonConfig();
        jsonConfig.setRootClass(TO_VerificacionMedidor.class);
        return jsonConfig;
    }
    
}
