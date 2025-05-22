/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbProblemaConformidadRealizada;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pablojesus
 */
public interface TbProblemaConformidadRealizadaFacadeLocal {
    
    public void create(Session s, TbProblemaConformidadRealizada tbProblemaConformidad) throws RuntimeException;
    
    public void edit(Session s, TbProblemaConformidadRealizada tbProblemaConformidad) throws RuntimeException;
    
    public void remove(Session s, TbProblemaConformidadRealizada tbProblemaConformidad) throws RuntimeException;
    
    public TbProblemaConformidadRealizada find(Session s, Object id) throws RuntimeException;
    
    public List<TbProblemaConformidadRealizada> findAll(Session s) throws RuntimeException;
    
    public int count(Session s) throws Exception;
}
