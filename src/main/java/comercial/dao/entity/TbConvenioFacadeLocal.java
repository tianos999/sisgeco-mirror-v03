/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbConvenio;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacosta
 */
public interface TbConvenioFacadeLocal {

    public void create(Session s, TbConvenio tbConvenio) throws Exception;

    public void edit(Session s, TbConvenio tbConvenio) throws Exception;

    public void remove(Session s, TbConvenio tbConvenio) throws Exception;

    public TbConvenio find(Session s, Object id) throws RuntimeException;

    public List<TbConvenio> findAll(Session s);

    public List<TbConvenio> findRange(int[] range);

    public int count(Session s);
}
