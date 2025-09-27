package config.component;

import comercial.context.spring.ContextoAplicacionAware;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.web.multipart.support.StandardServletMultipartResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.view.InternalResourceViewResolver;
import org.springframework.web.servlet.view.JstlView;
import org.thymeleaf.extras.springsecurity6.dialect.SpringSecurityDialect;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.templatemode.TemplateMode;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

@ComponentScan(basePackages = {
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
        "service.business",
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
        "repartorecibos",
        "consumos",
        "avalon"
})
@Configuration
@EnableWebMvc
@EnableAsync
@EnableAspectJAutoProxy
public class WebMvcConfig implements WebMvcConfigurer {

    @Bean
    public StandardServletMultipartResolver multipartResolver() {
        return new StandardServletMultipartResolver();
    }

    @Bean
    public ContextoAplicacionAware miContextoAplicacionAware() {
        return new ContextoAplicacionAware();
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/resources/**").addResourceLocations("/static/", "/public/");
    }

    @Bean
    public InternalResourceViewResolver internalResourceViewResolver() {
        InternalResourceViewResolver resolver = new InternalResourceViewResolver();
        resolver.setViewClass(JstlView.class);
        resolver.setPrefix("/WEB-INF/jsp/");
        resolver.setSuffix(".jsp");
        resolver.setOrder(20);
        return resolver;
    }

    /**
     * Documentacion leer : https://www.thymeleaf.org/doc/tutorials/3.1/usingthymeleaf.html
     *
     * @return
     */
    @Bean
    public ClassLoaderTemplateResolver templateResolver() {
        ClassLoaderTemplateResolver resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("/WEB-INF/jsp/");
        resolver.setSuffix(".jsp");
        resolver.setTemplateMode(TemplateMode.HTML);
        resolver.setCharacterEncoding("UTF-8");
        resolver.setCacheTTLMs(Long.valueOf(3600000L));
        resolver.setCacheable(true);
        return resolver;
    }

    @Bean
    public SpringSecurityDialect springSecurityDialect() {
        return new SpringSecurityDialect();
    }
	
	/*
    @Bean
    public ControladorSeguridad miControlSeguridad() {
        return new ControladorSeguridad();
    }
    */
	
    /*
    <bean id="miControlSeguridad" class="controlador.ControladorSeguridad"
   p:gestionDelegate-ref="miGestionDelegateSisgecoSeguridad"
   p:myServicioListas-ref="myServicioListas" 
   />
    */

    @Bean
    public SpringTemplateEngine templateEngine(ClassLoaderTemplateResolver templateResolver, SpringSecurityDialect springSecurityDialect) {
        SpringTemplateEngine templateEngine = new SpringTemplateEngine();
        templateEngine.setTemplateResolver(templateResolver);
        templateEngine.addDialect(springSecurityDialect);
        templateEngine.setEnableSpringELCompiler(true);
        return templateEngine;
    }
}