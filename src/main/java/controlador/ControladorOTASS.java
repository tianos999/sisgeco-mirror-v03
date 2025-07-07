/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;
import catastro.delegate.DelegateCatastro;
import comercial.entity.TbReclamo;
import comercial.entity.TbSolicitudServicioReclamo;
import comercial.entity.TbSolicitudServicioReclamoDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicioReclamoRecibos;
import comercial.entity.TbSuministro;
import comercial.helper.BASE64DecodedMultipartFile;
import comercial.helper.Parametro;
import controlmedidores.delegate.GestionDelegate;
import exceptions.ExceptionComercial;
import helper.Fecha;
import helper.JSON_Util;
import helper.QrCodeGenerator;
import helper.Util_Request;
import helperWeb.Utiles_Reporte;
import java.io.InputStream;
import java.math.BigDecimal;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.json.JSONSerializer;
import net.sf.json.JsonConfig;
import org.apache.commons.codec.binary.Base64;
import org.apache.poi.ss.usermodel.Row;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import otass.business.OtassBusinessLocal;
import otass.pojo.TO_PersonaOtass;
import otass.pojo.Ota_TableBeanBinding_Meta_Detalle;
import otass.pojo.Ota_TableBeanBinding_Padron_Visitas;
import otass.pojo.Ota_TableBeanBinding_Personal;
import servicio.AmazonClienteServicio;
import to.TO_Respuesta;
import to.TO_UserSistema;
import servicio.Listas;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.web.bind.annotation.RequestMethod;
import otass.entity.TbProyectoOtassPersonalMeta;
import otass.pojo.Ota_TableBeanBinding_Excel;
import otass.pojo.Ota_TableBeanBinding_Metas;
import otass.pojo.Ota_TableBeanBinding_Padron_Base;
import otass.pojo.Ota_TableBeanBinding_Padron_Base_Detalle;
import otass.pojo.Ota_TableBeanBinding_Proyecto_Otass;
import otass.pojo.Ota_TableBeanBinding_Proyecto_Otass_Zonal;
import to.TO_ObjetoTipo;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import otass.pojo.Ota_TableBeanBinding_Bienes_Servicios;
import otass.pojo.Ota_TableBeanBinding_Documento_Sustento;
import otass.pojo.Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_1;
import otass.pojo.Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_2;
import otass.pojo.Ota_TableBeanBinding_Bienes_Servicios_Metas;
import otass.pojo.Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle;
import otass.pojo.Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_3;
import otass.pojo.Ota_TableBeanBinding_Metas_Total;
import otass.pojo.Ota_TableBeanBinding_Padron;
import otass.pojo.Ota_TableBeanBinding_Padron_Detalle;
import otass.pojo.Ota_TableBeanBinding_Saldo;
import seguridad.servicios.ServicioUsuario;
import servicio.HuaweiClienteServicio;

/**
 *
 * @author Pk
 */
@Controller
@RequestMapping("/seguridadComercial")
public class ControladorOTASS {
    
    @Autowired
    private OtassBusinessLocal otassBusinessLocal;
    @Autowired
    private AmazonClienteServicio amazonClienteServicio;
    @Autowired
    private  Utiles_Reporte utiles_Reporte;    
    @Autowired
    private Listas listas;
    @Autowired
    private GestionDelegate delegateCM;
    @Autowired
    private DelegateCatastro delegateCatastro;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private HuaweiClienteServicio huaweiClienteServicio;
    private static Logger verlog = LoggerFactory.getLogger(ControladorMAC.class);
        
    

    //=============== SUBIR ARCHIVO SIN FORM DATA ===============
    
    @RequestMapping(value = "subirArchivo.htm")
    public @ResponseBody String subirArchivo(HttpServletRequest request) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            System.out.println("======== subirArchivo"); 
            String archivoBase64Aux = Util_Request.getString(request, "archivoBase64");            
            String archivoBase64 = archivoBase64Aux.substring(archivoBase64Aux.indexOf(",") + 1, archivoBase64Aux.length());
            String nombreArchivo = Util_Request.getString(request, "nombreArchivo");
            String extension = Util_Request.getString(request, "extension");
            String contentType = Util_Request.getString(request, "contentType");
            byte[] decodedBytes = Base64.decodeBase64(archivoBase64);
            MultipartFile mf = new BASE64DecodedMultipartFile(decodedBytes, nombreArchivo, extension, contentType); 
            String url = huaweiClienteServicio.uploadFileTos3bucketOtass(mf);
            System.out.println(url);            
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje(url);
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("EXCEPTION", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    //=========== SUBIR ARCHIVO CON FORMDATA =========
    @RequestMapping(value = "subirArchivoFormData.htm")
    public @ResponseBody String subirArchivoFormData(HttpServletRequest request, @RequestParam("archivo") MultipartFile archivo) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            System.out.println("subirArchivoFormData");
            System.out.println("getName: " + archivo.getName()); System.out.println("getOriginalFilename: " + archivo.getOriginalFilename()); System.out.println("getContentType: " + archivo.getContentType());
            String url = huaweiClienteServicio.uploadFileTos3bucketOtass(archivo);
            System.out.println(url);            
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje(url);
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("EXCEPTION", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    // CARGAR ARCHIVO EXCEL CON FORMDATA, FUNCIONA
    @RequestMapping(value = "subirArchivoPadrones.htm")
    public @ResponseBody String subirArchivoPadrones(HttpServletRequest request, @RequestParam("archivo") MultipartFile archivo) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            System.out.println("subirArchivoPadrones");
            InputStream inputStream = archivo.getInputStream();
            Workbook workbook = new XSSFWorkbook(inputStream);
            System.out.println("workbook.getNumberOfSheets(): " + workbook.getNumberOfSheets());
            for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
                Sheet sheet = workbook.getSheetAt(i);
                System.out.println("sheet.getPhysicalNumberOfRows(): " + sheet.getPhysicalNumberOfRows());
                for (int j = 1; j < sheet.getPhysicalNumberOfRows(); j++) { // j = 1 para que no coja el nombre de la columna
                    Row row = sheet.getRow(j);
                    // Acceder a las celdas
                    Integer valorCelda1 = (int) Math.round(row.getCell(0).getNumericCellValue());
//                    String valorCelda1 = String.valueOf(row.getCell(0).getNumericCellValue());
                    System.out.println("valorCelda1 : " + valorCelda1);
//                    String valorCelda12 = row.getCell(1).getStringCellValue();
//                    System.out.println("valorCelda2 : " + valorCelda12);
                }
            }       
            
            String url = huaweiClienteServicio.uploadFileTos3bucketOtass(archivo);
            System.out.println(url);            
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje(url);       
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("EXCEPTION", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    // CARGAR ARCHIVO EXCEL CON FORMDATA
    @RequestMapping(value = "cargarArchivoExcelParaCartaNotificacion.htm")
    public @ResponseBody String cargarArchivoExcelParaCartaNotificacion(@RequestParam("archivo") MultipartFile archivo) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            System.out.println("==== cargarArchivoExcelParaCartaNotificacion");
            System.out.println("getName: " + archivo.getName()); System.out.println("getOriginalFilename: " + archivo.getOriginalFilename()); System.out.println("getContentType: " + archivo.getContentType());
            List<Ota_TableBeanBinding_Excel> lista = new ArrayList<Ota_TableBeanBinding_Excel>();
            InputStream inputStream = archivo.getInputStream();
            Workbook workbook = new XSSFWorkbook(inputStream);
            System.out.println("workbook.getNumberOfSheets(): " + workbook.getNumberOfSheets());
            for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
                Sheet sheet = workbook.getSheetAt(i);
                System.out.println("sheet.getPhysicalNumberOfRows(): " + sheet.getPhysicalNumberOfRows());
                for (int j = 1; j < sheet.getPhysicalNumberOfRows(); j++) {                                        
                    Row row = sheet.getRow(j);
                    Ota_TableBeanBinding_Excel ota_TableBeanBinding_Excel = new Ota_TableBeanBinding_Excel();
                    for (int k = 0; k < row.getPhysicalNumberOfCells(); k++) {
                        Cell cell = row.getCell(k);                        
                        switch (k) {
                            case 0: ota_TableBeanBinding_Excel.setNumInscripcion((long)((int) Math.round(cell.getNumericCellValue()))); break;
                            case 1: ota_TableBeanBinding_Excel.setNombreTitular(cell.getStringCellValue());
                            case 2: ota_TableBeanBinding_Excel.setDireccionPredio(cell.getStringCellValue()); break;
                            default:throw new AssertionError();
                        }                        
//                        if (cell.getCellType() == Cell.CELL_TYPE_NUMERIC) {
//                            Integer valorCelda = (int) Math.round(cell.getNumericCellValue());
//                            System.out.println("Columna " + k + ": " + valorCelda);
//                        } else 
//                            if (cell.getCellType() == Cell.CELL_TYPE_STRING) {
//                            String valorCelda = cell.getStringCellValue();
//                            System.out.println("Columna " + k + ": " + valorCelda);
//                        }
                    }
                    lista.add(ota_TableBeanBinding_Excel);
                }
            }       
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(lista).toString());
            rpta.setMensaje("SE CARGO CORRECTAMENTE EL ARCHIVO");       
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("EXCEPTION", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }                        
    
