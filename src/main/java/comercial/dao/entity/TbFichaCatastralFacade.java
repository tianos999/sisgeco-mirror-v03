/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbFichaCatastral;

/**
 *
 * @author root
 */
@Repository
public class TbFichaCatastralFacade extends AbstractFacade<TbFichaCatastral> implements TbFichaCatastralFacadeLocal{

    public TbFichaCatastralFacade() {
        super(TbFichaCatastral.class);
    }    
    
}
