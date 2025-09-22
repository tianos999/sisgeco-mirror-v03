package servicio;

import pojo.PadronRepartoRecibosDTO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import repartorecibos.delegate.DelegateHistoricoRepartoRecibos;
import java.sql.Date;
import java.util.List;


@Service
public class HistoricoRepartoRecibosService {
	
	
	@Autowired
	private DelegateHistoricoRepartoRecibos delegateHistoricoRepartoRecibos;
	
	public List<PadronRepartoRecibosDTO> obtenerPadronDeRepartoRecibossPorPeriodoYGrupo(
			Integer anio, Integer mes, Integer provincia,
			Integer distrito, Integer ciclo, Integer tipoCliente) {			
			List<PadronRepartoRecibosDTO> lst = null;
			
			try {
				lst = delegateHistoricoRepartoRecibos.obtenerPadronRepartoRecibosHistoricoPorPeriodoYGrupo(
					anio, mes, provincia,
					distrito, ciclo,  tipoCliente
					
				);
			} catch (Exception e) {
				throw new RuntimeException(e.getMessage());
			}
			
			return lst;
		}

}
