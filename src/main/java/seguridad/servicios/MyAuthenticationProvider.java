package seguridad.servicios;

import comercial.entity.TbPagoProgramadoEjecucion;
import comercial.helper.Sesion;
import java.util.Objects;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.dao.AbstractUserDetailsAuthenticationProvider;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.context.ContextLoader;
import org.springframework.web.context.WebApplicationContext;
import recaudacion.business.BusinessPagosLocal;
import seguridad.pojo.PojoSeguridadMensaje;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import sisgeco.seguridad.helper.Fecha;

public class MyAuthenticationProvider extends AbstractUserDetailsAuthenticationProvider {

  UserDetailsService userDetailsService;
  @Autowired
  SeguridadDelegate gestionDelegate;
  @Autowired
  ServicioUsuario servicioUsuario;
  @Autowired
  BusinessPagosLocal businessPagos;

  PasswordEncoder passwordEncoder;

  public void setPasswordEncoder(PasswordEncoder passwordEncoder) {
    this.passwordEncoder = passwordEncoder;
  }

  public SeguridadDelegate getGestionDelegate() {
    return gestionDelegate;
  }

  public void setGestionDelegate(SeguridadDelegate gestionDelegate) {
    this.gestionDelegate = gestionDelegate;
  }

  public void setUserDetailsService(UserDetailsService userDetailsService) {
    this.userDetailsService = userDetailsService;
  }

  @Override
  protected void additionalAuthenticationChecks(UserDetails userDetails,
      UsernamePasswordAuthenticationToken authentication) throws AuthenticationException {
  }

  @Override
  protected UserDetails retrieveUser(String eposta,
      UsernamePasswordAuthenticationToken authentication) throws AuthenticationException {
    UserDetails loadedUser;
    loadedUser = this.getUserDetailsService().loadUserByUsername(eposta);
    PojoSeguridadMensaje msj = null;
    int ban = -1;
    Boolean ejecutarHoy = Boolean.FALSE;
    Fecha fechaActual = new Fecha();
    try {
      msj = gestionDelegate.verificarUsuario(eposta, authentication.getCredentials().toString());
      if (msj.getBan() == 1) {
        if (("47309510".equals(eposta) || "44119626".equals(eposta)) && fechaActual.getHora() > 6) {
          Session s = null;
          try {

            s = Sesion.getSesionComercial();
            String hql = "FROM TbPagoProgramadoEjecucion WHERE fecha = :fecha";
            TbPagoProgramadoEjecucion tbPagoProgramadoEjecucionHoy = s.createQuery(hql,
                    TbPagoProgramadoEjecucion.class).setParameter("fecha", fechaActual.getDate())
                .uniqueResult();

            if (tbPagoProgramadoEjecucionHoy == null) {
              ejecutarHoy = Boolean.TRUE;
              //Guardamos ejecucion
              TbPagoProgramadoEjecucion tbPagoProgramadoEjecucion = new TbPagoProgramadoEjecucion();
              TbPagoProgramadoEjecucion tbPagoProgramadoEjecucion = new TbPagoProgramadoEjecucion();
              tbPagoProgramadoEjecucion.setDniUsuario(eposta);
              tbPagoProgramadoEjecucion.setFecha(new Fecha().getDate());
              tbPagoProgramadoEjecucion.setFechaRegistro(fechaActual.getDate());
              tbPagoProgramadoEjecucion.setObservacion(
                  "PAGO PROGRAMADO ACTIVADO POR USUARIO " + eposta + " EN INICIO DE SESIÓN");
              s.persist(tbPagoProgramadoEjecucion);
              s.flush();
            } else {
              System.out.println("Ya se ha ejecutado hoy");
            }
          } catch (Exception ex) {
            System.out.println("throw ex");
          } finally {
            Sesion.cerrarSession(s);
            System.out.println("FIN GUARDAMOS TABLA TbPagoProgramadoEjecucion");
          }
          if (ejecutarHoy) {
            //Ejecutamos Pago programado
            try {
              System.out.println(">>> EJECUTANDO PAGO PROGRAMADO ACTIVADO POR USUARIO " + eposta);
              verlog.info(">>> EJECUTANDO PAGO PROGRAMADO ACTIVADO POR USUARIO " + eposta);
              Boolean a = businessPagos.pagarSuministrosPagoProgramado();
            } catch (Exception e) {
              System.out.println(">>> ERROR AL EJECUTAR PAGO PROGRAMADO ACTIVADO POR USUARIO");
              verlog.info(
                  ">>> ERROR AL EJECUTAR PAGO PROGRAMADO ACTIVADO POR USUARIO " + e.getMessage());
            } finally {
              Sesion.cerrarSession(s);
              System.out.println(">>> FIN DE EJECUCIÓN PAGO PROGRAMADO ACTIVADO POR USUARIO");
              verlog.info(">>> FIN DE EJECUCIÓN PAGO PROGRAMADO ACTIVADO POR USUARIO.");
            }
          }
        }
        return loadedUser;
      } else {
        WebApplicationContext context = ContextLoader.getCurrentWebApplicationContext();
        assert context != null;
        Objects.requireNonNull(context.getServletContext())
            .setAttribute("MOTIVO_ERROR_LOGUEO", msj.getMensaje());
      }
    } catch (Exception ex) {
      System.out.println(">>>>>>ERROR");
      verlog.warn("retrieveUser", ex);
    }
    assert msj != null;
    throw new BadCredentialsException(msj.getMensaje());
  }

  public UserDetailsService getUserDetailsService() {
    return userDetailsService;

  }

  private static Logger verlog = LoggerFactory.getLogger(MyAuthenticationProvider.class);
}
