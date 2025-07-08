/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.dao.entity;

import org.springframework.stereotype.Component;

import sisgeco.seguridad.entity.TbSolicitudesCambioContrasena;

/**
 *
 * @author Cmop
 */
@Component
public class TbSolicitudesCambioContrasenaFacade extends AbstractFacade<TbSolicitudesCambioContrasena> implements TbSolicitudesCambioContrasenaFacadeLocal {

    public TbSolicitudesCambioContrasenaFacade() {
        super(TbSolicitudesCambioContrasena.class);
    }

}
