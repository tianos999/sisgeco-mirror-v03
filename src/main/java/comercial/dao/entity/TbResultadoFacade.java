package comercial.dao.entity;

import comercial.entity.TbResultados;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author JACOSTA
 */
@Repository
public class TbResultadoFacade extends AbstractFacade<TbResultados> implements TbResultadoFacadeLocal{
    
    public TbResultadoFacade(){
        super(TbResultados.class);
    }
    
    @Override
    public List<TbResultados> findAllByAccion(Session s, Long idAccion ) throws Exception{
        List<TbResultados> lista = null;
        try {                        
            lista=s.createQuery("from TbResultados as o where o.idAccion = :idAccion", TbResultados.class)
                .setParameter("idAccion", idAccion)
                .list();
        } catch (Exception e) {            
            throw e;
        }
        return lista;
    }

	@Override
	public List<TbResultados> findRange(int[] range) {
		return null;
	}
    
}
