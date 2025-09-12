package controlador.lemmap;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

import pojo.ApiResponse;
import pojo.RegistroLecturasDTO;
import servicio.HistoricoLecturasService;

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

@Controller
@RequestMapping("/api/historico-lecturas")
public class ControladorHistoricoLecturas {

	private static Logger verlog = LoggerFactory.getLogger(ControladorHistoricoLecturas.class);
	
	@Autowired
	private HistoricoLecturasService historicoLecturasService;

	@GetMapping("/obtener-padron-lecturas.htm")
	public ResponseEntity<ApiResponse<?>> obtenerPadron(
		@RequestParam @NotNull(message = "Ingrese un anio valido") Integer anio,
		@RequestParam @NotNull(message = "Ingrese un mes valido") @Min(1) @Max(12) Integer mes,
		@RequestParam @Min(0) Integer provincia, @RequestParam @Min(0) Integer distrito,
		@RequestParam @Min(0) Integer ciclo,
		@RequestParam @NotNull(message = "Ingrese 1 o 2") Integer tipoCliente) {
		return ResponseEntity.ok(
			ApiResponse.success(
				historicoLecturasService.obtenerPadronDeLecturasPorPeriodoYGrupo(anio, mes, provincia, distrito, ciclo, tipoCliente),
				HttpStatus.OK.value(), 
				"Lecturas obtenidas correctamente"
			)
		);
	}

	@PostMapping("/registrar-lecturas.htm")
	public ResponseEntity<ApiResponse<?>> registrarLecturas(
		@RequestBody @NotEmpty(message = "No se puede enviar una lista vacia") 
		List<@Valid RegistroLecturasDTO> registroLecturasDTO) {
		return ResponseEntity.ok(
			ApiResponse.success(
				historicoLecturasService.registrarLecturasBatch(registroLecturasDTO), 
				HttpStatus.OK.value(), 
				"Lecturas enviadas correctamente"
			)
		);
	}
}
