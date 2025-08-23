package sisgeco.seguridad.dao.entity;

import java.util.List;

import org.hibernate.Session;

import sisgeco.seguridad.entity.TbSolicitudesCambioContrasena;

/**
 *
 * @author Cmop
 */
public interface TbSolicitudesCambioContrasenaFacadeLocal {
    void create(Session s,TbSolicitudesCambioContrasena tbSolicitudesCambioContrasena) throws Exception;

    void edit(Session s,TbSolicitudesCambioContrasena tbSolicitudesCambioContrasena) throws Exception;

    void remove(Session s,TbSolicitudesCambioContrasena tbSolicitudesCambioContrasena) throws Exception;

    TbSolicitudesCambioContrasena find(Session s,Object id);

    List<TbSolicitudesCambioContrasena> findAll(Session s);

    List<TbSolicitudesCambioContrasena> findRange(int[] range);

    int count(Session s);
}
