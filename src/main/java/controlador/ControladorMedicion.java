/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import catastro.delegate.DelegateCatastro;
import comercial.entity.TbCicloMedicion;
import comercial.entity.TbCicloMedicionPK;
import comercial.entity.TbCicloPK;
import comercial.entity.TbCliente;
import comercial.entity.TbCronogramaFacturacion;
import comercial.entity.TbCronogramaFacturacionPK;
import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbFileExcelPadronLecturas;
import comercial.entity.TbHistoricoLecturas;
import comercial.entity.TbNotificacionInspeccion;
import comercial.entity.TbParametrosCriticasDefault;
import comercial.entity.TbParametrosCriticasDefaultPK;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPeriodoEstadoDistrito;
import comercial.entity.TbPeriodoPK;
import comercial.entity.TbPresionContinuidad;
import comercial.entity.TbRutaAvanceMedicion;
import comercial.entity.TbRutaLectura;
import comercial.entity.TbRutaReparto;
import comercial.entity.TbSectorComercial;
import comercial.entity.TbSecuenciaLectura;
import comercial.entity.TbSecuenciaLecturaPK;
import comercial.entity.TbSuministro;
import comercial.helper.Parametro;
import comercial.sesion.upload.ArchivosAvanceLecturas;
import controlador.remoting.ControladorSOA;
import controlmedidores.delegate.GestionDelegate;
import exceptions.ExceptionAdministrarPadronLecturas;
import exceptions.ExceptionComercial;
import facturacion.delegate.DelegateFacturacion;
import helper.Fecha;
import helper.Funciones;
import helper.JSON_Util;
import helper.SubirFicheroAvanceLecturas;
import helper.Util_Request;
import helper.Utiles_Convert_Entidad_TO;
import helper.Utiles_Varios;
import helperWeb.HelperCadenas;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.xml.bind.DatatypeConverter;
import jxl.SheetSettings;
import jxl.Workbook;
import jxl.format.Alignment;
import jxl.format.Border;
import jxl.format.BorderLineStyle;
import jxl.format.Colour;
import jxl.format.PageOrientation;
import jxl.format.PaperSize;
import jxl.format.VerticalAlignment;
import jxl.write.Label;
import jxl.write.Number;
import jxl.write.WritableCellFormat;
import jxl.write.WritableFont;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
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
import net.sf.json.JsonConfig;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellValue;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.ServletRequestBindingException;
import org.springframework.web.bind.ServletRequestUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import pojo.DataHistoricoConsumoAtipico;
import pojo.DataInformeConsumoAtipico;
import pojo.DataInspeccionConsumoAtipico;
import pojo.DataInspeccionExternaConsumoAtipico;
import pojo.DataInspeccionInternaConsumoAtipico;
import pojo.DataSuministrosZonaCmr;
import pojo.DatosSuministroAsignarVolumen;
import pojo.SuministroSecuenciaRutasLecturas;
import pojo.entity.TableBeanBinding_Excel_Suministros;
import pojo.entity.TableBeanBinding_HistoricoLecturasCriticas;
import pojo.entity.TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura;
import pojo.entity.TableBeanBinding_Padron_Suministros_Toma_Lectura;
import pojo.entity.TableBeanBinding_SecuenciaLectura;
import pojo.entity.TableBeanBinding_SuministroNoHanSubidoLectura;
import pojo.entity.TableBeanBinding_SuministrosSinMedidoresCateNoDomestica;
import pojo.entity.me_TableBeanBinding_CicloMedicionAbiertos;
import pojo.entity.me_TableBeanBinding_ConsultarConsumos;
import pojo.entity.me_TableBeanBinding_DataLecturaAnteriorParaCriticar;
import pojo.entity.me_TableBeanBinding_DataPadronLecturasWS;
import pojo.entity.me_TableBeanBinding_EmitirCriticasPadronLecturas;
import pojo.entity.me_TableBeanBinding_EmitirPadronLecturas;
import pojo.entity.me_TableBeanBinding_EmitirRutasPadronLecturas;
import pojo.entity.me_TableBeanBinding_PadronLecturas;
import pojo.entity.me_TableBeanBinding_PrevioRutasPadronLecturas;
import pojo.entity.me_TableBeanBinding_Rutas_Lectura;
import pojo.entity.me_TableBeanBinding_Rutas_para_Criticar;
import pojo.entity.me_TableBeanBinding_SuministrosConsumos_Ruta;
import pojo.entity.me_TableBeanBinding_SuministrosSinSecuenciaLect;
import pojo.entity.me_TableBeanBinding_SuministrosSinSecuenciaReparto;
import pojo.entity.me_TableBeanBinding_notificaciones_consumos_altos;
import seguridad.servicios.ServicioUsuario;
import servicio.ProcesosComerciales;
import servicio.ServicioListas;
import servicio.ServicioSubirFicheros;
import to.TO_CategoriasACriticar;
import to.TO_HistoricoLecturas;
import to.TO_HistoricoLecturasSuministro;
import to.TO_LecturaSuministro;
import to.TO_ObjetoTipo;
import to.TO_PromedioSuministro;
import to.TO_Respuesta;
import to.TO_SuministroHeader;
import to.TableBeanBindingFileExcelCriticas;

@Controller
@RequestMapping("/seguridadComercial")
public class ControladorMedicion {

    private DelegateMedicion delegateMedicion;
    private ServicioListas servicioListas;
    private DelegateCatastro delegateCatastro;
    private GestionDelegate delegateCM;
    private String directorio_tmp;
    private DelegateFacturacion delegateFacturacion;
    private ProcesosComerciales procesosComerciales;
    @Autowired
    private ServicioUsuario servicioUsuario;

    public DelegateFacturacion getDelegateFacturacion() {
        return delegateFacturacion;
    }

    public ProcesosComerciales getProcesosComerciales() {
        return procesosComerciales;
    }

    @Autowired
    public void setProcesosComerciales(@Lazy ProcesosComerciales procesosComerciales) {
        this.procesosComerciales = procesosComerciales;
    }

    @Autowired
    public void setDelegateFacturacion(@Lazy DelegateFacturacion delegateFacturacion) {
        this.delegateFacturacion = delegateFacturacion;
    }

    public DelegateMedicion getDelegateMedicion() {
        return delegateMedicion;
    }

    @Autowired
    public void setDelegateMedicion(@Lazy DelegateMedicion delegateMedicion) {
        this.delegateMedicion = delegateMedicion;
    }

    public GestionDelegate getDelegateCM() {

        return delegateCM;
    }

    @Autowired
    public void setDelegateCM(@Lazy GestionDelegate delegateCM) {
        this.delegateCM = delegateCM;
    }

    public DelegateCatastro getDelegateCatastro() {
        return delegateCatastro;
    }

    @Autowired
    public void setDelegateCatastro(@Lazy DelegateCatastro delegateCatastro) {
        this.delegateCatastro = delegateCatastro;
    }

    public ServicioListas getServicioListas() {
        return servicioListas;
    }

    @Autowired
    public void setServicioListas(@Lazy ServicioListas servicioListas) {
        this.servicioListas = servicioListas;
    }

    public String getDirectorio_tmp() {
        return directorio_tmp;
    }

    public void setDirectorio_tmp(String directorio_tmp) {
        this.directorio_tmp = directorio_tmp;
    }

    @PostConstruct
    public void localizarControladorMedicion() {
        ControladorSOA.setMiControladorMedicion(this);
    }

    @RequestMapping(value = "obtenerSuministrosSinMedidoresCateNoDomestica.htm")
    public @ResponseBody
    String obtenerSuministrosSinMedidoresCateNoDomestica(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int id_ciclo = Util_Request.getInt(request, "idCiclo");
            List<TableBeanBinding_SuministrosSinMedidoresCateNoDomestica> list = delegateMedicion.getListaSuministroSinMedidorCateNoDomestica(idProvincia, idDistrito, id_ciclo);
            if (list != null && !list.isEmpty()) {
                JSONArray jsonArray = new JSONArray();
                for (TableBeanBinding_SuministrosSinMedidoresCateNoDomestica noDomestica : list) {
                    JSONObject jsono = new JSONObject();
                    jsono.put("num_inscr", noDomestica.getNumInscripcion());
                    jsono.put("num_grupo", noDomestica.getNumGrupo() != null ? noDomestica.getNumGrupo() : "");
                    jsono.put("cod_cat", noDomestica.getCodiCatastral());
                    jsono.put("dir", HelperCadenas.convierteComillasQuotHtml(noDomestica.getDireccion()));
                    jsono.put("nom_cli", noDomestica.getNombreClien());
                    jsonArray.add(jsono);
                }
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(jsonArray).toString());
                respuesta.setMensaje("N&Uacute;MERO DE SUMINISTROS ENCONTRADOS: " + jsonArray.size());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE OBTUVO RESULTADOS EN LA B&Uacute;SQUEDA");
            }
        } catch (ServletRequestBindingException srbe) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N :" + srbe.toString());
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "obtenerPrevioRutasPadronLecturas.htm")
    public @ResponseBody
    String obtenerPrevioRutasPadronLecturas(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idCiclo = Util_Request.getInt(request, "idCiclo");
            int mes = Util_Request.getInt(request, "mes");
            int anio = Util_Request.getInt(request, "anio");
            List<me_TableBeanBinding_PrevioRutasPadronLecturas> list = null;
            Long cantidadSumiConMedidor;
            boolean hayCicloMedicion = false;

            TbPeriodo tbPeriodoActual = delegateMedicion.obtenerPeriodoActual();
            int periodoActualEnMeses = tbPeriodoActual.getTbPeriodoPK().getIdPeriodoAnio() * 12 + tbPeriodoActual.getTbPeriodoPK().getIdPeriodoMes();
            int periodoGenerarPadronEnMeses = anio * 12 + mes;
            int diffEntrePeriodos = periodoGenerarPadronEnMeses - periodoActualEnMeses;
            if (diffEntrePeriodos != 1) {
                throw new ExceptionComercial("NO SE PUEDE GENERAR PREVIO DE PADRÓN DE LECTURAS DEL PERIODO " + String.format("%02d", mes) + "/" + anio + ". YA QUE EL PERIODO ACTUAL ES " + String.format("%02d", tbPeriodoActual.getTbPeriodoPK().getIdPeriodoMes()) + "/" + tbPeriodoActual.getTbPeriodoPK().getIdPeriodoAnio());
            }
            TbPeriodo periodo = delegateMedicion.buscarPeriodo(new TbPeriodoPK(anio, mes));
            if (periodo != null) {
                if (!periodo.getFlagCerrado()) {
                    TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, idProvincia, idDistrito, idCiclo));
                    if (cronogramaFacturacion != null) {
                        Fecha ahora = new Fecha();
                        int diaInicioCicloFacturacion = new Fecha(cronogramaFacturacion.getFechaInicioCiclo()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaInicioCiclo()).getDiaAnio();
                        int diaFinCicloFacturacion = new Fecha(cronogramaFacturacion.getFechaFinCiclo()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaFinCiclo()).getDiaAnio();
                        int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
                        if (dia_actual >= diaInicioCicloFacturacion && dia_actual <= diaFinCicloFacturacion) {
                            int diaInicioTomaLecturas = new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getDiaAnio();
                            if (dia_actual <= diaInicioTomaLecturas) {
                                hayCicloMedicion = delegateMedicion.hayCicloMedicionActual(anio, mes, idProvincia, idDistrito, idCiclo);
                                if (!hayCicloMedicion) {
                                    list = delegateMedicion.generarPrevioRutasPadronLecturas(idProvincia, idDistrito, idCiclo, -1);
                                    cantidadSumiConMedidor = delegateMedicion.getCantidadSuministrosConMedidor(idProvincia, idDistrito, idCiclo);
                                    if (cantidadSumiConMedidor != null && cantidadSumiConMedidor > 0) {
                                        if (list.size() > 0) {
                                            respuesta.setId(TO_Respuesta.EXITO);
                                            respuesta.setData(JSONSerializer.toJSON(list).toString());
                                        } else {
                                            respuesta.setId(TO_Respuesta.FRACASO);
                                            respuesta.setMensaje("NO HAY SECUENCIAS DE LECTURAS PARA SUMINISTROS EN PROVINCIA-DISTRITO-CICLO SELECCIONADOS ");
                                        }
                                    } else {
                                        respuesta.setId(TO_Respuesta.FRACASO);
                                        respuesta.setMensaje("NO HAY SUMINISTROS CON MEDIDOR INSTALADO EN PROVINCIA-DISTRITO-CICLO SELECCIONADOS ");
                                    }
                                } else {
                                    respuesta.setId(TO_Respuesta.FRACASO);
                                    respuesta.setMensaje("EL PADR&Oacute;N DE LECTURAS PARA ESTE PERIODO-DISTRITO-CICLO. YA HA SIDO GENERADO");
                                }
                            } else {
                                respuesta.setId(TO_Respuesta.FRACASO);
                                respuesta.setMensaje("NO PUEDE GENERAR PADR&Oacute;N DE LECTURAS PARA ESTE PERIODO-DISTRITO-CICLO. DEBE GENERARSE ANTES DE LA FECHA DE INICIO DE TOMA DE LECTURAS: " + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getFecha());
                            }
                        } else {
                            if (dia_actual < diaInicioCicloFacturacion) {
                                respuesta.setId(TO_Respuesta.FRACASO);
                                respuesta.setMensaje("NO PUEDE GENERAR PADR&Oacute;N DE LECTURAS PARA ESTE PERIODO-DISTRITO-CICLO. DEBE GENERARSE DESPUES DE LA FECHA DE INICIO DE CICLO: " + new Fecha(cronogramaFacturacion.getFechaInicioCiclo()).getFecha());
                            } else if (dia_actual > diaFinCicloFacturacion) {
                                respuesta.setId(TO_Respuesta.FRACASO);
                                respuesta.setMensaje("NO PUEDE GENERAR PADR&Oacute;N DE LECTURAS PARA ESTE PERIODO-DISTRITO-CICLO. DEBE GENERARSE ANTES DE LA FECHA DE FIN DE CICLO: " + new Fecha(cronogramaFacturacion.getFechaFinCiclo()).getFecha());
                            }
                        }
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("EL CRONOGRAMA PARA ESTE CICLO NO HA SIDO ESTABLECIDO");
                    }

                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("EL PERIODO YA HA SIDO CERRADO");
                }

            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO EXISTE PROGRAMACION DE CRONOGRAMA PARA ESTE PERIODO");
            }
        } catch (ServletRequestBindingException srbe) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N :" + srbe.toString());
        } catch (ExceptionComercial e) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(e.toString());
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "obtenerRutas_EmisionPadronLecturas.htm")
    public @ResponseBody
    String obtenerRutas_EmisionPadronLecturas(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idCiclo = Util_Request.getInt(request, "idCiclo");
            String periodo = Fecha.getPeriodoActual();
            int periodoMes = Integer.parseInt(periodo.substring(0, 2));
            int periodoAnio = Integer.parseInt(periodo.substring(2, periodo.length()));
            List<me_TableBeanBinding_EmitirRutasPadronLecturas> list = delegateMedicion.obtenerRutas_EmisionPadronLecturas(periodoAnio, periodoMes, idProvincia, idDistrito, idCiclo);
            if (list.size() > 0) {
                JSONArray jsonArray = new JSONArray();
                for (me_TableBeanBinding_EmitirRutasPadronLecturas ruta : list) {
                    JSONObject jsono = new JSONObject();
                    jsono.put("id", ruta.getId_ruta_lectura());
                    jsono.put("descripcion", ruta.getDescripcion());
                    jsono.put("id_grupo", ruta.getId_grupo());
                    jsono.put("id_sector", ruta.getId_sector());
                    jsono.put("num_ruta_antes", ruta.getNum_ruta_antes());
                    jsono.put("cant_suministros", ruta.getCantSumiLeidos());

                    jsono.put("emitir", "NO");

                    jsonArray.add(jsono);
                }
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(jsonArray).toString());
                respuesta.setMensaje("N&Uacute;MERO DE RUTAS ENCONTRADAS:" + jsonArray.size());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO HAY RUTAS ASIGNADAS AL CICLO O CICLO NO ENCONTRADO");
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "obtenerPrevioSuministrosPadronLecturas.htm")
    public @ResponseBody
    String obtenerPrevioSuministrosPadronLecturas(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idCiclo = Util_Request.getInt(request, "idCiclo");
            int idRuta = Util_Request.getInt(request, "idRuta");

            List<me_TableBeanBinding_PadronLecturas> list = delegateMedicion.generarPrevioPadronLecturas(idProvincia, idDistrito, idCiclo, idRuta);
            if (list.size() > 0) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(list).toString());
                respuesta.setMensaje("N&Uacute;MERO DE SUMINISTROS EN PREVIO PADR&Oacute;N DE LECTURAS: " + list.size());

            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO HAY SUMINISTROS EN PREVIO PADR&Oacute;N DE LECTURAS");
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "generarPadronLecturas.htm")
    public @ResponseBody
    String generarPadronLecturas(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idCiclo = Util_Request.getInt(request, "idCiclo");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            TbPeriodo tbPeriodoActual = delegateMedicion.obtenerPeriodoActual();
            int periodoActualEnMeses = tbPeriodoActual.getTbPeriodoPK().getIdPeriodoAnio() * 12 + tbPeriodoActual.getTbPeriodoPK().getIdPeriodoMes();
            int periodoGenerarPadronEnMeses = anio * 12 + mes;
            int diffEntrePeriodos = periodoGenerarPadronEnMeses - periodoActualEnMeses;
            if (diffEntrePeriodos != 1) {
                throw new ExceptionComercial("NO SE PUEDE GENERAR PADRÓN DE LECTURAS DEL PERIODO " + String.format("%02d", mes) + "/" + anio + ". YA QUE EL PERIODO ACTUAL ES " + String.format("%02d", tbPeriodoActual.getTbPeriodoPK().getIdPeriodoMes()) + "/" + tbPeriodoActual.getTbPeriodoPK().getIdPeriodoAnio());
            }
            String msg = delegateMedicion.generarPadronLecturasByStoredProcedure(anio, mes, idProvincia, idDistrito, idCiclo);
            if (msg.indexOf("EXITO") == -1) {
                respuesta.setId(TO_Respuesta.FRACASO);
            } else {
                respuesta.setId(TO_Respuesta.EXITO);
            }
            respuesta.setMensaje(msg.toUpperCase());
        } catch (ServletRequestBindingException srbe) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N :" + srbe.toString());
        } catch (ExceptionComercial e) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(e.toString());
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarSuministros_SinSecuenciaLectura.htm")
    public @ResponseBody
    String buscarSuministros_SinSecuenciaLectura(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idCiclo = Util_Request.getInt(request, "idCiclo");

            List<me_TableBeanBinding_SuministrosSinSecuenciaLect> list = delegateMedicion.buscarSuministros_SinSecuenciaLectura(idProvincia, idDistrito, idCiclo);
            if (list.size() > 0) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(list).toString());
                respuesta.setMensaje("N&Uacute;MERO DE SUMINISTROS SIN SECUENCIA DE LECTURA: " + list.size());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO EXISTEN SUMINISTROS SIN SECUENCIA EN ESTE CICLO");
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "obtenerCantidadSuministros_SinSecuenciaLectura.htm")
    public @ResponseBody
    String obtenerCantidadSuministros_SinSecuenciaLectura(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idCiclo = Util_Request.getInt(request, "idCiclo");

            Integer numSuministros = delegateMedicion.obtenerCantidadSuministros_SinSecuenciaLectura(idProvincia, idDistrito, idCiclo);
            if (numSuministros != null && numSuministros > 0) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE ENCONTR&Oacute;:  " + numSuministros + " SUMINISTROS SIN SECUENCIA DE LECTURA");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("");
            }
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "obtenerCantidadSuministros_SinSecuenciaReparto.htm")
    public @ResponseBody
    String obtenerCantidadSuministros_SinSecuenciaReparto(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idCiclo = Util_Request.getInt(request, "idCiclo");

            Integer numSuministros = delegateMedicion.obtenerCantidadSuministros_SinSecuenciaReparto(idProvincia, idDistrito, idCiclo);
            if (numSuministros != null && numSuministros > 0) {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("SE ENCONTR&Oacute;:  " + numSuministros + " SUMINISTRO(S) SIN SECUENCIA DE REPARTO");
            } else {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("");
            }
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscar_Rutas_paraCriticar.htm")
    public @ResponseBody
    String buscar_Rutas_paraCriticar(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idCiclo = Util_Request.getInt(request, "idCiclo");
            int idSector = Util_Request.getInt(request, "idSector");
            TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, idProvincia, idDistrito, idCiclo));
            if (cronogramaFacturacion != null) {
                Fecha ahora = new Fecha();
                int diaInicioTomaLecturas = new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getDiaAnio();
                int diaFinTomaLecturas = new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getDiaAnio();
                int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
                if (dia_actual >= diaInicioTomaLecturas && dia_actual <= diaFinTomaLecturas) {
                    TbCicloMedicion tbCicloMedicion = delegateMedicion.buscarTbCicloMedicion(anio, mes, idProvincia, idDistrito, idCiclo);
                    if (tbCicloMedicion != null) {
                        if (tbCicloMedicion.getFlagCierre()) {
                            rpta.setId(TO_Respuesta.FRACASO);
                            rpta.setMensaje("CICLO DE MEDICI&Oacute;N CERRADO ");
                        } else {
                            List<me_TableBeanBinding_Rutas_para_Criticar> lista = delegateMedicion.buscarRutas_para_Criticar(anio, mes, idProvincia, idDistrito, idCiclo, idSector);
                            TbCicloMedicion cicloMedicion = delegateCatastro.buscarTbCicloMedicion(new TbCicloMedicionPK(anio, mes, idProvincia, idDistrito, idCiclo));

                            if (lista.size() > 0) {
                                rpta.setId(TO_Respuesta.EXITO);
                                rpta.setMensaje(lista.size() + " RUTAS ENCONTRADAS");
                                JSONObject obj = new JSONObject();
                                obj.put("porc_D", cicloMedicion.getPorcCritDomestica());
                                obj.put("porc_D2", cicloMedicion.getPorcCritDomestica2());
                                obj.put("porc_C", cicloMedicion.getPorcCritComercial());
                                obj.put("porc_I", cicloMedicion.getPorcCritIndustrial());
                                obj.put("porc_E", cicloMedicion.getPorcCritEstatal());
                                obj.put("porc_S", cicloMedicion.getPorcCritSocial());
                                obj.put("data", JSONSerializer.toJSON(lista).toString());
                                obj.put("flag_ciclo_cerrado", cicloMedicion.getFlagCierre());
                                if (cicloMedicion.getPorcCritDomestica() == null || cicloMedicion.getPorcCritComercial() == null || cicloMedicion.getPorcCritDomestica2() == null || cicloMedicion.getPorcCritEstatal() == null || cicloMedicion.getPorcCritIndustrial() == null || cicloMedicion.getPorcCritSocial() == null) {
                                    obj.put("boo_aux", "COMPLETE LOS PORCENTAJES DE ARRIBA Y POR DEBAJO DEL PROMEDIO");

                                }

                                rpta.setData(obj.toString());
                            } else {
                                rpta.setId(TO_Respuesta.FRACASO);
                                rpta.setMensaje("NO SE ENCONTRARON RUTAS PARA CRITICAR ");
                            }
                        }
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO SE ENCONTR&Oacute; CICLO MEDICI&Oacute;N ");
                    }
                } else {
                    if (dia_actual < diaInicioTomaLecturas) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO PUEDE CRITICAR LECTURAS PARA ESTE PERIODO-DISTRITO-CICLO. DEBE CRITICARSE DESDE LA FECHA DE INICIO DE TOMA DE LECTURAS: " + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getFecha());
                    } else if (dia_actual > diaFinTomaLecturas) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO PUEDE CRITICAR LECTURAS PARA ESTE PERIODO-DISTRITO-CICLO. DEBE CRITICARSE ANTES DE LA FECHA DE FIN DE TOMA DE LECTURAS: " + new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getFecha());
                    }
                }
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("EL CRONOGRAMA PARA ESTE CICLO NO HA SIDO ESTABLECIDO");
            }

        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscar_ConsumosSuministros_Ruta.htm")
    public @ResponseBody
    String buscar_ConsumosSuministros_Ruta(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idCiclo = Util_Request.getInt(request, "idCiclo");
            int idSector = Util_Request.getInt(request, "idSector");
            int numRuta = Util_Request.getInt(request, "numRuta");
            List<me_TableBeanBinding_SuministrosConsumos_Ruta> lista = delegateMedicion.obtenerConsumosSuministros_Ruta(idProvincia, idDistrito, idSector, idCiclo, anio, mes, numRuta);
            if (lista != null && !lista.isEmpty()) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje(lista.size() + " SUMINISTROS  ENCONTRADOS");
                rpta.setData(JSONSerializer.toJSON(lista).toString());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTRARON SUMINISTROS ");
            }

        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

