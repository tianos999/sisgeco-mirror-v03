package comercial.dao.entity;

import static comercial.dao.entity.AbstractFacade.verlog;

import java.util.List;

import comercial.entity.TbComprobantePago;
import comercial.entity.TbNota;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Pk
 */
@Repository
public class TbReciboElectronicoFacade extends AbstractFacade<TbComprobantePago> implements TbReciboElectronicoFacadeLocal{
    
    public TbReciboElectronicoFacade() {
        super(TbComprobantePago.class);
    }
    
    @Override
    public TbComprobantePago buscarReciboElectronico(Session s, String serie, String codigo, String verificacion) throws RuntimeException {
        TbComprobantePago tbComprobantePago = null;        
        try {
            
            String hql = """
				from TbComprobantePago as o
				where o.notaSerie = :notaSerie
				and o.notaCodigo = :notaCodigo
				and o.notaVerificacion = :notaVerificacion
        		""";
        	
            tbComprobantePago = (TbComprobantePago) s.createQuery(hql, TbComprobantePago.class)
        		.setParameter("notaSerie", serie)
        		.setParameter("notaCodigo", codigo)
        		.setParameter("notaVerificacion", verificacion)
        		.setMaxResults(1)
        		.uniqueResult();
            
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            tbComprobantePago = null;
            throw e;
        }
        return tbComprobantePago;
    }
    @Override
    public String getCodigoReciboElectronicoXIdCorrRecEle(Session s, long idCorrRecEle) throws RuntimeException {
        String codigoReciboEle = null;
        TbComprobantePago tbComprobantePago = null;
        try {
            
            String hql = """
				from TbComprobantePago as o
				where o.idCorrTbNota = :idCorrTbNota
        		""";
        	
    		tbComprobantePago = (TbComprobantePago) s.createQuery(hql, TbComprobantePago.class)
				.setParameter("idCorrTbNota", idCorrRecEle)
				.setMaxResults(1)
				.uniqueResult();
				
            codigoReciboEle=tbComprobantePago.getReccolSerie()+"-"+tbComprobantePago.getReccolCodigo()+"-"+tbComprobantePago.getReccolVerificacion();
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            codigoReciboEle = null;
            throw e;
        }
        return codigoReciboEle;
    }

	@Override
	public List<TbComprobantePago> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
    
}
