/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package otass.dao;

import comercial.dao.entity.*;
import otass.entity.TbProyectoOtass;
import otass.entity.TbProyectoOtassPadron;

/**
 *
 * @author USUARIO
 */

public class TbProyectoOtassPadronFacade extends AbstractFacade<TbProyectoOtassPadron> implements TbProyectoOtassPadronFacadeLocal {
    
    public TbProyectoOtassPadronFacade() {
        super(TbProyectoOtassPadron.class);
    }    
}
