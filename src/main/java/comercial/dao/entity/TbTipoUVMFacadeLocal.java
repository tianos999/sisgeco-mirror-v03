/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbUnidadVerificacionMetrologica;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author Propietario
 */
public interface TbTipoUVMFacadeLocal {

    public void create(Session s, TbUnidadVerificacionMetrologica tbUnidadVerificacionMetrologica) throws RuntimeException;

    public void edit(Session s, TbUnidadVerificacionMetrologica tbUnidadVerificacionMetrologica) throws RuntimeException;

    public void remove(Session s, TbUnidadVerificacionMetrologica tbUnidadVerificacionMetrologica) throws RuntimeException;

    public TbUnidadVerificacionMetrologica find(Session s, Object id) throws RuntimeException;

    public List<TbUnidadVerificacionMetrologica> findAll(Session s) throws RuntimeException;

    public int count(Session s) throws RuntimeException;
}
