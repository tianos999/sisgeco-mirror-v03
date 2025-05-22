/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tesoreria.facade;

import org.springframework.beans.factory.annotation.Autowired;
import tesoreria.business.ChequeDevolucionBusinessLocal;
import to.TO_SolicitudDevolucion;

/**
 *
 * @author Pk
 */
public class ChequeDevolucionFacade implements ChequeDevolucionFacadeLocal {
    
    @Autowired
    ChequeDevolucionBusinessLocal chequeDevolucionBusinessLocal;
    
    @Override
    public TO_SolicitudDevolucion buscarSolicitudDevolucionCheque(Long numSolicitud){
        return chequeDevolucionBusinessLocal.buscarSolicitudDevolucionCheque(numSolicitud);
    }

}
