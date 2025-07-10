/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tesoreria.dao;

import org.springframework.stereotype.Repository;

import to.TO_SolicitudDevolucion;

/**
 *
 * @author Pk
 */
@Repository
public class ChequeDevolucionDao implements ChequeDevolucionDaoLocal {
    
    @Override
    public TO_SolicitudDevolucion buscarSolicitudDevolucionCheque(Long numSolicitud){
        TO_SolicitudDevolucion toSolicitudDevolucion = null;
        
        return null;
    }
    
}
