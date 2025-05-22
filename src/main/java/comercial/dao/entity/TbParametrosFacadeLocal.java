/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbParametros;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pablojesus
 */
public interface TbParametrosFacadeLocal {

    public void create(Session s, TbParametros tbParametros) throws Exception;

    public void edit(Session s, TbParametros tbParametros) throws Exception;

    public void remove(Session s, TbParametros tbParametros) throws Exception;

    public TbParametros find(Session s, Object id);

    public List<TbParametros> findAll(Session s);

    public List<TbParametros> findRange(int[] range);

    public int count(Session s);

    public TbParametros buscarParametro(Session s, String id) throws Exception;
}
