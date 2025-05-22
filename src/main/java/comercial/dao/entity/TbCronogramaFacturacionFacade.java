/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCronogramaFacturacion;
import comercial.entity.TbCronogramaFacturacionPK;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;

/**
 *
 * @author USUARIO
 */
public class TbCronogramaFacturacionFacade extends AbstractFacade<TbCronogramaFacturacion> implements TbCronogramaFacturacionFacadeLocal {

    public TbCronogramaFacturacionFacade() {
        super(TbCronogramaFacturacion.class);
    }

    @Override
    public TbCronogramaFacturacion buscarInmediatoAnterior(Session s, TbCronogramaFacturacionPK tbCronogramaFacturacionPK) {
        TbCronogramaFacturacion tbCronogramaFacturacionUltimo = null;
        List list = s.createCriteria(TbCronogramaFacturacion.class).add(Expression.eq("tbCronogramaFacturacionPK.idProvincia", tbCronogramaFacturacionPK.getIdProvincia()))
                                                     .add(Expression.eq("tbCronogramaFacturacionPK.idDistrito", tbCronogramaFacturacionPK.getIdDistrito()))
                                                     .add(Expression.eq("tbCronogramaFacturacionPK.ciclo", tbCronogramaFacturacionPK.getCiclo()))
                                                     .addOrder(Order.desc("tbCronogramaFacturacionPK.anio"))
                                                     .addOrder(Order.desc("tbCronogramaFacturacionPK.mes")).setMaxResults(1).list();
        if(list!= null && !list.isEmpty()){
            tbCronogramaFacturacionUltimo = (TbCronogramaFacturacion) list.get(0);
        }

        return tbCronogramaFacturacionUltimo;
    }
}
