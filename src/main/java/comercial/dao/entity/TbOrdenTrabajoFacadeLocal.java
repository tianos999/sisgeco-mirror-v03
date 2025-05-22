/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbOrdenTrabajo;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacosta
 */
public interface TbOrdenTrabajoFacadeLocal {

    void create(Session s, TbOrdenTrabajo tbOrdenTrabajo) throws Exception;

    void edit(Session s, TbOrdenTrabajo tbOrdenTrabajo) throws Exception;

    void remove(Session s, TbOrdenTrabajo tbOrdenTrabajo) throws Exception;

    TbOrdenTrabajo find(Session s, Object id);
    
    TbOrdenTrabajo findByProblema(Session s, long idCorrProblema);

    List<TbOrdenTrabajo> findAll(Session s);

    List<TbOrdenTrabajo> findRange(int[] range);

    int count(Session s);
}
