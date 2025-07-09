package helper;

import org.hibernate.Session;

public class HibernateUtil {

  public static <T> T persistOrMerge(Session session, T entity) {
    if (session.contains(entity)) {
      return session.merge(entity);
    } else {
      session.persist(entity);
      return entity;
    }
  }
}
