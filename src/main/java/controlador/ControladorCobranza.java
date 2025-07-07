/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

/**
 *
 * @author test
 */
import cas.delegate.DelegateCAS;
import catastro.delegate.DelegateCatastro;
import cobranza.delegate.DelegateCobranza;
import comercial.entity.TbBancoEmpresa;
import comercial.entity.TbCargaTrabajo;
import comercial.entity.TbCategoria;
import comercial.entity.TbCategoriaTasasConvenio;
import comercial.entity.TbCheque;
import comercial.entity.TbCliente;
import comercial.entity.TbClientePK;
import comercial.entity.TbConceptoPrioridadPagoXCuotaConvenio;
import comercial.entity.TbConvenio;
import comercial.entity.TbCronogramaFacturacion;
import comercial.entity.TbCronogramaFacturacionPK;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbPeriodo;
import comercial.entity.TbProcesoJudicial;
import comercial.entity.TbProcesoJudicialSeguimiento;
import comercial.entity.TbProgramaCorte;
import comercial.entity.TbProgramaLevantamiento;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReclamo;
import comercial.entity.TbSuministro;
import comercial.helper.Parametro;
import static comercial.helper.Parametro.IdTipoServicioCortar_AGUA;
import controlmedidores.delegate.GestionDelegate;
import exceptions.ExceptionAdministrarPagos;
import exceptions.ExceptionAdministrarSuministro;
import exceptions.ExceptionComercial;
import facturacion.delegate.DelegateFacturacion;
import helper.Fecha;
import helper.JSON_Util;
import helper.Util_Request;
import helper.Utiles_Convert_Entidad_TO;
import helper.Utiles_Varios;
import java.io.File;
import java.io.FileInputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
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
import mac.delegate.DelegateMAC;
import medicion.delegate.DelegateMedicion;
import net.sf.jasperreports.engine.JRExporter;
import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.export.ooxml.JRDocxExporter;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import pojo.ReciboFacturacionSanearCliente;
import pojo.TableBeanBinding_HistoricoCortesReaperturasSuministro;
import pojo.TableBeanBinding_PrevioProgramaCortes;
import pojo.cob_TableBeanBinding_ConsultarProcesoJudicial;
import pojo.cob_TableBeanBinding_ConsultarRecibosDelProcesoJudicial;
import pojo.cob_TableBeanBinding_ConsultarRecibosProcesoJudicial;
import pojo.me_TableBeanBinding_DataClie;
import pojo.me_TableBeanBinding_Previo_Reaperturas;
import pojo.me_TableBeanBinding_Previo_Suministros_Reapertura;
import recaudacion.delegate.DelegateRecaudacion;
import reclamos.delegate.DelegateReclamos;
import seguridad.servicios.ServicioUsuario;
import service.delegate.ServiceDelegate;
import servicio.ServicioListas;
import to.DatosRegistroChequeTransferencia;
import to.TO_BancoEmpresa;
import to.TO_ChequeTransferencia;
import to.TO_GestionCobranza;
import to.TO_GestionCobranzaDetalle;
import to.TO_GestionCobranzaSeguimiento;
import to.TO_GestionCobranzaTotales;
import to.TO_Respuesta;
import to.TO_SuministroActivarDesactivarFacturacion;
import to.TO_SuministroCortarActivarTomaLectura;
import to.TO_SuministroGrupo;

@Controller
@RequestMapping("/seguridadComercial")
public class ControladorCobranza {

    private static Logger verlog = LoggerFactory.getLogger(ControladorCobranza.class);
    private GestionDelegate delegateCM;
    private DelegateCobranza delegateCobranza;
    private DelegateRecaudacion delegateRecaudacion;
    private DelegateMAC delegateMAC;
    private DelegateFacturacion delegateFacturacion;
    private ServiceDelegate delegateService;
    private DelegateCatastro delegateCatastro;
    @Autowired
    private ServicioUsuario serviUsuario;
    @Autowired
    private ServicioListas servicioListas;
    @Autowired
    private DelegateMedicion delegateMedicion;
    private DelegateCAS delegateCAS;
    private String directorio_tmp;
    @Autowired
    private DelegateReclamos delegateReclamos;

    public void setDelegateCatastro(DelegateCatastro delegateCatastro) {
        this.delegateCatastro = delegateCatastro;
    }
    
    
    public GestionDelegate getDelegateCM() {
        return delegateCM;
    }

    public void setDelegateCM(GestionDelegate delegateCM) {
        this.delegateCM = delegateCM;
    }

    public DelegateCobranza getDelegateCobranza() {
        return delegateCobranza;
    }

    public void setDelegateCobranza(DelegateCobranza delegateCobranza) {
        this.delegateCobranza = delegateCobranza;
    }

    public DelegateRecaudacion getDelegateRecaudacion() {
        return delegateRecaudacion;
    }

    public void setDelegateRecaudacion(DelegateRecaudacion delegateRecaudacion) {
        this.delegateRecaudacion = delegateRecaudacion;
    }

    public DelegateMAC getDelegateMAC() {
        return delegateMAC;
    }

    public void setDelegateMAC(DelegateMAC delegateMAC) {
        this.delegateMAC = delegateMAC;
    }

    public DelegateFacturacion getDelegateFacturacion() {
        return delegateFacturacion;
    }

    public void setDelegateFacturacion(DelegateFacturacion delegateFacturacion) {
        this.delegateFacturacion = delegateFacturacion;
    }

    public void setDelegateService(ServiceDelegate delegateService) {
        this.delegateService = delegateService;
    }
    
    public void setDirectorio_tmp(String directorio_tmp) {
        this.directorio_tmp = directorio_tmp;
    }

    public DelegateCAS getDelegateCAS() {
        return delegateCAS;
    }

    public void setDelegateCAS(DelegateCAS delegateCAS) {
        this.delegateCAS = delegateCAS;
    }
    
    @RequestMapping(value = "buscarPrevioProgramaCortesSimple.htm")
    public @ResponseBody
    String buscarPrevioProgramaCortesSimple(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        int id_provincia = Util_Request.getInt(request, "idProvincia");
        int id_distrito = Util_Request.getInt(request, "idDistrito");
        int anio = Util_Request.getInt(request, "anio");
        int mes = Util_Request.getInt(request, "mes");
        int id_ciclo = Util_Request.getInt(request, "idCiclo");
        int id_sector = Util_Request.getInt(request, "idSector");
        int num_zona = Util_Request.getInt(request, "numZona");
        Integer canCortes = Util_Request.getInt(request, "canCortes");
//            Boolean prioridadMesesAdeudados = Util_Request.getBoolean(request, "prioridadMesesAdeudados");
        Boolean flagPorRangoDeuda = Util_Request.getBoolean(request, "flagPorRangoDeuda");
        Double rangoInferior = Util_Request.getDouble(request, "rangoInferior");
        Double rangoSuperior = Util_Request.getDouble(request, "rangoSuperior");
        Integer opcionNumMeses = Util_Request.getInt(request, "opcionNumMeses");
        Integer numMeses = Util_Request.getInt(request, "numMeses");
        Boolean soloSuministrosConConvenio = Util_Request.getBoolean(request, "soloSuministrosConConvenio");
        //JSONArray arrayIdCat = JSONArray.fromObject(request.getParameter("arrayIdCat"));
        String cadenaIdCategorias = Util_Request.getString(request,"cadenaIdCategorias");
        verlog.info("cadenaIdCategorias1: "+cadenaIdCategorias);
        String cadenaIdZonas = Util_Request.getString(request,"cadenaIdZonas");
        cadenaIdCategorias=cadenaIdCategorias.substring(1,cadenaIdCategorias.length());
        cadenaIdZonas=cadenaIdZonas==null?"":cadenaIdZonas.substring(1,cadenaIdZonas.length());
        verlog.info("cadenaIdCategorias2: "+cadenaIdCategorias);
        verlog.info("cadenaIdZonas: "+cadenaIdZonas);
        List<TableBeanBinding_PrevioProgramaCortes> lista;
        try {
            
            TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, id_provincia, id_distrito, id_ciclo));
           
