/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbUnidadUsoCliente;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author JACOSTA
 */
public interface TbUnidadUsoClienteFacadeLocal {
    
    void create(Session s,TbUnidadUsoCliente tbUnidadUsoCliente) throws Exception;

    void edit(Session s,TbUnidadUsoCliente tbUnidadUsoCliente) throws Exception;

    void remove(Session s,TbUnidadUsoCliente tbUnidadUsoCliente) throws Exception;

    TbUnidadUsoCliente find(Session s,Object id);

    List<TbUnidadUsoCliente> findAll(Session s);

    List<TbUnidadUsoCliente> findRange(int[] range);

    int count(Session s);
    
    public List<TbUnidadUsoCliente> getListaClientesByUnidadUso(Session s, long numUnidadUso,long numInscripcion )throws Exception;
}
