/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbPeriodo;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;

/**
 *
 * @author luico
 */
public interface TbPeriodoFacadeLocal {

    void create(Session s, TbPeriodo tbPeriodo) throws HibernateException;

    void edit(Session s, TbPeriodo tbPeriodo) throws HibernateException;

    void remove(Session s, TbPeriodo tbPeriodo) throws HibernateException;

    TbPeriodo find(Session s, Object id);

    List<TbPeriodo> findAll(Session s);

    List<TbPeriodo> findRange(int[] range);

    int count(Session s);

    public TbPeriodo buscarPeriodoActual(Session s) throws RuntimeException;

    public TbPeriodo buscarPeriodo(Session s, int anio, int mes, boolean flagCerrado) throws RuntimeException;
}
