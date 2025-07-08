/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import catastro.delegate.DelegateCatastro;
import com.fasterxml.jackson.core.type.TypeReference;
import comercial.entity.TbDistrito;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbProvincia;
import comercial.entity.TbSectorComercial;
import comercial.helper.BASE64DecodedMultipartFile;
import comercial.helper.Constantes;
import comercial.helper.Parametro;
import controlador.remoting.ControladorSpringHttpRemoto;
import controlador.remoting.ControladorSpringHttpRemotoInterface;
import controlador.remoting.HttpServletRequestSisgecoRemoto;
import controlmedidores.delegate.GestionDelegate;
import exceptions.ExceptionComercial;
import facturacion.delegate.DelegateFacturacion;
import helper.Fecha;
import helper.JSON_Util;
import helper.Util_Request;
import java.awt.print.PrinterException;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import jakarta.persistence.Column;

// TODO JAFETH
/*
import jakarta.print.DocFlavor;
import jakarta.print.DocPrintJob;
import jakarta.print.PrintException;
import jakarta.print.PrintService;
import jakarta.print.PrintServiceLookup;
import jakarta.print.SimpleDoc;
import jakarta.print.attribute.AttributeSet;
import jakarta.print.attribute.DocAttributeSet;
import jakarta.print.attribute.HashPrintRequestAttributeSet;
import jakarta.print.attribute.PrintRequestAttributeSet;
import jakarta.print.attribute.standard.JobName;
import jakarta.print.event.PrintJobEvent;
import jakarta.print.event.PrintJobListener;
*/


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mac.delegate.DelegateMAC;
import mac.recurso.SimulacionConvenio;
import medicion.delegate.DelegateMedicion;
import net.sf.json.JSON;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import net.sf.json.JsonConfig;
import org.apache.commons.codec.binary.Base64;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import otass.business.OtassBusiness;
import otass.business.OtassBusinessLocal;
import otass.entity.TbProyectoOtass;
import otass.entity.TbProyectoOtassPersonalMeta;
import otass.pojo.Ota_TableBeanBinding_Documento_Sustento;
import otass.pojo.Ota_TableBeanBinding_Padron_Detalle;
import otass.pojo.Ota_TableBeanBinding_Padron_Detalle_Asignado;
import otass.pojo.Ota_TableBeanBinding_Padron_Visitas;
import otass.pojo.Ota_TableBeanBinding_Personal;
import otass.pojo.TO_FichaCatastralListas_Otass;
import otass.pojo.TO_FichaCatastral_Otass;
import otass.pojo.TO_ProyectoOtassPadronDetalleVisita;
import pojo.DataSuministroClienteOficinaVirtual;
import pojo.TableBeanBinding_App_Gotita_Cliente;
import pojo.TableBeanBinding_App_Gotita_Pagos;
import pojo.TableBeanBinding_App_Gotita_Recibos;
import pojo.TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura;
import pojo.TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura;
import pojo.UsuarioLogueoSisgeco;
import pojo.mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle;
import recaudacion.delegate.DelegateRecaudacion;
import reclamos.delegate.DelegateReclamos;
import seguridad.servicios.ServicioUsuario;
import servicio.AmazonClienteServicio;
import servicio.HuaweiClienteServicio;
import servicio.PlantillaServicio;
import servicio.ServicioListas;
import servicio.ServicioReportes;
import to.TO_FichaCatastral;
import to.TO_FichaCatastral_Listas;
import to.TO_Respuesta;
import to.TO_SuministroDatos;
import to.TO_Ticket;
import to.TO_TicketDetalle;
import to.TO_UsuarioLogueadoOtass;
import servicio.ServicioParametros;
import to.TO_SimuladorConvenio;

/**
 *
 * @author Pk
 */
@Controller
@RequestMapping("/servicioWeb")
public class ControladorServicioWeb {
    
    @Autowired
    private ControladorMAC controladorMAC;
    @Autowired
    private DelegateReclamos delegateReclamos;
    @Autowired    
    private PlantillaServicio plantillaServicio;    
    @Autowired
    private DelegateFacturacion delegateFacturacion;
    @Autowired
    private DelegateRecaudacion delegateRecaudacion;
    @Autowired
    private OtassBusinessLocal otassBusinessLocal;    
    @Autowired
    private AmazonClienteServicio amazonClienteServicio;
    @Autowired
    private DelegateMAC delegateMAC;
    @Autowired
    private DelegateCatastro delegateCatastro;
     @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private ServicioReportes servicioReportes;
    @Autowired
    private ServicioParametros servicioParametros; 
    @Autowired
    private ServicioListas servicioListas;
    @Autowired
    private ControladorSpringHttpRemoto controladorSpringHttpRemoto;
    @Autowired
    private DelegateMedicion delegateMedicion;
    @Autowired
    private HuaweiClienteServicio huaweiClienteServicio;
        
    private static Logger verlog = LoggerFactory.getLogger(ControladorServicioWeb.class);
    
    //http://localhost:8080/SistemaComercialEPS/servicioWeb/responderAtencionProblema/48/19.htm
    //https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/responderAtencionProblema/48/19.htm
    // VERSION PRIMERA FUNCIONAL
    /*@RequestMapping(value = "responderAtencionProblema/{token}/{conformeInconforme}.htm", method = RequestMethod.GET)    
    public ResponseEntity<String> respuestaClienteNotificacionAtencionProblema(
        ModelMap modelo, HttpServletRequest request, 
        HttpServletResponse response, 
        @PathVariable(value = "token") String token,
        @PathVariable(value = "conformeInconforme") 
        String conformeInconforme) 
    {    
        TO_Respuesta respuesta = new TO_Respuesta();
        Map<String, Object> parametrosPlantilla = new HashMap<String, Object>();
        try {
            System.out.println("token: " + token);
            System.out.println("conformeInconforme: " + conformeInconforme);
            Boolean flagConformeInconforme = conformeInconforme.equals("1") ? Boolean.TRUE : (conformeInconforme.equals("2") ? Boolean.FALSE : null);            
            delegateReclamos.respuestaClienteNotificacionAtencionProblema(token, flagConformeInconforme);
            parametrosPlantilla.put("mensaje", "Se registró correctamente su respuesta, gracias." + token + "/" + conformeInconforme);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("confirmarSolicitudConvenio.htm --------- " + ec.getMessage(), ec);
            parametrosPlantilla.put("mensaje", ec.getMessage());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
            parametrosPlantilla.put("mensaje", "Ocurrio un error inesperado, por favor intente más tarde." + ex.toString());
        }
        return new ResponseEntity<String>(plantillaServicio.procesarPlantilla(Constantes.PLANTILLA_MENSAJE, parametrosPlantilla), HttpStatus.OK);        
    }*/        
    //VERSION SEGUNDA FUNCIONAL (FORMULARIO DENTRO DEL CORREO)
   /*@RequestMapping(value = "/responderAtencionProblema.htm")
    public ResponseEntity<String> respuestaClienteNotificacionAtencionProblema(
        ModelMap modelo, 
            @RequestParam String x_obsCon, 
            @RequestParam String x_obsInc, 
            @RequestParam String x_tokCon, 
            @RequestParam String x_tokInc, 
            @RequestParam(value = "x_btnCon", required = false) Integer x_btnCon, // "(value = "x_btnCon", required = false)" se debe poner cuando los datos vienen del email
            @RequestParam(value = "x_btnInc", required = false) Integer x_btnInc)            
//            @RequestParam Integer x_btnCon, // Sin (value = "x_btnCon", required = false) para cuando los datos se envian directamente del html
//            @RequestParam Integer x_btnInc)            
    {    
        TO_Respuesta respuesta = new TO_Respuesta();  
        Map<String, Object> parametrosPlantilla = new HashMap<String, Object>();
        try { 
            System.out.println("***********responderAtencionProblema 3**********");                        
            String token = x_btnCon != null ? x_tokCon : (x_btnInc != null ? x_tokInc : null);
            Boolean flagConformeInconforme = x_btnCon != null ? Boolean.TRUE : (x_btnInc != null ? Boolean.FALSE : null);
            String observacion = x_btnCon != null ? x_obsCon : (x_btnInc != null ? x_obsInc : null);
            System.out.println("Token / flagConformeInconforme / observacion : " + (token + " / " + flagConformeInconforme + " / " + observacion));
            delegateReclamos.respuestaClienteNotificacionAtencionProblema(token, flagConformeInconforme, observacion);
            //parametrosPlantilla.put("mensaje", "Se registró correctamente su respuesta, gracias.");
            parametrosPlantilla.put("mensaje", "Se ha registrado correctamente su respuesta, gracias.");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("confirmarSolicitudConvenio.htm --------- " + ec.getMessage(), ec);
            parametrosPlantilla.put("mensaje", ec.getMessage());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
            //parametrosPlantilla.put("mensaje", "Ocurrió un error inesperado, por favor intente más tarde." + ex.toString());
            parametrosPlantilla.put("mensaje", "Ha ocurrido un error inesperado, por favor intente luego." + ex.toString());
        }
        return new ResponseEntity<String>(plantillaServicio.procesarPlantilla(Constantes.PLANTILLA_MENSAJE, parametrosPlantilla), HttpStatus.OK);        
    }*/     
    
    //http://localhost:8080/SistemaComercialEPS/servicioWeb/responderAtencionProblema/48/19.htm
    //https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/responderAtencionProblema/48/19.htm
    // VERSION TERCERA FUNCIONAL (FORMULARIO EN UNA VENTANA APARTE)
    @RequestMapping(value = "responderAtencionProblema/{token}/{conformeInconforme}.htm", method = RequestMethod.GET)    
    public ResponseEntity<String> respuestaClienteNotificacionAtencionProblema(
    ModelMap modelo, HttpServletRequest request, HttpServletResponse response, 
            @PathVariable(value = "token") String token, @PathVariable(value = "conformeInconforme") String conformeInconforme) {
        
        System.out.println("TEST PK");
        System.out.println("TOKEN: " +  token);
        System.out.println("conformeInconforme: " +  conformeInconforme);
        TO_Respuesta respuesta = new TO_Respuesta();
        Map<String, Object> parametrosPlantilla = new HashMap<String, Object>();
        try {            
            Boolean flagConformeInconforme = conformeInconforme.equals("1") ? Boolean.TRUE : (conformeInconforme.equals("2") ? Boolean.FALSE : null);            
            parametrosPlantilla.put("token", token);//          
            parametrosPlantilla.put("conformeInconforme", conformeInconforme);
            parametrosPlantilla.put("conformidad_inconformidad", flagConformeInconforme ? "conformidad" : "inconformidad");            
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("confirmarSolicitudConvenio.htm --------- " + ec.getMessage(), ec);
            parametrosPlantilla.put("mensaje", ec.getMessage());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
            parametrosPlantilla.put("mensaje", "Ocurrio un error inesperado, por favor intente más tarde." + ex.toString());
        }
        return new ResponseEntity<String>(plantillaServicio.procesarPlantilla(Constantes.PLANTILLA_CONFIRMACION_ATENCION_PROBLEMA_OBSERVACION, parametrosPlantilla), HttpStatus.OK);        
    }
    
