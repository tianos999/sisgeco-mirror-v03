/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCierreOficinaAutorizado;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pablojesus
 */
public interface TbCierreOficinaAutorizadoFacadeLocal {
    
    public void create(Session s, TbCierreOficinaAutorizado tbCierreOficinaAutorizado) throws RuntimeException;
    
    public void edit(Session s, TbCierreOficinaAutorizado tbCierreOficinaAutorizado) throws RuntimeException;
    
    public void remove(Session s, TbCierreOficinaAutorizado tbCierreOficinaAutorizado) throws RuntimeException;
    
    public TbCierreOficinaAutorizado find(Session s, Object id) throws RuntimeException;
    
    public List<TbCierreOficinaAutorizado> findAll(Session s) throws RuntimeException;
    
    public int count(Session s) throws Exception;

    public TbCierreOficinaAutorizado buscarOficinaPendiente(Session s, long idOficina);    
}
