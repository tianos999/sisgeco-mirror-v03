/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.dao.entity;

import org.hibernate.Session;

import sisgeco.seguridad.entity.TbRoles;

/**
 *
 * @author cristina
 */
public interface TbRolesFacadeLocal {
    public void edit(Session s, TbRoles TbRoles) throws Exception;
}
