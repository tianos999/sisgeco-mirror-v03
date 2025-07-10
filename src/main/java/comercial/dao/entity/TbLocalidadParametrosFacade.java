/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbLocalidadParametros;

/**
 *
 * @author test
 */
@Repository
public class TbLocalidadParametrosFacade extends AbstractFacade<TbLocalidadParametros> implements TbLocalidadParametrosFacadeLocal {
    
    public TbLocalidadParametrosFacade(){
        super(TbLocalidadParametros.class);
    }   
//    p:tbLocalidadParametrosFacadeLocal-ref="tbLocalidadParametrosFacade"
}
