/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbFactibilidadMat;
import jakarta.ejb.Stateless;

/**
 *
 * @author luico
 */
@Stateless
public class TbFactibilidadMatFacade extends AbstractFacade<TbFactibilidadMat> implements TbFactibilidadMatFacadeLocal {
  
    public TbFactibilidadMatFacade() {
        super(TbFactibilidadMat.class);
    }
    
}
