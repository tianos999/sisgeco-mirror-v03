/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCars;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author Matrix
 */
public interface TbCarsFacadeLocal {
    
    void create(Session s, TbCars tbCars)throws Exception;

    void edit(Session s, TbCars tbCars) throws Exception;

    void remove(Session s, TbCars tbCars) throws Exception;

    TbCars find(Session s,Object id);

    List<TbCars> findAll(Session s);

    List<TbCars> findRange(int[] range);

    int count(Session s);
}
