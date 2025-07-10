/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tesoreria.delegate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tesoreria.business.ChequeDevolucionBusinessLocal;
import tesoreria.facade.ChequeDevolucionFacadeLocal;
import to.TO_SolicitudDevolucion;

/**
 *
 * @author Pk
 */
@Service
public class DelegateTesoreria {
    
    @Autowired
    ChequeDevolucionFacadeLocal chequeDevolucionFacadeLocal;

    public TO_SolicitudDevolucion buscarSolicitudDevolucionCheque(Long numSolicitud){
        return chequeDevolucionFacadeLocal.buscarSolicitudDevolucionCheque(numSolicitud);
    }
}
