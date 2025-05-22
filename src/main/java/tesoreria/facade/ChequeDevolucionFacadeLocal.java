/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tesoreria.facade;

import to.TO_SolicitudDevolucion;

/**
 *
 * @author Pk
 */
public interface ChequeDevolucionFacadeLocal {
    
    public TO_SolicitudDevolucion buscarSolicitudDevolucionCheque(Long numSolicitud);
    
}
