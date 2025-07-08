/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.dao.entity;

import org.hibernate.Session;

import sisgeco.seguridad.entity.TbMotivoBloqueo;

/**
 *
 * @author cristina
 */

public interface TbMotivoBloqueoFacadeLocal {
    public void edit(Session s, TbMotivoBloqueo  tbMotivoBloqueo) throws Exception;
}
