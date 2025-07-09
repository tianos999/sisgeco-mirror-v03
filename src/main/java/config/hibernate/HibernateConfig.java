package config.hibernate;

import java.util.Properties;
import javax.naming.NamingException;
import javax.sql.DataSource;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jndi.JndiObjectFactoryBean;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

@Configuration
@EnableTransactionManagement
public class HibernateConfig {

  @Bean
  public DataSource seguridadComercialDataSource() throws NamingException {
    JndiObjectFactoryBean bean = new JndiObjectFactoryBean();
    bean.setJndiName("java:comp/env/jdbc/seguridad_comercial");
    bean.setProxyInterface(DataSource.class);
    bean.setLookupOnStartup(false);
    bean.afterPropertiesSet();
    return (DataSource) bean.getObject();
  }

  @Bean(name = "defaultSessionFactorySeguridad")
  public LocalSessionFactoryBean sessionFactorySeguridad(@Qualifier("seguridadDataSource") DataSource seguridadComercialDataSource) {
    LocalSessionFactoryBean sessionFactory = new LocalSessionFactoryBean();
    sessionFactory.setDataSource(seguridadComercialDataSource);
    sessionFactory.setPackagesToScan("seguridad.entity", "seguridad.pojo");

    Properties hibernateProperties = new Properties();
    hibernateProperties.put("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");

    sessionFactory.setHibernateProperties(hibernateProperties);
    return sessionFactory;
  }

  @Bean
  public HibernateTransactionManager transactionManagerSeguridad(
		  @Qualifier("defaultSessionFactorySeguridad") SessionFactory defaultSessionFactorySeguridad) {
    return new HibernateTransactionManager(defaultSessionFactorySeguridad);
  }
  
  
  /////////////// JAFETH
  @Bean
  public UserDetailsService userDetailsService() {
      return null;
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
	  /////////////// JAFETH
  
}
