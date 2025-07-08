/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.dao.entity;

import org.hibernate.Session;

import sisgeco.seguridad.entity.TbUsuario;

/**
 *
 * @author cristina
 */
public interface TbUsuarioFacadeLocal {
    public void edit(Session s, TbUsuario tbUsuario) throws RuntimeException;
}
