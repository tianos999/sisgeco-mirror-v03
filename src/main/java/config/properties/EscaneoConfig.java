package config.properties;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import jakarta.annotation.PostConstruct;
import java.util.Properties;
import java.util.Map;
import java.io.InputStream;


@Configuration
@PropertySource("classpath:config/escaneo.properties")
public class EscaneoConfig {

    @Value("${carpeta_tmp}")
    private String carpetaTmp;

    @PostConstruct
    public void verificarCargaDePropiedades() {
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("config/escaneo.properties")) {
            if (input == null) {
                return;
            }
            Properties props = new Properties();
            props.load(input);
            for (Map.Entry<Object, Object> entry : props.entrySet()) {
                System.out.println("🔹 " + entry.getKey() + " = " + entry.getValue());
            }
        } catch (Exception e) {
            System.out.println("Error al leer escaneo.properties: " + e.getMessage());
        }
    }

}