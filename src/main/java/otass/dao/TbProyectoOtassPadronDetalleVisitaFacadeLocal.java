/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package otass.dao;

import comercial.dao.entity.*;
import java.util.List;
import org.hibernate.Session;
import otass.entity.TbProyectoOtass;
import otass.entity.TbProyectoOtassPadronDetalleVisita;

public interface TbProyectoOtassPadronDetalleVisitaFacadeLocal {

    void create(Session s,TbProyectoOtassPadronDetalleVisita tbProyectoOtassPadronDetalleVisita)throws Exception;

    void edit(Session s,TbProyectoOtassPadronDetalleVisita tbProyectoOtassPadronDetalleVisita) throws Exception;

    void remove(Session s,TbProyectoOtassPadronDetalleVisita tbProyectoOtassPadronDetalleVisita) throws Exception;

    TbProyectoOtassPadronDetalleVisita find(Session s,Object id);

    List<TbProyectoOtassPadronDetalleVisita> findAll(Session s);

    List<TbProyectoOtassPadronDetalleVisita> findRange(int[] range);

    int count(Session s);

}
