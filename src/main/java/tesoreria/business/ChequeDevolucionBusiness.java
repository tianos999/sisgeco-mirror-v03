/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tesoreria.business;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tesoreria.dao.ChequeDevolucionDaoLocal;
import to.TO_SolicitudDevolucion;

/**
 *
 * @author Pk
 */
@Service
public class ChequeDevolucionBusiness implements ChequeDevolucionBusinessLocal{
    
    
    @Autowired
    ChequeDevolucionDaoLocal chequeDevolucionDaoLocal;
    
    @Override
    public TO_SolicitudDevolucion buscarSolicitudDevolucionCheque(Long numSolicitud){
        return chequeDevolucionDaoLocal.buscarSolicitudDevolucionCheque(numSolicitud);
    }
    
}
