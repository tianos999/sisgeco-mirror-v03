/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import calidad.business.CalidadBusiness;
import calidad.dao.CalidadDAO;
import catastro.delegate.DelegateCatastro;
import comercial.entity.TbCategoria;
import comercial.entity.TbControlCalidadParametros;
import comercial.entity.TbControlCalidadProgramacionAnual;
import comercial.entity.TbControlCalidadPuntos;
import comercial.entity.TbDistrito;
import comercial.entity.TbSuministro;
import controlmedidores.delegate.GestionDelegate;
import exceptions.ExceptionAdministrarSuministro;
import exceptions.ExceptionComercial;
import helper.Fecha;
import helper.Util_Request;
import helper.Utiles_Convert_Entidad_TO;
import helper.Utiles_Varios;
import java.math.BigDecimal;
import java.text.ParseException;
import jakarta.servlet.http.HttpServletRequest;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import servicio.ServicioListas;
import to.TO_Respuesta;
import java.util.Date;
import java.util.List;
import java.util.Map;
import jakarta.servlet.http.HttpServletResponse;
import net.sf.jasperreports.engine.JRExporter;
import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import seguridad.servicios.ServicioUsuario;
import to.TO_ObjetoTipo;

/**
 *
 * @author Luis Gabriel
 */
@Controller
@RequestMapping("/seguridadComercial")
public class ControladorCalidad {

    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private CalidadDAO calidadDAO;
    @Autowired
    private ServicioListas servicioListas;
    private static Logger verlog = LoggerFactory.getLogger(ControladorCalidad.class);
    @Autowired
    private GestionDelegate delegateCM;
    @Autowired
    private CalidadBusiness calidadBusiness;
    @Autowired
    private DelegateCatastro delegateCatastro;

    public ControladorCalidad() {
        String s = "";
    }

