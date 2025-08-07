/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.dao.entity;

import java.io.Serializable;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
/**
 *
 * @author USUARIO
 */
@Component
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
            //TablaTemporal tablaTemporal = (TablaTemporal) s.createNamedQuery("TablaTemporal.CreaTablaTemp").setString(0, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba").setString(1, PropiedadesSistema.getIp()).setString(2, PropiedadesSistema.getHost()).uniqueResult();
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
            //TablaTemporal tablaTemporal = (TablaTemporal) s.createNamedQuery("TablaTemporal.CreaTablaTemp").setString(0, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba").setString(1, PropiedadesSistema.getIp()).setString(2, PropiedadesSistema.getHost()).uniqueResult();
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
            //TablaTemporal tablaTemporal = (TablaTemporal) s.createNamedQuery("TablaTemporal.CreaTablaTemp").setString(0, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba").setString(1, PropiedadesSistema.getIp()).setString(2, PropiedadesSistema.getHost()).uniqueResult();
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

    public List<T> findAll(Session session) throws HibernateException {
        List<T> lista = null;
        try {
            CriteriaBuilder builder = session.getCriteriaBuilder();
            CriteriaQuery<T> query = builder.createQuery(entityClass);
            Root<T> root = query.from(entityClass);
            query.select(root);

            lista = session.createQuery(query).getResultList();
        } catch (HibernateException he) {
            verlog.warn("AbstractFacade-------->" + he.getMessage());
            throw he;
        }
        return lista;
    }

    public List<T> findRange(int[] range) {
        return null;
    }

    public int count(Session session) throws HibernateException {
        int num = -1;
        try {
            num = session.createQuery(
                    "select count(e) from " + entityClass.getSimpleName() + " e", Integer.class)
                .getSingleResult();
        } catch (HibernateException he) {
            verlog.warn("AbstractFacade-------->" + he.getMessage());
            throw he;
        }
        return num;
    }
    
    static Logger verlog = LoggerFactory.getLogger(AbstractFacade.class);
}
