/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.ws.unicasesion;

import comercial.context.spring.ContextoAplicacion;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import jakarta.servlet.http.HttpSession;
import seguridad.servicios.ServicioUsuario;

/**
 *
 * @author cmop
 */
public class SisgecoWsSpring {

    public static final List<SisgecoWs> conexionesWebSockets = new CopyOnWriteArrayList<SisgecoWs>();
    public static final List<HttpSession> sesionesCreadasDesdeLogin = new CopyOnWriteArrayList<HttpSession>();
    private static ServicioUsuario servicioUsuario;
    private static SisgecoWsLector servicioWebsocketLector;

    private SisgecoWsSpring() {
        servicioUsuario = (ServicioUsuario) ContextoAplicacion.getApplicationContext().getBean("servicioUsuario");
        servicioWebsocketLector = (SisgecoWsLector) ContextoAplicacion.getApplicationContext().getBean("mensajeroThread");
    }

    public synchronized HttpSession buscarSesionWebSocket(String id) {
        HttpSession rpta = null;
        for (SisgecoWs sw : conexionesWebSockets) {
            if (sw.getHttpSessionId().equals(id)) {
                rpta = sw.getSesionHttp();
                break;
            }
        }
        return rpta;
    }

    public synchronized HttpSession buscarSesionHttp(String id) {
        HttpSession rpta = null;
        for (HttpSession sw : sesionesCreadasDesdeLogin) {
            if (sw.getId().equals(id)) {
                rpta = sw;
                break;
            }
        }
        return rpta;
    }

    public void quitarSession(final String cookie, final boolean destruir) {
        Thread hacerloDespues = new Thread(new Runnable() {

            @Override
            public void run() {
                List<HttpSession> eliminarSesionesDesdeLogin = new ArrayList<HttpSession>();
                List<SisgecoWs> eliminarSesionesWebsocket = new ArrayList<SisgecoWs>();
                for (HttpSession s : SisgecoWsSpring.sesionesCreadasDesdeLogin) {
                    if (s.getId().equals(cookie)) {
                        eliminarSesionesDesdeLogin.add(s);
                    }
                }
                if (destruir) {
                    for (HttpSession e1 : eliminarSesionesDesdeLogin) {
                        for (SisgecoWs ws : conexionesWebSockets) {
                            if (e1.getId().equals(ws.getHttpSessionId())) {
                                eliminarSesionesWebsocket.add(ws);
                                try {
                                    ws.getSesionHttp().setMaxInactiveInterval(10);
                                } catch (Exception ex) {
                                    //ex.printStackTrace(System.err);
                                }
                                try {
                                    ws.getSesionWebSocket().setMaxIdleTimeout(10000);
                                } catch (Exception ex) {
                                    //ex.printStackTrace(System.err);
                                }
                                try {
                                    ws.getSessionWebsocketAmpliada().setMaxIdleTimeout(10000);
                                } catch (Exception ex) {
                                    //ex.printStackTrace(System.err);
                                }
                                try {
                                    ws.getSesionHttp().invalidate();
                                } catch (Exception ex) {
                                    //ex.printStackTrace(System.err);
                                }
                                try {
                                    ws.getSesionWebSocket().getOpenSessions();//close();
                                } catch (Exception ex) {
                                    //ex.printStackTrace(System.err);
                                }
                                try {
                                    ws.getSessionWebsocketAmpliada().close();
                                } catch (Exception ex) {
                                    //ex.printStackTrace(System.err);
                                }
                                servicioWebsocketLector.remove(ws);
                            }
                        }
                    }
                }
                SisgecoWsSpring.sesionesCreadasDesdeLogin.removeAll(eliminarSesionesDesdeLogin);
                SisgecoWsSpring.conexionesWebSockets.removeAll(eliminarSesionesWebsocket);
            }
        });
        hacerloDespues.start();
//        return SisgecoWsSpring.sesionesCreadasDesdeLogin.removeAll(eliminarSesionesDesdeLogin)
//                && SisgecoWsSpring.conexionesWebSockets.removeAll(eliminarSesionesWebsocket);
    }

    public static ServicioUsuario getServicioUsuario() {
        return servicioUsuario;
    }

    public static SisgecoWsLector getServicioWebsocketLector() {
        return servicioWebsocketLector;
    }

    public static SisgecoWsSpring getSingleton() {
        if (instancia == null) {
            instancia = new SisgecoWsSpring();
        }
        return instancia;
    }
    private static SisgecoWsSpring instancia;
}
