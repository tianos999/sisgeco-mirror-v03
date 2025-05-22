/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package otass.dao;

import java.util.List;
import org.hibernate.Session;
import otass.entity.TbProyectoOtass;

public interface TbProyectoOtassFacadeLocal {

    void create(Session s,TbProyectoOtass tbProyectoOtass)throws Exception;

    void edit(Session s,TbProyectoOtass tbProyectoOtass) throws Exception;

    void remove(Session s,TbProyectoOtass tbProyectoOtass) throws Exception;

    TbProyectoOtass find(Session s,Object id);

    List<TbProyectoOtass> findAll(Session s);

    List<TbProyectoOtass> findRange(int[] range);

    int count(Session s);

}
