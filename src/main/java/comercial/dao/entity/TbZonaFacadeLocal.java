/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbZona;
import java.util.List;
import org.hibernate.Session;

public interface TbZonaFacadeLocal {

    public void create(Session s, TbZona tbZona) throws Exception;

    public void edit(Session s, TbZona tbZona) throws Exception;

    public void remove(Session s, TbZona tbZona) throws Exception;

    public TbZona find(Session s, Object id) throws Exception;

    public List<TbZona> findAll(Session s) throws Exception;

    public int count(Session s) throws Exception;

    public List<comercial.entity.TbZona> findAllByRegCod(Session s, int provcod, int distcod) throws Exception;
}
