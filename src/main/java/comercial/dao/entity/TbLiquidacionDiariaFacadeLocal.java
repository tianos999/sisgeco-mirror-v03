/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbLiquidacionDiaria;
import org.hibernate.Session;

/**
 *
 * @author jacosta
 */
public interface TbLiquidacionDiariaFacadeLocal {
    
    public TbLiquidacionDiaria buscarLiquidacionDiariobyFecha(Session s,String fecha,int idProvincia,int idDistrito) throws Exception;
}
