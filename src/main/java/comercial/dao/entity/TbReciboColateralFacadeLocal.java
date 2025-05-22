/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbReciboColateral;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author JACOSTA
 */
public interface TbReciboColateralFacadeLocal {

    void create(Session s,TbReciboColateral tbReciboColateral) throws Exception;

    void edit(Session s,TbReciboColateral tbReciboColateral) throws Exception;

    void remove(Session s,TbReciboColateral tbReciboColateral) throws Exception;

    TbReciboColateral find(Session s,Object id);

    List<TbReciboColateral> findAll(Session s);

    List<TbReciboColateral> findRange(int[] range);

    int count(Session s);

    public TbReciboColateral buscarReciboColateral(Session s,String reccol_serie, String reccol_codigo, String reccol_verificacion) throws RuntimeException;

    public TbReciboColateral buscarReciboColateral(Session s,Long numSolicitud) throws Exception ;
}
