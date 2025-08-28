package cobranza.dao;

import comercial.entity.TbConceptoPrioridadPagoXCuotaConvenio;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.List;
import javax.sql.DataSource;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.stereotype.Repository;

@Repository
public class AdministrarTbConceptoPrioridadPagoXCuotaConvenioDAO
		implements AdministrarTbConceptoPrioridadPagoXCuotaConvenioDAOLocal {

	@Autowired
	@Qualifier("comercialDs")
	private DataSource dsComercial;
	private DataSourceTransactionManager traComercial;

	@Override
	public List<TbConceptoPrioridadPagoXCuotaConvenio> buscarConceptoPrioridad(Session s) {
		return s.createQuery("FROM TbConceptoPrioridadPagoXCuotaConvenio as o ORDER BY o.prioridad ASC",
				TbConceptoPrioridadPagoXCuotaConvenio.class).getResultList();
	}

	@Override
	public TbConceptoPrioridadPagoXCuotaConvenio buscarConceptoPorPrioridad(Session s, Integer prioridad) {
		return s.createNamedQuery("TbConceptoPrioridadPagoXCuotaConvenio.findByPrioridad",
				TbConceptoPrioridadPagoXCuotaConvenio.class).setParameter("prioridad", prioridad).getSingleResult();
	}

	@Override
	public boolean guardaConceptoPrioridad(Long id_concepto, Integer prioridad) throws Exception {

		boolean ban = false;
		Connection cn = null;
		CallableStatement cs = null;
		try {
			cn = this.dsComercial.getConnection();
			cs = cn.prepareCall("{ call f_prioridad_concepto(?, ?)}");
			cs.setLong(1, id_concepto);
			cs.setInt(2, prioridad);
			cs.execute();
			ban = true;
			cs.close();
		} catch (Exception ex) {
			throw ex;
		} finally {
			if (cn != null && !cn.isClosed()) {
				cn.close();
			}
		}

		return ban;

	}

	public void setDsComercial(DataSource dsComercial) {
		this.dsComercial = dsComercial;
	}

	public void setTraComercial(DataSourceTransactionManager traComercial) {
		this.traComercial = traComercial;
		dsComercial = traComercial.getDataSource();
	}

	public DataSource getDsComercial() {
		return dsComercial;
	}

	public DataSourceTransactionManager getTraComercial() {
		return traComercial;
	}
}
