/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package otass.dao;

import comercial.dao.entity.*;
import java.util.List;
import org.hibernate.Session;
import otass.entity.TbProyectoOtass;
import otass.entity.TbProyectoOtassPadronDetalle;

public interface TbProyectoOtassPadronDetalleFacadeLocal {

    void create(Session s,TbProyectoOtassPadronDetalle tbProyectoOtassPadronDetalle)throws Exception;

    void edit(Session s,TbProyectoOtassPadronDetalle tbProyectoOtassPadronDetalle) throws Exception;

    void remove(Session s,TbProyectoOtassPadronDetalle tbProyectoOtassPadronDetalle) throws Exception;

    TbProyectoOtassPadronDetalle find(Session s,Object id);

    List<TbProyectoOtassPadronDetalle> findAll(Session s);

    List<TbProyectoOtassPadronDetalle> findRange(int[] range);

    int count(Session s);

}
