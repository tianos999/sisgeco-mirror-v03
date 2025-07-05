package config.hibernate;

import javax.naming.NamingException;
import javax.sql.DataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.jndi.JndiObjectFactoryBean;

@Configuration
public class DataSourceConfig {

  // DataSource mediante JNDI
  @Bean
  public DataSource seguridadDataSource() throws NamingException {
    return jndiDataSource("java:comp/env/jdbc/seguridad_comercial");
  }

  @Bean
  public DataSource sistemaComercialDataSource() throws NamingException {
    return jndiDataSource("java:comp/env/jdbc/sistemaComercial");
  }

  @Bean
  public DataSource sistemaComercialProcesosDataSource() throws NamingException {
    return jndiDataSource("java:comp/env/jdbc/sistemaComercialProcesos");
  }

  @Bean
  public DataSource sistemaComercialReportesDataSource() throws NamingException {
    return jndiDataSource("java:comp/env/jdbc/sistemaComercialReportes");
  }

  @Bean
  public DataSource sistemaComercialAlertasDataSource() throws NamingException {
    return jndiDataSource("java:comp/env/jdbc/sistemaComercialAlertas");
  }

  @Bean
  public DataSource sistemaComercialAnalisisDataSource() throws NamingException {
    return jndiDataSource("java:comp/env/jdbc/sistemaComercialAnalisis");
  }

  @Bean
  public DataSource sistemaComercialContabilidadDataSource() throws NamingException {
    return jndiDataSource("java:comp/env/jdbc/sistemaComercialContabilidad");
  }

  @Bean
  public DataSource sistemaComercialServiceDataSource() throws NamingException {
    return jndiDataSource("java:comp/env/jdbc/sistemaComercialService");
  }

  // TransactionManager por cada DataSource
  @Bean
  public DataSourceTransactionManager seguridadTransactionManager() throws NamingException {
    return new DataSourceTransactionManager(seguridadDataSource());
  }

  @Bean
  public DataSourceTransactionManager sistemaComercialTransactionManager() throws NamingException {
    return new DataSourceTransactionManager(sistemaComercialDataSource());
  }

  @Bean
  public DataSourceTransactionManager procesosTransactionManager() throws NamingException {
    return new DataSourceTransactionManager(sistemaComercialProcesosDataSource());
  }

  @Bean
  public DataSourceTransactionManager reportesTransactionManager() throws NamingException {
    return new DataSourceTransactionManager(sistemaComercialReportesDataSource());
  }

  @Bean
  public DataSourceTransactionManager alertasTransactionManager() throws NamingException {
    return new DataSourceTransactionManager(sistemaComercialAlertasDataSource());
  }

  @Bean
  public DataSourceTransactionManager analisisTransactionManager() throws NamingException {
    return new DataSourceTransactionManager(sistemaComercialAnalisisDataSource());
  }

  @Bean
  public DataSourceTransactionManager contabilidadTransactionManager() throws NamingException {
    return new DataSourceTransactionManager(sistemaComercialContabilidadDataSource());
  }

  @Bean
  public DataSourceTransactionManager serviceTransactionManager() throws NamingException {
    return new DataSourceTransactionManager(sistemaComercialServiceDataSource());
  }

  // Metodo reutilizable para JNDI lookup
  private DataSource jndiDataSource(String jndiName) throws NamingException {
    JndiObjectFactoryBean jndiFactory = new JndiObjectFactoryBean();
    jndiFactory.setJndiName(jndiName);
    jndiFactory.afterPropertiesSet();
    return (DataSource) jndiFactory.getObject();
  }

}
