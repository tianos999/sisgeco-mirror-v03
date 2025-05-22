/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbProblemaConformidad;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pablojesus
 */
public interface TbProblemaConformidadFacadeLocal {
    
    public void create(Session s, TbProblemaConformidad tbProblemaConformidad) throws RuntimeException;
    
    public void edit(Session s, TbProblemaConformidad tbProblemaConformidad) throws RuntimeException;
    
    public void remove(Session s, TbProblemaConformidad tbProblemaConformidad) throws RuntimeException;
    
    public TbProblemaConformidad find(Session s, Object id) throws RuntimeException;
    
    public List<TbProblemaConformidad> findAll(Session s) throws RuntimeException;
    
    public int count(Session s) throws Exception;
}
