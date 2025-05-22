/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package helper;

import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.Resource;
import servicio.ReporterService;

/**
 *
 * @author Vanessa
 */
public class Utiles_Recursos {

    private static ApplicationContext appContext = new ClassPathXmlApplicationContext("/config/Spring-Reporter.xml");

    public static Resource generarRecursoSpring(String abc) throws IOException {
        Resource resource;
        ReporterService reporter = (ReporterService) appContext.getBean("reporterService");
        resource = reporter.getResource("classpath:/" + abc);
        verlog.debug("¿Recurso existe? = " + resource.exists() + " / Ruta al Reporte=" + resource.getFile().getCanonicalPath());        
        return resource;
    }

    public static String getSUBREPORT_DIR() throws IOException {
        String rpta = generarRecursoSpring("report/").getFile().getCanonicalPath() + "/";        
        return rpta;
    }

    private static Logger verlog = LoggerFactory.getLogger(Utiles_Recursos.class);
}
