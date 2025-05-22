/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbConceptos;

/**
 *
 * @author USUARIO
 */
public class TbConceptosFacade extends AbstractFacade<TbConceptos> implements TbConceptosFacadeLocal {

    public TbConceptosFacade() {
        super(TbConceptos.class);
    }
}
