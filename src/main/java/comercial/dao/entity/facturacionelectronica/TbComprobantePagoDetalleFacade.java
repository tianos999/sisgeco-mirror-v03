package comercial.dao.entity.facturacionelectronica;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.dao.entity.AbstractFacade;
import comercial.entity.TbComprobantePagoDetalle;

/**
 *
 * @author jacostap
 */
@Repository
public class TbComprobantePagoDetalleFacade extends AbstractFacade<TbComprobantePagoDetalle> implements TbComprobantePagoDetalleFacadeLocal{

    public TbComprobantePagoDetalleFacade() {
        super(TbComprobantePagoDetalle.class);
    }

	@Override
	public List<TbComprobantePagoDetalle> findRange(int[] range) {
		return null;
	}
}
