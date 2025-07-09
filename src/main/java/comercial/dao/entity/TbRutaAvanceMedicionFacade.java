package comercial.dao.entity;

import comercial.entity.TbRutaAvanceMedicion;
import comercial.entity.TbRutaAvanceMedicionPK;
import java.util.HashMap;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

/**
 *
 * @author jacosta
 */
@Repository
public class TbRutaAvanceMedicionFacade extends AbstractFacade<TbRutaAvanceMedicion> implements TbRutaAvanceMedicionFacadeLocal {

    public TbRutaAvanceMedicionFacade() {
        super(TbRutaAvanceMedicion.class);
    }

    @Override
    public TbRutaAvanceMedicion buscarTbRutaAvanceMedicion(Session s, TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK) throws RuntimeException {
        TbRutaAvanceMedicion tbRutaAvanceMedicion = null;
        
        try {
            
            String hql = """
        		from TbRutaAvanceMedicion where tbRutaAvanceMedicionPK.idCiclo = :idCiclo 
				and tbRutaAvanceMedicionPK.idProvinciaCiclo = :idProvinciaCiclo 
				and tbRutaAvanceMedicionPK.idDistritoCiclo = :idDistritoCiclo 
				and tbRutaAvanceMedicionPK.numCorrRutaLectura = :numCorrRutaLectura 
				and tbRutaAvanceMedicionPK.idPeriodoAnio = :idPeriodoAnio 
				and tbRutaAvanceMedicionPK.idPeriodoMes = :idPeriodoMes""";
            
            Query criteria = s.createQuery(hql, TbRutaAvanceMedicion.class)
        		.setParameter("tbRutaAvanceMedicionPK.idProvinciaCiclo", tbRutaAvanceMedicionPK.getIdProvinciaCiclo())
        		.setParameter("tbRutaAvanceMedicionPK.idDistritoCiclo", tbRutaAvanceMedicionPK.getIdDistritoCiclo())
        		.setParameter("tbRutaAvanceMedicionPK.idCiclo", tbRutaAvanceMedicionPK.getIdCiclo())
        		.setParameter("tbRutaAvanceMedicionPK.numCorrRutaLectura", tbRutaAvanceMedicionPK.getNumCorrRutaLectura())
        		.setParameter("tbRutaAvanceMedicionPK.idPeriodoAnio", tbRutaAvanceMedicionPK.getIdPeriodoAnio())
        		.setParameter("tbRutaAvanceMedicionPK.idPeriodoMes", tbRutaAvanceMedicionPK.getIdPeriodoMes());
            
            tbRutaAvanceMedicion = (TbRutaAvanceMedicion) criteria.uniqueResult();
            
        } catch (RuntimeException re) {
            throw re;
        }
        return tbRutaAvanceMedicion;
    }

    @Override
    public List<TbRutaAvanceMedicion> buscarTbRutasAvanceMedicion(Session s, TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK) throws RuntimeException {
        List<TbRutaAvanceMedicion> listaRutas = null;
        
        String hql = """
			from TbRutaAvanceMedicion 
			where tbRutaAvanceMedicionPK.idCiclo = :tbRutaAvanceMedicionPK.idCiclo 
			and tbRutaAvanceMedicionPK.idProvinciaCiclo = :tbRutaAvanceMedicionPK.idProvinciaCiclo 
			and tbRutaAvanceMedicionPK.idDistritoCiclo = :tbRutaAvanceMedicionPK.idDistritoCiclo 
			and tbRutaAvanceMedicionPK.idPeriodoAnio = :tbRutaAvanceMedicionPK.idPeriodoAnio 
			and tbRutaAvanceMedicionPK.idPeriodoMes = :tbRutaAvanceMedicionPK.idPeriodoMes
			order by idSector, tbRutaAvanceMedicionPK.numCorrRutaLectura
    		""";
        
        Query criteria = s.createQuery(hql, TbRutaAvanceMedicion.class)
    		.setParameter("tbRutaAvanceMedicionPK.idCiclo", tbRutaAvanceMedicionPK.getIdCiclo())
    		.setParameter("tbRutaAvanceMedicionPK.idProvinciaCiclo", tbRutaAvanceMedicionPK.getIdProvinciaCiclo())
    		.setParameter("tbRutaAvanceMedicionPK.idDistritoCiclo", tbRutaAvanceMedicionPK.getIdDistritoCiclo())
    		.setParameter("tbRutaAvanceMedicionPK.idPeriodoAnio", tbRutaAvanceMedicionPK.getIdPeriodoAnio())
    		.setParameter("tbRutaAvanceMedicionPK.idPeriodoMes", tbRutaAvanceMedicionPK.getIdPeriodoMes());
        
        listaRutas = criteria.list();
        return listaRutas;
    }

	@Override
	public List<TbRutaAvanceMedicion> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
