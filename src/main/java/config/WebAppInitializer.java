package config;

import config.component.ManualDAOConfig;
import config.component.ScheduledTasksConfig;
import config.component.SesTaskConfig;
import config.component.WebFlowConfig;
import config.component.WebMvcConfig;
import config.hibernate.DataSourceConfig;
import config.hibernate.HibernateConfig;
import config.security.SecurityConfig;
import jakarta.servlet.DispatcherType;
import jakarta.servlet.FilterRegistration;
import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletRegistration;
import jakarta.servlet.SessionCookieConfig;

import org.springframework.security.web.session.HttpSessionEventPublisher;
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
		rootContext.setDisplayName("SISGECO - SISTEMA DE GESTIÓN COMERCIAL");
		
		rootContext.register(
			DataSourceConfig.class,
			HibernateConfig.class, 
			SecurityConfig.class,
			WebFlowConfig.class,
			ManualDAOConfig.class,
			SesTaskConfig.class,
			ScheduledTasksConfig.class
		);
		
		rootContext.scan(
			"alertas",
			"analisisconsumos",
			"calidad",
			"cas",
			"catastro",
			"cobranza",
			"com",
			"comercial",
			"config",
			"contabilidad",
			"controlador",
			"controlmedidores",
			"ecoeficiencia",
			"exceptions",
			"facturacion",
			"facturacionelectronica",
			"filtros",
			"gerencial",
			"gisteco",
			"helper",
			"helperWeb", 
			"herramientasdesarrollo", 
			"incidencias", 
			"mac", 
			"medicion",
			"micomet", 
			"otass", 
			"pojo", 
			"recaudacion", 
			"reclamos", 
			"reportes", 
			"resources", 
			"seguridad",
			"service", 
			"servicio", 
			"sisgeco", 
			"sisgeco.seguridad.delegate", 
			"tareasprogramada",
			"tesoreria", 
			"to", 
			"vma",
			"lemmap",
			"cortes",
			"rehabilitaciones",
			"repartorecibos"
		);
		
		servletContext.addListener(new ContextLoaderListener(rootContext));
		servletContext.addListener(new MySessionListener());
		servletContext.addListener(new MyServletContextListener());
		servletContext.addListener(
		new HttpSessionEventPublisher());
		
		AnnotationConfigWebApplicationContext dispatcherContext = new AnnotationConfigWebApplicationContext();
		dispatcherContext.register(WebMvcConfig.class);
		ServletRegistration.Dynamic dispatcher = servletContext.addServlet(
			"dispatcher-sisgeco",
			new DispatcherServlet(dispatcherContext)
		);
		dispatcher.setLoadOnStartup(2);
		dispatcher.addMapping("/");
		dispatcher.setMultipartConfig(new MultipartConfigElement(
			    null, // location (null usa temp dir por defecto)
			    5242880, // max file size: 5MB
			    20971520, // max request size: 20MB
			    0 // file size threshold
			));

		/*
		ServletRegistration.Dynamic dwr = servletContext.addServlet("dwr-invoker", "org.directwebremoting.servlet.DwrServlet");
		dwr.setInitParameter("debug", "true");
		dwr.addMapping("/dwr/*");
		*/
		
		/* Otra forma Registra DwrServlet - usa cast a Servlet para Jakarta EE 11
		Servlet dwrServletInstance = (Servlet) new DwrServlet();
		ServletRegistration.Dynamic dwrServlet = servletContext.addServlet("dwrServlet", dwrServletInstance);
		dwrServlet.addMapping("/dwr/*");
		dwrServlet.setLoadOnStartup(2);*/
		
		/*
		ServletRegistration.Dynamic sisgeco = servletContext.addServlet("sisgecoRemoting",
		"org.springframework.web.context.support.HttpRequestHandlerServlet");
		sisgeco.addMapping("/sisgecosoa/SISGECOREMOTING");
		*/
		
		FilterRegistration.Dynamic securityFilter = servletContext.addFilter(
			"springSecurityFilterChain", new DelegatingFilterProxy()
		);
		securityFilter.addMappingForUrlPatterns(EnumSet.of(DispatcherType.REQUEST), false, "/*");
		
		CharacterEncodingFilter encodingFilter = new CharacterEncodingFilter("UTF8", true);
		servletContext.addFilter("SetCharacterEncodingFilter", encodingFilter)
			.addMappingForUrlPatterns(EnumSet.of(DispatcherType.REQUEST), false, "/*");
		
		FilterRegistration.Dynamic navegadorFilter = servletContext.addFilter("filtroNavegador",
		new FiltroNavegador());
		navegadorFilter.addMappingForUrlPatterns(EnumSet.of(DispatcherType.REQUEST), false, "/*");
		
		servletContext.setSessionTimeout(35);
		SessionCookieConfig cookieConfig = servletContext.getSessionCookieConfig();
		cookieConfig.setName("SISGECOID");
		
		servletContext.setInitParameter("welcomeFile", "redirect.jsp");
	}
}