    @RequestMapping(value = "generarReporteCartasNotificacionTest.htm")
    public @ResponseBody
    String generarReporteCartasNotificacionTest(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        try {
            //Long numInscripcion = Util_Request.getLong(req, "numInscripcion"); 
            String numInscripciones = Util_Request.getString(req, "numInscripcion"); 
            String cuerpoCarta = Util_Request.getString(req, "cuerpoCarta"); 
            String [] arrayNumInscripciones = numInscripciones.split(",");
            System.out.println("======== generarReporteCartasNotificacionTest");           
            
            // FORMA 2
//            Long [] suministros = {76032728L, 7111553L, 76021989L};
            
            List<JasperPrint> listaJasper = new ArrayList<JasperPrint>();
            for (String numInscripcion : arrayNumInscripciones) {                
                Map parametros = new HashMap();
                String rutaCodigoQr = "codigo_qr.png"; 
                QrCodeGenerator.generateQRCode(numInscripcion, rutaCodigoQr, 300, 300);                
                parametros.put("numInscripcion", Long.valueOf(numInscripcion)); 
                parametros.put("rutaCodigoQr", rutaCodigoQr); 
                parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
                JasperPrint jasperPrint = delegateCM.generarReporte("Rep_Ota_Carta_Notificacion_old.jasper", parametros);
                listaJasper.add(jasperPrint); 
            }
            utiles_Reporte.generarReporteWeb("pdf", null, listaJasper, null, req, res, "REPORTECITO");
        } catch (Exception ex) {
            verlog.warn("generarReporteCartasNotificacionTest", ex);
        }
        return "#";
    }

    @RequestMapping(value = "generarReporteCartasNotificacion.htm")
    public @ResponseBody
    String generarReporteCartasNotificacion(HttpServletRequest req, HttpServletResponse res) {
        try {
            System.out.println("======== generarReporteCartasNotificacion");
            String parametros_request = Util_Request.getString(req, "parametros");
            String format = Util_Request.getString(req, "format");
            String asuntoCarta = Util_Request.getString(req, "asuntoCarta");
            String referenciaCarta = Util_Request.getString(req, "referenciaCarta");
            String cuerpoCartaTmp = Util_Request.getString(req, "cuerpoCarta");
            String idActividad = Util_Request.getString(req, "idActividad");
            String desActividad = Util_Request.getString(req, "desActividad");            
            JSONArray array_parametros = JSONArray.fromObject(parametros_request);
            List<JasperPrint> listaJasper = new ArrayList<JasperPrint>();  
            
            System.out.println("cuerpoCartaTmp: " + cuerpoCartaTmp);
            String cuerpoCarta = URLDecoder.decode(cuerpoCartaTmp, "UTF-8");
            System.out.println("cuerpoCartaUtf8: " + cuerpoCarta); 
            
            for (int i = 0; i < array_parametros.size(); i++) {
                JSONObject jSONObject = array_parametros.getJSONObject(i);
                String cuerpoCartaAux = cuerpoCarta;    
                
                Long numInscripcion = Long.valueOf(jSONObject.getString("numInscripcion"));
                String nombreTitular = jSONObject.getString("nombreTitular");
                String direccionPredio = jSONObject.getString("direccionPredio");
                
                Map parametros = new HashMap();
                String rutaCodigoQr = "codigo_qr_"+numInscripcion.toString()+".png";
                JSONObject jsonDataParaQR = new JSONObject();
                jsonDataParaQR.put("numInscripcion", numInscripcion.toString());
                jsonDataParaQR.put("idActividad", idActividad);
                jsonDataParaQR.put("desActividad", desActividad);
                QrCodeGenerator.generateQRCode(jsonDataParaQR.toString(), rutaCodigoQr, 400, 400);

                cuerpoCartaAux = cuerpoCartaAux.replace("{numInscripcion}", numInscripcion.toString());
                cuerpoCartaAux = cuerpoCartaAux.replace("{nombreTitular}", nombreTitular);
                cuerpoCartaAux = cuerpoCartaAux.replace("{direccionPredio}", direccionPredio); 
                
                System.out.println("cuerpoCartaAux: " + cuerpoCartaAux);   
                
                parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
                parametros.put("numInscripcion", numInscripcion);                 
                parametros.put("nombreTitular", nombreTitular); 
                parametros.put("direccionPredio", direccionPredio);  
                parametros.put("asuntoCarta", asuntoCarta);
                parametros.put("referenciaCarta", referenciaCarta);
                parametros.put("cuerpoCarta", cuerpoCartaAux);
                parametros.put("rutaCodigoQr", rutaCodigoQr); 
                
                JasperPrint jasperPrint = delegateCM.generarReporte("Rep_Ota_Carta_Notificacion.jasper", parametros);
                listaJasper.add(jasperPrint);
            }
            utiles_Reporte.generarReporteWeb(format, null, listaJasper, null, req, res, "REPORTE DE CARTAS DE NOTIFICACION");

        } catch (Exception ex) {
            verlog.warn("generarReporteCartasNotificacion", ex);
        }
        return "#";
    }    
    
    //=============== MONITOREO PROYECTO OTASS ===============
    
