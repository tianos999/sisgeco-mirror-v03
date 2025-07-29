/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import cas.delegate.DelegateCAS;
import cas.recurso.ObjetoAccionNoRegistrada;
import cas.recurso.ObjetoRegistrarAccion;
import catastro.delegate.DelegateCatastro;
import comercial.entity.TbAccion;
import comercial.entity.TbAccionCliente;
import comercial.entity.TbCiclo;
import comercial.entity.TbCicloPK;
import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbFileExcelPadronMuestreo;
import comercial.entity.TbMedidor;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSuministro;
import comercial.entity.TbTipoClasificacionAccionArea;
import comercial.helper.Parametro;
import controlmedidores.delegate.GestionDelegate;
import exceptions.ExceptionAdministrarSolicitudes;
import exceptions.ExceptionComercial;
import exceptions.ExceptionRegistrarAccion;
import helper.Fecha;
import helper.Util_Request;
import helper.Utiles_Varios;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jakarta.persistence.NoResultException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jxl.CellView;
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
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.ServletRequestBindingException;
import org.springframework.web.bind.ServletRequestUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import pojo.entity.CAS_TableBeanBinding_AccionesBySistemaFechaRegistro;
import pojo.SolicitudAtencion;
import pojo.entity.TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion;
import pojo.entity.TableBeanBinding_SuministroImpedimento;
import pojo.entity.cas_TableBeanBinding_BuscarAccionesConImpedimento;
import pojo.entity.me_TableBeanBinding_EmitirMuestreo;
import pojo.entity.me_TableBeanBinding_Previo_Muestreo;
import seguridad.servicios.ServicioUsuario;
import servicio.ServicioListas;
import to.TO_CargaTrabajo;
import to.TO_ImpedimentosSuministro;
import to.TO_Respuesta;
import to.TO_SeguimientoCargaTrabajo;
import to.TO_Consulta;
import comercial.entity.TbIncidenciaOperacional;
import org.springframework.web.multipart.MultipartFile;
import pojo.Desabastecimientos;

@Controller
@RequestMapping("/seguridadComercial")
public class ControladorCAS {

    private DelegateCAS delegateCAS;
    private DelegateCatastro delegateCatastro;
    private GestionDelegate delegateControlMedidores;
    private DelegateMedicion delegateMedicion;
    private String directorio_tmp;
    @Autowired
    private DelegateMAC delegateMAC;
    private ServicioListas servicioListas1;
    @Autowired
    private ServicioUsuario servicioUsuario;    
    private static Logger verlog = LoggerFactory.getLogger(ControladorCAS.class);

    public GestionDelegate getDelegateControlMedidores() {
        return delegateControlMedidores;
    }

    public void setDelegateControlMedidores(GestionDelegate delegateControlMedidores) {
        this.delegateControlMedidores = delegateControlMedidores;
    }
    
    
    public void setDelegateCAS(DelegateCAS delegateCAS) {
        this.delegateCAS = delegateCAS;
    }

    public DelegateCAS getDelegateCAS() {
        return delegateCAS;
    }

    public ServicioListas getServicioListas1() {
        return servicioListas1;
    }

    public void setServicioListas1(ServicioListas servicioListas1) {
        this.servicioListas1 = servicioListas1;
    }

    public DelegateCatastro getDelegateCatastro() {
        return delegateCatastro;
    }

    public void setDelegateCatastro(DelegateCatastro delegateCatastro) {
        this.delegateCatastro = delegateCatastro;
    }

    public DelegateMedicion getDelegateMedicion() {
        return delegateMedicion;
    }

    public void setDelegateMedicion(DelegateMedicion delegateMedicion) {
        this.delegateMedicion = delegateMedicion;
    }

    public void setDirectorio_tmp(String directorio_tmp) {
        this.directorio_tmp = directorio_tmp;
    }
    
    
    //*****************************************************************************************

