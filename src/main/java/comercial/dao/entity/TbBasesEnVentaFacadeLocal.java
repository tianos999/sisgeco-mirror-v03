/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbBasesEnVenta;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacosta
 */
public interface TbBasesEnVentaFacadeLocal {

    void create(Session s, TbBasesEnVenta tbBasesEnVenta) throws Exception;

    void edit(Session s, TbBasesEnVenta tbBasesEnVenta) throws Exception;

    void remove(Session s, TbBasesEnVenta tbBasesEnVenta) throws Exception;

    TbBasesEnVenta find(Session s, Object id);

    List<TbBasesEnVenta> findAll(Session s);

    List<TbBasesEnVenta> findRange(int[] range);

    int count(Session s);
}
