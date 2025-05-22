/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbRecursoReconsideracionMesesRefacturarConceptos;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacosta
 */
public interface TbRecursoReconsideracionMesesRefacturarConceptosFacadeLocal {
    
    void create(Session s,TbRecursoReconsideracionMesesRefacturarConceptos tbRecursoReconsideracionMesesRefacturarConceptos) throws Exception;

    void edit(Session s,TbRecursoReconsideracionMesesRefacturarConceptos tbRecursoReconsideracionMesesRefacturarConceptos) throws Exception;

    void remove(Session s,TbRecursoReconsideracionMesesRefacturarConceptos tbRecursoReconsideracionMesesRefacturarConceptos) throws Exception;

    TbRecursoReconsideracionMesesRefacturarConceptos find(Session s,Object id);

    List<TbRecursoReconsideracionMesesRefacturarConceptos> findAll(Session s);

    List<TbRecursoReconsideracionMesesRefacturarConceptos> findRange(int[] range);

    int count(Session s);
}
