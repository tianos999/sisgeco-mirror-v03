/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbResultados;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author JACOSTA
 */
public interface TbResultadoFacadeLocal {
    
    void create(Session s,TbResultados tbResultados) throws Exception;

    void edit(Session s,TbResultados tbResultados) throws Exception;

    void remove(Session s,TbResultados tbResultados) throws Exception;

    TbResultados find(Session s,Object id);

    List<TbResultados> findAll(Session s);

    List<TbResultados> findRange(int[] range);

    int count(Session s);
    
    List<TbResultados> findAllByAccion(Session s, Long idAccion ) throws Exception;
}
