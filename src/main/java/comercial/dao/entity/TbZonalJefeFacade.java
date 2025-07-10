/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbZonalJefe;

/**
 *
 * @author test
 */
@Repository
public class TbZonalJefeFacade extends AbstractFacade<TbZonalJefe> implements TbZonalJefeFacadeLocal{        
    
    public TbZonalJefeFacade(){
        super(TbZonalJefe.class);
    }
}
