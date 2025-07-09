/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbParametrosCriticasDefault;

/**
 *
 * @author cesar
 */
@Repository
public class TbParametrosCriticasDefaultFacade extends AbstractFacade<TbParametrosCriticasDefault> implements TbParametrosCriticasDefaultFacadeLocal  {

    public TbParametrosCriticasDefaultFacade() {
        super(TbParametrosCriticasDefault.class);
    }
   
    
}
