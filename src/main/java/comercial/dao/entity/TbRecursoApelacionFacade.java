/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbOficioRemisionExpedienteASunass;
import comercial.entity.TbReclamo;
import comercial.entity.TbReclamosResolucionesExtemporaneas;
import comercial.entity.TbRecursoApelacion;
import comercial.entity.TbRecursoApelacionPruebas;
import comercial.entity.TbRecursoApelacionSolicitante;
import comercial.entity.TbSeguimientoRecursoApelacion;
import comercial.helper.Parametro;
import helper.Ses;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import seguridad.servicios.ServicioUsuario;

/**
 *
 * @author pablojesus
 */
@Repository
public class TbRecursoApelacionFacade extends AbstractFacade<TbRecursoApelacion> implements TbRecursoApelacionFacadeLocal {

    
@Autowired
    private ServicioUsuario servicioUsuario;

    public TbRecursoApelacionFacade() {
        super(TbRecursoApelacion.class);
    }

    @Override
    public void registrarRecursoApelacion(Session s, TbRecursoApelacion tbRecursoApelacion, TbRecursoApelacionSolicitante TbRecursoApelacionSolicitante, List<TbRecursoApelacionPruebas> listaTbRecursoApelacionPruebas, TbReclamosResolucionesExtemporaneas tbReclamosResolucionesExtemporaneas,TbOficioRemisionExpedienteASunass tbOficioRemisionExpedienteASunass, TbReclamo tbReclamo) {
        try {
            s.saveOrUpdate(tbReclamo);
            s.flush();
            s.persist(tbRecursoApelacion);
            s.flush();
            TbRecursoApelacionSolicitante.setIdCorrRecursoApelacion(tbRecursoApelacion.getIdCorrRecursoApelacion());
            TbRecursoApelacionSolicitante.setTbRecursoApelacion(tbRecursoApelacion);
            s.persist(TbRecursoApelacionSolicitante);
            s.flush();
            for (TbRecursoApelacionPruebas TbRecursoApelacionPruebas : listaTbRecursoApelacionPruebas) {
                TbRecursoApelacionPruebas.setTbRecursoApelacion(tbRecursoApelacion);
                s.persist(TbRecursoApelacionPruebas);
                s.flush();
            }            
            if(tbRecursoApelacion.getFlagEsExtemporaneo()){//Si es null -> esExtemporanea
                tbReclamosResolucionesExtemporaneas.setIdCorrTbReclamosResolucionesExtemporaneas(tbRecursoApelacion.getIdCorrRecursoApelacion());
                tbReclamosResolucionesExtemporaneas.setTbRecursoApelacion(tbRecursoApelacion);
                s.persist(tbReclamosResolucionesExtemporaneas);
                s.flush();
            }
            s.persist(tbOficioRemisionExpedienteASunass);
            derivarApelacionDespuesDeRegistrar(s, tbRecursoApelacion);            
            registrarComportamientoComercialApelacion(s, tbRecursoApelacion);
        } catch (RuntimeException e) {
            verlog.warn("registrarRecurso de Apelacion,-------->" + e.getMessage());
            throw e;
        }
    }
    
    private void registrarComportamientoComercialApelacion(Session s,TbRecursoApelacion tbRecursoApelacion){
        // REGISTRANDO COMPORTAMIENTO COMERCIAL
        if(tbRecursoApelacion.getNumInscripcion() != null) {
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion("REGISTRO DE RECURSO DE APELACION DE RECLAMO Nro "+tbRecursoApelacion.getTbReclamo().getIdCorrReclamo()+" POR USUARIO "+ servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(tbRecursoApelacion.getFechaRecursoApelacion());
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_RECURSO_APELACION.getVal());
            comportamientoComercial.setNumAnexo("" + tbRecursoApelacion.getIdCorrRecursoApelacion());
            comportamientoComercial.setTbSuministro(tbRecursoApelacion.getTbReclamo().getTbSuministro());            
            s.persist(comportamientoComercial);
        }
    }
    
    private void derivarApelacionDespuesDeRegistrar(Session s, TbRecursoApelacion tbRecursoApelacion) {
        TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacion = new TbSeguimientoRecursoApelacion();
        tbSeguimientoRecursoApelacion.setTbRecursoApelacion(tbRecursoApelacion);
        tbSeguimientoRecursoApelacion.setFechaTareaRealizada(tbRecursoApelacion.getFechaRecursoApelacion());
        tbSeguimientoRecursoApelacion.setIdAreaActualT(Parametro.IdArea_COMERCIALIZACION.getVal());
        tbSeguimientoRecursoApelacion.setTareaAreaActual("REGISTRO DE RECURSO DE APELACION Nro "+tbRecursoApelacion.getIdCorrRecursoApelacion());
        tbSeguimientoRecursoApelacion.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
        tbSeguimientoRecursoApelacion.setTareaAreaSiguiente("EVALUAR RECURSO DE APELACION");
        tbSeguimientoRecursoApelacion.setFechaSeguimiento(tbRecursoApelacion.getFechaRecursoApelacion());
        tbSeguimientoRecursoApelacion.setIdUsuario(tbRecursoApelacion.getDniUsuario());
        s.persist(tbSeguimientoRecursoApelacion);
        s.flush();

        tbRecursoApelacion.setNumSeguimientoUlt(tbSeguimientoRecursoApelacion.getIdCorrSeguimientoRecursoApelacion().intValue());
        tbRecursoApelacion.setFechaSeguimientoUlt(tbSeguimientoRecursoApelacion.getFechaSeguimiento());
        s.merge(tbSeguimientoRecursoApelacion);
        s.flush();
    }

    @Override
    public void derivarRecursoApelacion(Session s, TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacion) {
        Transaction tx = Ses.beginTransaction(s);
        try {
            s.persist(tbSeguimientoRecursoApelacion);
            TbRecursoApelacion tbRecursoApelacion = tbSeguimientoRecursoApelacion.getTbRecursoApelacion();
            tbRecursoApelacion.setNumSeguimientoUlt(tbSeguimientoRecursoApelacion.getIdCorrSeguimientoRecursoApelacion().intValue());
            tbRecursoApelacion.setFechaSeguimientoUlt(tbSeguimientoRecursoApelacion.getFechaSeguimiento());
            s.merge(tbRecursoApelacion);
            s.flush();
            tx.commit();
        } catch (HibernateException e) {
            verlog.warn("ReclamoDao --->" + e.getMessage());
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            if (s != null && s.isOpen()) s.close();            
        }
    }
}
