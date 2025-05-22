/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package analisisconsumos.dao.modelo;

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
public abstract class AbstractFacade<T>  {

    private static Logger verlog = LoggerFactory.getLogger(AbstractFacade.class);
    
    private Class<T> entityClass;

    public AbstractFacade(Class<T> entityClass) {
        this.entityClass = entityClass;
    }
    
    public void create(Session s,T entity) {
       Transaction tx = null;
        try{
            tx = s.beginTransaction();
            tx.begin();
            s.persist(entity);
            tx.commit();
        } catch (Exception e) {            
            throw new HibernateException("persister.customer.save.failed", e);
        }
    }

    public void edit(Session s,T entity) {
        Transaction tx = null;
        try {
            tx=s.beginTransaction();
            s.update(entity);
            tx.commit();
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
        }        
    }

    public void remove(Session s,T entity) {
        Transaction tx = null;
        try {
            tx=s.beginTransaction();
            s.delete(entity);
            tx.commit();
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
        }
    }

    public T find(Session s,Object id) {
        T obj = null;
        try {
            obj = (T) s.get(entityClass, (Serializable) id);
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
        }                
        return obj;
    }

    public List<T> findAll(Session s) {
        List<T> lista = null; 
        try {
            Criteria cq = s.createCriteria(entityClass);
            lista = cq.list();
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
        }        
        return lista;
    }

    public List<T> findRange(int[] range) {
        return null;
    }

    public int count(Session s) {
        int num = 0;
        try {
            num = ((Long) s.createQuery("select count(*) from " + entityClass.getSimpleName()).iterate().next()).intValue();
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
        }        
        return num;
    }
}
