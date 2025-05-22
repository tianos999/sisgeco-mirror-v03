/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package otass.dao;

import comercial.dao.entity.*;
import otass.entity.TbProyectoOtassPersonal;
import otass.entity.TbProyectoOtassPersonalMeta;

/**
 *
 * @author USUARIO
 */

public class TbProyectoOtassPersonalMetaFacade extends AbstractFacade<TbProyectoOtassPersonalMeta> implements TbProyectoOtassPersonalMetaFacadeLocal {
    
    public TbProyectoOtassPersonalMetaFacade() {
        super(TbProyectoOtassPersonalMeta.class);
    }    
}
