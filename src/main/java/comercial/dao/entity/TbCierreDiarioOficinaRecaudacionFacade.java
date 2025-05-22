/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCierreCajero;
import comercial.entity.TbCierreDiarioOficinaRecaudacion;
import comercial.entity.TbCierreOficinaAutorizado;
import helper.Fecha;
import java.math.BigInteger;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author pablojesus
 */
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
        Criteria criteria = s.createCriteria(TbCierreDiarioOficinaRecaudacion.class);
        criteria.add(Expression.eq("tbOficinaRecaudacion.idCorrOficinaRecaudacion", idCorrOficinaRecaudacion));
        criteria.add(Expression.between("fecha", fi.getTime(), ff.getTime()));
        lista = criteria.list();
        return lista;
    }
    
    @Override
    public TbCierreDiarioOficinaRecaudacion buscarTbCierrePorOficinaFecha(Session s, long idCorrOficinaRecaudacion, Date dia) throws RuntimeException {
        TbCierreDiarioOficinaRecaudacion tb;
        Fecha f = new Fecha(dia);
        Calendar fi = f.getCalendar();
        Criteria criteria = s.createCriteria(TbCierreDiarioOficinaRecaudacion.class);
        criteria.add(Expression.eq("tbOficinaRecaudacion.idCorrOficinaRecaudacion", idCorrOficinaRecaudacion));
        criteria.add(Expression.eq("fecha", fi.getTime()));
      
        tb = (TbCierreDiarioOficinaRecaudacion) criteria.uniqueResult();
        return tb;
    }

    @Override   
    public boolean existeCierreDespuesDeFecha(Session s, long idCorrOficinaRecaudacion, Date dia) throws RuntimeException {        
        boolean existe = false;
        Criteria criteria = s.createCriteria(TbCierreDiarioOficinaRecaudacion.class);
        criteria.add(Expression.eq("tbOficinaRecaudacion.idCorrOficinaRecaudacion", idCorrOficinaRecaudacion));
        criteria.addOrder(Order.desc("fecha"));
        criteria.setMaxResults(1);
        Object uniqueResult = criteria.uniqueResult();
        if(uniqueResult!= null){
            TbCierreDiarioOficinaRecaudacion tbCierreDiarioOficinaRecaudacion = (TbCierreDiarioOficinaRecaudacion) uniqueResult;
            verlog.debug("tbCierreDiarioOficinaRecaudacion: "+ tbCierreDiarioOficinaRecaudacion.toString());
            existe = tbCierreDiarioOficinaRecaudacion.getFecha().after(dia);
        }
        return existe;
    }

    @Override
    public void registrarCierreOficinaDiario(Session s, TbCierreDiarioOficinaRecaudacion tbCierreDiarioOficinaRecaudacion, List<TbCierreCajero> listaTbCierresCajero, TbCierreOficinaAutorizado tbCierreOficinaAutorizado) {
//         Transaction tx = null;
        try {
//            tx = s.beginTransaction();
//            tx.begin();            
            //Date fechaProceso = Calendar.getInstance().getTime();            
            //tbCierreDiarioOficinaRecaudacion.setFechaProceso(fechaProceso);//seteado en BusinessBeanBindingRecaudacion
            s.persist(tbCierreDiarioOficinaRecaudacion);
            s.flush();
            Long idCorrCierreOficinaRecaudacion = tbCierreDiarioOficinaRecaudacion.getIdCorrCierreOficinaRecaudacion();
            for (TbCierreCajero tbCierreCajero : listaTbCierresCajero) {                
                tbCierreCajero.setIdCorrCierreOficinaRecaudacion(BigInteger.valueOf(idCorrCierreOficinaRecaudacion));
                s.update(tbCierreCajero);
                s.flush();
            }
            if (tbCierreOficinaAutorizado != null) {
                tbCierreOficinaAutorizado.setFlagPendiente(false);
                tbCierreOficinaAutorizado.setFechaCierre(tbCierreDiarioOficinaRecaudacion.getFechaProceso());
                s.update(tbCierreOficinaAutorizado);
                s.flush();
            }
//            tx.commit();
        } catch (HibernateException he) {
            verlog.warn("AbstractFacade-------->" + he.getMessage(),he);
//            if (tx != null) {
//                tx.rollback();
//            }
            throw he;
        }
    }
    
    @Override
    public TbCierreDiarioOficinaRecaudacion buscarUltimoCierreOficina(Session s, long idCorrOficina) throws Exception {
        return (TbCierreDiarioOficinaRecaudacion)s.createCriteria(TbCierreDiarioOficinaRecaudacion.class)
                .add(Restrictions.eq("tbOficinaRecaudacion.idCorrOficinaRecaudacion", idCorrOficina)).addOrder(Order.desc("idCorrCierreOficinaRecaudacion"))
                .setMaxResults(1).uniqueResult();
    }
}
