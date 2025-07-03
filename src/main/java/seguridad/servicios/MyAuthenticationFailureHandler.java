package seguridad.servicios;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.ExceptionMappingAuthenticationFailureHandler;
import sisgeco.seguridad.delegate.SeguridadDelegate;

public class MyAuthenticationFailureHandler extends ExceptionMappingAuthenticationFailureHandler {

  private static final Logger verlog = LoggerFactory.getLogger(
      MyAuthenticationFailureHandler.class);

  @Autowired
  SeguridadDelegate gestionDelegate;

  @Override
  public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response,
      AuthenticationException exception) throws IOException, ServletException {
    String ipUsuario = "";
    String hostUsuario = "";
    String macUsuario = "";
    String idUsuario = "";
    try {
      ipUsuario = request.getRemoteAddr();
      macUsuario = request.getRemoteAddr();
      hostUsuario = request.getRemoteHost();
      idUsuario = exception.getAuthenticationRequest().getName();
      gestionDelegate.insertarLogeosErroneos(idUsuario, ipUsuario, hostUsuario, macUsuario);
    } catch (Exception e) {
      verlog.error(e.getMessage());
    }
    super.onAuthenticationFailure(request, response,
        exception); //To change body of generated methods, choose Tools | Templates.
  }
}
