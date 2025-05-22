/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;
import comercial.entity.TbChequePagos;
import java.util.List;
import org.hibernate.Session;
/**
 *
 * @author pk
 */

public interface TbChequePagosFacadeLocal {
    
    public void create(Session s, TbChequePagos TbChequePagos) throws Exception;

    public void edit(Session s, TbChequePagos tbChequePagos) throws Exception;

    public void remove(Session s, TbChequePagos TbChequePagos) throws Exception;

    public TbChequePagos find(Session s, Object id);

    public List<TbChequePagos> findAll(Session s);    

    public int count(Session s);
    
}
