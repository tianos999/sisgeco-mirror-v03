/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity.facturacionelectronica;

import comercial.entity.TbComunicacionBajaComprobantePago;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacostap
 */
public interface TbComunicacionBajaComprobantePagoFacadeLocal {
    void create(Session s, TbComunicacionBajaComprobantePago tbComunicacionBajaComprobantePago) throws Exception;

    void edit(Session s, TbComunicacionBajaComprobantePago tbComunicacionBajaComprobantePago) throws Exception;

    void remove(Session s, TbComunicacionBajaComprobantePago tbComunicacionBajaComprobantePago) throws Exception;

    TbComunicacionBajaComprobantePago find(Session s, Object id);

    List<TbComunicacionBajaComprobantePago> findAll(Session s);

    List<TbComunicacionBajaComprobantePago> findRange(int[] range);

    int count(Session s);
}
