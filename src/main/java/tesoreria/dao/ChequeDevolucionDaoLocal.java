package tesoreria.dao;

import to.TO_SolicitudDevolucion;

/**
 *
 * @author Pk
 */
public interface ChequeDevolucionDaoLocal {
    
    public TO_SolicitudDevolucion buscarSolicitudDevolucionCheque(Long numSolicitud);
}
