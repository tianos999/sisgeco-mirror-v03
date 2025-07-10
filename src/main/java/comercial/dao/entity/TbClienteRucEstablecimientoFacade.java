/*
 * To change tbCliente template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbClienteRucEstablecimiento;

@Repository
public class TbClienteRucEstablecimientoFacade extends AbstractFacade<TbClienteRucEstablecimiento> implements TbClienteRucEstablecimientoFacadeLocal {

    public TbClienteRucEstablecimientoFacade() {
        super(TbClienteRucEstablecimiento.class);
    }
}
