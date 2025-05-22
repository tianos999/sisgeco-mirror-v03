/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package otass.dao;

import java.util.List;
import org.hibernate.Session;
import otass.entity.TbProyectoOtassPersonalMetaDetalle;

public interface TbProyectoOtassPersonalMetaDetalleFacadeLocal {

    void create(Session s,TbProyectoOtassPersonalMetaDetalle tbProyectoOtassPersonalMetaDetalle)throws Exception;

    void edit(Session s,TbProyectoOtassPersonalMetaDetalle tbProyectoOtassPersonalMetaDetalle) throws Exception;

    void remove(Session s,TbProyectoOtassPersonalMetaDetalle tbProyectoOtassPersonalMetaDetalle) throws Exception;

    TbProyectoOtassPersonalMetaDetalle find(Session s,Object id);

    List<TbProyectoOtassPersonalMetaDetalle> findAll(Session s);

    List<TbProyectoOtassPersonalMetaDetalle> findRange(int[] range);

    int count(Session s);

}
