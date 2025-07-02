package controlador.rest;

import static helper.ValidacionesBasicas.validaRUC;

import java.text.ParseException;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import calidad.business.CalidadBusiness;
import helper.Fecha;
import net.sf.json.JSONSerializer;
import servicio.Listas;

@RestController
@RequestMapping("/api/metodos")
public class MetodosExpuestosController {

	@Autowired
    Listas listas;
    @Autowired
    CalidadBusiness calidadBusiness;

    @GetMapping("/validarruc/{ruc}")
    public ResponseEntity<Boolean> validarRUC(String ruc) {
        return  ResponseEntity.ok(validaRUC(ruc));
    }
    
    @GetMapping("/versionsisgeco")
    public ResponseEntity<String> getVersionSisgeco() {
        return  ResponseEntity.ok("1.0.0");
    }

    @GetMapping("/obtenerfecha/{numDias}")
    public String obtenerfechaAPartirDeNumeroDeDias(int numDias) {
        return new Fecha(Fecha.obtenerfechaAPartirDeNumeroDeDias(numDias)).getFecha();
    }

    @GetMapping("/obtenelista/{zonal}")
    public String obtenerListaLocalidadesDeZonal(long zonal) {
        return JSONSerializer.toJSON(listas.obtenerListaLocalidadesDeZonal(zonal)).toString();
    }

    @GetMapping("/muestra-aleatoria-cloro")
    public ResponseEntity<String> generarMuestraAleatoriaCloroResidualRedesDeDistribucion(
            @RequestParam Long idZonal,
            @RequestParam Long idLocalidad,
            @RequestParam String inicio,
            @RequestParam Integer cantidadMuestras,
            @RequestParam Integer tipo_generado,
            @RequestParam String array_suministros
    ) {
        try {
            Date fechaInicio = new Fecha(inicio).getDate();

            Object resultado = calidadBusiness.generarMuestraAleatoriaCloroResidualRedesDeDistribucion(
                idZonal, idLocalidad, fechaInicio, cantidadMuestras, tipo_generado, array_suministros
            );

            return ResponseEntity.ok(JSONSerializer.toJSON(resultado).toString());

        } catch (ParseException e) {
            return ResponseEntity.badRequest().body("Error en el formato de fecha: " + e.getMessage());

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Error al generar muestra: " + e.getMessage());
        }
    }

    @GetMapping("/listado-puntos-distrito")
    public ResponseEntity<String> obtenerListadoPuntosPorDistrito(
    		@RequestParam Integer tipoBusqueda, 
    		@RequestParam Integer idProvincia, 
    		@RequestParam Integer idDistrito, 
    		@RequestParam Integer idZonal, 
    		@RequestParam Integer categoriaPunto) throws ParseException {
        String result = JSONSerializer.toJSON(calidadBusiness.obtenerListadoPuntosPorDistrito(tipoBusqueda, idProvincia, idDistrito, idZonal, categoriaPunto)).toString();
    	return ResponseEntity.ok(result);
    }

    @GetMapping("/obtener-parametros-pruebas")
    public ResponseEntity<String> obtenerParametrosPruebas() {
        String result = JSONSerializer.toJSON(calidadBusiness.obtenerParametrosPruebas()).toString();
        return ResponseEntity.ok(result);
    }
}
