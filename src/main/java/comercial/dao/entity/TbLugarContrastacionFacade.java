/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbLugarContrastacion;

@Repository
public class TbLugarContrastacionFacade extends AbstractFacade<TbLugarContrastacion> implements TbLugarContrastacionFacadeLocal {

    public TbLugarContrastacionFacade() {
        super(TbLugarContrastacion.class);
    }
}
