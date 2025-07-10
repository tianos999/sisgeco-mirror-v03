/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbTablaTipo;

@Repository
public class TbTablaTipoFacade extends AbstractFacade<TbTablaTipo> implements TbTablaTipoFacadeLocal {

    public TbTablaTipoFacade() {
        super(TbTablaTipo.class);
    }
}
