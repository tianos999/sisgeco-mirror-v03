/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity.facturacionelectronica;

import comercial.dao.entity.AbstractFacade;
import comercial.entity.TbComprobantePago;

import java.util.List;

import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

/**
 *
 * @author jacostap
 */
@Repository
public class TbComprobantePagoFacade extends AbstractFacade<TbComprobantePago> implements TbComprobantePagoFacadeLocal{

    public TbComprobantePagoFacade() {
        super(TbComprobantePago.class);
    }
    
    @Override
    public TbComprobantePago buscarComprobantePorCodigo(Session s, String serie, String codigo, String verificacion) throws Exception {
        
		if (serie == null || codigo == null || verificacion == null) {
			throw new IllegalArgumentException("Los parámetros serie, código y verificación no pueden ser nulos.");
		}
		if (serie.isEmpty() || codigo.isEmpty() || verificacion.isEmpty()) {
			return null;
		}
		
    	String hql = """
    			FROM TbComprobantePago 
    			WHERE reccolSerie = :reccolSerie 
    			AND reccolCodigo = :reccolCodigo 
    			AND reccolVerificacion = :reccolVerificacion""";
		
    	return (TbComprobantePago) s.createQuery(hql, TbComprobantePago.class)
                .setParameter("reccolSerie", serie)
                .setParameter("reccolCodigo", codigo)
                .setParameter("reccolVerificacion", verificacion)
                .uniqueResult();
    }

	@Override
	public List<TbComprobantePago> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
