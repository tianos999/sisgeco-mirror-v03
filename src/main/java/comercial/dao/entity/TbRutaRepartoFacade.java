package comercial.dao.entity;

import comercial.entity.TbRutaReparto;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;

/**
 *
 * @author kelly
 */
public class TbRutaRepartoFacade extends AbstractFacade<TbRutaReparto> implements TbRutaRepartoFacadeLocal {

    public TbRutaRepartoFacade() {
        super(TbRutaReparto.class);
    }

    @Override
    public List<TbRutaReparto> buscaRutasReparto(Session s, Integer idProvincia, Integer idDistrito) throws Exception {
        List<TbRutaReparto> lista = null;
        try {

            String hql = """
    			from TbRutaReparto 
        		where tbDistrito.tbDistritoPK.idProvincia = :tbDistrito.tbDistritoPK.idProvincia
        		and tbDistrito.tbDistritoPK.idDistrito = :tbDistrito.tbDistritoPK.idDistrito
        		order by idCorrRutaReparto
    		""";
        	
            Query criteria = s.createQuery(hql, TbRutaReparto.class)
	            .setParameter("tbDistrito.tbDistritoPK.idProvincia", idProvincia)
	            .setParameter("tbDistrito.tbDistritoPK.idDistrito", idDistrito);
            
            lista = criteria.list();
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            throw e;
        }
        
        return lista;

    }

    @Override
    public List<TbRutaReparto> buscaRutasReparto(Session s, Integer idProvincia, Integer idDistrito, Integer idSectorComercial) throws RuntimeException {
        List<TbRutaReparto> lista = null;
        
        String hql = """
			from TbRutaReparto 
			where tbDistrito.tbDistritoPK.idProvincia = :tbDistrito.tbDistritoPK.idProvincia
			and tbDistrito.tbDistritoPK.idDistrito = :tbDistrito.tbDistritoPK.idDistrito
			and flagHabilitado = :flagHabilitado
			and (idSectorComercial = :idSectorComercial or :idSectorComercial = -1)
			order by idCorrRutaReparto
		""";
        
        Query cq = s.createQuery(hql, TbRutaReparto.class)
        .setParameter("tbDistrito.tbDistritoPK.idProvincia", idProvincia)
        .setParameter("tbDistrito.tbDistritoPK.idDistrito", idDistrito)
        .setParameter("idSectorComercial", idSectorComercial)
        .setParameter("flagHabilitado", Boolean.TRUE);
        
        lista = cq.list();

        return lista;
    }

    @Override
    public List<TbRutaReparto> buscarRutasRepartoHabilitado(Session s, int idProvincia, int idDistrito) throws RuntimeException {
        List<TbRutaReparto> lista = null;
        
        String hql = """
			from TbRutaReparto
			where tbDistrito.tbDistritoPK.idProvincia = :tbDistrito.tbDistritoPK.idProvincia
			and tbDistrito.tbDistritoPK.idDistrito = :tbDistrito.tbDistritoPK.idDistrito
			and flagHabilitado = :flagHabilitado
		""";
        
        Query criteria = s.createQuery(hql, TbRutaReparto.class)
			.setParameter("tbDistrito.tbDistritoPK.idProvincia", idProvincia)
			.setParameter("tbDistrito.tbDistritoPK.idDistrito", idDistrito)
			.setParameter("flagHabilitado", true);
			
        lista = criteria.list();
        return lista;
    }
}
