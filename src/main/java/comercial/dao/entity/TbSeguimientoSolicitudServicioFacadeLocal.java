/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import comercial.entity.TbSeguimientoSolicitudServicio;
import java.util.List;
import jakarta.ejb.Local;
import org.hibernate.Session;

/**
 *
 * @author USUARIO
 */
@Local
public interface TbSeguimientoSolicitudServicioFacadeLocal {

    void create(Session s,TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio) throws Exception;

    void edit(Session s,TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio) throws Exception;

    void remove(Session s,TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio) throws Exception;

    TbSeguimientoSolicitudServicio find(Session s,Object id);

    List<TbSeguimientoSolicitudServicio> findAll(Session s);

    List<TbSeguimientoSolicitudServicio> findRange(int[] range);

    int count(Session s);

}
