/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCierreCajero;
import comercial.entity.TbCierreCajeroAutorizado;
import comercial.entity.TbRecaudacionDiaria;
import comercial.entity.TbRecaudador;
import comercial.entity.TbRecaudadorPK;
import exceptions.ExceptionComercial;
import helper.Fecha;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.FetchMode;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author pablojesus
 */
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
        //PARA CONTEMPLAR CASO EN QUE RECAUDADOR PUEDE COBRAR EN MAS DE UNA OFICINA POR DÍA
        Long idCorrOficinaRecaudacion = (Long) (s.createQuery("select r.tbRecaudadorPK.idCorrOficinaRecaudacion from TbRecaudador r where r.tbRecaudadorPK.dniRecaudador = ?").setString(0, dniRecaudador).uniqueResult());
//        System.out.println("idCorrOficinaRecaudacion : " + idCorrOficinaRecaudacion);        
        Criteria criteriaCierreCajero = s.createCriteria(TbCierreCajero.class);
        criteriaCierreCajero.add(Expression.eq("dniRecaudador", dniRecaudador));        
        criteriaCierreCajero.add(Expression.between("fecha", fi.getTime(), ff.getTime()));        
        criteriaCierreCajero.add(Restrictions.eq("idCorrOficinaRecaudacion", idCorrOficinaRecaudacion));
        List<TbCierreCajero> lista = criteriaCierreCajero.list();
        if (lista != null && !lista.isEmpty()) {
            if (lista.size() > 1) {
                throw new ExceptionComercial("EXISTE MAS DE UN CIERRE DE CAJA DIARIO PARA EL RECAUDADOR: " + dniRecaudador + ", EN LA FECHA: " + (new Fecha(dia)).getFecha());
            }
            tbCierreCajero = lista.get(0);
        }
        return tbCierreCajero;
    }

    @Override
    public void registrarCierreCajeroDiario(Session s, TbCierreCajero tbCierreCajero, List<TbRecaudacionDiaria> lista, TbCierreCajeroAutorizado tbCierreCajeroAutorizado) throws RuntimeException {
        Transaction tx = null;
        try {
            tx = s.beginTransaction();
            tx.begin();
            //Date dateProceso = Calendar.getInstance().getTime();
            //tbCierreCajero.setFechaProceso(dateProceso);//seteado en BusinessBeanBindingRecaudacion
            s.persist(tbCierreCajero);
            s.flush();
            for (TbRecaudacionDiaria tbRecaudacionDiaria : lista) {
                if (!tbRecaudacionDiaria.isFlagSaneamiento()) {
                    tbRecaudacionDiaria.setTbCierreCajero(tbCierreCajero);
                    s.update(tbRecaudacionDiaria);
                    s.flush();
                }

            }
            if (tbCierreCajeroAutorizado != null) {
                tbCierreCajeroAutorizado.setFlagPendiente(false);
                tbCierreCajeroAutorizado.setFechaCierre(tbCierreCajero.getFechaProceso());
                s.update(tbCierreCajeroAutorizado);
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
        List<TbCierreCajero> lista;
        Fecha f = new Fecha(dia);
        Calendar fi = f.getCalendar();
        fi.add(Calendar.DATE, -1);
        Calendar ff = f.getCalendar();
        ff.add(Calendar.DATE, 1);
        Criteria criteria = s.createCriteria(TbCierreCajero.class);
        criteria.add(Expression.between("fecha", fi.getTime(), ff.getTime()));
        lista = criteria.list();
        return lista;
    }

    @Override
    public List<TbCierreCajero> buscarPorOficinaFecha(Session s, long idCorrOficinaRecaudacion, Date dia) {
        List<TbCierreCajero> lista;
        Fecha f = new Fecha(dia);
        Calendar fi = f.getCalendar();
        fi.add(Calendar.DATE, -1);
        Calendar ff = f.getCalendar();
        ff.add(Calendar.DATE, 1);
        Criteria criteria = s.createCriteria(TbCierreCajero.class);
        criteria.add(Expression.eq("idCorrOficinaRecaudacion", idCorrOficinaRecaudacion));
        criteria.add(Expression.between("fecha", fi.getTime(), ff.getTime()));
        lista = criteria.list();
        return lista;
    }
}