            if (cronogramaFacturacion != null) {
                Fecha ahora = new Fecha();
                int diaInicioGeneracionCortes = new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getDiaAnio();
                int diaFinGeneracionCortes = new Fecha(cronogramaFacturacion.getFechaFinCortes()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaFinCortes()).getDiaAnio();
                int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
                if (dia_actual >= diaInicioGeneracionCortes && dia_actual <= diaFinGeneracionCortes) {
                    lista = delegateCobranza.obtenerPrevioProgramaCortesSimple(anio, mes, id_provincia, id_distrito, id_ciclo, id_sector, cadenaIdZonas, cadenaIdCategorias, flagPorRangoDeuda, rangoInferior, rangoSuperior, opcionNumMeses, numMeses, canCortes, soloSuministrosConConvenio);
                    if (lista != null && !lista.isEmpty()) {
                        respuesta.setId(TO_Respuesta.EXITO);
                        respuesta.setData(JSONSerializer.toJSON(lista).toString());
                        respuesta.setMensaje("SE ENCONTRÓ "+lista.size() +" SUMINISTRO(S) PARA CORTE");
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("NO SE ENCONTRARON SUMINISTROS DEUDORES CON LOS PAR&Aacute;METROS SELECCIONADOS ");
                    }
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    if (dia_actual < diaInicioGeneracionCortes) {
                        respuesta.setMensaje("LA FECHA ESTABLECIDA PARA EMPEZAR A GENERAR PROGRAMA DE CORTES ES EL DÍA: " + new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getFecha());
                    } else {
                        respuesta.setMensaje("YA NO PUEDE GENERAR PROGRAMAS DE CORTES:  FECHA DE FIN DE GENERACIÓN DE PROGRAMA DE CORTES FUE EL DÍA : " + new Fecha(cronogramaFacturacion.getFechaFinCortes()).getFecha());
                    }
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE HA GENERADO EL CRONOGRAMA DE FACTURACION PARA ESTE CICLO");
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION:" + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "generarProgramaCortesSimple.htm")
    public @ResponseBody
    String generarProgramaCortesSimple(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int id_provincia = Util_Request.getInt(request, "idProvincia");
            int id_distrito = Util_Request.getInt(request, "idDistrito");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            int id_ciclo = Util_Request.getInt(request, "idCiclo");
            int id_sector = Util_Request.getInt(request, "idSector");
            int num_zona = Util_Request.getInt(request, "numZona");
            Long canCortes = Util_Request.getLong(request, "canCortes");
//            Boolean prioridadMesesAdeudados = Util_Request.getBoolean(request, "prioridadMesesAdeudados");
            Boolean flagPorRangoDeuda = Util_Request.getBoolean(request, "flagPorRangoDeuda");
            Double rangoInferior = Util_Request.getDouble(request, "rangoInferior");
            Double rangoSuperior = Util_Request.getDouble(request, "rangoSuperior");
            Integer opcionNumMeses = Util_Request.getInt(request, "opcionNumMeses");
            Integer numMeses = Util_Request.getInt(request, "numMeses");
            //JSONArray arrayIdCat = JSONArray.fromObject(request.getParameter("arrayIdCat"));
            String cadenaIdCategorias = Util_Request.getString(request,"cadenaIdCategorias");
            verlog.debug("cadenaIdCategorias1: "+cadenaIdCategorias);
            String cadenaIdZonas = Util_Request.getString(request,"cadenaIdZonas");
            cadenaIdCategorias=cadenaIdCategorias.substring(1,cadenaIdCategorias.length());
            cadenaIdZonas=cadenaIdZonas==null?"":cadenaIdZonas.substring(1,cadenaIdZonas.length());
            String string = Util_Request.getString(request, "SuministrosParaCorte");
            String idTipoService = Util_Request.getString(request, "idTipoService");
            String cadenaSuministros="";
            JSONArray jsona = JSONArray.fromObject(string);
            for (int i = 0; i < jsona.size(); i++) {
                JSONObject jSONObject = jsona.getJSONObject(i);
                cadenaSuministros += ","+jSONObject.getString("numSuministro");
            }
            cadenaSuministros = (cadenaSuministros==null)?"":cadenaSuministros.substring(1,cadenaSuministros.length());
//            verlog.info("cadenaSuministros: "+cadenaSuministros);
            String dniUsuario = serviUsuario.getDniUsuario();
            
            TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, id_provincia, id_distrito, id_ciclo));
           
            if (cronogramaFacturacion != null) {
                Fecha ahora = new Fecha();
                int diaInicioGeneracionCortes = new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getDiaAnio();
                int diaFinGeneracionCortes = new Fecha(cronogramaFacturacion.getFechaFinCortes()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaFinCortes()).getDiaAnio();
                int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
                if (dia_actual >= diaInicioGeneracionCortes && dia_actual <= diaFinGeneracionCortes) {
                    String mensaje = delegateCobranza.generarProgramaCortesSimpleByStoredProcedureNeo(anio, mes, id_provincia, id_distrito, id_ciclo, dniUsuario, cadenaSuministros, idTipoService);
//                    String mensaje = delegateCobranza.generarProgramaCortesByStoredProcedure(anio, mes, id_provincia, id_distrito, id_ciclo, id_sector, num_zona, dniUsuario, cadenaIdZonas, cadenaIdCategorias, canCortes, flagPorRangoDeuda, rangoInferior, rangoSuperior, opcionNumMeses, numMeses);
                    String[] arrayMensaje = mensaje.split("\\*\\*\\*");
                    JSONObject obj = new JSONObject();
                    if (Integer.parseInt(arrayMensaje[1]) > 0) {
                        respuesta.setId(TO_Respuesta.EXITO);
                        respuesta.setMensaje("SE GENER&Oacute; PROGRAMA DE CORTES N&#176; " + arrayMensaje[1] + ", CON " + arrayMensaje[2] + " CORTES");
                        obj.put("numPrograma", arrayMensaje[1]);
                        obj.put("cantCortesEncontrados", arrayMensaje[2]);
                        obj.put("cantCortesPorGenerar", arrayMensaje[3]);
                        respuesta.setData(JSONSerializer.toJSON(obj).toString());
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("NO SE ENCONTRARON SUMINISTROS DEUDORES CON LOS PAR&Aacute;METROS SELECCIONADOS ");
                    }
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    if (dia_actual < diaInicioGeneracionCortes) {
                        respuesta.setMensaje("LA FECHA ESTABLECIDA PARA EMPEZAR A GENERAR PROGRAMA DE CORTES ES EL DÍA: " + new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getFecha());
                    } else {
                        respuesta.setMensaje("YA NO PUEDE GENERAR PROGRAMAS DE CORTES:  FECHA DE FIN DE GENERACIÓN DE PROGRAMA DE CORTES FUE EL DÍA : " + new Fecha(cronogramaFacturacion.getFechaFinCortes()).getFecha());
                    }
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE HA GENERADO EL CRONOGRAMA DE FACTURACION PARA ESTE CICLO");
            }
           
        } catch (RuntimeException e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(e.toString());
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "GenerarReporte_ProgramaCortes.htm")
    public @ResponseBody
    String GenerarReporte_ProgramaCortes(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        long numPrograma = Util_Request.getLong(req, "numPrograma");
        String tipoServicioCortar ="";
        try {
            Map parametros = new HashMap();
            TbProgramaCorte programa = delegateCobranza.buscarProgramaCortes(numPrograma);
            Parametro param = Parametro.getTipoServicioCortar(programa.getIdTipoServicioCortar());
            if(param != null){
                switch(param){
                    case IdTipoServicioCortar_AGUA:
                        if(programa.getCorteDrastico()){
                            tipoServicioCortar = "DRÁSTICO DE "+param.getDescripcion();
                        }else{
                            tipoServicioCortar = "SIMPLE DE "+param.getDescripcion();
                        }
                        break;
                    case IdTipoServicioCortar_DESAGUE:
                        tipoServicioCortar = "DE "+param.getDescripcion();
                        break;
                }
            }
            parametros.put("num_programa", numPrograma);
            parametros.put("id_ciclo", programa.getIdCiclo());
            parametros.put("fecha_generacion", programa.getFechaGeneracion());
            parametros.put("periodo", String.format("%02d", programa.getIdPeriodoMes())+ " - " +programa.getIdPeriodoAnio());
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            parametros.put("tipoServicioCortar", tipoServicioCortar);
            visualizarReporteWeb(parametros, "Rep_Cob_programaCortesDetalle", req, res, "PROGRAMA DE CORTES "+tipoServicioCortar+" Nro " + numPrograma);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }

        return "#";
    }
    
    @RequestMapping(value = "GenerarReporte_ProgramaLevantamientos.htm")
    public @ResponseBody
    String GenerarReporte_ProgramaLevantamientos(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        long numPrograma = Util_Request.getLong(req, "numPrograma");
        String tipoServicioLevantar ="";
        try {
            Map parametros = new HashMap();
            TbProgramaLevantamiento programa = delegateCobranza.buscarProgramaLevantamientos(numPrograma);
            Parametro param = Parametro.getTipoServicioLevantar(programa.getIdTipoServicioLevantar());
            if (param != null) {
                tipoServicioLevantar = "DE " + param.getDescripcion();
            }
            parametros.put("num_programa", numPrograma);
            parametros.put("id_ciclo", programa.getIdCiclo());
            parametros.put("fecha_generacion", programa.getFechaGeneracion());
            parametros.put("periodo", String.format("%02d", programa.getIdPeriodoMes())+ " - " +programa.getIdPeriodoAnio());
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            parametros.put("tipoServicioLevantar", tipoServicioLevantar);
            visualizarReporteWeb(parametros, "Rep_Cob_programaLevantamientosDetalle", req, res, "PROGRAMA DE LEVANTAMIENTOS "+tipoServicioLevantar+" Nro " + numPrograma);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }

        return "#";
    }

    @RequestMapping(value = "GenerarReporte_CortesPendientesProgramaCortes.htm")
    public @ResponseBody
    String GenerarReporte_CortesPendientesProgramaCortes(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        long numPrograma = Util_Request.getLong(req, "numPrograma");
        String tipoServicioCortar ="";
        try {
            Map parametros = new HashMap();
            TbProgramaCorte programa = delegateCobranza.buscarProgramaCortes(numPrograma);
            Parametro param = Parametro.getTipoServicioCortar(programa.getIdTipoServicioCortar());
            if(param != null){
                switch(param){
                    case IdTipoServicioCortar_AGUA:
                        if(programa.getCorteDrastico()){
                            tipoServicioCortar = "DRÁSTICO DE "+param.getDescripcion();
                        }else{
                            tipoServicioCortar = "SIMPLE DE "+param.getDescripcion();
                        }
                        break;
                    case IdTipoServicioCortar_DESAGUE:
                        tipoServicioCortar = "DE "+param.getDescripcion();
                        break;
                }
            }
            parametros.put("num_programa", numPrograma);
            parametros.put("id_ciclo", programa.getIdCiclo());
            parametros.put("fecha_generacion", programa.getFechaGeneracion());
            parametros.put("periodo", String.format("%02d", programa.getIdPeriodoMes())+ " - " +programa.getIdPeriodoAnio());
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            parametros.put("tipoServicioCortar", tipoServicioCortar);
            visualizarReporteWeb(parametros, "Rep_Cob_CortesPendientesprogramaCortesDetalle", req, res, "PROGRAMA DE CORTES "+tipoServicioCortar+"Nro " + numPrograma);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }

        return "#";
    }

    @RequestMapping(value = "verificarProgramaCortes.htm")
    public @ResponseBody
    String verificarProgramaCortes(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int id_provincia = Util_Request.getInt(request, "idProvincia");
            int id_distrito = Util_Request.getInt(request, "idDistrito");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            int id_ciclo = Util_Request.getInt(request, "idCiclo");
            long numPrograma = Util_Request.getLong(request, "numPrograma");
            boolean existePrograma = delegateCobranza.existeProgramaCortes(numPrograma, id_provincia, id_distrito, id_ciclo);
            if (existePrograma) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("PROGRAMA DE CORTES ENCONTRADO");
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("verificarProgramaCortes.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();        
    }

    @RequestMapping(value = "verificarReaperturasConexion.htm")
    public @ResponseBody
    String verificarReaperturasConexion(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int id_provincia = Util_Request.getInt(request, "idProvincia");
            int id_distrito = Util_Request.getInt(request, "idDistrito");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            int id_ciclo = Util_Request.getInt(request, "idCiclo");
            String dniUsuario = this.serviUsuario.getDniUsuario();
            List<me_TableBeanBinding_Previo_Reaperturas> lista;
            lista = delegateCobranza.ObtenerPrevioReaperturasPendientes(id_provincia, id_distrito, id_ciclo, Boolean.FALSE, dniUsuario);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("REAPERTURAS ENCONTRADAS: " + lista.size());
            respuesta.setData(JSONSerializer.toJSON(lista).toString());
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("verificarReaperturasConexion.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "GenerarReporte_reaperturasConexion.htm")
    public @ResponseBody
    String GenerarReporte_reaperturasConexion(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        int id_provincia = Util_Request.getInt(req, "idProvincia");
        int id_distrito = Util_Request.getInt(req, "idDistrito");
        int id_ciclo = Util_Request.getInt(req, "idCiclo");
        try {
            Map parametros = new HashMap();
            parametros.put("id_provincia", id_provincia);
            parametros.put("id_distrito", id_distrito);
            parametros.put("id_ciclo", id_ciclo);
            parametros.put("flag_inserta_accion", Boolean.TRUE);
            parametros.put("dni_usuario", this.serviUsuario.getDniUsuario());
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            visualizarReporteWeb(parametros, "Rep_Cob_reapertura_conexion_detalle", req, res, "REAPERTURAS CONEXIÓN ");
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }

        return "#";
    }

    @RequestMapping(value = "verificarReportesCobranza.htm")
    public @ResponseBody
    String verificarReportesCobranza(ModelMap modelo, HttpServletRequest request) {
        Integer nro_reporte = Util_Request.getInt(request, "nro_reporte");
        String numInscripcion = Util_Request.getString(request, "numInscripcion");
        Long numReclamo = Util_Request.getLong(request, "numReclamo");
        Long numConvenio = Util_Request.getLong(request, "numConvenio");
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            switch (nro_reporte) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 13:
                case 14:
                case 15:
                case 17:    
                case 18:    
                case 19:    
                case 101:
                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setMensaje("");
                    break;
                case 5:
                case 12:
                    TbSuministro suministro = delegateCM.buscarSuministro(numInscripcion);
                    if (suministro != null) {
                        rpta.setId(TO_Respuesta.EXITO);
                        rpta.setMensaje("SUMINISTRO ENCONTRADO");
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje(String.format("NO EXISTE SUMINISTRO %s", numInscripcion));
                    }
                    break;
                case 16:     
                    TbReclamo tbReclamo = delegateReclamos.buscarTbReclamo(numReclamo);
                    if (tbReclamo != null) {
                        rpta.setId(TO_Respuesta.EXITO);
                        rpta.setMensaje("NUM. DE RECLAMO ENCONTRADO.");
                        System.out.println("exito");
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NUM. RECLAMO NO ENCONTRADO");
                        System.out.println("falso");
                    } 
                    break;
                case 20:
                    TbConvenio tbConvenio = delegateMAC.buscarConvenio(numConvenio);
                    if(tbConvenio != null){
                        rpta.setId(TO_Respuesta.EXITO);
                        rpta.setMensaje("CONVENIO ENCONTRADO.");
                    }else{
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("CONVENIO NO ENCONTRADO");
                    }
                    break;
                default:
                    throw new RuntimeException("REPORTE NO IMPLEMENTADO");

            }
        } catch (RuntimeException e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.getMessage());
            verlog.warn(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.getMessage());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(rpta).toString();

    }

    @RequestMapping(value = "verificarReportesCobranzaJudicial.htm")
    public @ResponseBody
    String verificarReportesCobranzaJudicial(ModelMap modelo, HttpServletRequest request) {
        Integer nro_reporte = Util_Request.getInt(request, "nro_reporte");
        TO_Respuesta rpta = new TO_Respuesta();

        try {
            switch (nro_reporte) {
                case 1: {
                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setMensaje("");
                    break;

                }
            }
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(rpta).toString();

    }

    @RequestMapping(value = "GenerarReporteCobranza.htm")
    public @ResponseBody
    String GenerarReporteCobranza(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        try {
            String parametros_request = Util_Request.getString(req, "parametros");
            JSONArray array_parametros = JSONArray.fromObject(parametros_request);
            int nro_rep = Util_Request.getInt(req, "nro_rep");
            Map parametros = Utiles_Varios.obtenerParametrosRequestFromArrayJSON(array_parametros);
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            String format = Util_Request.getString(req, "format");
            if (format.equals("xls")) {
                parametros.put("flag_excel", true);
            } else if (format.equals("pdf")) {
                parametros.put("flag_excel", false);
            }
            switch (nro_rep) {
                case 1:
                    visualizarReporteWebPorTipoDoc("pdf",parametros, "Rep_Cob_ReciboFacturacionByTipoPago", req, res, "RECIBOS DE FACTURACION POR TIPO DE PAGO");//num_insc
                    break;
                case 2:
                    visualizarReporteWebPorTipoDoc("pdf",parametros, "Rep_Cob_facturacionCargoEpsgrau", req, res, "RECIBOS DE FACTURACION A CARGO DE LA EPS GRAU");//num_insc
                    break;
                case 3:
                    Boolean flag_seis_meses = (Boolean) parametros.get("flag_seis_meses");
                    if (flag_seis_meses) {
                        visualizarReporteWebPorTipoDoc(format, parametros, "Rep_Cob_facturacionPorGruposSeisMeses", req, res, "FACTURACION POR GRUPO - ULTIMOS SEIS MESES");//num_insc
                    } else {
                        visualizarReporteWebPorTipoDoc(format, parametros, "Rep_Cob_facturacionPorGrupos", req, res, "FACTURACION POR GRUPO");//num_insc
                    }
                    break;
                case 4:
                    visualizarReporteWebPorTipoDoc("pdf",parametros, "Rep_Cob_Suministros_Facturacion_Anulada", req, res, "RECIBOS CON FACTURACION ANULADA");//num_insc
                    break;
                case 5:
                    visualizarReporteWebPorTipoDoc("pdf",parametros, "Rep_Cob_HistoricoCortesReaperturasSuministro", req, res, "HISTÓRICO CORTES/REAPERTURAS POR SUMINISTRO");//num_insc
                    break;
                case 6:
                    visualizarReporteWebPorTipoDoc(format,parametros, "Rep_Cob_ConsultarEjecucionRegularizacionCortesByPeriodo", req, res, "CONTROL DE PROGRAMA DE CORTES POR PERIODO");//num_insc
                    break;
                case 7:
                    visualizarReporteWebPorTipoDoc(format,parametros, "Rep_Cob_ConsultarEjecucionRegularizacionCortesByNumPrograma", req, res, "CONTROL DE PROGRAMA DE CORTES POR NRO PROGRAMA");//num_insc
                    break;
                case 8:
                    visualizarReporteWebPorTipoDoc(format,parametros, "Rep_Cob_ConsultarEjecucionRegularizacionCortesByFechas", req, res, "CONTROL DE PROGRAMA DE CORTES POR FECHAS");//num_insc
                    break;
                case 9:
                    visualizarReporteWebPorTipoDoc(format,parametros, "Rep_Cob_DatosDeSuministrosParaInfocorp", req, res, "DATOS DE SUMINISTROS PARA INFOCORP");//num_insc
                    break;
                case 10:
                    visualizarReporteWebPorTipoDoc(format,parametros, "Rep_Cob_ProgramaCortesLocalidadPeriodo", req, res, "PROGRAMA DE CORTES POR LOCALIDAD-PERIODO");//num_insc
                    break;
                case 11:
                    visualizarReporteWebPorTipoDoc(format,parametros, "Rep_Cob_ProgramaCortesResumenLocalidadPeriodo", req, res, "RESUMEN DE PROGRAMA DE CORTES POR LOCALIDAD-PERIODO");//num_insc
                    break;
                case 12:
                    visualizarReporteWebPorTipoDoc(format,parametros, "Rep_Cob_HistProgCortes", req, res, "HISTORIAL DE PROGRAMAS DE CORTE POR SUMINISTRO");
                    break;
                case 13:
                    visualizarReporteWebPorTipoDoc(format,parametros, "Rep_Cob_CortesReaperturasPorPeriodo", req, res, "CORTES/REAPERTURAS POR PERIODO");
                    break;
                case 14:
                    visualizarReporteWebPorTipoDoc(format, parametros, "Rep_Cob_SuministrosImpedimentoTemporal", req, res, "SUMINISTROS CON IMPEDIMENTO TEMPORAL");
                    break;
                case 15:
                    visualizarReporteWebPorTipoDoc(format, parametros, "Rep_Cob_SuministrosCambioSituacionConexionYEstadoFacturacionSinPrograma", req, res, "SUMINISTROS CON CAMBIOS EN SITUACIÓN DE CONEXIONES(SIN PROGRAMA DE CORTES)");
                    break;
                case 16:
                    visualizarReporteWebPorTipoDoc(format, parametros, "Rep_Cob_Incidencias_Facturacion", req, res, "INFORME DE INCIDENCIAS DE FACTURACION");
                    break;
                case 17:
                    visualizarReporteWebPorTipoDoc(format, parametros, "Rep_Cob_historico_de_cobranza", req, res, "HISTORICO DE CONSUMOS");
                    break;    
                case 18:
                    visualizarReporteWebPorTipoDoc(format, parametros, "Rep_Cob_InformeIncidenciasFacturacion", req, res, "INFORME DE INCIDENCIAS DE FACTURACIÓN");
                    break;    
                case 19:
                    visualizarReporteWebPorTipoDoc(format, parametros, "Rep_Cob_DocumentoEmitidosTipoDocumentoSolicitante", req, res, "DOCUMENTOS EMITIDOS(COLATERALES/FACTURAS ELECTRONICAS)");
                    break;  
                case 20:
                    parametros.put("dni_usuario", this.serviUsuario.getDniUsuario());
                    visualizarReporteWebPorTipoDoc(format, parametros, "Rep_Cob_ResumenFacturacionPagoCuotasConvenio", req, res, "RESUMEN DE FACTURACIÓN Y PAGO DE CUOTAS DE CONVENIO");
                    break;
                case 101:
                    parametros.put("esconfecha", true);
                    visualizarReporteWebPorTipoDoc("pdf", parametros, "Rep_Cob_SuministrosSaneamiento", req, res, "SUMINISTROS EN SANEAMIENTO");//num_insc
                    break;
            }
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }        
        return "#";
    }
    
//    public String getNombreReporteGestionCobtranza(Map parametros){
//        return "";
//    }

    @RequestMapping(value = "GenerarReporteProcesosJudiciales.htm")
    public @ResponseBody
    String GenerarReporteProcesosJudiciales(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        int nro_rep = Util_Request.getInt(req, "bREP_JUD_COB");
        Map parametros = new HashMap();

        try {

            Integer id_provincia = Integer.parseInt(req.getParameter("txt_id_provincia_REP_COB_H").equals("0") || req.getParameter("txt_id_provincia_REP_COB_H").isEmpty() ? "-1" : req.getParameter("txt_id_provincia_REP_COB_H"));
            Integer id_distrito = Integer.parseInt(req.getParameter("txt_id_distrito_REP_COB_H").equals("0") || req.getParameter("txt_id_distrito_REP_COB_H").isEmpty() ? "-1" : req.getParameter("txt_id_distrito_REP_COB_H"));
            Integer id_estado_proceso = Integer.parseInt(req.getParameter("txt_id_proceso_REP_COB").equals("0") || req.getParameter("txt_id_proceso_REP_COB").isEmpty() ? "-1" : req.getParameter("txt_id_proceso_REP_COB"));
            String fecha1 = req.getParameter("txt_fec_inicial_REP_JUD_COB");
            String fecha2 = req.getParameter("txt_fec_final_REP_JUD_COB");



            parametros.put("id_estado", id_estado_proceso);
            parametros.put("id_provincia", id_provincia);
            parametros.put("id_distrito", id_distrito);
            parametros.put("fecha1", fecha1);
            parametros.put("fecha2", fecha2);


            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            //verlog.debug("reporte nro: " + nro_rep + "\ntipo_pago: " + tipo_pago + "\nanio: " + anio + "\nmes: " + mes);

        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
        switch (nro_rep) {
            case 1:
                visualizarReporteWeb(parametros, "Rep_Cob_procesos_judiciales", req, res, "PROCESOS JUDICIALES");//num_insc
                break;
//            case 2:
//                visualizarReporteWeb(parametros, "Rep_Mac_SolicitudesPendientes", req, res, "SOLICITUDES PENDIENTES");//num_insc
//                break;

        }


        return "#";
    }

    public void visualizarReporteWeb(Map parametros, String nomReporte, HttpServletRequest req, HttpServletResponse res, String fileName) {
        try {
            String name = (fileName != null && !fileName.isEmpty()) ? fileName : "reporte";
            this.generarReporteWeb("pdf",parametros, nomReporte + ".jasper", req, res, name);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
    }
     public void visualizarReporteWebPorTipoDoc(String tipo_doc,Map parametros, String nomReporte, HttpServletRequest req, HttpServletResponse res, String fileName) {
        try {
            String name = (fileName != null && !fileName.isEmpty()) ? fileName : "reporte";
            this.generarReporteWeb(tipo_doc, parametros, nomReporte + ".jasper", req, res, name);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
    }

    public void generarReporteWeb(String tipo, Map<String, String> params, String reporte, HttpServletRequest req, HttpServletResponse res, String fileName) throws ClassNotFoundException {
        if (tipo.trim().equalsIgnoreCase("pdf")) {
            tipo = "application/pdf";
        } else if (tipo.trim().equalsIgnoreCase("txt")) {
            tipo = "text/html";
        } else if (tipo.trim().equalsIgnoreCase("xls")) {
            tipo = "application/vnd.ms-excel";
        } else if (tipo.trim().equalsIgnoreCase("docx")) {
            tipo = "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
        }
        try {
            JRExporter exporter = null;
            JasperPrint jasperPrint = delegateCM.generarReporte(reporte, params);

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
                exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, response.getOutputStream());
            } else if ("text/html".equals(tipo)) {
                exporter = new JRHtmlExporter();
                exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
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
                
            } else if ("application/vnd.openxmlformats-officedocument.wordprocessingml.document".equals(tipo)) {
                response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + ".docx\";");
                response.setContentType(tipo);
                exporter = new JRDocxExporter();
                exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, response.getOutputStream());
            }
            
            if (exporter != null) {
                exporter.exportReport();
            }
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
       
    }

    @RequestMapping(value = "buscarCategoriaTasasConvenios.htm")
    public @ResponseBody
    String buscarCategoriaTasasConvenios(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        Long id_categoria = Util_Request.getLong(req, "id_categoria");
        String id_tipo_convenio = req.getParameter("id_tipo_convenio");
        TbCategoriaTasasConvenio categoriaTasasConvenio;
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            rpta.setId(TO_Respuesta.EXITO);


            categoriaTasasConvenio = delegateCobranza.buscarCategoriaTasasConvenio(id_categoria, id_tipo_convenio);
            if (categoriaTasasConvenio != null) {
                rpta.setData("" + categoriaTasasConvenio.getTasa());
                rpta.setMensaje("TASA ENCONTRADA");
            } else {
                rpta.setMensaje("INGRESE LA NUEVA TASA");
                rpta.setData("NO ASIGNADA");
            }



        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }

        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "guardarCategoriaTasasConvenios.htm")
    public @ResponseBody
    String guardarCategoriaTasasConvenios(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        Long id_categoria = Util_Request.getLong(req, "id_categoria");
        String id_tipo_convenio = req.getParameter("id_tipo_convenio");
        Double nueva_tasa = Util_Request.getDouble(req, "nueva_tasa");

        TO_Respuesta rpta = new TO_Respuesta();
        try {
            rpta.setId(TO_Respuesta.EXITO);
            TbCategoriaTasasConvenio categoriaTasasConvenio = new TbCategoriaTasasConvenio(id_categoria, id_tipo_convenio);
            categoriaTasasConvenio.setTasa(new BigDecimal(nueva_tasa));
            categoriaTasasConvenio.setTbCategoria(new TbCategoria(id_categoria));


            delegateCobranza.guardarCategoriaTasasConvenio(categoriaTasasConvenio);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("TASA GUARDADA CORRECTAMENTE");


        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }

        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarPrioridadConceptos.htm")
    public @ResponseBody
    String buscarPrioridadConceptos(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            List<TbConceptoPrioridadPagoXCuotaConvenio> buscarConceptoPrioridad = delegateCobranza.buscarConceptoPrioridad();
            JSONArray data = new JSONArray();
            for (TbConceptoPrioridadPagoXCuotaConvenio conceptoPrioridad : buscarConceptoPrioridad) {
                JSONObject obj = new JSONObject();
                obj.put("idConcepto", conceptoPrioridad.getIdConcepto());
                obj.put("descripcionConcepto", conceptoPrioridad.getTbConceptos().getDescripcion());
                obj.put("prioridad", conceptoPrioridad.getPrioridad());
                data.add(obj);
            }
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE ENCONTRARON " + buscarConceptoPrioridad.size() + " CONCEPTOS ORDENADOS POR PRIORIDAD");
            respuesta.setData(JSONSerializer.toJSON(data).toString());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "guardarConceptoPrioridad.htm")
    public @ResponseBody
    String guardarConceptoPrioridad(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        String msg;
        try {

            long idConcepto = Util_Request.getLong(request, "idConcepto");
            int prioridad = Util_Request.getInt(request, "prioridad");

            boolean guardado;
            guardado = delegateCobranza.guardaConceptoPrioridad(idConcepto, prioridad);
            if (guardado) {
                msg = "SE HA ESTABLECIDO PRIORIDAD AL CONCEPTO";
                rpta.setMensaje(msg);
                rpta.setId(TO_Respuesta.EXITO);
            } else {
                msg = "NO SE HA PODIDO ESTABLECER LA PRIORIDAD AL CONCEPTO";
                rpta.setMensaje(msg);
                rpta.setId(TO_Respuesta.FRACASO);
            }

        }catch(ExceptionComercial e){
                rpta.setMensaje(e.getMessage());
                rpta.setId(TO_Respuesta.FRACASO);
        }
        catch (Exception e) {
            //verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
        }
        
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "consultar_procesos_judiciales.htm")
    public @ResponseBody
    String consultar_procesos_judiciales(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        String msg = "";
        try {
            Long num_inscripcion = Util_Request.getLong(request, "num_inscripcion");
            TbSuministro suministro = delegateCM.buscarSuministro("" + num_inscripcion);
            if (suministro != null) {
                if (suministro.getHabilitado() == true) {
                    JSONObject o = new JSONObject();
                    List<cob_TableBeanBinding_ConsultarProcesoJudicial> lista = delegateCobranza.buscar_ProcesosJudiciales(num_inscripcion);
                    cob_TableBeanBinding_ConsultarProcesoJudicial aux1 = lista.get(0);
                    o.put("num_inscripcion", aux1.getNum_inscrip());
                    o.put("cod_catastral", suministro.getIdProvincia() + "." + suministro.getIdDistrito() + "." + suministro.getIdSector() + "." + suministro.getIdManzana() + "." + suministro.getLote() + "." + suministro.getSublote());
                    o.put("direccion", aux1.getDireccion());
                    o.put("id_cliente", aux1.getId_client());
                    o.put("nombre", aux1.getNombre());
                    o.put("id_tipo_doc", aux1.getTipo_doc());
                    JSONArray array = new JSONArray();
                    if (lista.size() > 0 && aux1.getId_proceso() != null) {
                        o.put("cant_procesos", lista.size());

                        for (cob_TableBeanBinding_ConsultarProcesoJudicial r : lista) {
                            JSONObject o1 = new JSONObject();
                            o1.put("fec_registro", r.getFec_registro());
                            o1.put("id_estado_proceso", r.getId_estado_proceso());
                            o1.put("estado_proceso", r.getEstado_proceso());
                            o1.put("comentario", r.getComent());
                            o1.put("id_proceso", r.getId_proceso());
                            o1.put("monto_total", r.getMonto_total());
                            o1.put("cantidad", r.getCantidad());
                            array.add(JSONSerializer.toJSON(o1.toString()).toString());

                        }
                    } else {
                        o.put("cant_procesos", 0);
                    }
                    o.put("data1", JSONSerializer.toJSON(array.toString()).toString());
                    List<cob_TableBeanBinding_ConsultarRecibosProcesoJudicial> lista2 = delegateCobranza.buscar_recibosProcesosJudiciales(num_inscripcion);
                    JSONArray array2 = new JSONArray();
                    for (cob_TableBeanBinding_ConsultarRecibosProcesoJudicial r2 : lista2) {
                        JSONObject o2 = new JSONObject();
                        o2.put("cod_recibo", r2.getCod_recibo());
                        o2.put("id_recibo", r2.getId_recibo());
                        o2.put("estado", r2.getEstado());
                        o2.put("id_estado", r2.getId_estado());
                        o2.put("fec_vencimiento", r2.getFecha_vencimiento());
                        o2.put("periodo", r2.getPeriodo());
                        o2.put("total_pendiente", r2.getTotal_pendiente());
                        o2.put("cod_nota", r2.getCod_nota() == null ? "" : r2.getCod_nota());
                        o2.put("total_nota", r2.getMonto_nota() == null ? "" : r2.getMonto_nota());
                        o2.put("select", "true");
                        array2.add(JSONSerializer.toJSON(o2.toString()).toString());

                    }
                    o.put("data2", JSONSerializer.toJSON(array2.toString()).toString());


                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setMensaje("DATOS CARGADOS CORRECTAMENTE");
                    rpta.setData(JSONSerializer.toJSON(o.toString()).toString());
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("EL SUMINISTRO SE ENCUENTRA ANULADO");
                }
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("EL SUMINISTRO NO EXISTE");
            }
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "consultar_seguimiento_procesos_judicial.htm")
    public @ResponseBody
    String consultar_seguimiento_procesos_judicial(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        String msg = "";
        try {

            Long num_proceso = Util_Request.getLong(request, "id_proceso");
            JSONObject obj_send = new JSONObject();

            List<TbProcesoJudicialSeguimiento> lista = delegateCobranza.buscar_seguimientoProcesosJudiciales(num_proceso);

            JSONArray array = new JSONArray();
            for (TbProcesoJudicialSeguimiento obj : lista) {
                JSONObject o = new JSONObject();
                o.put("nro_seguimiento", obj.getSeCorrProcesoJudicialSeguimiento());
                o.put("fecha", new Fecha(obj.getFechaSeguimiento()).getFecha());
                o.put("id_estado_proceso", obj.getIdEstadoProcesoJudicialT());
                o.put("estado_proceso", Parametro.getEstadoProcesoJudicial(obj.getIdEstadoProcesoJudicialT()).getDescripcion());
                o.put("comentario", obj.getComentario());
                array.add(JSONSerializer.toJSON(o.toString()).toString());
            }

            obj_send.put("data1", JSONSerializer.toJSON(array.toString()).toString());


            List<TbObjetoTipo> lista_objeto = delegateCM.buscarObjetoTipo("7002");
            TbProcesoJudicial procesoJudicial = delegateCobranza.buscar_ProcesoJudicial(num_proceso);
            JSONArray array2 = new JSONArray();
            for (TbObjetoTipo obj : lista_objeto) {
                JSONObject o = new JSONObject();
                if (Integer.parseInt(obj.getTbObjetoTipoPK().getIdObjetoTipo()) > Integer.parseInt(procesoJudicial.getIdEstadoProcesoJudicialT())) {
                    o.put("id", obj.getTbObjetoTipoPK().getIdObjetoTipo());
                    o.put("descripcion", obj.getDescripcion());
                    array2.add(o);
                }

            }
            obj_send.put("cant_estados", array2.size());
            obj_send.put("lista_estado", JSONSerializer.toJSON(array2.toString()).toString());
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(obj_send.toString()).toString());
        } catch (Exception e) {
            //verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "actualizar_estado_proceso_judicial.htm")
    public @ResponseBody
    String actualizar_estado_proceso_judicial(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        String msg = "";
        try {

            Long num_proceso = Util_Request.getLong(request, "id_proceso");
            Integer id_estado = Util_Request.getInt(request, "id_estado");
            String comentario = Util_Request.getString(request, "comentario");


            TbProcesoJudicial judicial = delegateCobranza.buscar_ProcesoJudicial(num_proceso);
            judicial.setIdEstadoProcesoJudicialT("" + id_estado);

            TbProcesoJudicialSeguimiento seguimiento = new TbProcesoJudicialSeguimiento();
            seguimiento.setComentario(comentario);
            seguimiento.setFechaSeguimiento(Calendar.getInstance().getTime());
            seguimiento.setHoraSeguimiento(Calendar.getInstance().getTime());
            seguimiento.setIdEstadoProcesoJudicialT("" + id_estado);
            String usuario_responsable = ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername();
            seguimiento.setIdUsuario(usuario_responsable);
            seguimiento.setTbProcesoJudicial(judicial);
            delegateCobranza.actualizarEstadoProcesoJudicial(judicial, seguimiento);


            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE ACTUALIZO CORRECTAMENTE EL ESTADO DEL PROCESO JUDICIAL");
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "guardar_proceso_judicial.htm")
    public @ResponseBody
    String guardar_proceso_judicial(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        String msg = "";
        try {

            String comentario = Util_Request.getString(request, "comentario");
            Long num_inscripcion = Util_Request.getLong(request, "num_inscripcion");
            String id_tipo_documento = Util_Request.getString(request, "id_tipo_documento");
            String id_cliente = Util_Request.getString(request, "id_cliente");
            JSONArray arrayCodigoRecibos = JSONArray.fromObject(request.getParameter("codigo_recibos"));
            Date now = Calendar.getInstance().getTime();
            TbProcesoJudicial judicial = new TbProcesoJudicial();
            judicial.setComentario(comentario);
            judicial.setFechaRegistro(now);
            judicial.setHoraRegistro(now);
            judicial.setIdEstadoProcesoJudicialT(Parametro.IdEstadoProcesoJudicial_EN_REQUERIMIENTO_PROCESAL.getVal());
            String usuario_responsable = ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername();
            judicial.setIdUsuario(usuario_responsable);
            judicial.setTbSuministro(new TbSuministro(num_inscripcion));
            judicial.setTbCliente(new TbCliente(new TbClientePK(id_tipo_documento, id_cliente)));


            TbProcesoJudicialSeguimiento seguimiento = new TbProcesoJudicialSeguimiento();
            seguimiento.setComentario(comentario);
            seguimiento.setFechaSeguimiento(now);
            seguimiento.setHoraSeguimiento(now);
            seguimiento.setIdEstadoProcesoJudicialT(Parametro.IdEstadoProcesoJudicial_EN_REQUERIMIENTO_PROCESAL.getVal());
            seguimiento.setIdUsuario(usuario_responsable);
            seguimiento.setTbProcesoJudicial(judicial);

            List<TbReciboFacturacion> lista_recibos = new ArrayList<TbReciboFacturacion>();
            for (int i = 0; i < arrayCodigoRecibos.size(); i++) {
                JSONObject cod_recibo = arrayCodigoRecibos.getJSONObject(i);
                Long id_recibo = cod_recibo.getLong("id_recibo");

                TbReciboFacturacion reciboFacturacion = delegateMAC.buscarReciboFacturacion(id_recibo);
                lista_recibos.add(reciboFacturacion);

            }
            delegateCobranza.guardarProcesoJudicial(judicial, seguimiento, lista_recibos);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE ACTUALIZO CORRECTAMENTE EL ESTADO DEL PROCESO JUDICIAL");
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "consultar_Recibos_Relacionados_Proceso.htm")
    public @ResponseBody
    String consultar_Recibos_Relacionados_Proceso(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        String msg = "";
        try {

            Long num_proceso = Util_Request.getLong(request, "id_proceso");
            JSONObject obj_send = new JSONObject();

            List<cob_TableBeanBinding_ConsultarRecibosDelProcesoJudicial> lista = delegateCobranza.consultarRecibosRelacionadosProcesoJudicial(num_proceso);

            JSONArray array = new JSONArray();
            for (cob_TableBeanBinding_ConsultarRecibosDelProcesoJudicial obj : lista) {
                JSONObject o = new JSONObject();
                o.put("cod_recibo", obj.getCod_recibo());
                o.put("periodo", obj.getPeriodo());
                o.put("id", obj.getId());
                o.put("monto_recibo", obj.getMonto_recibo());
                o.put("cod_nota", obj.getCod_nota());
                o.put("monto_nota", obj.getMonto_nota());

                array.add(JSONSerializer.toJSON(o.toString()).toString());
            }

            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(array.toString()).toString());
        } catch (Exception e) {
            //verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarUsuarioaSanear.htm")
    public @ResponseBody
    String buscarUsuarioaSanear(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        Long numInscripcion = Util_Request.getLong(request, "num_inscripcion");

        try {
            ReciboFacturacionSanearCliente buscarRecibos = delegateRecaudacion.buscarReciboFacturacionSanearCliente(numInscripcion);

            if (buscarRecibos != null) {
                respuesta.setId(TO_Respuesta.EXITO);
                JSONObject jsono = new JSONObject();
                jsono.put("recibos", JSONSerializer.toJSON(buscarRecibos));
                if (!buscarRecibos.isRecibosSaneados()) {
                    jsono.put("saneados", true);
                    respuesta.setMensaje("USUARIO LISTO PARA SANEAMIENTO");
                } else {
                    jsono.put("saneados", false);
                    respuesta.setMensaje("CLIENTE YA SE ENCUENTRA SANEADO");
                }
                respuesta.setData(jsono.toString());

            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("SUMINISTRO TIENE TODOS SUS RECIBOS CANCELADOS");
            }
        } catch (ExceptionAdministrarSuministro ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.getMessage());
        } catch (ExceptionAdministrarPagos ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.getMessage());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.getMessage());
        }

//        delegateRecaudacion.buscarReciboFacturacion(Long.MIN_VALUE, );
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "sanearCliente.htm")
    public @ResponseBody
    String sanearCliente(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        Long numInscripcion = Util_Request.getLong(request, "num_inscripcion");
        String numResolucion = Util_Request.getString(request, "num_resolucion");
        Date fecha;
        try {
            double monto_total = Util_Request.getDouble(request, "monto_total");
            fecha = Util_Request.getDate(request, "fecha_resolucion");
            List<Long> listaNumCodigoNotas = new ArrayList<Long>(1);
            listaNumCodigoNotas = delegateRecaudacion.guardarReciboFacturacionSanearCliente(numInscripcion, numResolucion, monto_total, fecha);
            respuesta.setId(TO_Respuesta.EXITO);            
            respuesta.setMensaje("CLIENTE SANEADO EXITOSAMENTE");
//            if (!listaNumCodigoNotas.isEmpty()) {
//                JSONArray jsona = new JSONArray();
//                for (Long codigoRuta : listaNumCodigoNotas) {
//                    JSONObject jsono = new JSONObject();
//                    jsono.put("codigoRuta", codigoRuta);
//                    jsona.add(jsono);
//                }
//                respuesta.setId(TO_Respuesta.EXITO);
//                respuesta.setData(JSONSerializer.toJSON(jsona.toString()).toString());
//                respuesta.setMensaje("CLIENTE SANEADO EXITOSAMENTE");
//            } else {
//                respuesta.setId(TO_Respuesta.FRACASO);
//                respuesta.setMensaje("NO SE PUDO SANEAR CLIENTE");
//            }

        } catch (ExceptionComercial ex) {
            respuesta.setId(TO_Respuesta.FRACASO);            
            respuesta.setMensaje(ex.getMessage());
        }catch (ParseException ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);            
            respuesta.setMensaje(ex.getMessage());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "imprimirNotasSanearCliente.htm")
    public @ResponseBody
    String imprimirNotasSanearCliente(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        String codigosNotas = Util_Request.getString(req, "codigosNotas");
        try {
            Map parametros = new HashMap();
            parametros.put("codigosNotas", codigosNotas);
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            visualizarReporteWeb(parametros, "Rep_Cob_NotaSaneadasCliente", req, res, "NOTAS DE CREDITO");
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }

        return "#";

    }

    @RequestMapping(value = "buscarSuministroActivarDesactivarFacturacion.htm")
    public @ResponseBody
    String buscarSuministroActivarDesactivarFacturacion(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        Long numInscripcion = Util_Request.getLong(request, "num_inscripcion");

        try {
            TO_SuministroActivarDesactivarFacturacion buscarSuministroNumInscripcion = delegateCobranza.buscarSuministroNumInscripcionActivarDesactivarFacturacion(numInscripcion);

            if (buscarSuministroNumInscripcion != null) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(buscarSuministroNumInscripcion).toString());

                respuesta.setMensaje("SUMINISTRO ENCONTRADO CON FACTURACI&Oacute;N " + (buscarSuministroNumInscripcion.isFlagFacturacion() ? "ACTIVADA" : "CORTADA"));
            }

        } catch (ExceptionAdministrarSuministro ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.getMessage());
        } catch (ExceptionAdministrarPagos ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.getMessage());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.getMessage());
        }

//        delegateRecaudacion.buscarReciboFacturacion(Long.MIN_VALUE, );
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarSuministroCortarActivarTomaLectura.htm")
    public @ResponseBody
    String buscarSuministroCortarActivarTomaLectura(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        Long numInscripcion = Util_Request.getLong(request, "num_inscripcion");

        try {
            TO_SuministroCortarActivarTomaLectura buscarSuministroNumInscripcion = delegateCobranza.buscarSuministroNumInscripcionCortarActivarTomaLectura(numInscripcion);

            if (buscarSuministroNumInscripcion != null) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(buscarSuministroNumInscripcion).toString());

                respuesta.setMensaje("SUMINISTRO ENCONTRADO CON TOMA LECTURA " + (!buscarSuministroNumInscripcion.isFlagTomaLectura() ? "ACTIVADA" : "CORTADA"));
            }

        } catch (ExceptionAdministrarSuministro ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.getMessage());
        } catch (ExceptionAdministrarPagos ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.getMessage());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.getMessage());
        }

