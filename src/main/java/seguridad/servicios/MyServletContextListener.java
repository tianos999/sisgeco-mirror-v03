package seguridad.servicios;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import comercial.context.spring.ContextoAplicacion;
import comercial.entity.TbTareaProgramadaSistema;
import comercial.entity.TbTest;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import helper.Fecha;
import java.util.Calendar;
import java.util.Date;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import org.hibernate.Session;
import org.slf4j.LoggerFactory;
import reclamos.business.ProblemasBusiness;
import reclamos.business.ReclamosBusiness;
import servicio.ServicioListas;

/**
 *
 * @author Roberto Carlos
 */
public class MyServletContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent contextEvent) {
        System.out.println("SE FINALIZAA RECLAMO");
         // finalizarProcesoReclamoAutomatico();
        System.out.println("SE FINALIZAA PROBLEMA");
         // finalizarProcesoProblemaAutomatico();
    }

   @Override
    public void contextDestroyed(ServletContextEvent contextEvent) {
        /* Do Shutdown stuff. */
    }

    public void finalizarProcesoReclamoAutomatico() {        
        try {                        
            Session s = Sesion.getSesionComercial();
            TbTest tbTest = (TbTest) s.createQuery("from TbTest as o where o.valor=? order by o.numero desc").setString(0,"MyServletContextListenerFinalizarProcesoReclamo").setMaxResults(1).uniqueResult();
            Sesion.cerrarSession(s);//TEST SERÁ NULO LA PRIMERA VEZ
            String fechaUltimoTestFormateada = tbTest == null ? null : Fecha.cambiarFormatoInmediato(tbTest.getFecha(), Fecha.DATE_FORMAT_DEFAULT);                
            String fechaActualFormateada = Fecha.cambiarFormatoInmediato(Calendar.getInstance().getTime(), Fecha.DATE_FORMAT_DEFAULT);
            if(fechaUltimoTestFormateada == null || !fechaUltimoTestFormateada.equals(fechaActualFormateada)){                
                registrarEjecucionServletContext("MyServletContextListenerFinalizarProcesoReclamo");
                if (!verificarEjecuacionTareaProgramada(Parametro.idTipoTareaProgramadaSistemaT_FINALIZAR_RECLAMO.getInt())) {                
                    //TbReclamoFacade tbReclamoFacade = (TbReclamoFacade) ContextoAplicacion.getApplicationContext().getBean("tbReclamoFacade");
                    //tbReclamoFacade.finalizarProcesoReclamoAutomatico(s);
                    ServicioListas servicioListas = (ServicioListas) ContextoAplicacion.getApplicationContext().getBean("myServicioListas");
                    servicioListas.cargaListasGlobales(); // SE DEBEN CARGAR LISTAS GLOBALES, NO FUNCIONA SI SOLO SE CARGA LA LISTA ZONALES
                    ReclamosBusiness reclamosBusiness = (ReclamosBusiness) ContextoAplicacion.getApplicationContext().getBean("reclamosBusiness");
                    String resultado = reclamosBusiness.finalizarProcesoReclamoAutomatico();
                    registrarTareaProgramada(Parametro.idTipoTareaProgramadaSistemaT_FINALIZAR_RECLAMO.getInt(), resultado);
                }
            }
        } catch (Exception ex) {
            System.out.println("ERROR: finalizarProcesoReclamoAutomatico() "  + ex.toString());
            LoggerFactory.getLogger(MyServletContextListener.class).error("MyServletContextListenerFinalizarProcesoReclamoAutomatico", ex);
        } finally {
            //Sesion.cerrarSession(s);
        }
    }
    
    public void registrarEjecucionServletContext(String valor) {
        Session s = Sesion.getSesionComercial();        
        TbTest tbTest = new TbTest();
        tbTest.setValor(valor);
        tbTest.setFecha(Calendar.getInstance().getTime());
        s.save(tbTest);
        Sesion.cerrarSession(s);
    }
    
    public boolean verificarEjecuacionTareaProgramada(Integer idTipoTareaProgramadaSistemaT) {
        Session s = Sesion.getSesionComercial();
        Date date = Calendar.getInstance().getTime();
        String fechaFormateada = Fecha.cambiarFormatoInmediato(date, Fecha.DATE_FORMAT_DEFAULT);                
        TbTareaProgramadaSistema tbTareaProgramadaSistema = (TbTareaProgramadaSistema) s.getNamedQuery("TbTareaProgramadaSistema.findByIdTipoTareaProgramadaSistemaTYFecha").setInteger("idTipoTareaProgramadaSistemaT", idTipoTareaProgramadaSistemaT).setString("fecha", fechaFormateada).setMaxResults(1).uniqueResult();        
        Sesion.cerrarSession(s);        
        return tbTareaProgramadaSistema != null;
    }
    
    public void registrarTareaProgramada(Integer idTipoTareaProgramadaSistemaT, String observacion) {
        Session s = Sesion.getSesionComercial();        
        TbTareaProgramadaSistema tbTareaProgramadaSistema = new TbTareaProgramadaSistema();
        tbTareaProgramadaSistema.setIdTipoTareaProgramadaSistemaT(idTipoTareaProgramadaSistemaT);
        tbTareaProgramadaSistema.setFecha(Calendar.getInstance().getTime());
        tbTareaProgramadaSistema.setObservacion(observacion);
        s.save(tbTareaProgramadaSistema);
        Sesion.cerrarSession(s);
        System.out.println("REGISTRO TAREA PROGRAMADA");
    }   
        
    public void finalizarProcesoProblemaAutomatico() {        
        try {            
            Session s = Sesion.getSesionComercial();
            TbTest tbTest = (TbTest) s.createQuery("from TbTest as o where o.valor=? order by o.numero desc").setString(0,"MyServletContextListenerFinalizarProcesoProblema").setMaxResults(1).uniqueResult();
            Sesion.cerrarSession(s);//TEST SERÁ NULO LA PRIMERA VEZ
            String fechaUltimoTestFormateada = tbTest == null ? null : Fecha.cambiarFormatoInmediato(tbTest.getFecha(), Fecha.DATE_FORMAT_DEFAULT);                
            String fechaActualFormateada = Fecha.cambiarFormatoInmediato(Calendar.getInstance().getTime(), Fecha.DATE_FORMAT_DEFAULT);                        
            if(fechaUltimoTestFormateada == null || !fechaUltimoTestFormateada.equals(fechaActualFormateada)){                
                registrarEjecucionServletContext("MyServletContextListenerFinalizarProcesoProblema");
                if (!verificarEjecuacionTareaProgramada(Parametro.idTipoTareaProgramadaSistemaT_FINALIZAR_PROBLEMA.getInt())) {                                    
                    ProblemasBusiness problemasBusiness = (ProblemasBusiness) ContextoAplicacion.getApplicationContext().getBean("problemasBusiness");
                    String resultado = problemasBusiness.finalizarProcesoProblemaAutomatico();                    
                    registrarTareaProgramada(Parametro.idTipoTareaProgramadaSistemaT_FINALIZAR_PROBLEMA.getInt(), resultado);
                }
            }
        } catch (Exception ex) {
            System.out.println("Exception: finalizarProcesoProblemaAutomatico() " + ex.toString());
            LoggerFactory.getLogger(MyServletContextListener.class).error("MyServletContextListenerFinalizarProcesoProblemaAutomatico", ex);
        } finally {
            //Sesion.cerrarSession(s);
        }
    }
}
