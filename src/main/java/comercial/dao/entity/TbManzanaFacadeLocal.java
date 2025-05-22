/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbManzana;
import java.util.List;
import org.hibernate.Session;

public interface TbManzanaFacadeLocal {

    void create(Session s, TbManzana tbManzana) throws Exception;

    void edit(Session s, TbManzana tbManzana) throws Exception;

    void remove(Session s, TbManzana tbManzana) throws Exception;

    TbManzana find(Session s, Object id);

    List<TbManzana> findAll(Session s);

    List<TbManzana> findRange(int[] range);

    int count(Session s);

    public List<TbManzana> findManzanabyProviDistSector(Session s, int provincia, int distrito, int sector) throws Exception;
    
  
}
