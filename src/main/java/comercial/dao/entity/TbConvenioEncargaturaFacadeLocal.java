/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbConvenioEncargatura;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pablojesus
 */
public interface TbConvenioEncargaturaFacadeLocal {
    
    public void create(Session s, TbConvenioEncargatura tbConvenioEncargatura) throws RuntimeException;
    
    public void edit(Session s, TbConvenioEncargatura tbConvenioEncargatura) throws RuntimeException;
    
    public void remove(Session s, TbConvenioEncargatura tbConvenioEncargatura) throws RuntimeException;
    
    public TbConvenioEncargatura find(Session s, Object id) throws RuntimeException;
    
    public List<TbConvenioEncargatura> findAll(Session s) throws RuntimeException;
    
    public int count(Session s) throws Exception;
}
