/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbProblemaSolicitante;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author test
 */
public interface TbProblemaSolicitanteFacadeLocal {

    public void create(Session s, TbProblemaSolicitante tbProblemaSolicitante) throws Exception;

    public void edit(Session s, TbProblemaSolicitante tbProblemaSolicitante) throws Exception;

    public void remove(Session s, TbProblemaSolicitante tbProblemaSolicitante) throws Exception;

    public TbProblemaSolicitante find(Session s, Object id);

    public List<TbProblemaSolicitante> findAll(Session s);

    public List<TbProblemaSolicitante> findRange(int[] range);

    public int count(Session s);
}
