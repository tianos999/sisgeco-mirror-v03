/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbReclamoInspeccionExterna;
import java.util.List;
import org.hibernate.Session;
/**
 *
 * @author test
 */
public interface TbReclamoInspeccionExternaFacadeLocal {
    //no usado
    
    public void create(Session s, TbReclamoInspeccionExterna tbReclamoInspeccionExterna) throws RuntimeException;
    
    public void edit(Session s, TbReclamoInspeccionExterna tbReclamoInspeccionExterna) throws RuntimeException;
    
    public void remove(Session s, TbReclamoInspeccionExterna tbReclamoInspeccionExterna) throws RuntimeException;
    
    public TbReclamoInspeccionExterna find(Session s, Object id) throws RuntimeException;
    
    public List<TbReclamoInspeccionExterna> findAll(Session s) throws RuntimeException;
    
    public int count(Session s) throws Exception;

}
