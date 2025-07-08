/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import controlador.remoting.ControladorSOA;
import controlmedidores.delegate.GestionDelegate;
import exceptions.ExceptionComercial;
import gisteco.delegate.DelegateGisteco;
import helper.Fecha;
import helper.Util_Request;
import helper.Utiles_Varios;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.ParseException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import net.sf.jasperreports.engine.JRExporter;
import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.export.ooxml.JRDocxExporter;
import net.sf.json.JSONArray;
import net.sf.json.JSONSerializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import pojo.DatosPerdidaOperacionalDespachoCisternaHidrojetNoMonetario;
import pojo.DatosPerdidaOperacionalPurgas;
import to.TO_Respuesta;

/**
 *
 * @author LuisGabriel
 */
@Controller
@RequestMapping("/seguridadComercial")
public class ControladorGisteco {

    private GestionDelegate delegateCM;

    private DelegateGisteco delegateGis;

    private static Logger verlog = LoggerFactory.getLogger(ControladorGisteco.class);

    public GestionDelegate getDelegateCM() {
        return delegateCM;
    }

    public void setDelegateCM(GestionDelegate delegateCM) {
        this.delegateCM = delegateCM;
    }

    public DelegateGisteco getDelegateGis() {
        return delegateGis;
    }

    public void setDelegateGis(DelegateGisteco delegateGis) {
        this.delegateGis = delegateGis;
    }

    @PostConstruct
    public void localizarControladorGisteco() {
        ControladorSOA.setMiControladorGisteco(this);
    }

