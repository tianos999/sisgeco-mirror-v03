/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbConceptos;
import java.util.List;
import org.hibernate.Session;

public interface TbConceptosFacadeLocal {

    void create(Session s, TbConceptos tbConceptos) throws RuntimeException;

    void edit(Session s, TbConceptos tbConceptos) throws RuntimeException;

    void remove(Session s, TbConceptos tbConceptos) throws RuntimeException;

    TbConceptos find(Session s, Object id);

    List<TbConceptos> findAll(Session s);

    List<TbConceptos> findRange(int[] range);

    int count(Session s);
}
