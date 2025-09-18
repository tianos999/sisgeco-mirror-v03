package config.hibernate;

import java.util.Properties;
import javax.sql.DataSource;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableTransactionManagement
public class HibernateConfig {

  @Primary
  @Bean(name = "defaultSessionFactory")
  public LocalSessionFactoryBean sfComercial(@Qualifier("comercialDs") DataSource ds) {
    return buildFactory(ds, "comercial.entity", "comercial.pojo", "otass.entity", "otass.pojo",
            "pojo.entity");
  }

  @Bean(name = "SessionFactoryProcesosComerciales")
  public LocalSessionFactoryBean sfProcesos(@Qualifier("procesosDs") DataSource ds) {
    return buildFactory(ds, "comercial.entity", "comercial.pojo", "otass.entity", "otass.pojo",
            "pojo.entity");
  }

  @Bean(name = "SessionFactoryReportes")
  public LocalSessionFactoryBean sfReportes(@Qualifier("reportesDs") DataSource ds) {
    return buildFactory(ds, "reportes.entity");
  }

  @Bean(name = "defaultSessionConsultasFactory")
  public LocalSessionFactoryBean sfConsultas(@Qualifier("consultasDs") DataSource ds) {
    return buildFactory(ds, "consultas.entity", "comercial.entity", "comercial.pojo");
  }

  @Bean(name = "defaultSessionService")
  public LocalSessionFactoryBean sfService(@Qualifier("serviceDs") DataSource ds) {
    return buildFactory(ds, "service.entity");
  }

  @Bean(name = "SessionFactorySisgecoSeguridad")
  public LocalSessionFactoryBean sfSeguridad(@Qualifier("seguridadDs") DataSource ds) {
    return buildFactory(ds, "sisgeco.seguridad.entity", "sisgeco.seguridad.pojo", "seguridad.pojo");
  }

  @Bean
  public HibernateTransactionManager txComercial(
          @Qualifier("defaultSessionFactory") SessionFactory sf) {
    return new HibernateTransactionManager(sf);
  }

  @Bean
  public HibernateTransactionManager txSeguridad(
          @Qualifier("SessionFactorySisgecoSeguridad") SessionFactory sf) {
    return new HibernateTransactionManager(sf);
  }

  @Bean
  public JdbcTemplate jdbcTemplate(@Qualifier("comercialDs") DataSource dataSource) {
    return new JdbcTemplate(dataSource);
  }

  private LocalSessionFactoryBean buildFactory(DataSource ds, String... packages) {
    LocalSessionFactoryBean sf = new LocalSessionFactoryBean();
    sf.setDataSource(ds);
    sf.setPackagesToScan(packages);
    Properties props = new Properties();
    props.put("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");
    props.put("hibernate.format_sql", "true");
    props.put("hibernate.show_sql", "false");
    props.put("hibernate.use_sql_comments", "true");
    sf.setHibernateProperties(props);
    return sf;
  }
}
