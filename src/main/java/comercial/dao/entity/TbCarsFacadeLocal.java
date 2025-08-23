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
