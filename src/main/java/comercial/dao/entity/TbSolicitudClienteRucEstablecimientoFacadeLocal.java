/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSolicitudClienteRucEstablecimiento;
import java.util.List;
import org.hibernate.Session;

public interface TbSolicitudClienteRucEstablecimientoFacadeLocal {

    public void create(Session s, TbSolicitudClienteRucEstablecimiento tbSolicitudClienteRucEstablecimiento) throws RuntimeException;

    public void edit(Session s, TbSolicitudClienteRucEstablecimiento tbSolicitudClienteRucEstablecimiento) throws RuntimeException;

    public void remove(Session s, TbSolicitudClienteRucEstablecimiento tbSolicitudClienteRucEstablecimiento) throws RuntimeException;

    public TbSolicitudClienteRucEstablecimiento find(Session s, Object id) throws RuntimeException;

    public List<TbSolicitudClienteRucEstablecimiento> findAll(Session s);

    public int count(Session s);
}
