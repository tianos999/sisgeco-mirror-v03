package comercial.dao.entity;

import comercial.entity.TbCisternaPlacas;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author pjatoche
 */
@Repository
public class TbCisternaPlacasFacade extends AbstractFacade<TbCisternaPlacas> implements TbCisternaPlacasFacadeLocal {
    
    public TbCisternaPlacasFacade() {
        super(TbCisternaPlacas.class);
    }
    
    @Override
    public TbCisternaPlacas buscarPorPlaca(Session s, String placa) {
    	
    	String hql = """
    		FROM TbCisternaPlacas t
			WHERE t.numeroPlaca = :numeroPlaca""";
    	
        return (TbCisternaPlacas)s.createQuery(hql, TbCisternaPlacas.class)
    		.setParameter("numeroPlaca", placa)
			.uniqueResult();
    }
    
    @Override
    public List<TbCisternaPlacas> findAll(Session s) {
    	
    	String hql = """
			FROM TbCisternaPlacas t
			ORDER BY t.numeroPlaca
		""";
    	
        return s.createQuery(hql, TbCisternaPlacas.class)
    		.list();
    }
    
    @Override
    public List<TbCisternaPlacas> obtenerCisternasPorMedioDespacho(Session s, String idMedioDespachoT) {
    	
    	String hql = """
			FROM TbCisternaPlacas t
			WHERE t.idTipoMedioDespachoT = :idTipoMedioDespachoT
			ORDER BY t.idCorrCisternaPlaca
		""";
    	
        return s.createQuery(hql, TbCisternaPlacas.class)
    		.setParameter("idTipoMedioDespachoT", idMedioDespachoT)
            .list();
    }

	@Override
	public List<TbCisternaPlacas> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
