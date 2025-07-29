/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import comercial.entity.TbPeriodo;
import comercial.entity.TbZonal;
import comercial.entity.TbZonalCoordinadorComercial;
import comercial.entity.TbZonalJefe;
import controlador.remoting.ControladorSOA;
import controlmedidores.delegate.GestionDelegate;
import exceptions.ExceptionComercial;
import gerencial.delegate.DelegateGerencial;
import helper.Fecha;
import helper.JSON_Util;
import helper.Util_Request;
import helper.Utiles_Varios;
import java.math.BigDecimal;
import java.sql.SQLException;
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
import org.hibernate.exception.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import pojo.entity.TableBeanBinding_Cobranza_Actual;
import pojo.entity.TableBeanBinding_IngresosDiariosPorZonal;
import servicio.Listas;
import to.TO_ConsumosExtras;
import to.TO_IngresosDiariosMetasPorZonales;
import to.TO_MetasZonales;
import to.TO_Respuesta;

/**
 *
 * @author cesar
 */
@Controller
@RequestMapping("/seguridadComercial")
public class ControladorEstadistico {

    private GestionDelegate delegateCM;
    private servicio.Listas myListas;
    private DelegateGerencial delegateGerencial;
    private static Logger verlog = LoggerFactory.getLogger(ControladorEstadistico.class);

    @PostConstruct
    public void localizarControladorEstadistico() {
        ControladorSOA.setMiControladorEstadistico(this);
    }

    public void setDelegateCM(GestionDelegate delegateCM) {
        this.delegateCM = delegateCM;
    }

    public GestionDelegate getDelegateCM() {
        return delegateCM;
    }

    public Listas getMyListas() {
        return myListas;
    }

    public void setMyListas(Listas myListas) {
        this.myListas = myListas;
    }

    public DelegateGerencial getDelegateGerencial() {
        return delegateGerencial;
    }

    public void setDelegateGerencial(DelegateGerencial delegateGerencial) {
        this.delegateGerencial = delegateGerencial;
    }

