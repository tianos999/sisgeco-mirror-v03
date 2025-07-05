/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;


import comercial.entity.TbFactibilidadUu;
import java.util.List;
import jakarta.ejb.Local;
import org.hibernate.Session;

/**
 *
 * @author luico
 */
@Local
public interface TbFactibilidadUuFacadeLocal {

    void create(Session s,TbFactibilidadUu tbFactibilidadUu) throws Exception;

    void edit(Session s,TbFactibilidadUu tbFactibilidadUu) throws Exception;

    void remove(Session s,TbFactibilidadUu tbFactibilidadUu) throws Exception;

    TbFactibilidadUu find(Session s,Object id);

    List<TbFactibilidadUu> findAll(Session s);

    List<TbFactibilidadUu> findRange(int[] range);

    int count(Session s);    
}
