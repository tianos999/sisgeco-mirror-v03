package tesoreria.facade;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tesoreria.business.ChequeDevolucionBusinessLocal;
import to.TO_SolicitudDevolucion;

/**
 *
 * @author Pk
 */
@Service
public class ChequeDevolucionFacade implements ChequeDevolucionFacadeLocal {
    
    @Autowired
    ChequeDevolucionBusinessLocal chequeDevolucionBusinessLocal;
    
    @Override
    public TO_SolicitudDevolucion buscarSolicitudDevolucionCheque(Long numSolicitud){
        return chequeDevolucionBusinessLocal.buscarSolicitudDevolucionCheque(numSolicitud);
    }

}
