package comercial.dao.entity.facturacionelectronica;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.dao.entity.AbstractFacade;
import comercial.entity.TbComunicacionBajaComprobantePago;

/**
 *
 * @author jacostap
 */
@Repository
public class TbComunicacionBajaComprobantePagoFacade extends AbstractFacade<TbComunicacionBajaComprobantePago> implements TbComunicacionBajaComprobantePagoFacadeLocal{
    
    public TbComunicacionBajaComprobantePagoFacade(){
        super(TbComunicacionBajaComprobantePago.class);
    }

	@Override
	public List<TbComunicacionBajaComprobantePago> findRange(int[] range) {
		return null;
	}
}
