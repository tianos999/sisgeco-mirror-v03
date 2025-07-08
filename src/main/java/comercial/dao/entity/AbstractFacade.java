/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.io.Serializable;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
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
            s.persist(entity);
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
            s.merge(entity);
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
            s.remove(entity);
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
            
        	String hql = "FROM " + entityClass.getSimpleName();
			hql += " WHERE flagVigente = :flagVigente ORDER BY id";
			Query<T> cq = s.createQuery(hql, entityClass);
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
        	
        	String hql = "SELECT COUNT(*) FROM " + entityClass.getSimpleName();
            
        	// TODO JAFETH
        	/*
        	num = ((Long) s.createQuery("select count(*) from " + entityClass.getSimpleName())
        			.iterate().next())
        			.intValue();
			*/    			
        } catch (HibernateException he) {
            verlog.warn("AbstractFacade-------->" + he.getMessage());
            throw he;
        }
        return num;
    }
    static Logger verlog = LoggerFactory.getLogger(AbstractFacade.class);
}