    //TERCERA SEGUNDA FUNCIONAL (FORMULARIO DENTRO DEL CORREO)
    @RequestMapping(value = "/responderAtencionProblema.htm")
    public ResponseEntity<String> respuestaClienteNotificacionAtencionProblema(
            ModelMap modelo, 
            @RequestParam String obsCon, // ya no lleva "x_" antes porque se enviara desde la web no desde el email
            @RequestParam String tokCon, 
            @RequestParam String btnCon)            
        {
        TO_Respuesta respuesta = new TO_Respuesta();  
        Map<String, Object> parametrosPlantilla = new HashMap<String, Object>();
        try {
            System.out.println("REGISTRAR_RESPUESTA_2");            
            String token = tokCon;
            Boolean flagConformeInconforme = btnCon.equals("1") ? Boolean.TRUE : (btnCon.equals("2") ? Boolean.FALSE : null);            
            String observacion = obsCon;
            System.out.println("Token / btnCon / observacion / flagConformeInconforme: " + (token + " / " + btnCon + " / " + observacion + " / " + flagConformeInconforme));
            delegateReclamos.respuestaClienteNotificacionAtencionProblema(token, flagConformeInconforme, observacion);            
            parametrosPlantilla.put("mensaje", "Se ha registrado correctamente su respuesta, gracias.");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("confirmarSolicitudConvenio.htm --------- " + ec.getMessage(), ec);
            parametrosPlantilla.put("mensaje", ec.getMessage());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
            //parametrosPlantilla.put("mensaje", "Ocurrió un error inesperado, por favor intente más tarde." + ex.toString());
            parametrosPlantilla.put("mensaje", "Ha ocurrido un error inesperado, por favor intente luego." + ex.toString());
        }
        return new ResponseEntity<String>(plantillaServicio.procesarPlantilla(Constantes.PLANTILLA_MENSAJE, parametrosPlantilla), HttpStatus.OK);        
    }
    
    @RequestMapping(value = "/formularioResponderAtencionProblema/{nombre}.htm", method = RequestMethod.GET) //F
    public ResponseEntity<String> formularioResponderAtencionProblema(Model model, @PathVariable(value = "nombre") String nombre) { //Parametros response y request innecesario        
        Map<String, Object> parametrosPlantilla = new HashMap<String, Object>();       
        parametrosPlantilla.put("nombre", nombre);
        return new ResponseEntity<String>(plantillaServicio.procesarPlantilla(Constantes.PLANTILLA_CONFIRMACION_ATENCION_PROBLEMA, parametrosPlantilla), HttpStatus.OK);
    }
            
    @RequestMapping("/test_1.htm") // /test_1.htm = test_1.htm = value = "test_1.htm"
    public String test_1(Model model) {
        System.out.println("PROBANDO SEDRVICIO PK");
        Calendar now = Calendar.getInstance();
        Fecha actual = new Fecha(now.getTime(),Fecha.DATE_FORMAT_BASIC_1);
        model.addAttribute("fecha", actual.getFecha());
        return "pruebas.html"; // SE DEBE ESPECIFICAR LA EXTENSICON CUANDO HAYA MÁS DE UN VIEW RESOLVER
    }
    
    @RequestMapping(value = "/test_2.htm")
    public ResponseEntity<String> test_2(Model model) {        
        Map<String, Object> parametrosPlantilla = new HashMap<String, Object>();
        parametrosPlantilla.put("mensaje", "Se registró correctamente su respuesta, gracias.");
        return new ResponseEntity<String>(plantillaServicio.procesarPlantilla(Constantes.PLANTILLA_MENSAJE, parametrosPlantilla), HttpStatus.OK);
    }
    
    @RequestMapping("/test_3.htm")//F
    public String test_3(Model model, @RequestParam String x_texto) { //Model es opcional
        System.out.println("texto_obs: " + x_texto);
        model.addAttribute("texto", x_texto);
        return "prueba-respuesta.html";
    }
    
    @RequestMapping(value = "/test_4/{x_texto}.htm", method = RequestMethod.GET) //F
    public String test_4(Model model, @PathVariable(value = "x_texto") String x_texto) { //Parametros response y request innecesario        
        model.addAttribute("texto", x_texto);        
        return "prueba-respuesta.html";
    }
    
    @RequestMapping(value = "/test_5.htm")
    public String test_5() {
//        System.out.println("TEST");
            //VERIFICAR ESTO PORQUE EN REPORTE SALE ERROR
//        String pk = new SimpleDateFormat("dd/MM/yyyy").format(new java.util.Date())+" "+
//        (((new java.util.Date()).getHours()>=12)?
//        (((((new java.util.Date()).getHours()-12)==0)?(12):(((new java.util.Date()).getHours()-12)))+":"+((String.valueOf((new java.util.Date()).getMinutes()).length()==1)?("0"+(new java.util.Date()).getMinutes()):((new java.util.Date()).getMinutes()))+" PM")
//        :((new java.util.Date()).getHours()+":"+((String.valueOf((new java.util.Date()).getMinutes()).length()==1)?("0"+(new java.util.Date()).getMinutes()):((new java.util.Date()).getMinutes()))+" AM"));
        return "pruebas.html"; 
    }
    
    @RequestMapping("/test_6.htm")//F 
    public String test_6(Model model,
            @RequestParam String x_obsCon, 
            @RequestParam String x_obsInc, 
            @RequestParam String x_tokCon, 
            @RequestParam String x_tokInc, 
            @RequestParam(value = "x_btnCon", required = false) Integer x_btnCon, 
            @RequestParam(value = "x_btnInc", required = false) Integer x_btnInc)            
    {
    /*public String test_6(Model model, 
            @RequestParam String x_obsCon, 
            @RequestParam String x_obsInc, 
            @RequestParam(value = "x_btnCon") int estado_con, 
            @RequestParam(value = "x_btnInc") int estado_inc) 
    {*/
    /*public String test_6(Model model, 
            @RequestParam String x_obsCon, 
            @RequestParam String x_obsInc) 
    {*/ //Model es opcional
        System.out.println("x_obsCon" + x_obsCon);
        System.out.println("x_obsInc: " + x_obsInc);
        System.out.println("x_tokCon: " + x_tokCon);
        System.out.println("x_tokInc: " + x_tokInc);
        System.out.println("x_btnCon: " + x_btnCon);
        System.out.println("x_btnInc: " + x_btnInc);
        model.addAttribute("texto", x_obsCon);
        model.addAttribute("texto_1", x_obsInc);
        return "prueba-respuesta.html";
    }
    
    @RequestMapping(value = "/test_7.htm")
    public ResponseEntity<String> test_7() {
        System.out.println("TEST_7");
        return new ResponseEntity<String>("TEST_7", HttpStatus.OK);
    }
    
    //xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx EJECUCIONES LIBRES xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxXX
    //FRACCIONAMIENTO MASIVO
    ///http://localhost:8080/SistemaComercialEPS/servicioWeb/fraccionamientoMasivo.htm
    //https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/fraccionamientoMasivo.htm
    @RequestMapping("/fraccionamientoMasivo.htm")//F
    public ResponseEntity<String> fraccionamientoMasivo(Model model) {
        System.out.println("fraccionamientoMasivo");
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numInscripcion", "00");
        remoto.put("titularSuministro", "");
        remoto.put("numeroRUC", "");
        String resultado = controladorMAC.evaluarRefinanciamientoConvenioDecretoUrgencia(remoto);
        return new ResponseEntity<String>(resultado, HttpStatus.OK);
    }
    //http://localhost:8080/SistemaComercialEPS/servicioWeb/test_8/100/200.htm
    //https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/test_8/param1/param2.htm
    @RequestMapping("/test_8/{param1}/{param2}.htm") 
    public String test_8(Model model, @PathVariable (value = "param1") String param1, @PathVariable (value = "param2") String param2) {
        System.out.println("PROBANDO SEDRVICIO PK 10");
        System.out.println("param 1 :" + param1);
        System.out.println("param 2 :" + param2);
        Calendar now = Calendar.getInstance();
        Fecha actual = new Fecha(now.getTime(),Fecha.DATE_FORMAT_BASIC_1);
        model.addAttribute("fecha", param1 + " - " + param2);
        return "pruebas.html"; // SE DEBE ESPECIFICAR LA EXTENSICON CUANDO HAYA MÁS DE UN VIEW RESOLVER

    }
    
    //SERVICIO APP ENTREGA DE RECIBO POR QR
    //http://localhost:8080/SistemaComercialEPS/servicioWeb/registrarEntregaReciboDeFacturacion/S001-07447077-01/-80.6419576/-5.190601/45062626.htm
    //https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/registrarEntregaReciboDeFacturacion/S001-07447077-01/-80.6419576/-5.190601/45062626.htm
    @RequestMapping(value= "/registrarEntregaReciboDeFacturacion/{numeroRecibo}/{longitud}/{latitud}/{dniUsuarioRegistro}.htm", method = RequestMethod.GET)
    public @ResponseBody String registrarEntregaReciboDeFacturacion(HttpServletRequest request, @PathVariable (value = "numeroRecibo") String numeroRecibo, @PathVariable (value = "longitud") String longitud, @PathVariable (value = "latitud") String latitud, @PathVariable (value = "dniUsuarioRegistro") String dniUsuarioRegistro) {
        TO_Respuesta rpta = new TO_Respuesta();
        try { 
            System.out.println("=======registrarEntregaReciboDeFacturacion 8");            
            //String numeroRecibo = "S001-07447079-01";//Util_Request.getString(request, "numeroRecibo");           
            //String longitud = Util_Request.getString(request, "longitud");
            //String latitud = Util_Request.getString(request, "latitud");
            //String dniUsuarioRegistro = "45062626";//Util_Request.getString(request, "dniUsuarioRegistro");
            
            this.delegateFacturacion.registrarEntregaReciboDeFacturacion(numeroRecibo, longitud, latitud, dniUsuarioRegistro);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE REGISTRÓ SATISFACTORIAMENTE LA ENTREGA DE RECIBO DE FACTURACIÓN");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString()); 
            System.out.println("excepcion : " + e.getMessage());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("EXCEPTION", e);
        }
        System.out.println("ERROR=====");
        return JSONSerializer.toJSON(rpta).toString();
        
    }
    
