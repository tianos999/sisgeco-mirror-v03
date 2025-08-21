package sisgeco.seguridad.conf;

import org.hibernate.SessionFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hibernate Utility class with a convenient method to get Session Factory object.
 *
 * @author cristina
 */
public class HibernateUtil {

  private static SessionFactory sessionFactory;
  private static ApplicationContext appContext;

  static {
    try {
      appContext = new ClassPathXmlApplicationContext("hibernate-conf.xml");
      sessionFactory = (SessionFactory) appContext.getBean("defaultSessionFactory");
    } catch (Throwable ex) {
      System.err.println("Initial SessionFactory creation failed." + ex);
      throw new ExceptionInInitializerError(ex);
    }
  }


  public static SessionFactory getSessionFactory() {
    return sessionFactory;
  }
}
