/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import controlador.remoting.ControladorSOA;
import helper.Literales;
import helper.Util_Request;
import java.util.Date;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import seguridad.servicios.ServicioUsuario;
import seguridad.servicios.servicioListas;
import servicio.ServicioMail;
import sisgeco.mail.EnviaMail;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import sisgeco.seguridad.entity.TbSolicitudesCambioContrasena;
import sisgeco.seguridad.entity.TbUsuario;
import sisgeco.seguridad.helper.Funciones;
import to.TO_UserSistema;

/**
 *
 * @author Propietario
 */
@Controller("controladorSeguridadControlador")
public class ControladorSeguridad {

    @Autowired
    private SeguridadDelegate gestionDelegate;
    private servicioListas servicioListas;
    private servicio.ServicioListas myServicioListas;
//    private List<TbDistrito> listadoDistritos;
    @Autowired
    private ServicioUsuario servicioUsuario;
    private ServicioMail mail;
    @Autowired
    private EnviaMail mensajero;
    
       
    @RequestMapping(value = "/login.htm")
    public String PageLogin(ModelMap model, HttpServletRequest request) throws Exception {
        String pagina = "/login";
        //   SecurityContext contexto =(SecurityContext)request.getSession().getAttribute("SPRING_SECURITY_CONTEXT");
//        Authentication a = SecurityContextHolder.getContext().getAuthentication();
        return pagina;
    }

    @RequestMapping(value = "/redirectSession.htm")
    public String PagePrueba(ModelMap model, HttpServletRequest request, HttpServletResponse res) throws Exception {
        return "redirectSession";
    }

    @RequestMapping(value = "/pageTargetUrl.htm")
    public @ResponseBody
    String pageTargetUrl(ModelMap model, HttpServletRequest request) throws Exception {
        String page = "";
        if (request.getSession(false) != null) {
            SecurityContext contexto = (SecurityContext) request.getSession(false).getAttribute("SPRING_SECURITY_CONTEXT");
            if (contexto != null) {
                page = servicioUsuario.pageTargetUrl(contexto.getAuthentication(), request);
            } else {
                page = "login.htm";
            }
        } else {
            page = "login.htm";
        }
        return request.getContextPath() + "/" + page;
    }

    @RequestMapping(value = "/cambiarContrasenaUsuario.htm")
    public @ResponseBody
    String cambiarContrasenaUsuario(ModelMap model, HttpServletRequest request) {
        JSONObject rpta = new JSONObject();
        String p = request.getParameter("pass");
        String numCambioContrasena = request.getParameter("numCambioContrasena");
        p = (p != null) ? p.trim() : "";
        if (!p.isEmpty()) {
            try {
                TbUsuario usuario = null;
                if (numCambioContrasena != null && !numCambioContrasena.trim().isEmpty()) {
                    usuario = gestionDelegate.buscarUsuarioPorTokenSolicitudCambioContrasenia(numCambioContrasena);
                } else {
                    if (request.getUserPrincipal() != null && request.getUserPrincipal().getName() != null && !request.getUserPrincipal().getName().trim().isEmpty()) {
                        usuario = gestionDelegate.buscarTbUsuario(request.getUserPrincipal().getName());
                    }
                }
                if (usuario != null) {
                    if (!p.equals(usuario.getIdUsuario())) {
                        usuario.setContrasena(Funciones.convierteToMD5(p));
                        gestionDelegate.actualizaUsuario(usuario);
                        rpta.put(Literales.rpta, "exito");
                    } else {
                        rpta.put(Literales.rpta, "El DNI no puede ser la Contraseña");
                    }
                } else {
                    rpta.put(Literales.rpta, "Usuario no tiene permiso de actualizar la Contraseña");
                }
            } catch (Exception ex) {
                verlog.warn("cambiarContrasenaUsuario.htm(if)", ex);
                rpta.put(Literales.rpta, "Error en la Actualización");
            }
        } else {
            rpta.put(Literales.rpta, "La Contraseña no puede ser vacía");
        }
        return rpta.toString();
    }

    @RequestMapping(value = "/error.htm")
    public String PageError(ModelMap model, HttpServletRequest request) throws Exception {
        String page = pageTargetUrl(model, request);

        model.addAttribute("pageTarget", page);
        return "/error";
    }