    @RequestMapping(value = "generarCargaServSuminSinMedCateNoDom.htm")
    public @ResponseBody
    String generarCargaServSuminSinMedCateNoDom(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idProvincia = ServletRequestUtils.getRequiredIntParameter(request, "idProvincia");
            int idDistrito = ServletRequestUtils.getRequiredIntParameter(request, "idDistrito");
            String logUser = servicioUsuario.getDniUsuario();
            List<ObjetoRegistrarAccion> list = new ArrayList(1);
            JSONArray arraySuministros = JSONArray.fromObject(request.getParameter("dataSum"));
            for (int i = 0; i < arraySuministros.size(); i++) {
                JSONObject suministro = arraySuministros.getJSONObject(i);


                TbAccion tbAccion = new TbAccion();
                tbAccion.setFechaRegistro(Calendar.getInstance().getTime());
                tbAccion.setIdProvincia(idProvincia);
                tbAccion.setIdDistrito(idDistrito);
                tbAccion.setIdUsuario(logUser);
                tbAccion.setObservacion("");
                
                
                TbAccionCliente tbAccionCliente = new TbAccionCliente();
                TbSuministro tbSuministro = delegateCatastro.buscarSuministro_E(suministro.getLong("num_inscr"));
                tbAccionCliente.setTbSuministro(tbSuministro);
                tbAccionCliente.setDireccion(suministro.getString("dir"));
                tbAccionCliente.setNombreCliente(suministro.getString("nom_cli"));
                tbAccionCliente.setNumSolicitud(null);
                tbAccionCliente.setTbAccion(tbAccion);
                TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea = this.delegateCAS.getTipoAccionBySistemaIndividuales(5, 1020);

                ObjetoRegistrarAccion temp = new ObjetoRegistrarAccion();
                temp.setTbAccion(tbAccion);
                temp.setTbAccionCliente(tbAccionCliente);
                temp.setTbTipoClasificacionAccionArea(tbTipoClasificacionAccionArea);

                list.add(temp);

            }

            List<ObjetoAccionNoRegistrada> listNoRegistradas = this.delegateCAS.registrarAccionByLote(list);
            if (listNoRegistradas.size() == 0) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE GUARD&Oacute; SATISFACTORIAMENTE");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setData(JSONSerializer.toJSON(listNoRegistradas).toString());
                respuesta.setMensaje("N&Uacute;MERO DE ACCIONES NO REGISTRADAS: " + listNoRegistradas.size());
            }

        } catch (ServletRequestBindingException srbe) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&;OacuteN :" + srbe.toString());
        } catch (Exception e) {
            
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&;OacuteN :" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "registrarOcurrencia.htm")
    public @ResponseBody
    String registrarOcurrencia(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            int codSistema = Util_Request.getInt(request, "codSistema");
            int codTipoAccion = Util_Request.getInt(request, "codTipoAccion");
            String direccion = Util_Request.getStringUpper(request, "direccion");
            String nombreCliente = Util_Request.getStringUpper(request, "nombreCliente");
            String codMedidor = Util_Request.getString(request, "codMedidor");
            Long nroSolicitud = Util_Request.getLong(request, "nroSolicitud");
            String observacion = Util_Request.getStringUpper(request, "observacion");
            String logUser = servicioUsuario.getDniUsuario();
            String idTipoService = Util_Request.getString(request, "idTipoService");
            Boolean flagConCargo = Util_Request.getBoolean(request, "flagConCargo");
            
            int idProvincia = 0;
            int idDistrito = 0;
            int idCiclo = 0;
            TbSuministro tbSuministro = null;
            if(numInscripcion != null){
                tbSuministro = delegateCatastro.buscarSuministro_E(numInscripcion);
                if(tbSuministro != null){
                    idProvincia = tbSuministro.getIdProvincia();
                    idDistrito = tbSuministro.getIdDistrito();
                    idCiclo = tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo();
                }
            }else if(nroSolicitud != null){
                TbSolicitudServicio tbSolicitudServicio = delegateMAC.buscarSolicitudServicio(nroSolicitud);
                if(tbSolicitudServicio != null){
                    idProvincia = tbSolicitudServicio.getIdProvincia();
                    idDistrito = tbSolicitudServicio.getIdDistrito();
                    idCiclo = 1;
                }else{
                    idProvincia = Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia());
                    idDistrito = Integer.parseInt(servicioUsuario.getUsuarioLogueadoDistrito());
                    idCiclo = 1;
                }
            }else{
                idProvincia = Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia());
                idDistrito = Integer.parseInt(servicioUsuario.getUsuarioLogueadoDistrito());
                idCiclo = 1;
            }
            if(codMedidor == null){//VERIFICANDO SI SUMINISTRO NO TIENE MEDIDOR
                if(numInscripcion != null){
                    codMedidor = this.delegateControlMedidores.obtenerMedidorAsignadoSuministro(numInscripcion);
                }
            }
            
            TbAccion tbAccion = new TbAccion();
            tbAccion.setFechaRegistro(Calendar.getInstance().getTime());
            tbAccion.setIdProvincia(idProvincia);
            tbAccion.setIdDistrito(idDistrito);
            if(idCiclo>0){
                tbAccion.setIdCiclo(idCiclo);
            }
            tbAccion.setIdUsuario(logUser);
            tbAccion.setObservacion(observacion);            
            tbAccion.setIdPeriodoAnio(delegateMedicion.obtenerPeriodoActual().getTbPeriodoPK().getIdPeriodoAnio());
            tbAccion.setIdPeriodoMes(delegateMedicion.obtenerPeriodoActual().getTbPeriodoPK().getIdPeriodoMes());
            tbAccion.setFlagPorOcurrencia(Boolean.TRUE);
            tbAccion.setIdTipoServiceT(idTipoService);
            tbAccion.setFlagConCargo(flagConCargo);
            
            TbAccionCliente tbAccionCliente = new TbAccionCliente();
            tbAccionCliente.setTbSuministro(tbSuministro);
            tbAccionCliente.setDireccion(direccion);
            tbAccionCliente.setNombreCliente(nombreCliente);
            tbAccionCliente.setIdMedidor(codMedidor);
            tbAccionCliente.setNumSolicitud(nroSolicitud);
            tbAccionCliente.setTbAccion(tbAccion);

            TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea = this.delegateCAS.getTipoAccionBySistemaIndividuales(codSistema, codTipoAccion);
          
            ObjetoRegistrarAccion objetoRegistrarAccion = new ObjetoRegistrarAccion();
            objetoRegistrarAccion.setTbAccion(tbAccion);
            objetoRegistrarAccion.setTbAccionCliente(tbAccionCliente);
            objetoRegistrarAccion.setTbTipoClasificacionAccionArea(tbTipoClasificacionAccionArea);
            boolean registraAccionIndividual = delegateCAS.registraAccionIndividual(objetoRegistrarAccion);
            if (registraAccionIndividual) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE GUARD&Oacute; ACCI&Oacute;N SATISFACTORIAMENTE");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("LA OCURRENCIA NO SE PUDO REGISTRAR");
            }
        } catch(ExceptionRegistrarAccion ec){
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
        }catch (ServletRequestBindingException srbe) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&;OacuteN :" + srbe.toString());
        } catch (Exception e) {
            e.printStackTrace();
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&;OacuteN :" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "upFileMasSumCAS.htm")
    public @ResponseBody
    String upFileMasSumCAS(ModelMap modelo, HttpServletRequest request) {
       return "";
    }
    @RequestMapping(value = "mostrarListaAccionesEnviar.htm")
    public @ResponseBody
    String cargarListaAcciones(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        Integer codigoSistema = Util_Request.getInt(request, "idSistema");
        String fechaRegistro = Util_Request.getString(request, "fechaRegistro");
        String codTipoAccion = Util_Request.getString(request, "codTipoAccion");
        int idProvincia = Util_Request.getInt(request, "idProvincia");
        int idDistrito = Util_Request.getInt(request, "idDistrito");
        int idCiclo = Util_Request.getInt(request, "idCiclo");
        String idTipoService = Util_Request.getString(request, "idTipoService");
        TO_CargaTrabajo cargaTrabajo;
        try {            
            cargaTrabajo = this.delegateCAS.getCargaTrabajoBySistemaFechaRegistroAccionNoEnviadas(codigoSistema, fechaRegistro, codTipoAccion!=null?Integer.parseInt(codTipoAccion):-1, idProvincia, idDistrito, idCiclo, idTipoService);
            if (cargaTrabajo != null) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("N&Uacute;MERO DE ACCIONES ENCONTRADAS: " + cargaTrabajo.getListaAcciones().size());
                respuesta.setData(JSONSerializer.toJSON(cargaTrabajo).toString());
            }else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO HAY ACCIONES REGISTRADAS CON DICHOS PAR&Aacute;METROS");
            }
        } catch (NoResultException e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
        } catch (Exception ex) {

            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
        }
        
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "generarReporteAccionesFechaRegistroSistema.htm")
    public @ResponseBody
    String GenerarReporteAccionesFechaRegistroSistema(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {

        String cad = "";
        
        String codigoSistema = req.getParameter("idSistema").toString().trim();
        String fechaRegistro = req.getParameter("fechaRegistro").toString().trim();

        Map parametros = new HashMap();
        parametros.put("COD_AREA", Integer.parseInt(codigoSistema));
        parametros.put("FECHA_INICIO", fechaRegistro);
        parametros.put("FECHA_FIN", fechaRegistro);
        
        try {
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
        visualizarReporteWeb("pdf", parametros, "Reporte_CAS_Acciones_Area_intervaloFechas_OrdenadoFechas", req, res, "LISTADO DE ACCIONES");
        
        return "#";
    }
    
    public void visualizarReporteWeb(String tipo_archivo, Map parametros, String nomReporte, HttpServletRequest req, HttpServletResponse res, String fileName) {
        try {
            String name = (fileName != null && fileName != "") ? fileName : "reporte";
            this.generarReporteWeb(tipo_archivo, parametros, nomReporte + ".jasper", req, res, name);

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
            JasperPrint jasperPrint = delegateControlMedidores.generarReporte(reporte, params);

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
                response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\";");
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
            verlog.warn("ControladorCAS, generarReporteWeb()", ex);
        }
    }
    @RequestMapping(value = "buscarInfoMedidor_RegOcuCAS.htm")
    public @ResponseBody
    String buscarInfoMedidor_RegOcuCAS(ModelMap modelo, HttpServletRequest req) {

        TO_Respuesta respuesta = new TO_Respuesta();
        String idMedidor = Util_Request.getString(req, "id");
        Long num_inscripcion = Util_Request.getLong(req, "numInscr");
        JSONObject jsonObject = new JSONObject();
        try {
            TbMedidor obj = delegateControlMedidores.buscarMedidor(idMedidor);
            if (obj != null) {
                jsonObject.element("idMedidor", "" + obj.getIdMedidor());

                Long num_inscripcion_medidor = delegateControlMedidores.buscarSuministroAsignado(obj.getIdMedidor());
                jsonObject.element("numInscripcionUlt", "" + num_inscripcion_medidor);

                String idEstadoMedidorT = obj.getIdEstadoMedidorT();
                if (idEstadoMedidorT == null) {
                    throw new RuntimeException("FALTAN CAMPOS DEL MEDIDOR");
                }

                if (obj.getIdEstadoMedidorT().equals(Parametro.IdEstadoMedidorT_DESCARTADO.getVal())) {
                    respuesta.setMensaje("EL MEDIDOR SE ENCUENTRA "+Parametro.IdEstadoMedidorT_DESCARTADO.getDescripcion());
                    respuesta.setId(TO_Respuesta.FRACASO);
                } else {
                    if(num_inscripcion!=null){
                        if (num_inscripcion_medidor != null &&  (!num_inscripcion.equals(num_inscripcion_medidor))) {
                            respuesta.setMensaje("EL MEDIDOR ESTA ASIGNADO A OTRO SUMINISTRO");
                            respuesta.setId(TO_Respuesta.FRACASO);
                        } else {
                            respuesta.setMensaje("C&oacute;digo de Medidor encontrado");
                            respuesta.setId(TO_Respuesta.EXITO);
                        }
                    }else{
                        if (num_inscripcion_medidor != null) {
                            respuesta.setMensaje("EL MEDIDOR ESTA ASIGNADO A OTRO SUMINISTRO");
                            respuesta.setId(TO_Respuesta.FRACASO);
                        } else {
                            respuesta.setMensaje("C&oacute;digo de Medidor encontrado");
                            respuesta.setId(TO_Respuesta.EXITO);
                        }
                    }
                    
                }

            } else {
                respuesta.setMensaje("El Medidor No se Encuentra Registrado");
                respuesta.setId(TO_Respuesta.FRACASO);
                jsonObject.element("idMedidor", ""); 
            }

            respuesta.setData(JSONSerializer.toJSON(jsonObject).toString());
        } catch (RuntimeException e) {
            respuesta.setMensaje("EXCEPCI&Oacute;N " + e.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn(e.toString(), e);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }
    @RequestMapping(value = "buscarAccionesAnular.htm")
    public @ResponseBody
    String buscarAccionesAnular(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        JSONArray data = new JSONArray();
        List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> lista = null;
        try {
            int idArea = Util_Request.getInt(request, "area");
            int codAccion = Util_Request.getInt(request, "cod_accion");
            Long  numInscripcion = Util_Request.getLong(request, "num_inscripcion");
            String fechaRegistro = Util_Request.getString(request, "fecha_registro");
            boolean permitirAnulados = false;
            if(numInscripcion>0){
                TbSuministro tbSuministro = delegateCatastro.buscarSuministro(numInscripcion,permitirAnulados);
                if(tbSuministro==null){
                    throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
                }
                servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            }            
            lista = this.delegateCAS.getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcionForAnular(numInscripcion, codAccion, idArea, fechaRegistro);
            int numAcciones = 0;
            if (lista.size() > 0) {
                for (TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion temp : lista) {
                    JSONObject obj = new JSONObject();
                    obj.put("idAccion",temp.getIdAccion() );
                    obj.put("numInscripcion", temp.getNumInscripcion());
                    obj.put("direccion", temp.getDireccionCliente());
                    obj.put("nombre", temp.getNombreCliente());
                    obj.put("fechaRegistro", temp.getFechaRegistro());
                    obj.put("descTipoAccion",temp.getDescTipoAccion());
                    data.add(obj);
                    numAcciones++;
                }
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE ENCONTR&Oacute;: " + numAcciones + " ACCION(ES)");
                rpta.setData(data.toString());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTR&Oacute; ACCIONES");
            }

        } catch(ExceptionComercial ec){
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("" + ec.toString());
        }catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    @RequestMapping(value = "anularAcciones.htm")
    public @ResponseBody
    String anularAcciones(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        int contNoCerradas = 0;
        try {

            String string = Util_Request.getString(request, "accionesSelecc");
            String motivo = Util_Request.getString(request, "motivoAnulacion");
            JSONArray jsona = JSONArray.fromObject(string);
            Boolean seAnulo = null;
            List<Long> listaAccionesAnular = new ArrayList<Long>(1);
            for (int i = 0; i < jsona.size(); i++) {
                JSONObject jSONObject = jsona.getJSONObject(i);
                listaAccionesAnular.add(jSONObject.getLong("id"));
            }
            seAnulo = this.delegateCAS.AnularAccion(listaAccionesAnular, motivo, this.servicioUsuario.getDniUsuario());            
            if (seAnulo!=null && seAnulo) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE ANULÓ:" + listaAccionesAnular.size() + " ACCION(ES) CON &Eacute;XITO");
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ANULÓ: " + listaAccionesAnular.size() + " ACCION(ES) ");
            }
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    @RequestMapping(value = "buscarInfoSolicitud_RegOcuCAS.htm")
    public @ResponseBody
    String buscarInfoNumSolicitud_RegOcuCAS(ModelMap modelo, HttpServletRequest req) {

        TO_Respuesta respuesta = new TO_Respuesta();        
        Long numSolicitud = Util_Request.getLong(req, "num_sol");
        JSONObject jsonObject = new JSONObject();
        try {
            SolicitudAtencion  solicitudAtencion = delegateMAC.buscarDatosSolicitudAtencion(numSolicitud);
            respuesta.setMensaje("SOLICITUD ENCONTRADA");
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(solicitudAtencion).toString());
        } catch(ExceptionAdministrarSolicitudes eas){
            respuesta.setMensaje("" + eas.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
        }catch (RuntimeException e) {
            respuesta.setMensaje("" + e.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn(e.toString(), e);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }
    @RequestMapping(value = "GenerarReporteCas.htm")
    public @ResponseBody
    String GenerarReporteCas(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) throws IOException, Exception {
        String parametros_request = Util_Request.getString(req, "parametros");
        JSONArray array_parametros = JSONArray.fromObject(parametros_request);
        int nro_rep = Util_Request.getInt(req, "nro_rep");
        String format = Util_Request.getString(req, "format");
        Map parametros = Utiles_Varios.obtenerParametrosRequestFromArrayJSON(array_parametros);
        try {
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            parametros.put("formato",format);
            switch (nro_rep) {
                case 1:
                    visualizarReporteWeb(format, parametros, "Rep_Cas_AccionesEjecutadasPorPeriodo", req, res, "LISTADO DE TIPO ACCIONES EJECUTADAS");
                    break;    
                case 2:
                    parametros.put("v_cod_tipo_accion",parametros.get("v_cod_tipo_accion").toString().equals("-1") ?null:parametros.get("v_cod_tipo_accion"));
                    visualizarReporteWeb(format, parametros, "Rep_CasHistorialAcciones_1", req, res, "HISTORIAL ACCIONES POR SUMINISTRO");
                    break;
                case 3:
                    visualizarReporteWeb(format, parametros, "Rep_Cas_ClientesConImpedimento", req, res, "CLIENTES CON IMPEDIMENTO PERMANENTE");
                    break;
                case 4:
                    visualizarReporteWeb(format, parametros, "Rep_Cas_AccionesEjecutadasPorPeriodoDetalle", req, res, "LISTADO DE TIPO ACCIONES EJECUTADAS DETALLE");
                    break;
                case 5:
                    visualizarReporteWeb(format, parametros, "Rep_Cas_Incidencias_operacionales", req, res, "INCIDENCIAS OPERACIONALES");
                    break;    
            }
        } catch (Exception ex) {
            verlog.warn("GenerarReporteCas.htm", ex);
        }
        return "#";
    }
    @RequestMapping(value = "obtenerPrevioMuestreoGM_CAS.htm")
    public @ResponseBody
    String obtenerPrevioMuestreoGM_CAS(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idCiclo = Util_Request.getInt(request, "idCiclo");
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            int opcionGeneracionMuestreo = Util_Request.getInt(request, "opcionGeneracionMuestreo");
            List<me_TableBeanBinding_Previo_Muestreo> list = null;
            Long idMuestreo = delegateCAS.buscarIdMuestreoByIdPeriodoAnioMesIdTipoMuestreoT(anio, mes, idProvincia, idDistrito, idCiclo, opcionGeneracionMuestreo + "");
            if (idMuestreo != null) {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setData((idMuestreo).toString());
                respuesta.setMensaje("YA SE GENERÓ MUESTREO Nro " + idMuestreo + ", PUEDE DESCARGARLO");
            } else {
                switch (opcionGeneracionMuestreo) {
                    case 1:
                        list = this.delegateCAS.generarPrevioMuestraPadronLecturasMuestreo(anio, mes, idProvincia, idDistrito, idCiclo);
                        break;
                    case 2:
                        list = this.delegateCAS.generarPrevioMuestraRepartoRecibosMuestreo(anio, mes, idProvincia, idDistrito, idCiclo);
                        break;
                }
                if (list != null && !list.isEmpty()) {
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setData(JSONSerializer.toJSON(list).toString());
                    respuesta.setMensaje("N&Uacute;MERO DE MUESTRAS EN PREVIO MUESTREO: " + list.size());

                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setData(JSONSerializer.toJSON(null).toString());
                    respuesta.setMensaje("NO HAY MUESTRAS EN PREVIO MUESTREO");
                }
            }
        } catch (ExceptionComercial e) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setData(JSONSerializer.toJSON(null).toString());
            respuesta.setMensaje(e.toString());
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    @RequestMapping(value = "generarMuestreoGM_CAS.htm")
    public @ResponseBody
    String generarMuestreoGM_CAS(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        int contNoCerradas = 0;
        try {
            String string = Util_Request.getString(request, "suministrosParaMuestreo");
            JSONArray jsona = JSONArray.fromObject(string);           
            int anio = Util_Request.getInt(request, "anio");
            int mes = Util_Request.getInt(request, "mes");
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idCiclo = Util_Request.getInt(request, "idCiclo");
            String tipoMuestreo = Util_Request.getString(request, "tipoMuestreo");
            HashMap<Long, String> suministrosParaMuestreo = new HashMap<Long, String>();
            for (int i = 0; i < jsona.size(); i++) {
                JSONObject jSONObject = jsona.getJSONObject(i);
                suministrosParaMuestreo.put(jSONObject.getLong("numIncripcion"), jSONObject.getString("idMedidor"));
            }

            Long numMuestreoGenerado = delegateCAS.generarMuestreo(anio, mes, idProvincia, idDistrito, idCiclo, suministrosParaMuestreo, tipoMuestreo);
            if (numMuestreoGenerado != null) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE HA GENERADO MUESTREO Nro "+numMuestreoGenerado);
                rpta.setData(""+numMuestreoGenerado);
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
    @RequestMapping(value = "emitirMuestreo.htm")
    public @ResponseBody
    String emitirMuestreo(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        try {
            Long idMuestreo = Util_Request.getLong(request, "idMuestreo");
            String fileName = "";
            List<me_TableBeanBinding_EmitirMuestreo> lista = null;
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
            Date miDate = Calendar.getInstance().getTime();
            String nombreArchivo = "muestreo_" + idMuestreo + sdf.format(miDate) + "_.xls";
            fileName = directorio_tmp + nombreArchivo;
            lista = delegateCAS.emitirMuestreo(idMuestreo);
            if (lista != null && lista.size() > 0) {
                archivoExcelMuestreo(lista, request, res, fileName, false);
            }
            
            String comando = "tar -C " + directorio_tmp + " -czvf " + fileName + ".tar.gz " + nombreArchivo;
            Process process = Runtime.getRuntime().exec(comando);
            process.waitFor();
            archivoComprimidoDirectorioMuestreo(request, res, fileName + ".tar.gz");
            File archivoExcelPadron = new File(fileName);
            verlog.debug("ARCHIVO EXCEL ELIMINADO: " + archivoExcelPadron.delete());

        } catch (Exception ex) {
            verlog.warn("EXCEPCI&Oacute;N en emitirPadronLecturas(): ", ex);
        }

        return "#";
    }
    private void archivoComprimidoDirectorioMuestreo(HttpServletRequest req, HttpServletResponse res, String fileName) {
        try {
            File miFile = new File(fileName);
            res.setHeader("Content-Disposition", "attachment; filename=\"" + miFile.getName() + "\";");
            res.setContentType("application/x-gzip");

            FileInputStream fis = new FileInputStream(miFile);
            byte[] band = new byte[4096];
            int leidos=-1;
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
    private void archivoExcelMuestreo(List<me_TableBeanBinding_EmitirMuestreo> lista, HttpServletRequest req, HttpServletResponse res, String fileName, boolean enviarRed) {
        try {
            Long idMuestreo = Util_Request.getLong(req, "idMuestreo");
            int fuente01 = 10, fuente02 = 9;
            File miFile = new File(fileName);
            WritableWorkbook workbook = Workbook.createWorkbook(miFile);
            WritableSheet sheet = workbook.createSheet("muestreo_"+idMuestreo, 0);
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
            sheet.setColumnView(2, 40);
            sheet.setColumnView(3, 40);
            
            me_TableBeanBinding_EmitirMuestreo tbbem = lista.get(0);
            String tipoMuestreo = tbbem.getIdTipoMuestreo();
            if(tipoMuestreo.equals(Parametro.idTipoMuestreoT_TOMA_LECTURAS.getVal())){
                sheet.setColumnView(4, 15);
            }else{
                CellView cellView = new CellView();
                cellView.setHidden(Boolean.FALSE);
                sheet.setColumnView(4, cellView);
            }
            
            sheet.setColumnView(5, 15);

            sheet.setRowView(0, 500);
            sheet.setRowView(6, 430);

            Label labelTitulo = new Label(0, 0, "PADRON DE MUESTREO Nro "+idMuestreo, cfTitle);
            sheet.addCell(labelTitulo);
            sheet.mergeCells(0, 0, 5, 0);
            Label labelInfoProvincia = new Label(0, 1, "PROVINCIA", cfInfo);
            sheet.addCell(labelInfoProvincia);
            Label labelInfoDistrito = new Label(0, 2, "DISTRITO", cfInfo);
            sheet.addCell(labelInfoDistrito);
            Label labelInfoCiclo = new Label(0, 3, "CICLO", cfInfo);
            sheet.addCell(labelInfoCiclo);
            
            Label label2 = new Label(0, 6, "NUM SUMINISTRO", cf);
            sheet.addCell(label2);
            Label label3 = new Label(1, 6, "COD. CATASTRAL", cf);
            sheet.addCell(label3);
            Label label4 = new Label(2, 6, "DIRECCION", cf);
            sheet.addCell(label4);
            Label label5 = new Label(3, 6, "NOMBRE", cf);
            sheet.addCell(label5);
            Label label7 = new Label(4, 6, "MEDIDOR", cf);
            sheet.addCell(label7);
            Label label8 = new Label(5, 6, "RESULTADO", cf);
            sheet.addCell(label8);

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
            
            
            TbSuministro tbSuministro = delegateCatastro.buscarSuministro_E(tbbem.getNumInscripcion());
            int idProvincia = tbSuministro.getIdProvincia();
            int idDistrito = tbSuministro.getIdDistrito();
            TbCiclo tbCiclo = tbSuministro.getTbCiclo();            
            TbDistrito tbDistrito = delegateCatastro.buscarDistrito(new TbDistritoPK(idProvincia, idDistrito));
            Label labelProvincia = new Label(2, 1, tbDistrito.getTbProvincia().getDescripcionProvincia(), cfInfo);
            sheet.addCell(labelProvincia);
            sheet.addCell(new Label(1, 1, String.valueOf(idProvincia), cfInfo));
            Label labelDistrito = new Label(2, 2, tbDistrito.getDescripcionDistrito(), cfInfo);
            sheet.addCell(labelDistrito);
            sheet.addCell(new Label(1, 2, String.valueOf(idDistrito), cfInfo));
            Label labelCiclo = new Label(2, 3, tbCiclo.getDescripcion(), cfInfo);
            sheet.addCell(labelCiclo);
            sheet.addCell(new Label(1, 3, String.valueOf(tbCiclo.getTbCicloPK().getIdCiclo()), cfInfo));
            int i = 7;
            for (me_TableBeanBinding_EmitirMuestreo temp : lista) {
                Label etiqueta = new Label(0, i++, String.valueOf(temp.getNumInscripcion()), cf3);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirMuestreo temp : lista) {
                Label etiqueta = new Label(1, i++, temp.getCodCatastral(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirMuestreo temp : lista) {
                Label etiqueta = new Label(2, i++, temp.getDireccion(), cf4);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirMuestreo temp : lista) {
                Label etiqueta = new Label(3, i++, temp.getNombreCliente(), cf4);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirMuestreo temp : lista) {
                Label etiqueta = new Label(4, i++, temp.getIdMedidor(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (me_TableBeanBinding_EmitirMuestreo temp : lista) {
                Label etiqueta = new Label(5, i++, temp.getIdResultadoMuestraLlenar(), cf2);
                sheet.addCell(etiqueta);
            }           
            i = 7;
            for (me_TableBeanBinding_EmitirMuestreo temp : lista) {
                Label etiqueta = new Label(24, i++, String.valueOf(temp.getIdCorTbMuestreoMuestra()), WritableWorkbook.HIDDEN_STYLE);
                sheet.addCell(etiqueta);
            }

            TbFileExcelPadronMuestreo tbFileExcelPadronMuestreo = new TbFileExcelPadronMuestreo();
            tbFileExcelPadronMuestreo.setFlagProcesado(Boolean.FALSE);

            if (this.delegateCAS.guardarTbFileExcelPadronMuestreo(tbFileExcelPadronMuestreo)) {
                //System.out.println("tbFileExcelPadronLecturas.getIdArchivo(): " + tbFileExcelPadronLecturas.getIdArchivo());
                Label etiquetaIdentificadorArchivo = new Label(5, 2, tbFileExcelPadronMuestreo.getIdArchivo().toString(), WritableWorkbook.HIDDEN_STYLE);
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
                int leidos=-1;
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
    @RequestMapping(value = "enviarCargaTrabajoCas.htm")
    public @ResponseBody
    String enviarCargaTrabajoCas(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            String string = Util_Request.getString(request, "accionParaActualizar");
            JSONArray jsona = JSONArray.fromObject(string); 
            List<Long> accionesEnviar = new ArrayList<Long>(1);
            for (int i = 0; i < jsona.size(); i++) {
                JSONObject jSONObject = jsona.getJSONObject(i);
                accionesEnviar.add(jSONObject.getLong("idAccion"));
            }

            Fecha fechaEnvio = new Fecha();
            int  numAccionesEnviadas = this.delegateCAS.actualizandoFechaEnvioAcciones(accionesEnviar);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(""+fechaEnvio.getFecha());
            rpta.setMensaje("SE HA GENERADO ARCHIVO CARGA DE TRABAJO SATISFACTORIAMENTE");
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
    @RequestMapping(value = "generarArchivoCargaTrabajoGACT_CAS.htm",method = RequestMethod.POST)
    public @ResponseBody
    String generarArchivoCargaTrabajoGACT_CAS(ModelMap modelo, HttpServletRequest request, HttpServletResponse res) {
        try {
            String string = Util_Request.getString(request, "accionesEnviar");
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");
            Integer idCiclo = Util_Request.getInt(request, "idCiclo");
            JSONArray jsona = JSONArray.fromObject(string);
            String accionesEnviar ="";
            for (int i = 0; i < jsona.size(); i++) {
                    JSONObject jSONObject = jsona.getJSONObject(i);
                    accionesEnviar += jSONObject.getString("idAccion")+ (i==jsona.size()-1?"":",");
            }
            if(accionesEnviar.length()>0){
                List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> listaAccionesEnviar = this.delegateCAS.getListaDetalleAccionesEnviar(accionesEnviar);
                if(listaAccionesEnviar != null && !listaAccionesEnviar.isEmpty()){
                    String fileName = "";
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
                    Date miDate = Calendar.getInstance().getTime();
                    String nombreArchivo = "cargaTrabajo_" + sdf.format(miDate) + "_.xls";
                    fileName = directorio_tmp + nombreArchivo;
                    if (listaAccionesEnviar != null && listaAccionesEnviar.size() > 0) {
                        generarArchivoExcelCargaTrabajo(idProvincia, idDistrito, idCiclo, listaAccionesEnviar, request, res, fileName, false);
                    }
                    String comando = "tar -C " + directorio_tmp + " -czvf " + fileName + ".tar.gz " + nombreArchivo;
                    Process process = Runtime.getRuntime().exec(comando);
                    process.waitFor();
                    archivoComprimidoDirectorioMuestreo(request, res, fileName + ".tar.gz");
                    File archivoExcelPadron = new File(fileName);
                    verlog.info("ARCHIVO EXCEL ELIMINADO: " + archivoExcelPadron.delete());//Comentaraquino
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            verlog.warn("EXCEPTION", e);
        }
        return "#";
    }
    private List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> obtenerAccionesEnviar(List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> listaAccionesFechaRegistroSistema, List<Long> accionesEnviar){
        List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> listaAccionesEnviar = new ArrayList<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro>(1);
        for(Long idAccion : accionesEnviar){
            for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : listaAccionesFechaRegistroSistema){
                if(idAccion.equals(temp.getIdAccion())){
                    listaAccionesEnviar.add(temp);
                    break;
                }
            }

        }
        return listaAccionesEnviar;
    }
    private void generarArchivoExcelCargaTrabajo(Integer idProv, Integer idDist, Integer idCic, List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro>  lista, HttpServletRequest req, HttpServletResponse res, String fileName, boolean enviarRed) {
        try {
            int fuente01 = 10, fuente02 = 9;
            String dniOperador = this.servicioUsuario.getDniUsuario();
            File miFile = new File(fileName);
            WritableWorkbook workbook = Workbook.createWorkbook(miFile);
            WritableSheet sheet = workbook.createSheet("cargaTrabajoService", 0);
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
            sheet.setColumnView(1, 40);
            sheet.setColumnView(2, 40);
            sheet.setColumnView(3, 15); //COD. MEDIDOR 
            
            CAS_TableBeanBinding_AccionesBySistemaFechaRegistro tbbem = lista.get(0);
            sheet.setColumnView(4, 15);
            sheet.setColumnView(5, 50);
            sheet.setColumnView(6, 15);
            sheet.setColumnView(7, 20);
            sheet.setColumnView(8, 20);
            sheet.setColumnView(9, 20);
            sheet.setColumnView(10, 25);
            sheet.setColumnView(11, 80);
            sheet.setColumnView(12, 15);
            sheet.setColumnView(13, 25);
            sheet.setColumnView(14, 15);
            sheet.setColumnView(15, 25);
            sheet.setColumnView(16, 20);//Num. Papeleta
            if (tbbem.getCodTipoAccion() == Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt() || tbbem.getCodTipoAccion() == Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt() || tbbem.getCodTipoAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || tbbem.getCodTipoAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt() || tbbem.getCodTipoAccion() == Parametro.IdTipoAccion_LevantamientoConexionAguaVMA.getInt() || tbbem.getCodTipoAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesagueVMA.getInt()) {
                sheet.setColumnView(17, 20); //flag_adicionales
                sheet.setColumnView(18, 30); //tipo_pavimento_asfaltico m2
                sheet.setColumnView(19, 30); //tipo_pavimento_concreto m2
                sheet.setColumnView(20, 30); //tipo_pavimento_mixto m2
                sheet.setColumnView(21, 30); //tipo_pavimento_vereda_concreto m2
                sheet.setColumnView(22, 30); //tipo_pavimento_sardinel m2
                sheet.setColumnView(23, 30); //tipo_terreno_normal_longitud m
                sheet.setColumnView(24, 30); //tipo_terreno_normal_ancho m
                sheet.setColumnView(25, 30); //tipo_terreno_normal_altura m
                sheet.setColumnView(26, 30); //tipo_terreno_rocoso_longitud m
                sheet.setColumnView(27, 30); //tipo_terreno_rocoso_ancho m
                sheet.setColumnView(28, 30); //tipo_terreno_rocoso_altura m
                sheet.setColumnView(29, 30); //tipo_terreno_semirocoso_longitud m
                sheet.setColumnView(30, 30); //tipo_terreno_semirocoso_anchom
                sheet.setColumnView(31, 30); //tipo_terreno_semirocoso_altura m
                sheet.setColumnView(32, 30); //eliminacion_excedente_limpieza m3
            }
            if (tbbem.getCodTipoAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || tbbem.getCodTipoAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt() || tbbem.getCodTipoAccion() == Parametro.IdTipoAccion_LevantamientoConexionAguaVMA.getInt() || tbbem.getCodTipoAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesagueVMA.getInt()) {
                 sheet.setColumnView(33, 30); //tiene_retiro_caja(Medidor o Registro)
            }

            sheet.setRowView(0, 500);
            sheet.setRowView(6, 430);

            Label labelTitulo = new Label(0, 0, Parametro.idVerificarTituloArchivoCargaTrabajo.getDescripcion(), cfTitle);
            sheet.addCell(labelTitulo);
            sheet.mergeCells(0, 0, 11, 0);
            Label labelInfoProvincia = new Label(0, 1, "PROVINCIA", cfInfo);
            sheet.addCell(labelInfoProvincia);
            Label labelInfoDistrito = new Label(0, 2, "DISTRITO", cfInfo);
            sheet.addCell(labelInfoDistrito);
            Label labelInfoCiclo = new Label(0, 3, "CICLO", cfInfo);
            sheet.addCell(labelInfoCiclo);
            
            Label label2 = new Label(0, 6, "NUM SUMINISTRO", cf);
            sheet.addCell(label2);
            Label label3 = new Label(1, 6, "NOMBRE", cf);
            sheet.addCell(label3);
            Label label4 = new Label(2, 6, "DIRECCION", cf);
            sheet.addCell(label4);
            Label label41 = new Label(3, 6, "COD. MEDIDOR", cf);
            sheet.addCell(label41);
            Label label5 = new Label(4, 6, "COD. ACCION", cf);
            sheet.addCell(label5);
            Label label7 = new Label(5, 6, "TIPO ACCION", cf);
            sheet.addCell(label7);
            Label label8 = new Label(6, 6, "FECHA REGISTRO", cf);
            sheet.addCell(label8);
            Label label9 = new Label(7, 6, "NUM. PROG. CORTE", cf);
            sheet.addCell(label9);
            Label label10 = new Label(8, 6, "FECHA EJECUCION", cf);
            sheet.addCell(label10);
            Label label11 = new Label(9, 6, "COD. TIPO EJECUCION", cf);
            sheet.addCell(label11);
            Label label12 = new Label(10, 6, "COD. TIPO OBSERVACION", cf);
            sheet.addCell(label12);
            Label label13 = new Label(11, 6, "OBSERVACION EJECUCION", cf);
            sheet.addCell(label13);
            Label label14 = new Label(12, 6, "OPERARIO", cf);
            sheet.addCell(label14);
            Label label15 = new Label(13, 6, "COD. MEDIDOR ENCONTRADO", cf);
            sheet.addCell(label15);
            Label label16 = new Label(14, 6, "LECTURA", cf);
            sheet.addCell(label16);
            Label label17 = new Label(15, 6, "COD. IMPEDIMENTO LECTURA", cf);
            sheet.addCell(label17);
            Label label18 = new Label(16, 6, "NUM. PAPELETA", cf);
            sheet.addCell(label18);
            if (tbbem.getCodTipoAccion() == Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt() || tbbem.getCodTipoAccion() == Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt() || tbbem.getCodTipoAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || tbbem.getCodTipoAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt()) {
                Label label19 = new Label(17, 6, "TIENE_ADICIONALES", cf);
                sheet.addCell(label19);
                Label label20 = new Label(18, 6, "TIPO_PAVIMENTO_ASFALTICO_M2", cf);
                sheet.addCell(label20);
                Label label21 = new Label(19, 6, "TIPO_PAVIMENTO_CONCRETO_M2", cf);
                sheet.addCell(label21);
                Label label22 = new Label(20, 6, "TIPO_PAVIMENTO_MIXTO_M2", cf);
                sheet.addCell(label22);
                Label label23 = new Label(21, 6, "TIPO_PAVIMENTO_VEREDA_CONCRETO_M2", cf);
                sheet.addCell(label23);
                Label label24 = new Label(22, 6, "TIPO_PAVIMENTO_SARDINEL_M2", cf);
                sheet.addCell(label24);
                Label label25 = new Label(23, 6, "TIPO_TERRENO_NORMAL_LONGITUD_M", cf);
                sheet.addCell(label25);
                Label label26 = new Label(24, 6, "TIPO_TERRENO_NORMAL_ANCHO_M", cf);
                sheet.addCell(label26);
                Label label27 = new Label(25, 6, "TIPO_TERRENO_NORMAL_ALTURA_M", cf);
                sheet.addCell(label27);
                Label label28 = new Label(26, 6, "TIPO_TERRENO_ROCOSO_LONGITUD_M", cf);
                sheet.addCell(label28);
                Label label29 = new Label(27, 6, "TIPO_TERRENO_ROCOSO_ANCHO_M", cf);
                sheet.addCell(label29);
                Label label30 = new Label(28, 6, "TIPO_TERRENO_ROCOSO_ALTURA_M", cf);
                sheet.addCell(label30);
                Label label31 = new Label(29, 6, "TIPO_TERRENO_SEMIROCOSO_LONGITUD_M", cf);
                sheet.addCell(label31);
                Label label32 = new Label(30, 6, "TIPO_TERRENO_SEMIROCOSO_ANCHO_M", cf);
                sheet.addCell(label32);
                Label label33 = new Label(31, 6, "TIPO_TERRENO_SEMIROCOSO_ALTURA_M", cf);
                sheet.addCell(label33);
                Label label34 = new Label(32, 6, "ELIMINACION_EXCEDENTE_LIMPIEZA_M3", cf);
                sheet.addCell(label34);
            }
            if (tbbem.getCodTipoAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || tbbem.getCodTipoAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt()) {
                 Label label35 = new Label(33, 6, "RETIRO_CAJA", cf);
                sheet.addCell(label35);
            }
            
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
            
            
            TbAccion tbAccion = delegateCAS.findAccion(tbbem.getIdAccion());
            int idProvincia = tbAccion.getIdProvincia();
            int idDistrito = tbAccion.getIdDistrito();
            int idCiclo = tbAccion.getIdCiclo();
            TbCiclo tbCiclo = delegateCatastro.buscarTbCiclo(new TbCicloPK(idCiclo,idProvincia,idDistrito));
            TbDistrito tbDistrito = delegateCatastro.buscarDistrito(new TbDistritoPK(idProvincia, idDistrito));
            Label labelProvincia = new Label(2, 1, tbDistrito.getTbProvincia().getDescripcionProvincia(), cfInfo);
            sheet.addCell(labelProvincia);
            sheet.addCell(new Label(1, 1, String.valueOf(idProvincia), cfInfo));
            Label labelDistrito = new Label(2, 2, (idDist > 0 ? tbDistrito.getDescripcionDistrito() : "TODOS LOS DISTRITOS"), cfInfo);
            sheet.addCell(labelDistrito);
            sheet.addCell(new Label(1, 2, String.valueOf(idDist), cfInfo));
            Label labelCiclo = new Label(2, 3, (idCic > 0 ? tbCiclo.getDescripcion() : "TODOS LOS CICLOS"), cfInfo);
            sheet.addCell(labelCiclo);
            sheet.addCell(new Label(1, 3, String.valueOf(idCic), cfInfo));
            int i = 7;
            for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                Label etiqueta = new Label(0, i++, String.valueOf(temp.getNumInscripcion()), cf3);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                Label etiqueta = new Label(1, i++, temp.getNombreCliente(), cf4);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                Label etiqueta = new Label(2, i++, temp.getDireccionCliente(), cf4);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                Label etiqueta = new Label(3, i++, temp.getCodMedidor(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                Label etiqueta = new Label(4, i++, String.valueOf(temp.getCodTipoAccion()), cf3);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                Label etiqueta = new Label(5, i++, temp.getDescTipoAccion(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                Label etiqueta = new Label(6, i++, temp.getFechaRegistro(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                Label etiqueta = new Label(7, i++, temp.getNumProgramaCorte(), cf3);
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                Label etiqueta = new Label(8, i++, "", cf2); // FECHA DE EJECUCION
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                Label etiqueta = new Label(9, i++, "", cf2); // COD TIPO EJECUCION
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                Label etiqueta = new Label(10, i++, "", cf2); // COD TIPO OBSERVACION
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                Label etiqueta = new Label(11, i++, "", cf2); // OBSERVACION DE EJECUCION
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                Label etiqueta = new Label(12, i++, dniOperador, cf3); // OPERARIO
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                Label etiqueta = new Label(13, i++, "", cf2); // COD. MEDIDOR ENCONTRADO
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                Label etiqueta = new Label(14, i++, "", cf2); // LECTURA
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                Label etiqueta = new Label(15, i++, "", cf2); // COD. IMPEDIMENTO DE LECTURA
                sheet.addCell(etiqueta);
            }
            i = 7;
            for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                Label etiqueta = new Label(16, i++, "", cf2); // NUM. PAPELETA
                sheet.addCell(etiqueta);
            }
           
            if (tbbem.getCodTipoAccion() == Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt() || tbbem.getCodTipoAccion() == Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt() || tbbem.getCodTipoAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || tbbem.getCodTipoAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt()) {
                i = 7;
                for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                    Label etiqueta = new Label(17, i++, "", cf2); // TIENE_ADICIONALES
                    sheet.addCell(etiqueta);
                }
                i = 7;
                for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                    Label etiqueta = new Label(18, i++, "", cf2); // TIPO_PAVIMENTO_ASFALTICO_M2
                    sheet.addCell(etiqueta);
                }
                i = 7;
                for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                    Label etiqueta = new Label(19, i++, "", cf2); // TIPO_PAVIMENTO_CONCRETO_M2
                    sheet.addCell(etiqueta);
                }
                i = 7;
                for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                    Label etiqueta = new Label(20, i++, "", cf2); // TIPO_PAVIMENTO_MIXTO_M2
                    sheet.addCell(etiqueta);
                }
                i = 7;
                for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                    Label etiqueta = new Label(21, i++, "", cf2); // TIPO_PAVIMENTO_VEREDA_CONCRETO_M2
                    sheet.addCell(etiqueta);
                }
                i = 7;
                for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                    Label etiqueta = new Label(22, i++, "", cf2); // TIPO_PAVIMENTO_SARDINEL_M2
                    sheet.addCell(etiqueta);
                }
                i = 7;
                for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                    Label etiqueta = new Label(23, i++, "", cf2); // TIPO_TERRENO_NORMAL_LONGITUD_M
                    sheet.addCell(etiqueta);
                }
                i = 7;
                for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                    Label etiqueta = new Label(24, i++, "", cf2); // TIPO_TERRENO_NORMAL_ANCHO_M
                    sheet.addCell(etiqueta);
                }
                i = 7;
                for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                    Label etiqueta = new Label(25, i++, "", cf2); // TIPO_TERRENO_NORMAL_ALTURA_M
                    sheet.addCell(etiqueta);
                }
                i = 7;
                for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                    Label etiqueta = new Label(26, i++, "", cf2); // TIPO_TERRENO_ROCOSO_LONGITUD_M
                    sheet.addCell(etiqueta);
                }
                i = 7;
                for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                    Label etiqueta = new Label(27, i++, "", cf2); // TIPO_TERRENO_ROCOSO_ANCHO_M
                    sheet.addCell(etiqueta);
                }
                i = 7;
                for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                    Label etiqueta = new Label(28, i++, "", cf2); // TIPO_TERRENO_ROCOSO_ALTURA_M
                    sheet.addCell(etiqueta);
                }
                i = 7;
                for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                    Label etiqueta = new Label(29, i++, "", cf2); // TIPO_TERRENO_SEMIROCOSO_LONGITUD_M
                    sheet.addCell(etiqueta);
                }
                i = 7;
                for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                    Label etiqueta = new Label(30, i++, "", cf2); // TIPO_TERRENO_SEMIROCOSO_ANCHO_M
                    sheet.addCell(etiqueta);
                }
                i = 7;
                for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                    Label etiqueta = new Label(31, i++, "", cf2); // TIPO_TERRENO_SEMIROCOSO_ALTURA_M
                    sheet.addCell(etiqueta);
                }
                i = 7;
                for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                    Label etiqueta = new Label(32, i++, "", cf2); // ELIMINACION_EXCEDENTE_LIMPIEZA_M3
                    sheet.addCell(etiqueta);
                }
            }
            if (tbbem.getCodTipoAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || tbbem.getCodTipoAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt()) {
                i = 7;
                for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                    Label etiqueta = new Label(33, i++, "", cf2); // RETIRO_CAJA
                    sheet.addCell(etiqueta);
                }
            }
            i = 7;
            for (CAS_TableBeanBinding_AccionesBySistemaFechaRegistro temp : lista) {
                Label etiqueta = new Label(40, i++, String.valueOf(temp.getIdAccion()), WritableWorkbook.HIDDEN_STYLE);
                sheet.addCell(etiqueta);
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
                int leidos=-1;
                while ((leidos=fis.read(band)) != -1) {
                    res.getOutputStream().write(band,0,leidos);
                }
                res.getOutputStream().flush();
                res.getOutputStream().close();
                fis.close();
                if (miFile.exists()) {
                    verlog.debug("SE ELIMIN&Oacute; ARCHIVO EXCEL TEMPORAL: " + miFile.delete());//Comentaraqui
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            verlog.warn("EXCEPTION en archivoExcelPadronLecturas(): ", e);
        }
    }
    @RequestMapping(value = "buscarSuministrosConImpedimento_CSIP_Cas.htm")
    public @ResponseBody
    String buscarSuministrosConImpedimento_CSIP_Cas(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Integer idProvincia =  Util_Request.getInt(request, "idProvincia");
            Integer idDistrito =  Util_Request.getInt(request, "idDistrito");
            Integer idCiclo =  Util_Request.getInt(request, "idCiclo");
            Long numInscripcion = Util_Request.getLong(request, "numSuministro");
            Integer tipo_busq = Util_Request.getInt(request, "tipo_busq");
            String codigoImpedimento = Util_Request.getString(request, "idCodImpedimento");
            List<TableBeanBinding_SuministroImpedimento> lista = null;
            switch (tipo_busq) {
                case 1:
                    lista = delegateCAS.getListaSuministrosConImpedimentosByNumSuministro(numInscripcion);
                    break;
                case 2:
                    lista = delegateCAS.getListaSuministrosConImpedimentosByProvinciaDistritoCiclo(idProvincia, idDistrito, idCiclo,codigoImpedimento);
                    break;
            }

            JSONArray data = new JSONArray();
            JSONObject objeto = new JSONObject();
            String titular = "";
            if (lista != null && !lista.isEmpty()) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setData(JSONSerializer.toJSON(lista).toString());
                rpta.setMensaje("N&Uacute;MERO DE SUMINISTRO(S) ENCONTRADO(S): " + lista.size());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTRÓ SUMINISTRO(S) CON IMPEDIMENTO(S)");
            }
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("buscarSuministrosConImpedimento_CSIP_Cas.htm --------", e);
        }
         return JSONSerializer.toJSON(rpta).toString();
    }
    @RequestMapping(value = "buscarAccionesConImpedimentoSuministro.htm")
    public @ResponseBody
    String buscarAccionesConImpedimentoSuministro(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numInscripcion = Long.parseLong(request.getParameter("numInscripcion") == null ? "0" : request.getParameter("numInscripcion"));
            String nombreUsuarioSuministro = request.getParameter("nombreUsuarioSuministro");
            String tipoDocumento = Util_Request.getString(request, "tipoDocumento");
            String numeroDocumento = Util_Request.getString(request, "numeroDocumento");
            Integer tipo_busq = Util_Request.getInt(request, "tipo_busq");            
            Boolean anulados = Util_Request.getBoolean(request, "anulados");
            if (anulados == null) {
                anulados = true;
            }

//            System.out.println("" + anulados);
            List<cas_TableBeanBinding_BuscarAccionesConImpedimento> lista = null;
            List<cas_TableBeanBinding_BuscarAccionesConImpedimento> listaFiltrada = null;
            JSONObject resp = new JSONObject();
            switch (tipo_busq) {
                case 1:
                    lista = this.delegateCAS.getAccionesConImpedimentoSuministroNumSuministro(numInscripcion);
                    if (lista != null && !lista.isEmpty()) {
                        cas_TableBeanBinding_BuscarAccionesConImpedimento ca = lista.get(0);
                        if (!anulados && !ca.getHabilitado()) {
                            throw new ExceptionComercial("SUMINISTRO SE ENCUENTRA ANULADO");
                        }
                        resp.put("isMax", Boolean.FALSE);
                        resp.put("lista", lista);
                        rpta.setId(TO_Respuesta.EXITO);
                        rpta.setMensaje("SUMINISTRO ENCONTRADO");
                        rpta.setData(resp.toString());
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO SE ENCONTR&Oacute; SUMINISTRO");
                    }
                    break;
                case 3:
                    if (nombreUsuarioSuministro == null) {
                        nombreUsuarioSuministro = "";
                    }
                    lista = this.delegateCAS.getAccionesConImpedimentoSuministroNombreTitular(nombreUsuarioSuministro);
                    if (lista != null && !lista.isEmpty()) {
                        listaFiltrada = new ArrayList<cas_TableBeanBinding_BuscarAccionesConImpedimento>(1);
                        for (cas_TableBeanBinding_BuscarAccionesConImpedimento obj : lista) {
                            if (!anulados && !obj.getHabilitado()) {
                                continue;
                            }
                            listaFiltrada.add(obj);
                        }
                        resp.put("isMax", false);
                        resp.put("lista", listaFiltrada);
                        rpta.setId(TO_Respuesta.EXITO);
                        rpta.setMensaje("SE ENCONTRARON " + listaFiltrada.size() + " SUMINISTRO(S)");
                        rpta.setData(resp.toString());
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO SE ENCONTRARON SUMINISTROS QUE COINCIDAN CON LA BUSQUEDA");
                    }
                    break;
                case 4:
                    String msjFracaso = "";
                    if (tipoDocumento.compareToIgnoreCase(Parametro.IdTipoDocumentoT_DNI.getVal()) == 0) {
                        if (numeroDocumento.length() != Parametro.cantidadDigitos_DNI.getInt()) {
                            msjFracaso = "EL DOCUMENTO DEL CLIENTE DEBE TENER "+Parametro.cantidadDigitos_DNI.getInt()+" CARACTERES";
                        }
                    } else if (tipoDocumento.compareToIgnoreCase(Parametro.IdTipoDocumentoT_RUC.getVal()) == 0) {
                        if (numeroDocumento.length() != Parametro.cantidadDigitos_RUC.getInt()) {
                            msjFracaso = "EL DOCUMENTO DEL CLIENTE DEBE TENER "+Parametro.cantidadDigitos_RUC.getInt()+" CARACTERES";
                        }
                    }
                    if (msjFracaso.trim().length() == 0) {
                        lista = this.delegateCAS.getAccionesConImpedimentoSuministroTipoDocumento(tipoDocumento, numeroDocumento);
                        if (lista != null && !lista.isEmpty()) {
                            listaFiltrada = new ArrayList<cas_TableBeanBinding_BuscarAccionesConImpedimento>(1);
                            for (cas_TableBeanBinding_BuscarAccionesConImpedimento obj : lista) {
                                if (!anulados && !obj.getHabilitado()) {
                                    continue;
                                }
                                listaFiltrada.add(obj);
                            }
                            resp.put("isMax", false);
                            resp.put("lista", listaFiltrada);
                            rpta.setId(TO_Respuesta.EXITO);
                            rpta.setMensaje("SE ENCONTRARON " + lista.size() + " SUMINISTRO(S)");
                            rpta.setData(resp.toString());
                        } else {
                            rpta.setId(TO_Respuesta.FRACASO);
                            rpta.setMensaje("NO SE ENCONTRARON SUMINISTROS QUE COINCIDAN CON LA BUSQUEDA");
                        }
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje(msjFracaso);
                    }
                    break;
                default:
                    throw new AssertionError();
            }
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
            verlog.warn("buscarAccionesConImpedimentoSuministro.htm --------", e);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("buscarAccionesConImpedimentoSuministro.htm --------", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    @RequestMapping(value = "obtenerSeguimientoCargaTrabajo.htm")
    public @ResponseBody
    String obtenerSeguimientoCargaTrabajo(
            @RequestParam(required = false, defaultValue = "") Integer idProvincia,
            @RequestParam(required = false, defaultValue = "") Integer idDistrito,
            @RequestParam(required = false, defaultValue = "") Integer idAreaT,
            @RequestParam(required = false, defaultValue = "") Integer idTipoAccion,
            @RequestParam(required = false, defaultValue = "") String fecha) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            if (idProvincia != null && idDistrito != null && idAreaT != null && fecha != null) {                
                List<TO_SeguimientoCargaTrabajo> lista = delegateCAS.obtenerSeguimientoCargaTrabajo(idProvincia, idDistrito, idAreaT, idTipoAccion, new Fecha(fecha).getDate());
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("INFORMACI&Oacute;N OBTENIDA SATISFACTORIAMENTE. PROCEDA A REVISAR");
                rpta.setData(JSONSerializer.toJSON(lista).toString());
            } else{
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
    @RequestMapping(value = "obtenerImpedimentosPermanentesPorSuministro.htm")
    public @ResponseBody
    String obtenerImpedimentosPermanentesPorSuministro(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        TO_ImpedimentosSuministro tO_ImpedimentosSuministro = null;
        try {
            long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            tO_ImpedimentosSuministro = delegateCAS.obtenerImpedimentosSuministroTO(numInscripcion);
            respuesta.setData(JSONSerializer.toJSON(tO_ImpedimentosSuministro).toString());
            respuesta.setId(TO_Respuesta.EXITO);
            boolean empty = tO_ImpedimentosSuministro.getListaImpedimentosPermanentes()!= null && !tO_ImpedimentosSuministro.getListaImpedimentosPermanentes().isEmpty();
            if (!empty) {
                respuesta.setMensaje("SUMINISTRO NO TIENE IMPEDIMENTO(S) PERMANENTE(S)");
            } else {
                respuesta.setMensaje("SE HAN ENCONTRADO " + tO_ImpedimentosSuministro.getListaImpedimentosPermanentes().size() + " IMPEDIMENTO(S) PERMANENTE(S) DEL SUMINISTRO " + numInscripcion);
            }
        } catch (ExceptionComercial e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(e.toString());
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }
    @RequestMapping(value = "levantarImpedimentoPermanenteSuministro.htm")
    public @ResponseBody
    String levantarImpedimentoPermanenteSuministro(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long idCorrClienteImpedimento = Util_Request.getLong(request, "idCorrClienteImpedimento");
            Date fechaLevantamiento = Util_Request.getDate(request, "fechaLevantamiento");
            String observacionLevantamiento = Util_Request.getString(request, "observacionLevantamiento");
            String dniUsuario = servicioUsuario.getDniUsuario();
            delegateCAS.levantarImpedimentoPermanenteSuministro(idCorrClienteImpedimento, fechaLevantamiento, observacionLevantamiento, dniUsuario);
            //delegateMedicion.levantarCriticaLecturaIndividual(numHistoricoLectura, nuevaLectura, fechaNuevaLectura,idImpedimento,idObservacion);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE HA LEVANTADO IMPEDIMENTO PERMANENTE SATISFACTORIAMENTE");
        } catch (ExceptionComercial ex) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ex.toString());
            verlog.warn("levantarImpedimentoPermanenteSuministro.htm ---", ex.toString(), ex);
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + ex.toString());
            verlog.warn("levantarImpedimentoPermanenteSuministro.htm ---", ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }
    @RequestMapping(value = "consultarListaCargaTrabajo.htm")
    public @ResponseBody
    String consultarListaCargaTrabajo(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        Integer codigoSistema = Util_Request.getInt(request, "idSistema");
        String fechaRegistro = Util_Request.getString(request, "fechaRegistro");
        String codTipoAccion = Util_Request.getString(request, "codTipoAccion");
        int idProvincia = Util_Request.getInt(request, "idProvincia");
        int idDistrito = Util_Request.getInt(request, "idDistrito");
        int idCiclo = Util_Request.getInt(request, "idCiclo");
        String idTipoService = Util_Request.getString(request, "idTipoService");
        TO_CargaTrabajo cargaTrabajo;
        try {            
            cargaTrabajo = this.delegateCAS.getCargaTrabajoBySistemaFechaRegistroAccion(codigoSistema, fechaRegistro, codTipoAccion!=null?Integer.parseInt(codTipoAccion):-1, idProvincia, idDistrito, idCiclo, idTipoService);
            if (cargaTrabajo != null) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("N&Uacute;MERO DE ACCIONES ENCONTRADAS: " + cargaTrabajo.getListaAcciones().size());
                respuesta.setData(JSONSerializer.toJSON(cargaTrabajo).toString());
            }else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO HAY ACCIONES REGISTRADAS CON DICHOS PAR&Aacute;METROS");
            }
        } catch (NoResultException e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
        } catch (Exception ex) {

            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
        }
        
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "obtenerSectorOperacionalGis.htm")
    public @ResponseBody
    String obtenerSectorOperacionalGis(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        Integer idProvincia = Util_Request.getInt(request,"idProvincia");
        Integer idDistrito = Util_Request.getInt(request,"idDistrito");
        JSONArray jsona = new JSONArray();
        JSONObject jsono = new JSONObject();
        List<TO_Consulta> listaSectoresOperacionales=null;
        try {
            listaSectoresOperacionales = delegateCatastro.getListaSectoresOperacionalGis(idProvincia,idDistrito);
            for(TO_Consulta data:listaSectoresOperacionales){
                 jsono.put("id", data.getId());
                 jsono.put("descripcion", data.getValor());
                 jsona.add(jsono);
            }
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("BÚSQUEDA EXITOSA");
            rpta.setData(JSONSerializer.toJSON(jsona).toString());
        } catch (Exception ex) {
            verlog.error(ex.toString(), ex);
             rpta.setId(TO_Respuesta.FRACASO);
        }
        return JSONSerializer.toJSON(rpta).toString();   
    }
    
    @RequestMapping(value = "obtenerInfraestructurasGis.htm")
    public @ResponseBody
    String obtenerInfraestructurasGis(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        Integer idProvincia = Util_Request.getInt(request,"idProvincia");
        Integer idDistrito = Util_Request.getInt(request,"idDistrito");
        JSONArray jsona = new JSONArray();
        JSONObject jsono = new JSONObject();
        List<TO_Consulta> listaInfraestructuras=null;
        try {
            listaInfraestructuras = delegateCatastro.getListaInfraestructuraGis(idProvincia,idDistrito);
            for(TO_Consulta data:listaInfraestructuras){
                 jsono.put("id", data.getId());
                 jsono.put("descripcion", data.getValor());
                 jsona.add(jsono);
            }
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("BÚSQUEDA EXITOSA");
            rpta.setData(JSONSerializer.toJSON(jsona).toString());
        } catch (Exception ex) {
            verlog.error(ex.toString(), ex);
             rpta.setId(TO_Respuesta.FRACASO);
        }
        return JSONSerializer.toJSON(rpta).toString();   
    }
    
     @RequestMapping(value = "guardarIncidenciaOperacional.htm")
    public @ResponseBody
    String guardarIncidenciaOperacional(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");
            Integer idSector = Util_Request.getInt(request, "idSector"); 
            String descSectorRIO_CAS = Util_Request.getString(request, "descSectorRIO_CAS");  
            String txtMznRIO_CAS = Util_Request.getString(request, "txtMznRIO_CAS");       
            Integer idInfraestructura = Util_Request.getInt(request, "idInfraestructura");
            String descInfraestrutura = Util_Request.getString(request, "descInfraestrutura");       
            Date fechaIncidencia =Util_Request.getDate(request, "fechaIncidencia");
            String horaInicio =Util_Request.getString(request, "horaInicio");
            String horaFin =Util_Request.getString(request, "horaFin");
            String observacion =Util_Request.getString(request, "observacion");
            TbIncidenciaOperacional tbIncidenciaOperacional=new TbIncidenciaOperacional();
            tbIncidenciaOperacional.setIdProvincia(idProvincia);
            tbIncidenciaOperacional.setIdDistrito(idDistrito);
            tbIncidenciaOperacional.setIdSectorGis(idSector);
            tbIncidenciaOperacional.setDescSectorGis(descSectorRIO_CAS);
            tbIncidenciaOperacional.setManzana(txtMznRIO_CAS);
            tbIncidenciaOperacional.setIdInfraestructuraGis(idInfraestructura);
            tbIncidenciaOperacional.setDescInfraestructura(descInfraestrutura);
            tbIncidenciaOperacional.setFechaIncidencia(fechaIncidencia);
            tbIncidenciaOperacional.setHoraInicio(horaInicio);
            tbIncidenciaOperacional.setHoraFin(horaFin);
            tbIncidenciaOperacional.setObservacion(observacion.toUpperCase());
            delegateCAS.guardarIncidenciaOperacional(tbIncidenciaOperacional);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(tbIncidenciaOperacional.getIdCorrIncidenciaOperacional().toString());
            rpta.setMensaje("SE REGISTRO LA INCIDENCIA OPERACIONAL Nro" +tbIncidenciaOperacional.getIdCorrIncidenciaOperacional());
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    @RequestMapping(value = "GenerarRepIncidenciaOperacional.htm")
    public @ResponseBody
    String GenerarRepIncidenciaOperacional(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) throws Exception {
        long numIncidencia = Util_Request.getLong(request, "numIncidencia");
        boolean duplicado = (request.getParameter("duplicado") == null) ? false : Util_Request.getBoolean(request, "duplicado");
        String mensaje = "";
        if (duplicado) {
            mensaje = "DUPLICADO ";
        }
        Map parametros = new HashMap();
        try {
            parametros.put("numIncidencia", numIncidencia);
            parametros.put("duplicado", duplicado);
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        } catch (Exception ex) {
            verlog.warn("GenerarRepIncidenciaOperacional.htm", ex);
        }
        visualizarReporteWeb("pdf", parametros, "Rep_Cas_Incidencia_Operacional", request, response, "INCIDENCIA OPERACIONAL Nro :" + numIncidencia);
        return "#";
    }
    
    // CARGAR ARCHIVO EXCEL CON FORMDATA
    @RequestMapping(value = "levantarImpedimentosMasivo.htm")
    public @ResponseBody String levantarImpedimentosMasivo(HttpServletRequest request, @RequestParam("archivo") MultipartFile archivo) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            System.out.println("==== levantarImpedimentosMasivo");
            System.out.println("getName: " + archivo.getName()); System.out.println("getOriginalFilename: " + archivo.getOriginalFilename()); System.out.println("getContentType: " + archivo.getContentType());            
            int idProvincia = Util_Request.getInt(request, "idProvincia"); 
            Date horaInicio = Calendar.getInstance().getTime();

            Object[] listaConCodigo = delegateCAS.levantarImpedimentosMasivo(idProvincia, archivo);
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
                rpta.setMensaje("SE LEVANTARON CORRECTAMENTE " + lista.size() + " IMPEDIMENTOS");
            }
            
            Date horaFin = Calendar.getInstance().getTime();
            System.out.println("TIEMPO : " + Fecha.getDiff(horaFin, horaInicio, Fecha.CHAR_SECOND));
            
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
}