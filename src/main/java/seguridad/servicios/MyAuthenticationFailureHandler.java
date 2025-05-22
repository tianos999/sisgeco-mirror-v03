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
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.ExceptionMappingAuthenticationFailureHandler;
import sisgeco.seguridad.delegate.SeguridadDelegate;

/**
 *
 * @author USUARIO
 */
public class MyAuthenticationFailureHandler extends ExceptionMappingAuthenticationFailureHandler {

    private static final Logger verlog = LoggerFactory.getLogger(MyAuthenticationFailureHandler.class);
    @Autowired
    SeguridadDelegate gestionDelegate;
    
    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception) throws IOException, ServletException {
        String ipUsuario ="";
        String hostUsuario ="";
        String macUsuario ="";
        String idUsuario = "";
        try {
            ipUsuario = request.getRemoteAddr();
            macUsuario = request.getRemoteAddr();
            hostUsuario = request.getRemoteHost();
            idUsuario = exception.getAuthentication().getName();
            gestionDelegate.insertarLogeosErroneos(idUsuario, ipUsuario, hostUsuario, macUsuario);
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.onAuthenticationFailure(request, response, exception); //To change body of generated methods, choose Tools | Templates.
    }
}
