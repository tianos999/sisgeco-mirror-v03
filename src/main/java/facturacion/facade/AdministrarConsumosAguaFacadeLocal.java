package facturacion.facade;

import comercial.entity.TbAvanceCicloConsumoImporte;
import java.util.List;

/**
 *
 * @author kelly
 */
public interface AdministrarConsumosAguaFacadeLocal {
    
    public List<TbAvanceCicloConsumoImporte> consultarAvanceConsumoAgua() throws Exception;
}
