/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbLiquidacionDiaria;
import helper.Fecha;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;
/**
 *
 * @author jacosta
 */
@Repository
public class TbLiquidacionDiariaFacade extends AbstractFacade<TbLiquidacionDiaria> implements TbLiquidacionDiariaFacadeLocal{

    public TbLiquidacionDiariaFacade() {
        super(TbLiquidacionDiaria.class);
    }
    @Override
    public TbLiquidacionDiaria buscarLiquidacionDiariobyFecha(Session s,String fecha,int idProvincia,int idDistrito) throws Exception{
        TbLiquidacionDiaria tbLiquidacionDiaria = null;
        try {
            tbLiquidacionDiaria=(TbLiquidacionDiaria) s.createQuery("FROM TbLiquidacionDiaria as o where o.fechaLiquidacion=? and o.idProvincia=? and o.idDistrito=?")
                    .setParameter(0, new Fecha(fecha).getDate()).setParameter(1, idProvincia).setParameter(2, idDistrito).uniqueResult();
        } catch (Exception e) {
            throw e;
        }         
        return tbLiquidacionDiaria;
    }
    
}
