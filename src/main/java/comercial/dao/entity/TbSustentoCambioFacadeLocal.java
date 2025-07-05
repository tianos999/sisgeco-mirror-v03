/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSustentoCambio;
import java.util.List;
import jakarta.ejb.Local;
import org.hibernate.Session;

/**
 *
 * @author luico
 */
@Local
public interface TbSustentoCambioFacadeLocal {

    void create(Session s,TbSustentoCambio tbSustentoCambio) throws Exception;

    void edit(Session s,TbSustentoCambio tbSustentoCambio) throws Exception;

    void remove(Session s,TbSustentoCambio tbSustentoCambio) throws Exception;

    TbSustentoCambio find(Session s,Object id);

    List<TbSustentoCambio> findAll(Session s);

    List<TbSustentoCambio> findRange(int[] range);

    int count(Session s);    
}
