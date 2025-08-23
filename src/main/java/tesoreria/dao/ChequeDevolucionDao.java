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
    public TO_SolicitudDevolucion buscarSolicitudDevolucionCheque(Long numSolicitud) {
        return null;
    }
    
}
