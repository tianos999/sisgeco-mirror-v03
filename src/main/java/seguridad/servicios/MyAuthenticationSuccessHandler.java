/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package seguridad.servicios;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import sisgeco.seguridad.ws.unicasesion.SesionWsObject;

/**
 *
 * @author USUARIO
 */
public class MyAuthenticationSuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private static final Logger verlog = LoggerFactory.getLogger(MySessionListener.class);
    @Autowired
    ServicioUsuario servicioUsuario;
    @Autowired
    SeguridadDelegate gestionDelegate;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        String pageTargetUrl = "";
//        boolean st = false;
//        char ingresoSalida = 0;
        pageTargetUrl = servicioUsuario.pageTargetUrl(authentication, request);
//        TbUsuario usuario = servicioUsuario.getUsuario();
//        usuario.setJsessionid(request.getSession().getId());
//        usuario.setFlagSesionIniciada(true);
//        try {
//            servicioUsuario.getMiGestionDelegateSeguridad().actualizaUsuario(usuario);
//        } catch (Exception ex) {
//            verlog.warn("actualizarUsuarioPostLoginError", ex);
//        }
//        try {
//            ingresoSalida = '1'; // 1: INGRESO
//            gestionDelegate.insertarIngresoSalida(servicioUsuario.getDniUsuario(), request.getRemoteAddr(), request.getRemoteHost(), request.getRemoteAddr(), ingresoSalida);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }

        //SesionesWs.getInstance().agregarSession(new SesionWsObject(request.getSession(false)));
        //verlog.debug("Timeout Sesion HTTP " + request.getSession(false).getMaxInactiveInterval());
        response.sendRedirect(request.getContextPath() + "/" + pageTargetUrl);
    }
}
