/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import comercial.entity.TbDepositosComercialesVouchersTarjetas;
import comercial.helper.Parametro;
import contabilidad.business.ContabilidadBusiness;
import contabilidad.dao.ContabilidadDAO;
import controlmedidores.delegate.GestionDelegate;
import exceptions.ExceptionComercial;
import helper.Fecha;
import helper.Util_Request;
import java.io.File;
import java.io.FileInputStream;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import net.sf.jasperreports.engine.JRExporter;
import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.export.JRCsvExporter;
import net.sf.jasperreports.engine.export.JRCsvExporterParameter;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import to.TO_Respuesta;

/**
 *
 * @author jacostap
 */
@Controller
@RequestMapping("/seguridadComercial")
public class ControladorContabilidad {

    private GestionDelegate delegateCM;

    @Autowired
    private ContabilidadBusiness contabilidadBusiness;
    @Autowired
    private ContabilidadDAO contabilidadDAO;
    private String directorio_tmp;
    public GestionDelegate getDelegateCM() {
        return delegateCM;
    }

    public void setDelegateCM(GestionDelegate delegateCM) {
        this.delegateCM = delegateCM;
    }
    
    public void setDirectorio_tmp(String directorio_tmp) {
        this.directorio_tmp = directorio_tmp;
    }

