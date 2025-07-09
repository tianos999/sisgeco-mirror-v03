package seguridad.servicios;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Component;
import sisgeco.seguridad.delegate.SeguridadDelegate;

@Component
public class MySecurityContextLogoutHandler extends SecurityContextLogoutHandler {

  private final SeguridadDelegate gestionDelegate;

  private final ServicioUsuario servicioUsuario;

  @Autowired
  public MySecurityContextLogoutHandler(SeguridadDelegate gestionDelegate,
      ServicioUsuario servicioUsuario) {
    this.gestionDelegate = gestionDelegate;
    this.servicioUsuario = servicioUsuario;
  }

  public SeguridadDelegate getGestionDelegate() {
    return gestionDelegate;
  }

  @Override
  public void logout(HttpServletRequest request, HttpServletResponse response,
      Authentication authentication) {
    super.logout(request, response, authentication);
    verlog.info(servicioUsuario.getUsuario().getNombres());
  }

  private static final Logger verlog = LoggerFactory.getLogger(MySecurityContextLogoutHandler.class);
}
