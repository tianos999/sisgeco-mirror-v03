package servicio;

import pojo.PadronLecturasDTO;
import pojo.RegistroLecturasDTO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lemmap.delegate.DelegateHistoricoLecturas;
import lemmap.delegate.DelegateHistoricoLecturasBatch;

import java.sql.Date;
import java.util.List;

@Service
//@RequiredArgsConstructor
public class HistoricoLecturasService {
	
	
	// REVISAR -- ADRIAN
	/*
	 * private final HistoricoLecturasRepository historicoLecturasRepository; -- DelegateHistoricoLecturas
	 * private final HistoricoLecturasBatchRepository historicoLecturasBatchRepository; -- DelegateHistoricoLecturasBatch
	 */
	
	@Autowired
	private DelegateHistoricoLecturasBatch delegateHistoricoLecturasBatch;
	
	@Autowired
	private DelegateHistoricoLecturas delegateHistoricoLecturas;
	
	public List<PadronLecturasDTO> obtenerPadronDeLecturasPorPeriodoYGrupo(
		Integer anio, Integer mes, Integer provincia,
		Integer distrito, Integer ciclo, Integer tipoCliente) {
		
		List<PadronLecturasDTO> lst = null;
		
		try {
			lst = delegateHistoricoLecturas.obtenerPadronLecturasHistoricoPorPeriodoYGrupo(
				anio, mes, provincia,
				distrito, ciclo, tipoCliente
			);
		} catch (Exception e) {
			throw new RuntimeException(e.getMessage());
		}
		
		return lst;
	}

	public int registrarLecturas(List<RegistroLecturasDTO> lecturas) {
		
		int contador = 0;
		
		try {
			for (RegistroLecturasDTO lectura : lecturas) {
				contador += delegateHistoricoLecturas.registrarLecturas(
					lectura.getNumHistoricoLecturas(),
					lectura.getLectura(), 
					Date.valueOf(lectura.getFechaLectura())
				);
			}
		} catch (Exception e) {
			throw new RuntimeException(e.getMessage());
		}
		
		return contador;
	}

	public int registrarLecturasBatch(List<RegistroLecturasDTO> lecturas) {
		
		int totalActualizados = 0;
		
		try {
			int batchSize = 1000;
			totalActualizados = delegateHistoricoLecturasBatch.registrarLecturasBatch(lecturas, batchSize);
		} catch (Exception e) {
			throw new RuntimeException(e.getMessage());
		}
		
		return totalActualizados;
	}
}