    @RequestMapping(value = "enviaMail.htm")
    public @ResponseBody
    String enviaMail(HttpServletRequest request
    ) {
        JSONObject mensaje = new JSONObject();
        String idUsuario = request.getParameter("idUsuario").trim();
        try {
            TbUsuario usuario = gestionDelegate.buscarUsuarioPorCodigo(idUsuario);
            if (usuario != null) {
                String nc = Funciones.generaContraseniaAleatoria();
                String ta = Funciones.generaTokenAleatorio();
                TbSolicitudesCambioContrasena tcc = new TbSolicitudesCambioContrasena();
                tcc.setIdUsuario(idUsuario);
                tcc.setFlagPendiente(true);
                tcc.setToken(ta);
                tcc.setFechaSolictudCambio(new Date());
                tcc.setFechaExpiracionSolicitudCambio(new Date());//Vencera el mismo dia
//                usuario.setContrasena(Funciones.convierteToMD5(nc));
                boolean ok = gestionDelegate.registrarCambioContrasenia(tcc, usuario);
                if (ok) {
                    StringBuilder mensajeMail = new StringBuilder();
                    String retcar = "\n";
                    mensajeMail.append("Sistema Comercial EPS GRAU S.A").append(retcar).append(retcar);
                    mensajeMail.append("Se ha solicitado el cambio de Contraseña").append(retcar);
                    mensajeMail.append("Nombre Usuario: ").append(usuario.getNombreCalculado()).append(retcar);
                    mensajeMail.append("Id Usuario: ").append(usuario.getIdUsuario()).append(retcar);
                    mensajeMail.append("Contraseña Sugerida: ").append(nc).append(retcar);
                    mensajeMail.append("Para cambiar la Contraseña, utilize el siguiente link (válido hasta medianoche)").append(retcar);
                    mensajeMail.append(request.getRequestURL().substring(0, request.getRequestURL().lastIndexOf("/") + 1));
                    mensajeMail.append("cambiarContrasena_.htm?tk=").append(ta).append(retcar).append(retcar);
                    mensajeMail.append("--------------------------------------------------------------------------------").append(retcar);
                    mensajeMail.append("El contenido de este email es confidencial, si lo ha recibido por error ignórelo").append(retcar);
                    mensajeMail.append("--------------------------------------------------------------------------------").append(retcar);
                    mensajeMail.append(new Date().toString()).append(retcar);
                    if (mensajero.conectarServidorMail()) {
                        mensajero.completaDatos(mensajero.getUsuario(), usuario.getEmail(), "Solicitud cambio Contraseña", mensajeMail.toString(), null, null, null, null);
                        mensajero.ejecutarEnvio();
                    }
                }
                mensaje.put("exito", "La Contraseña ha sido enviada a su correo electrónico");
            } else {
                mensaje.put("error", "El usuario no se encuentra registrado");
            }
        } catch (Exception ex) {
            verlog.warn("OlvidoContrasenia", ex);
            mensaje.put("error", "Ocurrió un error al enviar el correo");
        }
        return mensaje.toString();
    }

    @RequestMapping(value = "/recuperarContrasena.htm")
    public String recuperarContrasena(ModelMap model, HttpServletRequest request) throws Exception {
        return "recuperarContrasena";
    }

    @RequestMapping(value = "/cambiarContrasena.htm")
    public String CambiarContrasena(ModelMap model) throws Exception {
        return "/cambiarContrasena";
    }

    @RequestMapping(value = "/cambiarContrasena_.htm", method = RequestMethod.GET)
    public String CambiarContrasena_OlvidoContrasena(ModelMap model, HttpServletRequest request) throws Exception {
        String paginaSalida = "/cambiarContrasena";
        String numCambioContrasena = (request.getParameter("tk") != null) ? request.getParameter("tk").trim() : "";
        if (!numCambioContrasena.isEmpty()) {
            TbUsuario usuario = gestionDelegate.buscarUsuarioPorTokenSolicitudCambioContrasenia(numCambioContrasena);
            if (usuario != null) {
                String idUser = usuario.getIdUsuario();
                model.addAttribute("usuario", idUser);
                model.addAttribute("numCambioContrasena", numCambioContrasena);
            } else {
                model.addAttribute("notfound", true);
                paginaSalida = PageError(model, request);
            }
        } else {
            model.addAttribute("notfound", true);
            paginaSalida = PageError(model, request);
        }
        return paginaSalida;
    }
    
    public String logeoUsuario_AplicacionDiferenteSISGECO(ModelMap modelo, HttpServletRequest req) {
        TO_UserSistema tO_UserSistema = null;
        try {
            String idUsuario = Util_Request.getString(req, "idUsuario");
            String password = Util_Request.getString(req, "password");
            tO_UserSistema = gestionDelegate.logeoUsuario_AplicacionDiferenteSISGECO(idUsuario, password);
        } catch (Exception ex) {
            verlog.warn("logeoUsuario_AplicacionDiferenteSISGECO.htm --------- " + ex.getMessage(), ex);
        }
        return JSONSerializer.toJSON(tO_UserSistema).toString();
    }

    public ServicioMail getMail() {
        return mail;
    }

    public void setMail(ServicioMail mail) {
        this.mail = mail;
    }

    public servicio.ServicioListas getMyServicioListas() {
        return myServicioListas;
    }

    public void setMyServicioListas(servicio.ServicioListas myServicioListas) {
        this.myServicioListas = myServicioListas;
    }

    public SeguridadDelegate getGestionDelegate() {
        return gestionDelegate;
    }

    public void setGestionDelegate(SeguridadDelegate gestionDelegate) {
        this.gestionDelegate = gestionDelegate;
    }

    public servicioListas getServicioListas() {
        return servicioListas;
    }

    public void setServicioListas(servicioListas servicioListas) {
        this.servicioListas = servicioListas;
    }

    @Value("${entorno}")
    private String entorno;

    public void setEntorno(String entorno) {
        this.entorno = entorno;
    }

    public String getEntorno() {
        return entorno;
    }

    @PostConstruct
    public void desloguearTodosUsuarios() {
        ControladorSOA.setMiControlSeguridad(this);
        if (getEntorno() == null) {
            verlog.debug("No se pudo detectar entorno de Despliegue");
        } else {
            if (getEntorno().equals("produccion")) {
                verlog.debug("El entorno es de Produccion, se deslogueará todos los usuarios logueados");
                gestionDelegate.desloguearTodosUsuarios();
            } else if (getEntorno().equals("desarrollo")) {
                verlog.debug("El entorno es de Desarrollo, todos los usuarios logueados se mantienen");
            } else {
                verlog.debug("El entorno es de " + getEntorno());
            }
        }
    }

//    public void setMygestionDelegate(sisgeco.seguridad.delegate.SeguridadDelegate mygestionDelegate) {
//        this.mygestionDelegate = mygestionDelegate;
//    }
//
//    public SeguridadDelegate getMygestionDelegate() {
//        return mygestionDelegate;
//    }
    public EnviaMail getMensajero() {
        return mensajero;
    }

    public void setMensajero(EnviaMail mensajero) {
        this.mensajero = mensajero;
    }

    private static Logger verlog = LoggerFactory.getLogger(ControladorSeguridad.class);
}
