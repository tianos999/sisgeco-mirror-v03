/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbClienteDireccion;
import java.util.List;
import jakarta.ejb.Local;
import org.hibernate.Session;

/**
 *
 * @author pablojesus
 */
@Local
public interface TbClienteDireccionFacadeLocal {
    
    void create(Session s,TbClienteDireccion tbClienteDireccion) throws Exception;

    void edit(Session s,TbClienteDireccion tbClienteDireccion) throws Exception;

    void remove(Session s,TbClienteDireccion tbClienteDireccion) throws Exception;

    TbClienteDireccion find(Session s,Object id);

    List<TbClienteDireccion> findAll(Session s);
    
    int count(Session s);
}
