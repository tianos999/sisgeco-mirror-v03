/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbVia;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author Propietario
 */
public interface TbViaFacadeLocal {

    public void create(Session s, TbVia tbVia) throws Exception;

    public void edit(Session s, TbVia tbVia) throws Exception;

    public void remove(Session s, TbVia tbVia) throws Exception;

    public TbVia find(Session s, Object id) throws Exception;

    public List<TbVia> findAll(Session s) throws Exception;

    public int count(Session s) throws Exception;

    public List<comercial.entity.TbVia> findAllByRegCod(Session s, int provcod, int distcod) throws Exception;
}
