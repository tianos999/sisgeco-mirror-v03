package seguridad.servicios;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import sisgeco.seguridad.entity.TbUsuario;

@Service
public class MyUserDetailsService implements UserDetailsService {

  private final SeguridadDelegate gestionDelegate;

  private static final Logger verlog = LoggerFactory.getLogger(MyUserDetailsService.class);

  @Autowired
  public MyUserDetailsService(SeguridadDelegate gestionDelegate) {
    this.gestionDelegate = gestionDelegate;
  }

  //@Transactional(readOnly = true)
  @Override
  public UserDetails loadUserByUsername(String username)
      throws UsernameNotFoundException, DataAccessException {
    try {

      TbUsuario usuario = gestionDelegate.buscarUsuarioPorCodigo(username);

      if (usuario == null) {
        throw new UsernameNotFoundException("Usuario no existe.");
      }

      List<? extends GrantedAuthority> roles = gestionDelegate.buscarTbDetalleUsuarioRoles(username);
      usuario.setPerfiles(roles);

      verlog.debug("MyUserDetailsService.loadUserByUsername --> finalizado");
      return usuario;

    } catch (Exception ex) {
      verlog.warn("MyUserDetailsService.loadUserByUsername", ex);
      throw new UsernameNotFoundException("Error de Autenticacion");
    }
  }
}
