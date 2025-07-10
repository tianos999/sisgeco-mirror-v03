/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbProblemaConformidadRealizada;

/**
 *
 * @author pablojesus
 */
@Repository
public class TbProblemaConformidadRealizadaFacade extends AbstractFacade<TbProblemaConformidadRealizada> implements TbProblemaConformidadRealizadaFacadeLocal {
    
    public TbProblemaConformidadRealizadaFacade() {
        super(TbProblemaConformidadRealizada.class);
    }
}
