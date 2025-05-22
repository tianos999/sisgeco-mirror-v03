package sisgeco.seguridad.conf;

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

import org.hibernate.SessionFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hibernate Utility class with a convenient method to get Session Factory object.
 *
 * @author cristina
 */
public class HibernateUtil {

    private static  SessionFactory sessionFactory;
    private static ApplicationContext appContext;

    static{
        try {
         //   System.out.println("en hiber");
            // Create the SessionFactory from standard (hibernate.cfg.xml) 
            // config file.
//            sessionFactory = new AnnotationConfiguration().configure().buildSessionFactory();
            appContext = new ClassPathXmlApplicationContext("hibernate-conf.xml");
            sessionFactory = (SessionFactory) appContext.getBean("defaultSessionFactory");
        } catch (Throwable ex) {
            // Log the exception. 
            System.err.println("Initial SessionFactory creation failed." + ex);
            throw new ExceptionInInitializerError(ex);
        }
}
    

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
