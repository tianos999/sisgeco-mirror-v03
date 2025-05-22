/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSolicitudAplicacionMesesRefacturarConceptos;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacosta
 */
public interface TbSolicitudAplicacionMesesRefacturarConceptosFacadeLocal {
    
    void create(Session s,TbSolicitudAplicacionMesesRefacturarConceptos tbSolicitudAplicacionMesesRefacturarConceptos) throws Exception;

    void edit(Session s,TbSolicitudAplicacionMesesRefacturarConceptos tbSolicitudAplicacionMesesRefacturarConceptos) throws Exception;

    void remove(Session s,TbSolicitudAplicacionMesesRefacturarConceptos tbSolicitudAplicacionMesesRefacturarConceptos) throws Exception;

    TbSolicitudAplicacionMesesRefacturarConceptos find(Session s,Object id);

    List<TbSolicitudAplicacionMesesRefacturarConceptos> findAll(Session s);

    List<TbSolicitudAplicacionMesesRefacturarConceptos> findRange(int[] range);

    int count(Session s);
}