    @RequestMapping(value = "GenerarReporteContabilidad.htm")
    public @ResponseBody
    String GenerarReporteContabilidad(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) throws ParseException {
        long num_inscripcion = Long.parseLong(req.getParameter("txt_numInscripcionREP_CONTA").equals("0") || req.getParameter("txt_numInscripcionREP_CONTA").isEmpty() ? "-1" : req.getParameter("txt_numInscripcionREP_CONTA"));
        Integer id_provincia = Integer.parseInt(req.getParameter("txtIdProvinciaREP_CONTA_H").equals("0") || req.getParameter("txtIdProvinciaREP_CONTA_H").isEmpty() ? "-1" : req.getParameter("txtIdProvinciaREP_CONTA_H"));
        Integer id_distrito = Integer.parseInt(req.getParameter("txtIdDistritoREP_CONTA_H").equals("0") || req.getParameter("txtIdDistritoREP_CONTA_H").isEmpty() ? "-1" : req.getParameter("txtIdDistritoREP_CONTA_H"));
        Integer id_ciclo = Integer.parseInt(req.getParameter("txtIdCicloREP_CONTA").equals("0") || req.getParameter("txtIdCicloREP_CONTA").isEmpty() ? "-1" : req.getParameter("txtIdCicloREP_CONTA"));
        Integer anio = Integer.parseInt(req.getParameter("txt_id_anioREP_CONTA").equals("0") || req.getParameter("txt_id_anioREP_CONTA").isEmpty() ? "-1" : req.getParameter("txt_id_anioREP_CONTA"));
        Integer mes = Integer.parseInt(req.getParameter("txt_id_mesREP_CONTA").equals("0") || req.getParameter("txt_id_mesREP_CONTA").isEmpty() ? "-1" : req.getParameter("txt_id_mesREP_CONTA"));
        Integer anio1 = Integer.parseInt(req.getParameter("txt_id_anioInic_CONTA").equals("0") || req.getParameter("txt_id_anioInic_CONTA").isEmpty() ? "-1" : req.getParameter("txt_id_anioInic_CONTA"));
        Integer mes1 = Integer.parseInt(req.getParameter("txt_id_mesInic_CONTA").equals("0") || req.getParameter("txt_id_mesInic_CONTA").isEmpty() ? "-1" : req.getParameter("txt_id_mesInic_CONTA"));
        Integer anio2 = Integer.parseInt(req.getParameter("txt_id_anioFin_CONTA").equals("0") || req.getParameter("txt_id_anioFin_CONTA").isEmpty() ? "-1" : req.getParameter("txt_id_anioFin_CONTA"));
        Integer mes2 = Integer.parseInt(req.getParameter("txt_id_mesFin_CONTA").equals("0") || req.getParameter("txt_id_mesFin_CONTA").isEmpty() ? "-1" : req.getParameter("txt_id_mesFin_CONTA"));
        Integer numSector = Integer.parseInt(req.getParameter("txtIdSectorREP_CONTA").equals("0") || req.getParameter("txtIdSectorREP_CONTA").isEmpty() ? "-1" : req.getParameter("txtIdSectorREP_CONTA"));
        Integer numRuta = Integer.parseInt(req.getParameter("txtIdRutaREP_CONTA").equals("0") || req.getParameter("txtIdRutaREP_CONTA").isEmpty() ? "-1" : req.getParameter("txtIdRutaREP_CONTA"));
        Boolean user_morosos = Util_Request.getBoolean(req, "rdbValorREP_CONTA");
        String origen_consumo = Util_Request.getString(req, "txtIdOrigenConsumoREP_CONTA");
        String tipoMomentoAsientoContable = Util_Request.getString(req, "txtIdMomentoAsientoContableREP_CONTA");
        String tipoMovimientoContable = Util_Request.getString(req, "txtIdMovimientoAsientoContableREP_CONTA");
        Integer tipoDocumento = Util_Request.getInt(req, "txtIdDocumentoPagoREP_CONTA");
        String serieDocumento = Util_Request.getString(req, "txtSerieReciboREP_CONTA");
        String numeroDocumento = Util_Request.getString(req, "txtNumeroReciboREP_CONTA");
        String verificacionDocumento = Util_Request.getString(req, "txtVerReciboREP_CONTA");
        String format = Util_Request.getString(req, "format");
        String descMes = Util_Request.getString(req, "txt_desc_mesREP_CONTA");
        Date fechaInicio = Util_Request.getDate(req, "txt_fechaInicioRep_Conta");
        Date fechaFin = Util_Request.getDate(req, "txt_fechaFinRep_Conta");
        Integer idLocalidad = Integer.parseInt(req.getParameter("txtIdLocalidadRepConta").equals("0") || req.getParameter("txtIdLocalidadRepConta").isEmpty() ? "-1" : req.getParameter("txtIdLocalidadRepConta"));
        Boolean flagSoloConSuministro = Util_Request.getBoolean(req, "chkConSuministroREP_CONTA");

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
        parametros.put("desc_mes", descMes);
        parametros.put("fecha_inicio", fechaInicio);
        parametros.put("fecha_fin", fechaFin);
        parametros.put("flag_excel", (format.equals("xls") || format.equals("csv")));
        parametros.put("id_localidad", idLocalidad);
        parametros.put("flag_solo_con_suministro", flagSoloConSuministro);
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
        try {
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        } catch (Exception ex) {
            verlog.warn("GenerarReporteContabilidad.htm", ex);
        }
        int nro_rep = Util_Request.getInt(req, "bREP_CONTA");
        int idMomentoAsientoContable = -1;
        String descripcionMomentoAsientoContable = null;
        Parametro param = Parametro.getTipoMomentoAsientoContable(tipoMomentoAsientoContable);
        if (param != null) {
            idMomentoAsientoContable = param.getInt();
            descripcionMomentoAsientoContable = param.getDescripcion();
        }
        parametros.put("desc_momento", descripcionMomentoAsientoContable);
        
        String descripcionTipoDocumentoSustento = null;
        if(tipoDocumento != null) {
            Parametro paramTipoDocumentoSustento = Parametro.getTipoDocumentoSustentoAsientosContables(String.valueOf(tipoDocumento));
            if (paramTipoDocumentoSustento != null) {
                descripcionTipoDocumentoSustento = paramTipoDocumentoSustento.getDescripcion();
            }
        }
        switch (nro_rep) {
            case 1:
                parametros.put("id_momento", idMomentoAsientoContable);
                visualizarReporteWeb("pdf", parametros, "Rep_Fac_Asientos_Contables_Por_Momento", req, res, "RESUMEN ASIENTOS CONTABLES", false);
                break;
            case 2:
                parametros.put("P_MOMENTO", idMomentoAsientoContable);
                parametros.put("P_SERIE", serieDocumento.toUpperCase());
                parametros.put("P_NUMERO", numeroDocumento);
                parametros.put("P_VERIFICACION", verificacionDocumento);
                parametros.put("P_TIPO_DOCUMENTO", tipoDocumento);
                parametros.put("desc_tipo_documento", descripcionTipoDocumentoSustento);
                visualizarReporteWeb("pdf", parametros, "Rep_Conta_Asiento_Contable", req, res, "ASIENTOS CONTABLES POR Nro DOCUMENTO", false);
                break;
            case 3:
                Parametro tipoMovimientoContableParametro = Parametro.getTipoMovimientoAsientoContable(tipoMovimientoContable);
                switch (tipoMovimientoContableParametro) {
                    case idTipoMovimiento_DEBE_ASIENTOS_CONTABLES:
                        visualizarReporteWeb("pdf", parametros, "Rep_Conta_Resume_Facturacion_Pensiones_Empresa_Cargo", req, res, "RESUMEN CARGOS ASIENTOS FACTURACION", false);
                        break;
                    case idTipoMovimiento_HABER_ASIENTOS_CONTABLES:
                        visualizarReporteWeb("pdf", parametros, "Rep_Conta_Resume_Facturacion_Pensiones_Empresa_Abono", req, res, "RESUMEN ABONOS ASIENTOS FACTURACION", false);
                        break;
                }
                break;
            case 4:
                visualizarReporteWeb(format, parametros, "Rep_Conta_DepositosMasDeUnVoucher", req, res, "TICKETS DE DEPÓSITO QUE TIENEN MÁS DE UN VOUCHER - " + descMes + " " + anio, false);
                break;
            case 5:
                Calendar fi = Calendar.getInstance();
                fi.setTime(fechaInicio);
                Calendar f2 = Calendar.getInstance();
                f2.setTime(fechaFin);
                int cantDias = Fecha.numeroDeDiasCalendarioEntreFechas(fi, f2);
                if (cantDias <= 60) {
                    visualizarReporteWeb(format, parametros, "Rep_Conta_RecaudacionDiaria", req, res, "RECAUDACION_DIARIA", true);
                }
                break;
            case 6:
                visualizarReporteWeb(format, parametros, "Rep_Conta_TransferenciasDetraccionesRetenciones", req, res, "TRANSFERENCIAS DETRACCIONES Y RETENCIONES", false);
                break;
            case 7:
                visualizarReporteWeb(format, parametros, "Rep_Conta_ComprobantesPendientes", req, res, "COMPROBANTES DE PAGO ELECTRONICOS POR PAGAR", false);
                break;
            case 8:
                visualizarReporteWeb(format, parametros, "Rep_Conta_VoucherTarjetasElectronicas", req, res, "VOUCHERS TARJETAS ELECTRONICAS", false);
                break;
            case 9:
                visualizarReporteWeb(format, parametros, "Rep_Conta_MovimientosConceptosMes", req, res, "MOVIMIENTOS CONCEPTOS DEL MES", false);
                break;
        }
        return "#";
    }

