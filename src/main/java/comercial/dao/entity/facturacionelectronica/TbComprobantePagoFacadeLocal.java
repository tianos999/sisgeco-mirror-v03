/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity.facturacionelectronica;

import comercial.entity.TbComprobantePago;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacostap
 */
public interface TbComprobantePagoFacadeLocal {
    void create(Session s, TbComprobantePago tbComprobantePago) throws Exception;

    void edit(Session s, TbComprobantePago tbComprobantePago) throws Exception;

    void remove(Session s, TbComprobantePago tbComprobantePago) throws Exception;

    TbComprobantePago find(Session s, Object id);

    List<TbComprobantePago> findAll(Session s);

    List<TbComprobantePago> findRange(int[] range);

    int count(Session s);
    
    public TbComprobantePago buscarComprobantePorCodigo(Session s, String serie, String codigo, String verificacion) throws Exception;
}
