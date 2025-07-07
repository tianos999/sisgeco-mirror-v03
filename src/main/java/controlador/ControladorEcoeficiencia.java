/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import comercial.entity.TbFichaEcoeficienciaEdicionAutorizada;
import comercial.entity.TbFichaEcoeficienciaPeriodo;
import ecoeficiencia.delegate.DelegateEcoeficiencia;
import exceptions.ExceptionComercial;
import helper.Util_Request;
import helper.Utiles_Varios;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import to.TO_DetalleFichaEcoeficiencia;
import to.TO_FichaEcoeficiencia;
import to.TO_Respuesta;

/**
 *
 * @author jacos
 */
@Controller
@RequestMapping("/seguridadComercial")
public class ControladorEcoeficiencia {

    private static final Logger verlog = LoggerFactory.getLogger(ControladorEcoeficiencia.class);
    private DelegateEcoeficiencia delegateEcoeficiencia;

    public ControladorEcoeficiencia() {
    }

    public DelegateEcoeficiencia getDelegateEcoeficiencia() {
        return delegateEcoeficiencia;
    }

    public void setDelegateEcoeficiencia(DelegateEcoeficiencia delegateEcoeficiencia) {
        this.delegateEcoeficiencia = delegateEcoeficiencia;
    }

    @RequestMapping(value = "registrarFichaEcoeficiencia.htm")
    public @ResponseBody
    String registrarFichaEcoeficiencia(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Integer mes = Util_Request.getInt(request, "mes");
            Integer anio = Util_Request.getInt(request, "anio");
            String idUsuarioEcoeficiencia = Util_Request.getString(request, "usuario");
            String dniResponsable = Util_Request.getString(request, "dniResponsable");
            String nombreResponsable = Util_Request.getString(request, "nombreResponsable");
            String detalleFichaEcoeficiencia = Util_Request.getString(request, "ficha");
            Boolean isUpdate = Util_Request.getBoolean(request, "isUpdate");
            JSONArray jsonDetalleFichaEcoeficiencia = JSONArray.fromObject(detalleFichaEcoeficiencia);
            List<TO_DetalleFichaEcoeficiencia> listaTO_DetalleFichaEcoeficiencia = new ArrayList<TO_DetalleFichaEcoeficiencia>();
            for (int i = 0; i < jsonDetalleFichaEcoeficiencia.size(); i++) {
                JSONObject jsonDataFichaEcoeficiencia = jsonDetalleFichaEcoeficiencia.getJSONObject(i);
                TO_DetalleFichaEcoeficiencia tO_DetalleFichaEcoeficiencia = new TO_DetalleFichaEcoeficiencia();
                if (jsonDataFichaEcoeficiencia.getString("idIndicadorT") != null && !jsonDataFichaEcoeficiencia.getString("idIndicadorT").isEmpty()) {
                    tO_DetalleFichaEcoeficiencia.setIdIndicadorT(jsonDataFichaEcoeficiencia.getString("idIndicadorT"));
                }
                if (jsonDataFichaEcoeficiencia.getString("txtCostoTotal") != null && !jsonDataFichaEcoeficiencia.getString("txtCostoTotal").isEmpty()) {
                    tO_DetalleFichaEcoeficiencia.setCostoTotal(new BigDecimal(jsonDataFichaEcoeficiencia.getString("txtCostoTotal")));
                }
                if (jsonDataFichaEcoeficiencia.getString("costo") != null && !jsonDataFichaEcoeficiencia.getString("costo").isEmpty()) {
                    tO_DetalleFichaEcoeficiencia.setCosto(new BigDecimal(jsonDataFichaEcoeficiencia.getString("costo")));
                }
                if (jsonDataFichaEcoeficiencia.getString("flujoEcoeficiencia") != null && !jsonDataFichaEcoeficiencia.getString("flujoEcoeficiencia").isEmpty()) {
                    tO_DetalleFichaEcoeficiencia.setFlujoEcoeficiencia(jsonDataFichaEcoeficiencia.getString("flujoEcoeficiencia"));
                } //para registro
                if (jsonDataFichaEcoeficiencia.getString("cumplimiento") != null && !jsonDataFichaEcoeficiencia.getString("cumplimiento").isEmpty()) {
                    tO_DetalleFichaEcoeficiencia.setCumplimiento(jsonDataFichaEcoeficiencia.getBoolean("cumplimiento"));
                    if (tO_DetalleFichaEcoeficiencia.getCumplimiento() && !isUpdate) {
                        if (jsonDataFichaEcoeficiencia.getString("archivo") != null && !jsonDataFichaEcoeficiencia.getString("archivo").isEmpty() && !isUpdate) {
                            JSONObject jsonArchivo = JSONObject.fromObject(jsonDataFichaEcoeficiencia.getString("archivo"));
                            String archivoBase64Aux = jsonArchivo.getString("archivoBase64");
                            String nombreArchivo = jsonArchivo.getString("nombreArchivo");
                            String extension = jsonArchivo.getString("extension");
                            String contentType = jsonArchivo.getString("contentType");
                            tO_DetalleFichaEcoeficiencia.setMultiPartFile(Utiles_Varios.obteniendoMultipartFile(archivoBase64Aux, nombreArchivo, extension, contentType));
                        }
                    }
                }
                if (isUpdate) {
                    Boolean flagModificoArchivo = Boolean.parseBoolean(jsonDataFichaEcoeficiencia.getString("flagModificoArchivo"));
                    String rutaArchivo = jsonDataFichaEcoeficiencia.getString("rutaArchivo");
                    if (jsonDataFichaEcoeficiencia.getString("cumplimiento") != null && !jsonDataFichaEcoeficiencia.getString("cumplimiento").isEmpty()) {
                        tO_DetalleFichaEcoeficiencia.setCumplimiento(jsonDataFichaEcoeficiencia.getBoolean("cumplimiento"));
                        if (tO_DetalleFichaEcoeficiencia.getCumplimiento()) {
                            tO_DetalleFichaEcoeficiencia.setFlagModificoArchivo(flagModificoArchivo);
                            tO_DetalleFichaEcoeficiencia.setRutaArchivo(rutaArchivo);
                            if (jsonDataFichaEcoeficiencia.getString("archivo") != null && !jsonDataFichaEcoeficiencia.getString("archivo").isEmpty() && flagModificoArchivo) {
                                JSONObject jsonArchivo = JSONObject.fromObject(jsonDataFichaEcoeficiencia.getString("archivo"));
                                String archivoBase64Aux = jsonArchivo.getString("archivoBase64");
                                String nombreArchivo = jsonArchivo.getString("nombreArchivo");
                                String extension = jsonArchivo.getString("extension");
                                String contentType = jsonArchivo.getString("contentType");
                                tO_DetalleFichaEcoeficiencia.setMultiPartFile(Utiles_Varios.obteniendoMultipartFile(archivoBase64Aux, nombreArchivo, extension, contentType));
                            }
                        } else {
                            tO_DetalleFichaEcoeficiencia.setFlagModificoArchivo(false);
                            tO_DetalleFichaEcoeficiencia.setRutaArchivo("");
                        }
                    }
                    tO_DetalleFichaEcoeficiencia.setIdCorrFichaEcoeficienciaDetalle(jsonDataFichaEcoeficiencia.getLong("idCorrDetalleFicha"));

                }

                listaTO_DetalleFichaEcoeficiencia.add(tO_DetalleFichaEcoeficiencia);
            }
            String mensajeMostrar = "";
            if (isUpdate) {
                mensajeMostrar = this.delegateEcoeficiencia.actualizarFichaEcoeficiencia(anio, mes, idUsuarioEcoeficiencia, dniResponsable, nombreResponsable, listaTO_DetalleFichaEcoeficiencia);
            } else {
                mensajeMostrar = this.delegateEcoeficiencia.registrarFichaEcoeficiencia(anio, mes, idUsuarioEcoeficiencia, dniResponsable, nombreResponsable, listaTO_DetalleFichaEcoeficiencia);
            }
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje(mensajeMostrar);

        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("" + ec.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("registrarFichaEcoeficiencia.htm --------", e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "imprimirFichaEcoeficiencia.htm")
    public @ResponseBody
    String imprimirFichaEcoeficiencia(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) throws Exception {
        Integer numFicha = Util_Request.getInt(request, "idCorrFichaEcoeficiencia");
        String formato = Util_Request.getString(request, "format");
        String mensaje = "";
        Map parametros = new HashMap();
        try {
            parametros.put("id_corr_ficha_ecoeficiencia", numFicha);
            parametros.put("formato", formato);
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        } catch (Exception ex) {
            verlog.warn("GenerarUsuariosUnd.htm", ex);
        }
        visualizarReporteWeb(formato, parametros, "Rep_Eco_FichaEcoeficiencia", request, response, "FICHA ECOEFICIENCIA");
        return "#";
    }

    @RequestMapping(value = "buscarFichaEcoeficienciaParaRegistroOEdicion.htm")
    public @ResponseBody
    String buscarFichaEcoeficienciaParaRegistroOEdicion(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            String idUsuarioEcoeficiencia = Util_Request.getString(request, "idUsuarioEcoeficiencia");
            Boolean isEdicionFicha = Util_Request.getBoolean(request, "isEdicionFicha");
            TO_FichaEcoeficiencia to_FichaEcoeficiencia = this.delegateEcoeficiencia.buscarFichaEcoeficienciaParaRegistroOEdicion(anio, mes, idUsuarioEcoeficiencia, isEdicionFicha);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje(to_FichaEcoeficiencia != null ? "FICHA DE ECOEFICIENCIA ENCONTRADA" : "INGRESE LOS DATOS");
            rpta.setData(JSONSerializer.toJSON(to_FichaEcoeficiencia).toString());
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("------------------buscarFichaEcoeficienciaParaRegistroOEdicion.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
            rpta.setData("");
            verlog.warn("buscarFichaEcoeficienciaParaRegistroOEdicion.htm", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarDuplicadoEcoeficiencia.htm")
    public @ResponseBody
    String buscarFichaEcoeficiencia(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            String[] parametros = Util_Request.getString(request, "numDuplicado").split("-");
            String numDuplicado = parametros[0];
            int opcionDuplicado = Util_Request.getInt(request, "opcionDuplicado");
            switch (opcionDuplicado) {
                case 1: {
                    TO_FichaEcoeficiencia to_FichaEcoeficiencia = this.delegateEcoeficiencia.buscarFichaEcoeficienciaTO(Long.parseLong(numDuplicado));
                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setMensaje("FICHA DE ECOEFICIENCIA ENCONTRADA");
                    rpta.setData(JSONSerializer.toJSON(to_FichaEcoeficiencia).toString());
                    break;
                }
            }
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("------------------buscarDuplicadoEcoeficiencia.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
            rpta.setData("");
            verlog.warn("buscarDuplicadoEcoeficiencia.htm", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarAutorizacionFichaEcoeficencia.htm")
    public @ResponseBody
    String buscarAutorizacionFichaEcoeficencia(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long idCorrFichaEcoefiencia = Util_Request.getLong(request, "id_corr_ficha_ecoeficiencia");
            TO_FichaEcoeficiencia ficha = this.delegateEcoeficiencia.buscarAutorizacionFichaEcoeficencia(idCorrFichaEcoefiencia);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("AUTORICE LA EDICIÓN DE LA FICHA ECOEFICIENCIA Nro " + idCorrFichaEcoefiencia);
            respuesta.setData(JSONSerializer.toJSON(ficha).toString());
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

    @RequestMapping(value = "autorizarEdicionFichaEcoeficiencia.htm")
    public @ResponseBody
    String autorizarEdicionFichaEcoeficiencia(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Integer idCorrFichaEcoefiencia = Util_Request.getInt(request, "id_corr_ficha_ecoeficiencia");
            String observacionAutorizacion = Util_Request.getString(request, "observacion_autorizacion");
            this.delegateEcoeficiencia.autorizarEdicionFichaEcoeficiencia(idCorrFichaEcoefiencia, observacionAutorizacion);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE AUTORIZÓ LA EDICIÓN DE LA FICHA ECOEFICIENCIA Nro " + idCorrFichaEcoefiencia);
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

    @RequestMapping(value = "obtenerPeriodosEcoeficiencia.htm")
    public @ResponseBody
    String obtenerPeriodosEcoeficiencia(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            List<TbFichaEcoeficienciaPeriodo> fichaEcoPeriodo = this.delegateEcoeficiencia.obtenerPeriodosEcoeficiencia();
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("PERIODOS ECOEFICIENCIA CARGADOS");
            rpta.setData(JSONSerializer.toJSON(fichaEcoPeriodo).toString());
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("obtenerPeriodosEcoeficiencia.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);

        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "registrarCierrePeriodoEcoeficiencia.htm")
    public @ResponseBody
    String registrarCierrePeriodoEcoeficiencia(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Integer idCorrPeriodoEcoefiencia = Util_Request.getInt(request, "id_corr_ficha_ecoeficiencia");
            String mensaje = this.delegateEcoeficiencia.registrarCierrePeriodoEcoeficiencia(idCorrPeriodoEcoefiencia);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje(mensaje);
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

    @RequestMapping(value = "verificarEdicionFichaEcoeficiencia.htm")
    public @ResponseBody
    String verificarEdicionFichaEcoeficiencia(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            String idUsuarioEcoeficiencia = Util_Request.getString(request, "idUsuarioEcoeficiencia");
            Boolean edicionUsada = this.delegateEcoeficiencia.verificarEdicionFichaEcoeficiencia(anio, mes, idUsuarioEcoeficiencia);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("ACTUALICE LOS DATOS DE LA FICHA");
            respuesta.setData(edicionUsada.toString());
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

    @RequestMapping(value = "GenerarReporteEcoeficiencia.htm")
    public @ResponseBody
    String GenerarReporteEcoeficiencia(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) throws ParseException, Exception {
        String parametros_request = Util_Request.getString(req, "parametros");
        JSONArray array_parametros = JSONArray.fromObject(parametros_request);
        Map parametros = Utiles_Varios.obtenerParametrosRequestFromArrayJSON(array_parametros);
        String format = Util_Request.getString(req, "format");
        parametros.put("flag_excel", format.equals("xls"));
        if (format.equals("xls")) {
            parametros.put("flag_excel", true);
        } else if (format.equals("pdf")) {
            parametros.put("flag_excel", false);
        }

        try {
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        } catch (Exception ex) {
            verlog.warn("GenerarReporteEcoeficiencia.htm", ex);
        }
        int nro_rep = Util_Request.getInt(req, "nro_rep");
        switch (nro_rep) {
            case 1:
                visualizarReporteWeb(format, parametros, "Rep_Eco_IndicadoresEcoeficiencia", req, res, "INDICADORES DE ECOEFICIENCIA");
                break;
            case 2:
                visualizarReporteWeb(format, parametros, "Rep_Eco_fichasEcoeficiencia", req, res, "FICHAS DE ECOEFICIENCIA");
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
            JasperPrint jasperPrint = delegateEcoeficiencia.generarReporte(reporte, params);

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
            }
            if (exporter != null) {
                exporter.exportReport();
            }
        } catch (Exception ex) {
            verlog.warn("GenerarReporteEcoeficiencia, generarReporteWeb()", ex);
        }
    }
}
