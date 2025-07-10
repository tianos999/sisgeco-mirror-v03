/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbMovimientoMedidor;

@Repository
public class TbMovimientoMedidorFacade extends AbstractFacade<TbMovimientoMedidor> implements TbMovimientoMedidorFacadeLocal {

    public TbMovimientoMedidorFacade() {
        super(TbMovimientoMedidor.class);
    }
}
