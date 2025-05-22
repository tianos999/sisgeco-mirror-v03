/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbFichaCatastral;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author root
 */
public interface TbFichaCatastralFacadeLocal {
    
    public void create(Session s, TbFichaCatastral tbFichaCatastral) throws RuntimeException;
    
    public void edit(Session s, TbFichaCatastral tbFichaCatastral) throws RuntimeException;
    
    public void remove(Session s, TbFichaCatastral tbFichaCatastral) throws RuntimeException;
    
    public TbFichaCatastral find(Session s, Object id) throws RuntimeException;
        
    public List<TbFichaCatastral> findAll(Session s) throws RuntimeException;
    
    public int count(Session s) throws Exception;
}
