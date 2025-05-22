/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package otass.dao;

import java.util.List;
import org.hibernate.Session;
import otass.entity.TbProyectoOtassPersonal;

public interface TbProyectoOtassPersonalFacadeLocal {

    void create(Session s,TbProyectoOtassPersonal tbProyectoOtassPersonal)throws Exception;

    void edit(Session s,TbProyectoOtassPersonal tbProyectoOtassPersonal) throws Exception;

    void remove(Session s,TbProyectoOtassPersonal tbProyectoOtassPersonal) throws Exception;

    TbProyectoOtassPersonal find(Session s,Object id);

    List<TbProyectoOtassPersonal> findAll(Session s);

    List<TbProyectoOtassPersonal> findRange(int[] range);

    int count(Session s);

}
