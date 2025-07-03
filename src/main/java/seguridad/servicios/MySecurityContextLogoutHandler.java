package seguridad.servicios;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import sisgeco.seguridad.delegate.SeguridadDelegate;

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
        super.logout(request, response, authentication);
    }
    private static Logger verlog = LoggerFactory.getLogger(MySecurityContextLogoutHandler.class);
}
