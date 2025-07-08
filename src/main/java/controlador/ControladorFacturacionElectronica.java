/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import controlmedidores.delegate.GestionDelegate;
import exceptions.ExceptionFactElectronica;
import facturacionelectronica.business.FacturacionElectronicaBusiness;
import helper.Fecha;
import helper.JSON_Util;
import helper.Util_Request;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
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
import net.sf.json.JsonConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import pojo.DatosComprobantePagoElectronico;
import pojo.ServicioSolicitado;
import comercial.helper.Parametro;
import controlador.remoting.ControladorSOA;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import jakarta.annotation.PostConstruct;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import servicio.ServicioParametros;
import to.TO_ComprobantePago;
import to.TO_Respuesta;
import to.TO_RespuestaOseSunat;
import com.eps.servicios.*;
import javax.net.ssl.SSLContext;
import pojo.CuotaPagoCredito;

/**
 *
 * @author jacostap
 */
@Controller
@RequestMapping("/seguridadComercial")
public class ControladorFacturacionElectronica {

    @Autowired
    private FacturacionElectronicaBusiness facturacionElectronicaBusiness;
    private ServicioParametros servicioParametros;
    private GestionDelegate delegateCM;
    private String ruta_OSE;
    private String token_OSE;
    private static final Logger verlog = LoggerFactory.getLogger(ControladorFacturacionElectronica.class);

    public ControladorFacturacionElectronica() {

    }

    @PostConstruct
    public void localizarControladorEstadistico() {
        ControladorSOA.setMiControladorFacturacionElectronica(this);
    }

    public GestionDelegate getDelegateCM() {
        return delegateCM;
    }

    public void setDelegateCM(GestionDelegate delegateCM) {
        this.delegateCM = delegateCM;
    }

    public ServicioParametros getServicioParametros() {
        return servicioParametros;
    }

    public void setServicioParametros(ServicioParametros servicioParametros) {
        this.servicioParametros = servicioParametros;
    }

    public String getRuta_OSE() {
        return ruta_OSE;
    }

    public void setRuta_OSE(String ruta_OSE) {
        this.ruta_OSE = ruta_OSE;
    }

    public String getToken_OSE() {
        return token_OSE;
    }

    public void setToken_OSE(String token_OSE) {
        this.token_OSE = token_OSE;
    }

