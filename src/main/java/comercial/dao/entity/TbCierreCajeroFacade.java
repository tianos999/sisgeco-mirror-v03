package comercial.dao.entity;

import comercial.entity.TbCierreCajero;
import comercial.entity.TbCierreCajeroAutorizado;
import comercial.entity.TbRecaudacionDiaria;
import exceptions.ExceptionComercial;
import helper.Fecha;
import helper.Ses;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

/**
 *
 * @author pablojesus
 */
@Repository
public class TbCierreCajeroFacade extends AbstractFacade<TbCierreCajero> implements TbCierreCajeroFacadeLocal {

	public TbCierreCajeroFacade() {
		super(TbCierreCajero.class);
	}

	@Override
	public TbCierreCajero buscarPorRecaudadorFecha(Session s, String dniRecaudador, Date dia) throws RuntimeException {

		TbCierreCajero tbCierreCajero = null;
		Fecha f = new Fecha(dia);
		
		Calendar fi = f.getCalendar();
		fi.add(Calendar.DATE, -1);

		Calendar ff = f.getCalendar();
		ff.add(Calendar.DATE, 1);

		String hql01 = """
			SELECT r.tbRecaudadorPK.idCorrOficinaRecaudacion
			FROM TbRecaudador r
			WHERE r.tbRecaudadorPK.dniRecaudador = :dniRecaudador""";

		// PARA CONTEMPLAR CASO EN QUE RECAUDADOR PUEDE COBRAR EN MAS DE UNA OFICINA POR DIA
		Long idCorrOficinaRecaudacion = s.createQuery(hql01, Long.class)
			.setParameter("dniRecaudador", dniRecaudador, String.class)
			.uniqueResult();
		
		if (idCorrOficinaRecaudacion == null) {
			throw new ExceptionComercial("NO EXISTE UN NRO DE OFICINA RECAUDACION: " + idCorrOficinaRecaudacion);
		}
		
		String hql02 = """
			FROM TbCierreCajero t
			WHERE t.dniRecaudador = :dniRecaudador
			AND t.fechaProceso BETWEEN :fechaInicio AND :fechaFin
			AND t.idCorrOficinaRecaudacion = :idCorrOficinaRecaudacion""";

		Query<TbCierreCajero> criteriaCierreCajero = s.createQuery(hql02, TbCierreCajero.class)
			.setParameter("dniRecaudador", dniRecaudador, String.class)
			.setParameter("fechaInicio", fi.getTime(), Date.class)
			.setParameter("fechaFin", ff.getTime(), Date.class)
			.setParameter("idCorrOficinaRecaudacion", idCorrOficinaRecaudacion, Long.class);

		List<TbCierreCajero> lista = criteriaCierreCajero.list();

		if (lista != null && !lista.isEmpty()) {
			if (lista.size() > 1) {
				throw new ExceptionComercial("EXISTE MAS DE UN CIERRE DE CAJA DIARIO PARA EL RECAUDADOR: "
						+ dniRecaudador + ", EN LA FECHA: " + (new Fecha(dia)).getFecha());
			}
			tbCierreCajero = lista.get(0);
		}

		return tbCierreCajero;
	}

	@Override
	public void registrarCierreCajeroDiario(Session s, TbCierreCajero tbCierreCajero, List<TbRecaudacionDiaria> lista,
			TbCierreCajeroAutorizado tbCierreCajeroAutorizado) throws RuntimeException {
		Transaction tx = null;
		
		try {
			tx = Ses.beginTransaction(s);
			s.persist(tbCierreCajero);
			s.flush();
			for (TbRecaudacionDiaria tbRecaudacionDiaria : lista) {
				if (!tbRecaudacionDiaria.isFlagSaneamiento()) {
					tbRecaudacionDiaria.setTbCierreCajero(tbCierreCajero);
					s.merge(tbRecaudacionDiaria);
					s.flush();
				}
			}
			if (tbCierreCajeroAutorizado != null) {
				tbCierreCajeroAutorizado.setFlagPendiente(false);
				tbCierreCajeroAutorizado.setFechaCierre(tbCierreCajero.getFechaProceso());
				s.merge(tbCierreCajeroAutorizado);
				s.flush();
			}
			tx.commit();
		} catch (HibernateException he) {
			verlog.warn("AbstractFacade-------->" + he.getMessage());
			if (tx != null) {
				tx.rollback();
			}
			throw he;
		}
	}

	@Override
	public List<TbCierreCajero> buscarPorFecha(Session s, Date dia) throws RuntimeException {
		
		Fecha f = new Fecha(dia);
		
		Calendar fi = f.getCalendar();
		fi.add(Calendar.DATE, -1);
		
		Calendar ff = f.getCalendar();
		ff.add(Calendar.DATE, 1);

		String hql = """
			FROM TbCierreCajero t
			WHERE t.fechaProceso BETWEEN :fechaInicio AND :fechaFin""";

		Query<TbCierreCajero> criteria = s.createQuery(hql, TbCierreCajero.class)
			.setParameter("fechaInicio", fi.getTime(), Date.class)
			.setParameter("fechaFin", ff.getTime(), Date.class);
		
		return criteria.list();
	}

	@Override
	public List<TbCierreCajero> buscarPorOficinaFecha(Session s, long idCorrOficinaRecaudacion, Date dia) {

		Fecha f = new Fecha(dia);
		
		Calendar fi = f.getCalendar();
		fi.add(Calendar.DATE, -1);

		Calendar ff = f.getCalendar();
		ff.add(Calendar.DATE, 1);

		String hql = """
			FROM TbCierreCajero t
			WHERE t.idCorrOficinaRecaudacion = :idCorrOficinaRecaudacion
			AND t.fechaProceso BETWEEN :fechaInicio AND :fechaFin""";

		Query<TbCierreCajero> criteria = s.createQuery(hql, TbCierreCajero.class)
			.setParameter("idCorrOficinaRecaudacion", idCorrOficinaRecaudacion)
			.setParameter("fechaInicio", fi.getTime(), Date.class)
			.setParameter("fechaFin", ff.getTime(), Date.class);
		
		return criteria.list();
	}
}
