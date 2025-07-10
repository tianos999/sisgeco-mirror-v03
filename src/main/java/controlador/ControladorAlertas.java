/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import alertas.dao.AdministrarAlertasDAO;
import alertas.to.TO_Mensaje_Usuario;
import alertas.to.TO_NotidicacionAlerta_Usuario;
import exceptions.ExceptionComercial;
import helper.Util_Request;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;
import net.sf.json.JSONSerializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import pojo.Usuario;
import reclamos.delegate.DelegateReclamos;
import seguridad.servicios.ServicioUsuario;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import sisgeco.seguridad.entity.TbUsuario;
import sisgeco.seguridad.ws.unicasesion.SisgecoWsLector;
import to.TO_Respuesta;
import to.TO_Usuario_Alerta;

/**
 *
 * @author martin
 */
@Controller
@RequestMapping("/seguridadComercial")
public class ControladorAlertas {

    private SeguridadDelegate myGestionDelegate;
    private AdministrarAlertasDAO administrarAlertas;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private DelegateReclamos delegateReclamos;
    private static Logger verlog = LoggerFactory.getLogger(ControladorRecaudacion.class);

    public void setMyGestionDelegate(SeguridadDelegate myGestionDelegate) {
        this.myGestionDelegate = myGestionDelegate;
    }

    public SeguridadDelegate getMyGestionDelegate() {
        return myGestionDelegate;
    }

    public void setAdministrarAlertas(AdministrarAlertasDAO administrarAlertas) {
        this.administrarAlertas = administrarAlertas;
    }

    public AdministrarAlertasDAO getAdministrarAlertas() {
        return administrarAlertas;
    }

