/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package seguridad.servicios;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import sisgeco.seguridad.delegate.SeguridadDelegate;

/**
 *
 * @author USUARIO
 */
public class MySecurityContextLogoutHandler extends SecurityContextLogoutHandler {

    @Autowired
    SeguridadDelegate gestionDelegate;
    @Autowired
    ServicioUsuario servicioUsuario;

    public SeguridadDelegate getGestionDelegate() {
        return gestionDelegate;
    }

    public void setGestionDelegate(SeguridadDelegate gestionDelegate) {
        this.gestionDelegate = gestionDelegate;
    }

    @Override
    public void logout(HttpServletRequest request, HttpServletResponse response, Authentication authentication) {
//        if (authentication != null) {
//            int ban;
//            try {
//                gestionDelegate.desloguearUsuario(authentication.getName(), request.getRemoteAddr(), request.getRemoteHost(), request.getRemoteAddr());
//            } catch (Exception ex) {
//                verlog.warn("logout", ex);
//            }
//        }
        super.logout(request, response, authentication);
    }
    private static Logger verlog = LoggerFactory.getLogger(MySecurityContextLogoutHandler.class);
}
