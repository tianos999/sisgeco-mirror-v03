/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSectorDesague;
import java.util.List;
import org.hibernate.FetchMode;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;

public class TbSectorDesagueFacade extends AbstractFacade<TbSectorDesague> implements TbSectorDesagueFacadeLocal {

    public TbSectorDesagueFacade() {
        super(TbSectorDesague.class);
    }

    @Override
    public List<TbSectorDesague> buscarSectorDesague(Session s, int idProvincia, int idDistrito) throws RuntimeException {
        List<TbSectorDesague> lista = null;
        lista = s.createCriteria(TbSectorDesague.class).add(Expression.eq("tbSectorDesaguePK.idProvincia", idProvincia)).add(Expression.eq("tbSectorDesaguePK.idDistrito", idDistrito)).list();
        return lista;
    }

    @Override
    public List<TbSectorDesague> buscarSectorDesague(Session s, int idProvincia) throws RuntimeException {
        List<TbSectorDesague> lista = null;
        lista = s.createCriteria(TbSectorDesague.class).add(Expression.eq("tbSectorDesaguePK.idProvincia", idProvincia)).list();
        return lista;
    }

    @Override
    public List<TbSectorDesague> buscarSectorDesague(Session s) throws RuntimeException {
        List<TbSectorDesague> lista = null;
        lista = s.createCriteria(TbSectorDesague.class).list();
        return lista;
    }

    @Override
    public TbSectorDesague buscarSectorDesague(Session s, int idProvincia, int idDistrito, int numSectorDesague) throws RuntimeException {
        TbSectorDesague tbSectorDesague = null;
        tbSectorDesague = (TbSectorDesague) s.createCriteria(TbSectorDesague.class).add(Expression.eq("tbSectorDesaguePK.idProvincia", idProvincia)).add(Expression.eq("tbSectorDesaguePK.idDistrito", idDistrito)).add(Expression.eq("tbSectorDesaguePK.numSectorDesague", numSectorDesague)).setFetchMode("tbDistrito", FetchMode.JOIN).uniqueResult();
        return tbSectorDesague;
    }
}
