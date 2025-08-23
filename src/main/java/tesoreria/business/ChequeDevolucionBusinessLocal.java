package tesoreria.business;

import to.TO_SolicitudDevolucion;

/**
 *
 * @author Pk
 */
public interface ChequeDevolucionBusinessLocal {
    
    public TO_SolicitudDevolucion buscarSolicitudDevolucionCheque(Long numSolicitud);
}
