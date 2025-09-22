package comercial.dao.entity;

import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class AbstractFacade<T> {

  static Logger verlog = LoggerFactory.getLogger(AbstractFacade.class);

  private final Class<T> entityClass;

  public AbstractFacade(Class<T> entityClass) {
    this.entityClass = entityClass;
  }

  public void create(Session s, T entity) throws HibernateException {
    Transaction tx = null;
    try {
      tx = s.beginTransaction();
      s.persist(entity);
      tx.commit();
    } catch (HibernateException he) {
      verlog.warn("AbstractFacade.create --> {}", he.getMessage());
      if (tx != null) {
        tx.rollback();
      }
      throw he;
    }
  }

    public void edit(Session session, T entity) throws HibernateException {
        Transaction tx = null;
        boolean nuevaTransaccion = false;
        try {
            if (session.getTransaction() == null || !session.getTransaction().isActive()) {
                tx = session.beginTransaction();
                nuevaTransaccion = true;
            } else {
                tx = session.getTransaction();
            }
            session.merge(entity);
            if (nuevaTransaccion) {
                tx.commit();
            }
        } catch (HibernateException he) {
            verlog.warn("AbstractFacade.edit --> {}", he.getMessage());
            if (tx != null && nuevaTransaccion) {
                tx.rollback(); // solo si tú la iniciaste
            }
            throw he;
        }
    }

  public void remove(Session session, T entity) throws HibernateException {
    Transaction tx = null;
    try {
      tx = session.beginTransaction();
      session.remove(entity);
      tx.commit();
    } catch (HibernateException he) {
      verlog.warn("AbstractFacade.remove --> {}", he.getMessage());
      if (tx != null) tx.rollback();
      throw he;
    }
  }

  public T find(Session session, Object id) throws HibernateException {
    try {
      return session.get(entityClass, id);
    } catch (HibernateException he) {
      verlog.warn("AbstractFacade.find --> {}", he.getMessage());
      throw he;
    }
  }

  public List<T> findAll(Session session) throws HibernateException {
    try {
      String hql = "from " + entityClass.getSimpleName();
      Query<T> query = session.createQuery(hql, entityClass);
      return query.list();
    } catch (HibernateException he) {
      verlog.warn("AbstractFacade.findAll --> {}", he.getMessage());
      throw he;
    }
  }

  public List<T> findRange(Session session, int[] range) throws HibernateException {
    try {
      String hql = "from " + entityClass.getSimpleName();
      Query<T> query = session.createQuery(hql, entityClass);
      query.setFirstResult(range[0]);
      query.setMaxResults(range[1] - range[0]);
      return query.list();
    } catch (HibernateException he) {
      verlog.warn("AbstractFacade.findRange --> {}", he.getMessage());
      throw he;
    }
  }

  public int count(Session session) throws HibernateException {
    try {
      String hql = "select count(*) from " + entityClass.getSimpleName();
      Query<Long> query = session.createQuery(hql, Long.class);
      return query.getSingleResult().intValue();
    } catch (HibernateException he) {
      verlog.warn("AbstractFacade.count --> {}", he.getMessage());
      throw he;
    }
  }
}
