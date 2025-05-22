/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbHistoricoLecturas;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacosta
 */
public interface TbHistoricoLecturasTFacadeLocal {
    
    void create(Session s,TbHistoricoLecturas tbCiclo) throws Exception;

    void edit(Session s,TbHistoricoLecturas tbCiclo) throws RuntimeException;

    void remove(Session s,TbHistoricoLecturas tbCiclo) throws Exception;

    TbHistoricoLecturas find(Session s,Object id);

    List<TbHistoricoLecturas> findAll(Session s);

    List<TbHistoricoLecturas> findRange(int[] range);

    int count(Session s);    
}
