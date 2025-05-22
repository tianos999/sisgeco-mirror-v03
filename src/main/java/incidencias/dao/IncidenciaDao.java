/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package incidencias.dao;

import comercial.entity.TbIncidencia;
import comercial.entity.TbSeguimientoIncidencia;
import helper.Fecha;
import java.util.Date;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.AliasToBeanResultTransformer;
import org.hibernate.type.StringType;
import org.hibernate.type.Type;
import pojo.Incidencia;
import pojo.mac_TableBeanBinding_Incidencia;

/**
 *
 * @author aandres
 */
public class IncidenciaDao implements IncidenciaDaoLocal {

    @Override
    public void registrarIncidencia(Session s, TbIncidencia tbIncidencia) {
        try {
            s.save(tbIncidencia);
            s.flush();
        } catch (RuntimeException e) {
            throw e;
        }
    }
    
    @Override
    public void derivarIncidencia(Session s, TbSeguimientoIncidencia tbSeguimientoIncidencia) {

        Transaction tx = s.beginTransaction();
        tx.begin();
        try {
            s.save(tbSeguimientoIncidencia);
            TbIncidencia tbIncidencia = tbSeguimientoIncidencia.getTbIncidencia();
            tbIncidencia.setNumSeguimientoUlt(tbSeguimientoIncidencia.getIdCorrSeguimientoIncidencias().intValue());
            tbIncidencia.setFechaSeguimientoUlt(tbSeguimientoIncidencia.getFechaSeguimiento());
            s.update(tbIncidencia);
            s.flush();
            tx.commit();

        } catch (RuntimeException e) {
            if (tx != null) tx.rollback();            
            throw e;
        }
    }

    @Override
    public void registrarAccionIncidencia(Session s, TbSeguimientoIncidencia tbSeguimientoIncidencia) {
        Transaction tx = s.beginTransaction();
        tx.begin();
        try {
            s.save(tbSeguimientoIncidencia);
            TbIncidencia tbIncidencia = tbSeguimientoIncidencia.getTbIncidencia();
//            if (!tbIncidencia.isFlagPendiente()) s.update(tbIncidencia);
            s.flush();
            tx.commit();
        } catch (RuntimeException e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
    }

    @Override
    public List<Incidencia> obtenerIncidenciasPorRangoFechas(Session s, Date fechaInicio, Date fechaFin) {
        Criteria filtro = s.createCriteria(TbIncidencia.class);
        filtro.add(Restrictions.ge("fecha", Fecha.obtenerInicioDia(fechaInicio)));
        filtro.add(Restrictions.le("fecha", Fecha.sumarDiasToFecha(fechaFin, 1)));

        filtro.setProjection(Projections.projectionList()
                .add(Projections.property("idCorrTbIncidencia"), "numIncidencia")
                .add(Projections.property("fecha"), "fecha")
                .add(Projections.property("idProvincia"), "idProvincia")
                .add(Projections.property("idDistrito"), "idDistrito")
                .add(Projections.property("descripcionIncidencia"), "desIncidencia")
                .add(Projections.property("flagPendiente"), "flagPendiente")
                .add(Projections.sqlProjection("({alias}.via || ' ' || (case when {alias}.numero is null then '' else {alias}.numero end) || ' ' || (case when {alias}.manzana is null then '' else 'MZ.' || {alias}.manzana end)"
                        + "|| (case when {alias}.lote is null then '' else 'LT.' || {alias}.lote end) || ' - ' || {alias}.zona) as direccion", new String[]{"direccion"}, new Type[]{new StringType()})));

        filtro.setResultTransformer(new AliasToBeanResultTransformer(Incidencia.class));
        return filtro.list();
    }
    
    @Override
    public List<mac_TableBeanBinding_Incidencia> buscarIncidencia(Session s, Integer idProvincia, Integer idDistrito, String idEstadoAtencion) {               
        List<mac_TableBeanBinding_Incidencia> listTbIncidencia = s.getNamedQuery("mac_TableBeanBinding_Incidencia.getIncidencia").setInteger(0, idProvincia).setInteger(1, idDistrito).setString(2, idEstadoAtencion).list();
        return listTbIncidencia;
    }
}
