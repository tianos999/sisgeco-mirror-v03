package comercial.dao.entity;

import comercial.entity.TbRutaLectura;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

/**
 *
 * @author cesar
 */
@Repository
public class TbRutaLecturaFacade extends AbstractFacade<TbRutaLectura> implements TbRutaLecturaFacadeLocal {

    public TbRutaLecturaFacade() {
        super(TbRutaLectura.class);
    }

    @Override
    public List<TbRutaLectura> buscaRutasLectura(Session s, int idProvincia, int idDistrito) throws RuntimeException {
        Query<TbRutaLectura> criteria = null;
        
        if (idProvincia != 0) {
        	String hql = """
        		from TbRutaLectura 
        		where tbDistrito.tbDistritoPK.idProvincia = :idProvincia
        		and tbDistrito.tbDistritoPK.idDistrito = :idDistrito
        		ORDER BY numCorrRutaLectura""";
        	
            criteria = s.createQuery(hql, TbRutaLectura.class)
	            .setParameter("idProvincia", idProvincia, Integer.class)
	            .setParameter("idDistrito", idDistrito, Integer.class);
        } else {
        	String hql = """
    			from TbRutaLectura
    			ORDER BY numCorrRutaLectura""";
        	
            criteria = s.createQuery(hql, TbRutaLectura.class);
        }

        return criteria.list();
    }

    @Override
    public List<TbRutaLectura> buscaRutasLectura(Session s, Integer idProvincia, 
		Integer idDistrito, Integer idSectorComercial) throws RuntimeException {

    	String hql = """
			from TbRutaLectura 
			where tbDistrito.tbDistritoPK.idProvincia = :idProvincia
			and tbDistrito.tbDistritoPK.idDistrito = :idDistrito
			and flagHabilitado = :flagHabilitado
			and (idSectorComercial = :idSectorComercial or :idSectorComercial = -1)
			order by numCorrRutaLectura""";
		
        Query<TbRutaLectura> cq = s.createQuery(hql, TbRutaLectura.class);
        cq = cq.setParameter("idProvincia", idProvincia, Integer.class);
        cq = cq.setParameter("idDistrito", idDistrito, Integer.class);
        cq = cq.setParameter("flagHabilitado", true, Boolean.class);
        
        if (idSectorComercial != -1) {
            cq = cq.setParameter("idSectorComercial", idSectorComercial);
        }
        
        return cq.list();
    }

    @Override
    public List<TbRutaLectura> buscaRutasLecturaRutaIniRutaFinal(Session s, Integer idProvincia, Integer idDistrito, 
		Integer idCorrRutaIni, Integer idCorrRutaFin) throws Exception {
        
        String hql = """
			from TbRutaLectura 
			where tbDistrito.tbDistritoPK.idProvincia = :idProvincia
			and tbDistrito.tbDistritoPK.idDistrito = :idDistrito
			and numCorrRutaLectura between :numCorrRutaLecturaIni and :numCorrRutaLecturaFin
			order by numCorrRutaLectura""";
        
        Query<TbRutaLectura> criteria = s.createQuery(hql, TbRutaLectura.class)
            .setParameter("idProvincia", idProvincia, Integer.class)
            .setParameter("idDistrito", idDistrito, Integer.class)
            .setParameter("numCorrRutaLecturaIni", idCorrRutaIni, Integer.class)
            .setParameter("numCorrRutaLecturaFin", idCorrRutaFin, Integer.class);
                
        return criteria.list();
    }
    
    @Override
    public List<TbRutaLectura> buscaRutasLecturaHabilitadas(Session s, int idProvincia, int idDistrito) throws RuntimeException {
        
        String hql = """
			from TbRutaLectura
			where tbDistrito.tbDistritoPK.idProvincia = :idProvincia
			and tbDistrito.tbDistritoPK.idDistrito = :idDistrito
			and flagHabilitado = :flagHabilitado""";
        
        Query<TbRutaLectura> criteria = s.createQuery(hql, TbRutaLectura.class)
			.setParameter("idProvincia", idProvincia, Integer.class)
			.setParameter("idDistrito", idDistrito, Integer.class)
			.setParameter("flagHabilitado", true, Boolean.class);
                
        return criteria.list();
    }
}