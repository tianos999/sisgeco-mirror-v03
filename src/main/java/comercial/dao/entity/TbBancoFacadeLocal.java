/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import comercial.entity.TbBanco;
import java.util.List;
import org.hibernate.Session;

public interface TbBancoFacadeLocal {

    void create(Session s,TbBanco tbBanco)throws Exception;

    void edit(Session s,TbBanco tbBanco) throws Exception;

    void remove(Session s,TbBanco tbBanco) throws Exception;

    TbBanco find(Session s,Object id);

    List<TbBanco> findAll(Session s);

    List<TbBanco> findRange(int[] range);

    int count(Session s);

}
