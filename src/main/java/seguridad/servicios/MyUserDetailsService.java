package seguridad.servicios;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.context.ContextLoader;
import org.springframework.web.context.WebApplicationContext;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import sisgeco.seguridad.entity.TbUsuario;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private SeguridadDelegate gestionDelegate;

    public SeguridadDelegate getGestionDelegate() {
        return gestionDelegate;
    }

    public void setGestionDelegate(SeguridadDelegate gestionDelegate) {
        this.gestionDelegate = gestionDelegate;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException, DataAccessException {
        TbUsuario usuario = null;
        List roles;
        try {
            WebApplicationContext context = ContextLoader.getCurrentWebApplicationContext();
            usuario = gestionDelegate.buscarUsuarioPorCodigo(username);
            if (usuario != null) {
                roles = gestionDelegate.buscarTbDetalleUsuarioRoles(username);
                usuario.setPerfiles(roles);
                verlog.debug("MyUserDetailsService.loadUserByUsername --> finalizado");
                return usuario;
            } else {
                context.getServletContext().setAttribute("MOTIVO_ERROR_LOGUEO", "Usuario no existe");
                throw new UsernameNotFoundException("Usuario no existe.");
            }
        } catch (UsernameNotFoundException w) {
            throw w;
        } catch (Exception ex) {
            verlog.warn("MyUserDetailsService.loadUserByUsername", ex);
            WebApplicationContext context = ContextLoader.getCurrentWebApplicationContext();
            context.getServletContext().setAttribute("MOTIVO_ERROR_LOGUEO", "Error de Autenticacion");
            throw new UsernameNotFoundException("Error de Autenticacion");
        }
    }
    private static Logger verlog = LoggerFactory.getLogger(MyUserDetailsService.class);
}
