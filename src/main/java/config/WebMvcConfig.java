package config;

import comercial.context.spring.ContextoAplicacionAware;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.view.InternalResourceViewResolver;
import org.springframework.web.servlet.view.JstlView;

@Configuration
@EnableWebMvc
@EnableAsync
@ComponentScan(basePackages = {
    "alertas",
    "analisisconsumos",
    "seguridad",
    "servicio",
    "reportes",
    "sisgeco",
    "config"
})
public class WebMvcConfig {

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
}
