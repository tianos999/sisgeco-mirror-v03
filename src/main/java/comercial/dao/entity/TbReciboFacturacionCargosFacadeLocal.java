/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbReciboFacturacionCargos;
import exceptions.ExceptionRecaudacion;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cesar
 */
public interface  TbReciboFacturacionCargosFacadeLocal {
    
    public List<TbReciboFacturacionCargos> buscarTbReciboFacturacionCargos(Session s, long idCorrRecfac) throws ExceptionRecaudacion;
    
}
