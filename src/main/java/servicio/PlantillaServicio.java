package servicio;

import java.util.Map;

/**
 *
 * @author Pk
 */
public interface PlantillaServicio {
    
    public String procesarPlantilla(String nombrePlantilla, Map<String, Object> parametros);
    
}
