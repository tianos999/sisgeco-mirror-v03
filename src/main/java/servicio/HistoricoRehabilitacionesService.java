package servicio;

import pojo.PadronRehabilitacionesDTO;
import pojo.RegistroRehabilitacionesDTO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import rehabilitaciones.delegate.DelegateHistoricoRehabilitaciones;
import rehabilitaciones.delegate.DelegateHistoricoRehabilitacionesBatch;

import java.sql.Date;
import java.util.List;

@Service
public class HistoricoRehabilitacionesService {
	
	@Autowired
	private DelegateHistoricoRehabilitacionesBatch delegateHistoricoRehabilitacionesBatch;
	
	@Autowired
	private DelegateHistoricoRehabilitaciones delegateHistoricoRehabilitaciones;
	
	public List<PadronRehabilitacionesDTO> obtenerPadronDeRehabilitacionesPorPeriodoYGrupo(
			Integer anio, Integer mes, Integer provincia,
			Integer distrito, Integer ciclo, Integer tipoCliente) {			
			List<PadronRehabilitacionesDTO> lst = null;
			
			try {
				lst = delegateHistoricoRehabilitaciones.obtenerPadronRehabilitacionesHistoricoPorPeriodoYGrupo(
					anio, mes, provincia,
					distrito, ciclo,  tipoCliente
					
				);
			} catch (Exception e) {
				throw new RuntimeException(e.getMessage());
			}
			
			return lst;
		}

public int registrarRehabilitaciones(List<RegistroRehabilitacionesDTO> rehabilitaciones) {
		
		int contador = 0;
		
		try {
			for (RegistroRehabilitacionesDTO rehabilitacione : rehabilitaciones) {
				contador += delegateHistoricoRehabilitaciones.registrarRehabilitaciones(										
							rehabilitacione.getId_accion(),
							Date.valueOf(rehabilitacione.getFecha_ejecucion()),
							rehabilitacione.getCod_tipo_Observacion(),
							rehabilitacione.getObservacion(),
							rehabilitacione.getId_usuario()
				);
			}
		} catch (Exception e) {
			throw new RuntimeException(e.getMessage());
		}		
		return contador;
	}
	

public int registrarRehabilitacionesBatch(List<RegistroRehabilitacionesDTO> rehabilitaciones) {
	
	int totalActualizados = 0;
	
	try {
		int batchSize = 1000;
		totalActualizados = delegateHistoricoRehabilitacionesBatch.registrarRehabilitacionesBatch(rehabilitaciones, batchSize);
	} catch (Exception e) {
		throw new RuntimeException(e.getMessage());
	}
	
	return totalActualizados;
}

}
