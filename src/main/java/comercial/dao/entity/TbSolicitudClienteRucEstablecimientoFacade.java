/*
 * To change tbCliente template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbSolicitudClienteRucEstablecimiento;

@Repository
public class TbSolicitudClienteRucEstablecimientoFacade extends AbstractFacade<TbSolicitudClienteRucEstablecimiento> implements TbSolicitudClienteRucEstablecimientoFacadeLocal {

    public TbSolicitudClienteRucEstablecimientoFacade() {
        super(TbSolicitudClienteRucEstablecimiento.class);
    }
}
