package config;

import comercial.context.spring.ContextoAplicacionAware;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.view.InternalResourceViewResolver;
import org.springframework.web.servlet.view.JstlView;
import org.thymeleaf.spring6.SpringTemplateEngine;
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
    "servicio",
    "sisgeco",
    "sisgeco.seguridad.delegate",
    "tareasprogramada",
    "tesoreria",
    "to",
    "vma"
})
@Configuration
@EnableWebMvc
@EnableAsync
public class WebMvcConfig implements WebMvcConfigurer {

  @Bean
  public ContextoAplicacionAware miContextoAplicacionAware() {
    return new ContextoAplicacionAware();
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

  @Override
  public void addResourceHandlers(ResourceHandlerRegistry registry) {
    registry.addResourceHandler("/resources/**").addResourceLocations("/static/", "/public/");
  }

  @Bean
  public ClassLoaderTemplateResolver templateResolver() {
    ClassLoaderTemplateResolver resolver = new ClassLoaderTemplateResolver();
    resolver.setPrefix("templates/");
    resolver.setSuffix(".html");
    resolver.setTemplateMode("HTML5");
    resolver.setCharacterEncoding("UTF-8");
    return resolver;
  }

  @Bean
  public SpringTemplateEngine templateEngine(ClassLoaderTemplateResolver templateResolver) {
    SpringTemplateEngine engine = new SpringTemplateEngine();
    engine.setTemplateResolver(templateResolver);
    return engine;
  }
}
