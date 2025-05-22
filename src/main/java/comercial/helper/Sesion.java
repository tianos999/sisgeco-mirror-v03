/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.helper;

import static comercial.helper.Parametro.idTipoSession_SESION_COMERCIAL;
import static comercial.helper.Parametro.idTipoSession_SESION_COMERCIAL_SERVICE;
import static comercial.helper.Parametro.idTipoSession_SESION_CONSULTAS_COMERCIAL;
import static comercial.helper.Parametro.idTipoSession_SESION_PROCESOS_COMERCIALES;
import static comercial.helper.Parametro.idTipoSession_SESION_REPORTES;
import static comercial.helper.Parametro.idTipoSession_SESION_SEGURIDAD;
import static comercial.helper.Parametro.idTipoSession_SESION_SISGECO_SEGURIDAD;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 *
 * @author luico
 */
public class Sesion {

    private static ApplicationContext appContext;
    private static SessionFactory sesionComercial = null;
    private static SessionFactory sesionSeguridad = null;
    private static SessionFactory sesionReportes = null;
    private static SessionFactory sesionProcesosComerciales = null;
    private static SessionFactory sesionConsultasComercial = null;
    private static SessionFactory sessionFactorySisgecoSeguridad = null;
    private static SessionFactory sesionComercialService = null;
    public static void cargarSessionFactory() {
//        appContext = new ClassPathXmlApplicationContext("hibernate-conf.xml");
//        sesionComercial = (SessionFactory) appContext.getBean("defaultSessionFactory");
//        sesionSeguridad = (SessionFactory) appContext.getBean("defaultSessionFactorySeguridad");
//        sesionReportes = (SessionFactory) appContext.getBean("SessionFactoryReportes");
    }

    public Sesion() {
        appContext = new ClassPathXmlApplicationContext("hibernate-conf.xml");
        sesionComercial = (SessionFactory) appContext.getBean("defaultSessionFactory");
//        sesionSeguridad = (SessionFactory) appContext.getBean("defaultSessionFactorySeguridad");
        sesionReportes = (SessionFactory) appContext.getBean("SessionFactoryReportes");
        sesionProcesosComerciales = (SessionFactory) appContext.getBean("SessionFactoryProcesosComerciales");
        sesionConsultasComercial = (SessionFactory) appContext.getBean("defaultSessionConsultasFactory");
        sessionFactorySisgecoSeguridad = (SessionFactory) appContext.getBean("SessionFactorySisgecoSeguridad");
        sesionComercialService = (SessionFactory) appContext.getBean("defaultSessionService");
    }

    public static Session getSesionComercial() {
        return sesionComercial.openSession();
    }

    public static Session getSesionSeguridad() {
        return sesionSeguridad.openSession();
    }

    public static Session getSesionReporte() {
        return sesionReportes.openSession();
    }

    public static Session getSesionProcesosComerciales() {
        return sesionProcesosComerciales.openSession();
    }

    public static Session getSesionConsultasComercial() {
        return sesionConsultasComercial.openSession();
    }
    
    public static Session getSesionSisgecoSeguridad() {
        return sessionFactorySisgecoSeguridad.openSession();
    }
    
    public static Session getSesionComercialService() {
        return sesionComercialService.openSession();
    }
    
    public static Session getSesionPorIdSTipoSession(Parametro idTipoSession) {
        switch (idTipoSession) {
            case idTipoSession_SESION_COMERCIAL: System.out.println("idTipoSession_SESION_COMERCIAL"); return sesionComercial.openSession();
            case idTipoSession_SESION_SEGURIDAD: System.out.println("idTipoSession_SESION_SEGURIDAD"); return sesionSeguridad.openSession();                 
            case idTipoSession_SESION_REPORTES: System.out.println("idTipoSession_SESION_REPORTES"); return sesionReportes.openSession();                 
            case idTipoSession_SESION_PROCESOS_COMERCIALES: System.out.println("idTipoSession_SESION_PROCESOS_COMERCIALES"); return sesionProcesosComerciales.openSession();                 
            case idTipoSession_SESION_CONSULTAS_COMERCIAL: System.out.println("idTipoSession_SESION_CONSULTAS_COMERCIAL"); return sesionConsultasComercial.openSession();                 
            case idTipoSession_SESION_SISGECO_SEGURIDAD: System.out.println("idTipoSession_SESION_SISGECO_SEGURIDAD"); return sessionFactorySisgecoSeguridad.openSession();                 
            case idTipoSession_SESION_COMERCIAL_SERVICE: System.out.println("idTipoSession_SESION_COMERCIAL_SERVICE"); return sesionComercialService.openSession();                 
            default: return sesionComercial.openSession();          
        }
    }
    
    public static void cerrarSession(Session s) {
        if (s != null && s.isOpen()) {
            try{
                s.close();
            }catch(Exception e){
                try{
                    s.disconnect();
                }catch(Exception e2){
                    
                }
            }
        }
    }
}
