/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package servicio;

import facturacion.delegate.DelegateFacturacion;
import medicion.delegate.DelegateMedicion;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.task.TaskExecutor;

/**
 *
 * @author luico
 */
public class ProcesosComerciales {

    private TaskExecutor executor;
    private DelegateFacturacion delegateFacturacion;
    private DelegateMedicion delegateMedicion;

    public TaskExecutor getExecutor() {
        return executor;
    }

    public void setExecutor(TaskExecutor executor) {
        this.executor = executor;
    }

    public DelegateFacturacion getDelegateFacturacion() {
        return delegateFacturacion;
    }

    public void setDelegateFacturacion(DelegateFacturacion delegateFacturacion) {
        this.delegateFacturacion = delegateFacturacion;
    }

    public DelegateMedicion getDelegateMedicion() {
        return delegateMedicion;
    }

    public void setDelegateMedicion(DelegateMedicion delegateMedicion) {
        this.delegateMedicion = delegateMedicion;
    }

    public String tarea_generarPreFacturacion(final int anio, final int mes, final int id_provincia, final int id_distrito, final int id_ciclo, final String usuario_responsable) {
        String salida = "";
        executor.execute(
                new Runnable() {

                    @Override
                    public void run() {
                        try {
                            String a = delegateFacturacion.generarPreFacturacion(anio, mes, id_provincia, id_distrito, id_ciclo, usuario_responsable);
                        } catch (Exception e) {
                            verlog.warn(e.toString(), e);
                        }
                    }
                });
        return salida;
    }

    public String tarea_generarFacturacion(final int anio, final int mes, final int id_provincia, final int id_distrito, final int id_ciclo, final String usuario_responsable,final boolean dismimuirDuracionVolPromedioAsignadoSuministros) {
        String salida = "";
        executor.execute(
                new Runnable() {

                    @Override
                    public void run() {
                        try {
                            String a = delegateFacturacion.generarFacturacion(anio, mes, id_provincia, id_distrito, id_ciclo, usuario_responsable,dismimuirDuracionVolPromedioAsignadoSuministros);
                        } catch (Exception e) {
                            verlog.warn(e.toString(), e);
                        }
                    }
                });
        return salida;
    }

    public String tarea_generarFacturacionDirecta(final int anio, final int mes, final int id_provincia, final int id_distrito, final int id_ciclo, final String usuario_responsable,final boolean dismimuirDuracionVolPromedioAsignadoSuministros) {
        String salida = "";
        executor.execute(
                new Runnable() {

                    @Override
                    public void run() {
                        try {
                            String a = delegateFacturacion.generarFacturacionDirecta(anio, mes, id_provincia, id_distrito, id_ciclo, usuario_responsable,dismimuirDuracionVolPromedioAsignadoSuministros);
                        } catch (Exception e) {
                            verlog.warn(e.toString(), e);
                        }
                    }
                });
        return salida;
    }

    public boolean tarea_generarConsumos(final int anio, final int mes, final int id_provincia, final int id_distrito, final int id_ciclo, final String usuario_responsable) {
        Boolean salida = true;
        executor.execute(
                new Runnable() {

                    @Override
                    public void run() {
                        try {
                            Boolean a = delegateMedicion.generacionConsumos(id_provincia, id_distrito, id_ciclo, anio, mes, usuario_responsable);
                        } catch (Exception e) {

                            verlog.warn(e.toString(), e);
                        }
                    }
                });
        return salida;
    }
    public boolean tarea_generarPreConsumosUsuariosConMedicion(final int anio, final int mes, final int id_provincia, final int id_distrito, final int id_ciclo, final String usuario_responsable) {
        Boolean salida = true;
        executor.execute(
                new Runnable() {

                    @Override
                    public void run() {
                        try {
                            Boolean a = delegateMedicion.generacionPreConsumosUsuariosConMedicion(id_provincia, id_distrito, id_ciclo, anio, mes, usuario_responsable);
                        } catch (Exception e) {

                            verlog.warn(e.toString(), e);
                        }
                    }
                });
        return salida;
    }
    
    public String tarea_generarSimulacionFacturacion(final int anio, final int mes, final int id_provincia, final int id_distrito) {
        String salida = "";
        executor.execute(
                new Runnable() {
                    @Override
                    public void run() {
                        try {
                            String a = delegateFacturacion.generarSimulacionFacturacion(anio, mes, id_provincia, id_distrito);
                        } catch (Exception e) {
                            verlog.warn(e.toString(), e);
                        }
                    }
                });
        return salida;
    }
    private static Logger verlog = LoggerFactory.getLogger(ProcesosComerciales.class);
}
