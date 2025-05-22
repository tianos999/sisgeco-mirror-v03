/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.dao.entity;

import sisgeco.seguridad.entity.TbSistema;

/**
 *
 * @author cristina
 */
public class TbSistemaFacade  extends AbstractFacade<TbSistema> implements TbSistemaFacadeLocal {
 
    public TbSistemaFacade (){
        super(TbSistema.class);
    }
}