    public void visualizarReporteWeb(String tipo_archivo, Map parametros, String nomReporte, HttpServletRequest req, HttpServletResponse res, String fileName, Boolean comprimido) {
        try {
            String name = (fileName != null && fileName != "") ? fileName : "reporte";
            this.generarReporteWeb(tipo_archivo, parametros, nomReporte + ".jasper", req, res, name, comprimido);

        } catch (Exception ex) {
        }
    }

    public void generarReporteWeb(String tipo, Map<String, String> params, String reporte, HttpServletRequest req, HttpServletResponse res, String fileName, Boolean comprimido) throws ClassNotFoundException {
        File outputArchivo = null;
        String rutaArchivo = "";
        if (comprimido) {
            String nombreArchivo = fileName + "." + tipo.trim();
            rutaArchivo = directorio_tmp + nombreArchivo;
            outputArchivo = new File(rutaArchivo);
        }
        
        if (tipo.trim().equalsIgnoreCase("pdf")) {
            tipo = "application/pdf";
        } else if (tipo.trim().equalsIgnoreCase("txt")) {
            tipo = "text/html";
        } else if (tipo.trim().equalsIgnoreCase("xls")) {
            tipo = "application/vnd.ms-excel";
        } else if (tipo.trim().equalsIgnoreCase("csv")) {
            tipo = "application/CSV";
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
                if (comprimido) {
                    exporter.setParameter(JRExporterParameter.OUTPUT_FILE, outputArchivo);
                } else {
                    exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, response.getOutputStream());
                }
                exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, response.getOutputStream());
                exporter.setParameter(JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.FALSE);
                exporter.setParameter(JRXlsExporterParameter.IS_DETECT_CELL_TYPE, Boolean.TRUE);
                exporter.setParameter(JRXlsExporterParameter.IS_WHITE_PAGE_BACKGROUND, Boolean.FALSE);
                exporter.setParameter(JRXlsExporterParameter.IS_REMOVE_EMPTY_SPACE_BETWEEN_ROWS, Boolean.TRUE);
            } else if ("application/CSV".equals(tipo)) {
                response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + ".csv\";");
                response.setContentType("application/CSV");
                exporter = new JRCsvExporter();
                exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                if (comprimido) {
                    exporter.setParameter(JRExporterParameter.OUTPUT_FILE, outputArchivo);
                } else {
                    exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, response.getOutputStream());
                }
                exporter.setParameter(JRCsvExporterParameter.CHARACTER_ENCODING, "ISO-8859-1");
                exporter.setParameter(JRCsvExporterParameter.FIELD_DELIMITER, "|");
            }
            if (exporter != null) {
                exporter.exportReport();
            }
            if (comprimido) {
                if (outputArchivo.exists()) {
                    String comando = "tar -C " + directorio_tmp + " -czvf " + rutaArchivo + ".tar.gz " + rutaArchivo;
                    Process process = Runtime.getRuntime().exec(comando);
                    process.waitFor();
                }
                enviarArchivoComprimidoWeb(res, rutaArchivo + ".tar.gz");
                verlog.info("*************RUTA: " + rutaArchivo);
                File archivoDelete = new File(rutaArchivo);
                verlog.debug("ELIMINANDO ARCHIVO: " + archivoDelete.delete());
            }
            
        } catch (Exception ex) {
            verlog.warn("ControladorContabilidad, generarReporteWeb()", ex);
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
    
    @RequestMapping(value = "buscarMontoTarjetas.htm")
    public @ResponseBody
    String buscarMontoTarjetas(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        String fecha = Util_Request.getString(request, "fecha");
        try {
            respuesta = contabilidadBusiness.buscarMontoTarjetas(fecha);
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("NO SE ENCONTRARON MONTOS PARA LA FECHA INDICADA");
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "buscarMontosRedDigital.htm")
    public @ResponseBody
    String buscarMontoRedDigital(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        String fecha = Util_Request.getString(request, "fecha");
        try {
            respuesta = contabilidadBusiness.buscarMontosRedDigital(fecha);
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("NO SE ENCONTRARON MONTOS DE RED DIGITAL PARA LA FECHA INDICADA");
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "buscarMontosScotiabank.htm")
    public @ResponseBody
    String buscarMontoScotiabank(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        String fecha = Util_Request.getString(request, "fecha");
        try {
            respuesta = contabilidadBusiness.buscarMontosScotiabank(fecha);
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("NO SE ENCONTRARON MONTOS DE SCOTIABANK PARA LA FECHA INDICADA");
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "guardarMontoTarjetas.htm")
    public @ResponseBody
    String guardarMontoTarjetas(ModelMap modelo, HttpServletRequest request) throws ParseException {
        TO_Respuesta respuesta = new TO_Respuesta();
        String fecha = Util_Request.getString(request, "fecha");
        Long idLocalidad = Util_Request.getLong(request, "idLocalidad");
        String localidad = Util_Request.getString(request, "localidad");
        Long idTipoPago = Util_Request.getLong(request, "idTipoPago");
        String tarjeta = Util_Request.getString(request, "tarjeta");
        BigDecimal monto = BigDecimal.valueOf(Util_Request.getDouble(request, "monto"));
        String numeroOperacion = Util_Request.getString(request, "numeroOperacion");
        String fechaAbono = Util_Request.getString(request, "fechaAbono");
        Long idBanco = Util_Request.getLong(request, "idBanco");
        String numeroCuentaCorriente = Util_Request.getString(request, "numeroCuentaCorriente");
        BigDecimal importeBruto = BigDecimal.valueOf(Util_Request.getDouble(request, "importeBruto"));
        BigDecimal importeNeto = BigDecimal.valueOf(Util_Request.getDouble(request, "importeNeto"));
        BigDecimal importeComision = BigDecimal.valueOf(Util_Request.getDouble(request, "importeComision"));
        BigDecimal importeIGV = BigDecimal.valueOf(Util_Request.getDouble(request, "importeIGV"));
        BigDecimal importePortes = BigDecimal.valueOf(Util_Request.getDouble(request, "importePortes"));
        String observaciones = Util_Request.getString(request, "observaciones");
        Integer cantidadDeOperaciones = Util_Request.getInt(request, "cantidadDeOperaciones");
        Integer idGrupo = Util_Request.getInt(request, "idGrupo");
        String descGrupo = Util_Request.getString(request, "descGrupo");
        TbDepositosComercialesVouchersTarjetas tbDepositosComercialesVouchersTarjetas = new TbDepositosComercialesVouchersTarjetas();
        tbDepositosComercialesVouchersTarjetas.setFecha((new Fecha(fecha)).getDate());
        tbDepositosComercialesVouchersTarjetas.setIdCorrLocalidad(idLocalidad);
        tbDepositosComercialesVouchersTarjetas.setIdCorrTipoPagoRecibo(idTipoPago);
        tbDepositosComercialesVouchersTarjetas.setTarjeta(tarjeta);
        tbDepositosComercialesVouchersTarjetas.setMontoTarjetaSisgeco(monto);
        tbDepositosComercialesVouchersTarjetas.setNumeroOperacion(numeroOperacion);
        tbDepositosComercialesVouchersTarjetas.setFechaAbono((new Fecha(fechaAbono).getDate()));
        tbDepositosComercialesVouchersTarjetas.setIdCorrBancoEmpresa(idBanco);
        tbDepositosComercialesVouchersTarjetas.setNumeroCuentaCorrienteDeposito(numeroCuentaCorriente);
        tbDepositosComercialesVouchersTarjetas.setImporteBrutoDeposito(importeBruto);
        tbDepositosComercialesVouchersTarjetas.setImporteNetoDeposito(importeNeto);
        tbDepositosComercialesVouchersTarjetas.setImporteComisionDeposito(importeComision);
        tbDepositosComercialesVouchersTarjetas.setImporteIgvDeposito(importeIGV);
        tbDepositosComercialesVouchersTarjetas.setImportePortesDeposito(importePortes);
        tbDepositosComercialesVouchersTarjetas.setObservaciones(observaciones);
        tbDepositosComercialesVouchersTarjetas.setCantidadDeOperaciones(cantidadDeOperaciones);
        tbDepositosComercialesVouchersTarjetas.setIdGrupoRecaudadorT(idGrupo);
        try {
            TbDepositosComercialesVouchersTarjetas tbDCVT = contabilidadDAO.buscarDepositosComercialesVouchersTarjetas(fecha, idLocalidad, idTipoPago, idGrupo);
            if (tbDCVT != null) {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setData("");
                respuesta.setMensaje("ERROR! Ya se han registrado montos de día: " + fecha + " , Localidad: " + localidad + ", Grupo" + descGrupo + " y Tipo de pago: " + tarjeta + " ; por usuario " + tbDCVT.getIdUsuarioRegistro() + " - " + tbDCVT.getNombresUsuarioRegistro() + ". Actualice la búsqueda");
            } else {
                String idTipoTarjetaAdicional = "";
                String idTipoTarjeta = idTipoPago.toString();
                Parametro param = Parametro.getTipoPagoRecibo(idTipoTarjeta);
                switch (param) {
                    case idTipoPagoRecibo_TARJETA_VISA:
                        break;
                    case idTipoPagoRecibo_TARJETA_MASTERCARD:
                        idTipoTarjetaAdicional = Parametro.idTarjetaAdicional_MSPERU.getVal();
                        break;
                    case idTipoPagoRecibo_RED_DIGITAL:
                        break;
                    default:
                        idTipoTarjetaAdicional = "";
                        break;
                }
                tbDepositosComercialesVouchersTarjetas.setIdTarjetaAdicionalT(idTipoTarjetaAdicional);
                respuesta = contabilidadBusiness.guardarMontoTarjetas(tbDepositosComercialesVouchersTarjetas);
                if (respuesta.getId() == TO_Respuesta.EXITO) {
                    respuesta.setMensaje("Montos Guardados Correctamente [ Fecha = " + fecha + ", Localidad = " + localidad + ", Grupo = " + descGrupo + ", Tipo de pago = " + tarjeta + " ]");
                }
            }
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("ERROR AL GUARDAR MONTOS");
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "eliminarMontoTarjetas.htm")
    public @ResponseBody
    String eliminarMontoTarjetas(ModelMap modelo, HttpServletRequest request) throws ParseException, Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        String fecha = Util_Request.getString(request, "fecha");
        Long idLocalidad = Util_Request.getLong(request, "idLocalidad");
        String localidad = Util_Request.getString(request, "localidad");
        Long idTipoPago = Util_Request.getLong(request, "idTipoPago");
        String tarjeta = Util_Request.getString(request, "tarjeta");
        Integer idGrupo = Util_Request.getInt(request, "idGrupo");
        String descGrupo = Util_Request.getString(request, "descGrupo");
        List<TbDepositosComercialesVouchersTarjetas> listaTarjetasAdicionales = new ArrayList<TbDepositosComercialesVouchersTarjetas>();
        try {
            TbDepositosComercialesVouchersTarjetas tbDepositosComercialesVouchersTarjetas = contabilidadDAO.buscarDepositosComercialesVouchersTarjetas(fecha, idLocalidad, idTipoPago, idGrupo);
            if (tbDepositosComercialesVouchersTarjetas != null) {
                if (idTipoPago == 14) {
                    listaTarjetasAdicionales.add(contabilidadDAO.buscarDepositosComercialesVouchersTarjetas_adicional(fecha, idLocalidad, idTipoPago, "1", idGrupo));
                    listaTarjetasAdicionales.add(contabilidadDAO.buscarDepositosComercialesVouchersTarjetas_adicional(fecha, idLocalidad, idTipoPago, "2", idGrupo));
                    listaTarjetasAdicionales.add(contabilidadDAO.buscarDepositosComercialesVouchersTarjetas_adicional(fecha, idLocalidad, idTipoPago, "4", idGrupo));
                } else if (idTipoPago == 13) {
                    listaTarjetasAdicionales.add(contabilidadDAO.buscarDepositosComercialesVouchersTarjetas_adicional(fecha, idLocalidad, idTipoPago, "5", idGrupo));
                } else if (idTipoPago == 17) {
                    listaTarjetasAdicionales.add(contabilidadDAO.buscarDepositosComercialesVouchersTarjetas_adicional(fecha, idLocalidad, idTipoPago, "7", idGrupo));
                } else if (idTipoPago == 18) {
                    listaTarjetasAdicionales.add(contabilidadDAO.buscarDepositosComercialesVouchersTarjetas_adicional(fecha, idLocalidad, idTipoPago, "8", idGrupo));
                }
                respuesta = contabilidadBusiness.eliminarMontoTarjetas(tbDepositosComercialesVouchersTarjetas, listaTarjetasAdicionales);

                if (respuesta.getId() == TO_Respuesta.EXITO) {
                    respuesta.setMensaje("Montos Eliminados Correctamente [ Fecha = " + fecha + " , Localidad = " + localidad + " , Tipo de pago = " + tarjeta + " ]");
                }
            } else {
                respuesta.setData("");
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE ENCONTRÓ MONTO");
            }
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("ERROR AL ELIMINAR MONTOS");
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "imprimirDepositoComercialTarjetaVoucher.htm")
    public @ResponseBody
    String imprimirDepositoComercialTarjetaVoucher(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) throws Exception {
        String cad = "";
        String fecha = Util_Request.getString(req, "fecha");
        Long idLocalidad = Util_Request.getLong(req, "idLocalidad");
        Long idTipoPago = Util_Request.getLong(req, "idTipoPago");
        Integer idGrupo = Util_Request.getInt(req, "idGrupo");
        try {
            TbDepositosComercialesVouchersTarjetas tbDCVT = contabilidadDAO.buscarDepositosComercialesVouchersTarjetas(fecha, idLocalidad, idTipoPago, idGrupo);
            if (tbDCVT != null) {
                Map parametros = new HashMap();
                parametros.put("id_deposito", tbDCVT.getIdCorrDepositosComercialesVoucherTarjetas());
                parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
                visualizarReporteWeb("pdf", parametros, "Rep_Con_DepositoComTarjeta", req, res, "DEPÓSITO COMERCIAL DE VOUCHER TARJETAS", false);
            } else {
                throw new RuntimeException("DEPÓSITO NO ENCONTRADO");
            }
        } catch (ExceptionComercial ex) {
            verlog.warn("imprimirDepositoComercialTarjetaVoucher.htm ------- " + ex.toString(), ex);
        } catch (Exception ex) {
            verlog.warn("imprimirDepositoComercialTarjetaVoucher.htm ------- " + ex.toString(), ex);
        } finally {
            return "#";
        }
    }

    @RequestMapping(value = "buscarRecibosTarjetaMastercard.htm")
    public @ResponseBody
    String buscarRecibosTarjetaMastercard(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();

        String fecha = Util_Request.getString(request, "fecha");
        Integer idLocalidad = Util_Request.getInt(request, "idLocalidad");
        String idTarjetaAdicional = Util_Request.getString(request, "idTarjetaAdicional");
        Integer idGrupo = Util_Request.getInt(request, "idGrupo");
        try {
            respuesta = contabilidadBusiness.buscarRecibosTarjetaMastercard(fecha, idLocalidad, idTarjetaAdicional, idGrupo);//le paso 0 para que traiga todos menos american y diners, 1 american, 2 diners

        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("NO SE ENCONTRARON RECIBOS PARA LA FECHA INDICADA");
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "guardarMontoTarjetaAdicional.htm")
    public @ResponseBody
    String guardarMontoTarjetaAdicional(ModelMap modelo, HttpServletRequest request) throws ParseException {
        TO_Respuesta respuesta = new TO_Respuesta();
        String fecha = Util_Request.getString(request, "fecha");
        Long idLocalidad = Util_Request.getLong(request, "idLocalidad");
        String localidad = Util_Request.getString(request, "localidad");
        Long idTipoPago = Util_Request.getLong(request, "idTipoPago");
        String tarjeta = Util_Request.getString(request, "tarjeta");
        BigDecimal monto = BigDecimal.valueOf(Util_Request.getDouble(request, "monto"));
        String numeroOperacion = Util_Request.getString(request, "numeroOperacion");
        String fechaAbono = Util_Request.getString(request, "fechaAbono");
        Long idBanco = Util_Request.getLong(request, "idBanco");
        String numeroCuentaCorriente = Util_Request.getString(request, "numeroCuentaCorriente");
        BigDecimal importeBruto = BigDecimal.valueOf(Util_Request.getDouble(request, "importeBruto"));
        BigDecimal importeNeto = BigDecimal.valueOf(Util_Request.getDouble(request, "importeNeto"));
        BigDecimal importeComision = BigDecimal.valueOf(Util_Request.getDouble(request, "importeComision"));
        BigDecimal importeIGV = BigDecimal.valueOf(Util_Request.getDouble(request, "importeIGV"));
        BigDecimal importePortes = BigDecimal.valueOf(Util_Request.getDouble(request, "importePortes"));
        String observaciones = Util_Request.getString(request, "observaciones");
        Integer cantidadDeOperaciones = Util_Request.getInt(request, "cantidadDeOperaciones");
        String idTarjetaAdicional = Util_Request.getString(request, "idTarjetaAdicional");
        String parametrosTarjeta = Util_Request.getString(request, "parametrosTarjeta");
        String parametrosAdicional = Util_Request.getString(request, "parametrosAdicional");
        Integer idGrupo = Util_Request.getInt(request, "idGrupo");
        Parametro parametroTarjetaAdicional = Parametro.getTarjetaAdicional(idTarjetaAdicional);

        TbDepositosComercialesVouchersTarjetas tbDCVTPrincipal;
        TbDepositosComercialesVouchersTarjetas tbDCVTAdicional;

        try {
            tbDCVTAdicional = contabilidadDAO.buscarDepositosComercialesVouchersTarjetas_adicional(fecha, idLocalidad, idTipoPago, idTarjetaAdicional, idGrupo);
            tbDCVTPrincipal = contabilidadDAO.buscarDepositosComercialesVouchersTarjetas(fecha, idLocalidad, idTipoPago, idGrupo);//buscamos el idcorrDeposito  de mastercard
            if (tbDCVTAdicional != null) { //actualizamos
                tbDCVTAdicional.setMontoTarjetaSisgeco(monto);
                tbDCVTAdicional.setNumeroOperacion(numeroOperacion);
                tbDCVTAdicional.setFechaAbono((new Fecha(fechaAbono).getDate()));
                tbDCVTAdicional.setIdCorrBancoEmpresa(idBanco);
                tbDCVTAdicional.setNumeroCuentaCorrienteDeposito(numeroCuentaCorriente);
                tbDCVTAdicional.setImporteBrutoDeposito(importeBruto);
                tbDCVTAdicional.setImporteNetoDeposito(importeNeto);
                tbDCVTAdicional.setImporteComisionDeposito(importeComision);
                tbDCVTAdicional.setImporteIgvDeposito(importeIGV);
                tbDCVTAdicional.setImportePortesDeposito(importePortes);
                tbDCVTAdicional.setObservaciones(observaciones);
                tbDCVTAdicional.setCantidadDeOperaciones(cantidadDeOperaciones);
                tbDCVTAdicional.setIdTarjetaAdicionalT(idTarjetaAdicional);
                tbDCVTAdicional.setIdGrupoRecaudadorT(idGrupo);
            } else {
                tbDCVTAdicional = new TbDepositosComercialesVouchersTarjetas();
                tbDCVTAdicional.setFecha((new Fecha(fecha)).getDate());
                tbDCVTAdicional.setIdCorrLocalidad(idLocalidad);
                tbDCVTAdicional.setIdCorrTipoPagoRecibo(idTipoPago);
                tbDCVTAdicional.setTarjeta(tarjeta);
                tbDCVTAdicional.setMontoTarjetaSisgeco(monto);
                tbDCVTAdicional.setNumeroOperacion(numeroOperacion);
                tbDCVTAdicional.setFechaAbono((new Fecha(fechaAbono).getDate()));
                tbDCVTAdicional.setIdCorrBancoEmpresa(idBanco);
                tbDCVTAdicional.setNumeroCuentaCorrienteDeposito(numeroCuentaCorriente);
                tbDCVTAdicional.setImporteBrutoDeposito(importeBruto);
                tbDCVTAdicional.setImporteNetoDeposito(importeNeto);
                tbDCVTAdicional.setImporteComisionDeposito(importeComision);
                tbDCVTAdicional.setImporteIgvDeposito(importeIGV);
                tbDCVTAdicional.setImportePortesDeposito(importePortes);
                tbDCVTAdicional.setObservaciones(observaciones);
                tbDCVTAdicional.setCantidadDeOperaciones(cantidadDeOperaciones);
                tbDCVTAdicional.setIdTarjetaAdicionalT(idTarjetaAdicional);
                tbDCVTAdicional.setIdGrupoRecaudadorT(idGrupo);
            }
            respuesta = contabilidadBusiness.guardarMontoTarjetaAdicional(tbDCVTAdicional, parametrosTarjeta, parametrosAdicional, tbDCVTPrincipal.getIdCorrDepositosComercialesVoucherTarjetas());
            if (respuesta.getId() == TO_Respuesta.EXITO) {
                respuesta.setMensaje("Montos Guardados Correctamente [ Fecha = " + fecha + " , Localidad = " + localidad + " , Tipo de pago = " + (parametroTarjetaAdicional != null ? parametroTarjetaAdicional.getDescripcion() : "Tarjeta adicional " + idTarjetaAdicional) + " ]");
            }

        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("ERROR AL GUARDAR MONTOS");
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarDepositoComercialVouchersTarjetaAdicional.htm")
    public @ResponseBody
    String buscarDepositoComercialVouchersTarjetaAdicional(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        JSONObject jsono = new JSONObject();
        String fecha = Util_Request.getString(request, "fecha");
        Integer idLocalidad = Util_Request.getInt(request, "idLocalidad");
        String idTarjetaAdicional = Util_Request.getString(request, "idTarjetaAdicional");
        TbDepositosComercialesVouchersTarjetas tbDepositosComercialesVouchersTarjetas = null;
        Parametro param = Parametro.getTarjetaAdicional(idTarjetaAdicional);
        Integer idGrupo = Util_Request.getInt(request, "idGrupo");
        Long idTipoTarjeta = Util_Request.getLong(request,"idTipoTarjeta");
        try {
            tbDepositosComercialesVouchersTarjetas = contabilidadDAO.buscarDepositosComercialesVouchersTarjetas_adicional(fecha, new Long(idLocalidad), idTipoTarjeta, idTarjetaAdicional, idGrupo);//
            if (tbDepositosComercialesVouchersTarjetas != null) {
                jsono.put("idCorrDCVT", tbDepositosComercialesVouchersTarjetas.getIdCorrDepositosComercialesVoucherTarjetas());
                jsono.put("fecha", new SimpleDateFormat("dd/MM/yyyy").format(tbDepositosComercialesVouchersTarjetas.getFecha()));
                jsono.put("idLocalidad", tbDepositosComercialesVouchersTarjetas.getIdCorrLocalidad());
                jsono.put("idTipoPago", tbDepositosComercialesVouchersTarjetas.getIdCorrTipoPagoRecibo());
                jsono.put("tipoPago", tbDepositosComercialesVouchersTarjetas.getTarjeta());
                jsono.put("monto", tbDepositosComercialesVouchersTarjetas.getMontoTarjetaSisgeco());
                jsono.put("numeroOperacion", tbDepositosComercialesVouchersTarjetas.getNumeroOperacion());
                jsono.put("fechaAbono", new SimpleDateFormat("dd/MM/yyyy").format(tbDepositosComercialesVouchersTarjetas.getFechaAbono()));
                jsono.put("idEmpresa", tbDepositosComercialesVouchersTarjetas.getIdCorrBancoEmpresa());
                jsono.put("cuentaCorriente", tbDepositosComercialesVouchersTarjetas.getNumeroCuentaCorrienteDeposito());
                jsono.put("importeBruto", tbDepositosComercialesVouchersTarjetas.getImporteBrutoDeposito());
                jsono.put("importeNeto", tbDepositosComercialesVouchersTarjetas.getImporteNetoDeposito());
                jsono.put("importeComision", tbDepositosComercialesVouchersTarjetas.getImporteComisionDeposito());
                jsono.put("importeIGV", tbDepositosComercialesVouchersTarjetas.getImporteIgvDeposito());
                jsono.put("importePortes", tbDepositosComercialesVouchersTarjetas.getImportePortesDeposito());
                jsono.put("observaciones", tbDepositosComercialesVouchersTarjetas.getObservaciones());
                jsono.put("idUsuarioRegistro", tbDepositosComercialesVouchersTarjetas.getIdUsuarioRegistro());
                jsono.put("nombresUsuarioRegistro", tbDepositosComercialesVouchersTarjetas.getNombresUsuarioRegistro());
                jsono.put("fechaRegistro", new SimpleDateFormat("dd/MM/yyyy").format(tbDepositosComercialesVouchersTarjetas.getFechaRegistro()));
                jsono.put("cantidadOperaciones", tbDepositosComercialesVouchersTarjetas.getCantidadDeOperaciones());
                jsono.put("idTarjetaAdicional", ((tbDepositosComercialesVouchersTarjetas.getIdTarjetaAdicionalT() == null) ? "" : (tbDepositosComercialesVouchersTarjetas.getIdTarjetaAdicionalT())));
                jsono.put("idGrupo",tbDepositosComercialesVouchersTarjetas.getIdGrupoRecaudadorT());
                respuesta.setData(jsono.toString());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE ENCONTRÓ MONTOS DE TARJETA ADICIONAL");
            } else {
                respuesta.setData("");
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("No se encontraron montos de tarjeta " + param.getDescripcion());
            }

        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("NO SE ENCONTRARON MONTOS PARA LA FECHA INDICADA");
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "buscarRecibosVisanet.htm")
    public @ResponseBody
    String buscarRecibosVisanet(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();

        String fecha = Util_Request.getString(request, "fecha");
        Integer idLocalidad = Util_Request.getInt(request, "idLocalidad");
        try {
            respuesta = contabilidadBusiness.buscarRecibosVisanet(fecha, idLocalidad);//le paso idTarjetaAdicional null o '' para devuelva todos menos visanet noche; y 5 para que devuelva los de visanet noche

        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("NO SE ENCONTRARON RECIBOS PARA LA FECHA INDICADA");
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "buscarRecibosRedDigital.htm")
    public @ResponseBody
    String buscarRecibosRedDigital(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();

        String fecha = Util_Request.getString(request, "fecha");
        Integer idLocalidad = Util_Request.getInt(request, "idLocalidad");
        try {
            respuesta = contabilidadBusiness.buscarRecibosRedDigital(fecha, idLocalidad);

        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("NO SE ENCONTRARON RECIBOS PARA LA FECHA INDICADA");
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarRecibosScotiabank.htm")
    public @ResponseBody
    String buscarRecibosScotiabank(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();

        String fecha = Util_Request.getString(request, "fecha");
        Integer idLocalidad = Util_Request.getInt(request, "idLocalidad");
        try {
            respuesta = contabilidadBusiness.buscarRecibosScotiabank(fecha, idLocalidad);

        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("NO SE ENCONTRARON RECIBOS PARA LA FECHA INDICADA");
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    private static Logger verlog = LoggerFactory.getLogger(ControladorContabilidad.class);
}
