package comercial.dao.entity;

import comercial.entity.TbCierreCajero;
import comercial.entity.TbCierreDiarioOficinaRecaudacion;
import comercial.entity.TbCierreOficinaAutorizado;
import helper.Fecha;
import java.math.BigInteger;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

/**
 *
 * @author pablojesus
 */
@Repository
public class TbCierreDiarioOficinaRecaudacionFacade extends AbstractFacade<TbCierreDiarioOficinaRecaudacion> implements TbCierreDiarioOficinaRecaudacionFacadeLocal {

    public TbCierreDiarioOficinaRecaudacionFacade() {
        super(TbCierreDiarioOficinaRecaudacion.class);
    }

    @Override
    public List<TbCierreDiarioOficinaRecaudacion> buscarPorOficinaFecha(Session s, long idCorrOficinaRecaudacion, Date dia) throws RuntimeException {
        List<TbCierreDiarioOficinaRecaudacion> lista;
        Fecha f = new Fecha(dia);
        Calendar fi = f.getCalendar();
        fi.add(Calendar.DATE, -1);
        Calendar ff = f.getCalendar();
        ff.add(Calendar.DATE, 1);
        
        String hql = """
			FROM TbCierreDiarioOficinaRecaudacion tcofr 
			WHERE tcofr.tbOficinaRecaudacion.idCorrOficinaRecaudacion = :tbOficinaRecaudacion.idCorrOficinaRecaudacion 
			AND tcofr.fecha BETWEEN :fechaInicio AND :fechaFin""";
        
        Query<TbCierreDiarioOficinaRecaudacion> criteria = s.createQuery(hql, TbCierreDiarioOficinaRecaudacion.class);
        criteria.setParameter("tbOficinaRecaudacion.idCorrOficinaRecaudacion", idCorrOficinaRecaudacion);
        criteria.setParameter("fechaInicio", fi.getTime().toString(), String.class);
        criteria.setParameter("fechaFin", ff.getTime().toString(), String.class);
        lista = criteria.list();
        
        return lista;
    }
    
    @Override
    public TbCierreDiarioOficinaRecaudacion buscarTbCierrePorOficinaFecha(Session s, long idCorrOficinaRecaudacion, Date dia) throws RuntimeException {
        TbCierreDiarioOficinaRecaudacion tb;
        Fecha f = new Fecha(dia);
        Calendar fi = f.getCalendar();
        
        String hql = """
			FROM TbCierreDiarioOficinaRecaudacion tcofr
    		WHERE tcofr.tbOficinaRecaudacion.idCorrOficinaRecaudacion = :tbOficinaRecaudacion.idCorrOficinaRecaudacion
    		AND tcofr.fecha = :fecha
    		""";
        
        Query<TbCierreDiarioOficinaRecaudacion> criteria = s.createQuery(hql, TbCierreDiarioOficinaRecaudacion.class);
        criteria.setParameter("tbOficinaRecaudacion.idCorrOficinaRecaudacion", idCorrOficinaRecaudacion);
        criteria.setParameter("fecha", fi.getTime());
      
        tb = criteria.uniqueResult();
        return tb;
    }

    @Override   
    public boolean existeCierreDespuesDeFecha(Session s, long idCorrOficinaRecaudacion, Date dia) throws RuntimeException {
        boolean existe = false;
        
        String hql = """
			FROM TbCierreDiarioOficinaRecaudacion tcofr
			WHERE tcofr.tbOficinaRecaudacion.idCorrOficinaRecaudacion = :tbOficinaRecaudacion.idCorrOficinaRecaudacion
			ORDER BY tcofr.fecha DESC
			""";
        
        Query<TbCierreDiarioOficinaRecaudacion> criteria = s.createQuery(hql, TbCierreDiarioOficinaRecaudacion.class);
        criteria.setParameter("tbOficinaRecaudacion.idCorrOficinaRecaudacion", idCorrOficinaRecaudacion);
        criteria.setMaxResults(1);
        Object uniqueResult = criteria.uniqueResult();
        
        if (uniqueResult!= null) {
            TbCierreDiarioOficinaRecaudacion tbCierreDiarioOficinaRecaudacion = (TbCierreDiarioOficinaRecaudacion) uniqueResult;
            verlog.debug("tbCierreDiarioOficinaRecaudacion: "+ tbCierreDiarioOficinaRecaudacion.toString());
            existe = tbCierreDiarioOficinaRecaudacion.getFecha().after(dia);
        }
        
        return existe;
    }

    @Override
    public void registrarCierreOficinaDiario(Session s, TbCierreDiarioOficinaRecaudacion tbCierreDiarioOficinaRecaudacion, List<TbCierreCajero> listaTbCierresCajero, TbCierreOficinaAutorizado tbCierreOficinaAutorizado) {
        try {
            s.persist(tbCierreDiarioOficinaRecaudacion);
            s.flush();
            Long idCorrCierreOficinaRecaudacion = tbCierreDiarioOficinaRecaudacion.getIdCorrCierreOficinaRecaudacion();
            for (TbCierreCajero tbCierreCajero : listaTbCierresCajero) {                
                tbCierreCajero.setIdCorrCierreOficinaRecaudacion(BigInteger.valueOf(idCorrCierreOficinaRecaudacion));
                s.merge(tbCierreCajero);
                s.flush();
            }
            if (tbCierreOficinaAutorizado != null) {
                tbCierreOficinaAutorizado.setFlagPendiente(false);
                tbCierreOficinaAutorizado.setFechaCierre(tbCierreDiarioOficinaRecaudacion.getFechaProceso());
                s.merge(tbCierreOficinaAutorizado);
                s.flush();
            }
        } catch (HibernateException he) {
            verlog.warn("AbstractFacade-------->" + he.getMessage(),he);
            throw he;
        }
    }
    
    @Override
    public TbCierreDiarioOficinaRecaudacion buscarUltimoCierreOficina(Session s, long idCorrOficina) throws Exception {
        
    	String hql = """
			FROM TbCierreDiarioOficinaRecaudacion tcofr
			WHERE tcofr.tbOficinaRecaudacion.idCorrOficinaRecaudacion = :tbOficinaRecaudacion.idCorrOficinaRecaudacion
			ORDER BY tcofr.idCorrCierreOficinaRecaudacion DESC
			""";
    	
    	return (TbCierreDiarioOficinaRecaudacion)s.createQuery(hql, TbCierreDiarioOficinaRecaudacion.class)
    		.setParameter("tbOficinaRecaudacion.idCorrOficinaRecaudacion", idCorrOficina)
            .setMaxResults(1)
            .uniqueResult();
    }
}
