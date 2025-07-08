/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.dao.entity;


import org.springframework.stereotype.Component;

import sisgeco.seguridad.entity.TbMotivoBloqueo;


/**
 *
 * @author cristina
 */
@Component
public class TbMotivoBloqueoFacade extends AbstractFacade<TbMotivoBloqueo> implements TbMotivoBloqueoFacadeLocal {

    public TbMotivoBloqueoFacade() {
        super(TbMotivoBloqueo.class);
    }


}
