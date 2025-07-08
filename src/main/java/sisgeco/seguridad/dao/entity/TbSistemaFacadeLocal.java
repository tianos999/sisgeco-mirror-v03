/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.dao.entity;

import org.hibernate.Session;

import sisgeco.seguridad.entity.TbSistema;

/**
 *
 * @author cristina
 */
public interface TbSistemaFacadeLocal {
       public void edit(Session s, TbSistema tbSistema) throws RuntimeException;

}
