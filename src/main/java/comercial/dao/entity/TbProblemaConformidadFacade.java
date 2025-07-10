/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbProblemaConformidad;

/**
 *
 * @author pablojesus
 */
@Repository
public class TbProblemaConformidadFacade extends AbstractFacade<TbProblemaConformidad> implements TbProblemaConformidadFacadeLocal {
    
    public TbProblemaConformidadFacade() {
        super(TbProblemaConformidad.class);
    }
}
