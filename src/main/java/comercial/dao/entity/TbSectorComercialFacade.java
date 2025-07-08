package comercial.dao.entity;

import comercial.entity.TbSectorComercial;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;

/**
 *
 * @author cesar
 * 
 */
public class TbSectorComercialFacade extends AbstractFacade<TbSectorComercial> implements TbSectorComercialFacadeLocal {

    public TbSectorComercialFacade() {
        super(TbSectorComercial.class);
    }

    @Override
    public List<TbSectorComercial> buscaSectoresComerciales(Session s, int idProvincia, int idDistrito) throws Exception {

        String hql = """
			FROM TbSectorComercial t 
			WHERE t.tbSectorComercialPK.idProvincia = :tbSectorComercialPK.idProvincia 
			AND t.tbSectorComercialPK.idDistrito = :tbSectorComercialPK.idDistrito 
			AND t.habilitado = :habilitado
			ORDER BY t.tbSectorComercialPK.idProvincia, 
					 t.tbSectorComercialPK.idDistrito, 
					 t.tbSectorComercialPK.idSectorComercial
		""";
    	
        List<TbSectorComercial> lista;
        Query cq = s.createNamedQuery(hql, TbSectorComercial.class);
        cq = cq.setParameter("tbSectorComercialPK.idProvincia", idProvincia);
        cq = cq.setParameter("tbSectorComercialPK.idDistrito", idDistrito);
        cq = cq.setParameter("habilitado", Boolean.TRUE);
        
        lista = cq.list();
        return lista;
    }

    @Override
    public Integer getMaxSector(Session s, int idProvincia, int idDistrito) throws Exception {
        Integer maximo = null;
        
        String hql = """
			SELECT MAX(t.tbSectorComercialPK.idSectorComercial)
			FROM TbSectorComercial t 
			WHERE t.tbSectorComercialPK.idProvincia = :tbSectorComercialPK.idProvincia
			AND t.tbSectorComercialPK.idDistrito = :tbSectorComercialPK.idDistrito
		""";
        
        Query cq = s.createNamedQuery(hql, TbSectorComercial.class)
    		.setParameter("tbSectorComercialPK.idProvincia", idProvincia)
    		.setParameter("tbSectorComercialPK.idDistrito", idDistrito)
    		//.setProjection(Projections.projectionList().add(Projections.max("tbSectorComercialPK.idSectorComercial"))) //TODO JAFETH
    		;
        
        if (cq.uniqueResult() != null) {
            maximo = Integer.parseInt(cq.uniqueResult().toString());
        }
        
        return maximo;
    }    
}
