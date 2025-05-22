/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbNota;
import comercial.entity.TbReciboColateral;
import java.util.List;
import org.hibernate.Session;

public interface TbNotaFacadeLocal {

    void create(Session s, TbNota tbNota) throws RuntimeException;

    void edit(Session s, TbNota tbNota) throws RuntimeException;

    void remove(Session s, TbNota tbNota) throws RuntimeException;

    TbNota find(Session s, Object id);

    List<TbNota> findAll(Session s);

    List<TbNota> findRange(int[] range);

    int count(Session s);
    
    TbNota findXReciboColateral(Session s, TbReciboColateral tbReciboColateral);
    
    public TbNota buscarNotaPagoXNumInscripcionAndEstado(Session s, Long numInscripcion, Short idEstadoNotaT);
}