    @RequestMapping(value = "generarEstadisticos.htm")
    public @ResponseBody
    String generarEstadisticos(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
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
                    visualizarReporteWeb(format, parametros, "Rep_OI_Estadistica_Conexiones_Mes", req, res, "ESTADISTICA DE CONEXIONES POR MES");
                    break;
                case 2:
                    if (format.equals("pdf")) {
                        visualizarReporteWeb(format, parametros, "Rep_OI_Estadistica_Mensual_Convenios_Facilidades_Pago_Plazo_Pactado", req, res, "ESTADÍSTICA MENSUAL DE CONVENIOS DE FACILIDADES DE PAGO POR PLAZO PACTADO");
                    } else {
                        visualizarReporteWeb(format, parametros, "Rep_OI_Estadistica_Mensual_Convenios_Facilidades_Pago_Plazo_Pactado_Excel", req, res, "ESTADÍSTICA MENSUAL DE CONVENIOS DE FACILIDADES DE PAGO POR PLAZO PACTADO");
                    }
                    break;
                case 3:
                    visualizarReporteWeb(format, parametros, "Rep_OI_Estadistica_Mensual_Reclamos", req, res, "ESTADISTICA MENSUAL DE RECLAMOS");
                    break;
                case 4:
                    visualizarReporteWeb(format, parametros, "Rep_OI_Estadistica_Mensual_Servicios_X_Tipo", req, res, "ESTADISTICA MENSUAL DE SERVICIOS POR TIPO");
                    break;
                case 5:
                    visualizarReporteWeb(format, parametros, "Rep_OI_Estadistico_Unidades_Uso", req, res, "ESTADISTICA DE UNIDADES DE USO");
                    break;
                case 6:
                    Boolean flag_agua = Boolean.parseBoolean(parametros.get("flag_agua").toString());
                    if (flag_agua) {
                        visualizarReporteWeb(format, parametros, "Rep_OI_Estructura_Consumos_Agua_Mes", req, res, "ESTRUCTURA DE CONSUMOS CONCEPTO AGUA");
                    } else {
                        visualizarReporteWeb(format, parametros, "Rep_OI_Estructura_Consumos_Mes", req, res, "ESTRUCTURA DE CONSUMOS");
                    }
                    break;
                case 7:
//                    if(!Fecha.esPeriodoValido(mes, anio))throw new ExceptionComercial("EL PERIODO INDICADO PARA GENERAR EL REPORTE ES MAYOR AL PERIODO ACTUAL");
                    visualizarReporteWeb(format, parametros, "Rep_OI_Facturacion_Bruta_Ventas_Totales_Mes_V2", req, res, "FACTURACION BRUTA - VENTAS TOTALES DEL MES");
                    break;
                case 8:
//                    if(!Fecha.esPeriodoValido(mes, anio))throw new ExceptionComercial("EL PERIODO INDICADO PARA GENERAR EL REPORTE ES MAYOR AL PERIODO ACTUAL");
                    visualizarReporteWeb(format, parametros, "Rep_OI_Facturacion_Colaterales_Por_Mes_Provincia_Distrito_V2", req, res, "ESTADISTICA COLATERALES POR MES");
                    break;
                case 9:
                    visualizarReporteWeb(format, parametros, "Rep_OI_Facturacion_Neta_Ventas_Totales_Mes", req, res, "FACTURACION VENTAS TOTALES DEL MES");
                    break;/*
                case 12:
                    visualizarReporteWeb(format, parametros, "Rep_OI_Resumen_Notas_Abono_Mes", req, res, "RESUMEN DE NOTAS DE ABONO EMITIDAS EN EL MES");
                    break;
                case 13:
                    visualizarReporteWeb(format, parametros, "Rep_OI_Resumen_Notas_Cargo_Mes", req, res, "RESUMEN DE NOTAS DE CARGO EMITIDAS EN EL MES");
                    break;*/
                case 14:
                    visualizarReporteWeb(format, parametros, "Rep_OI_ReporteMensualReclamoPorTipo", req, res, "ESTADÍSTICA MENSUAL DE RECLAMOS POR TIPO");
                    break;
                case 15:
                    visualizarReporteWeb(format, parametros, "Rep_OI_Resumen_Cobranza_Total_Mes", req, res, "RESUMEN DE COBRANZA TOTAL DEL MES");
                    break;/*
                case 16:
                    visualizarReporteWeb(format, parametros, "Rep_Cob_Provision_Dudosa", req, res, "PROVISION COBRANZA DUDOSA");
                    break;*/
                case 17:
                    visualizarReporteWeb(format, parametros, "Rep_OI_detalle_cargos_recibos_convenio_por_anio", req, res, "DETALLES RECIBOS EN CONVENIO");
                    break;
                case 19:
                    visualizarReporteWeb(format, parametros, "Rep_OI_ResumenNotasDelMes", req, res, "RESUMEN - DETALLE NOTAS DEL MES");
                    break;
                case 20:
                    visualizarReporteWeb(format, parametros, "Rep_OI_NotasEmitidas_MES_PER_ANT", req, res, "RESUMEN DE NOTAS EMITIDAS EN EL MES");
                    break;
                case 21:
                    visualizarReporteWeb(format, parametros, "Rep_OI_SaldosNuevo", req, res, "CONCILIACIÓN DE CUENTAS POR COBRAR");
                    break;
                case 26:
                    visualizarReporteWeb(format, parametros, "Rep_Op_UsuariosPorFuentesAbastecimiento", req, res, "USUARIOS POR FUENTE DE ABASTECIMIENTO");
                    break;
                case 27:
                    visualizarReporteWeb(format, parametros, "Rep_OI_Facturacion_electronica_momento10", req, res, "FACTURACIÓN ELECTRÓNICA BRUTA");
                    break;
                case 28:
                    visualizarReporteWeb(format, parametros, "Rep_OI_Facturacion_nota_credito_debito_electronica", req, res, "NOTA DE CREDITO ELECTRONICA");
                    break;
                case 29:
                    visualizarReporteWeb(format, parametros, "Rep_OI_Facturas_electronicas_por_conciliar", req, res, "CONCILACION DE FACTURAS ELECTRONICAS POR PERIODO");
                    break;
                case 30:
                    visualizarReporteWeb(format, parametros, "Rep_OI_unidades_uso_totales", req, res, "UNIDADES DE USO TOTALES");
                    break;
                case 31:
                    visualizarReporteWeb(format, parametros, "Rep_OI_ConveniosFraccionamientoDU0362020", req, res, "CONVENIOS POR FRACCIONAMIENTO D.U. 036-2020");
                    break;
                case 32:
                    visualizarReporteWeb(format, parametros, "Rep_OI_ConsumoAtribuible", req, res, "CONSUMO ATRIBUIBLE");
                    break;
            }

        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
        return "#";
    }

    @RequestMapping(value = "generarReporteGerencial.htm")
    public @ResponseBody
    String generarReporteGerencial(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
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
                    visualizarReporteWeb(format, parametros, "Rep_OI_IngresosPorMesPorDistritosDiariosTest", req, res, "INGRESOS DIARIOS A NIVEL DE LOCALIDADES");
                    break;
                case 2:
                    visualizarReporteWeb(format, parametros, "Rep_OI_IngresosPorMesPorLocalidadesDiarios", req, res, "INGRESOS DIARIOS A NIVEL EN LOCALIDADES");
                    break;
                case 3:
                    visualizarReporteWeb(format, parametros, "Rep_OI_Venta_Colaterales", req, res, "DETALLES VENTA DE COLATERALES");
                    break;
                case 4:
                    visualizarReporteWeb(format, parametros, "Rep_Rec_Tickets_Cars", req, res, "TICKETS DE RECAUDACIÓN DE LOS CARS");
                    break;
                case 5:
//                    if(!Fecha.esPeriodoValido(mes, anio))throw new ExceptionComercial("EL PERIODO INDICADO PARA GENERAR EL REPORTE ES MAYOR AL PERIODO ACTUAL");
                    visualizarReporteWeb(format, parametros, "Rep_OI_IngresosDiariosPorMesZonales", req, res, "INGRESOS DIARIOS POR ZONALES");
                    break;
                case 6:
//                    if(!Fecha.esPeriodoValido(mes, anio))throw new ExceptionComercial("EL PERIODO INDICADO PARA GENERAR EL REPORTE ES MAYOR AL PERIODO ACTUAL");
                    if (format.equals("xls")) {
                        visualizarReporteWeb(format, parametros, "Rep_OI_ResumenCobranzaDetalladaExcel", req, res, "DETALLE COBRANZA DIARIA POR ZONALES");
                    } else {
                        visualizarReporteWeb(format, parametros, "Rep_OI_ResumenCobranzaDetallada", req, res, "DETALLE COBRANZA DIARIA POR ZONALES");
                    }
                    break;
                case 7:
                    visualizarReporteWeb(format, parametros, "Rep_OI_AnalisisRecaudacionSobreFacturacion", req, res, "ANÁLISIS DE RECAUDACIÓN SOBRE FACTURACIÓN");
                    break;
                case 9:
                    visualizarReporteWeb(format, parametros, "Rep_Ger_Inconsistencia_saldos", req, res, "REPORTE PARA CONSISTENCIA DE SALDOS");
                    break;
                case 10:
                    visualizarReporteWeb(format, parametros, "Rep_Rec_FacturacionCobranzaFonavi", req, res, "FACTURACION COBRANZA DE FONAVI");
                    break;
                case 11:
                    visualizarReporteWeb(format, parametros, "Rep_Ger_ConsumosExtrasPorPeriodo", req, res, "CONSUMOS EXTRAS POR PERIODO");
                    break;
                case 12:
                    visualizarReporteWeb(format, parametros, "Rep_Ger_ConexionesAguaDesague", req, res, "CONSULTAR CONEXIONES");
                    break;
                case 13:
                    visualizarReporteWeb(format, parametros, "Rep_Ger_ComparativoConexionesAguaEstadisticoVsActual", req, res, "COMPARATIVO CONEXIONES DE AGUA ENTRE ESTADÓSTICO Y PERÍODO ACTUAL");
                    break;
                case 14:
                    visualizarReporteWeb(format, parametros, "Rep_Ger_HistoricoRecaudacionDiariaPorMes", req, res, "RECAUDACIÓN DIARIA POR MESES");
                    break;
                case 15:
                    visualizarReporteWeb(format, parametros, "Rep_Ger_PromedioConsumoFacturacion", req, res, "PROMEDIO DE CONSUMO Y FACTURACION");
                    break;
                case 16:
                    visualizarReporteWeb(format, parametros, "Rep_Ger_RecaudacionProvDistUsuario_RecaudadorCarBancoOficina", req, res, "RECAUDACIÓN AGRUPADA POR PROVINCIA/DISTRITO CLIENTE Y RECAUDADOR/CAR/BANCO/OFICINA (SIN FONAVI)");
                    break;
                case 17:
                    visualizarReporteWeb(format, parametros, "Rep_Ger_RecaudacionEstructuraFlujoCaja", req, res, "RECAUDACIÓN AGRUPADA USANDO ESTRUCTURA DE FLUJO DE CAJA");
                    break;
                case 18:
                    visualizarReporteWeb(format, parametros, "Rep_Ger_CortesAguaPorPeriodo", req, res, "CORTES DE AGUA POR PERIODO");
                    break;
                case 19:
                    visualizarReporteWeb(format, parametros, "Rep_Ger_FlujoCajaDetallado", req, res, "FLUJO DE CAJA DETALLADO");
                    break;
                case 20:
                    visualizarReporteWeb(format, parametros, "Rep_Ger_ObtenerNotasExtornos", req, res, "NOTAS EXTORNADAS");
                    break;
            }
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
        return "#";
    }

    public void visualizarReporteWeb(String tipoDoc, Map parametros, String nomReporte, HttpServletRequest req, HttpServletResponse res, String fileName) {
        try {
            String name = (fileName != null && !fileName.isEmpty()) ? fileName : "reporte";
            this.generarReporteWeb(tipoDoc, parametros, nomReporte + ".jasper", req, res, name);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
    }

    public void generarReporteWeb(String tipo, Map<String, String> params, String reporte, HttpServletRequest req, HttpServletResponse res, String fileName) throws ClassNotFoundException {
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
                    //exporterParameter=JRExporterParameter.JASPER_PRINT_LIST;
                }
            }
            JasperPrint jasperPrint = delegateCM.generarReporte(reporte, params);

            boolean mayorAcero = jasperPrintList.size() > 0;
            JRExporterParameter exporterParameter = (mayorAcero) ? JRExporterParameter.JASPER_PRINT_LIST : JRExporterParameter.JASPER_PRINT;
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
    }

    @RequestMapping(value = "registrarJefeZonal.htm")
    public @ResponseBody
    String registrarJefeZonal(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        String usuarioDni = "";
        try {
            Long idCorrTbZonalJefe = Util_Request.getLong(request, "idCorrTbZonalJefe");
            Long idCorrZonal = Util_Request.getLong(request, "idCorrZonal");
            usuarioDni = Util_Request.getString(request, "usuarioDni");
            String usuarioApellidoPaterno = Util_Request.getString(request, "usuarioApellidoPaterno");
            String usuarioApellidoMaterno = Util_Request.getString(request, "usuarioApellidoMaterno");
            String usuarioNombres = Util_Request.getString(request, "usuarioNombres");
            Date fechaRegistro = new Fecha().getDate();
            boolean flagActivo = Util_Request.getBoolean(request, "flagActivo");
            String firmaDigital = Util_Request.getString(request, "firmaDigital");

            String msje;
            TbZonalJefe tbZonalJefe = new TbZonalJefe();
            if (idCorrTbZonalJefe != -1) {
                tbZonalJefe.setIdCorrTbZonalJefe(idCorrTbZonalJefe);
                msje = "SE ACTUALIZO SATISFACTORIAMENTE. REDIRECCIONANDO...";
            } else {
                msje = "SE REGISTRO SATISFACTORIAMENTE. REDIRECCIONANDO...";
            }
            tbZonalJefe.setTbZonal(new TbZonal(idCorrZonal));
            tbZonalJefe.setUsuarioDni(usuarioDni);
            tbZonalJefe.setUsuarioApellidoPaterno(usuarioApellidoPaterno);
            tbZonalJefe.setUsuarioApellidoMaterno(usuarioApellidoMaterno);
            tbZonalJefe.setUsuarioNombres(usuarioNombres);
            tbZonalJefe.setFechaRegistro(fechaRegistro);
            tbZonalJefe.setFlagActivo(flagActivo);
            tbZonalJefe.setFirmaDigital(firmaDigital);

            tbZonalJefe = delegateGerencial.registrarTbZonalJefe(tbZonalJefe);
            respuesta.setData("" + tbZonalJefe.getIdCorrTbZonalJefe());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje(msje);

        } catch (ConstraintViolationException ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("USUARIO CON DNI Nro " + usuarioDni + " YA ESTÉ ASIGNADO A UNA ZONAL");

        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.getMessage());
            verlog.warn("registrarJefeZonal.htm", ex);
            verlog.warn("registrarJefeZonal.htm", ((SQLException) ex).getNextException());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "eliminarJefeZonal.htm")
    public @ResponseBody
    String eliminarJefeZonal(ModelMap modelo, HttpServletRequest req) {
        TO_Respuesta respuesta = new TO_Respuesta();
        Long idCorrTbZonalJefe = Util_Request.getLong(req, "idJefeZonal");
        TbZonalJefe tbZonalJefe;
        try {
            tbZonalJefe = delegateGerencial.buscarTbZonalJefe(idCorrTbZonalJefe);
            delegateGerencial.eliminarTbZonalJefe(tbZonalJefe);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("JEFE ZONAL SE ELIMINO SATISFACTORIAMENTE");

        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("eliminarJefeZonal.htm: " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "registrarZonal.htm")
    public @ResponseBody
    String registrarZonal(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long idCorrZonal = Util_Request.getLong(request, "idCorrTbZonal");
            String descripcionZonal = Util_Request.getString(request, "descripcionZonal");
            String abreviatura = Util_Request.getString(request, "abreviatura");

            String msje;
            TbZonal tbZonal = new TbZonal();
            if (idCorrZonal != -1) {
                tbZonal.setIdCorrZonal(idCorrZonal);
                msje = "SE ACTUALIZO SATISFACTORIAMENTE. REDIRECCIONANDO...";
            } else {
                msje = "SE REGISTRO SATISFACTORIAMENTE. REDIRECCIONANDO...";
            }
            tbZonal.setDescripcionZonal(descripcionZonal);
            tbZonal.setAbreviatura(abreviatura);
            tbZonal.setCorrNumOficio(new Long(0));
            tbZonal.setCorrAnioOficio(new Fecha(Calendar.getInstance().getTime()).getAnio());
            tbZonal = delegateGerencial.registrarTbZonal(tbZonal);
            respuesta.setData("" + tbZonal.getIdCorrZonal());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje(msje);

        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.getMessage());
            verlog.warn("registrarZonal.htm", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "eliminarZonal.htm")
    public @ResponseBody
    String eliminarZonal(ModelMap modelo, HttpServletRequest req) {
        TO_Respuesta respuesta = new TO_Respuesta();
        Long idCorrTbZonal = Util_Request.getLong(req, "idCorrTbZonal");
        TbZonal tbZonal;
        try {
            tbZonal = delegateGerencial.buscarTbZonal(idCorrTbZonal);
            delegateGerencial.eliminarTbZonal(tbZonal);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("ZONAL DE ELIMINO CORRECTEMENTE");

        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.getMessage());
            verlog.warn("eliminarZonal.htm: " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "registrarCoordinadorComercialZonal.htm")
    public @ResponseBody
    String registrarCoordinadorComercialZonal(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        String usuarioDni = "";
        try {
//            System.out.println("entro 1");
            verlog.warn("entro 1");
            Long idCorrTbZonalCoordinadorComercial = Util_Request.getLong(request, "idCorrTbZonalCoordinadorComercial");
            Long idCorrZonal = Util_Request.getLong(request, "idCorrZonal");
            usuarioDni = Util_Request.getString(request, "usuarioDni");
            String usuarioApellidoPaterno = Util_Request.getString(request, "usuarioApellidoPaterno");
            String usuarioApellidoMaterno = Util_Request.getString(request, "usuarioApellidoMaterno");
            String usuarioNombres = Util_Request.getString(request, "usuarioNombres");
            Date fechaRegistro = new Fecha().getDate();
            boolean flagActivo = Util_Request.getBoolean(request, "flagActivo");
            String firmaDigital = Util_Request.getString(request, "firmaDigital");

            String msje;
            TbZonalCoordinadorComercial tbZonalCoordinadorComercial = new TbZonalCoordinadorComercial();
//            System.out.println("entro 2");
            if (idCorrTbZonalCoordinadorComercial != -1) {
//                System.out.println("entro 3");
                tbZonalCoordinadorComercial.setIdCorrTbZonalCoordinadorComercial(idCorrTbZonalCoordinadorComercial);
                msje = "SE ACTUALIZO SATISFACTORIAMENTE. REDIRECCIONANDO...";
            } else {
//                System.out.println("entro 4");
                msje = "SE REGISTRO SATISFACTORIAMENTE. REDIRECCIONANDO...";
            }
            tbZonalCoordinadorComercial.setTbZonal(new TbZonal(idCorrZonal));
            tbZonalCoordinadorComercial.setUsuarioDni(usuarioDni);
            tbZonalCoordinadorComercial.setUsuarioApellidoPaterno(usuarioApellidoPaterno);
            tbZonalCoordinadorComercial.setUsuarioApellidoMaterno(usuarioApellidoMaterno);
            tbZonalCoordinadorComercial.setUsuarioNombres(usuarioNombres);
            tbZonalCoordinadorComercial.setFechaRegistro(fechaRegistro);
            tbZonalCoordinadorComercial.setFlagActivo(flagActivo);
            tbZonalCoordinadorComercial.setFirmaDigital(firmaDigital);

            tbZonalCoordinadorComercial = delegateGerencial.registrarTbZonalCoordinadorComercial(tbZonalCoordinadorComercial);
            respuesta.setData(tbZonalCoordinadorComercial.getIdCorrTbZonalCoordinadorComercial().toString());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje(msje);

        } catch (ConstraintViolationException ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("USUARIO CON DNI Nro " + usuarioDni + " YA ESTÁ ASIGNADO A UNA ZONAL");
        } catch (Exception ex) {
//            System.out.println("error de ingreso");
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.getMessage());
            verlog.warn("registrarCoordinadorComercialZonal.htm", ex);
            verlog.warn("registrarCoordinadorComercialZonal.htm", ((SQLException) ex).getNextException());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "eliminarCoordinadorComercialZonal.htm")
    public @ResponseBody
    String eliminarCoordinadorComercialZonal(ModelMap modelo, HttpServletRequest req) {
        TO_Respuesta respuesta = new TO_Respuesta();
        Long idCorrTbZonalCoordinadorComercial = Util_Request.getLong(req, "idCorrTbZonalCoordinadorComercial");
        TbZonalCoordinadorComercial tbZonalCoordinadorComercial;
        try {
            tbZonalCoordinadorComercial = delegateGerencial.buscarTbZonalCoordinadorComercial(idCorrTbZonalCoordinadorComercial);
            delegateGerencial.eliminarTbZonalCoordinadorComercial(tbZonalCoordinadorComercial);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("COORDINADOR COMERCIAL SE ELIMINO SATISFACTORIAMENTE");

        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("eliminarJefeZonal.htm: " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "consultarCobranzaActual.htm")
    public @ResponseBody
    String consultarCobranzaActual(ModelMap modelo, HttpServletRequest request) {

        TO_Respuesta rpta = new TO_Respuesta();
        List<TableBeanBinding_Cobranza_Actual> lista;
        try {
            lista = delegateGerencial.consultarCobranzaActual();
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("ACTUALIZACION CORRECTA");
            rpta.setData(JSONSerializer.toJSON(lista).toString());
        } catch (ExceptionComercial e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "guardarPeriodos.htm")
    public @ResponseBody
    String guardarPeriodos(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Integer idMes = Util_Request.getInt(request, "idMes");
            Integer idAnio = Util_Request.getInt(request, "idAnio");
            Boolean isCerrado = Util_Request.getBoolean(request, "cerrado");
            BigDecimal tasaInteres = null;
            String msje;
            String tasaInteresPeriodo = Util_Request.getString(request, "tasaInteres");
            TbPeriodo tbPeriodo = new TbPeriodo(idAnio, idMes);
            if (tasaInteresPeriodo != null) {
                tasaInteres = new BigDecimal(tasaInteresPeriodo);
                if (tasaInteres.compareTo(BigDecimal.ZERO) > 0) {
                    tbPeriodo.setFacturarInteres(Boolean.TRUE);
                }
            }
            tbPeriodo.setFlagCerrado(isCerrado);
            tbPeriodo.setTasaInteres(tasaInteres);
            delegateGerencial.registrarTbPeriodo(tbPeriodo);
            msje = "SE REGISTRO SATISFACTORIAMENTE";
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje(msje);

        } catch (ExceptionComercial ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.getMessage());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.getMessage());
            verlog.warn("registrarZonal.htm", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarMetasZonales.htm")
    public @ResponseBody
    String buscarMetasZonales(
            @RequestParam(required = false, defaultValue = "") Integer mes,
            @RequestParam(required = false, defaultValue = "") Integer anio) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            if (mes != null && anio != null) {
                List<TO_MetasZonales> lista = delegateGerencial.buscarMetasZonales(mes, anio);
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("B&Uacute;SQUEDA EXITOSA. REVISE LAS METAS ZONALES PARA EL PERIODO " + String.format("%02d", mes) + "-" + anio);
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

    @RequestMapping(value = "administrarMetasZonales.htm")
    public @ResponseBody
    String administrarMetasZonales(
            @RequestParam(required = false, defaultValue = "") Boolean esNuevo,
            @RequestParam(required = false, defaultValue = "") Integer mes,
            @RequestParam(required = false, defaultValue = "") Integer anio,
            @RequestParam(required = false, defaultValue = "") String lMetasZonales) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            if (esNuevo != null && mes != null && anio != null && lMetasZonales != null) {
                JSONArray listMetasZonales = JSONArray.fromObject(lMetasZonales);
                List<TO_MetasZonales> lista = getMetasZonales(listMetasZonales);
                if (esNuevo) {
                    delegateGerencial.registrarMetasZonales(mes, anio, lista);
                    rpta.setMensaje("SE REGISTR&Oacute; SATISFACTORIAMENTE LAS METAS ZONALES DEL PERIODO " + String.format("%02d", mes) + "-" + anio);
                } else {
                    delegateGerencial.actualizarMetasZonales(mes, anio, lista);
                    rpta.setMensaje("SE ACTUALIZ&Oacute; SATISFACTORIAMENTE LAS METAS ZONALES DEL PERIODO " + String.format("%02d", mes) + "-" + anio);
                }
                rpta.setId(TO_Respuesta.EXITO);
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE HA RECONOCIDO LOS DATOS ENVIADOS");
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

    private List<TO_MetasZonales> getMetasZonales(JSONArray listMetasZonales) {
        List<TO_MetasZonales> lTOMetas = new ArrayList<TO_MetasZonales>();
        TO_MetasZonales meta;
        for (Object jobj : listMetasZonales) {
            meta = (TO_MetasZonales) JSONObject.toBean(JSONObject.fromObject(jobj.toString(), JSON_Util.getJsonConfigMayus()), TO_MetasZonales.class);
            lTOMetas.add(meta);
        }
        return lTOMetas;
    }

    @RequestMapping(value = "buscarConsumosExtras.htm")
    public @ResponseBody
    String buscarConsumosExtras(
            @RequestParam(required = false, defaultValue = "") Integer mes,
            @RequestParam(required = false, defaultValue = "") Integer anio,
            @RequestParam(required = false, defaultValue = "") Integer idProvincia,
            @RequestParam(required = false, defaultValue = "") String idMotivoConsumo) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            if (mes != null && anio != null && idProvincia != null && idMotivoConsumo != null) {
                List<TO_ConsumosExtras> lista = delegateGerencial.buscarConsumosExtras(mes, anio, idProvincia, idMotivoConsumo);
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("B&Uacute;SQUEDA EXITOSA. REVISE LOS CONSUMOS EXTRAS PARA EL PERIODO " + String.format("%02d", mes) + "-" + anio);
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

    @RequestMapping(value = "guardarConsumosExtras.htm")
    public @ResponseBody
    String guardarConsumosExtras(
            @RequestParam(required = false, defaultValue = "") Integer mes,
            @RequestParam(required = false, defaultValue = "") Integer anio,
            @RequestParam(required = false, defaultValue = "") Integer idProvincia,
            @RequestParam(required = false, defaultValue = "") String idMotivoConsumo,
            @RequestParam(required = false, defaultValue = "") String lConsumosExtras) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            if (mes != null && anio != null && idProvincia != null && idMotivoConsumo != null && lConsumosExtras != null) {
                JSONArray listaConsumos = JSONArray.fromObject(lConsumosExtras);
                List<TO_ConsumosExtras> lista = getConsumosExtras(listaConsumos);
                delegateGerencial.registrarConsumosExtras(mes, anio, idProvincia, idMotivoConsumo, lista);
                rpta.setMensaje("SE REGISTR&Oacute; SATISFACTORIAMENTE LOS CONSUMOS DEL PERÍODO " + String.format("%02d", mes) + "-" + anio);
                rpta.setId(TO_Respuesta.EXITO);
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE HA RECONOCIDO LOS DATOS ENVIADOS");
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

    private List<TO_ConsumosExtras> getConsumosExtras(JSONArray listConsumos) {
        List<TO_ConsumosExtras> lista = new ArrayList<TO_ConsumosExtras>();
        TO_ConsumosExtras consumo;
        for (Object jobj : listConsumos) {
            consumo = (TO_ConsumosExtras) JSONObject.toBean(JSONObject.fromObject(jobj.toString(), JSON_Util.getJsonConfigMayus()), TO_ConsumosExtras.class);
            lista.add(consumo);
        }
        return lista;
    }

    public String obtenerTO_IngresosDiariosMetasPorZonales(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Integer anio = Util_Request.getInt(request, "anio");
            Integer mes = Util_Request.getInt(request, "mes");
            if (anio == null) {
                throw new Exception("AÑO INGRESADO NO PUEDE SER VACÍO");
            }
            if (mes == null) {
                throw new Exception("MES INGRESADO NO PUEDE SER VACÍO");
            }
            TO_IngresosDiariosMetasPorZonales tO_IngresosDiariosMetasPorZonales = this.delegateGerencial.obtenerTO_IngresosDiariosMetasPorZonales(anio, mes);
            respuesta.setData(JSONSerializer.toJSON(tO_IngresosDiariosMetasPorZonales).toString());
            respuesta.setMensaje("INFORMACIÓN ENCONTRADA");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("obtenerTO_IngresosDiariosMetasPorZonales.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    public String obternerIngresosDiariosPorZonalDiaAnterior() {
        List<TableBeanBinding_IngresosDiariosPorZonal> listaIngresosDiariosPorZonalDiaAnterior = new ArrayList<TableBeanBinding_IngresosDiariosPorZonal>();
        try {
            listaIngresosDiariosPorZonalDiaAnterior = delegateGerencial.obternerIngresosDiariosPorZonalDiaAnterior();
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(listaIngresosDiariosPorZonalDiaAnterior).toString();
    }
}
