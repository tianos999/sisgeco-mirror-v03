/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.dao.entity;

import org.hibernate.Session;

import sisgeco.seguridad.entity.TbRolesPredeterminados;

/**
 *
 * @author cristina
 */
public interface TbRolesPredeterminadosFacadeLocal {
    public void edit(Session s, TbRolesPredeterminados tbRolesPredeterminados) throws Exception;
}
