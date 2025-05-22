/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSecuenciaReparto;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cesar
 */
public interface TbSecuenciaRepartoFacadeLocal {
    
    void create(Session s, TbSecuenciaReparto TbSecuenciaReparto) throws Exception;

    void edit(Session s, TbSecuenciaReparto TbSecuenciaReparto) throws Exception;

    TbSecuenciaReparto find(Session s, Object obj) throws Exception;

    List<TbSecuenciaReparto> findAll(Session s) throws Exception;
    
}
