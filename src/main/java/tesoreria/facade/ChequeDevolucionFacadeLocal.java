package tesoreria.facade;

import to.TO_SolicitudDevolucion;

/**
 *
 * @author Pk
 */
public interface ChequeDevolucionFacadeLocal {
    
    public TO_SolicitudDevolucion buscarSolicitudDevolucionCheque(Long numSolicitud);
    
}
