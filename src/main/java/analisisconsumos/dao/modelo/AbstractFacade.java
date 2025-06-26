package analisisconsumos.dao.modelo;

import java.io.Serializable;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class AbstractFacade<T> {

  private static final Logger verlog = LoggerFactory.getLogger(AbstractFacade.class);

  private final Class<T> entityClass;

  public AbstractFacade(Class<T> entityClass) {
    this.entityClass = entityClass;
  }

  public void create(Session s, T entity) {
    Transaction tx = null;
    try {
      tx = s.beginTransaction();
      s.persist(entity);
      tx.commit();
    } catch (Exception e) {
        if (tx != null) {
            tx.rollback();
        }
      throw new HibernateException("Failed to persist entity", e);
    }
  }

  public void edit(Session s, T entity) {
    Transaction tx = null;
    try {
      tx = s.beginTransaction();
      s.merge(entity); // mejor que update, más robusto
      tx.commit();
    } catch (Exception e) {
        if (tx != null) {
            tx.rollback();
        }
      verlog.warn(e.toString(), e);
    }
  }

  public void remove(Session s, T entity) {
    Transaction tx = null;
    try {
      tx = s.beginTransaction();
      s.remove(entity);
      tx.commit();
    } catch (Exception e) {
        if (tx != null) {
            tx.rollback();
        }
      verlog.warn(e.toString(), e);
    }
  }

  public T find(Session s, Object id) {
    T obj = null;
    try {
      obj = s.get(entityClass, (Serializable) id);
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
    }
    return obj;
  }

  public List<T> findAll(Session s) {
    List<T> lista = null;
    try {
      Query<T> query = s.createQuery("FROM " + entityClass.getSimpleName(), entityClass);
      lista = query.getResultList();
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
    }
    return lista;
  }

  public int count(Session s) {
    int num = 0;
    try {
      Query<Long> query = s.createQuery("SELECT COUNT(*) FROM " + entityClass.getSimpleName(),
          Long.class);
      num = query.getSingleResult().intValue();
    } catch (Exception e) {
      verlog.warn(e.toString(), e);
    }
    return num;
  }
}
