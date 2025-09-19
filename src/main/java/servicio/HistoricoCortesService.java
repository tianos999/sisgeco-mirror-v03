package servicio;

import pojo.PadronCortesDTO;
import pojo.RegistroCortesDTO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cortes.delegate.DelegateHistoricoCortes;
import cortes.delegate.DelegateHistoricoCortesBatch;

import java.sql.Date;
import java.util.List;

@Service
public class HistoricoCortesService {
	
	
	@Autowired
	private DelegateHistoricoCortesBatch delegateHistoricoCortesBatch;
	
	@Autowired
	private DelegateHistoricoCortes delegateHistoricoCortes;
	
	public List<PadronCortesDTO> obtenerPadronDeCortesPorPeriodoYGrupo(
			Integer anio, Integer mes, Integer provincia,
			Integer distrito, Integer ciclo, Integer tipoCliente) {			
			List<PadronCortesDTO> lst = null;
			
			try {
				lst = delegateHistoricoCortes.obtenerPadronCortesHistoricoPorPeriodoYGrupo(
					anio, mes, provincia,
					distrito, ciclo,  tipoCliente
					
				);
			} catch (Exception e) {
				throw new RuntimeException(e.getMessage());
			}
			
			return lst;
		}
	
	
public int registrarCortes(List<RegistroCortesDTO> cortes) {
		
		int contador = 0;
		
		try {
			for (RegistroCortesDTO corte : cortes) {
				contador += delegateHistoricoCortes.registrarCortes(
					corte.getId_accion(),
					Date.valueOf(corte.getFecha_ejecucion()),
					corte.getCod_tipo_Observacion(),
					corte.getObservacion(),
					corte.getId_usuario()
				);
			}
		} catch (Exception e) {
			throw new RuntimeException(e.getMessage());
		}
		
		return contador;
	}
	
public int registrarCortesBatch(List<RegistroCortesDTO> cortes) {
	
	int totalActualizados = 0;
	
	try {
		int batchSize = 1000;
		totalActualizados = delegateHistoricoCortesBatch.registrarCortesBatch(cortes, batchSize);
	} catch (Exception e) {
		throw new RuntimeException(e.getMessage());
	}
	
	return totalActualizados;
}
}
