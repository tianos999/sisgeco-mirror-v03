/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import catastro.delegate.DelegateCatastro;
import comercial.entity.TbAfiliadoPagoProgramadoVisanet;
import comercial.entity.TbAmbitoTarifario;
import comercial.entity.TbAmbitoTarifarioCategoria;
import comercial.entity.TbAsientosInterface;
import comercial.entity.TbAsientosInterfacePK;
import comercial.entity.TbAvanceCicloConsumoImporte;
import comercial.entity.TbCategoria;
import comercial.entity.TbConceptos;
import comercial.entity.TbCronogramaFacturacion;
import comercial.entity.TbCronogramaFacturacionPK;
import comercial.entity.TbDistritoAmbitoTarifario;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbImpresionDuplicadosRecibos;
import comercial.entity.TbNota;
import comercial.entity.TbParametros;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPeriodoEstadoDistrito;
import comercial.entity.TbPeriodoEstadoDistritoSimuladorFacturacion;
import comercial.entity.TbPeriodoPK;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbRutaReparto;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServiciosSolicitados;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministroTitular;
import comercial.entity.TbSuministrosReciboDigital;
import comercial.helper.Parametro;
import static comercial.helper.Parametro.IdTipoServicioT_AGUA;
import static comercial.helper.Parametro.IdTipoServicioT_AGUA_Y_DESAGUE;
import static comercial.helper.Parametro.IdTipoServicioT_DESAGUE;
import comercial.helper.ParametroErrores;
import controlador.remoting.ControladorSOA;
import controlmedidores.delegate.GestionDelegate;
import exceptions.ExceptionAdministrarTablas;
import exceptions.ExceptionComercial;
import exceptions.ExceptionCronogramaFacturacion;
import facturacion.delegate.DelegateFacturacion;
import helper.Fecha;
import helper.Funciones;
import helper.Util_Request;
import helper.Utiles_Convert_Entidad_TO;
import helperWeb.Utiles_Reporte;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mac.delegate.DelegateMAC;
import medicion.delegate.DelegateMedicion;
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
import net.sf.json.processors.DefaultDefaultValueProcessor;
import net.sf.json.processors.JsonValueProcessor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import otass.pojo.Ota_TableBeanBinding_Excel;
import pojo.AmbitoTarifarioCategoriaVolumenesAsignados_TO;
import pojo.CronogramaFacturacion;
import pojo.DatosSuministroReciboDigital;
import pojo.Desabastecimientos;
import pojo.DetalleServConc;
import pojo.ImporteGeneradosConsumoCategoria;
import pojo.ImporteGeneradosSuministro;
import pojo.NotaCobranza;
import pojo.ReciboFacCol;
import pojo.RecibosRefacturadosPorReclamo;
import pojo.SuministroParaEnvioReciboPorSMS;
import pojo.TablaBeanBinding_Conceptos;
import pojo.TableBeanBinding_SuministroMensajesReciboFacturacion;
import pojo.Table_Lecturas_Telemetria_Suministro;
import pojo.fa_TableBeanBinding_Importes_PreFacturacion;
import pojo.fa_TableBeanBinding_Recibo_Facturacion_Flag;
import recaudacion.delegate.DelegateRecaudacion;
import reclamos.delegate.DelegateReclamos;
import seguridad.servicios.ServicioUsuario;
import servicio.ProcesosComerciales;
import servicio.ServicioDescObjetoTipo;
import servicio.ServicioFiltroListas;
import servicio.ServicioListas;
import sisgeco.impresor.gui.main.InicioRemoto;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import sisgeco.seguridad.entity.TbRoles;
import to.ResponseAfiliaciacionVisanet;
import to.TO_AmbitoTarifario;
import to.TO_AmbitoTarifarioCategoria;
import to.TO_AmbitoTarifarioCategoriaVolumenesAsignados;
import to.TO_AmbitoTarifarioTarifa;
import to.TO_Cargo;
import to.TO_Categoria;
import to.TO_Concepto;
import to.TO_InfoImprimirReciboFacturacion;
import to.TO_Informacion_Suministro;
import to.TO_ObjetoTipo;
import to.TO_ReciboFacturacion;
import to.TO_Respuesta;
import to.TO_SuministroCargos;
import to.TO_SuministroHeader;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.util.PDFMergerUtility;
import pojo.InfoSuministroReciboDigital;
import pojo.TableBeanBinding_Reclamo;

@Controller
@RequestMapping("/seguridadComercial")
public class ControladorFacturacion {

    private DelegateMedicion delegateMedicion;
    private ServicioListas servicioListas;
    private ServicioFiltroListas servicioFiltroListas;
    private DelegateCatastro delegateCatastro;
    private GestionDelegate delegateCM;
    private DelegateFacturacion delegateFacturacion;
    private ProcesosComerciales procesosComerciales;
    @Autowired
    private DelegateRecaudacion delegateRecaudacion;
    @Autowired
    private DelegateMAC delegateMAC;
    private ServicioDescObjetoTipo servicioDescObjetoTipo;
    private String dir_recibo;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private DelegateReclamos delegateReclamos;
    @Autowired
    private SeguridadDelegate seguridadDelegate;
    @Autowired
    private  Utiles_Reporte utiles_Reporte;
    
    private static Logger verlog = LoggerFactory.getLogger(ControladorFacturacion.class);

    public String getDir_recibo() {
        return dir_recibo;
    }

    public void setDir_recibo(String dir_recibo) {
        this.dir_recibo = dir_recibo;
    }

    public ProcesosComerciales getProcesosComerciales() {
        return procesosComerciales;
    }

    public void setProcesosComerciales(ProcesosComerciales procesosComerciales) {
        this.procesosComerciales = procesosComerciales;
    }

    public ServicioDescObjetoTipo getServicioDescObjetoTipo() {
        return servicioDescObjetoTipo;
    }

    public void setServicioDescObjetoTipo(ServicioDescObjetoTipo servicioDescObjetoTipo) {
        this.servicioDescObjetoTipo = servicioDescObjetoTipo;
    }

    public ServicioFiltroListas getServicioFiltroListas() {
        return servicioFiltroListas;
    }

    public void setServicioFiltroListas(ServicioFiltroListas servicioFiltroListas) {
        this.servicioFiltroListas = servicioFiltroListas;
    }

    public DelegateMedicion getDelegateMedicion() {
        return delegateMedicion;
    }

    public void setDelegateMedicion(DelegateMedicion delegateMedicion) {
        this.delegateMedicion = delegateMedicion;
    }

    public GestionDelegate getDelegateCM() {
        return delegateCM;
    }

    public void setDelegateCM(GestionDelegate delegateCM) {
        this.delegateCM = delegateCM;
    }

    public DelegateCatastro getDelegateCatastro() {
        return delegateCatastro;
    }

    public void setDelegateCatastro(DelegateCatastro delegateCatastro) {
        this.delegateCatastro = delegateCatastro;
    }

    public ServicioListas getServicioListas() {
        return servicioListas;
    }

    public void setServicioListas(ServicioListas servicioListas) {
        this.servicioListas = servicioListas;
    }

    public DelegateFacturacion getDelegateFacturacion() {
        return delegateFacturacion;
    }

    public void setDelegateFacturacion(DelegateFacturacion delegateFacturacion) {
        this.delegateFacturacion = delegateFacturacion;
    }

    @PostConstruct
    public void localizarControladorFacturacion() {
        ControladorSOA.setMiControladorFacturacion(this);
    }

