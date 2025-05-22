/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package otass.dao;

import comercial.dao.entity.*;
import java.util.List;
import org.hibernate.Session;
import otass.entity.TbProyectoOtass;
import otass.entity.TbProyectoOtassPadron;

public interface TbProyectoOtassPadronFacadeLocal {

    void create(Session s,TbProyectoOtassPadron tbProyectoOtassPadron)throws Exception;

    void edit(Session s,TbProyectoOtassPadron tbProyectoOtassPadron) throws Exception;

    void remove(Session s,TbProyectoOtassPadron tbProyectoOtassPadron) throws Exception;

    TbProyectoOtassPadron find(Session s,Object id);

    List<TbProyectoOtassPadron> findAll(Session s);

    List<TbProyectoOtassPadron> findRange(int[] range);

    int count(Session s);

}
