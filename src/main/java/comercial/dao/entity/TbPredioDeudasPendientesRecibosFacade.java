/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbPredioDeudasPendientesRecibos;
import exceptions.ExceptionRecaudacion;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author test
 */
@Repository
public class TbPredioDeudasPendientesRecibosFacade extends AbstractFacade<TbPredioDeudasPendientesRecibos> implements TbPredioDeudasPendientesRecibosFacadeLocal {

    public TbPredioDeudasPendientesRecibosFacade() {
        super(TbPredioDeudasPendientesRecibos.class);
    }

    @Override
    public TbPredioDeudasPendientesRecibos getPredioDeudasPendientesRecibosXIdCorrRecFac(Session s, Long idCorrRecfac) throws RuntimeException {
        TbPredioDeudasPendientesRecibos tbPredioDeudasPendientesRecibos = null;
        try {
        	
            String hql = """
    			FROM TbPozo p 
    			WHERE p.idProvincia = :idProvincia 
    			AND p.idDistrito = :idDistrito 
    			AND p.habilitado = true""";
        	
            tbPredioDeudasPendientesRecibos = (TbPredioDeudasPendientesRecibos) s.createQuery(hql, TbPredioDeudasPendientesRecibos.class)
        		//.setFetchMode("tbReciboFacturacion", FetchMode.JOIN) // TODO JAFETH
        		.setParameter("tbReciboFacturacion.idCorrRecfac", idCorrRecfac)
        		.uniqueResult();

        } catch (HibernateException ex) {
            throw new ExceptionRecaudacion("ERROR AL CONSULTAR RECIBO DE FACTURACI&Oacute;N :"+ex.getMessage());
        }
        return tbPredioDeudasPendientesRecibos;
    }

	@Override
	public List<TbPredioDeudasPendientesRecibos> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}