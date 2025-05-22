/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.io.Serializable;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author USUARIO
 */
public abstract class AbstractFacade<T> {

    private Class<T> entityClass;

    public AbstractFacade(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    public void create(Session s, T entity) throws HibernateException {
        Transaction tx = null;
        try {
            tx = s.beginTransaction();
            tx.begin();
            //TablaTemporal tablaTemporal = (TablaTemporal) s.getNamedQuery("TablaTemporal.CreaTablaTemp").setString(0, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba").setString(1, PropiedadesSistema.getIp()).setString(2, PropiedadesSistema.getHost()).uniqueResult();
            //String a=((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername();

            s.persist(entity);//getHibernateTemplate().persist(entity);
            tx.commit();
        } catch (HibernateException he) {
            verlog.warn("AbstractFacade-------->" + he.getMessage());
            if (tx != null) {
                tx.rollback();
            }
            throw he;
        }
    }

    public void edit(Session s, T entity) throws HibernateException {
        Transaction tx = null;
        try {
            tx = s.beginTransaction();
            tx.begin();
            //TablaTemporal tablaTemporal = (TablaTemporal) s.getNamedQuery("TablaTemporal.CreaTablaTemp").setString(0, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba").setString(1, PropiedadesSistema.getIp()).setString(2, PropiedadesSistema.getHost()).uniqueResult();
            s.update(entity);//getHibernateTemplate().update(entity);
            tx.commit();
        } catch (HibernateException he) {
            verlog.warn("AbstractFacade-------->" + he.getMessage());
            if (tx != null) {
                tx.rollback();
            }
            throw he;
        }
    }

    public void remove(Session s, T entity) throws HibernateException {
        Transaction tx = null;
        try {
            tx = s.beginTransaction();
            tx.begin();
            //TablaTemporal tablaTemporal = (TablaTemporal) s.getNamedQuery("TablaTemporal.CreaTablaTemp").setString(0, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba").setString(1, PropiedadesSistema.getIp()).setString(2, PropiedadesSistema.getHost()).uniqueResult();
            s.delete(entity);//getHibernateTemplate().delete(entity);
            tx.commit();
        } catch (HibernateException he) {
            verlog.warn("AbstractFacade-------->" + he.getMessage());
            if (tx != null) {
                tx.rollback();
            }
            throw he;
        }
    }

    public T find(Session s, Object id) throws RuntimeException {
        T obj = null;
        try {
            obj = (T) s.get(entityClass, (Serializable) id);
        } catch (RuntimeException re) {
            verlog.warn("AbstractFacade-------->" + re.getMessage());
            throw re;
        }
        return obj;
    }

    public List<T> findAll(Session s) throws HibernateException {
        List<T> lista = null;
        try {
            Criteria cq = s.createCriteria(entityClass);
            lista = cq.list();
        } catch (HibernateException he) {
            verlog.warn("AbstractFacade-------->" + he.getMessage());
            throw he;
        }
        return lista;
    }

    public List<T> findRange(int[] range) {
        return null;
    }

    public int count(Session s) throws HibernateException {
        int num = -1;
        try {
            num = ((Long) s.createQuery("select count(*) from " + entityClass.getSimpleName()).iterate().next()).intValue();
        } catch (HibernateException he) {
            verlog.warn("AbstractFacade-------->" + he.getMessage());
            throw he;
        }
        return num;
    }
    static Logger verlog = LoggerFactory.getLogger(AbstractFacade.class);
}
