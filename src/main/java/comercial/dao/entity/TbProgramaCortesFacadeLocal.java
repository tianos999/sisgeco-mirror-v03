/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbProgramaCorte;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacosta
 */
public interface TbProgramaCortesFacadeLocal {
    
    void create(Session s,TbProgramaCorte tbProgramaCorte) throws Exception;

    void edit(Session s,TbProgramaCorte tbProgramaCorte) throws Exception;

    void remove(Session s,TbProgramaCorte tbProgramaCorte) throws Exception;

    TbProgramaCorte find(Session s,Object id);

    List<TbProgramaCorte> findAll(Session s);

    List<TbProgramaCorte> findRange(int[] range);

    int count(Session s);
}