    @RequestMapping(value = "registrarComprobantePagoElect.htm")
    public @ResponseBody
    String registrarComprobantePagoElect(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        String dataCompCreado = null;
        Long idComprobanteGenerado;
        Boolean registroInsertado;
        try {
            JSONObject jsono = JSONObject.fromObject(Util_Request.getString(request, "datos"), JSON_Util.getJsonConfigMayus());
            DatosComprobantePagoElectronico datosComprobante = (DatosComprobantePagoElectronico) JSONObject.toBean(jsono, getJsonConfigCompPagoElect());
            System.out.println("DatosComprobantePagoElectronico: " + datosComprobante.toString());
            dataCompCreado = facturacionElectronicaBusiness.registrarComprobantePagoElect(datosComprobante);
            String[] arrarCadenaRespuesta = dataCompCreado.split(",");
            if (arrarCadenaRespuesta != null && arrarCadenaRespuesta.length > 0) {
                idComprobanteGenerado = Long.parseLong(arrarCadenaRespuesta[0]);
                registroInsertado = send_documento_electronico_a_nube_fact(idComprobanteGenerado);
            }
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(dataCompCreado);
            respuesta.setMensaje("COMPROBANTE REGISTRADO CORRECTAMEMTE");
        } catch (ExceptionFactElectronica e) {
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

    @RequestMapping(value = "obtenerDatosComprobantePagoElect.htm")
    public @ResponseBody
    String obtenerDatosComprobantePagoElectronico(ModelMap model, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String serie = Util_Request.getString(request, "serie");
            String numero = Util_Request.getString(request, "numero");
            Boolean incluirServicios = Util_Request.getBoolean(request, "incluirServicios");
            String[] tiposDocumento = Util_Request.getListStringConSeparador(request, "tiposDocumento", "\\|");
            TO_ComprobantePago tocp = facturacionElectronicaBusiness.buscarDatosComprobantePagoElect(serie, numero, incluirServicios, tiposDocumento);
            JsonConfig x = new JsonConfig();
            JSON_Util.registrarValorPorDefecto(x, Integer.class, "");
            respuesta.setData(JSONSerializer.toJSON(tocp, x).toString());
            respuesta.setMensaje("DOCUMENTO ENCONTRADO");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionFactElectronica exfe) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(exfe.toString());
            verlog.warn("obtenerDatosComprobantePagoElect.htm --------- " + exfe.getMessage(), exfe);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N:" + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("ControladorFacturacionElectronica.htm -------> " + ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarComprobantePago_BCP.htm")
    public @ResponseBody
    String buscarComprobatePago_TO(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        List<TO_ComprobantePago> lista;
        try {
            String serie = Util_Request.getStringEmpty(request, "serie");
            String numero = Util_Request.getStringEmpty(request, "numero");
            String numDocumento = Util_Request.getStringEmpty(request, "numDocumento");
            String cliente = Util_Request.getStringEmpty(request, "cliente");
            String[] tiposDocumento = Util_Request.getListStringConSeparador(request, "tiposDocumento", "\\|");
            lista = facturacionElectronicaBusiness.buscarComprobantesPagoElect(serie, numero, numDocumento, cliente, tiposDocumento);

            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE ENCONTRARON " + lista.size() + " DOCUMENTOS(S)");
            rpta.setData(JSONSerializer.toJSON(lista).toString());
        } catch (ExceptionFactElectronica exfe) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(exfe.toString());
            verlog.warn("buscarComprobantePago_BCP.htm --------", exfe);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("buscarComprobantePago_BCP.htm --------", e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "obtenerComprobanteRangoFechas.htm")
    public @ResponseBody
    String obtenerComprobanteRangoFechas(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        List<TO_ComprobantePago> lista;
        Fecha fecha_temp;
        String fecha;
        try {
            fecha = Util_Request.getString(request, "inicio");
            fecha_temp = new Fecha(fecha);
            Date inicio = fecha_temp.getDate();

            fecha = Util_Request.getString(request, "fin");
            fecha_temp = new Fecha(fecha);
            Date fin = fecha_temp.getDate();

            lista = facturacionElectronicaBusiness.obtenerComprobantesRangoFechas(inicio, fin);

            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE ENCONTRARON " + lista.size() + " DOCUMENTOS(S)");
            rpta.setData(JSONSerializer.toJSON(lista).toString());
        } catch (ExceptionFactElectronica exfe) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(exfe.toString());
            verlog.warn("obtenerComprobanteRangoFechas.htm --------", exfe);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("obtenerComprobanteRangoFechas.htm --------", e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "generarArchivosSunat.htm")
    public @ResponseBody
    String generarArchivosParaSunat(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        String rutaSunat;
        try {
            JSONArray jsonA = JSONArray.fromObject(Util_Request.getString(request, "datos"));
            rutaSunat = facturacionElectronicaBusiness.generarArchivosParaSunat(getListCompFromArrayJson(jsonA));
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE GENERARON CORRECTAMENTE LOS ARCHIVOS PARA SUNAT.");
            rpta.setData(rutaSunat);
        } catch (ExceptionFactElectronica exfe) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(exfe.toString());
            verlog.warn("generarArchivosSunat.htm --------", exfe);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("generarArchivosSunat.htm --------", e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "descargarArchivosSunat.htm")
    public @ResponseBody
    String descargarArchivosSunat(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            String rutaDir = Util_Request.getString(request, "rutaDir");
            File sunatDir = new File(rutaDir);
            if (sunatDir.exists()) {
                verlog.info("ruta Archivo comprimir " + sunatDir.getName());
                String comando = "tar -C " + rutaDir + " -czvf " + rutaDir + "documentos_sunat.tar.gz " + rutaDir;
                Process process = Runtime.getRuntime().exec(comando);
                process.waitFor();
            }
            rutaDir += "documentos_sunat.tar.gz";
            enviarArchivoComprimidoWeb(res, rutaDir);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("DESCARGA COMPLETADA EXITOSAMENTE");
        } catch (ExceptionFactElectronica exfe) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(exfe.toString());
            verlog.warn("descargarArchivosSunat.htm --------", exfe);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("descargarArchivosSunat.htm --------", e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "GenerarRep_Comprobante_Pago.htm")
    public @ResponseBody
    String GenerarRep_Comprobante_Pago(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        Long id_comprobante = Util_Request.getLong(req, "id_comprobante");
        String tipo_comprobante = Util_Request.getString(req, "tipo_comprobante");
        String nombre_archivo_comprobante = Util_Request.getString(req, "nombre_comprobante");

        Map parametros = new HashMap();
        String nombreReporte = "";
        String tipo_archivo = "pdf";
        try {
            if (Parametro.idTipoComprobanteFE_BOLETA_VENTA.getVal().equalsIgnoreCase(tipo_comprobante)) {
                nombreReporte = "Rep_Facelec_BoletaVenta";
            } else if (Parametro.idTipoComprobanteFE_FACTURA.getVal().equalsIgnoreCase(tipo_comprobante)) {
                nombreReporte = "Rep_Facelec_Factura";
            } else if (Parametro.idTipoComprobanteFE_NOTA_CREDITO.getVal().equalsIgnoreCase(tipo_comprobante)) {
                nombreReporte = "Rep_Facelec_NotaCredito";
            } else if (Parametro.idTipoComprobanteFE_NOTA_DEBITO.getVal().equalsIgnoreCase(tipo_comprobante)) {
                nombreReporte = "Rep_Facelec_NotaDebito";
            }
            parametros.put("COMPROBANTE_ID", id_comprobante);
            parametros.put("RUC_EPS_GRAU", servicioParametros.getRuc_empresa());
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            visualizarReporteWeb(tipo_archivo, parametros, nombreReporte, req, res, nombre_archivo_comprobante);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
        return "#";
    }

    @RequestMapping(value = "obtenerDatosClientePorRuc.htm")
    public @ResponseBody
    String obtenerDatosClientePorRuc(ModelMap model, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String ruc = Util_Request.getString(request, "ruc");
            Map empresa = RUCServiceInvoker.obtenerEmpresaSunat(ruc);
            if (empresa != null && empresa.get("numeroDocumento") != null && empresa.get("nombre") != null) { // empresa.get("ruc") != null && empresa.get("razonSocial") != null
                respuesta.setData(JSONSerializer.toJSON(empresa).toString());
                respuesta.setMensaje("CLIENTE ENCONTRADO");
                respuesta.setId(TO_Respuesta.EXITO);
            } else {
                respuesta.setMensaje("Empresa no encontrada");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (ExceptionFactElectronica exfe) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(exfe.toString());
            verlog.warn("obtenerDatosClientePorRuc.htm --------- " + exfe.getMessage(), exfe);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N:" + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("obtenerDatosClientePorRuc.htm -------> " + ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "generarReporteFacturacionElectronica.htm")
    public @ResponseBody
    String GenerarReporteFacturacionElectronica(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        Integer id_provincia = Util_Request.getInt(req, "txtIdProvincia_FACELEC_H");
        Integer id_distrito = Util_Request.getInt(req, "txtIdDistrito_FACELEC_H");
        Integer anio = Util_Request.getInt(req, "txt_id_anio_FACELEC");
        Integer mes = Util_Request.getInt(req, "txt_id_mes_FACELEC");
        String format = Util_Request.getString(req, "format");

        Map parametros = new HashMap();
        parametros.put("id_provincia", id_provincia);
        parametros.put("id_distrito", id_distrito);
        parametros.put("id_periodo_anio", anio);
        parametros.put("id_periodo_mes", mes);
        parametros.put("flag_excel", format.equals("xls"));

        try {
            Date fechaInicial = Util_Request.getDate(req, "txt_fechaInicio_FACELEC");
            Date fechaFinal = Util_Request.getDate(req, "txt_fechaFin_FACELEC");
            parametros.put("fecha_inicio", fechaInicial);
            parametros.put("fecha_fin", fechaFinal);
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        } catch (Exception ex) {
            verlog.warn("generarReporteFacturacionElectronica.htm", ex);
        }
        int nro_rep = Util_Request.getInt(req, "bREP_FACELEC");
        switch (nro_rep) {
            case 1:
                visualizarReporteWeb(format, parametros, "Rep_Facelec_Comprobantes_Emitidos_Periodo", req, res, "COMPROBANTES ELECTRONICOS POR PERIODO");
                break;
            case 2:
                visualizarReporteWeb(format, parametros, "Rep_Facelec_Comprobantes_Emitidos_Rango_Fecha", req, res, "COMPROBANTES ELECTRONICOS POR RANGO FECHAS");
                break;
            case 3:
                visualizarReporteWeb(format, parametros, "Rep_Facelec_ComprobantesPendientes", req, res, "COMPROBANTES ELECTRONICOS PENDIENTES");
                break;
            case 4:
                visualizarReporteWeb(format, parametros, "Rep_Facelec_Comprobante_pago_electronico", req, res, "COMPROBANTES DE PAGO ELECTRONICOS");
                break;
        }
        return "#";
    }

    @RequestMapping(value = "generarReporteComprobanteElectronico.htm")
    public @ResponseBody
    String generarReporteComprobanteElectronico(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        Long id_comprobante = Util_Request.getLong(req, "id_comprobante");
        Map parametros = new HashMap();
        String nombreReporte = "";
        String tipo_archivo = "pdf";
        try {
            TO_ComprobantePago tO_ComprobantePago = this.facturacionElectronicaBusiness.obtenerTOComprobantePago(id_comprobante);
            if (tO_ComprobantePago != null) {
                if (Parametro.idTipoComprobanteFE_BOLETA_VENTA.getVal().equalsIgnoreCase(tO_ComprobantePago.getIdTipoComprobante())) {
                    nombreReporte = "Rep_Facelec_BoletaVenta";
                } else if (Parametro.idTipoComprobanteFE_FACTURA.getVal().equalsIgnoreCase(tO_ComprobantePago.getIdTipoComprobante())) {
                    nombreReporte = "Rep_Facelec_Factura";
                } else if (Parametro.idTipoComprobanteFE_NOTA_CREDITO.getVal().equalsIgnoreCase(tO_ComprobantePago.getIdTipoComprobante())) {
                    nombreReporte = "Rep_Facelec_NotaCredito";
                } else if (Parametro.idTipoComprobanteFE_NOTA_DEBITO.getVal().equalsIgnoreCase(tO_ComprobantePago.getIdTipoComprobante())) {
                    nombreReporte = "Rep_Facelec_NotaDebito";
                }
                parametros.put("COMPROBANTE_ID", id_comprobante);
                parametros.put("RUC_EPS_GRAU", servicioParametros.getRuc_empresa());
                parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
                visualizarReporteWeb(tipo_archivo, parametros, nombreReporte, req, res, "COMPROBANTE ELECTRÓNICO " + tO_ComprobantePago.getSerie() + "-" + tO_ComprobantePago.getNumero());
            }
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
        return "#";
    }

    //RECIBOS DE SERVICIO PUBLICO
    @RequestMapping(value = "generarArchivosRecibosServicioPublicoSunat.htm")
    public @ResponseBody
    String generarArchivosRecibosServicioPublicoParaSunat(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        String rutaSunat;
        Integer idTipoEnvio;
        String idTipoComprobante;
        String fechaInicio;
        String fechaFin;
        String fechaEmision;
        Integer anio;
        Integer mes;
        try {
            idTipoEnvio = Util_Request.getInt(request, "idTipoEnvio");
            idTipoComprobante = Util_Request.getString(request, "idTipoComprobante");
            fechaInicio = Util_Request.getString(request, "fechaInicio");
            fechaEmision = Util_Request.getString(request, "fechaEmision");
            fechaFin = fechaInicio;
            anio = Util_Request.getInt(request, "anio");
            mes = Util_Request.getInt(request, "mes");

            rutaSunat = facturacionElectronicaBusiness.generarArchivosRecibosServicioPublicoParaSunat(idTipoEnvio, idTipoComprobante, fechaInicio, fechaFin, fechaEmision, anio, mes);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE GENERARON CORRECTAMENTE LOS ARCHIVOS DE RECIBOS DE SERVICIOS PÚBLICO PARA SUNAT.");
            rpta.setData(rutaSunat);
        } catch (ExceptionFactElectronica exfe) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(exfe.toString());
            verlog.warn("generarArchivosRecibosServicioPublicoSunat.htm --------", exfe);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("generarArchivosRecibosServicioPublicoSunat.htm --------", e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "descargarArchivosRecibosServicioPublicoSunat.htm")
    public @ResponseBody
    String descargarArchivosRecibosServicioPublicoSunat(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            String rutaDir = Util_Request.getString(request, "rutaDir");
            File sunatDir = new File(rutaDir);
            if (sunatDir.exists()) {
                String comando = "tar -C " + rutaDir + " -czvf " + rutaDir + "recibos_servicio_publico_sunat.tar.gz " + rutaDir;
                Process process = Runtime.getRuntime().exec(comando);
                process.waitFor();
            }
            rutaDir += "recibos_servicio_publico_sunat.tar.gz";
            enviarArchivoComprimidoWeb(res, rutaDir);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("DESCARGA COMPLETADA EXITOSAMENTE");
        } catch (ExceptionFactElectronica exfe) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(exfe.toString());
            verlog.warn("descargarArchivosRecibosServicioPublicoSunat.htm --------", exfe);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("descargarArchivosRecibosServicioPublicoSunat.htm --------", e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    private JsonConfig getJsonConfigCompPagoElect() {
        JsonConfig jsonConfig = new JsonConfig();
        jsonConfig.setRootClass(DatosComprobantePagoElectronico.class);
        Map<String, Class> classMap = new HashMap<String, Class>();
        classMap.put("listaServicios", ServicioSolicitado.class);
        classMap.put("listaCuotas", CuotaPagoCredito.class);
        jsonConfig.setClassMap(classMap);
        return jsonConfig;
    }

    private List<TO_ComprobantePago> getListCompFromArrayJson(JSONArray jsonA) {
        List<TO_ComprobantePago> comprobantes = new ArrayList<TO_ComprobantePago>();
        TO_ComprobantePago comp;
        for (int i = 0; i < jsonA.size(); i++) {
            JSONObject jSONObject = jsonA.getJSONObject(i);
            comp = new TO_ComprobantePago();
            comp.setId(jSONObject.getLong("id"));
            comp.setIdTipoComprobante(jSONObject.getString("idTipoComprobante"));
            comp.setSerie(jSONObject.getString("serie"));
            comp.setNumero(jSONObject.getString("numero"));
            comp.setIdEstado((short) jSONObject.getInt("idEstado"));

            comprobantes.add(comp);
        }
        return comprobantes;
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

    public void visualizarReporteWeb(String tipo_archivo, Map parametros, String nomReporte, HttpServletRequest req, HttpServletResponse res, String fileName) {
        try {
            String name = (fileName != null && !fileName.isEmpty()) ? fileName : "reporte";
            this.generarReporteWeb(tipo_archivo, parametros, nomReporte + ".jasper", req, res, name);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
            ex.printStackTrace();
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

    private boolean send_documento_electronico_a_nube_fact(Long idComprobanteGenerado) throws Exception {
        String obtenerComprobantePago_Envio_OSE_SUNAT;
        Boolean registroInsertado = Boolean.FALSE;
        obtenerComprobantePago_Envio_OSE_SUNAT = this.facturacionElectronicaBusiness.obtenerComprobantePago_Envio_OSE_SUNAT(idComprobanteGenerado);
        if (obtenerComprobantePago_Envio_OSE_SUNAT != null && !obtenerComprobantePago_Envio_OSE_SUNAT.isEmpty()) {
            SSLContext ctx = SSLContext.getInstance("TLSv1.2");
            ctx.init(null, null, null);
            SSLContext.setDefault(ctx);
            HttpClient cliente = new DefaultHttpClient();
            HttpPost post = new HttpPost(this.ruta_OSE);
            post.addHeader("Authorization", "Token token=" + this.token_OSE);
            post.addHeader("Content-Type", "text/plain");
            StringEntity parametros = new StringEntity(obtenerComprobantePago_Envio_OSE_SUNAT, "UTF-8");
            post.setEntity(parametros);

            HttpResponse response = cliente.execute(post);
            BufferedReader rd = new BufferedReader(new InputStreamReader(response.getEntity().getContent()));
            String linea = null;
            Map<String, String> mapRespuesta = new HashMap<String, String>();
            while ((linea = rd.readLine()) != null) {
                String[] lineaSplit = linea.split("\\|");
                int longitudLineaSplit = lineaSplit.length;
                if (lineaSplit != null && longitudLineaSplit > 0) {
                    if (longitudLineaSplit == 1) {
                        mapRespuesta.put(lineaSplit[0], "");
                        verlog.info("longitudLineaSplit: " + longitudLineaSplit + ", ******lineaSplit[0]: " + lineaSplit[0]);
                    } else if (longitudLineaSplit == 2) {
                        mapRespuesta.put(lineaSplit[0], lineaSplit[1]);
                    }
                }
            }
            verlog.info("********mapRespuesta: " + mapRespuesta);
            if (!mapRespuesta.isEmpty()) {
                TO_RespuestaOseSunat tO_RespuestaOseSunat = new TO_RespuestaOseSunat();
                tO_RespuestaOseSunat.setTipo_de_comprobante(Integer.parseInt(mapRespuesta.get("tipo_de_comprobante")));
                tO_RespuestaOseSunat.setSerie_documento(mapRespuesta.get("serie"));
                tO_RespuestaOseSunat.setNumero_documento(String.format("%08d", Integer.parseInt(mapRespuesta.get("numero"))));
                tO_RespuestaOseSunat.setEnlace(mapRespuesta.get("enlace"));
                tO_RespuestaOseSunat.setAceptada_por_sunat(Boolean.parseBoolean(mapRespuesta.get("aceptada_por_sunat")));
                tO_RespuestaOseSunat.setSunat_description(mapRespuesta.get("sunat_description"));
                tO_RespuestaOseSunat.setSunat_note(mapRespuesta.get("sunat_note"));
                String sunatResponsecode = mapRespuesta.get("sunat_responsecode");
                if (sunatResponsecode != null && !sunatResponsecode.isEmpty()) {
                    tO_RespuestaOseSunat.setSunat_responsecode(Integer.parseInt(mapRespuesta.get("sunat_responsecode")));
                }
                tO_RespuestaOseSunat.setSunat_soap_error(mapRespuesta.get("sunat_soap_error"));
                tO_RespuestaOseSunat.setEnlace_del_pdf(mapRespuesta.get("enlace_del_pdf"));
                tO_RespuestaOseSunat.setEnlace_del_xml(mapRespuesta.get("enlace_del_xml"));
                tO_RespuestaOseSunat.setEnlace_del_cdr(mapRespuesta.get("enlace_del_cdr"));
                tO_RespuestaOseSunat.setId_corr_comprobante(idComprobanteGenerado);
                registroInsertado = facturacionElectronicaBusiness.registrandoRespuestaOSE_SUNAT(tO_RespuestaOseSunat);
            }
        }
        return registroInsertado;
    }

    public String envioDocumentoElectronicoNubeFact(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        JSONObject obj = new JSONObject();
        String obtenerComprobantePago_Envio_OSE_SUNAT;
        Boolean registroInsertado = Boolean.FALSE;
        Long idComprobanteGenerado = Util_Request.getLong(request, "idComprobanteGenerado");
        try {
            obtenerComprobantePago_Envio_OSE_SUNAT = this.facturacionElectronicaBusiness.obtenerComprobantePago_Envio_OSE_SUNAT(idComprobanteGenerado);
            if (obtenerComprobantePago_Envio_OSE_SUNAT != null && !obtenerComprobantePago_Envio_OSE_SUNAT.isEmpty()) {
                SSLContext ctx = SSLContext.getInstance("TLSv1.2");
                ctx.init(null, null, null);
                SSLContext.setDefault(ctx);
                HttpClient cliente = new DefaultHttpClient();
                HttpPost post = new HttpPost(this.ruta_OSE);
                post.addHeader("Authorization", "Token token=" + this.token_OSE);
                post.addHeader("Content-Type", "text/plain");
                StringEntity parametros = new StringEntity(obtenerComprobantePago_Envio_OSE_SUNAT, "UTF-8");
                post.setEntity(parametros);

                HttpResponse response = cliente.execute(post);
                BufferedReader rd = new BufferedReader(new InputStreamReader(response.getEntity().getContent()));
                String linea = null;
                Map<String, String> mapRespuesta = new HashMap<String, String>();
                while ((linea = rd.readLine()) != null) {
                    String[] lineaSplit = linea.split("\\|");
                    int longitudLineaSplit = lineaSplit.length;
                    if (lineaSplit != null && longitudLineaSplit > 0) {
                        if (longitudLineaSplit == 1) {
                            mapRespuesta.put(lineaSplit[0], "");
                        } else if (longitudLineaSplit == 2) {
                            mapRespuesta.put(lineaSplit[0], lineaSplit[1]);
                        }
                    }
                }
                if (!mapRespuesta.isEmpty()) {
                    TO_RespuestaOseSunat tO_RespuestaOseSunat = new TO_RespuestaOseSunat();
                    tO_RespuestaOseSunat.setTipo_de_comprobante(Integer.parseInt(mapRespuesta.get("tipo_de_comprobante")));
                    tO_RespuestaOseSunat.setSerie_documento(mapRespuesta.get("serie"));
                    tO_RespuestaOseSunat.setNumero_documento(String.format("%08d", Integer.parseInt(mapRespuesta.get("numero"))));
                    tO_RespuestaOseSunat.setEnlace(mapRespuesta.get("enlace"));
                    tO_RespuestaOseSunat.setAceptada_por_sunat(Boolean.parseBoolean(mapRespuesta.get("aceptada_por_sunat")));
                    tO_RespuestaOseSunat.setSunat_description(mapRespuesta.get("sunat_description"));
                    tO_RespuestaOseSunat.setSunat_note(mapRespuesta.get("sunat_note"));
                    String sunatResponsecode = mapRespuesta.get("sunat_responsecode");
                    if (sunatResponsecode != null && !sunatResponsecode.isEmpty()) {
                        tO_RespuestaOseSunat.setSunat_responsecode(Integer.parseInt(mapRespuesta.get("sunat_responsecode")));
                    }
                    tO_RespuestaOseSunat.setSunat_soap_error(mapRespuesta.get("sunat_soap_error"));
                    tO_RespuestaOseSunat.setEnlace_del_pdf(mapRespuesta.get("enlace_del_pdf"));
                    tO_RespuestaOseSunat.setEnlace_del_xml(mapRespuesta.get("enlace_del_xml"));
                    tO_RespuestaOseSunat.setEnlace_del_cdr(mapRespuesta.get("enlace_del_cdr"));
                    tO_RespuestaOseSunat.setId_corr_comprobante(idComprobanteGenerado);
                    registroInsertado = facturacionElectronicaBusiness.registrandoRespuestaOSE_SUNAT(tO_RespuestaOseSunat);
                    if (registroInsertado) {
                        respuesta.setId(TO_Respuesta.EXITO);
                        respuesta.setMensaje("ENVÍO A OSE SATISFACTORIAMENTE");
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("NO SE ENVÍO A OSE");
                    }
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("MAP RESPUESTA VACÍO");
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("COMPROBANTE DE PAGO PARA ENVÍO DE OSE VACÍO");
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "obtenerDatosComprobantePagoElectParaGenerarleNota.htm")
    public @ResponseBody
    String obtenerDatosComprobantePagoElectParaGenerarleNota(ModelMap model, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String idTipoNotaGenerar = Util_Request.getString(request, "idTipoNotaGenerar");
            String serie = Util_Request.getString(request, "serie");
            String numero = Util_Request.getString(request, "numero");
            Boolean incluirServicios = Util_Request.getBoolean(request, "incluirServicios");
            String[] tiposDocumento = Util_Request.getListStringConSeparador(request, "tiposDocumento", "\\|");
            Parametro paramTipoComprobanteFacturacionElectronica = Parametro.getTipoComprobanteFacturacionElectronica(idTipoNotaGenerar);
            if (paramTipoComprobanteFacturacionElectronica == null) {
                throw new ExceptionFactElectronica("TIPO DE NOTA NO ENCONTRADO.");
            }
            TO_ComprobantePago tocp = facturacionElectronicaBusiness.buscarDatosComprobantePagoElect(serie, numero, incluirServicios, tiposDocumento);
            if (tocp != null) {
                Parametro param = Parametro.getEstadoPagoComprobanteElectronico(tocp.getIdEstado());
                if (param != null) {
                    switch (param) {
                        case idEstadoReciboFE_CANCELADO:
                            if (tocp.getNumInscripcion() == null) {
                                switch (paramTipoComprobanteFacturacionElectronica) {
                                    case idTipoComprobanteFE_NOTA_CREDITO:
                                        throw new ExceptionFactElectronica("COMPROBANTE ELECTRÓNICO ESTÁ " + param.getDescripcion() + ". NO PUEDE GENERARLE MÁS NOTAS.");
                                }

                            }
                            break;
                        case idEstadoReciboFE_ANULADO:
                            throw new ExceptionFactElectronica("COMPROBANTE ELECTRÓNICO ESTÁ " + param.getDescripcion() + ". NO PUEDE GENERARLE MÁS NOTAS.");
                    }
                }
            }
            JsonConfig x = new JsonConfig();
            JSON_Util.registrarValorPorDefecto(x, Integer.class, "");
            respuesta.setData(JSONSerializer.toJSON(tocp, x).toString());
            respuesta.setMensaje("DOCUMENTO ENCONTRADO");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionFactElectronica exfe) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(exfe.toString());
            verlog.warn("obtenerDatosComprobantePagoElectParaGenerarleNota.htm --------- " + exfe.getMessage(), exfe);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N:" + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("obtenerDatosComprobantePagoElectParaGenerarleNota.htm -------> " + ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "GenerarRep_Mac_Comprobante_NumSolitud.htm")
    public @ResponseBody
    String GenerarRep_Comprobante_PagoPorNumSolicitud(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        Long nro_solicitud = Long.parseLong(req.getParameter("nro_solicitud"));
        Map parametros = new HashMap();
        String nombreReporte = "";
        String tipo_archivo = "pdf";
        try {
            TO_ComprobantePago tO_ComprobantePago = this.facturacionElectronicaBusiness.obtenerTOComprobantePagoNumSolicitud(nro_solicitud);
            if (tO_ComprobantePago == null) {
                throw new ExceptionFactElectronica("NO SE ENCONTR&Oacute; RECIBO COLATERAL");
            }
            String nombre_archivo_comprobante = "FACTURA ELECTRÓNICA Nro " + tO_ComprobantePago.getSerie() + "-" + tO_ComprobantePago.getNumero();
            nombreReporte = "Rep_Facelec_Factura";
            parametros.put("COMPROBANTE_ID", tO_ComprobantePago.getId());
            parametros.put("RUC_EPS_GRAU", servicioParametros.getRuc_empresa());
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            visualizarReporteWeb(tipo_archivo, parametros, nombreReporte, req, res, nombre_archivo_comprobante);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
        return "#";
    }
}
