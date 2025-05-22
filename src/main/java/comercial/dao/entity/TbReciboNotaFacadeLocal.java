/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbNota;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pk
 */
public interface TbReciboNotaFacadeLocal {

    void create(Session s, TbNota tbNota) throws Exception;

    void edit(Session s, TbNota tbNota) throws Exception;

    void remove(Session s, TbNota tbNota) throws Exception;

    TbNota find(Session s, Object id);

    List<TbNota> findAll(Session s);

    List<TbNota> findRange(int[] range);

    int count(Session s);

    public TbNota buscarReciboNota(Session s, String serie, String codigo, String verificacion) throws RuntimeException;
    
    public String getCodigoReciboNotaXIdCorrNota(Session s, long idCorrNota) throws RuntimeException;
}
