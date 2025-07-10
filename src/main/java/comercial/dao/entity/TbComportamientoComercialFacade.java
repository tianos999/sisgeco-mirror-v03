/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbComportamientoComercial;

/**
 *
 * @author cesar
 */
@Repository
public class TbComportamientoComercialFacade extends AbstractFacade<TbComportamientoComercial> implements TbComportamientoComercialFacadeLocal {

    public TbComportamientoComercialFacade() {
        super(TbComportamientoComercial.class);
    }
}
