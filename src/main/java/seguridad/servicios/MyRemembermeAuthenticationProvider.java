package seguridad.servicios;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.RememberMeAuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

public class MyRemembermeAuthenticationProvider extends RememberMeAuthenticationProvider {

  private AuthenticationManager authenticationManager;
  private UserDetailsService userDetailsService;

  public MyRemembermeAuthenticationProvider(String key) {
    super(key);
  }

  public AuthenticationManager getAuthenticationManager() {
    return authenticationManager;
  }

  public void setAuthenticationManager(AuthenticationManager authenticationManager) {
    this.authenticationManager = authenticationManager;
  }

  public UserDetailsService getUserDetailsService() {
    return userDetailsService;
  }

  public void setUserDetailsService(UserDetailsService userDetailsService) {
    this.userDetailsService = userDetailsService;
  }

  @Override
  public Authentication authenticate(Authentication authentication) throws AuthenticationException {
    
    if (authentication == null) {
      return null;
    }
    
    UserDetails userDetails = (UserDetails) authentication.getPrincipal();
    
    if (userDetails == null) {
      return null;
    }
    
    authentication = authenticationManager.authenticate(
      new UsernamePasswordAuthenticationToken(userDetails.getUsername(), userDetails.getPassword())
    );
    
    SecurityContextHolder.getContext().setAuthentication(authentication);
    
    return authentication;
  }

  private String encriptarMd5(String textoPlano) {
    if (textoPlano == null) {
      throw new IllegalArgumentException("El texto no puede ser nulo");
    }

    try {
      MessageDigest md = MessageDigest.getInstance("MD5");
      byte[] hashBytes = md.digest(textoPlano.getBytes(StandardCharsets.UTF_8));

      StringBuilder sb = new StringBuilder(32);
      for (byte b : hashBytes) {
        sb.append(String.format("%02x", b & 0xff));
      }

      return sb.toString();
    } catch (NoSuchAlgorithmException e) {
      throw new IllegalStateException("El algoritmo MD5 no está disponible en esta JVM", e);
    }
  }
}