//        delegateRecaudacion.buscarReciboFacturacion(Long.MIN_VALUE, );
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "modificaSuministroFlagFacturacion.htm")
    public @ResponseBody
    String modificaSuministroFlagFacturacion(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        Long numInscripcion = Util_Request.getLong(request, "num_inscripcion");
        boolean flagFacturacionActual = Util_Request.getBoolean(request, "flag_facturacion");
        String observaciones = Util_Request.getString(request, "observaciones").toUpperCase();
        try {
            boolean modificadoSuministroFlagFacturacion = delegateCobranza.modificaSuministroFlagFacturacion(numInscripcion, flagFacturacionActual, observaciones);

            if (modificadoSuministroFlagFacturacion) {
                respuesta.setId(TO_Respuesta.EXITO);
                if (flagFacturacionActual) {
                    respuesta.setMensaje("SE CORTO FACTURACI&Oacute;N A SUMINISTRO ");
                } else {
                    respuesta.setMensaje("SE ACTIVO FACTURACI&Oacute;N A SUMINISTRO ");
                }

            }

        } catch (ExceptionAdministrarSuministro ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.getMessage());
        } catch (ExceptionAdministrarPagos ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.getMessage());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "modificaSuministroFlagTomaLectura.htm")
    public @ResponseBody
    String modificaSuministroFlagTomaLectura(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        Long numInscripcion = Util_Request.getLong(request, "num_inscripcion");
        boolean flagTomaLectura = Util_Request.getBoolean(request, "flagTomaLectura");
        String motivo = Util_Request.getString(request, "motivo").toUpperCase();
        try {
            boolean modificadoSuministroFlagFacturacion = delegateCobranza.modificaSuministroFlagTomaLectura(numInscripcion, flagTomaLectura, motivo);

            if (modificadoSuministroFlagFacturacion) {
                respuesta.setId(TO_Respuesta.EXITO);
                if (flagTomaLectura) {
                    respuesta.setMensaje("SE CORTO LA TOMA DE LECTURA A SUMINISTRO ");
                } else {
                    respuesta.setMensaje("SE ACTIVO LA TOMA DE LECTURA A SUMINISTRO ");
                }

            }

        } catch (ExceptionAdministrarSuministro ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.getMessage());
        } catch (ExceptionAdministrarPagos ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.getMessage());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    @RequestMapping(value = "generarFacturacionCortadaGFC_Cob.htm")
    public @ResponseBody
    String generarFacturacionCortadaGFC_Cob(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long idService = Util_Request.getLong(request, "idService");
            String numContratoService = Util_Request.getString(request, "numContrato");
            String fechaContratoService = Util_Request.getString(request, "fechaContrato");
            Long idCorrContratoService = null;
            Integer numSuministrosAgregados = null;
            Set<Entry<Long, Integer>> entrySet = delegateService.generarFacturacionCortada(idService, numContratoService, fechaContratoService);
            for (Entry<Long, Integer> myEntry : entrySet) {
                idCorrContratoService = myEntry.getKey();
                numSuministrosAgregados = myEntry.getValue();
            }
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE HA GENERADO FACTURACIÓN CORTADA CON  "+numSuministrosAgregados+" SUMINISTRO(S)");
            rpta.setData(""+idCorrContratoService);
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje( e.toString());
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje( e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    @RequestMapping(value = "dataClieProvinciaDistritoCiclo.htm")
    public @ResponseBody
    String emitirArchivoDataClieProvinciaDistritoCiclo(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        try {
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");
            Integer idCiclo = Util_Request.getInt(request, "idCiclo");
            String fileName;
            List<me_TableBeanBinding_DataClie> lista;
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
            Date miDate = Calendar.getInstance().getTime();
            String nombreArchivo = "dataclie" + idProvincia +"."+idDistrito+"."+idCiclo+ sdf.format(miDate) + "_.xls";
            fileName = directorio_tmp + nombreArchivo;
            lista = delegateService.emitirDataClieProvinciaDistritoCiclo(idProvincia, idDistrito, idCiclo);
            if (lista != null && lista.size() > 0) {
                archivoExcelDataClieFacturacionCortada(lista, request, res, fileName, false,false);
            }
            
            String comando = "tar -C " + directorio_tmp + " -czvf " + fileName + ".tar.gz " + nombreArchivo;
            Process process = Runtime.getRuntime().exec(comando);
            process.waitFor();
            archivoComprimidoDirectorio(request, res, fileName + ".tar.gz");
            File archivoExcelPadron = new File(fileName);
            verlog.debug("ARCHIVO EXCEL ELIMINADO: " + archivoExcelPadron.delete());

        } catch (Exception ex) {
            verlog.warn("EXCEPCI&Oacute;N en emitirPadronLecturas(): ", ex);
        }

        return "#";
    }
    
    @RequestMapping(value = "emitirArchivoFacturacionCortada.htm")
    public @ResponseBody
    String emitirArchivoFacturacionCortada(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        try {
            Long idContratoService = Util_Request.getLong(request, "idContratoService");
            String fileName;
            List<me_TableBeanBinding_DataClie> lista;
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
            Date miDate = Calendar.getInstance().getTime();
            String nombreArchivo = "facturacionCortada" + idContratoService + sdf.format(miDate) + "_.xls";
            fileName = directorio_tmp + nombreArchivo;
            lista = delegateService.emitirFacturacionCortada(idContratoService);
            if (lista != null && lista.size() > 0) {
                archivoExcelDataClieFacturacionCortada(lista, request, res, fileName, false,true);
            }
            
            String comando = "tar -C " + directorio_tmp + " -czvf " + fileName + ".tar.gz " + nombreArchivo;
            Process process = Runtime.getRuntime().exec(comando);
            process.waitFor();
            archivoComprimidoDirectorio(request, res, fileName + ".tar.gz");
            File archivoExcelPadron = new File(fileName);
            verlog.debug("ARCHIVO EXCEL ELIMINADO: " + archivoExcelPadron.delete());

        } catch (Exception ex) {
            verlog.warn("EXCEPCI&Oacute;N en emitirPadronLecturas(): ", ex);
        }

        return "#";
    }
    private void archivoComprimidoDirectorio(HttpServletRequest req, HttpServletResponse res, String fileName) {
        try {
            File miFile = new File(fileName);
            res.setHeader("Content-Disposition", "attachment; filename=\"" + miFile.getName() + "\";");
            res.setContentType("application/x-gzip");

            FileInputStream fis = new FileInputStream(miFile);
            byte[] band = new byte[4096];
            int leidos;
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
    private void archivoExcelDataClieFacturacionCortada(List<me_TableBeanBinding_DataClie> lista, HttpServletRequest req, HttpServletResponse res, String fileName, boolean enviarRed,boolean isFacturacionCortada) {
        try {
            Long idContratoService = Util_Request.getLong(req, "idContratoService");
            String nombreSheet = (isFacturacionCortada?"facturacioncortada_":"dataclie_");
            int fuente01 = 10, fuente02 = 9;
            File miFile = new File(fileName);
            WritableWorkbook workbook = Workbook.createWorkbook(miFile);
            WritableSheet sheet = workbook.createSheet(nombreSheet+idContratoService, 0);
            sheet.setPageSetup(PageOrientation.PORTRAIT);
            SheetSettings sheetSetting = sheet.getSettings();
            sheetSetting.setScaleFactor(45);
            WritableFont wf = new WritableFont(WritableFont.TIMES, fuente01, WritableFont.BOLD, true);
            wf.setColour(Colour.BLACK);

            WritableCellFormat cf = new WritableCellFormat(wf);
            cf.setBackground(Colour.GRAY_50);
            cf.setAlignment(Alignment.CENTRE);
            cf.setShrinkToFit(true);
            cf.setVerticalAlignment(VerticalAlignment.CENTRE);
            cf.setBorder(Border.ALL, BorderLineStyle.THIN);
//            cf.setIndentation(10);
//            cf.setWrap(false);


            WritableFont wfTitulo = new WritableFont(WritableFont.TIMES, fuente01, WritableFont.BOLD, true);
            wfTitulo.setColour(Colour.BLACK);

            WritableCellFormat cfTitle = new WritableCellFormat(wfTitulo);
            cfTitle.setAlignment(Alignment.CENTRE);
            cfTitle.setVerticalAlignment(VerticalAlignment.CENTRE);
            cfTitle.setWrap(true);

            WritableCellFormat cfInfo = new WritableCellFormat(wf);
            cfInfo.setAlignment(Alignment.LEFT);
            cfInfo.setVerticalAlignment(VerticalAlignment.TOP);
            cfInfo.setWrap(true);

            sheet.setColumnView(0, 15);
            sheet.setColumnView(1, 15);
            sheet.setColumnView(2, 15);
            sheet.setColumnView(3, 15);
            sheet.setColumnView(4, 15);
            sheet.setColumnView(5, 15);
            sheet.setColumnView(6, 15);
            sheet.setColumnView(7, 40);
            sheet.setColumnView(8, 40);
            sheet.setColumnView(9, 15);
            sheet.setColumnView(10, 15);
            sheet.setColumnView(11, 25);
            sheet.setColumnView(12, 15);
            sheet.setColumnView(13, 25);
            sheet.setColumnView(14, 40);
            sheet.setColumnView(15, 15);
            sheet.setColumnView(16, 15);
            sheet.setColumnView(17, 15);
            sheet.setColumnView(18, 15);
            sheet.setColumnView(19, 15);
            sheet.setColumnView(20, 15);
            sheet.setColumnView(21, 15);
            sheet.setColumnView(22, 15);
            sheet.setColumnView(23, 15);
            sheet.setColumnView(24, 40);
            sheet.setColumnView(25, 15);
            sheet.setColumnView(26, 15);
            sheet.setColumnView(27, 15);
            sheet.setColumnView(28, 15);
            sheet.setColumnView(29, 40);
            sheet.setColumnView(30, 15);
            sheet.setColumnView(31, 15);
            sheet.setColumnView(32, 15);
            sheet.setColumnView(33, 15);
            sheet.setColumnView(34, 15);
            sheet.setColumnView(35, 15);
            sheet.setColumnView(36, 15);
            sheet.setColumnView(37, 15);
            sheet.setColumnView(38, 15);
            sheet.setColumnView(39, 15);
            sheet.setColumnView(40, 15);
            sheet.setColumnView(41, 15);
            sheet.setColumnView(42, 15);
            sheet.setColumnView(43, 15);
            sheet.setColumnView(44, 15);
            sheet.setColumnView(45, 15);
            sheet.setColumnView(46, 15);
            sheet.setColumnView(47, 15);
            sheet.setColumnView(48, 15);
            sheet.setColumnView(49, 15);
            sheet.setColumnView(50, 40);
            sheet.setColumnView(51, 15);
            sheet.setColumnView(52, 15);
            sheet.setColumnView(53, 15);
            sheet.setColumnView(54, 15);            
            sheet.setColumnView(55, 15);
            sheet.setColumnView(56, 15);
            sheet.setColumnView(57, 25);
            sheet.setColumnView(58, 15);
            sheet.setColumnView(59, 15);
            sheet.setColumnView(60, 15);
            sheet.setColumnView(61, 15);
            sheet.setColumnView(62, 15);
            sheet.setColumnView(63, 15);
            sheet.setColumnView(64, 15);
            sheet.setColumnView(65, 15);
            sheet.setColumnView(66, 15);
            sheet.setColumnView(67, 15);
            sheet.setColumnView(68, 15);
            sheet.setColumnView(69, 15);
            sheet.setColumnView(70, 15);
            sheet.setColumnView(71, 15);
            sheet.setColumnView(72, 15);
            sheet.setColumnView(73, 15);
            sheet.setColumnView(74, 15);
            sheet.setColumnView(75, 15);            
            sheet.setColumnView(76, 15);
            sheet.setColumnView(77, 15);
            sheet.setColumnView(78, 15);
            sheet.setColumnView(79, 15);
            sheet.setColumnView(80, 15);
            sheet.setColumnView(81, 15);
            sheet.setColumnView(82, 15);
            sheet.setColumnView(83, 15);
            sheet.setColumnView(84, 15);
            sheet.setColumnView(85, 15);
            sheet.setColumnView(86, 15);
            sheet.setColumnView(87, 15);
            sheet.setColumnView(88, 15);
            sheet.setColumnView(89, 15);
            
            sheet.setRowView(0, 430);

            Label label10 = new Label(0, 0, "SUMINISTRO", cf);
            sheet.addCell(label10);
            Label label2 = new Label(1, 0, "PROVINCIA", cf);
            sheet.addCell(label2);
            Label label3 = new Label(2, 0, "DISTRITO", cf);
            sheet.addCell(label3);
            Label label4 = new Label(3, 0, "SECTOR", cf);
            sheet.addCell(label4);
            Label label5 = new Label(4, 0, "MANZANA", cf);
            sheet.addCell(label5);
            Label label7 = new Label(5, 0, "LOTE", cf);
            sheet.addCell(label7);
            Label label8 = new Label(6, 0, "SUBLOTE", cf);
            sheet.addCell(label8);
            Label label9 = new Label(7, 0, "CICLO", cf);
            sheet.addCell(label9);
            Label label11 = new Label(8, 0, "NOMBRE CLIENTE", cf);
            sheet.addCell(label11);
            Label label12 = new Label(9, 0, "COD CLIENTE", cf);
            sheet.addCell(label12);
            Label label13 = new Label(10, 0, "NUM ZONA", cf);
            sheet.addCell(label13);
            Label label13_1 = new Label(11, 0, "NOMBRE ZONA", cf);
            sheet.addCell(label13_1);
            Label label14 = new Label(12, 0, "NUM VIA", cf);
            sheet.addCell(label14);
            Label label14_1 = new Label(13, 0, "NOMBRE VIA", cf);
            sheet.addCell(label14_1);
            Label label15 = new Label(14, 0, "DIRECCION PREDIO", cf);
            sheet.addCell(label15);
            Label label16 = new Label(15, 0, "ESTADO PREDIO", cf);
            sheet.addCell(label16);
            Label label17 = new Label(16, 0, "TIPO SERVICIO", cf);
            sheet.addCell(label17);
            Label label18 = new Label(17, 0, "NUM CONTRATO", cf);
            sheet.addCell(label18);
            Label label19 = new Label(18, 0, "RUTA LECTURA", cf);
            sheet.addCell(label19);
            Label label20 = new Label(19, 0, "SEC RUTA LECTURA", cf);
            sheet.addCell(label20);
            Label label21 = new Label(20, 0, "RUTA REPARTO", cf);
            sheet.addCell(label21);
            Label label22 = new Label(21, 0, "SEC RUTA REPARTO", cf);
            sheet.addCell(label22);
            Label label23 = new Label(22, 0, "VOL FACT", cf);
            sheet.addCell(label23);
            Label label24 = new Label(23, 0, "MEDIDO", cf);
            sheet.addCell(label24);
            Label label25 = new Label(24, 0, "PROMEDIO", cf);
            sheet.addCell(label25);
            Label label26 = new Label(25, 0, "ASIGNADO", cf);
            sheet.addCell(label26);
            Label label27 = new Label(26, 0, "GRADUALIDAD", cf);
            sheet.addCell(label27);
            Label label28 = new Label(27, 0, "AMB. TARI", cf);
            sheet.addCell(label28);
            Label label29 = new Label(28, 0, "COD CATE", cf);
            sheet.addCell(label29);
            Label label30 = new Label(29, 0, "DESC CATE", cf);
            sheet.addCell(label30);
            Label label31 = new Label(30, 0, "SITU CONAGUA", cf);
            sheet.addCell(label31);
            Label label32 = new Label(31, 0, "SITU CODESA", cf);
            sheet.addCell(label32);
            Label label33 = new Label(32, 0, "FECHA CONAGUA", cf);
            sheet.addCell(label33);
            Label label34 = new Label(33, 0, "FECHA CODESA", cf);
            sheet.addCell(label34);
            Label label35 = new Label(34, 0, "COD MEDIDOR", cf);
            sheet.addCell(label35);
            Label label36 = new Label(35, 0, "FECHA INS. MEDIDOR", cf);
            sheet.addCell(label36);
            Label label37 = new Label(36, 0, "FACT. MES", cf);
            sheet.addCell(label37);
            Label label38 = new Label(37, 0, "FECHA PRIM FACT", cf);
            sheet.addCell(label38);
            Label label39 = new Label(38, 0, "FECHA ULT FACT", cf);
            sheet.addCell(label39);
            Label label40 = new Label(39, 0, "SALDO CTA CTE", cf);
            sheet.addCell(label40);
            Label label41 = new Label(40, 0, "TOTAL DEUDA", cf);
            sheet.addCell(label41);
            Label label42 = new Label(41, 0, "PAGADO", cf);
            sheet.addCell(label42);
            Label label43 = new Label(42, 0, "NUM REC PENDI", cf);
            sheet.addCell(label43);
            Label label44 = new Label(43, 0, "NUM CONVENIO", cf);
            sheet.addCell(label44);
            Label label45 = new Label(44, 0, "FECHA CONVENIO", cf);
            sheet.addCell(label45);
            Label label46 = new Label(45, 0, "NUM CUOTAS", cf);
            sheet.addCell(label46);
            Label label47 = new Label(46, 0, "NUM CUOTAS FACTU", cf);
            sheet.addCell(label47);
            Label label48 = new Label(47, 0, "IMPORTE CUOTAS FACTU", cf);
            sheet.addCell(label48);
            Label label49 = new Label(48, 0, "NUM CUOTAS PENDI", cf);
            sheet.addCell(label49);
            Label label50 = new Label(49, 0, "IMPORTE CUOTAS PENDI", cf);
            sheet.addCell(label50);
            Label label51 = new Label(50, 0, "DIRECCION CLIENTE", cf);
            sheet.addCell(label51);
            Label label52 = new Label(51, 0, "RECLAMO", cf);
            sheet.addCell(label52);
            Label label53 = new Label(52, 0, "DIAM. CONAGUA", cf);
            sheet.addCell(label53);
            Label label54 = new Label(53, 0, "DESC. DIAM. CONAGUA", cf);
            sheet.addCell(label54);
            Label label55 = new Label(54, 0, "DIAM. CODESA", cf);
            sheet.addCell(label55);
            Label label56 = new Label(55, 0, "DESC. DIAM. CODESA", cf);
            sheet.addCell(label56);
            Label label57 = new Label(56, 0, "COD. ULT. LECTURA", cf);
            sheet.addCell(label57);
            Label label58 = new Label(57, 0, "DESC. COD. ULT. LECTURA", cf);
            sheet.addCell(label58);
            Label label582 = new Label(58, 0, "FECHA ULT. LECTURA", cf);
            sheet.addCell(label582);
            Label label59 = new Label(59, 0, "FECHA ULT. CORTE", cf);
            sheet.addCell(label59);
            Label label60 = new Label(60, 0, "COD ULT. CORTE", cf);
            sheet.addCell(label60);
            Label label61 = new Label(61, 0, "SECTOR COMER", cf);
            sheet.addCell(label61);
            Label label62 = new Label(62, 0, "DESC SECTOR COMER", cf);
            sheet.addCell(label62);
            Label label63 = new Label(63, 0, "SECTOR OPE. AGUA", cf);
            sheet.addCell(label63);
            Label label64 = new Label(64, 0, "DESC SECTOR OPE. AGUA", cf);
            sheet.addCell(label64);
            Label label65 = new Label(65, 0, "SECTOR OPE. DESA", cf);
            sheet.addCell(label65);
            Label label66 = new Label(66, 0, "DESC SECTOR OPE. DESA", cf);
            sheet.addCell(label66);
            Label label67 = new Label(67, 0, "FECHA ULT. PAGO", cf);
            sheet.addCell(label67);
            Label label68 = new Label(68, 0, "TIPO ULT. PAGO", cf);
            sheet.addCell(label68);
            Label label69 = new Label(69, 0, "CONSUMO FACTU1", cf);
            sheet.addCell(label69);
            Label label70 = new Label(70, 0, "CONSUMO FACTU2", cf);
            sheet.addCell(label70);
            Label label71 = new Label(71, 0, "CONSUMO FACTU3", cf);
            sheet.addCell(label71);
            Label label72 = new Label(72, 0, "CONSUMO FACTU4", cf);
            sheet.addCell(label72);
            Label label73 = new Label(73, 0, "CONSUMO LEIDO1", cf);
            sheet.addCell(label73);
            Label label74 = new Label(74, 0, "CONSUMO LEIDO2", cf);
            sheet.addCell(label74);
            Label label75 = new Label(75, 0, "CONSUMO LEIDO3", cf);
            sheet.addCell(label75);
            Label label76 = new Label(76, 0, "CONSUMO LEIDO4", cf);
            sheet.addCell(label76);
            Label label77 = new Label(77, 0, "CONSUMO LEIDO5", cf);
            sheet.addCell(label77);
            Label label78 = new Label(78, 0, "CONSUMO LEIDO6", cf);
            sheet.addCell(label78);
            Label label79 = new Label(79, 0, "FACTU MES1", cf);
            sheet.addCell(label79);
            Label label80 = new Label(80, 0, "FACTU MES2", cf);
            sheet.addCell(label80);
            Label label81 = new Label(81, 0, "FACTU MES3", cf);
            sheet.addCell(label81);
            Label label82 = new Label(82, 0, "FACTU MES4", cf);
            sheet.addCell(label82);
            Label label83 = new Label(83, 0, "COBRAN MES1", cf);
            sheet.addCell(label83);
            Label label84 = new Label(84, 0, "COBRAN MES2", cf);
            sheet.addCell(label84);
            Label label85 = new Label(85, 0, "COBRAN MES3", cf);
            sheet.addCell(label85);
            Label label86 = new Label(86, 0, "COBRAN MES4", cf);
            sheet.addCell(label86);
            Label label87 = new Label(87, 0, "LECTURA MED1", cf);
            sheet.addCell(label87);
            Label label88 = new Label(88, 0, "LECTURA MED2", cf);
            sheet.addCell(label88);
            Label label89 = new Label(89, 0, "LECTURA MED3", cf);
            sheet.addCell(label89);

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
           
            int i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(0, i++, String.format("%08d",temp.getNumInscripcion()), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(1, i++, String.valueOf(temp.getIdProvincia()), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(2, i++, String.valueOf(temp.getIdDistrito()), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(3, i++, String.valueOf(temp.getIdSector()), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(4, i++, String.valueOf(temp.getIdManzana()), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(5, i++, String.valueOf(temp.getLote()), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(6, i++, String.valueOf(temp.getSubLote()), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(7, i++, String.valueOf(temp.getIdCiclo()), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(8, i++, temp.getNombreTitularSuministro(), cf4);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(9, i++, temp.getIdCliente(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(10, i++, String.valueOf(temp.getNumZona()), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(11, i++,temp.getNombreZona(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(12, i++, String.valueOf(temp.getNumVia()), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(13, i++, temp.getNombreVia(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(14, i++, temp.getDireccionPredioConjunta(), cf4);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(15, i++, temp.getIdEstadoPredio(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(16, i++, temp.getIdTipoServicio(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(17, i++, String.valueOf(temp.getNumContrato()), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(18, i++, temp.getIdRutaLectura()!=null?temp.getIdRutaLectura().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(19, i++, temp.getNumSecuenciaLectura()!=null?temp.getNumSecuenciaLectura().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(20, i++, temp.getNumRutaReparto()!=null?temp.getNumRutaReparto().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(21, i++, temp.getNumSecuenciaReparto()!=null?temp.getNumSecuenciaReparto().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(22, i++, temp.getVolFact()!=null?temp.getVolFact().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(23, i++, temp.getVolMedido()!=null?temp.getVolMedido().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(24, i++, temp.getVolPromedio()!=null?temp.getVolPromedio().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(25, i++, temp.getVolAsignado()!=null?temp.getVolAsignado().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(26, i++, temp.getVolGradualidad()!=null?temp.getVolGradualidad().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(27, i++, temp.getIdAmbitoTarifario()!=null?temp.getIdAmbitoTarifario().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(28, i++, temp.getCodCategoria(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(29, i++, temp.getDescCategoria(), cf4);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(30, i++, temp.getIdSituacionConagua(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(31, i++, temp.getIdSituacionCodesa(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(32, i++, temp.getFechaConagua(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(33, i++, temp.getFechaCodesa(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(34, i++, temp.getIdMedidor(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(35, i++, temp.getFechaInstalacionMed(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(36, i++, temp.getFactMes()!=null?temp.getFactMes().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(37, i++, temp.getFechaPrimerFacturacion(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(38, i++, temp.getFechaUltFacturacion(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(39, i++, temp.getSaldoCtaCte()!=null?temp.getSaldoCtaCte().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(40, i++, temp.getTotalDeudaRecFact()!=null?temp.getTotalDeudaRecFact().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(41, i++, temp.getPagado(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(42, i++, temp.getRecibosPendientes()!=null?temp.getRecibosPendientes().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(43, i++, temp.getNumConvenio()!=null?temp.getNumConvenio().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(44, i++, temp.getFechaConvenio(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(45, i++, temp.getTotalNumCuotas()!=null?temp.getTotalNumCuotas().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(46, i++, temp.getNumCuotasFacturadas()!=null?temp.getNumCuotasFacturadas().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(47, i++, temp.getImporteCuotasFacturadas()!=null?temp.getImporteCuotasFacturadas().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(48, i++, temp.getNumCuotasPendientes()!=null?temp.getNumCuotasPendientes().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(49, i++, temp.getImporteCuotasPendientes()!=null?temp.getImporteCuotasPendientes().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(50, i++, temp.getDireCliente(), cf4);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(51, i++, temp.getReclamo(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(52, i++, temp.getIdDiametroConagua(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(53, i++, temp.getDescDiametroConagua(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(54, i++, temp.getIdDiametroCodesa(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(55, i++, temp.getDesDiametroCodesa(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(56, i++, temp.getCodUltLectura()!=null?temp.getCodUltLectura().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(57, i++, temp.getDescCodUltLectura(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(58, i++, temp.getFechaUltLectura(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(59, i++, temp.getUltFechaCorte(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(60, i++, temp.getCodUltCorte(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(61, i++, temp.getIdSectorComercial()!=null?temp.getIdSectorComercial().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(62, i++, temp.getDescSectorComercial(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(63, i++, temp.getNumSectorOpAgua()!=null?temp.getNumSectorOpAgua().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(64, i++, temp.getDescSectorOpAgua(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(65, i++, temp.getNumSectorOpDesa()!=null?temp.getNumSectorOpDesa().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(66, i++, temp.getDescSectorOpDesa(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(67, i++, temp.getFechaUltPago(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(68, i++, temp.getUltTipoPago(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(69, i++, temp.getConsumoFacturable1()!=null?temp.getConsumoFacturable1().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(70, i++, temp.getConsumoFacturable2()!=null?temp.getConsumoFacturable2().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(71, i++, temp.getConsumoFacturable3()!=null?temp.getConsumoFacturable3().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(72, i++, temp.getConsumoFacturable4()!=null?temp.getConsumoFacturable4().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(73, i++, temp.getConsumoLeido1()!=null?temp.getConsumoLeido1().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(74, i++, temp.getConsumoLeido2()!=null?temp.getConsumoLeido2().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(75, i++, temp.getConsumoLeido3()!=null?temp.getConsumoLeido3().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(76, i++, temp.getConsumoLeido4()!=null?temp.getConsumoLeido4().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(77, i++, temp.getConsumoLeido5()!=null?temp.getConsumoLeido5().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(78, i++, temp.getConsumoLeido6()!=null?temp.getConsumoLeido6().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(79, i++, temp.getFacturacionMes1()!=null?temp.getFacturacionMes1().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(80, i++, temp.getFacturacionMes2()!=null?temp.getFacturacionMes2().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(81, i++, temp.getFacturacionMes3()!=null?temp.getFacturacionMes3().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(82, i++, temp.getFacturacionMes4()!=null?temp.getFacturacionMes4().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(83, i++, temp.getCobranzaMes1()!=null?temp.getCobranzaMes1().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(84, i++, temp.getCobranzaMes2()!=null?temp.getCobranzaMes2().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(85, i++, temp.getCobranzaMes3()!=null?temp.getCobranzaMes3().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(86, i++, temp.getCobranzaMes4()!=null?temp.getCobranzaMes4().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(87, i++, temp.getLecturaMedidorMes1()!=null?temp.getLecturaMedidorMes1().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(88, i++, temp.getLecturaMedidorMes2()!=null?temp.getLecturaMedidorMes2().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_DataClie temp : lista) {
                Label etiqueta = new Label(89, i++, temp.getLecturaMedidorMes3()!=null?temp.getLecturaMedidorMes3().toString():"", cf3);
                sheet.addCell(etiqueta);
            }
//            sheetSetting.setProtected(true);
//            sheetSetting.setPassword("epsgrau@jdsoft");
            sheetSetting.setLeftMargin(0.4);
            sheetSetting.setRightMargin(0.3);
            sheetSetting.setTopMargin(0.2);
            sheetSetting.setBottomMargin(0.2);
            sheetSetting.setScaleFactor(50);
            workbook.write();
            workbook.close();
            if (enviarRed) {
                res.setHeader("Content-Disposition", "attachment; filename=\"" + miFile.getName() + "\";");
                res.setContentType("application/vnd.ms-excel");

                FileInputStream fis = new FileInputStream(miFile);
                byte[] band = new byte[4096];
                int leidos;
                while ((leidos=fis.read(band)) != -1) {
                    res.getOutputStream().write(band,0,leidos);
                }
                res.getOutputStream().flush();
                res.getOutputStream().close();
                fis.close();
                if (miFile.exists()) {
                    verlog.debug("SE ELIMIN&Oacute; ARCHIVO EXCEL TEMPORAL: " + miFile.delete());
                }
            }

        } catch (Exception e) {
            verlog.warn("EXCEPTION en archivoExcelPadronLecturas(): ", e);
        }
    }
    @RequestMapping(value = "buscarHistoricoCortesReaperturasSuministro_CHCR_Cob.htm")
    public @ResponseBody
    String buscarHistoricoCortesReaperturasSuministro_CHCR_Cob(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numInscripcion = Util_Request.getLong(request, "numSuministro");
            TbSuministro tbSuministro;
            TbCliente cliente;
            List<TableBeanBinding_HistoricoCortesReaperturasSuministro> listaHistorico;
            JSONObject objeto = new JSONObject();
            tbSuministro = this.delegateCatastro.consultarSuministro(numInscripcion);
            if(tbSuministro != null){
                cliente = delegateCatastro.buscarPropietario(numInscripcion);
                listaHistorico = this.delegateCobranza.getListaHistoricoCortesReaperturasByNumSuministro(numInscripcion);
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SUMINISTRO ENCONTRADO");
                objeto.put("miTOHistoricoCortesReaperturasSuministro", JSONSerializer.toJSON(Utiles_Convert_Entidad_TO.convierteHistoricoCortesReaperturasSuministroATO(cliente, tbSuministro, listaHistorico)).toString());
                rpta.setData(JSONSerializer.toJSON(objeto.toString()).toString());
            }
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.getMessage());
        }catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("buscarSuministrosConImpedimento_CSIP_Cas.htm --------", e);
        }
         return JSONSerializer.toJSON(rpta).toString();
    }
    @RequestMapping(value = "buscarChequeTransferencia.htm")
    public @ResponseBody
    String buscarChequeTransferencia(HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
//            Long idBanco = Util_Request.getLong(request, "idBanco");
//            String numCheque = Util_Request.getStringUpper(request, "numCheque");
//            String idTipoChequeTransferencia = Util_Request.getString(request, "idTipoChequeTransferencia");
            String codigoGenerado = Util_Request.getStringUpper(request, "codigoGenerado");
            Integer tipoBusqueda = Util_Request.getInt(request, "tipoBusqueda");
            TO_ChequeTransferencia tO_ChequeTransferencia = null;
            switch (tipoBusqueda) {
                case 1:
//                    tO_ChequeTransferencia = delegateCobranza.buscarChequeTransferenciaTO(idBanco, numCheque, idTipoChequeTransferencia);
                    break;
                case 2:
                    tO_ChequeTransferencia = delegateCobranza.buscarChequeTransferenciaCodigoGeneradoTO(codigoGenerado);
                    break;
            }
            
            if (tO_ChequeTransferencia != null) {
                Integer idTipoChTr = Integer.parseInt(tO_ChequeTransferencia.getIdTipoChequeTransferencia());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje((idTipoChTr == 1 ? "CHEQUE" : "TRANSFERENCIA") + " ENCONTRAD" + (idTipoChTr == 1 ? "O" : "A"));
                respuesta.setData(JSONSerializer.toJSON(tO_ChequeTransferencia).toString());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("CHEQUE/TRANSFERENCIA NO ENCONTRADO");
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "busquedaPreliminarChequeTransferenciaRCHTR_Cob.htm")
    public @ResponseBody
    String busquedaPreliminarChequeTransferenciaRCHTR_Cob(HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long idBanco = Util_Request.getLong(request, "idBanco");
            String numCheque = Util_Request.getStringUpper(request, "numCheque");
            String idTipoChequeTransferencia = Util_Request.getString(request, "idTipoChequeTransferencia");
            String numOperacion = Util_Request.getString(request, "numOperacion");
            Date fechaOperacion = Util_Request.getDate(request, "fechaEmision");
            String idTipoRegimen = Util_Request.getString(request, "idTipoRegimenT");
            Parametro idTipoChTrT = Parametro.getTipoChequeTransferencia(idTipoChequeTransferencia);
            TO_ChequeTransferencia tO_ChequeTransferencia;
            tO_ChequeTransferencia = delegateCobranza.buscarChequeTransferenciaTO(idTipoChTrT, idBanco, numCheque, numOperacion, fechaOperacion, idTipoRegimen);
            if (tO_ChequeTransferencia != null) {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje(idTipoChTrT.getDescripcion()+" YA SE ENCUENTRA REGISTRADO CON C&Oacute;DIGO GENERADO "+tO_ChequeTransferencia.getCodigoGenerado());
            } else {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("PROCEDA A REGISTRAR "+idTipoChTrT.getDescripcion()+" A&Uacute;N NO EST&Aacute; REGISTRADO");
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "registrarChequeTransferenciaRCHTR_Cob.htm")
    public @ResponseBody
    String registrarChequeTransferenciaRCHTR_Cob(
        @RequestParam(required = false, defaultValue = "") String toChequeTransf) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        DatosRegistroChequeTransferencia chequeTransf;
        try {
            JSONObject jsono = JSONObject.fromObject(toChequeTransf, JSON_Util.getJsonConfigMayus());
            chequeTransf = (DatosRegistroChequeTransferencia) JSONObject.toBean(jsono, DatosRegistroChequeTransferencia.class);
            Parametro idTipoChTrT = Parametro.getTipoChequeTransferencia(chequeTransf.getIdTipoChequeTransferencia());
//            System.out.println("chequeTransf idTipoRegimenT = " + chequeTransf.getIdTipoRegimenT());
            String respuestaRegistroChequeTransferencia = delegateCobranza.registrarChequeTransferencia(idTipoChTrT, chequeTransf);
            if (respuestaRegistroChequeTransferencia != null) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE REGISTRÓ "+idTipoChTrT.getDescripcion()+" SATISFACTORIAMENTE. C&Oacute;DIGO GENERADO "+respuestaRegistroChequeTransferencia);
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("PROBLEMAS AL REGISTRAR CHEQUE/TRANSFERENCIA");
            }
        } catch (ExceptionComercial ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.toString());
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "buscarChequesTransferencias.htm")
    public @ResponseBody
    String buscarChequesTransferencias(
        @RequestParam(required = false, defaultValue = "") Integer opcion,
        @RequestParam(required = false, defaultValue = "") String codGenerado, 
        @RequestParam(required = false, defaultValue = "") String idTipoChtT, 
        @RequestParam(required = false, defaultValue = "") Long idCorrBanco, 
        @RequestParam(required = false, defaultValue = "") String fecRegistro,
        @RequestParam(required = false, defaultValue = "") String dniRecaudador
    ) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            List<TO_ChequeTransferencia> lista = delegateCobranza.buscarChequesTransferencias(opcion, codGenerado, idTipoChtT, idCorrBanco, fecRegistro.isEmpty()?null:new Fecha(fecRegistro).getDate(), dniRecaudador.isEmpty()?null:dniRecaudador);
            if (lista != null && !lista.isEmpty()) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE ENCONTR&Oacute; "+lista.size()+" RESULTADO(S) DE LA B&Uacute;SQUEDA.");
                respuesta.setData(JSONSerializer.toJSON(lista).toString());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE ENCONTRARON RESULTADOS DE LA B&Uacute;SQUEDA");
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "verificaSuministroParaProgramaCorteLevantamiento.htm")
    public @ResponseBody
    String verificaSuministroParaProgramaCorteLevantamiento(ModelMap model, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            Integer codTipoAccion = Util_Request.getInt(request, "codTipoAccion");
            TO_SuministroGrupo suministroParaProgramaCorte = delegateCatastro.verificaSuministroParaProgramaCorteLevantamiento(numInscripcion, codTipoAccion);
            respuesta.setMensaje("SUMINISTRO ENCONTRADO");
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(suministroParaProgramaCorte).toString());
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("verificaSuministroParaProgramaCorteLevantamiento.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCION: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("verificaSuministroParaProgramaCorteLevantamiento.htm --------", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "generarProgramaCortesAguaManual.htm")
    public @ResponseBody
    String generarProgramaCortesAguaManual(ModelMap model, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
//        List<TO_SuministroProgramaCorteManual> lista = new ArrayList<TO_SuministroProgramaCorteManual>(1);
        try {
            String cadenaSuministros="";
            JSONArray array = JSONArray.fromObject(request.getParameter("data"));
            TbPeriodo tbPeriodo = delegateMedicion.obtenerPeriodoActual();
            int anio = -1;
            int mes = -1;
            String idTipoServiceT = "";
            String idCasoAplicacionCorteT = "";
            String otroCasoCierreSimple = "";
            int codTipoAccion = -1;
            Long numInscripcionReferencia = null;
            int id_provincia = -1;
            int id_distrito = -1;
            int id_ciclo = -1;
            String idTipoServicioCortar = "";
            if(tbPeriodo != null){
                anio = tbPeriodo.getTbPeriodoPK().getIdPeriodoAnio();
                mes = tbPeriodo.getTbPeriodoPK().getIdPeriodoMes();
            }
            for (int i = 0; i < array.size(); i++) {
                JSONObject jsono = array.getJSONObject(i);
//                TO_SuministroProgramaCorteManual tempo = new TO_SuministroProgramaCorteManual();
//                tempo.setNumInscripcion(jsono.getLong("numInscripcion"));
                if (i == 0) {
                    idTipoServiceT = jsono.getString("idService");
                    codTipoAccion = jsono.getInt("idCorte");
                    numInscripcionReferencia = jsono.getLong("numInscripcion");
                    Parametro paramAccion = Parametro.getTipoAccionCorte("" + codTipoAccion);
                    switch (paramAccion) {
                        case IdTipoAccion_CierreSimpleActivos:
                            idCasoAplicacionCorteT = jsono.getString("idCasoAplicacionCorte");
                            otroCasoCierreSimple = jsono.getString("otroCasoCierreSimple");
                            idTipoServicioCortar = "1";
                            break;
                        case IdTipoAccion_CierreMedioMetroTuberia:
                        case IdTipoAccion_CierreAguaPotableConElementoDeObturacion:
                        case IdTipoAccion_CierreSimpleAguaPorExcesoVMA:
                        case IdTipoAccion_CierreSimpleAguaPorOposicionMuestroInopinadoVMA:
                        case IdTipoAccion_CierreSimpleAguaPorControlDocumentacionVMA:
                        case IdTipoAccion_CierreMedioMetroPorExcesoVMA:
                        case IdTipoAccion_CierreMedioMetroPorOposicionMuestroInopinadoVMA:
                        case IdTipoAccion_CierreMedioMetroPorControlDocumentacionVMA:
                        case IdTipoAccion_CortePorAutoReapertura:
                            idTipoServicioCortar = "1";
                            break;
                        case IdTipoAccion_CierreDesague:
                        case IdTipoAccion_CierreServicioAlcantarilladoExcesoVMA:
                        case IdTipoAccion_CierreServicioAlcantarilladoOposicionMuestreoInopinadoVMA:
                        case IdTipoAccion_CierreServicioAlcantarilladoPorControlDocumentacionVMA:
                            idTipoServicioCortar = "2";
                            break;

                    }
                }
//                tempo.setIdTipoService(jsono.getString("idService"));
//                tempo.setCodTipoAccion(jsono.getInt("idCorte"));
                cadenaSuministros += ","+jsono.getLong("numInscripcion");
//                lista.add(tempo);
            }
            if(numInscripcionReferencia != null){
                TbSuministro tbSuministro = delegateCatastro.consultarSuministro(numInscripcionReferencia);
                if(tbSuministro != null){
                    id_provincia = tbSuministro.getIdProvincia();
                    id_distrito = tbSuministro.getIdDistrito();
                    id_ciclo = tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo();
                }else{
                    throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
                }
            }
            cadenaSuministros = (cadenaSuministros==null)?"":cadenaSuministros.substring(1,cadenaSuministros.length());
            String dniUsuario = serviUsuario.getDniUsuario();
            TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, id_provincia, id_distrito, id_ciclo));
                        
            if (cronogramaFacturacion != null) {
                Fecha ahora = new Fecha();
                int diaInicioGeneracionCortes = new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getDiaAnio();
                int diaFinGeneracionCortes = new Fecha(cronogramaFacturacion.getFechaFinCortes()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaFinCortes()).getDiaAnio();
                int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
                if (dia_actual >= diaInicioGeneracionCortes && dia_actual <= diaFinGeneracionCortes) {
                    String mensaje = delegateCobranza.generarProgramaCortesAguaManualByStoredProcedureNeo(anio, mes, id_provincia, id_distrito, id_ciclo, dniUsuario, cadenaSuministros, idTipoServiceT, codTipoAccion, idTipoServicioCortar, idCasoAplicacionCorteT, otroCasoCierreSimple);
                    String[] arrayMensaje = mensaje.split("\\*\\*\\*");
                    JSONObject obj = new JSONObject();
                    if (Integer.parseInt(arrayMensaje[1]) > 0) {
                        respuesta.setId(TO_Respuesta.EXITO);
                        respuesta.setMensaje("SE GENER&Oacute; PROGRAMA DE CORTES N&#176; " + arrayMensaje[1] + ", CON " + arrayMensaje[2] + " CORTES");
                        obj.put("numPrograma", arrayMensaje[1]);
                        obj.put("cantCortesEncontrados", arrayMensaje[2]);
                        obj.put("cantCortesPorGenerar", arrayMensaje[3]);
                        respuesta.setData(JSONSerializer.toJSON(obj).toString());
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("NO SE ENCONTRARON SUMINISTROS PARA CORTE CON LOS PAR&Aacute;METROS SELECCIONADOS ");
                    }
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    if (dia_actual < diaInicioGeneracionCortes) {
                        respuesta.setMensaje("LA FECHA ESTABLECIDA PARA EMPEZAR A GENERAR PROGRAMA DE CORTES ES EL DÍA: " + new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getFecha());
                    } else {
                        respuesta.setMensaje("YA NO PUEDE GENERAR PROGRAMAS DE CORTES:  FECHA DE FIN DE GENERACIÓN DE PROGRAMA DE CORTES FUE EL DÍA : " + new Fecha(cronogramaFacturacion.getFechaFinCortes()).getFecha());
                    }
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE HA GENERADO EL CRONOGRAMA DE FACTURACION PARA ESTE CICLO");
            }
        } catch (ExceptionComercial ex) {
            respuesta.setMensaje(ex.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("generarProgramaCortesAguaManual.htm --------", ex);
        } 
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "generarProgramaLevantamientoManual.htm")
    public @ResponseBody
    String generarProgramaLevantamientoManual(ModelMap model, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
//        List<TO_SuministroProgramaCorteManual> lista = new ArrayList<TO_SuministroProgramaCorteManual>(1);
        try {
            String cadenaSuministros="";
            JSONArray array = JSONArray.fromObject(request.getParameter("data"));
            TbPeriodo tbPeriodo = delegateMedicion.obtenerPeriodoActual();
            int anio = -1;
            int mes = -1;
            String idTipoServiceT = "";
            int codTipoAccion = -1;
            Long numInscripcionReferencia = null;
            int id_provincia = -1;
            int id_distrito = -1;
            int id_ciclo = -1;
            String idTipoServicioLevantar = "";
            if(tbPeriodo != null){
                anio = tbPeriodo.getTbPeriodoPK().getIdPeriodoAnio();
                mes = tbPeriodo.getTbPeriodoPK().getIdPeriodoMes();
            }
            for (int i = 0; i < array.size(); i++) {
                JSONObject jsono = array.getJSONObject(i);
                if(i == 0){
                    idTipoServiceT = jsono.getString("idService");
                    codTipoAccion = jsono.getInt("idCorte");
                    numInscripcionReferencia = jsono.getLong("numInscripcion");
                    Parametro paramAccion = Parametro.getTipoAccionCorteReaperturaLevantamiento("" + codTipoAccion);
                    switch (paramAccion) {
                        case IdTipoAccion_LevantamientoConexionAgua:
                            idTipoServicioLevantar = "1";
                            break;
                        case IdTipoAccion_LevantamientoConexionDesague:
                            idTipoServicioLevantar = "2";
                            break;

                    }
                }
                cadenaSuministros += ","+jsono.getLong("numInscripcion");
            }
            if(numInscripcionReferencia != null){
                TbSuministro tbSuministro = delegateCatastro.consultarSuministro(numInscripcionReferencia);
                if(tbSuministro != null){
                    id_provincia = tbSuministro.getIdProvincia();
                    id_distrito = tbSuministro.getIdDistrito();
                    id_ciclo = tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo();
                }else{
                    throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
                }
            }
            cadenaSuministros = (cadenaSuministros==null)?"":cadenaSuministros.substring(1,cadenaSuministros.length());
            String dniUsuario = serviUsuario.getDniUsuario();
//            TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, id_provincia, id_distrito, id_ciclo));
                        
//            if (cronogramaFacturacion != null) {
                Fecha ahora = new Fecha();
//                int diaInicioGeneracionCortes = new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getDiaAnio();
//                int diaFinGeneracionCortes = new Fecha(cronogramaFacturacion.getFechaFinCortes()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaFinCortes()).getDiaAnio();
                int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
//                if (dia_actual >= diaInicioGeneracionCortes && dia_actual <= diaFinGeneracionCortes) {
                    String mensaje = delegateCobranza.generarProgramaLevantamientoManualByStoredProcedureNeo(anio, mes, id_provincia, id_distrito, id_ciclo, dniUsuario, cadenaSuministros, idTipoServiceT, codTipoAccion, idTipoServicioLevantar);
                    String[] arrayMensaje = mensaje.split("\\*\\*\\*");
                    JSONObject obj = new JSONObject();
                    if (Integer.parseInt(arrayMensaje[1]) > 0) {
                        respuesta.setId(TO_Respuesta.EXITO);
                        respuesta.setMensaje("SE GENER&Oacute; PROGRAMA DE LEVANTAMIENTOS N&#176; " + arrayMensaje[1] + ", CON " + arrayMensaje[2] + " LEVANTAMIENTOS");
                        obj.put("numPrograma", arrayMensaje[1]);
                        obj.put("cantCortesEncontrados", arrayMensaje[2]);
                        obj.put("cantCortesPorGenerar", arrayMensaje[3]);
                        respuesta.setData(JSONSerializer.toJSON(obj).toString());
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("NO SE ENCONTRARON SUMINISTROS PARA LEVANTAMIENTOS CON LOS PAR&Aacute;METROS SELECCIONADOS ");
                    }
               /* } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    if (dia_actual < diaInicioGeneracionCortes) {
                        respuesta.setMensaje("LA FECHA ESTABLECIDA PARA EMPEZAR A GENERAR PROGRAMA DE CORTES ES EL DIA: " + new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getFecha());
                    } else {
                        respuesta.setMensaje("YA NO PUEDE GENERAR PROGRAMAS DE CORTES:  FECHA DE FIN DE GENERACION DE PROGRAMA DE CORTES FUE EL DIA : " + new Fecha(cronogramaFacturacion.getFechaFinCortes()).getFecha());
                    }
                }*/
            /*} else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE HA GENERADO EL CRONOGRAMA DE FACTURACION PARA ESTE CICLO");
            }*/
        } catch (ExceptionComercial ex) {
            respuesta.setMensaje(ex.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("generarProgramaLevantamientoManual.htm --------", ex);
        } 
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "buscarPrevioProgramaCortesDrastico.htm")
    public @ResponseBody
    String buscarPrevioProgramaCortesDrastico(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        int id_provincia = Util_Request.getInt(request, "idProvincia");
        int id_distrito = Util_Request.getInt(request, "idDistrito");
        int anio = Util_Request.getInt(request, "anio");
        int mes = Util_Request.getInt(request, "mes");
        int id_ciclo = Util_Request.getInt(request, "idCiclo");
        int id_sector = Util_Request.getInt(request, "idSector");
        int num_zona = Util_Request.getInt(request, "numZona");
        Integer canCortes = Util_Request.getInt(request, "canCortes");
//            Boolean prioridadMesesAdeudados = Util_Request.getBoolean(request, "prioridadMesesAdeudados");
        Boolean flagPorRangoDeuda = Util_Request.getBoolean(request, "flagPorRangoDeuda");
        Double rangoInferior = Util_Request.getDouble(request, "rangoInferior");
        Double rangoSuperior = Util_Request.getDouble(request, "rangoSuperior");
        Integer opcionNumMeses = Util_Request.getInt(request, "opcionNumMeses");
        Integer numMeses = Util_Request.getInt(request, "numMeses");
        //JSONArray arrayIdCat = JSONArray.fromObject(request.getParameter("arrayIdCat"));
        String cadenaIdCategorias = Util_Request.getString(request,"cadenaIdCategorias");
        verlog.info("cadenaIdCategorias1: "+cadenaIdCategorias);
        String cadenaIdZonas = Util_Request.getString(request,"cadenaIdZonas");
        cadenaIdCategorias=cadenaIdCategorias.substring(1,cadenaIdCategorias.length());
        cadenaIdZonas=cadenaIdZonas==null?"":cadenaIdZonas.substring(1,cadenaIdZonas.length());
        verlog.info("cadenaIdCategorias2: "+cadenaIdCategorias);
        verlog.info("cadenaIdZonas: "+cadenaIdZonas);
        List<TableBeanBinding_PrevioProgramaCortes> lista;
        try {
            
            TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, id_provincia, id_distrito, id_ciclo));
           
            if (cronogramaFacturacion != null) {
                Fecha ahora = new Fecha();
                int diaInicioGeneracionCortes = new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getDiaAnio();
                int diaFinGeneracionCortes = new Fecha(cronogramaFacturacion.getFechaFinCortes()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaFinCortes()).getDiaAnio();
                int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
                if (dia_actual >= diaInicioGeneracionCortes && dia_actual <= diaFinGeneracionCortes) {
                    lista = delegateCobranza.obtenerPrevioProgramaCortesDrastico(anio, mes, id_provincia, id_distrito, id_ciclo, id_sector, cadenaIdZonas, cadenaIdCategorias, flagPorRangoDeuda, rangoInferior, rangoSuperior, opcionNumMeses, numMeses, canCortes);
                    if (lista != null && !lista.isEmpty()) {
                        respuesta.setId(TO_Respuesta.EXITO);
                        respuesta.setData(JSONSerializer.toJSON(lista).toString());
                        respuesta.setMensaje("SE ENCONTRÓ "+lista.size() +" SUMINISTRO(S) PARA CORTE");
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("NO SE ENCONTRARON SUMINISTROS DEUDORES CON LOS PAR&Aacute;METROS SELECCIONADOS ");
                    }
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    if (dia_actual < diaInicioGeneracionCortes) {
                        respuesta.setMensaje("LA FECHA ESTABLECIDA PARA EMPEZAR A GENERAR PROGRAMA DE CORTES ES EL DÍA: " + new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getFecha());
                    } else {
                        respuesta.setMensaje("YA NO PUEDE GENERAR PROGRAMAS DE CORTES:  FECHA DE FIN DE GENERACIÓN DE PROGRAMA DE CORTES FUE EL DÍA : " + new Fecha(cronogramaFacturacion.getFechaFinCortes()).getFecha());
                    }
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE HA GENERADO EL CRONOGRAMA DE FACTURACION PARA ESTE CICLO");
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION:" + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    @RequestMapping(value = "generarProgramaCortesDrastico.htm")
    public @ResponseBody
    String generarProgramaCortesDrastico(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int id_provincia = Util_Request.getInt(request, "idProvincia");
            int id_distrito = Util_Request.getInt(request, "idDistrito");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            int id_ciclo = Util_Request.getInt(request, "idCiclo");
            int id_sector = Util_Request.getInt(request, "idSector");
            int num_zona = Util_Request.getInt(request, "numZona");
            Long canCortes = Util_Request.getLong(request, "canCortes");
//            Boolean prioridadMesesAdeudados = Util_Request.getBoolean(request, "prioridadMesesAdeudados");
            Boolean flagPorRangoDeuda = Util_Request.getBoolean(request, "flagPorRangoDeuda");
            Double rangoInferior = Util_Request.getDouble(request, "rangoInferior");
            Double rangoSuperior = Util_Request.getDouble(request, "rangoSuperior");
            Integer opcionNumMeses = Util_Request.getInt(request, "opcionNumMeses");
            Integer numMeses = Util_Request.getInt(request, "numMeses");
            //JSONArray arrayIdCat = JSONArray.fromObject(request.getParameter("arrayIdCat"));
            String cadenaIdCategorias = Util_Request.getString(request,"cadenaIdCategorias");
            verlog.debug("cadenaIdCategorias1: "+cadenaIdCategorias);
            String cadenaIdZonas = Util_Request.getString(request,"cadenaIdZonas");
            cadenaIdCategorias=cadenaIdCategorias.substring(1,cadenaIdCategorias.length());
            cadenaIdZonas=cadenaIdZonas==null?"":cadenaIdZonas.substring(1,cadenaIdZonas.length());
            String string = Util_Request.getString(request, "SuministrosParaCorte");
            String idTipoService = Util_Request.getString(request, "idTipoService");
            String cadenaSuministros="";
            JSONArray jsona = JSONArray.fromObject(string);
            for (int i = 0; i < jsona.size(); i++) {
                JSONObject jSONObject = jsona.getJSONObject(i);
                cadenaSuministros += ","+jSONObject.getString("numSuministro");
            }
            cadenaSuministros = (cadenaSuministros==null)?"":cadenaSuministros.substring(1,cadenaSuministros.length());
//            verlog.info("cadenaSuministros: "+cadenaSuministros);
            String dniUsuario = serviUsuario.getDniUsuario();
            
            TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, id_provincia, id_distrito, id_ciclo));
           
            if (cronogramaFacturacion != null) {
                Fecha ahora = new Fecha();
                int diaInicioGeneracionCortes = new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getDiaAnio();
                int diaFinGeneracionCortes = new Fecha(cronogramaFacturacion.getFechaFinCortes()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaFinCortes()).getDiaAnio();
                int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
                if (dia_actual >= diaInicioGeneracionCortes && dia_actual <= diaFinGeneracionCortes) {
                    String mensaje = delegateCobranza.generarProgramaCortesDrasticoByStoredProcedureNeo(anio, mes, id_provincia, id_distrito, id_ciclo, dniUsuario, cadenaSuministros, idTipoService);
                    String[] arrayMensaje = mensaje.split("\\*\\*\\*");
                    JSONObject obj = new JSONObject();
                    if (Integer.parseInt(arrayMensaje[1]) > 0) {
                        respuesta.setId(TO_Respuesta.EXITO);
                        respuesta.setMensaje("SE GENER&Oacute; PROGRAMA DE CORTES N&#176; " + arrayMensaje[1] + ", CON " + arrayMensaje[2] + " CORTES");
                        obj.put("numPrograma", arrayMensaje[1]);
                        obj.put("cantCortesEncontrados", arrayMensaje[2]);
                        obj.put("cantCortesPorGenerar", arrayMensaje[3]);
                        respuesta.setData(JSONSerializer.toJSON(obj).toString());
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("NO SE ENCONTRARON SUMINISTROS DEUDORES CON LOS PAR&Aacute;METROS SELECCIONADOS ");
                    }
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    if (dia_actual < diaInicioGeneracionCortes) {
                        respuesta.setMensaje("LA FECHA ESTABLECIDA PARA EMPEZAR A GENERAR PROGRAMA DE CORTES ES EL DÍA: " + new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getFecha());
                    } else {
                        respuesta.setMensaje("YA NO PUEDE GENERAR PROGRAMAS DE CORTES:  FECHA DE FIN DE GENERACIÓN DE PROGRAMA DE CORTES FUE EL DÍA : " + new Fecha(cronogramaFacturacion.getFechaFinCortes()).getFecha());
                    }
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE HA GENERADO EL CRONOGRAMA DE FACTURACION PARA ESTE CICLO");
            }
           
        } catch (RuntimeException e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(e.toString());
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    @RequestMapping(value = "buscarPrevioProgramaCortesDesague.htm")
    public @ResponseBody
    String buscarPrevioProgramaCortesDesague(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        int id_provincia = Util_Request.getInt(request, "idProvincia");
        int id_distrito = Util_Request.getInt(request, "idDistrito");
        int anio = Util_Request.getInt(request, "anio");
        int mes = Util_Request.getInt(request, "mes");
        int id_ciclo = Util_Request.getInt(request, "idCiclo");
        int id_sector = Util_Request.getInt(request, "idSector");
        int num_zona = Util_Request.getInt(request, "numZona");
        Integer canCortes = Util_Request.getInt(request, "canCortes");
//            Boolean prioridadMesesAdeudados = Util_Request.getBoolean(request, "prioridadMesesAdeudados");
        Boolean flagPorRangoDeuda = Util_Request.getBoolean(request, "flagPorRangoDeuda");
        Double rangoInferior = Util_Request.getDouble(request, "rangoInferior");
        Double rangoSuperior = Util_Request.getDouble(request, "rangoSuperior");
        Integer opcionNumMeses = Util_Request.getInt(request, "opcionNumMeses");
        Integer numMeses = Util_Request.getInt(request, "numMeses");
        //JSONArray arrayIdCat = JSONArray.fromObject(request.getParameter("arrayIdCat"));
        String cadenaIdCategorias = Util_Request.getString(request,"cadenaIdCategorias");
        verlog.info("cadenaIdCategorias1: "+cadenaIdCategorias);
        String cadenaIdZonas = Util_Request.getString(request,"cadenaIdZonas");
        cadenaIdCategorias=cadenaIdCategorias.substring(1,cadenaIdCategorias.length());
        cadenaIdZonas=cadenaIdZonas==null?"":cadenaIdZonas.substring(1,cadenaIdZonas.length());
        verlog.info("cadenaIdCategorias2: "+cadenaIdCategorias);
        verlog.info("cadenaIdZonas: "+cadenaIdZonas);
        List<TableBeanBinding_PrevioProgramaCortes> lista;
        try {
            
            TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, id_provincia, id_distrito, id_ciclo));
           
            if (cronogramaFacturacion != null) {
                Fecha ahora = new Fecha();
                int diaInicioGeneracionCortes = new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getDiaAnio();
                int diaFinGeneracionCortes = new Fecha(cronogramaFacturacion.getFechaFinCortes()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaFinCortes()).getDiaAnio();
                int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
                if (dia_actual >= diaInicioGeneracionCortes && dia_actual <= diaFinGeneracionCortes) {
                    lista = delegateCobranza.obtenerPrevioProgramaCortesDesague(anio, mes, id_provincia, id_distrito, id_ciclo, id_sector, cadenaIdZonas, cadenaIdCategorias, flagPorRangoDeuda, rangoInferior, rangoSuperior, opcionNumMeses, numMeses, canCortes);
                    if (lista != null && !lista.isEmpty()) {
                        respuesta.setId(TO_Respuesta.EXITO);
                        respuesta.setData(JSONSerializer.toJSON(lista).toString());
                        respuesta.setMensaje("SE ENCONTRÓ "+lista.size() +" SUMINISTRO(S) PARA CORTE");
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("NO SE ENCONTRARON SUMINISTROS DEUDORES CON LOS PAR&Aacute;METROS SELECCIONADOS ");
                    }
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    if (dia_actual < diaInicioGeneracionCortes) {
                        respuesta.setMensaje("LA FECHA ESTABLECIDA PARA EMPEZAR A GENERAR PROGRAMA DE CORTES ES EL DÍA: " + new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getFecha());
                    } else {
                        respuesta.setMensaje("YA NO PUEDE GENERAR PROGRAMAS DE CORTES:  FECHA DE FIN DE GENERACIÓN DE PROGRAMA DE CORTES FUE EL DÍA : " + new Fecha(cronogramaFacturacion.getFechaFinCortes()).getFecha());
                    }
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE HA GENERADO EL CRONOGRAMA DE FACTURACION PARA ESTE CICLO");
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION:" + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    @RequestMapping(value = "generarProgramaCortesDesague.htm")
    public @ResponseBody
    String generarProgramaCortesDesague(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int id_provincia = Util_Request.getInt(request, "idProvincia");
            int id_distrito = Util_Request.getInt(request, "idDistrito");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            int id_ciclo = Util_Request.getInt(request, "idCiclo");
            int id_sector = Util_Request.getInt(request, "idSector");
            int num_zona = Util_Request.getInt(request, "numZona");
            Long canCortes = Util_Request.getLong(request, "canCortes");
//            Boolean prioridadMesesAdeudados = Util_Request.getBoolean(request, "prioridadMesesAdeudados");
            Boolean flagPorRangoDeuda = Util_Request.getBoolean(request, "flagPorRangoDeuda");
            Double rangoInferior = Util_Request.getDouble(request, "rangoInferior");
            Double rangoSuperior = Util_Request.getDouble(request, "rangoSuperior");
            Integer opcionNumMeses = Util_Request.getInt(request, "opcionNumMeses");
            Integer numMeses = Util_Request.getInt(request, "numMeses");
            //JSONArray arrayIdCat = JSONArray.fromObject(request.getParameter("arrayIdCat"));
            String cadenaIdCategorias = Util_Request.getString(request,"cadenaIdCategorias");
            verlog.debug("cadenaIdCategorias1: "+cadenaIdCategorias);
            String cadenaIdZonas = Util_Request.getString(request,"cadenaIdZonas");
            cadenaIdCategorias=cadenaIdCategorias.substring(1,cadenaIdCategorias.length());
            cadenaIdZonas=cadenaIdZonas==null?"":cadenaIdZonas.substring(1,cadenaIdZonas.length());
            String string = Util_Request.getString(request, "SuministrosParaCorte");
            String idTipoService = Util_Request.getString(request, "idTipoService");
            String cadenaSuministros="";
            JSONArray jsona = JSONArray.fromObject(string);
            for (int i = 0; i < jsona.size(); i++) {
                JSONObject jSONObject = jsona.getJSONObject(i);
                cadenaSuministros += ","+jSONObject.getString("numSuministro");
            }
            cadenaSuministros = (cadenaSuministros==null)?"":cadenaSuministros.substring(1,cadenaSuministros.length());
//            verlog.info("cadenaSuministros: "+cadenaSuministros);
            String dniUsuario = serviUsuario.getDniUsuario();
            
            TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, id_provincia, id_distrito, id_ciclo));
           
            if (cronogramaFacturacion != null) {
                Fecha ahora = new Fecha();
                int diaInicioGeneracionCortes = new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getDiaAnio();
                int diaFinGeneracionCortes = new Fecha(cronogramaFacturacion.getFechaFinCortes()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaFinCortes()).getDiaAnio();
                int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
                if (dia_actual >= diaInicioGeneracionCortes && dia_actual <= diaFinGeneracionCortes) {
                    String mensaje = delegateCobranza.generarProgramaCortesDesagueByStoredProcedureNeo(anio, mes, id_provincia, id_distrito, id_ciclo, dniUsuario, cadenaSuministros, idTipoService);
                    String[] arrayMensaje = mensaje.split("\\*\\*\\*");
                    JSONObject obj = new JSONObject();
                    if (Integer.parseInt(arrayMensaje[1]) > 0) {
                        respuesta.setId(TO_Respuesta.EXITO);
                        respuesta.setMensaje("SE GENER&Oacute; PROGRAMA DE CORTES N&#176; " + arrayMensaje[1] + ", CON " + arrayMensaje[2] + " CORTES");
                        obj.put("numPrograma", arrayMensaje[1]);
                        obj.put("cantCortesEncontrados", arrayMensaje[2]);
                        obj.put("cantCortesPorGenerar", arrayMensaje[3]);
                        respuesta.setData(JSONSerializer.toJSON(obj).toString());
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("NO SE ENCONTRARON SUMINISTROS DEUDORES CON LOS PAR&Aacute;METROS SELECCIONADOS ");
                    }
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    if (dia_actual < diaInicioGeneracionCortes) {
                        respuesta.setMensaje("LA FECHA ESTABLECIDA PARA EMPEZAR A GENERAR PROGRAMA DE CORTES ES EL DÍA: " + new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getFecha());
                    } else {
                        respuesta.setMensaje("YA NO PUEDE GENERAR PROGRAMAS DE CORTES:  FECHA DE FIN DE GENERACIÓN DE PROGRAMA DE CORTES FUE EL DÍA : " + new Fecha(cronogramaFacturacion.getFechaFinCortes()).getFecha());
                    }
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE HA GENERADO EL CRONOGRAMA DE FACTURACION PARA ESTE CICLO");
            }
           
        } catch (RuntimeException e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(e.toString());
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    @RequestMapping(value = "buscarPrevioProgramaLevantamientoAgua.htm")
    public @ResponseBody
    String buscarPrevioProgramaLevantamientoAgua(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        int id_provincia = Util_Request.getInt(request, "idProvincia");
        int id_distrito = Util_Request.getInt(request, "idDistrito");
        int anio = Util_Request.getInt(request, "anio");
        int mes = Util_Request.getInt(request, "mes");
        int id_ciclo = Util_Request.getInt(request, "idCiclo");
        int id_sector = Util_Request.getInt(request, "idSector");
        int num_zona = Util_Request.getInt(request, "numZona");
        Integer canLevantamientos = Util_Request.getInt(request, "canLevantamientos");
        Integer opcionCasoLevantamiento = Util_Request.getInt(request, "opcionCasoLevantamiento");
        //JSONArray arrayIdCat = JSONArray.fromObject(request.getParameter("arrayIdCat"));
        String cadenaIdCategorias = Util_Request.getString(request,"cadenaIdCategorias");
        verlog.info("cadenaIdCategorias1: "+cadenaIdCategorias);
        String cadenaIdZonas = Util_Request.getString(request,"cadenaIdZonas");
        cadenaIdCategorias=cadenaIdCategorias.substring(1,cadenaIdCategorias.length());
        cadenaIdZonas=cadenaIdZonas==null?"":cadenaIdZonas.substring(1,cadenaIdZonas.length());
        verlog.info("cadenaIdCategorias2: "+cadenaIdCategorias);
        verlog.info("cadenaIdZonas: "+cadenaIdZonas);
        List<TableBeanBinding_PrevioProgramaCortes> lista;
        try {
            
            //TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, id_provincia, id_distrito, id_ciclo));
           
            //if (cronogramaFacturacion != null) {
                Fecha ahora = new Fecha();
                /*int diaInicioGeneracionCortes = new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getDiaAnio();
                int diaFinGeneracionCortes = new Fecha(cronogramaFacturacion.getFechaFinCortes()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaFinCortes()).getDiaAnio();
                int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
                if (dia_actual >= diaInicioGeneracionCortes && dia_actual <= diaFinGeneracionCortes) {*/
                    lista = delegateCobranza.obtenerPrevioProgramaLevantamientoAgua(anio, mes, id_provincia, id_distrito, id_ciclo, id_sector, cadenaIdZonas, cadenaIdCategorias, opcionCasoLevantamiento, canLevantamientos);
                    if (lista != null && !lista.isEmpty()) {
                        respuesta.setId(TO_Respuesta.EXITO);
                        respuesta.setData(JSONSerializer.toJSON(lista).toString());
                        respuesta.setMensaje("SE ENCONTRÓ "+lista.size() +" SUMINISTRO(S) PARA LEVANTAMIENTO");
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("NO SE ENCONTRARON SUMINISTROS CON LOS PAR&Aacute;METROS SELECCIONADOS ");
                    }/*
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    if (dia_actual < diaInicioGeneracionCortes) {
                        respuesta.setMensaje("LA FECHA ESTABLECIDA PARA EMPEZAR A GENERAR PROGRAMA DE CORTES ES EL DÍA: " + new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getFecha());
                    } else {
                        respuesta.setMensaje("YA NO PUEDE GENERAR PROGRAMAS DE CORTES:  FECHA DE FIN DE GENERACIÓN DE PROGRAMA DE CORTES FUE EL DÍA : " + new Fecha(cronogramaFacturacion.getFechaFinCortes()).getFecha());
                    }
                }*/
                /*
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE HA GENERADO EL CRONOGRAMA DE FACTURACION PARA ESTE CICLO");
            }*/
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION:" + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    @RequestMapping(value = "generarProgramaLevantamientoAgua.htm")
    public @ResponseBody
    String generarProgramaLevantamientoAgua(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int id_provincia = Util_Request.getInt(request, "idProvincia");
            int id_distrito = Util_Request.getInt(request, "idDistrito");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            int id_ciclo = Util_Request.getInt(request, "idCiclo");
            int id_sector = Util_Request.getInt(request, "idSector");
            int num_zona = Util_Request.getInt(request, "numZona");
            Integer canLevantamientos = Util_Request.getInt(request, "canLevantamientos");
            String idCasoAplicacionLevantamientoT = Util_Request.getString(request, "opcionCasoLevantamiento");
            String cadenaIdCategorias = Util_Request.getString(request, "cadenaIdCategorias");
            verlog.debug("cadenaIdCategorias1: " + cadenaIdCategorias);
            String cadenaIdZonas = Util_Request.getString(request,"cadenaIdZonas");
            cadenaIdCategorias=cadenaIdCategorias.substring(1,cadenaIdCategorias.length());
            cadenaIdZonas=cadenaIdZonas==null?"":cadenaIdZonas.substring(1,cadenaIdZonas.length());
            String string = Util_Request.getString(request, "SuministrosParaCorte");
            String idTipoService = Util_Request.getString(request, "idTipoService");
            String cadenaSuministros = "";
            JSONArray jsona = JSONArray.fromObject(string);
            for (int i = 0; i < jsona.size(); i++) {
                JSONObject jSONObject = jsona.getJSONObject(i);
                cadenaSuministros += "," + jSONObject.getString("numSuministro");
            }
            cadenaSuministros = (cadenaSuministros == null) ? "" : cadenaSuministros.substring(1, cadenaSuministros.length());
            String dniUsuario = serviUsuario.getDniUsuario();
            Fecha ahora = new Fecha();
            int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
            String mensaje = delegateCobranza.generarProgramaLevantamientoAguaByStoredProcedureNeo(anio, mes, id_provincia, id_distrito, id_ciclo, dniUsuario, cadenaSuministros, idTipoService, idCasoAplicacionLevantamientoT);
            String[] arrayMensaje = mensaje.split("\\*\\*\\*");
            JSONObject obj = new JSONObject();
            if (Integer.parseInt(arrayMensaje[1]) > 0) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE GENER&Oacute; PROGRAMA DE LEVANTAMIENTO N&#176; " + arrayMensaje[1] + ", CON " + arrayMensaje[2] + " LEVANTAMIENTOS");
                obj.put("numPrograma", arrayMensaje[1]);
                obj.put("cantLevantamientosEncontrados", arrayMensaje[2]);
                obj.put("cantLevantamientosPorGenerar", arrayMensaje[3]);
                respuesta.setData(JSONSerializer.toJSON(obj).toString());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE ENCONTRARON SUMINISTROS CON LOS PAR&Aacute;METROS SELECCIONADOS ");
            }
        } catch (RuntimeException e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(e.toString());
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "obtenerListaBancosEmpresa.htm")
    public @ResponseBody
    String obtenerListaBancosEmpresa(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            List<TbBancoEmpresa> listaBancos = delegateCobranza.buscarTodosTbBancoEmpresa();
            List<TO_BancoEmpresa> listaTOBancos = Utiles_Convert_Entidad_TO.convierteBancoEmpresaATO(listaBancos);
            respuesta.setData(JSONSerializer.toJSON(listaTOBancos).toString());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("LISTA CARGADA");
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("LISTA NO CARGADA");
        } 
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "gestionCobranzaTotales.htm")
    public @ResponseBody
    String gestionCobranzaTotales(
            @RequestParam(required = true, defaultValue = "") Integer idProvincia,
            @RequestParam(required = true, defaultValue = "") Integer idDistrito,
            @RequestParam(required = true, defaultValue = "") Integer idSector,
            @RequestParam(required = true, defaultValue = "") Integer idCiclo,
            @RequestParam(required = true, defaultValue = "") Integer numZona,
            //@RequestParam(required = true, defaultValue = "") String idEstadoPredioT,
            @RequestParam(required = true, defaultValue = "") String idSituacionConaguaT,
            @RequestParam(required = true, defaultValue = "") String idClaseCategoriaT,
            @RequestParam(required = true, defaultValue = "") String idModoConvenioT,
            @RequestParam(required = true, defaultValue = "") BigDecimal deudaMinima,
            @RequestParam(required = true, defaultValue = "") Boolean recibosVencidos)
    {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            List<TO_GestionCobranzaTotales> lista = delegateCobranza.gestionCobranzaTotales(idProvincia, idDistrito, idSector, idCiclo, numZona, idSituacionConaguaT, idClaseCategoriaT, idModoConvenioT, deudaMinima, recibosVencidos);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("CONSULTA GENERADA CORRECTAMENTE");
            rpta.setData(JSONSerializer.toJSON(lista).toString());          
        } catch (ExceptionComercial ec) {            
            verlog.warn(ec.toString(), ec);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());             
        } catch (Exception ex) {            
            verlog.warn(ex.toString(), ex);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.toString());                        
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    @RequestMapping(value = "gestionCobranzaDetalle.htm")
    public @ResponseBody
    String gestionCobranzaDetalle(
            @RequestParam(required = true, defaultValue = "") Integer idProvincia,
            @RequestParam(required = true, defaultValue = "") Integer idDistrito,            
            @RequestParam(required = true, defaultValue = "") Integer idCategoria,
            @RequestParam(required = true, defaultValue = "") Integer idSector,
            @RequestParam(required = true, defaultValue = "") Integer numCaso,
            @RequestParam(required = true, defaultValue = "") Boolean flagTotalizado,
            @RequestParam(required = true, defaultValue = "") Boolean flagArchivo,
            @RequestParam(required = true, defaultValue = "") String suministros,
            @RequestParam(required = true, defaultValue = "") Boolean recibosVencidos)
    {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            String cadenaSuministro = Util_Request.getStringFromJSONArray(suministros, "numSuministro");
//            System.out.println("cadenaSuministro: " + cadenaSuministro);            
            List<TO_GestionCobranzaDetalle> lista = delegateCobranza.gestionCobranzaDetalle(idProvincia, idDistrito, idCategoria, idSector, numCaso, flagTotalizado, flagArchivo, cadenaSuministro, recibosVencidos);      
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("CONSULTA GENERADA CORRECTAMENTE");
            rpta.setData(JSONSerializer.toJSON(lista).toString());          
        } catch (ExceptionComercial ec) {            
            verlog.warn(ec.toString(), ec);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());             
        } catch (Exception ex) {            
            verlog.warn(ex.toString(), ex);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.toString());                        
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    @RequestMapping(value = "generarReporteGestionCobranzaTotales.htm")
    public @ResponseBody
    String generarReporteGestionCobranzaTotales(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        try {
            String parametros_request = Util_Request.getString(req, "parametros");
            JSONArray array_parametros = JSONArray.fromObject(parametros_request);            
            Map parametros = Utiles_Varios.obtenerParametrosRequestFromArrayJSON(array_parametros);
            parametros.put("id_usuario", serviUsuario.getDniUsuario());
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            String format = Util_Request.getString(req, "format");
            visualizarReporteWebPorTipoDoc(format, parametros, "Rep_Cob_GestionCobranza_Totales", req, res, "GESTION COBRANZA TOTALES");
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
        return "#";
    }
    
    @RequestMapping(value = "generarReporteGestionCobranzaDetalle.htm")
    public @ResponseBody
    String generarReporteGestionCobranzaDetalle(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        try {            
            String parametros_request = Util_Request.getString(req, "parametros");
            JSONArray array_parametros = JSONArray.fromObject(parametros_request);            
            Map parametros = Utiles_Varios.obtenerParametrosRequestFromArrayJSON(array_parametros);
            parametros.put("id_usuario", serviUsuario.getDniUsuario());
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            String format = Util_Request.getString(req, "format");
            visualizarReporteWebPorTipoDoc(format, parametros, "Rep_Cob_GestionCobranza_Detalle", req, res, "GESTION COBRANZA DETALLE");
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
        return "#";
    }
    
    @RequestMapping(value = "gestionCobranzaDetalleGuardar.htm")
    public @ResponseBody
    String gestionCobranzaDetalleGuardar(
            @RequestParam(required = true, defaultValue = "") String idTipoGestionCobranzaT,
            @RequestParam(required = true, defaultValue = "") Integer idProvincia,
            @RequestParam(required = true, defaultValue = "") Integer idDistrito,            
            @RequestParam(required = true, defaultValue = "") Integer idSector,
            @RequestParam(required = true, defaultValue = "") Integer idCiclo,                        
            @RequestParam(required = true, defaultValue = "") Integer numZona,            
            @RequestParam(required = true, defaultValue = "") String idSituacionConaguaT,
            @RequestParam(required = true, defaultValue = "") String idClaseCategoriaT,
            @RequestParam(required = true, defaultValue = "") String idModoConvenioT,
            @RequestParam(required = true, defaultValue = "") BigDecimal deudaMinima,
            @RequestParam(required = true, defaultValue = "") Integer idProvinciaDet,
            @RequestParam(required = true, defaultValue = "") Integer idDistritoDet,            
            @RequestParam(required = true, defaultValue = "") Integer idCategoriaDet,
            @RequestParam(required = true, defaultValue = "") Integer idSectorDet,
            @RequestParam(required = true, defaultValue = "") Integer numCaso,
            @RequestParam(required = true, defaultValue = "") String desCaso,
            @RequestParam(required = true, defaultValue = "") Boolean flagTotalizado,
            @RequestParam(required = true, defaultValue = "") Boolean flagArchivo,
            @RequestParam(required = true, defaultValue = "") String nombreArchivo,
            @RequestParam(required = true, defaultValue = "") String suministros,
            @RequestParam(required = true, defaultValue = "") Boolean recibosVencidos)
    {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
//            String cadenaSuministro = "";
//            JSONArray jsona = JSONArray.fromObject(suministros);
//            for (int i = 0; i < jsona.size(); i++) {
//                JSONObject jSONObject = jsona.getJSONObject(i);
//                cadenaSuministro += jSONObject.getString("numSuministro")+ (i==jsona.size()-1?"":",");
//            }
            String cadenaSuministro = Util_Request.getStringFromJSONArray(suministros, "numSuministro");
            BigInteger idGestionCobranza = delegateCobranza.gestionCobranzaDetalleGuardar(idTipoGestionCobranzaT, idProvincia, idDistrito, idSector, idCiclo, numZona, idSituacionConaguaT, idClaseCategoriaT, idModoConvenioT, deudaMinima, idProvinciaDet, idDistritoDet, idCategoriaDet, idSectorDet, numCaso, desCaso, flagTotalizado, flagArchivo, nombreArchivo, cadenaSuministro, recibosVencidos);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE REGISTRÓ EXITOSAMENTE DETALLE DE COBRANZA Nro " + idGestionCobranza);
            rpta.setData(idGestionCobranza.toString());          
        } catch (ExceptionComercial ec) {            
            verlog.warn(ec.toString(), ec);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());             
        } catch (Exception ex) {            
            verlog.warn(ex.toString(), ex);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.toString());                        
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    @RequestMapping(value = "gestionCobranzaSeguimiento.htm")
    public @ResponseBody
    String gestionCobranzaSeguimiento(
            @RequestParam(required = true, defaultValue = "") Long idGestionCobranza,
            @RequestParam(required = true, defaultValue = "") Boolean recibosVencidos)            
    {
        TO_Respuesta rpta = new TO_Respuesta();
        try {            
            List<TO_GestionCobranzaSeguimiento> lista = delegateCobranza.gestionCobranzaSeguimiento(idGestionCobranza, recibosVencidos);      
//            TO_GestionCobranzaMonitoreo to_GestionCobranzaMonitoreo = delegateCobranza.gestionCobranzaSeguimiento(idGestionCobranza);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("CONSULTA GENERADA CORRECTAMENTE");
//            rpta.setData(JSONSerializer.toJSON(to_GestionColistabranzaMonitoreo).toString());          
            rpta.setData(JSONSerializer.toJSON(lista).toString());          
        } catch (ExceptionComercial ec) {            
            //verlog.warn(ec.toString(), ec);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());             
        } catch (Exception ex) {            
            verlog.warn(ex.toString(), ex);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.toString());                        
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    @RequestMapping(value = "generarReporteGestionCobranzaSeguimiento.htm")
    public @ResponseBody
    String generarReporteGestionCobranzaSeguimiento(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        try {
            String parametros_request = Util_Request.getString(req, "parametros");
            JSONArray array_parametros = JSONArray.fromObject(parametros_request);            
            Map parametros = Utiles_Varios.obtenerParametrosRequestFromArrayJSON(array_parametros);
//            parametros.put("id_usuario", serviUsuario.getDniUsuario());
            parametros.put("id_provincia", serviUsuario.getIdProvinciaUsuario());
            parametros.put("id_distrito", serviUsuario.getIdDistritoUsuario());
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            String format = Util_Request.getString(req, "format");
            visualizarReporteWebPorTipoDoc(format, parametros, "Rep_Cob_GestionCobranza_Seguimiento", req, res, "GESTION COBRANZA SEGUIMIENTO");
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
        return "#";
    }
    
    
    @RequestMapping(value = "gestionCobranzaBuscar.htm")
    public @ResponseBody
    String buscarContratoPendiente(    
            @RequestParam(required = true, defaultValue = "") Integer tipoBusqueda,
            @RequestParam(required = true, defaultValue = "") Integer idProvincia,
            @RequestParam(required = true, defaultValue = "") Integer idDistrito,
            @RequestParam(required = true, defaultValue = "") String fechaInicio,
            @RequestParam(required = true, defaultValue = "") String fechaFin,         
            @RequestParam(required = true, defaultValue = "") String nombreArchivo)
    {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {            
            List<TO_GestionCobranza> to_GestionCobranza = null; 
            to_GestionCobranza = delegateCobranza.gestionCobranzaBuscar(tipoBusqueda, idProvincia, idDistrito, fechaInicio, fechaFin, nombreArchivo); 

            respuesta.setData(JSONSerializer.toJSON(to_GestionCobranza).toString());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE ENCONTRARON RESULTADOS.");

        } catch (RuntimeException ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.toString());
            verlog.warn("gestionCobranzaBuscar.htm", ex);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn("gestionCobranzaBuscar.htm", ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }

    }
    
    @RequestMapping(value = "guardarEdicionChequeTransferencia.htm")
    public @ResponseBody
    String guardarEdicionChequeTransferencia(HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long idCorrCheque = Util_Request.getLong(request, "idCorrCheque");
            Long idBanco = Util_Request.getLong(request, "idBanco");
            String codigoCheque = Util_Request.getStringUpper(request, "codigoCheque");
            String numOperacion = Util_Request.getString(request, "numOperacion");
            String cuenta = Util_Request.getStringUpper(request, "cuenta");
            BigDecimal monto = Util_Request.getBigDecimal(request, "monto");
            String fechaCheque = Util_Request.getString(request, "fechaEmision");
            Integer tipoCheque = Util_Request.getInt(request, "tipoDoc");
            String descTipoDoc = "";
            String codigoGenerado = "";
            
            TbCheque tbCheque = delegateCobranza.buscarTbCheque(idCorrCheque);
            tbCheque.setTbBancoEmpresa(new TbBancoEmpresa(idBanco));
            tbCheque.setMonto(monto);
            tbCheque.setFechaCheque(new Fecha(fechaCheque).getDate());
            tbCheque.setFechaModificacion(new Fecha().getDate());
            tbCheque.setIdUsuarioModificacion(serviUsuario.getDniUsuario());
            TbCheque tbChequeActualizado = null;
            switch (tipoCheque) {
                case 1:
                    tbCheque.setCodigoCheque(codigoCheque);
                    descTipoDoc = "CHEQUE";
                    codigoGenerado = "CH"+idCorrCheque;
                    break;
                case 2:
                    tbCheque.setNumOperacion(numOperacion);
                    tbCheque.setNumeroCuentaCorriente(cuenta);
                    descTipoDoc = "TRANSFERENCIA";
                    codigoGenerado = "TR"+idCorrCheque;
                    break;
                default:
                    System.out.println("****DOCUMENTO NO VÁLIDO****");
            }
            TO_ChequeTransferencia to_ChequeTransferencia = delegateCobranza.buscarChequeTransferenciaCodigoGeneradoTO(codigoGenerado);
            if (monto.compareTo(to_ChequeTransferencia.getMontoUtilizado()) >= 0) {
                tbChequeActualizado = delegateCobranza.actualizarTbCheque(tbCheque);
                if (tbChequeActualizado != null) {
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setMensaje(descTipoDoc + " GUARDAD" + (tipoCheque == 1 ? "O" : "A") + " CORRECTAMENTE");
                    respuesta.setData("");
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("ERROR AL GUARDAR " + descTipoDoc);
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("EL MONTO NO PUEDE SER MENOR QUE EL MONTO UTILIZADO");
            }                        
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "anularChequeTransferencia.htm")
    public @ResponseBody
    String anularChequeTransferencia(HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long idCorrCheque = Util_Request.getLong(request, "idCorrCheque");
            Integer tipoCheque = Util_Request.getInt(request, "tipoDoc");
            String descTipoDoc = "";
            String codigoGenerado = "";

            TbCheque tbChequeEliminado = null;
            switch (tipoCheque) {
                case 1:
                    descTipoDoc = "CHEQUE";
                    codigoGenerado = "CH" + idCorrCheque;
                    break;
                case 2:
                    descTipoDoc = "TRANSFERENCIA";
                    codigoGenerado = "TR" + idCorrCheque;
                    break;
                default:
                    System.out.println("****DOCUMENTO NO VÁLIDO****");
            }
            TO_ChequeTransferencia to_ChequeTransferencia = delegateCobranza.buscarChequeTransferenciaCodigoGeneradoTO(codigoGenerado);
            if (to_ChequeTransferencia.getMontoUtilizado().equals(new BigDecimal(0))) {
                tbChequeEliminado = delegateCobranza.anularChequeTransferencia(idCorrCheque);
                if (tbChequeEliminado != null) {
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setMensaje(descTipoDoc + " " + codigoGenerado + " ANULAD" + (tipoCheque == 1 ? "O" : "A") + " CORRECTAMENTE");
                    respuesta.setData("");
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("ERROR AL GUARDAR " + descTipoDoc);
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE PUEDE ANULAR DEBIDO A QUE TIENE MONTO UTILIZADO");
            }

        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    @RequestMapping(value = "obtenerPrevioReaperturasSuministroGRS_COB.htm")
    public @ResponseBody
    String obtenerPrevioReaperturasSuministroGRS_COB(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            String fechaPago = Util_Request.getString(request, "fechaPago");
            List<me_TableBeanBinding_Previo_Suministros_Reapertura> list = null;
            list = this.delegateCobranza.getListaSuministrosAlDiaParaReaperturas(idProvincia, idDistrito, fechaPago);
            if (list!= null && !list.isEmpty()) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(list).toString());
                respuesta.setMensaje("N&Uacute;MERO DE SUMINISTROS PARA GENERAR REAPERTURAS: " + list.size());

            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE ENCONTRARON SUMINISTROS PARA GENERAR REAPERTURAS");
            }
        } catch (ExceptionComercial e) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(e.toString());
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
            e.printStackTrace();
        }
        return JSONSerializer.toJSON(respuesta).toString();
}
    
    @RequestMapping(value = "generarReaperturasSuministrosGRS_COB.htm")
    public @ResponseBody
    String generarReaperturasSuministrosGRS_COB(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        int contNoCerradas = 0;
        try {
            System.out.println("generarReaperturasSuministrosGRS_COB.htm");
            String string = Util_Request.getString(request, "suministrosParaReaperturas_COB");
            JSONArray jsona = JSONArray.fromObject(string);
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            String fechaPago = Util_Request.getString(request, "fechaPago");
            String idTipoService = Util_Request.getString(request, "idTipoService");
            List<Long> suministrosParaGenerarReapertura = new ArrayList<Long>(1);
            for (int i = 0; i < jsona.size(); i++) {
                JSONObject jSONObject = jsona.getJSONObject(i);
                suministrosParaGenerarReapertura.add(jSONObject.getLong("numIncripcion"));
            }

            boolean seRegistraronReapertura = this.delegateCAS.registraAccionReaperturasSuministros(suministrosParaGenerarReapertura, idTipoService);
            if(seRegistraronReapertura){
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("ACCIONES DE REAPERTURAS REGISTRADAS SATISFACTORIAMENTE");
            }else{
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO HAY ACCIONES DE REAPERTURAS POR REGISTRAR");
            }
            
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje( e.toString());
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje( e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    @RequestMapping(value = "generarCargaTrabajoOperador.htm")
    public @ResponseBody
    String generarCargaTrabajoOperador(ModelMap model, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String cadenaSuministros="";
            JSONArray array = JSONArray.fromObject(request.getParameter("data"));
            TbPeriodo tbPeriodo = delegateMedicion.obtenerPeriodoActual();
            int anio = -1;
            int mes = -1;
            String idTipoMotivoCargaTrabajo = "";
            String dniTrabajador = "";
            String nombreTrabajador = "";
            Long numInscripcionReferencia = null;
            int id_provincia = -1;
            int id_distrito = -1;
            int id_ciclo = -1;
            if(tbPeriodo != null){
                anio = tbPeriodo.getTbPeriodoPK().getIdPeriodoAnio();
                mes = tbPeriodo.getTbPeriodoPK().getIdPeriodoMes();
            }
            for (int i = 0; i < array.size(); i++) {
                JSONObject jsono = array.getJSONObject(i);
                if(i == 0){
                    idTipoMotivoCargaTrabajo = jsono.getString("idTipoMotivoCargaTrabajo");
                    dniTrabajador = jsono.getString("dniTrabajador");
                    nombreTrabajador = jsono.getString("nombreTrabajador");
                    numInscripcionReferencia = jsono.getLong("numInscripcion");
                }
                cadenaSuministros += ","+jsono.getLong("numInscripcion");
            }
            if(numInscripcionReferencia != null){
                TbSuministro tbSuministro = delegateCatastro.consultarSuministro(numInscripcionReferencia);
                if(tbSuministro != null){
                    id_provincia = tbSuministro.getIdProvincia();
                    id_distrito = tbSuministro.getIdDistrito();
                    id_ciclo = tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo();
                }else{
                    throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
                }
            }
            cadenaSuministros = (cadenaSuministros==null)?"":cadenaSuministros.substring(1,cadenaSuministros.length());
            String dniUsuario = serviUsuario.getDniUsuario();
            TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, id_provincia, id_distrito, id_ciclo));
                        
            if (cronogramaFacturacion != null) {
                Fecha ahora = new Fecha();
                int diaInicioGeneracionCortes = new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getDiaAnio();
                int diaFinGeneracionCortes = new Fecha(cronogramaFacturacion.getFechaFinCortes()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaFinCortes()).getDiaAnio();
                int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
                if (dia_actual >= diaInicioGeneracionCortes && dia_actual <= diaFinGeneracionCortes) {
                    String mensaje = delegateCobranza.generarCargaTrabajoOperadorManual(anio, mes, idTipoMotivoCargaTrabajo, dniTrabajador, nombreTrabajador, dniUsuario, cadenaSuministros);
                    String[] arrayMensaje = mensaje.split("\\*\\*\\*");
                    JSONObject obj = new JSONObject();
                    if (Integer.parseInt(arrayMensaje[1]) > 0) {
                        respuesta.setId(TO_Respuesta.EXITO);
                        respuesta.setMensaje("SE GENER&Oacute; CARGA DE TRABAJO N&#176; " + arrayMensaje[1] + ", CON " + arrayMensaje[2] + " SUMINISTRO(S)");
                        obj.put("numCargaTrabajo", arrayMensaje[1]);
                        obj.put("cantCortesEncontrados", arrayMensaje[2]);
                        obj.put("cantCortesPorGenerar", arrayMensaje[3]);
                        respuesta.setData(JSONSerializer.toJSON(obj).toString());
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("NO SE ENCONTRARON SUMINISTROS CON LOS PAR&Aacute;METROS SELECCIONADOS ");
                    }
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    if (dia_actual < diaInicioGeneracionCortes) {
                        respuesta.setMensaje("LA FECHA ESTABLECIDA PARA EMPEZAR A GENERAR CARGA DE TRABAJO ES EL DÍA: " + new Fecha(cronogramaFacturacion.getFechaInicioCortes()).getFecha());
                    } else {
                        respuesta.setMensaje("YA NO PUEDE GENERAR CARGA DE TRABAJO:  FECHA DE FIN DE GENERACIÓN DE CARGA DE TRABAJO FUE EL DÍA : " + new Fecha(cronogramaFacturacion.getFechaFinCortes()).getFecha());
                    }
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE HA GENERADO EL CRONOGRAMA DE FACTURACION PARA ESTE CICLO");
            }
        } catch (ExceptionComercial ex) {
            respuesta.setMensaje(ex.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("generarCargaTrabajoOperador.htm --------", ex);
        } 
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "GenerarReporte_CargaTrabajoOperador.htm")
    public @ResponseBody
    String GenerarReporte_CargaTrabajoOperador(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        long numCargaTrabajo = Util_Request.getLong(req, "numCargaTrabajo");
        String tipoMotivoCargaTrabajo ="";
        try {
            Map parametros = new HashMap();
            TbCargaTrabajo tbCargaTrabajo = delegateCobranza.buscarTbCargaTrabajo(numCargaTrabajo);
            Parametro param = Parametro.getTipoMotivoCargaTrabajo(tbCargaTrabajo.getIdTipoMotivoCargaTrabajo());
            if(param != null){
                tipoMotivoCargaTrabajo = param.getDescripcion();
            }
            parametros.put("numCargaTrabajo", numCargaTrabajo);
            parametros.put("dniTrabajador", tbCargaTrabajo.getDniTrabajador());
            parametros.put("nombreTrabajador", tbCargaTrabajo.getNombreTrabajador());
            parametros.put("fecha_generacion", tbCargaTrabajo.getFechaGeneracion());
            parametros.put("periodo", String.format("%02d", tbCargaTrabajo.getIdPeriodoMes())+ " - " +tbCargaTrabajo.getIdPeriodoAnio());
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            parametros.put("tipoMotivoCargaTrabajo", tipoMotivoCargaTrabajo);
            visualizarReporteWeb(parametros, "Rep_Cob_CargaTrabajoDetalle", req, res, "CARGA DE TRABAJO "+tipoMotivoCargaTrabajo+" Nro " + numCargaTrabajo);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }

        return "#";
    }
}
