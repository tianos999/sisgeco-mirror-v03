package comercial.dao.entity;

import comercial.entity.TbDiasNegociacion;
import helper.Ses;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author cesar
 */
@Repository
public class TbDiasNegociacionFacade extends AbstractFacade<TbDiasNegociacion> implements TbDiasNegociacionFacadeLocal  {

    public TbDiasNegociacionFacade() {
        super(TbDiasNegociacion.class);
    }
    
    
    @Override
    public List<TbDiasNegociacion> mostrarTodosDiasNegociacion(Session s, long corrLocalidad) throws Exception {
        List<TbDiasNegociacion> diasNegociacion = new ArrayList<TbDiasNegociacion>(1);
        try {
            Query query = s.createQuery("FROM TbDiasNegociacion t WHERE t.tbLocalidad.idCorrLocalidad = :corrLocalidad", TbDiasNegociacion.class)
                .setParameter("corrLocalidad", corrLocalidad);
            
            if (query.list() != null) {
                diasNegociacion = query.list();
            }
        } catch (Exception e) {
            verlog.warn("TbDiasNegociacion, ingresarDiaNegociacion-------->" + e.getMessage());
            throw e;
        }
        return diasNegociacion;
    } 
    
    @Override
    public boolean registrarDiaNegociacion(Session s, TbDiasNegociacion tbDiasNegociacion) throws Exception {
        boolean rpta = false;
        Transaction transaction = Ses.beginTransaction(s);
        try {
            s.persist(tbDiasNegociacion);
            s.flush();
            transaction.commit();
            rpta = true;
        } catch (Exception e) {
            verlog.warn("TbDiasNegociacion, ingresarDiaNegociacion-------->" + e.getMessage());
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
        return rpta;
    }

    @Override
    public TbDiasNegociacion buscarDiaNegociacion(Session s, long idCorrLocalidad, Date fecha) throws Exception {
        TbDiasNegociacion diasNegociacion = null;
        try {
          
          String hql = """
                  FROM TbDiasNegociacion t 
                  WHERE t.tbLocalidad.idCorrLocalidad = :idCorrLocalidad 
                  and t.dia = :fecha""";
          
            Query query = s.createQuery(hql, TbDiasNegociacion.class)
                .setParameter("idCorrLocalidad", idCorrLocalidad)
                .setParameter("fecha", fecha);
            
            if (query.uniqueResult() != null) {
                diasNegociacion = (TbDiasNegociacion) query.uniqueResult();
            }
        } catch (Exception e) {
            verlog.warn("TbDiasNegociacion, ingresarDiaNegociacion-------->" + e.getMessage());
            throw e;
        }
        return diasNegociacion;
    }

    @Override
    public boolean actualizarDiaNegociacion(Session s, TbDiasNegociacion tbDiasNegociacion) throws Exception {
        boolean rpta = false;
        Transaction transaction = Ses.beginTransaction(s);
        try {
            s.merge(tbDiasNegociacion);
            s.flush();
            transaction.commit();
            rpta = true;
        } catch (Exception e) {
            verlog.warn("TbDiasNegociacion, ingresarDiaNegociacion-------->" + e.getMessage());
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
        return rpta;
    }
    
    @Override
    public boolean actualizarDiasNegociacion(Session s, List<TbDiasNegociacion> tbDiasNegociacion, int numInspectores, int numNegociadores) throws Exception {
        boolean rpta = false;
        Transaction transaction = Ses.beginTransaction(s);
        try {
            for (TbDiasNegociacion tbDiasNegociacionAux : tbDiasNegociacion) {
                tbDiasNegociacionAux.setNumeroInspectores(numInspectores);
                tbDiasNegociacionAux.setNumeroNegociadores(numNegociadores);
                s.merge(tbDiasNegociacionAux);
                s.flush();
            }            
            transaction.commit();
            rpta = true;
        } catch (Exception e) {
            verlog.warn("actualizarDiasNegociacion-------->" + e.getMessage());
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
        return rpta;
    }
    
    @Override
    public List<TbDiasNegociacion> listaDiasNegociacionDisponiblesPorMesDia(Session s, long corrLocalidad, int anio, int mes, int dia) throws Exception {
        
      List<TbDiasNegociacion> diasNegociacion = new ArrayList<TbDiasNegociacion>(1);
      
        try {
            String hql01 = """
                    FROM TbDiasNegociacion t 
                    WHERE t.tbLocalidad.idCorrLocalidad = :corrLocalidad 
                    and t.flagHabilitado = true 
                    and year(t.dia) = :anio 
                    and month(t.dia) = :mes""";
            
            String hql02 = """
                FROM TbDiasNegociacion t 
                WHERE t.tbLocalidad.idCorrLocalidad = :corrLocalidad 
                and t.flagHabilitado=true 
                and year(t.dia) = :anio 
                and month(t.dia) = :mes 
                and day(t.dia) = :dia""";
            
            if (dia == 0) {
              diasNegociacion = s.createQuery(hql01, TbDiasNegociacion.class)
              .setParameter("corrLocalidad", corrLocalidad)
              .setParameter("anio", anio)
              .setParameter("mes", mes)
              .list();
            } else {
              diasNegociacion = s.createQuery(hql02, TbDiasNegociacion.class)
              .setParameter("corrLocalidad", corrLocalidad)
              .setParameter("anio", anio)
              .setParameter("mes", mes)
              .setParameter("dia", dia)
              .list();
            }
          } catch (Exception e) {
            verlog.warn("TbDiasNegociacion, ingresarDiaNegociacion-------->" + e.getMessage());
            throw e;
        }
        return diasNegociacion;
    }

	@Override
	public List<TbDiasNegociacion> findRange(int[] range) {
		return null;
	}
}
