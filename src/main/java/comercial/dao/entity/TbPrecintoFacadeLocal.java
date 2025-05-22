/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import comercial.entity.TbPrecinto;
import java.util.List;
import org.hibernate.Session;



public interface TbPrecintoFacadeLocal {

    public void create(Session s,TbPrecinto tbPrecinto)throws RuntimeException;

    public void edit(Session s,TbPrecinto tbPrecinto)throws RuntimeException;

    public void remove(Session s,TbPrecinto tbPrecinto)throws RuntimeException;

    public TbPrecinto find(Session s,Object id)throws RuntimeException;

    public List<TbPrecinto> findAll(Session s)throws RuntimeException;

    public int count(Session s)throws Exception;

}