    public byte[] getReporteGisParalizacionPorZonal(HttpServletRequest req) throws ParseException {
        Date fechaInicio = Util_Request.getDate(req, "fechaInicio");
        Date fechaFin = Util_Request.getDate(req, "fechaFin");
        byte[] resp = null;
        Map parametros = new HashMap();
        try {
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            parametros.put("fecha_inicio", fechaInicio);
            parametros.put("fecha_fin", fechaFin);
            JasperPrint jasperPrint = null;
            jasperPrint = delegateCM.generarReporte("Rep_Gis_Paralizacion_por_zonal.jasper", parametros);

            resp = JasperExportManager.exportReportToPdf(jasperPrint);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
        return resp;
    }

    public byte[] getReporteGisParalizacionPorTipoFuente(HttpServletRequest req) throws ParseException {
        Date fechaInicio = Util_Request.getDate(req, "fechaInicio");
        Date fechaFin = Util_Request.getDate(req, "fechaFin");
        Integer idTipoIncidencia = Util_Request.getInt(req, "idTipoIncidencia");
        byte[] resp = null;
        Map parametros = new HashMap();
        try {
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            parametros.put("fecha_inicio", fechaInicio);
            parametros.put("fecha_fin", fechaFin);
            parametros.put("id_tipo_incidencia", idTipoIncidencia);
            JasperPrint jasperPrint = null;
            jasperPrint = delegateCM.generarReporte("Rep_Gis_Paralizacion_por_tipo_de_fuente.jasper", parametros);

            resp = JasperExportManager.exportReportToPdf(jasperPrint);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
        return resp;
    }

    public byte[] getReporteGisMotivosParalizaciones(HttpServletRequest req) throws ParseException {
        Date fechaInicio = Util_Request.getDate(req, "fechaInicio");
        Date fechaFin = Util_Request.getDate(req, "fechaFin");
        Integer idZonal = Util_Request.getInt(req, "idZonal");
        byte[] resp = null;
        Map parametros = new HashMap();
        try {
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            parametros.put("fecha_inicio", fechaInicio);
            parametros.put("fecha_fin", fechaFin);
            parametros.put("id_zonal", idZonal);
            JasperPrint jasperPrint = null;
            jasperPrint = delegateCM.generarReporte("Rep_Gis_Motivos_Comunes_Paralizacion.jasper", parametros);

            resp = JasperExportManager.exportReportToPdf(jasperPrint);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
        return resp;
    }

    @RequestMapping(value = "registrarCalculoPurga.htm")
    public @ResponseBody
    String registrarCalculoPurga(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");
            Integer periodo = Util_Request.getInt(request, "periodo");
            Date fecha = Util_Request.getDate(request, "fecha");
            String direccion = Util_Request.getString(request, "direccion");
            Integer tipoTrabajo = Util_Request.getInt(request, "tipoTrabajo");
            String latitud = Util_Request.getString(request, "latitud");
            String longitud = Util_Request.getString(request, "longitud");
            double diametroOrificio = Util_Request.getDouble(request, "diametroOrificio");
            double presion = Util_Request.getDouble(request, "presion");
            String horaInicio = Util_Request.getString(request, "horaInicio");
            String horaFin = Util_Request.getString(request, "horaFin");
            double tiempoPurga = Util_Request.getDouble(request, "tiempoPurga");
            double caudal = Util_Request.getDouble(request, "caudal");
            double volumen = Util_Request.getDouble(request, "volumen");
            String observacion = Util_Request.getString(request, "observacion");
            DatosPerdidaOperacionalPurgas pdp = new DatosPerdidaOperacionalPurgas();
            pdp.setIdProvincia(idProvincia);
            pdp.setIdDistrito(idDistrito);
            pdp.setPeriodo(periodo);
            pdp.setFecha(fecha);
            pdp.setDireccion(direccion.toUpperCase());
            pdp.setTipoTrabajo(tipoTrabajo);
            pdp.setLatitud(new BigDecimal(latitud));
            pdp.setLongitud(new BigDecimal(longitud));
            pdp.setDiametroOrificio(diametroOrificio);
            pdp.setPresion(presion);
            pdp.setHoraInicio(horaInicio);
            pdp.setHoraFin(horaFin);
            pdp.setTiempoPurga(tiempoPurga);
            pdp.setCaudal(caudal);
            pdp.setVolumen(volumen);
            pdp.setObservacion(observacion);
            String respuesta = this.delegateGis.registrarCalculoPurga(pdp);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje(respuesta);
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("" + ec.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("registrarCalculoPurga.htm --------", e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "registrarDespachoCisternaHidrojetNoMonetario.htm")
    public @ResponseBody
    String registrarDespachoCisternaHidrojetNoMonetario(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");
            Integer periodo = Util_Request.getInt(request, "periodo");
            Date fecha = Util_Request.getDate(request, "fecha");
            Integer tipoVehiculo=Util_Request.getInt(request, "tipoVehiculo");
            String placaVehiculo = Util_Request.getString(request, "placaVehiculo");
            double capacidadAlmacenamiento = Util_Request.getDouble(request, "capacidadAlmacenamiento");
            String surtidor = Util_Request.getString(request, "surtidor");
            String destino = Util_Request.getString(request, "destino");
            double lecturaInicial = Util_Request.getDouble(request, "lecturaInicial");
            double lecturaFinal = Util_Request.getDouble(request, "lecturaFinal");
            double volumenDespachado = Util_Request.getDouble(request, "volumenDespachado");
            String observacion = Util_Request.getString(request, "observacion");
            DatosPerdidaOperacionalDespachoCisternaHidrojetNoMonetario pdodcnm = new DatosPerdidaOperacionalDespachoCisternaHidrojetNoMonetario();
            pdodcnm.setIdProvincia(idProvincia);
            pdodcnm.setIdDistrito(idDistrito);
            pdodcnm.setPeriodo(periodo);
            pdodcnm.setFecha(fecha);
            pdodcnm.setIdTipoVehiculo(tipoVehiculo);
            pdodcnm.setPlacaVehiculo(placaVehiculo);
            pdodcnm.setCapacidadAlmacenamiento(capacidadAlmacenamiento);
            pdodcnm.setSurtidor(surtidor.toUpperCase());
            pdodcnm.setDestino(destino.toUpperCase());
            pdodcnm.setLecturaInicial(lecturaInicial);
            pdodcnm.setLecturaFinal(lecturaFinal);
            pdodcnm.setVolumenDespachado(volumenDespachado);
            pdodcnm.setObservacion(observacion.toUpperCase());
            String respuesta = this.delegateGis.registrarDespachoCisternaHidrojetNoMonetario(pdodcnm);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje(respuesta);
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("" + ec.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("registrarDespachoCisternaNoMonetario.htm --------", e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "GenerarReporteGIS.htm")
    public @ResponseBody
    String GenerarReporteGIS(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) throws ParseException, Exception {
//        System.out.println("*****: "+req.getParameter("nro_rep"));
        int nro_rep = Util_Request.getInt(req, "nro_rep");
        String parametros_request = Util_Request.getString(req, "parametros");
        JSONArray array_parametros = JSONArray.fromObject(parametros_request);
        Map parametros = Utiles_Varios.obtenerParametrosRequestFromArrayJSON(array_parametros);
        String format = Util_Request.getString(req, "format");
        if (format.equals("xls")) {
            parametros.put("flag_excel", true);
        } else if (format.equals("pdf")) {
            parametros.put("flag_excel", false);
        }
        try {
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        } catch (Exception ex) {
            verlog.warn("GenerarReporteGIS.htm", ex);
        }
        switch (nro_rep) {
            case 1:
                visualizarReporteWeb(format, parametros, "Rep_Gis_Perdidas_operacionales_purgas", req, res, "PERDIDAS OPERACIONALES PURGAS");
                break;
            case 2:
                visualizarReporteWeb(format, parametros, "Rep_Gis_Perdidas_operacionales_despacho_cist_no_monetarias", req, res, "DESPACHO DE CISTERNAS NO MONERARIAS");
                break;
        }
        return "#";
    }

    public void visualizarReporteWeb(String tipo_archivo, Map parametros, String nomReporte, HttpServletRequest req, HttpServletResponse res, String fileName) {
        try {
            String name = (fileName != null && fileName != "") ? fileName : "reporte";
            this.generarReporteWeb(tipo_archivo, parametros, nomReporte + ".jasper", req, res, name);

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void visualizarReporteWebPorTipoDoc(String tipo, Map parametros, String nomReporte, HttpServletRequest req, HttpServletResponse res, String fileName) {
        try {
            String name = (fileName != null && fileName != "") ? fileName : "reporte";
            this.generarReporteWeb(tipo, parametros, nomReporte + ".jasper", req, res, name);
        } catch (Exception ex) {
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
            verlog.warn("GenerarReporteGIS, generarReporteWeb()", ex);
        }
    }

}
