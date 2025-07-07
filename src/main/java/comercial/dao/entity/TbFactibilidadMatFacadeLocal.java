/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbFactibilidadMat;
import java.util.List;
import jakarta.ejb.Local;
import org.hibernate.Session;

/**
 *
 * @author luico
 */
@Local
public interface TbFactibilidadMatFacadeLocal {

    void create(Session s,TbFactibilidadMat tbFactibilidadPpto) throws Exception;

    void edit(Session s,TbFactibilidadMat tbFactibilidadPpto) throws Exception;

    void remove(Session s,TbFactibilidadMat tbFactibilidadPpto) throws Exception;

    TbFactibilidadMat find(Session s,Object id);

    List<TbFactibilidadMat> findAll(Session s);

    List<TbFactibilidadMat> findRange(int[] range);

    int count(Session s);    
}
