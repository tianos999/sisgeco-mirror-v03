/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbOficioRpta;

/**
 *
 * @author jacosta
 */
@Repository
public class TbOficioRptaFacade extends AbstractFacade<TbOficioRpta> implements TbOficioRptaFacadeLocal {

    public TbOficioRptaFacade() {
        super(TbOficioRpta.class);
    }
    
}
