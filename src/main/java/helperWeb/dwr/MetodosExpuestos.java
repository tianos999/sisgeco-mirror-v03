/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package helperWeb.dwr;

/**
 *
 * @author Cmop
 */
import calidad.business.CalidadBusiness;
import helper.Fecha;
import static helper.ValidacionesBasicas.validaRUC;
import java.text.ParseException;
import net.sf.json.JSONSerializer;
import org.springframework.beans.factory.annotation.Autowired;
import servicio.Listas;
import to.TO_Respuesta;

public class MetodosExpuestos {

    @Autowired
    Listas listas;
    @Autowired
    CalidadBusiness calidadBusiness;


    public boolean validarRUC(String ruc) {
        return validaRUC(ruc);
    }

    public String getVersionSisgeco() {
        return "1.0.0";
    }

    public String obtenerfechaAPartirDeNumeroDeDias(int numDias) {
        return new Fecha(Fecha.obtenerfechaAPartirDeNumeroDeDias(numDias)).getFecha();
    }

    public String obtenerListaLocalidadesDeZonal(long zonal) {
        return JSONSerializer.toJSON(listas.obtenerListaLocalidadesDeZonal(zonal)).toString();
    }

    public String generarMuestraAleatoriaCloroResidualRedesDeDistribucion(
		Long idZonal, Long idLocalidad, String inicio, Integer cantidadMuestras, 
		Integer tipo_generado, String array_suministros) throws ParseException, Exception {
    	
    	// TO DO JAFETH
    	return null;
    	
    	/*
    	return JSONSerializer.toJSON(
    		calidadBusiness.generarMuestraAleatoriaCloroResidualRedesDeDistribucion(
				idZonal, idLocalidad, new Fecha(inicio).getDate(), cantidadMuestras, tipo_generado, array_suministros
			)
		).toString();
		*/
    }

    public String obtenerListadoPuntosPorDistrito(Integer tipoBusqueda, Integer idProvincia, Integer idDistrito, Integer idZonal, Integer categoriaPunto) throws ParseException {
        return JSONSerializer.toJSON(calidadBusiness.obtenerListadoPuntosPorDistrito(tipoBusqueda, idProvincia, idDistrito, idZonal, categoriaPunto)).toString();
    }

    public String obtenerParametrosPruebas() {
        return JSONSerializer.toJSON(calidadBusiness.obtenerParametrosPruebas()).toString();
    }

}
