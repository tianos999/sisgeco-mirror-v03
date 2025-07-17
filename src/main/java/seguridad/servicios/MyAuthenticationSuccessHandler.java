package seguridad.servicios;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import sisgeco.seguridad.delegate.SeguridadDelegate;

public class MyAuthenticationSuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

  private static final Logger verlog = LoggerFactory.getLogger(
      MyAuthenticationSuccessHandler.class);

  @Autowired
  ServicioUsuario servicioUsuario;

  @Autowired
  SeguridadDelegate gestionDelegate;

  @Override
  public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
      Authentication authentication) throws IOException {
    String pageTargetUrl = "";
    pageTargetUrl = "sistemaComercial.htm"; // servicioUsuario.pageTargetUrl(authentication, request); // JAFETH
    response.sendRedirect(request.getContextPath() + "/" + pageTargetUrl);
  }
}
