package seguridad.servicios;

import comercial.entity.TbTest;
import comercial.helper.Sesion;
import java.util.Calendar;
import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import sisgeco.seguridad.ws.unicasesion.SisgecoWsSpring;

public class MySessionListener implements HttpSessionListener {

    @Override
    public void sessionCreated(HttpSessionEvent hse) {
        SisgecoWsSpring.sesionesCreadasDesdeLogin.add(hse.getSession());
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent hse) {
        HttpSession s = null;
        String username = null;
        try {
            if (hse != null) {
                if ((s = hse.getSession()) != null) {
                    if ((username = s.getAttribute("SPRING_SECURITY_LAST_USERNAME") != null ? s.getAttribute("SPRING_SECURITY_LAST_USERNAME").toString() : "") != null) {
                        if (!username.trim().isEmpty()) {
                            ApplicationContext ctx = WebApplicationContextUtils.getWebApplicationContext(hse.getSession().getServletContext());
                            SeguridadDelegate gd = (SeguridadDelegate) ctx.getBean("miGestionDelegateSisgecoSeguridad");
                            gd.desloguearUsuario(username, "DESTROYSESSION", "DESTROYSESSION", "DESTROYSESSION");
                            verlog.debug("Tiempo Actual Millis" + Calendar.getInstance().getTimeInMillis());
                            verlog.debug("Deslogueado= " + username + " desde la BD");
                        } else {
                            verlog.warn("Usuario es Anonimo");
                        }
                    } else {
                        verlog.warn("No se pudo obtener el atributo SPRING_SECURITY_LAST_USERNAME");
                    }
                } else {
                    verlog.warn("No se pudo obtener la sesion");
                }
            } else {
                verlog.warn("HttpSessionEvent es nulo");
            }
        } catch (Exception e) {
            verlog.warn("sessionDestroyed", e);
        }
    }
    private static Logger verlog = LoggerFactory.getLogger(MySessionListener.class);
}
