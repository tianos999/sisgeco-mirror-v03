/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbChoferCisterna;
import java.util.List;
import org.hibernate.Session;

public interface TbChoferCisternaFacadeLocal {

    void create(Session s, TbChoferCisterna tbCars)throws Exception;

    void edit(Session s, TbChoferCisterna tbCars) throws Exception;

    void remove(Session s, TbChoferCisterna tbCars) throws Exception;

    TbChoferCisterna find(Session s,Object id);

    List<TbChoferCisterna> findAll(Session s);

    List<TbChoferCisterna> findRange(int[] range);

    int count(Session s);
    
}
