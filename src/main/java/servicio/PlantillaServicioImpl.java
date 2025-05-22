/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package servicio;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
//import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;


/**
 *
 * @author Pk
 */
@Service
public class PlantillaServicioImpl implements PlantillaServicio {

    @Autowired
    private TemplateEngine templateEngine;

    @Override
    public String procesarPlantilla(String nombrePlantilla, Map<String, Object> parametros) {
        return templateEngine.process(nombrePlantilla,getContextByParams(parametros));
    }
    
    private Context getContextByParams(Map<String, Object> params) {
        Context context = new Context();
        for (Map.Entry<String, Object> entry : params.entrySet()) {
            context.setVariable(entry.getKey(), entry.getValue());
        }
        return context;
    }
}

