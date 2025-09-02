package config.hibernate;

import javax.naming.NamingException;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.jndi.JndiObjectFactoryBean;

@Configuration
public class DataSourceConfig {
	
	@Bean("comercialDs")
	public DataSource comercialDs() throws NamingException {
		return lookup("java:comp/env/jdbc/sistemaComercial");
	}
	
	@Bean("procesosDs")
	public DataSource procesosDs() throws NamingException {
		return lookup("java:comp/env/jdbc/sistemaComercialProcesos");
	}
	
	@Bean("reportesDs")
	public DataSource reportesDs() throws NamingException {
		return lookup("java:comp/env/jdbc/sistemaComercialReportes");
	}
	
	@Bean("consultasDs")
	public DataSource consultasDs() throws NamingException {
		return lookup("java:comp/env/jdbc/sistemaComercialConsultas");
	}
	
	@Bean("serviceDs")
	public DataSource serviceDs() throws NamingException {
		return lookup("java:comp/env/jdbc/sistemaComercialService");
	}
	
	@Bean("seguridadDs")
	public DataSource seguridadDs() throws NamingException {
		return lookup("java:comp/env/jdbc/seguridad_comercial");
	}

    @Bean("alertasDs")
    public DataSource alertasDs() throws NamingException {
        return lookup("java:comp/env/jdbc/sistemaComercialAlertas");
    }

    @Bean("traComercial")
    public DataSourceTransactionManager traComercial(@Qualifier("comercialDs") DataSource ds) {
        return new DataSourceTransactionManager(ds);
    }

    @Bean("traComercialProceso")
    public DataSourceTransactionManager traComercialProceso(@Qualifier("procesosDs") DataSource ds) {
        return new DataSourceTransactionManager(ds);
    }

    @Bean("traAlertas")
    public DataSourceTransactionManager traAlertas(@Qualifier("alertasDs") DataSource ds) {
        return new DataSourceTransactionManager(ds);
    }

    private DataSource lookup(String jndi) throws NamingException {
		JndiObjectFactoryBean bean = new JndiObjectFactoryBean();
		bean.setJndiName(jndi);
		bean.setProxyInterface(DataSource.class);
		bean.setLookupOnStartup(false);
		bean.afterPropertiesSet();
		return (DataSource) bean.getObject();
	}
}