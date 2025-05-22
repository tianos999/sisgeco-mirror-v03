/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package servicio;

import java.util.Map;

/**
 *
 * @author Pk
 */
public interface PlantillaServicio {
    
    public String procesarPlantilla(String nombrePlantilla, Map<String, Object> parametros);
    
}
