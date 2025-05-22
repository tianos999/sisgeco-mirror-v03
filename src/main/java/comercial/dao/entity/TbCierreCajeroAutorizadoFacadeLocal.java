/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCierreCajeroAutorizado;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pablojesus
 */
public interface TbCierreCajeroAutorizadoFacadeLocal {

    public void create(Session s, TbCierreCajeroAutorizado tbCierreCajeroAutorizado) throws RuntimeException;

    public void edit(Session s, TbCierreCajeroAutorizado tbCierreCajeroAutorizado) throws RuntimeException;

    public void remove(Session s, TbCierreCajeroAutorizado tbCierreCajeroAutorizado) throws RuntimeException;

    public TbCierreCajeroAutorizado find(Session s, Object id) throws RuntimeException;

    public TbCierreCajeroAutorizado buscarRecaudadorPendiente(Session s, String dniRecaudador) throws RuntimeException;

    public List<TbCierreCajeroAutorizado> findAll(Session s) throws RuntimeException;

    public int count(Session s) throws Exception;
}
