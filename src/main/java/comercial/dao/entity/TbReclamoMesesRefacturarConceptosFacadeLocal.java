/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbReclamoMesesRefacturarConceptos;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacosta
 */
public interface TbReclamoMesesRefacturarConceptosFacadeLocal {
    
    void create(Session s,TbReclamoMesesRefacturarConceptos tbReclamoMesesRefacturarConceptos) throws Exception;

    void edit(Session s,TbReclamoMesesRefacturarConceptos tbReclamoMesesRefacturarConceptos) throws Exception;

    void remove(Session s,TbReclamoMesesRefacturarConceptos tbReclamoMesesRefacturarConceptos) throws Exception;

    TbReclamoMesesRefacturarConceptos find(Session s,Object id);

    List<TbReclamoMesesRefacturarConceptos> findAll(Session s);

    List<TbReclamoMesesRefacturarConceptos> findRange(int[] range);

    int count(Session s);
}
