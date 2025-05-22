/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbPruebaContrastacion;
import java.util.List;
import org.hibernate.Session;

public interface TbPruebaContrastacionFacadeLocal {

    public void create(Session s, TbPruebaContrastacion tbPruebaContrastacion) throws Exception;

    public void edit(Session s, TbPruebaContrastacion tbPruebaContrastacion) throws Exception;

    public void remove(Session s, TbPruebaContrastacion tbPruebaContrastacion) throws Exception;

    public TbPruebaContrastacion find(Session s, Object id) throws Exception;

    public List<TbPruebaContrastacion> findAll(Session s) throws Exception;

    public int count(Session s) throws Exception;

    public TbPruebaContrastacion buscaTbPruebaContrastacion_E(Session s,int numPrueba) throws Exception;
}
