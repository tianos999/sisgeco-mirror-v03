/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbIncidencia;

/**
 *
 * @author aandres
 */
public class TbIncidenciaFacade extends AbstractFacade<TbIncidencia> implements TbIncidenciaFacadeLocal {

    public TbIncidenciaFacade() {
        super(TbIncidencia.class);
    }
}
