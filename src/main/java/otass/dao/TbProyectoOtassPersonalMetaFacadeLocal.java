/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package otass.dao;

import java.util.List;
import org.hibernate.Session;
import otass.entity.TbProyectoOtassPersonal;
import otass.entity.TbProyectoOtassPersonalMeta;

public interface TbProyectoOtassPersonalMetaFacadeLocal {

    void create(Session s,TbProyectoOtassPersonalMeta tbProyectoOtassPersonal)throws Exception;

    void edit(Session s,TbProyectoOtassPersonalMeta tbProyectoOtassPersonal) throws Exception;

    void remove(Session s,TbProyectoOtassPersonalMeta tbProyectoOtassPersonal) throws Exception;

    TbProyectoOtassPersonalMeta find(Session s,Object id);

    List<TbProyectoOtassPersonalMeta> findAll(Session s);

    List<TbProyectoOtassPersonalMeta> findRange(int[] range);

    int count(Session s);

}