    @RequestMapping(value = "guardarParametroControlCalidad.htm")
    public @ResponseBody
    String guardarParametroControlCalidad(ModelMap model, HttpServletRequest request) {
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long codigoParametro = Util_Request.getLong(request, "codigoParametro");
            String descripcion = Util_Request.getString(request, "descripcion");
            String unidad = Util_Request.getString(request, "unidad");
            Integer idAnalisis = Util_Request.getInt(request, "idAnalisis");
            BigDecimal lmp = Util_Request.getBigDecimal(request, "lmp");
            BigDecimal ecaA1 = Util_Request.getBigDecimal(request, "ecaA1");
            BigDecimal ecaA2 = Util_Request.getBigDecimal(request, "ecaA2");
            String codigoSunass = Util_Request.getString(request, "codigoSunass");
            String codigoMinsa = Util_Request.getString(request, "codigoMinsa");
            Integer frecuenciaDefecto = Util_Request.getInt(request, "frecuenciaDefecto");
            boolean isUpdate = Util_Request.getBoolean(request, "isUpdate");

            TbControlCalidadParametros tbControlCalidadParametros = null;

            if (isUpdate) {
                tbControlCalidadParametros = calidadDAO.buscarControlCalidadParametrosByCodigoParametro(codigoParametro);
                if (tbControlCalidadParametros == null) {
                    msg = "PARAMETRO NO SE ENCUENTRA REGISTRADO";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.FRACASO);
                } else {
                    tbControlCalidadParametros.setDescripcion(descripcion);
                    tbControlCalidadParametros.setUnidad(unidad);
                    tbControlCalidadParametros.setIdAnalisis(idAnalisis);
                    tbControlCalidadParametros.setLmp(lmp);
                    tbControlCalidadParametros.setEcaA1(ecaA1);
                    tbControlCalidadParametros.setEcaA2(ecaA2);
                    tbControlCalidadParametros.setCodigoSunass(codigoSunass);
                    tbControlCalidadParametros.setCodigoMinsa(codigoMinsa);
                    tbControlCalidadParametros.setFrecuenciaDefecto(calidadDAO.obtenerNumeroDeDias(frecuenciaDefecto));
                    calidadDAO.actualizarControlCalidadParametros(tbControlCalidadParametros);
                    msg = "SE GUARD&Oacute; SATISFACTORIAMENTE";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.EXITO);
                }
            } else {
                //tbControlCalidadParametros = calidadDAO.buscarControlCalidadParametrosByCodigoParametro(codigoParametro);
//                if (tbControlCalidadParametros == null) {
                tbControlCalidadParametros = new TbControlCalidadParametros();
                tbControlCalidadParametros.setDescripcion(descripcion);
                tbControlCalidadParametros.setUnidad(unidad);
                tbControlCalidadParametros.setIdAnalisis(idAnalisis);
                tbControlCalidadParametros.setLmp(lmp);
                tbControlCalidadParametros.setCodigoSunass(codigoSunass);
                tbControlCalidadParametros.setFrecuenciaDefecto(calidadDAO.obtenerNumeroDeDias(frecuenciaDefecto));
                calidadDAO.crearControlCalidadParametros(tbControlCalidadParametros);
                msg = "SE GUARD&Oacute; SATISFACTORIAMENTE";
                respuesta.setMensaje(msg);
                respuesta.setId(TO_Respuesta.EXITO);
//                } else {
//                    msg = "EL PARA;METRO " + codigoParametro + " YA SE ENCUENTRA REGISTRADO";
//                    respuesta.setMensaje(msg);
//                    respuesta.setId(TO_Respuesta.FRACASO);
//                }

            }
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "guardarPuntoControlCalidad.htm")
    public @ResponseBody
    String guardarPuntoControlCalidad(ModelMap model, HttpServletRequest request) {
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        Fecha fecha_actual = new Fecha();
        try {
            String idCodigoPunto = Util_Request.getString(request, "idCodigoPunto");
            String idCategoriaPuntoT = Util_Request.getString(request, "idCategoriaPuntoT");
            Integer idZonal;
            Integer idLocalidad;
//            Integer idZonal = Util_Request.getInt(request, "idZonal");
//            Integer idLocalidad = Util_Request.getInt(request, "idLocalidad");
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");
            Long numSectorComercial = Util_Request.getLong(request, "numSectorComercial");
            Long numSectorAgua = Util_Request.getLong(request, "numSectorAgua");
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            String descripcion = Util_Request.getString(request, "descripcion");
            String direccion = Util_Request.getString(request, "direccion");
            String codigoSiccal = Util_Request.getString(request, "codigoSiccal");
            String codigoSunass = Util_Request.getString(request, "codigoSunass");

            boolean isUpdate = Util_Request.getBoolean(request, "isUpdate");

            TbControlCalidadPuntos tbControlCalidadPuntos = null;

            if (isUpdate) {
                tbControlCalidadPuntos = calidadDAO.buscarControlCalidadPuntosByIdCodigoPunto(idCodigoPunto);
                if (tbControlCalidadPuntos == null) {
                    msg = "PUNTO NO SE ENCUENTRA REGISTRADO";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.FRACASO);
                } else {
                    tbControlCalidadPuntos.setIdCategoriaPuntoT(idCategoriaPuntoT);
                    tbControlCalidadPuntos.setIdProvincia(idProvincia);
                    tbControlCalidadPuntos.setIdDistrito(idDistrito);
                    TbDistrito tbDistrito = servicioListas.buscarDistrito(idProvincia, idDistrito);
                    idZonal = Integer.parseInt(tbDistrito.getIdCorrZonal().toString());
                    idLocalidad = Integer.parseInt(tbDistrito.getIdCorrLocalidad().toString());
                    tbControlCalidadPuntos.setIdZonal(idZonal);
                    tbControlCalidadPuntos.setIdLocalidad(idLocalidad);
                    tbControlCalidadPuntos.setNumSectorComercial(numSectorComercial);
                    tbControlCalidadPuntos.setNumSectorAgua(numSectorAgua);
                    tbControlCalidadPuntos.setNumInscripcion(numInscripcion);
                    tbControlCalidadPuntos.setDescripcion(descripcion);
                    tbControlCalidadPuntos.setDireccion(direccion);
                    tbControlCalidadPuntos.setCodigoSiccal(codigoSiccal);
                    tbControlCalidadPuntos.setCodigoSunass(codigoSunass);
                    tbControlCalidadPuntos.setFechaRegistro(fecha_actual.getDate());
                    tbControlCalidadPuntos.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                    tbControlCalidadPuntos.setNombreUsuarioRegistro(servicioUsuario.getUsuarioLogueado());
                    calidadDAO.actualizarControlCalidadPuntos(tbControlCalidadPuntos);
                    msg = "SE GUARD&Oacute; SATISFACTORIAMENTE";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.EXITO);
                }
            } else {
                tbControlCalidadPuntos = calidadDAO.buscarControlCalidadPuntosByIdCodigoPunto(idCodigoPunto);
                if (tbControlCalidadPuntos == null) {
                    tbControlCalidadPuntos = new TbControlCalidadPuntos();
                    tbControlCalidadPuntos.setIdCodigoPunto(idCodigoPunto);
                    tbControlCalidadPuntos.setIdCategoriaPuntoT(idCategoriaPuntoT);
                    tbControlCalidadPuntos.setIdProvincia(idProvincia);
                    tbControlCalidadPuntos.setIdDistrito(idDistrito);
                    TbDistrito tbDistrito = servicioListas.buscarDistrito(idProvincia, idDistrito);
                    idZonal = Integer.parseInt(tbDistrito.getIdCorrZonal().toString());
                    idLocalidad = Integer.parseInt(tbDistrito.getIdCorrLocalidad().toString());
                    tbControlCalidadPuntos.setIdZonal(idZonal);
                    tbControlCalidadPuntos.setIdLocalidad(idLocalidad);
                    tbControlCalidadPuntos.setNumSectorComercial(numSectorComercial);
                    tbControlCalidadPuntos.setNumSectorAgua(numSectorAgua);
                    tbControlCalidadPuntos.setNumInscripcion(numInscripcion);
                    tbControlCalidadPuntos.setDescripcion(descripcion);
                    tbControlCalidadPuntos.setDireccion(direccion);
                    tbControlCalidadPuntos.setCodigoSiccal(codigoSiccal);
                    tbControlCalidadPuntos.setCodigoSunass(codigoSunass);
                    tbControlCalidadPuntos.setFechaRegistro(fecha_actual.getDate());
                    tbControlCalidadPuntos.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                    tbControlCalidadPuntos.setNombreUsuarioRegistro(servicioUsuario.getUsuarioLogueado());

                    calidadDAO.crearControlCalidadPuntos(tbControlCalidadPuntos);
                    msg = "SE GUARD&Oacute; SATISFACTORIAMENTE";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.EXITO);
                } else {
                    msg = "EL PUNTO " + idCodigoPunto + " YA SE ENCUENTRA REGISTRADO";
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

    @RequestMapping(value = "guardarProgramaControlCalidad.htm")
    public @ResponseBody
    String guardarProgramaControlCalidad(ModelMap model, HttpServletRequest request) {
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");
            String idPunto = Util_Request.getString(request, "idPunto");
            String parametros = Util_Request.getString(request, "parametros");
            respuesta = calidadDAO.guardarProgramaControlCalidad(idProvincia, idDistrito, idPunto, parametros);

        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "guardarDatosInspeccionProgramaControlCalidad.htm")
    public @ResponseBody
    String guardarDatosInspeccionProgramaControlCalidad(ModelMap model, HttpServletRequest request) {
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        Fecha fecha_actual = new Fecha();
        boolean error = false;
        try {
            String idPunto = Util_Request.getString(request, "idPunto");
            String fechaProgramacion = Util_Request.getString(request, "fechaProgramacion");
            String parametros = Util_Request.getString(request, "parametros");
            JSONArray jsona = JSONArray.fromObject(parametros);

            for (int i = 0; i < jsona.size(); i++) {
                JSONObject jSONObject = jsona.getJSONObject(i);
                Long codigoParametro = jSONObject.getLong("codigoparametro");
                Double valor_double = jSONObject.getDouble("valor");
                BigDecimal valor = new BigDecimal(valor_double);
                String fecha = jSONObject.getString("fecha");
                String observacion = jSONObject.getString("observacion");
                String hora = jSONObject.getString("hora");
                Integer flag_agrego = calidadDAO.guardarDatosDeInspeccionParametroEnPuntoFechaProgramada(fechaProgramacion, idPunto, codigoParametro, valor, new Fecha(fecha).getDate(), hora, observacion);
                if (flag_agrego == 0) {
                    error = true;
                    break;
                }
            }
            if (!error) {
                //aqui debemos guardar fecha de registro de datos
//                Integer flag_modifico_fecha = calidadDAO.guardarFechaDeProgramaByPuntoFechaProgramada(fechaProgramacion, idPunto);
//                if (flag_modifico_fecha == 0) {
//                    msg = "ERROR MODIFICANDO FECHA DE PROGRAMA";
//                    respuesta.setMensaje(msg);
//                    respuesta.setId(TO_Respuesta.FRACASO);
//                    
//                } else {
                msg = "SE GUARDARON SATISFACTORIAMENTE LOS DATOS DE INSPECCI&Oacute;N";
                respuesta.setMensaje(msg);
                respuesta.setId(TO_Respuesta.EXITO);
//                }
            } else {
                msg = "ERROR AL GUARDAR LOS DATOS DE INSPECCI&Oacute;N";
                respuesta.setMensaje(msg);
                respuesta.setId(TO_Respuesta.FRACASO);
            }

        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "guardarDatosInspeccionRedesDistribucionProgramaControlCalidad.htm")
    public @ResponseBody
    String guardarDatosInspeccionRedesDistribucionProgramaControlCalidad(ModelMap model, HttpServletRequest request) {
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        Fecha fecha_actual = new Fecha();
        boolean error = false;
        try {
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");
            String fechaProgramacion = Util_Request.getString(request, "fechaProgramacion");
            String parametros = Util_Request.getString(request, "parametros");
            JSONArray jsona = JSONArray.fromObject(parametros);

            for (int i = 0; i < jsona.size(); i++) {
                JSONObject jSONObject = jsona.getJSONObject(i);
                String suministro = jSONObject.getString("suministro");
                Double valor_double = jSONObject.getDouble("valor");
                BigDecimal valor = new BigDecimal(valor_double);
                String observacion = jSONObject.getString("observacion");
                String hora = jSONObject.getString("hora");
                Long codigo = jSONObject.getLong("codigo");
                Integer flag_agrego = calidadDAO.guardarDatosDeInspeccionParametroEnPuntoFechaProgramada(fechaProgramacion, "RDN" + suministro, codigo, valor, null, hora, observacion);
                if (flag_agrego == 0) {
                    error = true;
                    break;
                }
            }
            if (!error) {
                //aqui debemos guardar fecha de registro de datos
//                Integer flag_modifico_fecha = calidadDAO.guardarFechaDeProgramaByPuntoFechaProgramada(fechaProgramacion, idPunto);
//                if (flag_modifico_fecha == 0) {
//                    msg = "ERROR MODIFICANDO FECHA DE PROGRAMA";
//                    respuesta.setMensaje(msg);
//                    respuesta.setId(TO_Respuesta.FRACASO);
//                    
//                } else {
                msg = "SE GUARDARON SATISFACTORIAMENTE LOS DATOS DE INSPECCI&Oacute;N";
                respuesta.setMensaje(msg);
                respuesta.setId(TO_Respuesta.EXITO);
//                }
            } else {
                msg = "ERROR AL GUARDAR LOS DATOS DE INSPECCI&Oacute;N";
                respuesta.setMensaje(msg);
                respuesta.setId(TO_Respuesta.FRACASO);
            }

        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.error("guardarDatosInspeccionRedesDistribucionProgramaControlCalidad.htm", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    //buscarPuntoProgramaAnual
    @RequestMapping(value = "buscarPuntoProgramaAnual.htm")
    public @ResponseBody
    String buscarPuntoProgramaAnual(ModelMap model, HttpServletRequest request) {
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        Fecha fecha_actual = new Fecha();
        try {

            String codigoPunto = Util_Request.getString(request, "idPunto");
            if (codigoPunto != null) {
                TbControlCalidadPuntos tbControlCalidadPuntos = null;
                tbControlCalidadPuntos = calidadDAO.buscarControlCalidadPuntosByIdCodigoPunto(codigoPunto);
                TbControlCalidadProgramacionAnual tbControlCalidadProgramacionAnual = null;
                tbControlCalidadProgramacionAnual = calidadDAO.buscarControlCalidadProgramacionAnualByAnioPunto(fecha_actual.getAnio(), tbControlCalidadPuntos);
                if (tbControlCalidadProgramacionAnual == null) {
                    msg = "PUNTO HABILITADO PARA GENERAR PROGRAMA ANUAL DE INSPECCI&Oacute;N DE PUNTOS FIJOS";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.EXITO);
                } else {
                    msg = "EL PUNTO " + codigoPunto + " YA TIENE GENERADO UN PROGRAMA DE INSPECCI&Oacute;N DE PUNTOS FIJOS PARA EL A&Ntilde;O " + fecha_actual.getAnio();
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.FRACASO);
                }
            } else {
                msg = "NO SE LOGRO DETERMINAR CODIGO DE PUNTO =/ ";
                respuesta.setMensaje(msg);
                respuesta.setId(TO_Respuesta.FRACASO);
            }

        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "GenerarReporteCalidad.htm")
    public @ResponseBody
    String GenerarReporteCalidad(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) throws ParseException, Exception {
        int nro_rep = Util_Request.getInt(req, "nro_reporte");
        String parametros_request = Util_Request.getString(req, "parametros");
        JSONArray array_parametros = JSONArray.fromObject(parametros_request);
        Map parametros = Utiles_Varios.obtenerParametrosRequestFromArrayJSON(array_parametros);

        /*se obtiene el formato a imprimir , usado en el reporte 16,19,20*/
        String format = Util_Request.getString(req, "format");
        if (format.equals("xls")) {
            parametros.put("flag_excel", true);
        } else if (format.equals("pdf")) {
            parametros.put("flag_excel", false);
        }
        try {
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        } catch (Exception ex) {
            verlog.warn("GenerarReporteCalidad.htm", ex);
        }
        switch (nro_rep) {
            case 1:
                visualizarReporteWeb("pdf", parametros, "Rep_Cal_InspeccionesProgramadasByFechaVacio", req, res, "INSPECCIONDES PROGRAMADAS DE PUNTOS FIJOS");
                break;
            case 2:
                visualizarReporteWeb("pdf", parametros, "Rep_Cal_InspeccionesProgramadasByFecha", req, res, "INSPECCIONDES REALIZADAS DE PUNTOS FIJOS");
                break;
            case 3:
                visualizarReporteWeb("pdf", parametros, "Rep_Cal_InspeccionesProgramadasByMes", req, res, "INSPECCIONDES PROGRAMADAS DE PUNTOS FIJOS POR MES");
                break;
            case 4:
                visualizarReporteWeb("pdf", parametros, "Rep_Cal_InspeccionesProgramadasByPuntoPeriodo", req, res, "INSPECCIONDES REALIZADAS DE PUNTO FIJO POR PERIODO");
                break;
            case 5:
                visualizarReporteWeb("pdf", parametros, "Rep_Cal_InspeccionesProgramadasCloroByFechaProgramada", req, res, "REPORTE DE INSPECCIONES PROGRAMADAS DE CLORO");
                break;
            case 6:
                visualizarReporteWeb("pdf", parametros, "Rep_Cal_ValoresDeInspeccionesProgramadasCloroByFechaProgramada", req, res, "REPORTE DE INSPECCIONES PROGRAMADAS DE CLORO");
                break;
            case 7:
                visualizarReporteWeb("pdf", parametros, "Rep_Cal_CumplimientoDePrograma", req, res, "CUMPLIMIENTO DE PROGRAMA");
                break;
            case 8:
                visualizarReporteWeb("pdf", parametros, "Rep_Cal_InspeccionesEjecutadasByTipoPuntoPuntoPeriodo", req, res, "REPORTE DE INSPECCIONES EJECUTADAS EN PUNTO");
                break;
            case 9:
                visualizarReporteWeb("pdf", parametros, "Rep_Cal_GraficoDeInspeccionesDeParametros", req, res, "GRAFICO DE EVOLUCION DE INSPECCIONES DE PARAMETROS EN PUNTO");
                break;
            case 10:
                visualizarReporteWeb("pdf", parametros, "Rep_Cal_AnalisisDeResultados", req, res, "ANALISIS DE RESULTADOS");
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
                // exporter.setParameter (JRXlsExporterParameter.IGNORE_PAGE_MARGINS, Boolean.TRUE); 
                /*
                 JRXlsExporter exporter = new JRXlsExporter ();
                 exporter.setParameter (JRExporterParameter.JASPER_PRINT, jasperPrint);
                 exporter.setParameter (JRExporterParameter.OUTPUT_FILE_NAME, xlsFileName);
                 exporter.setParameter (JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.TRUE);
                 exporter.exportReport ();
                 -----
                 * ExporterXLS JRXlsExporter = new JRXlsExporter ();
                 exporterXLS.setParameter (JRXlsExporterParameter.JA SPER_PRINT, impresion);
                 exporterXLS.setParameter (JRXlsExporterParameter.OU TPUT_STREAM, outputByteArray);
                 exporterXLS.setParameter (JRXlsExporterParameter.IS _ONE_PAGE_PER_SHEET, Boolean.FALSE);
                 exporterXLS.setParameter (JRXlsExporterParameter.IS _AUTO_DETECT_CELL_TYPE, Boolean.TRUE);
                 exporterXLS.setParameter (JRXlsExporterParameter.IS _WHITE_PAGE_BACKGROUND, Boolean.FALSE);
                 exporterXLS.setParameter (JRXlsExporterParameter.IS _REMOVE_EMPTY_SPACE_BETWEEN_ROWS, Boolean.TRUE); 
                 */
            }
            if (exporter != null) {
                exporter.exportReport();
            }
        } catch (Exception ex) {
            verlog.warn("ControladorMedicion, generarReporteWeb()", ex);
        }
    }

    //para obtener puntos
    @RequestMapping(value = "buscarPuntosControlCalidad.htm")
    public @ResponseBody
    String buscarPuntosByDistritoFecha(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) throws ParseException, Exception {
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            respuesta = calidadDAO.obtenerListadoPuntosTodos();
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    //para obtener parametros
    @RequestMapping(value = "buscarParametrosByFechaPunto.htm")
    public @ResponseBody
    String buscarParametrosByFechaPunto(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) throws ParseException, Exception {

        String fechaProgramada = Util_Request.getString(req, "fechaProgramada");
        String idCodigoPunto = Util_Request.getString(req, "idCodigoPunto");
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            respuesta = calidadDAO.obtenerParametrosPruebasProgramados(fechaProgramada, idCodigoPunto);
            if (!respuesta.getData().equals(new JSONArray().toString())) {
                Boolean ingresaron = calidadDAO.ingresaronDatosInpeccionEnPuntoFechaProgramada(fechaProgramada, idCodigoPunto);
                if (ingresaron) {
                    respuesta.setData("");
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje(" YA INGRESARON DATOS DE LOS PAR&Aacute;METROS EN LA INSPECCI&Oacute;N DEL D&Iacute;A " + fechaProgramada + " EN EL PUNTO " + idCodigoPunto);
                }
            } else {
                respuesta.setData("");
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("EL PUNTO " + idCodigoPunto + " NO TIENE ALG&Uacute;N PAR&Aacute;METRO PROGRAMADO PARA INSPECCI&Oacute;N EN EL D&Iacute;A " + fechaProgramada);
            }
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarInspeccionesCloroRedesDistribucionByProvinciaDistritoFecha.htm")
    public @ResponseBody
    String buscarInspeccionesCloroRedesDistribucionByProvinciaDistritoFecha(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) throws ParseException, Exception {

        String fechaProgramada = Util_Request.getString(req, "fechaProgramada");
        Integer provincia = Util_Request.getInt(req, "provincia");
        Integer distrito = Util_Request.getInt(req, "distrito");
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            respuesta = calidadDAO.obtenerSuministrosParaInspeccionCloroResidual(fechaProgramada, provincia, distrito);
            if (!respuesta.getData().equals(new JSONArray().toString())) {
                String data = respuesta.getData();
                JSONArray array_encontrado = JSONArray.fromObject(data);
                JSONArray array_devuelto = new JSONArray();
                int cantidad = 0;
                boolean hay_nulos = false;
                int tamano = array_encontrado.size();
                for (int i = 0; i < array_encontrado.size(); i++) {
                    JSONObject jSONObject = array_encontrado.getJSONObject(i);
                    String valor = jSONObject.getString("valor");
                    if (valor.equals("")) {//ya tiene valor fecha y hora
                        array_devuelto.add(array_encontrado.get(i));
                        hay_nulos = true;
                    }
                    cantidad++;
                }
                if (!hay_nulos && cantidad == tamano) {
                    respuesta.setData(array_devuelto.toString());
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje(" YA INGRESARON TODOS LOS DATOS DE INSPECCIÓN DE LOS SUMINISTROS PARA EL DÍA " + fechaProgramada);
                } else {
                    respuesta.setData(array_devuelto.toString());

                }

            } else {
                respuesta.setData("");
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE ENCONTRÓ INSPECCIÓN PROGRAMADA DE CLORO RESIDUAL EN REDES DE DISTRIBUCIÓN PARA LOS DATOS INGRESADOS");
            }
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "generarMuestreoCloroResidualRedesDistribucion.htm")
    public @ResponseBody
    String generarMuestreoCloroResidualRedesDistribucion(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) throws ParseException, Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long idProvincia = Util_Request.getLong(req, "idProvincia");
            Long idDistrito = Util_Request.getLong(req, "idDistrito");
            String fecha_inicio = Util_Request.getString(req, "inicio");
            Fecha fecha_temp = new Fecha(fecha_inicio);
            Date inicio = fecha_temp.getDate();
            Integer cantidadMuestras = Util_Request.getInt(req, "cantidadMuestras");
            Integer tipo_generado = Util_Request.getInt(req, "tipo_generado");
            String array_suministros = Util_Request.getString(req, "array_suministros");
            array_suministros = (array_suministros == null ? "" : array_suministros);
            //System.out.println("usuarioRegistro=" + usuarioRegistro);
            //System.out.println("idProvincia=" + idProvincia + "-idDistrito=" + idDistrito + "-fecha_inicio=" + fecha_inicio + "-inicio=" + inicio + "-cantidadMuestras=" + cantidadMuestras + "-tipo_generado=" + tipo_generado + "-array_suministros=" + array_suministros + "-usuarioRegistro=" + usuarioRegistro);
            respuesta = calidadBusiness.generarMuestraAleatoriaCloroResidualRedesDeDistribucion(idProvincia, idDistrito, inicio, cantidadMuestras, tipo_generado, array_suministros);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("Exception: " + e.toString());
            respuesta.setData("");
            verlog.warn("generarMuestreoCloroResidualRedesDistribucion.htm", e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "cargarInformacionSuministroParaMuestreo.htm")
    public @ResponseBody
    String cargarInformacionSuministroParaMuestreo(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            TbSuministro suministro = delegateCatastro.consultarSuministro(numInscripcion);
            JSONObject objeto = new JSONObject();
            if (suministro == null) {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("SUMINISTRO NO SE ENCUENTRA REGISTRADO");
            } else {
                
                objeto.put("provincia", servicioUsuario.getDescripcionProvincia(suministro.getIdProvincia()));
                objeto.put("distrito", servicioUsuario.getDescripcionDistrito(suministro.getIdProvincia(), suministro.getIdDistrito()));
                objeto.put("nombre", suministro.getNombreTitularSuministro());
                objeto.put("habilitado", suministro.getHabilitado());
                objeto.put("direccion", suministro.getDireccionPredio());
                objeto.put("cod_catastral", suministro.getIdProvincia() + "." + suministro.getIdDistrito() + "." + suministro.getIdSector() + "." + suministro.getIdManzana() + "." + suministro.getLote() + "." + suministro.getSublote());
                List<TbCategoria> listaCategorias;
                List<TO_ObjetoTipo> listCategorias;
                listaCategorias = delegateCatastro.obtenerCategoriasDelSuministro(suministro.getNumInscripcion());
                listCategorias = Utiles_Convert_Entidad_TO.convierteCategoriaATO(listaCategorias);
                objeto.put("listaCategorias", JSONSerializer.toJSON(listCategorias).toString());
                rpta.setData(JSONSerializer.toJSON(objeto).toString());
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

    @RequestMapping(value = "guardarSuministroMuestreoRedesDistribucion.htm")
    public @ResponseBody
    String guardarSuministroMuestreoRedesDistribucion(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            String fecha = Util_Request.getString(request, "fecha");

            TbSuministro suministro = delegateCatastro.consultarSuministro(numInscripcion);
            if (suministro == null) {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("SUMINISTRO NO SE ENCUENTRA REGISTRADO");
            } else {
                rpta = calidadBusiness.guardarSuministroEnMuestreo(suministro, new Fecha(fecha).getDate());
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

}
