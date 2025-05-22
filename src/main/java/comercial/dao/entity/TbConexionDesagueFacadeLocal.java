/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import comercial.entity.TbConexionDesague;
import java.util.List;
import org.hibernate.Session;

public interface TbConexionDesagueFacadeLocal {

    void create(Session s,TbConexionDesague tbConexionDesague) throws Exception;

    void edit(Session s,TbConexionDesague tbConexionDesague) throws Exception;

    void remove(Session s,TbConexionDesague tbConexionDesague) throws Exception;

    TbConexionDesague find(Session s,Object id);

    List<TbConexionDesague> findAll(Session s);

    List<TbConexionDesague> findRange(int[] range);

    int count(Session s);

}
