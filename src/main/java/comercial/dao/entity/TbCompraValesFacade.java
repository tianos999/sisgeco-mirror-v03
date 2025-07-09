/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCompraVales;
import comercial.helper.Parametro;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.hibernate.FetchMode;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

/**
 *
 * @author jacosta
 */
@Repository
public class TbCompraValesFacade extends AbstractFacade<TbCompraVales> implements TbCompraValesFacadeLocal {

    public TbCompraValesFacade() {
        super(TbCompraVales.class);
    }

    @Override
    public TbCompraVales buscarPorSolicitud(Session s, long numSolicitud) throws RuntimeException {
        TbCompraVales tbCompraVales = null;
        
        String hql = """
			FROM TbCompraVales cv 
			WHERE cv.tbSolicitudServicio.numSolicitud = :tbSolicitudServicio.numSolicitud""";
        
        Object uniqueResult = s.createQuery(hql, TbCompraVales.class)
    		.setParameter("tbSolicitudServicio.numSolicitud", numSolicitud)
			.uniqueResult();
			
        if (uniqueResult != null) {
            tbCompraVales = (TbCompraVales) uniqueResult;
        }
        return tbCompraVales;
    }

    @Override
    public List<TbCompraVales> buscarPorNumInscripcionSinRecuperar(Session s, long numInscripcion) throws RuntimeException {
        List<TbCompraVales> lista;
        boolean flagRecupero = true;
        boolean flagRecuperoRecuperado = false;
        
        String hql = """
        	FROM TbCompraVales cv 
        	WHERE cv.tbSolicitudServicio.numInscripcion = :numInscripcion 
			AND cv.flagRecupero = :flagRecupero 
			AND cv.flagRecuperoRecuperado = :flagRecuperoRecuperado 
			ORDER BY cv.fechaCreacion DESC""";
        
        Query criteria = s.createQuery(hql, TbCompraVales.class);
        //criteria.setFetchMode("tbSolicitudServicio", FetchMode.JOIN); // TODO JAFETH
        criteria.setParameter("numInscripcion", BigInteger.valueOf(numInscripcion));
        criteria.setParameter("flagRecupero", flagRecupero);
        criteria.setParameter("flagRecuperoRecuperado", flagRecuperoRecuperado);
        lista = criteria.list();
        Iterator<TbCompraVales> itVales = lista.iterator();
        
        while (itVales.hasNext()) {
            TbCompraVales compraVale = itVales.next();
            if (Parametro.IdEstadoAtencionSolicitudT_ANULADO.compare(compraVale.getTbSolicitudServicio().getIdEstadoAtencionT())) {
                itVales.remove();
            }
        }
        
        return lista;
    }

	@Override
	public List<TbCompraVales> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
