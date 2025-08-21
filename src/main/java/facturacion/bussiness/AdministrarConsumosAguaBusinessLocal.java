package facturacion.bussiness;

import comercial.entity.TbAvanceCicloConsumoImporte;
import java.util.List;

/**
 *
 * @author kelly
 */
public interface AdministrarConsumosAguaBusinessLocal {
    
    public List<TbAvanceCicloConsumoImporte> consultarAvanceConsumoAgua() throws Exception;
}