//    @RequestMapping(value = "buscarPeriodoActual.htm")
//    public @ResponseBody
//    String obtenerPeriodoActualx(ModelMap modelo, HttpServletRequest request) {
//        TO_Respuesta rpta = new TO_Respuesta();
//        try {
//            TbPeriodo periodo = delegateMedicion.obtenerPeriodoActualx();
//            if (periodo != null) {
//                rpta.setId(TO_Respuesta.EXITO);
//                JSONObject obj = new JSONObject();
//                obj.put("mes", periodo.getTbPeriodoPK().getIdPeriodoMes());
//                obj.put("anio", periodo.getTbPeriodoPK().getIdPeriodoAnio());
//                rpta.setData(obj.toString());
//            } else {
//                rpta.setId(TO_Respuesta.FRACASO);
//                rpta.setMensaje("NO HAY ABIERTO UN PERIODO");
//            }
//        } catch (Exception e) {
//            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
//            rpta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
//
//        }
//        return JSONSerializer.toJSON(rpta).toString();
//    }
    @RequestMapping(value = "generarCriticas.htm")
    public @ResponseBody
    String generarCriticas(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idCiclo = Util_Request.getInt(request, "idCiclo");
            int idSector = Util_Request.getInt(request, "idSector");
            Boolean consumo_negativo = Util_Request.getBoolean(request, "flag_consumo_negativo");
            Boolean consumo_cero = Util_Request.getBoolean(request, "flag_consumo_cero");
            Boolean considerarLecturasConImpedimento = Util_Request.getBoolean(request, "flag_impedimentos");
            Integer diferenciaConsumo = Util_Request.getInt(request, "diferenciaConsumo");

            //int porcentaje = Util_Request.getInt(request, "porcentaje");
            //JSONObject arrayResponsables = (JSONArray.fromObject(request.getParameter("suministroCliente"))).getJSONObject(0);
            JSONArray arrayRutas = JSONArray.fromObject(request.getParameter("rutas"));
            JSONArray arrayObservaciones = JSONArray.fromObject(request.getParameter("observaciones"));
            List<Integer> lista_rutas = new ArrayList<Integer>(1);
            List<String> lista_observaciones = new ArrayList<String>(1);
            List<TO_CategoriasACriticar> lista_Catgoria_criticar = new ArrayList<TO_CategoriasACriticar>(1);

            if (Util_Request.getBoolean(request, "flag_porc_D1")) {
                lista_Catgoria_criticar.add(new TO_CategoriasACriticar(1, Util_Request.getInt(request, "porc_D1")));
            }
            if (Util_Request.getBoolean(request, "flag_porc_D2")) {
                lista_Catgoria_criticar.add(new TO_CategoriasACriticar(2, Util_Request.getInt(request, "porc_D2")));
            }
            if (Util_Request.getBoolean(request, "flag_porc_C")) {
                lista_Catgoria_criticar.add(new TO_CategoriasACriticar(3, Util_Request.getInt(request, "porc_C")));
            }
            if (Util_Request.getBoolean(request, "flag_porc_I")) {
                lista_Catgoria_criticar.add(new TO_CategoriasACriticar(4, Util_Request.getInt(request, "porc_I")));
            }
            if (Util_Request.getBoolean(request, "flag_porc_E")) {
                lista_Catgoria_criticar.add(new TO_CategoriasACriticar(5, Util_Request.getInt(request, "porc_E")));
            }
            if (Util_Request.getBoolean(request, "flag_porc_S")) {
                lista_Catgoria_criticar.add(new TO_CategoriasACriticar(6, Util_Request.getInt(request, "porc_S")));
            }

            for (int i = 0; i < arrayRutas.size(); i++) {
                JSONObject obj_ruta = arrayRutas.getJSONObject(i);
                lista_rutas.add(Integer.parseInt(obj_ruta.getString("num_ruta").trim()));
            }

            for (int i = 0; i < arrayObservaciones.size(); i++) {
                JSONObject obj_observ = arrayObservaciones.getJSONObject(i);
                lista_observaciones.add(obj_observ.getString("num_observ").trim());

            }

            List<TableBeanBinding_SuministroNoHanSubidoLectura> listaSuministroNoHanSubidoLectura = delegateMedicion.obtenerSuministroQueNoHanSubidoLecturaBySector(anio, mes, idProvincia, idDistrito, idCiclo, idSector);
            if (listaSuministroNoHanSubidoLectura != null && !listaSuministroNoHanSubidoLectura.isEmpty()) {
                throw new ExceptionComercial("SE ENCONTRÓ " + listaSuministroNoHanSubidoLectura.size() + " SUMINISTRO(S) QUE NO LE HAN SUBIDO LA(S) LECTURA(S)");
            }
            List<TbHistoricoLecturas> lista_Criticas = delegateMedicion.generarCritica_Ruta(anio, mes, idProvincia, idDistrito, idSector, idCiclo, lista_rutas, lista_Catgoria_criticar, lista_observaciones, consumo_cero, consumo_negativo, considerarLecturasConImpedimento, diferenciaConsumo);
            int cont_atipicas = 0;
            int cont_mayor_menor = 0;
            int cont_observacion = 0;
            int cont_aprobadas = 0;
            int cont_notificaciones = 0;
            int cont_dif_cero = 0;
            int cont_dif_neg = 0;
            int cont_dias_no_val = 0;

            for (TbHistoricoLecturas critica : lista_Criticas) {
                if (critica.getIdLecturaTipoCriticaT().equals(Parametro.IdTipoLecturaCriticaT_ATIPICA.getVal())) {
                    cont_atipicas++;
                }
                if (critica.getIdLecturaTipoCriticaT().equals(Parametro.IdTipoLecturaCriticaT_MAYOR_MENOR.getVal())) {
                    cont_mayor_menor++;
                }
                if (critica.getIdLecturaTipoCriticaT().equals(Parametro.IdTipoLecturaCriticaT_IMPEDIMENTO.getVal())) {
                    cont_observacion++;
                }
                if (critica.getIdLecturaTipoCriticaT().equals(Parametro.IdTipoLecturaCriticaT_DIFERENCIA_CERO.getVal())) {
                    cont_dif_cero++;
                }
                if (critica.getIdLecturaTipoCriticaT().equals(Parametro.IdTipoLecturaCriticaT_DIFERENCIA_NEGATIVA.getVal())) {
                    cont_dif_neg++;
                }
                if (critica.getIdLecturaTipoCriticaT().equals(Parametro.IdTipoLecturaCriticaT_DIAS_NO_VALIDOS.getVal())) {
                    cont_dias_no_val++;
                }
                if (critica.getIdLecturaTipoCriticaT().equals(Parametro.IdTipoLecturaCriticaT_APROBADA.getVal())) {
                    cont_aprobadas++;
                }
                if (critica.getIdLecturaTipoCriticaT().equals(Parametro.IdTipoLecturaCriticaT_NOTIFICACION.getVal())) {
                    cont_notificaciones++;
                }

            }
            if (lista_Criticas.size() > 0) {
                rpta.setId(TO_Respuesta.FRACASO);
                String cad = "SE ENCONTRARON  :  ";
                if (cont_atipicas > 0) {
                    cad = cad + "  &nbsp;&nbsp;<STRONG>" + cont_atipicas + "</STRONG> LECT ATIPICAS,";
                }
                if (cont_mayor_menor > 0) {
                    cad = cad + "  &nbsp;&nbsp;<STRONG>" + cont_mayor_menor + "</STRONG> LECT ARRIBA_ABAJO_PROMED,";
                }
                if (cont_notificaciones > 0) {
                    cad = cad + "  &nbsp;&nbsp;<STRONG>" + cont_notificaciones + "</STRONG> NOTIFICACIONES GENERADAS,";
                }
                if (cont_observacion > 0) {
                    cad = cad + "  &nbsp;&nbsp;<STRONG>" + cont_observacion + "</STRONG> OBSERVACIONES,";
                }
                if (cont_dif_cero > 0) {
                    cad = cad + "  &nbsp;&nbsp;<STRONG>" + cont_dif_cero + "</STRONG> CONSUMO IGUAL CERO,";
                }
                if (cont_dif_neg > 0) {
                    cad = cad + "  &nbsp;&nbsp;<STRONG>" + cont_dif_neg + "</STRONG> CONSUMO NEGATIVO,";
                }
                if (cont_dias_no_val > 0) {
                    cad = cad + "  &nbsp;&nbsp;<STRONG>" + cont_dias_no_val + "</STRONG> DIAS NO VALIDOS,";
                }
                rpta.setMensaje(cad);
            } else {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("NO SE ENCONTRARON LECTURAS CRITICADAS");
            }

        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }

        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "GenerarReporte_CriticaLecturas.htm")
    public @ResponseBody
    String GenerarReporte_CriticaLecturas(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {

        String cad = "";

        int id_provincia = Util_Request.getInt(req, "idProvincia");
        int id_distrito = Util_Request.getInt(req, "idDistrito");
        int id_sector = Util_Request.getInt(req, "idSector");
        int id_ciclo = Util_Request.getInt(req, "idCiclo");
        int anio = Util_Request.getInt(req, "anio");
        int mes = Util_Request.getInt(req, "mes");
        String tipo_archivo = req.getParameter("tipo_archivo");

        Map parametros = new HashMap();
        parametros.put("id_provincia", id_provincia);
        parametros.put("id_distrito", id_distrito);
        parametros.put("id_sector", id_sector);
        parametros.put("anio", anio);
        parametros.put("mes", mes);
        parametros.put("id_ciclo", id_ciclo);
        try {
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());

            if (tipo_archivo.equalsIgnoreCase("pdf")) {
                visualizarReporteWeb(tipo_archivo, parametros, "Rep_Me_Criticas_Lecturas_Sector", req, res, null, false);
            } else {
                String fileNameSinAtipicas = "";
                String fileNameSoloAtipicas = "";
                Date miDate = null;
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
                List<me_TableBeanBinding_EmitirCriticasPadronLecturas> listaSinAtipicas = null;
                List<me_TableBeanBinding_EmitirCriticasPadronLecturas> listaSoloAtipicas = null;
                if (id_sector > -1) {
                    miDate = Calendar.getInstance().getTime();
                    String miDirectorio = directorio_tmp + "padron.criticas.lecturas_sector_" + id_sector + "_" + sdf.format(miDate);
                    File miDir = new File(miDirectorio);
                    verlog.debug("Directorio creado: " + miDir.mkdir());
                    int numRutaLectura = 0; // TODAS LAS RUTAS
                    miDate = Calendar.getInstance().getTime();
                    fileNameSinAtipicas = miDirectorio + "/" + "padroncriticaslecturas_" + id_provincia + "_" + id_distrito + "_" + id_sector + "_" + numRutaLectura + "_" + sdf.format(miDate) + "_SIN_ATIPICAS.xls";
                    listaSinAtipicas = delegateMedicion.emitirCriticasPadronLecturas(anio, mes, id_provincia, id_distrito, numRutaLectura, id_ciclo, id_sector, Parametro.IdTipoListaCriticasLecturas_SIN_ATIPICAS.getInt());//PadronLecturas(id_provincia, id_distrito, anio, mes, id_sector, numRutaLectura, id_ciclo);
                    if (listaSinAtipicas != null && listaSinAtipicas.size() > 0) {
                        archivoExcelPadronCriticasLecturas(listaSinAtipicas, req, res, fileNameSinAtipicas, false);
                    }
                    fileNameSoloAtipicas = miDirectorio + "/" + "padroncriticaslecturas_" + id_provincia + "_" + id_distrito + "_" + id_sector + "_" + numRutaLectura + "_" + sdf.format(miDate) + "_SOLO_ATIPICAS.xls";
                    listaSoloAtipicas = delegateMedicion.emitirCriticasPadronLecturas(anio, mes, id_provincia, id_distrito, numRutaLectura, id_ciclo, id_sector, Parametro.IdTipoListaCriticasLecturas_SOLO_ATIPICAS.getInt());//PadronLecturas(id_provincia, id_distrito, anio, mes, id_sector, numRutaLectura, id_ciclo);
                    if (listaSoloAtipicas != null && listaSoloAtipicas.size() > 0) {
                        archivoExcelPadronCriticasLecturas(listaSoloAtipicas, req, res, fileNameSoloAtipicas, false);
                    }
                    //String comando = "tar -czvf " + miDir.getAbsolutePath() + ".tar.gz " + miDir.getAbsolutePath();
                    String comando = "tar -C " + directorio_tmp + " -czvf " + miDir.getAbsolutePath() + ".tar.gz " + miDir.getName();
                    Process process = Runtime.getRuntime().exec(comando);
                    process.waitFor();
                    archivoComprimidoDirectorioPadronLecturas(req, res, miDir.getAbsolutePath() + ".tar.gz");
                    eliminarPadronesLecturasTemporales(miDir);
                    verlog.debug("DIRECTORIO TEMPORAL ELIMINADO: " + miDir.delete());
                } else {
                    List<TbSectorComercial> listaSectoresComerciales = this.delegateCatastro.buscaSectoresComerciales(id_provincia, id_distrito);
                    if (listaSectoresComerciales != null) {
                        String miDirectorio = directorio_tmp + "padroncriticaslecturas_" + sdf.format(miDate);
                        File miDir = new File(miDirectorio);
                        verlog.debug("Directorio creado: " + miDir.mkdir());
                        for (TbSectorComercial tbSectorComercial : listaSectoresComerciales) {
                            int idSectorComercial = tbSectorComercial.getTbSectorComercialPK().getIdSectorComercial();
                            int numRutaLectura = 0; // TODAS LAS RUTAS
                            miDate = Calendar.getInstance().getTime();
                            fileNameSinAtipicas = miDirectorio + "/" + "padroncriticaslecturas_" + id_provincia + "_" + id_distrito + "_" + idSectorComercial + "_" + numRutaLectura + "_" + sdf.format(miDate) + "_SIN_ATIPICAS.xls";
                            listaSinAtipicas = delegateMedicion.emitirCriticasPadronLecturas(anio, mes, id_provincia, id_distrito, numRutaLectura, id_ciclo, idSectorComercial, Parametro.IdTipoListaCriticasLecturas_SIN_ATIPICAS.getInt());//emitirPadronLecturas(id_provincia, id_distrito, anio, mes, idSectorComercial, numRutaLectura, id_ciclo);
                            if (listaSinAtipicas != null && listaSinAtipicas.size() > 0) {
                                archivoExcelPadronCriticasLecturas(listaSinAtipicas, req, res, fileNameSinAtipicas, false);
                            }
                            fileNameSoloAtipicas = miDirectorio + "/" + "padroncriticaslecturas_" + id_provincia + "_" + id_distrito + "_" + idSectorComercial + "_" + numRutaLectura + "_" + sdf.format(miDate) + "_SOLO_ATIPICAS.xls";
                            listaSoloAtipicas = delegateMedicion.emitirCriticasPadronLecturas(anio, mes, id_provincia, id_distrito, numRutaLectura, id_ciclo, idSectorComercial, Parametro.IdTipoListaCriticasLecturas_SOLO_ATIPICAS.getInt());//emitirPadronLecturas(id_provincia, id_distrito, anio, mes, idSectorComercial, numRutaLectura, id_ciclo);
                            if (listaSoloAtipicas != null && listaSoloAtipicas.size() > 0) {
                                archivoExcelPadronCriticasLecturas(listaSoloAtipicas, req, res, fileNameSoloAtipicas, false);
                            }
                        }
                        //String comando = "tar -czvf " + miDir.getAbsolutePath() + ".tar.gz " + miDir.getAbsolutePath();
                        String comando = "tar -C " + directorio_tmp + " -czvf " + miDir.getAbsolutePath() + ".tar.gz " + miDir.getName();
                        Process process = Runtime.getRuntime().exec(comando);
                        process.waitFor();
                        archivoComprimidoDirectorioPadronLecturas(req, res, miDir.getAbsolutePath() + ".tar.gz");
                        eliminarPadronesLecturasTemporales(miDir);
                        verlog.debug("DIRECTORIO TEMPORAL ELIMINADO: " + miDir.delete());
                    }
                }
                //visualizarReporteWeb(tipo_archivo, parametros, "Rep_Me_Criticas_Lecturas_Sector_XLS", req, res, "Criticas_" + id_provincia + "_" + id_distrito + "_" + id_sector + "_" + id_ciclo + "-Per_" + mes + "_" + anio + ".xls");
                //"Criticas_"+id_provincia+"_"+id_distrito+"_"+id_sector+"_"+id_ciclo+"-Per_"+mes+"_"+anio
            }
        } catch (IOException ex) {
            verlog.warn(ex.toString(), ex);
        } catch (Exception ex) {
            ex.printStackTrace();
            verlog.warn(ex.toString(), ex);
        }
        return "#";
    }

    @RequestMapping(value = "GenerarReporteMedicion.htm")
    public @ResponseBody
    String GenerarReporteMedicion(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) throws ParseException, Exception {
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
            verlog.warn("GenerarReporteMedicion.htm", ex);
        }
        //int nro_rep = Util_Request.getInt(req, "bREP_MED");
        switch (nro_rep) {
            case 1:
                if (Boolean.valueOf(parametros.get("ver_rangos").toString())) {
                    try {
                        Fecha miFechaInicio = new Fecha(parametros.get("fechainicio").toString(), Fecha.DATE_FORMAT_DEFAULT);
                        miFechaInicio.setDateFormat(Fecha.DATE_FORMAT_SIMPLE);
                        Fecha miFechaFin = new Fecha(parametros.get("fechafin").toString(), Fecha.DATE_FORMAT_DEFAULT);
                        miFechaFin.setDateFormat(Fecha.DATE_FORMAT_SIMPLE);
                        parametros.put("fechainicio", miFechaInicio.getFecha());
                        parametros.put("fechafin", miFechaFin.getFecha());
                        parametros.put("flagImprimirHistLectGraf", true);//Para imprimir el reporte de lecturas grafico
                    } catch (ParseException ex) {
                        verlog.warn("GenerarReporteMedicion.htm", ex);
                    }
                    //            nombreReporteHistoricoLecturas = "Rep_Med_Historico_Lecturas_Principal";
                } else {
                    parametros.put("fechainicio", "");//val defecto:null
                    parametros.put("fechafin", "");//val defecto:""
                    parametros.put("flagImprimirHistLectGraf", false);
                    //            nombreReporteHistoricoLecturas = "Rep_Med_HistoricoLecturas";
                }
//                visualizarReporteWeb("pdf", parametros, nombreReporteHistoricoLecturas, req, res, "REPORTE HISTORICO DE LECTURAS ");
                visualizarReporteWeb("pdf", parametros, "Rep_Med_Historico_Lecturas_Principal", req, res, "REPORTE HISTORICO DE LECTURAS ", false);
                break;
            case 2:
                visualizarReporteWeb("pdf", parametros, "Rep_Med_Perdida_Masa_Por_Gradualidad", req, res, "REPORTE PERDIDA DE MASA DE AGUA POR APLICACCION DE GRADUALIDAD", false);
                break;
            case 3:
                visualizarReporteWeb("pdf", parametros, "Rep_Me_Historico_Consumos_Unidad_Uso", req, res, "HISTORICO DE CONSUMOS POR UNIDAD DE USO ,Nro:" + parametros.get("num_inscripcion"), false);
                break;
            case 4:
                visualizarReporteWeb("pdf", parametros, "Rep_Me_Ocurrencia_Lecturas", req, res, "OCURRENCIA POR CODIGO DE LECTURAS", false);
                break;
            case 5:
                visualizarReporteWeb("pdf", parametros, "Rep_Med_DetalleSuministrosLectura", req, res, "DETALLE SUMINISTRO POR CODIGO DE LECTURA", false);
                break;
            case 6:
                parametros.put("v_fecha1", "1/" + parametros.get("mes1") + "/" + parametros.get("anio1"));
                parametros.put("v_fecha2", "1/" + parametros.get("mes2") + "/" + parametros.get("anio2"));
                visualizarReporteWeb("pdf", parametros, "Rep_Med_Estadistico_Registro_Suministro_e_Instalaciones_Medidor", req, res, "Est_RegistroSuministros_InstalacionMedidores", false);
                break;
            case 7:
                parametros.put("v_fecha1", "1/" + parametros.get("mes1") + "/" + parametros.get("anio1"));
                parametros.put("v_fecha2", "1/" + parametros.get("mes2") + "/" + parametros.get("anio2"));
                visualizarReporteWeb("pdf", parametros, "Rep_Med_Estadistico_Consumo_x_Categoria", req, res, "Est_Consumos_por_Categoria", false);
                break;
            case 8:
                visualizarReporteWeb("pdf", parametros, "Rep_Med_Lectura_Medidores_x_Ruta", req, res, "Reporte Lectura de medidores por ruta", false);
                break;
            case 9:
                visualizarReporteWeb("pdf", parametros, "Rep_Med_Conexiones_Grupos", req, res, "CONEXIONES POR GRUPO", false);
                break;
            case 10:
                try {
                    int numRuta = Integer.parseInt(parametros.get("numRuta").toString());
                    List<TbRutaLectura> listaRutas = delegateMedicion.obtenerRutasLectura(Integer.parseInt(parametros.get("id_provincia").toString()),
                            Integer.parseInt(parametros.get("id_distrito").toString()), Integer.parseInt(parametros.get("numSector").toString()));
                    for (TbRutaLectura tbRutaLectura : listaRutas) {
                        if (numRuta == tbRutaLectura.getIdRutaLectura()) {
                            parametros.put("num_corr_ruta_lectura", tbRutaLectura.getNumCorrRutaLectura());
                            break;
                        }
                    }
                } catch (Exception ex) {
                    verlog.warn(ex.toString());
                }
                visualizarReporteWeb("pdf", parametros, "Rep_Cat_Suministros_RutaLectura", req, res, "RUTAS DE LECTURA", false);//este reporte fue hecho en catastro pero el 11/07/2012,cesar pidio ke sea para medidicion =P. Atte Luico
                break;
            case 11:
                try {
                    int numRuta = Integer.parseInt(parametros.get("numRuta").toString());
                    List<TbRutaLectura> listaRutas = delegateMedicion.obtenerRutasLectura(Integer.parseInt(parametros.get("id_provincia").toString()),
                            Integer.parseInt(parametros.get("id_distrito").toString()), Integer.parseInt(parametros.get("numSector").toString()));
                    for (TbRutaLectura tbRutaLectura : listaRutas) {
                        if (numRuta == tbRutaLectura.getIdRutaLectura()) {
                            parametros.put("num_corr_ruta_lectura", tbRutaLectura.getNumCorrRutaLectura());
                            break;
                        }
                    }
                } catch (Exception ex) {
                    verlog.warn(ex.toString());
                }
                visualizarReporteWeb("pdf", parametros, "Rep_Med_Secuencia_Lecturas", req, res, "SECUENCIA DE LECTURAS POR RUTA DE LECTURA", false);
                break;
            case 12:
                visualizarReporteWeb("pdf", parametros, "Rep_Me_Ruta_Avance_Medicion", req, res, "REPORTE AVANCE RUTA DE MEDICION ", false);
                break;
            case 13:
                visualizarReporteWeb(format, parametros, "Rep_Me_Sumi_Periodo_8Meses_Vol_Prom_Hist", req, res, "SUMINISTROS CON PERIODO MAYOR A 8 MESES CON VOLUMEN POR PROMEDIO HISTORICO", false);
                break;
            case 14:
                visualizarReporteWeb("pdf", parametros, "Rep_Me_Eficiencia_Lecturas_Sector", req, res, "EFICIENCIA DE LECTURAS REALIZADAS", false);
                break;
            case 15:
                visualizarReporteWeb(format, parametros, "Rep_Me_Suministro_No_Residencial_Sin_Medidor", req, res, "SUMINISTROS NO RESIDENCIALES SIN MEDIDOR", false);
                break;
            case 16:
                visualizarReporteWeb(format, parametros, "Rep_Me_ConsumosGeneradosCategoria_volumen", req, res, "CONSUMOS GENERADOS POR CATEGORIA Y VOLUMEN", false);
                break;
            case 17:
                visualizarReporteWeb("xls", parametros, "Rep_Me_ConsumosGeneradosLocalidadPeriodo", req, res, "CONSUMOS GENERADOS LOCALIDAD PERIODO", false);
                break;
            case 18:
                visualizarReporteWeb("xls", parametros, "Rep_Me_ConsumosRefacturadosLocalidadPeriodo", req, res, "CONSUMOS REFACTURADOS LOCALIDAD PERIODO", false);
                break;
            case 19:
                visualizarReporteWeb(format, parametros, "Rep_Me_SuministrosQueNoHanSubidoLecturas", req, res, "REPORTE DE SUMINISTROS QUE NO HAN SUBIDO LECTURAS", false);
                break;
            case 20:
                visualizarReporteWeb(format, parametros, "Rep_Me_ImpedimentosLecturaLocalidadPeriodo", req, res, "REPORTE DE IMPEDIMENTOS DE LECTURAS", false);
                break;
            case 21:
                visualizarReporteWeb("xls", parametros, "Rep_Me_PreConsumosGeneradosLocalidadPeriodo", req, res, "PRECONSUMOS GENERADOS LOCALIDAD PERIODO", false);
                break;
            case 22:
                visualizarReporteWeb(format, parametros, "Rep_Me_Sumi_Periodo_9Meses_Vol_Asignado_Hist", req, res, "PRECONSUMOS GENERADOS LOCALIDAD PERIODO", false);
                break;
            case 23:
                visualizarReporteWeb("xls", parametros, "Rep_Me_LecurasConImpedimentoLocalidadPeriodo", req, res, "LECTURAS CON IMPEDIMENTOS POR PERIODO", false);
                break;
            case 24:
                visualizarReporteWeb(format, parametros, "Rep_Med_TomaLecturaCortada", req, res, "TOMA DE LECTURA CORTADAS POR MES", false);
                break;
            case 25:
                visualizarReporteWeb(format, parametros, "Rep_Med_ConsumosClientesEspeciales", req, res, "CONSUMOS DE CLIENTES ESPECIALES - DIRECTIVA Nro 009 - 2017", false);
                break;
            case 26:
                visualizarReporteWeb(format, parametros, "Rep_Med_RangosUsuariosFacturados", req, res, "ESTADISTICA POR RANGOS DE USUARIOS FACTURADOS", false);
                break;
            case 27:
                visualizarReporteWeb(format, parametros, "Rep_Med_IndicadorCriticaLecturasAtipicas", req, res, "INDICADOR DE LECTURAS ATÍPICAS", false);
                break;
            case 28:
                visualizarReporteWeb(format, parametros, "Rep_Med_DetalleLecturasAtipicas", req, res, "DETALLE DE LECTURAS ATÍPICAS", false);
                break;
            case 29:
                visualizarReporteWeb(format, parametros, "Rep_Fac_Promedio_Suministro", req, res, "PROMEDIO DE SUMINISTRO", false);
                break;
            case 30:
                visualizarReporteWeb(format, parametros, "Rep_Med_InformeOperacionalConsumoAtipico", req, res, "INFORME OPERACIONAL DE CONSUMO ATÍPICO POR " + Parametro.getTipoInformeConsumoAtipico(parametros.get("id_tipo_informe").toString()).getDescripcion(), false);
                break;
            case 31:
                visualizarReporteWeb(format, parametros, "Rep_Med_ListaConsumosAtipicos", req, res, "LISTA LECTURAS ATIPICAS POR PERIODO CICLO", false);
                break;
            case 32:
                visualizarReporteWeb(format, parametros, "Rep_Med_InformeSustentacionRegimenFacturacion", req, res, "INFORME DE SUSTENTACION DEL REGIMEN DE FACTURACION POR USUARIO " + parametros.get("num_inscripcion") + " " + parametros.get("anio") + " " + parametros.get("mes"), false);
                break;
            case 33:
                visualizarReporteWeb(format, parametros, "Rep_Med_DetalleSuministrosPromedioAsignadoVaVencer", req, res, "DETALLE DE SUMINISTROS QUE SU PROMEDIO ASIGNADO VA HA VENCER", false);
                break;
            case 34:
                visualizarReporteWeb("xls", parametros, "Rep_Me_LecturasActualizadasLocalidadPeriodo", req, res, "LECTURAS ACTUALIZADAS", false);
                break;
            case 35:
                visualizarReporteWeb(format, parametros, "Rep_Med_presionContinuidad", req, res, "REPORTE DE PRESION Y CONTINUIDAD", false);
                break;
            case 36:
                visualizarReporteWeb(format, parametros, "Rep_Med_InformesSustentacionAplicacionProrrateoConsumos", req, res, "INFORME DE SUSTENTACION DE APLICACION DE PRORRATEO DE CONSUMOS", false);
                break;
            case 37:
                visualizarReporteWeb(format, parametros, "Rep_Med_InformesSustentacionDeudaDesagregada", req, res, "INFORME DE SUSTENTACION DE APLICACION DE PRORRATEO DE CONSUMOS", false);
                break;
            case 38:
                visualizarReporteWeb(format, parametros, "Rep_Me_ConsumosNegativosQueSeLesPusoPromedioOAsignadoPorLocalidadPeriodo", req, res, "CONSUMOS NEGATIVOS QUE SE LES PUSO PROMEDIO LOCALIDAD PERIODO", false);
                break;
            case 39:
                visualizarReporteWeb(format, parametros, "Rep_Me_ConsumosNegativosPorDiferenciaLecturas", req, res, "DIFERENCIA DE LECTURAS NEGATIVAS", false);
                break;
            case 40:
                visualizarReporteWeb(format, parametros, "Rep_Me_TomaDeLecturas", req, res, "TOMA DE LECTURAS", false);
                break;
            case 41:
                visualizarReporteWeb(format, parametros, "Rep_Med_UltimoPromedioHistoricoCalculado", req, res, "ULTIMO PROMEDIO HISTORICO", false); 
                break;

        }
        return "#";
    }

    public void visualizarReporteWeb(String tipo_archivo, Map parametros, String nomReporte, HttpServletRequest req, HttpServletResponse res, String fileName, Boolean comprimido) {
        try {
            String name = (fileName != null && fileName != "") ? fileName : "reporte";
            this.generarReporteWeb(tipo_archivo, parametros, nomReporte + ".jasper", req, res, name, comprimido);

        } catch (Exception ex) {
            ex.printStackTrace();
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
            verlog.warn("ControladorMedicion, generarReporteWeb()", ex);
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

    @RequestMapping(value = "buscarLecturaSuministroPeriodoParaLevantar.htm")
    public @ResponseBody
    String buscarLecturaSuministroPeriodoParaLevantar(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        TO_HistoricoLecturas tO_HistoricoLecturas = new TO_HistoricoLecturas();
        Long numInscripcion = null;
        try {
            numInscripcion = Util_Request.getLong(request, "numInscripcion");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            TbPeriodoPK tbPeriodoPK = new TbPeriodoPK(anio, mes);
            boolean permitirAnulados = false;
            TbSuministro tbSuministro = delegateCatastro.buscarSuministro(numInscripcion, permitirAnulados);
            if (tbSuministro != null) {
                TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo()));
                if (cronogramaFacturacion != null) {
                    TbCicloMedicion tbCicloMedicion = delegateMedicion.buscarTbCicloMedicion(anio, mes, tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo());
                    if (tbCicloMedicion != null) {
                        if (!tbCicloMedicion.getFlagCierre()) {
                            Fecha ahora = new Fecha();
                            int diaInicioTomaLecturas = new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getDiaAnio();
                            int diaFinTomaLecturas = new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getDiaAnio();
                            int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
                            if (dia_actual >= diaInicioTomaLecturas && dia_actual <= diaFinTomaLecturas) {
                                tO_HistoricoLecturas = delegateMedicion.buscarLecturaSuministroPeriodoParaLevantar(numInscripcion, tbPeriodoPK);
                                if (tO_HistoricoLecturas != null) {
                                    rpta.setId(TO_Respuesta.EXITO);
                                    rpta.setMensaje("SE ENCONTR&Oacute; UN HIST&Oacute;RICO DE LECTURA");
                                    rpta.setData(JSONSerializer.toJSON(tO_HistoricoLecturas).toString());
                                } else {
                                    rpta.setId(TO_Respuesta.FRACASO);
                                    rpta.setMensaje("NO SE ENCONTR&Oacute; UN HIST&Oacute;RICO DE LECTURA");
                                }
                            } else {
                                if (dia_actual < diaInicioTomaLecturas) {
                                    rpta.setId(TO_Respuesta.FRACASO);
                                    rpta.setMensaje("NO PUEDE LEVANTAR CRITICA DE LECTURAS PARA ESTE PERIODO DEL SUMINISTRO. DEBE HACERLO DESDE LA FECHA DE INICIO DE TOMA DE LECTURAS: " + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getFecha());
                                } else if (dia_actual > diaFinTomaLecturas) {
                                    rpta.setId(TO_Respuesta.FRACASO);
                                    rpta.setMensaje("NO PUEDE LEVANTAR CRITICA DE LECTURAS PARA ESTE PERIODO DEL SUMINISTRO. DEBE HACERLO ANTES DE LA FECHA DE FIN DE TOMA DE LECTURAS: " + new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getFecha());
                                }
                            }
                        } else {
                            rpta.setId(TO_Respuesta.FRACASO);
                            rpta.setMensaje("EL CICLO  DE MEDICI&Oacute;N SE ENCUENTRA CERRADO");
                        }
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO SE ENCONTR&Oacute; CICLO MEDICI&Oacute;N ");
                    }

                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("EL CRONOGRAMA PARA ESTE CICLO NO HA SIDO ESTABLECIDO");
                }
            }

        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
            verlog.warn("buscarLecturaSuministroPeriodoParaLevantar.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "levantarCriticaLectura.htm")
    public @ResponseBody
    String levantarCriticaLectura(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            long numHistoricoLectura = Util_Request.getLong(request, "numHistoricoLectura");
            int nuevaLectura = Util_Request.getInt(request, "nuevaLectura");
            Date fechaNuevaLectura = Util_Request.getDate(request, "fechaNuevaLectura");
            Integer idImpedimento = Util_Request.getInt(request, "idImpedimento");
            Integer idObservacion = Util_Request.getInt(request, "idObservacion");
            delegateMedicion.levantarCriticaLecturaIndividual(numHistoricoLectura, nuevaLectura, fechaNuevaLectura, idImpedimento, idObservacion);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE HA LEVANTADO LA CRITICA DE LECTURA, Y SE ACTUALIZ&Oacute; LA TABLA RUTA MEDICI&Oacute;N");
        } catch (ExceptionAdministrarPadronLecturas ex) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ex.toString());
            verlog.warn("levantarCriticaLectura.htm ---", ex.toString(), ex);
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + ex.toString());
            verlog.warn("levantarCriticaLectura.htm ---", ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "guardarAvanceLecturas.htm")
    public @ResponseBody
    String guardarAvanceLecturas(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            List<TbHistoricoLecturas> listaHistoricoLecturas = new ArrayList(1);
            JSONArray arrayLecturas = JSONArray.fromObject(request.getParameter("listaLecturas"));
            List<TableBeanBindingFileExcelCriticas> lectcritAceptadas = new ArrayList(1);
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            boolean permitirAnulados = false;
            TbPeriodoPK tbPeriodoPK = new TbPeriodoPK(anio, mes);
            if (arrayLecturas.size() > 0) {
                for (int i = 0; i < arrayLecturas.size(); i++) {
                    TbHistoricoLecturas temp = new TbHistoricoLecturas();
                    JSONObject x = arrayLecturas.getJSONObject(i);
                    String lecturaCorrecta = x.getString("lecturaNeo");
                    if (!lecturaCorrecta.trim().equals("")) {
                        TbSuministro tbSuministro = this.delegateCatastro.buscarSuministro(Long.parseLong(x.getString("numInscripcion")), permitirAnulados);
                        if (tbSuministro != null) {
                            boolean flag = delegateMedicion.aptoForLevantarLecturaByNumInscripcionPeriodo(tbSuministro.getNumInscripcion(), tbPeriodoPK);
                            if (flag) {
                                temp.setIdMedidor(x.getString("id").trim());
                                temp.setLecturaDiametroMayor(Integer.parseInt(x.getString("lecturaNeo")));
                                temp.setTbPeriodo(new TbPeriodo(tbPeriodoPK));
                                temp.setFechaLectura(Util_Request.getDate(request, "fechaLectura"));
                                temp.setTbSuministro(tbSuministro);
                                temp.setLecturaFlagFinal(true);
                                TableBeanBindingFileExcelCriticas tempLecturasCritAceptadas = new TableBeanBindingFileExcelCriticas();
                                tempLecturasCritAceptadas.setRuta(x.getInt("ruta"));
                                tempLecturasCritAceptadas.setCodCritica(x.getString("codCritica").trim());
                                tempLecturasCritAceptadas.setCodObservacion(x.getString("codObservacion").trim());
                                lectcritAceptadas.add(tempLecturasCritAceptadas);
                                listaHistoricoLecturas.add(temp);
                            }
                        }
                    }
                }
                if (delegateMedicion.darByCriticadoMasivo(listaHistoricoLecturas)) {
                    for (TableBeanBindingFileExcelCriticas temp : lectcritAceptadas) {
                        TbRutaAvanceMedicion tbRutaAvanceMedicion = delegateMedicion.buscarRutaAvanceMedicionByRutaLectura(temp.getRuta());
                        tbRutaAvanceMedicion.setNroSuministrosCriticados(tbRutaAvanceMedicion.getNroSuministrosCriticados() - 1);
                        if (temp.getCodCritica().equals(Parametro.IdTipoLecturaCriticaT_ATIPICA.getVal())) {
                            tbRutaAvanceMedicion.setNroSuministrosAtipicas(tbRutaAvanceMedicion.getNroSuministrosAtipicas() - 1);
                        }
                        tbRutaAvanceMedicion.setNroSuministrosAprobados(tbRutaAvanceMedicion.getNroSuministrosAprobados() + 1);
                        delegateMedicion.updateRutaAvanceMedicion(tbRutaAvanceMedicion);
                    }
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setMensaje(" CRITICAS LEVANTADAS SATISFACTORIAMENTE");
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("NO SE PUDO LEVANTAR CRITICAS");
                }
            }
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());

        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "generarConsumos.htm")
    public @ResponseBody
    String generarConsumos(ModelMap modelo, HttpServletRequest request) {

        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int id_provincia = Util_Request.getInt(request, "id_provincia");
            int id_distrito = Util_Request.getInt(request, "id_distrito");
            int id_ciclo = Util_Request.getInt(request, "id_ciclo");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            String usuario_responsable = ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername();
            boolean exito = procesosComerciales.tarea_generarConsumos(anio, mes, id_provincia, id_distrito, id_ciclo, usuario_responsable);//delegateMedicion.generacionConsumos(id_provincia, id_distrito, id_ciclo, anio, mes);
            if (exito) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("EL PROCESO DE GENERACION HA EMPEZADO ,ESTE PROCESO TOMARA ALGUNOS MINUTOS. ESPERE POR FAVOR...");

            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE PUEDE GENERAR SATISFACTORIAMENTE LOS CONSUMOS");

            }

        } catch (Exception e) {
            verlog.warn("EXCEPCI&Oacute;N=>", e);
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
        }

        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "verificarCierreCicloMedicion.htm")
    public @ResponseBody
    String verificarCierreCicloMedicion(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int id_provincia = Util_Request.getInt(request, "id_provincia");
            int id_distrito = Util_Request.getInt(request, "id_distrito");
            int id_ciclo = Util_Request.getInt(request, "id_ciclo");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            TbCicloMedicionPK pk = new TbCicloMedicionPK(anio, mes, id_provincia, id_distrito, id_ciclo);

            TbCicloMedicion cicloMedicion = delegateCatastro.buscarTbCicloMedicion(pk);
            if (cicloMedicion != null) {
                if (!cicloMedicion.getFlagCierre()) {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("AUN NO SE HA CERRADO EL CICLO DE MEDICI&Oacute;N");
                } else if (cicloMedicion.getFlagConsumosGenerados()) {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("YA SE HA GENERADO LOS CONSUMOS A ESTE CICLO");
                } else {
                    Boolean hayCriticasSinLevantar = delegateMedicion.verificarHayCriticasSinLevantar(anio, mes, id_provincia, id_distrito, id_ciclo);
                    if (hayCriticasSinLevantar) {
                        throw new ExceptionComercial("HAY CRÍTICAS SIN LEVANTAR!!!!. VERIFIQUE Y COMUNÍQUESE CON INFORMÁTICA....");
                    }
                    TbPeriodoEstadoDistrito estadoDistrito = delegateFacturacion.buscarPeriodoEstado(id_provincia, id_distrito, id_ciclo, anio, mes);
                    if (estadoDistrito != null) {
                        //if (delegateMedicion.verficarUnicoPeriodoAbierto(id_provincia, id_distrito)) {
                        if (delegateMedicion.verificarAmbitoDistrito(id_provincia, id_distrito)) {
                            JSONObject o = new JSONObject();
                            if (estadoDistrito.getIdEstadoConsumos() == Parametro.idEstadoConsumos_SIN_GENERAR_CONSUMOS.getInt()) { // 1) {
                                rpta.setId(TO_Respuesta.EXITO);
                                o.put("id_estado", estadoDistrito.getIdEstadoConsumos());
                                rpta.setData(JSONSerializer.toJSON(o.toString()).toString());
                            }
                            if (estadoDistrito.getIdEstadoConsumos() == Parametro.idEstadoConsumos_GENERANDO_CONSUMOS.getInt()) { //2) {
                                rpta.setId(TO_Respuesta.EXITO);
                                rpta.setMensaje("SE ESTA GENERANDO LOS CONSUMOS PARA ESTE CICLO.ESPERE POR FAVOR...");
                                o.put("id_estado", estadoDistrito.getIdEstadoConsumos());
                                o.put("porc_avance", estadoDistrito.getPorcentajeAvanceProceso());
                                rpta.setData(JSONSerializer.toJSON(o.toString()).toString());
                            }
                            if (estadoDistrito.getIdEstadoConsumos() == Parametro.idEstadoConsumos_CONSUMOS_GENERADOS.getInt()) { //3) {
                                rpta.setId(TO_Respuesta.FRACASO);
                                rpta.setMensaje("YA SE HA GENERADO LOS CONSUMOS A ESTE CICLO EN EL PERIODO " + mes + "-" + anio);
                            }
                            // }
                        }
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO EXISTE PROGRAMACION DE CRONOGRAMA PARA ESTE CICLO");
                    }

                }
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTR&Oacute; CICLO MEDICI&Oacute;N");
            }
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
            verlog.warn("verificarCierreCicloMedicion.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            verlog.warn("EXCEPCTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:NO EXISTE CICLO EN ESTE DISTRITO " + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "consultar_progreso_estado_distrito.htm")
    public @ResponseBody
    String consultar_progreso_estado_distrito(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int id_provincia = ServletRequestUtils.getIntParameter(request, "id_provincia");
            int id_distrito = ServletRequestUtils.getIntParameter(request, "id_distrito");
            int id_ciclo = ServletRequestUtils.getIntParameter(request, "id_ciclo");
            int anio = ServletRequestUtils.getIntParameter(request, "anio");
            int mes = ServletRequestUtils.getIntParameter(request, "mes");
            TbPeriodoEstadoDistrito estadoDistrito = delegateFacturacion.buscarPeriodoEstado(id_provincia, id_distrito, id_ciclo, anio, mes);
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

    //----------Secuenciar Lecturas
    @RequestMapping(value = "buscarSecuenciaLectura.htm")
    public @ResponseBody
    String buscarSecuenciaLectura(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long num_inscricpion = Util_Request.getLong(request, "numInscripcion");
            int numRuta = Util_Request.getInt(request, "idRuta");

            TbSecuenciaLecturaPK secuenciaPK = new TbSecuenciaLecturaPK(numRuta, num_inscricpion);
            TbSecuenciaLectura secuencia = delegateMedicion.buscaSecuenciaLectura(secuenciaPK);
            TbRutaLectura rutaLectura = delegateMedicion.buscarRutaLectura(numRuta);

            JSONObject obj = new JSONObject();
            if (rutaLectura != null) {
                obj.put("sectorComercialDeRuta", rutaLectura.getIdSectorComercial());
                obj.put("idRutaLectura", rutaLectura.getIdRutaLectura());
                obj.put("descRutaLectura", rutaLectura.getDescripcion());
                if (secuencia != null) {
                    obj.put("numerosecuencia", secuencia.getNumSecuenciaLectura());
                    obj.put("observacion", secuencia.getObservacion());
                    obj.put("tipoRpta", '1');
                } else {
                    obj.put("tipoRpta", '0');
                }
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setData(JSONSerializer.toJSON(obj).toString());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTR&Oacute; RUTA DE LECTURA");
            }

        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + ex.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarSuministroSecuenciar.htm")
    public @ResponseBody
    String buscarSuministroSecuenciar(ModelMap modelo, HttpServletRequest request) throws Exception {
        SuministroSecuenciaRutasLecturas secuenciaRutasLecturas = null;
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            long num_inscricpion = Util_Request.getLong(request, "numInscripcion");
            secuenciaRutasLecturas = delegateCatastro.buscarSuministroSecuenciaLecturas(num_inscricpion);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SUMINISTRO ENCONTRADO");
            rpta.setData(JSONSerializer.toJSON(secuenciaRutasLecturas).toString());
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
            verlog.warn("buscarSuministroSecuenciar.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "obtenerSecuenciasLectura.htm")
    public @ResponseBody
    String obtenerSecuenciasLectura(ModelMap modelo, HttpServletRequest request) throws Exception {
        List<TableBeanBinding_SecuenciaLectura> listaSecuencia = null;
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int numCorrRuta = Util_Request.getInt(request, "numCorrRuta");
            listaSecuencia = delegateMedicion.buscarTBBSecuenciasRutaLectura(numCorrRuta);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SECUENCIAS DE LECTURA ENCONTRADAS");
            rpta.setData(JSONSerializer.toJSON(listaSecuencia).toString());
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
            verlog.warn("obtenerSecuenciasLectura.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "guardarSecuenciaLectura.htm")
    public @ResponseBody
    String guardarSecuenciaLectura(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        String msg = "";
        try {
            int numCorrRuta = Util_Request.getInt(request, "numCorrRuta");
            long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            int numSecuencia = Util_Request.getInt(request, "numSecuencia");
            String obvs = Util_Request.getStringUpper(request, "obvs");
            boolean guardado = true;
            guardado = delegateMedicion.guardaSecuenciaLectura(numCorrRuta, numInscripcion, numSecuencia, obvs);
            if (guardado) {
                msg = "SUMINISTRO SE HA SECUENCIADO SATISFACTORIAMENTE";
                rpta.setMensaje(msg);
                rpta.setId(TO_Respuesta.EXITO);
            } else {
                msg = "SUMINISTRO NO SE HA PODIDO SECUENCIAR";
                rpta.setMensaje(msg);
                rpta.setId(TO_Respuesta.FRACASO);
            }

        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    //---------buscaRutaLectura
    @RequestMapping(value = "buscaRutaLectura.htm")
    public @ResponseBody
    String buscaRutaLectura(ModelMap modelo, HttpServletRequest request) {
        JSONArray json = new JSONArray();
        List<TbRutaLectura> lista = null;
        try {
            int provincia = Util_Request.getInt(request, "idProv");
            int distrito = Util_Request.getInt(request, "idDist");
            String nul = "";
            nul.equals(request);
            lista = delegateMedicion.buscaRutaLectura(provincia, distrito);
            for (TbRutaLectura tbRutaLectura : lista) {
                JSONObject obj = new JSONObject();
                obj.put("id", tbRutaLectura.getIdRutaLectura());
                obj.put("descripcion", tbRutaLectura.getDescripcion() == null || tbRutaLectura.getDescripcion().isEmpty() ? "" : tbRutaLectura.getDescripcion());
                json.add(obj);
            }
        } catch (Exception e) {
            verlog.warn("EXCEPCI&Oacute;N=>", e);
        }
        return JSONSerializer.toJSON(json).toString();
    }

    @RequestMapping(value = "buscarRutasLecturas_MRL.htm")
    public @ResponseBody
    String buscarRutasLecturas(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        JSONArray data = new JSONArray();
        List<TbRutaLectura> lista = null;
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            lista = delegateMedicion.buscaRutaLectura(idProvincia, idDistrito);
            if (lista.size() > 0) {
                for (TbRutaLectura rutaLectura : lista) {
                    JSONObject obj = new JSONObject();
                    obj.put("id_corr_ruta", rutaLectura.getNumCorrRutaLectura());//oculto al cliente
                    obj.put("ruta", rutaLectura.getIdRutaLectura());
                    obj.put("Sector", rutaLectura.getIdSectorComercial());
                    obj.put("Grupo", rutaLectura.getIdGrupo());
                    obj.put("isCerrada", rutaLectura.getFlagRutaCerrada());
                    obj.put("nombreAnterior", rutaLectura.getNumRutaAntes());
                    obj.put("fechaAlta", ((rutaLectura.getFechaAlta() != null) ? new Fecha(rutaLectura.getFechaAlta()).getFecha() : ""));
                    obj.put("fechaBaja", ((rutaLectura.getFechaBaja() != null) ? new Fecha(rutaLectura.getFechaBaja()).getFecha() : ""));
                    obj.put("habilitado", rutaLectura.getFlagHabilitado());
                    obj.put("distrito", rutaLectura.getTbDistrito().getDescripcionDistrito());
                    data.add(obj);
                }
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE ENCONTR&Oacute; " + lista.size() + " RUTAS DE LECTURAS");
                rpta.setData(data.toString());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTR&Oacute; RUTAS");
            }

        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);

            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarRutasLecturasDisponibles.htm")
    public @ResponseBody
    String buscarRutasLecturasDisponibles(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        JSONArray data = new JSONArray();
        List<TbRutaLectura> lista = null;
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            lista = delegateMedicion.buscaRutaLectura(idProvincia, idDistrito);
            if (lista.size() > 0) {
                for (TbRutaLectura rutaLectura : lista) {
                    boolean flagHabilitado = rutaLectura.getFlagHabilitado();
                    if (!flagHabilitado) {
                        continue;
                    }
                    JSONObject obj = new JSONObject();
                    obj.put("id_corr_ruta", rutaLectura.getNumCorrRutaLectura());//oculto al cliente
                    obj.put("ruta", rutaLectura.getIdRutaLectura());
                    data.add(obj);
                }
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE ENCONTR&Oacute; " + lista.size() + " RUTAS DE LECTURAS");
                rpta.setData(data.toString());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTR&Oacute; RUTAS");
            }

        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);

            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarRLHabilitadas.htm")
    public @ResponseBody
    String buscarRutasLecturasCerrar(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        JSONArray data = new JSONArray();
        List<TbRutaAvanceMedicion> lista = null;
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            int idCiclo = Util_Request.getInt(request, "idCiclo");
            TbPeriodoPK tbPeriodoPK = new TbPeriodoPK(anio, mes);
            lista = delegateMedicion.buscarTbRutasAvanceMedicion(idProvincia, idDistrito, idCiclo, tbPeriodoPK);
            int numRutas = 0;
            if (lista.size() > 0) {
                for (TbRutaAvanceMedicion tbRutaAvanceMedicion : lista) {
                    if (!tbRutaAvanceMedicion.getFlagCerrada()) {
                        JSONObject obj = new JSONObject();
                        obj.put("id", tbRutaAvanceMedicion.getTbRutaAvanceMedicionPK().getNumCorrRutaLectura());//oculto al cliente
                        TbRutaLectura rutaLectura = delegateMedicion.buscarRutaLectura(tbRutaAvanceMedicion.getTbRutaAvanceMedicionPK().getNumCorrRutaLectura());
                        obj.put("idCorrRuta", rutaLectura.getIdRutaLectura());//oculto al cliente
                        obj.put("sec", tbRutaAvanceMedicion.getIdSector());
                        obj.put("cic", tbRutaAvanceMedicion.getTbRutaAvanceMedicionPK().getIdCiclo());
                        obj.put("cer", tbRutaAvanceMedicion.getFlagCerrada());
                        obj.put("ati", tbRutaAvanceMedicion.getNroSuministrosAtipicas());
                        obj.put("cri", tbRutaAvanceMedicion.getNroSuministrosCriticados());
                        obj.put("lei", tbRutaAvanceMedicion.getNroSuministrosLeidos());
                        obj.put("reg", tbRutaAvanceMedicion.getNroSuministrosRegistrados());
                        obj.put("res", tbRutaAvanceMedicion.getNroSuministrosAprobados());
                        data.add(obj);
                        numRutas++;
                    }
                }
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE ENCONTR&Oacute;: " + numRutas + " RUTAS DE LECTURA SIN CERRAR");
                rpta.setData(data.toString());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTR&Oacute; RUTAS DE LECTURA");
            }

        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);

            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarRutaLectura_MRLD.htm")
    public @ResponseBody
    String buscarRutasLectura_TO(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        JSONObject obj = new JSONObject();
        Integer idCorrelRuta = Integer.parseInt(request.getParameter("idCorrelRuta"));
        TbRutaLectura rutaLectura;
        try {
            rutaLectura = delegateMedicion.buscarRutaLectura(idCorrelRuta);
            if (rutaLectura != null) {
                obj.put("descripcion", rutaLectura.getDescripcion());
                obj.put("fechaAlta", rutaLectura.getFechaAlta() != null ? new Fecha(rutaLectura.getFechaAlta()).getFecha() : "");
                obj.put("fechaBaja", rutaLectura.getFechaBaja() != null ? new Fecha(rutaLectura.getFechaBaja()).getFecha() : "");
                obj.put("flagHabilitado", rutaLectura.getFlagHabilitado());
                obj.put("flagCerrada", rutaLectura.getFlagRutaCerrada());
                obj.put("idGrupo", rutaLectura.getIdGrupo());
                obj.put("idRuta", rutaLectura.getIdRutaLectura());
                obj.put("idSector", rutaLectura.getIdSectorComercial());
                obj.put("idCorrelRuta", rutaLectura.getNumCorrRutaLectura());
                obj.put("idRutaAntes", rutaLectura.getNumRutaAntes());
                obj.put("idProvincia", rutaLectura.getTbDistrito().getTbDistritoPK().getIdProvincia());
                obj.put("idDistrito", rutaLectura.getTbDistrito().getTbDistritoPK().getIdDistrito());
                Integer cantSec = delegateMedicion.cantSecuencia_RutaLectura(idCorrelRuta);
                obj.put("cantSec", cantSec);
                if (rutaLectura.getFlagHabilitado()) {

                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setData(obj.toString());

                    rpta.setMensaje("RUTA DE LECTURA ENCONTRADA, " + cantSec + " SECUENCIAS ASIGNADAS A ESTA RUTA");
                } else {
                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setMensaje("RUTA DE LECTURA NO HABILITADA, " + cantSec + " SECUENCIAS ASIGNADAS A ESTA RUTA");
                    rpta.setData(obj.toString());
                }

            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("RUTA DE LECTURA NO EXISTE");
            }

        } catch (Exception ex) {
            verlog.warn("EXECPTION", ex);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("EXCEPTION:" + ex.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "guardarRutasLectura.htm")
    public @ResponseBody
    String guardarRutasLectura(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();

        String idCorrelRuta = request.getParameter("idCorrelRuta");
        Integer idProvincia = request.getParameter("idProvincia").length() > 0 ? Integer.parseInt(request.getParameter("idProvincia")) : null;
        Integer idDistrito = request.getParameter("idDistrito").length() > 0 ? Integer.parseInt(request.getParameter("idDistrito")) : null;
        Integer idRuta = Integer.parseInt(request.getParameter("idRuta"));
        Integer idSector = request.getParameter("idSector").length() > 0 ? Integer.parseInt(request.getParameter("idSector")) : null;
        Integer idGrupo = request.getParameter("idGrupo").length() > 0 ? Integer.parseInt(request.getParameter("idGrupo")) : null;
        String descripcion = request.getParameter("descripcion");
        Integer nombreAnt = request.getParameter("nombreAnt").length() > 0 ? Integer.parseInt(request.getParameter("nombreAnt")) : null;

        try {
            TbRutaLectura rutaLectura;

            if (idCorrelRuta.equalsIgnoreCase("Por Generar")) {
                rutaLectura = new TbRutaLectura();
                rutaLectura.setFechaAlta(Calendar.getInstance().getTime());
                rutaLectura.setTbDistrito(new TbDistrito(idProvincia, idDistrito));
            } else {
                rutaLectura = delegateMedicion.buscarRutaLectura(Integer.parseInt(idCorrelRuta));
            }

            rutaLectura.setDescripcion(descripcion);

            rutaLectura.setFlagHabilitado(true);
            rutaLectura.setIdGrupo(idGrupo);
            rutaLectura.setIdRutaLectura(idRuta);
            rutaLectura.setIdSectorComercial(idSector);
            rutaLectura.setNumRutaAntes(nombreAnt);

            if (idCorrelRuta.equals("Por Generar")) {
                delegateMedicion.registrarRutaLectura(rutaLectura);
            } else {
                delegateMedicion.actualizarRutaLectura(rutaLectura);
            }
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE GUARD&Oacute; SATISFACTORIAMENTE LA RUTA");

        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
            verlog.warn("guardarRutasLectura.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
            verlog.warn("EXCEPTION" + e.toString());
        }

        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "darBajaRutasLectura.htm")
    public @ResponseBody
    String darBajaRutasLectura(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {

            String idCorrelRuta = request.getParameter("idCorrelRuta");
            TbRutaLectura rutaLectura = delegateMedicion.buscarRutaLectura(Integer.parseInt(idCorrelRuta));
            rutaLectura.setFechaBaja(Calendar.getInstance().getTime());
            rutaLectura.setFlagHabilitado(false);
            delegateMedicion.actualizarRutaLectura(rutaLectura);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("LA RUTA DE LECTURA SE DIO DE BAJA CON EXITO");

        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarCiclosMedicion.htm")
    public @ResponseBody
    String buscarCiclosMedicion(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            List<me_TableBeanBinding_CicloMedicionAbiertos> lista = delegateMedicion.listaCiclosMedicionAbiertos(idProvincia, idDistrito);
            if (lista.size() > 0) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setData(JSONSerializer.toJSON(lista).toString());
                rpta.setMensaje("CICLOS ENCONTRADOS");
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTRARON CICLOS");
            }

        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "emitirPadronLecturasNeo.htm")
    public @ResponseBody
    String emitirPadronLecturasNeo(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        int id_provincia = Util_Request.getInt(request, "idProvincia");
        int id_distrito = Util_Request.getInt(request, "idDistrito");
        int id_ciclo = Util_Request.getInt(request, "idCiclo");
        int id_sector = Util_Request.getInt(request, "idSector");
        int numRuta = Util_Request.getInt(request, "numRuta");
        int mes = Util_Request.getInt(request, "mes");
        int anio = Util_Request.getInt(request, "anio");

        String fileName = "";
        try {
            List<me_TableBeanBinding_EmitirPadronLecturas> lista = null;
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
            Date miDate = Calendar.getInstance().getTime();
            if (id_sector > -1) {
                if (numRuta > 0) {
                    fileName = directorio_tmp + "padronlecturas_" + id_provincia + "_" + id_distrito + "_" + id_sector + "_" + numRuta + "_" + sdf.format(miDate) + "_.xls";
                    lista = delegateMedicion.emitirPadronLecturas(id_provincia, id_distrito, anio, mes, id_sector, numRuta, id_ciclo);
                    if (lista != null && lista.size() > 0) {
                        archivoExcelPadronLecturas(lista, request, res, fileName, false);
                    }
                    String comando = "tar -czvf " + fileName + ".tar.gz " + fileName;
                    Process process = Runtime.getRuntime().exec(comando);
                    process.waitFor();
                    archivoComprimidoDirectorioPadronLecturas(request, res, fileName + ".tar.gz");
                    File archivoExcelPadron = new File(fileName);
                    verlog.debug("ARCHIVO EXCEL ELIMINADO: " + archivoExcelPadron.delete());
                } else {
                    int numRutaLectura = 0; // TODAS LAS RUTAS
                    String miDirectorio = directorio_tmp + "padron.lecturas." + sdf.format(miDate);
                    File miDir = new File(miDirectorio);
                    verlog.debug("Directorio creado: " + miDir.mkdir());
                    miDate = Calendar.getInstance().getTime();
                    fileName = miDirectorio + "/" + "padronlecturas_" + id_provincia + "_" + id_distrito + "_" + id_sector + "_" + numRutaLectura + "_" + sdf.format(miDate) + "_.xls";
                    lista = delegateMedicion.emitirPadronLecturas(id_provincia, id_distrito, anio, mes, id_sector, numRutaLectura, id_ciclo);
                    if (lista != null && lista.size() > 0) {
                        archivoExcelPadronLecturasPorSector(lista, request, res, fileName, false);
                    }

                    //String comando = "tar -czvf " + miDir.getAbsolutePath() + ".tar.gz " + miDir.getAbsolutePath();
                    String comando = "tar -C " + directorio_tmp + " -czvf " + miDir.getAbsolutePath() + ".tar.gz " + miDir.getName();
                    Process process = Runtime.getRuntime().exec(comando);
                    process.waitFor();
                    archivoComprimidoDirectorioPadronLecturas(request, res, miDir.getAbsolutePath() + ".tar.gz");
                    eliminarPadronesLecturasTemporales(miDir);
                    verlog.debug("DIRECTORIO TEMPORAL ELIMINADO: " + miDir.delete());
                }
            } else {
                List<TbSectorComercial> listaSectoresComerciales = this.delegateCatastro.buscaSectoresComerciales(id_provincia, id_distrito);
                if (listaSectoresComerciales != null) {
                    String miDirectorio = directorio_tmp + "padron.lecturas." + sdf.format(miDate);
                    File miDir = new File(miDirectorio);
                    verlog.debug("Directorio creado: " + miDir.mkdir());
                    for (TbSectorComercial tbSectorComercial : listaSectoresComerciales) {
                        int idSectorComercial = tbSectorComercial.getTbSectorComercialPK().getIdSectorComercial();
                        int numRutaLectura = 0; // TODAS LAS RUTAS
                        miDate = Calendar.getInstance().getTime();
                        fileName = miDirectorio + "/" + "padronlecturas_" + id_provincia + "_" + id_distrito + "_" + idSectorComercial + "_" + numRutaLectura + "_" + sdf.format(miDate) + "_.xls";
                        verlog.debug("**********id_provincia, id_distrito, anio, mes, idSectorComercial, numRutaLectura, id_ciclo::" + id_provincia + "," + id_distrito + "," + anio + "," + mes + "," + idSectorComercial + "," + numRutaLectura + "," + id_ciclo);
                        lista = delegateMedicion.emitirPadronLecturas(id_provincia, id_distrito, anio, mes, idSectorComercial, numRutaLectura, id_ciclo);
                        verlog.debug("**********TamanioListaPadronEmitir: " + lista.size());
                        if (lista != null && lista.size() > 0) {
                            archivoExcelPadronLecturasPorSector(lista, request, res, fileName, false);
                        }
                    }
                    String comando = "tar -C " + directorio_tmp + " -czvf " + miDir.getAbsolutePath() + ".tar.gz " + miDir.getName();
                    verlog.debug(comando);
                    Process process = Runtime.getRuntime().exec(comando);
                    process.waitFor();
                    archivoComprimidoDirectorioPadronLecturas(request, res, miDir.getAbsolutePath() + ".tar.gz");
                    eliminarPadronesLecturasTemporales(miDir);
                    verlog.debug("DIRECTORIO TEMPORAL ELIMINADO: " + miDir.delete());
                }
            }

        } catch (Exception ex) {
            verlog.warn("EXCEPCI&Oacute;N en emitirPadronLecturas(): ", ex);
        }

        return "#";
    }

    @RequestMapping(value = "emitirPadronLecturas.htm")
    public @ResponseBody
    String emitirPadronLecturas(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        int id_provincia = Util_Request.getInt(request, "idProvincia");
        int id_distrito = Util_Request.getInt(request, "idDistrito");
        int id_ciclo = Util_Request.getInt(request, "idCiclo");
        int id_sector = Util_Request.getInt(request, "idSector");
        int numRuta = Util_Request.getInt(request, "numRuta");
        int mes = Util_Request.getInt(request, "mes");
        int anio = Util_Request.getInt(request, "anio");

        String fileName = "";
        try {
            List<me_TableBeanBinding_EmitirPadronLecturas> lista = null;
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
            Date miDate = Calendar.getInstance().getTime();
            if (id_sector > -1) {
                if (numRuta > 0) {
                    fileName = directorio_tmp + "padronlecturas_" + id_provincia + "_" + id_distrito + "_" + id_sector + "_" + numRuta + "_" + sdf.format(miDate) + "_.xls";
                    lista = delegateMedicion.emitirPadronLecturas(id_provincia, id_distrito, anio, mes, id_sector, numRuta, id_ciclo);
                    if (lista != null && lista.size() > 0) {
                        archivoExcelPadronLecturas(lista, request, res, fileName, false);
                    }
                    String comando = "tar -czvf " + fileName + ".tar.gz " + fileName;
                    Process process = Runtime.getRuntime().exec(comando);
                    process.waitFor();
                    archivoComprimidoDirectorioPadronLecturas(request, res, fileName + ".tar.gz");
                    File archivoExcelPadron = new File(fileName);
                    verlog.debug("ARCHIVO EXCEL ELIMINADO: " + archivoExcelPadron.delete());
                } else {
                    List<TbRutaLectura> listaRutasLectura = this.delegateMedicion.obtenerRutasLectura(id_provincia, id_distrito, id_sector);
                    if (listaRutasLectura != null) {
                        String miDirectorio = directorio_tmp + "padron.lecturas." + sdf.format(miDate);
                        File miDir = new File(miDirectorio);
                        verlog.debug("Directorio creado: " + miDir.mkdir());
                        for (TbRutaLectura tbRutaLectura : listaRutasLectura) {
                            int numRutaLectura = tbRutaLectura.getIdRutaLectura();
                            miDate = Calendar.getInstance().getTime();
                            fileName = miDirectorio + "/" + "padronlecturas_" + id_provincia + "_" + id_distrito + "_" + id_sector + "_" + numRutaLectura + "_" + sdf.format(miDate) + "_.xls";
                            lista = delegateMedicion.emitirPadronLecturas(id_provincia, id_distrito, anio, mes, id_sector, numRutaLectura, id_ciclo);
                            if (lista != null && lista.size() > 0) {
                                archivoExcelPadronLecturas(lista, request, res, fileName, false);
                            }
                        }
                        //String comando = "tar -czvf " + miDir.getAbsolutePath() + ".tar.gz " + miDir.getAbsolutePath();
                        String comando = "tar -C " + directorio_tmp + " -czvf " + miDir.getAbsolutePath() + ".tar.gz " + miDir.getName();
                        Process process = Runtime.getRuntime().exec(comando);
                        process.waitFor();
                        archivoComprimidoDirectorioPadronLecturas(request, res, miDir.getAbsolutePath() + ".tar.gz");
                        eliminarPadronesLecturasTemporales(miDir);
                        verlog.debug("DIRECTORIO TEMPORAL ELIMINADO: " + miDir.delete());
                    }
                }
            } else {
                List<TbSectorComercial> listaSectoresComerciales = this.delegateCatastro.buscaSectoresComerciales(id_provincia, id_distrito);
                if (listaSectoresComerciales != null) {
                    String miDirectorio = directorio_tmp + "padron.lecturas." + sdf.format(miDate);
                    File miDir = new File(miDirectorio);
                    verlog.debug("Directorio creado: " + miDir.mkdir());
                    for (TbSectorComercial tbSectorComercial : listaSectoresComerciales) {
                        int idSectorComercial = tbSectorComercial.getTbSectorComercialPK().getIdSectorComercial();
                        List<TbRutaLectura> listaRutasLectura = this.delegateMedicion.obtenerRutasLectura(id_provincia, id_distrito, idSectorComercial);
                        if (listaRutasLectura != null) {
                            for (TbRutaLectura tbRutaLectura : listaRutasLectura) {
                                int numRutaLectura = tbRutaLectura.getIdRutaLectura();
                                miDate = Calendar.getInstance().getTime();
                                fileName = miDirectorio + "/" + "padronlecturas_" + id_provincia + "_" + id_distrito + "_" + idSectorComercial + "_" + numRutaLectura + "_" + sdf.format(miDate) + "_.xls";
                                verlog.debug("**********id_provincia, id_distrito, anio, mes, idSectorComercial, numRutaLectura, id_ciclo::" + id_provincia + "," + id_distrito + "," + anio + "," + mes + "," + idSectorComercial + "," + numRutaLectura + "," + id_ciclo);
                                lista = delegateMedicion.emitirPadronLecturas(id_provincia, id_distrito, anio, mes, idSectorComercial, numRutaLectura, id_ciclo);
                                verlog.debug("**********TamanioListaPadronEmitir: " + lista.size());
                                if (lista != null && lista.size() > 0) {
                                    archivoExcelPadronLecturas(lista, request, res, fileName, false);
                                }
                            }
                        }
                    }
                    String comando = "tar -C " + directorio_tmp + " -czvf " + miDir.getAbsolutePath() + ".tar.gz " + miDir.getName();
                    verlog.debug(comando);
                    Process process = Runtime.getRuntime().exec(comando);
                    process.waitFor();
                    archivoComprimidoDirectorioPadronLecturas(request, res, miDir.getAbsolutePath() + ".tar.gz");
                    eliminarPadronesLecturasTemporales(miDir);
                    verlog.debug("DIRECTORIO TEMPORAL ELIMINADO: " + miDir.delete());
                }
            }

        } catch (Exception ex) {
            verlog.warn("EXCEPCI&Oacute;N en emitirPadronLecturas(): ", ex);
        }

        return "#";
    }

    @RequestMapping(value = "obtenerRutasLecturaProvinciaDistrito.htm")
    public @ResponseBody
    String obtenerRutasLecturaProvinciaDistrito(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        JSONArray jsona = new JSONArray();
        JSONObject jsono = new JSONObject();
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            List<TbRutaLectura> lista = delegateMedicion.obtenerRutasLecturaProvinciaDistrito(idProvincia, idDistrito);
            if (lista != null && !lista.isEmpty()) {
                for (TbRutaLectura trl : lista) {
                    jsono.put("id", trl.getIdRutaLectura());
                    jsono.put("descripcion", trl.getDescripcion());
                    jsono.put("otroCampo", trl.getNumCorrRutaLectura());
                    jsona.add(jsono);
                }
            }
        } catch (Exception e) {
            verlog.warn("EXCEPCI&Oacute;N ", e);
        }
        return JSONSerializer.toJSON(jsona).toString();
    }

    @RequestMapping(value = "obtenerRutasLectura.htm")
    public @ResponseBody
    String obtenerRutasLectura(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        JSONArray jsona = new JSONArray();
        JSONObject jsono = new JSONObject();
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            boolean todos = Util_Request.getBoolean(request, "todos");
            int idSectorComercial = Util_Request.getInt(request, "idSectorComercial");
            if (idProvincia != 0 && idDistrito != 0 && idSectorComercial != 0) {
                List<TbRutaLectura> lista = delegateMedicion.obtenerRutasLectura(idProvincia, idDistrito, idSectorComercial);
                if (!lista.isEmpty()) {
                    if (todos) {
                        jsono.put("id", "0");
                        jsono.put("descripcion", "TODAS LAS RUTAS LECTURA");
                        jsona.add(0, jsono);
                    }
                    for (TbRutaLectura trl : lista) {
                        jsono.put("id", trl.getIdRutaLectura());
                        jsono.put("descripcion", trl.getDescripcion());
                        jsono.put("idCorr", trl.getNumCorrRutaLectura());
                        jsona.add(jsono);
                    }
                }
            } else if (todos && idSectorComercial == 0) {
                jsono.put("id", "0");
                jsono.put("descripcion", "TODAS LAS RUTAS LECTURA");
                jsona.add(0, jsono);
            }
        } catch (Exception e) {
            verlog.warn("EXCEPCI&Oacute;N ", e);
        }
        return JSONSerializer.toJSON(jsona).toString();
    }

    @RequestMapping(value = "obtenerRutasReparto.htm")
    public @ResponseBody
    String obtenerRutasReparto(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        JSONArray jsona = new JSONArray();
        JSONObject jsono = new JSONObject();
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            boolean todos = Util_Request.getBoolean(request, "todos");
            int idSectorComercial = Util_Request.getInt(request, "idSectorComercial");
            if (idProvincia != 0 && idDistrito != 0 && idSectorComercial != 0) {
                List<TbRutaReparto> lista = delegateMedicion.obtenerRutasReparto(idProvincia, idDistrito, idSectorComercial);
                if (!lista.isEmpty()) {
                    if (todos) {
                        jsono.put("id", "0");
                        jsono.put("descripcion", "TODAS LAS RUTAS REPARTO");
                        jsona.add(0, jsono);
                    }
                    for (TbRutaReparto trl : lista) {
                        jsono.put("id", trl.getNumRutaReparto());
                        jsono.put("descripcion", trl.getDescripcionRuta());
                        jsono.put("idCorr", trl.getIdCorrRutaReparto());
                        jsona.add(jsono);
                    }
                }
            } else if (todos && idSectorComercial == 0) {
                jsono.put("id", "0");
                jsono.put("descripcion", "TODAS LAS RUTAS REPARTO");
                jsona.add(0, jsono);
            }
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
        }
        return JSONSerializer.toJSON(jsona).toString();
    }

//    @RequestMapping(value = "guardarLecturasCritLevMasivo.htm")
//    public @ResponseBody
//    String guardarLecturasCriticasLevantadasMasivo(ModelMap modelo, HttpServletRequest request) throws Exception {
//        //kien lo haya exo ke utilize TO_RESPUESTA!!!!!!!!!!!!!!
//        return JSONSerializer.toJSON(delegateMedicion.procesarCriticasLecturasMasivo()).toString();
//    }
    @RequestMapping(value = "cerrarRutasLectura.htm")
    public @ResponseBody
    String cerrarRutaLectura(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        int contNoCerradas = 0;
        Map<Integer, String> cerrarRutasLectura;
        try {

            String string = Util_Request.getString(request, "rutasSelecc");
            JSONArray jsona = JSONArray.fromObject(string);
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            TbPeriodoPK tbPeriodoPK = new TbPeriodoPK(anio, mes);
            HashMap<Integer, Integer> rutas = new HashMap<Integer, Integer>();
            for (int i = 0; i < jsona.size(); i++) {
                JSONObject jSONObject = jsona.getJSONObject(i);
                rutas.put(jSONObject.getInt("id"), jSONObject.getInt("ciclo"));
            }

            cerrarRutasLectura = delegateMedicion.cerrarRutasLectura(idProvincia, idDistrito, rutas, tbPeriodoPK);
            contNoCerradas = cerrarRutasLectura.size();
            if (contNoCerradas == 0) {
                rpta.setId(TO_Respuesta.EXITO);
//                rpta.setData(JSONSerializer.toJSON(cerrarRutasLectura.entrySet()).toString());
                rpta.setMensaje("SE CERRO:" + (rutas.size() - contNoCerradas) + " RUTA(S) DE LECTURA CON &Eacute;XITO");
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setData(JSONSerializer.toJSON(cerrarRutasLectura.entrySet()).toString());
                rpta.setMensaje("NO SE CERRO: " + contNoCerradas + " RUTA(S) DE LECTURA. ");
            }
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

    @RequestMapping(value = "buscarCiclosMedicionCerrar.htm")
    public @ResponseBody
    String buscarCiclosMedicionCerrar(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        JSONArray data = new JSONArray();
        List<TbCicloMedicion> lista = null;
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            int idCiclo = Util_Request.getInt(request, "idCiclo");
            TbPeriodoPK tbPeriodoPK = new TbPeriodoPK(anio, mes);
            lista = delegateCatastro.buscarCiclosMedicionProvinciaDistrito(idProvincia, idDistrito, idCiclo, tbPeriodoPK);
            int numCiclos = 0;
            if (lista.size() > 0) {
                for (TbCicloMedicion cicloMedicion : lista) {
                    if (!cicloMedicion.getFlagCierre()) {
                        JSONObject obj = new JSONObject();
                        obj.put("numCritiLeva", cicloMedicion.getNroCritLevantadas());
                        obj.put("numAtipLeva", cicloMedicion.getNroAtipLevantadas());
                        obj.put("numCriti", cicloMedicion.getNroCriticas());
                        obj.put("numAtip", cicloMedicion.getNroAtipicas());
                        obj.put("idCiclo", cicloMedicion.getTbCiclo().getTbCicloPK().getIdCiclo());
                        obj.put("distrito", cicloMedicion.getTbCiclo().getTbDistrito().getDescripcionDistrito());
                        obj.put("isCerrada", cicloMedicion.getFlagCierre());
                        data.add(obj);
                    }
                }
                numCiclos = data.size();//lista.size();
                if (numCiclos > 0) {
                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setMensaje("SE ENCONTR&Oacute;: " + numCiclos + " CICLO(S) DE MEDICI&Oacute;N SIN CERRAR");
                    rpta.setData(data.toString());
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("NO SE ENCUENTRA CICLO(S) DE MEDICI&Oacute;N SIN CERRAR");
                }

            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTR&Oacute; CICLOS");
            }

        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);

            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    private void archivoExcelPadronLecturas(List<me_TableBeanBinding_EmitirPadronLecturas> lista, HttpServletRequest req, HttpServletResponse res, String fileName, boolean enviarRed) {
        try {
            int idProvincia = Util_Request.getInt(req, "idProvincia");
            int idDistrito = Util_Request.getInt(req, "idDistrito");
            int id_ciclo = Util_Request.getInt(req, "idCiclo");
            int numCiclo = Util_Request.getInt(req, "idCiclo");
            int mes = Util_Request.getInt(req, "mes");
            int anio = Util_Request.getInt(req, "anio");
            int fuente01 = 13, fuente02 = 12;
            File miFile = new File(fileName);
            WritableWorkbook workbook = Workbook.createWorkbook(miFile);
            WritableSheet sheet = workbook.createSheet("padronlecturas", 0);
            sheet.setPageSetup(PageOrientation.LANDSCAPE);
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
            sheet.setColumnView(3, 40);
            sheet.setColumnView(4, 40);
            sheet.setColumnView(5, 15);
            sheet.setColumnView(6, 15);
            sheet.setColumnView(7, 15);
            sheet.setColumnView(8, 15);
            sheet.setColumnView(9, 15);
            sheet.setColumnView(10, 15);
            sheet.setColumnView(11, 15);
            sheet.setColumnView(12, 20);

            sheet.setRowView(0, 500);
            sheet.setRowView(6, 430);
            sheet.setRowView(5, 700);

            Label labelTitulo = new Label(0, 0, "PADRON DE LECTURAS", cfTitle);
            sheet.addCell(labelTitulo);
            sheet.mergeCells(0, 0, 12, 0);
            Label labelInfoProvincia = new Label(0, 1, "PROVINCIA", cfInfo);
            sheet.addCell(labelInfoProvincia);
            Label labelInfoDistrito = new Label(0, 2, "DISTRITO", cfInfo);
            sheet.addCell(labelInfoDistrito);
            Label labelInfoSector = new Label(0, 3, "SECTOR", cfInfo);
            sheet.addCell(labelInfoSector);
            Label labelInfoRuta = new Label(0, 4, "RUTA", cfInfo);
            sheet.addCell(labelInfoRuta);
            Label labelInfoCiclo = new Label(0, 5, "CICLO", cfInfo);
            sheet.addCell(labelInfoCiclo);

            Label labelPeriodo = new Label(3, 1, "PERIODO: " + Funciones.parseId("" + mes, 2) + "-" + anio, cfInfo);
            sheet.addCell(labelPeriodo);

            Label label = new Label(0, 6, "SEC. LECTURA", cf);
            sheet.addCell(label);
            Label label2 = new Label(1, 6, "NUM SUMINISTRO", cf);
            sheet.addCell(label2);
            Label label3 = new Label(2, 6, "COD. CATASTRAL", cf);
            sheet.addCell(label3);
            Label label4 = new Label(3, 6, "DIRECCION", cf);
            sheet.addCell(label4);
            Label label5 = new Label(4, 6, "NOMBRE", cf);
            sheet.addCell(label5);
            Label label6 = new Label(5, 6, "CAT.", cf);
            sheet.addCell(label6);
            Label label7 = new Label(6, 6, "MEDIDOR", cf);
            sheet.addCell(label7);
            Label label8 = new Label(7, 6, "COD. LECTURA", cf);
            sheet.addCell(label8);
            Label label9 = new Label(8, 6, "LECTURA", cf);
            sheet.addCell(label9);
            Label label10 = new Label(9, 6, "LECT. PARALELA", cf);
            sheet.addCell(label10);
            Label label11 = new Label(10, 6, "FECHA LECTURA", cf);
            sheet.addCell(label11);
            Label label12 = new Label(11, 6, "COD. OBSERV.", cf);
            sheet.addCell(label12);
            Label label13 = new Label(12, 6, "MEDIDOR ENCONTRADO", cf);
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

            int idSector = lista.get(0).getIdSector();
            int numRuta = lista.get(0).getNumRuta();

            TbDistrito tbDistrito = delegateCatastro.buscarDistrito(new TbDistritoPK(idProvincia, idDistrito));
            Label labelProvincia = new Label(2, 1, tbDistrito.getTbProvincia().getDescripcionProvincia(), cfInfo);
            sheet.addCell(labelProvincia);
            sheet.addCell(new Label(1, 1, String.valueOf(idProvincia), cfInfo));
            Label labelDistrito = new Label(2, 2, tbDistrito.getDescripcionDistrito(), cfInfo);
            sheet.addCell(labelDistrito);
            sheet.addCell(new Label(1, 2, String.valueOf(idDistrito), cfInfo));
            Label labelSector = new Label(2, 3, lista.get(0).getNomSector(), cfInfo);
            sheet.addCell(labelSector);
            sheet.addCell(new Label(1, 3, String.valueOf(idSector), cfInfo));
            Label labelRuta = new Label(2, 4, lista.get(0).getNomRuta(), cfInfo);
            sheet.addCell(labelRuta);
            sheet.addCell(new Label(1, 4, "" + numRuta, cfInfo));
            TbCicloPK cicloPK = new TbCicloPK(numCiclo, idProvincia, idDistrito);
            Label labelCiclo = new Label(2, 5, delegateCatastro.buscarTbCiclo(cicloPK).getDescripcion(), cfInfo);
            sheet.addCell(labelCiclo);
            sheet.addCell(new Label(1, 5, String.valueOf(numCiclo), cfInfo));
            int i = 7;
            int j = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Number etiqueta = new Number(0, i++, temp.getNum_secuencia(), cf3);
                sheet.addCell(etiqueta);
                sheet.setRowView(j++, 600);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(1, i++, String.valueOf(temp.getNumInscripcion()), cf3);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(2, i++, temp.getCodCatastral(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(3, i++, temp.getDireSuministro(), cf4);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(4, i++, temp.getNombreCliente(), cf4);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(5, i++, temp.getCategoria(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(6, i++, temp.getIdMedidor(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(7, i++, temp.getCodLectura(), cf2);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(8, i++, temp.getLectura(), cf2);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(9, i++, temp.getLecturaParalela(), cf2);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(10, i++, temp.getFechaLectura(), cf2);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(11, i++, temp.getCodObservacion(), cf2);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(12, i++, temp.getCodObservacion(), cf2);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(24, i++, String.valueOf(temp.getIdHistorico()), WritableWorkbook.HIDDEN_STYLE);
                sheet.addCell(etiqueta);
            }

            TbFileExcelPadronLecturas tbFileExcelPadronLecturas = new TbFileExcelPadronLecturas();
            tbFileExcelPadronLecturas.setIdCiclo(id_ciclo);
            tbFileExcelPadronLecturas.setIdDistrito(idDistrito);
            tbFileExcelPadronLecturas.setIdProvincia(idProvincia);
            tbFileExcelPadronLecturas.setIdSector(idSector);
            tbFileExcelPadronLecturas.setNumCorrRuta(numRuta);
            tbFileExcelPadronLecturas.setAnio(anio);
            tbFileExcelPadronLecturas.setMes(mes);

            if (this.delegateMedicion.guardarTbFileExcelPadronLecturas(tbFileExcelPadronLecturas)) {
                //System.out.println("tbFileExcelPadronLecturas.getIdArchivo(): " + tbFileExcelPadronLecturas.getIdArchivo());
                Label etiquetaIdentificadorArchivo = new Label(5, 2, tbFileExcelPadronLecturas.getIdArchivo().toString(), WritableWorkbook.HIDDEN_STYLE);
                sheet.addCell(etiquetaIdentificadorArchivo);
            }

            sheetSetting.setProtected(true);
            sheetSetting.setPassword("epsgrau@jdsoft");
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
                int leidos = -1;
                while ((leidos = fis.read(band)) != -1) {
                    res.getOutputStream().write(band, 0, leidos);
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

    private void archivoExcelPadronLecturasPorSector(List<me_TableBeanBinding_EmitirPadronLecturas> lista, HttpServletRequest req, HttpServletResponse res, String fileName, boolean enviarRed) {
        try {
            int idProvincia = Util_Request.getInt(req, "idProvincia");
            int idDistrito = Util_Request.getInt(req, "idDistrito");
            int id_ciclo = Util_Request.getInt(req, "idCiclo");
            int numCiclo = Util_Request.getInt(req, "idCiclo");
            int mes = Util_Request.getInt(req, "mes");
            int anio = Util_Request.getInt(req, "anio");
            int fuente01 = 16, fuente02 = 14, fuente03 = 12, fuente04 = 9;
            File miFile = new File(fileName);
            WritableWorkbook workbook = Workbook.createWorkbook(miFile);
            WritableSheet sheet = workbook.createSheet("padronlecturas", 0);
            sheet.setPageSetup(PageOrientation.LANDSCAPE);
            SheetSettings sheetSetting = sheet.getSettings();
            sheetSetting.setScaleFactor(75);
            WritableFont wf = new WritableFont(WritableFont.TIMES, fuente01, WritableFont.BOLD, true);
            wf.setColour(Colour.BLACK);

            WritableFont wfEspecial0 = new WritableFont(WritableFont.TIMES, fuente04, WritableFont.BOLD, true);
            wf.setColour(Colour.BLACK);

            WritableFont wfEspecial = new WritableFont(WritableFont.TIMES, fuente03, WritableFont.BOLD, true);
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

            WritableCellFormat cfInfoEspecial0 = new WritableCellFormat(wfEspecial0);
            cfInfoEspecial0.setAlignment(Alignment.LEFT);
            cfInfoEspecial0.setVerticalAlignment(VerticalAlignment.TOP);
            cfInfoEspecial0.setWrap(true);

            WritableCellFormat cfInfoEspecial = new WritableCellFormat(wfEspecial);
            cfInfoEspecial.setAlignment(Alignment.LEFT);
            cfInfoEspecial.setVerticalAlignment(VerticalAlignment.TOP);
            cfInfoEspecial.setWrap(true);

            sheet.setColumnView(0, 10);
            sheet.setColumnView(1, 15);
            sheet.setColumnView(2, 20);
            sheet.setColumnView(3, 60);
            sheet.setColumnView(4, 50);
            sheet.setColumnView(5, 15);
            sheet.setColumnView(6, 20);
            sheet.setColumnView(7, 15);
            sheet.setColumnView(8, 15);
            sheet.setColumnView(9, 15);
            sheet.setColumnView(10, 15);
            sheet.setColumnView(11, 15);
            sheet.setColumnView(12, 20);

            sheet.setRowView(0, 500);
            sheet.setRowView(6, 430);
            sheet.setRowView(5, 700);

            Label labelTitulo = new Label(0, 0, "PADRON DE LECTURAS", cfTitle);
            sheet.addCell(labelTitulo);
            sheet.mergeCells(0, 0, 12, 0);
            Label labelInfoProvincia = new Label(0, 1, "PROVINCIA", cfInfoEspecial0);
            sheet.addCell(labelInfoProvincia);
            Label labelInfoDistrito = new Label(0, 2, "DISTRITO", cfInfoEspecial0);
            sheet.addCell(labelInfoDistrito);
            Label labelInfoSector = new Label(0, 3, "SECTOR", cfInfoEspecial);
            sheet.addCell(labelInfoSector);
//            Label labelInfoRuta = new Label(0, 4, "RUTA", cfInfo);
//            sheet.addCell(labelInfoRuta);
            Label labelInfoCiclo = new Label(0, 4, "CICLO", cfInfoEspecial);
            sheet.addCell(labelInfoCiclo);

            Label labelPeriodo = new Label(3, 1, "PERIODO: " + Funciones.parseId("" + mes, 2) + "-" + anio, cfInfo);
            sheet.addCell(labelPeriodo);

            Label label = new Label(0, 6, "SEC. LECT.", cf);
            sheet.addCell(label);
            Label label2 = new Label(1, 6, "SUMINISTRO", cf);
            sheet.addCell(label2);
            Label label3 = new Label(2, 6, "COD. CATASTRAL", cf);
            sheet.addCell(label3);
            Label label4 = new Label(3, 6, "DIRECCION", cf);
            sheet.addCell(label4);
            Label label5 = new Label(4, 6, "NOMBRE", cf);
            sheet.addCell(label5);
            Label label6 = new Label(5, 6, "RUTA LECT.", cf);
            sheet.addCell(label6);
            Label label7 = new Label(6, 6, "MEDIDOR", cf);
            sheet.addCell(label7);
            Label label8 = new Label(7, 6, "COD. LECT.", cf);
            sheet.addCell(label8);
            Label label9 = new Label(8, 6, "LECTURA", cf);
            sheet.addCell(label9);
            Label label10 = new Label(9, 6, "LECT. PARALE.", cf);
            sheet.addCell(label10);
            Label label11 = new Label(10, 6, "FECHA LECT.", cf);
            sheet.addCell(label11);
            Label label12 = new Label(11, 6, "COD. OBSERV.", cf);
            sheet.addCell(label12);
            Label label13 = new Label(12, 6, "MEDID. ENCONTRADO", cf);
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

            int idSector = lista.get(0).getIdSector();
//            int numRuta = lista.get(0).getNumRuta();

            TbDistrito tbDistrito = delegateCatastro.buscarDistrito(new TbDistritoPK(idProvincia, idDistrito));
            Label labelProvincia = new Label(2, 1, tbDistrito.getTbProvincia().getDescripcionProvincia(), cfInfo);
            sheet.addCell(labelProvincia);
            sheet.addCell(new Label(1, 1, String.valueOf(idProvincia), cfInfo));
            Label labelDistrito = new Label(2, 2, tbDistrito.getDescripcionDistrito(), cfInfo);
            sheet.addCell(labelDistrito);
            sheet.addCell(new Label(1, 2, String.valueOf(idDistrito), cfInfo));
            Label labelSector = new Label(2, 3, lista.get(0).getNomSector(), cfInfo);
            sheet.addCell(labelSector);
            sheet.addCell(new Label(1, 3, String.valueOf(idSector), cfInfo));
//            Label labelRuta = new Label(2, 4, lista.get(0).getNomRuta(), cfInfo);
//            sheet.addCell(labelRuta);
//            sheet.addCell(new Label(1, 4, "" + numRuta, cfInfo));
            TbCicloPK cicloPK = new TbCicloPK(numCiclo, idProvincia, idDistrito);
            Label labelCiclo = new Label(2, 4, delegateCatastro.buscarTbCiclo(cicloPK).getDescripcion(), cfInfo);
            sheet.addCell(labelCiclo);
            sheet.addCell(new Label(1, 4, String.valueOf(numCiclo), cfInfo));
            int i = 7;
            int j = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Number etiqueta = new Number(0, i++, temp.getNum_secuencia(), cf3);
                sheet.addCell(etiqueta);
                sheet.setRowView(j++, 600);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(1, i++, String.valueOf(temp.getNumInscripcion()), cf3);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(2, i++, temp.getCodCatastral(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(3, i++, temp.getDireSuministro(), cf4);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(4, i++, temp.getNombreCliente(), cf4);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(5, i++, temp.getNomRuta(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(6, i++, temp.getIdMedidor(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(7, i++, temp.getCodLectura(), cf2);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(8, i++, temp.getLectura(), cf2);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(9, i++, temp.getLecturaParalela(), cf2);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(10, i++, temp.getFechaLectura(), cf2);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(11, i++, temp.getCodObservacion(), cf2);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(12, i++, temp.getCodObservacion(), cf2);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirPadronLecturas temp : lista) {
                Label etiqueta = new Label(24, i++, String.valueOf(temp.getIdHistorico()), WritableWorkbook.HIDDEN_STYLE);
                sheet.addCell(etiqueta);
            }
            int numRuta = 0; // TODAS LAS RUTAS
            TbFileExcelPadronLecturas tbFileExcelPadronLecturas = new TbFileExcelPadronLecturas();
            tbFileExcelPadronLecturas.setIdCiclo(id_ciclo);
            tbFileExcelPadronLecturas.setIdDistrito(idDistrito);
            tbFileExcelPadronLecturas.setIdProvincia(idProvincia);
            tbFileExcelPadronLecturas.setIdSector(idSector);
            tbFileExcelPadronLecturas.setNumCorrRuta(numRuta);
            tbFileExcelPadronLecturas.setAnio(anio);
            tbFileExcelPadronLecturas.setMes(mes);

            if (this.delegateMedicion.guardarTbFileExcelPadronLecturas(tbFileExcelPadronLecturas)) {
                //System.out.println("tbFileExcelPadronLecturas.getIdArchivo(): " + tbFileExcelPadronLecturas.getIdArchivo());
                Label etiquetaIdentificadorArchivo = new Label(5, 2, tbFileExcelPadronLecturas.getIdArchivo().toString(), WritableWorkbook.HIDDEN_STYLE);
                sheet.addCell(etiquetaIdentificadorArchivo);
            }

            sheetSetting.setProtected(true);
            sheetSetting.setPassword("epsgrau@jdsoft");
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
                int leidos = -1;
                while ((leidos = fis.read(band)) != -1) {
                    res.getOutputStream().write(band, 0, leidos);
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

    private void eliminarPadronesLecturasTemporales(File miDirectorioTemporal) {
        File[] arrayArchivos = miDirectorioTemporal.listFiles();
        if (arrayArchivos != null) {
            for (File archi : arrayArchivos) {
                if (archi.isDirectory()) {
                    eliminarPadronesLecturasTemporales(archi);
                }
                archi.delete();
            }
        }
    }

    private void archivoExcelPadronCriticasLecturas(List<me_TableBeanBinding_EmitirCriticasPadronLecturas> lista, HttpServletRequest req, HttpServletResponse res, String fileName, boolean enviarRed) {
        try {
            int idProvincia = Util_Request.getInt(req, "idProvincia");
            int idDistrito = Util_Request.getInt(req, "idDistrito");
            int id_ciclo = Util_Request.getInt(req, "idCiclo");
            int numCiclo = Util_Request.getInt(req, "idCiclo");

            File miFile = new File(fileName);
            WritableWorkbook workbook = Workbook.createWorkbook(miFile);
            WritableSheet sheet = workbook.createSheet("padroncriticaslecturas", 0);
            sheet.setPageSetup(PageOrientation.LANDSCAPE);
            SheetSettings sheetSetting = sheet.getSettings();
            //sheetSetting.setOrientation(PageOrientation.LANDSCAPE);
            sheetSetting.setScaleFactor(45);
            WritableFont wf = new WritableFont(WritableFont.TIMES, 12, WritableFont.BOLD, true);
            wf.setColour(Colour.BLACK);

            WritableCellFormat cf = new WritableCellFormat(wf);
            cf.setBackground(Colour.GRAY_50);
            cf.setAlignment(Alignment.CENTRE);
            cf.setShrinkToFit(true);
            cf.setVerticalAlignment(VerticalAlignment.CENTRE);
            cf.setBorder(Border.ALL, BorderLineStyle.THIN);
            cf.setWrap(true);

            WritableFont wfTitulo = new WritableFont(WritableFont.TIMES, 13, WritableFont.BOLD, true);
            wfTitulo.setColour(Colour.BLACK);

            WritableCellFormat cfTitle = new WritableCellFormat(wfTitulo);
            cfTitle.setAlignment(Alignment.CENTRE);
            cfTitle.setVerticalAlignment(VerticalAlignment.CENTRE);
            cfTitle.setWrap(true);

            WritableCellFormat cfInfo = new WritableCellFormat(wf);
            cfInfo.setAlignment(Alignment.LEFT);
            cfInfo.setVerticalAlignment(VerticalAlignment.CENTRE);
            cfInfo.setWrap(true);

            sheet.setColumnView(0, 15);
            sheet.setColumnView(1, 25);
            sheet.setColumnView(2, 25);
            sheet.setColumnView(3, 25);
            sheet.setColumnView(4, 25);
            sheet.setColumnView(5, 25);
            sheet.setColumnView(6, 40);
            sheet.setColumnView(7, 40);
            sheet.setColumnView(8, 20);
            sheet.setColumnView(9, 20);
            sheet.setColumnView(10, 20);
            sheet.setColumnView(11, 20);
            sheet.setColumnView(12, 20);

            sheet.setRowView(0, 500);

            Label label = new Label(0, 0, "NUM. HIST. LECTURA", cf);
            sheet.addCell(label);
            Label label2 = new Label(1, 0, "RUTA", cf);
            sheet.addCell(label2);
            Label label3 = new Label(2, 0, "SECUENCIA", cf);
            sheet.addCell(label3);
            Label label4 = new Label(3, 0, "NUM SUMINISTRO", cf);
            sheet.addCell(label4);
            Label label5 = new Label(4, 0, "COD. CATASTRAL", cf);
            sheet.addCell(label5);
            Label label6 = new Label(5, 0, "MEDIDOR.", cf);
            sheet.addCell(label6);
            Label label7_ = new Label(6, 0, "NOMBRE", cf);
            sheet.addCell(label7_);
            Label label7 = new Label(7, 0, "DIRECCION", cf);
            sheet.addCell(label7);
            Label label8 = new Label(8, 0, "CRITICA", cf);
            sheet.addCell(label8);
            Label label9 = new Label(9, 0, "COD. OBSERV.", cf);
            sheet.addCell(label9);
            Label label10 = new Label(10, 0, "LECT. CRITICADA", cf);
            sheet.addCell(label10);
            Label label11 = new Label(11, 0, "LECT. NUEVA", cf);
            sheet.addCell(label11);
            Label label12 = new Label(12, 0, "FECHA LECTURA.", cf);
            sheet.addCell(label12);

            WritableCellFormat cf2 = new WritableCellFormat();
            cf2.setLocked(false);
            cf2.setBorder(Border.ALL, BorderLineStyle.THIN);
            cf2.setWrap(true);

            WritableCellFormat cf3 = new WritableCellFormat();
            cf3.setBorder(Border.ALL, BorderLineStyle.THIN);
            cf3.setAlignment(Alignment.CENTRE);
            cf3.setVerticalAlignment(VerticalAlignment.CENTRE);
            cf3.setWrap(true);

            WritableCellFormat cf4 = new WritableCellFormat();
            cf4.setBorder(Border.ALL, BorderLineStyle.THIN);
            cf4.setVerticalAlignment(VerticalAlignment.CENTRE);
            cf4.setWrap(true);

            int i = 1;
            int j = 1;
            for (me_TableBeanBinding_EmitirCriticasPadronLecturas temp : lista) {
                Number etiqueta = new Number(0, i++, temp.getHist_lectura(), cf3);
                sheet.addCell(etiqueta);
                sheet.setRowView(j++, 600);
            }
            i = 1;
            for (me_TableBeanBinding_EmitirCriticasPadronLecturas temp : lista) {
                Label etiqueta = new Label(1, i++, String.valueOf(temp.getRuta()), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_EmitirCriticasPadronLecturas temp : lista) {
                Label etiqueta = new Label(2, i++, String.valueOf(temp.getSecuencia()), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_EmitirCriticasPadronLecturas temp : lista) {
                Label etiqueta = new Label(3, i++, String.valueOf(temp.getNum_inscripcion()), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_EmitirCriticasPadronLecturas temp : lista) {
                Label etiqueta = new Label(4, i++, temp.getCod_catastral(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_EmitirCriticasPadronLecturas temp : lista) {
                Label etiqueta = new Label(5, i++, temp.getId_medidor(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_EmitirCriticasPadronLecturas temp : lista) {
                Label etiqueta = new Label(6, i++, temp.getNombre(), cf4);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_EmitirCriticasPadronLecturas temp : lista) {
                Label etiqueta = new Label(7, i++, temp.getDireccion(), cf4);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_EmitirCriticasPadronLecturas temp : lista) {
                Label etiqueta = new Label(8, i++, temp.getTipo_critica(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_EmitirCriticasPadronLecturas temp : lista) {
                Label etiqueta = new Label(9, i++, temp.getObservacion(), cf2);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_EmitirCriticasPadronLecturas temp : lista) {
                Label etiqueta = new Label(10, i++, String.valueOf(temp.getLectura()), cf3);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_EmitirCriticasPadronLecturas temp : lista) {
                Label etiqueta = new Label(11, i++, temp.getLecturaNueva(), cf2);
                sheet.addCell(etiqueta);
            }
            i = 1;
            for (me_TableBeanBinding_EmitirCriticasPadronLecturas temp : lista) {
                Label etiqueta = new Label(12, i++, temp.getFechaLectura(), cf2);
                sheet.addCell(etiqueta);
            }

            sheetSetting.setProtected(true);
            sheetSetting.setPassword("epsgrau@jdsoft");
            sheetSetting.setPaperSize(PaperSize.A4);
            sheetSetting.setTopMargin(0.2);
            sheetSetting.setBottomMargin(0.2);
            sheetSetting.setLeftMargin(0.4);
            sheetSetting.setRightMargin(0.3);
            sheetSetting.setScaleFactor(50);
            workbook.write();
            workbook.close();
            if (enviarRed) {
                res.setHeader("Content-Disposition", "attachment; filename=\"" + miFile.getName() + "\";");
                res.setContentType("application/vnd.ms-excel");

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
                    verlog.debug("SE ELIMIN&Oacute; ARCHIVO EXCEL TEMPORAL: " + miFile.delete());
                }
            }

        } catch (Exception e) {
            verlog.warn("EXCEPTION en archivoExcelPadronLecturas(): ", e);
        }
    }

    private void archivoComprimidoDirectorioPadronLecturas(HttpServletRequest req, HttpServletResponse res, String fileName) {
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
                verlog.debug("SE ELIMIN&Oacute; ARCHIVO COMPRIMIDO TEMPORAL: " + miFile.delete());
            }

        } catch (Exception e) {
            verlog.warn("EXCEPTION en archivoComprimidoDirectorioPadronLecturas(): ", e);
        }
    }

    @RequestMapping(value = "cerrarCiclosMedicion.htm")
    public @ResponseBody
    String cerrarCiclosMedicion(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        int contNoCerradas = 0;
        try {
            String[] listaCiclosSelecc = request.getParameterValues("ciclosSelecc[]");
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            TbPeriodoPK tbPeriodoPK = new TbPeriodoPK(anio, mes);
            ArrayList<Integer> ciclos = new ArrayList<Integer>();
            for (String string : listaCiclosSelecc) {
                ciclos.add(Integer.parseInt(string));
            }

            Map<Integer, String> ciclosMap = delegateMedicion.cerrarCiclosMedicion(idProvincia, idDistrito, ciclos, tbPeriodoPK);
            contNoCerradas = ciclosMap.size();
            if (contNoCerradas == 0) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setData(JSONSerializer.toJSON(ciclosMap.entrySet()).toString());
                rpta.setMensaje("SE CERRO: " + (ciclos.size() - contNoCerradas) + " CICLO(S) DE MEDICI&Oacute;N CON &Eacute;XITO");
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setData(JSONSerializer.toJSON(ciclosMap.entrySet()).toString());
                rpta.setMensaje("NO SE CERRO: " + contNoCerradas + " CICLO(S) DE MEDICI&Oacute;N, VERIFIQUE QUE TODAS LAS RUTAS DEL CICLO ESTEN CERRADAS");
            }
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "consultarSuministrosPorCodLect.htm")
    public @ResponseBody
    String consultarSuministrosPorCodLect(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        Integer provincia = Util_Request.getInt(request, "idProvincia");
        Integer distrito = Util_Request.getInt(request, "idDistrito");
        Integer ciclo = Util_Request.getInt(request, "idCiclo");
        Integer mesInicio = Util_Request.getInt(request, "mesInicio");
        Integer anioInicio = Util_Request.getInt(request, "anioInicio");
        Integer mesFin = Util_Request.getInt(request, "mesFin");
        Integer anioFin = Util_Request.getInt(request, "anioFin");
        int op = Util_Request.getInt(request, "opcion");
        try {
            List<TO_HistoricoLecturasSuministro> ListToHistoricoLecturasSuministro = delegateMedicion.buscarHistoricoLectSuministro(provincia, distrito, ciclo, anioInicio, mesInicio, anioFin, mesFin, op);
            if (ListToHistoricoLecturasSuministro != null && !ListToHistoricoLecturasSuministro.isEmpty()) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE ENCONTR&Oacute; " + ListToHistoricoLecturasSuministro.size() + " REGISTRO(S)");
                respuesta.setData(JSONSerializer.toJSON(ListToHistoricoLecturasSuministro).toString());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE ENCONTR&Oacute; HIST&Oacute;RICO DE LECTURAS");
            }
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("consultarSuministrosPorCodLect.htm --------", ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "buscar_notificaciones_consumos_elevados.htm")
    public @ResponseBody
    String buscar_notificaciones_consumos_elevados(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            String fecha = Util_Request.getString(request, "fecha");
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idCiclo = Util_Request.getInt(request, "idCiclo");
            int idSector = Util_Request.getInt(request, "idSector");
            int idManzana = Util_Request.getInt(request, "idManzana");
            List<me_TableBeanBinding_notificaciones_consumos_altos> lista = delegateMedicion.listaNotificaciones_Consumos_Altos(fecha, idProvincia, idDistrito, idCiclo, idSector, idManzana);
            JSONArray data = new JSONArray();
            if (lista.size() > 0) {
                for (me_TableBeanBinding_notificaciones_consumos_altos obj : lista) {
                    JSONObject obj_s = new JSONObject();
                    obj_s.put("num_inscrip", obj.getNum_inscrip());
                    obj_s.put("cod_catastral", obj.getCod_catastral());
                    obj_s.put("direccion", obj.getDireccion());
                    obj_s.put("fec_emision", obj.getFec_emision().toString());
                    obj_s.put("fec_inspeccion", obj.getFec_inspeccion());
                    obj_s.put("hora_insp", obj.getHora_insp());
                    obj_s.put("id_usuar", obj.getId_usuar());
                    obj_s.put("nombre", obj.getNombre());
                    data.add(obj_s);
                }
                rpta.setData(data.toString());
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE ENCONTRARON: " + lista.size() + " NOTIFICACIONES");
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTRARON NOTIFICACIONES");
            }
        } catch (Exception e) {

            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());

        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "imprimirNotificaciones_ConsumosAltos.htm")
    public @ResponseBody
    String imprimirNotificaciones_ConsumosAltos(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        String cad = "";
        int anio = Util_Request.getInt(req, "anio");
        int mes = Util_Request.getInt(req, "mes");
        int id_provincia = Util_Request.getInt(req, "idProvincia");
        int id_distrito = Util_Request.getInt(req, "idDistrito");
        int id_ciclo = Util_Request.getInt(req, "idCiclo");
        int id_sector = Util_Request.getInt(req, "idSector");
        int id_manzana = Util_Request.getInt(req, "idManzana");
        Map parametros = new HashMap();
        //System.out.println(id_provincia + "." + id_distrito + "." + id_manzana + "." + id_sector + "." + fecha.toString() + ".");
        try {

            parametros.put("id_provincia", id_provincia);
            parametros.put("id_distrito", id_distrito);
            parametros.put("id_ciclo", id_ciclo);
            parametros.put("id_sector", id_sector);
            parametros.put("id_manzana", id_manzana);
            parametros.put("anio", anio);
            parametros.put("mes", mes);

            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
        visualizarReporteWeb("pdf", parametros, "Rep_Me_Notificaciones_Inspeccion", req, res, "NOTIFICACIONES CONSUMOS ALTOS " + id_provincia + "_" + id_distrito + "_" + id_sector + " DEL PERIODO " + mes + "-" + anio, false);
        return "#";
    }

    @RequestMapping(value = "verificarEmisionPadronLecturas.htm")
    public @ResponseBody
    String verificarEmisionPadronLecturas(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        int id_provincia = Util_Request.getInt(request, "idProvincia");
        int id_distrito = Util_Request.getInt(request, "idDistrito");
        int id_ciclo = Util_Request.getInt(request, "idCiclo");
        int id_sector = Util_Request.getInt(request, "idSector");
        int numRuta = Util_Request.getInt(request, "numRuta");
        int mes = Util_Request.getInt(request, "mes");
        int anio = Util_Request.getInt(request, "anio");
        int cant = 0;
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, id_provincia, id_distrito, id_ciclo));
            if (cronogramaFacturacion != null) {
                Fecha ahora = new Fecha();
                int diaInicioTomaLecturas = new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getDiaAnio();
                int diaFinTomaLecturas = new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getDiaAnio();
                int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
                if (dia_actual >= diaInicioTomaLecturas && dia_actual <= diaFinTomaLecturas) {
                    TbCicloMedicion tbCicloMedicion = delegateMedicion.buscarTbCicloMedicion(anio, mes, id_provincia, id_distrito, id_ciclo);
                    if (tbCicloMedicion != null) {
                        if (tbCicloMedicion.getFlagCierre()) {
                            rpta.setId(TO_Respuesta.FRACASO);
                            rpta.setMensaje("CICLO DE MEDICI&Oacute;N CERRADO ");
                        } else {
                            cant = delegateMedicion.buscarCantidadPadronLecturas(id_provincia, id_distrito, anio, mes, id_sector, numRuta, id_ciclo);
                            if (cant > 0) {
                                rpta.setId(TO_Respuesta.EXITO);
                                rpta.setMensaje("GENERACION DE PADRON PARA " + cant + " SUMINISTROS ");
                            } else {
                                rpta.setId(TO_Respuesta.FRACASO);
                                rpta.setMensaje("NO SE ENCONTRARON SUMINISTROS RELACIONADOS CON EL PADR&Oacute;N");
                            }
                        }
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO SE ENCONTR&Oacute; CICLO MEDICI&Oacute;N ");
                    }

                } else {
                    if (dia_actual < diaInicioTomaLecturas) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO PUEDE EMITIR PADR&Oacute;N DE LECTURAS PARA ESTE PERIODO-DISTRITO-CICLO. DEBE EMITIRSE DESDE LA FECHA DE INICIO DE TOMA DE LECTURAS: " + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getFecha());
                    } else if (dia_actual > diaFinTomaLecturas) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO PUEDE EMITIR PADR&Oacute;N DE LECTURAS PARA ESTE PERIODO-DISTRITO-CICLO. DEBE EMITIRSE ANTES DE LA FECHA DE FIN DE TOMA DE LECTURAS: " + new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getFecha());
                    }
                }
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("EL CRONOGRAMA PARA ESTE CICLO NO HA SIDO ESTABLECIDO");
            }

        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarPromedioSuministro.htm")
    public @ResponseBody
    String buscarPromedioSuministro(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long numInscripcion = Util_Request.getLong(req, "numInscripcion");
            TO_PromedioSuministro promedioSuministro = delegateCatastro.buscarPromedioSuministro(numInscripcion);
            if (promedioSuministro != null) {
                if (promedioSuministro.getPromedioVolumen() == Parametro.idVolumenPromedio_NO_TIENE_PROMEDIO_VALIDO.getInt()) {
                    promedioSuministro.setVolumenPromedio(Parametro.idVolumenPromedio_NO_TIENE_PROMEDIO_VALIDO.getDescripcion());
                } else {
                    promedioSuministro.setVolumenPromedio("" + promedioSuministro.getPromedioVolumen());
                }
                respuesta.setMensaje("El promedio del Suministro " + numInscripcion + " es: " + promedioSuministro.getPromedioVolumen());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(promedioSuministro).toString());
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.getMessage());
            verlog.warn("buscarPromedioSuministro.htm --------- " + ec.getMessage(), ec);
        } catch (Exception re) {
            verlog.warn(re.toString(), re);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(re.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarConsumosPeriodo.htm")
    public @ResponseBody
    String buscarConsumosPeriodo(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta rpta = new TO_Respuesta();

        int id_provincia = Util_Request.getInt(req, "idProvincia");
        int id_distrito = Util_Request.getInt(req, "idDistrito");
        int id_sector = Util_Request.getInt(req, "idSector");
        int id_ciclo = Util_Request.getInt(req, "idCiclo");
        int anio = Util_Request.getInt(req, "anio");
        int mes = Util_Request.getInt(req, "mes");
        try {
            List<me_TableBeanBinding_ConsultarConsumos> lista = delegateMedicion.buscarConsumosPeriodo(anio, mes, id_provincia, id_distrito, id_sector, id_ciclo);
            JSONObject obj = new JSONObject();
            if (lista.size() > 0) {

                obj.put("data", JSONSerializer.toJSON(lista).toString());
                rpta.setData(obj.toString());
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje(lista.size() + " SUMINISTROS ENCONTRADOS");
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTRARON SUMINISTROS");
            }
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());

        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarNotificacionInspeccion.htm")
    public @ResponseBody
    String buscarNotificacionInspeccion(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta rpta = new TO_Respuesta();
        Long num_notificacion = Long.parseLong(req.getParameter("nro_notificacion"));
        try {
            TbNotificacionInspeccion notificacionInspeccion = delegateMedicion.buscarTbNotificacion(num_notificacion);
            if (notificacionInspeccion != null) {
                boolean permitirAnulados = false;
                TbSuministro suministro = delegateCatastro.buscarSuministro(notificacionInspeccion.getTbSuministro().getNumInscripcion(), permitirAnulados);
                JSONObject obj = new JSONObject();
                obj.put("num_inscripcion", suministro.getNumInscripcion());
                obj.put("nombre", suministro.getNombreTitularSuministro());
                obj.put("direccion", suministro.getDireccionPredio());
                Fecha f = new Fecha(notificacionInspeccion.getFechaEmision());
                obj.put("fecha_emision", f.getFecha());
                Fecha f1 = new Fecha(notificacionInspeccion.getFechaInspeccion());
                obj.put("fecha_inspeccion", f1.getFecha());
                Fecha f2 = new Fecha(notificacionInspeccion.getHoraInspeccion());
                obj.put("hora_inspeccion", f2.getHora() + ":" + f2.getMinuto());
                obj.put("flag_inspeccion_ejecutada", notificacionInspeccion.getFlagInspeccionEjecutada());
                obj.put("flag_exiten_fugas", notificacionInspeccion.getFlagExitenFugas());
                obj.put("flag_eps_culpable", notificacionInspeccion.getFlagEpsCulpableInspeccionNoEjecutada());
                rpta.setData(obj.toString());
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("INSPECCI&Oacute;N N&deg; " + num_notificacion + " ENCONTRADA");
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("INSPECCI&Oacute;N N&deg; " + num_notificacion + " NO ENCONTRADA");
            }

        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
        }

        return JSONSerializer.toJSON(rpta).toString();

    }

    @RequestMapping(value = "registrarResultadoInspeccion.htm")
    public @ResponseBody
    String registrarResultadoInspeccion(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta rpta = new TO_Respuesta();
        Long num_notificacion = Long.parseLong(req.getParameter("nro_notificacion"));
        Boolean flag_inspeccion_ejecutada = req.getParameter("flag_inspeccion_ejecutada").equalsIgnoreCase("null") ? null : Boolean.parseBoolean(req.getParameter("flag_inspeccion_ejecutada"));
        Boolean flag_exiten_fugas = req.getParameter("flag_exiten_fugas").equalsIgnoreCase("null") ? null : Boolean.parseBoolean(req.getParameter("flag_exiten_fugas"));
        Boolean flag_eps_culpable = req.getParameter("flag_eps_culpable").equalsIgnoreCase("null") ? null : Boolean.parseBoolean(req.getParameter("flag_eps_culpable"));

        try {
            TbNotificacionInspeccion notificacionInspeccion = delegateMedicion.buscarTbNotificacion(num_notificacion);
            notificacionInspeccion.setFlagEpsCulpableInspeccionNoEjecutada(flag_eps_culpable);
            notificacionInspeccion.setFlagExitenFugas(flag_exiten_fugas);
            notificacionInspeccion.setFlagInspeccionEjecutada(flag_inspeccion_ejecutada);

            delegateMedicion.actualizarTbNotificacionInspeccion(notificacionInspeccion);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("NOTIFICACI&Oacute;N N&deg; " + num_notificacion + " ACTUALIZADA CORRECTAMENTE");

        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
        }

        return JSONSerializer.toJSON(rpta).toString();

    }

    @RequestMapping(value = "buscarParametros_CicloMedicion.htm")
    public @ResponseBody
    String buscarParametros_CicloMedicion(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int id_provincia = Util_Request.getInt(request, "idProvincia");
            int id_distrito = Util_Request.getInt(request, "idDistrito");
            int id_ciclo = Util_Request.getInt(request, "idCiclo");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            TbCicloMedicion cicloMedicion = delegateMedicion.buscarTbCicloMedicion(anio, mes, id_provincia, id_distrito, id_ciclo);
            if (cicloMedicion != null) {
                JSONObject obj = new JSONObject();
                obj.put("d1", cicloMedicion.getPorcCritDomestica());
                obj.put("d2", cicloMedicion.getPorcCritDomestica2());
                obj.put("social", cicloMedicion.getPorcCritSocial());
                obj.put("comercial", cicloMedicion.getPorcCritComercial());
                obj.put("industrial", cicloMedicion.getPorcCritIndustrial());
                obj.put("estatal", cicloMedicion.getPorcCritEstatal());
                obj.put("is_cerrado", cicloMedicion.getFlagCierre());
                rpta.setData(JSONSerializer.toJSON(obj).toString());
                if (cicloMedicion.getFlagCierre()) {
                    rpta.setMensaje("EL CICLO YA HA SIDO CERRADO, NO SE PUEDEN MODIFICAR LOS PORCENTAJES");
                    rpta.setId(TO_Respuesta.FRACASO);
                } else {
                    rpta.setMensaje("CICLO ENCONTRADO");
                    rpta.setId(TO_Respuesta.EXITO);
                }

            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO EXISTE EL CICLO DE MEDICI&Oacute;N ");
            }
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCION :" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();

    }

    @RequestMapping(value = "guardarParametros_CicloMedicion.htm")
    public @ResponseBody
    String guardarParametros_CicloMedicion(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int idProvincia = Util_Request.getInt(req, "idProvincia");
            int idDistrito = Util_Request.getInt(req, "idDistrito");
            int idCiclo = Util_Request.getInt(req, "idCiclo");
            int anio = Util_Request.getInt(req, "anio");
            int mes = Util_Request.getInt(req, "mes");
            int domestica1 = Util_Request.getInt(req, "domestica1");
            int domestica2 = Util_Request.getInt(req, "domestica2");
            int social = Util_Request.getInt(req, "social");
            int estatal = Util_Request.getInt(req, "estatal");
            int comercial = Util_Request.getInt(req, "comercial");
            int industrial = Util_Request.getInt(req, "industrial");
            TbCicloMedicion cicloMedicion = delegateMedicion.buscarTbCicloMedicion(anio, mes, idProvincia, idDistrito, idCiclo);
            if (cicloMedicion == null) {
                String cicloMedicionPK = mes + "-" + anio + "-" + idProvincia + "-" + idDistrito + "-" + idCiclo;
                throw new ExceptionComercial("EL CICLO DE MEDICI&Oacute;N(" + cicloMedicionPK + ") NO EXISTE");
            }
            if (cicloMedicion.getFlagCierre()) {
                throw new ExceptionComercial("EL CICLO YA HA SIDO CERRADO, NO SE PUEDEN MODIFICAR LOS PORCENTAJES");
            }
            cicloMedicion.setPorcCritComercial(comercial);
            cicloMedicion.setPorcCritDomestica(domestica1);
            cicloMedicion.setPorcCritDomestica2(domestica2);
            cicloMedicion.setPorcCritEstatal(estatal);
            cicloMedicion.setPorcCritIndustrial(industrial);
            cicloMedicion.setPorcCritSocial(social);
            delegateMedicion.actualizarTbCicloMedicion(cicloMedicion);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("PARAMETROS DE CRITICAS ACTUALIZADOS CORRECTAMENTE");
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ec.getMessage());
            verlog.warn("guardarParametros_CicloMedicion.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCION :" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();

    }

    @RequestMapping(value = "buscarSuministros_SinSecuenciaReparto.htm")
    public @ResponseBody
    String buscarSuministros_SinSecuenciaReparto(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idCiclo = Util_Request.getInt(request, "idCiclo");

            List<me_TableBeanBinding_SuministrosSinSecuenciaReparto> list = delegateMedicion.buscarSuministros_SinSecuenciaReparto(idProvincia, idDistrito, idCiclo);
            if (list.size() > 0) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(list).toString());
                respuesta.setMensaje("N&Uacute;MERO DE SUMINISTROS SIN SECUENCIA DE REPARTO: " + list.size());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO EXISTEN SUMINISTROS SIN SECUENCIA EN ESTE CICLO");
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarParametrosCriticasDefault.htm")
    public @ResponseBody
    String buscarParametrosCriticasDefault(ModelMap map, HttpServletRequest request, HttpServletResponse response) {
        TO_Respuesta respuesta = new TO_Respuesta();
        Integer idProvincia = Util_Request.getInt(request, "idProvincia");
        Integer idDistrito = Util_Request.getInt(request, "idDistrito");
        Integer idCiclo = Util_Request.getInt(request, "idCiclo");
        try {

            TbParametrosCriticasDefaultPK defaultPK = new TbParametrosCriticasDefaultPK(idProvincia, idDistrito, idCiclo);
            TbParametrosCriticasDefault tpcd = delegateMedicion.buscarParametrosCriticasDefault(defaultPK);

            if (tpcd != null) {
                JSONObject jsono = new JSONObject();
                jsono.put("porcDomI", tpcd.getPorcCritDomestica());
                jsono.put("porcDomII", tpcd.getPorcCritDomestica2());
                jsono.put("porcComercial", tpcd.getPorcCritComercial());
                jsono.put("porcIndustrial", tpcd.getPorcCritIndustrial());
                jsono.put("porcEstatal", tpcd.getPorcCritEstatal());
                jsono.put("porcSocial", tpcd.getPorcCritSocial());

                respuesta.setData(JSONSerializer.toJSON(jsono).toString());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE ENCONTRARON PAR&Aacute;METROS DE CR&Iacute;TICA");

            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
            }

        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N :" + ex.toString());
            verlog.warn(ex.toString(), ex);
        }

        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "guardarParametrosCriticasDefault")
    public @ResponseBody
    String guardarParametrosCriticasDefault(ModelMap map, HttpServletRequest request, HttpServletResponse response) {
        TO_Respuesta respuesta = new TO_Respuesta();
        Integer idProvincia = Util_Request.getInt(request, "idProvincia");
        Integer idDistrito = Util_Request.getInt(request, "idDistrito");
        Integer idCiclo = Util_Request.getInt(request, "idCiclo");
        Integer porcDomI = Util_Request.getInt(request, "porcDomI");
        Integer porcDomII = Util_Request.getInt(request, "porcDomII");
        Integer porcComercial = Util_Request.getInt(request, "porcComercial");
        Integer porcIndustrial = Util_Request.getInt(request, "porcIndustrial");
        Integer porcEstatal = Util_Request.getInt(request, "porcEstatal");
        Integer porcSocial = Util_Request.getInt(request, "porcSocial");

        try {
            TbParametrosCriticasDefaultPK defaultPK = new TbParametrosCriticasDefaultPK(idProvincia, idDistrito, idCiclo);
            TbParametrosCriticasDefault tpcd = delegateMedicion.buscarParametrosCriticasDefault(defaultPK);

            boolean guardar = false;

            if (tpcd == null) {
                tpcd = new TbParametrosCriticasDefault(defaultPK);
                guardar = true;
            }
            tpcd.setPorcCritDomestica(porcDomI);
            tpcd.setPorcCritDomestica2(porcDomII);
            tpcd.setPorcCritComercial(porcComercial);
            tpcd.setPorcCritIndustrial(porcIndustrial);
            tpcd.setPorcCritEstatal(porcEstatal);
            tpcd.setPorcCritSocial(porcSocial);

            if (guardar) {
                boolean guardarParametrosCriticasDefault = delegateMedicion.guardarParametrosCriticasDefault(tpcd);
                if (guardarParametrosCriticasDefault) {
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setMensaje("LOS PAR&Aacute;METROS DE CR&Iacute;TICA HAN SIDO GUARDADOS CORRECTAMENTE");
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("NO SE PUDO GUARDAR LOS PAR&Aacute;METROS DE CR&Iacute;TICA");
                }
            } else {
                boolean actualizarParametrosCriticasDefault = delegateMedicion.actualizarParametrosCriticasDefault(tpcd);
                if (actualizarParametrosCriticasDefault) {
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setMensaje("LOS PAR&Aacute;METROS DE CR&Iacute;TICA HAN SIDO MODIFICADO CORRECTAMENTE");
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("NO SE PUDO MODIFICAR LOS PAR&Aacute;METROS DE CR&Iacute;TICA");
                }
            }

        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N :" + ex.toString());
            verlog.warn(ex.toString(), ex);
        }

        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "eliminarParametrosCriticasDefault")
    public @ResponseBody
    String eliminarParametrosCriticasDefault(ModelMap map, HttpServletRequest request, HttpServletResponse response) {
        TO_Respuesta respuesta = new TO_Respuesta();
        Integer idProvincia = Util_Request.getInt(request, "idProvincia");
        Integer idDistrito = Util_Request.getInt(request, "idDistrito");
        Integer idCiclo = Util_Request.getInt(request, "idCiclo");
        try {

            TbParametrosCriticasDefaultPK defaultPK = new TbParametrosCriticasDefaultPK(idProvincia, idDistrito, idCiclo);
            TbParametrosCriticasDefault tpcd = delegateMedicion.buscarParametrosCriticasDefault(defaultPK);
            if (tpcd != null) {
                boolean eliminarParametrosCriticasDefault = delegateMedicion.eliminarParametrosCriticasDefault(tpcd);

                if (eliminarParametrosCriticasDefault) {
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setMensaje("SE ELIMIN&Oacute; LOS PAR&Aacute;METROS DE CR&Iacute;TICA");

                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("NO SE PUDO ELIMINAR LOS PAR&Aacute;METROS DE CR&Iacute;TICA");
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE ENCONTR&oacute; LOS PAR&Aacute;METROS DE CR&Iacute;TICA");
            }

        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N :" + ex.toString());
            verlog.warn(ex.toString(), ex);
        }

        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarSuministroParaAsignarVolumenDesagueSuministroFuentePropia.htm")
    public @ResponseBody
    String buscarSuministroParaAsignarVolumenDesagueSuministroFuentePropia(ModelMap modelo, HttpServletRequest request) throws Exception {
        Long num_inscricpion = Util_Request.getLong(request, "numInscripcion");
        DatosSuministroAsignarVolumen datosSuministroAsignarVolumen = null;
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            datosSuministroAsignarVolumen = delegateMedicion.buscarSuministroParaAsignarVolumenDesagueSuministroFuentePropia(num_inscricpion);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(datosSuministroAsignarVolumen).toString());
            respuesta.setMensaje("SUMINISTRO ENCONTRADO");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.getMessage());
            verlog.warn("buscarSuministroParaAsignarVolumenDesagueSuministroFuentePropia.htm --------- " + ec.getMessage(), ec);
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

    @RequestMapping(value = "asignarVolumenDesagueSuministroFuentePropia.htm")
    public @ResponseBody
    String asignarVolumenDesagueSuministroFuentePropia(ModelMap modelo, HttpServletRequest request) throws Exception {
        Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
        Integer volumenAsignar = Util_Request.getInt(request, "volumenAsignar");
        String idTipoVolumen = Util_Request.getString(request, "tipoVolumen");
        Integer duracionAsignacion = Util_Request.getInt(request, "duracionAsignacion");
        String motivoPromedioAsignado = Util_Request.getString(request, "motivoPromedioAsignado");
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            boolean confirmaActualizacion = delegateMedicion.asignarVolumenSuministroFuentePropia(numInscripcion, volumenAsignar, idTipoVolumen, duracionAsignacion, motivoPromedioAsignado);
            if (confirmaActualizacion) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE ASIGNÓ VOLUMEN A SUMINISTRO SATISFACTORIAMENTE");
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE PUDO ASIGNAR VOLUMEN A SUMINISTRO");
            }
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
            verlog.warn("asignarVolumenDesagueSuministroFuentePropia.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + ex.toString());
        }

        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarSuministroParaAsignarVolumen.htm")
    public @ResponseBody
    String buscarSuministroParaAsignarVolumen(ModelMap modelo, HttpServletRequest request) throws Exception {
        Long num_inscricpion = Util_Request.getLong(request, "numInscripcion");
        DatosSuministroAsignarVolumen datosSuministroAsignarVolumen = null;
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            datosSuministroAsignarVolumen = delegateMedicion.buscarSuministroParaAsignarVolumen(num_inscricpion);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(datosSuministroAsignarVolumen).toString());
            respuesta.setMensaje("SUMINISTRO ENCONTRADO");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.getMessage());
            verlog.warn("buscarSuministroParaAsignarVolumen.htm --------- " + ec.getMessage(), ec);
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

    @RequestMapping(value = "asignarVolumenSuministro.htm")
    public @ResponseBody
    String asignarVolumenSuministro(ModelMap modelo, HttpServletRequest request) throws Exception {
        Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
        Integer volumenAsignar = Util_Request.getInt(request, "volumenAsignar");
        String idTipoVolumen = Util_Request.getString(request, "tipoVolumen");
        Integer duracionAsignacion = Util_Request.getInt(request, "duracionAsignacion");
        String motivoPromedioAsignado = Util_Request.getString(request, "motivoPromedioAsignado");
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            boolean confirmaActualizacion = delegateMedicion.asignarVolumenSuministro(numInscripcion, volumenAsignar, idTipoVolumen, duracionAsignacion, motivoPromedioAsignado);
            if (confirmaActualizacion) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE ASIGNÓ VOLUMEN A SUMINISTRO SATISFACTORIAMENTE");
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE PUDO ASIGNAR VOLUMEN A SUMINISTRO");
            }
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
            verlog.warn("asignarVolumenSuministro.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + ex.toString());
        }

        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "obtenerRutasRepartoTO.htm")
    public @ResponseBody
    String obtenerRutasRepartoTO(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        List<TO_ObjetoTipo> listaRutas = new ArrayList<TO_ObjetoTipo>(1);
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idSectorComercial = Util_Request.getInt(request, "idSectorComercial");
            listaRutas = delegateMedicion.obtenerRutasRepartoTO(idProvincia, idDistrito, idSectorComercial);
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
        }
        return JSONSerializer.toJSON(listaRutas).toString();
    }

    @RequestMapping(value = "obtenerRutasLecturaTO.htm")
    public @ResponseBody
    String obtenerRutasLecturaTO(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        List<TO_ObjetoTipo> listaRutas = new ArrayList<TO_ObjetoTipo>(1);
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idSectorComercial = Util_Request.getInt(request, "idSectorComercial");
            listaRutas = delegateMedicion.obtenerRutasLecturaTO(idProvincia, idDistrito, idSectorComercial);
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
        }
        return JSONSerializer.toJSON(listaRutas).toString();
    }

    @RequestMapping(value = "buscarRutasAvanceMedicionPorSector.htm")
    public @ResponseBody
    String buscarRutasAvanceMedicionPorSector(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idCiclo = Util_Request.getInt(request, "idCiclo");
            int idSector = Util_Request.getInt(request, "idSector");
            TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, idProvincia, idDistrito, idCiclo));
            if (cronogramaFacturacion != null) {
                TbCicloMedicion tbCicloMedicion = delegateMedicion.buscarTbCicloMedicion(anio, mes, idProvincia, idDistrito, idCiclo);
                if (tbCicloMedicion != null) {
                    List<me_TableBeanBinding_Rutas_para_Criticar> lista = delegateMedicion.consultarRutasAvanceMedicionCriticas(anio, mes, idProvincia, idDistrito, idCiclo, idSector);

                    if (lista.size() > 0) {
                        rpta.setId(TO_Respuesta.EXITO);
                        rpta.setMensaje(lista.size() + " RUTA(S) ENCONTRADA(S)");
                        JSONObject obj = new JSONObject();
                        obj.put("data", JSONSerializer.toJSON(lista).toString());
                        obj.put("flag_ciclo_cerrado", tbCicloMedicion.getFlagCierre());
                        rpta.setData(obj.toString());
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO SE ENCONTRARON RUTAS PARA CRITICAR ");
                    }
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("NO SE ENCONTR&Oacute; CICLO MEDICI&Oacute;N ");
                }
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("EL CRONOGRAMA PARA ESTE CICLO NO HA SIDO ESTABLECIDO");
            }

        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "GenerarReporte_ConsultarCriticaLecturasSector.htm")
    public @ResponseBody
    String GenerarReporte_ConsultarCriticaLecturasSector(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {

        String cad = "";

        int id_provincia = Util_Request.getInt(req, "idProvincia");
        int id_distrito = Util_Request.getInt(req, "idDistrito");
        int id_sector = Util_Request.getInt(req, "idSector");
        int id_ciclo = Util_Request.getInt(req, "idCiclo");
        int anio = Util_Request.getInt(req, "anio");
        int mes = Util_Request.getInt(req, "mes");
        String tipo_archivo = req.getParameter("tipo_archivo");

        Map parametros = new HashMap();
        parametros.put("id_provincia", id_provincia);
        parametros.put("id_distrito", id_distrito);
        parametros.put("id_sector", id_sector);
        parametros.put("anio", anio);
        parametros.put("mes", mes);
        parametros.put("id_ciclo", id_ciclo);
        try {
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());

            if (tipo_archivo.equalsIgnoreCase("pdf")) {
                visualizarReporteWeb(tipo_archivo, parametros, "Rep_Me_Consultar_Criticas_Lecturas_Sector", req, res, null, false);
            }
        } catch (IOException ex) {
            verlog.warn(ex.toString(), ex);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
        return "#";
    }

    @RequestMapping(value = "buscarHistoricoLecturasCriticas.htm")
    public @ResponseBody
    String buscarHistoricoLecturasCriticas(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numInscripcion = Util_Request.getLong(request, "numSuministro");
            Integer idPeriodoAnio = Util_Request.getInt(request, "idPeriodoAnio");
            Integer idPeriodoMes = Util_Request.getInt(request, "idPeriodoMes");
            TbSuministro tbSuministro = null;
            TbCliente cliente = null;
            List<TableBeanBinding_HistoricoLecturasCriticas> listaHistorico = null;
            JSONObject objeto = new JSONObject();
            tbSuministro = this.delegateCatastro.consultarSuministro(numInscripcion);
            if (tbSuministro != null) {
                cliente = delegateCatastro.buscarPropietario(numInscripcion);
                listaHistorico = this.delegateMedicion.getHistoricoLecturasCriticas(numInscripcion, idPeriodoAnio, idPeriodoMes);
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SUMINISTRO ENCONTRADO");
                objeto.put("miTOHistoricoLecturasCriticasSuministro", JSONSerializer.toJSON(Utiles_Convert_Entidad_TO.convierteHistoricoLecturasCriticasSuministroATO(cliente, tbSuministro, listaHistorico)).toString());
                rpta.setData(JSONSerializer.toJSON(objeto.toString()).toString());
            }
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.getMessage());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("buscarSuministrosConImpedimento_CSIP_Cas.htm --------", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "GenerarReporte_SeguimientoLecturasCriticasSuministro.htm")
    public @ResponseBody
    String GenerarReporte_SeguimientoLecturasCriticasSuministro(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {

        String cad = "";

        Integer idPeriodoAnio = Util_Request.getInt(req, "idPeriodoAnio");
        Integer idPeriodoMes = Util_Request.getInt(req, "idPeriodoMes");
        Long numInscripcion = Util_Request.getLong(req, "numInscripcion");
        String tipo_archivo = req.getParameter("tipo_archivo");

        Map parametros = new HashMap();
        parametros.put("v_anio", idPeriodoAnio);
        parametros.put("v_mes", idPeriodoMes);
        parametros.put("v_num_inscripcion", numInscripcion);
        try {
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());

            if (tipo_archivo.equalsIgnoreCase("pdf")) {
                visualizarReporteWeb(tipo_archivo, parametros, "Rep_Med_SeguimientoCriticasLecturasSuministro", req, res, null, false);
            }
        } catch (IOException ex) {
            verlog.warn(ex.toString(), ex);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
        return "#";
    }
    private static Logger verlog = LoggerFactory.getLogger(ControladorMedicion.class);

    @Autowired
    ArchivosAvanceLecturas archivosAvanceLecturas;
    @Autowired
    ServicioSubirFicheros servicioSubirFicheros;

    @RequestMapping(value = "uploadArchivoAvanceLecturas0.htm")
    public @ResponseBody
    String uploadArchivoAvanceLecturas0(
            @RequestParam(value = "partes", defaultValue = "") Integer partes,
            @RequestParam(value = "extension", defaultValue = "") String extension
    ) {
        return archivosAvanceLecturas.generaArchivo(partes, extension);
    }

    @RequestMapping(value = "uploadArchivoAvanceLecturas1.htm")
    public @ResponseBody
    String uploadArchivoAvanceLecturas1(
            @RequestParam(value = "nombre") String p_nombre,
            @RequestParam(value = "parte") Integer p_parte,
            @RequestParam(value = "partes") Integer p_partes,
            @RequestParam(value = "datos") String p_datos
    ) {
        byte[] p_datos_decodificado = DatatypeConverter.parseBase64Binary(p_datos);
        archivosAvanceLecturas.asignarParte(p_nombre, p_parte, p_datos_decodificado);
        if (archivosAvanceLecturas.verificarCompleto(p_nombre)) {
            Path path = Paths.get(archivosAvanceLecturas.obtenerRutaFisica(p_nombre));
            try {
                Files.write(path, archivosAvanceLecturas.todos(p_nombre));
                SubirFicheroAvanceLecturas rpta = servicioSubirFicheros.procesarArchivoAvanceLecturas(archivosAvanceLecturas.obtenerRutaFisica(p_nombre));
                rpta.setSubidaExitosa(true);
                if (rpta.isSubidaExitosa()) {
//                    if (rpta.isArchivoProcesado()) {
//                        return JSONSerializer.toJSON(rpta).toString();
//                    } else {
//                        return JSONSerializer.toJSON(rpta).toString();
//                    }
                    JSONObject jsono = new JSONObject();
                    jsono.put("subidaExitosa", rpta.isSubidaExitosa());
                    jsono.put("archivoProcesado", rpta.isArchivoProcesado());
                    jsono.put("mensaje", rpta.getMensaje());
                    jsono.put("mensajeArchivoProcesado", rpta.getMensajeArchivoProcesado());
                    jsono.put("lecturaRechazo", Utiles_Convert_Entidad_TO.convierteLevantaLecturaRechazoATO(rpta.getLevantaLecturaRechazo()));
                    return jsono.toString();
                } else {
                    archivosAvanceLecturas.liberarMemoriaArchivo(p_nombre);
                    return "No se pudo subir el archivo :|";
                }
            } catch (IOException ex) {
                archivosAvanceLecturas.liberarMemoriaArchivo(p_nombre);
                ex.printStackTrace();
                verlog.warn("uploadArchivoAvanceLecturas1.htm", ex);
            }
        } else {
            return "true";
        }
        return "";
    }

    @RequestMapping(value = "buscarLecturaSuministroPeriodoParaCorregir.htm")
    public @ResponseBody
    String buscarLecturaSuministroPeriodoParaCorregir(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        TO_HistoricoLecturas tO_HistoricoLecturas = new TO_HistoricoLecturas();
        Long numInscripcion = null;
        try {
            numInscripcion = Util_Request.getLong(request, "numInscripcion");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            TbPeriodoPK tbPeriodoPK = new TbPeriodoPK(anio, mes);
            boolean permitirAnulados = false;
            TbSuministro tbSuministro = delegateCatastro.buscarSuministro(numInscripcion, permitirAnulados);
            if (tbSuministro != null) {
                TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo()));
                if (cronogramaFacturacion != null) {
                    TbCicloMedicion tbCicloMedicion = delegateMedicion.buscarTbCicloMedicion(anio, mes, tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo());
                    if (tbCicloMedicion != null) {
                        if (!tbCicloMedicion.getFlagConsumosGenerados()) {
                            Fecha ahora = new Fecha();
                            int diaInicioTomaLecturas = new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getDiaAnio();
                            int diaFinTomaLecturas = new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getDiaAnio();
                            int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
                            if (dia_actual >= diaInicioTomaLecturas && dia_actual <= diaFinTomaLecturas) {
                                tO_HistoricoLecturas = delegateMedicion.buscarLecturaSuministroPeriodoParaCorregir(numInscripcion, tbPeriodoPK);
                                if (tO_HistoricoLecturas != null) {
                                    tO_HistoricoLecturas.setNombreTitularSuministro(tbSuministro.getNombreTitularSuministro());
                                    tO_HistoricoLecturas.setVolumenPromedioSuministro((int) tbSuministro.getVolumenPromUlt());
                                    me_TableBeanBinding_DataLecturaAnteriorParaCriticar meAnteriorParaCriticar = this.delegateMedicion.obtenerDataLecturaAnteriorParaCriticar(tbPeriodoPK.getIdPeriodoAnio(), tbPeriodoPK.getIdPeriodoMes(), numInscripcion);
                                    if (meAnteriorParaCriticar != null) {
                                        tO_HistoricoLecturas.setMeAnteriorParaCriticar(meAnteriorParaCriticar);
                                    }
                                    rpta.setId(TO_Respuesta.EXITO);
                                    rpta.setMensaje("SE ENCONTR&Oacute; UN HIST&Oacute;RICO DE LECTURA");
                                    rpta.setData(JSONSerializer.toJSON(tO_HistoricoLecturas).toString());
                                } else {
                                    rpta.setId(TO_Respuesta.FRACASO);
                                    rpta.setMensaje("NO SE ENCONTR&Oacute; UN HIST&Oacute;RICO DE LECTURA");
                                }
                            } else {
                                if (dia_actual < diaInicioTomaLecturas) {
                                    rpta.setId(TO_Respuesta.FRACASO);
                                    rpta.setMensaje("NO PUEDE CORREGIR LECTURA PARA ESTE PERIODO DEL SUMINISTRO. DEBE HACERLO DESDE LA FECHA DE INICIO DE TOMA DE LECTURAS: " + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getFecha());
                                } else if (dia_actual > diaFinTomaLecturas) {
                                    rpta.setId(TO_Respuesta.FRACASO);
                                    rpta.setMensaje("NO PUEDE CORREGIR LECTURA PARA ESTE PERIODO DEL SUMINISTRO. DEBE HACERLO ANTES DE LA FECHA DE FIN DE TOMA DE LECTURAS: " + new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getFecha());
                                }
                            }
                        } else {
                            rpta.setId(TO_Respuesta.FRACASO);
                            rpta.setMensaje("YA SE HA GENERADO CONSUMOS PARA ESTE PERIODO");
                        }
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO SE ENCONTR&Oacute; CICLO MEDICI&Oacute;N ");
                    }

                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("EL CRONOGRAMA PARA ESTE CICLO NO HA SIDO ESTABLECIDO");
                }
            }

        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
            verlog.warn("buscarLecturaSuministroPeriodoParaCorregir.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "corregirLecturaOrigenPadron.htm")
    public @ResponseBody
    String corregirLecturaOrigenPadron(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            long numHistoricoLectura = Util_Request.getLong(request, "numHistoricoLectura");
            int nuevaLectura = Util_Request.getInt(request, "nuevaLectura");
            Date fechaNuevaLectura = Util_Request.getDate(request, "fechaNuevaLectura");
            Integer idImpedimento = Util_Request.getInt(request, "idImpedimento");
            Integer idObservacion = Util_Request.getInt(request, "idObservacion");
            delegateMedicion.corregirLecturaOrigenPadron(numHistoricoLectura, nuevaLectura, fechaNuevaLectura, idImpedimento, idObservacion);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE HA CORREGIDO LA LECTURA SATISFACTORIAMENTE");
        } catch (ExceptionAdministrarPadronLecturas ex) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ex.toString());
            verlog.warn("corregirLecturaOrigenPadron.htm ---", ex.toString(), ex);
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + ex.toString());
            verlog.warn("corregirLecturaOrigenPadron.htm ---", ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "verificarPreconsumosGenerados.htm")
    public @ResponseBody
    String verificarPreconsumosGenerados(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int id_provincia = Util_Request.getInt(request, "id_provincia");
            int id_distrito = Util_Request.getInt(request, "id_distrito");
            int id_ciclo = Util_Request.getInt(request, "id_ciclo");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            TbCicloMedicionPK pk = new TbCicloMedicionPK(anio, mes, id_provincia, id_distrito, id_ciclo);

            TbCicloMedicion cicloMedicion = delegateCatastro.buscarTbCicloMedicion(pk);
            if (cicloMedicion != null) {
                if (cicloMedicion.getFlagConsumosGenerados()) {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("YA SE HA GENERADO LOS CONSUMOS A ESTE CICLO");
                } else {
                    TbPeriodoEstadoDistrito estadoDistrito = delegateFacturacion.buscarPeriodoEstado(id_provincia, id_distrito, id_ciclo, anio, mes);
                    if (estadoDistrito != null) {
                        if (delegateMedicion.verificarAmbitoDistrito(id_provincia, id_distrito)) {
                            List<TbRutaAvanceMedicion> listaRutasNoCerradas = null;
                            TbPeriodoPK tbPeriodoPK = new TbPeriodoPK(anio, mes);
                            listaRutasNoCerradas = delegateMedicion.buscarTbRutasAvanceMedicionNoCerradas(id_provincia, id_distrito, id_ciclo, tbPeriodoPK);
                            if (listaRutasNoCerradas != null && !listaRutasNoCerradas.isEmpty()) {
                                int numRutasSector = 0;
                                int sectorComercial = -99;
                                int i = 0;
                                String mensajeRutasSinCerrar = "";
                                for (TbRutaAvanceMedicion tbRutaAvanceMedicion : listaRutasNoCerradas) {
                                    if (tbRutaAvanceMedicion.getIdSector() != sectorComercial) {
                                        if (i > 0) {
                                            mensajeRutasSinCerrar += " EN SECTOR " + sectorComercial + " HAY " + numRutasSector + " RUTAS SIN CERRAR.";
                                        }
                                        sectorComercial = tbRutaAvanceMedicion.getIdSector();
                                        numRutasSector = 0;
                                    }
                                    numRutasSector++;
                                    i++;
                                }
                                mensajeRutasSinCerrar += " EN SECTOR: " + sectorComercial + " HAY " + numRutasSector + " RUTAS SIN CERRAR.";
                                rpta.setId(TO_Respuesta.FRACASO);
                                rpta.setMensaje(mensajeRutasSinCerrar);
                            } else {
                                boolean preConsumosGenerados = this.delegateMedicion.verificarPreConsumosGenerados(anio, mes, id_provincia, id_distrito, id_ciclo);
                                JSONObject o = new JSONObject();
                                if (!preConsumosGenerados) {
                                    if (estadoDistrito.getPorcentajeAvanceProceso() == 100) {
                                        o.put("id_estado", Parametro.idProceso_TERMINADO.getInt());//TERMINADO
                                    } else if (estadoDistrito.getPorcentajeAvanceProceso() > 0) {
                                        o.put("id_estado", Parametro.idProceso_EN_CURSO.getInt());//SE ESTA GENERANDO
                                        o.put("porc_avance", estadoDistrito.getPorcentajeAvanceProceso());
                                    } else {
                                        o.put("id_estado", Parametro.idProceso_NO_INICIADO.getInt());//NO SE HA INICIADO
                                    }
                                    rpta.setId(TO_Respuesta.EXITO);
                                    rpta.setData(JSONSerializer.toJSON(o.toString()).toString());
                                } else {
                                    rpta.setId(TO_Respuesta.FRACASO);
                                    rpta.setMensaje("YA SE HA GENERADO LOS PRECONSUMOS A ESTE CICLO EN EL PERIODO " + mes + "-" + anio);
                                }
                            }

                        }
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO EXISTE PROGRAMACION DE CRONOGRAMA PARA ESTE CICLO");
                    }

                }
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTR&Oacute; CICLO MEDICI&Oacute;N");
            }
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
            verlog.warn("verificarPreconsumosGenerados.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            verlog.warn("EXCEPCTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:NO EXISTE CICLO EN ESTE DISTRITO " + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "generacionPreConsumosUsuariosConMedicion.htm")
    public @ResponseBody
    String generacionPreConsumosUsuariosConMedicion(ModelMap modelo, HttpServletRequest request) {

        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int id_provincia = Util_Request.getInt(request, "id_provincia");
            int id_distrito = Util_Request.getInt(request, "id_distrito");
            int id_ciclo = Util_Request.getInt(request, "id_ciclo");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            String usuario_responsable = ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername();
            boolean exito = procesosComerciales.tarea_generarPreConsumosUsuariosConMedicion(anio, mes, id_provincia, id_distrito, id_ciclo, usuario_responsable);
            if (exito) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("EL PROCESO DE GENERACION HA EMPEZADO ,ESTE PROCESO TOMARA ALGUNOS MINUTOS. ESPERE POR FAVOR...");

            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE PUEDE GENERAR SATISFACTORIAMENTE LOS PRECONSUMOS");

            }

        } catch (Exception e) {
            verlog.warn("EXCEPCI&Oacute;N=>", e);
            verlog.warn(e.toString(), e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
        }

        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "GenerarReporte_PreConsumosGeneradosUsuariosConMedicion.htm")
    public @ResponseBody
    String GenerarReporte_PreConsumosGeneradosUsuariosConMedicion(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        int id_provincia = Util_Request.getInt(req, "idProvincia");
        int id_distrito = Util_Request.getInt(req, "idDistrito");
        int id_ciclo = Util_Request.getInt(req, "idCiclo");
        int anio = Util_Request.getInt(req, "anio");
        int mes = Util_Request.getInt(req, "mes");

        Map parametros = new HashMap();
        parametros.put("id_provincia", id_provincia);
        parametros.put("id_distrito", id_distrito);
        parametros.put("anio", anio);
        parametros.put("mes", mes);
        parametros.put("id_ciclo", id_ciclo);
        try {
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            visualizarReporteWeb("xls", parametros, "Rep_Me_PreConsumosGeneradosLocalidadPeriodo", req, res, "PRECONSUMOS GENERADOS LOCALIDAD PERIODO", false);
        } catch (IOException ex) {
            verlog.warn(ex.toString(), ex);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
        return "#";
    }

    @RequestMapping(value = "verificarArchivoPadronLecturaDispRF.htm")
    public @ResponseBody
    String verificarArchivoPadronLecturaDispRF(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        TO_Respuesta rpta = new TO_Respuesta();
        Integer idProvincia = Util_Request.getInt(request, "idProvincia");
        Integer idDistrito = Util_Request.getInt(request, "idDistrito");
        Integer idCiclo = Util_Request.getInt(request, "idCiclo");
        Integer mes = Util_Request.getInt(request, "mes");
        Integer anio = Util_Request.getInt(request, "anio");
        try {
            TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, idProvincia, idDistrito, idCiclo));
            if (cronogramaFacturacion != null) {
                Fecha ahora = new Fecha();
                int diaInicioTomaLecturas = new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getDiaAnio();
                int diaFinTomaLecturas = new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getDiaAnio();
                int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
                if (dia_actual >= diaInicioTomaLecturas && dia_actual <= diaFinTomaLecturas) {
                    List<String> lista = delegateMedicion.generarArchivoTextoPadronLecturas(anio, mes, idProvincia, idDistrito, idCiclo);
                    if (lista.size() > 0) {
                        rpta.setId(TO_Respuesta.EXITO);
                        rpta.setMensaje("GENERACION DE PADRON PARA " + lista.size() + " SUMINISTROS ");
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO SE ENCONTRARON SUMINISTROS RELACIONADOS CON EL PADR&Oacute;N");
                    }
                } else {
                    if (dia_actual < diaInicioTomaLecturas) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO PUEDE EMITIR PADR&Oacute;N DE LECTURAS PARA ESTE PERIODO-DISTRITO-CICLO. DEBE EMITIRSE DESDE LA FECHA DE INICIO DE TOMA DE LECTURAS: " + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getFecha());
                    } else if (dia_actual > diaFinTomaLecturas) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO PUEDE EMITIR PADR&Oacute;N DE LECTURAS PARA ESTE PERIODO-DISTRITO-CICLO. DEBE EMITIRSE ANTES DE LA FECHA DE FIN DE TOMA DE LECTURAS: " + new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getFecha());
                    }
                }
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("EL CRONOGRAMA PARA ESTE CICLO NO HA SIDO ESTABLECIDO");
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

    @RequestMapping(value = "generarArchivoPadronLecturaDispRF.htm")
    public @ResponseBody
    String generarArchivoPadronLecturaDispRF(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        TO_Respuesta rpta = new TO_Respuesta();

        Integer idProvincia = Util_Request.getInt(request, "idProvincia");
        Integer idDistrito = Util_Request.getInt(request, "idDistrito");
        Integer idCiclo = Util_Request.getInt(request, "idCiclo");
        Integer mes = Util_Request.getInt(request, "mes");
        Integer anio = Util_Request.getInt(request, "anio");

        BufferedWriter bw;
        try {
            if (idProvincia != null) {
                String archivoComprimido = directorio_tmp + "archivos_toma_lecturas_" + anio + "_" + mes + "_" + idProvincia + "_" + idDistrito + "_" + idCiclo;

                File archComprimido = new File(archivoComprimido);
                String ruta = directorio_tmp + "archivos_toma_lecturas_" + anio + "_" + mes + "_" + idProvincia + "_" + idDistrito + "_" + idCiclo + ".TXT";
                File filePadron = new File(ruta);
                bw = new BufferedWriter(new FileWriter(filePadron));
                List<String> lista = delegateMedicion.generarArchivoTextoPadronLecturas(anio, mes, idProvincia, idDistrito, idCiclo);
                if (lista != null) {
                    int cantidadLecturas = lista.size();
                    int i = 0;
                    for (String s : lista) {
                        i++;
                        if (i == cantidadLecturas) {
                            bw.write(s);
                        } else {
                            bw.write(s + "\r\n");
                        }
                    }
                    bw.close();
                    if (filePadron != null && filePadron.exists()) {
                        verlog.info("ruta Archivo comprimir " + filePadron.getName());
                        String comando = "tar -C " + directorio_tmp + " -czvf " + archComprimido.getAbsolutePath() + ".tar.gz " + filePadron.getName();
                        Process process = Runtime.getRuntime().exec(comando);
                        process.waitFor();
                        filePadron.delete();
                    }
                    archivoComprimido += ".tar.gz";
                    enviarArchivoComprimidoWebMedicion(res, archivoComprimido);
                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setMensaje("SE GENER&Oacute; ARCHIVO EXITOSAMENTE");
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("NO SE ENCONTRARON SUMINISTROS PARA PADR&Oacute;N DE LECTURAS");
                }

            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE RECONOCIERON LOS DATOS ENVIADOS");
            }
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.getMessage());
        }
        return "#";
    }

    @RequestMapping(value = "buscarSuministroParaIngresarLectura.htm")
    public @ResponseBody
    String buscarSuministroParaIngresarLectura(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        Boolean tieneLecturaPorPadronSuministroPeriodo = Boolean.FALSE;
        TbPeriodoPK tbPeriodoPK = null;
        Boolean permitirAnulados = Boolean.FALSE;
        Long numInscripcion = null;
        TbSuministro tbSuministro = null;
        String idMedidorActualSuministro = null;
        try {
            numInscripcion = Util_Request.getLong(request, "numInscripcion");
            tbSuministro = delegateCatastro.buscarSuministro(numInscripcion, permitirAnulados);
            if (tbSuministro != null) {
                idMedidorActualSuministro = delegateCM.obtenerMedidorAsignadoSuministro(numInscripcion);
                if (idMedidorActualSuministro == null || idMedidorActualSuministro.isEmpty()) {
                    throw new ExceptionComercial("SUMINISTRO NO TIENE MEDIDOR ASIGNADO");
                }
                tbPeriodoPK = delegateMedicion.obtenerUltimoPeriodoMedicionSuministro(numInscripcion);
                tieneLecturaPorPadronSuministroPeriodo = delegateMedicion.tieneLecturaPorPadronSuministroPeriodo(numInscripcion, tbPeriodoPK);
                if (!tieneLecturaPorPadronSuministroPeriodo) {
                    TO_SuministroHeader buscarInfoSuministro = delegateCatastro.buscarInfoSuministro(numInscripcion);
                    buscarInfoSuministro.setNumMedidor(idMedidorActualSuministro);
                    me_TableBeanBinding_DataLecturaAnteriorParaCriticar meAnteriorParaCriticar = this.delegateMedicion.obtenerDataLecturaAnteriorParaCriticar(tbPeriodoPK.getIdPeriodoAnio(), tbPeriodoPK.getIdPeriodoMes(), numInscripcion);
                    if (meAnteriorParaCriticar != null) {
                        buscarInfoSuministro.setVolumenPromedioSuministro((int) tbSuministro.getVolumenPromUlt());
                        buscarInfoSuministro.setMeAnteriorParaCriticar(meAnteriorParaCriticar);
                    }
                    rpta.setData(JSONSerializer.toJSON(buscarInfoSuministro).toString());
                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setMensaje("NO SE ENCONTRÓ LECTURA POR ORIGEN PADRÓN DE LECTURAS. INGRESE LECTURA.");
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("SUMINISTRO YA TIENE LECTURA POR ORIGEN PADRÓN DE LECTURAS.");
                }
            }

        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
            verlog.warn("buscarSuministroParaIngresarLectura.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "ingresarLecturaSuministro.htm")
    public @ResponseBody
    String ingresarLecturaSuministro(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int lectura = Util_Request.getInt(request, "lectura");
            Date fechaLectura = Util_Request.getDate(request, "fechaLectura");
            Integer idImpedimento = Util_Request.getInt(request, "idImpedimento");
            Integer idObservacion = Util_Request.getInt(request, "idObservacion");
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            Boolean tieneLecturaPorPadronSuministroPeriodo = Boolean.FALSE;
            TbPeriodoPK tbPeriodoPK = null;
            Boolean permitirAnulados = Boolean.FALSE;
            String idMedidorActualSuministro = null;
            TbSuministro tbSuministro = null;
            tbSuministro = delegateCatastro.buscarSuministro(numInscripcion, permitirAnulados);
            if (tbSuministro != null) {
                idMedidorActualSuministro = delegateCM.obtenerMedidorAsignadoSuministro(numInscripcion);
                if (idMedidorActualSuministro == null || idMedidorActualSuministro.isEmpty()) {
                    throw new ExceptionComercial("SUMINISTRO NO TIENE MEDIDOR ASIGNADO");
                }
                tbPeriodoPK = delegateMedicion.obtenerUltimoPeriodoMedicionSuministro(numInscripcion);
                tieneLecturaPorPadronSuministroPeriodo = delegateMedicion.tieneLecturaPorPadronSuministroPeriodo(numInscripcion, tbPeriodoPK);
                if (!tieneLecturaPorPadronSuministroPeriodo) {
                    delegateMedicion.ingresarLecturaSuministro(numInscripcion, idMedidorActualSuministro, lectura, fechaLectura, idImpedimento, idObservacion, tbPeriodoPK);
                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setMensaje("SE HA INGRESADO LECTURA SATISFACTORIAMENTE");
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("SUMINISTRO YA TIENE LECTURA POR ORIGEN PADRÓN DE LECTURAS.");
                }
            }

        } catch (ExceptionAdministrarPadronLecturas ex) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ex.toString());
            verlog.warn("ingresarLecturaSuministro.htm ---", ex.toString(), ex);
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + ex.toString());
            verlog.warn("ingresarLecturaSuministro.htm ---", ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    private void enviarArchivoComprimidoWebMedicion(HttpServletResponse res, String fileName) {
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

    public String buscar_Rutas_Lectura(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idCiclo = Util_Request.getInt(request, "idCiclo");
            int idSector = Util_Request.getInt(request, "idSector");
            TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, idProvincia, idDistrito, idCiclo));
            if (cronogramaFacturacion != null) {
                Fecha ahora = new Fecha();
                int diaInicioTomaLecturas = new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getDiaAnio();
                int diaFinTomaLecturas = new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getDiaAnio();
                int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
                if (dia_actual >= diaInicioTomaLecturas && dia_actual <= diaFinTomaLecturas) {
                    TbCicloMedicion tbCicloMedicion = delegateMedicion.buscarTbCicloMedicion(anio, mes, idProvincia, idDistrito, idCiclo);
                    if (tbCicloMedicion != null) {
                        if (tbCicloMedicion.getFlagCierre()) {
                            rpta.setId(TO_Respuesta.FRACASO);
                            rpta.setMensaje("CICLO DE MEDICI&Oacute;N CERRADO ");
                        } else {
                            List<me_TableBeanBinding_Rutas_Lectura> lista = delegateMedicion.consultarRutasLecturaAvanceMedicion(anio, mes, idProvincia, idDistrito, idCiclo, idSector, Boolean.FALSE);
                            if (lista.size() > 0) {
                                rpta.setId(TO_Respuesta.EXITO);
                                rpta.setMensaje(lista.size() + " RUTAS ENCONTRADAS");
                                rpta.setData(JSONSerializer.toJSON(lista).toString());
                            } else {
                                rpta.setId(TO_Respuesta.FRACASO);
                                rpta.setMensaje("NO SE ENCONTRARON RUTAS DE LECTURA");
                            }
                        }
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO SE ENCONTR&Oacute; CICLO MEDICI&Oacute;N ");
                    }
                } else {
                    if (dia_actual < diaInicioTomaLecturas) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO PUEDE SUBIR LECTURAS PARA ESTE PERIODO-DISTRITO-CICLO. DEBE SUBIR DESDE LA FECHA DE INICIO DE TOMA DE LECTURAS: " + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getFecha());
                    } else if (dia_actual > diaFinTomaLecturas) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO PUEDE SUBIR LECTURAS PARA ESTE PERIODO-DISTRITO-CICLO. DEBE SUBIR ANTES DE LA FECHA DE FIN DE TOMA DE LECTURAS: " + new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getFecha());
                    }
                }
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("EL CRONOGRAMA PARA ESTE CICLO NO HA SIDO ESTABLECIDO");
            }

        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    public String buscarPeriodoWS(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String periodoActualOpen = delegateMedicion.isAbiertoPeriodoActual();
            boolean isOpenPeriodoActual = Boolean.parseBoolean(periodoActualOpen);
            int anioActual = 0;
            int mesActual = 0;
            List<TO_ObjetoTipo> listaAnio = new ArrayList<TO_ObjetoTipo>(1);
            List<TO_ObjetoTipo> listaMes = new ArrayList<TO_ObjetoTipo>(1);
            if (isOpenPeriodoActual) {
                TbPeriodo tbPeriodoActual = delegateMedicion.obtenerPeriodoActual();
                if (tbPeriodoActual != null) {
                    anioActual = tbPeriodoActual.getTbPeriodoPK().getIdPeriodoAnio();
                    mesActual = tbPeriodoActual.getTbPeriodoPK().getIdPeriodoMes();
                }
            }
            listaAnio = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(this.servicioListas.getListaAnio());
            listaMes = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(this.servicioListas.getListaMes());

            JSONObject objectJSON = new JSONObject();
            objectJSON.put("anioActual", anioActual);
            objectJSON.put("mesActual", mesActual);
            objectJSON.put("listaAnio", listaAnio);
            objectJSON.put("listaMes", listaMes);

            respuesta.setData(JSONSerializer.toJSON(objectJSON).toString());
            respuesta.setMensaje("PERIODO ENCONTRADO");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarPeriodoWS.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    public String envioDataPadronLecturasWS(HttpServletRequest request) {
        int id_provincia = Util_Request.getInt(request, "idProvincia");
        int id_distrito = Util_Request.getInt(request, "idDistrito");
        int id_ciclo = Util_Request.getInt(request, "idCiclo");
        int numRuta = Util_Request.getInt(request, "numRuta");
        int mes = Util_Request.getInt(request, "mes");
        int anio = Util_Request.getInt(request, "anio");
        int cant = 0;
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            List<me_TableBeanBinding_DataPadronLecturasWS> listaDataPadronLecturasWS = null;
            TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, id_provincia, id_distrito, id_ciclo));
            if (cronogramaFacturacion != null) {
                Fecha ahora = new Fecha();
                int diaInicioTomaLecturas = new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getDiaAnio();
                int diaFinTomaLecturas = new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getDiaAnio();
                int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
                if (dia_actual >= diaInicioTomaLecturas && dia_actual <= diaFinTomaLecturas) {
                    TbCicloMedicion tbCicloMedicion = delegateMedicion.buscarTbCicloMedicion(anio, mes, id_provincia, id_distrito, id_ciclo);
                    if (tbCicloMedicion != null) {
                        if (tbCicloMedicion.getFlagCierre()) {
                            rpta.setId(TO_Respuesta.FRACASO);
                            rpta.setMensaje("CICLO DE MEDICI&Oacute;N CERRADO ");
                        } else {
                            listaDataPadronLecturasWS = delegateMedicion.obtenerDataPadronLecturasWS(anio, mes, id_provincia, id_distrito, id_ciclo, numRuta);
                            if (listaDataPadronLecturasWS != null && !listaDataPadronLecturasWS.isEmpty()) {
                                rpta.setData(JSONSerializer.toJSON(listaDataPadronLecturasWS).toString());
                                rpta.setId(TO_Respuesta.EXITO);
                                rpta.setMensaje("GENERACION DE PADR&Oacute;N PARA " + cant + " SUMINISTROS ");
                            } else {
                                rpta.setId(TO_Respuesta.FRACASO);
                                rpta.setMensaje("NO SE ENCONTRARON SUMINISTROS RELACIONADOS CON LOS PAR&Aacute;METROS DE B&Uacute;SQUEDA");
                            }
                        }
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO SE ENCONTR&Oacute; CICLO MEDICI&Oacute;N ");
                    }

                } else {
                    if (dia_actual < diaInicioTomaLecturas) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO PUEDE EMITIR PADR&Oacute;N DE LECTURAS PARA ESTE PERIODO-DISTRITO-CICLO. DEBE EMITIRSE DESDE LA FECHA DE INICIO DE TOMA DE LECTURAS: " + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getFecha());
                    } else if (dia_actual > diaFinTomaLecturas) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO PUEDE EMITIR PADR&Oacute;N DE LECTURAS PARA ESTE PERIODO-DISTRITO-CICLO. DEBE EMITIRSE ANTES DE LA FECHA DE FIN DE TOMA DE LECTURAS: " + new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getFecha());
                    }
                }
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("EL CRONOGRAMA PARA ESTE CICLO NO HA SIDO ESTABLECIDO");
            }

        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    public String ingresarLecturaSuministroWS(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numHistoricoLectura = Util_Request.getLong(request, "numHistoricoLectura");
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            int lecturaDiametroMayor = Util_Request.getInt(request, "lecturaDiametroMayor");
            int lecturaDiametroMenor = Util_Request.getInt(request, "lecturaDiametroMenor");
            Date fechaLectura = Util_Request.getDate(request, "fechaLectura");
            Integer idImpedimento = Util_Request.getInt(request, "idImpedimento");
            Integer idObservacion = Util_Request.getInt(request, "idObservacion");
            String latitud = Util_Request.getString(request, "latitud");
            String longitud = Util_Request.getString(request, "longitud");
            String dniUsuario = Util_Request.getString(request, "dniUsuario");
            String idTipoCritica = Util_Request.getString(request, "idTipoCritica");
            Integer lecturaCriticada = Util_Request.getInt(request, "lecturaCriticada");
            JSONArray arrayUrls = JSONArray.fromObject(request.getParameter("listaUrls"));
            Boolean permitirAnulados = Boolean.FALSE;
            TbSuministro tbSuministro = null;
            TO_LecturaSuministro tO_LecturaSuministro;
            List<String> listaUrls = new ArrayList<String>(1);
            tbSuministro = delegateCatastro.buscarSuministro(numInscripcion, permitirAnulados);
            if (tbSuministro != null) {
                tO_LecturaSuministro = new TO_LecturaSuministro();
                tO_LecturaSuministro.setNumHistoricoLectura(numHistoricoLectura);
                tO_LecturaSuministro.setNumInscripcion(numInscripcion);
                tO_LecturaSuministro.setLecturaDiametroMayor(lecturaDiametroMayor);
                tO_LecturaSuministro.setLecturaDiametroMenor(lecturaDiametroMenor);
                tO_LecturaSuministro.setFechaLectura(fechaLectura);
                tO_LecturaSuministro.setIdImpedimento(idImpedimento);
                tO_LecturaSuministro.setIdObservacion(idObservacion);
                tO_LecturaSuministro.setLatitud(latitud);
                tO_LecturaSuministro.setLongitud(longitud);
                tO_LecturaSuministro.setDniUsuario(dniUsuario);
                tO_LecturaSuministro.setIdTipoCritica(idTipoCritica);
                tO_LecturaSuministro.setLecturaCriticada(lecturaCriticada);
                for (int i = 0; i < arrayUrls.size(); i++) {
                    JSONObject obj_ruta = arrayUrls.getJSONObject(i);
                    listaUrls.add(obj_ruta.getString("url"));
                }
                tO_LecturaSuministro.setListaUrls(listaUrls);
                delegateMedicion.ingresarLecturaSuministroWS(tO_LecturaSuministro);
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE HA INGRESADO LECTURA SATISFACTORIAMENTE");
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("SUMINISTRO NO ENCONTRADO");
            }

        } catch (ExceptionComercial ex) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ex.toString());
            verlog.warn("ingresarLecturaSuministro.htm ---", ex.toString(), ex);
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + ex.toString());
            verlog.warn("ingresarLecturaSuministro.htm ---", ex.toString(), ex);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarDataConsumoAtipicoOficio.htm")
    public @ResponseBody
    String buscarDataConsumoAtipicoOficio(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        DataInformeConsumoAtipico dataInformeConsumoAtipicoOficio = null;
        //List<TbPeriodo> listaPeriodos = null;
        try {
            //listaPeriodos = new ArrayList<TbPeriodo>();
            long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            String idTipoInformeT = Util_Request.getString(request, "idTipoInformeT");
            String idAreaResponsableT = Util_Request.getString(request, "idAreaResponsableT");
            Integer mes = Util_Request.getInt(request, "mes");
            Integer anio = Util_Request.getInt(request, "anio");
            /*String periodos = Util_Request.getString(request, "periodos");
            JSONArray jsona = JSONArray.fromObject(periodos);
            for (int i = 0; i < jsona.size(); i++) {
                JSONObject jSONObject = jsona.getJSONObject(i);
                listaPeriodos.add(new TbPeriodo(jSONObject.getInt("anio"), jSONObject.getInt("mes")));
            }*/
            dataInformeConsumoAtipicoOficio = delegateMedicion.buscarDataInformeConsumoAtipicoOficioIdentificacion(idTipoInformeT, idAreaResponsableT, numInscripcion, mes, anio);
            respuesta.setData(JSONSerializer.toJSON(dataInformeConsumoAtipicoOficio).toString());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SUMINISTRO " + numInscripcion + " ENCONTRADO EN LISTA DE VERIFICACIÓN, PROCEDA A REGISTRAR IDENTIFICACIÓN E INVESTIGACIÓN");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarDataConsumoAtipicoOficio.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "guardarIdentificacionInvestConsumoAtipico.htm")
    public @ResponseBody
    String guardarIdentificacionInvestConsumoAtipico(
            @RequestParam(required = false, defaultValue = "") String dataInformeConsumoAtipico) {
        TO_Respuesta rpta = new TO_Respuesta();
        JSONObject dataJsono;
        DataInformeConsumoAtipico informe;
        try {
            dataJsono = JSONObject.fromObject(dataInformeConsumoAtipico);
            informe = (DataInformeConsumoAtipico) JSONObject.toBean(dataJsono, getJsonConfigInformeConsumoAtipico());
            Funciones.aNullString(informe, true);
            delegateMedicion.guardarIdentificacionInvestConsumoAtipico(informe);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE REGISTRÓ IDENTIFICACIÓN E INVESTIGACIÓN DE CONSUMO ATÍPICO SATISFACTORIAMENTE.");
            rpta.setData(informe.getIdCorrIdentificacionConsumoAtipico().toString());
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION : " + ex.getMessage());
            verlog.warn("guardarIdentificacionInvestConsumoAtipico.htm", ex);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    private JsonConfig getJsonConfigInformeConsumoAtipico() {
        JsonConfig jsonConfig = new JsonConfig();
        jsonConfig.setRootClass(DataInformeConsumoAtipico.class);
        Map<String, Class> classMap = new HashMap<String, Class>();
        classMap.put("listaDataHistoricoConsumoAtipico", DataHistoricoConsumoAtipico.class);
        jsonConfig.setClassMap(classMap);
        return jsonConfig;
    }

    @RequestMapping(value = "imprimirInformeConsumoAtipico.htm")
    public @ResponseBody
    String imprimirInformeConsumoAtipico(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) throws ParseException, Exception {
        try {
            Long numInscripcion = Util_Request.getLong(req, "numInscripcion");
            Integer mes = Util_Request.getInt(req, "mes");
            Integer anio = Util_Request.getInt(req, "anio");
            String tipoInforme = Util_Request.getString(req, "tipoInforme");
            String area = Util_Request.getString(req, "area");
            Map parametros = new HashMap();
            parametros.put("num_inscripcion", numInscripcion);
            parametros.put("mes", mes);
            parametros.put("anio", anio);
            parametros.put("id_tipo_informe", tipoInforme);
            parametros.put("id_area", area);
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            visualizarReporteWeb("pdf", parametros, "Rep_Med_InformeOperacionalConsumoAtipico", req, res, "INFORME OPERACIONAL DE CONSUMO ATÍPICO POR " + Parametro.getTipoInformeConsumoAtipico(tipoInforme).getDescripcion(), false);
        } catch (Exception ex) {
            verlog.error("Error imprimirInformeConsumoAtipico", ex);
        }
        return "#";
    }

    @RequestMapping(value = "buscarRutasDeterminarConsumoAtipico.htm")
    public @ResponseBody
    String buscarRutasDeterminarConsumoAtipico(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idCiclo = Util_Request.getInt(request, "idCiclo");
            int idSector = Util_Request.getInt(request, "idSector");
            TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, idProvincia, idDistrito, idCiclo));
            if (cronogramaFacturacion != null) {
                Fecha ahora = new Fecha();
                int diaInicioTomaLecturas = new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getDiaAnio();
                int diaFacturacion = new Fecha(cronogramaFacturacion.getFechaFacturacion()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaFacturacion()).getDiaAnio();
                int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
                if (dia_actual >= diaInicioTomaLecturas && dia_actual <= diaFacturacion) {
                    TbCicloMedicion tbCicloMedicion = delegateMedicion.buscarTbCicloMedicion(anio, mes, idProvincia, idDistrito, idCiclo);
                    if (tbCicloMedicion != null) {
                        if (tbCicloMedicion.getFlagCierre()) {
                            rpta.setId(TO_Respuesta.FRACASO);
                            rpta.setMensaje("CICLO DE MEDICI&Oacute;N CERRADO ");
                            rpta.setData("");
                        } else {
                            Boolean hayCriticasSinLevantar = delegateMedicion.verificarHayCriticasSinLevantarCicloSector(anio, mes, idProvincia, idDistrito, idCiclo, idSector);
                            if (!hayCriticasSinLevantar) {
                                Boolean hayAtipicosRegistrados = delegateMedicion.verificarHayAtipicosRegistradosPeriodoProvDistCicloSector(anio, mes, idProvincia, idDistrito, idCiclo, idSector);
                                if (!hayAtipicosRegistrados) {
                                    rpta.setId(TO_Respuesta.EXITO);
                                    rpta.setMensaje("NO SE ENCONTRARON CRÍTICAS SIN LEVANTAR, PROCEDA A GENERAR LISTA DE LECTURAS ATÍPICAS");
                                    rpta.setData("");
                                } else {
                                    rpta.setId(TO_Respuesta.FRACASO);
                                    rpta.setMensaje("YA SE HAN REGISTRADO LECTURAS ATÍPICAS EN ESTE SECTOR");
                                    rpta.setData("imprimir");
                                }
                            } else {
                                rpta.setId(TO_Respuesta.FRACASO);
                                rpta.setMensaje("EXISTEN CRITICAS SIN LEVANTAR EN ESTE SECTOR");
                                rpta.setData("");
                            }
                        }
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO SE ENCONTR&Oacute; CICLO MEDICI&Oacute;N ");
                        rpta.setData("");
                    }
                } else {
                    if (dia_actual < diaInicioTomaLecturas) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO PUEDE GUARDAR LECTURAS ATÍPICAS, ESTAS DEBEN DETERMINARSE DESPUÉS LA FECHA DE INICIO DE TOMA DE LECTURAS: " + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getFecha());
                        rpta.setData("");
                    } else if (dia_actual > diaFacturacion) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO PUEDE GUARDAR LECTURAS ATIPICAS, ESTAS DEBEN DETERMINARSE ANTES DE LA FECHA DE FACTURACION: " + new Fecha(cronogramaFacturacion.getFechaFacturacion()).getFecha());
                        rpta.setData("");
                    }
                }
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("EL CRONOGRAMA PARA ESTE CICLO NO HA SIDO ESTABLECIDO");
                rpta.setData("");
            }
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
            rpta.setData("");
            e.printStackTrace();
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "generarListaAtipicosPorCicloSector.htm")
    public @ResponseBody
    String generarListaAtipicosPorCicloSector(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int idPeriodoAnio = Util_Request.getInt(request, "anio");
            int idPeriodoMes = Util_Request.getInt(request, "mes");
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idCiclo = Util_Request.getInt(request, "idCiclo");
            int idSector = Util_Request.getInt(request, "idSector");
            Integer cantidadAgregadas = delegateMedicion.guardarListaConsumosAtipicos(idPeriodoAnio, idPeriodoMes, idProvincia, idDistrito, idCiclo, idSector);
            if (cantidadAgregadas > 0) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE AGREGARON " + cantidadAgregadas + " LECTURAS ATÍPICAS");
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("SE AGREGARON " + cantidadAgregadas + " LECTURAS ATÍPICAS");
            }
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "imprimirListaConsumosAtipicos.htm")
    public @ResponseBody
    String imprimirListaConsumosAtipicos(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {

        String cad = "";

        int id_provincia = Util_Request.getInt(req, "idProvincia");
        int id_distrito = Util_Request.getInt(req, "idDistrito");
        int id_sector = Util_Request.getInt(req, "idSector");
        int id_ciclo = Util_Request.getInt(req, "idCiclo");
        int anio = Util_Request.getInt(req, "anio");
        int mes = Util_Request.getInt(req, "mes");
        String tipo_archivo = Util_Request.getString(req, "format");

        Map parametros = new HashMap();
        parametros.put("id_provincia", id_provincia);
        parametros.put("id_distrito", id_distrito);
        parametros.put("id_sector", id_sector);
        parametros.put("anio", anio);
        parametros.put("mes", mes);
        parametros.put("id_ciclo", id_ciclo);
        parametros.put("flag_excel", tipo_archivo.equals("xls"));
        try {
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            visualizarReporteWeb(tipo_archivo, parametros, "Rep_Med_ListaConsumosAtipicos", req, res, "LISTA_LECTURAS_ATIPICAS_DESPUES_DE_LEVANTAMIENTO_DE_CRITICAS", false);
        } catch (IOException ex) {
            verlog.warn(ex.toString(), ex);
        } catch (Exception ex) {
            ex.printStackTrace();
            verlog.warn(ex.toString(), ex);
        }
        return "#";
    }

    @RequestMapping(value = "buscarDataConsumoAtipicoNotificar.htm")
    public @ResponseBody
    String buscarDataConsumoAtipicoNotificar(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        DataInformeConsumoAtipico dataInformeConsumoAtipicoOficio = null;
        try {
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            String idTipoDocumentoNotificarT = Util_Request.getString(request, "idTipoDocumentoNotificarT");
            String idTipoInformeT = Util_Request.getString(request, "idTipoInformeT");
            String idAreaResponsableT = Util_Request.getString(request, "idAreaResponsableT");
            Integer mes = Util_Request.getInt(request, "mes");
            Integer anio = Util_Request.getInt(request, "anio");
            Parametro idTipoDocumento = Parametro.getTipoDocumentoNotificar(idTipoDocumentoNotificarT);

            dataInformeConsumoAtipicoOficio = delegateMedicion.buscarDataConsumoAtipicoNotificar(idTipoInformeT, idAreaResponsableT, numInscripcion, mes, anio, idTipoDocumento);
            respuesta.setData(JSONSerializer.toJSON(dataInformeConsumoAtipicoOficio).toString());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("CONSUMO ATÍPICO ENCONTRADO");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarDataConsumoAtipicoNotificar.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "buscarDataConsumoAtipicoInspeccion.htm")
    public @ResponseBody
    String buscarDataConsumoAtipicoInspeccion(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        DataInformeConsumoAtipico dataInformeConsumoAtipicoOficio = null;
        try {
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            String idTipoInformeT = Util_Request.getString(request, "idTipoInformeT");
            String idAreaResponsableT = Util_Request.getString(request, "idAreaResponsableT");
            Integer mes = Util_Request.getInt(request, "mes");
            Integer anio = Util_Request.getInt(request, "anio");
//            String idTipoInspeccionEnviado = Util_Request.getString(request, "idTipoInspeccion");
//            Parametro idTipoInspeccion = Parametro.getTipoInspeccionConsumoAtipico(idTipoInspeccionEnviado);

            dataInformeConsumoAtipicoOficio = delegateMedicion.buscarDataConsumoAtipicoInspeccion(idTipoInformeT, idAreaResponsableT, numInscripcion, mes, anio);
            respuesta.setData(JSONSerializer.toJSON(dataInformeConsumoAtipicoOficio).toString());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("CONSUMO ATÍPICO ENCONTRADO");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarDataConsumoAtipicoInspeccion.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "guardarInspeccionesConsumoAtipico.htm")
    public @ResponseBody
    String guardarInspeccionesConsumoAtipico(@RequestParam(required = false, defaultValue = "") String dataInspeccionesConsumoAtipico) {
        TO_Respuesta rpta = new TO_Respuesta();
        JSONObject dataJsono;
        DataInspeccionConsumoAtipico dataRecibida;
        try {
            dataJsono = JSONObject.fromObject(dataInspeccionesConsumoAtipico);
            dataRecibida = (DataInspeccionConsumoAtipico) JSONObject.toBean(dataJsono, getJsonConfigInspeccionesConsumoAtipico());
            Funciones.aNullString(dataRecibida, true);
            delegateMedicion.guardarInspeccionesConsumoAtipico(dataRecibida);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE REGISTRÓ INSPECCIÓN INTERNA Y EXTERNA DE CONSUMO ATÍPICO SATISFACTORIAMENTE.");
            rpta.setData("1");
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION : " + ex.getMessage());
            verlog.warn("guardarInspeccionesConsumoAtipico.htm", ex);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    private JsonConfig getJsonConfigInspeccionesConsumoAtipico() {
        JsonConfig jsonConfig = new JsonConfig();
        jsonConfig.setRootClass(DataInspeccionConsumoAtipico.class);
        Map<String, Class> classMap = new HashMap<String, Class>();
        classMap.put("dataInspeccionInternaConsumoAtipico", DataInspeccionInternaConsumoAtipico.class);
        classMap.put("dataInspeccionExternaConsumoAtipico", DataInspeccionExternaConsumoAtipico.class);
        jsonConfig.setClassMap(classMap);
        return jsonConfig;
    }

    @RequestMapping(value = "buscarDataConsumoAtipicoDecision.htm")
    public @ResponseBody
    String buscarDataConsumoAtipicoDecision(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        DataInformeConsumoAtipico dataInformeConsumoAtipicoOficio = null;
        try {
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            String idTipoInformeT = Util_Request.getString(request, "idTipoInformeT");
            String idAreaResponsableT = Util_Request.getString(request, "idAreaResponsableT");
            Integer mes = Util_Request.getInt(request, "mes");
            Integer anio = Util_Request.getInt(request, "anio");

            dataInformeConsumoAtipicoOficio = delegateMedicion.buscarDataConsumoAtipicoDecision(idTipoInformeT, idAreaResponsableT, numInscripcion, mes, anio);
            respuesta.setData(JSONSerializer.toJSON(dataInformeConsumoAtipicoOficio).toString());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("DECISIÓN DE CONSUMO ATÍPICO CALCULADA" + dataInformeConsumoAtipicoOficio.getMensaje());
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarDataConsumoAtipicoDecision.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "guardarDecisionConsumoAtipico.htm")
    public @ResponseBody
    String guardarDecisionConsumoAtipico(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            String idTipoInformeT = Util_Request.getString(request, "idTipoInformeT");
            String idAreaResponsableT = Util_Request.getString(request, "idAreaResponsableT");
            Integer mes = Util_Request.getInt(request, "mes");
            Integer anio = Util_Request.getInt(request, "anio");
            String idModalidadFacturacion = Util_Request.getString(request, "idModalidadFacturacion");
            Integer volumenFacturado = Util_Request.getInt(request, "volumenFacturado");
            String observaciones = Util_Request.getString(request, "observaciones");
            String idTipoDecisionCalculada = Util_Request.getString(request, "idTipoDecisionCalculada");
            Boolean flagTieneDecisionPromedio = Util_Request.getBoolean(request, "flagTieneDecisionPromedio");
            String idModalidadFaturacionCalculada = Util_Request.getString(request, "idModalidadFaturacionCalculada");
            Integer promedioConsumosMostrado = Util_Request.getInt(request, "promedioConsumosMostrado");
            Integer diferenciaLecturasMostrado = Util_Request.getInt(request, "diferenciaLecturasMostrado");
            Boolean flagModificarModalidad = Util_Request.getBoolean(request, "flagModificarModalidad");
            Boolean flagProcedimientoValido = Util_Request.getBoolean(request, "flagProcedimientoValido");
            Boolean flagVerificacionLectura = Util_Request.getBoolean(request, "flagVerificacionLectura");
            Boolean flagNotificacionInspeccionInternaExterna = Util_Request.getBoolean(request, "flagNotificacionInspeccionInternaExterna");
            Boolean flagAvisoNotificacionSegundaVisita = Util_Request.getBoolean(request, "flagAvisoNotificacionSegundaVisita");
            Boolean flagActaInspeccionInternaExterna = Util_Request.getBoolean(request, "flagActaInspeccionInternaExterna");
            Boolean flagNotificacionReparacionFugasNoVisibles = Util_Request.getBoolean(request, "flagNotificacionReparacionFugasNoVisibles");
            Boolean flagActaInspeccionFugasNoVisibles = Util_Request.getBoolean(request, "flagActaInspeccionFugasNoVisibles");
            delegateMedicion.guardarDecisionConsumoAtipico(numInscripcion, idTipoInformeT, idAreaResponsableT, mes, anio, idModalidadFacturacion, volumenFacturado, observaciones, idTipoDecisionCalculada, flagTieneDecisionPromedio, idModalidadFaturacionCalculada, promedioConsumosMostrado, diferenciaLecturasMostrado, flagModificarModalidad, flagProcedimientoValido, flagVerificacionLectura, flagNotificacionInspeccionInternaExterna, flagAvisoNotificacionSegundaVisita, flagActaInspeccionInternaExterna, flagNotificacionReparacionFugasNoVisibles, flagActaInspeccionFugasNoVisibles);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE REGISTRÓ DECISIÓN DE CONSUMO ATÍPICO SATISFACTORIAMENTE.");
            rpta.setData("1");
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION : " + ex.getMessage());
            verlog.warn("guardarDecisionConsumoAtipico.htm", ex);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "consultarReporteConsumosSuministro.htm")
    public @ResponseBody
    String consultarReporteConsumosSuministro(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        String cad = "";
        long numInscripcion = Util_Request.getLong(req, "numInscripcion");
        try {
            TbSuministro suministro = delegateCatastro.buscarSuministro(numInscripcion, true);
            if (suministro != null) {
                Map parametros = new HashMap();
                parametros.put("num_inscripcion", numInscripcion);
                parametros.put("dni_usuario", this.servicioUsuario.getDniUsuario());
                parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
                visualizarReporteWeb("pdf", parametros, "Rep_Me_ConsultarConsumosSuministro", req, res, null, false);
            } else {
                throw new RuntimeException("SUMINISTRO NO ENCONTRADO");
            }
        } catch (ExceptionComercial ex) {
            verlog.warn("ImprimirCuentaCorriente.htm ------- " + ex.toString(), ex);
        } catch (Exception ex) {
            verlog.warn("ImprimirCuentaCorriente.htm ------- " + ex.toString(), ex);
        } finally {
            return "#";
        }
    }

    @RequestMapping(value = "buscarSuministroPresionContinuidad")
    public @ResponseBody
    String buscarSuministroPresionContinuidad(ModelMap modelo, HttpServletRequest request) {
        // long numInscripcion = Util_Request.getLong(request, "numInscripcion");
        Integer idProvincia = Util_Request.getInt(request, "idProvincia");
        Integer idDistrito = Util_Request.getInt(request, "idDistrito");
        Integer idZonaCmr = Util_Request.getInt(request, "idZonaCmr");
        List<DataSuministrosZonaCmr> dataSuministrosZonaCmr = null;
        TO_Respuesta rpta = new TO_Respuesta();
        JSONObject jsono = new JSONObject();
        try {
            dataSuministrosZonaCmr = delegateMedicion.buscarDataSuministrosZonaCmr(idProvincia, idDistrito, idZonaCmr);
            rpta.setData(JSONSerializer.toJSON(dataSuministrosZonaCmr).toString());
            if (dataSuministrosZonaCmr.isEmpty()) {
                rpta.setMensaje("NO SE ENCONTRARON SUMINISTROS CON LOS PARAMETROS INGRESADOS");
                rpta.setId(TO_Respuesta.FRACASO);
            } else {
                rpta.setMensaje("DATA DE SUMINISTROS");
                rpta.setId(TO_Respuesta.EXITO);
            }

        } catch (ExceptionComercial ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.getMessage());
        } catch (Exception ex) {
            verlog.warn("buscarSuministroPresionContinuidad.htm ------- " + ex.toString(), ex);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "registrarPresionContinuidad.htm")
    public @ResponseBody
    String registrarPresionContinuidad(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            String numTipoZonaPC = Util_Request.getString(request, "numTipoZonaPC");
            BigDecimal continuidad = Util_Request.getBigDecimal(request, "continuidad");
            BigDecimal presion = Util_Request.getBigDecimal(request, "presion");
            Time hora = Util_Request.getHora(request, "horaLectura");
            Date fechaLectura = Util_Request.getDate(request, "fechaLectura");
            SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy");
            Integer anio = Integer.parseInt(sdf2.format(fechaLectura));
            TbPresionContinuidad presionContinuidad = new TbPresionContinuidad();
            presionContinuidad.setNumInscripcion(numInscripcion);
            presionContinuidad.setNumTipoZona(numTipoZonaPC);
            presionContinuidad.setPresion(presion);
            presionContinuidad.setContinuidad(continuidad);
            presionContinuidad.setFechaLectura(fechaLectura);
            presionContinuidad.setHoraLectura(hora);
            presionContinuidad.setIdUsuarioRegistro(this.servicioUsuario.getDniUsuario());
            String nombres = this.servicioUsuario.getUsuario().getApellidoPaterno() + " " + this.servicioUsuario.getUsuario().getApellidoMaterno() + " " + this.servicioUsuario.getUsuario().getNombres();
            presionContinuidad.setNombreUsuarioRegistro(nombres);
            presionContinuidad.setFechaRegistro(new Date());
            presionContinuidad.setMes((fechaLectura.getMonth() + 1));
            presionContinuidad.setAnio(anio);
            delegateMedicion.registrarPresionContinuidad(presionContinuidad);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE REGISTRÓ PRESION Y CONTINUIDAD PARA EL SUMINISTRO " + numInscripcion);
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION : " + ex.getMessage());
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    public String obtenerInfoSuministroParaSubirLectura(HttpServletRequest request) {
        int id_provincia = Util_Request.getInt(request, "idProvincia");
        int id_distrito = Util_Request.getInt(request, "idDistrito");
        int id_ciclo = Util_Request.getInt(request, "idCiclo");
        int numRuta = Util_Request.getInt(request, "numRuta");
        int mes = Util_Request.getInt(request, "mes");
        int anio = Util_Request.getInt(request, "anio");
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            me_TableBeanBinding_DataPadronLecturasWS infoSuministrosParaSubirLecturasWS = null;
            TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, id_provincia, id_distrito, id_ciclo));
            if (cronogramaFacturacion != null) {
                Fecha ahora = new Fecha();
                int diaInicioTomaLecturas = new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getDiaAnio();
                int diaFinTomaLecturas = new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getDiaAnio();
                int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
                if (dia_actual >= diaInicioTomaLecturas && dia_actual <= diaFinTomaLecturas) {
                    TbCicloMedicion tbCicloMedicion = delegateMedicion.buscarTbCicloMedicion(anio, mes, id_provincia, id_distrito, id_ciclo);
                    if (tbCicloMedicion != null) {
                        if (tbCicloMedicion.getFlagCierre()) {
                            rpta.setId(TO_Respuesta.FRACASO);
                            rpta.setMensaje("CICLO DE MEDICIÓN CERRADO ");
                        } else {
                            infoSuministrosParaSubirLecturasWS = delegateMedicion.obtenerInfoSuministrosParaSubirLecturasWS(anio, mes, id_provincia, id_distrito, id_ciclo, numRuta);
                            if (infoSuministrosParaSubirLecturasWS != null) {
                                rpta.setData(JSONSerializer.toJSON(infoSuministrosParaSubirLecturasWS).toString());
                                rpta.setId(TO_Respuesta.EXITO);
                                rpta.setMensaje("SUMINISTRO PARA TOMA DE LECTURAS");
                            } else {
                                rpta.setId(TO_Respuesta.FRACASO);
                                rpta.setMensaje("NO SE ENCONTRARON SUMINISTROS RELACIONADOS CON LOS PARÁMETROS DE BÚSQUEDA");
                            }
                        }
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO SE ENCONTRÓ CICLO MEDICIÓN ");
                    }

                } else {
                    if (dia_actual < diaInicioTomaLecturas) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO PUEDE EMITIR PADRÓN DE LECTURAS PARA ESTE PERIODO-DISTRITO-CICLO. DEBE EMITIRSE DESDE LA FECHA DE INICIO DE TOMA DE LECTURAS: " + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getFecha());
                    } else if (dia_actual > diaFinTomaLecturas) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO PUEDE EMITIR PADRÓN DE LECTURAS PARA ESTE PERIODO-DISTRITO-CICLO. DEBE EMITIRSE ANTES DE LA FECHA DE FIN DE TOMA DE LECTURAS: " + new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getFecha());
                    }
                }
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("EL CRONOGRAMA PARA ESTE CICLO NO HA SIDO ESTABLECIDO");
            }

        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    public String obtenerInfoSuministroParaSubirLecturaWS(HttpServletRequest request) {
        Long numSuministro = Util_Request.getLong(request, "numSuministro");
        int mes = Util_Request.getInt(request, "mes");
        int anio = Util_Request.getInt(request, "anio");
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            me_TableBeanBinding_DataPadronLecturasWS infoSuministroParaSubirLecturaWS = null;
            boolean permitirAnulados = false;
            TbSuministro tbSuministro = delegateCatastro.buscarSuministro(numSuministro, permitirAnulados);
            if (tbSuministro == null) {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("SUMINISTRO NO ENCONTRADO");
            } else {
                TbCronogramaFacturacion cronogramaFacturacion = delegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(anio, mes, tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo()));
                if (cronogramaFacturacion != null) {
                    Fecha ahora = new Fecha();
                    int diaInicioTomaLecturas = new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getDiaAnio();
                    int diaFinTomaLecturas = new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getDiaAnio();
                    int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
                    if (dia_actual >= diaInicioTomaLecturas && dia_actual <= diaFinTomaLecturas) {
                        TbCicloMedicion tbCicloMedicion = delegateMedicion.buscarTbCicloMedicion(anio, mes, tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo());
                        if (tbCicloMedicion != null) {
                            if (tbCicloMedicion.getFlagCierre()) {
                                rpta.setId(TO_Respuesta.FRACASO);
                                rpta.setMensaje("CICLO DE MEDICIÓN CERRADO");
                            } else {
                                infoSuministroParaSubirLecturaWS = delegateMedicion.obtenerInfoSuministroParaSubirLecturaWS(numSuministro, anio, mes);
                                if (infoSuministroParaSubirLecturaWS != null) {
                                    rpta.setData(JSONSerializer.toJSON(infoSuministroParaSubirLecturaWS).toString());
                                    rpta.setId(TO_Respuesta.EXITO);
                                    rpta.setMensaje("SUMINISTRO PARA TOMA DE LECTURAS");
                                } else {
                                    rpta.setId(TO_Respuesta.FRACASO);
                                    rpta.setMensaje("NO SE ENCONTRÓ SUMINISTRO RELACIONADO CON LOS PARÁMETROS DE BÚSQUEDA");
                                }
                            }
                        } else {
                            rpta.setId(TO_Respuesta.FRACASO);
                            rpta.setMensaje("NO SE ENCONTRÓ CICLO MEDICIÓN ");
                        }

                    } else {
                        if (dia_actual < diaInicioTomaLecturas) {
                            rpta.setId(TO_Respuesta.FRACASO);
                            rpta.setMensaje("NO PUEDE OBTENER INFORMACIÓN DE LECTURAS DEL SUMINISTRO PARA ESTE PERIODO-DISTRITO-CICLO. PUEDE OBTENERLA DESDE LA FECHA DE INICIO DE TOMA DE LECTURAS: " + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getFecha());
                        } else if (dia_actual > diaFinTomaLecturas) {
                            rpta.setId(TO_Respuesta.FRACASO);
                            rpta.setMensaje("NO PUEDE OBTENER INFORMACIÓN DE LECTURAS DEL SUMINISTRO PARA ESTE PERIODO-DISTRITO-CICLO. PUEDE OBTENERLA ANTES DE LA FECHA DE FIN DE TOMA DE LECTURAS: " + new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getFecha());
                        }
                    }
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("EL CRONOGRAMA PARA ESTE CICLO NO HA SIDO ESTABLECIDO");
                }
            }
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    public String levantarCriticaLecturaIndividual_WS(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            long numHistoricoLectura = Util_Request.getLong(request, "numHistoricoLectura");
            int nuevaLectura = Util_Request.getInt(request, "nuevaLectura");
            Date fechaNuevaLectura = Util_Request.getDate(request, "fechaNuevaLectura");
            Integer idImpedimento = Util_Request.getInt(request, "idImpedimento");
            Integer idObservacion = Util_Request.getInt(request, "idObservacion");
            String latitud = Util_Request.getString(request, "latitud");
            String longitud = Util_Request.getString(request, "longitud");
            String dniUsuario = Util_Request.getString(request, "dniUsuario");
            JSONArray arrayUrls = JSONArray.fromObject(request.getParameter("listaUrls"));
            List<String> listaUrls = new ArrayList<String>(1);
            TO_LecturaSuministro tO_LecturaSuministro = new TO_LecturaSuministro();
            tO_LecturaSuministro.setNumHistoricoLectura(numHistoricoLectura);
            tO_LecturaSuministro.setFechaNuevaLectura(fechaNuevaLectura);
            tO_LecturaSuministro.setNuevaLectura(nuevaLectura);
            tO_LecturaSuministro.setIdImpedimento(idImpedimento);
            tO_LecturaSuministro.setIdObservacion(idObservacion);
            tO_LecturaSuministro.setLatitud(latitud);
            tO_LecturaSuministro.setLongitud(longitud);
            tO_LecturaSuministro.setDniUsuario(dniUsuario);
            for (int i = 0; i < arrayUrls.size(); i++) {
                JSONObject obj_ruta = arrayUrls.getJSONObject(i);
                listaUrls.add(obj_ruta.getString("url"));
            }
            tO_LecturaSuministro.setListaUrls(listaUrls);
            this.delegateMedicion.levantarCriticaLecturaIndividual_WS(tO_LecturaSuministro);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE HA LEVANTADO LA CRITICA DE LECTURA, Y SE ACTUALIZÓ LA TABLA RUTA MEDICIÓN");
        } catch (ExceptionAdministrarPadronLecturas ex) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ex.toString());
            verlog.warn("levantarCriticaLecturaIndividual_WS.htm ---", ex.toString(), ex);
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + ex.toString());
            verlog.warn("levantarCriticaLecturaIndividual_WS.htm ---", ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }
    
    // METODOS PARA APP MOVIL
    
    // CARGAR ARCHIVO EXCEL CON FORMDATA
    @RequestMapping(value = "cargarArchivoExcelParaGenerarPadronSuministrosTomaLectura.htm")
    public @ResponseBody String cargarArchivoExcelParaGenerarPadronSuministrosTomaLectura(@RequestParam("archivo") MultipartFile archivo) { 
        TO_Respuesta rpta = new TO_Respuesta();        
        try {             
            System.out.println("==== cargarArchivoExcelParaGenerarPadronSuministrosTomaLectura");
            System.out.println("getName: " + archivo.getName()); System.out.println("getOriginalFilename: " + archivo.getOriginalFilename()); System.out.println("getContentType: " + archivo.getContentType());            
            
            StringBuilder csvData = new StringBuilder();
            InputStream inputStream = archivo.getInputStream();
            org.apache.poi.ss.usermodel.Workbook workbook = new XSSFWorkbook(inputStream);           
            System.out.println("CCC");
            Sheet sheet = workbook.getSheetAt(0);            
            System.out.println("sheet.getPhysicalNumberOfRows(): " + sheet.getPhysicalNumberOfRows());
            for (int j = 1; j < sheet.getPhysicalNumberOfRows(); j++) {                                        
                Row row = sheet.getRow(j);
                Long numInscripcion = 0L; String dniPersonaAsignada = "";
                for (int k = 0; k < row.getPhysicalNumberOfCells(); k++) {
                    Cell cell = row.getCell(k);                    
                    switch (k) {
                        case 0: numInscripcion = (long)(cell.getNumericCellValue()); System.out.println("numInscripcion: " + numInscripcion); break; 
//                        case 1: dniPersonaAsignada = cell.getStringCellValue(); System.out.println("dniPersonaAsignada_pk1: " + dniPersonaAsignada); break;   
//                        case 1: dniPersonaAsignada = String.valueOf(cell.getNumericCellValue()); System.out.println("dniPersonaAsignada_pk2: " + dniPersonaAsignada); break; 
                        case 1: dniPersonaAsignada = getCellValueAsString(cell); System.out.println("dniPersonaAsignada_pk3: " + dniPersonaAsignada); break;  
//                        case 1: dniPersonaAsignada = String.valueOf((long) cell.getNumericCellValue()); System.out.println("dniPersonaAsignada_pk4: " + dniPersonaAsignada); break; 
                        default:throw new Exception("NÚMERO DE CELDA NO ESPERADA"); 
                    }
                }
                csvData.append(numInscripcion.toString()).append("|").append(dniPersonaAsignada).append(";");  
            }  
            
            Object[] listaConCodigo = delegateMedicion.cargarArchivoExcelParaGenerarPadronSuministrosTomaLectura(csvData.toString());            
            Integer codigo = (Integer) listaConCodigo[0];
            List<TableBeanBinding_Excel_Suministros> lista = (List<TableBeanBinding_Excel_Suministros>) listaConCodigo[1];            
            if(codigo == 1){ // HAY SUMINISTROS OBSE1VADOS 
                System.out.println("=== hay SuministrosObservados");  
                rpta.setId(TO_Respuesta.FRACASO); 
                rpta.setData(JSONSerializer.toJSON(lista).toString());
                rpta.setMensaje("SE ENCONTRO " + lista.size() + " SUMINISTRO(S) OBSERVADO(S)");                                        
            }else{                
                System.out.println("=== no hay SuministrosObservados");                 
                rpta.setId(TO_Respuesta.EXITO); 
                rpta.setData(JSONSerializer.toJSON(lista).toString());
                rpta.setMensaje("SE CARGARON CORRECTAMENTE " + lista.size() + " SUMINISTROS");                       
            }                        
        } catch (ExceptionComercial e) {
            System.out.println("ExceptionComercial");            
            rpta.setId(TO_Respuesta.FRACASO);            
            rpta.setMensaje(e.toString()); 
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("cargarArchivoExcelParaGenerarPadronSuministrosTomaLectura", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    private static String getCellValueAsString(Cell cell) {
        switch (cell.getCellType()) {
            case Cell.CELL_TYPE_STRING:
                System.out.println("CELL_TYPE_STRING");
                return cell.getStringCellValue();
            case Cell.CELL_TYPE_NUMERIC:
                System.out.println("CELL_TYPE_NUMERIC");
                if (DateUtil.isCellDateFormatted(cell)) {
                    // Si la celda es una fecha, convierte a String en el formato deseado
                    return cell.getDateCellValue().toString();
                } else {
                    // Si es numerico, convierte a String sin notacion cientifica
                    return String.valueOf((long) cell.getNumericCellValue());
                }
            case Cell.CELL_TYPE_BOOLEAN:
                System.out.println("CELL_TYPE_BOOLEAN");
                return String.valueOf(cell.getBooleanCellValue());
            case Cell.CELL_TYPE_FORMULA:
                System.out.println("CELL_TYPE_FORMULA");
                // Evaluar la formula y obtener el valor como texto
                FormulaEvaluator evaluator = cell.getSheet().getWorkbook().getCreationHelper().createFormulaEvaluator();
                CellValue cellValue = evaluator.evaluate(cell);
                switch (cellValue.getCellType()) {
                    case Cell.CELL_TYPE_STRING:
                        return cellValue.getStringValue();
                    case Cell.CELL_TYPE_NUMERIC:
                        return String.valueOf((long) cellValue.getNumberValue());
                    case Cell.CELL_TYPE_BOOLEAN:
                        return String.valueOf(cellValue.getBooleanValue());
                    default:
                        return "";
                }
            case Cell.CELL_TYPE_BLANK:
                return "";
            default:
                return "";
        }
    }
    
    //=============== PADEON BASE Y PADRON DETALLE SUMINISTROS TOMA LECTURA ===============
    
    @RequestMapping(value = "registrarActualizarPadronSuministrosTomaLectura.htm")
    public @ResponseBody String registrarActualizarPadronSuministrosTomaLectura(HttpServletRequest request) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            System.out.println("======= registrarActualizarPadronSuministrosTomaLecture");
            String registrarActualizar = Util_Request.getString(request, "registrarActualizar");            
            Long idPadron = Util_Request.getLong(request, "idPadron");            
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");            
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");            
            String idPersonaAsignada = null; // Util_Request.getString(request, "idPersonaAsignada");            
            String nombrePadron = Util_Request.getString(request, "nombrePadron");                        
            JSONArray jsonArraySuministros = JSONArray.fromObject(Util_Request.getString(request, "arraySuministros"));            
            TableBeanBinding_Padron_Suministros_Toma_Lectura tableBeanBinding_Padron_Suministros_Toma_Lectura = delegateMedicion.registrarActualizarPadronSuministrosTomaLectura(registrarActualizar, idPadron, idProvincia, idDistrito, idPersonaAsignada, nombrePadron, jsonArraySuministros);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(tableBeanBinding_Padron_Suministros_Toma_Lectura).toString());
            rpta.setMensaje("SE REGISTRO CORRECTAMENTE");  
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("registrarActualizarPadronSuministrosTomaLectura", e);
        }
        return JSONSerializer.toJSON(rpta).toString();    
    }
    
    @RequestMapping(value = "buscarPadronesSuministrosTomaLectura.htm")  
    public @ResponseBody String buscarPadronesSuministrosTomaLectura(HttpServletRequest request) throws Exception {              
        TO_Respuesta respuesta = new TO_Respuesta();
        try {            
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");            
            List<TableBeanBinding_Padron_Suministros_Toma_Lectura> lista = delegateMedicion.buscarPadronesSuministrosTomaLectura(idProvincia, idDistrito);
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
            verlog.warn("buscarPadronesSuministrosTomaLectura.htm", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "buscarPadronDetalleSuministrosTomaLectura.htm")
    public @ResponseBody String buscarPadronDetalleSuministrosTomaLectura(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {            
            Long idPadron = Util_Request.getLong(request, "idPadron");            
            List<TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura> lista = delegateMedicion.buscarPadronDetallesSuministrosTomaLectura(idPadron);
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
            verlog.warn("buscarPadronDetallesSuministrosTomaLectura.htm", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
}
