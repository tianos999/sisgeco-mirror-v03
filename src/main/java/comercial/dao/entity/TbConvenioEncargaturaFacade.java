/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbConvenioEncargatura;

/**
 *
 * @author pablojesus
 */
@Repository
public class TbConvenioEncargaturaFacade extends AbstractFacade<TbConvenioEncargatura> implements TbConvenioEncargaturaFacadeLocal {
    
    public TbConvenioEncargaturaFacade() {
        super(TbConvenioEncargatura.class);
    }
}
