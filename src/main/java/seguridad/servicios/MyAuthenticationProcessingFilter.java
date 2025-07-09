package seguridad.servicios;

import jakarta.servlet.FilterChain;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

public class MyAuthenticationProcessingFilter extends UsernamePasswordAuthenticationFilter {

  private UserDetailsService usrServ;

  @Override
  protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response,
      FilterChain chain,
      Authentication authResult) throws IOException, ServletException {
    super.successfulAuthentication(request, response, chain, authResult);
  }

  @Override
  protected void unsuccessfulAuthentication(HttpServletRequest hsr, HttpServletResponse hsr1,
      AuthenticationException ae) throws IOException, ServletException {
    super.unsuccessfulAuthentication(hsr, hsr1, ae);
  }

  public UserDetailsService getUsrServ() {
    return usrServ;
  }

  public void setUsrServ(UserDetailsService usrServ) {
    this.usrServ = usrServ;
  }
}