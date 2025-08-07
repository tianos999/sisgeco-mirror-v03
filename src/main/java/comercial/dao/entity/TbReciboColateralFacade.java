package comercial.dao.entity;

import comercial.entity.TbReciboColateral;
import java.util.List;
import org.hibernate.FetchMode;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author JACOSTA
 */
@Repository
public class TbReciboColateralFacade extends AbstractFacade<TbReciboColateral> implements TbReciboColateralFacadeLocal {

    public TbReciboColateralFacade() {
        super(TbReciboColateral.class);
    }

    @Override
    public TbReciboColateral buscarReciboColateral(Session s, String reccol_serie, String reccol_codigo, String reccol_verificacion) throws RuntimeException {
        TbReciboColateral tbReciboColateral;
        try {
        	
            String hql = """
				from TbReciboColateral as o
				where o.reccolSerie = :reccolSerie
				and o.reccolCodigo = :reccolCodigo
				and o.reccolVerificacion = :reccolVerificacion
        		""";
        	
            tbReciboColateral = (TbReciboColateral) s.createQuery(hql, TbReciboColateral.class)
        		//.setFetchMode("tbSolicitudServicio", FetchMode.JOIN) // TODO JAFETH
        		.setParameter("reccolSerie", reccol_serie)
				.setParameter("reccolCodigo", reccol_codigo)
				.setParameter("reccolVerificacion", reccol_verificacion)
				.setMaxResults(1)
				.uniqueResult();
            
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            tbReciboColateral = null;
            throw e;
        }
        
        return tbReciboColateral;
    }

    @Override
    public TbReciboColateral buscarReciboColateral(Session s, Long numSolicitud) throws Exception {
        List<TbReciboColateral> lista = null;
        TbReciboColateral colateral = null;
        try {
            lista = s.createQuery("from TbReciboColateral as o where o.numSolicitud = :numSolicitud", TbReciboColateral.class)
        		.setParameter("numSolicitud", numSolicitud)
        		.list();//puede ver mas de un recibo
            
            if (lista.size() > 0) {
                colateral = lista.get(0);
            }
        } catch (Exception e) {
            throw e;
        }
        return colateral;
    }

	@Override
	public List<TbReciboColateral> findRange(int[] range) {
		return null;
	}
}
