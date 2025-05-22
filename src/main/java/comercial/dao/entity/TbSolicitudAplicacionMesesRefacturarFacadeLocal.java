/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSolicitudAplicacionMesesRefacturar;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cesar
 */
public interface TbSolicitudAplicacionMesesRefacturarFacadeLocal {

    public void create(Session s, TbSolicitudAplicacionMesesRefacturar tbSolicitudAplicacionMesesRefacturar) throws RuntimeException;

    public void edit(Session s, TbSolicitudAplicacionMesesRefacturar tbSolicitudAplicacionMesesRefacturar) throws RuntimeException;

    public void remove(Session s, TbSolicitudAplicacionMesesRefacturar tbSolicitudAplicacionMesesRefacturar) throws RuntimeException;

    public TbSolicitudAplicacionMesesRefacturar find(Session s, Object id) throws RuntimeException;

    public List<TbSolicitudAplicacionMesesRefacturar> findAll(Session s) throws RuntimeException;

    public int count(Session s) throws Exception;
}
