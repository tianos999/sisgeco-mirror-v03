/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import comercial.entity.TbSolicitudServiciosSolicitados;
import java.util.List;
import jakarta.ejb.Local;
import org.hibernate.Session;

/**
 *
 * @author USUARIO
 */
@Local
public interface TbSolicitudServiciosSolicitadosFacadeLocal {

    void create(Session s,TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados) throws Exception;

    void edit(Session s,TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados) throws Exception;

    void remove(Session s,TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados) throws Exception;

    TbSolicitudServiciosSolicitados find(Session s,Object id);

    List<TbSolicitudServiciosSolicitados> findAll(Session s);

    List<TbSolicitudServiciosSolicitados> findRange(int[] range);

    int count(Session s);
}
