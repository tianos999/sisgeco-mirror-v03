package controlador.rehabilitaciones;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

import pojo.ApiResponse;
import pojo.RegistroRehabilitacionesDTO;
import servicio.HistoricoRehabilitacionesService;

import org.springframework.http.HttpStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/historico-rehabilitaciones")
public class ControladorHistoricoRehabilitaciones {

private static Logger verlog = LoggerFactory.getLogger(ControladorHistoricoRehabilitaciones.class);
	
	@Autowired
	private HistoricoRehabilitacionesService historicoRehabilitacionesService;
	
	@GetMapping("/obtener-padron-rehabilitaciones.htm")
	@ResponseBody
	public ResponseEntity<ApiResponse<?>> obtenerPadron(
		@RequestParam @NotNull(message = "Ingrese un anio valido") Integer anio,
		@RequestParam @NotNull(message = "Ingrese un mes valido") @Min(1) @Max(12) Integer mes,
		@RequestParam @Min(0) Integer provincia, 
		@RequestParam @Min(0) Integer distrito,
		@RequestParam @Min(0) Integer ciclo,
		@RequestParam @NotNull(message = "Ingrese 1 o 2") Integer tipoCliente) {
		return ResponseEntity.ok(
			ApiResponse.success(
				historicoRehabilitacionesService.obtenerPadronDeRehabilitacionesPorPeriodoYGrupo(anio, mes, provincia, distrito, ciclo, tipoCliente),
				HttpStatus.OK.value(), 
				"Rehabilitaciones obtenidas correctamente"
				//, tipoCliente
			)
		);
	}
	
	
	@PostMapping("/registrar-rehabilitaciones.htm")
	public ResponseEntity<ApiResponse<?>> registrarRehabilitaciones(
		@RequestBody @NotEmpty(message = "No se puede enviar una lista vacia") 
		List<@Valid RegistroRehabilitacionesDTO> registroRehabilitacionesDTO) {
		return ResponseEntity.ok(
			ApiResponse.success(
					historicoRehabilitacionesService.registrarRehabilitacionesBatch(registroRehabilitacionesDTO), 
				HttpStatus.OK.value(), 
				"Rehabilitaciones enviadas correctamente"
			)
		);
	}
}
