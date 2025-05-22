/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package otass.dao;

import java.util.List;
import org.hibernate.Session;
import otass.entity.TbProyectoOtassZonal;

public interface TbProyectoOtassZonalFacadeLocal {

    void create(Session s,TbProyectoOtassZonal tbProyectoOtassZonal)throws Exception;

    void edit(Session s,TbProyectoOtassZonal tbProyectoOtassZonal) throws Exception;

    void remove(Session s,TbProyectoOtassZonal tbProyectoOtassZonal) throws Exception;

    TbProyectoOtassZonal find(Session s,Object id);

    List<TbProyectoOtassZonal> findAll(Session s);

    List<TbProyectoOtassZonal> findRange(int[] range);

    int count(Session s);

}