    @RequestMapping(value = "buscarVisitas.htm")
    public @ResponseBody String buscarVisitas(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {            
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");            
            Long idProyectoOtass = Util_Request.getLong(request, "idProyectoOtass");
            Long idActividad = Util_Request.getLong(request, "idActividad");               
            String idPersona = Util_Request.getString(request, "idPersona");            
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");            
            Date fechaInicio = Util_Request.getDate(request, "fechaInicio");            
            Date fechaFin = Util_Request.getDate(request, "fechaFin");                        
            System.out.println("idProyectoOtass : " + idProyectoOtass + " / fechaInicio: " + fechaInicio + " / fechaFin: " + fechaFin);            
            List<Ota_TableBeanBinding_Padron_Visitas> listaPadronVisita = otassBusinessLocal.buscarVisitas(idProvincia, idDistrito, idProyectoOtass, idActividad, idPersona, numInscripcion, fechaInicio, fechaFin);
            if (listaPadronVisita != null && !listaPadronVisita.isEmpty()) {
                JsonConfig x = new JsonConfig();
                JSON_Util.registrarValorPorDefecto(x, Long.class, "");
                JSON_Util.registrarValorPorDefecto(x, Integer.class, "");
                JSON_Util.registrarValorPorDefecto(x, BigDecimal.class, "");
                respuesta.setMensaje(listaPadronVisita.size() + " VISITA(S) ENCONTRADA(S)");
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(listaPadronVisita, x).toString());
            } else {
                respuesta.setMensaje("NO SE ENCONTRARON VISITAS");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());            
            verlog.warn("buscarVisitas.htm", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "exportarReporteVisitas.htm")
    public @ResponseBody String exportarReporteVisitas(HttpServletRequest request, HttpServletResponse response) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            System.out.println("========= exportarReporteVisitas"); 
            String format = Util_Request.getString(request, "format");
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");            
            Long idProyectoOtass = Util_Request.getLong(request, "idProyectoOtass");          
            Long idActividad = Util_Request.getLong(request, "idActividad");               
            String idPersona = Util_Request.getString(request, "idPersona");          
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");                                    
            Date fechaInicio = Util_Request.getDate(request, "fechaInicio");            
            Date fechaFin = Util_Request.getDate(request, "fechaFin");                        
            System.out.println("idProyectoOtass : " + idProyectoOtass + " / idProvincia: " + idProvincia + " / idDistrito: " + idDistrito);            
            Map parametros = new HashMap();
            if (format.equalsIgnoreCase("xls")) parametros.put("flagExcel", true);
            else if (format.equalsIgnoreCase("pdf")) parametros.put("flagExcel", false);            
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());            
            parametros.put("idProvincia", idProvincia);
            parametros.put("idDistrito", idDistrito);
            parametros.put("idProyectoOtass", idProyectoOtass);            
            parametros.put("idActividad", idActividad);
            parametros.put("idPersona", idPersona);
            parametros.put("numInscripcion", numInscripcion);            
            parametros.put("fechaInicio", fechaInicio);
            parametros.put("fechaFin", fechaFin);            
            utiles_Reporte.generarReporteWeb(format, parametros, null, "Rep_Ota_Monitoreo_Proyecto_Otass_Visitas.jasper", request, response, "REPORTE VISITAS INTERVENCION " + idProyectoOtass);
            otassBusinessLocal.registrarOtassLog(Parametro.idTipoLog_EXPORTAR.getInteger(), "MONITOREO DE PROYECTOS OTASS", null, null, "sp_ota_visitas("+ idProvincia +", "+ idDistrito +", "+ idProyectoOtass + ", "+ idActividad + ", "+ idPersona + ", "+ numInscripcion + ", "+  Fecha.cambiarFormatoInmediato(fechaInicio, Fecha.DATE_FORMAT_DEFAULT) + ", "+  Fecha.cambiarFormatoInmediato(fechaFin, Fecha.DATE_FORMAT_DEFAULT) + ")", null, null, null, null, null, null);
                                
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("exportarReporteVisitas", e);
        }
        return "#";
    }
    
    @RequestMapping(value = "buscarPagosSuministros.htm")
    public @ResponseBody String buscarPagosSuministros(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {            
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");            
            Long idProyectoOtass = Util_Request.getLong(request, "idProyectoOtass");
            Long idActividad = Util_Request.getLong(request, "idActividad");               
            String idPersona = Util_Request.getString(request, "idPersona");            
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");            
            Date fechaInicio = Util_Request.getDate(request, "fechaInicio");            
            Date fechaFin = Util_Request.getDate(request, "fechaFin");                        
            
            List<Ota_TableBeanBinding_Padron_Visitas> listaPadronVisita = otassBusinessLocal.buscarVisitas(idProvincia, idDistrito, idProyectoOtass, idActividad, idPersona, numInscripcion, fechaInicio, fechaFin);
            if (listaPadronVisita != null && !listaPadronVisita.isEmpty()) {
                JsonConfig x = new JsonConfig();
                JSON_Util.registrarValorPorDefecto(x, Long.class, "");
                JSON_Util.registrarValorPorDefecto(x, Integer.class, "");
                JSON_Util.registrarValorPorDefecto(x, BigDecimal.class, "");
                respuesta.setMensaje(listaPadronVisita.size() + " PAGOS(S) ENCONTRADO(S)");
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(listaPadronVisita, x).toString());
            } else {
                respuesta.setMensaje("NO SE ENCONTRARON PAGOS");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());            
            verlog.warn("buscarPagosSuministros.htm", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "exportarReportePagosSuministros.htm")
    public @ResponseBody String exportarReportePagosSuministros(HttpServletRequest request, HttpServletResponse response) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            System.out.println("========= exportarReportePagosSuministros"); 
            String format = Util_Request.getString(request, "format");        
            Long idPadron = Util_Request.getLong(request, "idPadron");                                    
            Date fechaInicio = Util_Request.getDate(request, "fechaInicio");            
            Date fechaFin = Util_Request.getDate(request, "fechaFin");                        
            System.out.println("numPadron : " + idPadron + " / fechaInicio: " + fechaInicio + " / fechaFin: " + fechaFin);            
            Map parametros = new HashMap();
            if (format.equalsIgnoreCase("xls")) parametros.put("flagExcel", true); 
            else if (format.equalsIgnoreCase("pdf")) parametros.put("flagExcel", false);            
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());            
            parametros.put("idPadron", idPadron);            
            parametros.put("fechaInicio", fechaInicio);
            parametros.put("fechaFin", fechaFin);            
            utiles_Reporte.generarReporteWeb(format, parametros, null, "Rep_Ota_Monitoreo_Proyecto_Otass_Pagos_Suministros.jasper", request, response, "REPORTE PAGOS DE PADRON Nro " + idPadron);
            otassBusinessLocal.registrarOtassLog(Parametro.idTipoLog_EXPORTAR.getInteger(), "MONITOREO DE PROYECTOS OTASS", null, null, "sp_ota_pagos_suministros("+ idPadron +", "+ Fecha.cambiarFormatoInmediato(fechaInicio, Fecha.DATE_FORMAT_DEFAULT)  +", "+ Fecha.cambiarFormatoInmediato(fechaFin, Fecha.DATE_FORMAT_DEFAULT)  + ")", null, null, null, null, null, null);
                                
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("exportarReportePagosSuministros", e);
        }
        return "#";
    }

    //======= PROYECTO OTASS =========
    
    @RequestMapping(value = "registrarActualizarProyectoOtass.htm")
    public @ResponseBody String registrarActualizarProyectoOtass(HttpServletRequest request) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            System.out.println("======= registrarActualizarProyectoOtass");
            String registrarActualizar = Util_Request.getString(request, "registrarActualizar");            
            Long idProyectoOtass = Util_Request.getLong(request, "idProyectoOtass");            
            String nombreProyectoOtass = Util_Request.getString(request, "nombreProyectoOtass");            
            String abreviatura = Util_Request.getString(request, "abreviatura");
            String descripcion = Util_Request.getString(request, "descripcion");                        
            String descripcionCorta = Util_Request.getString(request, "descripcionCorta");
            Ota_TableBeanBinding_Proyecto_Otass ota_TableBeanBinding_Proyecto_Otass = otassBusinessLocal.registrarActualizarProyectoOtass(registrarActualizar, idProyectoOtass, nombreProyectoOtass, abreviatura, descripcion, descripcionCorta);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(ota_TableBeanBinding_Proyecto_Otass).toString());
            rpta.setMensaje("SE REGISTRO CORRECTAMENTE");  
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("registrarActualizarProyectoOtass", e);
        }
        return JSONSerializer.toJSON(rpta).toString();    
    }
    
    @RequestMapping(value = "buscarProyectoOtass.htm")
    public @ResponseBody String buscarProyectoOtass(HttpServletRequest request) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            System.out.println("========= buscarProyectoOtass");
            Long idProyectoOtass = Util_Request.getLong(request, "idProyectoOtass");            
            Ota_TableBeanBinding_Proyecto_Otass ota_TableBeanBinding_Proyecto_Otass = otassBusinessLocal.buscarProyectoOtass(idProyectoOtass);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(ota_TableBeanBinding_Proyecto_Otass).toString());
            rpta.setMensaje("SE ENCONTRÓ PROYECTO OTASS");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("buscarProyectoOtass", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    @RequestMapping(value = "eliminarProyectoOtass.htm")
    public @ResponseBody String eliminarProyectoOtass(HttpServletRequest request) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            System.out.println("========= eliminarProyectoOtass");
            Long idProyectoOtass = Util_Request.getLong(request, "idProyectoOtass");
            otassBusinessLocal.eliminarProyectoOtass(idProyectoOtass);            
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(idProyectoOtass.toString());
            rpta.setMensaje("SE ELIMINÓ CORRECTAMENTE EL PROYECTO OTASS");            
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("eliminarProyectoOtass", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    
    //======= PROYECTO OTASS ZONAL =========
    
    @RequestMapping(value = "registrarActualizarProyectoOtassZonal.htm")
    public @ResponseBody String registrarActualizarProyectoOtassZonal(HttpServletRequest request) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            System.out.println("======= registrarActualizarProyectoOtassZonal");
            String registrarActualizar = Util_Request.getString(request, "registrarActualizar");            
            Long idProyectoOtassZonal = Util_Request.getLong(request, "idProyectoOtassZonal");            
            Long idProyectoOtass = Util_Request.getLong(request, "idProyectoOtass");            
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");            
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");            
            Ota_TableBeanBinding_Proyecto_Otass_Zonal ota_TableBeanBinding_Proyecto_Otass_Zonal = otassBusinessLocal.registrarActualizarProyectoOtassZonal(registrarActualizar, idProyectoOtassZonal, idProyectoOtass, idProvincia, idDistrito);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(ota_TableBeanBinding_Proyecto_Otass_Zonal).toString());
            rpta.setMensaje("SE REGISTRO CORRECTAMENTE EL PROYECTO OTASS ZONAL");  
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("registrarActualizarProyectoOtassZonal", e);
        }
        return JSONSerializer.toJSON(rpta).toString();    
    }
    
    @RequestMapping(value = "buscarProyectoOtassZonal.htm")
    public @ResponseBody String buscarProyectoOtassZonal(HttpServletRequest request) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            System.out.println("========= buscarProyectoOtassZonal");
            Long idProyectoOtassZonal = Util_Request.getLong(request, "idProyectoOtassZonal");            
            Ota_TableBeanBinding_Proyecto_Otass_Zonal ota_TableBeanBinding_Proyecto_Otass_Zonal = otassBusinessLocal.buscarProyectoOtassZonal(idProyectoOtassZonal);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(ota_TableBeanBinding_Proyecto_Otass_Zonal).toString());
            rpta.setMensaje("SE ENCONTRÓ PROYECTO OTASS ZONAL");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("buscarProyectoOtassZonal", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    @RequestMapping(value = "eliminarProyectoOtassZonal.htm")
    public @ResponseBody String eliminarProyectoOtassZonal(HttpServletRequest request) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            System.out.println("eliminarProyectoOtassZonal");
            Long idProyectoOtassZonal = Util_Request.getLong(request, "idProyectoOtassZonal");
            otassBusinessLocal.eliminarProyectoOtassZonal(idProyectoOtassZonal);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(idProyectoOtassZonal.toString());
            rpta.setMensaje("SE ELIMINÓ CORRECTAMENTE EL PROYECTO OTASS ZONAL");            
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("eliminarProyectoOtass", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    //======= ACTIVIDADES OTASS =========
    
    @RequestMapping(value = "buscarActividadesOtassParaAutoCom.htm")
    public @ResponseBody String buscarActividadesOtassParaAutoCom(@RequestParam(required = true) Long idProyectoOtass) {
        List<TO_ObjetoTipo> listaActividadesOtass = null;
        try {
            listaActividadesOtass = otassBusinessLocal.buscarActividadesOtassParaAutoCom(idProyectoOtass);
            System.out.println("SIZE. ACTIVIDADES: " + listaActividadesOtass.size());
        } catch (Exception ex) {
            verlog.warn(ex.toString());
        }
        return JSONSerializer.toJSON(listaActividadesOtass).toString();
    }
    
    //=============== PADEON BASE Y PADRON DETALLE ===============
    
    @RequestMapping(value = "registrarActualizarPadron.htm")
    public @ResponseBody String registrarActualizarPadron(HttpServletRequest request) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            System.out.println("======= registrarActualizarPadron _ pk");
            String registrarActualizar = Util_Request.getString(request, "registrarActualizar");            
            Long idPadron = Util_Request.getLong(request, "idPadron");            
            Long idProyectoOtassZonal = Util_Request.getLong(request, "idProyectoOtassZonal");            
            String idPersonaAsignada = Util_Request.getString(request, "idPersonaAsignada");            
            String nombrePadron = Util_Request.getString(request, "nombrePadron");                        
            JSONArray jsonArraySuministros = JSONArray.fromObject(Util_Request.getString(request, "arraySuministros"));            
            Ota_TableBeanBinding_Padron ota_TableBeanBinding_Padron = otassBusinessLocal.registrarActualizarPadron(registrarActualizar, idPadron, idProyectoOtassZonal, idPersonaAsignada, nombrePadron, jsonArraySuministros);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(ota_TableBeanBinding_Padron).toString());
            rpta.setMensaje("SE REGISTRO CORRECTAMENTE");  
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("registrarActualizarPadron", e);
        }
        return JSONSerializer.toJSON(rpta).toString();    
    }
    
    @RequestMapping(value = "buscarPadron.htm")
    public @ResponseBody String buscarPadron(HttpServletRequest request) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            System.out.println("========= buscarPadron");
            Long idPadron = Util_Request.getLong(request, "idPadron");            
            Ota_TableBeanBinding_Padron ota_TableBeanBinding_Padron = otassBusinessLocal.buscarPadron(idPadron);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(ota_TableBeanBinding_Padron).toString());
            rpta.setMensaje("SE ENCONTRÓ PADRON");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("buscarPadron", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    @RequestMapping(value = "buscarPadronesBase.htm")  
    public @ResponseBody String buscarPadronesBase(HttpServletRequest request) throws Exception {              
        TO_Respuesta respuesta = new TO_Respuesta();
        try {            
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");            
            Long idProyectoOtass = Util_Request.getLong(request, "idProyectoOtass");  
            List<Ota_TableBeanBinding_Padron_Base> lista = otassBusinessLocal.buscarPadronesBase(idProvincia, idDistrito, idProyectoOtass);
            if (lista != null && !lista.isEmpty()) {                
                respuesta.setMensaje(lista.size() + " PADRON(S) BASE ENCONTRADO(S)");
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(lista).toString());
            } else {
                respuesta.setMensaje("PROVINCIA, DISTRITO Y PROYECTO NO TIENE PADRONES BASE");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());            
            verlog.warn("buscarPadronesBase.htm", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "buscarPadronBaseDetalles.htm")
    public @ResponseBody String buscarPadronBaseDetalles(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {            
            Long idPadronBase = Util_Request.getLong(request, "idPadronBase");            
            List<Ota_TableBeanBinding_Padron_Base_Detalle> lista = otassBusinessLocal.buscarPadronBaseDetalles(idPadronBase);
            if (lista != null && !lista.isEmpty()) {                
                respuesta.setMensaje(lista.size() + " ELEMENTOS ENCONTRADOS DEL PADRON Nro " + idPadronBase);
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(lista).toString());
            } else {
                respuesta.setMensaje("PADRON NO TIENE DETALLE");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());            
            verlog.warn("buscarPadronBaseDetalles.htm", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "buscarPadrones.htm")  
    public @ResponseBody String buscarPadrones(HttpServletRequest request) throws Exception {              
        TO_Respuesta respuesta = new TO_Respuesta();
        try {            
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");            
            Long idProyectoOtass = Util_Request.getLong(request, "idProyectoOtass");  
            List<Ota_TableBeanBinding_Padron> lista = otassBusinessLocal.buscarPadrones(idProvincia, idDistrito, idProyectoOtass);
            if (lista != null && !lista.isEmpty()) {                
                respuesta.setMensaje(lista.size() + " PADRON(S) ENCONTRADO(S)");
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(lista).toString());
            } else {
                respuesta.setMensaje("PROVINCIA, DISTRITO Y PROYECTO NO TIENE PADRONES");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());            
            verlog.warn("buscarPadrones.htm", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "buscarPadronDetalles.htm")
    public @ResponseBody String buscarPadronDetalles(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {            
            Long idPadron = Util_Request.getLong(request, "idPadron");            
            List<Ota_TableBeanBinding_Padron_Detalle> lista = otassBusinessLocal.buscarPadronDetalles(idPadron);
            if (lista != null && !lista.isEmpty()) {
                JsonConfig x = new JsonConfig();                
                JSON_Util.registrarValorPorDefecto(x, Integer.class, "");
                JSON_Util.registrarValorPorDefecto(x, BigDecimal.class, "");                
                respuesta.setMensaje(lista.size() + " ELEMENTOS ENCONTRADOS DEL PADRON Nro " + idPadron);
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(lista, x).toString());
            } else {
                respuesta.setMensaje("PADRON NO TIENE DETALLE");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());            
            verlog.warn("buscarPadronDetalles.htm", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
        // CARGAR ARCHIVO EXCEL CON FORMDATA
    @RequestMapping(value = "cargarArchivoExcelParaGenerarPatron.htm")
    public @ResponseBody String cargarArchivoExcelParaGenerarPatron(@RequestParam("archivo") MultipartFile archivo) { 
        TO_Respuesta rpta = new TO_Respuesta();
        List<Ota_TableBeanBinding_Excel> lista = null;
        try {             
            System.out.println("==== cargarArchivoExcel");
            System.out.println("getName: " + archivo.getName()); System.out.println("getOriginalFilename: " + archivo.getOriginalFilename()); System.out.println("getContentType: " + archivo.getContentType());            
            List<Long> listaSuministros = new ArrayList<Long>();
            InputStream inputStream = archivo.getInputStream();
            Workbook workbook = new XSSFWorkbook(inputStream);
            System.out.println("workbook.getNumberOfSheets(): " + workbook.getNumberOfSheets());
            for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
                Sheet sheet = workbook.getSheetAt(i);
                System.out.println("sheet.getPhysicalNumberOfRows(): " + sheet.getPhysicalNumberOfRows());
                for (int j = 1; j < sheet.getPhysicalNumberOfRows(); j++) {                                        
                    Row row = sheet.getRow(j);
                    for (int k = 0; k < row.getPhysicalNumberOfCells(); k++) {
                        Cell cell = row.getCell(k);                                                
                        Long numInscripcion = (long)((int) Math.round(cell.getNumericCellValue()));                        
                        listaSuministros.add(numInscripcion);                     
                    }                    
                }
            }     
            lista = otassBusinessLocal.cargarArchivoExcelParaGenerarPatron(listaSuministros);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(lista).toString());
            rpta.setMensaje("SE CARGO CORRECTAMENTE EL ARCHIVO");       
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("cargarArchivoExcelParaGenerarPatron", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
// CARGAR ARCHIVO EXCEL CON FORMDATA
    @RequestMapping(value = "cargarArchivoExcelParaGenerarPatron_OLD.htm")
    public @ResponseBody String cargarArchivoExcelParaGenerarPatron_OLD(@RequestParam("archivo") MultipartFile archivo) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            System.out.println("==== cargarArchivoExcel");
            System.out.println("getName: " + archivo.getName()); System.out.println("getOriginalFilename: " + archivo.getOriginalFilename()); System.out.println("getContentType: " + archivo.getContentType());
            List<Ota_TableBeanBinding_Excel> lista = new ArrayList<Ota_TableBeanBinding_Excel>();
            InputStream inputStream = archivo.getInputStream();
            Workbook workbook = new XSSFWorkbook(inputStream);
            System.out.println("workbook.getNumberOfSheets(): " + workbook.getNumberOfSheets());
            for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
                Sheet sheet = workbook.getSheetAt(i);
                System.out.println("sheet.getPhysicalNumberOfRows(): " + sheet.getPhysicalNumberOfRows());
                for (int j = 1; j < sheet.getPhysicalNumberOfRows(); j++) {                                        
                    Row row = sheet.getRow(j);
                    Ota_TableBeanBinding_Excel ota_TableBeanBinding_Excel = new Ota_TableBeanBinding_Excel();
                    for (int k = 0; k < row.getPhysicalNumberOfCells(); k++) {
                        Cell cell = row.getCell(k);                                                
                        Long numInscripcion = (long)((int) Math.round(cell.getNumericCellValue()));
                        TbSuministro tbSuministro = delegateCatastro.buscarSuministro(numInscripcion, false);
                        ota_TableBeanBinding_Excel.setNumInscripcion(numInscripcion);
                        ota_TableBeanBinding_Excel.setNombreTitular(tbSuministro.getNombreTitularSuministro());
                        ota_TableBeanBinding_Excel.setDireccionPredio(tbSuministro.getDireccionPredio());
                        ota_TableBeanBinding_Excel.setProvincia(servicioUsuario.getDescripcionProvincia(tbSuministro.getIdProvincia()));
                        ota_TableBeanBinding_Excel.setDistrito(servicioUsuario.getDescripcionDistrito(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito()));
                        ota_TableBeanBinding_Excel.setDescCategoria(tbSuministro.getDescCategoria());
                        /*switch (k) {
                            case 0: ota_TableBeanBinding_Excel.setNumInscripcion((long)((int) Math.round(cell.getNumericCellValue()))); break;
                            case 1: ota_TableBeanBinding_Excel.setNombreTitular(cell.getStringCellValue());
                            case 2: ota_TableBeanBinding_Excel.setDireccionPredio(cell.getStringCellValue()); break;
                            default:throw new AssertionError();
                        }*/                       
                    }
                    lista.add(ota_TableBeanBinding_Excel);
                }
            }       
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(lista).toString());
            rpta.setMensaje("SE CARGO CORRECTAMENTE EL ARCHIVO");       
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("cargarArchivoExcelParaGenerarPatron_OLD", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    //=============== PERSONAL OTASS ===============
    
    @RequestMapping(value = "buscarPersonaOtass.htm")
    public @ResponseBody String buscarPersonaOtass(HttpServletRequest request) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            System.out.println("========= buscarPersonaOtass");
            String dni = Util_Request.getString(request, "dni");            
            TO_PersonaOtass tO_PersonaOtass = otassBusinessLocal.buscarPersonaOtass(dni);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(tO_PersonaOtass).toString());
            rpta.setMensaje("SE ENCONTRÓ A PERSONA");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("buscarPersonaOtass", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    @RequestMapping(value = "registrarActualizarPersonaOtass.htm")
    public @ResponseBody String registrarActualizarPersonaOtass(HttpServletRequest request) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            String registrarActualizar = Util_Request.getString(request, "registrarActualizar");            
            String idPersona = Util_Request.getString(request, "idPersona");
            Long idProyectoOtassZonal = Util_Request.getLong(request, "idProyectoOtassZonal");
            Integer idTipoPersonalT = Util_Request.getInt(request, "idTipoPersonalT");
            String idSuperior = Util_Request.getString(request, "idSuperior");
            String fechaInicioTrabajo = Util_Request.getString(request, "fechaInicioTrabajo");
            String fechaFinTrabajo = Util_Request.getString(request, "fechaFinTrabajo");                        
            Boolean flagHabilitado = Util_Request.getBoolean(request, "flagHabilitado");                        
            otassBusinessLocal.registrarActualizarPersonaOtass(registrarActualizar, idPersona, idProyectoOtassZonal, idTipoPersonalT, idSuperior, fechaInicioTrabajo, fechaFinTrabajo, flagHabilitado);
            Ota_TableBeanBinding_Personal otatableBeanBindingPersonal = otassBusinessLocal.consultarTbProyectoOtassPersonalDTO(idPersona);            
            otassBusinessLocal.registrarMetaPersonaOtass(registrarActualizar, otatableBeanBindingPersonal.getIdProyectoOtassPersonal()); 
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(otatableBeanBindingPersonal).toString());
            rpta.setMensaje("SE REGISTRO CORRECTAMENTE A LA PERSONA");  
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("registrarPersonaOtass", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    @RequestMapping(value = "eliminarPersonaOtass.htm")
    public @ResponseBody String eliminarPersonaOtass(HttpServletRequest request) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            String idPersona = Util_Request.getString(request, "idPersona");
            otassBusinessLocal.eliminarPersonaOtass(idPersona);            
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(idPersona);
            rpta.setMensaje("SE ELIMINÓ CORRECTAMENTE A LA PERSONA");            
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("eliminarPersonaOtass", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }    
    
    @RequestMapping(value = "consultarPersonalOtass.htm")
    public @ResponseBody String consultarPersonalOtass(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            List<Ota_TableBeanBinding_Personal> listaPersonalOtass = otassBusinessLocal.consultarListaTbProyectoOtassPersonalDTO();            
            respuesta.setId(TO_Respuesta.EXITO); 
            respuesta.setData(JSONSerializer.toJSON(listaPersonalOtass).toString());
            respuesta.setMensaje(listaPersonalOtass.size() + " RESULTADOS ENCONTRADOS"); 
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());            
            verlog.warn("consultarPersonalOtass.htm", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "consultarPersonaOtass.htm")
    public @ResponseBody String consultarPersonaOtass(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            System.out.println("consultarPersonaOtass");
            String idPersona = Util_Request.getString(request, "idPersona");
            Ota_TableBeanBinding_Personal otatableBeanBindingPersonal = otassBusinessLocal.consultarTbProyectoOtassPersonalDTO(idPersona);            
            respuesta.setId(TO_Respuesta.EXITO); 
            respuesta.setData(JSONSerializer.toJSON(otatableBeanBindingPersonal).toString());
            respuesta.setMensaje("RESULTADO ENCONTRADO "); 
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());            
            verlog.warn("consultarPersonaOtass.htm", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "buscarUsuarioSisgeco.htm")
    public @ResponseBody String buscarUsuarioSisgeco(HttpServletRequest request) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            String dni = Util_Request.getString(request, "dni");
            System.out.println("dni: " + dni);            
            TO_UserSistema tO_UserSistema = otassBusinessLocal.buscarUsuarioSisgeco(dni);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(tO_UserSistema).toString());
            rpta.setMensaje("SE ENCONTRÓ A USUARIO");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("buscarPersonaOtass", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    //================= METAS ============
    @RequestMapping(value = "consultarMetasJQG.htm")
    public @ResponseBody String consultarMetas(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        List<Ota_TableBeanBinding_Metas> listaMetas = null;
        try {
            System.out.println("consultarMetasJQG.htm"); 
            listaMetas = otassBusinessLocal.consultarMetas();
            respuesta.setMensaje(listaMetas.size() + " META(S) ENCONTRADO(S)");
            respuesta.setId(TO_Respuesta.EXITO); 
            respuesta.setData(JSONSerializer.toJSON(listaMetas).toString());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());            
            verlog.warn("consultarMetasJQG.htm", ex); 
        }        
        return JSONSerializer.toJSON(listaMetas).toString();  
    }
            
    @RequestMapping(value = "buscarMetasTotal.htm")
    public @ResponseBody String buscarMetasTotal(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        Ota_TableBeanBinding_Metas_Total ota_TableBeanBinding_Metas_Total = null;
        try {            
            System.out.println("buscarMetasTotal.htm"); 
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");            
            Long idProyectoOtass = Util_Request.getLong(request, "idProyectoOtass");            
            ota_TableBeanBinding_Metas_Total = otassBusinessLocal.buscarMetasTotal(idProvincia, idDistrito, idProyectoOtass);
            respuesta.setMensaje("META(S) TOTALES ENCONTRADO(S)");
            respuesta.setId(TO_Respuesta.EXITO); 
            respuesta.setData(JSONSerializer.toJSON(ota_TableBeanBinding_Metas_Total).toString());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());            
            verlog.warn("buscarMetasTotal.htm", ex); 
        }        
        return JSONSerializer.toJSON(respuesta).toString();  
    }
    
    @RequestMapping(value = "buscarMetas.htm")
    public @ResponseBody String buscarMetas(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        List<Ota_TableBeanBinding_Metas> listaMetas = null;
        try {            
            System.out.println("buscarMetas.htm"); 
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");            
            Long idProyectoOtass = Util_Request.getLong(request, "idProyectoOtass");
            listaMetas = otassBusinessLocal.buscarMetas(idProvincia, idDistrito, idProyectoOtass);
            respuesta.setMensaje(listaMetas.size() + " META(S) ENCONTRADO(S)");
            respuesta.setId(TO_Respuesta.EXITO); 
            respuesta.setData(JSONSerializer.toJSON(listaMetas).toString());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());            
            verlog.warn("buscarMetas.htm", ex); 
        }        
        return JSONSerializer.toJSON(respuesta).toString();  
    }
        
    // METODO USADO CUANDO LA META DETALLE SE CARGABA DANDO CLICK EN EL ID DE MTA DE LA TABLA DE METAS. AHORA SERA CON SUBGRID
    @RequestMapping(value = "buscarMetaDetalles.htm")
    public @ResponseBody String buscarMetaDetalles(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        List<Ota_TableBeanBinding_Meta_Detalle> listaMetaDetalle = null;
        Boolean jqgrid = null;
        try {
            System.out.println("buscarMetaDetalles"); 
            jqgrid = Util_Request.getBoolean(request, "jqgrid");
            Long idMeta = Util_Request.getLong(request, "idMeta");
            listaMetaDetalle = otassBusinessLocal.buscarMetaDetalles(idMeta);
            respuesta.setMensaje(listaMetaDetalle.size() + " DETALLES DE META(S) ENCONTRADO(S)");
            respuesta.setId(TO_Respuesta.EXITO); 
            respuesta.setData(JSONSerializer.toJSON(listaMetaDetalle).toString());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());            
            verlog.warn("buscarMetaDetalles.htm", ex); 
        }
        return JSONSerializer.toJSON(jqgrid ? listaMetaDetalle : respuesta).toString();  
    }
    
    //====== PERSONAL META DETALLE ======
    
    // NO USADO. FORMATO DE HORAS EN SQL NO COMPATIBLE CON EL FORMATO EN HIBERNATE. ADEMAS TRAE MAS DATOS DE TABLAS INNECESARIAS
    @RequestMapping(value = "consultarListaTbProyectoOtassPersonalMetas.htm")
    public @ResponseBody String consultarListaTbProyectoOtassPersonalMetas(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            System.out.println("consultarListaTbProyectoOtassPersonalMetas"); 
            List<TbProyectoOtassPersonalMeta> listaMetas = otassBusinessLocal.obtenerListaTbProyectoOtassPersonalMeta();
            respuesta.setMensaje(listaMetas.size() + " META(S) ENCONTRADO(S)");
            respuesta.setId(TO_Respuesta.EXITO); 
            respuesta.setData(JSONSerializer.toJSON(listaMetas).toString());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());            
            verlog.warn("consultarListaTbProyectoOtassPersonalMetas.htm", ex); 
        }        
        return JSONSerializer.toJSON(respuesta).toString();  
    }
    
    @RequestMapping(value = "buscarMetaDetalles2.htm", method = RequestMethod.GET)
    public @ResponseBody String buscarMetaDetalles2(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        List<Ota_TableBeanBinding_Meta_Detalle> listaMetaDetalle = null; 
        String json = "";
        try {
            System.out.println("buscarMetaDetalles2"); 
            Long idMeta = Util_Request.getLong(request, "idMeta");
            listaMetaDetalle = otassBusinessLocal.buscarMetaDetalles(idMeta);
//            json = "[{\"avanceFinanciero\":120,\"avanceFisico\":12,\"diasPlazo\":30,\"idMetaDetalle\":1,\"metaFinanciera\":1000,\"metaFisica\":100,\"porcentajeAvance\":\"12.00 %\"}]";            
//            System.out.println("JSON: " + json);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());            
            verlog.warn("buscarMetaDetalle2.htm", ex);  
        }
        return JSONSerializer.toJSON(listaMetaDetalle).toString();
    }
            
    @RequestMapping(value = "buscarPersonaOtassParaRegistrarMeta.htm")
    public @ResponseBody String buscarPersonaOtassParaRegistrarMeta(HttpServletRequest request) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            String dni = Util_Request.getString(request, "dni");            
            TO_UserSistema tO_UserSistema = otassBusinessLocal.buscarPersonaOtassParaRegistrarMeta(dni);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(tO_UserSistema).toString());
            rpta.setMensaje("SE ENCONTRÓ A PERSONA");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("buscarPersonaOtass", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }        
    
    @RequestMapping(value = "registrarActualizarMetaDetalle.htm")
    public @ResponseBody String registrarActualizarMetaDetalle(HttpServletRequest request) { 
        TO_Respuesta rpta = new TO_Respuesta();
        Ota_TableBeanBinding_Meta_Detalle ota_TableBeanBinding_Meta_Detalle = null;
        Boolean jqgrid = null;
        try {             
            System.out.println("registrarActualizarMetaDetalle");
            jqgrid = Util_Request.getBoolean(request, "jqgrid");
            String registrarActualizar = Util_Request.getString(request, "oper");                                    
            Long idMeta = Util_Request.getLong(request, "idMeta");
            Long idMetaDetalle = Util_Request.getLong(request, "idMetaDetalle"); 
            Integer metaFisica = Util_Request.getInt(request, "metaFisica");                        
            Double metaFinanciera = Util_Request.getDouble(request, "metaFinanciera");                        
            Integer diasPlazo = Util_Request.getInt(request, "diasPlazo");                                    
            Date fechaInicio = Util_Request.getDate(request, "fechaInicio");                                    
            Date fechaFin = Util_Request.getDate(request, "fechaFin");   
            System.out.println("registrarActualizar: " + registrarActualizar);
            System.out.println("idMetaDetalle: " + idMetaDetalle);
            ota_TableBeanBinding_Meta_Detalle  = otassBusinessLocal.registrarActualizarMetaDetalle(registrarActualizar, idMeta, idMetaDetalle, metaFisica,  metaFinanciera, diasPlazo, fechaInicio, fechaFin);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(ota_TableBeanBinding_Meta_Detalle).toString());
            rpta.setMensaje("SE REGISTRO CORRECTAMENTE EL DETALLE DE META");  
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("registrarActualizarMetaDetalle", e);
        }
        return JSONSerializer.toJSON(jqgrid ? ota_TableBeanBinding_Meta_Detalle : rpta).toString();
    }
    
    @RequestMapping(value = "buscarMetaDetalle.htm")
    public @ResponseBody String buscarMetaDetalle(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            System.out.println("========= buscarMetaDetalle");
            Long idMetaDetalle = Util_Request.getLong(request, "idMetaDetalle");
            Ota_TableBeanBinding_Meta_Detalle ota_TableBeanBinding_Meta_Detalle = otassBusinessLocal.buscarMetaDetalle(idMetaDetalle);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(ota_TableBeanBinding_Meta_Detalle).toString());
            rpta.setMensaje("SE ENCONTRÓ RESULTADO");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("buscarDocumentoSustento", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
        
    @RequestMapping(value = "eliminarMetaDetalle.htm")
    public @ResponseBody String eliminarMetaDetalle(HttpServletRequest request) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            Long idMetaDetalle = Util_Request.getLong(request, "idMetaDetalle");
            otassBusinessLocal.eliminarMetaDetalle(idMetaDetalle);            
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(idMetaDetalle.toString());
            rpta.setMensaje("SE ELIMINÓ CORRECTAMENTE LA META DETALLE");            
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("eliminarMetaDetalle", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    @RequestMapping(value = "exportarReporteEstadisticoEstadoSituacionalFinaciero2.htm")
    public @ResponseBody String exportarReporteEstadisticoEstadoSituacionalFinaciero2(HttpServletRequest request, HttpServletResponse response) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            System.out.println("========= exportarReporteEstadisticoEstadoSituacionalFinaciero2"); 
            String format = Util_Request.getString(request, "format");
            String fileName = Util_Request.getString(request, "fileName");
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");            
            Long idProyectoOtass = Util_Request.getLong(request, "idProyectoOtass");                                  
            System.out.println("idProyectoOtass : " + idProyectoOtass + " / idProvincia: " + idProvincia + " / idDistrito: " + idDistrito);            
             Map parametros = new HashMap();
            if (format.equals("xls")) parametros.put("flagExcel", true);
            else if (format.equals("pdf")) parametros.put("flagExcel", false);            
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());            
            parametros.put("idProvincia", idProvincia);
            parametros.put("idDistrito", idDistrito);
            parametros.put("idProyectoOtass", idProyectoOtass);   
            utiles_Reporte.generarReporteWeb(format, parametros, null, "Rep_Ota_Estado_Situacional_Financiero_2.jasper", request, response, fileName);
            otassBusinessLocal.registrarOtassLog(Parametro.idTipoLog_EXPORTAR.getInteger(), "MANTENIMIENTO DE METAS", null, null, "sp_ota_estadisticos_estado_situacional_financiero_2("+ idProvincia +", "+ idDistrito +", "+ idProyectoOtass + ")", null, null, null, null, null, null);
                                
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("exportarReporteEstadisticoEstadoSituacionalFinaciero2", e);
        }
        return "#";
    }
    
    @RequestMapping(value = "exportarReporteEstadisticoEstadoSituacionalFinaciero3.htm")
    public @ResponseBody String exportarReporteEstadisticoEstadoSituacionalFinaciero3(HttpServletRequest request, HttpServletResponse response) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            System.out.println("========= exportarReporteEstadisticoEstadoSituacionalFinaciero3"); 
            String format = Util_Request.getString(request, "format");
            String fileName = Util_Request.getString(request, "fileName");
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");            
            Long idProyectoOtass = Util_Request.getLong(request, "idProyectoOtass");                                  
            System.out.println("idProyectoOtass : " + idProyectoOtass + " / idProvincia: " + idProvincia + " / idDistrito: " + idDistrito);            
             Map parametros = new HashMap();
            if (format.equals("xls")) parametros.put("flagExcel", true);
            else if (format.equals("pdf")) parametros.put("flagExcel", false);            
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());            
            parametros.put("idProvincia", idProvincia);
            parametros.put("idDistrito", idDistrito);
            parametros.put("idProyectoOtass", idProyectoOtass);   
            utiles_Reporte.generarReporteWeb(format, parametros, null, "Rep_Ota_Estado_Situacional_Financiero_3.jasper", request, response, fileName);
            otassBusinessLocal.registrarOtassLog(Parametro.idTipoLog_EXPORTAR.getInteger(), "MANTENIMIENTO DE METAS", null, null, "sp_ota_estadisticos_estado_situacional_financiero_3("+ idProvincia +", "+ idDistrito +", "+ idProyectoOtass + ")", null, null, null, null, null, null);
                                
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("exportarReporteEstadisticoEstadoSituacionalFinaciero3", e);
        }
        return "#";
    }
    //=======TbProyectoOtassBienesServiciosDetalle =======
    
    @RequestMapping(value = "buscarBienesServiciosMetas.htm")
    public @ResponseBody String buscarBienesServiciosMetas(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        List<Ota_TableBeanBinding_Bienes_Servicios_Metas> listaMetas = null;
        try {            
            System.out.println("buscarBienesServiciosMetas.htm"); 
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");            
            Long idProyectoOtass = Util_Request.getLong(request, "idProyectoOtass");
            listaMetas = otassBusinessLocal.buscarBienesServiciosMetas(idProvincia, idDistrito, idProyectoOtass);
            respuesta.setMensaje(listaMetas.size() + " META(S) BIENES Y SERVICIOS ENCONTRADO(S)");
            respuesta.setId(TO_Respuesta.EXITO); 
            respuesta.setData(JSONSerializer.toJSON(listaMetas).toString());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());            
            verlog.warn("buscarMetasBienesServicios.htm", ex); 
        }        
        return JSONSerializer.toJSON(respuesta).toString();  
    }
    
    @RequestMapping(value = "buscarBienesServiciosMetaDetalles.htm")
    public @ResponseBody String buscarBienesServiciosMetaDetalles(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        List<Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle> listaMetaBienesServiciosDetalle = null;
        Boolean jqgrid = null;
        try {
            System.out.println("buscarMetaBienesServiciosDetalles"); 
            jqgrid = Util_Request.getBoolean(request, "jqgrid");
            Long idBienServicio = Util_Request.getLong(request, "idBienServicio");
            listaMetaBienesServiciosDetalle = otassBusinessLocal.buscarBienesServiciosMetaDetalles(idBienServicio);
            respuesta.setMensaje(listaMetaBienesServiciosDetalle.size() + " DETALLES DE META(S) DE BIENES Y SERVICIOS ENCONTRADO(S)");
            respuesta.setId(TO_Respuesta.EXITO); 
            respuesta.setData(JSONSerializer.toJSON(listaMetaBienesServiciosDetalle).toString());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());            
            verlog.warn("buscarMetaBienesServiciosDetalles.htm", ex); 
        }        
        return JSONSerializer.toJSON(jqgrid ? listaMetaBienesServiciosDetalle : respuesta).toString();  
    }
    
        @RequestMapping(value = "registrarActualizarBienesServiciosMetaDetalle.htm")
    public @ResponseBody String registrarActualizarBienesServiciosMetaDetalle(HttpServletRequest request) { 
        TO_Respuesta rpta = new TO_Respuesta();
        Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle = null;
        Boolean jqgrid = null;
        try {             
            System.out.println("registrarActualizarMetaDetalle");
            jqgrid = Util_Request.getBoolean(request, "jqgrid");
            String registrarActualizar = Util_Request.getString(request, "oper");                                                
            Long idBienServicio = Util_Request.getLong(request, "idBienServicio");
            Long idBienServicioDetalle = Util_Request.getLong(request, "idBienServicioDetalle"); 
            String numDocumento = Util_Request.getString(request, "numDocumento");                                    
            String nombreProveedor = Util_Request.getStringUpper(request, "nombreProveedor");                                   
            Integer metaFisica = Util_Request.getInt(request, "metaFisica");                        
            Double metaFinanciera = Util_Request.getDouble(request, "metaFinanciera");                        
            Integer diasPlazo = Util_Request.getInt(request, "diasPlazo");                                    
            Date fechaInicio = Util_Request.getDate(request, "fechaInicio");                                       
            Date fechaFin = Util_Request.getDate(request, "fechaFin");   
            ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle  = otassBusinessLocal.registrarActualizarBienesServiciosMetaDetalle(registrarActualizar, idBienServicio, idBienServicioDetalle, numDocumento, nombreProveedor, metaFisica, metaFinanciera, diasPlazo, fechaInicio, fechaFin);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle).toString());
            rpta.setMensaje("SE REGISTRO CORRECTAMENTE EL DETALLE DE META DEL BIEN O SERVICIO");  
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("registrarActualizarBienesServiciosMetaDetalle.htm", e);
        }
        return JSONSerializer.toJSON(jqgrid ? ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle : rpta).toString();
    }

    @RequestMapping(value = "buscarBienesServiciosMetaDetalle.htm")
    public @ResponseBody String buscarBienesServiciosMetaDetalle(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            System.out.println("========= buscarBienesServiciosMetaDetalle");
            Long idBienServicioDetalle = Util_Request.getLong(request, "idBienServicioDetalle");
            Ota_TableBeanBinding_Meta_Detalle ota_TableBeanBinding_Meta_Detalle = otassBusinessLocal.buscarMetaDetalle(idBienServicioDetalle);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(ota_TableBeanBinding_Meta_Detalle).toString());
            rpta.setMensaje("SE ENCONTRÓ RESULTADO");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("buscarBienesServiciosMetaDetalle.htm", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "eliminarBienesServiciosMetaDetalle.htm")
    public @ResponseBody String eliminarBienesServiciosMetaDetalle(HttpServletRequest request) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            Long idBienServicioDetalle = Util_Request.getLong(request, "idBienServicioDetalle");
            otassBusinessLocal.eliminarBienesServiciosMetaDetalle(idBienServicioDetalle);            
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(idBienServicioDetalle.toString());
            rpta.setMensaje("SE ELIMINÓ CORRECTAMENTE LA META DETALLE DEL BIEN O SERVICIO");            
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("eliminarBienesServiciosMetaDetalle.htm", e); 
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    //======= TbProyectoOtassDocumentoSustento =========

    @RequestMapping(value = "registrarActualizarDocumentoSustento.htm")
    public @ResponseBody String registrarActualizarDocumentoSustento(HttpServletRequest request, @RequestParam("archivo") MultipartFile archivo) {
    //public @ResponseBody String registrarActualizarDocumentoSustento(HttpServletRequest request) {
        //RequestParam = request.getParameter(name); | @RequestParam("archivo") MultipartFile archivo: es con 
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            System.out.println("======= registrarActualizarDocumentoSustento");
            System.out.println("getName: " + archivo.getName()); System.out.println("getOriginalFilename: " + archivo.getOriginalFilename()); System.out.println("getContentType: " + archivo.getContentType());
            String registrarActualizar = Util_Request.getString(request, "registrarActualizar");
            Integer idTipoDocumentoSustentoT = Util_Request.getInt(request, "idTipoDocumentoSustentoT");
            String codigoDocumentoSustento = Util_Request.getString(request, "codigoDocumentoSustento");
            Date fechaDocumentoSustento = Util_Request.getDate(request, "fechaDocumentoSustento");
            Integer idTipoDocumentoOrigenT = Util_Request.getInt(request, "idTipoDocumentoOrigenT");
            String codigoDocumentoOrigen = Util_Request.getString(request, "codigoDocumentoOrigen");
            Date fechaDocumentoOrigen = Util_Request.getDate(request, "fechaDocumentoOrigen");
            Long idDocumentoSustento = Util_Request.getLong(request, "idDocumentoSustento");
            BigDecimal monto = Util_Request.getBigDecimal(request, "monto");
            String descripcion = Util_Request.getString(request, "descripcion");
            Long idMetaDetalle = Util_Request.getLong(request, "idMetaDetalle");  
            Long idBienServicioDetalle = Util_Request.getLong(request, "idBienServicioDetalle");  
            Ota_TableBeanBinding_Documento_Sustento ota_TableBeanBinding_Documento_Sustento = otassBusinessLocal.registrarActualizarDocumentoSustento(registrarActualizar, idDocumentoSustento, idTipoDocumentoSustentoT, codigoDocumentoSustento, fechaDocumentoSustento, idTipoDocumentoOrigenT, codigoDocumentoOrigen, fechaDocumentoOrigen, monto, descripcion, archivo, idMetaDetalle, idBienServicioDetalle);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(ota_TableBeanBinding_Documento_Sustento).toString());
            rpta.setMensaje("SE REGISTRO CORRECTAMENTE");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("registrarActualizarDocumentoSustento", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarDocumentoSustento.htm")
    public @ResponseBody String buscarDocumentoSustento(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            System.out.println("========= buscarDocumentoSustento");
            Long idDocumentoSustento = Util_Request.getLong(request, "idDocumentoSustento");
            Ota_TableBeanBinding_Documento_Sustento ota_TableBeanBinding_Documento_Sustento = otassBusinessLocal.buscarDocumentoSustento(idDocumentoSustento);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(ota_TableBeanBinding_Documento_Sustento).toString());
            rpta.setMensaje("SE ENCONTRÓ RESULTADO");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("buscarDocumentoSustento", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    @RequestMapping(value = "buscarUltimoDocumentoSustento.htm")
    public @ResponseBody String buscarUltimoDocumentoSustento(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            System.out.println("========= buscarUltimoDocumentoSustento");
            Long idMetaDetalle = Util_Request.getLong(request, "idMetaDetalle");
            Long idBienServicioDetalle = Util_Request.getLong(request, "idBienServicioDetalle");
            Ota_TableBeanBinding_Documento_Sustento ota_TableBeanBinding_Documento_Sustento = otassBusinessLocal.buscarUltimoDocumentoSustento(idMetaDetalle, idBienServicioDetalle);
            if(ota_TableBeanBinding_Documento_Sustento != null){
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setData(JSONSerializer.toJSON(ota_TableBeanBinding_Documento_Sustento).toString());
                rpta.setMensaje("SE ENCONTRÓ DATOS DE ÚLTIMO DOCUMENTO ORIGEN");
            } else{
                rpta.setId(TO_Respuesta.FRACASO);                
                rpta.setMensaje("NO SE ENCONTRÓ DATOS DE ÚLTIMO DOCUMENTO ORIGEN");
            }            
        } catch (ExceptionComercial e) { 
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("buscarDocumentoSustento", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "eliminarDocumentoSustento.htm")
    public @ResponseBody String eliminarDocumentoSustento(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            System.out.println("========= eliminarDocumentoSustento");
            Long idDocumentoSustento = Util_Request.getLong(request, "idDocumentoSustento");
            otassBusinessLocal.eliminarDocumentoSustento(idDocumentoSustento);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(idDocumentoSustento.toString());
            rpta.setMensaje("SE ELIMINÓ CORRECTAMENTE EL DOCUMENTO SUSTENTO");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("eliminarDocumentoSustento", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }        
    
    @RequestMapping(value = "estadisticosEstadoSituacionalFinanciero1.htm")
    public @ResponseBody String estadisticosEstadoSituacionalFinanciero1(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        List<Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_1> lista = null;
        try {            
            System.out.println("estadisticosEstadoSituacionalFinanciero1.htm"); 
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");            
            Long idProyectoOtass = Util_Request.getLong(request, "idProyectoOtass");            
            lista = otassBusinessLocal.estadisticosEstadoSituacionalFinanciero1(idProvincia, idDistrito, idProyectoOtass);
            respuesta.setMensaje("ESTADISTICO 1 GENERADO");
            respuesta.setId(TO_Respuesta.EXITO); 
            respuesta.setData(JSONSerializer.toJSON(lista).toString());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());            
            verlog.warn("estadisticosEstadoSituacionalFinanciero1.htm", ex); 
        }        
        return JSONSerializer.toJSON(respuesta).toString();  
    }
    
    @RequestMapping(value = "estadisticosEstadoSituacionalFinanciero2.htm")
    public @ResponseBody String estadisticosEstadoSituacionalFinanciero2(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        List<Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_2> lista = null;
        try {            
            System.out.println("estadisticosEstadoSituacionalFinanciero2.htm"); 
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");            
            Long idProyectoOtass = Util_Request.getLong(request, "idProyectoOtass");            
            lista = otassBusinessLocal.estadisticosEstadoSituacionalFinanciero2(idProvincia, idDistrito, idProyectoOtass);
            respuesta.setMensaje("ESTADISTICO 2 GENERADO");
            respuesta.setId(TO_Respuesta.EXITO); 
            respuesta.setData(JSONSerializer.toJSON(lista).toString());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());            
            verlog.warn("estadisticosEstadoSituacionalFinanciero2.htm", ex); 
        }        
        return JSONSerializer.toJSON(respuesta).toString();  
    }
    
    @RequestMapping(value = "estadisticosEstadoSituacionalFinanciero3.htm")
    public @ResponseBody String estadisticosEstadoSituacionalFinanciero3(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        List<Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_3> lista = null;
        try {            
            System.out.println("estadisticosEstadoSituacionalFinanciero3.htm"); 
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");            
            Long idProyectoOtass = Util_Request.getLong(request, "idProyectoOtass");            
            lista = otassBusinessLocal.estadisticosEstadoSituacionalFinanciero3(idProvincia, idDistrito, idProyectoOtass);
            respuesta.setMensaje("ESTADISTICO 3 GENERADO");
            respuesta.setId(TO_Respuesta.EXITO); 
            respuesta.setData(JSONSerializer.toJSON(lista).toString());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());            
            verlog.warn("estadisticosEstadoSituacionalFinanciero3.htm", ex); 
        }        
        return JSONSerializer.toJSON(respuesta).toString();  
    }
    
    //======= TbProyectoOtassBienesServicios =========

    @RequestMapping(value = "registrarActualizarBienesServicios.htm")
    public @ResponseBody String registrarActualizarBienesServicios(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            System.out.println("======= registrarActualizarBienesServicios");
            String registrarActualizar = Util_Request.getString(request, "registrarActualizar");
            Long idBienServicio = Util_Request.getLong(request, "idBienServicio");
            Integer idTipoBienServcioT = Util_Request.getInt(request, "idTipoBienServcioT");
            String d = Util_Request.getString(request, "descripcion");
            Long idProyectoOtassZonal = Util_Request.getLong(request, "idProyectoOtassZonal");
            Integer totalMetaFisica = Util_Request.getInt(request, "totalMetaFisica");
            Integer idUnidadMedidaMetaFisicaT = Util_Request.getInt(request, "idUnidadMedidaMetaFisicaT");
            BigDecimal totalMetaFinanciera = Util_Request.getBigDecimal(request, "totalMetaFinanciera");            
            Ota_TableBeanBinding_Bienes_Servicios ota_TableBeanBinding_Bienes_Servicios = otassBusinessLocal.registrarActualizarBienesServicios(registrarActualizar, idBienServicio, idTipoBienServcioT, d, idProyectoOtassZonal, totalMetaFisica, idUnidadMedidaMetaFisicaT, totalMetaFinanciera);            
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(ota_TableBeanBinding_Bienes_Servicios).toString());
            rpta.setMensaje("SE REGISTRO CORRECTAMENTE");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("registrarActualizarBienesServicios", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarBienesServicios.htm")
    public @ResponseBody String buscarBienesServicios(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            System.out.println("========= buscarBienesServicios");
            Long idBienServicio = Util_Request.getLong(request, "idBienServicio");
            Ota_TableBeanBinding_Bienes_Servicios ota_TableBeanBinding_Bienes_Servicios = otassBusinessLocal.buscarBienesServicios(idBienServicio);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(ota_TableBeanBinding_Bienes_Servicios).toString());
            rpta.setMensaje("SE ENCONTRÓ RESULTADO");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("buscarBienesServicios", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "eliminarBienesServicios.htm")
    public @ResponseBody String eliminarBienesServicios(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            System.out.println("========= eliminarBienesServicios");
            Long idBienServicio = Util_Request.getLong(request, "idBienServicio");
            otassBusinessLocal.eliminarBienesServicios(idBienServicio);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(idBienServicio.toString());
            rpta.setMensaje("SE ELIMINÓ CORRECTAMENTE EL BIENES SERVICIOS");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("eliminarBienesServicios", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    //======= TbProyectoOtassSaldo =========

    @RequestMapping(value = "registrarActualizarSaldo.htm")
    public @ResponseBody String registrarActualizarSaldo(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            System.out.println("======= registrarActualizarSaldo");
            String registrarActualizar = Util_Request.getString(request, "registrarActualizar");
            Long idSaldo = Util_Request.getLong(request, "idSaldo");
            Integer idTipoSaldoT = Util_Request.getInt(request, "idTipoSaldoT");
            Integer idTipoPersonalT = Util_Request.getInt(request, "idTipoPersonalT");
            Integer idTipoBienServicioT = Util_Request.getInt(request, "idTipoBienServicioT");
            Long idProyectoOtassZonal = Util_Request.getLong(request, "idProyectoOtassZonal");
            String descripcion = Util_Request.getString(request, "descripcion");
            Integer totalMetaFisica = Util_Request.getInt(request, "totalMetaFisica");
            Integer idUnidadMedidaMetaFisicaT = Util_Request.getInt(request, "idUnidadMedidaMetaFisicaT");
            BigDecimal totalMetaFinanciera = Util_Request.getBigDecimal(request, "totalMetaFinanciera");
            Ota_TableBeanBinding_Saldo ota_TableBeanBinding_Saldo = otassBusinessLocal.registrarActualizarSaldo(registrarActualizar, idSaldo, idTipoSaldoT, idTipoPersonalT, idTipoBienServicioT, idProyectoOtassZonal, descripcion, totalMetaFisica, idUnidadMedidaMetaFisicaT, totalMetaFinanciera);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(ota_TableBeanBinding_Saldo).toString());
            rpta.setMensaje("SE REGISTRO CORRECTAMENTE");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("registrarActualizarSaldo", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    @RequestMapping(value = "buscarSaldos.htm")
    public @ResponseBody String buscarSaldos(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            System.out.println("========= buscarSaldos");            
            List<Ota_TableBeanBinding_Saldo> lista_ota_TableBeanBinding_Saldo = otassBusinessLocal.buscarSaldos();
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(lista_ota_TableBeanBinding_Saldo).toString());
            rpta.setMensaje(lista_ota_TableBeanBinding_Saldo.size() + " SALDO(S) ECONTRADOS");            
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("buscarSaldos.htm", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    @RequestMapping(value = "buscarSaldo.htm")
    public @ResponseBody String buscarSaldo(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            System.out.println("========= buscarSaldo");
            Long idSaldo = Util_Request.getLong(request, "idSaldo");
            Ota_TableBeanBinding_Saldo ota_TableBeanBinding_Saldo = otassBusinessLocal.buscarSaldo(idSaldo);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(ota_TableBeanBinding_Saldo).toString());
            rpta.setMensaje("SE ENCONTRÓ RESULTADO");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("buscarSaldo", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "eliminarSaldo.htm")
    public @ResponseBody String eliminarSaldo(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            System.out.println("========= eliminarSaldo");
            Long idSaldo = Util_Request.getLong(request, "idSaldo");
            otassBusinessLocal.eliminarSaldo(idSaldo);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(idSaldo.toString());
            rpta.setMensaje("SE ELIMINÓ CORRECTAMENTE EL SALDO");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("eliminarSaldo", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    //=============================================================
    
    
//    @RequestMapping(value = "registrarActualizarDocumentoSustento.htm")
    @RequestMapping(value = "pruebaSubirArchivoObs.htm")
    public @ResponseBody String pruebaSubirArchivoObs(HttpServletRequest request, @RequestParam("archivo") MultipartFile archivo) {
    //public @ResponseBody String registrarActualizarDocumentoSustento(HttpServletRequest request) {
        //RequestParam = request.getParameter(name); | @RequestParam("archivo") MultipartFile archivo: es con 
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            System.out.println("======= pruebaSubirArchivoObs");
            System.out.println("getName: " + archivo.getName()); System.out.println("getOriginalFilename: " + archivo.getOriginalFilename()); System.out.println("getContentType: " + archivo.getContentType()); 
            Ota_TableBeanBinding_Documento_Sustento ota_TableBeanBinding_Documento_Sustento = otassBusinessLocal.pruebaSubirArchivoObs(archivo);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(ota_TableBeanBinding_Documento_Sustento).toString());
            rpta.setMensaje("SE REGISTRO CORRECTAMENTE");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("pruebaSubirArchivoObs", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
}
