/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCiclo;
import java.util.List;
import org.hibernate.FetchMode;
import org.hibernate.Session;
import org.hibernate.query.Query;

/**
 *
 * @author jacosta
 */
public class TbCicloFacade extends AbstractFacade<TbCiclo> implements TbCicloFacadeLocal {

    public TbCicloFacade() {
        super(TbCiclo.class);
    }

    @Override
    public List<TbCiclo> findAll(Session s,int idProvincia, int idDistrito) throws Exception {
        List<TbCiclo> lista = null;
        
        String hql = """
			FROM TbCiclo 
			WHERE tbCicloPK.idProvinciaCiclo = :tbCicloPK.idProvinciaCiclo 
			AND tbCicloPK.idDistritoCiclo = :tbCicloPK.idDistritoCiclo
			ORDER BY tbCicloPK.idCiclo""";
        
        Query cq = s.createQuery(hql, TbCiclo.class);
		//cq.setFetchMode("tbDistrito", FetchMode.JOIN); // TODO JAFETH
        cq = cq.setParameter("tbCicloPK.idProvinciaCiclo", idProvincia);
        cq = cq.setParameter("tbCicloPK.idDistritoCiclo", idDistrito);
        lista = cq.list();
        return lista;
    }
    
    @Override
    public int count(Session s, int idProvincia, int idDistrito) throws Exception{
        int cantidadCiclos = 0;
        
        String hql = """
        		SELECT COUNT(*)
        		FROM TbCiclo 
				WHERE tbCicloPK.idProvinciaCiclo = :tbCicloPK.idProvinciaCiclo 
				AND tbCicloPK.idDistritoCiclo = :tbCicloPK.idDistritoCiclo""";
        
        Query criteria = s.createQuery(hql, TbCiclo.class);
        //criteria.setFetchMode("tbDistrito", FetchMode.JOIN); // TODO JAFETH
        criteria = criteria.setParameter("tbCicloPK.idProvinciaCiclo", idProvincia);
        criteria = criteria.setParameter("tbCicloPK.idDistritoCiclo", idDistrito);
        cantidadCiclos = criteria.list().size();
        return cantidadCiclos;
    }
    
    @Override
    public List<TbCiclo> buscarCiclosVigentes(Session s,int idProvincia, int idDistrito) throws Exception {
        List<TbCiclo> lista = null;
        
        String hql = """
        	FROM TbCiclo 
			WHERE tbCicloPK.idProvinciaCiclo = :tbCicloPK.idProvinciaCiclo
			AND tbCicloPK.idDistritoCiclo = :tbCicloPK.idDistritoCiclo
			AND vigente = :vigente
			ORDER BY tbCicloPK.idCiclo""";
        
        Query cq = s.createQuery(hql, TbCiclo.class);
        //cq = cq.setFetchMode("tbDistrito", FetchMode.JOIN); // TODO JAFETH
        cq = cq.setParameter("tbCicloPK.idProvinciaCiclo", idProvincia);
        cq = cq.setParameter("tbCicloPK.idDistritoCiclo", idDistrito);
        cq = cq.setParameter("vigente", Boolean.TRUE);
        lista = cq.list();
        return lista;
    }
}
