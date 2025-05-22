/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbReclamoInspeccionInterna;
import java.util.List;
import org.hibernate.Session;
/**
 *
 * @author test
 */
public interface TbReclamoInspeccionInternaFacadeLocal {
    
    public void create(Session s, TbReclamoInspeccionInterna tbReclamoInspeccionInterna) throws RuntimeException;
    
    public void edit(Session s, TbReclamoInspeccionInterna tbReclamoInspeccionInterna) throws RuntimeException;
    
    public void remove(Session s, TbReclamoInspeccionInterna tbReclamoInspeccionInterna) throws RuntimeException;
    
    public TbReclamoInspeccionInterna find(Session s, Object id) throws RuntimeException;
    
    public List<TbReclamoInspeccionInterna> findAll(Session s) throws RuntimeException;
    
    public int count(Session s) throws Exception;

}
