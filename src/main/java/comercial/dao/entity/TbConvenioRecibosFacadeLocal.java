/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbConvenioRecibos;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacosta
 */
public interface TbConvenioRecibosFacadeLocal {
    
    void create(Session s, TbConvenioRecibos tbConvenioRecibos) throws Exception;

    void edit(Session s, TbConvenioRecibos tbConvenioRecibos) throws Exception;

    void remove(Session s, TbConvenioRecibos tbConvenioRecibos) throws Exception;

     TbConvenioRecibos find(Session s,Object id) throws RuntimeException;

    List< TbConvenioRecibos> findAll(Session s);

    List< TbConvenioRecibos> findRange(int[] range);

    int count(Session s);
    
    List< TbConvenioRecibos> buscarTbConvenioRecibosXIdCorrConvenio(Session s, Long idCorrConvenios) throws RuntimeException;
}
