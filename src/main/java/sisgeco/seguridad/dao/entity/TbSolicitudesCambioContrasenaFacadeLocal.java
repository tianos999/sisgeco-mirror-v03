/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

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
