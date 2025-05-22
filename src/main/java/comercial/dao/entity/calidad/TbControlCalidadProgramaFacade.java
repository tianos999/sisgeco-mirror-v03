/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity.calidad;

import comercial.dao.entity.AbstractFacade;
import comercial.entity.TbControlCalidadPrograma;

/**
 *
 * @author cmop
 */
public class TbControlCalidadProgramaFacade extends AbstractFacade<TbControlCalidadPrograma> implements TbControlCalidadProgramaFacadeLocal {

    public TbControlCalidadProgramaFacade() {
        super(TbControlCalidadPrograma.class);
    }

}