    @RequestMapping(value = "listaTodosUsuarios.htm")
    public @ResponseBody
    String listaTodosUsuarios() {
        TO_Respuesta respuesta = new TO_Respuesta();
        List<TO_Usuario_Alerta> rpta = new ArrayList<TO_Usuario_Alerta>(1);
        try {
            List<TbUsuario> temp = myGestionDelegate.retonarTodosUsuarios();
            for (TbUsuario tu : temp) {
                rpta.add(new TO_Usuario_Alerta(tu.getIdUsuario(), tu.getNombreCalculado()));
            }
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE CARGO LA LISTA DE USUARIOS CORRECTAMENTE");
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("NO SE CARGO LA LISTA DE USUARIOS");
        }
        respuesta.setData(rpta == null ? JSONSerializer.toJSON(new ArrayList<TO_Usuario_Alerta>(1)).toString() : JSONSerializer.toJSON(rpta).toString());
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "enviarMensajeUsuario.htm")
    public @ResponseBody
    String enviarMensajeUsuario(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String dni_usu_orig = servicioUsuario.getDniUsuario();/*request.getParameter("dni_usu_orig");*/

            String dni_usu_destino = request.getParameter("dni_usu_destino");
            if (dni_usu_orig.equals(dni_usu_destino)) {
                throw new ExceptionComercial("USUARIO DESTINO ES IGUAL A USUARIO REMITENTE. NO SE PUEDE ENVIAR MENSAJE");
            }
            String mensaje = request.getParameter("mensaje");
            mensaje = mensaje.replaceAll("\\<.*?>", "");
            administrarAlertas.guardarMensajeUsuario(dni_usu_orig, dni_usu_destino, mensaje);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("Mensaje enviado exitosamente");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.getMessage());
            verlog.warn("enviarMensajeUsuario.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "cargarMensajesUsuario.htm")
    public @ResponseBody
    String cargarMensajesUsuario(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            List<TbUsuario> tempUsuarios = myGestionDelegate.retonarTodosUsuarios();
            if (!tempUsuarios.isEmpty()) {
                String dni_usu_orig = servicioUsuario.getDniUsuario(); // request.getParameter("dni_usu");
                List<TO_Mensaje_Usuario> mensajes = administrarAlertas.cargarMensajesUsuario(dni_usu_orig);

                for (TO_Mensaje_Usuario tomu : mensajes) {
                    for (TbUsuario tu : tempUsuarios) {
                        if (tu.getIdUsuario().equals(tomu.getId_usuario_origen())) {
                            tomu.setId_usuario_origen(tu.getNombreCalculado());
                            break;
                        }
                    }
                }
                respuesta.setData(JSONSerializer.toJSON(mensajes).toString());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("Mensajes cargados exitosamente");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("No se pudo entregar el mensaje");
            }

        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "cargarNotificacionesUsuario.htm")
    public @ResponseBody
    String cargarNotificacionesUsuario(HttpServletRequest request) {
        Boolean isPrimeraCargaNotificaciones=Util_Request.getBoolean(request, "isPrimeraCargaNotificaciones");
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String dniUsuario = servicioUsuario.getDniUsuario();
            //La Primera vez que se cargan las notificaciones verificar si existe recurso de apelacion esta proximo a vencer al plazo de envio de expediente a la SUNASS.
            if(isPrimeraCargaNotificaciones){
                delegateReclamos.notificarEnvioDeApelacionesASunass();
            }
            List<TO_NotidicacionAlerta_Usuario> mensajes = administrarAlertas.cargarNotificacionesUsuario(dniUsuario);
            respuesta.setData(JSONSerializer.toJSON(mensajes).toString());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("Notificaciones cargados exitosamente");
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "marcarMensajeLeido.htm")
    public @ResponseBody
    String marcarMensajeLeido(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String id_mensaje = request.getParameter("id_mensaje");
            respuesta.setData(Boolean.toString(administrarAlertas.marcarMensajeLeido(Integer.parseInt(id_mensaje))));
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("Mensaje Marcado Exitosamente");
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("No se pudo marcar el mensaje");
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "marcarNotificacionLeida.htm")
    public @ResponseBody
    String marcarNotificacionLeida(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String idMensaje = request.getParameter("id_mensaje");
            respuesta.setData(Boolean.toString(administrarAlertas.marcarNotificacionLeida(Integer.parseInt(idMensaje))));
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("Notificacion Marcado Exitosamente");
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("No se pudo marcar la Notificacion");
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    /*
     Para establecet una comunicacion inversa con el servidor a traves de websockets
     es necesario manejar una codificacion de eventos a ser interpretados en el cliente
     */
    public String cargarMensajesUsuarioWS(String usuario) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
//            List<TbUsuario> tempUsuarios = myGestionDelegate.retonarTodosUsuarios();
//            if (!tempUsuarios.isEmpty()) {
                List<TO_Mensaje_Usuario> mensajes = administrarAlertas.cargarMensajesUsuario(usuario);

//                for (TO_Mensaje_Usuario tomu : mensajes) {
//                    for (TbUsuario tu : tempUsuarios) {
//                        if (tu.getIdUsuario().equals(tomu.getId_usuario_origen())) {
//                            tomu.setId_usuario_origen(tu.getNombreCalculado());
//                            break;
////                        }
//                    }
//                }
                respuesta.setData(JSONSerializer.toJSON(mensajes).toString());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("WEBSOCKET:1000:Mensajes cargados exitosamente");
//            } else {
//                respuesta.setId(TO_Respuesta.FRACASO);
//                respuesta.setMensaje("WEBSOCKET:1000:No se pudo entregar el mensaje");
//            }

        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    public String cargarNotificacionesUsuarioWS(String usuario) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            List<TO_NotidicacionAlerta_Usuario> mensajes = administrarAlertas.cargarNotificacionesUsuario(usuario);
            respuesta.setData(JSONSerializer.toJSON(mensajes).toString());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("WEBSOCKET:1100:Notificaciones cargados exitosamente");
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("WEBSOCKET:1100:" + ex.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    private SisgecoWsLector lectorMensajesWS;

    public void setLectorMensajesWS(SisgecoWsLector lectorMensajesWS) {
        this.lectorMensajesWS = lectorMensajesWS;
    }

    public SisgecoWsLector getLectorMensajesWS() {
        return lectorMensajesWS;
    }

    @PostConstruct
    public void invertirSeteo() {
        verlog.debug("Invirtiendo la asignacion");
        
        // JAFETH
        /*
        if (this.lectorMensajesWS == null) {
			this.lectorMensajesWS = new SisgecoWsLector();
		}
		*/
        
        if (this.lectorMensajesWS != null) {
        	this.lectorMensajesWS.setControladorAlertas(this);
        }
    }
    
    @RequestMapping(value = "listaUsuariosByProvinciaDistrito.htm")
    public @ResponseBody
    String listaUsuariosByProvinciaDistrito(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        Integer idProvincia = Util_Request.getInt(request, "idProvincia");
        Integer idDistrito = Util_Request.getInt(request, "idDistrito");
        List<TO_Usuario_Alerta> rpta = new ArrayList<TO_Usuario_Alerta>(1);
        try {
            List<Usuario> temp = myGestionDelegate.obtenerListaUsuariosByProvinciaDistrito(idProvincia, idDistrito);
            for (Usuario tu : temp) {
                rpta.add(new TO_Usuario_Alerta(tu.getIdUsuario(), tu.getNombreCompleto()));
            }
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE CARGO LA LISTA DE USUARIOS CORRECTAMENTE");
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("NO SE CARGO LA LISTA DE USUARIOS");
        }
        respuesta.setData(rpta == null ? JSONSerializer.toJSON(new ArrayList<TO_Usuario_Alerta>(1)).toString() : JSONSerializer.toJSON(rpta).toString());
        return JSONSerializer.toJSON(respuesta).toString();
    }

}
