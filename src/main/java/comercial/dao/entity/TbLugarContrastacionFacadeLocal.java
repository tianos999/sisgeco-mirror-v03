/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbLugarContrastacion;
import java.util.List;
import org.hibernate.Session;

public interface TbLugarContrastacionFacadeLocal {

    public void create(Session s, TbLugarContrastacion tbLugarContrastacion) throws RuntimeException;

    public void edit(Session s, TbLugarContrastacion tbLugarContrastacion) throws RuntimeException;

    public void remove(Session s, TbLugarContrastacion tbLugarContrastacion) throws RuntimeException;

    public TbLugarContrastacion find(Session s, Object id) throws RuntimeException;

    public List<TbLugarContrastacion> findAll(Session s) throws RuntimeException;

    public int count(Session s) throws RuntimeException;
}
