/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbOficinaRecaudacion;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pablojesus
 */
public interface TbOficinaRecaudacionFacadeLocal {
    
    public void create(Session s, TbOficinaRecaudacion tbOficinaRecaudacion) throws RuntimeException;
    
    public void edit(Session s, TbOficinaRecaudacion tbOficinaRecaudacion) throws RuntimeException;
    
    public void remove(Session s, TbOficinaRecaudacion tbOficinaRecaudacion) throws RuntimeException;
    
    public TbOficinaRecaudacion find(Session s, Object id) throws RuntimeException;
    
     public List<TbOficinaRecaudacion> buscarTodasOficinasRecaudacionHabilitadas(Session s) throws RuntimeException;
    
    public List<TbOficinaRecaudacion> findAll(Session s) throws RuntimeException;
    
    public int count(Session s) throws Exception;
}
