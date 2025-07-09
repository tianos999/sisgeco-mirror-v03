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
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author USUARIO
 */
@Repository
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
            s.merge(tbOficioRpta);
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

            lista = s.createQuery("from TbContratoSuministro as o where o.numSolicitud =?")
        		.setParameter(0, numSolicitud)
        		.list();
        } catch (Exception e) {

            throw e;
        }
        return lista;
    }

    
    @Override
    public Long buscarInscripcionContrato(Session s, Long numSolicitud) throws Exception {
        Long numInscripcion = null;

        try {
        	
        	String hql = """
        		SELECT o.numInscripcion 
        		FROM TbContratoSuministro o 
        		WHERE o.numSolicitud = ?0
        		LIMIT 1""";
        	
            Query query = s.createNativeQuery(hql)
        		.setParameter(0, numSolicitud);
            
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
        
        String hql = """
			FROM TbSuministro ts 
			WHERE ts.numInscripcion = :numInscripcion 
			""";
        
        TbSuministro tbSuministro = (TbSuministro) s.createQuery(hql, TbSuministro.class)
    		.setParameter("numInscripcion", numSuministro)
			.uniqueResult();
    		
        tbContratoSuministro = tbSuministro.getTbContratoSuministro();
        return tbContratoSuministro;
    }

	@Override
	public List<TbContratoSuministro> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
