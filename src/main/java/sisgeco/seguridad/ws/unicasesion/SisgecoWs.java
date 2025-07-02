package sisgeco.seguridad.ws.unicasesion;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.servlet.http.HttpSession;
import jakarta.websocket.Session;
import jakarta.websocket.OnClose;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.server.ServerEndpoint;
import org.apache.tomcat.websocket.WsSession;

@ServerEndpoint(value = "/ws/salirsisgeco")
public class SisgecoWs {

    /**
     * Para evitar el problema del numero Magico 1: Usuario logueado en la BD
     * correctamente
     */
    private static int USUARIO_LOGUEADO = 1;
    private String id;
    private Session sesionWebSocket;
    private WsSession sessionWebsocketAmpliada;
    private HttpSession sesionHttp;
    private String cookie;
    private String idUsuario;

    public SisgecoWs() {
        SisgecoWsSpring.getSingleton();
        id = "ws" + Math.round(new java.util.Random().nextDouble() * 10000);
    }

    @OnOpen
    public void start(Session session) {
        System.err.println("SisgecoWs.start() -> Iniciando Websocket id = " + id);
        sesionWebSocket = session;
        sessionWebsocketAmpliada = ((WsSession) sesionWebSocket);
        cookie = sessionWebsocketAmpliada.getHttpSessionId();
        sesionHttp = SisgecoWsSpring.getSingleton().buscarSesionHttp(cookie);
        idUsuario = sesionWebSocket.getUserPrincipal().getName();
        sesionWebSocket.setMaxIdleTimeout(-1); //Puede que el websocket no trabaje y no debe expirar
        sessionWebsocketAmpliada.setMaxIdleTimeout(-1); //Puede que el websocket no trabaje y no debe expirar
        SisgecoWsSpring.conexionesWebSockets.add(this);
        SisgecoWsSpring.getServicioWebsocketLector().add(this);
        try {
            SisgecoWsSpring.getServicioUsuario().getMiGestionDelegateSeguridad().loguearUsuario(idUsuario, cookie);
        } catch (Exception ex) {
            System.err.println("Problema al loguear usuario = " + idUsuario);
        }
//        try {
//            if (USUARIO_LOGUEADO == SisgecoWsSpring.getServicioUsuario().getMiGestionDelegateSeguridad().loguearUsuario(idUsuario, cookie)) {
////                for (SisgecoWs o : connections) {
////                    if (usuarioId.equals(o.getUsuarioId())) {
////                        o.end(session);
////                    }
////                }
//                
//            }
//        } catch (SQLException ex) {
//            System.err.println("SisgecoWS.start()-->No se pudo loguear usuario en BD");
//            ex.printStackTrace(System.err);
//        }
        System.err.println("SisgecoWs.start() ->Iniciado Completo Websocket id = " + id);
    }

    @OnClose
    public void end(Session session) {
        System.err.println("Finalizando Websocket id = " + id);
//        try {
//            SisgecoWsSpring.conexionesWebSockets.remove(this);
//        } catch (Exception ex) {
//            System.err.println("SisgecoWS.end()->connections.remove()");
//            ex.printStackTrace(System.err);
//        }
//        try {
//            SisgecoWsSpring.getServicioWebsocket().remove(this);
//        } catch (Exception ex) {
//            System.err.println("SisgecoWS.end()->miLector.remove()");
//            ex.printStackTrace(System.err);
//        }
        try {
            SisgecoWsSpring.getSingleton().quitarSession(cookie, true);
            //SesionesWs.getInstance().quitarSession(cookie);
        } catch (Exception ex) {
            System.err.println("SisgecoWS.end()->SesionesWs.getInstance().quitarSession()");
            ex.printStackTrace(System.err);
        }
        try {
            SisgecoWsSpring.getServicioUsuario().getMiGestionDelegateSeguridad().desloguearUsuario(idUsuario, "DESTROYWEBSOCKET", "DESTROYWEBSOCKET", "DESTROYWEBSOCKET");
        } catch (Exception ex) {
            System.err.println("SisgecoWS.end()->miBean.getMiGestionDelegateSeguridad().desloguearUsuario()");
            ex.printStackTrace(System.err);
        }

        System.err.println("Finalizado Completo Websocket id = " + id);
    }

    @OnMessage
    public void incoming(String message) {

    }

    public synchronized void enviarMensajeCliente(String msg) {
        try {
            sesionWebSocket.getBasicRemote().sendText(msg);
        } catch (IOException e) {
            SisgecoWsSpring.getSingleton().quitarSession(cookie, true);
        }
    }

    public String getUsuarioId() {
        return idUsuario;
    }

    public String getHttpSessionId() {
        return cookie;
    }

    public HttpSession getSesionHttp() {
        return sesionHttp;
    }

    public Session getSesionWebSocket() {
        return sesionWebSocket;
    }

    public WsSession getSessionWebsocketAmpliada() {
        return sessionWebsocketAmpliada;
    }

    public String getId() {
        return id;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

}
