/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import comercial.entity.TbSolicitudServicio;
import java.util.List;
import jakarta.ejb.Local;
import org.hibernate.Session;

/**
 *
 * @author USUARIO
 */
@Local
public interface TbSolicitudServicioFacadeLocal {

    void create(Session s,TbSolicitudServicio tbSolicitudServicio) throws Exception;

    void edit(Session s,TbSolicitudServicio tbSolicitudServicio) throws Exception;

    void remove(Session s,TbSolicitudServicio tbSolicitudServicio) throws Exception;

    TbSolicitudServicio find(Session s,Object id);

    List<TbSolicitudServicio> findAll(Session s);

    List<TbSolicitudServicio> findRange(int[] range);

    int count(Session s);
}
