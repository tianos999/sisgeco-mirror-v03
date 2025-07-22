package comercial.helper;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

@Component
public class Sesion implements ApplicationContextAware {

  private static SessionFactory sesionComercial;
  private static SessionFactory sesionReportes;
  private static SessionFactory sesionProcesosComerciales;
  private static SessionFactory sesionConsultasComercial;
  private static SessionFactory sessionFactorySisgecoSeguridad;
  private static SessionFactory sesionComercialService;

  @Override
  public void setApplicationContext(ApplicationContext ctx) throws BeansException {
    sesionComercial = ctx.getBean("defaultSessionFactory", SessionFactory.class);
    sesionReportes = ctx.getBean("SessionFactoryReportes", SessionFactory.class);
    sesionProcesosComerciales = ctx.getBean("SessionFactoryProcesosComerciales",
        SessionFactory.class);
    sesionConsultasComercial = ctx.getBean("defaultSessionConsultasFactory", SessionFactory.class);
    sessionFactorySisgecoSeguridad = ctx.getBean("SessionFactorySisgecoSeguridad",
        SessionFactory.class);
    sesionComercialService = ctx.getBean("defaultSessionService", SessionFactory.class);
  }

  public static Session getSesionPorIdSTipoSession(Parametro idTipoSession) {
    return switch (idTipoSession) {
      case idTipoSession_SESION_COMERCIAL -> getSesionComercial();
      case idTipoSession_SESION_PROCESOS_COMERCIALES -> getSesionProcesosComerciales();
      case idTipoSession_SESION_REPORTES -> getSesionReporte();
      case idTipoSession_SESION_CONSULTAS_COMERCIAL -> getSesionConsultasComercial();
      case idTipoSession_SESION_SISGECO_SEGURIDAD,
           idTipoSession_SESION_SEGURIDAD -> getSesionSisgecoSeguridad();
      case idTipoSession_SESION_COMERCIAL_SERVICE -> getSesionComercialService();
      default -> getSesionComercial();
    };
  }

  public static Session getSesionComercial() {
    return sesionComercial.openSession();
  }

  public static Session getSesionReporte() {
    return sesionReportes.openSession();
  }

  public static Session getSesionProcesosComerciales() {
    return sesionProcesosComerciales.openSession();
  }

  public static Session getSesionConsultasComercial() {
    return sesionConsultasComercial.openSession();
  }

  public static Session getSesionSisgecoSeguridad() {
    return sessionFactorySisgecoSeguridad.openSession();
  }

  public static Session getSesionComercialService() {
    return sesionComercialService.openSession();
  }

  public static void cerrarSession(Session s) {
    if (s != null && s.isOpen()) {
      try {
        s.close();
      } catch (Exception e) {
        System.out.println("Error al cerrar la sesión: " + e.getMessage());
      }
    }
  }
}
