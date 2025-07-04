package config;

import config.hibernate.DataSourceConfig;
import config.hibernate.HibernateConfig;
import config.security.SecurityConfig;
import jakarta.servlet.DispatcherType;
import jakarta.servlet.FilterRegistration;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletRegistration;
import jakarta.servlet.SessionCookieConfig;
import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.ContextLoaderListener;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;
import org.springframework.web.filter.CharacterEncodingFilter;
import org.springframework.web.filter.DelegatingFilterProxy;
import seguridad.servicios.MySessionListener;
import seguridad.servicios.MyServletContextListener;
import filtros.FiltroNavegador;

import java.util.EnumSet;

public class WebAppInitializer implements WebApplicationInitializer {

  @Override
  public void onStartup(ServletContext servletContext) {

    AnnotationConfigWebApplicationContext rootContext = new AnnotationConfigWebApplicationContext();
    rootContext.register(
        DataSourceConfig.class,
        DataSourceConfig.class,
        HibernateConfig.class,
        SecurityConfig.class,
        WebFlowConfig.class
    );

    servletContext.addListener(new ContextLoaderListener(rootContext));
    servletContext.addListener(new MySessionListener());
    servletContext.addListener(new MyServletContextListener());
    servletContext.addListener(new org.springframework.security.web.session.HttpSessionEventPublisher());

    AnnotationConfigWebApplicationContext dispatcherContext = new AnnotationConfigWebApplicationContext();
    dispatcherContext.register(WebMvcConfig.class);
    ServletRegistration.Dynamic dispatcher = servletContext.addServlet("dispatcher", new DispatcherServlet(dispatcherContext));
    dispatcher.setLoadOnStartup(2);
    dispatcher.addMapping("*.htm");

    ServletRegistration.Dynamic dwr = servletContext.addServlet("dwr-invoker", "org.directwebremoting.servlet.DwrServlet");
    dwr.setInitParameter("debug", "true");
    dwr.addMapping("/dwr/*");

    /* Otra forma Registra DwrServlet - usa cast a Servlet para Jakarta EE 11
    Servlet dwrServletInstance = (Servlet) new DwrServlet();
    ServletRegistration.Dynamic dwrServlet = servletContext.addServlet("dwrServlet", dwrServletInstance);
    dwrServlet.addMapping("/dwr/*");
    dwrServlet.setLoadOnStartup(2);*/

    ServletRegistration.Dynamic sisgeco = servletContext.addServlet("sisgecoRemoting",
        "org.springframework.web.context.support.HttpRequestHandlerServlet");
    sisgeco.addMapping("/sisgecosoa/SISGECOREMOTING");

    FilterRegistration.Dynamic securityFilter = servletContext.addFilter("springSecurityFilterChain", new DelegatingFilterProxy());
    securityFilter.addMappingForUrlPatterns(EnumSet.of(DispatcherType.REQUEST), false, "/*");

    CharacterEncodingFilter encodingFilter = new CharacterEncodingFilter("UTF8", true);
    servletContext.addFilter("SetCharacterEncodingFilter", encodingFilter)
        .addMappingForUrlPatterns(EnumSet.of(DispatcherType.REQUEST), false, "/*");

    FilterRegistration.Dynamic navegadorFilter = servletContext.addFilter("filtroNavegador",
        String.valueOf(new FiltroNavegador()));
    navegadorFilter.addMappingForUrlPatterns(EnumSet.of(DispatcherType.REQUEST), false, "/*");

    servletContext.setSessionTimeout(35);
    SessionCookieConfig cookieConfig = servletContext.getSessionCookieConfig();
    cookieConfig.setName("SISGECOID");

    servletContext.setInitParameter("welcomeFile", "redirect.jsp");

    /*
    // Contexto raiz
    AnnotationConfigWebApplicationContext rootContext = new AnnotationConfigWebApplicationContext();
    rootContext.register(HibernateConfig.class, DataSourceConfig.class, SecurityConfig.class);
    servletContext.addListener(new ContextLoaderListener(rootContext));

    // Dispatcher Servlet para MVC
    AnnotationConfigWebApplicationContext dispatcherContext = new AnnotationConfigWebApplicationContext();
    dispatcherContext.register(WebMvcConfig.class);

    ServletRegistration.Dynamic dispatcher = servletContext.addServlet("dispatcher",
        new DispatcherServlet(dispatcherContext));
    dispatcher.setLoadOnStartup(1);
    dispatcher.addMapping("*.htm");

    // Registra DwrServlet - usa cast a Servlet para Jakarta EE 11
    Servlet dwrServletInstance = (Servlet) new DwrServlet();
    ServletRegistration.Dynamic dwrServlet = servletContext.addServlet("dwrServlet", dwrServletInstance);
    dwrServlet.addMapping("/dwr/*");
    dwrServlet.setLoadOnStartup(2);*/
  }
}
