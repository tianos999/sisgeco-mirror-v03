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
          
          String hql = """
                  FROM TbLiquidacionDiaria as o 
                  where o.fechaLiquidacion = :fechaSes 
                  and o.idProvincia = :idProvincia 
                  and o.idDistrito = :idDistrito""";
          
            tbLiquidacionDiaria = s.createQuery(hql, TbLiquidacionDiaria.class)
              .setParameter("fechaSes", new Fecha(fecha).getDate())
              .setParameter("idProvincia", idProvincia)
              .setParameter("idDistrito", idDistrito)
              .uniqueResult();
        } catch (Exception e) {
            throw e;
        }
        
        return tbLiquidacionDiaria;
    }
    
}
