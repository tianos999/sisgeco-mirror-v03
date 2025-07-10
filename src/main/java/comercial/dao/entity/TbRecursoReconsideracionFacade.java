/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbRecursoReconsideracion;

/**
 *
 * @author pablojesus
 */
@Repository
public class TbRecursoReconsideracionFacade extends AbstractFacade<TbRecursoReconsideracion> implements TbRecursoReconsideracionFacadeLocal {

    public TbRecursoReconsideracionFacade() {
        super(TbRecursoReconsideracion.class);
    }

    
}
