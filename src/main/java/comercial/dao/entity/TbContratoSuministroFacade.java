/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbContratoSuministro;
import comercial.entity.TbContratoSuministroPendiente;
import comercial.entity.TbOficioRpta;
import comercial.entity.TbSuministro;
import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Expression;

/**
 *
 * @author USUARIO
 */
public class TbContratoSuministroFacade extends AbstractFacade<TbContratoSuministro> implements TbContratoSuministroFacadeLocal {

    public TbContratoSuministroFacade() {
        super(TbContratoSuministro.class);
    }

    @Override
    public boolean registrarContrato(Session s, TbContratoSuministroPendiente tbContratoSuministroPendiente, TbOficioRpta tbOficioRpta) throws Exception {
        boolean est = false;

        Transaction tx = null;
        try {
            tx = s.beginTransaction();
            tx.begin();
            s.persist(tbContratoSuministroPendiente);
            s.flush();
            tbOficioRpta.setIdCorrNumContratoPendiente(tbContratoSuministroPendiente.getIdCorrNumContratoPendiente());
            s.update(tbOficioRpta);
            s.flush();
            tx.commit();
            est = true;

        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
        
        return est;
    }

    @Override
    public List<TbContratoSuministro> buscarByNumSolicitud(Session s, Long numSolicitud) throws Exception {
        List<TbContratoSuministro> lista = null;
        try {

            lista = s.createQuery("from TbContratoSuministro as o where o.numSolicitud =?").setLong(0, numSolicitud).list();
        } catch (Exception e) {

            throw e;
        }
        return lista;
    }

    
    @Override
    public Long buscarInscripcionContrato(Session s, Long numSolicitud) throws Exception {
        Long numInscripcion = null;

        try {
            Query query = s.createSQLQuery("select num_inscripcion from tb_contrato_suministro where num_solicitud=? limit 1").setParameter(0, numSolicitud);
            if (query.uniqueResult() != null) {
                numInscripcion = Long.parseLong(query.uniqueResult().toString());
            }
        } catch (Exception e) {
            throw e;
        }
        
        return numInscripcion;

    }

    @Override
    public TbContratoSuministro buscarContratoPorNumInscrip(Session s, Long numSuministro) throws Exception {
        TbContratoSuministro tbContratoSuministro = null;
        TbSuministro tbSuministro = (TbSuministro) s.createCriteria(TbSuministro.class).add(Expression.eq("numInscripcion", numSuministro)).uniqueResult();
        tbContratoSuministro = tbSuministro.getTbContratoSuministro();
        return tbContratoSuministro;
    }
}
