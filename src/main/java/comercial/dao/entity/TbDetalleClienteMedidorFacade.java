/*
 * To change tbDetalleClienteMedidor template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbDetalleClienteMedidorHistorico;

@Repository
public class TbDetalleClienteMedidorFacade extends AbstractFacade<TbDetalleClienteMedidorHistorico> implements TbDetalleClienteMedidorFacadeLocal {

    public TbDetalleClienteMedidorFacade() {
        super(TbDetalleClienteMedidorHistorico.class);
    }

}
