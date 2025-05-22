/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbConvenioRecibos;
import comercial.entity.TbConvenioRecibosCargos;
import java.math.BigInteger;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pk
 */
public interface TbConvenioRecibosCargosFacadeLocal {
    
    void create(Session s, TbConvenioRecibosCargos tbConvenioRecibosCargos) throws Exception;

    void edit(Session s, TbConvenioRecibosCargos tbConvenioRecibosCargos) throws Exception;

    void remove(Session s, TbConvenioRecibosCargos tbConvenioRecibosCargos) throws Exception;

     TbConvenioRecibosCargos find(Session s,Object id) throws RuntimeException;

    List< TbConvenioRecibosCargos> findAll(Session s);

    List< TbConvenioRecibosCargos> findRange(int[] range);

    int count(Session s);
    
    List< TbConvenioRecibosCargos> buscarTbConvenioRecibosCargosXIdCorrConvDoc(Session s, Long idCorrConvenioDocumentos) throws RuntimeException;
    
    List< TbConvenioRecibosCargos> buscarTbConvenioRecibosCargosXIdCorrConvDocXPrioridad(Session s, TbConvenioRecibos tbConvenioRecibos) throws Exception;

    List< TbConvenioRecibosCargos> buscarTbConvenioRecibosCargosXIdCorrConvDocumento(Session s, Long idCorrConvenioDocumentos) throws Exception;

}
