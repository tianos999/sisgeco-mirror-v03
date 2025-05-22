/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbPeriodoEstadoDistrito;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pablojesus
 */
public interface TbPeriodoEstadoDistritoFacadeLocal {
    
    public void create(Session s, TbPeriodoEstadoDistrito tbPeriodoEstadoDistrito) throws RuntimeException;
    
    public void edit(Session s, TbPeriodoEstadoDistrito tbPeriodoEstadoDistrito) throws RuntimeException;
    
    public void remove(Session s, TbPeriodoEstadoDistrito tbPeriodoEstadoDistrito) throws RuntimeException;
    
    public TbPeriodoEstadoDistrito find(Session s, Object id) throws RuntimeException;
    
    public List<TbPeriodoEstadoDistrito> findAll(Session s) throws RuntimeException;
    
    public int count(Session s) throws Exception;
}
