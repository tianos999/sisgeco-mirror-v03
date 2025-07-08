/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSectorDesague;
import java.util.List;
import org.hibernate.FetchMode;
import org.hibernate.Session;

public class TbSectorDesagueFacade extends AbstractFacade<TbSectorDesague> implements TbSectorDesagueFacadeLocal {

    public TbSectorDesagueFacade() {
        super(TbSectorDesague.class);
    }

    @Override
    public List<TbSectorDesague> buscarSectorDesague(Session s, int idProvincia, int idDistrito) throws RuntimeException {
        List<TbSectorDesague> lista = null;
        
        String hql = """
			FROM TbSectorDesague t
			WHERE t.tbSectorDesaguePK.idProvincia = :tbSectorDesaguePK.idProvincia
			AND t.tbSectorDesaguePK.idDistrito = :tbSectorDesaguePK.idDistrito
		""";
        
        lista = s.createNamedQuery(hql, TbSectorDesague.class)
    		.setParameter("tbSectorDesaguePK.idProvincia", idProvincia)
    		.setParameter("tbSectorDesaguePK.idDistrito", idDistrito)
    		.list();
        
        return lista;
    }

    @Override
    public List<TbSectorDesague> buscarSectorDesague(Session s, int idProvincia) throws RuntimeException {
        List<TbSectorDesague> lista = null;
        
        String hql = """
			FROM TbSectorDesague t
			WHERE t.tbSectorDesaguePK.idProvincia = :tbSectorDesaguePK.idProvincia
		""";
        
        lista = s.createNamedQuery(hql, TbSectorDesague.class)
    		.setParameter("tbSectorDesaguePK.idProvincia", idProvincia)
    		.list();
    		
        return lista;
    }

    @Override
    public List<TbSectorDesague> buscarSectorDesague(Session s) throws RuntimeException {
        List<TbSectorDesague> lista = null;
        
        String hql = """
			FROM TbSectorDesague t
		""";
        
        lista = s.createNamedQuery(hql, TbSectorDesague.class)
    		.list();
        
        return lista;
    }

    @Override
    public TbSectorDesague buscarSectorDesague(Session s, int idProvincia, int idDistrito, int numSectorDesague) throws RuntimeException {
        TbSectorDesague tbSectorDesague = null;
        
        String hql = """
			FROM TbSectorDesague t
			WHERE t.tbSectorDesaguePK.idProvincia = :tbSectorDesaguePK.idProvincia
			AND t.tbSectorDesaguePK.idDistrito = :tbSectorDesaguePK.idDistrito
			AND t.tbSectorDesaguePK.numSectorDesague = :tbSectorDesaguePK.numSectorDesague
		""";
        
        tbSectorDesague = (TbSectorDesague) s.createNamedQuery(hql, TbSectorDesague.class)
    		.setParameter("tbSectorDesaguePK.idProvincia", idProvincia)
    		.setParameter("tbSectorDesaguePK.idDistrito", idDistrito)
    		.setParameter("tbSectorDesaguePK.numSectorDesague", numSectorDesague)
    		//.setFetchMode("tbDistrito", FetchMode.JOIN) // TODO JAFETH
    		.uniqueResult();
        
        return tbSectorDesague;
    }
}
