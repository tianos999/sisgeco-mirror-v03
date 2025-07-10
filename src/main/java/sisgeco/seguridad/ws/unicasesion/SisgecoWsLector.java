/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.ws.unicasesion;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import controlador.ControladorAlertas;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.servlet.http.HttpSession;
import net.sf.json.JSONSerializer;
import to.TO_Respuesta;

/**
 *
 * @author Cmop
 */
@Component
public class SisgecoWsLector {

    private ControladorAlertas controladorAlertas;
    private static Logger verlog = LoggerFactory.getLogger(SisgecoWs.class);
    private static boolean continuar = true;
    private Map<String, String> listaMensajes = new TreeMap<String, String>();
    private Map<String, String> listaNotificaciones = new TreeMap<String, String>();

    public void setControladorAlertas(ControladorAlertas controladorAlertas) {
        this.controladorAlertas = controladorAlertas;
    }

    public ControladorAlertas getControladorAlertas() {
        return controladorAlertas;
    }

    public SisgecoWsLector() {
        verlog.debug("Creando Hilo de Mensajeria Asincrona");
    }

    @PostConstruct
    public void notificarMensajesUsuarios() {
        Thread thread = new Thread(new Runnable() {

            @Override
            public void run() {
                String temporal = null;
                while (continuar) {
                    try {
                        for (SisgecoWs websocket : SisgecoWsSpring.conexionesWebSockets) {
                            String mensajesNotificaciones = controladorAlertas.cargarMensajesUsuarioWS(websocket.getUsuarioId());
                            temporal = listaMensajes.get(websocket.getUsuarioId());
                            if (temporal == null || !temporal.equals(mensajesNotificaciones)) {
                                websocket.enviarMensajeCliente(mensajesNotificaciones);
                                listaMensajes.put(websocket.getUsuarioId(), mensajesNotificaciones);
                            }
                            mensajesNotificaciones = controladorAlertas.cargarNotificacionesUsuarioWS(websocket.getUsuarioId());
                            temporal = listaNotificaciones.get(websocket.getUsuarioId());
                            if (temporal == null || !temporal.equals(mensajesNotificaciones)) {
                                websocket.enviarMensajeCliente(mensajesNotificaciones);
                                listaNotificaciones.put(websocket.getUsuarioId(), mensajesNotificaciones);
                            }
                        }
                    } catch (RuntimeException e) {

                    } catch (Exception e) {

                    }
                    try {
                        Thread.sleep(2000L);
                    } catch (InterruptedException ex) {
                        verlog.warn("notificarMensajesUsuarios con websockets", ex);
                    }
                }
            }
        });
        //thread.start();
        verlog.debug("-->Creando Hilo Monitor de Session");
        Thread thread2 = new Thread(new Runnable() {

            @Override
            public void run() {
                String temporal = null;
                while (continuar) {
                    try {
//                        verlog.debug("Cantidad de WebSockets-->"+SisgecoWs.getConnections().size());
                        for (SisgecoWs websocket : SisgecoWsSpring.conexionesWebSockets) {
                            if (verificarSesionProximaFinalizar(websocket)) {
                                TO_Respuesta respuesta = new TO_Respuesta();
                                respuesta.setId(TO_Respuesta.EXITO);
                                respuesta.setMensaje("WEBSOCKET:1200:" + MENSAJE_NOTIFICACION_CIERRE_SESSION);
                                websocket.enviarMensajeCliente(JSONSerializer.toJSON(respuesta).toString());
                            }
                        }
                    } catch (RuntimeException e) {

                    } catch (Exception e) {

                    }
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException ex) {
                        verlog.warn("notificarMensajesUsuarios con websockets", ex);
                    }
                }
            }
        }, "MensajeriaInstantanea");
        //thread2.start();
        verlog.debug("---->Arrancado correctamente Hilo Monitor de Session");
        verlog.debug("-->Creando Hilo Monitor de Sessiones Pasadas");
        Thread thread3 = new Thread(new Runnable() {

            @Override
            public void run() {
                String temporal = null;
                boolean isColgada = false;
                List<HttpSession> eliminar = new ArrayList<HttpSession>();
                while (continuar) {
                    verlog.debug("continuar=true");
                    //Object[] array = SisgecoWsSpring.sesionesCreadasDesdeLogin.toArray();
                    verlog.debug("tamaño de la lista " + SisgecoWsSpring.sesionesCreadasDesdeLogin.size());
                    if (!SisgecoWsSpring.sesionesCreadasDesdeLogin.isEmpty()) {
                        try {
                            for (HttpSession ss : SisgecoWsSpring.sesionesCreadasDesdeLogin) {
                                isColgada = verificarSesionColgada(ss);
                                if (isColgada) {
                                    verlog.debug("-->Sesion Colgada Detectada=" + ss.getId());
                                    //SisgecoWsSpring.sesionesCreadasDesdeLogin.remove(sesionHttp);
                                    eliminar.add(ss);
                                }
                                isColgada = false;
                            }
                            for (HttpSession se : eliminar) {
                                SisgecoWsSpring.getSingleton().quitarSession(se.getId(), true);
                            }
                        } catch (Exception e) {
                            verlog.warn("Monitor de Sesiones colgadas ZZZ", e);
                        }
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException ex) {
                            verlog.warn("Monitor de Sesiones colgadas", ex);
                        }
                    } else {
                        try {
                            Thread.sleep(10000L);
                        } catch (InterruptedException ex) {
                            verlog.warn("Monitor de Sesiones colgadas vacia", ex);
                        }
                    }
                }
            }
        }, "MonitorSesionesPasadas");
        //thread3.start();
        verlog.debug("---->Arrancado correctamente Hilo Monitor de Sessiones Pasadas");
    }

    public synchronized void notificarMensajesUsuariosEvento() {
        String temporal = null;
        SisgecoWs websocketActual=null;
        try {
            for (SisgecoWs websocket : SisgecoWsSpring.conexionesWebSockets) {
                websocketActual=websocket;
                String mensajesNotificaciones = controladorAlertas.cargarMensajesUsuarioWS(websocket.getUsuarioId());
                temporal = listaMensajes.get(websocket.getUsuarioId());
                if (temporal == null) {
                    listaMensajes.put(websocket.getUsuarioId(), "");
                }
                websocket.enviarMensajeCliente(mensajesNotificaciones);
                mensajesNotificaciones = controladorAlertas.cargarNotificacionesUsuarioWS(websocket.getUsuarioId());
                temporal = listaNotificaciones.get(websocket.getUsuarioId());
                if (temporal == null) {
                    listaNotificaciones.put(websocket.getUsuarioId(), "");
                }
                websocket.enviarMensajeCliente(mensajesNotificaciones);
            }
        } catch (Exception e) {
              try {
                SisgecoWsSpring.conexionesWebSockets.remove(websocketActual);
            } catch (Exception e2) {
            }
        }
    }

    private boolean verificarSesionProximaFinalizar(SisgecoWs websocket) {
        boolean rpta = false;
        String httpSessionId = websocket.getHttpSessionId();
        HttpSession s = SisgecoWsSpring.getSingleton().buscarSesionWebSocket(httpSessionId);
        //SesionesWs.getInstance().getSesionesActivas().get(httpSessionId);
        if (s != null) {
//            long creacionSesion = s.getSesion().getCreationTime();
            long actual = Calendar.getInstance().getTimeInMillis();
            long ultimoAcceso = s.getLastAccessedTime();
            long intervalo = s.getMaxInactiveInterval();
            long calculado = intervalo - ((actual - ultimoAcceso) / 1000);
//            verlog.debug("actual = " + actual);
//            verlog.debug("ultimo = " + ultimoAcceso);
//            verlog.debug("intervalo = " + intervalo);
//            verlog.debug(websocket.getUsuarioId() + " Tiempo expiracion -> " + calculado + "segundos");
            if (calculado < SisgecoWsLector.TIEMPO_NOTIFICACION_CIERRE_SESSION_MILLIS) {
                //verlog.debug(websocket.getUsuarioId() + " Tiempo expiracion -> " + calculado + "segundos");
                rpta = true;
            }
        }
        return rpta;
    }

    private boolean verificarSesionColgada(HttpSession httpSessionId) {
        boolean rpta = false;
        verlog.debug("Verificar sesion=" + httpSessionId.getId());
        if (httpSessionId != null) {
            try {
                long actual = Calendar.getInstance().getTimeInMillis();
                long ultimoAcceso = httpSessionId.getLastAccessedTime();
                long intervalo = httpSessionId.getMaxInactiveInterval();
                long calculado = intervalo - ((actual - ultimoAcceso) / 1000);
                if (calculado < TIEMPO_MAXIMO_SESSION_COLGADA) {
                    rpta = true;
                }
            } catch (IllegalStateException ilegal) {
                rpta = true;
            }
        }
        return rpta;
    }

    public static final int TIEMPO_NOTIFICACION_CIERRE_SESSION_MILLIS = 300;
    public static final int TIEMPO_MAXIMO_SESSION_COLGADA = 0;
    public static final String MENSAJE_NOTIFICACION_CIERRE_SESSION = "LA SESIÓN ESTA POR TERMINAR EN 60 SEGUNDOS";

    public void purgar(SisgecoWs e) {
        listaMensajes.remove(e.getUsuarioId());
        listaNotificaciones.remove(e.getUsuarioId());
    }

    public void add(SisgecoWs e) {
        purgar(e);
        notificarMensajesUsuariosEvento();
    }

    public void remove(SisgecoWs e) {
        System.out.println("SisgecoWsLector->remove");
        purgar(e);
    }

    @PreDestroy
    public void cancelarBusquedaNotificaciones() {
        continuar = false;
    }
}