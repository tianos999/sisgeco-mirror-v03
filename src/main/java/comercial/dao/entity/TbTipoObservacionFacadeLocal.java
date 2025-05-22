/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbTipoObservacion;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;

/**
 *
 * @author JACOSTA
 */
public interface TbTipoObservacionFacadeLocal {
    
    void create(Session s,TbTipoObservacion tbTipoObservacion) throws HibernateException;

    void edit(Session s,TbTipoObservacion tbTipoObservacion) throws HibernateException;

    void remove(Session s,TbTipoObservacion tbTipoObservacion) throws HibernateException;

    TbTipoObservacion find(Session s,Object id) throws RuntimeException;

    List<TbTipoObservacion> findAll(Session s) throws HibernateException;

    List<TbTipoObservacion> findRange(int[] range);

    int count(Session s) throws HibernateException;
    
    public List<TbTipoObservacion> buscarObservaciones(Session s,boolean flagImpedimento) throws HibernateException;
}
