/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;
import comercial.entity.TbLocalidadParametros;
import java.util.List;
import org.hibernate.Session;
/**
 *
 * @author test
 */
public interface TbLocalidadParametrosFacadeLocal {
    
    public void create(Session s, TbLocalidadParametros tbLocalidadParametros) throws RuntimeException;

    public void edit(Session s, TbLocalidadParametros tbLocalidadParametros) throws RuntimeException;

    public void remove(Session s, TbLocalidadParametros tbLocalidadParametros) throws RuntimeException;

    public TbLocalidadParametros find(Session s, Object id) throws RuntimeException;

    public List<TbLocalidadParametros> findAll(Session s) throws RuntimeException;

    public int count(Session s) throws Exception;

    //public List<TbLocalidadParametros> getListaLocalidadParametros(Session s) throws Exception;
    
}
