/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbMuestreo;

/**
 *
 * @author JACOSTA
 */
public class TbMuestreoFacade extends AbstractFacade<TbMuestreo> implements TbMuestreoFacadeLocal{
    
    public TbMuestreoFacade(){
        super(TbMuestreo.class);
    }
}
