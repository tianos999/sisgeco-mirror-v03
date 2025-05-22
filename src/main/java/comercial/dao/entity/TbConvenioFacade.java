/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbConvenio;

/**
 *
 * @author jacosta
 */
public class TbConvenioFacade extends AbstractFacade<TbConvenio> implements TbConvenioFacadeLocal{
    
    public TbConvenioFacade(){
        super(TbConvenio.class);
    }
}
