/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbValorizacion;

/**
 *
 * @author JACOSTA
 */
public class TbValorizacionFacade extends AbstractFacade<TbValorizacion> implements TbValorizacionFacadeLocal{
    
    public TbValorizacionFacade(){
        super(TbValorizacion.class);
    }
}