    //===========================================================    
    //http://localhost:8080/SistemaComercialEPS/servicioWeb/subirArchivo.htm
    //https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/subirArchivo.htm
    @RequestMapping(value = "/subirArchivo.htm", method = RequestMethod.GET)
    public @ResponseBody
    String subirArchivo(HttpServletRequest request, @RequestBody String archivoBase64Original) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            System.out.println("subirArchivo");  
            String archivoBase64Aux = archivoBase64Original; //Util_Request.getString(request, "archivoBase64");            
            String archivoBase64 = archivoBase64Aux.substring(archivoBase64Aux.indexOf(",") + 1, archivoBase64Aux.length());
//            String nombreArchivoAux = nombreArchivo; //Util_Request.getString(request, "nombreArchivo");
//            String extension = Util_Request.getString(request, "extension");
//            String contentType = Util_Request.getString(request, "contentType");
            byte[] decodedBytes = Base64.decodeBase64(archivoBase64);
            MultipartFile mf = new BASE64DecodedMultipartFile(decodedBytes, "VISA EGIPTO.pdf", "", "");   
            String url = huaweiClienteServicio.uploadFileTos3bucketOtass(mf);
            System.out.println("URL: " + url);            
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("CARGO_ARCHIVO: " + url);
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
            System.out.println("ExceptionComercial: " + e.getMessage());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("subirArchivo", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    //http://localhost:8080/SistemaComercialEPS/servicioWeb/subirArchivo2.htm
    //https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/subirArchivo2.htm
    @RequestMapping(value = "subirArchivo2.htm")
    public @ResponseBody
    String subirArchivo2(HttpServletRequest request, @RequestBody String archivoBase64Original) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            System.out.println("subirArchivo2");             
            String archivoBase64 = archivoBase64Original.substring(archivoBase64Original.indexOf(",") + 1, archivoBase64Original.length());           
//            System.out.println("archivoBase64 : " + archivoBase64); 
            byte[] decodedBytes = Base64.decodeBase64(archivoBase64);
            MultipartFile mf = new BASE64DecodedMultipartFile(decodedBytes, "test.jpeg", "jpeg", "image/jpeg"); 
            String url = huaweiClienteServicio.uploadFileTos3bucketOtass(mf);
            System.out.println("URL: " + url);            
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("CARGO_ARCHIVO: " + url);
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
            System.out.println("ExceptionComercial: " + e.getMessage());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("subirArchivo2", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    //======================== APP INVENTARIO ========================
    //http://localhost:8080/SistemaComercialEPS/servicioWeb/subirFotoAppInventario.htm
    //https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/subirFotoAppInventario.htm
    @RequestMapping(value = "subirFotoAppInventario.htm")
    public @ResponseBody
    String subirFotoAppInventario(HttpServletRequest request, @RequestBody String archivoBase64Original) { 
        TO_Respuesta rpta = new TO_Respuesta();
        try {             
            System.out.println("subirFotoAppInventario");             
            String archivoBase64 = archivoBase64Original.substring(archivoBase64Original.indexOf(",") + 1, archivoBase64Original.length());           
            byte[] decodedBytes = Base64.decodeBase64(archivoBase64);
            MultipartFile mf = new BASE64DecodedMultipartFile(decodedBytes, "foto.jpeg", "jpeg", "image/jpeg"); 
            String url = huaweiClienteServicio.uploadFileTos3bucketAppInventario(mf);
            System.out.println(url);            
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje(url);
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
            System.out.println("ExceptionComercial: " + e.getMessage());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("EXCEPCION", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    //=====================================================================================================================
    //========================  OTASS =====================================================================================
    //=====================================================================================================================
    
    //SERVICIO PARA APP REGISTRAR AVANCE OTASS
    //http://localhost:8080/SISGECO/servicioWeb/appOtassTest/76061631/-80.6419576/-5.190601/45062626/NILSON/test.htm
    //https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/appOtassTest/76061631/-80.6419576/-5.190601/45062626/NILSON/test.htm
    @RequestMapping(value= "/appOtassTest/{numInscripcion}/{longitud}/{latitud}/{idPersona}/{nombreCompleto}/{observacion}.htm", method = RequestMethod.GET)
    public @ResponseBody String appOtassTest(HttpServletRequest request, @PathVariable (value = "numInscripcion") Long numInscripcion, @PathVariable (value = "longitud") String longitud, @PathVariable (value = "latitud") String latitud, @PathVariable (value = "idPersona") String idPersona, @PathVariable (value = "nombreCompleto") String nombreCompleto, @PathVariable (value = "observacion") String observacion) {
        TO_Respuesta rpta = new TO_Respuesta();        
        try { 
            System.out.println("SERVICIO_appOtassTest");                                   
            this.otassBusinessLocal.appOtassTest(numInscripcion, longitud, latitud, idPersona, nombreCompleto, observacion);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE REGISTRO SATISFACTORIAMENTE");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString()); 
            System.out.println("ExceptionComercial: " + e.getMessage());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("EXCEPCION", e);
        }        
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    //SERVICIO CONSULTAR SUMINISTRO
    //http://localhost:8080/SISGECO/servicioWeb/buscarSuministro/76061631/45062626/NILSON.htm
    //https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/buscarSuministro/76061631/45062626/NILSON.htm
    //https://pruebas.epsgrau.pe/SISGECO/servicioWeb/buscarSuministro/7/76061631/45062626/NILSON.htm
    @RequestMapping(value= "/buscarSuministro/{idProyectoOtass}/{numSuministro}/{idPersona}/{nombreCompleto}.htm", method = RequestMethod.GET)
    public @ResponseBody String buscarSuministro(HttpServletRequest request, @PathVariable (value = "idProyectoOtass") Long idProyectoOtass, @PathVariable (value = "numSuministro") Long numSuministro, @PathVariable (value = "idPersona") String idPersona, @PathVariable (value = "nombreCompleto") String nombreCompleto) {
        TO_Respuesta rpta = new TO_Respuesta();       
        try { 
            System.out.println("SERVICIO_buscarSuministro: " + numSuministro);                                   
            TO_SuministroDatos to_SuministroDatos = this.otassBusinessLocal.buscarSuministro(idProyectoOtass, numSuministro, idPersona, nombreCompleto);
            rpta.setData(JSONSerializer.toJSON(to_SuministroDatos).toString());
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SUMINISTRO ENCONTRADO");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString()); 
            System.out.println("ExceptionComercial: " + e.getMessage());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("EXCEPCION", e);
        }        
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    //SERVICIO VISITAS DE GESTORES
    //http://localhost:8080/SistemaComercialEPS/servicioWeb/buscarPadronVisitaAvancePorIdPersona/45062626/NILSON/false.htm
    //https://pruebas.epsgrau.pe/SISGECO/servicioWeb/buscarPadronVisitaAvancePorIdPersona/45062626/NILSON/false.htm
    //https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/buscarPadronVisitaAvancePorIdPersona/45062626/NILSON/false.htm
    @RequestMapping(value= "/buscarPadronVisitaAvancePorIdPersona/{idPersona}/{nombreCompleto}/{idProyectoOtass}/{flagAnulado}.htm", method = RequestMethod.GET)
    public @ResponseBody String buscarPadronVisitaAvancePorIdPersona(HttpServletRequest request, 
            @PathVariable (value = "idPersona") String idPersona, @PathVariable (value = "nombreCompleto") String nombreCompleto, @PathVariable (value = "idProyectoOtass") Long idProyectoOtass, @PathVariable (value = "flagAnulado") Boolean flagAnulado) {
        TO_Respuesta rpta = new TO_Respuesta();       
        try { 
            System.out.println("SERVICIO_consultarAvancePorPersona: " + idPersona);                                   
            List<Ota_TableBeanBinding_Padron_Visitas> listaPadronVisitaAvancePorIdPersona = this.otassBusinessLocal.buscarPadronVisitaAvancePorIdPersona(idPersona, nombreCompleto, idProyectoOtass, flagAnulado);
            rpta.setData(JSONSerializer.toJSON(listaPadronVisitaAvancePorIdPersona).toString());
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("AVANCE ENCONTRADO");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString()); 
            System.out.println("ExceptionComercial: " + e.getMessage());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("EXCEPCION", e);
        }        
        return JSONSerializer.toJSON(rpta).toString();
    }   
    
    //SERVICIO PARA APP REGISTRAR AVANCE OTASS - VERSION ANTIGUA
    //http://localhost:8080/SistemaComercialEPS/servicioWeb/registrarVisitaProyectoOtass/76061631/-80.6419576/-5.190601/45062626/LUIS-NILSON/1/3/4/1/100/123456/654321/true/OBSERVACION.htm
    //https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/registrarVisitaProyectoOtass/76061631/-80.6419576/-5.190601/45062626/LUIS-NILSON/5/12/4/1/100/123456/654321/true/OBSERVACION.htm
    @RequestMapping(value= "/registrarVisitaProyectoOtass/{numInscripcion}/{longitud}/{latitud}/{idPersona}/{nombreCompleto}/{idProyectoOtass}/{idProyectoOtassZonal}/{idActividad}/{idEstadoVisitaT}/{lectura}/{numNotificacion}/{numCompromisoPago}/{flagUsoQr}/{observacion}.htm", method = RequestMethod.POST)
    public @ResponseBody String registrarVisitaProyectoOtass(HttpServletRequest request, @PathVariable (value = "numInscripcion") Long numInscripcion, @PathVariable (value = "longitud") String longitud, @PathVariable (value = "latitud") String latitud, 
        @PathVariable (value = "idPersona") String idPersona, @PathVariable (value = "nombreCompleto") String nombreCompleto, @PathVariable (value = "idProyectoOtass") Long idProyectoOtass, @PathVariable (value = "idProyectoOtassZonal") Long idProyectoOtassZonal,
        @PathVariable (value = "idActividad") Integer idActividad, @PathVariable (value = "idEstadoVisitaT") Integer idEstadoVisitaT, @PathVariable (value = "lectura") Integer lectura, @PathVariable (value = "numNotificacion") Long numNotificacion, @PathVariable (value = "numCompromisoPago") Long numCompromisoPago, @PathVariable (value = "flagUsoQr") Boolean flagUsoQr, @PathVariable (value = "observacion") String observacion,
        @RequestBody String archivoBase64Original1/*, @RequestBody String archivoBase64Original2, @RequestBody String archivoBase64Original3*/) {
        
        TO_Respuesta rpta = new TO_Respuesta();        
        try { 
            System.out.println("SERVICIO_registrarVisitaProyectoOtass");
            List<String> listaFotos = new ArrayList<String>();
            listaFotos.add(archivoBase64Original1);    
//            listaFotos.add(archivoBase64Original2);   
//            listaFotos.add(archivoBase64Original3); 
            otassBusinessLocal.registrarVisitaProyectoOtass(numInscripcion, longitud, latitud, idPersona, nombreCompleto, idProyectoOtass, idProyectoOtassZonal, idActividad, idEstadoVisitaT, lectura, numNotificacion, numCompromisoPago, flagUsoQr, observacion, listaFotos);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE REGISTRO SATISFACTORIAMENTE");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
            System.out.println("ExceptionComercial: " + e.getMessage());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("EXCEPCION", e);
        } 
        return JSONSerializer.toJSON(rpta).toString(); 
}
        
    //SERVICIO PARA APP REGISTRAR AVANCE OTASS - VERSION NUEVA 
    @RequestMapping(value= "/registrarVisitaI3.htm", method = RequestMethod.POST)
    public @ResponseBody String registrarVisitaI3(HttpServletRequest req, @RequestParam("foto1") MultipartFile foto1, @RequestParam("foto2") MultipartFile foto2, @RequestParam("foto3") MultipartFile foto3, @RequestParam("foto4") MultipartFile foto4, @RequestParam("foto5") MultipartFile foto5) {        
        TO_Respuesta rpta = new TO_Respuesta();        
        try { 
            System.out.println("SERVICIO_registrarVisitaI3: " + Util_Request.getString(req, "idPersona"));            
            String versionApp = Util_Request.getString(req, "versionApp");            
            String idTipoOperacionFormularioT = Util_Request.getString(req, "idTipoOperacionFormularioT"); // 1 : REGSITRAR, 2: ACTUALIZAR            
            Long idPadronDetalleVisita = Util_Request.getLong(req, "idPadronDetalleVisita");            
            Long numInscripcion = Util_Request.getLong(req, "numInscripcion");            
            String longitud = Util_Request.getString(req, "longitud");            
            String latitud = Util_Request.getString(req, "latitud");                     
            String idPersona = Util_Request.getString(req, "idPersona");         
            String nombreCompleto = Util_Request.getString(req, "nombreCompleto");         
            Long idProyectoOtass = Util_Request.getLong(req, "idProyectoOtass");            
            Long idProyectoOtassZonal = Util_Request.getLong(req, "idProyectoOtassZonal");            
            Integer idActividad = Util_Request.getInt(req, "idActividad");            
            String idPersonaGasfitero = Util_Request.getString(req, "idPersonaGasfitero");
            Integer idEstadoVisitaT = Util_Request.getInt(req, "idEstadoVisitaT");            
            Integer idAccionSugeridaRealizarT = Util_Request.getInt(req, "idAccionSugeridaRealizarT");                        
            Integer idRespuestaSuministroTieneAguaT = Util_Request.getInt(req, "idRespuestaSuministroTieneAguaT");            
            Integer lectura = Util_Request.getInt(req, "lectura");            
            String numNotificacion = Util_Request.getString(req, "numNotificacion");            
            Long numCompromisoPago = Util_Request.getLong(req, "numCompromisoPago");            
            Long numPapeleta = Util_Request.getLong(req, "numPapeleta");            
            String idTipoDocumentoResponsablePredioT = Util_Request.getString(req, "idTipoDocumentoResponsablePredioT");            
            String numDocumentoResponsablePredio = Util_Request.getString(req, "numDocumentoResponsablePredio");            
            String nombreCompletoResponsablePredio = Util_Request.getString(req, "nombreCompletoResponsablePredio");            
            String numCelulaResponsablePredio = Util_Request.getString(req, "numCelulaResponsablePredio");            
            String emailResponsablePredio = Util_Request.getString(req, "emailResponsablePredio");            
            Boolean flagUsoQr = Util_Request.getBoolean(req, "flagUsoQr");                        
            String observacion = Util_Request.getString(req, "observacion");            
            List<MultipartFile> listaFotos = new ArrayList<MultipartFile>();  
            listaFotos.add(foto1);    
            listaFotos.add(foto2);    
            listaFotos.add(foto3);    
            listaFotos.add(foto4);    
            listaFotos.add(foto5);    
            
            otassBusinessLocal.registrarVisitaI3(versionApp, idTipoOperacionFormularioT, idPadronDetalleVisita, numInscripcion, longitud, latitud, idPersona, nombreCompleto, idProyectoOtass, idProyectoOtassZonal, idActividad, idEstadoVisitaT, idAccionSugeridaRealizarT, idPersonaGasfitero, idRespuestaSuministroTieneAguaT, lectura, numNotificacion, numCompromisoPago, numPapeleta, idTipoDocumentoResponsablePredioT, numDocumentoResponsablePredio, nombreCompletoResponsablePredio, numCelulaResponsablePredio, emailResponsablePredio, flagUsoQr, observacion, listaFotos);
            
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE REGISTRO SATISFACTORIAMENTE");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
            System.out.println("ExceptionComercial: " + e.getMessage());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("EXCEPCION", e);
        } 
        return JSONSerializer.toJSON(rpta).toString(); 
    }
    
    //SERVICIO PARA LOGUEO APP
    //http://localhost:8080/SistemaComercialEPS/servicioWeb/iniciarSesionSisgeco.htm
    //http://localhost:8080/SISGECO/servicioWeb/iniciarSesionSisgeco.htm
    //https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/iniciarSesionSisgeco.htm
    // https://pruebas.epsgrau.pe/SISGECO/servicioWeb/iniciarSesionSisgeco.htm
    @RequestMapping(value= "/iniciarSesionSisgeco.htm", method = RequestMethod.GET)
//        public @ResponseBody String iniciarSesionSisgeco(HttpServletRequest request, @RequestBody UsuarioLogueoSisgeco usuarioLogueoSisgeco) {  //PARA RequestBody use jackson
        public @ResponseBody String iniciarSesionSisgeco(ModelMap modelo, HttpServletRequest request) {     
        TO_Respuesta rpta = new TO_Respuesta();
        try { 
            System.out.println("iniciarSesionSisgeco");  
            String id = Util_Request.getString(request, "id");
            String contrasena = Util_Request.getString(request, "contrasena");            
            Long idProyectoOtass = Util_Request.getLong(request, "idProyectoOtass");             
//            Long idProyectoOtass = 7l;
            String versionApp = Util_Request.getString(request, "versionApp");            
            TO_UsuarioLogueadoOtass tO_UsuarioLogueadoOtass = otassBusinessLocal.iniciarSesionSisgeco(id, contrasena, idProyectoOtass, versionApp);            
            JsonConfig x = new JsonConfig();                          
            JSON_Util.registrarProcesoParaFecha(x);
            rpta.setData(JSONSerializer.toJSON(tO_UsuarioLogueadoOtass, x).toString());
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE LOGUEO CORRECTAMENTE");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString()); 
            System.out.println("ExceptionComercial: " + e.toString()); 
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION); 
            rpta.setMensaje(e.toString());
            verlog.warn("EXCEPCION", e);         
        } 
        return JSONSerializer.toJSON(rpta).toString();   
    }
    
    //SERVICIO ELIMINAR VISITA
    //http://localhost:8080/SistemaComercialEPS/servicioWeb/eliminarVisitaProyectoOtass/19788/99999999/SISTEMA.htm
    //https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/eliminarVisitaProyectoOtass/19788/99999999/SISTEMA.htm
    @RequestMapping(value= "/eliminarVisitaProyectoOtass/{idPadronDetalleVisita}/{idPersona}/{nombreCompleto}.htm")
    public @ResponseBody String eliminarVisitaProyectoOtass
        (HttpServletRequest request, @PathVariable (value = "idPadronDetalleVisita") Long idPadronDetalleVisita, @PathVariable (value = "idPersona") String idPersona, @PathVariable (value = "nombreCompleto") String nombreCompleto) {
        
        TO_Respuesta rpta = new TO_Respuesta();        
        try { 
            System.out.println("SERVICIO_eliminarVisitaProyectoOtass");    
            otassBusinessLocal.eliminarVisitaProyectoOtass(idPadronDetalleVisita, idPersona, nombreCompleto);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE ELIMINÓ SATISFACTORIAMENTE");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
            System.out.println("ExceptionComercial: " + e.getMessage());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("EXCEPCION", e);
            System.out.println("Exception: " + e.getMessage());
        } 
        return JSONSerializer.toJSON(rpta).toString(); 
    }
        
    //RECUPERAR VISITA ELIMINADA    
    @RequestMapping(value= "/restaurarVisitaProyectoOtass.htm")
    public @ResponseBody String restaurarVisitaProyectoOtass(HttpServletRequest req) {
        
        TO_Respuesta rpta = new TO_Respuesta();        
        try { 
            System.out.println("SERVICIO_restaurarVisitaProyectoOtass: " + Util_Request.getString(req, "idPersona"));    
            Long idPadronDetalleVisita = Util_Request.getLong(req, "idPadronDetalleVisita");         
            String idPersona = Util_Request.getString(req, "idPersona");         
            String nombreCompleto = Util_Request.getString(req, "nombreCompleto");         
            otassBusinessLocal.restaurarVisitaProyectoOtass(idPadronDetalleVisita, idPersona, nombreCompleto);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE ELIMINÓ SATISFACTORIAMENTE");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
            System.out.println("ExceptionComercial: " + e.getMessage());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("EXCEPCION", e);
            System.out.println("Exception: " + e.getMessage());
        } 
        return JSONSerializer.toJSON(rpta).toString(); 
    }  
        
    //SERVICIO CONSULTAR CUENTA CORRIENTE SUMINISTRO
    //http://localhost:8080/SistemaComercialEPS/servicioWeb/consultarCuentaCorriente/76061631/99999999/SISTEMA.htm
    //https://6nz7pqzj-8080.brs.devtunnels.ms/SistemaComercialEPS/servicioWeb/consultarCuentaCorriente/76061631/99999999/SISTEMA.htm
    //https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/consultarCuentaCorriente/76061631/99999999/SISTEMA.htm
    
    @RequestMapping(value= "/consultarCuentaCorriente/{numSuministro}/{idPersona}/{nombreCompleto}.htm", method = RequestMethod.GET)
    public @ResponseBody String consultarCuentaCorriente(HttpServletRequest request, @PathVariable (value = "numSuministro") Long numSuministro, @PathVariable (value = "idPersona") String idPersona, @PathVariable (value = "nombreCompleto") String nombreCompleto) {
        TO_Respuesta rpta = new TO_Respuesta();       
        try { 
            System.out.println("SERVICIO_consultarCuentaCorriente");                                   
            List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle> lista = otassBusinessLocal.consultarCuentaCorriente(numSuministro, idPersona, nombreCompleto);
            rpta.setData(JSONSerializer.toJSON(lista).toString());
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("CUENTA CORRIENTE ENCONTRADA");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString()); 
            System.out.println("ExceptionComercial: " + e.getMessage());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("consultarCuentaCorrienteSuministro", e);
        }        
        return JSONSerializer.toJSON(rpta).toString();
    }    
    
    //SERVICIO SIMULADOR DE CONVENIO
    //http://localhost:8080/SistemaComercialEPS/servicioWeb/generarSimulacionCuotasConvenio/10/990/20/0.0124/0.htm    
    //https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/generarSimulacionCuotasConvenio/10/990/20/0.0124/null.htm 
    //https://6nz7pqzj-8080.brs.devtunnels.ms/SistemaComercialEPS/servicioWeb/generarSimulacionCuotasConvenio/10/990/20/0.0124/null.htm 
    
    @RequestMapping(value = "/generarSimulacionCuotasConvenio/{idPersona}/{nombreCompleto}/{cuotaInicial}/{saldoFinanciar}/{numCuotas}/{tasa}/{cuotaFija}/{numSuministro}.htm")
    public @ResponseBody
    String generarSimulacionCuotasConvenio(HttpServletRequest request, @PathVariable (value = "idPersona") String idPersona, @PathVariable (value = "nombreCompleto") String nombreCompleto,
            @PathVariable (value = "cuotaInicial") BigDecimal cuotaInicial, @PathVariable (value = "saldoFinanciar") BigDecimal saldoFinanciar, @PathVariable (value = "numCuotas") BigDecimal numCuotas,
            @PathVariable (value = "tasa") BigDecimal tasa, @PathVariable (value = "cuotaFija") BigDecimal cuotaFija, @PathVariable (value = "numSuministro") Long numSuministro) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            System.out.println("SERVICIO_generarSimulacionCuotasConvenio");                                   
            TO_SimuladorConvenio tO_SimuladorConvenio= delegateMAC.generarSimulacionCuotasConvenio(cuotaInicial, saldoFinanciar, numCuotas, cuotaFija, tasa, numSuministro);
            otassBusinessLocal.registrarOtassLog(Parametro.idTipoLog_CONSULTAR.getInteger(), "APP", null, null, "generarSimulacionCuotasConvenio("+ cuotaInicial +", "+ saldoFinanciar +", "+ numCuotas +", "+ cuotaFija +", "+tasa+")", null, null, null, null, idPersona, nombreCompleto);
            if (tO_SimuladorConvenio != null && tO_SimuladorConvenio.getListaSimulacionConvenio() != null || tO_SimuladorConvenio.getListaSimulacionConvenio().size() > 0) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("CUOTAS GENERADAS CORRECTAMENTE");
                respuesta.setData(JSONSerializer.toJSON(tO_SimuladorConvenio.getListaSimulacionConvenio()).toString());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("ERROR AL GENERAR CUOTAS EN SIMULACIÓN DE CONVENIO");
            }
        } catch (ExceptionComercial ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.toString()); 
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }
    
    //SERVICIO CUANDO HAYA LOGUEO O DESLOGUEO
    //http://localhost:8080/SistemaComercialEPS/servicioWeb/registrarAppInOut/45062626/1/123456/99999/samsumg/v1.0/observacion.htm
    //https://6nz7pqzj-8080.brs.devtunnels.ms/SistemaComercialEPS/servicioWeb/registrarAppInOut/45062626/1/123456/99999/samsumg/v1.0/observacion.htm
    //https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/registrarAppInOut/45062626/1/123456/samsumg/v1.0/observacion.htm
    
    @RequestMapping(value= "/registrarAppInOut/{idPersona}/{nombreCompleto}/{idTipoMovimientoT}/{idCelular}/{ipCelular}/{modeloCelular}/{versionSo}/{observacion}.htm")
    public @ResponseBody String registrarAppInOut(HttpServletRequest request, @PathVariable (value = "idPersona") String idPersona, @PathVariable (value = "nombreCompleto") String nombreCompleto, @PathVariable (value = "idTipoMovimientoT") String idTipoMovimientoT, @PathVariable (value = "idCelular") String idCelular, @PathVariable (value = "ipCelular") String ipCelular, @PathVariable (value = "modeloCelular") String modeloCelular, @PathVariable (value = "versionSo") String versionSo, @PathVariable (value = "observacion") String observacion) {
        TO_Respuesta rpta = new TO_Respuesta();       
        try { 
            System.out.println("SERVICIO_registrarAppInOut");                                   
            otassBusinessLocal.registrarAppInOut(idPersona, nombreCompleto, idTipoMovimientoT, idCelular, ipCelular, modeloCelular, versionSo, observacion);            
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE REGISTRÓ LOG DE INGRESO SALIDA");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString()); 
            System.out.println("ExceptionComercial: " + e.getMessage());   
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("registrarAppInOut", e);
        }         
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    //SERVICIO PARA APP EXPORTAR ARCHIVO
    @RequestMapping(value= "/exportarArchivo.htm", method = RequestMethod.POST)
    public @ResponseBody String exportarArchivo(HttpServletRequest req, @RequestParam("archivo") MultipartFile archivo) {        
        TO_Respuesta rpta = new TO_Respuesta();        
        try { 
            System.out.println("SERVICIO_exportarArchivo");                        
            String idPersona = Util_Request.getString(req, "idPersona");         
            String nombreCompleto = Util_Request.getString(req, "nombreCompleto");         
            Long idProyectoOtass = Util_Request.getLong(req, "idProyectoOtass");                        
            String nombreArchivo = Util_Request.getString(req, "nombreArchivo");                        
            String url = otassBusinessLocal.exportarArchivo(idPersona, nombreCompleto, idProyectoOtass, nombreArchivo, archivo);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(url);
            rpta.setMensaje("SE EXPORTÓ SATISFACTORIAMENTE");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
            System.out.println("ExceptionComercial: " + e.getMessage());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("exportarArchivo.htm", e);
        } 
        return JSONSerializer.toJSON(rpta).toString(); 
    }
    
    // =========================================
    // ============== TICKETERA ===========================
    // =========================================
    
    // MISMO METODO QUE ticket.htm DE ControladorReportes.java
    // http://localhost:8080/SistemaComercialEPS/servicioWeb/ticket.htm?idCorrTicket=100&duplicado=true        
    // https://pruebas.epsgrau.pe/SISGECO/servicioWeb/ticket.htm?idCorrTicket=100&duplicado=true   
    // https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/ticket.htm?idCorrTicket=100&duplicado=true   
    @RequestMapping(value = "ticket.htm", method = RequestMethod.GET)
    public String generarTicket(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) {

        Long idCorrTicket = Util_Request.getLong(request, "idCorrTicket");
        Boolean duplicado = Util_Request.getBoolean(request, "duplicado");
        TO_Ticket toTicket;

        try {
            System.out.println("SERVICIO_ticket.htm");            
            String provincia = servicioUsuario.getUsuarioLogueadoDescripcionProvincia();
            String distrito = servicioUsuario.getUsuarioLogueadoDescripcionDistrito();
            toTicket = servicioReportes.buscarRecaudacionDiariaTicket(idCorrTicket);
            modelo.put("provincia", provincia);
            modelo.put("distrito", distrito);            
            modelo.put("toTicket", toTicket);
            modelo.put("duplicado", duplicado);
        } catch (Exception r) {
            verlog.warn(r.toString(), r);
            return "#";
        }
        return "/reportes/ticket";
    }
    
    // MISMO METODO QUE ticket.htm DE ControladorReportes.java PERO USANDO NUEVO SERVICIO DE IMPRESION (NUEVO JSP)
    // http://localhost:8080/SistemaComercialEPS/servicioWeb/impresionTicket.htm?idCorrTicket=100&duplicado=true    
    // https://pruebas.epsgrau.pe/SISGECO/servicioWeb/impresionTicket.htm?idCorrTicket=100&duplicado=true   
    // https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/impresionTicket.htm?idCorrTicket=100&duplicado=true   
    @RequestMapping(value = "impresionTicket.htm", method = RequestMethod.GET)
    public String impresionTicket(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) {

        Long idCorrTicket = Util_Request.getLong(request, "idCorrTicket");
        Boolean duplicado = Util_Request.getBoolean(request, "duplicado");
        TO_Ticket toTicket;

        try { 
            System.out.println("SERVICIO_impresionTicket_2.htm");
            toTicket = servicioReportes.buscarRecaudacionDiariaTicket(idCorrTicket);
            String ticket = obtenerTicket(toTicket, duplicado);
            System.out.println("ticket: \n" + ticket);
            modelo.put("cadena", ticket);
        } catch (Exception r) {
            verlog.warn(r.toString(), r);
            return "#";
        }
        return "/reportes/impresionTicket";
    }
                
    // SERVICIO IMPRIMIR TICKET DEL LADO DEL SERVIDOR. FALTA CONFIGURIR ACCESO DE SERVIDOR A CLIENTE. OPCION JSP.
    // http://localhost:8080/SistemaComercialEPS/servicioWeb/imprimirTicket/100.htm
    // https://6nz7pqzj-8080.brs.devtunnels.ms/SistemaComercialEPS/servicioWeb/imprimirTicket/100.htm
    // https://pruebas.epsgrau.pe/SISGECO/servicioWeb/imprimirTicket/100.htm
    // https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/imprimirTicket/100.htm
    
    @RequestMapping(value= "/imprimirTicket/{idCorrTicket}.htm") 
    public @ResponseBody String ticket(HttpServletRequest request, @PathVariable (value = "idCorrTicket") Long idCorrTicket) { 
        TO_Respuesta rpta = new TO_Respuesta();  
        TO_Ticket toTicket;
        
        try { 
            System.out.println("SERVICIO_imprimirTicket"); 
            toTicket = servicioReportes.buscarRecaudacionDiariaTicket(idCorrTicket);
            String ticket = obtenerTicket(toTicket, true);
            System.out.println("ticket: " + ticket);
            String mensaje = imprimirImpresora(ticket);            
            if (mensaje.equals("IMPOK")) { 
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("TICKET " + idCorrTicket + " IMPRESO CORRECTAMENTE");
                System.out.println("TICKET " + idCorrTicket + " IMPRESO CORRECTAMENTE");
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("ERROR AL IMPRIMIR TICKET " + idCorrTicket + ": " + mensaje);
                System.out.println("ERROR AL IMPRIMIR TICKET " + idCorrTicket + ": " + mensaje);
            }            
        } catch (ExceptionComercial e) {  
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString()); 
            System.out.println("ExceptionComercial: " + e.getMessage());   
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("EXCEPCION AL IMPRIMIR TICKET " + idCorrTicket, e);
        }         
        return JSONSerializer.toJSON(rpta).toString();
    }        
    
    public String imprimirImpresora(String cadena) {
    	
    	return null;
    	
    	// TODO JAFETH
    	/*
        String rpta;
        SimpleDoc doc;
        PrintService ps = null;
        
        try {            
            AtomicReference<DocFlavor> docFlavor = new AtomicReference(DocFlavor.BYTE_ARRAY.AUTOSENSE);
            AtomicReference<DocAttributeSet> docAttr = new AtomicReference((Object)null);
            AtomicReference<PrintRequestAttributeSet> reqAttr = new AtomicReference(new HashPrintRequestAttributeSet());
            AtomicReference<String> jobName = new AtomicReference("ticket");            
            doc = new SimpleDoc(cadena.getBytes(), (DocFlavor)docFlavor.get(), (DocAttributeSet)docAttr.get());
            ((PrintRequestAttributeSet)reqAttr.get()).add(new JobName((String)jobName.get(), Locale.getDefault()));        
            PrintService[] arrayPrinters = PrintServiceLookup.lookupPrintServices((DocFlavor)null, (AttributeSet)null);           
            for(int i = 0; i < arrayPrinters.length; ++i) {
               PrintService printService = arrayPrinters[i];
               if ("sisgecoimp".equals(printService.getName().trim().toLowerCase())) {
                  ps = printService;
                  break;
               }
            }
            if (ps == null) return "No se encontro Ticketera: SISGECOIMP";                   
//            if (1 == 1) return "nope";
            DocPrintJob pj = ps.createPrintJob();
            pj.print(doc, (PrintRequestAttributeSet)reqAttr.get()); // IMPRIME
            rpta = "IMPOK";
        
        } catch (PrintException ex) {
            verlog.warn("PrintException: ", ex);
            return ex.getMessage();
         }
        return rpta;
        */
    }
    
    private String obtenerTicket(TO_Ticket toTicket, Boolean duplicado) {
        StringBuilder ticket = new StringBuilder();
        List<TO_TicketDetalle> listRecibosPagados = toTicket.getListRecibosPagados();
                
        ticket.append(centrarTexto(Constantes.TITULO_TICKET, Constantes.NUM_COLUMNAS_PAPEL)).append("\n");         
        ticket.append(centrarTexto(Constantes.NOMBRE_EMPRESA, Constantes.NUM_COLUMNAS_PAPEL)).append("\n"); 
        ticket.append(centrarTexto(Constantes.RUC_EMPRESA, Constantes.NUM_COLUMNAS_PAPEL)).append("\n"); 
        ticket.append(centrarTexto(toTicket.getToTicketCabecera().getDireccionZonal().replace("<br>", ""),40)).append("\n");
        ticket.append(centrarTexto(Fecha.cambiarFormatoInmediato(toTicket.getToTicketCabecera().getFechaTransaccion(),Fecha.DATE_FORMAT_hhmmss),40)).append("\n"); 
        ticket.append("TRANSACCION: ").append(toTicket.getToTicketCabecera().getIdCorrTicket()).append("\n");
        ticket.append(acortarTexto("CAJERO: " + toTicket.getToTicketCabecera().getNombreRecaudador(), Constantes.NUM_COLUMNAS_PAPEL)).append("\n");
        ticket.append(acortarTexto("CLIENTE: " + toTicket.getToTicketCabecera().getNombreCompletoCliente(), Constantes.NUM_COLUMNAS_PAPEL)).append("\n");
        ticket.append(acortarTexto("DIRECCION: " + toTicket.getToTicketCabecera().getDireccionCliente(), Constantes.NUM_COLUMNAS_PAPEL)).append("\n");
        ticket.append("SUMINISTRO: ").append(toTicket.getToTicketCabecera().getNumInscripcion()).append("\n");
        ticket.append("TIPO PAGO: ").append(toTicket.getToTicketCabecera().getDescTipoPagoRecibo()).append("\n");        
        ticket.append(Constantes.SANGRIA_REIBOS_CABECERA).append("DOCUMENTO").append(Constantes.SANGRIA_REIBOS_CABECERA).append("PERIODO").append(Constantes.SANGRIA_REIBOS_DETALLE_IMPORTE).append("IMPORTE").append("\n");          
        for (TO_TicketDetalle listRecibosPagado : listRecibosPagados)
            ticket.append(Constantes.SANGRIA_REIBOS_DETALLE).append(listRecibosPagado.getCodigoRecibo()).append(Constantes.SANGRIA_REIBOS_DETALLE).append(listRecibosPagado.getPeriodoRecibo()).append(Constantes.SANGRIA_REIBOS_DETALLE_IMPORTE).append(listRecibosPagado.getImporteRecibo()).append("\n");
        ticket.append("TOTAL           S/ ").append(Constantes.SANGRIA_REIBOS_TOTALES).append(toTicket.getToTicketCabecera().getMontoRecaudado()).append("\n");
        ticket.append("IMP. RECIBIDO   S/ ").append(Constantes.SANGRIA_REIBOS_TOTALES).append(toTicket.getToTicketCabecera().getMontoEntregado() == null ? "": toTicket.getToTicketCabecera().getMontoEntregado()).append("\n");
        ticket.append("VUELTO          S/ ").append(Constantes.SANGRIA_REIBOS_TOTALES).append(toTicket.getToTicketCabecera().getMontoVuelto() == null ? "": toTicket.getToTicketCabecera().getMontoVuelto()).append("\n");        
        if(toTicket.getToTicketCabecera().getEstaProgramaCortes() != null && toTicket.getToTicketCabecera().getEstaProgramaCortes()) ticket.append("  ** CLIENTE ESTA EN PROGRAMA DE CORTES **  ");
        if(duplicado) ticket.append("  ** ESTE TICKET ES UN DUPLICADO **  ");        
        ticket.append("\n \n \n \n \n \n \n \n \n \n");
        ticket.append(""+(char)29+(char)86+(char)0);  
        return ticket.toString();  
    }
    
    public String centrarTexto(String texto, int numColumnas){
        
        int numColumnasAux = numColumnas - 1;
        int mitadColumnas = (numColumnasAux/2);
        int tamanoTexto = texto.length();
        int tamanoTextoAux = tamanoTexto - 1;
        int mitadTexto = (tamanoTextoAux/2);
        int numEspaciosEnBlancoParaCentrar = mitadColumnas - mitadTexto;
        String espaciosEnBlancoParaCentrar = "";
        for (int i = 0; i < numEspaciosEnBlancoParaCentrar; i++) espaciosEnBlancoParaCentrar +=" ";                                    
        texto = espaciosEnBlancoParaCentrar + texto;
        return texto;
    }
    
    public String acortarTexto(String texto, int numColumnas){
        if (texto.length()>numColumnas) texto = texto.substring(0, numColumnas);         
        return texto;
    }
    
    // ============== APP GOTITAS =====================
    
    // METODO PARA PROBAR EL ENVIO DE TEMRINOS Y CONDIICONES 
    @RequestMapping(value = "obtenerTerminosYCondiciones.htm")
    public @ResponseBody String obtenerTerminosYCondiciones() {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            System.out.println("======== obtenerTerminosYCondiciones.htm");
            String terminosYCondiciones = servicioParametros.getParametro("TERMINOS_CONDICIONES_PAGO_APP_GOTITA");
            System.out.println("terminosYCondiciones : " + terminosYCondiciones);
            respuesta.setId(TO_Respuesta.EXITO);       
            respuesta.setData(terminosYCondiciones);            
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn("obtenerTerminosYCondiciones.htm; " + e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    // PARA MANDAR POR POSTMAN LOS VALORES (nroinscripcion) POR FORMDATA EL METODO DEBE SER POST AHI SE PUEDE USAR EL  HttpServletRequest
    // SI NO SE PONE METODO EN LA FUNCION EN EL POSTAMN SE PUEDE USAR PERO CON POST, NO CON GET
    // SI SE USA EL RequestParam DEBE INDICARSE EL METODO POST O NO INDICAR METODO
   @RequestMapping(value = "obtenerCliente.htm", method = RequestMethod.POST)   
    public @ResponseBody String obtenerCliente(HttpServletRequest req) { //, @RequestParam("nroinscripcion") Long nroinscripcion) {
        TO_Respuesta respuesta = new TO_Respuesta();    
        try {
            System.out.println("======== obtenerCliente.htm");      
            Long nroinscripcion = Util_Request.getLong(req, "nroinscripcion");  
            System.out.println("nroinscripcion : " + nroinscripcion);
            TableBeanBinding_App_Gotita_Cliente tableBeanBinding_App_Gotita_Cliente = delegateRecaudacion.obtenerCliente(nroinscripcion);            
            if(tableBeanBinding_App_Gotita_Cliente == null){
                respuesta.setId(TO_Respuesta.FRACASO);                         
                respuesta.setMensaje("NO SE ENCONTRÓ DATOS DE SUMINISTRO");   
            } else{
                respuesta.setId(TO_Respuesta.EXITO);         
                respuesta.setData(JSONSerializer.toJSON(tableBeanBinding_App_Gotita_Cliente).toString()); 
                respuesta.setMensaje("SE ENCONTRÓ DATOS DE SUMINISTRO");
            }                            
        } catch (Exception e) {   
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());  
            verlog.warn("obtenerCliente.htm " + e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();  
    }
    
    @RequestMapping(value = "obtenerRecibos.htm", method = RequestMethod.POST)    
    public @ResponseBody String obtenerRecibos(HttpServletRequest req) {
        TO_Respuesta respuesta = new TO_Respuesta();    
        try {
            System.out.println("======== obtenerRecibos.htm");       
            Long nroinscripcion = Util_Request.getLong(req, "nroinscripcion");  
            System.out.println("nroinscripcion : " + nroinscripcion);
            List<TableBeanBinding_App_Gotita_Recibos> listaRecibos = delegateRecaudacion.obtenerRecibos(nroinscripcion);            
            if(listaRecibos == null || listaRecibos.isEmpty()){
                respuesta.setId(TO_Respuesta.FRACASO);                         
                respuesta.setMensaje("NO SE ENCONTRARON RECIBOS");   
            } else{
                respuesta.setId(TO_Respuesta.EXITO);         
                respuesta.setData(JSONSerializer.toJSON(listaRecibos).toString()); 
                respuesta.setMensaje("SE ENCONTRARON RECIBOS");
            }                            
        } catch (Exception e) {   
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());  
            verlog.warn("obtenerRecibos.htm " + e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();  
    }
    
    @RequestMapping(value = "obtenerPagos.htm", method = RequestMethod.POST)    
    public @ResponseBody String obtenerPagos(HttpServletRequest req) {
        TO_Respuesta respuesta = new TO_Respuesta();    
        try {
            System.out.println("======== obtenerPagos.htm");       
            Long nroinscripcion = Util_Request.getLong(req, "nroinscripcion");  
            System.out.println("nroinscripcion : " + nroinscripcion);
            List<TableBeanBinding_App_Gotita_Pagos> listaPagos = delegateRecaudacion.obtenerPagos(nroinscripcion);            
            if(listaPagos == null || listaPagos.isEmpty()){
                respuesta.setId(TO_Respuesta.FRACASO);                         
                respuesta.setMensaje("NO SE ENCONTRARON PAGOS");   
            } else{
                respuesta.setId(TO_Respuesta.EXITO);         
                respuesta.setData(JSONSerializer.toJSON(listaPagos).toString()); 
                respuesta.setMensaje("SE ENCONTRARON PAGOS");
            }                            
        } catch (Exception e) {   
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());  
            verlog.warn("obtenerPagos.htm " + e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();  
    }
    
    
    
    // ================================================================
    // ======================= INTERVECNION 5 =========================
    // ================================================================
    
    //SERVICIO CONSULTAR DATOS DE FICHA CATASTRAL DE UN SUMINISTRO
    //http://localhost:8080/SistemaComercialEPS/servicioWeb/consultarFichaCastastral/76061631.htm
    //https://6nz7pqzj-8080.brs.devtunnels.ms/SistemaComercialEPS/servicioWeb/consultarFichaCastastral/76061631.htm
    //https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/consultarFichaCastastral/76061631.htm
    // http://localhost:8080/SISGECO/servicioWeb/consultarFichaCastastral/76061631.htm
    
    @RequestMapping(value= "/consultarFichaCastastral/{numSuministro}.htm")
    public @ResponseBody String consultarFichaCastastral(HttpServletRequest request, @PathVariable (value = "numSuministro") Long numSuministro) {
        TO_Respuesta rpta = new TO_Respuesta();       
        try { 
            System.out.println("SERVICIO_consultarFichaCastastral");                                   
            TO_FichaCatastral to_FichaCatastral = delegateCatastro.obtenerDatosFichaCatastral(numSuministro);
            rpta.setData(JSONSerializer.toJSON(to_FichaCatastral).toString());
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("FICHA CATASTRAL ENCONTRADA");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString()); 
            System.out.println("ExceptionComercial: " + e.getMessage());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("consultarFichaCastastral", e);
        }        
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    //SERVICIO CONSULTAR LISTAS PARA FICHA    
    // http://localhost:8080/SistemaComercialEPS/servicioWeb/consultarFichaCastastralListas.htm    
    // http://localhost:8080/SISGECO/servicioWeb/consultarFichaCastastralListas.htm    
    // https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/consultarFichaCastastralListas.htm
    // https://pruebas.epsgrau.pe/SISGECO/servicioWeb/consultarFichaCastastralListas.htm
    // https://6nz7pqzj-8080.brs.devtunnels.ms/SistemaComercialEPS/servicioWeb/consultarFichaCastastralListas.htm
    
    @RequestMapping(value= "/consultarFichaCastastralListas.htm")
    public @ResponseBody String consultarFichaCastastralListas(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();       
        try { 
            System.out.println("SERVICIO_consultarFichaCastastralListas");                                   
            TO_FichaCatastralListas_Otass fichaCatastralOtassListas = delegateCatastro.obtenerDatosFichaCatastralListas();            
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(fichaCatastralOtassListas).toString());
            rpta.setMensaje("LISTAS PARA FICHA CATASTRAL ENVIADAS CORRECTAMENTE.");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString()); 
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("consultarFichaCastastralListas", e);
        }        
        return JSONSerializer.toJSON(rpta).toString();  
    }
    
    @RequestMapping(value= "obtenerProvincias_OLD.htm") // METODO FUNCIONAL PERO MEJOR REUSAR EL YA HECHO 
    public @ResponseBody String obtenerProvincias_OLD() {
        JSONArray temp = new JSONArray();
        List<TbProvincia> ds = servicioListas.getListadoProvincias();
        for (TbProvincia d : ds) {
            if (d.getIdProvincia() != 0) {
                JSONObject jsono = new JSONObject();
                jsono.put("idProvincia", d.getIdProvincia());
                jsono.put("descripcionProvincia", d.getDescripcionProvincia());
                temp.add(jsono);
            }
        }
        return temp.toString();
    }  
    
    // http://localhost:8080/SISGECO/servicioWeb/obtenerProvincias.htm
    @RequestMapping(value= "obtenerProvincias.htm")
    public @ResponseBody String obtenerProvincias() {
        return controladorSpringHttpRemoto.listarProvincias();
    }
    
    // http://localhost:8080/SISGECO/servicioWeb/obtenerProvinciasParaUsuario/{idProvinciaUsuario}.htm
    // PONIENDO EXPLICATAMENTE POST O NO, EN EL POSTMAN DEBE IR POST PARA CUANDO SE MANDE POR FORM DATA Y EN EL METODO DEBE RECIBIR USANDO EL REQUEST
    // @RequestMapping(value= "obtenerProvincias.htm")
//    public @ResponseBody String obtenerProvinciasParaUsuario(HttpServletRequest request) {
    @RequestMapping(value= "obtenerProvinciasParaUsuario/{idProvinciaUsuario}.htm")
     public @ResponseBody String obtenerProvinciasParaUsuario(@PathVariable (value = "idProvinciaUsuario") Integer idProvinciaUsuario) {    
        JSONArray temp = new JSONArray();        
        List<TbProvincia> ds = servicioListas.getListadoProvincias();       
//        Integer idProvinciaUsuario = Util_Request.getInt(request, "idProvinciaUsuario");  // SI SE USA FORMA DATA
        System.out.println("idProvinciaUsuario: " + idProvinciaUsuario);
        for (TbProvincia d : ds) {
            if (d.getIdProvincia() != 0) {
                if (d.getIdProvincia() == idProvinciaUsuario) {
                    JSONObject jsono = new JSONObject();
                    jsono.put("idProvincia", d.getIdProvincia());
                    jsono.put("descripcionProvincia", d.getDescripcionProvincia());
                    temp.add(jsono);                    
                    break;
                }                
            }
        }
        return temp.toString();
    }
    
    @RequestMapping(value= "obtenerDistritos/{idProvincia}_old.htm")
    public @ResponseBody String obtenerDistritos_old(@PathVariable (value = "idProvincia") Integer idProvincia) throws Exception {
        JSONArray temp = new JSONArray();
            GestionDelegate delegateCM = controladorMAC.getDelegateCM();
            List<TbDistrito> ds = idProvincia.equals(0) ? servicioListas.getListadoDistritos() : delegateCM.buscarDistritos(idProvincia);
            for (TbDistrito d : ds) {
                if (d.getTbDistritoPK().getIdDistrito() != 0) {
                    JSONObject jsono = new JSONObject();
                    jsono.put("idDistrito", d.getTbDistritoPK().getIdDistrito());
                    jsono.put("descripcionDistrito", d.getDescripcionDistrito());
                    jsono.put("idProvincia", d.getTbDistritoPK().getIdProvincia());
                    temp.add(jsono);
                }
            }
            return temp.toString();
    }  
    // http://localhost:8080/SISGECO/servicioWeb/obtenerDistritos/{idProvincia}.htm
    @RequestMapping(value= "obtenerDistritos/{idProvincia}.htm")
    public @ResponseBody String obtenerDistritos(@PathVariable (value = "idProvincia") Integer idProvincia) {
        return controladorSpringHttpRemoto.buscarDistritos(idProvincia);
    } 
    // http://localhost:8080/SISGECO/servicioWeb/obtenerSectores/{idProvincia}/{idDistrito}.htm
    @RequestMapping(value = "obtenerSectores/{idProvincia}/{idDistrito}.htm")
    public @ResponseBody
    String obtenerSectores(@PathVariable (value = "idProvincia") String idProvincia, @PathVariable (value = "idDistrito") String idDistrito) throws Exception {
         return controladorSpringHttpRemoto.obtenerSectoresComerciales(idProvincia, idDistrito);
    }
    // http://localhost:8080/SISGECO/servicioWeb/obtenerManzanas/{idProvincia}/{idDistrito}/{idSector}.htm
    @RequestMapping(value = "obtenerManzanas/{idProvincia}/{idDistrito}/{idSector}.htm")
    public @ResponseBody
    String obtenerManzanas(@PathVariable (value = "idProvincia") String idProvincia, @PathVariable (value = "idDistrito") String idDistrito, @PathVariable (value = "idSector") String idSector) throws Exception {
         return controladorSpringHttpRemoto.obtenerManzanas(idProvincia, idDistrito, idSector);
    }
    // http://localhost:8080/SISGECO/servicioWeb/obtenerZonas/{idProvincia}/{idDistrito}.htm
    @RequestMapping(value = "obtenerZonas/{idProvincia}/{idDistrito}.htm")
    public @ResponseBody
    String obtenerZonas(@PathVariable (value = "idProvincia") String idProvincia, @PathVariable (value = "idDistrito") String idDistrito) throws Exception {
         return controladorSpringHttpRemoto.obtenerZonasPorProvinciaDistrito(idProvincia, idDistrito);
    }
    // http://localhost:8080/SISGECO/servicioWeb/obtenerVias/{idProvincia}/{idDistrito}.htm
    @RequestMapping(value = "obtenerVias/{idProvincia}/{idDistrito}.htm")
    public @ResponseBody
    String obtenerVias(@PathVariable (value = "idProvincia") String idProvincia, @PathVariable (value = "idDistrito") String idDistrito) throws Exception {
         return controladorSpringHttpRemoto.obtenerViasPorProvinciaDistrito(idProvincia, idDistrito);
    }
    // http://localhost:8080/SISGECO/servicioWeb/obtenerManzanasMunicipales.htm
    @RequestMapping(value= "obtenerManzanasMunicipales.htm")
    public @ResponseBody String obtenerManzanasMunicipales() {
        return controladorSpringHttpRemoto.listaManzanasSISGECO_WS();
    }    
        
    //SERVICIO PARA APP REGISTRAR VISITA OTASS - NO TERMINADO     
    @RequestMapping(value= "/registrarVisitaI5.htm", method = RequestMethod.POST)
    public @ResponseBody String registrarVisitaI5(HttpServletRequest req, @RequestParam("foto1") MultipartFile foto1, @RequestParam("foto2") MultipartFile foto2, @RequestParam("foto2") MultipartFile foto3, @RequestParam("foto2") MultipartFile foto4, @RequestParam("foto2") MultipartFile foto5) {        
        TO_Respuesta rpta = new TO_Respuesta();        
        try {             
            System.out.println("SERVICIO_registrarVisitaI5: " + Util_Request.getString(req, "idPersona"));            
            TO_ProyectoOtassPadronDetalleVisita toProyectoOtassPadronDetalleVisita = new TO_ProyectoOtassPadronDetalleVisita();            
            TO_FichaCatastral_Otass toFichaCatastralOtass = new TO_FichaCatastral_Otass();            
            
            // DATOS REGISTRO            
            String longitud = Util_Request.getString(req, "longitud");            
            String latitud = Util_Request.getString(req, "latitud");                     
            String idPersona = Util_Request.getString(req, "idPersona");         
            String nombreCompleto = Util_Request.getString(req, "nombreCompleto");         
            Long idProyectoOtass = Util_Request.getLong(req, "idProyectoOtass");            
            Long idProyectoOtassZonal = Util_Request.getLong(req, "idProyectoOtassZonal");            
            Integer idActividad = Util_Request.getInt(req, "idActividad");            
            Integer idEstadoVisitaT = Util_Request.getInt(req, "idEstadoVisitaT");
            Date fechaRegistro = Util_Request.getDate(req, "fechaRegistro");
            
//            toProyectoOtassPadronDetalleVisita.setIdCorrFicha(idCorrFicha);
            toProyectoOtassPadronDetalleVisita.setLongitud(longitud);
            toProyectoOtassPadronDetalleVisita.setLatitud(latitud);            
            toProyectoOtassPadronDetalleVisita.setIdPersona(idPersona);
            toProyectoOtassPadronDetalleVisita.setNombreCompleto(nombreCompleto);
//            toProyectoOtassPadronDetalleVisita.setIdProyectoOtass(idProyectoOtass);
//            toProyectoOtassPadronDetalleVisita.setIdProyectoOtassZonal(idProyectoOtassZonal);
//            toProyectoOtassPadronDetalleVisita.setIdActividad(idActividad);
            toProyectoOtassPadronDetalleVisita.setIdEstadoVisitaT(idEstadoVisitaT);
            toProyectoOtassPadronDetalleVisita.setFechaRegistro(fechaRegistro);
    
            // IDENTIFICACION
            Long idCorrFicha = Util_Request.getLong(req, "idCorrFicha");            
            Long numeroFicha = Util_Request.getLong(req, "numeroFicha");
            Integer idProvincia = Util_Request.getInt(req, "idProvincia");
            Integer idDistrito = Util_Request.getInt(req, "idDistrito");
            Integer idSector = Util_Request.getInt(req, "idSector");
            Integer idManzana = Util_Request.getInt(req, "idManzana");
            Integer lote = Util_Request.getInt(req, "lote");
            Integer sublote = Util_Request.getInt(req, "sublote");        
            Integer idProvinciaNuevo = Util_Request.getInt(req, "idProvinciaNuevo");
            Integer idDistritoNuevo = Util_Request.getInt(req, "idDistritoNuevo");
            Integer idSectorNuevo = Util_Request.getInt(req, "idSectorNuevo");
            Integer idManzanaNuevo = Util_Request.getInt(req, "idManzanaNuevo");
            Integer loteNuevo = Util_Request.getInt(req, "loteNuevo");
            Integer subloteNuevo = Util_Request.getInt(req, "subloteNuevo");
            Long numInscripcion = Util_Request.getLong(req, "numInscripcion");
            String idTipoObservacionSuministroT = Util_Request.getString(req, "idTipoObservacionSuministroT");
            Long numInscripcionNuevo = Util_Request.getLong(req, "numInscripcionNuevo");  
            
            toFichaCatastralOtass.setNumeroFicha(numeroFicha);
            toFichaCatastralOtass.setIdProvincia(idProvincia);
            toFichaCatastralOtass.setIdDistrito(idDistrito);
            toFichaCatastralOtass.setIdSector(idSector);
            toFichaCatastralOtass.setIdManzana(idManzana);
            toFichaCatastralOtass.setLote(lote);
            toFichaCatastralOtass.setSublote(sublote);
            toFichaCatastralOtass.setIdProvinciaNuevo(idProvinciaNuevo);
            toFichaCatastralOtass.setIdDistritoNuevo(idDistritoNuevo);
            toFichaCatastralOtass.setIdSectorNuevo(idSectorNuevo);
            toFichaCatastralOtass.setIdManzanaNuevo(idManzanaNuevo);
            toFichaCatastralOtass.setLoteNuevo(loteNuevo);
            toFichaCatastralOtass.setSubloteNuevo(subloteNuevo);
            toFichaCatastralOtass.setNumInscripcion(numInscripcion);
            toFichaCatastralOtass.setIdTipoObservacionSuministroT(idTipoObservacionSuministroT);
            toFichaCatastralOtass.setNumInscripcionNuevo(numInscripcionNuevo);
            
            // datosCliente
            /*
            String idTipoDocT = Util_Request.getString(req, "idTipoDocT");                     
            String idCliente = Util_Request.getString(req, "idCliente");         
            String nombres = Util_Request.getString(req, "nombres");         
            String razonSocial = Util_Request.getString(req, "razonSocial");         
            String apellidoPaterno = Util_Request.getString(req, "apellidoPaterno");         
            String apellidoMaterno = Util_Request.getString(req, "apellidoMaterno");         
            String idTipoResponsableT = Util_Request.getString(req, "idTipoResponsableT");         
            String email = Util_Request.getString(req, "email");         
            String celular = Util_Request.getString(req, "celular");         
            String telefono = Util_Request.getString(req, "telefono"); 
            */
            
            String idTipoDocumentoEntrevistadoT = Util_Request.getString(req, "idTipoDocumentoEntrevistadoT");
            String numDocumentoEntrevistado = Util_Request.getString(req, "numDocumentoEntrevistado");    
            String nombresEntrevistado = Util_Request.getString(req, "nombresEntrevistado");
            String apellidoPaternoEntrevistado = Util_Request.getString(req, "apellidoPaternoEntrevistado");
            String apellidoMaternoEntrevistado = Util_Request.getString(req, "apellidoMaternoEntrevistado");
            String idTipoResponsableEntrevistadoT = Util_Request.getString(req, "idTipoResponsableEntrevistadoT");        
            String observaciones = Util_Request.getString(req, "observaciones");
            String croquis = Util_Request.getString(req, "croquis"); 
            
            toFichaCatastralOtass.setIdTipoDocumentoEntrevistadoT(idTipoDocumentoEntrevistadoT);
            toFichaCatastralOtass.setNumDocumentoEntrevistado(numDocumentoEntrevistado);
            toFichaCatastralOtass.setNombresEntrevistado(nombresEntrevistado);
            toFichaCatastralOtass.setApellidoPaternoEntrevistado(apellidoPaternoEntrevistado);
            toFichaCatastralOtass.setApellidoMaternoEntrevistado(apellidoMaternoEntrevistado);
            toFichaCatastralOtass.setIdTipoResponsableEntrevistadoT(idTipoResponsableEntrevistadoT);
            toFichaCatastralOtass.setObservaciones(observaciones);
            toFichaCatastralOtass.setCroquis(croquis);
            
            //direccionPredio
            /*
            Integer idDistrito = Util_Request.getInt(req, "idDistrito");         
            Integer idProvincia = Util_Request.getInt(req, "idProvincia");         
            Integer idVia = Util_Request.getInt(req, "idVia");         
            Integer numVia = Util_Request.getInt(req, "numVia");         
            Integer idZona = Util_Request.getInt(req, "idZona");         
            Integer numZona = Util_Request.getInt(req, "numZona");                     
            String manzana = Util_Request.getString(req, "manzana");       
            String lote = Util_Request.getString(req, "lote");         
            String numero = Util_Request.getString(req, "numero");                     
            String numDepartamento = Util_Request.getString(req, "numDepartamento");                     
            */
                                                
            List<MultipartFile> listaFotos = new ArrayList<MultipartFile>();
            listaFotos.add(foto1);    
            listaFotos.add(foto2);    
            listaFotos.add(foto3);    
            listaFotos.add(foto4);    
            listaFotos.add(foto5);    
                                                
            otassBusinessLocal.registrarVisitaI5(toFichaCatastralOtass);
            
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE REGISTRO SATISFACTORIAMENTE");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
            System.out.println("ExceptionComercial: " + e.getMessage());
        } catch (Exception e) {            
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("EXCEPCION", e);
        } 
        return JSONSerializer.toJSON(rpta).toString(); 
    }
    
    
    // ================================================================
    // ================================================================


    // ========== REGISTRO DOCUMENTO TRASS EN SISTEMA DE NOTIFICACIONES
    // http://localhost:8080/SISGECO/servicioWeb/registrarNotificacionRespuestaSunass.htm
    
    @RequestMapping(value = "registrarNotificacionRespuestaSunass.htm", method = RequestMethod.POST)        
    public @ResponseBody String registrarNotificacionRespuestaSunass(HttpServletRequest req, @RequestParam("archivoDocumentoSunass") MultipartFile archivoDocumentoSunass) {  
        TO_Respuesta respuesta = new TO_Respuesta();    
        try {
            System.out.println("======== registrarNotificacionRespuestaSunass.htm");       
            Long numInscripcion = Util_Request.getLong(req, "numInscripcion");  
            String idTipoAsuntoNotificacionRespuestaSunassT = Util_Request.getString(req, "idTipoAsuntoNotificacionRespuestaSunassT");  
            Long numApelacion = Util_Request.getLong(req, "numApelacion");  
            String numDocumentoNotificacionRespuestaSunass = Util_Request.getString(req, "numDocumentoNotificacionRespuestaSunass");             
            String idUsuarioRegistro = Util_Request.getString(req, "idUsuarioRegistro");             
            String nombreUsuarioRegistro = Util_Request.getString(req, "nombreUsuarioRegistro");             
            System.out.println("numInscripcion : " + numInscripcion);            
            System.out.println("numDocumentoNotificacionRespuestaSunass : " + numDocumentoNotificacionRespuestaSunass);            
            System.out.println("idTipoAsuntoNotificacionRespuestaSunassT : " + idTipoAsuntoNotificacionRespuestaSunassT);            
            delegateMAC.registrarNotificacionRespuestaSunass(numInscripcion, idTipoAsuntoNotificacionRespuestaSunassT, numApelacion, numDocumentoNotificacionRespuestaSunass, idUsuarioRegistro, nombreUsuarioRegistro, archivoDocumentoSunass);            
            respuesta.setId(TO_Respuesta.EXITO);                     
            respuesta.setMensaje("SE REGISTRO CORRECTAMENTE");                                    
        } catch (ExceptionComercial e) {   
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(e.toString());  
            verlog.warn("registrarNotificacionResolucionSunassPorOAJ.htm " + e.toString(), e);        
        } catch (Exception e) {   
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());  
            verlog.warn("registrarNotificacionResolucionSunassPorOAJ.htm " + e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();  
    }
    
    // http://localhost:8080/SISGECO/servicioWeb/obtenerTipoAsuntoNotificacionTrassAOaj.htm
    // http://localhost:8080/SISGECO/servicioWeb/obtenerTipoAsuntoNotificacionRespuestaSunass.htm
    // obtenerTipoAsuntoNotificacionTrassAOaj
    @RequestMapping(value = "obtenerTipoAsuntoNotificacionRespuestaSunass.htm")
    public @ResponseBody
    String obtenerTipoAsuntoNotificacionRespuestaSunass() throws Exception {
        List<TbObjetoTipo> listaTipoAsuntoNotificacionTrassAOaj = servicioListas.getListaTipoAsuntooNotificacionRespuestaSunass();  
        JSONArray temp = new JSONArray();        
         for (TbObjetoTipo ot : listaTipoAsuntoNotificacionTrassAOaj) {            
            JSONObject jsono = new JSONObject();
            jsono.put("id", ot.getTbObjetoTipoPK().getIdObjetoTipo());
            jsono.put("descripcion", ot.getDescripcion());
            temp.add(jsono);                    
        }
         return temp.toString();
    }
    
    // ======================= LISTA PROYECTOS OTASS LOGUEO
    
    // http://localhost:8080/SISGECO/servicioWeb/obtenerListaProyectosOtass.htm    
    @RequestMapping(value= "obtenerListaProyectosOtass.htm")
    public @ResponseBody String obtenerListaProyectosOtass() {
                
        JSONArray temp = new JSONArray();
        try{                                
            List<TbProyectoOtass> listaProyectoOtass = otassBusinessLocal.obtenerListaTbProyectoOtass();
            for (TbProyectoOtass proyectoOtass : listaProyectoOtass) {            
                    JSONObject jsono = new JSONObject();
                    jsono.put("id", proyectoOtass.getIdProyectoOtass());
                    jsono.put("descripcion", proyectoOtass.getNombreProyectoOtass());
                    temp.add(jsono);            
            }
        }
        catch (Exception e) {                        
            verlog.warn("EXCEPCION: ", e);
        } 
        return temp.toString();
    } 
    
    // =========== PADRON DETALLE ASIGANDO A PERSONAL =========
    
    // http://localhost:8080/SISGECO/servicioWeb/buscarPadronDetalleAsigando/7/45062626/NILSON.htm
    // https://pruebas.epsgrau.pe/SISGECO/servicioWeb/buscarPadronDetalleAsigando/7/45062626/NILSON.htm
    // https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/buscarPadronDetalleAsigando/7/45062626/NILSON.htm
    
    @RequestMapping(value = "buscarPadronDetalleAsignado/{idProyectoOtass}/{idPersona}/{nombreCompleto}.htm")
    public @ResponseBody String buscarPadronDetalleAsignado(HttpServletRequest request, @PathVariable (value = "idProyectoOtass") Long idProyectoOtass, @PathVariable (value = "idPersona") String idPersona, @PathVariable (value = "nombreCompleto") String nombreCompleto) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try { 
            System.out.println("======= buscarPadronDetalleAsigando =========="); 
            List<Ota_TableBeanBinding_Padron_Detalle_Asignado> lista = otassBusinessLocal.buscarPadronDetalleAsignado(idProyectoOtass, idPersona, nombreCompleto);
            if (lista != null && !lista.isEmpty()) {
                respuesta.setMensaje(lista.size() + " SUMINISTROS ASIGNADOS");
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(lista).toString());
            } else {
                respuesta.setMensaje("PERSONA NO TIENE PADRON ASIGNADO");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());            
            verlog.warn("buscarPadronDetalleAsigando.htm", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
        // http://localhost:8080/SISGECO/servicioWeb/consultarListaGasfiteroEnLocalidad/7/45062626/NILSON.htm
    // https://pruebas.epsgrau.pe/SISGECO/servicioWeb/consultarListaGasfiteroEnLocalidad/7/45062626/NILSON.htm
    // https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/consultarListaGasfiteroEnLocalidad/7/45062626/NILSON.htm
    
    @RequestMapping(value = "consultarListaGasfiteroEnLocalidad/{idProyectoOtass}/{idPersona}/{nombreCompleto}.htm")
    public @ResponseBody String consultarListaGasfiteroEnLocalidad(HttpServletRequest request, @PathVariable (value = "idProyectoOtass") Long idProyectoOtass, @PathVariable (value = "idPersona") String idPersona, @PathVariable (value = "nombreCompleto") String nombreCompleto) throws Exception {
        System.out.println("=========== consultarListaGasfiteroEnLocalidad ================");
        List<Ota_TableBeanBinding_Personal> listaPersonalOtassGasfiterosLocalidad = otassBusinessLocal.consultarListaTbProyectoOtassPersonalGasfiteroEnLocalidadDTO(idProyectoOtass, idPersona, nombreCompleto);            
        JSONArray temp = new JSONArray();        
        for (Ota_TableBeanBinding_Personal gasfitero : listaPersonalOtassGasfiterosLocalidad) {            
            JSONObject jsono = new JSONObject();
            jsono.put("id", gasfitero.getId());
            jsono.put("descripcion", gasfitero.getNombreCompleto());
            temp.add(jsono);                    
        }
        return temp.toString();
    }
    
    // =========== PADRON DETALLE ASIGANDO A PERSONAL APP TOMA DE LECTURA =========
    
    // http://localhost:8080/SISGECO/servicioWeb/buscarPadronDetalleAsignadoSuministrosTomaLectura/76937187.htm
    // https://pruebas.epsgrau.pe/SISGECO/servicioWeb/buscarPadronDetalleAsignadoSuministrosTomaLectura/76937187.htm
    // https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/buscarPadronDetalleAsignadoSuministrosTomaLectura/76937187.htm
    
    @RequestMapping(value = "buscarPadronDetalleAsignadoSuministrosTomaLectura/{idPersona}.htm")
    public @ResponseBody String buscarPadronDetalleAsignadoSuministrosTomaLectura(HttpServletRequest request, @PathVariable (value = "idPersona") String idPersona) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try { 
            System.out.println("======= buscarPadronDetalleAsignadoTomaLectura =========="); 
            List<TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura> lista = delegateMedicion.buscarPadronDetalleAsignadoSuministrosTomaLectura(idPersona);
            if (lista != null && !lista.isEmpty()) {
                respuesta.setMensaje(lista.size() + " SUMINISTROS ASIGNADOS");
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(lista).toString());
            } else {
                respuesta.setMensaje("PERSONA NO TIENE PADRON ASIGNADO");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());            
            verlog.warn("buscarPadronDetalleAsignadoSuministrosTomaLectura.htm", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    // http://localhost:8080/SISGECO/servicioWeb/buscarSuministrosAsignadosTomaLectura/45062626.htm
    // https://pruebas.epsgrau.pe/SISGECO/servicioWeb/buscarSuministrosAsignadosTomaLectura/45062626.htm
    // https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/buscarSuministrosAsignadosTomaLectura/45062626.htm
    
    @RequestMapping(value = "buscarSuministrosAsignadosTomaLectura/{idPersona}.htm")
    public @ResponseBody String buscarSuministrosAsignadosTomaLectura(HttpServletRequest request, @PathVariable (value = "idPersona") String idPersona) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta(); 
        try { 
            System.out.println("======= buscarSuministrosAsignadosTomaLectura =========="); 
            List<TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura> lista = delegateMedicion.buscarSuministrosAsignadosTomaLectura(idPersona);
            if (lista != null && !lista.isEmpty()) {
                respuesta.setMensaje(lista.size() + " SUMINISTROS ASIGNADOS");
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(lista).toString());
            } else {
                respuesta.setMensaje("PERSONA NO TIENE PADRON ASIGNADO");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());            
            verlog.warn("buscarSuministrosAsignadosTomaLectura.htm", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    // ==========================================================================================================
    // ========= METODOS DE VALIDACION DE PROCESO DE RECLAMO EN OFICINA VIRTUAL
    // ==========================================================================================================
    
    // VALIDACION DE CLIENTE QUE SE QUIERE REGISTRA EN OFICINA VIRTUAL
    
    
    // http://localhost:8080/SISGECO/servicioWeb/validarSuministroParaRegistroClienteOficinaVirtual/45062626.htm
    // https://pruebas.epsgrau.pe/SISGECO/servicioWeb/validarSuministroParaRegistroClienteOficinaVirtual/45062626.htm
    // https://sisgeco.epsgrau.pe/SISGECO/servicioWeb/validarSuministroParaRegistroClienteOficinaVirtual/45062626.htm
    
    @RequestMapping(value = "validarSuministroParaRegistroClienteOficinaVirtual/{numInscripcion}/{titularSuministro}.htm", method = RequestMethod.GET)   
    public @ResponseBody String validarSuministroParaRegistroClienteOficinaVirtual(HttpServletRequest request, @PathVariable (value = "numInscripcion") Long numInscripcion, @PathVariable (value = "titularSuministro") String titularSuministro) {

        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            // Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            // String titularSuministro = Util_Request.getString(request, "titularSuministro");            
            DataSuministroClienteOficinaVirtual dataSuministroRegistroClienteOficinaVirtual = delegateMAC.validarSuministroParaRegistroClienteOficinaVirtual(numInscripcion, titularSuministro, Parametro.idTipoPlataformaT_PAGINA_WEB.getInt());
            JSON js = JSONSerializer.toJSON(dataSuministroRegistroClienteOficinaVirtual);
            respuesta.setData(js.toString());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("VALIDACION CORRECTA");
            System.out.println("A");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("validarSuministroParaRegistroClienteOficinaVirtual.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        }        
       return JSONSerializer.toJSON(respuesta).toString();
    }

}
