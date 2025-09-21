package config.properties;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import jakarta.annotation.PostConstruct;
import java.util.Properties;
import java.io.InputStream;


@Configuration
@PropertySource("classpath:config/escaneo.properties")
@PropertySource("classpath:config/archivos.properties")
public class EscaneoConfig {

    @Value("${carpeta_tmp}")
    private String carpetaTmp;

    @Value("${formato.convenio_encargatura}")
    private String convenioEncargatura;

    @PostConstruct
    public void verificarCargaDePropiedades() {
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("config/escaneo.properties")) {
            if (input == null) {
                return;
            }
            Properties props = new Properties();
            props.load(input);
        } catch (Exception e) {
          
        }
    }

}