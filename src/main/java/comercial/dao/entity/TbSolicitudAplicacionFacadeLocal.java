/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSolicitudAplicacion;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cesar
 */
public interface TbSolicitudAplicacionFacadeLocal {

    public void create(Session s, TbSolicitudAplicacion tbSolicitudAplicacion) throws RuntimeException;

    public void edit(Session s, TbSolicitudAplicacion tbSolicitudAplicacion) throws RuntimeException;

    public void remove(Session s, TbSolicitudAplicacion tbSolicitudAplicacion) throws RuntimeException;

    public TbSolicitudAplicacion find(Session s, Object id) throws RuntimeException;

    public List<TbSolicitudAplicacion> findAll(Session s) throws RuntimeException;

    public int count(Session s) throws Exception;
}
