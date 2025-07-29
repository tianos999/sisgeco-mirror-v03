/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.dao;

import java.util.List;

import org.hibernate.Session;

import pojo.entity.mac_TableBeanBinding_ApelacionesParaSunass;

/**
 *
 * @author christian
 */
public interface ApelacionDaoLocal {

	public List<mac_TableBeanBinding_ApelacionesParaSunass> obtenerApelacionesParaSunass(Session s, Integer idProvincia,
			Integer idDistrito);

}
