/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.dao.entity;

import java.util.List;

import org.hibernate.Session;

import sisgeco.seguridad.entity.TbUsuario;
import sisgeco.seguridad.entity.TbUsuarioNotificacion;

/**
 *
 * @author Luis Gabriel
 */
public interface TbUsuarioNotificacionFacadeLocal {

    void create(Session s, TbUsuarioNotificacion tbAccion) throws Exception;

    void edit(Session s, TbUsuarioNotificacion tbAccion) throws Exception;

    void remove(Session s, TbUsuarioNotificacion tbAccion) throws Exception;

    TbUsuarioNotificacion find(Session s, Object id);

    List<TbUsuarioNotificacion> findAll(Session s);

    List<TbUsuarioNotificacion> findRange(int[] range);

    int count(Session s);

    List<TbUsuarioNotificacion> listarTodosTbUsuarioNotificacionByIdUsuario(Session s, TbUsuario tbUsuario);

}