    @RequestMapping(value = "emitirRecibos.htm")
    public @ResponseBody
    String emitirRecibos(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idCiclo = Util_Request.getInt(request, "idCiclo");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            int idSector = Util_Request.getInt(request, "idSector");
            String archivo = delegateFacturacion.bajarRecibosFacturacionParaImpresion(idProvincia, idDistrito, idCiclo, anio, mes, idSector);
            if (archivo != null && archivo.trim().length() > 0) {
                File miDir = new File(archivo);
                String comando = "tar -C " + dir_recibo + " -czvf " + miDir.getAbsolutePath() + ".tar.gz " + miDir.getName();
                //String comando = "tar -czvf " + miDir.getAbsolutePath() + ".tar.gz " + miDir.getAbsolutePath();
                Process process = Runtime.getRuntime().exec(comando);
                process.waitFor();
                enviarArchivoComprimidoWeb(request, res, miDir.getAbsolutePath() + ".tar.gz");
                verlog.debug("ARCHIVO ELIMINADO: " + miDir.delete());
            }
        } catch (Exception e) {
            verlog.warn("emitirRecibos.htm", e);
        }
        return "#";
    }

    @RequestMapping(value = "emitirRecibosBancos.htm")
    public @ResponseBody
    String emitirRecibosBancos(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idCiclo = Util_Request.getInt(request, "idCiclo");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            String archivo = delegateFacturacion.bajarRecibosFacturacionParaImpresionBancos(idProvincia, idDistrito, idCiclo, anio, mes);
            if (archivo != null && archivo.trim().length() > 0) {
                File miDir = new File(archivo);
                String comando = "tar -C " + dir_recibo + " -czvf " + miDir.getAbsolutePath() + ".tar.gz " + miDir.getName();
                //String comando = "tar -czvf " + miDir.getAbsolutePath() + ".tar.gz " + miDir.getAbsolutePath();
                Process process = Runtime.getRuntime().exec(comando);
                process.waitFor();
                enviarArchivoComprimidoWeb(request, res, miDir.getAbsolutePath() + ".tar.gz");
                verlog.debug("ARCHIVO ELIMINADO: " + miDir.delete());
            }
        } catch (Exception e) {
            verlog.warn("emitirRecibos.htm", e);
        }
        return "#";
    }

    private void enviarArchivoComprimidoWeb(HttpServletRequest req, HttpServletResponse res, String fileName) {
        try {
            File miFile = new File(fileName);
            res.setHeader("Content-Disposition", "attachment; filename=\"" + miFile.getName() + "\";");
            res.setContentType("application/x-gzip");

            FileInputStream fis = new FileInputStream(miFile);
            byte[] band = new byte[4096];
            int leidos = -1;
            while ((leidos = fis.read(band)) != -1) {
                res.getOutputStream().write(band, 0, leidos);
            }
            res.getOutputStream().flush();
            res.getOutputStream().close();
            fis.close();
            if (miFile.exists()) {
                verlog.debug("Proceso concluido de generacion de archivo sqlite");
                //verlog.debug("SE ELIMIN&Oacute; ARCHIVO COMPRIMIDO TEMPORAL: " + miFile.delete());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void eliminarArchivo(File miDirectorioTemporal) {
        File[] arrayArchivos = miDirectorioTemporal.listFiles();
        if (arrayArchivos != null) {
            for (File archi : arrayArchivos) {
                if (archi.isDirectory()) {
                    eliminarArchivo(archi);
                }
                archi.delete();
            }
        }
    }

    @RequestMapping(value = "registrarProgramaFacturacion.htm")
    public @ResponseBody
    String registrarProgramaFacturacion(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idCiclo = Util_Request.getInt(request, "idCiclo");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");

            String fecha_inicio_toma_lecturas = Util_Request.getString(request, "fecha_inicio_toma_lecturas");
            String fecha_fin_toma_lecturas = Util_Request.getString(request, "fecha_fin_toma_lecturas");
            String fecha_facturacion = Util_Request.getString(request, "fecha_facturacion");
            String fecha_inicio_cortes = Util_Request.getString(request, "fecha_inicio_cortes");
            String fecha_fin_cortes = Util_Request.getString(request, "fecha_fin_cortes");
            String fecha_inicio_ciclo = Util_Request.getString(request, "fecha_inicio_ciclo");
            String fecha_fin_ciclo = Util_Request.getString(request, "fecha_fin_ciclo");
            String fecha_venc_recibos = Util_Request.getString(request, "fecha_venc_recibos");
            String fecha_venc_recibos_convenio = Util_Request.getString(request, "fecha_venc_recibos_convenio");
            String fecha_inicio_emision_recibos = Util_Request.getString(request, "fecha_inicio_emision_recibos");
            String fecha_fin_emision_recibos = Util_Request.getString(request, "fecha_fin_emision_recibos");
            //String fecha_acuerdo = Util_Request.getStringParameter(request, "fecha_acuerdo");

            CronogramaFacturacion cf = new CronogramaFacturacion();

            cf.setIdDistrito(idDistrito);
            cf.setIdProvincia(idProvincia);
            cf.setCiclo(idCiclo);
            cf.setAnio(anio);
            cf.setMes(mes);
            cf.setFechaInicioCiclo(Fecha.getDate(fecha_inicio_ciclo));
            cf.setFechaFinCiclo(Fecha.getDate(fecha_fin_ciclo));
            cf.setFechaFacturacion(Fecha.getDate(fecha_facturacion));
            cf.setFechaFinCortes(Fecha.getDate(fecha_fin_cortes));
            cf.setFechaFinTomaLecturas(Fecha.getDate(fecha_fin_toma_lecturas));
            cf.setFechaInicioCortes(Fecha.getDate(fecha_inicio_cortes));
            cf.setFechaInicioTomaLecturas(Fecha.getDate(fecha_inicio_toma_lecturas));
            cf.setFechaVencimientoRecibos(Fecha.getDate(fecha_venc_recibos));
            cf.setFechaVencimientoRecibosConvenio(Fecha.getDate(fecha_venc_recibos_convenio));
            cf.setFechaInicioEmisionRecibos(Fecha.getDate(fecha_inicio_emision_recibos));
            cf.setFechaFinEmisionRecibos(Fecha.getDate(fecha_fin_emision_recibos));

            delegateFacturacion.registrarCronogramaFacturacion(cf);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("EL CRONOGRAMA DE FACTURACI&Oacute;N SE HA REGISTRADO SATISFACTORIAMENTE");
        } catch (ExceptionCronogramaFacturacion e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
            verlog.warn(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "actualizarProgramaFacturacion.htm")
    public @ResponseBody
    String actualizarProgramaFacturacion(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idCiclo = Util_Request.getInt(request, "idCiclo");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");

            String fecha_inicio_toma_lecturas = Util_Request.getString(request, "fecha_inicio_toma_lecturas");
            String fecha_fin_toma_lecturas = Util_Request.getString(request, "fecha_fin_toma_lecturas");
            String fecha_facturacion = Util_Request.getString(request, "fecha_facturacion");
            String fecha_inicio_cortes = Util_Request.getString(request, "fecha_inicio_cortes");
            String fecha_fin_cortes = Util_Request.getString(request, "fecha_fin_cortes");
            String fecha_inicio_ciclo = Util_Request.getString(request, "fecha_inicio_ciclo");
            String fecha_fin_ciclo = Util_Request.getString(request, "fecha_fin_ciclo");
            String fecha_venc_recibos = Util_Request.getString(request, "fecha_venc_recibos");
            String fecha_venc_recibos_convenio = Util_Request.getString(request, "fecha_venc_recibos_convenio");
            String fecha_inicio_emision_recibos = Util_Request.getString(request, "fecha_inicio_emision_recibos");
            String fecha_fin_emision_recibos = Util_Request.getString(request, "fecha_fin_emision_recibos");

            CronogramaFacturacion cf = new CronogramaFacturacion();

            cf.setIdDistrito(idDistrito);
            cf.setIdProvincia(idProvincia);
            cf.setCiclo(idCiclo);
            cf.setAnio(anio);
            cf.setMes(mes);
            cf.setFechaInicioCiclo(Fecha.getDate(fecha_inicio_ciclo));
            cf.setFechaFinCiclo(Fecha.getDate(fecha_fin_ciclo));
            cf.setFechaFacturacion(Fecha.getDate(fecha_facturacion));
            cf.setFechaFinCortes(Fecha.getDate(fecha_fin_cortes));
            cf.setFechaFinTomaLecturas(Fecha.getDate(fecha_fin_toma_lecturas));
            cf.setFechaInicioCortes(Fecha.getDate(fecha_inicio_cortes));
            cf.setFechaInicioTomaLecturas(Fecha.getDate(fecha_inicio_toma_lecturas));
            cf.setFechaVencimientoRecibos(Fecha.getDate(fecha_venc_recibos));
            cf.setFechaVencimientoRecibosConvenio(Fecha.getDate(fecha_venc_recibos_convenio));
            cf.setFechaInicioEmisionRecibos(Fecha.getDate(fecha_inicio_emision_recibos));
            cf.setFechaFinEmisionRecibos(Fecha.getDate(fecha_fin_emision_recibos));

            delegateFacturacion.actualizarCronograma(cf);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("EL CRONOGRAMA DE FACTURACI&Oacute;N SE HA ACTUALIZADO SATISFACTORIAMENTE");
        } catch (ExceptionCronogramaFacturacion e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
            verlog.warn(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    public void visualizarReporteWeb(Map parametros, String nomReporte, HttpServletRequest req, HttpServletResponse res, String fileName) {
        try {
            String name = (fileName != null && fileName != "") ? fileName : "reporte";
            this.generarReporteWeb("pdf", parametros, nomReporte + ".jasper", req, res, name);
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
            }
            if (exporter != null) {
                exporter.exportReport();
            }
        } catch (Exception ex) {
            verlog.warn("ControladorFacturacion, generarReporteWeb()", ex);
        }
    }

    @RequestMapping(value = "consultarAvanceCicloConsumo.htm")
    public @ResponseBody
    String consultarAvanceCicloConsumo(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        JSONArray array = new JSONArray();
        try {
            List<TbAvanceCicloConsumoImporte> listTbAvanceCicloConsumoImporte = delegateFacturacion.consultarAvanceConsumoAgua();
            if (listTbAvanceCicloConsumoImporte != null) {
                if (listTbAvanceCicloConsumoImporte.size() > 0) {
                    for (TbAvanceCicloConsumoImporte tbAvanceCicloConsumoImporte : listTbAvanceCicloConsumoImporte) {
                        JSONObject obj = new JSONObject();
                        obj.put("provincia", delegateCatastro.buscarProvincia(tbAvanceCicloConsumoImporte.getTbAvanceCicloConsumoImportePK().getIdProvincia()).getDescripcion());
                        obj.put("distrito", delegateCatastro.buscarDistrito(tbAvanceCicloConsumoImporte.getTbAvanceCicloConsumoImportePK().getIdProvincia(), tbAvanceCicloConsumoImporte.getTbAvanceCicloConsumoImportePK().getIdDistrito()).getDescripcion());
                        obj.put("avance", tbAvanceCicloConsumoImporte.getAvance());
                        obj.put("anioPeriodo", tbAvanceCicloConsumoImporte.getTbAvanceCicloConsumoImportePK().getPeriodoAnio());
                        obj.put("mesPeriodo", tbAvanceCicloConsumoImporte.getTbAvanceCicloConsumoImportePK().getPeriodoMes());
                        obj.put("ciclo", tbAvanceCicloConsumoImporte.getTbAvanceCicloConsumoImportePK().getIdCiclo());
                        obj.put("fecha", new Fecha(tbAvanceCicloConsumoImporte.getHoraInicio(), Fecha.DATE_FORMAT_NOW).getFecha());
                        obj.put("total", tbAvanceCicloConsumoImporte.getTotal());
                        float porcentajeAvance = Math.round((tbAvanceCicloConsumoImporte.getAvance() * 100) / tbAvanceCicloConsumoImporte.getTotal());
                        obj.put("porcentajeAvance", porcentajeAvance);
                        array.add(obj);
                        respuesta.setData(array.toString());
                        respuesta.setId(TO_Respuesta.EXITO);
                        respuesta.setMensaje("SE ENCONTRO " + listTbAvanceCicloConsumoImporte.size() + " PROCESO(S) DE GENERACION DE IMPORTES POR CONSUMO DE AGUA");
                    }
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("NO ENCONTRO NING&UacuteN PROCESO EN EJECUCION ");
                }

            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO ENCONTRO NING&UacuteN PROCESO EN EJECUCION ");
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn(ex.toString(), ex);
            respuesta.setMensaje("EXCEPCI&Oacute;N :" + ex.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "guardarAmbitoTarifario.htm")
    public @ResponseBody
    String guardarAmbitoTarifario(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            double cargoFijo = Util_Request.getDouble(request, "cargoFijo");
            String descripcion = Util_Request.getStringUpper(request, "descripcion");
            BigDecimal cf = BigDecimal.valueOf(cargoFijo);
            TbAmbitoTarifario tbAmbitoTarifario = new TbAmbitoTarifario();
            tbAmbitoTarifario.setCargoFijo(cf);
            tbAmbitoTarifario.setDescripcion(descripcion);
            delegateFacturacion.registrarAmbitoTarifario(tbAmbitoTarifario);
            respuesta.setMensaje("SE HA GUARDADO SATISFACTORIAMENTE EL AMBITO TARIFARIO CON N&Uacute;MERO " + tbAmbitoTarifario.getIdAmbitoTarifario());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(String.valueOf(tbAmbitoTarifario.getIdAmbitoTarifario()));
        } catch (ExceptionAdministrarTablas ex) {
            respuesta.setMensaje("ERROR: " + ex.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
            verlog.warn(ex.toString());
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "actualizarAmbitoTarifario.htm")
    public @ResponseBody
    String actualizarAmbitoTarifario(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            double cargoFijo = Util_Request.getDouble(request, "cargoFijo");
            String descripcion = Util_Request.getStringUpper(request, "descripcion");
            BigDecimal cf = BigDecimal.valueOf(cargoFijo);
            Long idAmbitoTarifario = Util_Request.getLong(request, "idAmbitoTarifario");
            TbAmbitoTarifario tbAmbitoTarifario = new TbAmbitoTarifario();
            tbAmbitoTarifario.setCargoFijo(cf);
            tbAmbitoTarifario.setDescripcion(descripcion);
            tbAmbitoTarifario.setIdAmbitoTarifario(idAmbitoTarifario);
            delegateFacturacion.actualizarAmbitoTarifario(tbAmbitoTarifario);
            respuesta.setMensaje("SE HA ACTUALIZADO SATISFACTORIAMENTE EL AMBITO TARIFARIO N&Uacute;MERO " + tbAmbitoTarifario.getIdAmbitoTarifario());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(String.valueOf(tbAmbitoTarifario.getIdAmbitoTarifario()));
        } catch (ExceptionAdministrarTablas ex) {
            respuesta.setMensaje("ERROR: " + ex.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
            verlog.warn(ex.toString());
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "actualizarCategoria.htm")
    public @ResponseBody
    String actualizarCategoria(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long idCategoria = Util_Request.getLong(request, "idCategoria");
            String descripcion = Util_Request.getStringUpper(request, "descripcion");
            String idClaseUnidUso = Util_Request.getStringUpper(request, "idClaseUnidUso");
            String abreviatura = Util_Request.getStringUpper(request, "abreviatura");
            TbCategoria tbCategoria = new TbCategoria();
            tbCategoria.setIdCorrCategoria(idCategoria);
            tbCategoria.setAbreviatura(abreviatura);
            tbCategoria.setDescripcionCategoria(descripcion);
            tbCategoria.setIdClaseUnidadUsoT(idClaseUnidUso);
            delegateFacturacion.actualizarCategoria(tbCategoria);
            servicioListas.cargaListaCategoria();
            respuesta.setMensaje("SE HA ACTUALIZADO SATISFACTORIAMENTE LA CATEGOR&Iacute;A N&Uacute;MERO " + tbCategoria.getIdCorrCategoria());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData("" + tbCategoria.getIdCorrCategoria());
        } catch (ExceptionAdministrarTablas ex) {
            respuesta.setMensaje("ERROR: " + ex.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
            verlog.warn(ex.toString());
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "registrarCategoria.htm")
    public @ResponseBody
    String registrarCategoria(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String descripcion = Util_Request.getStringUpper(request, "descripcion");
            String idClaseUnidUso = Util_Request.getStringUpper(request, "idClaseUnidUso");
            String abreviatura = Util_Request.getStringUpper(request, "abreviatura");
            TbCategoria tbCategoria = new TbCategoria();
            tbCategoria.setAbreviatura(abreviatura);
            tbCategoria.setDescripcionCategoria(descripcion);
            tbCategoria.setIdClaseUnidadUsoT(idClaseUnidUso);
            delegateFacturacion.registrarCategoria(tbCategoria);
            servicioListas.cargaListaCategoria();
            respuesta.setMensaje("SE HA GUARDADO SATISFACTORIAMENTE LA CATEGOR&Iacute;A CON N&Uacute;MERO " + tbCategoria.getIdCorrCategoria());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData("" + tbCategoria.getIdCorrCategoria());
        } catch (ExceptionAdministrarTablas ex) {
            respuesta.setMensaje("ERROR: " + ex.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
            verlog.warn(ex.toString());
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "eliminarCategoria.htm")
    public @ResponseBody
    String eliminarCategoria(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        long idCategoria = Util_Request.getInt(request, "idCategoria");
        try {
            if (delegateFacturacion.eliminarCategoria(idCategoria)) {
                servicioListas.cargaListaCategoria();
                respuesta.setMensaje("LA CATEGOR&Iacute;A SE ELIMIN&Oacute; SATISFACTORIAMENTE");
                respuesta.setId(TO_Respuesta.EXITO);
            } else {
                respuesta.setMensaje("ERROR:LA CATEGOR&Iacute;A NO PUDO SER ELIMINADO");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "obtenerCategorias.htm")
    public @ResponseBody
    String obtenerCategorias(ModelMap modelo, HttpServletRequest request) {
        List<TbCategoria> categorias = null;
        JSONArray jsona = new JSONArray();
        boolean todos = Util_Request.getBoolean(request, "todos");
        JSONObject jsono = new JSONObject();
        jsono.put("id", "0");
        jsono.put("descripcion", "TODAS LAS CATEGORIAS");
        try {
            categorias = delegateFacturacion.obtenerTodasCategoria();
            if (!categorias.isEmpty()) {
                if (todos) {
                    jsona.add(jsono);
                }
                for (TbCategoria tbCategoria : categorias) {
                    jsono.put("id", tbCategoria.getIdCorrCategoria());
                    jsono.put("descripcion", tbCategoria.getDescripcionCategoria());
                    jsona.add(jsono);
                }
            } else if (todos) {
                jsona.add(jsono);
            }
            return JSONSerializer.toJSON(jsona).toString();
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(categorias).toString();
    }

    @RequestMapping(value = "buscarTodosCategorias.htm")
    public @ResponseBody
    String buscarTodosCategorias(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            List<TbCategoria> listaCategorias = delegateFacturacion.obtenerTodasCategoria();
            if (listaCategorias.size() > 0) {
                List<TO_Categoria> ListTO_Categoria = new ArrayList();
                for (TbCategoria tbCategoria : listaCategorias) {
                    TO_Categoria to_Categoria = new TO_Categoria();
                    to_Categoria.setId(tbCategoria.getIdCorrCategoria());
                    to_Categoria.setAbreviatura(tbCategoria.getAbreviatura());
                    to_Categoria.setDescripcion(tbCategoria.getDescripcionCategoria());
                    to_Categoria.setIdClaseUnidUso(tbCategoria.getIdClaseUnidadUsoT());
                    to_Categoria.setDescClaseUnidUso(JSONObject.fromObject(servicioFiltroListas.getClaseUnidUso(servicioListas.getListaClaseUnidadUso(), tbCategoria.getIdClaseUnidadUsoT())).getString("descripcion"));
//                    TbCategoriaVolumenMinimo tbCategoriaVolumenMinimo = tbCategoria.getTbCategoriaVolumenMinimo();
//                    if (tbCategoriaVolumenMinimo != null) {
//                        to_Categoria.setVolumenMinimo(tbCategoriaVolumenMinimo.getVolumenMinimo());
//                    }
//                    List<TbCategoriaVolumenesAsignados> listTbCategoriaVolumenesAsignados = delegateFacturacion.buscarCategoriaVolAsigPorCat(tbCategoria.getIdCorrCategoria());
//                    if (listTbCategoriaVolumenesAsignados != null) {
//                        String volumenesAsignados = "";
//                        for (TbCategoriaVolumenesAsignados TbCategoriaVolumenesAsignados : listTbCategoriaVolumenesAsignados) {
//                            volumenesAsignados = String.valueOf(TbCategoriaVolumenesAsignados.getVolumenAsignado()).concat(!volumenesAsignados.isEmpty() ? " , " + volumenesAsignados : "");
//                        }
//                        to_Categoria.setVolumenesAsignados(volumenesAsignados);
//                    }
                    ListTO_Categoria.add(to_Categoria);
                }
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(ListTO_Categoria).toString());
                respuesta.setMensaje("SE ENCONTRARON " + listaCategorias.size() + " CATEGORIAS");
            } else {
                respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
                respuesta.setMensaje("NO SE ENCONTRARON CATEGORIAS");
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION:" + ex.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarTodosAmbitosTarifarios.htm")
    public @ResponseBody
    String buscarTodosAmbitosTarifarios(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            List<TbAmbitoTarifario> listaTbAmbitoTarifario = delegateFacturacion.obtenerTodosAmbitosTarifarios();
            List<TO_AmbitoTarifario> listaTO_AmbitoTarifario = new ArrayList();
            if (listaTbAmbitoTarifario != null) {
                if (listaTbAmbitoTarifario.size() > 0) {
                    for (TbAmbitoTarifario tbAmbitoTarifario : listaTbAmbitoTarifario) {
                        TO_AmbitoTarifario to_AmbitoTarifario = new TO_AmbitoTarifario();
                        to_AmbitoTarifario.setIdAmbitoTarifario(tbAmbitoTarifario.getIdAmbitoTarifario());
                        to_AmbitoTarifario.setDescripcion(tbAmbitoTarifario.getDescripcion());
                        to_AmbitoTarifario.setCargoFijo(tbAmbitoTarifario.getCargoFijo().doubleValue());
                        to_AmbitoTarifario.setHabilitado(tbAmbitoTarifario.getHabilitado());
                        listaTO_AmbitoTarifario.add(to_AmbitoTarifario);
                    }
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setData(JSONSerializer.toJSON(listaTO_AmbitoTarifario).toString());
                    respuesta.setMensaje("SE ENCONTRARON " + listaTbAmbitoTarifario.size() + " A;MBITOS TARIFARIOS");
                } else {
                    respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
                    respuesta.setMensaje("NO SE ENCONTRARON A;MBITOS TARIFARIOS");
                }
            } else {
                respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
                respuesta.setMensaje("NO SE ENCONTRARON A;MBITOS TARIFARIOS");
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION:" + ex.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarAmbitoTarifario.htm")
    public @ResponseBody
    String buscarAmbitoTarifario(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        long idAmbitoTarifario = Util_Request.getInt(request, "idAmbitoTarifario");
        try {
            TbAmbitoTarifario tbAmbitoTarifario = delegateFacturacion.buscarAmbitoTarifario(idAmbitoTarifario);
            if (tbAmbitoTarifario != null) {
                TO_AmbitoTarifario to_AmbitoTarifario = new TO_AmbitoTarifario();
                to_AmbitoTarifario.setIdAmbitoTarifario(tbAmbitoTarifario.getIdAmbitoTarifario());
                to_AmbitoTarifario.setDescripcion(tbAmbitoTarifario.getDescripcion());
                to_AmbitoTarifario.setCargoFijo(tbAmbitoTarifario.getCargoFijo().doubleValue());
                to_AmbitoTarifario.setHabilitado(tbAmbitoTarifario.getHabilitado());

                List<TbAmbitoTarifarioCategoria> listTbAmbitoTarifarioCategoria = delegateFacturacion.buscarAmbTarifarioCatPorAmbTarifario(idAmbitoTarifario);
                if (listTbAmbitoTarifarioCategoria != null) {
                    List<TO_AmbitoTarifarioCategoria> listTO_AmbitoTarifarioCategoria = new ArrayList();
                    for (TbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria : listTbAmbitoTarifarioCategoria) {
                        TO_AmbitoTarifarioCategoria to_AmbitoTarifarioCategoria = new TO_AmbitoTarifarioCategoria();
                        to_AmbitoTarifarioCategoria.setAmbitoTarifarioCategoria(tbAmbitoTarifarioCategoria.getIdAmbitoTarifarioCategoria());
                        to_AmbitoTarifarioCategoria.setIdCategoria(tbAmbitoTarifarioCategoria.getTbCategoria().getIdCorrCategoria());
                        to_AmbitoTarifarioCategoria.setDescCategoria(delegateFacturacion.buscarCategoria(tbAmbitoTarifarioCategoria.getTbCategoria().getIdCorrCategoria()).getDescripcionCategoria());
                        listTO_AmbitoTarifarioCategoria.add(to_AmbitoTarifarioCategoria);
                    }
                    to_AmbitoTarifario.setListTO_AmbitoTarifaCategoria(listTO_AmbitoTarifarioCategoria);
                }
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(to_AmbitoTarifario).toString());
                respuesta.setMensaje("SE ENCONTRO  &Aacute;MBITO TARIFARIO");
            } else {
                respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
                respuesta.setMensaje("NO SE ENCONTRO &Aacute;MBITO TARIFARIO");
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION:" + ex.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarAmbitoTarifarioTarifas.htm")
    public @ResponseBody
    String buscarAmbitoTarifarioTarifas(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            long idAmbitoTarifarioCategoria = Util_Request.getInt(request, "idAmbitoTarifarioCategoria");
            List<TO_AmbitoTarifarioTarifa> lista = delegateFacturacion.buscarAmbitoTarifarioTarifas(idAmbitoTarifarioCategoria);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(lista).toString());
            respuesta.setMensaje("SE HAN ENCONTRADO " + lista.size() + " TARIFA(S)");
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N:" + ex.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "buscarAmbitoTarifarioCategoriaVolumenesAsignados.htm")
    public @ResponseBody
    String buscarAmbitoTarifarioCategoriaVolumenesAsignados(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            long idAmbitoTarifarioCategoria = Util_Request.getInt(request, "idAmbitoTarifarioCategoria");
            List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> lista = delegateFacturacion.buscarAmbitoTarifarioCategoriaVolumenesAsignados(idAmbitoTarifarioCategoria);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(lista).toString());
            respuesta.setMensaje("SE HAN ENCONTRADO " + lista.size() + " VOLUMEN(ES) ASIGNADO(S)");
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N:" + ex.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "buscarCategoriaVolAsigPorCat.htm")
    public @ResponseBody
    String buscarCategoriaVolAsigPorCat(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        long idCategoria = Util_Request.getLong(request, "idCategoria");
        try {
            List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> listTo_CategoriaVolumenesAsignados = new ArrayList();
//            List<TbCategoriaVolumenesAsignados> listTbCategoriaVolumenesAsignados = delegateFacturacion.buscarCategoriaVolAsigPorCat(idCategoria);
//            if (listTbCategoriaVolumenesAsignados != null) {
//                for (TbCategoriaVolumenesAsignados tbCategoriaVolumenesAsignados : listTbCategoriaVolumenesAsignados) {
//                    TO_AmbitoTarifarioCategoriaVolumenesAsignados to_CategoriaVolumenesAsignados = new TO_AmbitoTarifarioCategoriaVolumenesAsignados();
//                    to_CategoriaVolumenesAsignados.setIdCorrCategoriaVolumenAsignado(tbCategoriaVolumenesAsignados.getIdCorrCategoriaVolumenAsignado());
//                    to_CategoriaVolumenesAsignados.setVolumenAsignado(tbCategoriaVolumenesAsignados.getVolumenAsignado());
//                    listTo_CategoriaVolumenesAsignados.add(to_CategoriaVolumenesAsignados);
//                }
//                respuesta.setId(TO_Respuesta.EXITO);
//                respuesta.setData(JSONSerializer.toJSON(listTo_CategoriaVolumenesAsignados).toString());
//                respuesta.setMensaje("SE ENCONTRARON " + listTo_CategoriaVolumenesAsignados.size() + " VOL&Uacute;MENES ASIGNADOS PARA LA CATEGOR&Iacute;A " + idCategoria);
//            } else {
//                respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
//                respuesta.setMensaje("NO SE ENCONTRARON VOL&Uacute;MENES ASIGNADOS");
//            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION:" + ex.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarCategoria.htm")
    public @ResponseBody
    String buscarCategoria(ModelMap modelo, HttpServletRequest request) throws Exception {
        long idCategoria = Util_Request.getLong(request, "idCategoria");
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            TO_Categoria CATEGORIA = delegateFacturacion.buscarCategoriaTO(idCategoria);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(CATEGORIA).toString());
            respuesta.setMensaje("SE ENCONTRO CATEGOR&Iacute;A");
        } catch (RuntimeException ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION:" + ex.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "guardarActualizarAmbitoTarifario.htm")
    public @ResponseBody
    String guardarActualizarAmbitoTarifario(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        boolean isNuevo = Util_Request.getBoolean(request, "isNuevo");
        double cargoFijo = (Util_Request.getString(request, "cargoFijo").isEmpty() ? 0 : Util_Request.getDouble(request, "cargoFijo"));
        long idAmbitoTarifario = ((Util_Request.getString(request, "idAmbitoTarifario") == null) ? 0 : Util_Request.getLong(request, "idAmbitoTarifario"));
        TO_AmbitoTarifario to_AmbitoTarifario = new TO_AmbitoTarifario();
        to_AmbitoTarifario.setCargoFijo(cargoFijo);
        to_AmbitoTarifario.setIdAmbitoTarifario(idAmbitoTarifario);
        try {
            if (delegateFacturacion.guardarActualizarAmbitoTarifario(to_AmbitoTarifario, isNuevo)) {
                respuesta.setMensaje("EL &Aacute;MBITO TARIFARIO SE GUARD&Oacute; SATISFACTORIAMENTE");
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(String.valueOf(to_AmbitoTarifario.getIdAmbitoTarifario()));
            } else {
                respuesta.setMensaje("EL &Aacute;MBITO TARIFARIO NO SE PUDO GUARDAR");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (ExceptionAdministrarTablas ex) {
            respuesta.setMensaje("ERROR: " + ex.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "deshabilitarAmbitoTarifario.htm")
    public @ResponseBody
    String deshabilitarAmbitoTarifario(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        long idAmbitoTarifario = ((Util_Request.getString(request, "idAmbitoTarifario") == null) ? 0 : Util_Request.getLong(request, "idAmbitoTarifario"));
        try {
            delegateFacturacion.deshabilitarAmbitoTarifario(idAmbitoTarifario);
            respuesta.setMensaje("EL &Aacute;MBITO TARIFARIO SE HA DESHABILITADO SATISFACTORIAMENTE");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionAdministrarTablas ex) {
            respuesta.setMensaje("ERROR: " + ex.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "deshabilitarAmbitoTarifarioCategoria.htm")
    public @ResponseBody
    String eliminarAmbitoTarifarioCategoria(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        long idAmbitoTarifarioCat = ((Util_Request.getString(request, "idAmbitoTarifarioCategoria") == null) ? 0 : Util_Request.getLong(request, "idAmbitoTarifarioCategoria"));
        try {
            delegateFacturacion.deshabilitarAmbitoTarifarioCategoria(idAmbitoTarifarioCat);
            respuesta.setMensaje("EL &Aacute;MBITO TARIFARIO CATEGOR&Iacute;A SE HA DESHABILITADO SATISFACTORIAMENTE");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionAdministrarTablas ex) {
            respuesta.setMensaje("ERROR: " + ex.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "guardarActualizarAmbitoTarifarioCategoria.htm")
    public @ResponseBody
    String guardarActualizarAmbitoTarifarioCategoria(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            boolean isNuevo = Util_Request.getBoolean(request, "isNuevo");
            long idAmbitoTarifario = Util_Request.getLong(request, "idAmbitoTarifario");
            long idAmbitoTarifarioCat = (Util_Request.getString(request, "idAmbitoTarifarioCat") == null ? 0 : Util_Request.getLong(request, "idAmbitoTarifarioCat"));
            long idCategoria = Util_Request.getLong(request, "idCategoria");
            int volmin = Util_Request.getInt(request, "volmin");
            List<TO_AmbitoTarifarioTarifa> listTO_AmbitoTarifarioTarifa = new ArrayList(1);
            List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> listVolumenAsignados = new ArrayList(1);
            TO_AmbitoTarifarioCategoria to_AmbitoTarifarioCategoria = new TO_AmbitoTarifarioCategoria();
            to_AmbitoTarifarioCategoria.setAmbitoTarifarioCategoria(idAmbitoTarifarioCat);
            to_AmbitoTarifarioCategoria.setIdCategoria(idCategoria);
            to_AmbitoTarifarioCategoria.setIdAmbitoTarifario(idAmbitoTarifario);
            to_AmbitoTarifarioCategoria.setVolumenMinimo(volmin);
            JSONArray arrayAmbitoTarifarioTarifa = JSONArray.fromObject(request.getParameter("listaTarifas"));
            for (int i = 0; i < arrayAmbitoTarifarioTarifa.size(); i++) {
                JSONObject obj = arrayAmbitoTarifarioTarifa.getJSONObject(i);
                TO_AmbitoTarifarioTarifa to_AmbitoTarifarioTarifa = new TO_AmbitoTarifarioTarifa();
                to_AmbitoTarifarioTarifa.setIdAmbitoTarifarioTarifa(obj.getLong("id"));
                to_AmbitoTarifarioTarifa.setIdTipoServicio(obj.getString("idServ").trim());
                to_AmbitoTarifarioTarifa.setRangoMax(obj.getInt("rmax"));
                to_AmbitoTarifarioTarifa.setRangoMin(obj.getInt("rmin"));
                to_AmbitoTarifarioTarifa.setTarifa(obj.getDouble("tar"));
                listTO_AmbitoTarifarioTarifa.add(to_AmbitoTarifarioTarifa);
            }
            JSONArray arrayCategoriaVolAsig = JSONArray.fromObject(request.getParameter("listaVolAsig"));
            for (int i = 0; i < arrayCategoriaVolAsig.size(); i++) {
                JSONObject objCatVolAsig = arrayCategoriaVolAsig.getJSONObject(i);
                TO_AmbitoTarifarioCategoriaVolumenesAsignados to_CategoriaVolAsig = new TO_AmbitoTarifarioCategoriaVolumenesAsignados();
                to_CategoriaVolAsig.setIdCorrCategoriaVolumenAsignado(objCatVolAsig.getLong("id"));
                to_CategoriaVolAsig.setVolumenAsignado(objCatVolAsig.getInt("volumen"));
                to_CategoriaVolAsig.setPmo(objCatVolAsig.getBoolean("pmo"));
                listVolumenAsignados.add(to_CategoriaVolAsig);
            }
            if (isNuevo) {
                delegateFacturacion.guardarAmbitoTarifarioCategoria(to_AmbitoTarifarioCategoria, listTO_AmbitoTarifarioTarifa, listVolumenAsignados);
            } else {
                delegateFacturacion.actualizarAmbitoTarifarioCategoria(to_AmbitoTarifarioCategoria, listTO_AmbitoTarifarioTarifa, listVolumenAsignados);
            }
            respuesta.setMensaje("EL &Aacute;MBITO TARIFARIO CATEGOR&Iacute;A SE GUARD&Oacute; SATISFACTORIAMENTE");
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(String.valueOf(to_AmbitoTarifarioCategoria.getAmbitoTarifarioCategoria()));
        } catch (ExceptionAdministrarTablas ex) {
            respuesta.setMensaje("ERROR: " + ex.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
            verlog.warn(ex.toString());
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "guardaDistritoAmbitoTarifario.htm")
    public @ResponseBody
    String guardaDistritoAmbitoTarifario(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        long idAmbitoTarifario = ((Util_Request.getString(request, "idAmbitoTarifario") == null) ? 0 : Util_Request.getLong(request, "idAmbitoTarifario"));
        int idProvincia = ((Util_Request.getString(request, "idProvincia") == null) ? 0 : Util_Request.getInt(request, "idProvincia"));
        int idDistrito = ((Util_Request.getString(request, "idDistrito") == null) ? 0 : Util_Request.getInt(request, "idDistrito"));
        String descDistrito = ((Util_Request.getString(request, "descDistrito").isEmpty()) ? "" : Util_Request.getString(request, "descDistrito"));
        try {
            TbDistritoAmbitoTarifario tbDistritoAmbitoTarifario = new TbDistritoAmbitoTarifario();
            tbDistritoAmbitoTarifario.setTbDistritoAmbitoTarifarioPK(new TbDistritoPK(idProvincia, idDistrito));
            tbDistritoAmbitoTarifario.setFechaAsociacion(new Fecha().getDate());
            if (delegateFacturacion.guardaDistritoAmbitoTarifario(tbDistritoAmbitoTarifario, idAmbitoTarifario, descDistrito)) {
                respuesta.setMensaje("EL DISTRITO Y &Aacute;MBITO TARIFARIO SE GUARD&Oacute; SATISFACTORIAMENTE");
                respuesta.setId(TO_Respuesta.EXITO);
            } else {
                respuesta.setMensaje("EL DISTRITO Y &Aacute;MBITO TARIFARIO NO SE PUDO GUARDAR");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (ExceptionAdministrarTablas ex) {
            respuesta.setMensaje("ERROR: " + ex.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "modificaDistritoAmbitoTarifario.htm")
    public @ResponseBody
    String modificaDistritoAmbitoTarifario(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        long idAmbitoTarifario = ((Util_Request.getString(request, "idAmbitoTarifario") == null) ? 0 : Util_Request.getLong(request, "idAmbitoTarifario"));
        long idNuevoAmbitoTarifario = ((Util_Request.getString(request, "idNuevoAmbitoTarifario") == null) ? 0 : Util_Request.getLong(request, "idNuevoAmbitoTarifario"));
        int idProvincia = ((Util_Request.getString(request, "idProvincia") == null) ? 0 : Util_Request.getInt(request, "idProvincia"));
        int idDistrito = ((Util_Request.getString(request, "idDistrito") == null) ? 0 : Util_Request.getInt(request, "idDistrito"));
        String descDistrito = ((Util_Request.getString(request, "descDistrito").isEmpty()) ? "" : Util_Request.getString(request, "descDistrito"));
        try {
            if (delegateFacturacion.modificaDistritoAmbitoTarifario(idProvincia, idDistrito, idNuevoAmbitoTarifario, idAmbitoTarifario, descDistrito)) {
                respuesta.setMensaje("EL DISTRITO Y &Aacute;MBITO TARIFARIO SE MODIFICO SATISFACTORIAMENTE");
                respuesta.setId(TO_Respuesta.EXITO);
            } else {
                respuesta.setMensaje("EL DISTRITO Y &Aacute;MBITO TARIFARIO NO SE PUDO MODIFICAR");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (ExceptionAdministrarTablas ex) {
            respuesta.setMensaje("ERROR: " + ex.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarAmbitosTarifariosDistrito.htm")
    public @ResponseBody
    String buscarAmbitosTarifariosDistrito(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        int idProvincia = ((Util_Request.getString(request, "idProvincia") == null) ? 0 : Util_Request.getInt(request, "idProvincia"));
        int idDistrito = ((Util_Request.getString(request, "idDistrito") == null) ? 0 : Util_Request.getInt(request, "idDistrito"));

        try {
            TbAmbitoTarifario tbAmbitoTarifario = delegateFacturacion.buscaDistritoAmbitoTarifario(idProvincia, idDistrito);
            JSONObject objRespuesta = new JSONObject();
            if (tbAmbitoTarifario != null) {
                objRespuesta.put("idAmbitoTarifario", tbAmbitoTarifario.getIdAmbitoTarifario());
                objRespuesta.put("descripcion", tbAmbitoTarifario.getDescripcion());
                respuesta.setData(objRespuesta.toString());
                respuesta.setMensaje("SE ENCONTRO &Aacute;MBITO TARIFARIO ASIGNADO");
                respuesta.setId(TO_Respuesta.EXITO);
            } else {
                respuesta.setMensaje("NO SE ENCONTRO &Aacute;MBITO TARIFARIO ASIGNADO");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (ExceptionAdministrarTablas ex) {
            respuesta.setMensaje("ERROR: " + ex.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
            verlog.warn(ex.toString());
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarSuministroCargos.htm")
    public @ResponseBody
    String buscarSuministroCargos(HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta respuesta = new TO_Respuesta();

        try {
            Long numInscripcion = Util_Request.getLong(req, "numInscripcion");
            TO_SuministroCargos suministroCargos = delegateFacturacion.buscarSuministroCargosProximaFacturacion(numInscripcion);

            respuesta.setData(JSONSerializer.toJSON(suministroCargos).toString());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("Suministro encontrado");

        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarSuministroCargos.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("ERROR" + e.toString());
            verlog.warn("buscarSuministroCargos.htm --------- " + e.getMessage(), e);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "eliminaCargo.htm")
    public @ResponseBody
    String eliminaCargo(HttpServletRequest req, HttpServletResponse res) {
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long idCargo = Util_Request.getLong(req, "idCargo");
            String observacion = Util_Request.getStringUpper(req, "observacion");
            delegateFacturacion.eliminarCargo(idCargo, observacion);
            msg = "SE ELIMIN&Oacute; CARGO SATISFACTORIAMENTE";
            respuesta.setMensaje(msg);
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            verlog.warn("eliminaCargo.htm --------- " + ec.getMessage(), ec);
            respuesta.setMensaje("" + ec.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "obtenerAmbitosTarifarios.htm")
    public @ResponseBody
    String obtenerAmbitosTarifarios(ModelMap modelo, HttpServletRequest request) {
        String ambitosTarifarios = "";
        try {
            ambitosTarifarios = servicioFiltroListas.getAmbitosTarifarios();
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
        return ambitosTarifarios;
    }

    @RequestMapping(value = "guardarParametros.htm")
    public @ResponseBody
    String guardarParametros(ModelMap model, HttpServletRequest request) {
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String idParametro = Util_Request.getString(request, "idParametro");
            String descParametro = Util_Request.getString(request, "desc");
            String valor = Util_Request.getString(request, "valor");
            boolean vigente = Util_Request.getBoolean(request, "vigente");
            boolean esUpdate = Util_Request.getBoolean(request, "isUpdate");
            String idSistema = Util_Request.getString(request, "idArea");
            TbParametros tbParametros = null;
            if (esUpdate) {
                tbParametros = delegateFacturacion.obtenerParametro(idParametro);
                if (tbParametros == null) {
                    msg = "PARAMETRO NO SE ENCUENTRA REGISTRADO";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.FRACASO);
                } else {
                    tbParametros.setDescripcionParametro(descParametro);
                    tbParametros.setValor(valor);
                    tbParametros.setVigente(vigente);
                    delegateFacturacion.actualizarParametro(tbParametros);
                    msg = "SE GUARD&Oacute; SATISFACTORIAMENTE";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.EXITO);

                }

            } else {
                TbParametros parametroBuscado = delegateFacturacion.obtenerParametro(idParametro);
                if (parametroBuscado == null) {
                    tbParametros = new TbParametros();
                    tbParametros.setIdParametro(idParametro);
                    tbParametros.setDescripcionParametro(descParametro);
                    tbParametros.setValor(valor);
                    tbParametros.setVigente(vigente);
                    tbParametros.setIdSistemaResponsableT(idSistema);
                    delegateFacturacion.guardarParametro(tbParametros);
                    msg = "SE GUARD&Oacute; SATISFACTORIAMENTE";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.EXITO);
                } else {
                    msg = "EL PARA;METRO " + idParametro + " YA SE ENCUENTRA REGISTRADO";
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

    @RequestMapping(value = "eliminarParametro.htm")
    public @ResponseBody
    String eliminarParametros(ModelMap model, HttpServletRequest request) {
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String idParametro = Util_Request.getString(request, "idParametro");
            if (idParametro != null && idParametro.trim().length() > 0) {
                TbParametros tbParametros = delegateFacturacion.obtenerParametro(idParametro);
                if (tbParametros != null) {
                    delegateFacturacion.eliminarParametro(tbParametros);
                    msg = "SE ELIMIN&Oacute; SATISFACTORIAMENTE";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.EXITO);

                } else {
                    msg = "" + idParametro + " NO ENCONTRADO";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.FRACASO);
                }
            } else {
                msg = " NO HAY ID DE PARAMETRO";
                respuesta.setMensaje(msg);
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "habilitarConcepto.htm")
    public @ResponseBody
    String habilitarConcepto(ModelMap model, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long idConcepto = Util_Request.getLong(request, "idConcepto");
            boolean habilitar = Util_Request.getBoolean(request, "habilitar");
            delegateFacturacion.habilitarTbConcepto(idConcepto, habilitar);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE HA " + (habilitar ? "HABILITADO" : "DESHABILITADO") + " EL CONCEPTO N&Uacute;MERO : " + idConcepto);
            respuesta.setData(idConcepto.toString());
        } catch (RuntimeException ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "guardarConcepto.htm")
    public @ResponseBody
    String guardarConcepto(ModelMap model, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long idConcepto = null;
            boolean esNuevo = false;
            try {
                idConcepto = Util_Request.getLong(request, "idConcepto");
            } catch (NumberFormatException nfe) {
                idConcepto = null;
                esNuevo = true;
            }

            String descripcion = Util_Request.getStringUpper(request, "descripcion");
            Double monto = Util_Request.getDouble(request, "monto");
            boolean imponible = Util_Request.getBoolean(request, "imponible");
            boolean liquidable = Util_Request.getBoolean(request, "liquidable");
            boolean montoDep = Util_Request.getBoolean(request, "montoDep");

            TbConceptos tbConcepto = new TbConceptos(idConcepto);
            tbConcepto.setDescripcion(descripcion);
            tbConcepto.setImponible(imponible);
            tbConcepto.setLiquidable(liquidable);
            tbConcepto.setMonto(new BigDecimal(monto));
            tbConcepto.setMontoDependeFacturacion(montoDep);
            delegateFacturacion.guardarActualizarTbConcepto(tbConcepto, esNuevo);
            respuesta.setId(TO_Respuesta.EXITO);
            if (esNuevo) {
                respuesta.setMensaje("SE HA GENERADO EL CONCEPTO N&Uacute;MERO : " + tbConcepto.getIdConcepto());
            } else {
                respuesta.setMensaje("SE HA ACTUALIZADO EL CONCEPTO N&Uacute;MERO : " + tbConcepto.getIdConcepto());
            }
            respuesta.setData(tbConcepto.getIdConcepto().toString());
        } catch (ExceptionComercial ec) {
            respuesta.setMensaje(ec.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
            verlog.warn("guardarConcepto.htm --------- " + ec.getMessage(), ec);
        } catch (RuntimeException ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "buscarRecibosFacturacionEdicionMensajes.htm")
    public @ResponseBody
    String buscarRecibosFacturacionEdicionMensajes(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        JSONArray miJsonArray = new JSONArray();
        int tipo_busq = Util_Request.getInt(request, "tipo_busq_emf");
        List<TableBeanBinding_SuministroMensajesReciboFacturacion> lista = null;
        TableBeanBinding_SuministroMensajesReciboFacturacion tbbsmrf = null;
        int idPeriodoAnio = Util_Request.getInt(request, "periodo_anio");
        int idPeriodoMes = Util_Request.getInt(request, "periodo_mes");
        int idProvincia = Util_Request.getInt(request, "idProvincia");
        int idDistrito = Util_Request.getInt(request, "idDistrito");
        int idCiclo = Util_Request.getInt(request, "idCiclo") != null ? Util_Request.getInt(request, "idCiclo") : 0;
        int idSector = Util_Request.getInt(request, "idSector") != null ? Util_Request.getInt(request, "idSector") : 0;
        int idManzana = Util_Request.getInt(request, "idManzana") != null ? Util_Request.getInt(request, "idManzana") : 0;
        int lote = Util_Request.getInt(request, "idLote") != null ? Util_Request.getInt(request, "idLote") : 0;
        int sublote = Util_Request.getInt(request, "idSublote") != null ? Util_Request.getInt(request, "idSublote") : 0;
        int lote_f = Util_Request.getInt(request, "idLote_f") != null ? Util_Request.getInt(request, "idLote_f") : 0;
        int sublote_f = Util_Request.getInt(request, "idSublote_f") != null ? Util_Request.getInt(request, "idSublote_f") : 0;
        Long numInscripcion = Util_Request.getLong(request, "num_inscripcion");
        int numZona = Util_Request.getInt(request, "numZona") != null ? Util_Request.getInt(request, "numZona") : 0;
        try {
            TbPeriodo tbPeriodo = delegateMedicion.buscarPeriodo(new TbPeriodoPK(idPeriodoAnio, idPeriodoMes));
            if (tbPeriodo == null) {
                throw new ExceptionComercial("PERIODO NO REGISTRADO");
            }
            if (tbPeriodo.getFlagCerrado()) {
                throw new ExceptionComercial("PERIODO SE ENCUENTRA CERRADO");
            }
            if (tipo_busq != 1) {
                String salida[] = delegateFacturacion.buscarEstadoComercialDistritoParaPersonalizarMensajesRecibo(idPeriodoAnio, idPeriodoMes, idProvincia, idDistrito, idCiclo);
                Integer cod_estado = Integer.parseInt(salida[0]);
                if (cod_estado != Parametro.Facturacion_Generada_Provincia_Distrito_Ciclo.getInt()) {
                    throw new ExceptionComercial(salida[1]);
                }
            }

            if (tipo_busq == 1) {
                tbbsmrf = delegateRecaudacion.buscarMensajesReciboFacturacionByNumInscripcion(numInscripcion, idPeriodoAnio, idPeriodoMes);
                if (tbbsmrf != null) {
                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setMensaje("SE ENCONTR&Oacute; RECIBO : " + tbbsmrf.getNumRecibo() + " PARA SUMINISTRO " + tbbsmrf.getNumInscripcion());
                    miJsonArray.add(tbbsmrf);
                    rpta.setData(JSONSerializer.toJSON(miJsonArray).toString());
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("NO SE ENCONTR&Oacute; RECIBO DE FACTURACI&Oacute;N");
                }
            } else if (tipo_busq == 2) {
                lista = delegateRecaudacion.buscarMensajesReciboFacturacionByCodCatasral(idProvincia, idDistrito, idSector, idManzana, lote, sublote, true, idPeriodoAnio, idPeriodoMes, idCiclo);
                if (lista != null && lista.size() > 0) {
                    rpta.setId(TO_Respuesta.EXITO);
                    if (lista.size() >= 100) {
                        rpta.setMensaje("EN LA TABLA SOLO SE MUESTRAN LOS 100 PRIMEROS RECIBOS");
                    } else {
                        rpta.setMensaje("SUMINISTROS ENCONTRADOS: " + lista.size());
                    }

                    rpta.setData(JSONSerializer.toJSON(lista).toString());
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("NO SE ENCONTRARON RECIBOS DE FACTURACI&Oacute;N");
                }
            } else if (tipo_busq == 3) {
                lista = delegateRecaudacion.buscarMensajesReciboFacturacionByRangoCodCatasral(idProvincia, idDistrito, idSector, idManzana, lote, sublote, lote_f, sublote_f, true, idPeriodoAnio, idPeriodoMes, idCiclo);
                if (lista != null && lista.size() > 0) {
                    rpta.setId(TO_Respuesta.EXITO);
                    if (lista.size() >= 100) {
                        rpta.setMensaje("EN LA TABLA SOLO SE MUESTRAN LOS 100 PRIMEROS RECIBOS");
                    } else {
                        rpta.setMensaje("SUMINISTROS ENCONTRADOS: " + lista.size());
                    }
                    rpta.setData(JSONSerializer.toJSON(lista).toString());
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("NO SE ENCONTRARON RECIBOS DE FACTURACI&Oacute;N");
                }
            } else {
                lista = delegateRecaudacion.buscarMensajesReciboZona(idProvincia, idDistrito, numZona, idPeriodoAnio, idPeriodoMes, idCiclo, true);
                if (lista != null && lista.size() > 0) {
                    rpta.setId(TO_Respuesta.EXITO);
                    if (lista.size() >= 100) {
                        rpta.setMensaje("EN LA TABLA SOLO SE MUESTRAN LOS 100 PRIMEROS RECIBOS");
                    } else {
                        rpta.setMensaje("SUMINISTROS ENCONTRADOS: " + lista.size());
                    }
                    rpta.setData(JSONSerializer.toJSON(lista).toString());
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("NO SE ENCONTRARON RECIBOS DE FACTURACI&Oacute;N");
                }
            }

        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("buscarRecibosFacturacionEdicionMensajes.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "guardarMensajesReciboFacturacion.htm")
    public @ResponseBody
    String guardarMensajesReciboFacturacion(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int tipoEdicion = Util_Request.getInt(request, "tipoSave");
            String mensajeBasico = Util_Request.getString(request, "mensajeBasico") != null ? Util_Request.getString(request, "mensajeBasico").toUpperCase() : "";
            String mensajeAviso = Util_Request.getString(request, "mensajeAviso") != null ? Util_Request.getString(request, "mensajeAviso").toUpperCase() : "";
            String mensajeEspecial = Util_Request.getString(request, "mensajeEspecial") != null ? Util_Request.getString(request, "mensajeEspecial").toUpperCase() : "";
            String mensajeDirigido = Util_Request.getString(request, "mensajeDirigido") != null ? Util_Request.getString(request, "mensajeDirigido").toUpperCase() : "";
            int idPeriodoAnio = Util_Request.getInt(request, "periodo_anio");
            int idPeriodoMes = Util_Request.getInt(request, "periodo_mes");

            switch (tipoEdicion) {
                case 1:
                    Long idCorrRecibo = Util_Request.getLong(request, "idCorrRecibo");
                    TbReciboFacturacion tbReciboFacturacion = delegateMAC.buscarReciboFacturacion(idCorrRecibo);
                    if (tbReciboFacturacion != null) {
                        tbReciboFacturacion.setMensajeBasico(mensajeBasico);
                        tbReciboFacturacion.setMensajeAviso(mensajeAviso);
                        tbReciboFacturacion.setMensajeEspecial(mensajeEspecial);
                        tbReciboFacturacion.setMensajeDirigido(mensajeDirigido);
                        delegateRecaudacion.actualizarReciboFacturacion(tbReciboFacturacion);
                        rpta.setId(TO_Respuesta.EXITO);
                        rpta.setMensaje("SE GUARDARON MENSAJES SATISFACTORIAMENTE");
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("RECIBO DE FACTURACI&Oacute;N NO ENCONTRADO");
                    }
                    break;
                case 2:
                    int idProvincia = Util_Request.getInt(request, "idProvincia");
                    int idDistrito = Util_Request.getInt(request, "idDistrito");
                    int idSector = Util_Request.getInt(request, "idSector") != null ? Util_Request.getInt(request, "idSector") : 0;
                    int idCiclo = Util_Request.getInt(request, "idCiclo") != null ? Util_Request.getInt(request, "idCiclo") : 0;
                    int idManzana = Util_Request.getInt(request, "idManzana") != null ? Util_Request.getInt(request, "idManzana") : 0;
                    int lote = Util_Request.getInt(request, "idLote") != null ? Util_Request.getInt(request, "idLote") : 0;
                    int sublote = Util_Request.getInt(request, "idSublote") != null ? Util_Request.getInt(request, "idSublote") : 0;
                    String guardandoRecibos = delegateRecaudacion.actualizarMensajesReciboFacturacionMasivoCodCatastral(idProvincia, idDistrito, idSector, idManzana, lote, sublote, mensajeBasico, mensajeAviso, mensajeEspecial, mensajeDirigido, idPeriodoAnio, idPeriodoMes, idCiclo);
                    if (guardandoRecibos != null) {
                        rpta.setId(TO_Respuesta.EXITO);
                        rpta.setMensaje(guardandoRecibos.split(":")[1].trim());
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO SE PUDO ACTUALIZAR MENSAJES EN RECIBOS DE FACTURACI&Oacute;N");
                    }
                    break;
                case 3:
                    int idProvincia_o = Util_Request.getInt(request, "idProvincia");
                    int idDistrito_o = Util_Request.getInt(request, "idDistrito");
                    int idCiclo_o = Util_Request.getInt(request, "idCiclo") != null ? Util_Request.getInt(request, "idCiclo") : 0;
                    int idSector_o = Util_Request.getInt(request, "idSector") != null ? Util_Request.getInt(request, "idSector") : 0;
                    int idManzana_o = Util_Request.getInt(request, "idManzana") != null ? Util_Request.getInt(request, "idManzana") : 0;
                    int lote_o = Util_Request.getInt(request, "idLote") != null ? Util_Request.getInt(request, "idLote") : 0;
                    int sublote_o = Util_Request.getInt(request, "idSublote") != null ? Util_Request.getInt(request, "idSublote") : 0;
                    int lote_f = Util_Request.getInt(request, "idLote_f") != null ? Util_Request.getInt(request, "idLote_f") : 0;
                    int sublote_f = Util_Request.getInt(request, "idSublote_f") != null ? Util_Request.getInt(request, "idSublote_f") : 0;
                    String guardandoRecibosRangoCodCatastral = delegateRecaudacion.actualizarMensajesReciboFacturacionMasivoRangoCodCatastral(idProvincia_o, idDistrito_o, idSector_o, idManzana_o, lote_o, sublote_o, lote_f, sublote_f, mensajeBasico, mensajeAviso, mensajeEspecial, mensajeDirigido, idPeriodoAnio, idPeriodoMes, idCiclo_o);
                    if (guardandoRecibosRangoCodCatastral != null) {
                        rpta.setId(TO_Respuesta.EXITO);
                        rpta.setMensaje(guardandoRecibosRangoCodCatastral.split(":")[1].trim());
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO SE PUDO ACTUALIZAR MENSAJES EN RECIBOS DE FACTURACI&Oacute;N");
                    }
                    break;
                case 4:
                    int idProvincia_z = Util_Request.getInt(request, "idProvincia");
                    int idDistrito_z = Util_Request.getInt(request, "idDistrito");
                    int idCiclo_z = Util_Request.getInt(request, "idCiclo") != null ? Util_Request.getInt(request, "idCiclo") : 0;
                    int numZona = Util_Request.getInt(request, "numZona") != null ? Util_Request.getInt(request, "numZona") : 0;
                    String guardandoRecibosZonas = delegateRecaudacion.actualizarMensajesReciboFacturacionMasivoZona(idProvincia_z, idDistrito_z, mensajeBasico, mensajeAviso, mensajeEspecial, mensajeDirigido, idPeriodoAnio, idPeriodoMes, numZona, idCiclo_z);
                    if (guardandoRecibosZonas != null) {
                        rpta.setId(TO_Respuesta.EXITO);
                        rpta.setMensaje(guardandoRecibosZonas.split(":")[1].trim());
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO SE PUDO ACTUALIZAR MENSAJES EN RECIBOS DE FACTURACI&Oacute;N");
                    }
                    break;
                default:
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("TIPO DE EDICION NO CORRECTA");
            }
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "generarPreFacturacion.htm")
    public @ResponseBody
    String generarPreFacturacion(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int id_provincia = Util_Request.getInt(request, "id_provincia");
            int id_distrito = Util_Request.getInt(request, "id_distrito");
            int id_ciclo = Util_Request.getInt(request, "id_ciclo");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            TbPeriodo tbPeriodo = null;
            BigDecimal bigDecimalZero = BigDecimal.ZERO;
            String usuario_responsable = this.servicioUsuario.getDniUsuario();
            TbPeriodoEstadoDistrito estadoDistrito = delegateFacturacion.buscarPeriodoEstado(id_provincia, id_distrito, id_ciclo, anio, mes);
            if (estadoDistrito.getFlagIniciado()) {
                if (estadoDistrito.getIdEstadoConsumos() == Parametro.idEstadoConsumos_CONSUMOS_GENERADOS.getInt()) { //3) {
                    if (estadoDistrito.getIdEstadoFacturacion() == Parametro.idEstadoFacturacion_FACTURACION_GENERADA.getInt()) { //3) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("FACTURACI&Oacute;N YA SIDO GENERADA PARA ESTE DISTRITO EN ESTE PERIODO");
                    } else if (estadoDistrito.getIdEstadoPrefacturacion() == Parametro.idEstadoPrefacturacion_PREFACTURACION_GENERADA.getInt()) { //3) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("LA PRE-FACTURACI&Oacute;N YA SIDO GENERADA PARA ESTE DISTRITO EN ESTE PERIODO");
                    } else if (estadoDistrito.getIdEstadoPrefacturacion() == Parametro.idEstadoPrefacturacion_GENERANDO_PREFACTURACION.getInt()) { //2) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("LA PRE-FACTURACI&Oacute;N ESTA SIENDO PROCESADA PARA ESTE DISTRITO EN ESTE PERIODO");
                    } else {
                        tbPeriodo = delegateFacturacion.obtenerPeriodo(anio, mes);
                        if (tbPeriodo.getTasaInteres().compareTo(bigDecimalZero) <= 0) {
                            rpta.setId(TO_Respuesta.FRACASO);
                            rpta.setMensaje("NO PUEDE GENERAR LA PRE-FACTURACI&Oacute;N. LA TASA DE INTERÉS DEL PERIODO DEBE SER MAYOR A " + tbPeriodo.getTasaInteres());
                        } else {
                            String cad = procesosComerciales.tarea_generarPreFacturacion(anio, mes, id_provincia, id_distrito, id_ciclo, usuario_responsable);
                            rpta.setId(TO_Respuesta.EXITO);
                            rpta.setMensaje(cad);
                        }

                    }
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("LOS CONSUMOS PARA ESTE PERIODO NO HAN SIDO GENERADOS");
                }
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("El PERIODO NO HA SIDO INICIADO");
            }
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
        }

        return JSONSerializer.toJSON(rpta).toString();

    }

    @RequestMapping(value = "generarFacturacion.htm")
    public @ResponseBody
    String generarFacturacion(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int id_provincia = Util_Request.getInt(request, "id_provincia");
            int id_distrito = Util_Request.getInt(request, "id_distrito");
            int id_ciclo = Util_Request.getInt(request, "id_ciclo");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            TbPeriodo tbPeriodo = null;
            BigDecimal bigDecimalZero = BigDecimal.ZERO;
            String usuario_responsable = this.servicioUsuario.getDniUsuario();
            TbPeriodoEstadoDistrito estadoDistrito = delegateFacturacion.buscarPeriodoEstado(id_provincia, id_distrito, id_ciclo, anio, mes);
            if (estadoDistrito.getFlagIniciado()) {
                if (estadoDistrito.getIdEstadoConsumos() == Parametro.idEstadoConsumos_CONSUMOS_GENERADOS.getInt()) { //3) {
                    if (estadoDistrito.getIdEstadoFacturacion() == Parametro.idEstadoFacturacion_FACTURACION_GENERADA.getInt()) { //3) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("LA FACTURACI&Oacute;N YA SIDO GENERADA PARA ESTE DISTRITO EN ESTE PERIODO");
                    } else if (estadoDistrito.getIdEstadoFacturacion() == Parametro.idEstadoFacturacion_GENERANDO_FACTURACION.getInt()) { //2) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("LA FACTURACI&Oacute;N ESTA SIENDO PROCESADA PARA ESTE DISTRITO EN ESTE PERIODO");
                    } else if (estadoDistrito.getIdEstadoPrefacturacion() == Parametro.idEstadoPrefacturacion_PREFACTURACION_GENERADA.getInt() && estadoDistrito.getIdEstadoFacturacion() == Parametro.idEstadoFacturacion_SIN_GENERAR_FACTURACION.getInt()) { //1) {
                        tbPeriodo = delegateFacturacion.obtenerPeriodo(anio, mes);
                        if (tbPeriodo.getTasaInteres().compareTo(bigDecimalZero) <= 0) {
                            rpta.setId(TO_Respuesta.FRACASO);
                            rpta.setMensaje("NO PUEDE GENERAR LA FACTURACI&Oacute;N. LA TASA DE INTERÉS DEL PERIODO DEBE SER MAYOR A " + tbPeriodo.getTasaInteres());
                        } else {
                            boolean dismimuirDuracionVolPromedioAsignadoSuministros = true;
                            String cad = procesosComerciales.tarea_generarFacturacion(anio, mes, id_provincia, id_distrito, id_ciclo, usuario_responsable, dismimuirDuracionVolPromedioAsignadoSuministros);
                            rpta.setId(TO_Respuesta.EXITO);
                            rpta.setMensaje(cad);
                        }

                    } else if (estadoDistrito.getIdEstadoPrefacturacion() == Parametro.idEstadoPrefacturacion_GENERANDO_PREFACTURACION.getInt()) { //2) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("LA PRE-FACTURACI&Oacute;N ESTA SIENDO PROCESADA PARA ESTE DISTRITO EN ESTE PERIODO");
                    } else if (estadoDistrito.getIdEstadoPrefacturacion() == Parametro.idEstadoPrefacturacion_SIN_GENERAR_PREFACTURACION.getInt()) { //1) {
                        TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, id_provincia, id_distrito, id_ciclo));

                        if (cronogramaFacturacion != null) {
                            if (cronogramaFacturacion.getFechaVencimientoRecibos() != null) {
                                tbPeriodo = delegateFacturacion.obtenerPeriodo(anio, mes);
                                if (tbPeriodo.getTasaInteres().compareTo(bigDecimalZero) <= 0) {
                                    rpta.setId(TO_Respuesta.FRACASO);
                                    rpta.setMensaje("NO PUEDE GENERAR LA FACTURACI&Oacute;N. LA TASA DE INTERÉS DEL PERIODO DEBE SER MAYOR A " + tbPeriodo.getTasaInteres());
                                } else {
                                    boolean dismimuirDuracionVolPromedioAsignadoSuministros = true;
                                    String cad = procesosComerciales.tarea_generarFacturacionDirecta(anio, mes, id_provincia, id_distrito, id_ciclo, usuario_responsable, dismimuirDuracionVolPromedioAsignadoSuministros);
                                    rpta.setId(TO_Respuesta.EXITO);
                                    rpta.setMensaje(cad);
                                }

                            } else {
                                rpta.setId(TO_Respuesta.FRACASO);
                                rpta.setMensaje("ESTABLEZCA LA FECHA DE VENCIMIENTO EN EL CRONOGRAMA PARA LOS RECIBOS");
                            }

                        } else {
                            rpta.setId(TO_Respuesta.FRACASO);
                            rpta.setMensaje("EL CRONOGRAMA PARA ESTE CICLO NO HA SIDO ESTABLECIDO ");
                        }
                    }
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("LOS CONSUMOS PARA ESTE PERIODO NO HAN SIDO GENERADOS");
                }
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("El PERIODO NO HA SIDO INICIADO");
            }
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
        }

        return JSONSerializer.toJSON(rpta).toString();

    }

    @RequestMapping(value = "generarCobroSaldoAFavor.htm")
    public @ResponseBody
    String generarCobroSaldoAFavor(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int id_provincia = Util_Request.getInt(request, "id_provincia");
            int id_distrito = Util_Request.getInt(request, "id_distrito");
            int id_ciclo = Util_Request.getInt(request, "id_ciclo");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            String usuario_responsable = this.servicioUsuario.getDniUsuario();
            boolean rptaCobroSaldoAFavor = delegateFacturacion.generarCobroSaldoAFavor(anio, mes, id_provincia, id_distrito, id_ciclo, usuario_responsable);
            if (rptaCobroSaldoAFavor) {
                rpta.setMensaje("EL PROCESO FUE EJECUTADO SATISFACTORIAMENTE");
            } else {
                rpta.setMensaje("PROCESO TERMINADO, NO SE ENCONTRARON RECIBOS CON SALDO A FAVOR");
            }
            rpta.setId(TO_Respuesta.EXITO);

        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("generarCobroSaldoAFavor.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            verlog.warn(e.getMessage(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
        }

        return JSONSerializer.toJSON(rpta).toString();

    }

    @RequestMapping(value = "verificarPreFacturacion.htm")
    public @ResponseBody
    String verificarPreFacturacion(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int id_provincia = Util_Request.getInt(request, "id_provincia");
            int id_distrito = Util_Request.getInt(request, "id_distrito");
            int id_ciclo = Util_Request.getInt(request, "id_ciclo");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            TbPeriodoEstadoDistrito estadoDistrito = delegateFacturacion.buscarPeriodoEstado(id_provincia, id_distrito, id_ciclo, anio, mes);
            TbPeriodo tbPeriodo = null;
            BigDecimal bigDecimalZero = BigDecimal.ZERO;
            if (estadoDistrito.getFlagIniciado()) {
                if (estadoDistrito.getIdEstadoConsumos() == Parametro.idEstadoConsumos_CONSUMOS_GENERADOS.getInt()) { //3) {
                    if (estadoDistrito.getIdEstadoFacturacion() == Parametro.idEstadoFacturacion_FACTURACION_GENERADA.getInt()) { //3) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("FACTURACI&Oacute;N YA A SIDO GENERADA PARA ESTE DISTRITO EN ESTE PERIODO");
                    } else if (estadoDistrito.getIdEstadoPrefacturacion() == Parametro.idEstadoPrefacturacion_PREFACTURACION_GENERADA.getInt()) { //3) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("PRE-FACTURACI&Oacute;N YA A SIDO GENERADA PARA ESTE DISTRITO EN ESTE PERIODO");
                    } else {
                        TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, id_provincia, id_distrito, id_ciclo));
                        if (cronogramaFacturacion != null) {
                            tbPeriodo = delegateFacturacion.obtenerPeriodo(anio, mes);
                            if (tbPeriodo.getTasaInteres().compareTo(bigDecimalZero) <= 0) {
                                rpta.setId(TO_Respuesta.FRACASO);
                                rpta.setMensaje("NO PUEDE GENERAR LA PRE-FACTURACI&Oacute;N. LA TASA DE INTERÉS DEL PERIODO DEBE SER MAYOR A " + tbPeriodo.getTasaInteres());
                            } else {
                                int cantidad = delegateFacturacion.buscarCantidadSuministros_a_Facturar(anio, mes, id_provincia, id_distrito, id_ciclo);
                                rpta.setId(TO_Respuesta.EXITO);
                                rpta.setMensaje("GENERANDO IMPORTES PARA CERCA DE " + cantidad + " SUMINISTROS ,<br/>ESTE PROCESO TOMARA ALGUNOS MINUTOS, ESPERE POR FAVOR...");
                            }
                        } else {
                            rpta.setId(TO_Respuesta.FRACASO);
                            rpta.setMensaje("NO SE GENERADO EL CRONOGRAMA DE FACTURACION PARA ESTE CICLO");
                        }
                    }
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("LOS CONSUMOS PARA ESTE PERIODO NO HAN SIDO GENERADOS");
                }

            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("El PERIODO NO HA SIDO INICIADO");
            }
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        }

        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "verificarFacturacion.htm")
    public @ResponseBody
    String verificarFacturacion(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int id_provincia = Util_Request.getInt(request, "id_provincia");
            int id_distrito = Util_Request.getInt(request, "id_distrito");
            int id_ciclo = Util_Request.getInt(request, "id_ciclo");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            TbPeriodoEstadoDistrito estadoDistrito = delegateFacturacion.buscarPeriodoEstado(id_provincia, id_distrito, id_ciclo, anio, mes);
            List<TablaBeanBinding_Conceptos> lista = null;
            TbPeriodo tbPeriodo = null;
            BigDecimal bigDecimalZero = BigDecimal.ZERO;
            if (estadoDistrito.getFlagIniciado()) {
                if (estadoDistrito.getIdEstadoConsumos() == Parametro.idEstadoConsumos_CONSUMOS_GENERADOS.getInt()) { //3) {
                    if (estadoDistrito.getIdEstadoFacturacion() == Parametro.idEstadoFacturacion_FACTURACION_GENERADA.getInt()) { //3) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("FACTURACI&Oacute;N YA A SIDO GENERADA PARA ESTE DISTRITO EN ESTE PERIODO");
                    } else if ((estadoDistrito.getIdEstadoPrefacturacion() == Parametro.idEstadoPrefacturacion_PREFACTURACION_GENERADA.getInt() || estadoDistrito.getIdEstadoPrefacturacion() == Parametro.idEstadoPrefacturacion_SIN_GENERAR_PREFACTURACION.getInt()) && estadoDistrito.getIdEstadoFacturacion() == Parametro.idEstadoFacturacion_SIN_GENERAR_FACTURACION.getInt()) { //1) {
                        TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, id_provincia, id_distrito, id_ciclo));

                        if (cronogramaFacturacion != null) {
                            if (cronogramaFacturacion.getFechaVencimientoRecibos() != null) {
                                int dia_de_facturacion = new Fecha(cronogramaFacturacion.getFechaFacturacion()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaFacturacion()).getDiaAnio();
                                int dia_actual = new Fecha(Calendar.getInstance().getTime()).getAnio() * 365 + new Fecha(Calendar.getInstance().getTime()).getDiaAnio();
                                if (dia_actual != dia_de_facturacion) {
                                    rpta.setId(TO_Respuesta.FRACASO);
                                    rpta.setMensaje("LA FECHA ESTABLECIDA PARA GENERAR LA FACTURACION ES EL DIA: " + new Fecha(cronogramaFacturacion.getFechaFacturacion()).getFecha());
                                } else {
                                    //********************
                                    lista = delegateFacturacion.obtenerConceptosNoTienenAsientoInterface(Parametro.idMomento_FACTURACION_ASIENTOS_CONTABLES.getInt());
                                    if (lista == null || lista.isEmpty()) {
                                        tbPeriodo = delegateFacturacion.obtenerPeriodo(anio, mes);
                                        if (tbPeriodo.getTasaInteres().compareTo(bigDecimalZero) <= 0) {
                                            rpta.setId(TO_Respuesta.FRACASO);
                                            rpta.setMensaje("NO PUEDE GENERAR LA FACTURACI&Oacute;N. LA TASA DE INTERÉS DEL PERIODO DEBE SER MAYOR A " + tbPeriodo.getTasaInteres());
                                        } else {
                                            int cantidad = delegateFacturacion.buscarCantidadSuministros_a_Facturar(anio, mes, id_provincia, id_distrito, id_ciclo);
                                            rpta.setId(TO_Respuesta.EXITO);
                                            rpta.setMensaje("GENERANDO LA FACTURACION PARA CERCA DE " + cantidad + " SUMINISTROS,<br/>ESTE PROCESO TOMARA ALGUNOS MINUTOS, ESPERE POR FAVOR...");
                                        }
                                    } else {
                                        rpta.setId(TO_Respuesta.FRACASO);
                                        rpta.setMensaje("NO PUEDE GENERAR LA FACTURACIÓN DEBIDO A QUE HAY " + lista.size() + " CONCEPTOS QUE NO TIENEN ASIENTO CONTABLE");
                                        rpta.setData(JSONSerializer.toJSON(lista).toString());
                                    }

                                }

                            } else {
                                rpta.setId(TO_Respuesta.FRACASO);
                                rpta.setMensaje("ESTABLESCA LA FECHA DE VENCIMIENTO EN EL CRONOGRAMA PARA LOS RECIBOS");
                            }

                        } else {
                            rpta.setId(TO_Respuesta.FRACASO);
                            rpta.setMensaje("EL CRONOGRAMA PARA ESTE CICLO NO HA SIDO ESTABLECIDO ");
                        }

                    } else if (estadoDistrito.getIdEstadoPrefacturacion() == Parametro.idEstadoPrefacturacion_GENERANDO_PREFACTURACION.getInt()) { //2) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("SE ESTA GENERANDO LA PRE-FACTURACI&Oacute;N PARA ESTE DISTRITO EN ESTE PERIODO");
                    }
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("LOS CONSUMOS PARA ESTE PERIODO NO HAN SIDO GENERADOS");
                }

            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("El PERIODO NO HA SIDO INICIADO");
            }
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        }

        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarCronogramaFacturacion.htm")
    public @ResponseBody
    String buscarCronogramaFacturacion(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idCiclo = Util_Request.getInt(request, "idCiclo");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            TbCronogramaFacturacionPK tbCronogramaFacturacionPK = new TbCronogramaFacturacionPK(anio, mes, idProvincia, idDistrito, idCiclo);
            TbCronogramaFacturacion tbCronogramaFacturacion = delegateFacturacion.obtenerCronograma(tbCronogramaFacturacionPK);

            JsonConfig x = new JsonConfig();
            x.registerDefaultValueProcessor(Date.class, new DefaultDefaultValueProcessor() {

                @Override
                public Object getDefaultValue(Class type) {
                    return "";
                }
            });
            x.registerJsonValueProcessor(Date.class, new JsonValueProcessor() {

                @Override
                public Object processArrayValue(Object value, JsonConfig jsonConfig) {
                    return value;
                }

                @Override
                public Object processObjectValue(String key, Object value, JsonConfig jsonConfig) {
                    if (value == null) {
                        return "";
                    }
                    Date d = (Date) value;
                    Fecha f = new Fecha(d);
                    return f.getFecha();
                }
            });
            if (tbCronogramaFacturacion != null) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("CRONOGRAMA DE FACTURACION ENCONTRADO");
                rpta.setData(JSONSerializer.toJSON(tbCronogramaFacturacion, x).toString());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("CRONOGRAMA DE FACTURACION NO ENCONTRADO");
                tbCronogramaFacturacion = delegateFacturacion.buscarTbCronogramaFacturacionInmediatoAnteriorPosible(tbCronogramaFacturacionPK);
                if (tbCronogramaFacturacion != null) {
                    rpta.setData(JSONSerializer.toJSON(tbCronogramaFacturacion, x).toString());
                }
            }
        } catch (ExceptionCronogramaFacturacion e) {
            verlog.warn(e.toString());
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
            if (ExceptionCronogramaFacturacion.Error.NO_EXISTE_CICLO == e.getError()) {
                rpta.setMensaje("ERROR:::" + rpta.getMensaje());
            }
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "verificarCronogramaFacturacionImpresorRecibos.htm")
    public @ResponseBody
    String verificarCronogramaFacturacionImpresorRecibos(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int id_provincia = Util_Request.getInt(request, "id_provincia");
            int id_distrito = Util_Request.getInt(request, "id_distrito");
            int id_ciclo = Util_Request.getInt(request, "id_ciclo");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");

            TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, id_provincia, id_distrito, id_ciclo));

            if (cronogramaFacturacion != null) {
                Date fechaSistema = Calendar.getInstance().getTime();
                Date fechaInicioER = cronogramaFacturacion.getFechaInicioEmisionRecibos();
                Date fechaFinER = cronogramaFacturacion.getFechaFinEmisionRecibos();
                if (Fecha.getDiff(fechaSistema, fechaInicioER, Fecha.CHAR_DAY) >= 0 && Fecha.getDiff(fechaFinER, fechaSistema, Fecha.CHAR_DAY) >= 0) {
                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setMensaje("");
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("NO PUEDE IMPRIMIR LOS RECIBOS EN ESTA FECHA");
                }
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("EL CRONOGRAMA PARA ESTE CICLO NO HA SIDO ESTABLECIDO ");
            }
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "verificarRolUsuarioImpresorRecibos.htm")
    public @ResponseBody
    String verificarRolImprimirRecibo(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            String dni_Usuario = Util_Request.getString(request, "dni_usuario");
            long numRolImprimirRecibos = 7170;
            boolean tienePermisoImprimirRecibos = false;
            List<TbRoles> listaRolesAsignadosUsuario = seguridadDelegate.obtenerRolesAsignadosUsuarioByIdUsuario(dni_Usuario);
            if (listaRolesAsignadosUsuario != null && !listaRolesAsignadosUsuario.isEmpty()) {
                for (TbRoles rol : listaRolesAsignadosUsuario) {
                    if (rol.getNumRol() == numRolImprimirRecibos) {
                        tienePermisoImprimirRecibos = true;
                        break;
                    }
                }
                if (tienePermisoImprimirRecibos) {
                    rpta.setId(TO_Respuesta.EXITO);
                    String usuarioLogueado = "Usuario: " + servicioUsuario.getUsuarioLogueado();
                    usuarioLogueado += " || " + servicioUsuario.getUsuarioLogueadoDescripcionProvincia() + " - " + servicioUsuario.getZonalUsuarioLogueado();
                    rpta.setMensaje(usuarioLogueado);
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("NO TIENE PERMISOS PARA IMPRIMIR RECIBOS");
                }

            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("USUARIO NO TIENE ROLES ASIGNADOS");
            }
        } catch (Exception e) {
            e.printStackTrace();
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "eliminarPreFacturacion.htm")
    public @ResponseBody
    String eliminarPreFacturacion(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();

        int id_provincia = Util_Request.getInt(request, "id_provincia");
        int id_distrito = Util_Request.getInt(request, "id_distrito");
        int id_ciclo = Util_Request.getInt(request, "id_ciclo");
        int anio = Util_Request.getInt(request, "anio");
        int mes = Util_Request.getInt(request, "mes");
        try {
            TbPeriodoEstadoDistrito estadoDistrito = delegateFacturacion.buscarPeriodoEstado(id_provincia, id_distrito, id_ciclo, anio, mes);
            //System.out.println(">>>>>>>>>>>paso1");
            if (estadoDistrito != null) {
                if (estadoDistrito.getIdEstadoFacturacion() == Parametro.idEstadoFacturacion_GENERANDO_FACTURACION.getInt() || estadoDistrito.getIdEstadoFacturacion() == Parametro.idEstadoFacturacion_FACTURACION_GENERADA.getInt()) { //3) {
                    rpta.setId(TO_Respuesta.FRACASO);
                    if (estadoDistrito.getIdEstadoFacturacion() == Parametro.idEstadoFacturacion_GENERANDO_FACTURACION.getInt()) { //2) {
                        rpta.setMensaje("IMPOSIBLE ELIMINAR LA PREFACTURACI&Oacute;N, POR QUE SE ESTA LLEVANDO ACABO EL PROCESO DE FACTURACI&Oacute;N(GENERACION DE RECIBOS) ");
                    }
                    if (estadoDistrito.getIdEstadoFacturacion() == Parametro.idEstadoFacturacion_FACTURACION_GENERADA.getInt()) { //3) {
                        rpta.setMensaje("IMPOSIBLE ELIMINAR LA PREFACTURACI&Oacute;N, POR QUE YA SE GENER&Oacute; EL PROCESO DE FACTURACI&Oacute;N(GENERARCI&Oacute;N DE RECIBOS) ");
                    }
                } else if (estadoDistrito.getIdEstadoPrefacturacion() != Parametro.idEstadoPrefacturacion_PREFACTURACION_GENERADA.getInt()) { //3) {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("A&UacuteN NO SE HA GENERADO LA PREFACTURACI&Oacute;N");
                } else {
                    //System.out.println(">>>>>>>>>>>paso2");
                    String salida = delegateFacturacion.eliminarPreFacturacion(anio, mes, id_provincia, id_distrito, id_ciclo);
                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setMensaje(salida);
                }
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("EL PERIODO EN ESTE DISTRITO NO EXITE");

            }

        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarEstadoComercialDistrito.htm")
    public @ResponseBody
    String buscarEstadoComercialDistrito(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int id_provincia = Util_Request.getInt(request, "id_provincia");
            int id_distrito = Util_Request.getInt(request, "id_distrito");
            int id_ciclo = Util_Request.getInt(request, "id_ciclo");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            String salida[] = delegateFacturacion.buscarEstadoComercialDistrito(anio, mes, id_provincia, id_distrito, id_ciclo);
            Integer cod_estado = Integer.parseInt(salida[0]);
            if (cod_estado >= 30 && cod_estado < 50) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje(salida[1]);
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje(salida[1]);
            }

            JSONObject jo = new JSONObject();
            jo.put("estado", salida[0]);
            jo.put("porcentaje", salida[2]);
            rpta.setData(JSONSerializer.toJSON(jo).toString());

        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarImportesPreFacturados.htm")
    public @ResponseBody
    String buscarImportesPreFacturados(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long num_inscripcion = Util_Request.getLong(request, "num_inscripcion");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            boolean permitirAnulados = false;
            TbSuministro suministro = delegateCatastro.buscarSuministro(num_inscripcion, false);
            boolean requiereNota = false;
            if (suministro != null) {
                TbPeriodoEstadoDistrito estadoDistrito = delegateFacturacion.buscarPeriodoEstado(suministro.getIdProvincia(), suministro.getIdDistrito(), suministro.getTbCiclo().getTbCicloPK().getIdCiclo(), anio, mes);
                TbReciboFacturacion tbReciboFacturacion = delegateFacturacion.obtenerReciboFacturacionByNumInscripcionPeriodo(num_inscripcion, anio, mes);
                if (tbReciboFacturacion != null) {
                    if (tbReciboFacturacion.getIdEstadoReciboT() != Parametro.IdEstadoPagoRF_PENDIENTE.getInt()) {
                        Parametro param = Parametro.getEstadoPagoRF(tbReciboFacturacion.getIdEstadoReciboT());
                        throw new ExceptionComercial("NO PUEDE REFACTURAR. RECIBO EN ESTADO: " + param.getDescripcion());
                    } else {
                        requiereNota = true;
                    }
                }
                List<fa_TableBeanBinding_Importes_PreFacturacion> lista = delegateFacturacion.buscarImportesPreFacturacion(anio, mes, num_inscripcion);
                JSONArray array = new JSONArray();
                JSONObject ob = new JSONObject();
                TbPeriodo periodo = delegateMedicion.buscarPeriodo(new TbPeriodoPK(anio, mes));//obtenerPeriodoActual();

                if (estadoDistrito != null && estadoDistrito.getIdEstadoPrefacturacion() == Parametro.idEstadoPrefacturacion_PREFACTURACION_GENERADA.getInt()) { //3) {

                    if (lista.size() > 0) {
                        fa_TableBeanBinding_Importes_PreFacturacion obj1 = lista.get(0);

                        ob.put("cant_unidad_uso", obj1.getCant_unidad_uso());
                        ob.put("consumo", obj1.getConsumo());
                        ob.put("consumo_area", obj1.getConsumo_area());
                        ob.put("consumo_desague", obj1.getConsumo_desague());
                        ob.put("nombre_titular", obj1.getNombre_titular());
                        ob.put("origen_consumo", obj1.getOrigen_consumo());
                        ob.put("id_servicio", obj1.getId_servicio_consumo_generado());
                        ob.put("is_actual", periodo.getTbPeriodoPK().getIdPeriodoAnio() == anio && periodo.getTbPeriodoPK().getIdPeriodoMes() == mes);

                        if (obj1.getId_tipo_lectura() != null) {
                            ob.put("fecha_lectura", obj1.getFecha_lectura() != null ? new Fecha(obj1.getFecha_lectura()).getFecha() : "");
                            ob.put("fecha_lectura_ant", obj1.getFecha_lectura_ant() != null ? new Fecha(obj1.getFecha_lectura_ant()).getFecha() : "");
                            ob.put("tipo_impedimento", obj1.getId_tipo_impedimento() + ". " + obj1.getTipo_impedimento());
                            ob.put("tipo_lectura", obj1.getId_tipo_lectura() + "-" + obj1.getTipo_lectura());
                            ob.put("lectura", obj1.getLectura());
                            ob.put("lectura_ant", obj1.getLectura_ant());
                            rpta.setMensaje("IMPORTES ENCONTRADOS PARA EL SUMINISTRO");
                        } else {
                            ob.put("fecha_lectura", obj1.getFecha_lectura() != null ? new Fecha(obj1.getFecha_lectura()).getFecha() : "SUMINISTRO SIN MEDICIÓN");
                            ob.put("fecha_lectura_ant", obj1.getFecha_lectura_ant() != null ? new Fecha(obj1.getFecha_lectura_ant()).getFecha() : "SUMINISTRO SIN MEDICIÓN");
                            ob.put("tipo_impedimento", "SUMINISTRO SIN MEDICIÓN");
                            ob.put("tipo_lectura", "SUMINISTRO SIN MEDICIÓN");
                            ob.put("lectura", "SUMINISTRO SIN MEDICIÓN");
                            ob.put("lectura_ant", "SUMINISTRO SIN MEDICIÓN");
                            rpta.setMensaje("IMPORTES ENCONTRADOS , EL SUMINISTRO NO CUENTA CON MEDICION");
                        }

                        if (!(periodo.getTbPeriodoPK().getIdPeriodoAnio() == anio && periodo.getTbPeriodoPK().getIdPeriodoMes() == mes)) {
                            rpta.setMensaje("NO SE PUEDEN MODIFICAR LOS IMPORTES, EL PERIODO ESCOGIDO SE ENCUENTRA CERRADO");
                        }

                        for (fa_TableBeanBinding_Importes_PreFacturacion obj : lista) {
                            JSONObject o = new JSONObject();
                            o.put("cod_cargo", obj.getCod_cargo());
                            o.put("concepto", obj.getConcepto());
                            o.put("no_imponible", obj.getNo_imponible());
                            o.put("monto_imponible", obj.getMonto_imponible());
                            o.put("flag_impo", obj.getFlag_impo());
                            array.add(o);
                        }
                        ob.put("data", JSONSerializer.toJSON(array.toString()).toString());
                        ob.put("requiereNota", requiereNota);
                        if (requiereNota) {
                            throw new ExceptionComercial("ESTA OPCIÓN ES SÓLO PARA PREFACTURACIÓN");
                        }
                        rpta.setId(TO_Respuesta.EXITO);
                        rpta.setData(JSONSerializer.toJSON(ob.toString()).toString());
                    } else {
                        rpta.setMensaje("NO SE ENCONTRARON IMPORTES, PARA EL SUMINISTRO EN ESTE PERIODO");
                        rpta.setId(TO_Respuesta.FRACASO);
                    }
                } else if (estadoDistrito != null) {
                    if (estadoDistrito.getIdEstadoPrefacturacion() == Parametro.idEstadoPrefacturacion_SIN_GENERAR_PREFACTURACION.getInt()) { //1) {
                        rpta.setMensaje("IMPORTES AUN NO GENERADOS EN ESTE PERIODO");
                        rpta.setId(TO_Respuesta.FRACASO);
                    }
                    if (estadoDistrito.getIdEstadoPrefacturacion() == Parametro.idEstadoPrefacturacion_GENERANDO_PREFACTURACION.getInt()) { //2) {
                        rpta.setMensaje("IMPORTES SE ENCUENTRAN GENERANDO EN ESTE MOMENTO");
                        rpta.setId(TO_Respuesta.FRACASO);
                    }
                } else {
                    rpta.setMensaje("EL ESTADO DEL PERIODO NO SE ENCUENTRA DEFINIDO");
                    rpta.setId(TO_Respuesta.FRACASO);
                }
            } else {
                rpta.setMensaje("SUMINISTRO NO ENCONTRADO");
                rpta.setId(TO_Respuesta.FRACASO);
            }

        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("buscarImportesPreFacturados.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "consultarImportesFacturados.htm")
    public @ResponseBody
    String consultarImportesFacturados(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long num_inscripcion = Util_Request.getLong(request, "num_inscripcion");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            TbSuministro suministro = delegateCatastro.consultarSuministro(num_inscripcion);

            TbPeriodoEstadoDistrito estadoDistrito = delegateFacturacion.buscarPeriodoEstado(suministro.getIdProvincia(), suministro.getIdDistrito(), suministro.getTbCiclo().getTbCicloPK().getIdCiclo(), anio, mes);
//            TbReciboFacturacion tbReciboFacturacion = delegateFacturacion.obtenerReciboFacturacionByNumInscripcionPeriodo(num_inscripcion, anio, mes);

            List<fa_TableBeanBinding_Importes_PreFacturacion> lista = delegateFacturacion.buscarImportesPreFacturacion(anio, mes, num_inscripcion);
            JSONArray array = new JSONArray();
            JSONObject ob = new JSONObject();
            TbPeriodo periodo = delegateMedicion.buscarPeriodo(new TbPeriodoPK(anio, mes));//obtenerPeriodoActual();

            if (estadoDistrito != null && estadoDistrito.getIdEstadoPrefacturacion() == Parametro.idEstadoPrefacturacion_PREFACTURACION_GENERADA.getInt()) { //3) {

                if (lista.size() > 0) {
                    fa_TableBeanBinding_Importes_PreFacturacion obj1 = lista.get(0);
                    ob.put("habilitado", suministro.getHabilitado());
                    ob.put("cant_unidad_uso", obj1.getCant_unidad_uso());
                    ob.put("consumo", obj1.getConsumo());
                    ob.put("consumo_area", obj1.getConsumo_area());
                    ob.put("consumo_desague", obj1.getConsumo_desague());
                    ob.put("nombre_titular", obj1.getNombre_titular());
                    ob.put("origen_consumo", obj1.getOrigen_consumo());
                    ob.put("id_servicio", obj1.getId_servicio_consumo_generado());
                    ob.put("is_actual", periodo.getTbPeriodoPK().getIdPeriodoAnio() == anio && periodo.getTbPeriodoPK().getIdPeriodoMes() == mes);

                    //obtener categorias del suministro
                    List<TbCategoria> listaCategorias = delegateCatastro.obtenerCategoriaDelSuministro(suministro.getNumInscripcion());
                    List<TO_ObjetoTipo> listCategorias = Utiles_Convert_Entidad_TO.convierteCategoriaATO(listaCategorias);
                    //
                    ob.put("lista_categorias", listCategorias);

                    if (obj1.getId_tipo_lectura() != null) {
                        ob.put("fecha_lectura", obj1.getFecha_lectura() != null ? new Fecha(obj1.getFecha_lectura()).getFecha() : "");
                        ob.put("fecha_lectura_ant", obj1.getFecha_lectura_ant() != null ? new Fecha(obj1.getFecha_lectura_ant()).getFecha() : "");
                        ob.put("tipo_impedimento", obj1.getId_tipo_impedimento() + ". " + obj1.getTipo_impedimento());
                        ob.put("tipo_lectura", obj1.getId_tipo_lectura() + "-" + obj1.getTipo_lectura());
                        ob.put("lectura", obj1.getLectura());
                        ob.put("lectura_ant", obj1.getLectura_ant());
                        rpta.setMensaje("IMPORTES ENCONTRADOS PARA EL SUMINISTRO");
                    } else {
                        ob.put("fecha_lectura", obj1.getFecha_lectura() != null ? new Fecha(obj1.getFecha_lectura()).getFecha() : "SUMINISTRO SIN MEDICIÓN");
                        ob.put("fecha_lectura_ant", obj1.getFecha_lectura_ant() != null ? new Fecha(obj1.getFecha_lectura_ant()).getFecha() : "SUMINISTRO SIN MEDICIÓN");
                        ob.put("tipo_impedimento", "SUMINISTRO SIN MEDICIÓN");
                        ob.put("tipo_lectura", "SUMINISTRO SIN MEDICIÓN");
                        ob.put("lectura", "SUMINISTRO SIN MEDICIÓN");
                        ob.put("lectura_ant", "SUMINISTRO SIN MEDICIÓN");
                        rpta.setMensaje("IMPORTES ENCONTRADOS , EL SUMINISTRO NO CUENTA CON MEDICION");
                    }

                    if (!(periodo.getTbPeriodoPK().getIdPeriodoAnio() == anio && periodo.getTbPeriodoPK().getIdPeriodoMes() == mes)) {
                        rpta.setMensaje("NO SE PUEDEN MODIFICAR LOS IMPORTES, EL PERIODO ESCOGIDO SE ENCUENTRA CERRADO");
                    }

                    for (fa_TableBeanBinding_Importes_PreFacturacion obj : lista) {
                        JSONObject o = new JSONObject();
                        o.put("cod_cargo", obj.getCod_cargo());
                        o.put("concepto", obj.getConcepto());
                        o.put("no_imponible", obj.getNo_imponible());
                        o.put("monto_imponible", obj.getMonto_imponible());
                        o.put("flag_impo", obj.getFlag_impo());
                        array.add(o);
                    }
                    ob.put("data", JSONSerializer.toJSON(array.toString()).toString());

                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setData(JSONSerializer.toJSON(ob.toString()).toString());
                } else {
                    rpta.setMensaje("NO SE ENCONTRARON IMPORTES, PARA EL SUMINISTRO EN ESTE PERIODO");
                    rpta.setId(TO_Respuesta.FRACASO);
                }
            } else if (estadoDistrito != null) {
                if (estadoDistrito.getIdEstadoPrefacturacion() == Parametro.idEstadoPrefacturacion_SIN_GENERAR_PREFACTURACION.getInt()) { //1) {
                    rpta.setMensaje("IMPORTES AUN NO GENERADOS EN ESTE PERIODO");
                    rpta.setId(TO_Respuesta.FRACASO);
                }
                if (estadoDistrito.getIdEstadoPrefacturacion() == Parametro.idEstadoPrefacturacion_GENERANDO_PREFACTURACION.getInt()) { //2) {
                    rpta.setMensaje("IMPORTES SE ENCUENTRAN GENERANDO EN ESTE MOMENTO");
                    rpta.setId(TO_Respuesta.FRACASO);
                }
            } else {
                rpta.setMensaje("EL ESTADO DEL PERIODO NO SE ENCUENTRA DEFINIDO");
                rpta.setId(TO_Respuesta.FRACASO);
            }

        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("consultarImportesFacturados.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "obtenerListaConceptos.htm")
    public @ResponseBody
    String obtenerListaConceptos(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            List<TbConceptos> list = delegateFacturacion.buscarTodosTbConceptos();
            verlog.debug(list.toString());
            List<TO_Concepto> convierteConceptosATO = Utiles_Convert_Entidad_TO.convierteConceptosATO(list);
            verlog.debug(convierteConceptosATO.toString());
            respuesta.setData(JSONSerializer.toJSON(convierteConceptosATO).toString());
            respuesta.setMensaje("SE HAN OBTENIDO " + list.size() + " CONCEPTOS");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionAdministrarTablas ex) {
            respuesta.setMensaje("ERROR: " + ex.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCIÓN: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarAmbitoTarifarioCategoriaVolumenesAsignadosPorProvinciaDistritoCategoria.htm")
    public @ResponseBody
    String buscarAmbitoTarifarioCategoriaVolumenesAsignadosPorProvinciaDistritoCategoria(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        int idProvincia = ((Util_Request.getString(request, "idProvincia") == null) ? 0 : Util_Request.getInt(request, "idProvincia"));
        int idDistrito = ((Util_Request.getString(request, "idDistrito") == null) ? 0 : Util_Request.getInt(request, "idDistrito"));
        int idCorrCategoria = ((Util_Request.getString(request, "idCategoria") == null) ? 0 : Util_Request.getInt(request, "idCategoria"));

        try {
            List<AmbitoTarifarioCategoriaVolumenesAsignados_TO> listaAmbitoTarifarioCategoriaVolumenesAsignados = delegateFacturacion.buscarAmbitoTarifarioCategoriaVolumenesAsignadosPorProvinciaDistritoCategoria(idProvincia, idDistrito, idCorrCategoria);
            JSONArray arrayJSON = new JSONArray();
            if (listaAmbitoTarifarioCategoriaVolumenesAsignados != null) {
                for (AmbitoTarifarioCategoriaVolumenesAsignados_TO temp : listaAmbitoTarifarioCategoriaVolumenesAsignados) {
                    JSONObject obJSON = new JSONObject();
                    obJSON.put("id", temp.getV_id_corr_categoria_volumen_asignado());
                    obJSON.put("descripcion", temp.getV_volumen_asignado());
                    arrayJSON.add(obJSON);
                }
                respuesta.setData(arrayJSON.toString());
                respuesta.setMensaje("");
                respuesta.setId(TO_Respuesta.EXITO);
            } else {
                respuesta.setMensaje("NO SE ENCONTRÓ VOLUMEN  ASIGNADO PARA PROVINCIA-DISTRITO-CATEGORÍA SELECCIONADA");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (ExceptionAdministrarTablas ex) {
            respuesta.setMensaje("ERROR: " + ex.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
            respuesta.setMensaje("EXCEPCIÓN: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "verificarPreFacturacion2.htm")
    public @ResponseBody
    String verificarPreFacturacion2(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();

        int id_provincia = Util_Request.getInt(request, "id_provincia");
        int id_distrito = Util_Request.getInt(request, "id_distrito");
        int id_ciclo = Util_Request.getInt(request, "id_ciclo");
        int mes = Util_Request.getInt(request, "mes");
        int anio = Util_Request.getInt(request, "anio");

        try {
            List<fa_TableBeanBinding_Recibo_Facturacion_Flag> lista = delegateFacturacion.buscarReciboFacturacionFlag(anio, mes, id_provincia, id_distrito, id_ciclo);
            if (lista.size() > 0) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("GENERADO CORRECTAMENTE LA BASE DE DATOS SQLITE");
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO GENERADA LA BASE DE DATOS SQLITE");
                if (lista.isEmpty()) {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("NO SE GENERO BD. RECIBOS DE FACTURACION NO ENCONTRADOS");
                } else {
                    rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
                    rpta.setMensaje("NO SE QUE PASÓ,");
                }
            }
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "detalleReciboFacturacionNota.htm")
    public @ResponseBody
    String detalleReciboFacturacionParaNota(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            ReciboFacCol reciboFacCol;
            String codrec = Util_Request.getString(request, "codrec");
            Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
            String[] codigoRecibo = Funciones.getCodigosRecibo(codrec);
            String serie = codigoRecibo[0];
            String codigo = codigoRecibo[1];
            String verificacion = codigoRecibo[2];
            reciboFacCol = delegateFacturacion.buscarReciboFacturacionDetalle_Nota(serie, codigo, verificacion, numSolicitud);
            if (reciboFacCol == null) throw new ExceptionComercial("RECIBO DE FACTURACIÓN NO ENCONTRADO");
            respuesta.setData(JSONSerializer.toJSON(reciboFacCol).toString());
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
//            System.out.println("error 1");
            verlog.warn("detalleReciboFacturacionNota.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCIÓN:" + ex.toString());
//            System.out.println("error 2");
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "detalleReciboFacturacionNegociacion.htm")
    public @ResponseBody
    String detalleReciboFacturacionNegociacion(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            ReciboFacCol reciboFacCol = null;
            long idCorrRecFac = Util_Request.getLong(request, "idCorrRecFac");
            reciboFacCol = delegateFacturacion.buscarReciboFacturacionDetalle_Negociacion(idCorrRecFac);
            if (reciboFacCol == null) {
                throw new ExceptionComercial("RECIBO DE FACTURACIÓN NO ENCONTRADO");
            }
            String generarCodigoRecibo = Funciones.generarCodigoRecibo(reciboFacCol.getSerie(), reciboFacCol.getCodigo(), reciboFacCol.getVerificacion());
            respuesta.setMensaje("RECIBO DE FACTURACIÓN " + generarCodigoRecibo + " ENCONTRADO");
            respuesta.setData(JSONSerializer.toJSON(reciboFacCol).toString());
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("detalleReciboFacturacionNegociacion.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCIÓN:" + ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "detalleReciboColateralNota.htm")
    public @ResponseBody
    String detalleReciboColateralParaNota(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            ReciboFacCol reciboFacCol;
            String codrec = Util_Request.getString(request, "codrec");
            Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
            String[] codigoRecibo = Funciones.getCodigosRecibo(codrec);
            String serie = codigoRecibo[0];
            String codigo = codigoRecibo[1];
            String verificacion = codigoRecibo[2];
            reciboFacCol = delegateFacturacion.buscarReciboColateralDetalle_Nota(serie, codigo, verificacion, numSolicitud);            
            respuesta.setData(JSONSerializer.toJSON(reciboFacCol).toString());
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("detalleReciboColateralNota.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCIÓN:" + ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();

    }

    private List<DetalleServConc> obtenerFiltrarListaServConc(JSONArray arrayConceptos) {
        List<DetalleServConc> lista = null;
        if (arrayConceptos == null) {
            return lista;
        }
        lista = new ArrayList<DetalleServConc>(1);
        for (int i = 0; i < arrayConceptos.size(); i++) {
            JSONObject concepto = arrayConceptos.getJSONObject(i);
            DetalleServConc detalle = new DetalleServConc();
            detalle.setNumServicio(concepto.getInt("numServicio"));
            detalle.setIdConcepto(concepto.getInt("idConcepto"));            
            detalle.setDescripcionConcepto(concepto.getString("descripcionConcepto"));
            detalle.setIdCorrRecFac(concepto.getLong("idCorrRecFac"));
            detalle.setMonto(concepto.getDouble("monto"));
            detalle.setCantidad(1);
            lista.add(detalle);
        }

        return lista;
    }

    @RequestMapping(value = "emitirNotaReciboFacturacion.htm")
    public @ResponseBody
    String emitirNotaReciboFacturacion(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String codrec = Util_Request.getString(request, "codrec");
            String[] componentesCodigoRecibo = Funciones.getCodigosRecibo(codrec);
            String serie = componentesCodigoRecibo[0];
            String codigo = componentesCodigoRecibo[1];
            String verificacion = componentesCodigoRecibo[2];
            String servconcs = Util_Request.getString(request, "servconcs");
            Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
            BigDecimal montoOriginal = Util_Request.getBigDecimal(request, "montoOriginal");
            BigDecimal montoNuevo = Util_Request.getBigDecimal(request, "montoNuevo");
            JSONArray arrayConceptos = JSONArray.fromObject(servconcs);
            List<DetalleServConc> listaDetalleServConcs = obtenerFiltrarListaServConc(arrayConceptos);
            TbNota tbNota = delegateFacturacion.emitirNotaFacturacion(serie, codigo, verificacion, listaDetalleServConcs, numSolicitud, montoOriginal, montoNuevo);
            JSONObject json = new JSONObject();
            json.put("idCorrTbNota", tbNota.getIdCorrTbNota());
            json.put("idCorrTbNotaDevolucion", tbNota.getIdCorrTbNotaDevolucion());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(json.toString()).toString());
            respuesta.setMensaje("SE HA GUARDADO SATISFACTORIAMENTE LA NOTA DE " + Parametro.getTipoNota(tbNota.getIdTipoNota()).getDescripcion() + " Nro " + tbNota.getIdCorrTbNota() + (tbNota.getIdCorrTbNotaDevolucion() == null ? "." : " Y LA NOTA DE DEVOLUCION Nro " + tbNota.getIdCorrTbNotaDevolucion()));
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("emitirNotaReciboFacturacion.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "emitirNotaReciboColateral.htm")
    public @ResponseBody
    String emitirNotaReciboColateral(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String codrec = Util_Request.getString(request, "codrec");
            String[] componentesCodigoRecibo = Funciones.getCodigosRecibo(codrec);
            String serie = componentesCodigoRecibo[0];
            String codigo = componentesCodigoRecibo[1];
            String verificacion = componentesCodigoRecibo[2];
            String servconcs = Util_Request.getString(request, "servconcs");
            Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
            BigDecimal montoOriginal = Util_Request.getBigDecimal(request, "montoOriginal");
            BigDecimal montoNuevo = Util_Request.getBigDecimal(request, "montoNuevo");
            JSONArray arrayConceptos = JSONArray.fromObject(servconcs);
            List<DetalleServConc> listaDetalleServConcs = obtenerFiltrarListaServConc(arrayConceptos);
            TbNota tbNota = delegateFacturacion.emitirNotaColateral(serie, codigo, verificacion, listaDetalleServConcs, numSolicitud, montoOriginal, montoNuevo);
            JSONObject json = new JSONObject();
            json.put("idCorrTbNota", tbNota.getIdCorrTbNota());
            json.put("idCorrTbNotaDevolucion", tbNota.getIdCorrTbNotaDevolucion());            
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(json.toString()).toString());;
            //respuesta.setMensaje("SE HA REGISTRADO SATISFACTORIAMENTE LA NOTA Nro " + tbNota.getIdCorrTbNota());
            respuesta.setMensaje("SE HA GUARDADO SATISFACTORIAMENTE LA NOTA DE " + Parametro.getTipoNota(tbNota.getIdTipoNota()).getDescripcion() + " Nro " + tbNota.getIdCorrTbNota() + (tbNota.getIdCorrTbNotaDevolucion() == null ? "." : " Y LA NOTA DE DEVOLUCION Nro " + tbNota.getIdCorrTbNotaDevolucion()));
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("emitirNotaReciboColateral.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "emitirNotasQuiebre.htm")
    public @ResponseBody
    String emitirNotasQuiebre(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String codrec = Util_Request.getString(request, "codrec");
//            int estado = Util_Request.getInt(request, "estado");
            String[] componentesCodigoRecibo = Funciones.getCodigosRecibo(codrec);
            String serie = componentesCodigoRecibo[0];
            String codigo = componentesCodigoRecibo[1];
            String verificacion = componentesCodigoRecibo[2];
            String servconcs = Util_Request.getString(request, "servconcs");
            BigDecimal montoOriginal = Util_Request.getBigDecimal(request, "montoOriginal");
            BigDecimal montoNuevo = Util_Request.getBigDecimal(request, "montoNuevo");
            JSONArray arrayConceptos = JSONArray.fromObject(servconcs);
//            Parametro resultado = null;
//            if (estado == 1) {
//                resultado = Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO;
//            } else if (estado == 2) {
//                resultado = Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO;
//            } else {
//                throw new ExceptionComercial("ESTADO NO REGISTRADO");
//            }
            List<DetalleServConc> listaDetalleServConcs = obtenerFiltrarListaServConc(arrayConceptos);
            TbNota tbNota = delegateFacturacion.emitirNotaFacturacion(serie, codigo, verificacion, listaDetalleServConcs, Long.valueOf(0), montoOriginal, montoNuevo);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData("" + tbNota.getIdCorrTbNota());
            respuesta.setMensaje("SE GUARD&Oacute; NOTA SATISFACTORIAMENTE");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("emitirNotasQuiebre.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            verlog.warn(e.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "GenerarRep_Fact_Nota.htm")
    public @ResponseBody
    String GenerarRep_Mac_Nota(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        Long idCorr = Util_Request.getLong(req, "id_corr_nota");
        boolean duplicado = (req.getParameter("duplicado") == null) ? false : Util_Request.getBoolean(req, "duplicado");
        String mensaje = "";
        if (duplicado) mensaje = "DUPLICADO ";
        try {
            Map parametros = new HashMap();
            parametros.put("v_id_corr", idCorr);
            parametros.put("duplicado", duplicado);
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            visualizarReporteWeb(parametros, "Rep_Mac_Nota_x_Id_corr", req, res, mensaje + "NOTA NUM " + idCorr);            

        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
        return "#";
    }

    @RequestMapping(value = "GenerarRep_Mac_Nota_Proceso_Reclamo.htm")
    public @ResponseBody
    String GenerarRep_Mac_Nota_Proceso_Reclamo(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        Long numDocumento = Util_Request.getLong(req, "num_documento");
        Integer tipoDocumento = Util_Request.getInt(req, "tipo_documento");
        boolean duplicado = (req.getParameter("duplicado") == null) ? false : Util_Request.getBoolean(req, "duplicado");
        String mensaje = "";
        if (duplicado) {
            mensaje = "DUPLICADO ";
        }
        try {
            Map parametros = new HashMap();
            parametros.put("num_negociacion", numDocumento);
            parametros.put("num_solicitud_aplicacion", numDocumento);
            parametros.put("num_recurso_reconsideracion", numDocumento);
            parametros.put("num_queja", numDocumento);
            parametros.put("duplicado", duplicado);
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            switch (tipoDocumento) {
                case 1:
                    visualizarReporteWeb(parametros, "Rep_Mac_Notas_Recibos_Refacturados", req, res, mensaje + " NOTAS GENERADAS DE  RECIBOS REFATURADOS DE NEGOCIACION " + numDocumento);
                    break;
                case 2:
                    visualizarReporteWeb(parametros, "Rep_Mac_Notas_Recibos_Refacturados_Recurso_Reconsideracion", req, res, mensaje + " NOTAS GENERADAS DE  RECIBOS REFACTURADOS DE RECURSO DE RECONSIDERACION " + numDocumento);
                    break;
                case 3:
                    visualizarReporteWeb(parametros, "Rep_Mac_Notas_Recibos_Refacturados_Solicitud_Aplicacion", req, res, mensaje + " NOTAS GENERADAS DE  RECIBOS REFACTURADOS DE SOLICITUD DE APLICACION " + numDocumento);
                    break;
                case 4:
                    System.out.println("-------------------"+numDocumento);
                    visualizarReporteWeb(parametros, "Rep_Mac_Notas_Recibos_Refacturados_Queja", req, res, mensaje + " NOTAS GENERADAS DE  RECIBOS REFACTURADOS DE QUEJA " + numDocumento);
                    break;    
            }
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
        return "#";
    }

    @RequestMapping(value = "imprimirCronogramaFacturacion.htm")
    public @ResponseBody
    String imprimirCronogramaFacturacion(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        int idProvincia = Util_Request.getInt(req, "idProvincia");
        int idDistrito = Util_Request.getInt(req, "idDistrito");
        int idCiclo = Util_Request.getInt(req, "idCiclo");
        int mes = Util_Request.getInt(req, "mes");
        int anio = Util_Request.getInt(req, "anio");
        String titulo = "CRONOGRAMA FACTURACION " + idProvincia + "_" + idDistrito + "_" + idCiclo + "_" + anio + "_" + mes + "_" + (Calendar.getInstance()).getTimeInMillis();
        try {
            Map parametros = new HashMap();
            parametros.put("idProvincia", idProvincia);
            parametros.put("idDistrito", idDistrito);
            parametros.put("idCiclo", idCiclo);
            parametros.put("mes", mes);
            parametros.put("anio", anio);
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            visualizarReporteWeb(parametros, "Rep_Fac_CronogramaFacturacion", req, res, titulo);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
        return "#";
    }

    @RequestMapping(value = "refacturar_importes.htm")
    public @ResponseBody
    String refacturar_importes(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();

        Long num_inscripcion = Util_Request.getLong(request, "num_inscripcion");
        Integer consumo_agua = Util_Request.getInt(request, "consumo_agua");
        Integer consumo_desague = null;
        BigDecimal consumo_area = Util_Request.getBigDecimal(request, "consumo_area");
        Boolean generarNota = Util_Request.getBoolean(request, "generarNota");
        String idTipoServicioSuministro = Util_Request.getString(request, "idTipoServicioSuministro");
        Integer anio_refacturar = Util_Request.getInt(request, "id_periodo_anio");
        Integer mes_refacturar = Util_Request.getInt(request, "id_periodo_mes");
        Integer consumoAnterior = Util_Request.getInt(request, "consumo_anterior");
        Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
        String motivoRefacturacion = Util_Request.getString(request, "motivo_refacturacion");
        String idCorrNotaGenerado;
        Integer consumoNuevo = consumo_agua;
        try {
            Parametro param = Parametro.getTipoServicio(idTipoServicioSuministro);
            switch (param) {
                case IdTipoServicioT_AGUA_Y_DESAGUE:
                    consumo_desague = consumo_agua;
                    break;
                case IdTipoServicioT_AGUA:
                    consumo_desague = 0;
                    break;
                case IdTipoServicioT_DESAGUE:
                    consumo_desague = consumo_agua;
                    consumo_agua = 0;
                    break;
            }
//            TbPeriodo periodo = delegateMedicion.obtenerPeriodoActual();
            if (anio_refacturar == null) throw new ExceptionComercial("AÑO NO PUEDE SER VACÍO");
            if (mes_refacturar == null) throw new ExceptionComercial("MES NO PUEDE SER VACÍO");
            if (generarNota != null && generarNota) {
                idCorrNotaGenerado = delegateFacturacion.generar_nota_recibo_refacturado(num_inscripcion, anio_refacturar, mes_refacturar, consumo_agua, consumo_desague, consumo_area, servicioUsuario.getDniUsuario(), numSolicitud);
                rpta.setMensaje("SE HA GENERADO NOTA Nro " + idCorrNotaGenerado);
                rpta.setData(idCorrNotaGenerado);
            } else {
                delegateFacturacion.actualizar_consumos_suministro(num_inscripcion, anio_refacturar, mes_refacturar, consumo_agua, consumo_desague, consumo_area);
                delegateFacturacion.refacturar_importes(num_inscripcion, anio_refacturar, mes_refacturar, consumoNuevo, consumoAnterior, motivoRefacturacion);
                rpta.setMensaje("LA ACTUALIZACION DE CONSUMOS E IMPORTES SE DIO CORRECTAMENTE.");
            }

            rpta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("refacturar_importes.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarEstadoDistritoPeriodo.htm")
    public @ResponseBody
    String buscarEstadoDistritoPeriodo(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        int idPeriodoAnio = Util_Request.getInt(request, "anio");
        int idPeriodoMes = Util_Request.getInt(request, "mes");
        int idProvincia = Util_Request.getInt(request, "idProvincia");
        int idDistrito = Util_Request.getInt(request, "idDistrito");
        int idCiclo = Util_Request.getInt(request, "idCiclo");
        try {
            TbPeriodo tbPeriodo = delegateMedicion.buscarPeriodo(new TbPeriodoPK(idPeriodoAnio, idPeriodoMes));
            if (tbPeriodo == null) {
                throw new ExceptionComercial("PERIODO NO REGISTRADO");
            }
            if (tbPeriodo.getFlagCerrado()) {
                throw new ExceptionComercial("PERIODO SE ENCUENTRA CERRADO");
            }

            String salida[] = delegateFacturacion.buscarEstadoComercialDistritoParaPersonalizarMensajesRecibo(idPeriodoAnio, idPeriodoMes, idProvincia, idDistrito, idCiclo);
            Integer cod_estado = Integer.parseInt(salida[0]);
            if (cod_estado != Parametro.Facturacion_Generada_Provincia_Distrito_Ciclo.getInt()) {
                throw new ExceptionComercial(salida[1]);
            } else {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("");
            }

        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("buscarEstadoDistritoPeriodo.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarConceptosAsientos.htm")
    public @ResponseBody
    String buscarConceptosAsientos(ModelMap modelo, HttpServletRequest request) throws Exception {
        long idConcepto = Util_Request.getLong(request, "idConcepto");
        TO_Respuesta respuesta = new TO_Respuesta();
        List<TbAsientosInterface> listaTbAsientosInterface;
        try {
            listaTbAsientosInterface = delegateFacturacion.buscarConceptosAsientos(idConcepto);
            if (listaTbAsientosInterface != null) {
                if (!listaTbAsientosInterface.isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    for (TbAsientosInterface tbAsientosInterface : listaTbAsientosInterface) {
                        JSONObject jsono = new JSONObject();
                        jsono.put("id_concepto", tbAsientosInterface.getTbAsientosInterfacePK().getIdConcepto());
                        jsono.put("id_momento", tbAsientosInterface.getTbAsientosInterfacePK().getIdMomento());
                        jsono.put("nro_cuenta_debe", tbAsientosInterface.getNroCuentaDebe());
                        jsono.put("nro_cuenta_haber", tbAsientosInterface.getNroCuentaHaber());
                        jsono.put("rec_nro_cuenta_debe", tbAsientosInterface.getReclasificacionCuentaDebe());
                        jsono.put("rec_nro_cuenta_haber", tbAsientosInterface.getReclasificacionCuentaHaber());
                        jSONArray.add(jsono);
                    }
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setData(JSONSerializer.toJSON(jSONArray).toString());
                    respuesta.setMensaje("SE ENCONTRO EL CONCEPTO CON ASIENTOS");

                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("NO SE ENCONTRO EL CONCEPTO CON ASIENTOS");
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE ENCONTRO EL CONCEPTO CON ASIENTOS");
            }

        } catch (RuntimeException ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION:" + ex.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "guardarConceptosAsientos.htm")//Se registra y actualiza
    public @ResponseBody
    String guardarConceptosAsientos(ModelMap modelo, HttpServletRequest request) throws Exception {

        TO_Respuesta respuesta = new TO_Respuesta();
        List<TbAsientosInterface> listaTbAsientosInterface = new ArrayList<TbAsientosInterface>();
        try {
            JSONArray listConceptosAsientos = JSONArray.fromObject(request.getParameter("data"));
            for (int i = 0; i < listConceptosAsientos.size(); i++) {
                JSONObject obj = listConceptosAsientos.getJSONObject(i);
                TbAsientosInterface tbAsientosInterface = new TbAsientosInterface();
                TbAsientosInterfacePK tbAsientosInterfacePK = new TbAsientosInterfacePK(obj.getLong("idConcepto"), obj.getInt("idMomento"));
                tbAsientosInterface.setTbAsientosInterfacePK(tbAsientosInterfacePK);
                tbAsientosInterface.setNroCuentaDebe(obj.getString("nroCuentaDebe"));
                tbAsientosInterface.setNroCuentaHaber(obj.getString("nroCuentaHaber"));
                tbAsientosInterface.setReclasificacionCuentaDebe(obj.getString("recNroCuentaDebe"));
                tbAsientosInterface.setReclasificacionCuentaHaber(obj.getString("recNroCuentaHaber"));
                tbAsientosInterface.setTbConceptos(new TbConceptos(obj.getLong("idConcepto")));
                tbAsientosInterface.setIdUsuario(this.servicioUsuario.getDniUsuario());
                listaTbAsientosInterface.add(tbAsientosInterface);
            }
            delegateFacturacion.guardarConceptosAsientos(listaTbAsientosInterface);
            respuesta.setId(TO_Respuesta.EXITO);
            //respuesta.setData("");
            respuesta.setMensaje("REGISTRADO CON EXITO");
        } catch (ExceptionAdministrarTablas ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.toString());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION:" + ex.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "generarAsientosContablesRecibosFacturacion.htm")
    public @ResponseBody
    String generarAsientosContablesRecibosFacturacion(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int id_provincia = Util_Request.getInt(request, "id_provincia");
            int id_distrito = Util_Request.getInt(request, "id_distrito");
            int id_ciclo = Util_Request.getInt(request, "id_ciclo");
            int anio_facturacion = Util_Request.getInt(request, "anio");
            int mes_facturacion = Util_Request.getInt(request, "mes");
            String mensaje = delegateFacturacion.insertarAsientoContableRecibosFacturacionGenerados(anio_facturacion, mes_facturacion, id_provincia, id_distrito, id_ciclo);
            if (mensaje != null) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setData("" + mensaje.split(":::")[1]);
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO EXISTE EL ESTADO DISTRITO");
            }
        } catch (Exception e) {
            verlog.warn("EXCEPCTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarDatosReclamoParaNegociacionConsulta.htm")
    public @ResponseBody
    String buscarDatosReclamoParaNegociacionConsulta(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        JSONObject jsono = new JSONObject();
        try {
            long numReclamo = Util_Request.getLong(request, "numReclamo");
            RecibosRefacturadosPorReclamo recibosRefacturadosPorReclamo = delegateReclamos.buscarRecibosParaRefacturarPorReclamo(numReclamo);
            respuesta.setData(JSONSerializer.toJSON(recibosRefacturadosPorReclamo).toString());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("RECLAMO ENCONTRADO");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarDatosReclamoParaNegociacionConsulta.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "buscarRecibosParaRefacturarPorProcesoReclamo.htm")
    public @ResponseBody
    String buscarRecibosParaRefacturarPorProcesoReclamo(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        JSONObject jsono = new JSONObject();
        try {
            long numReclamo = Util_Request.getLong(request, "numReclamo");
            int tipoDocumento = Util_Request.getInt(request, "tipoDocumento");
            RecibosRefacturadosPorReclamo recibosRefacturadosPorReclamo = null;
            switch (tipoDocumento) {
                case 1:
                    recibosRefacturadosPorReclamo = delegateReclamos.buscarRecibosParaRefacturarPorReclamo(numReclamo);
                    break;
                case 2:
                    recibosRefacturadosPorReclamo = delegateReclamos.buscarRecibosParaRefacturarPorRecursoReconsideracion(numReclamo);
                    break;
                case 3:
                    recibosRefacturadosPorReclamo = delegateReclamos.buscarRecibosParaRefacturarPorSolicitudAplicacion(numReclamo);
                    break;
                case 4:
                    recibosRefacturadosPorReclamo = delegateReclamos.buscarRecibosParaRefacturarPorQueja(numReclamo);
                    break;
            }
            int canRecRefEstadoPendiente = 0, canRecRefEstadoCancelado = 0;
            if (recibosRefacturadosPorReclamo != null && !recibosRefacturadosPorReclamo.getListaReciboDeReclamo().isEmpty()) {
                List<TO_ReciboFacturacion> listaRecibosReclamados = recibosRefacturadosPorReclamo.getListaReciboDeReclamo();
                for (TO_ReciboFacturacion toTemp : listaRecibosReclamados) {
                    Integer estadoActualRecibo = Integer.parseInt(toTemp.getIdEstadoReciboT());
                    if (estadoActualRecibo != Parametro.IdEstadoPagoRF_RECLAMO.getInt() && tipoDocumento!=4) {
                        Parametro param = Parametro.getEstadoPagoRF(estadoActualRecibo.shortValue());
                        throw new ExceptionComercial("NO PUEDE REFACTURAR. RECIBOS EN ESTADO: " + param.getDescripcion());
                    }
//                    System.out.println("toTemp.getIdEstadoOriginalReciboT(): " + toTemp.getIdEstadoOriginalReciboT());
                    if (toTemp.getIdEstadoOriginalReciboT().equals(Parametro.IdEstadoPagoRF_PENDIENTE.getVal())) {
                        canRecRefEstadoPendiente++;
                    } else if (toTemp.getIdEstadoOriginalReciboT().equals(Parametro.IdEstadoPagoRF_CANCELADO.getVal())) {
                        canRecRefEstadoCancelado++;
                    }
                }
            }
            JsonConfig x = new JsonConfig();
            x.registerDefaultValueProcessor(Boolean.class, new DefaultDefaultValueProcessor() {
                @Override
                public Object getDefaultValue(Class type) {
                    return null;
                }
            });
            int canRecRefacturar = canRecRefEstadoPendiente + canRecRefEstadoCancelado;
            /*DEFINIR MENSAJE PARA CUANDO EL TIPO DE RECLAMO ES EL 31*/
            String respuestaMensaje = "";
            if (recibosRefacturadosPorReclamo.getIdTipoReclamoProblema().equals(Parametro.idTipoReclamoProblema_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR.getLong())) {
                respuestaMensaje = "SELECCIONE LOS RECIBO QUE DEBEN PASAR AL NUEVO SUMINISTRO.";
                List<TO_ReciboFacturacion> listaRecibosSepararConsumoAtribuible = delegateReclamos.buscarRecibosFacturacionConsumoAtribuible(numReclamo, tipoDocumento);
                recibosRefacturadosPorReclamo.setListaReciboDeReclamo(listaRecibosSepararConsumoAtribuible);
            } else {
                respuestaMensaje = "TIENE " + canRecRefacturar + " RECIBO(S) PARA REFACTURAR. " + canRecRefEstadoPendiente + " PENDIENTE(S) Y " + canRecRefEstadoCancelado + " CANCELADO(S).";
            }
            respuesta.setData(JSONSerializer.toJSON(recibosRefacturadosPorReclamo, x).toString());
            respuesta.setId(TO_Respuesta.EXITO);            
            respuestaMensaje = respuestaMensaje + "<br>" + (recibosRefacturadosPorReclamo.getMensajeClientePresente()==null ? "":recibosRefacturadosPorReclamo.getMensajeClientePresente());
            respuesta.setMensaje(respuestaMensaje);

        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarRecibosRefacturadosPorReclamo.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "generarNotasRecibosFacturacionPorProcesoReclamo.htm")
    public @ResponseBody
    String generarNotasRecibosFacturacionPorProcesoReclamo(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        JSONObject jsono = new JSONObject();
        String mensaje = null;
        try {
            long numDocumentoReclamo = Util_Request.getLong(request, "numDocumentoReclamo");
            int tipoDocumento = Util_Request.getInt(request, "tipoDocumento");
            Boolean clienteImpugna = Util_Request.getBoolean(request, "clienteImpugna");
            String numRecibos = Util_Request.getString(request, "numRecibos");
            Boolean flagSinSeparacionDeuda = Util_Request.getBoolean(request, "flagSinSeparacionDeuda");
            switch (tipoDocumento) {
                case 1:
                    mensaje = delegateFacturacion.generar_notas_recibo_facturacion_por_reclamo(numDocumentoReclamo, clienteImpugna, numRecibos, flagSinSeparacionDeuda);
                    break;
                case 2:
                    mensaje = delegateFacturacion.generar_notas_recibo_facturacion_por_recurso_reconsideracion(numDocumentoReclamo, clienteImpugna, numRecibos, flagSinSeparacionDeuda);
                    break;
                case 3://las aplicaciones no se impugnan
                    mensaje = delegateFacturacion.generar_notas_recibo_facturacion_por_solicitud_aplicacion(numDocumentoReclamo, numRecibos, flagSinSeparacionDeuda);
                    break;
                case 4://las aplicaciones no se impugnan
                    mensaje = delegateFacturacion.generar_notas_recibo_facturacion_por_queja(numDocumentoReclamo, numRecibos, flagSinSeparacionDeuda);
                    break;    
            }

            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje(mensaje);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("generarNotasRecibosRefacturados.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "GenerarReporteFacturacion.htm")
    public @ResponseBody
    String GenerarReporteFacturacion(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) throws ParseException {
        long num_inscripcion = Long.parseLong(req.getParameter("txt_numInscripcionREP_FAC").equals("0") || req.getParameter("txt_numInscripcionREP_FAC").isEmpty() ? "-1" : req.getParameter("txt_numInscripcionREP_FAC"));
        Integer id_provincia = Integer.parseInt(req.getParameter("txtIdProvinciaREP_FAC_H").equals("0") || req.getParameter("txtIdProvinciaREP_FAC_H").isEmpty() ? "-1" : req.getParameter("txtIdProvinciaREP_FAC_H"));
        Integer id_distrito = Integer.parseInt(req.getParameter("txtIdDistritoREP_FAC_H").equals("0") || req.getParameter("txtIdDistritoREP_FAC_H").isEmpty() ? "-1" : req.getParameter("txtIdDistritoREP_FAC_H"));
        Integer id_ciclo = Integer.parseInt(req.getParameter("txtIdCicloREP_FAC").equals("0") || req.getParameter("txtIdCicloREP_FAC").isEmpty() ? "-1" : req.getParameter("txtIdCicloREP_FAC"));
        Integer anio = Integer.parseInt(req.getParameter("txt_id_anioREP_FAC").equals("0") || req.getParameter("txt_id_anioREP_FAC").isEmpty() ? "-1" : req.getParameter("txt_id_anioREP_FAC"));
        Integer mes = Integer.parseInt(req.getParameter("txt_id_mesREP_FAC").equals("0") || req.getParameter("txt_id_mesREP_FAC").isEmpty() ? "-1" : req.getParameter("txt_id_mesREP_FAC"));
        Integer anio1 = Integer.parseInt(req.getParameter("txt_id_anioInic_FAC").equals("0") || req.getParameter("txt_id_anioInic_FAC").isEmpty() ? "-1" : req.getParameter("txt_id_anioInic_FAC"));
        Integer mes1 = Integer.parseInt(req.getParameter("txt_id_mesInic_FAC").equals("0") || req.getParameter("txt_id_mesInic_FAC").isEmpty() ? "-1" : req.getParameter("txt_id_mesInic_FAC"));
        Integer anio2 = Integer.parseInt(req.getParameter("txt_id_anioFin_FAC").equals("0") || req.getParameter("txt_id_anioFin_FAC").isEmpty() ? "-1" : req.getParameter("txt_id_anioFin_FAC"));
        Integer mes2 = Integer.parseInt(req.getParameter("txt_id_mesFin_FAC").equals("0") || req.getParameter("txt_id_mesFin_FAC").isEmpty() ? "-1" : req.getParameter("txt_id_mesFin_FAC"));
        Integer numSector = Integer.parseInt(req.getParameter("txtIdSectorREP_FAC").equals("0") || req.getParameter("txtIdSectorREP_FAC").isEmpty() ? "-1" : req.getParameter("txtIdSectorREP_FAC"));
        Integer numRuta = Integer.parseInt(req.getParameter("txtIdRutaREP_FAC").equals("0") || req.getParameter("txtIdRutaREP_FAC").isEmpty() ? "-1" : req.getParameter("txtIdRutaREP_FAC"));
        Boolean user_morosos = Util_Request.getBoolean(req, "rdbValorREP_FAC");
        String origen_consumo = Util_Request.getString(req, "txtIdOrigenConsumoREP_FAC");
        Date fecha_inicio = Util_Request.getDate(req, "txt_fechaInicioRep_Fac");
        Date fecha_fin = Util_Request.getDate(req, "txt_fechaFinRep_Fac");
        String format = Util_Request.getString(req, "format");
        Long numReclamo = Long.parseLong(req.getParameter("txtNumReclamo_Rep_Fac").equals("0") || req.getParameter("txtNumReclamo_Rep_Fac").isEmpty() ? "-1" : req.getParameter("txtNumReclamo_Rep_Fac"));
        String descMes = Util_Request.getString(req, "txt_desc_mesREP_FAC");
        String descProvincia = Util_Request.getString(req, "txtDescProvinciaREP_FAC");
        String descDistrito = Util_Request.getString(req, "txtDescDistritoREP_FAC");
        
        Map parametros = new HashMap();
        parametros.put("num_inscripcion", num_inscripcion);
        parametros.put("id_ciclo", id_ciclo);
        parametros.put("numSector", numSector);
        parametros.put("numRuta", numRuta);
        parametros.put("id_ciclo", id_ciclo);
        parametros.put("PANIO", anio);
        parametros.put("PMES", mes);
        parametros.put("IDSECTOR", numSector);
        parametros.put("id_periodo_anio", anio);
        parametros.put("id_periodo_mes", mes);
        parametros.put("anio1", anio1);
        parametros.put("mes1", mes1);
        parametros.put("anio2", anio2);
        parametros.put("mes2", mes2);
        parametros.put("v_fecha1", "1/" + mes1 + "/" + anio1);
        parametros.put("v_fecha2", "1/" + mes2 + "/" + anio2);
        parametros.put("user_morosos", user_morosos);
        parametros.put("id_origen_consumo", origen_consumo);
        parametros.put("flag_excel", format.equals("xls"));
        parametros.put("num_reclamo", numReclamo);
        parametros.put("fecha_inicio", fecha_inicio);
        parametros.put("fecha_fin", fecha_fin);
        parametros.put("desc_mes",descMes);
        parametros.put("desc_provincia",descProvincia);
        parametros.put("desc_distrito",descDistrito);
        if (id_provincia != -1) {
            if (id_provincia != 0) {
                parametros.put("id_provincia", id_provincia);
            } else {
                id_provincia = -1;
            }
        }
        if (id_distrito != 0) {
            if (id_distrito != -1) {
                parametros.put("id_distrito", id_distrito);
            }
        } else {
            id_distrito = -1;
        }
        parametros.put("id_provincia", id_provincia);
        parametros.put("id_distrito", id_distrito);
        if (format.equals("xls")) {
            parametros.put("flag_excel", true);
        } else if (format.equals("pdf")) {
            parametros.put("flag_excel", false);
        }

        try {
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        } catch (Exception ex) {
            verlog.warn("GenerarReporteFacturacion.htm", ex);
        }
        int nro_rep = Util_Request.getInt(req, "bREP_FAC");
        switch (nro_rep) {
            case 1:
                visualizarReporteWeb("pdf", parametros, "Rep_Me_Historico_Consumos_Unidad_Uso", req, res, "HISTORICO DE CONSUMOS POR UNIDAD DE USO ,Nro:" + num_inscripcion);
                break;
            case 2:
                try {
                    List<TbRutaReparto> listaRutas = delegateMedicion.obtenerRutasReparto(id_provincia, id_distrito, numSector);
                    for (TbRutaReparto tbRutaLectura : listaRutas) {
                        if (numRuta == tbRutaLectura.getNumRutaReparto()) {
                            parametros.put("num_corr_ruta_reparto", tbRutaLectura.getIdCorrRutaReparto());
                            break;
                        }
                    }
                } catch (Exception ex) {
                    verlog.warn(ex.toString());
                }
                visualizarReporteWeb("pdf", parametros, "Rep_Fac_Suministros_RutaReparto", req, res, "RUTAS DE REPARTO");
                break;
            case 3:
                try {
                    List<TbRutaReparto> listaRutas = delegateMedicion.obtenerRutasReparto(id_provincia, id_distrito, numSector);
                    if(numRuta > 0) {
                        for (TbRutaReparto tbRutaLectura : listaRutas) {
                            if (numRuta == tbRutaLectura.getNumRutaReparto()) {
                                parametros.put("num_corr_ruta_reparto", tbRutaLectura.getIdCorrRutaReparto());
                                break;
                            }
                        }
                    } else {
                        parametros.put("num_corr_ruta_reparto", 0);
                    }
                    
                } catch (Exception ex) {
                    verlog.warn(ex.toString());
                }
                visualizarReporteWeb("pdf", parametros, "Rep_Fac_Secuencia_reparto", req, res, "SECUENCIA DE REPARTO POR RUTA DE REPARTO");
                break;
            case 4:
                visualizarReporteWeb("pdf", parametros, "Rep_Fac_Ocurrencias_Facturacion", req, res, "OCURRENCIAS DE FACTURACIÓN");
                break;
            case 5:
                visualizarReporteWeb("pdf", parametros, "Rep_Fac_Recibos_Facturacion_Ruta_Reparto", req, res, "RECIBOS GENERADOS");
                break;
            case 6:
                visualizarReporteWeb("pdf", parametros, "Rep_Fac_Recibos_Facturacion_Sector_Cargo_Service", req, res, "RECIBOS GENERADOS");
                break;
            case 7:
                visualizarReporteWeb("pdf", parametros, "Rep_Fa_ResumenSuministrosTipoFacturacion", req, res, "RESUMEN SUMINISTROS TIPO FACTURACION");
                break;
            case 8:
                visualizarReporteWeb("pdf", parametros, "Rep_Fa_DetalleSuministrosTipoFacturacion", req, res, "DETALLE SUMINISTROS TIPO FACTURACION");
                break;
            case 9:
                int idMomentoFacturacion = Parametro.idMomento_FACTURACION_ASIENTOS_CONTABLES.getInt();
                String descripcionMomentoFacturacion = Parametro.idMomento_FACTURACION_ASIENTOS_CONTABLES.getDescripcion();
                parametros.put("id_momento", idMomentoFacturacion);
                parametros.put("desc_momento", descripcionMomentoFacturacion);
                visualizarReporteWeb("pdf", parametros, "Rep_Fac_Asientos_Contables_Por_Momento", req, res, "RESUMEN ASIENTOS CONTABLES POR FACTURACIÓN");
                break;
            case 10:
                visualizarReporteWeb(format, parametros, "Rep_Fac_Refacturaciones", req, res, "REPORTE DE REFACTURACIONES");
                break;
            case 11:
                visualizarReporteWeb(format, parametros, "Rep_Fac_ComparacionUsuariosFacturados", req, res, "REPORTE COMPARATIVO DE USUARIOS FACTURADOS");
                break;
            case 12:
                visualizarReporteWeb(format, parametros, "Rep_Fac_DetalleRecibosCiclo", req, res, "DETALLE DE RECIBOS POR CICLO");
                break;
            case 13:
                visualizarReporteWeb(format, parametros, "Rep_Fac_ComparativoRefacturaciones", req, res, "COMPARATIVO REFACTURACIONES");
                break;
            case 14:
                visualizarReporteWeb(format, parametros, "Rep_Fac_UsuariosPromedioHistorico", req, res, "USUARIOS CON PROMEDIO HISTORICO DEL MES");
                break;
            case 15:
                parametros.put("anio", anio);
                parametros.put("mes", mes);
                visualizarReporteWeb(format, parametros, "Rep_Mac_Cta_Interes_Suministro", req, res, "INTERES MORATORIO DE SUMINISTRO");
                break;
            case 16:
                visualizarReporteWeb(format, parametros, "Rep_Fac_DescuentosDesabastecimientoLocalidadPeriodo", req, res, "DESCUENTOS POR DESABASTECIMIENTO DEL SERVICIO DE AGUA");
                break;
            case 17:
                String nombreMes = Funciones.getNombreMes(mes);
                parametros.put("nombre_mes", nombreMes);
                visualizarReporteWeb(format, parametros, "Rep_Fac_DescuentosDesabastecimientoLocalidadPeriodo_FormatoGerenciaComercial", req, res, "DESCUENTOS POR DESABASTECIMIENTO DEL SERVICIO DE AGUA");
                break;
            case 18:
                visualizarReporteWeb(format, parametros, "Rep_Fac_SuministrosAfiliadosAlReciboDigital", req, res, "SUMINISTROS AFILIADOS AL RECIBO DIGITAL");
                break;
        }
        return "#";
    }

    public void visualizarReporteWeb(String tipo_archivo, Map parametros, String nomReporte, HttpServletRequest req, HttpServletResponse res, String fileName) {
        try {
            String name = (fileName != null && fileName != "") ? fileName : "reporte";
            this.generarReporteWeb(tipo_archivo, parametros, nomReporte + ".jasper", req, res, name);

        } catch (Exception ex) {
        }
    }

    @RequestMapping(value = "buscarSuministroParaConsulta.htm")
    public @ResponseBody
    String buscarSuministroParaConsulta(ModelMap modelo, HttpServletRequest request){
        Long num_inscripcion = Util_Request.getLong(request, "numInscripcion");
        TO_Respuesta respuesta = new TO_Respuesta();
        TbSuministro tbSuministro = null;
        boolean permitirAnulados = false;
        try {
            tbSuministro = delegateCatastro.buscarSuministro(num_inscripcion, permitirAnulados);
            TO_SuministroHeader suministroHeader = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro);
            TbSuministroTitular tbSuministroTitular = delegateCatastro.buscarTbSuministroTitularDeSuministro(num_inscripcion);
            suministroHeader.setDni_cliente(tbSuministroTitular.getTbCliente().getTbClientePK().getIdCliente());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(suministroHeader).toString());
            respuesta.setMensaje("SUMINISTRO ENCONTRADO");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.getMessage());
            verlog.warn("buscarSuministroParaConsulta.htm --------- " + ec.getMessage(), ec);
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

    @RequestMapping(value = "buscarAmbitoTarifarioTarifaPorLocalidadCategoria.htm")
    public @ResponseBody
    String buscarAmbitoTarifarioTarifaPorLocalidadCategoria(ModelMap modelo, HttpServletRequest request) throws Exception {
        int idProvincia = Util_Request.getInt(request, "idProvincia");
        int idDistrito = Util_Request.getInt(request, "idDistrito");
        int idCategoria = Util_Request.getInt(request, "idCategoria");
        TO_Respuesta respuesta = new TO_Respuesta();
        List<TO_AmbitoTarifarioTarifa> lista = null;
        try {
            lista = delegateFacturacion.buscarAmbitoTarifarioTarifaPorLocalidadCategoria(idProvincia, idDistrito, idCategoria);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE ENCONTRO " + lista.size() + " TARIFA(S) PARA LA PROVINCIA - DISTRITO Y CATEGORÍA SELECCIONADAS");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.getMessage());
            verlog.warn("buscarAmbitoTarifarioTarifaPorLocalidadCategoria.htm --------- " + ec.getMessage(), ec);
        } catch (RuntimeException e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn(e.toString(), e);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION: " + ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "simuladorCalcularImporte.htm")
    public @ResponseBody
    String calcularImporteSimuladoAPartirDeConsumo(ModelMap modelo, HttpServletRequest request) {
        int tipoBusqueda = Util_Request.getInt(request, "tipo_busq");
        int consumo = Util_Request.getInt(request, "consumoAgua");
        TO_Respuesta respuesta = new TO_Respuesta();
        List<TO_AmbitoTarifarioTarifa> lista = null;
        BigDecimal importeCalculado = null;
        ImporteGeneradosConsumoCategoria importeGeneradosConsumoCategoria = null;
        List<ImporteGeneradosSuministro> listaImporteGeneradosSuministro = null;
        try {
            switch (tipoBusqueda) {
                case 1:
                    Long num_inscripcion = Util_Request.getLong(request, "numInscripcion");
                    listaImporteGeneradosSuministro = delegateFacturacion.calcularImporteConsumoSuministro(consumo, num_inscripcion);
                    respuesta.setData(JSONSerializer.toJSON(listaImporteGeneradosSuministro).toString());
                    break;
                case 2:
                    int idProvincia = Util_Request.getInt(request, "idProvincia");
                    int idDistrito = Util_Request.getInt(request, "idDistrito");
                    int idCategoria = Util_Request.getInt(request, "idCategoria");
                    importeGeneradosConsumoCategoria = delegateFacturacion.calcularImporteConsumoByProvinciaDistritoCategoria(consumo, idProvincia, idDistrito, idCategoria);
                    respuesta.setData(JSONSerializer.toJSON(importeGeneradosConsumoCategoria).toString());
                    break;
            }
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("IMPORTE(S) EXPRESADO(S) EN SOLES. NO INCLUYE IGV");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.getMessage());
            verlog.warn("calcularImporteSimuladoAPartirDeConsumo.htm --------- " + ec.getMessage(), ec);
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

    @RequestMapping(value = "GenerarReporte_AsientoContablesFacturacion.htm")
    public @ResponseBody
    String GenerarReporte_AsientoContablesFacturacion(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        int id_provincia = Util_Request.getInt(req, "idProvincia");
        int id_distrito = Util_Request.getInt(req, "idDistrito");
        int id_ciclo = Util_Request.getInt(req, "idCiclo");
        int anio = Util_Request.getInt(req, "anio");
        int mes = Util_Request.getInt(req, "mes");
        try {
            int idMomentoFacturacion = Parametro.idMomento_FACTURACION_ASIENTOS_CONTABLES.getInt();
            String descripcionMomentoFacturacion = Parametro.idMomento_FACTURACION_ASIENTOS_CONTABLES.getDescripcion();
            Map parametros = new HashMap();
            parametros.put("id_provincia", id_provincia);
            parametros.put("id_distrito", id_distrito);
            parametros.put("id_ciclo", id_ciclo);
            parametros.put("id_periodo_anio", anio);
            parametros.put("id_periodo_mes", mes);
            parametros.put("id_momento", idMomentoFacturacion);
            parametros.put("desc_momento", descripcionMomentoFacturacion);
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            visualizarReporteWeb(parametros, "Rep_Fac_Asientos_Contables_Por_Momento", req, res, "RESUMEN ASIENTOS CONTABLES POR FACTURACIÓN");
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }

        return "#";
    }

    public byte[] duplicadoReciboFacturacionByIdCorrRecfacWS(HttpServletRequest request) {
        byte[] resp = null;
        InputStream inputStream = null;
        ByteArrayOutputStream baos;
        try {
            Long id_corr_recfac = Util_Request.getLong(request, "id_corr_recfac");
            boolean duplicado = Boolean.TRUE;
            String archivo;
            String directorioSalida;
            List<Long> nis = new ArrayList<Long>(1);
            boolean suministroTieneDesagueIndustrialFacturado = Boolean.FALSE;
            TbReciboFacturacion tbReciboFacturacion = delegateMAC.buscarReciboFacturacion(id_corr_recfac);
            if(tbReciboFacturacion == null){
                throw new ExceptionComercial("RECIBO DE FACTURACIÓN NO ENCONTRADO");
            }
            Integer idPeriodoAnio = tbReciboFacturacion.getAnioFacturacion();
            Integer idPeriodoMes = tbReciboFacturacion.getMesFacturacion();
            Long numSuministro = tbReciboFacturacion.getTbSuministro().getNumInscripcion();
            nis.add(numSuministro);
            String bd = delegateFacturacion.bajarRecibosFacturacionPeriodoSuministrosParaImpresion(idPeriodoAnio, idPeriodoMes, nis);
            verlog.debug(bd);
            
            InicioRemoto inicioRemoto = new InicioRemoto();
            directorioSalida = bd.substring(0, bd.lastIndexOf('/')) + "/";
            suministroTieneDesagueIndustrialFacturado = delegateFacturacion.suministroTieneDesagueIndustrialFacturado(idPeriodoAnio, idPeriodoMes, numSuministro);
            archivo = inicioRemoto.obtenerRecibo("PDF", "MUL", "NOR", directorioSalida, bd, nis, duplicado,suministroTieneDesagueIndustrialFacturado);

            if (archivo != null && archivo.trim().length() > 0) {
                File miDir = new File(archivo);
                inputStream = new FileInputStream(miDir.getAbsolutePath());

                byte[] buffer = new byte[4096];
                baos = new ByteArrayOutputStream();

                int bytesRead;
                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    baos.write(buffer, 0, bytesRead);
                }
                resp = baos.toByteArray();

                miDir.delete();//ELIMINANDO ARCHIVO PDF
                File archivoSqlite = new File(bd);//ELIMINANDO ARCHIVO SQLITE
                archivoSqlite.delete();
            }
        } catch (Exception e) {
            verlog.warn("duplicadoReciboFacturacionByIdCorrRecfacWS.htm", e);
        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    verlog.warn("duplicadoReciboFacturacionByIdCorrRecfacWS.htm", e);
                }
            }
        }
        return resp;
    }

    @RequestMapping(value = "duplicadoReciboFacturacionByIdCorrRecfac.htm")
    public @ResponseBody
    String duplicadoReciboFacturacionByIdCorrRecfac(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        try {
            
            System.out.println("duplicadoReciboFacturacionByIdCorrRecfac");
            Long id_corr_recfac = Util_Request.getLong(request, "id_corr_recfac");
            boolean duplicado = Boolean.TRUE;
            String archivo = "";
            boolean suministroTieneDesagueIndustrialFacturado = Boolean.FALSE;
            List<Long> nis = new ArrayList<Long>(1);
            TbReciboFacturacion tbReciboFacturacion = delegateMAC.buscarReciboFacturacion(id_corr_recfac);
            String nuevoNombreArchivo = tbReciboFacturacion.getTbSuministro().getNumInscripcion().toString();
            nis.add(tbReciboFacturacion.getTbSuministro().getNumInscripcion());
            String bd = delegateFacturacion.bajarRecibosFacturacionPeriodoSuministrosParaImpresion(tbReciboFacturacion.getAnioFacturacion(), tbReciboFacturacion.getMesFacturacion(), nis);
            verlog.debug(bd);
            Long numSuministro = tbReciboFacturacion.getTbSuministro().getNumInscripcion();
            Integer idPeriodoAnio = tbReciboFacturacion.getAnioFacturacion();
            Integer idPeriodoMes = tbReciboFacturacion.getMesFacturacion();
            suministroTieneDesagueIndustrialFacturado = delegateFacturacion.suministroTieneDesagueIndustrialFacturado(idPeriodoAnio, idPeriodoMes, numSuministro);
            InicioRemoto inicioRemoto = new InicioRemoto();
            archivo = bd.substring(0, bd.lastIndexOf('/')) + "/";
            archivo = inicioRemoto.obtenerRecibo("PDF", "MUL", "NOR", archivo, bd, nis, duplicado, suministroTieneDesagueIndustrialFacturado);

            //String archivo = delegateFacturacion.bajarRecibosFacturacionParaImpresion(idProvincia, idDistrito, idCiclo, anio, mes);
            if (archivo != null && archivo.trim().length() > 0) {
                File miDir = new File(archivo);
                System.out.println("archivo: " + archivo);
                System.out.println("miDir.getAbsolutePath(): " + miDir.getAbsolutePath());
                System.out.println("bd: " + bd);
                enviarDuplicadoReciboArchivoWeb(request, res, miDir.getAbsolutePath(), nuevoNombreArchivo);
                miDir.delete();//ELIMINANDO ARCHIVO PDF
                File archivoSqlite = new File(bd);//ELIMINANDO ARCHIVO SQLITE
                archivoSqlite.delete();
            }
        } catch (Exception e) {
            verlog.warn("duplicadoReciboFacturacionByIdCorrRecfac.htm", e);
        }
        return "#";
    }
    
    @RequestMapping(value = "duplicadoReciboFacturacionByIdCorrRecfacEnReclamoTest.htm")
    public @ResponseBody
    String duplicadoReciboFacturacionByIdCorrRecfacEnReclamoTest(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        try {
            
            System.out.println("duplicadoReciboFacturacionByIdCorrRecfacEnReclamoTest");
            Long idCorrReclamo = Util_Request.getLong(request, "idCorrReclamo");
            Long id_corr_recfac = Util_Request.getLong(request, "id_corr_recfac");
            boolean duplicado = Boolean.TRUE;
            String archivo = "";
            String archivo2 = "";
            boolean suministroTieneDesagueIndustrialFacturado = Boolean.FALSE;
            boolean suministroTieneDesagueIndustrialFacturado2 = Boolean.FALSE;
            List<Long> nis = new ArrayList<Long>(1);
            List<Long> nis2 = new ArrayList<Long>(1);
//            List<TO_ReciboFacturacion> to_ReciboFacturacion = delegateReclamos.buscarRecibosFacturacionPorReclamo(idCorrReclamo);
            TbReciboFacturacion tbReciboFacturacion = delegateMAC.buscarReciboFacturacion(id_corr_recfac); // 25876528
            TbReciboFacturacion tbReciboFacturacion2 = delegateMAC.buscarReciboFacturacion(24867484L); //   
            String nuevoNombreArchivo = tbReciboFacturacion.getTbSuministro().getNumInscripcion().toString();
            System.out.println("NumInscripcion() : " + tbReciboFacturacion.getTbSuministro().getNumInscripcion()); // 76055394
            System.out.println("NumInscripcion() : " + 76030309L);
            nis.add(tbReciboFacturacion.getTbSuministro().getNumInscripcion());            
            nis2.add(76030309L);            
            String bd = delegateFacturacion.bajarRecibosFacturacionPeriodoSuministrosParaImpresion(tbReciboFacturacion.getAnioFacturacion(), tbReciboFacturacion.getMesFacturacion(), nis);
            String bd2 = delegateFacturacion.bajarRecibosFacturacionPeriodoSuministrosParaImpresion(tbReciboFacturacion2.getAnioFacturacion(), tbReciboFacturacion2.getMesFacturacion(), nis2);
            verlog.debug(bd);  
            Long numSuministro = tbReciboFacturacion.getTbSuministro().getNumInscripcion();
            Integer idPeriodoAnio = tbReciboFacturacion.getAnioFacturacion();
            Integer idPeriodoMes = tbReciboFacturacion.getMesFacturacion();
            Long numSuministro2 = tbReciboFacturacion2.getTbSuministro().getNumInscripcion();
            Integer idPeriodoAnio2 = tbReciboFacturacion2.getAnioFacturacion();
            Integer idPeriodoMes2 = tbReciboFacturacion2.getMesFacturacion();
            suministroTieneDesagueIndustrialFacturado = delegateFacturacion.suministroTieneDesagueIndustrialFacturado(idPeriodoAnio, idPeriodoMes, numSuministro);
            suministroTieneDesagueIndustrialFacturado2 = delegateFacturacion.suministroTieneDesagueIndustrialFacturado(idPeriodoAnio2, idPeriodoMes2, numSuministro2);
            InicioRemoto inicioRemoto = new InicioRemoto();
            archivo = bd.substring(0, bd.lastIndexOf('/')) + "/";
            archivo2 = bd2.substring(0, bd2.lastIndexOf('/')) + "/";
            archivo = inicioRemoto.obtenerRecibo("PDF", "MUL", "NOR", archivo, bd, nis, duplicado, suministroTieneDesagueIndustrialFacturado);
            archivo2 = inicioRemoto.obtenerRecibo("PDF", "MUL", "NOR", archivo2, bd2, nis2, duplicado, suministroTieneDesagueIndustrialFacturado2);

            //String archivo = delegateFacturacion.bajarRecibosFacturacionParaImpresion(idProvincia, idDistrito, idCiclo, anio, mes);
            if (archivo != null && archivo.trim().length() > 0) {
                File miDir = new File(archivo);
                File miDir2 = new File(archivo2);
                System.out.println("archivo: " + archivo);
                System.out.println("miDir.getAbsolutePath(): " + miDir.getAbsolutePath());
                System.out.println("bd: " + bd);
                enviarDuplicadoReciboArchivoWebTest(request, res, archivo, miDir2.getAbsolutePath(), nuevoNombreArchivo);
                miDir.delete();//ELIMINANDO ARCHIVO PDF
                miDir2.delete();//ELIMINANDO ARCHIVO PDF
                File archivoSqlite = new File(bd);//ELIMINANDO ARCHIVO SQLITE
                archivoSqlite.delete();
                File archivoSqlite2 = new File(bd2);//ELIMINANDO ARCHIVO SQLITE
                archivoSqlite2.delete();
            }
        } catch (Exception e) {
            verlog.warn("duplicadoReciboFacturacionByIdCorrRecfac.htm", e);
        }
        return "#";
    }
    
    private void enviarDuplicadoReciboArchivoWebTest(HttpServletRequest req, HttpServletResponse res, String fileName, String fileName2, String nombreAlternativoArchivo) {
        try {
            System.out.println("fileName: " + fileName);
            System.out.println("fileName2: " + fileName2);
            File miFile = new File(fileName);
            File miFile2 = new File(fileName2);
            if (req.getQueryString().indexOf("&visorpdf") == -1) {
                if(nombreAlternativoArchivo != null) res.setHeader("Content-Disposition", "attachment; filename=\"" + nombreAlternativoArchivo + ".pdf\";");
                else res.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + ".pdf\";");                                
            } else res.setHeader("x-frame-options", "SAMEORIGIN");
            
            res.setContentType("application/pdf");

            ByteArrayOutputStream baos = new ByteArrayOutputStream();  
            FileInputStream fis = new FileInputStream(miFile);            
            System.out.println("IMPRESION_RECIBO_10");                  
            FileInputStream fis2 = new FileInputStream(miFile2);            
            PDFMergerUtility merger = new PDFMergerUtility();
            merger.setDestinationStream(baos);
            merger.addSource(fis);
            merger.addSource(fis2);
            merger.mergeDocuments();            
            baos.writeTo(res.getOutputStream());
            
            fis.close();
            fis2.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @RequestMapping(value = "duplicadoReciboFacturacionByIdCorrRecfacEnReclamo.htm")
    public @ResponseBody
    String duplicadoReciboFacturacionByIdCorrRecfacEnReclamo(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        try {
            
            System.out.println("duplicadoReciboFacturacionByIdCorrRecfacEnReclamo_01");  
            
            Long idCorrReclamo = Util_Request.getLong(request, "idCorrReclamo");
            boolean suministroTieneDesagueIndustrialFacturado = Boolean.FALSE;                        
            List<String> archivos = new ArrayList<String>();            
            List<String> bds = new ArrayList<String>();            
            List<TO_ReciboFacturacion> listaReciboFacturacion = delegateReclamos.buscarRecibosFacturacionPorReclamo(idCorrReclamo, Parametro.idTipoSession_SESION_COMERCIAL.getVal());
            
            for (TO_ReciboFacturacion tO_ReciboFacturacion : listaReciboFacturacion) {
                List<Long> nis = new ArrayList<Long>(1);
//                TbReciboFacturacion tbReciboFacturacion = delegateMAC.buscarReciboFacturacion(tO_ReciboFacturacion.getIdCorrRecFac());
                Long numInscripcion = tO_ReciboFacturacion.getNumInscripcion();            
                nis.add(numInscripcion);            
                String bd = delegateFacturacion.bajarRecibosFacturacionPeriodoSuministrosParaImpresion(tO_ReciboFacturacion.getAnioFacturacion(), tO_ReciboFacturacion.getMesFacturacion(), nis);            
                String rutaArchivo = bd.substring(0, bd.lastIndexOf('/')) + "/";            
                suministroTieneDesagueIndustrialFacturado = delegateFacturacion.suministroTieneDesagueIndustrialFacturado(tO_ReciboFacturacion.getAnioFacturacion(), tO_ReciboFacturacion.getMesFacturacion(), numInscripcion);            
                InicioRemoto inicioRemoto = new InicioRemoto();                
                String archivoOriginal = inicioRemoto.obtenerRecibo("PDF", "MUL", "NOR", rutaArchivo, bd, nis, true, suministroTieneDesagueIndustrialFacturado);                                                
                String archivoNuevo = archivoOriginal.replace(".pdf", "_" + tO_ReciboFacturacion.getIdCorrRecFac() + ".pdf");
                System.out.println("archivoOriginal: " + archivoOriginal);
                System.out.println("archivoNuevo: " + archivoNuevo);
                System.out.println("bd: " + bd);
                File miFileOriginal = new File(archivoOriginal);                
                File miFileNuevo = new File(archivoNuevo);                
                miFileOriginal.renameTo(miFileNuevo);
                archivos.add(archivoNuevo);
                File archivoSqlite = new File(bd);
                archivoSqlite.delete();   
            }            

            if (!archivos.isEmpty()) {
                enviarDuplicadoReciboArchivoWebLista(request, res, archivos, "recibosEnReclamo_" + idCorrReclamo);
                for (String archivo : archivos) {
                    File miFile = new File(archivo);
                    miFile.delete();
                }
            }
            
        } catch (Exception e) {
            verlog.warn("duplicadoReciboFacturacionByIdCorrRecfac.htm", e);
        }
        return "#";
    }
    
    private void enviarDuplicadoReciboArchivoWebLista(HttpServletRequest req, HttpServletResponse res, List<String> archivos, String nombreArchivo) {
        try {
            
            System.out.println("IMPRESION_RECIBO");                                          
            
            if (req.getQueryString().indexOf("&visorpdf") == -1) res.setHeader("Content-Disposition", "attachment; filename=\"" + nombreArchivo + ".pdf\";");                
            else res.setHeader("x-frame-options", "SAMEORIGIN");            
            res.setContentType("application/pdf");

            ByteArrayOutputStream baos = new ByteArrayOutputStream();  
            PDFMergerUtility merger = new PDFMergerUtility();
            merger.setDestinationStream(baos);
            
            for (String archivo : archivos) {
                File miFile = new File(archivo);
                FileInputStream fis = new FileInputStream(miFile);            
                merger.addSource(fis);
            }            
            merger.mergeDocuments();
            baos.writeTo(res.getOutputStream());
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    

    @RequestMapping(value = "duplicadoReciboFacturacionBySuministroPeriodo.htm")
    public @ResponseBody
    String duplicadoReciboFacturacionBySuministroPeriodo(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        try {
            Long numSuministro = Util_Request.getLong(request, "numSuministro");
            Integer idPeriodoAnio = Util_Request.getInt(request, "idPeriodoAnio");
            Integer idPeriodoMes = Util_Request.getInt(request, "idPeriodoMes");
            boolean duplicado = Boolean.TRUE;
            boolean suministroTieneDesagueIndustrialFacturado = Boolean.FALSE;
            String archivo = "";
            List<Long> nis = new ArrayList<Long>(1);
            TbReciboFacturacion tbReciboFacturacion = delegateFacturacion.obtenerReciboFacturacionByNumInscripcionPeriodo(numSuministro, idPeriodoAnio, idPeriodoMes);
            String nuevoNombreArchivo = tbReciboFacturacion.getTbSuministro().getNumInscripcion().toString();
            nis.add(tbReciboFacturacion.getTbSuministro().getNumInscripcion());
            String bd = delegateFacturacion.bajarRecibosFacturacionPeriodoSuministrosParaImpresion(tbReciboFacturacion.getAnioFacturacion(), tbReciboFacturacion.getMesFacturacion(), nis);
            verlog.debug(bd);
            InicioRemoto inicioRemoto = new InicioRemoto();
            archivo = bd.substring(0, bd.lastIndexOf('/')) + "/";  
            suministroTieneDesagueIndustrialFacturado = delegateFacturacion.suministroTieneDesagueIndustrialFacturado(idPeriodoAnio, idPeriodoMes, numSuministro);
            verlog.debug("ARCHIVO: " + archivo + "\nBD: " + bd + "\nNIS: " + nis + "\nDUPLICADO: " + duplicado + "\nSuministroTieneDesagueIndustrialFacturado: " + suministroTieneDesagueIndustrialFacturado);             
            archivo = inicioRemoto.obtenerRecibo("PDF", "MUL", "NOR", archivo, bd, nis, duplicado, suministroTieneDesagueIndustrialFacturado);
            //String archivo = delegateFacturacion.bajarRecibosFacturacionParaImpresion(idProvincia, idDistrito, idCiclo, anio, mes);
            if (archivo != null && archivo.trim().length() > 0) {
                File miDir = new File(archivo);
                enviarDuplicadoReciboArchivoWeb(request, res, miDir.getAbsolutePath(), nuevoNombreArchivo);
//                System.out.println("miDir.getAbsolutePath(): " + miDir.getAbsolutePath());
//                System.out.println("bd: " + bd);
                miDir.delete();//ELIMINANDO ARCHIVO PDF
                File archivoSqlite = new File(bd);//ELIMINANDO ARCHIVO SQLITE
                archivoSqlite.delete();
            }
        } catch (Exception e) {
            verlog.warn("duplicadoReciboFacturacionBySuministroPeriodo.htm", e);
        }
        return "#";
    }

    @RequestMapping(value = "generarRecibosSuministrosEspecificos.htm")
    public @ResponseBody
    String generarRecibosSuministrosEspecificos(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        try {
            String suministros = Util_Request.getString(request, "suministros");
            Integer anio = Util_Request.getInt(request, "anio");
            Integer mes = Util_Request.getInt(request, "mes");
            List<Long> nis = new ArrayList<Long>();
            StringTokenizer st = new StringTokenizer(suministros, ",");
            while (st.hasMoreTokens()) {
                nis.add(Long.parseLong(st.nextToken()));
            }
            String archivo = delegateFacturacion.bajarRecibosFacturacionPeriodoSuministrosParaImpresion(anio, mes, nis);
            if (archivo != null && archivo.trim().length() > 0) {
                File miDir = new File(archivo);
                String comando = "tar -C " + dir_recibo + " -czvf " + miDir.getAbsolutePath() + ".tar.gz " + miDir.getName();
                //String comando = "tar -czvf " + miDir.getAbsolutePath() + ".tar.gz " + miDir.getAbsolutePath();
                Process process = Runtime.getRuntime().exec(comando);
                process.waitFor();
                enviarArchivoComprimidoWeb(request, res, miDir.getAbsolutePath() + ".tar.gz");
                Boolean isArchivoEliminado = miDir.delete();
                verlog.debug("ARCHIVO ELIMINADO: " + isArchivoEliminado);
            }
        } catch (Exception e) {
            verlog.warn("generarRecibosSuministrosEspecificos.htm", e);
        }
        return "#";
    }

    @RequestMapping(value = "verificarReciboFacturacionBySuministroPeriodo.htm")
    public @ResponseBody
    String verificarReciboFacturacionBySuministroPeriodo(ModelMap modelo, HttpServletRequest request) throws Exception {
        Long numSuministro = Util_Request.getLong(request, "numSuministro");
        Integer idPeriodoAnio = Util_Request.getInt(request, "idPeriodoAnio");
        Integer idPeriodoMes = Util_Request.getInt(request, "idPeriodoMes");
        String idTipoMotivoImpresionDuplicado = Util_Request.getString(request, "idMotivoImpresion");
        TO_Respuesta respuesta = new TO_Respuesta();
        boolean permitirAnulados = Boolean.TRUE;
        try {
            TbSuministro tbSuministro = delegateCatastro.buscarSuministro(numSuministro, permitirAnulados);
            servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            TbReciboFacturacion tbReciboFacturacion = delegateFacturacion.obtenerReciboFacturacionByNumInscripcionPeriodo(numSuministro, idPeriodoAnio, idPeriodoMes);
            if (tbReciboFacturacion != null) {
                TbImpresionDuplicadosRecibos tbImpresionDuplicadosRecibos = new TbImpresionDuplicadosRecibos();
                tbImpresionDuplicadosRecibos.setTbReciboFacturacion(tbReciboFacturacion);
                tbImpresionDuplicadosRecibos.setIdTipoMotivoImpresionT(idTipoMotivoImpresionDuplicado);
                tbImpresionDuplicadosRecibos.setIdUsuarioImpresion(servicioUsuario.getDniUsuario());
                tbImpresionDuplicadosRecibos.setNombreUsuarioImpresion(servicioUsuario.getUsuarioLogueado());
                delegateFacturacion.registrarTbImpresionDuplicadoRecibo(tbImpresionDuplicadosRecibos);
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("RECIBO ENCONTRADO");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("RECIBO NO ENCONTRADO");
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.getMessage());
            verlog.warn("verificarReciboFacturacionBySuministroPeriodo.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION: " + ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "buscarImportesFacturadosParaEmitirNota.htm")
    public @ResponseBody
    String buscarImportesFacturadosParaEmitirNota(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long num_inscripcion = Util_Request.getLong(request, "num_inscripcion");            
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
            TbSuministro suministro = delegateCatastro.buscarSuministro(num_inscripcion, false);
            boolean requiereNota = false;
            if (suministro != null) {
                TbPeriodoEstadoDistrito estadoDistrito = delegateFacturacion.buscarPeriodoEstado(suministro.getIdProvincia(), suministro.getIdDistrito(), suministro.getTbCiclo().getTbCicloPK().getIdCiclo(), anio, mes);
                TbReciboFacturacion tbReciboFacturacion = delegateFacturacion.obtenerReciboFacturacionByNumInscripcionPeriodo(num_inscripcion, anio, mes);
                if (tbReciboFacturacion != null) {
                    TbNota tbNota = tbReciboFacturacion.getTbNota();
                    if (tbReciboFacturacion.getIdEstadoReciboT() != Parametro.IdEstadoPagoRF_PENDIENTE.getInt() && tbReciboFacturacion.getIdEstadoReciboT() != Parametro.IdEstadoPagoRF_CANCELADO.getInt()) {
                        Parametro param = Parametro.getEstadoPagoRF(tbReciboFacturacion.getIdEstadoReciboT());
                        throw new ExceptionComercial("NO PUEDE REFACTURAR. RECIBO EN ESTADO: " + param.getDescripcion());
                    } else {
                        if (tbNota != null) throw new ExceptionComercial("RECIBO YA TIENE NOTA GENERADA Nro " + tbNota.getNotaSerie() + "-" + tbNota.getNotaCodigo() + "-" + tbNota.getNotaVerificacion());
                        else requiereNota = true;
                    }
                }
                List<fa_TableBeanBinding_Importes_PreFacturacion> lista = delegateFacturacion.buscarImportesPreFacturacion(anio, mes, num_inscripcion);
                JSONArray array = new JSONArray();
                JSONObject ob = new JSONObject();
                TbPeriodo periodo = delegateMedicion.buscarPeriodo(new TbPeriodoPK(anio, mes));//obtenerPeriodoActual();

                if (estadoDistrito != null && estadoDistrito.getIdEstadoPrefacturacion() == Parametro.idEstadoPrefacturacion_PREFACTURACION_GENERADA.getInt()) { //3) {

                    if (lista.size() > 0) {
                        fa_TableBeanBinding_Importes_PreFacturacion obj1 = lista.get(0);

                        ob.put("cant_unidad_uso", obj1.getCant_unidad_uso());
                        ob.put("consumo", obj1.getConsumo());
                        ob.put("consumo_area", obj1.getConsumo_area());
                        ob.put("consumo_desague", obj1.getConsumo_desague());
                        ob.put("nombre_titular", obj1.getNombre_titular());
                        ob.put("origen_consumo", obj1.getOrigen_consumo());
                        ob.put("id_servicio", obj1.getId_servicio_consumo_generado());
                        ob.put("is_actual", periodo.getTbPeriodoPK().getIdPeriodoAnio() == anio && periodo.getTbPeriodoPK().getIdPeriodoMes() == mes);
                        ob.put("fecha_cancelado", tbReciboFacturacion.getFechaCancelado() != null ? Fecha.cambiarFormatoInmediato(tbReciboFacturacion.getFechaCancelado(), Fecha.DATE_FORMAT_DATETIME_12HOURS) : null);

                        if (obj1.getId_tipo_lectura() != null) {
                            ob.put("fecha_lectura", obj1.getFecha_lectura() != null ? new Fecha(obj1.getFecha_lectura()).getFecha() : "");
                            ob.put("fecha_lectura_ant", obj1.getFecha_lectura_ant() != null ? new Fecha(obj1.getFecha_lectura_ant()).getFecha() : "");
                            ob.put("tipo_impedimento", obj1.getId_tipo_impedimento() + ". " + obj1.getTipo_impedimento());
                            ob.put("tipo_lectura", obj1.getId_tipo_lectura() + "-" + obj1.getTipo_lectura());
                            ob.put("lectura", obj1.getLectura());
                            ob.put("lectura_ant", obj1.getLectura_ant());
                            rpta.setMensaje("IMPORTES ENCONTRADOS PARA EL SUMINISTRO.");
                        } else {
                            ob.put("fecha_lectura", obj1.getFecha_lectura() != null ? new Fecha(obj1.getFecha_lectura()).getFecha() : "SUMINISTRO SIN MEDICIÓN.");
                            ob.put("fecha_lectura_ant", obj1.getFecha_lectura_ant() != null ? new Fecha(obj1.getFecha_lectura_ant()).getFecha() : "SUMINISTRO SIN MEDICIÓN.");
                            ob.put("tipo_impedimento", "SUMINISTRO SIN MEDICIÓN.");
                            ob.put("tipo_lectura", "SUMINISTRO SIN MEDICIÓN.");
                            ob.put("lectura", "SUMINISTRO SIN MEDICIÓN.");
                            ob.put("lectura_ant", "SUMINISTRO SIN MEDICIÓN.");
                            rpta.setMensaje("IMPORTES ENCONTRADOS , EL SUMINISTRO NO CUENTA CON MEDICION.");
                        }

                        if (!(periodo.getTbPeriodoPK().getIdPeriodoAnio() == anio && periodo.getTbPeriodoPK().getIdPeriodoMes() == mes))
                            rpta.setMensaje("NO SE PUEDEN MODIFICAR LOS IMPORTES, EL PERIODO ESCOGIDO SE ENCUENTRA CERRADO.");                        

                        for (fa_TableBeanBinding_Importes_PreFacturacion obj : lista) {
                            JSONObject o = new JSONObject();
                            o.put("cod_cargo", obj.getCod_cargo());
                            o.put("concepto", obj.getConcepto());
                            o.put("no_imponible", obj.getNo_imponible());
                            o.put("monto_imponible", obj.getMonto_imponible());
                            o.put("flag_impo", obj.getFlag_impo());
                            array.add(o);
                        }
                        ob.put("data", JSONSerializer.toJSON(array.toString()).toString());
                        ob.put("requiereNota", requiereNota);
                        if (!requiereNota) {
                            throw new ExceptionComercial("ESTA OPCIÓN NO ES DE PREFACTURACIÓN.");
                        }
                        rpta.setId(TO_Respuesta.EXITO);
                        rpta.setData(JSONSerializer.toJSON(ob.toString()).toString());
                    } else {
                        rpta.setMensaje("NO SE ENCONTRARON IMPORTES, PARA EL SUMINISTRO EN ESTE PERIODO");
                        rpta.setId(TO_Respuesta.FRACASO);
                    }
                } else if (estadoDistrito != null) {
                    if (estadoDistrito.getIdEstadoPrefacturacion() == Parametro.idEstadoPrefacturacion_SIN_GENERAR_PREFACTURACION.getInt()) { //1) {
                        rpta.setMensaje("IMPORTES AUN NO GENERADOS EN ESTE PERIODO");
                        rpta.setId(TO_Respuesta.FRACASO);
                    }
                    if (estadoDistrito.getIdEstadoPrefacturacion() == Parametro.idEstadoPrefacturacion_GENERANDO_PREFACTURACION.getInt()) { //2) {
                        rpta.setMensaje("IMPORTES SE ENCUENTRAN GENERANDO EN ESTE MOMENTO");
                        rpta.setId(TO_Respuesta.FRACASO);
                    }
                } else {
                    rpta.setMensaje("EL ESTADO DEL PERIODO NO SE ENCUENTRA DEFINIDO");
                    rpta.setId(TO_Respuesta.FRACASO);
                }
            } else {
                rpta.setMensaje("SUMINISTRO NO ENCONTRADO");
                rpta.setId(TO_Respuesta.FRACASO);
            }

        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("buscarImportesFacturadosParaEmitirNota.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            e.printStackTrace();
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    private void enviarDuplicadoReciboArchivoWeb(HttpServletRequest req, HttpServletResponse res, String fileName, String nombreAlternativoArchivo) {
        try {
            File miFile = new File(fileName);
            if (req.getQueryString().indexOf("&visorpdf") == -1) {
                if(nombreAlternativoArchivo != null) res.setHeader("Content-Disposition", "attachment; filename=\"" + nombreAlternativoArchivo + ".pdf\";");
                else res.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + ".pdf\";");                                
            } else res.setHeader("x-frame-options", "SAMEORIGIN");
            
            res.setContentType("application/pdf");

            FileInputStream fis = new FileInputStream(miFile);
            byte[] band = new byte[4096];
            int leidos = -1;
            while ((leidos = fis.read(band)) != -1) {
                res.getOutputStream().write(band, 0, leidos);
            }
            res.getOutputStream().flush();
            res.getOutputStream().close();
            fis.close();
            if (miFile.exists()) {
                verlog.debug("SE ELIMIN&Oacute; ARCHIVO COMPRIMIDO TEMPORAL: " + miFile.delete());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @RequestMapping(value = "buscarDatosServicio.htm")
    public @ResponseBody
    String buscarDatosServicio(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Integer numServicio = Util_Request.getInt(request, "numServicio");

            TO_Cargo cargo = delegateFacturacion.buscarCargoByServicio(numServicio);
            if (cargo != null) {
                JSONObject ob = new JSONObject();
                ob.put("idConcepto", cargo.getIdConcepto());
                ob.put("concepto", cargo.getConcepto());
                ob.put("monto", cargo.getMonto());

                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE ENCONTR&Oacute; CORRECTAMENTE EL CONCEPTO PERTENECIENTE A SERVICIO " + numServicio);
                rpta.setData(JSONSerializer.toJSON(ob.toString()).toString());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTR&Oacute; CONCEPTO PARA SERVICIO " + numServicio);
                rpta.setData("");
            }

        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("buscarDatosServicio.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "guardarSuministroCargos.htm")
    public @ResponseBody
    String guardarSuministroCargos(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        Boolean guardado = false;
        try {
            Long suministro = Util_Request.getLong(request, "suministro");
            String cargos = Util_Request.getString(request, "cargos");
            guardado = delegateFacturacion.guardarSuministroCargos(suministro, cargos);

            if (guardado) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE GUARD&Oacute; CORRECTAMENTE CONCEPTOS AL SUMINISTRO " + suministro);
                rpta.setData("");
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("ERROR AL GUARDAR CONCEPTOS AL SUMINISTRO " + suministro);
                rpta.setData("");
            }
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("guardarSuministroCargos.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "generarCuadroAnaliticoRefacturacion.htm")
    public @ResponseBody
    String generarCuadroAnaliticoRefacturacion(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        String format = Util_Request.getString(req, "format");
        Integer tipoBusqueda = Util_Request.getInt(req, "tipoBusqueda");
        Long numReclamo = Util_Request.getLong(req, "numReclamo");
        String mesesFacturados = Util_Request.getString(req, "mesesFacturados");

        Map parametros = new HashMap();

        parametros.put("flag_excel", format.equals("xls"));
        parametros.put("num_reclamo", numReclamo);
        parametros.put("tipo_busqueda", tipoBusqueda);
        parametros.put("meses_facturados", mesesFacturados);
        try {
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        } catch (Exception ex) {
            verlog.warn("generarCuadroAnaliticoRefacturacion.htm", ex);
        }
        visualizarReporteWeb(format, parametros, "Rep_Fac_cuadroAnaliticoRefacturacion_1", req, res, "CUADRO ANALITICO DE REFACTURACION " + (tipoBusqueda == 1 ? "RECLAMO Nro " + numReclamo : ""));
        return "#";
    }
    
    @RequestMapping(value = "generarFacturacionSuministroEspecifico.htm")
    public @ResponseBody
    String generarFacturacionSuministroEspecifico(ModelMap modelo, HttpServletRequest request) {
        int anio = Util_Request.getInt(request, "anio");
        int mes = Util_Request.getInt(request, "mes");
        long numInscripcion = Util_Request.getLong(request, "numInscripcion");
        String usuarioGeneracion =  Util_Request.getString(request, "usuarioGeneracion");
        TO_Respuesta respuesta = new TO_Respuesta();
        String mensajeGeneracion ="";
        try {
            if(usuarioGeneracion == null || usuarioGeneracion.isEmpty()){
                usuarioGeneracion = this.servicioUsuario.getDniUsuario();
            }
            mensajeGeneracion = this.delegateFacturacion.generarFacturacionSuministroEspecifico(anio, mes, numInscripcion, usuarioGeneracion);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje(mensajeGeneracion);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.getMessage());
            verlog.warn("generarFacturacionSuministroEspecifico.htm --------- " + ec.getMessage(), ec);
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
    
    @RequestMapping(value = "bajarRecibosFacturacionPeriodoSuministroParaImpresionEspecial.htm")
    public @ResponseBody
    String bajarRecibosFacturacionPeriodoSuministroParaImpresionEspecial(ModelMap modelo, HttpServletRequest request) {
        int anio = Util_Request.getInt(request, "anio");
        int mes = Util_Request.getInt(request, "mes");
        long numInscripcion = Util_Request.getLong(request, "numInscripcion");
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            TO_InfoImprimirReciboFacturacion tO_InfoImprimirReciboFacturacion = this.delegateFacturacion.bajarRecibosFacturacionPeriodoSuministroParaImpresionEspecial(anio, mes, numInscripcion);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(tO_InfoImprimirReciboFacturacion).toString());
            respuesta.setMensaje("INFORMACIÓN DE RECIBO DE FACTURACIÓN");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.getMessage());
            verlog.warn("bajarRecibosFacturacionPeriodoSuministroParaImpresionEspecial.htm --------- " + ec.getMessage(), ec);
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
    
    @RequestMapping(value = "enviarPeticionQR.htm")
    public @ResponseBody
    String enviarPeticionQR(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        String idProceso = null;
        Integer mes = Util_Request.getInt(request, "mes");
        Integer anio = Util_Request.getInt(request, "anio");
        String fechaEmision = Util_Request.getString(request, "fechaEmision");
        Integer cantidad = Util_Request.getInt(request, "cantidad");
        try {
            idProceso = delegateFacturacion.enviarPeticionQR(mes, anio, fechaEmision, cantidad);
            if (idProceso != null) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(idProceso);
                respuesta.setMensaje("SE ENVIÓ SOLICITUD CORRECTAMENTE");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setData("");
                respuesta.setMensaje("ERROR AL ENVIAR SOLICITUD");
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.getMessage());
            verlog.warn("generarQR.htm --------- " + ec.getMessage(), ec);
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
    
    @RequestMapping(value = "procesarRespuestaQR.htm")
    public @ResponseBody
    String procesarRespuestaQR(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        String idProceso = Util_Request.getString(request, "idProceso");
        String resp = null;
        try {
            resp = delegateFacturacion.procesarRespuestaQR(idProceso);
            if (resp!=null && resp.equals("DONE")) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData("");
                respuesta.setMensaje("SE GUARDÓ CORRECTAMENTE LOS QRS DEL PROCESO " + idProceso);
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setData("");
                respuesta.setMensaje(resp);
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.getMessage());
            verlog.warn("generarQR.htm --------- " + ec.getMessage(), ec);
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
    
    //Se usa para no perder sesion de usuario, se mejoraro mostrando una barra de avance
    @RequestMapping(value = "verificarProcesoQR.htm")
    public @ResponseBody
    String verificarProcesoQR(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
//        String idProceso = Util_Request.getString(request, "idProceso");
//        String resp = null;
        try {
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData("");
            respuesta.setMensaje("MANTENIENDO SESIÓN ACTIVA ..." + Fecha.cambiarFormatoInmediato(Calendar.getInstance().getTime(), Fecha.DATE_DESCRIPTA_CON_HORA));
            System.out.println("MANTENIENDO SESIÓN ACTIVA ..." + Fecha.cambiarFormatoInmediato(Calendar.getInstance().getTime(), Fecha.DATE_DESCRIPTA_CON_HORA));
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.getMessage());
            verlog.warn("verificarProcesoQR.htm --------- " + ec.getMessage(), ec);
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
    
    public String obtenerTO_Informacion_Suministro(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long numSuministro = Util_Request.getLong(request, "numSuministro");
            TO_Informacion_Suministro tO_Informacion_Suministro = delegateFacturacion.obtenerTO_Informacion_Suministro(numSuministro);
            respuesta.setData(JSONSerializer.toJSON(tO_Informacion_Suministro).toString());
            respuesta.setMensaje("SUMINISTRO ENCONTRADO");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("obtenerTO_Informacion_Suministro.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    public String obtenerTableLecturasTelemetriaSuministro(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long numSuministro = Util_Request.getLong(request, "numSuministro");
            Date fecha_inicio = Util_Request.getDate(request, "fecha_inicio");
            Date fecha_final = Util_Request.getDate(request, "fecha_final");
            String variable = Util_Request.getString(request, "variable");
            String unidad_medida = Util_Request.getString(request, "unidad_medida");
            Table_Lecturas_Telemetria_Suministro tableLecturasTelemetriaSuministro = delegateFacturacion.obtenerTableLecturasTelemetriaSuministro(numSuministro, fecha_inicio, fecha_final, variable, unidad_medida);
            respuesta.setData(JSONSerializer.toJSON(tableLecturasTelemetriaSuministro).toString());
            respuesta.setMensaje("SUMINISTRO ENCONTRADO");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("obtenerTableLecturasTelemetriaSuministro.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "generarDuplicadoRecibosSuministrosEspecificosFormatoPDF.htm")
    public @ResponseBody
    String generarDuplicadoRecibosSuministrosEspecificosFormatoPDF(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        try {
            String suministros = Util_Request.getString(request, "suministros");
            Integer idPeriodoAnio = Util_Request.getInt(request, "anio");
            Integer idPeriodoMes = Util_Request.getInt(request, "mes");
            boolean duplicado = Boolean.TRUE;
            boolean suministroTieneDesagueIndustrialFacturado = Boolean.FALSE;
            String archivo = "";
            StringTokenizer st = new StringTokenizer(suministros, ",");
            while (st.hasMoreTokens()) {
                Long numSuministro = Long.parseLong(st.nextToken());
                List<Long> nis = new ArrayList<Long>(1);
                TbReciboFacturacion tbReciboFacturacion = delegateFacturacion.obtenerReciboFacturacionByNumInscripcionPeriodo(numSuministro, idPeriodoAnio, idPeriodoMes);
                nis.add(tbReciboFacturacion.getTbSuministro().getNumInscripcion());
                String bd = delegateFacturacion.bajarRecibosFacturacionPeriodoSuministrosParaImpresion(tbReciboFacturacion.getAnioFacturacion(), tbReciboFacturacion.getMesFacturacion(), nis);
                verlog.debug(bd);
                InicioRemoto inicioRemoto = new InicioRemoto();
                archivo = bd.substring(0, bd.lastIndexOf('/')) + "/";
                suministroTieneDesagueIndustrialFacturado = delegateFacturacion.suministroTieneDesagueIndustrialFacturado(idPeriodoAnio, idPeriodoMes, numSuministro);
                verlog.debug("ARCHIVO: " + archivo + "\nBD: " + bd + "\nNIS: " + nis + "\nDUPLICADO: " + duplicado + "\nSuministroTieneDesagueIndustrialFacturado: " + suministroTieneDesagueIndustrialFacturado);             
                archivo = inicioRemoto.obtenerRecibo("PDF", "MUL", "NOR", archivo, bd, nis, duplicado, suministroTieneDesagueIndustrialFacturado);

                if (archivo != null && archivo.trim().length() > 0) {
                    File miDir = new File(archivo);
                    enviarDuplicadoReciboArchivoWeb(request, res, miDir.getAbsolutePath(), null);
                    miDir.delete();//ELIMINANDO ARCHIVO PDF

                    File archivoSqlite = new File(bd);//ELIMINANDO ARCHIVO SQLITE
                    archivoSqlite.delete();
                }
            }
            
        } catch (Exception e) {
            verlog.warn("generarDuplicadoRecibosSuministrosEspecificosFormatoPDF.htm", e);
        }
        return "#";
    }
    
    @RequestMapping(value = "actualizarAfiliacionesPagoProgramado.htm")
    public @ResponseBody
    String actualizarAfiliacionesPagoProgramado(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        Boolean resp;
        try {
            resp = delegateFacturacion.actualizarAfiliacionesPagoProgramado();
            respuesta.setId(resp ? TO_Respuesta.EXITO : TO_Respuesta.FRACASO);
            respuesta.setData("");
            respuesta.setMensaje(resp ? "SE ACTUALIZARON AFILIADOS A PAGO PROGRAMADO CORRECTAMENTE " : "HUBO ERROR AL ACTUALIZAR AFILIADOS A PAGO PROGRAMADO");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.getMessage());
            verlog.warn("actualizarAfiliacionesPagoProgramado.htm --------- " + ec.getMessage(), ec);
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
    
    @RequestMapping(value = "creacionCargosPagoProgramado.htm")
    public @ResponseBody
    String creacionCargos(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        Boolean resp;
        try {
            resp = delegateFacturacion.creacionCargosPagoProgramado();
            respuesta.setId(resp ? TO_Respuesta.EXITO : TO_Respuesta.FRACASO);
            respuesta.setData("");
            respuesta.setMensaje(resp ? "SE CREARON LOS CARGOS CORRECTAMENTE" : "HUBO ERROR AL CREAR CARGOS");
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
    
    public String obtenerTO_Informacion_Suministro_x_Medidor(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String idMedidor = Util_Request.getString(request, "idMedidor");
            Long numSuministro = this.delegateCM.obtenerSuministroAsignadoMedidor(idMedidor);
            if(numSuministro == null){
                throw new ExceptionComercial("MEDIDOR NO TIENE ASIGNADO UN SUMINISTRO");
            }
            TO_Informacion_Suministro tO_Informacion_Suministro = delegateFacturacion.obtenerTO_Informacion_Suministro(numSuministro);
            respuesta.setData(JSONSerializer.toJSON(tO_Informacion_Suministro).toString());
            respuesta.setMensaje("SUMINISTRO ENCONTRADO");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("obtenerTO_Informacion_Suministro.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "afiliarConTokenPagoProgramado.htm")
    public @ResponseBody
    String afiliarConTokenPagoProgramado(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        ResponseAfiliaciacionVisanet afiliacion;
        try {
            afiliacion = delegateFacturacion.afiliarConTokenPagoProgramado();
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(afiliacion).toString());
            respuesta.setMensaje("SE AFILIO CORRECTAMENTE");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.getMessage());
            verlog.warn("afiliarConTokenPagoProgramado.htm --------- " + ec.getMessage(), ec);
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
    
    @RequestMapping(value = "generarSimulacionFacturacion.htm")
    public @ResponseBody
    String generarSimulacionFacturacion(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int id_provincia = Util_Request.getInt(request, "id_provincia");
            int id_distrito = Util_Request.getInt(request, "id_distrito");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            TbPeriodoEstadoDistritoSimuladorFacturacion estadoDistrito = delegateFacturacion.buscarPeriodoEstadoDistritoSimuladorFacturacion(anio, mes, id_provincia, id_distrito);
            if (estadoDistrito != null) {
                if (estadoDistrito.getIdEstadoSimulacionFacturacion() == Parametro.idEstadoSimulacionFacturacion_FACTURACION_GENERADA.getInt()) {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("SIMULACION DE FACTURACI&Oacute;N YA SIDO GENERADA PARA ESTE DISTRITO EN ESTE PERIODO");
                } else if(estadoDistrito.getIdEstadoSimulacionFacturacion() == Parametro.idEstadoSimulacionFacturacion_GENERANDO_FACTURACION.getInt()){
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("SIMULACION DE FACTURACI&Oacute;N EN PROCESO");
                } else if(estadoDistrito.getPorcentajeAvanceProceso() == Parametro.PorcentajeAvanceProceso_ERROR.getInt()){
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("OCURRIÓ UN ERROR EN EL PROCESO DE SIMULACION DE FACTURACI&Oacute;N");
                }
            } else {
                String cad = procesosComerciales.tarea_generarSimulacionFacturacion(anio, mes, id_provincia, id_distrito);
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje(cad);
            }
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
        }

        return JSONSerializer.toJSON(rpta).toString();

    }
    @RequestMapping(value = "imprimirSimuladorMasivo.htm")
    public @ResponseBody
    String generaReporteSimuladorMasivo(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        Integer periodo_mes = Util_Request.getInt(req, "periodo_mes");
        Integer periodo_anio = Util_Request.getInt(req, "periodo_anio");
        Integer provincia = Util_Request.getInt(req, "provincia");    
        Integer distrito = Util_Request.getInt(req, "distrito");
        String provincia_desc=Util_Request.getString(req, "provincia_desc");
        String distrito_desc=Util_Request.getString(req, "distrito_desc");
        Map parametros = new HashMap();
        parametros.put("periodo_mes", periodo_mes);
        parametros.put("periodo_anio", periodo_anio);
        parametros.put("provincia_id", provincia);
        parametros.put("distrito_id", distrito);
        parametros.put("provincia_desc", provincia_desc);
        parametros.put("distrito_desc", distrito_desc);
        try {
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        } catch (Exception ex) {
            verlog.warn("imprimirSimuladorMasivo.htm", ex);
        }
        visualizarReporteWeb("xls", parametros, "Rep_Fac_Simulacion_Facturacion_Masivo", req, res, "REPORTE SIMULACION GENERADO" );
        return "#";
    }
    @RequestMapping(value = "consultarProgresoEstadoDistritoSimuladorFacturacion.htm")
    public @ResponseBody
    String consultarProgresoEstadoDistritoSimuladorFacturacion(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int id_provincia = Util_Request.getInt(request, "id_provincia");
            int id_distrito = Util_Request.getInt(request, "id_distrito");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            TbPeriodoEstadoDistritoSimuladorFacturacion estadoDistrito = delegateFacturacion.buscarPeriodoEstadoDistritoSimuladorFacturacion(anio, mes, id_provincia, id_distrito);
            if (estadoDistrito != null) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setData("" + estadoDistrito.getPorcentajeAvanceProceso());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO EXISTE EL ESTADO DISTRITO");
            }
        } catch (Exception e) {
            verlog.warn("EXCEPCTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    public String registrarPedidoAfiliadoPagoProgramado(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        TbAfiliadoPagoProgramadoVisanet afiliado = null;
        try {
            String idTipoDocumento = Util_Request.getString(request, "idTipoDocumento");
            String idDocumento = Util_Request.getString(request, "idDocumento");
            String nombre = Util_Request.getString(request, "nombre");
            String apellidoPaterno = Util_Request.getString(request, "apellidoPaterno");
            String apellidoMaterno = Util_Request.getString(request, "apellidoMaterno");
            String celular = Util_Request.getString(request, "celular");
            String email = Util_Request.getString(request, "email");
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            String diaPago = Util_Request.getString(request, "diaPago");
            BigDecimal montoMaximo = Util_Request.getBigDecimal(request, "montoMaximo");

            afiliado = delegateFacturacion.registrarPedidoAfiliadoPagoProgramado(idTipoDocumento, idDocumento, nombre, apellidoPaterno, apellidoMaterno, celular, email, numInscripcion, diaPago, montoMaximo);
            if (afiliado != null) {
                respuesta.setData(JSONSerializer.toJSON(Utiles_Convert_Entidad_TO.convierteTbAfiliadoPagoProgramadoVisanetATO(afiliado)).toString());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE REGISTRO PEDIDO DE AFILIACIÓN CON EXITO");
                System.out.println("SE REGISTRO PEDIDO DE AFILIACIÓN CON EXITO " + afiliado.getIdCorrAfiliadoPagoProgramadoVisanet());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("ERROR AL ASIGNAR PEDIDO DE AFILIACIÓN");
                System.out.println("ERROR AL ASIGNAR PEDIDO DE AFILIACIÓN" + afiliado.getNumInscripcion());
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("registrarPedidoAfiliadoPagoProgramado.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setParametroError(ParametroErrores.idError_EXCEPTION_ENCONTRADA);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    public String registrarAfiliadoPagoProgramado(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        TbAfiliadoPagoProgramadoVisanet afiliado = null;
        try {
            Long idPedido = Util_Request.getLong(request, "idPedido");
            String token = Util_Request.getString(request, "token");
            String numTarjeta = Util_Request.getString(request, "numTarjeta");
            Integer mesVencimiento = Util_Request.getInt(request, "mesVencimiento");
            Integer anioVencimiento = Util_Request.getInt(request, "anioVencimiento");

            afiliado = delegateFacturacion.registrarAfiliadoPagoProgramado(idPedido, token, numTarjeta, mesVencimiento, anioVencimiento);
            if (afiliado != null) {
                respuesta.setData(JSONSerializer.toJSON(Utiles_Convert_Entidad_TO.convierteTbAfiliadoPagoProgramadoVisanetATO(afiliado)).toString());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE AFILIÓ CORRECTAMENTE");
                System.out.println("SE AFILIÓ CORRECTAMENTE PEDIDO " + afiliado.getIdCorrAfiliadoPagoProgramadoVisanet());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("ERROR AL AFILIAR");
                System.out.println("ERROR AL AFILIAR CON PEDIDO" + afiliado.getIdCorrAfiliadoPagoProgramadoVisanet());
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("registrarAfiliadoPagoProgramado.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setParametroError(ParametroErrores.idError_EXCEPTION_ENCONTRADA);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    public String verificarReciboFacturacionBySuministroPeriodoWS(HttpServletRequest request) {
        Long numSuministro = Util_Request.getLong(request, "numSuministro");
        Integer idPeriodoAnio = Util_Request.getInt(request, "idPeriodoAnio");
        Integer idPeriodoMes = Util_Request.getInt(request, "idPeriodoMes");
        TO_Respuesta respuesta = new TO_Respuesta();
        boolean permitirAnulados = Boolean.FALSE;
        try {
            TbSuministro tbSuministro = delegateCatastro.buscarSuministro(numSuministro, permitirAnulados);
            TbReciboFacturacion tbReciboFacturacion = delegateFacturacion.obtenerReciboFacturacionByNumInscripcionPeriodo(numSuministro, idPeriodoAnio, idPeriodoMes);
            if (tbReciboFacturacion != null) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("RECIBO ENCONTRADO");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("RECIBO NO ENCONTRADO");
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.getMessage());
            verlog.warn("verificarReciboFacturacionBySuministroPeriodoWS.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION: " + ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    public byte[] duplicadoReciboFacturacionBySuministroPeriodoWS(HttpServletRequest request) {
        byte[] resp = null;
        InputStream inputStream = null;
        ByteArrayOutputStream baos;
        try {
            Long numSuministro = Util_Request.getLong(request, "numSuministro");
            Integer idPeriodoAnio = Util_Request.getInt(request, "idPeriodoAnio");
            Integer idPeriodoMes = Util_Request.getInt(request, "idPeriodoMes");
            boolean suministroTieneDesagueIndustrialFacturado;
            String archivo;
            String directorioSalida;
            boolean duplicado = Boolean.TRUE;
            List<Long> nis = new ArrayList<Long>(1);
            TbReciboFacturacion tbReciboFacturacion = delegateFacturacion.obtenerReciboFacturacionByNumInscripcionPeriodo(numSuministro, idPeriodoAnio, idPeriodoMes);
            if(tbReciboFacturacion == null){
                throw new ExceptionComercial("RECIBO DE FACTURACIÓN NO ENCONTRADO");
            }
            nis.add(tbReciboFacturacion.getTbSuministro().getNumInscripcion());
            String bd = delegateFacturacion.bajarRecibosFacturacionPeriodoSuministrosParaImpresion(tbReciboFacturacion.getAnioFacturacion(), tbReciboFacturacion.getMesFacturacion(), nis);
            verlog.debug(bd);
            InicioRemoto inicioRemoto = new InicioRemoto();
            directorioSalida = bd.substring(0, bd.lastIndexOf('/')) + "/";
            suministroTieneDesagueIndustrialFacturado = delegateFacturacion.suministroTieneDesagueIndustrialFacturado(idPeriodoAnio, idPeriodoMes, numSuministro);
            archivo = inicioRemoto.obtenerRecibo("PDF", "MUL", "NOR", directorioSalida, bd, nis, duplicado, suministroTieneDesagueIndustrialFacturado);

            if (archivo != null && archivo.trim().length() > 0) {
                File miDir = new File(archivo);
                inputStream = new FileInputStream(miDir.getAbsolutePath());

                byte[] buffer = new byte[4096];
                baos = new ByteArrayOutputStream();

                int bytesRead;
                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    baos.write(buffer, 0, bytesRead);
                }
                resp = baos.toByteArray();

                miDir.delete();//ELIMINANDO ARCHIVO PDF
                File archivoSqlite = new File(bd);//ELIMINANDO ARCHIVO SQLITE
                archivoSqlite.delete();
            }
        } catch (Exception e) {
            verlog.warn("duplicadoReciboFacturacionBySuministroPeriodoWS.htm", e);
        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    verlog.warn("duplicadoReciboFacturacionBySuministroPeriodoWS.htm", e);
                }
            }
        }
        return resp;
    }
    
    public String registrarSolicitudAfiliacionReciboDigital(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            JSONObject jsonSolicitanteReciboDigital = JSONObject.fromObject(request.getParameter("datosSolicitanteReciboDigital"));
            DatosSuministroReciboDigital solicitanteReciboDigital = (DatosSuministroReciboDigital) JSONObject.toBean(jsonSolicitanteReciboDigital, DatosSuministroReciboDigital.class);
            String tokenParaAfiliacion = delegateFacturacion.registrarSolicitudAfiliacionReciboDigital(solicitanteReciboDigital);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(tokenParaAfiliacion);
            respuesta.setMensaje("REGISTRO SATISFACTORIO. REVISE CORREO ELECTRÓNICO PARA QUE CONFIRME SU AFILIACIÓN" );
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("registrarSolicitudAfiliacionReciboDigital.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    public String afiliarClienteAReciboDigital(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String tokenParaAfiliacion = Util_Request.getString(request, "tokenParaAfiliacion");
            delegateFacturacion.afiliarClienteAReciboDigital(tokenParaAfiliacion);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("AFILIACIÓN SATISFACTORIA" );
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("afiliarClienteAReciboDigital.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    public String buscarTbSuministroReciboDigitalParaDesafiliar(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            TbSuministrosReciboDigital tbSuministrosReciboDigital= delegateFacturacion.buscarTbSuministroReciboDigitalParaDesafiliar(numInscripcion);
            JSONObject objetoJsonEnviar = new JSONObject();
            objetoJsonEnviar.put("token", tbSuministrosReciboDigital.getTokenParaDesafiliacion());
            objetoJsonEnviar.put("correoElectronico", tbSuministrosReciboDigital.getCorreoElectronico());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("DATOS ENCONTRADOS SATISFACTORIAMENTE" );
            respuesta.setData(objetoJsonEnviar.toString());
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarTbSuministroReciboDigitalParaDesafiliar.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    public String desafiliarClienteAReciboDigital(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String tokenParaDesafiliacion = Util_Request.getString(request, "tokenParaDesafiliacion");
            delegateFacturacion.desafiliarClienteAReciboDigital(tokenParaDesafiliacion);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("DESAFILIACIÓN SATISFACTORIA" );
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("desafiliarClienteAReciboDigital.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "manteniendoSesionActiva.htm")
    public @ResponseBody
    String manteniendoSesionActiva(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String fechaDescriptiva = Fecha.cambiarFormatoInmediato(Calendar.getInstance().getTime(), Fecha.DATE_DESCRIPTA_CON_HORA);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("MANTENIENDO SESIÓN ACTIVA..." + fechaDescriptiva);
            verlog.info("******fechaDescriptiva: "+fechaDescriptiva);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.getMessage());
            verlog.warn("manteniendoSesionActiva.htm --------- " + ec.getMessage(), ec);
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
    
    @RequestMapping(value = "envioMasivoReciboDigitalACorreosElectronicosDeClientes.htm")
    public @ResponseBody String envioMasivoReciboDigitalACorreosElectronicosDeClientes(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        Integer tipoEleccion = Util_Request.getInt(request, "tipoEleccion");
        try {
            String mensajeEnvio = delegateFacturacion.envioMasivoReciboDigitalACorreosElectronicosDeClientes(tipoEleccion);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje(mensajeEnvio);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("envioMasivoReciboDigitalACorreosElectronicosDeClientes.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "liberarReciboProrrateo.htm")
    public @ResponseBody
    String liberarReciboProrrateo(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            JSONArray recibosSeleccionados = JSONArray.fromObject(request.getParameter("recibosSeleccionados")); 
            List<TO_ReciboFacturacion> listaRecibosConNota= new ArrayList<TO_ReciboFacturacion>();
            
            for (int i = 0; i < recibosSeleccionados.size(); i++) {
                TO_ReciboFacturacion rf = new TO_ReciboFacturacion();
                JSONObject recibo = recibosSeleccionados.getJSONObject(i);
                rf.setIdCorrRecFac(recibo.getLong("id"));
                rf.setNumInscripcion(recibo.getLong("nroInscripcion"));
                rf.setCodigoRecibo(recibo.getString("reciboFact"));
                listaRecibosConNota.add(rf);
            }
            
                 String respuesta = delegateFacturacion.liberarReciboProrrateo(listaRecibosConNota);
                 rpta.setId(TO_Respuesta.EXITO);
                 rpta.setMensaje(respuesta);
            
            JSONObject jo = new JSONObject();
         //   jo.put("estado", salida[0]);
            rpta.setData(JSONSerializer.toJSON(jo).toString());

        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    public String obtenerTokenNotificacionSMS(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String numeroTelefono = Util_Request.getString(request, "numeroTelefono");
            String tokenScm = delegateFacturacion.obtenerTokenNotificacionSMS(numeroTelefono);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(tokenScm);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("obtenerTokenNotificacionSMS.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    public String registarOrUpdateParametroNotificacionSMS(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String numeroTelefono = Util_Request.getString(request, "numeroTelefono");
            String tokenScm = Util_Request.getString(request, "tokenScm");
            delegateFacturacion.registarOrUpdateParametroNotificacionSMS(numeroTelefono, tokenScm);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("REGISTRO SATISFACTORIO" );
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("registarOrUpdateParametroNotificacionSMS.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    public String obtenerSuministrosParaEnvioReciboPorSMS(HttpServletRequest request){
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            List<SuministroParaEnvioReciboPorSMS> listaSuministroParaEnvioReciboPorSMS = delegateFacturacion.obtenerSuministrosParaEnvioReciboPorSMS();
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(listaSuministroParaEnvioReciboPorSMS).toString());
            respuesta.setMensaje("SE ENCONTRARON "+listaSuministroParaEnvioReciboPorSMS.size()+" SUMINISTRO(S) PARA ENVIAR RECIBO POR SMS.");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.getMessage());
            verlog.warn("obtenerSuministrosParaEnvioReciboPorSMS.htm --------- " + ec.getMessage(), ec);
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
    
    public String registrarEnvioReciboFacturacionPorSMS(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long idCorRecFac =  Util_Request.getLong(request, "idCorRecFac");
            String numeroTelefono = Util_Request.getString(request, "numeroTelefono");
            delegateFacturacion.registrarEnvioReciboFacturacionPorSMS(idCorRecFac, numeroTelefono);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("REGISTRO SATISFACTORIO" );
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("registrarEnvioReciboFacturacionPorSMS.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    public String obtenerSuministroParaEnvioReciboPorSMS(HttpServletRequest request){
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long numSuministro =  Util_Request.getLong(request, "numSuministro");
            List<SuministroParaEnvioReciboPorSMS> listaSuministroParaEnvioReciboPorSMS = delegateFacturacion.obtenerSuministroParaEnvioReciboPorSMS(numSuministro);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(listaSuministroParaEnvioReciboPorSMS).toString());
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.getMessage());
            verlog.warn("obtenerSuministroParaEnvioReciboPorSMS.htm --------- " + ec.getMessage(), ec);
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
    
    @RequestMapping(value = "buscarReciboParaEmitirNotaPorNotaDebitoProrrateo.htm")
    public @ResponseBody
    String buscarReciboParaEmitirNotaPorNotaDebitoProrrateo(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long num_inscripcion = Util_Request.getLong(request, "num_inscripcion");            
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            TbSuministro suministro = delegateCatastro.buscarSuministro(num_inscripcion, false);
            boolean requiereNota = false;
            int volumenFacturadoNota;
            if (suministro != null) {
                TbPeriodoEstadoDistrito estadoDistrito = delegateFacturacion.buscarPeriodoEstado(suministro.getIdProvincia(), suministro.getIdDistrito(), suministro.getTbCiclo().getTbCicloPK().getIdCiclo(), anio, mes);
                TbReciboFacturacion tbReciboFacturacion = delegateFacturacion.obtenerReciboFacturacionByNumInscripcionPeriodo(num_inscripcion, anio, mes);
                if (tbReciboFacturacion != null) {
                    int volumenAguaRecibo = tbReciboFacturacion.getVolumenAgua();
                    int volumenDesagueRecibo = tbReciboFacturacion.getVolumenDesague();
                    int volumenFacturadoRecibo = ((volumenAguaRecibo > 0) ? volumenAguaRecibo : volumenDesagueRecibo);
                    if (tbReciboFacturacion.getIdEstadoReciboT() != Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO.getInt() && tbReciboFacturacion.getIdEstadoReciboT() != Parametro.IdEstadoPagoRF_CANCELADO.getInt()) {
                        Parametro param = Parametro.getEstadoPagoRF(tbReciboFacturacion.getIdEstadoReciboT());
                        throw new ExceptionComercial("NO PUEDE REFACTURAR. RECIBO EN ESTADO: " + param.getDescripcion());
                    } else {
                        Boolean reciboEnQueja = tbReciboFacturacion.getFlagEnQueja();
                        if(reciboEnQueja != null && reciboEnQueja){
                            throw new ExceptionComercial("NO PUEDE REFACTURAR. RECIBO ESTÁ EN QUEJA");
                        }
                        TbNota tbNota = tbReciboFacturacion.getTbNota();
                        if (tbNota != null) {
                            if(tbNota.getIdTipoNota()== Parametro.IdTipoNotaGeneradaT_CREDITO.getShort()){
                                throw new ExceptionComercial("RECIBO YA TIENE NOTA DE CRÉDITO GENERADA Nro " + tbNota.getNotaSerie() + "-" + tbNota.getNotaCodigo() + "-" + tbNota.getNotaVerificacion());
                            }
                            String mensajeVerificacion = "NOTA GENERADA POR PRORRATEO";
                            String mensajeBasicoNota = tbNota.getMensajeBasico();
                            if(mensajeBasicoNota.indexOf(mensajeVerificacion)== -1){
                                throw new ExceptionComercial("RECIBO NO TIENE NOTA DE DÉBITO GENERADA POR PRORRATEO DE CONSUMOS SEGÚN ART. 13 DEL RCD Nro 012-2020-SUNASS-CD.");
                            }
                            int volumenAguaNota = tbNota.getVolAguaFacturado();
                            int volumenDesagueNota = tbReciboFacturacion.getVolumenDesague();
                            volumenFacturadoNota = ((volumenAguaNota > 0) ? volumenAguaNota : volumenDesagueNota);
                            if(volumenFacturadoNota >= volumenFacturadoRecibo){
                                requiereNota = true;
                            }else{
                                throw new ExceptionComercial("VOLUMEN FACTURADO DE NOTA: "+volumenFacturadoNota+" ES MENOR A VOLUMEN FACTURADO DE RECIBO: "+volumenFacturadoRecibo);
                            }  
                            
                        } else{
                            throw new ExceptionComercial("RECIBO NO TIENE NOTA GENERADA. DEBE USAR LA OPCIÓN: GENERAR NOTA POR VOLUMEN O GENERAR NOTA POR IMPORTES.");
                        }
                    }
                    List<fa_TableBeanBinding_Importes_PreFacturacion> lista = delegateFacturacion.buscarImportesPreFacturacion(anio, mes, num_inscripcion);
                    JSONArray array = new JSONArray();
                    JSONObject ob = new JSONObject();
                    TbPeriodo periodo = delegateMedicion.buscarPeriodo(new TbPeriodoPK(anio, mes));

                    if (estadoDistrito != null && estadoDistrito.getIdEstadoPrefacturacion() == Parametro.idEstadoPrefacturacion_PREFACTURACION_GENERADA.getInt()) {
                        if (lista.size() > 0) {
                            fa_TableBeanBinding_Importes_PreFacturacion obj1 = lista.get(0);

                            ob.put("cant_unidad_uso", obj1.getCant_unidad_uso());
                            ob.put("consumo", obj1.getConsumo());
                            ob.put("consumo_area", obj1.getConsumo_area());
                            ob.put("consumo_desague", obj1.getConsumo_desague());
                            ob.put("nombre_titular", obj1.getNombre_titular());
                            ob.put("origen_consumo", obj1.getOrigen_consumo());
                            ob.put("id_servicio", obj1.getId_servicio_consumo_generado());
                            ob.put("is_actual", periodo.getTbPeriodoPK().getIdPeriodoAnio() == anio && periodo.getTbPeriodoPK().getIdPeriodoMes() == mes);
                            ob.put("fecha_cancelado", tbReciboFacturacion.getFechaCancelado() != null ? Fecha.cambiarFormatoInmediato(tbReciboFacturacion.getFechaCancelado(), Fecha.DATE_FORMAT_DATETIME_12HOURS) : null);
                            ob.put("volumenFacturadoNota", volumenFacturadoNota);
                            if (obj1.getId_tipo_lectura() != null) {
                                ob.put("fecha_lectura", obj1.getFecha_lectura() != null ? new Fecha(obj1.getFecha_lectura()).getFecha() : "");
                                ob.put("fecha_lectura_ant", obj1.getFecha_lectura_ant() != null ? new Fecha(obj1.getFecha_lectura_ant()).getFecha() : "");
                                ob.put("tipo_impedimento", obj1.getId_tipo_impedimento() + ". " + obj1.getTipo_impedimento());
                                ob.put("tipo_lectura", obj1.getId_tipo_lectura() + "-" + obj1.getTipo_lectura());
                                ob.put("lectura", obj1.getLectura());
                                ob.put("lectura_ant", obj1.getLectura_ant());
                                rpta.setMensaje("IMPORTES ENCONTRADOS PARA EL SUMINISTRO.");
                            } else {
                                ob.put("fecha_lectura", obj1.getFecha_lectura() != null ? new Fecha(obj1.getFecha_lectura()).getFecha() : "SUMINISTRO SIN MEDICIÓN.");
                                ob.put("fecha_lectura_ant", obj1.getFecha_lectura_ant() != null ? new Fecha(obj1.getFecha_lectura_ant()).getFecha() : "SUMINISTRO SIN MEDICIÓN.");
                                ob.put("tipo_impedimento", "SUMINISTRO SIN MEDICIÓN.");
                                ob.put("tipo_lectura", "SUMINISTRO SIN MEDICIÓN.");
                                ob.put("lectura", "SUMINISTRO SIN MEDICIÓN.");
                                ob.put("lectura_ant", "SUMINISTRO SIN MEDICIÓN.");
                                rpta.setMensaje("IMPORTES ENCONTRADOS , EL SUMINISTRO NO CUENTA CON MEDICION.");
                            }

                            if (!(periodo.getTbPeriodoPK().getIdPeriodoAnio() == anio && periodo.getTbPeriodoPK().getIdPeriodoMes() == mes))
                                rpta.setMensaje("NO SE PUEDEN MODIFICAR LOS IMPORTES, EL PERIODO ESCOGIDO SE ENCUENTRA CERRADO.");                        

                            for (fa_TableBeanBinding_Importes_PreFacturacion obj : lista) {
                                JSONObject o = new JSONObject();
                                o.put("cod_cargo", obj.getCod_cargo());
                                o.put("concepto", obj.getConcepto());
                                o.put("no_imponible", obj.getNo_imponible());
                                o.put("monto_imponible", obj.getMonto_imponible());
                                o.put("flag_impo", obj.getFlag_impo());
                                array.add(o);
                            }
                            ob.put("data", JSONSerializer.toJSON(array.toString()).toString());
                            ob.put("requiereNota", requiereNota);
                            if (!requiereNota) {
                                throw new ExceptionComercial("ESTA OPCIÓN NO ES DE PREFACTURACIÓN.");
                            }
                            rpta.setId(TO_Respuesta.EXITO);
                            rpta.setData(JSONSerializer.toJSON(ob.toString()).toString());
                        } else {
                            rpta.setMensaje("NO SE ENCONTRARON IMPORTES, PARA EL SUMINISTRO EN ESTE PERIODO");
                            rpta.setId(TO_Respuesta.FRACASO);
                        }
                    } else if (estadoDistrito != null) {
                        if (estadoDistrito.getIdEstadoPrefacturacion() == Parametro.idEstadoPrefacturacion_SIN_GENERAR_PREFACTURACION.getInt()) { //1) {
                            rpta.setMensaje("IMPORTES AUN NO GENERADOS EN ESTE PERIODO");
                            rpta.setId(TO_Respuesta.FRACASO);
                        }
                        if (estadoDistrito.getIdEstadoPrefacturacion() == Parametro.idEstadoPrefacturacion_GENERANDO_PREFACTURACION.getInt()) { //2) {
                            rpta.setMensaje("IMPORTES SE ENCUENTRAN GENERANDO EN ESTE MOMENTO");
                            rpta.setId(TO_Respuesta.FRACASO);
                        }
                    } else {
                        rpta.setMensaje("EL ESTADO DEL PERIODO NO SE ENCUENTRA DEFINIDO");
                        rpta.setId(TO_Respuesta.FRACASO);
                    }
                }else {
                    rpta.setMensaje("RECIBO DE FACTURACIÓN NO ENCONTRADO");
                    rpta.setId(TO_Respuesta.FRACASO);
                }
                
            } else {
                rpta.setMensaje("SUMINISTRO NO ENCONTRADO");
                rpta.setId(TO_Respuesta.FRACASO);
            }

        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("buscarReciboParaEmitirNotaPorNotaDebitoProrrateo.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    @RequestMapping(value = "generarNotaCreditoPorNotaDebitoProrrateo.htm")
    public @ResponseBody
    String generarNotaCreditoPorNotaDebitoProrrateo(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();

        Long num_inscripcion = Util_Request.getLong(request, "num_inscripcion");
        Integer consumo_agua = Util_Request.getInt(request, "consumo_agua");
        Integer consumo_desague = null;
        BigDecimal consumo_area = Util_Request.getBigDecimal(request, "consumo_area");
        Boolean generarNota = Util_Request.getBoolean(request, "generarNota");
        String idTipoServicioSuministro = Util_Request.getString(request, "idTipoServicioSuministro");
        Integer anio_refacturar = Util_Request.getInt(request, "id_periodo_anio");
        Integer mes_refacturar = Util_Request.getInt(request, "id_periodo_mes");
        Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
        String idCorrNotaGenerado;
        try {
            Parametro param = Parametro.getTipoServicio(idTipoServicioSuministro);
            switch (param) {
                case IdTipoServicioT_AGUA_Y_DESAGUE:
                    consumo_desague = consumo_agua;
                    break;
                case IdTipoServicioT_AGUA:
                    consumo_desague = 0;
                    break;
                case IdTipoServicioT_DESAGUE:
                    consumo_desague = consumo_agua;
                    consumo_agua = 0;
                    break;
            }
            
            if (anio_refacturar == null) {
                throw new ExceptionComercial("AÑO NO PUEDE SER VACÍO");
            }
            if (mes_refacturar == null) {
                throw new ExceptionComercial("MES NO PUEDE SER VACÍO");
            }
            if (generarNota != null && generarNota) {
                idCorrNotaGenerado = delegateFacturacion.generarNotaCreditoPorNotaDebitoProrrateo(num_inscripcion, anio_refacturar, mes_refacturar, consumo_agua, consumo_desague, consumo_area, servicioUsuario.getDniUsuario(), numSolicitud);
                rpta.setMensaje("SE HA GENERADO NOTA Nro " + idCorrNotaGenerado);
                rpta.setData(idCorrNotaGenerado);
            }
            
            rpta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("generarNotaCreditoPorNotaDebitoProrrateo.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    @RequestMapping(value = "buscarSolicitudServicioByNumSolicitudParaDevolucionDeNotaCobranza.htm")
    public @ResponseBody
    String buscarSolicitudServicioByNumSolicitudParaDevolucionDeNotaCobranza(@RequestParam(required = true, defaultValue = "") Long numSolicitud) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            TbSolicitudServicio tbSolicitudServicio = delegateMAC.buscarSolicitudServicio(numSolicitud);
            List<TbSolicitudServiciosSolicitados> lista = delegateMAC.buscarSolicitudServiciosSolicitados(numSolicitud);
            JSONObject objeto = new JSONObject();
            if (tbSolicitudServicio == null) {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE ENCONTRÓ SOLICITUD Nro " + numSolicitud);
                respuesta.setData("");
            } else if (lista == null) {
                respuesta.setId(TO_Respuesta.FRACASO);//aqui
                respuesta.setMensaje("NO CUENTA CON SERVICIOS SOLICITADOS");
                respuesta.setData("");
            } else if (lista.get(0).getTbServicio().getNumServicio() == Parametro.SERVICIO_DevolucionDePagoCheque.getInt()) {
                //Boolean esSolicitudDevolucion = lista.get(0).getTbServicio().getNumServicio() == Parametro.SERVICIO_DevolucionDePagoCheque.getInt() || lista.get(0).getTbServicio().getNumServicio() == Parametro.SERVICIO_DevolucionDePagoCompensacion.getInt();
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE ENCONTRÓ SOLICITUD DE DEVOLUCION");
                objeto.put("numInscripcion", tbSolicitudServicio.getTbSuministro() == null ? null : tbSolicitudServicio.getTbSuministro().getNumInscripcion());
                objeto.put("servicioSolicitado", lista.get(0).getTbServicio().getDescripcion());
                objeto.put("flagSolicitudDevolucionPago", (lista.get(0).getTbServicio().getNumServicio() == Parametro.SERVICIO_DevolucionDePagoCheque.getInt()));
                System.out.println("suministo: " + tbSolicitudServicio.getTbSuministro().getNumInscripcion());
                respuesta.setData(JSONSerializer.toJSON(objeto).toString());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("SOLICITUD Nro " + numSolicitud + " NO ES DE DEVOLUCION");
                respuesta.setData("");
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarSolicitudServicioByNumSolicitudParaDevolucionDeNotaCobranza.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "buscarNotaCobranzaParaDevolucion.htm")
    public @ResponseBody String buscarNotaCobranzaParaDevolucion(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            NotaCobranza notaCobranza;
            String numNotaCobranza = Util_Request.getString(request, "numNotaCobranza");
            Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
            String[] codigoRecibo = Funciones.getCodigosRecibo(numNotaCobranza);
            String serie = codigoRecibo[0];
            String codigo = codigoRecibo[1];
            String verificacion = codigoRecibo[2];
            notaCobranza = delegateFacturacion.buscarNotaCobranzaParaDevolucion(serie, codigo, verificacion, numSolicitud);            
            respuesta.setData(JSONSerializer.toJSON(notaCobranza).toString());
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("verificarNotaCobranzaParaDevolucion.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCIÓN:" + ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();

    }
    
    @RequestMapping(value = "generarDevolucionNotaCobranza.htm")
    public @ResponseBody String generarDevolucionNotaCobranza(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String numNotaCobranza =  Util_Request.getString(request, "numNotaCobranza");                        
            String mensajeDevolucion = delegateFacturacion.generarDevolucionNotaCobranza(numNotaCobranza);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje(mensajeDevolucion);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("generarDevolucionNotaCobranza.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    public String registrarEntregaReciboDeFacturacion(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            String numeroRecibo = Util_Request.getString(request, "numeroRecibo");
            String longitud = Util_Request.getString(request, "longitud");
            String latitud = Util_Request.getString(request, "latitud");
            String dniUsuarioRegistro = Util_Request.getString(request, "dniUsuarioRegistro");
            this.delegateFacturacion.registrarEntregaReciboDeFacturacion(numeroRecibo, longitud, latitud, dniUsuarioRegistro);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE REGISTRÓ SATISFACTORIAMENTE LA ENTREGA DE RECIBO DE FACTURACIÓN");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    //============= CARGAR DESABASYECIMIENTOS =============
    
    @RequestMapping(value = "verificarDesabastecimientos.htm")
    public @ResponseBody String verificarDesabastecimientos(HttpServletRequest request) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            System.out.println("==== eliminarDesabastecimientos");            
            int idPeriodoMes = Util_Request.getInt(request, "idPeriodoMes");
            int idPeriodoAnio = Util_Request.getInt(request, "idPeriodoAnio"); 
            int idProvincia = Util_Request.getInt(request, "idProvincia");            
            delegateFacturacion.verificarDesabastecimientos(idPeriodoMes, idPeriodoAnio, idProvincia);
            rpta.setId(TO_Respuesta.EXITO); 
            rpta.setMensaje("SE PUEDEN SUBIR DESABASTECIMIENTOS PARA PERIODO Y PROVINCIA SELECCIONADA");       
        } catch (ExceptionComercial e) {            
            rpta.setId(TO_Respuesta.FRACASO);          
            rpta.setData(e.getIdExcepcion()); 
            rpta.setMensaje(e.toString());             
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString()); 
            verlog.warn("EXCEPTION", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }    
    
    // CARGAR ARCHIVO EXCEL CON FORMDATA
    @RequestMapping(value = "cargarDesabastecimientos.htm")
    public @ResponseBody String cargarDesabastecimientos(HttpServletRequest request, @RequestParam("archivo") MultipartFile archivo) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            System.out.println("==== cargarDesabastecimientos");
            System.out.println("getName: " + archivo.getName()); System.out.println("getOriginalFilename: " + archivo.getOriginalFilename()); System.out.println("getContentType: " + archivo.getContentType());
            int idPeriodoMes = Util_Request.getInt(request, "idPeriodoMes");
            int idPeriodoAnio = Util_Request.getInt(request, "idPeriodoAnio"); 
            int idProvincia = Util_Request.getInt(request, "idProvincia"); 
            Date horaInicio = Calendar.getInstance().getTime();

            // 1  
//            List<Desabastecimientos> listaSuministrosObservados = delegateFacturacion.verificarSuministrosParaDesabastecimientos(idPeriodoMes, idPeriodoAnio, idProvincia, archivo);
//            if(!listaSuministrosObservados.isEmpty()){
//                System.out.println("listaSuministrosObservados NO isEmpty");
//                rpta.setId(TO_Respuesta.FRACASO); 
//                rpta.setData(JSONSerializer.toJSON(listaSuministrosObservados).toString());
//                rpta.setMensaje("SE ENCONTRO " + listaSuministrosObservados.size() + " SUMINISTRO(S) OBSERVADO(S)");                                        
//            }else{                
//                System.out.println("listaSuministrosObservados isEmpty");
//                List<Desabastecimientos> listaDesabastecimientos = delegateFacturacion.cargarDesabastecimientos(idPeriodoMes, idPeriodoAnio, idProvincia, archivo);
//                rpta.setId(TO_Respuesta.EXITO); 
//                rpta.setData(JSONSerializer.toJSON(listaDesabastecimientos).toString());
//                rpta.setMensaje("SE CARGARON CORRECTAMENTE " + listaDesabastecimientos.size() + " DESABASTECIMIENTOS");       
//            }
              
            // 2
//            Object[] listaConCodigo = delegateFacturacion.cargarDesabastecimientos2(idPeriodoMes, idPeriodoAnio, idProvincia, archivo);
//            Integer codigo = (Integer) listaConCodigo[0];
//            List<Desabastecimientos> lista = (List<Desabastecimientos>) listaConCodigo[1];
//            if(codigo == 1){ // HAY SUMINISTROS OBSEVADOS 
//                System.out.println("hay SuministrosObservados");  
//                rpta.setId(TO_Respuesta.FRACASO); 
//                rpta.setData(JSONSerializer.toJSON(lista).toString());
//                rpta.setMensaje("SE ENCONTRO " + lista.size() + " SUMINISTRO(S) OBSERVADO(S)");                                        
//            }else{                
//                System.out.println("no hay SuministrosObservados");                 
//                rpta.setId(TO_Respuesta.EXITO); 
//                rpta.setData(JSONSerializer.toJSON(lista).toString());
//                rpta.setMensaje("SE CARGARON CORRECTAMENTE " + lista.size() + " DESABASTECIMIENTOS");                       
//            }

            // 3 
//            List<Desabastecimientos> listaSuministrosObservados = delegateFacturacion.verificarSuministrosParaDesabastecimientos(idPeriodoMes, idPeriodoAnio, idProvincia, archivo);
//            if(!listaSuministrosObservados.isEmpty()){
//                System.out.println("listaSuministrosObservados NO es vacio");
//                rpta.setId(TO_Respuesta.FRACASO); 
//                rpta.setData(JSONSerializer.toJSON(listaSuministrosObservados).toString());
//                rpta.setMensaje("SE ENCONTRO " + listaSuministrosObservados.size() + " SUMINISTRO(S) OBSERVADO(S)");                                        
//            }else{                
//                System.out.println("listaSuministrosObservados es vacio");
//                List<Desabastecimientos> listaDesabastecimientos = delegateFacturacion.cargarDesabastecimientos3(idPeriodoMes, idPeriodoAnio, idProvincia, archivo);                
//                rpta.setId(TO_Respuesta.EXITO); 
//                rpta.setData(JSONSerializer.toJSON(listaDesabastecimientos).toString());
//                rpta.setMensaje("SE CARGARON CORRECTAMENTE " + listaDesabastecimientos.size() + " DESABASTECIMIENTOS");       
//            }
            
            //4  
//            List<Desabastecimientos> listaSuministrosObservados = delegateFacturacion.verificarSuministrosParaDesabastecimientos2(idPeriodoMes, idPeriodoAnio, idProvincia, archivo);  
//            if(listaSuministrosObservados != null && !listaSuministrosObservados.isEmpty()){
//                System.out.println("listaSuministrosObservados NO es vacio");
//                rpta.setId(TO_Respuesta.FRACASO); 
//                rpta.setData(JSONSerializer.toJSON(listaSuministrosObservados).toString());
//                rpta.setMensaje("SE ENCONTRO " + listaSuministrosObservados.size() + " SUMINISTRO(S) OBSERVADO(S)");                                        
//            }else{                
//                System.out.println("listaSuministrosObservados es vacio");
//                List<Desabastecimientos> listaDesabastecimientos = delegateFacturacion.cargarDesabastecimientos3(idPeriodoMes, idPeriodoAnio, idProvincia, archivo);                
//                rpta.setId(TO_Respuesta.EXITO); 
//                rpta.setData(JSONSerializer.toJSON(listaDesabastecimientos).toString());
//                rpta.setMensaje("SE CARGARON CORRECTAMENTE " + listaDesabastecimientos.size() + " DESABASTECIMIENTOS");       
//            }
            
            // 5
            Object[] listaConCodigo = delegateFacturacion.cargarDesabastecimientos4(idPeriodoMes, idPeriodoAnio, idProvincia, archivo);
            Integer codigo = (Integer) listaConCodigo[0];
            List<Desabastecimientos> lista = (List<Desabastecimientos>) listaConCodigo[1];            
            if(codigo == 1){ // HAY SUMINISTROS OBSE1VADOS 
                System.out.println("=== hay SuministrosObservados");  
                rpta.setId(TO_Respuesta.FRACASO); 
                rpta.setData(JSONSerializer.toJSON(lista).toString());
                rpta.setMensaje("SE ENCONTRO " + lista.size() + " SUMINISTRO(S) OBSERVADO(S)");                                        
            }else{                
                System.out.println("=== no hay SuministrosObservados");                 
                rpta.setId(TO_Respuesta.EXITO); 
                rpta.setData(JSONSerializer.toJSON(lista).toString());
                rpta.setMensaje("SE CARGARON CORRECTAMENTE " + lista.size() + " DESABASTECIMIENTOS");                       
            }
            
            Date horaFin = Calendar.getInstance().getTime();
            System.out.println("TIEMPO : " + Fecha.getDiff(horaFin, horaInicio, Fecha.CHAR_SECOND));
            
        } catch (ExceptionComercial e) {
            System.out.println("ExceptionComercial_pk");            
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setData(e.getIdExcepcion()); 
            rpta.setMensaje(e.toString()); 
        } catch (Exception e) { 
            System.out.println("Exception_pk");            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString()); 
            verlog.warn("EXCEPTION", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }    
    
    @RequestMapping(value = "eliminarDesabastecimientos.htm")
    public @ResponseBody String eliminarDesabastecimientos(HttpServletRequest request) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            System.out.println("==== eliminarDesabastecimientos");            
            int idPeriodoMes = Util_Request.getInt(request, "idPeriodoMes");
            int idPeriodoAnio = Util_Request.getInt(request, "idPeriodoAnio"); 
            int idProvincia = Util_Request.getInt(request, "idProvincia");            
            delegateFacturacion.eliminarDesabastecimientos(idPeriodoMes, idPeriodoAnio, idProvincia);
            rpta.setId(TO_Respuesta.EXITO); 
            rpta.setMensaje("SE ELIMINARON CORRECTAMENTE LOS DESABASTECIMIENTOS");       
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
    
    // BASADO EN duplicadoReciboFacturacionByIdCorrRecfacEnReclamo.htm
    
    @RequestMapping(value = "informeFaturacionByIdCorrRecfacEnReclamo.htm")
    public @ResponseBody
    String informeFaturacionByIdCorrRecfacEnReclamo(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        try {
            
            System.out.println("informeFaturacionByIdCorrRecfacEnReclamo_03"); 
            
            Long idCorrReclamo = Util_Request.getLong(req, "idCorrReclamo");
            
            System.out.println("idCorrReclamo: " + idCorrReclamo);
            TableBeanBinding_Reclamo tableBeanBinding_Reclamo = delegateReclamos.buscarReclamo(idCorrReclamo); 
            System.out.println("tableBeanBinding_Reclamo.getFecha_reclamo(): " + tableBeanBinding_Reclamo.getFecha_reclamo());
//            List<TO_ReciboFacturacion> listaReciboFacturacion = delegateReclamos.buscarRecibosFacturacionPorReclamo(idCorrReclamo, Parametro.idTipoSession_SESION_COMERCIAL.getVal());
            List<TO_ReciboFacturacion> listaReciboFacturacion = delegateReclamos.buscarRecibosFacturacionPorReclamo(idCorrReclamo, Parametro.idTipoSession_SESION_CONSULTAS_COMERCIAL.getVal());
            System.out.println("listaReciboFacturacion.size(): " + listaReciboFacturacion.size());
            List<JasperPrint> listaJasper = new ArrayList<JasperPrint>();
            for (TO_ReciboFacturacion tO_ReciboFacturacion : listaReciboFacturacion) {                
                    Map parametrosJasper = new HashMap();
//                    TbReciboFacturacion tbReciboFacturacion = delegateMAC.buscarReciboFacturacion(tO_ReciboFacturacion.getIdCorrRecFac());
                    parametrosJasper.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());                    
                    parametrosJasper.put("num_inscripcion", tO_ReciboFacturacion.getNumInscripcion());                     
                    parametrosJasper.put("mes", tO_ReciboFacturacion.getMesFacturacion());                     
                    parametrosJasper.put("anio", tO_ReciboFacturacion.getAnioFacturacion());                     
                    parametrosJasper.put("fecha_reclamo", tableBeanBinding_Reclamo.getFecha_reclamo());                     
                    JasperPrint jasperPrint = delegateCM.generarReporte("Rep_Med_InformeSustentacionRegimenFacturacion_2.jasper", parametrosJasper);
                    listaJasper.add(jasperPrint);                 
                
            }
            utiles_Reporte.generarReporteWeb("pdf", null, listaJasper, null, req, res, "INFORMES DE FACTURACION DE RECIBOS DEL RECLAMO " + idCorrReclamo);                        
            
        } catch (Exception e) {
            verlog.warn("informeFaturacionByIdCorrRecfacEnReclamo.htm", e);
        }
        return "#";
    }
    
   @RequestMapping(value = "buscarTbSuministroParaDesafiliarReciboDigital.htm")
    public @ResponseBody String buscarTbSuministroParaDesafiliarReciboDigital(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            InfoSuministroReciboDigital infoSuministroReciboDigital= delegateFacturacion.buscarTbSuministroParaDesafiliarReciboDigital(numInscripcion);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SUMINISTRO ENCONTRADO" );
            respuesta.setData(JSONSerializer.toJSON(infoSuministroReciboDigital).toString());
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarTbSuministroParaDesafiliarReciboDigital.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "desafiliarSuministroAlReciboDigital.htm")
    public @ResponseBody String desafiliarSuministroAlReciboDigital(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long idSuministroReciboDigital = Util_Request.getLong(request, "idSuministroReciboDigital");
            String tokenParaDesafiliacion = Util_Request.getString(request, "tokenParaDesafiliacion");
            String motivoDesafiliacion = Util_Request.getString(request, "motivoDesafiliacion");
            delegateFacturacion.desafiliarClienteAReciboDigital(idSuministroReciboDigital, tokenParaDesafiliacion, motivoDesafiliacion);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE DESAFILIÓ SUMINISTRO AL RECIBO DIGITAL SATISFACTORIAMENTE" );
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("desafiliarSuministroAlReciboDigital.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "buscarTbSuministroParaAfiliarReciboDigital.htm")
    public @ResponseBody String buscarTbSuministroParaAfiliarReciboDigital(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            TO_SuministroHeader to_SuministroHeader= delegateFacturacion.buscarTbSuministroParaAfiliarReciboDigital(numInscripcion);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SUMINISTRO ENCONTRADO" );
            respuesta.setData(JSONSerializer.toJSON(to_SuministroHeader).toString());
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarTbSuministroParaAfiliarReciboDigital.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "afiliarSuministroAlReciboDigital.htm")
    public @ResponseBody String afiliarSuministroReciboDigital(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long numSuministro = Util_Request.getLong(request, "numSuministro");
            String idTipoSolicitante = Util_Request.getString(request, "idTipoSolicitante");
            String parentescoConElTitular = Util_Request.getString(request, "parentescoConElTitular");
            String idTipoDocumento = Util_Request.getString(request, "idTipoDocumento");
            String numeroDocumento = Util_Request.getString(request, "numeroDocumento");
            String nombres = Util_Request.getString(request, "nombres");
            String apellidoPaterno = Util_Request.getString(request, "apellidoPaterno");
            String apellidoMaterno = Util_Request.getString(request, "apellidoMaterno");
            String telefonoFijo = Util_Request.getString(request, "telefonoFijo");
            String telefonoCelular = Util_Request.getString(request, "telefonoCelular");
            String correoElectronico = Util_Request.getString(request, "correoElectronico");
            boolean esPersonaJuridica = Boolean.FALSE;
            DatosSuministroReciboDigital datosSuministroReciboDigital = new DatosSuministroReciboDigital();
            datosSuministroReciboDigital.setNumInscripcion(numSuministro);
            datosSuministroReciboDigital.setIdTipoSolicitante(idTipoSolicitante);
            datosSuministroReciboDigital.setDescripcionOtroTipoSolicitante(parentescoConElTitular);
            datosSuministroReciboDigital.setIdTipoDocumentoT(idTipoDocumento);
            datosSuministroReciboDigital.setNumeroDocumento(numeroDocumento);
            datosSuministroReciboDigital.setNombres(nombres);
            datosSuministroReciboDigital.setApellidoPaterno(apellidoPaterno);
            datosSuministroReciboDigital.setApellidoMaterno(apellidoMaterno);
            datosSuministroReciboDigital.setTelefonoFijo(telefonoFijo);
            datosSuministroReciboDigital.setTelefonoCelular(telefonoCelular);
            datosSuministroReciboDigital.setCorreoElectronico(correoElectronico);
            Parametro param = Parametro.getTipoSolicitanteReciboDigital(idTipoSolicitante);
            if(param == null) {
                throw new ExceptionComercial("TIPO DE SOLICITANTE NO ENCONTRADO");
            }
            switch (param) {
                case idTipoSolicitanteReciboDigital_REPRESENTANTE_LEGAL:
                    esPersonaJuridica = Boolean.TRUE;
                    break;
            }
            datosSuministroReciboDigital.setEsPersonaJuridica(esPersonaJuridica);
            this.delegateFacturacion.registrarAfiliacionSuministroReciboDigital(datosSuministroReciboDigital);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE AFILIÓ SUMINISTRO AL RECIBO DIGITAL SATISFACTORIAMENTE" );
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("afiliarClienteAReciboDigital.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
}
