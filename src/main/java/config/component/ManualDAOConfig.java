package config.component;

import cas.dao.BeanBindingCASDAO;
import cas.dao.BeanBindingCASDAOLocal;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ManualDAOConfig {

    @Bean
    public BeanBindingCASDAOLocal beanBindingCASDAOLocal() {
        return new BeanBindingCASDAO();
    }
}
