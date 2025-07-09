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
        List<TbRutaLectura> lista = null;
        Query criteria = null;
        
        if (idProvincia != 0) {
        	
        	String hql = """
        		from TbRutaLectura 
        		where tbDistrito.tbDistritoPK.idProvincia = :tbDistrito.tbDistritoPK.idProvincia
        		and tbDistrito.tbDistritoPK.idDistrito = :tbDistrito.tbDistritoPK.idDistrito
        		ORDER BY numCorrRutaLectura
        		""";
        	
            criteria = s.createQuery(hql, TbRutaLectura.class)
	            .setParameter("tbDistrito.tbDistritoPK.idProvincia", idProvincia)
	            .setParameter("tbDistrito.tbDistritoPK.idDistrito", idDistrito);
        } else {
        	
        	String hql = """
    			from TbRutaLectura
    			ORDER BY numCorrRutaLectura
    		""";
        	
            criteria = s.createQuery(hql, TbRutaLectura.class);
        }

        lista = criteria.list();
        return lista;

    }

    @Override
    public List<TbRutaLectura> buscaRutasLectura(Session s, Integer idProvincia, Integer idDistrito, Integer idSectorComercial) throws RuntimeException {
        List<TbRutaLectura> lista = null;

    	String hql = """
			from TbRutaLectura 
			where tbDistrito.tbDistritoPK.idProvincia = :tbDistrito.tbDistritoPK.idProvincia
			and tbDistrito.tbDistritoPK.idDistrito = :tbDistrito.tbDistritoPK.idDistrito
			and flagHabilitado = :flagHabilitado
			and (idSectorComercial = :idSectorComercial or :idSectorComercial = -1)
			order by numCorrRutaLectura
		""";
		
        Query cq = s.createQuery(hql, TbRutaLectura.class);
        cq = cq.setParameter("tbDistrito.tbDistritoPK.idProvincia", idProvincia);
        cq = cq.setParameter("tbDistrito.tbDistritoPK.idDistrito", idDistrito);
        cq = cq.setParameter("flagHabilitado", true);
        
        if (idSectorComercial != -1) {
            cq = cq.setParameter("idSectorComercial", idSectorComercial);
        }
        
        lista = cq.list();

        return lista;
    }

    @Override
    public List<TbRutaLectura> buscaRutasLecturaRutaIniRutaFinal(Session s, Integer idProvincia, Integer idDistrito, Integer idCorrRutaIni, Integer idCorrRutaFin) throws Exception {
        List<TbRutaLectura> lista = null;
        
        String hql = """
			from TbRutaLectura 
			where tbDistrito.tbDistritoPK.idProvincia = :tbDistrito.tbDistritoPK.idProvincia
			and tbDistrito.tbDistritoPK.idDistrito = :tbDistrito.tbDistritoPK.idDistrito
			and numCorrRutaLectura between :numCorrRutaLecturaIni and :numCorrRutaLecturaFin
			order by numCorrRutaLectura
		""";
        
        Query criteria = s.createQuery(hql, TbRutaLectura.class)
            .setParameter("tbDistrito.tbDistritoPK.idProvincia", idProvincia)
            .setParameter("tbDistrito.tbDistritoPK.idDistrito", idDistrito)
            .setParameter("numCorrRutaLecturaIni", idCorrRutaIni)
            .setParameter("numCorrRutaLecturaFin", idCorrRutaFin);
                
        lista = criteria.list();
        return lista;

    }

    @Override
    public List<TbRutaLectura> buscaRutasLecturaHabilitadas(Session s, int idProvincia, int idDistrito) throws RuntimeException {
        List<TbRutaLectura> lista = null;
        
        String hql = """
			from TbRutaLectura
			where tbDistrito.tbDistritoPK.idProvincia = :tbDistrito.tbDistritoPK.idProvincia
			and tbDistrito.tbDistritoPK.idDistrito = :tbDistrito.tbDistritoPK.idDistrito
			and flagHabilitado = :flagHabilitado
		""";
        
        Query criteria = s.createQuery(hql, TbRutaLectura.class)
			.setParameter("tbDistrito.tbDistritoPK.idProvincia", idProvincia)
			.setParameter("tbDistrito.tbDistritoPK.idDistrito", idDistrito)
			.setParameter("flagHabilitado", true);
                
        lista = criteria.list();
        return lista;
    }
}
