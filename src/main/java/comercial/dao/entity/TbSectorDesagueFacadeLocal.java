/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSectorDesague;
import java.util.List;
import org.hibernate.Session;

public interface TbSectorDesagueFacadeLocal {

    void create(Session s, TbSectorDesague tbSectorDesague) throws RuntimeException;

    void edit(Session s, TbSectorDesague tbSectorDesague) throws RuntimeException;

    void remove(Session s, TbSectorDesague tbSectorDesague) throws RuntimeException;

    TbSectorDesague find(Session s, Object id);

    List<TbSectorDesague> findAll(Session s);

    List<TbSectorDesague> findRange(int[] range);

    int count(Session s);

    public TbSectorDesague buscarSectorDesague(Session s, int idProvincia, int idDistrito, int numSectorDesague) throws RuntimeException;

    public List<TbSectorDesague> buscarSectorDesague(Session s, int idProvincia, int idDistrito) throws RuntimeException;

    public List<TbSectorDesague> buscarSectorDesague(Session s, int idProvincia) throws RuntimeException;

    public List<TbSectorDesague> buscarSectorDesague(Session s) throws RuntimeException;
}
