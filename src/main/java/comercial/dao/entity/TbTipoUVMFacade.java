/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbUnidadVerificacionMetrologica;

/**
 *
 * @author Propietario
 */
@Repository
public class TbTipoUVMFacade extends AbstractFacade<TbUnidadVerificacionMetrologica> implements TbTipoUVMFacadeLocal {

    public TbTipoUVMFacade() {
        super(TbUnidadVerificacionMetrologica.class);
    }
}
