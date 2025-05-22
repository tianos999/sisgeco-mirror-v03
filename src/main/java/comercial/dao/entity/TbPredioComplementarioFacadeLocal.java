/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor. 
 */

package comercial.dao.entity;

import comercial.entity.TbPredioComplementario;
import java.util.List;
import org.hibernate.Session;

public interface TbPredioComplementarioFacadeLocal {

    void create(Session s,TbPredioComplementario tbPredioComplementario) throws Exception;

    void edit(Session s,TbPredioComplementario tbPredioComplementario) throws Exception;

    void remove(Session s,TbPredioComplementario tbPredioComplementario) throws Exception;

    TbPredioComplementario find(Session s,Object id);

    List<TbPredioComplementario> findAll(Session s);

    List<TbPredioComplementario> findRange(int[] range);

    int count(Session s);
}
