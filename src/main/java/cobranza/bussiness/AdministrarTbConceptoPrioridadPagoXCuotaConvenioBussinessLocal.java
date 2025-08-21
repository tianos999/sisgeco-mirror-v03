package cobranza.bussiness;

import comercial.entity.TbConceptoPrioridadPagoXCuotaConvenio;
import java.util.List;

/**
 *
 * @author cesar
 */
public interface AdministrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal {

    public List<TbConceptoPrioridadPagoXCuotaConvenio> buscarConceptoPrioridad() throws Exception;

    public boolean guardaConceptoPrioridad(Long id_concepto, Integer prioridad) throws Exception;
}
