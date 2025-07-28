package analisisconsumos.business;

import java.util.List;

import org.hibernate.Session;
import org.springframework.stereotype.Service;

import analisisconsumos.dao.ConsumosBeanBindingDAOLocal;
import comercial.helper.Sesion;
import pojo.TableBeanBinding_HistoricoConsumoDiario;
import pojo.TableBeanBinding_PeriodosProcesados;

@Service
public class ConsumosBeanBinding implements ConsumosBeanBindingLocal {

	@Override
	public List<TableBeanBinding_HistoricoConsumoDiario> getListaHistoricoLecturasDiarias(String numInscrip,
			String periodo) {
		Session s = null;
		List<TableBeanBinding_HistoricoConsumoDiario> lista = null;
		try {
			s = Sesion.getSesionComercial();
			lista = consumosBeanBindingDAOLocal.getListaHistoricoLecturasDiarias(s, numInscrip, periodo);
		} finally {
			Sesion.cerrarSession(s);
		}
		return lista;

	}

	@Override
	public List<TableBeanBinding_PeriodosProcesados> getTableBeanBinding_PeriodosProcesados(String periodo) {
		Session s = null;
		List<TableBeanBinding_PeriodosProcesados> lista = null;
		try {
			s = Sesion.getSesionComercial();
			lista = consumosBeanBindingDAOLocal.getTableBeanBinding_PeriodosProcesados(s, periodo);
		} finally {
			Sesion.cerrarSession(s);
		}
		return lista;
	}

	public ConsumosBeanBindingDAOLocal getConsumosBeanBindingDAOLocal() {
		return consumosBeanBindingDAOLocal;
	}

	public void setConsumosBeanBindingDAOLocal(ConsumosBeanBindingDAOLocal consumosBeanBindingDAOLocal) {
		this.consumosBeanBindingDAOLocal = consumosBeanBindingDAOLocal;
	}

	ConsumosBeanBindingDAOLocal consumosBeanBindingDAOLocal;
}
