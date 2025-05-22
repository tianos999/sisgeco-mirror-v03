/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import comercial.entity.TbPruebaContrastacion;
import org.hibernate.Criteria;
import org.hibernate.FetchMode;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;


public class TbPruebaContrastacionFacade extends AbstractFacade<TbPruebaContrastacion> implements TbPruebaContrastacionFacadeLocal {

    public TbPruebaContrastacionFacade() {
        super(TbPruebaContrastacion.class);
    }
    @Override
    public TbPruebaContrastacion buscaTbPruebaContrastacion_E(Session s,int numPrueba)throws Exception{
        TbPruebaContrastacion pruebaContrastacion;
        try{
             Criteria criteria = s.createCriteria(TbPruebaContrastacion.class).setFetchMode("tbMovimientoMedidor", FetchMode.JOIN).add(Expression.eq("numPrueba", numPrueba));
            pruebaContrastacion = (TbPruebaContrastacion) criteria.uniqueResult();
        }catch(Exception e){
            throw e;
        }
        return pruebaContrastacion;
    }
    
}
